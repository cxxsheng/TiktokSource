package com.bytedance.ies.uikit.dialog;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes35.dex */
public abstract class WindowBase {
    public Context mContext;
    public long mLastShowTime;
    public WindowManager.LayoutParams mLayoutParams;
    public boolean mShow;
    public View mView;
    public WindowManager mWindowManager;

    public static void com_bytedance_ies_uikit_dialog_WindowBase_189057202_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    public abstract WindowManager.LayoutParams initLayoutParams();

    public WindowManager.LayoutParams getLayoutParams() {
        return this.mLayoutParams;
    }

    public WindowManager getWindowManager() {
        return this.mWindowManager;
    }

    public boolean isShowing() {
        return this.mShow;
    }

    private boolean checkInterval() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastShowTime < 20) {
            return true;
        }
        this.mLastShowTime = jCurrentTimeMillis;
        return false;
    }

    public void remove() {
        WindowManager windowManager;
        View view;
        if (this.mShow && !checkInterval() && (windowManager = this.mWindowManager) != null && (view = this.mView) != null) {
            try {
                windowManager.removeViewImmediate(view);
                this.mShow = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.di.win1", "rem", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public WindowBase(Context context) {
        this.mContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParamsInitLayoutParams = initLayoutParams();
        this.mLayoutParams = layoutParamsInitLayoutParams;
        if (layoutParamsInitLayoutParams != null) {
        } else {
            throw new NullPointerException("initLayoutParams() can't return null");
        }
    }

    public void update(WindowManager.LayoutParams layoutParams) {
        WindowManager windowManager;
        View view;
        if (this.mShow && (windowManager = this.mWindowManager) != null && (view = this.mView) != null) {
            try {
                this.mLayoutParams = layoutParams;
                windowManager.updateViewLayout(view, layoutParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.di.win1", "u", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void show(View view, IBinder iBinder) {
        show(view, 0, 0, iBinder);
    }

    public void update(int i, int i2) {
        WindowManager windowManager;
        View view;
        if (this.mShow && (windowManager = this.mWindowManager) != null && (view = this.mView) != null) {
            try {
                WindowManager.LayoutParams layoutParams = this.mLayoutParams;
                layoutParams.x = i;
                layoutParams.y = i2;
                windowManager.updateViewLayout(view, layoutParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.di.win1", "u", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void show(View view, int i, int i2, IBinder iBinder) {
        if (this.mShow || checkInterval()) {
            return;
        }
        this.mView = view;
        WindowManager windowManager = this.mWindowManager;
        if (windowManager != null && view != null) {
            if (iBinder != null) {
                try {
                    this.mLayoutParams.token = iBinder;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.uik.di.win1", "s", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            WindowManager.LayoutParams layoutParams = this.mLayoutParams;
            layoutParams.x = i;
            layoutParams.y = i2;
            com_bytedance_ies_uikit_dialog_WindowBase_189057202_android_view_WindowManager_addView(windowManager, view, layoutParams);
            this.mShow = true;
        }
    }
}
