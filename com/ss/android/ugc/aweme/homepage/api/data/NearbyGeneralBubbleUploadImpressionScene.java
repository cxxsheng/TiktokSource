package com.ss.android.ugc.aweme.homepage.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NearbyGeneralBubbleUploadImpressionScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyGeneralBubbleUploadImpressionScene[] $VALUES;
    public static final NearbyGeneralBubbleUploadImpressionScene CLICK;
    public static final NearbyGeneralBubbleUploadImpressionScene DISAPPEAR;
    public static final NearbyGeneralBubbleUploadImpressionScene DISAPPEAR_OR_CLICK;
    public final int value;

    public static EnumEntries<NearbyGeneralBubbleUploadImpressionScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyGeneralBubbleUploadImpressionScene[] values() {
        return (NearbyGeneralBubbleUploadImpressionScene[]) $VALUES.clone();
    }

    static {
        NearbyGeneralBubbleUploadImpressionScene nearbyGeneralBubbleUploadImpressionScene = new NearbyGeneralBubbleUploadImpressionScene("DISAPPEAR", 0, 1);
        DISAPPEAR = nearbyGeneralBubbleUploadImpressionScene;
        NearbyGeneralBubbleUploadImpressionScene nearbyGeneralBubbleUploadImpressionScene2 = new NearbyGeneralBubbleUploadImpressionScene("CLICK", 1, 2);
        CLICK = nearbyGeneralBubbleUploadImpressionScene2;
        NearbyGeneralBubbleUploadImpressionScene nearbyGeneralBubbleUploadImpressionScene3 = new NearbyGeneralBubbleUploadImpressionScene("DISAPPEAR_OR_CLICK", 2, 3);
        DISAPPEAR_OR_CLICK = nearbyGeneralBubbleUploadImpressionScene3;
        NearbyGeneralBubbleUploadImpressionScene[] nearbyGeneralBubbleUploadImpressionSceneArr = {nearbyGeneralBubbleUploadImpressionScene, nearbyGeneralBubbleUploadImpressionScene2, nearbyGeneralBubbleUploadImpressionScene3};
        $VALUES = nearbyGeneralBubbleUploadImpressionSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyGeneralBubbleUploadImpressionSceneArr);
    }

    public static NearbyGeneralBubbleUploadImpressionScene valueOf(String str) {
        return (NearbyGeneralBubbleUploadImpressionScene) Enum.valueOf(NearbyGeneralBubbleUploadImpressionScene.class, str);
    }

    public NearbyGeneralBubbleUploadImpressionScene(String str, int i, int i2) {
        this.value = i2;
    }
}
