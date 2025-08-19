package com.douyin.janna.utils;

import X.C1282260jMb;
import X.C468450IIm;
import X.C624302Ow;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.view.AttachedSurfaceControl;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class RomUtils {
    public static int LIZ = -1;
    public static int LIZIZ = -2;

    public static boolean LIZJ() {
        String strLIZ = C468450IIm.LIZ("ro.vivo.os.name");
        if (!TextUtils.isEmpty(strLIZ) && strLIZ.toLowerCase().contains("funtouch")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        String strLIZ = C468450IIm.LIZ("ro.product.brand");
        if (!TextUtils.isEmpty(strLIZ)) {
            if (strLIZ.toLowerCase().contains("oppo") || strLIZ.toLowerCase().contains("realme") || strLIZ.toLowerCase().contains("oneplus")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int getRomType() {
        if (LIZ == -1) {
            if (LIZIZ == -2) {
                LIZIZ = C468450IIm.LIZIZ("debug.janna.rom", -1);
            }
            int i = LIZIZ;
            if (i != -1) {
                LIZ = i;
            } else if (LIZIZ()) {
                LIZ = 2;
            } else {
                String str = Build.MANUFACTURER;
                if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
                    LIZ = 1;
                } else if (LIZJ()) {
                    LIZ = 3;
                } else if (!TextUtils.isEmpty(C468450IIm.LIZ("ro.miui.ui.version.name"))) {
                    LIZ = 4;
                } else if (!TextUtils.isEmpty(str) && str.contains("samsung")) {
                    LIZ = 5;
                } else if (!TextUtils.isEmpty(str) && str.contains("HONOR")) {
                    LIZ = 6;
                } else {
                    LIZ = 0;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rom type:");
            sb.append(LIZ);
            C1282260jMb.LIZ("RomUtils", StringBuilderCache.release(sb));
        }
        return LIZ;
    }

    public static Surface LIZ(Activity activity) {
        AttachedSurfaceControl rootSurfaceControl;
        Surface surface = null;
        if (activity == null) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 31 && (rootSurfaceControl = activity.getWindow().getRootSurfaceControl()) != null) {
                surface = (Surface) C624302Ow.LIZIZ(rootSurfaceControl);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSurface from activity : ");
            sb.append(activity.getClass().getSimpleName());
            sb.append(", surface :");
            sb.append(surface);
            C1282260jMb.LIZ("RomUtils", StringBuilderCache.release(sb));
            return surface;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSurface from activity : ");
            sb2.append(activity.getClass().getSimpleName());
            sb2.append(",exception: ");
            sb2.append(e.getMessage());
            C1282260jMb.LIZIZ("RomUtils", StringBuilderCache.release(sb2));
            return surface;
        }
    }
}
