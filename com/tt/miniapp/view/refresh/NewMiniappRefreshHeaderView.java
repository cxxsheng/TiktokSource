package com.tt.miniapp.view.refresh;

import X.C0XNL;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class NewMiniappRefreshHeaderView extends LinearLayout implements SwipeRefreshTrigger, SwipeTrigger {
    public Runnable animatorRunnable;
    public ImageView company;
    public ObjectAnimator companyRoate;
    public AnimatorSet loading;
    public IRefreshState mRefreshState;
    public ImageView point;
    public ObjectAnimator pointRoate;
    public AnimatorSet scaleSetBigger;
    public int size;

    public interface IRefreshState {
        void onComplete();

        void onRefresh();
    }

    public boolean com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.view.refresh.SwipeTrigger
    public void onFingerMove(int i, boolean z, boolean z2) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void initDraw() {
        doInitDraw();
    }

    @Override // com.tt.miniapp.view.refresh.SwipeTrigger
    public void onFingerRelease() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_RefreshHeaderView", "onRelease");
        }
    }

    @Override // com.tt.miniapp.view.refresh.SwipeTrigger
    public void onPageRefresh() {
        endAnimationDirectly();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_RefreshHeaderView", "onPrepare");
        }
    }

    @Override // com.tt.miniapp.view.refresh.SwipeTrigger
    public void onRefreshComplete() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_RefreshHeaderView", "onComplete");
        }
        IRefreshState iRefreshState = this.mRefreshState;
        if (iRefreshState != null) {
            iRefreshState.onComplete();
        }
    }

    @Override // com.tt.miniapp.view.refresh.SwipeRefreshTrigger
    public void onRefreshTrigger() {
        startAnimation(0);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_RefreshHeaderView", "onRefresh");
        }
        IRefreshState iRefreshState = this.mRefreshState;
        if (iRefreshState != null) {
            iRefreshState.onRefresh();
        }
    }

    @Override // com.tt.miniapp.view.refresh.SwipeTrigger
    public void onReset() {
        endAnimationDirectly();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_RefreshHeaderView", "onReset");
        }
    }

    public void pauseAnimation() {
        AnimatorSet animatorSet = this.loading;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.loading.end();
            this.loading.removeAllListeners();
            this.loading = null;
        }
    }

    private void doInitDraw() {
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22b7, this);
        this.company = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q2i);
        this.point = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q6b);
    }

    public void endAnimationDirectly() {
        pauseAnimation();
        ImageView imageView = this.point;
        if (imageView != null) {
            imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(0L).start();
            this.point.setVisibility(4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Runnable runnable;
        super.onDetachedFromWindow();
        ImageView imageView = this.company;
        if (imageView != null && (runnable = this.animatorRunnable) != null) {
            TimonTransmit.android_view_View_removeCallbacks(imageView, runnable);
        }
        AnimatorSet animatorSet = this.scaleSetBigger;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.scaleSetBigger.cancel();
        }
        AnimatorSet animatorSet2 = this.loading;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.loading.cancel();
        }
    }

    public void setRefreshState(IRefreshState iRefreshState) {
        this.mRefreshState = iRefreshState;
    }

    public void setCompanyColor(int i) {
        ImageView imageView = this.company;
        if (imageView != null) {
            imageView.setColorFilter(i);
        }
    }

    public void setPointColor(int i) {
        ImageView imageView = this.point;
        if (imageView != null) {
            imageView.setColorFilter(i);
        }
    }

    public void startAnimation(final int i) {
        if (this.company != null) {
            if (this.animatorRunnable == null) {
                this.animatorRunnable = new Runnable() { // from class: com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = NewMiniappRefreshHeaderView.this;
                        ImageView imageView = newMiniappRefreshHeaderView.company;
                        if (imageView != null) {
                            newMiniappRefreshHeaderView.size = imageView.getHeight() / 6;
                            NewMiniappRefreshHeaderView.this.point.setVisibility(0);
                            NewMiniappRefreshHeaderView newMiniappRefreshHeaderView2 = NewMiniappRefreshHeaderView.this;
                            newMiniappRefreshHeaderView2.scaleSetBigger = newMiniappRefreshHeaderView2.pointScale(newMiniappRefreshHeaderView2.point, 1.0f, newMiniappRefreshHeaderView2.size);
                            NewMiniappRefreshHeaderView.this.scaleSetBigger.setStartDelay(i);
                            NewMiniappRefreshHeaderView newMiniappRefreshHeaderView3 = NewMiniappRefreshHeaderView.this;
                            newMiniappRefreshHeaderView3.companyRoate = newMiniappRefreshHeaderView3.pointAndCompanyRoate(newMiniappRefreshHeaderView3.company);
                            NewMiniappRefreshHeaderView newMiniappRefreshHeaderView4 = NewMiniappRefreshHeaderView.this;
                            newMiniappRefreshHeaderView4.pointRoate = newMiniappRefreshHeaderView4.pointAndCompanyRoate(newMiniappRefreshHeaderView4.point);
                            NewMiniappRefreshHeaderView.this.loading = new AnimatorSet();
                            NewMiniappRefreshHeaderView newMiniappRefreshHeaderView5 = NewMiniappRefreshHeaderView.this;
                            newMiniappRefreshHeaderView5.loading.play(newMiniappRefreshHeaderView5.companyRoate).with(NewMiniappRefreshHeaderView.this.pointRoate).after(NewMiniappRefreshHeaderView.this.scaleSetBigger);
                            NewMiniappRefreshHeaderView.this.loading.start();
                        }
                    }
                };
            }
            TimonTransmit.android_view_View_post(this.company, this.animatorRunnable);
        }
    }

    public NewMiniappRefreshHeaderView(Context context) {
        super(context);
        this.size = 1;
        initDraw();
    }

    public ObjectAnimator pointAndCompanyRoate(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 120.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfFloat;
    }

    public NewMiniappRefreshHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.size = 1;
        initDraw();
    }

    public static boolean com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NewMiniappRefreshHeaderView newMiniappRefreshHeaderView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(newMiniappRefreshHeaderView.com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, newMiniappRefreshHeaderView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.ref.NewMiniappRefreshHeaderView", "com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NewMiniappRefreshHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.size = 1;
        initDraw();
    }

    public AnimatorSet pointScale(View view, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f, f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(500L);
        return animatorSet;
    }
}
