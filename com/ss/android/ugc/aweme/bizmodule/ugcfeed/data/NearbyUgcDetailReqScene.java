package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class NearbyUgcDetailReqScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUgcDetailReqScene[] $VALUES;
    public static final NearbyUgcDetailReqScene CIRCLE;
    public static final NearbyUgcDetailReqScene COMMON;
    public final String str;

    public static EnumEntries<NearbyUgcDetailReqScene> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static NearbyUgcDetailReqScene[] values() {
        return (NearbyUgcDetailReqScene[]) $VALUES.clone();
    }

    static {
        NearbyUgcDetailReqScene nearbyUgcDetailReqScene = new NearbyUgcDetailReqScene("COMMON", 0, "common");
        COMMON = nearbyUgcDetailReqScene;
        NearbyUgcDetailReqScene nearbyUgcDetailReqScene2 = new NearbyUgcDetailReqScene("CIRCLE", 1, "circle");
        CIRCLE = nearbyUgcDetailReqScene2;
        NearbyUgcDetailReqScene[] nearbyUgcDetailReqSceneArr = {nearbyUgcDetailReqScene, nearbyUgcDetailReqScene2};
        $VALUES = nearbyUgcDetailReqSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUgcDetailReqSceneArr);
    }

    public static NearbyUgcDetailReqScene valueOf(String str) {
        return (NearbyUgcDetailReqScene) Enum.valueOf(NearbyUgcDetailReqScene.class, str);
    }

    public NearbyUgcDetailReqScene(String str, int i, String str2) {
        this.str = str2;
    }
}
