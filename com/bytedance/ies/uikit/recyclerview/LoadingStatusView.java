package com.bytedance.ies.uikit.recyclerview;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes52.dex */
public class LoadingStatusView extends FrameLayout {
    public final String TAG;
    public int mStatus;
    public List<View> mStatusViews;

    public boolean com_bytedance_ies_uikit_recyclerview_LoadingStatusView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_recyclerview_LoadingStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void showEmpty() {
        setStatus(1);
    }

    public void showError() {
        setStatus(2);
    }

    public void showLoading() {
        setStatus(0);
    }

    public boolean isReset() {
        if (this.mStatus == -1) {
            return true;
        }
        return false;
    }

    public static class Builder {
        public Context mContext;
        public View mEmptyView;
        public View mErrorView;
        public View mLoadingView;

        private CircularProgressView createProgressView() {
            return (CircularProgressView) LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d22b1, (ViewGroup) null);
        }

        public Builder setEmptyView(View view) {
            this.mEmptyView = view;
            return this;
        }

        public Builder setErrorView(View view) {
            this.mErrorView = view;
            return this;
        }

        public Builder setLoadingView(View view) {
            this.mLoadingView = view;
            return this;
        }

        public Builder(Context context) {
            if (context != null) {
                this.mContext = context;
                return;
            }
            throw new IllegalArgumentException("LoadingStatusView.Builder:Context can not be null");
        }

        public Builder setLoadingText(int i) {
            setLoadingView(createDefaultView(i));
            return this;
        }

        public static Builder createDefaultBuilder(Context context) {
            Builder builder = new Builder(context);
            builder.setEmptyText(R.string.__res_0x7f115412);
            builder.setLoadingText(R.string.__res_0x7f115414);
            builder.setErrorText(R.string.__res_0x7f115413, null);
            return builder;
        }

        private View createDefaultView(int i) {
            TextView textView = (TextView) LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d22b2, (ViewGroup) null);
            textView.setText(i);
            return textView;
        }

        public Builder setEmptyText(int i) {
            TextView textView = (TextView) LayoutInflater.from(this.mContext).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
            textView.setText(i);
            setEmptyView(textView);
            return this;
        }

        public Builder setUseProgressBar(int i) {
            CircularProgressView circularProgressViewCreateProgressView = createProgressView();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.height = i;
            layoutParams.width = i;
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circularProgressViewCreateProgressView, layoutParams);
            setLoadingView(circularProgressViewCreateProgressView);
            return this;
        }

        public Builder setErrorText(int i, View.OnClickListener onClickListener) {
            View viewCreateDefaultView = createDefaultView(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreateDefaultView, onClickListener);
            setErrorView(viewCreateDefaultView);
            return this;
        }
    }

    public void reset() {
        int i = this.mStatus;
        if (i == -1) {
            return;
        }
        this.mStatusViews.get(i).setVisibility(4);
        this.mStatus = -1;
    }

    public LoadingStatusView(Context context) {
        this(context, null);
    }

    private void setStatus(int i) {
        int i2 = this.mStatus;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            this.mStatusViews.get(i2).setVisibility(4);
        }
        if (this.mStatusViews.get(i) == null) {
            return;
        }
        this.mStatusViews.get(i).setVisibility(0);
        this.mStatus = i;
    }

    public void setBuilder(Builder builder) {
        if (builder == null) {
            builder = Builder.createDefaultBuilder(getContext());
        }
        this.mStatusViews.clear();
        this.mStatusViews.add(builder.mLoadingView);
        this.mStatusViews.add(builder.mEmptyView);
        this.mStatusViews.add(builder.mErrorView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i = 0; i < this.mStatusViews.size(); i++) {
            View view = this.mStatusViews.get(i);
            if (view != null) {
                view.setVisibility(4);
                if (view.getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
                }
                addView(view);
            }
        }
    }

    public LoadingStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_bytedance_ies_uikit_recyclerview_LoadingStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LoadingStatusView loadingStatusView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(loadingStatusView.com_bytedance_ies_uikit_recyclerview_LoadingStatusView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, loadingStatusView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.rec8.LoadingStatusView", "com_bytedance_ies_uikit_recyclerview_LoadingStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LoadingStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "LoadingStatusView";
        this.mStatusViews = new ArrayList(3);
        this.mStatus = -1;
        setBuilder(null);
    }
}
