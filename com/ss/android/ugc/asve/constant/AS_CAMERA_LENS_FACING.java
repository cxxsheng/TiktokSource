package com.ss.android.ugc.asve.constant;

import X.C705470Rf4;
import X.C705480Rf5;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AS_CAMERA_LENS_FACING {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AS_CAMERA_LENS_FACING[] $VALUES;
    public static final AS_CAMERA_LENS_FACING AS_CAMERA_LENS_BACK;
    public static final AS_CAMERA_LENS_FACING AS_CAMERA_LENS_FRONT;
    public static final AS_CAMERA_LENS_FACING AS_CAMERA_LENS_WIDE;
    public static final C705480Rf5 Companion;

    public static EnumEntries<AS_CAMERA_LENS_FACING> getEntries() {
        return $ENTRIES;
    }

    public static AS_CAMERA_LENS_FACING[] values() {
        return (AS_CAMERA_LENS_FACING[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Rf5] */
    static {
        AS_CAMERA_LENS_FACING as_camera_lens_facing = new AS_CAMERA_LENS_FACING("AS_CAMERA_LENS_BACK", 0);
        AS_CAMERA_LENS_BACK = as_camera_lens_facing;
        AS_CAMERA_LENS_FACING as_camera_lens_facing2 = new AS_CAMERA_LENS_FACING("AS_CAMERA_LENS_FRONT", 1);
        AS_CAMERA_LENS_FRONT = as_camera_lens_facing2;
        AS_CAMERA_LENS_FACING as_camera_lens_facing3 = new AS_CAMERA_LENS_FACING("AS_CAMERA_LENS_WIDE", 2);
        AS_CAMERA_LENS_WIDE = as_camera_lens_facing3;
        AS_CAMERA_LENS_FACING[] as_camera_lens_facingArr = {as_camera_lens_facing, as_camera_lens_facing2, as_camera_lens_facing3};
        $VALUES = as_camera_lens_facingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(as_camera_lens_facingArr);
        Companion = new Object() { // from class: X.0Rf5
        };
    }

    public static AS_CAMERA_LENS_FACING valueOf(String str) {
        return (AS_CAMERA_LENS_FACING) Enum.valueOf(AS_CAMERA_LENS_FACING.class, str);
    }

    @JvmStatic
    public static final AS_CAMERA_LENS_FACING fromOrdinal(int i) {
        Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return AS_CAMERA_LENS_BACK;
                }
                return AS_CAMERA_LENS_WIDE;
            }
            return AS_CAMERA_LENS_FRONT;
        }
        return AS_CAMERA_LENS_BACK;
    }

    @JvmStatic
    public static final int toIntValue(AS_CAMERA_LENS_FACING asCameraLensFacing) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(asCameraLensFacing, "asCameraLensFacing");
        int i = C705470Rf4.LIZ[asCameraLensFacing.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 0;
    }

    public AS_CAMERA_LENS_FACING(String str, int i) {
    }
}
