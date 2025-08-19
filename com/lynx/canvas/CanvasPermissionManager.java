package com.lynx.canvas;

import X.C1781960wMZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonPermissionService;
import java.util.LinkedList;

/* loaded from: classes30.dex */
public class CanvasPermissionManager {
    public static native void nativeOnUserMediaPermissionResponse(long j, boolean z);

    public static boolean RequestUserMediaGranted(KryptonApp kryptonApp, boolean z, boolean z2) {
        return LIZ(kryptonApp, z, z2, null);
    }

    public static void RequestUserMediaPermission(KryptonApp kryptonApp, boolean z, boolean z2, long j) {
        LIZ(kryptonApp, z, z2, new C1781960wMZ(z, z2, j));
    }

    public static boolean LIZ(KryptonApp kryptonApp, boolean z, boolean z2, C1781960wMZ c1781960wMZ) {
        boolean z3;
        if (kryptonApp != null) {
            synchronized (kryptonApp) {
                if (kryptonApp.LIZJ != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                KryptonPermissionService kryptonPermissionService = (KryptonPermissionService) kryptonApp.LIZIZ(KryptonPermissionService.class);
                if (kryptonPermissionService == null) {
                    if (c1781960wMZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request permission video:");
                        sb.append(z);
                        sb.append(" audio:");
                        sb.append(z2);
                        sb.append(" force allow, no permission service found");
                        KryptonLLog.i("KryptonCanvasPermissionManager", StringBuilderCache.release(sb));
                        c1781960wMZ.onResponse(true);
                    }
                    return true;
                }
                LinkedList linkedList = new LinkedList();
                if (z) {
                    linkedList.add(KryptonPermissionService.PermissionType.CAMERA);
                }
                if (z2) {
                    linkedList.add(KryptonPermissionService.PermissionType.RECORD_AUDIO);
                }
                if (kryptonPermissionService.requestGranted(linkedList)) {
                    if (c1781960wMZ != null) {
                        c1781960wMZ.onResponse(true);
                    }
                    return true;
                }
                if (c1781960wMZ == null) {
                    return false;
                }
                kryptonPermissionService.requestPermission(linkedList, c1781960wMZ);
                return true;
            }
        }
        return false;
    }
}
