package com.ss.android.ugc.aweme.lancet;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ImageStopLossLanect {
    public static volatile Handler sHandler;

    public void imageViewOnDetachedFromWindow() {
        Origin.callVoid();
        clearImage(This.get());
    }

    public void simpleDraweeViewOnDetachedFromWindow() {
        Origin.callVoid();
        clearImage(This.get());
    }

    public static Handler getHandler() {
        if (sHandler == null) {
            synchronized (ImageStopLossLanect.class) {
                if (sHandler == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ImageStopLossLanect_getHandler_sHandler");
                    sHandler = transmitHandler;
                }
            }
        }
        return sHandler;
    }

    public static Activity findActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return findActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void recycleBackground(View view) {
        if (view.getBackground() != null) {
            try {
                view.getBackground().setCallback(null);
                view.setBackgroundDrawable(null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ima21", "rec14ba", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void recycleImageView(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setCallback(null);
        }
        imageView.setImageDrawable(null);
    }

    public static void clearImage(Object obj) {
        Activity activityFindActivity;
        ImageView imageView = (ImageView) obj;
        try {
            if (imageView.getDrawable() != null && (activityFindActivity = findActivity(imageView.getContext())) != null && activityFindActivity.isDestroyed()) {
                final WeakReference weakReference = new WeakReference(imageView);
                getHandler().postDelayed(new Runnable() { // from class: X.0Whj
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageStopLossLanect.lambda$clearImage$0(weakReference);
                    }
                }, 2000L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ima21", "cleim", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static /* synthetic */ void lambda$clearImage$0(WeakReference weakReference) {
        try {
            ImageView imageView = (ImageView) weakReference.get();
            if (imageView != null && imageView.getDrawable() != null && !ViewCompat.isAttachedToWindow(imageView)) {
                recycleImageView(imageView);
                recycleBackground(imageView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ima21", "lam19ima3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
