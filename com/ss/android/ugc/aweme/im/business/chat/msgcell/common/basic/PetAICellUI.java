package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C555440Ljf;
import X.C831780WdJ;
import X.InterpolatorC827910WTa;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgQuickReplyBtnUrl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class PetAICellUI extends StubCellUI<PetAIAtState> {
    public View btnLayout;
    public AnimatorSet hideAnimatorSet;
    public RemoteImageView iconView;
    public AnimatorSet showAnimatorSet;

    private final void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.e5k;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1bbf;
    }

    public final View getBtnLayout() {
        return this.btnLayout;
    }

    public final AnimatorSet getHideAnimatorSet() {
        return this.hideAnimatorSet;
    }

    public final RemoteImageView getIconView() {
        return this.iconView;
    }

    public final AnimatorSet getShowAnimatorSet() {
        return this.showAnimatorSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Message getCurrentMessage() {
        PetAIAtState petAIAtState = (PetAIAtState) getMState();
        if (petAIAtState != null) {
            return petAIAtState.getMessage();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        boolean z;
        View mMyView = getMMyView();
        this.btnLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id.k_0_res_0x7f0a4cd1);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id.v1__res_0x7f0a9042);
        String str = (String) IMPetAIMsgQuickReplyBtnUrl.LIZ.getValue();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mMyView.getContext(), R.color.TextPrimary);
                RemoteImageView remoteImageView = this.iconView;
                if (remoteImageView != null) {
                    remoteImageView.setImageDrawable(C831780WdJ.LIZ(mMyView.getContext(), R.drawable.im_ic_petai_quick_at, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                }
            } else {
                RemoteImageView remoteImageView2 = this.iconView;
                if (remoteImageView2 != null) {
                    remoteImageView2.setImageResource(R.drawable.im_ic_petai_quick_at);
                }
            }
        } else {
            C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
            c555440Ljf.LIZ.LIZLLL = str;
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(mMyView.getContext(), R.drawable.im_ic_petai_quick_at);
            c555440Ljf.LIZ("cause_PetAICellUI");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mMyView.getContext(), R.color.TextPrimary);
                RemoteImageView remoteImageView3 = this.iconView;
                if (remoteImageView3 != null) {
                    remoteImageView3.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, PorterDuff.Mode.SRC_IN));
                }
            }
        }
        View view = this.btnLayout;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2402));
        }
    }

    public final void setBtnLayout(View view) {
        this.btnLayout = view;
    }

    public final void setHideAnimatorSet(AnimatorSet animatorSet) {
        this.hideAnimatorSet = animatorSet;
    }

    public final void setIconView(RemoteImageView remoteImageView) {
        this.iconView = remoteImageView;
    }

    public final void setShowAnimatorSet(AnimatorSet animatorSet) {
        this.showAnimatorSet = animatorSet;
    }

    private final void showBtn(boolean z) {
        boolean zIsWallpaperFinalSet;
        performShow(z);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            zIsWallpaperFinalSet = cellInteractLIZ.isWallpaperFinalSet();
        } else {
            zIsWallpaperFinalSet = false;
        }
        adaptWallpaperBg(zIsWallpaperFinalSet);
    }

    public final void setVisibility(int i) {
        if (getMMyView().getVisibility() != i) {
            getMMyView().setVisibility(i);
        }
        if (i == 8) {
            getMMyView().clearAnimation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptWallpaperBg(boolean z) {
        Integer commonBgRes;
        Integer wallPaperBgRes;
        View view = this.btnLayout;
        if (view != null) {
            Drawable drawable = null;
            if (z) {
                PetAIAtState petAIAtState = (PetAIAtState) getMState();
                if (petAIAtState != null && (wallPaperBgRes = petAIAtState.getWallPaperBgRes()) != null) {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), wallPaperBgRes.intValue());
                }
            } else {
                PetAIAtState petAIAtState2 = (PetAIAtState) getMState();
                if (petAIAtState2 != null && (commonBgRes = petAIAtState2.getCommonBgRes()) != null) {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), commonBgRes.intValue());
                }
            }
            view.setBackground(drawable);
        }
    }

    private final void hide(boolean z) {
        AnimatorSet animatorSet;
        if (getMMyView().getVisibility() == 8) {
            return;
        }
        AnimatorSet animatorSet2 = this.showAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.showAnimatorSet) != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet3 = this.hideAnimatorSet;
        if (animatorSet3 != null && animatorSet3.isRunning()) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d));
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 22));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Mju
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.setVisibility(8);
                }
            });
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(valueAnimatorOfFloat);
            this.hideAnimatorSet = animatorSet4;
            animatorSet4.start();
            return;
        }
        setVisibility(8);
    }

    private final void performShow(boolean z) {
        AnimatorSet animatorSet;
        if (getMMyView().getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet2 = this.hideAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.hideAnimatorSet) != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet3 = this.showAnimatorSet;
        if (animatorSet3 != null && animatorSet3.isRunning()) {
            setVisibility(0);
            return;
        }
        onShow();
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d));
            valueAnimatorOfFloat.setDuration(200L);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Mjv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 23));
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(valueAnimatorOfFloat);
            animatorSet4.setStartDelay(250L);
            this.showAnimatorSet = animatorSet4;
            animatorSet4.start();
            return;
        }
        getMMyView().setAlpha(1.0f);
        getMMyView().setScaleX(1.0f);
        getMMyView().setScaleY(1.0f);
        setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((PetAIAtState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(PetAIAtState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            showBtn(false);
        } else {
            hide(false);
        }
    }
}
