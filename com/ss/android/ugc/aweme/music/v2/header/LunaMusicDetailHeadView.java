package com.ss.android.ugc.aweme.music.v2.header;

import X.C06RF;
import X.C0UN7;
import X.C633002Sf;
import X.InterfaceC1334110kiE;
import X.InterfaceC1337480knf;
import X.InterfaceC1337610kns;
import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle;
import com.ss.android.ugc.aweme.music.detail.ViewType;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LunaMusicDetailHeadView implements InterfaceC1337610kns {
    public final ViewGroup LIZ;
    public final FragmentActivity LIZIZ;
    public final MusicDetailFragmentData LIZJ;
    public final MusicDetailHeaderPageData LIZLLL;
    public C06RF LJ;
    public final LinearLayout LJFF;
    public final CheckableImageView LJI;
    public final DmtTextView LJII;
    public final LinearLayout LJIIIIZZ;
    public final DmtTextView LJIIIZ;
    public final ImageView LJIIJ;
    public final FrameLayout LJIIJJI;
    public final LunaMusicDetailHeadMainMusicView LJIIL;
    public final InterfaceC1337480knf LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final MusicInterestViewModel LJIIZILJ;

    @Override // X.InterfaceC1337610kns
    public final void LIZ() {
        LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.LJIIL;
        if (lunaMusicDetailHeadMainMusicView != null) {
            ImageView imageView = lunaMusicDetailHeadMainMusicView.k;
            if (imageView != null) {
                imageView.clearAnimation();
                imageView.setImageResource(R.drawable.__res_0x7f082955);
                imageView.setContentDescription("暂停");
            }
            ViewGroup viewGroup = lunaMusicDetailHeadMainMusicView.x;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 379));
            }
            if (MusicDetailPageStyleOptimized.LIZ() && lunaMusicDetailHeadMainMusicView.E) {
                View view = lunaMusicDetailHeadMainMusicView.A;
                if (view != null) {
                    view.setContentDescription("暂停");
                }
                lunaMusicDetailHeadMainMusicView.LJIIIZ(true);
                View view2 = lunaMusicDetailHeadMainMusicView.A;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 380));
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout = lunaMusicDetailHeadMainMusicView.g;
            if (constraintLayout == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 381));
        }
    }

    @Override // X.InterfaceC1337610kns
    public final void LIZLLL() {
        LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.LJIIL;
        if (lunaMusicDetailHeadMainMusicView != null) {
            ImageView imageView = lunaMusicDetailHeadMainMusicView.k;
            if (imageView != null) {
                imageView.clearAnimation();
                imageView.setImageResource(R.drawable.__res_0x7f082954);
                imageView.setContentDescription("播放");
            }
            ViewGroup viewGroup = lunaMusicDetailHeadMainMusicView.x;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 382));
            }
            if (MusicDetailPageStyleOptimized.LIZ() && lunaMusicDetailHeadMainMusicView.E) {
                View view = lunaMusicDetailHeadMainMusicView.A;
                if (view != null) {
                    view.setContentDescription("播放");
                }
                lunaMusicDetailHeadMainMusicView.LJIIIZ(false);
                View view2 = lunaMusicDetailHeadMainMusicView.A;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 383));
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout = lunaMusicDetailHeadMainMusicView.g;
            if (constraintLayout == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 384));
        }
    }

    @Override // X.InterfaceC1337610kns
    public final void LJFF() {
        LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.LJIIL;
        if (lunaMusicDetailHeadMainMusicView != null) {
            ImageView imageView = lunaMusicDetailHeadMainMusicView.k;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f082953);
                imageView.startAnimation(AnimationUtils.loadAnimation(imageView.getContext(), R.anim.__res_0x7f01002e));
                imageView.setContentDescription("加载中");
            }
            ViewGroup viewGroup = lunaMusicDetailHeadMainMusicView.x;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 376));
            }
            if (MusicDetailPageStyleOptimized.LIZ() && lunaMusicDetailHeadMainMusicView.E) {
                View view = lunaMusicDetailHeadMainMusicView.A;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 377));
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout = lunaMusicDetailHeadMainMusicView.g;
            if (constraintLayout == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS41S0100000_3(lunaMusicDetailHeadMainMusicView, 378));
        }
    }

    public final void LJIIIIZZ(MusicDetailHeadPresenter musicDetailHeadPresenter) {
        LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.LJIIL;
        if (lunaMusicDetailHeadMainMusicView != null) {
            lunaMusicDetailHeadMainMusicView.c = musicDetailHeadPresenter;
        }
        InterfaceC1337480knf interfaceC1337480knf = this.LJIILIIL;
        if (interfaceC1337480knf != null) {
            interfaceC1337480knf.LIZJ(musicDetailHeadPresenter);
        }
        this.LJ = musicDetailHeadPresenter;
    }

    @Override // X.InterfaceC1337610kns
    public final View LIZIZ(ViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0UN7.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return this.LJIIJJI;
        }
        return this.LJFF;
    }

    public final void LJIIIZ(MDMusic mDMusic) {
        LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.LJIIL;
        if (lunaMusicDetailHeadMainMusicView != null) {
            IPadCommonServiceDelegate.INSTANCE.LJIIIIZZ(new ALambdaS553S0200000_28(lunaMusicDetailHeadMainMusicView, mDMusic, 55));
        }
    }

    public final void LJII(boolean z) {
        String str;
        int i;
        String str2;
        LinearLayout linearLayout = this.LJFF;
        if (linearLayout != null) {
            if (z) {
                str2 = this.LJIILLIIL;
            } else {
                str2 = this.LJIILL;
            }
            linearLayout.setContentDescription(str2);
        }
        CheckableImageView checkableImageView = this.LJI;
        if (checkableImageView != null) {
            Lazy lazy = MusicMultiCardStyle.LIZ;
            if (MusicMultiCardStyle.LIZLLL(this.LIZJ)) {
                if (z) {
                    i = R.drawable.__res_0x7f08294d;
                } else {
                    i = R.drawable.__res_0x7f08294c;
                }
            } else if (z) {
                i = R.drawable.__res_0x7f084949;
            } else {
                i = R.drawable.__res_0x7f084948;
            }
            checkableImageView.setImageResource(i);
        }
        DmtTextView dmtTextView = this.LJII;
        if (dmtTextView != null) {
            if (z) {
                str = this.LJIILLIIL;
            } else {
                str = this.LJIILL;
            }
            dmtTextView.setText(str);
        }
    }

    @Override // X.InterfaceC1337610kns
    public final void LJ(final boolean z, boolean z2) {
        if (z2) {
            CheckableImageView checkableImageView = this.LJI;
            if (checkableImageView != null) {
                checkableImageView.LJI();
                checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kng
                    @Override // X.InterfaceC1334110kiE
                    public final void onAnimationEnd() {
                    }

                    @Override // X.InterfaceC1334110kiE
                    public final void onStateChange(int i) {
                        this.LIZ.LJII(z);
                    }
                });
                return;
            }
            return;
        }
        LJII(z);
    }

    @Override // X.InterfaceC1337610kns
    public final void LIZJ(long j, long j2) {
        LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.LJIIL;
        if (lunaMusicDetailHeadMainMusicView != null) {
            DuxTextView duxTextView = lunaMusicDetailHeadMainMusicView.l;
            if (duxTextView != null) {
                duxTextView.setText(C633002Sf.LIZIZ((int) ((j - j2) / 1000)));
            }
            DuxTextView duxTextView2 = lunaMusicDetailHeadMainMusicView.l;
            if (duxTextView2 != null) {
                duxTextView2.setContentDescription(C633002Sf.LIZJ((int) ((j - j2) / 1000)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:401:0x062c  */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.widget.LinearLayout$LayoutParams] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.music.model.IMusicDetail r18, final boolean r19) {
        /*
            Method dump skipped, instructions count: 1636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadView.LJI(com.ss.android.ugc.aweme.music.model.IMusicDetail, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LunaMusicDetailHeadView(android.view.ViewGroup r10, androidx.fragment.app.FragmentActivity r11, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r12, com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData r13, androidx.lifecycle.ViewModelProvider r14) {
        /*
            Method dump skipped, instructions count: 1319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadView.<init>(android.view.ViewGroup, androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData, com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData, androidx.lifecycle.ViewModelProvider):void");
    }
}
