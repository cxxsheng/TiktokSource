package com.luna.biz.playing.lyric.longlyrics.trackinfo;

import X.AbstractC1363360lTP;
import X.AbstractC2194381Anh;
import X.C1098904Bk;
import X.C2194581Ao1;
import X.C2194621Ao5;
import X.C2196261Aqj;
import X.C2196821Ard;
import X.C2198441AuF;
import X.C510070Jsg;
import X.InterfaceC1363350lTO;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.CustomMarqueeView;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TrackInfoDelegate extends AbstractC1363360lTP<C2196261Aqj> {
    public final InterfaceC1363350lTO LIZLLL;
    public final TrackPlayable LJ;
    public LinearLayout LJFF;
    public AsyncImageView LJI;
    public CustomMarqueeView LJII;
    public TextView LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<C2196821Ard> mutableLiveData;
        C2196261Aqj c2196261Aqj = (C2196261Aqj) this.LIZJ;
        if (c2196261Aqj != null && (mutableLiveData = c2196261Aqj.c) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData, new ALambdaS930S0100000_46(this, 71));
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZ() {
        C2194581Ao1 current;
        TrackPlayable trackPlayableLIZIZ;
        Track track;
        Track track2;
        C2196261Aqj c2196261Aqj = (C2196261Aqj) this.LIZJ;
        if (c2196261Aqj != null) {
            InterfaceC1363350lTO interfaceC1363350lTO = this.LIZLLL;
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = null;
            if (interfaceC1363350lTO != null) {
                abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL();
            }
            TrackPlayable trackPlayable = this.LJ;
            if (trackPlayable != null && (track2 = trackPlayable.getTrack()) != null) {
                c2196261Aqj.Yk1(track2);
            } else {
                if (abstractC2194381AnhLJLLLL == null || (current = abstractC2194381AnhLJLLLL.getCurrent()) == null || (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) == null || (track = trackPlayableLIZIZ.getTrack()) == null) {
                    return;
                }
                c2196261Aqj.Yk1(track);
            }
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tmj);
        this.LJFF = linearLayout;
        AsyncImageView asyncImageView = null;
        if (linearLayout != null) {
            int i = C2198441AuF.LIZ(this.LIZIZ).a;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = i;
            }
            linearLayout.requestLayout();
        }
        LinearLayout linearLayout2 = this.LJFF;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS43S0100000_6(this, 360));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tmk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.setMarginStart(C1098904Bk.LIZIZ(12));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tm0);
        if (viewStub != null) {
            View viewInflate = viewStub.inflate();
            if (viewInflate instanceof AsyncImageView) {
                asyncImageView = (AsyncImageView) viewInflate;
            }
            this.LJI = asyncImageView;
        }
        this.LJII = (CustomMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tl4);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tmn);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackInfoDelegate(MDBaseFragment hostFragment, InterfaceC1363350lTO interfaceC1363350lTO, TrackPlayable trackPlayable) {
        super(C2196261Aqj.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.LIZLLL = interfaceC1363350lTO;
        this.LJ = trackPlayable;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(146));
    }
}
