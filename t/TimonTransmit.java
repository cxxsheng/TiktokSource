package t;

import android.animation.Animator;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.TransmitDelegateUtil;

/* loaded from: classes30.dex */
public final class TimonTransmit {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.animation.Animator$AnimatorListener, java.lang.Object] */
    public static void android_animation_Animator_addListener(Animator animator, Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            animator.addListener(TransmitDelegateUtil.setDelegateAndReturn(animatorListener, "_d_p", new DelegateAnimatorListener(animatorListener)));
        } else {
            animator.addListener(animatorListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.animation.Animator$AnimatorListener, java.lang.Object] */
    public static void android_animation_Animator_removeListener(Animator animator, Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            animator.removeListener(TransmitDelegateUtil.getDelegateOrThis(animatorListener, "_d_p"));
        } else {
            animator.removeListener(animatorListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Runnable] */
    public static void android_app_Activity_runOnUiThread(Activity activity, Runnable runnable) {
        if (runnable != null) {
            activity.runOnUiThread(TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable)));
        } else {
            activity.runOnUiThread(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.SurfaceTexture$OnFrameAvailableListener, java.lang.Object] */
    public static void android_graphics_SurfaceTexture_setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        if (onFrameAvailableListener != null) {
            surfaceTexture.setOnFrameAvailableListener(TransmitDelegateUtil.setDelegateAndReturn(onFrameAvailableListener, "_d_p", new DelegateOnFrameAvailableListener(onFrameAvailableListener)));
        } else {
            surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.SurfaceTexture$OnFrameAvailableListener, java.lang.Object] */
    public static void android_graphics_SurfaceTexture_setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        if (onFrameAvailableListener != null) {
            surfaceTexture.setOnFrameAvailableListener(TransmitDelegateUtil.setDelegateAndReturn(onFrameAvailableListener, "_d_p", new DelegateOnFrameAvailableListener(onFrameAvailableListener)), handler);
        } else {
            surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener, handler);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Runnable] */
    public static void android_opengl_GLSurfaceView_queueEvent(GLSurfaceView gLSurfaceView, Runnable runnable) {
        if (runnable != null) {
            gLSurfaceView.queueEvent(TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable)));
        } else {
            gLSurfaceView.queueEvent(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Runnable] */
    public static boolean android_view_View_post(View view, Runnable runnable) {
        return runnable != null ? view.post(TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable))) : view.post(runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Runnable] */
    public static boolean android_view_View_postDelayed(View view, Runnable runnable, long j) {
        return runnable != null ? view.postDelayed(TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable)), j) : view.postDelayed(runnable, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Runnable] */
    public static void android_view_View_postOnAnimation(View view, Runnable runnable) {
        if (runnable != null) {
            view.postOnAnimation(TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable)));
        } else {
            view.postOnAnimation(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Runnable] */
    public static void android_view_View_postOnAnimationDelayed(View view, Runnable runnable, long j) {
        if (runnable != null) {
            view.postOnAnimationDelayed(TransmitDelegateUtil.setDelegateAndReturn(runnable, "_d_p", new CallbackRunnable(runnable)), j);
        } else {
            view.postOnAnimationDelayed(runnable, j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Runnable] */
    public static boolean android_view_View_removeCallbacks(View view, Runnable runnable) {
        return runnable != null ? view.removeCallbacks(TransmitDelegateUtil.getDelegateOrThis(runnable, "_d_p")) : view.removeCallbacks(runnable);
    }
}
