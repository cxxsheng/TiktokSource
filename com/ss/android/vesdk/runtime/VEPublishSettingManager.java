package com.ss.android.vesdk.runtime;

import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.vesdk.VEVideoEncodeSettings;

/* loaded from: classes30.dex */
public class VEPublishSettingManager {
    public VEVideoEncodeSettings LIZ;

    private native int nativeGetEnableRemuxErrorCode();

    private native boolean nativeIsCanRemuxVideo();

    private native boolean nativeIsUseFilterProcess();

    private native int nativeSetEditorStatus(long j);

    private native int nativeSetVideoEncodeSettings(VEVideoEncodeSettings vEVideoEncodeSettings, long j);

    private native void nativeUpdateVideoEncodeSettings();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VEPublishSettingManagerSingleton {
        public static final /* synthetic */ VEPublishSettingManagerSingleton[] $VALUES;
        public static final VEPublishSettingManagerSingleton INSTANCE;
        public VEPublishSettingManager vePublishSettingManager = new VEPublishSettingManager();

        public VEPublishSettingManager getInstance() {
            return this.vePublishSettingManager;
        }

        static {
            VEPublishSettingManagerSingleton vEPublishSettingManagerSingleton = new VEPublishSettingManagerSingleton();
            INSTANCE = vEPublishSettingManagerSingleton;
            $VALUES = new VEPublishSettingManagerSingleton[]{vEPublishSettingManagerSingleton};
        }

        public static VEPublishSettingManagerSingleton[] values() {
            return (VEPublishSettingManagerSingleton[]) $VALUES.clone();
        }

        public static VEPublishSettingManagerSingleton valueOf(String str) {
            return (VEPublishSettingManagerSingleton) Enum.valueOf(VEPublishSettingManagerSingleton.class, str);
        }
    }

    static {
        TENativeLibsLoader.loadLibrary();
    }

    public static VEPublishSettingManager LIZIZ() {
        return VEPublishSettingManagerSingleton.INSTANCE.getInstance();
    }

    public final int LIZ() {
        return nativeGetEnableRemuxErrorCode();
    }

    public final boolean LIZJ() {
        return nativeIsCanRemuxVideo();
    }

    public final boolean LIZLLL() {
        return nativeIsUseFilterProcess();
    }

    public final VEVideoEncodeSettings LJFF() {
        this.LIZ.setEnableRemuxVideo(nativeIsCanRemuxVideo());
        nativeUpdateVideoEncodeSettings();
        return this.LIZ;
    }

    public final void LJ(VEVideoEncodeSettings vEVideoEncodeSettings, long j) {
        if (nativeSetVideoEncodeSettings(vEVideoEncodeSettings, j) != 0) {
            return;
        }
        this.LIZ = vEVideoEncodeSettings;
    }
}
