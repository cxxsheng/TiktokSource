package com.bytedance.common.jato.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* loaded from: classes46.dex */
public class ViewUtils {
    public static volatile int inited = -1;
    public static Field mAnimationHost;
    public static Field mNativeRenderNode;
    public static Field mOwningView;
    public static Field mView;
    public static Field renderNode;

    public static String getRenderNodeClassName() {
        if (checkInit()) {
            return renderNode.getType().getName();
        }
        return null;
    }

    public static boolean checkInit() {
        int i;
        if (inited == -1) {
            synchronized (ViewUtils.class) {
                if (inited == -1) {
                    if (init()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    inited = i;
                }
            }
        }
        if (inited != 1) {
            return false;
        }
        return true;
    }

    public static boolean init() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = View.class.getDeclaredField("mRenderNode");
            renderNode = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = renderNode.getType().getDeclaredField("mNativeRenderNode");
            mNativeRenderNode = declaredField2;
            declaredField2.setAccessible(true);
            if (Build.VERSION.SDK_INT < 29) {
                Field declaredField3 = renderNode.getType().getDeclaredField("mOwningView");
                mOwningView = declaredField3;
                declaredField3.setAccessible(true);
                return true;
            }
            Field declaredField4 = renderNode.getType().getDeclaredField("mAnimationHost");
            mAnimationHost = declaredField4;
            declaredField4.setAccessible(true);
            Field declaredField5 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewAnimationHostBridge").getDeclaredField("mView");
            mView = declaredField5;
            declaredField5.setAccessible(true);
            return true;
        } catch (ClassNotFoundException | NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.ViewUtils", "in", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            return false;
        }
    }

    public static int getAllChildrenViewCount(Fragment fragment) {
        if (fragment == null) {
            return 0;
        }
        return getAllChildrenViewCount(fragment.getView());
    }

    public static Activity getViewActivityContext(View view) {
        return getActivityContext(view.getContext());
    }

    public static int getAllChildrenViewCount(Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return 0;
        }
        return getAllChildrenViewCount(window.peekDecorView());
    }

    public static Activity getActivityContext(Context context) {
        Context baseContext;
        if (context != null && !(context instanceof Application)) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if ((context instanceof ContextWrapper) && (baseContext = ((ContextWrapper) context).getBaseContext()) != context && baseContext != null) {
                return getActivityContext(baseContext);
            }
        }
        return null;
    }

    public static int getAllChildrenViewCount(View view) {
        int i = 0;
        if (view == null) {
            return 0;
        }
        if (!(view instanceof ViewGroup)) {
            return 1;
        }
        int allChildrenViewCount = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i < viewGroup.getChildCount()) {
                allChildrenViewCount += getAllChildrenViewCount(viewGroup.getChildAt(i));
                i++;
            } else {
                return allChildrenViewCount + 1;
            }
        }
    }

    public static long getRenderNodePtr(View view) {
        if (view != null && checkInit()) {
            try {
                Object obj = renderNode.get(view);
                if (obj != null) {
                    return mNativeRenderNode.getLong(obj);
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.ViewUtils", "getRenderNodePtr", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        return 0L;
    }

    public static View getViewFromRenderNode(Object obj) throws IllegalAccessException, IllegalArgumentException {
        if (obj != null && checkInit()) {
            try {
                if (Build.VERSION.SDK_INT < 29) {
                    return (View) mOwningView.get(obj);
                }
                Object obj2 = mAnimationHost.get(obj);
                if (obj2 != null) {
                    return (View) mView.get(obj2);
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.ViewUtils", "getViewFromRenderNode", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
