package com.bytedance.creativex.mediaimport.view.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IMediaSelectDragCloseView$Event {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMediaSelectDragCloseView$Event[] $VALUES;
    public static final IMediaSelectDragCloseView$Event CLOSED;
    public static final IMediaSelectDragCloseView$Event DRAGGING;
    public static final IMediaSelectDragCloseView$Event PRE_CLOSE;

    public static EnumEntries<IMediaSelectDragCloseView$Event> getEntries() {
        return $ENTRIES;
    }

    public static IMediaSelectDragCloseView$Event[] values() {
        return (IMediaSelectDragCloseView$Event[]) $VALUES.clone();
    }

    static {
        IMediaSelectDragCloseView$Event iMediaSelectDragCloseView$Event = new IMediaSelectDragCloseView$Event("DRAGGING", 0);
        DRAGGING = iMediaSelectDragCloseView$Event;
        IMediaSelectDragCloseView$Event iMediaSelectDragCloseView$Event2 = new IMediaSelectDragCloseView$Event("PRE_CLOSE", 1);
        PRE_CLOSE = iMediaSelectDragCloseView$Event2;
        IMediaSelectDragCloseView$Event iMediaSelectDragCloseView$Event3 = new IMediaSelectDragCloseView$Event("CLOSED", 2);
        CLOSED = iMediaSelectDragCloseView$Event3;
        IMediaSelectDragCloseView$Event[] iMediaSelectDragCloseView$EventArr = {iMediaSelectDragCloseView$Event, iMediaSelectDragCloseView$Event2, iMediaSelectDragCloseView$Event3};
        $VALUES = iMediaSelectDragCloseView$EventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMediaSelectDragCloseView$EventArr);
    }

    public static IMediaSelectDragCloseView$Event valueOf(String str) {
        return (IMediaSelectDragCloseView$Event) Enum.valueOf(IMediaSelectDragCloseView$Event.class, str);
    }

    public IMediaSelectDragCloseView$Event(String str, int i) {
    }
}
