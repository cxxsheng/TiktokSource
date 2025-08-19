package com.ss.android.ugc.aweme.shortvideo.record;

import X.C0RA8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AwemeCaptureSessionKey implements C0RA8<AwemeCaptureSessionKey> {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeCaptureSessionKey[] $VALUES;
    public static final AwemeCaptureSessionKey DUAL_CAMERA;
    public static final AwemeCaptureSessionKey NOT_USE_CAMERA;
    public static final AwemeCaptureSessionKey QUICK_SHOOT;
    public static final AwemeCaptureSessionKey RECORD_VIDEO;
    public static final AwemeCaptureSessionKey TAKE_PHOTO;
    public static final AwemeCaptureSessionKey TAKE_PHOTO_M;
    public final String strategyKey;

    public static EnumEntries<AwemeCaptureSessionKey> getEntries() {
        return $ENTRIES;
    }

    public final String getStrategyKey() {
        return this.strategyKey;
    }

    public static AwemeCaptureSessionKey[] values() {
        return (AwemeCaptureSessionKey[]) $VALUES.clone();
    }

    static {
        AwemeCaptureSessionKey awemeCaptureSessionKey = new AwemeCaptureSessionKey("RECORD_VIDEO", 0, "record_video");
        RECORD_VIDEO = awemeCaptureSessionKey;
        AwemeCaptureSessionKey awemeCaptureSessionKey2 = new AwemeCaptureSessionKey("QUICK_SHOOT", 1, "quick_shoot");
        QUICK_SHOOT = awemeCaptureSessionKey2;
        AwemeCaptureSessionKey awemeCaptureSessionKey3 = new AwemeCaptureSessionKey("TAKE_PHOTO", 2, "take_photo");
        TAKE_PHOTO = awemeCaptureSessionKey3;
        AwemeCaptureSessionKey awemeCaptureSessionKey4 = new AwemeCaptureSessionKey("DUAL_CAMERA", 3, "dual_camera");
        DUAL_CAMERA = awemeCaptureSessionKey4;
        AwemeCaptureSessionKey awemeCaptureSessionKey5 = new AwemeCaptureSessionKey("TAKE_PHOTO_M", 4, "take_photo_m");
        TAKE_PHOTO_M = awemeCaptureSessionKey5;
        AwemeCaptureSessionKey awemeCaptureSessionKey6 = new AwemeCaptureSessionKey("NOT_USE_CAMERA", 5, "not_use_camera");
        NOT_USE_CAMERA = awemeCaptureSessionKey6;
        AwemeCaptureSessionKey[] awemeCaptureSessionKeyArr = {awemeCaptureSessionKey, awemeCaptureSessionKey2, awemeCaptureSessionKey3, awemeCaptureSessionKey4, awemeCaptureSessionKey5, awemeCaptureSessionKey6};
        $VALUES = awemeCaptureSessionKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeCaptureSessionKeyArr);
    }

    public static AwemeCaptureSessionKey valueOf(String str) {
        return (AwemeCaptureSessionKey) Enum.valueOf(AwemeCaptureSessionKey.class, str);
    }

    public AwemeCaptureSessionKey(String str, int i, String str2) {
        this.strategyKey = str2;
    }
}
