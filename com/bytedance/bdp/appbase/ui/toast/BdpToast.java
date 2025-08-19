package com.bytedance.bdp.appbase.ui.toast;

import X.C1CES;
import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class BdpToast {
    public static String TOAST_ICON_TYPE_FAIL = "fail";
    public static String TOAST_ICON_TYPE_LOADING = "loading";
    public static String TOAST_ICON_TYPE_SUCCESS = "success";
    public boolean hasMask;
    public boolean isCanceled;
    public boolean isShow;
    public WeakReference<Activity> mActivityRef;
    public C1CES mCallback;
    public ViewGroup mContainerView;
    public long mDuration;
    public AlphaAnimation mFadeOutAnimation;
    public int mGravity;
    public Handler mHandler;
    public final Runnable mHideAnimationRunnable;
    public final Runnable mHideRunnable;
    public long mTimeStart;
    public long mToBackTimeStart;
    public long mToFrontTimeStart;
    public IToastView mToastView;
    public final List<Long> mTimeSpanToMinus = new ArrayList();
    public boolean mAlreadyReported = false;
    public String mContextId = "";

    public void setAlreadyReported() {
        this.mAlreadyReported = true;
    }

    public ViewGroup getContainerView() {
        return this.mContainerView;
    }

    public String getContextId() {
        return this.mContextId;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public boolean getHasMask() {
        return this.hasMask;
    }

    public IToastView getToastView() {
        return this.mToastView;
    }

    public boolean isAlreadyReported() {
        return this.mAlreadyReported;
    }

    public void showLoading() {
        this.mToastView.showLoading();
    }

    public String getTitle() {
        IToastView iToastView = this.mToastView;
        if (iToastView != null) {
            return iToastView.getText();
        }
        return "";
    }

    public void onBackground() {
        if (this.isShow && !this.mAlreadyReported) {
            this.mToBackTimeStart = System.currentTimeMillis();
        }
    }

    public void cancel() {
        this.isCanceled = true;
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mHandler.sendEmptyMessage(0);
        C1CES c1ces = this.mCallback;
        if (c1ces != null) {
            c1ces.LIZ(this);
        }
    }

    public int hashCode() {
        if (getContainerView() != null) {
            return getContainerView().hashCode();
        }
        return super.hashCode();
    }

    public boolean isBackground() {
        if (this.isShow && !this.mAlreadyReported && this.mToBackTimeStart > 0) {
            return true;
        }
        return false;
    }

    public boolean isShowing() {
        IToastView iToastView = this.mToastView;
        if (iToastView != null && iToastView.getView() != null && this.mToastView.getView().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void show() {
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mHandler.sendEmptyMessage(1);
        C1CES c1ces = this.mCallback;
        if (c1ces != null) {
            c1ces.LIZIZ(this);
        }
    }

    public void onForeground() {
        if (this.isShow && !this.mAlreadyReported) {
            this.mToFrontTimeStart = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("front = ");
            sb.append(this.mToFrontTimeStart);
            sb.append(" back = ");
            sb.append(this.mToBackTimeStart);
            BdpLogger.d("ToastManager", StringBuilderCache.release(sb));
            long jMax = this.mToFrontTimeStart - Math.max(this.mToBackTimeStart, this.mTimeStart);
            if (jMax > 0) {
                this.mTimeSpanToMinus.add(Long.valueOf(jMax));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("back span = ");
                sb2.append(jMax);
                BdpLogger.d("ToastManager", StringBuilderCache.release(sb2));
            }
            this.mToFrontTimeStart = 0L;
            this.mToBackTimeStart = 0L;
        }
    }

    public void startAnimation() {
        if (!this.isShow && !this.isCanceled) {
            this.isShow = true;
            this.mTimeStart = System.currentTimeMillis();
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.mFadeOutAnimation = alphaAnimation;
            alphaAnimation.setDuration(200L);
            this.mToastView.getView().setVisibility(0);
            this.mHandler.postDelayed(this.mHideAnimationRunnable, getDuration() - 200);
            this.mHandler.postDelayed(this.mHideRunnable, getDuration());
        }
    }

    public long[] getToastDuration() {
        if (this.mTimeStart > 0 && isShowing()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.mTimeStart;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toast came to background, duration = ");
            sb.append(j);
            BdpLogger.d("ToastManager", StringBuilderCache.release(sb));
            long j2 = this.mToBackTimeStart;
            if (j2 != 0 && this.mToFrontTimeStart == 0) {
                long jMax = jCurrentTimeMillis - Math.max(j2, this.mTimeStart);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("toast invisible time is ");
                sb2.append(jMax);
                BdpLogger.d("ToastManager", StringBuilderCache.release(sb2));
                j -= jMax;
            }
            Iterator<Long> it = this.mTimeSpanToMinus.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
            BdpLogger.d("ToastManager", String.format("totalTime = %s, timeToMinus = %s", Long.valueOf(j), Long.valueOf(jLongValue)));
            if (j > jLongValue) {
                return new long[]{0, j - jLongValue};
            }
            this.mTimeSpanToMinus.clear();
            return new long[]{-1, 0};
        }
        return new long[]{-1, 0};
    }

    public void setContainerView(ViewGroup viewGroup) {
        this.mContainerView = viewGroup;
    }

    public void setContextId(String str) {
        this.mContextId = str;
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public void setHasMask(boolean z) {
        this.hasMask = z;
    }

    public void setLifecycleCallback(C1CES c1ces) {
        this.mCallback = c1ces;
    }

    public void setIcon(Drawable drawable) {
        this.mToastView.setIcon(drawable);
    }

    public void setText(CharSequence charSequence) {
        this.mToastView.setText(charSequence);
    }

    public void setDuration(long j) {
        if (j == 0) {
            this.mDuration = 2000L;
        } else {
            this.mDuration = j;
        }
    }

    public static ViewGroup getContainerView(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
                return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
        }
        return (ViewGroup) activity.findViewById(R.id.content);
    }

    public void setIcon(int i) {
        Activity activity = this.mActivityRef.get();
        if (activity != null) {
            setIcon(activity.getResources().getDrawable(i));
        }
    }

    public void setText(int i) {
        Activity activity = this.mActivityRef.get();
        if (activity != null) {
            setText(activity.getText(i));
        }
    }

    public void setIcon(Bitmap bitmap) {
        Activity activity = this.mActivityRef.get();
        if (activity != null) {
            setIcon(new BitmapDrawable(activity.getResources(), bitmap));
        }
    }

    public void setIcon(String str) {
        if (TextUtils.equals(str, TOAST_ICON_TYPE_SUCCESS)) {
            setIcon(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0809c6);
            return;
        }
        if (TextUtils.equals(str, TOAST_ICON_TYPE_LOADING)) {
            showLoading();
        } else if (TextUtils.equals(str, TOAST_ICON_TYPE_FAIL)) {
            setIcon(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0809c4);
        } else {
            setIcon((Drawable) null);
        }
    }

    public BdpToast(Activity activity, IToastView iToastView) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1CEM
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                Activity activity2;
                View view;
                C1CES c1ces;
                int i = message.what;
                if (i == 0) {
                    UIUtils.removeParentView(this.r.mToastView.getView());
                    BdpToast bdpToast = this.r;
                    if (!bdpToast.isCanceled && (c1ces = bdpToast.mCallback) != null) {
                        c1ces.LIZ(bdpToast);
                    }
                    this.r.isShow = false;
                    return;
                }
                if (i != 1) {
                    return;
                }
                BdpToast bdpToast2 = this.r;
                if (bdpToast2.isCanceled || (activity2 = bdpToast2.mActivityRef.get()) == null || (view = this.r.mToastView.getView()) == null) {
                    return;
                }
                UIUtils.removeParentView(view);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                int i2 = this.r.mGravity;
                if (i2 == 0) {
                    DisplayMetrics displayMetrics = activity2.getResources().getDisplayMetrics();
                    layoutParams.gravity = 81;
                    layoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 80.0f, displayMetrics);
                } else {
                    layoutParams.gravity = i2;
                }
                ViewGroup containerView = this.r.mContainerView;
                if (containerView == null) {
                    containerView = BdpToast.getContainerView(activity2);
                    while (containerView != null && (containerView.getParent() instanceof ViewGroup)) {
                        containerView = (ViewGroup) containerView.getParent();
                    }
                    this.r.mContainerView = containerView;
                    if (containerView == null) {
                        return;
                    }
                }
                containerView.addView(view, layoutParams);
                this.r.startAnimation();
            }
        };
        QmiHandler.setName2(transmitHandler, "BdpToast_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mHideRunnable = new Runnable() { // from class: X.1CEP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.mHandler.sendEmptyMessage(0);
            }
        };
        this.mHideAnimationRunnable = new Runnable() { // from class: X.1CEO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpToast bdpToast = this.a;
                if (bdpToast.isShow) {
                    bdpToast.mToastView.getView().startAnimation(this.a.mFadeOutAnimation);
                }
            }
        };
        this.mActivityRef = new WeakReference<>(activity);
        this.mToastView = iToastView;
    }
}
