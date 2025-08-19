package com.ss.android.ugc.aweme.feed.anchor.framework.service;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ChildViewInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChildViewInfo[] $VALUES;
    public static final ChildViewInfo DESC;
    public static final ChildViewInfo FUNCDESC;
    public static final ChildViewInfo ICON;
    public static final ChildViewInfo SUBDESC;
    public static final ChildViewInfo SUFFIX;
    public static final ChildViewInfo TITLE;
    public final int id;

    public static EnumEntries<ChildViewInfo> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static ChildViewInfo[] values() {
        return (ChildViewInfo[]) $VALUES.clone();
    }

    static {
        ChildViewInfo childViewInfo = new ChildViewInfo("ICON", 0, R.id.msu);
        ICON = childViewInfo;
        ChildViewInfo childViewInfo2 = new ChildViewInfo("TITLE", 1, R.id._10a_res_0x7f0ab5e5);
        TITLE = childViewInfo2;
        ChildViewInfo childViewInfo3 = new ChildViewInfo("DESC", 2, R.id.pfn);
        DESC = childViewInfo3;
        ChildViewInfo childViewInfo4 = new ChildViewInfo("SUBDESC", 3, R.id.pfr);
        SUBDESC = childViewInfo4;
        ChildViewInfo childViewInfo5 = new ChildViewInfo("SUFFIX", 4, R.id.pfs);
        SUFFIX = childViewInfo5;
        ChildViewInfo childViewInfo6 = new ChildViewInfo("FUNCDESC", 5, R.id.pfq);
        FUNCDESC = childViewInfo6;
        ChildViewInfo[] childViewInfoArr = {childViewInfo, childViewInfo2, childViewInfo3, childViewInfo4, childViewInfo5, childViewInfo6};
        $VALUES = childViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(childViewInfoArr);
    }

    public static ChildViewInfo valueOf(String str) {
        return (ChildViewInfo) Enum.valueOf(ChildViewInfo.class, str);
    }

    public ChildViewInfo(String str, int i, int i2) {
        this.id = i2;
    }
}
