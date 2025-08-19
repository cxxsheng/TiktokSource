package com.ss.android.ugc.tools.infosticker.view.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IInfoStickerDragCloseView$Event {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IInfoStickerDragCloseView$Event[] $VALUES;
    public static final IInfoStickerDragCloseView$Event CLOSE;
    public static final IInfoStickerDragCloseView$Event DRAGGING;

    public static EnumEntries<IInfoStickerDragCloseView$Event> getEntries() {
        return $ENTRIES;
    }

    public static IInfoStickerDragCloseView$Event[] values() {
        return (IInfoStickerDragCloseView$Event[]) $VALUES.clone();
    }

    static {
        IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event = new IInfoStickerDragCloseView$Event("DRAGGING", 0);
        DRAGGING = iInfoStickerDragCloseView$Event;
        IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event2 = new IInfoStickerDragCloseView$Event("CLOSE", 1);
        CLOSE = iInfoStickerDragCloseView$Event2;
        IInfoStickerDragCloseView$Event[] iInfoStickerDragCloseView$EventArr = {iInfoStickerDragCloseView$Event, iInfoStickerDragCloseView$Event2};
        $VALUES = iInfoStickerDragCloseView$EventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iInfoStickerDragCloseView$EventArr);
    }

    public static IInfoStickerDragCloseView$Event valueOf(String str) {
        return (IInfoStickerDragCloseView$Event) Enum.valueOf(IInfoStickerDragCloseView$Event.class, str);
    }

    public IInfoStickerDragCloseView$Event(String str, int i) {
    }
}
