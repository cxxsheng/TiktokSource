package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C05I4;
import X.C0MYU;
import X.C1751100vYn;
import X.InterpolatorC827910WTa;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS193S0100000_6;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ExTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class VoiceToTextCellUI extends StubCellUI<VoiceToTextState> {
    public C1751100vYn audioHelper;
    public ImageView voiceToTextIv;
    public ExTextView voiceToTextTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._40t_res_0x7f0ac8e0;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d17cb;
    }

    private final void hideAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.removeAllUpdateListeners();
        InterpolatorC827910WTa interpolatorC827910WTa = C0MYU.LIZ;
        valueAnimatorOfFloat.setInterpolator(C0MYU.LIZ);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS193S0100000_6(this, 11));
        valueAnimatorOfFloat.removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0MYT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                animation.end();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View mMyView = this.a.getMMyView();
                if (mMyView != null) {
                    ViewExtensionKt.LJFF(mMyView);
                }
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        FrameLayout.LayoutParams layoutParams;
        this.voiceToTextTv = (ExTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._40s_res_0x7f0ac8df);
        this.voiceToTextIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._40r_res_0x7f0ac8de);
        if (ABIMExperienceOptPart1.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = getMMyView().getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.topMargin = ZoomUtils.LJ(context, 8.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMMyView(), layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((VoiceToTextState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(VoiceToTextState state, int i, List<? extends Object> payloads) {
        Message msg;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (this.audioHelper == null) {
            this.audioHelper = (C1751100vYn) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "audio_helper");
        }
        C1751100vYn c1751100vYn = this.audioHelper;
        if (c1751100vYn != null && c1751100vYn.LIZJ(state.getMsg()) && (msg = state.getMsg()) != null && !msg.isSelf()) {
            inflate();
            View mMyView = getMMyView();
            if (mMyView != null) {
                ViewExtensionKt.LJI(mMyView);
            }
            ExTextView exTextView = this.voiceToTextTv;
            if (exTextView != null) {
                exTextView.setScaleX(1.0f);
            }
            ExTextView exTextView2 = this.voiceToTextTv;
            if (exTextView2 != null) {
                exTextView2.setScaleY(1.0f);
            }
            ExTextView exTextView3 = this.voiceToTextTv;
            if (exTextView3 != null) {
                exTextView3.setAlpha(1.0f);
            }
            Integer bgRes = state.getBgRes();
            if (bgRes != null) {
                int iIntValue = bgRes.intValue();
                if (iIntValue == 0) {
                    View mMyView2 = getMMyView();
                    if (mMyView2 != null) {
                        mMyView2.setBackgroundResource(0);
                    }
                } else {
                    View mMyView3 = getMMyView();
                    if (mMyView3 != null) {
                        mMyView3.setBackgroundResource(iIntValue);
                    }
                }
            }
            Drawable ivDrawable = state.getIvDrawable();
            if (ivDrawable != null && (imageView = this.voiceToTextIv) != null) {
                imageView.setBackground(ivDrawable);
            }
        } else if (state.getHideAnim()) {
            View mMyView4 = getMMyView();
            if (mMyView4 != null && mMyView4.getVisibility() == 0) {
                hideAnimation();
            }
        } else {
            View mMyView5 = getMMyView();
            if (mMyView5 != null) {
                ViewExtensionKt.LJFF(mMyView5);
            }
        }
        ExTextView exTextView4 = this.voiceToTextTv;
        if (exTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView4, new ACListenerS43S0100000_6(this, 496));
        }
    }
}
