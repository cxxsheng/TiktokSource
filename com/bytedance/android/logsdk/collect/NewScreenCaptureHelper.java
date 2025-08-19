package com.bytedance.android.logsdk.collect;

import X.C441640HDj;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class NewScreenCaptureHelper {
    public static boolean LIZJ;
    public static final NewScreenCaptureHelper INSTANCE = new NewScreenCaptureHelper();
    public static final C441640HDj LIZ = new C441640HDj();
    public static final WeakHashMap<Context, NewOnScreenCaptureListener> observers = new WeakHashMap<>();
    public static final String[] LIZIZ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    public static void LIZIZ(ContentResolver contentResolver, C441640HDj c441640HDj) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c441640HDj);
            return;
        }
        Object[] objArr = {c441640HDj};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c441640HDj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1314352965);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c441640HDj);
    }

    public final void registerScreenCaptureObserver(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZJ) {
            return;
        }
        C441640HDj c441640HDj = LIZ;
        c441640HDj.getClass();
        c441640HDj.LIZIZ = new WeakReference<>(context);
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            if (Build.VERSION.SDK_INT > 28) {
                z = true;
            } else {
                z = false;
            }
            LIZ(contentResolver, uri, z, c441640HDj);
            LIZJ = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.log5.col.new54", "regscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void unRegisterScreenCaptureObserver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZJ) {
            LIZJ = false;
            C441640HDj c441640HDj = LIZ;
            c441640HDj.getClass();
            try {
                LIZIZ(context.getApplicationContext().getContentResolver(), c441640HDj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.log5.col.new54", "unregscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C441640HDj c441640HDj) {
        if (c441640HDj != null) {
            CallbackContextCarrier.captureAndSet(c441640HDj);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c441640HDj};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1088296246);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c441640HDj);
    }
}
