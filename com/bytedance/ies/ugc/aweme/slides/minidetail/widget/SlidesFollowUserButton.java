package com.bytedance.ies.ugc.aweme.slides.minidetail.widget;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.InterfaceC1382030lxW;
import X.ViewOnClickListenerC303160Bnj;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SlidesFollowUserButton extends FrameLayout implements InterfaceC1382030lxW {
    public int a;
    public final TextView b;

    public final TextView getTextView() {
        return this.b;
    }

    public final int getTheme() {
        return this.a;
    }

    private final int getMFollowedTextColorResId() {
        if (this.a != 1) {
            return R.color.TextPrimary;
        }
        return R.color.__res_0x7f06157b;
    }

    private final int getMUnFollowedBackgroundResId() {
        if (this.a == 2) {
            return R.drawable.__res_0x7f085be6;
        }
        return R.drawable.__res_0x7f085be0;
    }

    private final int getMUnFollowedTextColorResId() {
        if (this.a == 2) {
            return R.color.__res_0x7f060156;
        }
        return R.color.ConstTextInverse;
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        Activity activity = ViewUtils.getActivity(this);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (ComponentActivity) activity;
    }

    private final int getMFollowedBackgroundResId() {
        int i = this.a;
        if (i != 1) {
            if (i != 2) {
                return R.drawable.__res_0x7f085be1;
            }
            return R.drawable.__res_0x7f085be2;
        }
        return R.drawable.__res_0x7f084bc0;
    }

    public final void setTheme(int i) {
        this.a = i;
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) throws Resources.NotFoundException {
        LJIIIZ(i, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.sli.min42.w.SlidesFollowUserButton", "com_bytedance_ies_ugc_aweme_slides_minidetail_widget_SlidesFollowUserButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, X.InterfaceC1382030lxW
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener viewOnClickListenerC303160Bnj;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC303160Bnj = new C0E4J(this, onClickListener);
        } else {
            viewOnClickListenerC303160Bnj = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC303160Bnj = new OnClickListenerDelegate(this, viewOnClickListenerC303160Bnj);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC303160Bnj = new AdViewOnClickDelegate(viewOnClickListenerC303160Bnj);
        } else {
            if (viewOnClickListenerC303160Bnj != null) {
            }
            super.setOnClickListener(viewOnClickListenerC303160Bnj);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, onClickListener);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC303160Bnj = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC303160Bnj);
        }
        super.setOnClickListener(viewOnClickListenerC303160Bnj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, onClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesFollowUserButton(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d352b, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ch_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        setBackground(ContextCompat.getDrawable(context, getMUnFollowedBackgroundResId()));
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        CharSequence text;
        int mFollowedTextColorResId;
        int mFollowedBackgroundResId;
        int i3;
        setVisibility(0);
        int i4 = R.string.__res_0x7f1125b7;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Resources resources = getResources();
                        if (i2 == 1) {
                            i3 = R.string.__res_0x7f1174ff;
                        } else {
                            i3 = R.string.__res_0x7f11314f;
                        }
                        text = resources.getText(i3);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        mFollowedTextColorResId = getMUnFollowedTextColorResId();
                        mFollowedBackgroundResId = getMUnFollowedBackgroundResId();
                    } else {
                        text = getResources().getText(R.string.__res_0x7f113291);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        mFollowedTextColorResId = getMFollowedTextColorResId();
                        mFollowedBackgroundResId = getMFollowedBackgroundResId();
                    }
                } else {
                    setVisibility(8);
                    return;
                }
            } else {
                text = getResources().getText(R.string.__res_0x7f1125b7);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                mFollowedTextColorResId = getMFollowedTextColorResId();
                mFollowedBackgroundResId = getMFollowedBackgroundResId();
            }
        } else {
            Resources resources2 = getResources();
            if (i2 != 1) {
                i4 = R.string.__res_0x7f1132a2;
            }
            text = resources2.getText(i4);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            mFollowedTextColorResId = getMFollowedTextColorResId();
            mFollowedBackgroundResId = getMFollowedBackgroundResId();
        }
        this.b.setText(text);
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), mFollowedTextColorResId));
        setBackground(ContextCompat.getDrawable(getContext(), mFollowedBackgroundResId));
    }
}
