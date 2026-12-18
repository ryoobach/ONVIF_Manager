namespace ONVIFManager;
public class MainForm : Form {
    public MainForm() {
        Text = "ONVIF Manager";
        Width = 760; Height = 720; MinimumSize = new Size(620, 600);
        var root = new TableLayoutPanel { Dock = DockStyle.Fill, Padding = new Padding(22), ColumnCount = 1, RowCount = 6 };
        root.RowStyles.Add(new RowStyle(SizeType.Absolute, 52));
        root.RowStyles.Add(new RowStyle(SizeType.Absolute, 100));
        root.RowStyles.Add(new RowStyle(SizeType.Absolute, 100));
        root.RowStyles.Add(new RowStyle(SizeType.Absolute, 48));
        root.RowStyles.Add(new RowStyle(SizeType.Percent, 100));
        root.RowStyles.Add(new RowStyle(SizeType.Absolute, 36));
        var title = new Label { Text = "ONVIF Manager", Font = new Font("Segoe UI", 22, FontStyle.Bold), Dock = DockStyle.Fill };
        var intro = new Label { Text = "카메라 초기 설정 및 녹화기 연결", Font = new Font("Segoe UI", 11), Dock = DockStyle.Fill };
        var search = new Button { Text = "카메라 검색", Dock = DockStyle.Fill, Height = 42 };
        var device = new GroupBox { Text = "검색된 카메라", Dock = DockStyle.Fill };
        device.Controls.Add(new Label { Text = "카메라를 연결한 뒤 검색을 눌러주세요.", AutoSize = true, Location = new Point(16, 28) });
        var settings = new GroupBox { Text = "네트워크 설정", Dock = DockStyle.Fill };
        var fields = new FlowLayoutPanel { Dock = DockStyle.Fill, FlowDirection = FlowDirection.TopDown, Padding = new Padding(12), WrapContents = false, AutoScroll = true };
        foreach (var hint in new[] { "새 IP 주소", "서브넷 마스크", "게이트웨이" }) fields.Controls.Add(new TextBox { PlaceholderText = hint, Width = 340, Height = 32 });
        fields.Controls.Add(new Button { Text = "IP 주소 변경 및 저장", Width = 340, Enabled = false });
        settings.Controls.Add(fields);
        var footer = new Label { Text = "Ryoo Jaesang & ChoiPD", TextAlign = ContentAlignment.MiddleCenter, Dock = DockStyle.Fill };
        root.Controls.Add(title,0,0); root.Controls.Add(intro,0,1); root.Controls.Add(search,0,2); root.Controls.Add(device,0,3); root.Controls.Add(settings,0,4); root.Controls.Add(footer,0,5);
        search.Click += (_,_) => MessageBox.Show("카메라 검색 기능은 다음 개발 단계에서 연결됩니다.", "ONVIF Manager");
        Controls.Add(root);
    }
}
