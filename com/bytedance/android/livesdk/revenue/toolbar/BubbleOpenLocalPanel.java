package com.bytedance.android.livesdk.revenue.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BubbleOpenLocalPanel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubbleOpenLocalPanel[] $VALUES;
    public static final BubbleOpenLocalPanel LinkPanel;
    public static final BubbleOpenLocalPanel PkPanel;

    public static EnumEntries<BubbleOpenLocalPanel> getEntries() {
        return $ENTRIES;
    }

    public static BubbleOpenLocalPanel[] values() {
        return (BubbleOpenLocalPanel[]) $VALUES.clone();
    }

    static {
        BubbleOpenLocalPanel bubbleOpenLocalPanel = new BubbleOpenLocalPanel("PkPanel", 0);
        PkPanel = bubbleOpenLocalPanel;
        BubbleOpenLocalPanel bubbleOpenLocalPanel2 = new BubbleOpenLocalPanel("LinkPanel", 1);
        LinkPanel = bubbleOpenLocalPanel2;
        BubbleOpenLocalPanel[] bubbleOpenLocalPanelArr = {bubbleOpenLocalPanel, bubbleOpenLocalPanel2};
        $VALUES = bubbleOpenLocalPanelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleOpenLocalPanelArr);
    }

    public static BubbleOpenLocalPanel valueOf(String str) {
        return (BubbleOpenLocalPanel) Enum.valueOf(BubbleOpenLocalPanel.class, str);
    }

    public BubbleOpenLocalPanel(String str, int i) {
    }
}
