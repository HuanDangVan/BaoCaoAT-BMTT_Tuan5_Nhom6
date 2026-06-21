package baitapatbmtt;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class BaiTapATBMTT extends JFrame {

    private SecureRandom random = new SecureRandom();

    private BigInteger p, q, n, phi, e, d;

    private JTextField txtP, txtQ, txtE;
    private JTextArea txtThongTinKhoa;

    private JTextArea txtBanRo;
    private JTextArea txtBanMa;
    private JTextArea txtKetQua;

    private JLabel lblTrangThai;

    private File fileHienTai;

    private String fingerprintFile = "";

    public BaiTapATBMTT() {
        setTitle("RSA - ỨNG DỤNG MÃ HÓA");
        setSize(1050, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(taoTieuDe(), BorderLayout.NORTH);
        add(taoGiaoDienChinh(), BorderLayout.CENTER);
        add(taoThanhTrangThai(), BorderLayout.SOUTH);
    }

    /* ================= Thiet ke giao dien ================= */

    private JPanel taoTieuDe() {
        JPanel p = new JPanel();
        p.setBackground(new Color(30, 70, 140));

        JLabel lb = new JLabel("CHƯƠNG TRÌNH MÃ HÓA RSA");
        lb.setForeground(Color.WHITE);
        lb.setFont(new Font("Arial", Font.BOLD, 20));

        p.add(lb);
        return p;
    }

    private JPanel taoGiaoDienChinh() {
        JPanel m = new JPanel(new BorderLayout(10, 10));
        m.setBorder(new EmptyBorder(10, 10, 10, 10));

        m.add(taoBangKhoa(), BorderLayout.WEST);
        m.add(taoBangXuLy(), BorderLayout.CENTER);

        return m;
    }

    private JPanel taoThanhTrangThai() {
        JPanel p = new JPanel(new BorderLayout());
        lblTrangThai = new JLabel("Sẵn sàng");
        p.add(lblTrangThai, BorderLayout.WEST);
        return p;
    }

    /* ================= KHÓA ================= */

    private JPanel taoBangKhoa() {

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setPreferredSize(new Dimension(380, 0));
        panel.setBorder(BorderFactory.createTitledBorder("QUẢN LÝ KHÓA RSA"));

        JPanel nhap = new JPanel(new GridLayout(6, 1, 5, 5));

        txtP = new JTextField();
        txtQ = new JTextField();
        txtE = new JTextField("65537");

        nhap.add(new JLabel("Nhập p:"));
        nhap.add(txtP);
        nhap.add(new JLabel("Nhập q:"));
        nhap.add(txtQ);
        nhap.add(new JLabel("Nhập e:"));
        nhap.add(txtE);

        JPanel nut = new JPanel(new GridLayout(5, 1, 6, 6));

        JButton btnSinh = new JButton("Sinh khóa");
        JButton btnAuto = new JButton("Tự động");
        JButton btnLuu = new JButton("Lưu khóa");
        JButton btnDoc = new JButton("Đọc khóa");
        JButton btnThoat = new JButton("Thoát");

        btnSinh.addActionListener(this::sinhKhoaThuCong);
        btnAuto.addActionListener(this::sinhKhoaTuDong);
        btnLuu.addActionListener(this::luuKhoa);
        btnDoc.addActionListener(this::docKhoa);
        btnThoat.addActionListener(e -> System.exit(0));

        nut.add(btnSinh);
        nut.add(btnAuto);
        nut.add(btnLuu);
        nut.add(btnDoc);
        nut.add(btnThoat);

        txtThongTinKhoa = new JTextArea();
        txtThongTinKhoa.setEditable(false);
        txtThongTinKhoa.setFont(new Font("Consolas", Font.PLAIN, 13));

        panel.setLayout(new GridLayout(3, 1, 5, 5));

        panel.add(nhap);
        panel.add(nut);
        panel.add(new JScrollPane(txtThongTinKhoa));

        return panel;
    }

    /* ================= XỬ LÝ ================= */

    private JPanel taoBangXuLy() {

        JPanel root = new JPanel(new BorderLayout(10, 10));

        txtBanRo = taoArea();
        txtBanMa = taoArea();
        txtKetQua = taoArea();

        JPanel center = new JPanel(new GridLayout(3, 1, 8, 8));

        center.add(taoPanel("BẢN RÕ", txtBanRo));
        center.add(taoPanel("BẢN MÃ", txtBanMa));
        center.add(taoPanel("KẾT QUẢ", txtKetQua));

        JPanel nut = new JPanel(new GridLayout(2, 4, 6, 6));

        JButton btnMaHoa = new JButton("Mã hóa");
        JButton btnGiaiMa = new JButton("Giải mã");
        JButton btnLuuChuoi = new JButton("Lưu chuỗi");
        JButton btnTaiFile = new JButton("Tải file");

        JButton btnMaHoaFile = new JButton("Mã hóa file");
        JButton btnGiaiMaFile = new JButton("Giải mã file");
        JButton btnXoa = new JButton("Xóa");
        JButton btnThoat = new JButton("Thoát");

        btnMaHoa.addActionListener(this::maHoaChuoi);
        btnGiaiMa.addActionListener(this::giaiMaChuoi);
        btnLuuChuoi.addActionListener(this::luuChuoi);

        btnTaiFile.addActionListener(e -> taiFile());
        btnMaHoaFile.addActionListener(e -> maHoaFile());
        btnGiaiMaFile.addActionListener(e -> giaiMaFile());

        btnXoa.addActionListener(e -> xoaNoiDung());
        btnThoat.addActionListener(e -> System.exit(0));

        nut.add(btnTaiFile);
        nut.add(btnMaHoaFile);
        nut.add(btnGiaiMaFile);
        nut.add(btnMaHoa);
        nut.add(btnGiaiMa);
        nut.add(btnLuuChuoi);
        nut.add(btnXoa);
        nut.add(btnThoat);

        root.add(center, BorderLayout.CENTER);
        root.add(nut, BorderLayout.SOUTH);

        return root;
    }

    private JPanel taoPanel(String t, JTextArea a) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(t));
        p.add(new JScrollPane(a));
        return p;
    }

    private JTextArea taoArea() {
        JTextArea a = new JTextArea();
        a.setFont(new Font("Consolas", Font.PLAIN, 14));
        return a;
    }

    /* ================= HASH ================= */

    private String sha256(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(data);

            StringBuilder sb = new StringBuilder();
            for (byte b : h) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    /* ================= KHÓA ================= */

    private void taoKhoa() {
        n = p.multiply(q);
        phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        d = e.modInverse(phi);
    }

    private void sinhKhoaThuCong(ActionEvent e) {
    try {

        p = new BigInteger(txtP.getText().trim());
        q = new BigInteger(txtQ.getText().trim());
        this.e = new BigInteger(txtE.getText().trim());

        // kiểm tra p
        if (!p.isProbablePrime(100)) {
            throw new Exception("p không phải số nguyên tố!");
        }

        // kiểm tra q
        if (!q.isProbablePrime(100)) {
            throw new Exception("q không phải số nguyên tố!");
        }

        // p khác q
        if (p.equals(q)) {
            throw new Exception("p và q phải khác nhau!");
        }

        n = p.multiply(q);
        phi = p.subtract(BigInteger.ONE)
               .multiply(q.subtract(BigInteger.ONE));

        // kiểm tra e
        if (this.e.compareTo(BigInteger.ONE) <= 0
                || this.e.compareTo(phi) >= 0) {
            throw new Exception("e phải > 1 và < φ(n)!");
        }

        // gcd(e, phi) = 1
        if (!this.e.gcd(phi).equals(BigInteger.ONE)) {
            throw new Exception("e không nguyên tố cùng nhau với φ(n)!");
        }

        d = this.e.modInverse(phi);

        hienThiKhoa();

        setTrangThai("Sinh khóa thành công");

        txtKetQua.setText(
                "SINH KHÓA THÀNH CÔNG\n\n" +
                "p = " + p + "\n" +
                "q = " + q + "\n" +
                "e = " + this.e
        );

    } catch (Exception ex) {
        loi(ex.getMessage());
    }
}

    private void sinhKhoaTuDong(ActionEvent e) {
        p = BigInteger.probablePrime(512, random);
        q = BigInteger.probablePrime(512, random);
        this.e = BigInteger.valueOf(65537);

        txtP.setText(p.toString());
        txtQ.setText(q.toString());
        txtE.setText("65537");

        taoKhoa();
        hienThiKhoa();
    }

    private void hienThiKhoa() {
        txtThongTinKhoa.setText(
                "KHÓA CÔNG KHAI\n" +
                        "e = " + e + "\n" +
                        "n = " + n + "\n\n" +
                        "KHÓA BÍ MẬT\n" +
                        "d = " + d + "\n"
        );
    }

    /* ================= CHUỖI ================= */

    private void maHoaChuoi(ActionEvent e) {
        try {
            String s = txtBanRo.getText();
            BigInteger m = new BigInteger(1, s.getBytes(StandardCharsets.UTF_8));
            BigInteger c = m.modPow(this.e, n);

            txtBanMa.setText(Base64.getEncoder().encodeToString(c.toByteArray()));
            setTrangThai("Đã mã hóa");
        } catch (Exception ex) {
            loi(ex.getMessage());
        }
    }

    private void giaiMaChuoi(ActionEvent e) {
        try {
            byte[] c = Base64.getDecoder().decode(txtBanMa.getText());
            BigInteger cipher = new BigInteger(1, c);
            BigInteger m = cipher.modPow(d, n);

            txtKetQua.setText(new String(m.toByteArray(), StandardCharsets.UTF_8));
            setTrangThai("Đã giải mã");
        } catch (Exception ex) {
            loi(ex.getMessage());
        }
    }

    private void luuChuoi(ActionEvent e) {
        luuFile("banro.txt", txtBanRo.getText());
        luuFile("banma.txt", txtBanMa.getText());
        setTrangThai("Đã lưu chuỗi");
    }

    /* ================= FILE ================= */

    private void taiFile() {
        JFileChooser c = new JFileChooser();

        if (c.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                fileHienTai = c.getSelectedFile();
                txtBanRo.setText(new String(Files.readAllBytes(fileHienTai.toPath())));
            } catch (Exception ex) {
                loi(ex.getMessage());
            }
        }
        setTrangThai("Tải file thành công");
        txtKetQua.setText(
                "ĐÃ TẢI FILE THÀNH CÔNG\n\n" +
                "Tên file: " + fileHienTai.getName() + "\n" +
                "Đường dẫn: " + fileHienTai.getAbsolutePath()
);
    }

 private void maHoaFile() {
    try {

        if (fileHienTai == null) {
            loi("CHƯA CHỌN FILE!");
            return;
        }

        byte[] data = Files.readAllBytes(fileHienTai.toPath());

        BigInteger m = new BigInteger(1, data);
        BigInteger c = m.modPow(e, n);

        byte[] encBytes =
                Base64.getEncoder().encode(c.toByteArray());

        File out =
                new File(fileHienTai.getAbsolutePath() + ".enc");

        Files.write(out.toPath(), encBytes);

        // LƯU HASH CỦA FILE MÃ HÓA
        String hashEnc = sha256(encBytes);

        File hashFile =
                new File(out.getAbsolutePath() + ".hash");

        Files.write(
                hashFile.toPath(),
                hashEnc.getBytes(StandardCharsets.UTF_8)
        );

        txtKetQua.setText(
                "MÃ HÓA FILE THÀNH CÔNG\n\n" +
                "File gốc: " + fileHienTai.getName() + "\n" +
                "File mã hóa: " + out.getName() + "\n" +
                "File kiểm tra: " + hashFile.getName()
        );

        setTrangThai("Mã hóa file thành công");

    } catch (Exception ex) {
        loi("LỖI MÃ HÓA FILE: " + ex.getMessage());
    }
}

    private void giaiMaFile() {
    try {

        if (fileHienTai == null) {
            loi("CHƯA CHỌN FILE!");
            return;
        }

        // KIỂM TRA FILE MÃ HÓA CÓ BỊ SỬA KHÔNG
        File hashFile =
                new File(fileHienTai.getAbsolutePath() + ".hash");

        if (hashFile.exists()) {

            String hashDaLuu =
                    Files.readString(hashFile.toPath()).trim();

            byte[] encCheck =
                    Files.readAllBytes(fileHienTai.toPath());

            String hashHienTai =
                    sha256(encCheck);

            if (!hashDaLuu.equals(hashHienTai)) {

                loi("CẢNH BÁO: FILE BẢN MÃ ĐÃ BỊ THAY ĐỔI!");

                return;
            }
        }

        byte[] enc =
                Files.readAllBytes(fileHienTai.toPath());

        BigInteger c =
                new BigInteger(
                        1,
                        Base64.getDecoder().decode(enc)
                );

        BigInteger m = c.modPow(d, n);

        byte[] plain = m.toByteArray();

        File out =
                new File(fileHienTai.getAbsolutePath() + ".dec");

        Files.write(out.toPath(), plain);

        txtKetQua.setText(
                "GIẢI MÃ THÀNH CÔNG\n\n" +
                "File đầu ra: " + out.getName()
        );

        setTrangThai("Giải mã file thành công");

    } catch (Exception ex) {
        loi("LỖI GIẢI MÃ FILE: " + ex.getMessage());
    }
}

    /* ================= UTILS ================= */

    private void setTrangThai(String s) {
        lblTrangThai.setText(s);
    }

    private void luuFile(String ten, String nd) {
        try (PrintWriter pw = new PrintWriter(ten)) {
            pw.println(nd);
        } catch (Exception ignored) {}
    }

    private void xoaNoiDung() {
        txtBanRo.setText("");
        txtBanMa.setText("");
        txtKetQua.setText("");
    }
    private void luuKhoa(ActionEvent e) {
    try {
        JFileChooser c = new JFileChooser();
        c.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        if (c.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {

            File dir = c.getSelectedFile();

            // ===== PUBLIC KEY =====
            File pub = new File(dir, "public.key");
            String pubContent = n + "\n" + this.e;

            Files.write(pub.toPath(), pubContent.getBytes());

            // ===== PRIVATE KEY =====
            File pri = new File(dir, "private.key");
            String priContent = n + "\n" + d + "\n" + p + "\n" + q + "\n" + phi;

            Files.write(pri.toPath(), priContent.getBytes());

            // ===== HASH FILES =====
            File pubHash = new File(dir, "public.key.hash");
            File priHash = new File(dir, "private.key.hash");

            Files.write(pubHash.toPath(), sha256(pubContent).getBytes());
            Files.write(priHash.toPath(), sha256(priContent).getBytes());

            setTrangThai("Lưu khóa + hash thành công");

            txtKetQua.setText(
                    "ĐÃ LƯU KHÓA AN TOÀN\n\n" +
                    "public.key + public.key.hash\n" +
                    "private.key + private.key.hash"
            );
        }

    } catch (Exception ex) {
        loi(ex.getMessage());
    }
}
    private void docKhoa(ActionEvent e) {
    try {
        JFileChooser c = new JFileChooser();

        if (c.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

            File pri = c.getSelectedFile();
            File dir = pri.getParentFile();

            File pub = new File(dir, "public.key");

            File priHash = new File(dir, "private.key.hash");
            File pubHash = new File(dir, "public.key.hash");

            String priContent = new String(Files.readAllBytes(pri.toPath()));
            String pubContent = new String(Files.readAllBytes(pub.toPath()));

            // ===== KIỂM TRA HASH =====
            if (priHash.exists()) {
                String hashNow = sha256(priContent);
                String hashOld = new String(Files.readAllBytes(priHash.toPath()));

                if (!hashNow.equals(hashOld)) {
                    throw new Exception("PRIVATE KEY ĐÃ BỊ THAY ĐỔI!");
                }
            }

            if (pubHash.exists()) {
                String hashNow = sha256(pubContent);
                String hashOld = new String(Files.readAllBytes(pubHash.toPath()));

                if (!hashNow.equals(hashOld)) {
                    throw new Exception("PUBLIC KEY ĐÃ BỊ THAY ĐỔI!");
                }
            }

            // ===== PARSE KEY =====
            String[] pLines = priContent.split("\n");
            String[] pubLines = pubContent.split("\n");

            n = new BigInteger(pubLines[0]);
            this.e = new BigInteger(pubLines[1]);

            d = new BigInteger(pLines[1]);
            p = new BigInteger(pLines[2]);
            q = new BigInteger(pLines[3]);
            phi = new BigInteger(pLines[4]);

            hienThiKhoa();
            setTrangThai("Đọc khóa hợp lệ");

        }

    } catch (Exception ex) {
        loi(ex.getMessage());
    }
}
    private String sha256(String data) {
    try {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(data.getBytes());

        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();

    } catch (Exception e) {
        return "";
    }
}

    private void loi(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BaiTapATBMTT().setVisible(true));
    }
}