package com.bytedance.sonic.audio;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.permission.PermissionType;
import com.bytedance.sonic.permission.SonicPermissionService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicAudioServiceContext {
    public static final Companion LIZ = new Companion();

    @JvmStatic
    public static final void getMicrophonePermission(SonicApp sonicApp, long j) {
        LIZ.getMicrophonePermission(sonicApp, j);
    }

    @JvmStatic
    public static final boolean isGranted(SonicApp sonicApp) {
        return LIZ.isGranted(sonicApp);
    }

    @JvmStatic
    public static final native void nativeCallbackPermission(boolean z, long j);

    @JvmStatic
    public static final void outputAudioSamples(SonicApp sonicApp, long j, long j2, long j3) {
        LIZ.outputAudioSamples(sonicApp, j, j2, j3);
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isGranted(SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            return ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).requestGranted(CollectionsKt__CollectionsJVMKt.listOf(PermissionType.RECORD_AUDIO));
        }

        @JvmStatic
        public final void getMicrophonePermission(SonicApp sonicApp, long j) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).requestPermission(CollectionsKt__CollectionsJVMKt.listOf(PermissionType.RECORD_AUDIO), new ALambdaS33S0000100_35(j, 1));
        }

        @JvmStatic
        public final void outputAudioSamples(SonicApp sonicApp, long j, long j2, long j3) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            sonicApp.getService(SonicAudioService.class).getClass();
        }
    }
}
