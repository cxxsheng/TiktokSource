package com.bytedance.livesdk.preview.base;

import X.InterfaceC916870ZrG;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class NoPriority implements InterfaceC916870ZrG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoPriority[] $VALUES;
    public static final NoPriority NO_PRIORITY;

    public static EnumEntries<NoPriority> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC916870ZrG
    public VHWidgetGroup getGroup() {
        return VHWidgetGroup.NO_GROUP_ID;
    }

    public static NoPriority[] values() {
        return (NoPriority[]) $VALUES.clone();
    }

    static {
        NoPriority noPriority = new NoPriority();
        NO_PRIORITY = noPriority;
        NoPriority[] noPriorityArr = {noPriority};
        $VALUES = noPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noPriorityArr);
    }

    @Override // X.InterfaceC916870ZrG
    public int compareWith(InterfaceC916870ZrG other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return 0;
    }

    public static NoPriority valueOf(String str) {
        return (NoPriority) Enum.valueOf(NoPriority.class, str);
    }
}
