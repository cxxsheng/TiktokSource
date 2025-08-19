package com.ss.android.ugc.aweme.commerce_challenge_impl.view;

import X.C0XNL;
import Y.ACListenerS17S0300000_16;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.sticker.model.ChallengeGuide;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommerceChallengeGuideLayout extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    private final SmartImageView getMChallengeGuideIV() {
        return (SmartImageView) this.e.getValue();
    }

    private final View getMChallengeGuideLL() {
        return (View) this.a.getValue();
    }

    private final TextView getMChallengeGuideTV() {
        return (TextView) this.d.getValue();
    }

    private final TextView getMChallengeNameTV() {
        return (TextView) this.c.getValue();
    }

    private final View getMLineView() {
        return (View) this.b.getValue();
    }

    public final void LIZ() {
        View mLineView = getMLineView();
        if (mLineView != null) {
            mLineView.setVisibility(8);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.CommerceChallengeGuideLayout", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceChallengeGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(NewFaceStickerBean newFaceStickerBean) {
        View mChallengeGuideLL;
        SmartImageView mChallengeGuideIV;
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "newFaceStickerBean");
        ChallengeGuide challengeGuide = newFaceStickerBean.challengeGuide;
        if (challengeGuide == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            setVisibility(8);
            return;
        }
        View mChallengeGuideLL2 = getMChallengeGuideLL();
        if (mChallengeGuideLL2 != null) {
            mChallengeGuideLL2.setVisibility(0);
        }
        String profileImage = challengeGuide.getProfileImage();
        if (profileImage != null && profileImage.length() != 0 && (mChallengeGuideIV = getMChallengeGuideIV()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(profileImage);
            lightenImageRequestBuilderLoad.into(mChallengeGuideIV);
            lightenImageRequestBuilderLoad.display();
        }
        TextView mChallengeNameTV = getMChallengeNameTV();
        if (mChallengeNameTV != null) {
            String str = String.format("#%s", Arrays.copyOf(new Object[]{challengeGuide.getChallengeName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            mChallengeNameTV.setText(str);
        }
        TextView mChallengeGuideTV = getMChallengeGuideTV();
        if (mChallengeGuideTV != null) {
            mChallengeGuideTV.setText(challengeGuide.getGuideDesc());
        }
        if (!TextUtils.isEmpty(challengeGuide.getOpenUrl()) && (mChallengeGuideLL = getMChallengeGuideLL()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mChallengeGuideLL, new ACListenerS17S0300000_16(challengeGuide, newFaceStickerBean, this, 3));
        }
    }

    public final void LIZIZ(MDMusic music) {
        View mChallengeGuideLL;
        SmartImageView mChallengeGuideIV;
        Intrinsics.checkNotNullParameter(music, "music");
        ChallengeGuide challengeGuide = music.getChallengeGuide();
        if (challengeGuide == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            setVisibility(8);
            return;
        }
        setVisibility(0);
        View mChallengeGuideLL2 = getMChallengeGuideLL();
        if (mChallengeGuideLL2 != null) {
            mChallengeGuideLL2.setVisibility(0);
        }
        String profileImage = challengeGuide.getProfileImage();
        if (profileImage != null && profileImage.length() != 0 && (mChallengeGuideIV = getMChallengeGuideIV()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(profileImage);
            lightenImageRequestBuilderLoad.into(mChallengeGuideIV);
            lightenImageRequestBuilderLoad.display();
        }
        TextView mChallengeNameTV = getMChallengeNameTV();
        if (mChallengeNameTV != null) {
            String str = String.format("#%s", Arrays.copyOf(new Object[]{challengeGuide.getChallengeName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            mChallengeNameTV.setText(str);
        }
        TextView mChallengeGuideTV = getMChallengeGuideTV();
        if (mChallengeGuideTV != null) {
            mChallengeGuideTV.setText(challengeGuide.getGuideDesc());
        }
        if (!TextUtils.isEmpty(challengeGuide.getOpenUrl()) && (mChallengeGuideLL = getMChallengeGuideLL()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mChallengeGuideLL, new ACListenerS17S0300000_16(challengeGuide, music, this, 4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceChallengeGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 249));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 252));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 251));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 250));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 248));
    }
}
