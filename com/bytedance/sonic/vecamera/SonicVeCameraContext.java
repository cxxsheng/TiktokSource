package com.bytedance.sonic.vecamera;

import X.C1792090wcu;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.permission.PermissionType;
import com.bytedance.sonic.permission.SonicDeviceType;
import com.bytedance.sonic.permission.SonicPermissionService;
import com.ss.android.vesdk.VECameraSettings;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class SonicVeCameraContext {
    public static boolean LIZIZ;
    public static final Companion LIZJ = new Companion();
    public static VECameraSettings.CAMERA_TYPE LIZ = VECameraSettings.CAMERA_TYPE.TYPE1;

    @JvmStatic
    public static final void getVeCameraPermission(SonicApp sonicApp, long j) {
        LIZJ.getVeCameraPermission(sonicApp, j);
    }

    @JvmStatic
    public static final boolean isCameraBeOccupied(SonicApp sonicApp, int i) {
        return LIZJ.isCameraBeOccupied(sonicApp, i);
    }

    @JvmStatic
    public static final boolean isGranted(SonicApp sonicApp) {
        return LIZJ.isGranted(sonicApp);
    }

    @JvmStatic
    public static final native void nativeAudioCallback(ByteBuffer byteBuffer, int i);

    @JvmStatic
    public static final native void nativeCallbackPermission(boolean z, long j);

    @JvmStatic
    public static final native void nativeDeleteMessageCallbackPtr(long j);

    @JvmStatic
    public static final native void nativeMessageHandlerCallback(int i, int i2, int i3, String str, long j);

    @JvmStatic
    public static final native void nativePassErrorToJS(int i, Integer num, String str);

    @JvmStatic
    public static final SonicVeCameraHandle requestVeCamera(SonicApp sonicApp, String str, String str2) {
        return LIZJ.requestVeCamera(sonicApp, str, str2);
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isGranted(SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            return ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).requestGranted(CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionType[]{PermissionType.CAMERA, PermissionType.RECORD_AUDIO}));
        }

        @JvmStatic
        public final boolean isCameraBeOccupied(SonicApp sonicApp, int i) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            C1792090wcu.LIZIZ("SonicVeCameraContext", "get in isCameraBeOccupied function");
            return ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).isDevicesOccupied(i, CollectionsKt__CollectionsJVMKt.listOf(SonicDeviceType.CAMERA));
        }

        @JvmStatic
        public final void getVeCameraPermission(SonicApp sonicApp, long j) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            C1792090wcu.LIZIZ("SonicVeCameraContext", "get in ve camera permission");
            ((SonicPermissionService) sonicApp.getService(SonicPermissionService.class)).requestPermission(CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionType[]{PermissionType.CAMERA, PermissionType.RECORD_AUDIO}), new ALambdaS33S0000100_35(j, 3));
        }

        @JvmStatic
        public final SonicVeCameraHandle requestVeCamera(SonicApp sonicApp, String position, String blockList) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(blockList, "blockList");
            if (!SonicVeCameraContext.LIZIZ) {
                if (blockList.length() > 0) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) blockList, new String[]{"\n"}, false, 0, 6, (Object) null);
                    int size = listSplit$default.size();
                    for (int i = 0; i < size; i++) {
                        Object obj = listSplit$default.get(i);
                        String str = Build.MODEL;
                        if (Intrinsics.areEqual(obj, str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("device ");
                            sb.append(str);
                            sb.append(" in block list, use camera1");
                            C1792090wcu.LIZIZ("SonicVeCameraContext", StringBuilderCache.release(sb));
                            SonicVeCameraContext.LIZIZ = true;
                            SonicVeCameraContext.LIZ = VECameraSettings.CAMERA_TYPE.TYPE1;
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("device ");
                    sb2.append(Build.MODEL);
                    sb2.append(" not in block list, use camera2");
                    C1792090wcu.LIZIZ("SonicVeCameraContext", StringBuilderCache.release(sb2));
                    SonicVeCameraContext.LIZIZ = true;
                    SonicVeCameraContext.LIZ = VECameraSettings.CAMERA_TYPE.TYPE2;
                }
            }
            return new SonicVeCameraHandle(position, sonicApp, SonicVeCameraContext.LIZ);
        }
    }
}
