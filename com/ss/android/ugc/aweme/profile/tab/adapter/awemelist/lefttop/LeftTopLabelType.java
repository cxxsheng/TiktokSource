package com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop;

import X.C1693100u3F;
import X.C1693140u3J;
import X.C1698860uCX;
import X.C1698870uCY;
import X.C1698880uCZ;
import X.C1DXE;
import X.C1DXU;
import X.C1DY5;
import X.C1DYC;
import X.C1DYN;
import X.C2261341DWf;
import X.C2261351DWg;
import X.C2261361DWh;
import X.C2261381DWj;
import X.C2261391DWk;
import X.C2261401DWl;
import X.C2261601DXf;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class LeftTopLabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LeftTopLabelType[] $VALUES;
    public static final LeftTopLabelType AT_TOP;
    public static final LeftTopLabelType CO_CREATE;
    public static final LeftTopLabelType CREATOR_MEETING;
    public static final LeftTopLabelType ENTERPRISE_TAG;
    public static final LeftTopLabelType EPISODE_RANK;
    public static final LeftTopLabelType FLOW_INCENTIVE;
    public static final LeftTopLabelType HOT_SPOT;
    public static final LeftTopLabelType LIVE_AUTHOR;
    public static final LeftTopLabelType MSG_COMMON_PUBLISH;
    public static final LeftTopLabelType MUTE;
    public static final LeftTopLabelType NON_MSG_COMMON_PUBLISH;
    public static final LeftTopLabelType PAYMENT_TAG;
    public static final LeftTopLabelType POST_UNREAD_NOTICE;
    public static final LeftTopLabelType RECENT_COLLECT;
    public static final LeftTopLabelType SAME_CITY;
    public static final LeftTopLabelType UNREAD;
    public final Class<? extends C1DY5> clazz;

    public static EnumEntries<LeftTopLabelType> getEntries() {
        return $ENTRIES;
    }

    public final Class<? extends C1DY5> getClazz() {
        return this.clazz;
    }

    public static LeftTopLabelType[] values() {
        return (LeftTopLabelType[]) $VALUES.clone();
    }

    public final C1DY5 newLabelInstance() throws IllegalAccessException, InstantiationException {
        C1DY5 c1dy5NewInstance = this.clazz.newInstance();
        Intrinsics.checkNotNullExpressionValue(c1dy5NewInstance, "newInstance(...)");
        return c1dy5NewInstance;
    }

    static {
        LeftTopLabelType leftTopLabelType = new LeftTopLabelType("NON_MSG_COMMON_PUBLISH", 0, C1DYC.class);
        NON_MSG_COMMON_PUBLISH = leftTopLabelType;
        LeftTopLabelType leftTopLabelType2 = new LeftTopLabelType("MSG_COMMON_PUBLISH", 1, C1DYN.class);
        MSG_COMMON_PUBLISH = leftTopLabelType2;
        LeftTopLabelType leftTopLabelType3 = new LeftTopLabelType("FLOW_INCENTIVE", 2, C1DXE.class);
        FLOW_INCENTIVE = leftTopLabelType3;
        LeftTopLabelType leftTopLabelType4 = new LeftTopLabelType("POST_UNREAD_NOTICE", 3, C2261391DWk.class);
        POST_UNREAD_NOTICE = leftTopLabelType4;
        LeftTopLabelType leftTopLabelType5 = new LeftTopLabelType("LIVE_AUTHOR", 4, C1698870uCY.class);
        LIVE_AUTHOR = leftTopLabelType5;
        LeftTopLabelType leftTopLabelType6 = new LeftTopLabelType("CREATOR_MEETING", 5, C1698880uCZ.class);
        CREATOR_MEETING = leftTopLabelType6;
        LeftTopLabelType leftTopLabelType7 = new LeftTopLabelType("AT_TOP", 6, C2261361DWh.class);
        AT_TOP = leftTopLabelType7;
        LeftTopLabelType leftTopLabelType8 = new LeftTopLabelType("PAYMENT_TAG", 7, C1693100u3F.class);
        PAYMENT_TAG = leftTopLabelType8;
        LeftTopLabelType leftTopLabelType9 = new LeftTopLabelType("RECENT_COLLECT", 8, C2261381DWj.class);
        RECENT_COLLECT = leftTopLabelType9;
        LeftTopLabelType leftTopLabelType10 = new LeftTopLabelType("SAME_CITY", 9, C2261341DWf.class);
        SAME_CITY = leftTopLabelType10;
        LeftTopLabelType leftTopLabelType11 = new LeftTopLabelType("HOT_SPOT", 10, C2261601DXf.class);
        HOT_SPOT = leftTopLabelType11;
        LeftTopLabelType leftTopLabelType12 = new LeftTopLabelType("ENTERPRISE_TAG", 11, C1DXU.class);
        ENTERPRISE_TAG = leftTopLabelType12;
        LeftTopLabelType leftTopLabelType13 = new LeftTopLabelType("UNREAD", 12, C2261401DWl.class);
        UNREAD = leftTopLabelType13;
        LeftTopLabelType leftTopLabelType14 = new LeftTopLabelType("EPISODE_RANK", 13, C2261351DWg.class);
        EPISODE_RANK = leftTopLabelType14;
        LeftTopLabelType leftTopLabelType15 = new LeftTopLabelType("MUTE", 14, C1698860uCX.class);
        MUTE = leftTopLabelType15;
        LeftTopLabelType leftTopLabelType16 = new LeftTopLabelType("CO_CREATE", 15, C1693140u3J.class);
        CO_CREATE = leftTopLabelType16;
        LeftTopLabelType[] leftTopLabelTypeArr = {leftTopLabelType, leftTopLabelType2, leftTopLabelType3, leftTopLabelType4, leftTopLabelType5, leftTopLabelType6, leftTopLabelType7, leftTopLabelType8, leftTopLabelType9, leftTopLabelType10, leftTopLabelType11, leftTopLabelType12, leftTopLabelType13, leftTopLabelType14, leftTopLabelType15, leftTopLabelType16};
        $VALUES = leftTopLabelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(leftTopLabelTypeArr);
    }

    public static LeftTopLabelType valueOf(String str) {
        return (LeftTopLabelType) Enum.valueOf(LeftTopLabelType.class, str);
    }

    public LeftTopLabelType(String str, int i, Class cls) {
        this.clazz = cls;
    }
}
