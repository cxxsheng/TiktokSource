package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import X.C2234501CQz;
import X.C579840Mhv;
import X.C579850Mhw;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.dsp.ImAbDspMusicViewHolderOptExp;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicPlayStatusCellUI extends AbsCellUI<MusicPlayStatusState> {
    public LinearLayout playStatusContainer;
    public RemoteImageView playStatusView;
    public AnimationImageView playingLottie;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.rtu;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!ImAbDspMusicViewHolderOptExp.LIZ()) {
            AnimationImageView animationImageView = this.playingLottie;
            if (animationImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
                animationImageView = null;
            }
            animationImageView.cancelAnimation();
        }
    }

    private final void onBindOptState(MusicPlayStatusState musicPlayStatusState) {
        int i;
        PlaybackState playState = musicPlayStatusState.getPlayState();
        if (playState == null) {
            i = -1;
        } else {
            i = C579850Mhw.LIZ[playState.ordinal()];
        }
        RemoteImageView remoteImageView = null;
        if (i != 1) {
            if (i != 2) {
                RemoteImageView remoteImageView2 = this.playStatusView;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
                    remoteImageView2 = null;
                }
                remoteImageView2.setBackgroundResource(R.drawable.im_share_music_dsp_play_icon2);
                RemoteImageView remoteImageView3 = this.playStatusView;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
                } else {
                    remoteImageView = remoteImageView3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(musicPlayStatusState, 2646));
                return;
            }
            RemoteImageView remoteImageView4 = this.playStatusView;
            if (remoteImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
                remoteImageView4 = null;
            }
            remoteImageView4.setBackgroundResource(R.drawable.im_share_music_dsp_play_icon2);
            RemoteImageView remoteImageView5 = this.playStatusView;
            if (remoteImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
            } else {
                remoteImageView = remoteImageView5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(musicPlayStatusState, 2645));
            return;
        }
        RemoteImageView remoteImageView6 = this.playStatusView;
        if (remoteImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
            remoteImageView6 = null;
        }
        remoteImageView6.setBackgroundResource(R.drawable.im_share_music_dsp_pause_icon);
        RemoteImageView remoteImageView7 = this.playStatusView;
        if (remoteImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
        } else {
            remoteImageView = remoteImageView7;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(musicPlayStatusState, 2644));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.base.ui.RemoteImageView] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rtv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.playStatusView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AnimationImageView animationImageView = null;
        if (!ImAbDspMusicViewHolderOptExp.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rty);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            AnimationImageView animationImageView2 = (AnimationImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.playingLottie = animationImageView2;
            if (animationImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
                animationImageView2 = null;
            }
            animationImageView2.setAnimation(C579840Mhv.T4);
            AnimationImageView animationImageView3 = this.playingLottie;
            if (animationImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
            } else {
                animationImageView = animationImageView3;
            }
            animationImageView.setRepeatCount(-1);
            return;
        }
        ?? r0 = this.playStatusView;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
        } else {
            animationImageView = r0;
        }
        animationImageView.setBackgroundResource(R.drawable.im_share_music_dsp_play_icon2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.ss.android.ugc.aweme.base.ui.RemoteImageView] */
    private final void onBindLottieState(MusicPlayStatusState musicPlayStatusState) {
        int i;
        PlaybackState playState = musicPlayStatusState.getPlayState();
        if (playState == null) {
            i = -1;
        } else {
            i = C579850Mhw.LIZ[playState.ordinal()];
        }
        AnimationImageView animationImageView = null;
        if (i != 1) {
            if (i != 2) {
                AnimationImageView animationImageView2 = this.playingLottie;
                if (animationImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
                    animationImageView2 = null;
                }
                animationImageView2.cancelAnimation();
                AnimationImageView animationImageView3 = this.playingLottie;
                if (animationImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
                    animationImageView3 = null;
                }
                ViewExtensionKt.LJFF(animationImageView3);
                ?? r0 = this.playStatusView;
                if (r0 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
                } else {
                    animationImageView = r0;
                }
                ViewExtensionKt.LJI(animationImageView);
                return;
            }
            RemoteImageView remoteImageView = this.playStatusView;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
                remoteImageView = null;
            }
            ViewExtensionKt.LJFF(remoteImageView);
            AnimationImageView animationImageView4 = this.playingLottie;
            if (animationImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
                animationImageView4 = null;
            }
            ViewExtensionKt.LJI(animationImageView4);
            AnimationImageView animationImageView5 = this.playingLottie;
            if (animationImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
            } else {
                animationImageView = animationImageView5;
            }
            animationImageView.pauseAnimation();
            return;
        }
        RemoteImageView remoteImageView2 = this.playStatusView;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
            remoteImageView2 = null;
        }
        ViewExtensionKt.LJFF(remoteImageView2);
        AnimationImageView animationImageView6 = this.playingLottie;
        if (animationImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
            animationImageView6 = null;
        }
        ViewExtensionKt.LJI(animationImageView6);
        AnimationImageView animationImageView7 = this.playingLottie;
        if (animationImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
            animationImageView7 = null;
        }
        animationImageView7.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMHolderContext().getContext(), R.color.TextPrimary));
        AnimationImageView animationImageView8 = this.playingLottie;
        if (animationImageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playingLottie");
        } else {
            animationImageView = animationImageView8;
        }
        animationImageView.playAnimation();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d171e, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewLIZIZ;
        this.playStatusContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MusicPlayStatusState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MusicPlayStatusState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LinearLayout linearLayout = null;
        if (state.getShow()) {
            LinearLayout linearLayout2 = this.playStatusContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playStatusContainer");
            } else {
                linearLayout = linearLayout2;
            }
            ViewExtensionKt.LJI(linearLayout);
            if (ImAbDspMusicViewHolderOptExp.LIZ()) {
                onBindOptState(state);
                return;
            } else {
                onBindLottieState(state);
                return;
            }
        }
        LinearLayout linearLayout3 = this.playStatusContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusContainer");
        } else {
            linearLayout = linearLayout3;
        }
        ViewExtensionKt.LJFF(linearLayout);
    }
}
