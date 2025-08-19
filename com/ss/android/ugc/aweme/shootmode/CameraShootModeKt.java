package com.ss.android.ugc.aweme.shootmode;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraShootModeKt {
    public static final List<CameraShootMode> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new CameraShootMode[]{CameraShootMode.SHOOT_MODE_LIVE, CameraShootMode.SHOOT_MODE_TEXT, CameraShootMode.SHOOT_MODE_MV, CameraShootMode.SHOOT_MODE_INSPIRE, CameraShootMode.SHOOT_MODE_LITE_THEME, CameraShootMode.SHOOT_MODE_CREATION_ALBUM, CameraShootMode.SHOOT_MODE_STORY_TEXT});

    public static final boolean LIZ(CameraShootMode cameraShootMode) {
        Intrinsics.checkNotNullParameter(cameraShootMode, "<this>");
        return LIZ.contains(cameraShootMode);
    }

    public static final CameraShootMode findCameraShootModeByLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (CameraShootMode cameraShootMode : CameraShootMode.values()) {
            if (Intrinsics.areEqual(cameraShootMode.getLabel(), str)) {
                return cameraShootMode;
            }
        }
        return null;
    }

    public static final CameraShootMode findCameraShootModeByTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (CameraShootMode cameraShootMode : CameraShootMode.values()) {
            if (Intrinsics.areEqual(cameraShootMode.getUiTag(), str)) {
                return cameraShootMode;
            }
        }
        return null;
    }

    public static final CameraShootMode findCameraShootModeByTagNonNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (CameraShootMode cameraShootMode : CameraShootMode.values()) {
            if (Intrinsics.areEqual(cameraShootMode.getUiTag(), str)) {
                return cameraShootMode;
            }
        }
        return CameraShootMode.SHOOT_MODE_PHOTO;
    }
}
