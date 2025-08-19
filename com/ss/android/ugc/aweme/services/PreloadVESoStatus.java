package com.ss.android.ugc.aweme.services;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadVESoStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadVESoStatus[] $VALUES;
    public static final PreloadVESoStatus DECOMPRESSING = new PreloadVESoStatus("DECOMPRESSING", 0);
    public static final PreloadVESoStatus DECOMPRESS_ERROR = new PreloadVESoStatus("DECOMPRESS_ERROR", 1);
    public static final PreloadVESoStatus UNLOAD = new PreloadVESoStatus("UNLOAD", 2);
    public static final PreloadVESoStatus LOADING = new PreloadVESoStatus("LOADING", 3);
    public static final PreloadVESoStatus LOADED = new PreloadVESoStatus("LOADED", 4);

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreloadVESoStatus.values().length];
            try {
                iArr[PreloadVESoStatus.DECOMPRESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.PreloadVESoStatus$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[PreloadVESoStatus.DECOMPRESSING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.PreloadVESoStatus$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[PreloadVESoStatus.UNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser.PreloadVESoStatus$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[PreloadVESoStatus.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ser.PreloadVESoStatus$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[PreloadVESoStatus.LOADED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ser.PreloadVESoStatus$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ PreloadVESoStatus[] $values() {
        return new PreloadVESoStatus[]{DECOMPRESSING, DECOMPRESS_ERROR, UNLOAD, LOADING, LOADED};
    }

    public static EnumEntries<PreloadVESoStatus> getEntries() {
        return $ENTRIES;
    }

    public static PreloadVESoStatus[] values() {
        return (PreloadVESoStatus[]) $VALUES.clone();
    }

    static {
        PreloadVESoStatus[] preloadVESoStatusArr$values = $values();
        $VALUES = preloadVESoStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadVESoStatusArr$values);
    }

    public final int toStatusCode() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return 1;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return 0;
                }
                return -1;
            }
            return -2;
        }
        return -3;
    }

    public static PreloadVESoStatus valueOf(String str) {
        return (PreloadVESoStatus) Enum.valueOf(PreloadVESoStatus.class, str);
    }

    public PreloadVESoStatus(String str, int i) {
    }
}
