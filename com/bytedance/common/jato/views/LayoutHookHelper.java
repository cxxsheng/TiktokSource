package com.bytedance.common.jato.views;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LayoutHookHelper {
    public static Field Field_AttachInfo_mViewRequestingLayout;
    public static Field Field_OldHeightSpec;
    public static Field Field_OldWidthSpec;
    public static Field Field_Parents;
    public static Field Field_mAttachInfo;
    public static Field Field_mPrivateFlags;
    public static Field Field_mPrivateFlags3;
    public static Method Method_View_OnLayout;
    public static Method Method_View_OnMeasure;
    public boolean mIsInited;
    public boolean mIsPendingTraversalComsume;
    public boolean mSkipMeasure;
    public View mView;
    public ViewInterface mViewThis;
    public String viewName;
    public static final boolean DEBUG = ViewOpt.isDebug();
    public static int VIEW_PFLAG_FORCE_LAYOUT = -1;
    public static int VIEW_PFLAG_LAYOUT_REQUIRED = -1;
    public static int VIEW_PFLAG3_IS_LAID_OUT = -1;
    public static final boolean IS_HOOK_INIT = initHook();
    public static final GlobalLayoutChangeRunnable sGlobalLayoutChangeRunnable = new GlobalLayoutChangeRunnable();
    public final Runnable mUpdateChildRunnable = new Runnable() { // from class: com.bytedance.common.jato.views.LayoutHookHelper.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IllegalArgumentException {
            if (LayoutHookHelper.DEBUG) {
                Trace.beginSection("JatoOptFrameLayout traversal");
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LayoutHookHelper.Method_View_OnMeasure, LayoutHookHelper.this.mView, new Object[]{Integer.valueOf(LayoutHookHelper.Field_OldWidthSpec.getInt(LayoutHookHelper.this.mView)), Integer.valueOf(LayoutHookHelper.Field_OldHeightSpec.getInt(LayoutHookHelper.this.mView))});
                Method method = LayoutHookHelper.Method_View_OnLayout;
                View view = LayoutHookHelper.this.mView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[]{Boolean.TRUE, Integer.valueOf(view.getLeft()), Integer.valueOf(LayoutHookHelper.this.mView.getTop()), Integer.valueOf(LayoutHookHelper.this.mView.getRight()), Integer.valueOf(LayoutHookHelper.this.mView.getBottom())});
                LayoutHookHelper.this.resetFlagsAfterTraversal();
                LayoutHookHelper.this.mIsPendingTraversalComsume = false;
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.LayoutHookHelper$1", "ru", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.vie3.LayoutHookHelper$1", "ru", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (LayoutHookHelper.DEBUG) {
                Trace.endSection();
            }
        }
    };
    public StrictCheckViewProp viewPropForNextCheck = null;
    public final Runnable mStrictModeCheckRunnable = new Runnable() { // from class: com.bytedance.common.jato.views.LayoutHookHelper.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (LayoutHookHelper.DEBUG) {
                Trace.beginSection("JatoOptFrameLayout traversal");
            }
            try {
                LayoutHookHelper.this.viewPropForNextCheck = new StrictCheckViewProp();
                LayoutHookHelper layoutHookHelper = LayoutHookHelper.this;
                layoutHookHelper.viewPropForNextCheck.oldWidthSpec = layoutHookHelper.getMeasuredSize(LayoutHookHelper.Field_OldWidthSpec.getInt(layoutHookHelper.mView));
                LayoutHookHelper layoutHookHelper2 = LayoutHookHelper.this;
                layoutHookHelper2.viewPropForNextCheck.oldHeightSpec = layoutHookHelper2.getMeasuredSize(LayoutHookHelper.Field_OldHeightSpec.getInt(layoutHookHelper2.mView));
                LayoutHookHelper layoutHookHelper3 = LayoutHookHelper.this;
                layoutHookHelper3.viewPropForNextCheck.left = layoutHookHelper3.mView.getLeft();
                LayoutHookHelper layoutHookHelper4 = LayoutHookHelper.this;
                layoutHookHelper4.viewPropForNextCheck.top = layoutHookHelper4.mView.getTop();
                LayoutHookHelper layoutHookHelper5 = LayoutHookHelper.this;
                layoutHookHelper5.viewPropForNextCheck.right = layoutHookHelper5.mView.getRight();
                LayoutHookHelper layoutHookHelper6 = LayoutHookHelper.this;
                layoutHookHelper6.viewPropForNextCheck.bottom = layoutHookHelper6.mView.getBottom();
                LayoutHookHelper.this.mIsPendingTraversalComsume = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.LayoutHookHelper$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (LayoutHookHelper.DEBUG) {
                Trace.endSection();
            }
        }
    };

    public interface ViewInterface {
        void requestLayoutDelegate();
    }

    public void clearViewCheckProp() {
        this.viewPropForNextCheck = null;
    }

    public int getMeasuredSize(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public boolean getSkipMeasure() {
        return this.mSkipMeasure;
    }

    public static class GlobalLayoutChangeRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public ViewTreeObserver mOb;

        public GlobalLayoutChangeRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mOb != null) {
                boolean z = LayoutHookHelper.DEBUG;
                if (z) {
                    Trace.beginSection("JatoOptFrameLayout dispatchOnGlobalLayout");
                }
                this.mOb.dispatchOnGlobalLayout();
                this.mOb = null;
                if (z) {
                    Trace.endSection();
                }
            }
        }

        public void setCallback(ViewTreeObserver viewTreeObserver) {
            if (viewTreeObserver != null) {
                this.mOb = viewTreeObserver;
            }
        }
    }

    public static class StrictCheckViewProp {
        public int bottom;
        public int left;
        public int oldHeightSpec;
        public int oldWidthSpec;
        public int right;
        public int top;

        public StrictCheckViewProp() {
        }

        public String toString() {
            return toString(this.oldWidthSpec, this.oldHeightSpec, this.left, this.top, this.right, this.bottom);
        }

        public static String toString(int i, int i2, int i3, int i4, int i5, int i6) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StrictCheckViewProp{oldWidthSpec=");
            sb.append(i);
            sb.append(", oldHeightSpec=");
            sb.append(i2);
            sb.append(", left=");
            sb.append(i3);
            sb.append(", top=");
            sb.append(i4);
            sb.append(", right=");
            sb.append(i5);
            sb.append(", bottom=");
            sb.append(i6);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    private void postGlobalLayoutCallback() {
        if (!ViewOpt.isDispatchGlobalLayout()) {
            return;
        }
        View view = this.mView;
        GlobalLayoutChangeRunnable globalLayoutChangeRunnable = sGlobalLayoutChangeRunnable;
        TimonTransmit.android_view_View_removeCallbacks(view, globalLayoutChangeRunnable);
        globalLayoutChangeRunnable.setCallback(this.mView.getViewTreeObserver());
        TimonTransmit.android_view_View_postOnAnimation(this.mView, globalLayoutChangeRunnable);
    }

    private boolean checkHasViewRequestingLayout() throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        try {
            Object obj2 = Field_mAttachInfo.get(this.mViewThis);
            if (obj2 == null || (obj = Field_AttachInfo_mViewRequestingLayout.get(obj2)) == null) {
                return false;
            }
            if (obj == this.mViewThis) {
                return false;
            }
            return true;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.LayoutHookHelper", "checkHasViewRequestingLayout", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public void resetFlagsAfterTraversal() throws IllegalAccessException, IllegalArgumentException {
        try {
            Field_mPrivateFlags.setInt(this.mViewThis, Field_mPrivateFlags.getInt(this.mViewThis) & (~VIEW_PFLAG_LAYOUT_REQUIRED) & (~VIEW_PFLAG_FORCE_LAYOUT));
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.LayoutHookHelper", "resetFlagsAfterTraversal", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean initHook() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field field = DoubleReflector.getField(View.class, "mParent");
            Field_Parents = field;
            field.setAccessible(true);
            Field field2 = DoubleReflector.getField(View.class, "mPrivateFlags");
            Field_mPrivateFlags = field2;
            field2.setAccessible(true);
            Field field3 = DoubleReflector.getField(View.class, "mPrivateFlags3");
            Field_mPrivateFlags3 = field3;
            field3.setAccessible(true);
            Field field4 = DoubleReflector.getField(View.class, "mOldWidthMeasureSpec");
            Field_OldWidthSpec = field4;
            field4.setAccessible(true);
            Field field5 = DoubleReflector.getField(View.class, "mOldHeightMeasureSpec");
            Field_OldHeightSpec = field5;
            field5.setAccessible(true);
            Field field6 = DoubleReflector.getField(View.class, "mAttachInfo");
            Field_mAttachInfo = field6;
            field6.setAccessible(true);
            Field field7 = DoubleReflector.getField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$AttachInfo"), "mViewRequestingLayout");
            Field_AttachInfo_mViewRequestingLayout = field7;
            field7.setAccessible(true);
            Class cls = Integer.TYPE;
            Method method = DoubleReflector.getMethod(View.class, "onMeasure", cls, cls);
            Method_View_OnMeasure = method;
            method.setAccessible(true);
            Method method2 = DoubleReflector.getMethod(View.class, "onLayout", Boolean.TYPE, cls, cls, cls, cls);
            Method_View_OnLayout = method2;
            method2.setAccessible(true);
            Field field8 = DoubleReflector.getField(View.class, "PFLAG_FORCE_LAYOUT");
            Field field9 = DoubleReflector.getField(View.class, "PFLAG_LAYOUT_REQUIRED");
            Field field10 = DoubleReflector.getField(View.class, "PFLAG3_IS_LAID_OUT");
            field8.setAccessible(true);
            field9.setAccessible(true);
            field10.setAccessible(true);
            VIEW_PFLAG_FORCE_LAYOUT = field8.getInt(View.class);
            VIEW_PFLAG_LAYOUT_REQUIRED = field9.getInt(View.class);
            int i = field10.getInt(View.class);
            VIEW_PFLAG3_IS_LAID_OUT = i;
            if (VIEW_PFLAG_FORCE_LAYOUT == 4096) {
                if (VIEW_PFLAG_LAYOUT_REQUIRED == 8192 && i == 4) {
                    return true;
                }
            }
            return false;
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.LayoutHookHelper", "initHook", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.vie3.LayoutHookHelper", "initHook", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }

    public void setSkipMeasure(boolean z) {
        if (!ViewOpt.isIsStrictMode()) {
            this.mSkipMeasure = z;
        }
    }

    public boolean proxyRequestLayout(boolean z) {
        int i;
        if (!this.mIsInited) {
            this.mViewThis.requestLayoutDelegate();
            return false;
        }
        if (!this.mSkipMeasure) {
            this.mViewThis.requestLayoutDelegate();
            if (ViewOpt.isIsStrictMode()) {
                this.mStrictModeCheckRunnable.run();
                this.mIsPendingTraversalComsume = true;
            }
            return false;
        }
        UIUtils.checkRunOnUIThread();
        try {
            Object obj = Field_Parents.get(this.mViewThis);
            if (obj != null) {
                i = Field_mPrivateFlags.getInt(obj);
                if (i != 0) {
                    Field_mPrivateFlags.setInt(obj, VIEW_PFLAG_FORCE_LAYOUT | i);
                }
            } else {
                i = 0;
            }
            this.mViewThis.requestLayoutDelegate();
            if (obj == null || i == 0) {
                return false;
            }
            Field_mPrivateFlags.setInt(obj, i);
            if (z && !this.mIsPendingTraversalComsume) {
                TimonTransmit.android_view_View_postOnAnimation(this.mView, this.mUpdateChildRunnable);
                postGlobalLayoutCallback();
                this.mIsPendingTraversalComsume = true;
            }
            return true;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.LayoutHookHelper", "proxyRequestLayout", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.mViewThis.requestLayoutDelegate();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutHookHelper(String str, ViewInterface viewInterface) {
        this.viewName = "";
        if (!(viewInterface instanceof View)) {
            return;
        }
        this.viewName = str;
        this.mViewThis = viewInterface;
        this.mView = (View) viewInterface;
        this.mIsInited = IS_HOOK_INIT;
    }

    public boolean checkViewPropAvailable(int i, int i2, int i3, int i4, int i5, int i6) {
        StrictCheckViewProp strictCheckViewProp = this.viewPropForNextCheck;
        if (strictCheckViewProp == null) {
            return true;
        }
        if (i == strictCheckViewProp.oldWidthSpec && i2 == strictCheckViewProp.oldHeightSpec && i3 == strictCheckViewProp.left && i5 == strictCheckViewProp.right && i4 == strictCheckViewProp.top && i6 == strictCheckViewProp.bottom) {
            return true;
        }
        return false;
    }
}
