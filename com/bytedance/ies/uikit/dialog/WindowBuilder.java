package com.bytedance.ies.uikit.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.Animation;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes35.dex */
public abstract class WindowBuilder implements View.OnKeyListener, View.OnTouchListener, DialogInterface, WeakHandler.IHandler {
    public WeakReference<View> mAttachView;
    public boolean mBackDisable;
    public boolean mBlockDismiss;
    public boolean mCancelable;
    public WeakReference<Context> mContextRef;
    public boolean mCreated;
    public WeakHandler mHandler;
    public final boolean mNoToken;
    public DialogInterface.OnCancelListener mOnCancelListener;
    public DialogInterface.OnDismissListener mOnDismissListener;
    public DialogInterface.OnKeyListener mOnKeyListener;
    public DialogInterface.OnShowListener mOnShowListener;
    public Runnable mPendingShowRunnable;
    public ViewGroup mRootView;
    public IBinder mToken;
    public WindowBase mWindowBase;

    public abstract ViewGroup getRootView();

    public abstract WindowBase getWindowBase();

    public boolean onBackPressed() {
        return false;
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDismissEvent(int i) {
    }

    public void requestBlockDismiss() {
        this.mBlockDismiss = true;
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        close();
    }

    public WindowBuilder() {
        this((View) null);
    }

    public void close() {
        close(-1);
    }

    public boolean isShowing() {
        return this.mWindowBase.isShowing();
    }

    public void onShow() {
        this.mHandler.sendEmptyMessage(69);
    }

    public void show() {
        show(0, 0);
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        this.mHandler.sendEmptyMessage(68);
        close();
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public WindowManager getWindowManager() {
        WindowBase windowBase = this.mWindowBase;
        if (windowBase != null) {
            return windowBase.getWindowManager();
        }
        return null;
    }

    public void onPreShow() {
        if (!this.mCreated) {
            dispatchOnCreate(null);
        }
    }

    private void initBuilder() {
        WindowBase windowBase = getWindowBase();
        this.mWindowBase = windowBase;
        if (windowBase != null) {
            ViewGroup rootView = getRootView();
            this.mRootView = rootView;
            if (rootView != null) {
                rootView.setFocusableInTouchMode(true);
                this.mRootView.setOnKeyListener(this);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mRootView, this);
                return;
            }
            throw new NullPointerException("getRootView() can't return null");
        }
        throw new NullPointerException("getWindowBase() can't return null");
    }

    public void setBackDisable(boolean z) {
        this.mBackDisable = z;
    }

    public void setCancelable(boolean z) {
        this.mCancelable = z;
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.mCancelable = z;
    }

    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.mOnKeyListener = onKeyListener;
    }

    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.mOnShowListener = onShowListener;
    }

    public View findViewById(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, i);
    }

    public WindowBuilder(Activity activity) {
        this(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
    }

    public static void closeSelf(WindowBuilder windowBuilder) {
        if (windowBuilder != null && windowBuilder.isShowing()) {
            windowBuilder.close();
        }
    }

    public void dispatchDismissEvent(int i) {
        this.mHandler.sendEmptyMessage(67);
        onDismissEvent(i);
    }

    public void dispatchOnCreate(Bundle bundle) {
        if (!this.mCreated) {
            onCreate(bundle);
            this.mCreated = true;
        }
    }

    public void update(WindowManager.LayoutParams layoutParams) {
        this.mWindowBase.update(layoutParams);
    }

    public void close(int i) {
        dispatchDismissEvent(i);
        if (!this.mBlockDismiss) {
            this.mWindowBase.remove();
        } else {
            this.mBlockDismiss = false;
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        switch (message.what) {
            case 67:
                DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                    break;
                }
                break;
            case 68:
                DialogInterface.OnCancelListener onCancelListener = this.mOnCancelListener;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(this);
                    break;
                }
                break;
            case 69:
                DialogInterface.OnShowListener onShowListener = this.mOnShowListener;
                if (onShowListener != null) {
                    onShowListener.onShow(this);
                    break;
                }
                break;
        }
    }

    public WindowBuilder(View view) {
        boolean z;
        IBinder windowToken;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "WindowBuilder_<init>_mHandler");
        this.mHandler = weakHandler;
        if (view == null) {
            z = true;
        } else {
            z = false;
        }
        this.mNoToken = z;
        if (z) {
            windowToken = null;
        } else {
            windowToken = view.getWindowToken();
        }
        this.mToken = windowToken;
        if (windowToken == null && !z) {
            this.mAttachView = new WeakReference<>(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.ies.uikit.dialog.WindowBuilder.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View view2 = WindowBuilder.this.mAttachView.get();
                    if (view2 == null) {
                        return;
                    }
                    WindowBuilder.this.mAttachView.clear();
                    WindowBuilder.this.mAttachView = null;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(view2.getViewTreeObserver(), this);
                    WindowBuilder windowBuilder = WindowBuilder.this;
                    if (windowBuilder.mToken == null) {
                        windowBuilder.mToken = view2.getWindowToken();
                    }
                    WindowBuilder windowBuilder2 = WindowBuilder.this;
                    if (windowBuilder2.mToken != null && windowBuilder2.mPendingShowRunnable != null) {
                        if (!windowBuilder2.isShowing()) {
                            WindowBuilder.this.mPendingShowRunnable.run();
                        }
                        WindowBuilder.this.mPendingShowRunnable = null;
                    }
                }
            });
        } else {
            if (view != null) {
            }
            initBuilder();
        }
        this.mContextRef = new WeakReference<>(view.getContext());
        initBuilder();
    }

    public void update(int i, int i2) {
        this.mWindowBase.update(i, i2);
    }

    public void setFlags(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.mWindowBase.getLayoutParams();
        layoutParams.flags = (i & i2) | (layoutParams.flags & (~i2));
    }

    public void startAnimation(int i, Animation animation) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, i).startAnimation(animation);
    }

    public void show(final int i, final int i2) {
        if (!this.mNoToken && this.mToken == null) {
            this.mPendingShowRunnable = new Runnable() { // from class: com.bytedance.ies.uikit.dialog.WindowBuilder.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WindowBuilder.this.onPreShow();
                    WindowBuilder windowBuilder = WindowBuilder.this;
                    windowBuilder.mWindowBase.show(windowBuilder.mRootView, i, i2, windowBuilder.mToken);
                    WindowBuilder.this.onShow();
                }
            };
            return;
        }
        onPreShow();
        this.mWindowBase.show(this.mRootView, i, i2, this.mToken);
        onShow();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.mCancelable) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0 && (x < 0 || x >= this.mRootView.getWidth() || y < 0 || y >= this.mRootView.getHeight())) {
            close(-3);
            return true;
        }
        if (motionEvent.getAction() != 4) {
            return false;
        }
        close(-3);
        return true;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.mBackDisable) {
            return false;
        }
        DialogInterface.OnKeyListener onKeyListener = this.mOnKeyListener;
        if (onKeyListener != null && onKeyListener.onKey(this, i, keyEvent)) {
            return true;
        }
        if (i != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        if (!onBackPressed()) {
            close(-2);
        }
        return true;
    }
}
