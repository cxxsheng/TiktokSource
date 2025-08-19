package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum RxElementTagName {
    Anchor(0),
    RawText(1),
    Text(2),
    View(3),
    Wrapper(4),
    Image(5),
    Flex(6),
    Row(7),
    Column(8),
    Wrap(9),
    Switch(10),
    Match(11),
    For(12),
    ScrollView(13),
    Map(14),
    Input(15),
    TextArea(16),
    Linear(17),
    Grid(18),
    Stack(19),
    Fragment(20),
    Video(21),
    Audio(22),
    Svg(23),
    Lottie(24),
    RefreshView(25),
    RefreshHeader(26),
    RefreshFooter(27),
    Markdown(28),
    ViewPager(29),
    ViewPagerItem(30),
    FoldView(31),
    FoldViewToolbar(32),
    FoldViewHeader(33),
    FoldViewSlot(34),
    FoldViewSlotDrag(35),
    Camera(36),
    Canvas(37),
    InlineText(38),
    InlineImage(39),
    InlineTruncation(40),
    Page(41),
    Placeholder(42),
    Custom(43),
    Animax(44);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    RxElementTagName(long j) {
        this.value = j;
    }
}
