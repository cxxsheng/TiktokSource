package com.bytedance.ies.uikit.toast;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes22.dex */
public class CustomToast {
    public float mActionCurrentY;
    public float mActionDownY;
    public View mContentView;
    public Context mContext;
    public int mDefaultLayoutId;
    public AnimatorSet mHideAnimatorSet;
    public int mIcon;
    public ImageView mImageView;
    public boolean mIsDismissing;
    public boolean mIsLightMode;
    public boolean mIsShowing;
    public int mLastLayoutId;
    public View mLastToast;
    public WindowManager.LayoutParams mLayoutParams;
    public int[] mMargin;
    public boolean mOnPause;
    public boolean mScalable;
    public AnimatorSet mScaleLargeAnimatorSet;
    public AnimatorSet mScaleSmallAnimatorSet;
    public AnimatorSet mShowAnimatorSet;
    public int mStartAnimHeight;
    public boolean mSwipeToDismiss;
    public String mText;
    public TextView mTextView;
    public ViewGroup mViewGroup;
    public WindowManager mWindowManager;
    public int mGravity = 49;
    public long mDuration = 2500;

    /* renamed from: com_bytedance_ies_uikit_toast_CustomToast_-1931447178_android_view_WindowManager_removeView, reason: not valid java name */
    public static void m432x5b2ea54c(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public static void com_bytedance_ies_uikit_toast_CustomToast_695377129_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    public static void com_bytedance_ies_uikit_toast_CustomToast_695377129_android_view_WindowManager_removeView(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public void onPause() {
        this.mOnPause = true;
    }

    public void onResume() {
        this.mOnPause = false;
    }

    public Context getContext() {
        return this.mContext;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public String getToastMessage() {
        return this.mText;
    }

    public boolean isDismissing() {
        return this.mIsDismissing;
    }

    public void onStop() {
        onDestroyed();
    }

    public View getContentView() {
        View view = this.mContentView;
        if (view == null) {
            return this.mViewGroup;
        }
        return view;
    }

    public boolean isShowing() {
        View view = this.mContentView;
        if (view != null && view.isShown()) {
            return true;
        }
        return false;
    }

    public boolean isToastRelease() {
        if (this.mContext != null && !this.mOnPause) {
            return false;
        }
        return true;
    }

    public void onDestroyed() {
        dismiss();
        this.mContentView.clearAnimation();
        this.mContext = null;
        CustomToastHandler.getInstance().remove(this);
    }

    public void dismiss() {
        if (!this.mIsShowing) {
            return;
        }
        ViewGroup viewGroup = this.mViewGroup;
        if (viewGroup != null && viewGroup.getParent() != null) {
            m432x5b2ea54c(this.mWindowManager, this.mViewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mViewGroup, this.mContentView);
        }
        this.mIsShowing = false;
    }

    public AnimatorSet getHideAnimatorSet() {
        if (this.mHideAnimatorSet == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.mHideAnimatorSet = animatorSet;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.mViewGroup, "translationY", 0.0f, -this.mStartAnimHeight), ObjectAnimator.ofFloat(this.mViewGroup, "alpha", 1.0f, 0.0f));
            this.mHideAnimatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            this.mHideAnimatorSet.setDuration(320L);
        }
        return this.mHideAnimatorSet;
    }

    public AnimatorSet getShowAnimatorSet() {
        if (this.mShowAnimatorSet == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.mShowAnimatorSet = animatorSet;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.mViewGroup, "translationY", -this.mStartAnimHeight, 0.0f), ObjectAnimator.ofFloat(this.mViewGroup, "alpha", 0.0f, 1.0f));
            this.mShowAnimatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            this.mShowAnimatorSet.setDuration(320L);
        }
        return this.mShowAnimatorSet;
    }

    public void show() {
        if (isToastRelease()) {
            return;
        }
        if (this.mTextView != null && !StringUtils.isEmpty(this.mText)) {
            this.mTextView.setText(this.mText);
        }
        this.mIsShowing = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mViewGroup);
        if (this.mContentView.getParent() == null) {
            this.mViewGroup.addView(this.mContentView);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.mContentView.getParent(), this.mContentView);
            this.mViewGroup.addView(this.mContentView);
        }
        if (this.mLayoutParams == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 262280, -2);
            layoutParams.flags = 262280;
            int i = this.mGravity;
            layoutParams.gravity = i;
            if (i == 48) {
                layoutParams.y = this.mMargin[0];
            }
            this.mLayoutParams = layoutParams;
        }
        this.mWindowManager = (WindowManager) this.mContext.getSystemService("window");
        if (this.mViewGroup.getParent() != null) {
            com_bytedance_ies_uikit_toast_CustomToast_695377129_android_view_WindowManager_removeView(this.mWindowManager, this.mViewGroup);
        }
        try {
            com_bytedance_ies_uikit_toast_CustomToast_695377129_android_view_WindowManager_addView(this.mWindowManager, this.mViewGroup, this.mLayoutParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.toa.CustomToast", "s", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setDismissing(boolean z) {
        this.mIsDismissing = z;
    }

    public CustomToast setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public CustomToast setGravity(int i) {
        this.mGravity = i;
        return this;
    }

    public CustomToast setLightMode(boolean z) {
        this.mIsLightMode = z;
        return this;
    }

    public CustomToast setScalable(boolean z) {
        this.mScalable = z;
        return this;
    }

    public CustomToast setSwipeToDismiss(boolean z) {
        this.mSwipeToDismiss = z;
        return this;
    }

    public CustomToast setMarginBottom(int i) {
        this.mMargin[1] = i;
        return this;
    }

    public CustomToast setMarginLeft(int i) {
        this.mMargin[3] = i;
        return this;
    }

    public CustomToast setMarginRight(int i) {
        this.mMargin[2] = i;
        return this;
    }

    public CustomToast setMarginTop(int i) {
        this.mMargin[0] = i;
        return this;
    }

    public CustomToast(Context context) {
        init(context, null);
    }

    public void showToast(String str) {
        this.mContentView = inflateContentView(-1);
        initView(str, -1);
        CustomToastHandler.getInstance().add(this);
    }

    private View inflateContentView(int i) throws Throwable {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        if (i == this.mLastLayoutId) {
            return this.mLastToast;
        }
        if (i == -1 && (i = this.mDefaultLayoutId) <= 0) {
            if (this.mIsLightMode) {
                i = R.layout.__res_0x7f0d0ad0;
            } else {
                i = R.layout.__res_0x7f0d0acf;
            }
        }
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this.mViewGroup, false);
            this.mLastToast = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.mLastLayoutId = i;
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.toa.CustomToast", "inflateContentView", "android/view/InflateException", ProfileManager.VERSION);
            if (this.mLastToast == null) {
                this.mLastToast = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0acf, this.mViewGroup, false);
            }
            this.mLastLayoutId = R.layout.__res_0x7f0d0acf;
            return this.mLastToast;
        }
    }

    public void setShowAndHideAnimatorSet(AnimatorSet animatorSet, AnimatorSet animatorSet2) {
        this.mShowAnimatorSet = animatorSet;
        this.mHideAnimatorSet = animatorSet2;
    }

    public CustomToast(Context context, View view) {
        init(context, view);
    }

    public CustomToast(Context context, int i) {
        this.mDefaultLayoutId = i;
        init(context, null);
    }

    public void showToast(String str, int i) {
        this.mContentView = inflateContentView(-1);
        initView(str, i);
        CustomToastHandler.getInstance().add(this);
    }

    private void init(Context context, View view) {
        this.mContext = context;
        this.mMargin = new int[4];
        if (isToastRelease()) {
            return;
        }
        this.mViewGroup = new FrameLayout(this.mContext);
        this.mStartAnimHeight = (int) context.getResources().getDimension(R.dimen.__res_0x7f070abb);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mViewGroup, new View.OnTouchListener() { // from class: com.bytedance.ies.uikit.toast.CustomToast.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3) {
                                CustomToast customToast = CustomToast.this;
                                customToast.startScaleAnimation(customToast.mScaleSmallAnimatorSet, 0.98f, 1.0f);
                                return false;
                            }
                            return false;
                        }
                        CustomToast.this.mActionCurrentY = motionEvent.getY();
                        return false;
                    }
                    CustomToast customToast2 = CustomToast.this;
                    customToast2.startScaleAnimation(customToast2.mScaleSmallAnimatorSet, 0.98f, 1.0f);
                    CustomToast customToast3 = CustomToast.this;
                    if (!customToast3.mSwipeToDismiss) {
                        return false;
                    }
                    float f = customToast3.mActionCurrentY;
                    float f2 = customToast3.mActionDownY;
                    if (f - f2 >= 0.0f || Math.abs(f - f2) <= 20.0f) {
                        return false;
                    }
                    CustomToastHandler.getInstance().hideToast(CustomToast.this);
                    return false;
                }
                CustomToast.this.mActionDownY = motionEvent.getY();
                CustomToast customToast4 = CustomToast.this;
                customToast4.startScaleAnimation(customToast4.mScaleLargeAnimatorSet, 1.0f, 0.98f);
                return false;
            }
        });
        if (view != null) {
            this.mContentView = view;
        }
    }

    private void initView(String str, int i) {
        if (isToastRelease()) {
            return;
        }
        this.mText = str;
        View view = this.mContentView;
        if (view != null) {
            this.mTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text);
            this.mImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mContentView, R.id.icon);
        }
        ImageView imageView = this.mImageView;
        if (imageView != null && i == -1) {
            imageView.setVisibility(8);
        }
        this.mContentView.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
    }

    public void showToast(int i, IViewInflatedListener iViewInflatedListener) throws Throwable {
        View viewInflateContentView = inflateContentView(i);
        this.mContentView = viewInflateContentView;
        if (iViewInflatedListener != null) {
            iViewInflatedListener.onViewInflated(viewInflateContentView);
        }
        initView("", -1);
        CustomToastHandler.getInstance().add(this);
    }

    public void startScaleAnimation(AnimatorSet animatorSet, float f, float f2) {
        if (!this.mScalable) {
            return;
        }
        if (animatorSet == null) {
            if (this.mContentView != null) {
                animatorSet = new AnimatorSet();
                animatorSet.play(ObjectAnimator.ofFloat(this.mViewGroup, "scaleX", f, f2)).with(ObjectAnimator.ofFloat(this.mViewGroup, "scaleY", f, f2));
                animatorSet.setDuration(80L);
            } else {
                return;
            }
        }
        animatorSet.start();
    }

    public CustomToast setMargin(int i, int i2, int i3, int i4) {
        int[] iArr = this.mMargin;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
        return this;
    }
}
