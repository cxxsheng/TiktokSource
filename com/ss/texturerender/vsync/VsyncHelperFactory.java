package com.ss.texturerender.vsync;

import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes46.dex */
public final class VsyncHelperFactory {
    public static String TAG = "VsyncHelperFactory";

    public static IVsyncHelper createVsyncHelper(Context context, int i, Bundle bundle) {
        float f;
        Display defaultDisplay;
        if (DeviceManager.isVRDevice()) {
            return new VRVsyncHelper();
        }
        float refreshRate = 60.0f;
        if (bundle != null) {
            f = bundle.getFloat("vsync_fps");
        } else {
            f = 60.0f;
        }
        if (context != null) {
            context = context.getApplicationContext();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                refreshRate = defaultDisplay.getRefreshRate();
            }
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fpsWanted:");
        sb.append(f);
        sb.append(",defaultDisplayRefreshRate:");
        sb.append(refreshRate);
        TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
        if (f < refreshRate && f > 0.0f) {
            return new LocalVsyncHelper(i, f);
        }
        return new VsyncHelper(context, i);
    }
}
