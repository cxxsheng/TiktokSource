package com.ss.android.ugc.aweme.xiaoyi;

import X.C20029513Ik;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class FeatureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeatureType[] $VALUES;
    public static final C20029513Ik Companion;
    public static final FeatureType FREQUENT_BROWSE;
    public static final FeatureType FRIEND_UPDATE;
    public static final FeatureType LIVE_APPOINTMENT;
    public static final FeatureType NEW_MESSAGE;
    public static final FeatureType VIDEO_RECOMMEND;
    public final int order;
    public final String typeKey;

    public static EnumEntries<FeatureType> getEntries() {
        return $ENTRIES;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getTypeKey() {
        return this.typeKey;
    }

    public static FeatureType[] values() {
        return (FeatureType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.13Ik] */
    static {
        FeatureType featureType = new FeatureType("FRIEND_UPDATE", 0, "friendUpdate", 2);
        FRIEND_UPDATE = featureType;
        FeatureType featureType2 = new FeatureType("NEW_MESSAGE", 1, "newMessage", 3);
        NEW_MESSAGE = featureType2;
        FeatureType featureType3 = new FeatureType("FREQUENT_BROWSE", 2, "frequentBrowse", 4);
        FREQUENT_BROWSE = featureType3;
        FeatureType featureType4 = new FeatureType("LIVE_APPOINTMENT", 3, "liveAppointment", 5);
        LIVE_APPOINTMENT = featureType4;
        FeatureType featureType5 = new FeatureType("VIDEO_RECOMMEND", 4, "videoRecommend", 6);
        VIDEO_RECOMMEND = featureType5;
        FeatureType[] featureTypeArr = {featureType, featureType2, featureType3, featureType4, featureType5};
        $VALUES = featureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(featureTypeArr);
        Companion = new Object() { // from class: X.13Ik
        };
    }

    public static FeatureType valueOf(String str) {
        return (FeatureType) Enum.valueOf(FeatureType.class, str);
    }

    public FeatureType(String str, int i, String str2, int i2) {
        this.typeKey = str2;
        this.order = i2;
    }
}
