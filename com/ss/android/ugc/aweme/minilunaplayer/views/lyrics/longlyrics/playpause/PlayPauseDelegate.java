package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.playpause;

import X.AbstractC1363360lTP;
import X.C1098904Bk;
import X.C1228700hyD;
import X.C1363340lTN;
import X.C510070Jsg;
import X.InterfaceC1363350lTO;
import Y.ACListenerS66S0100000_29;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PlayPauseDelegate extends AbstractC1363360lTP<C1363340lTN> {
    public final InterfaceC1363350lTO LIZLLL;
    public FrameLayout LJ;
    public ImageView LJFF;

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<Boolean> mutableLiveData;
        C1363340lTN c1363340lTN = (C1363340lTN) this.LIZJ;
        if (c1363340lTN != null && (mutableLiveData = c1363340lTN.c) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData, new ALambdaS913S0100000_29(this, 454));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    @Override // X.AbstractC1363360lTP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r3 = this;
            T extends X.0lTQ r2 = r3.LIZJ
            X.0lTN r2 = (X.C1363340lTN) r2
            if (r2 == 0) goto L31
            X.0lTO r0 = r3.LIZLLL
            if (r0 == 0) goto L34
            X.1Anh r1 = r0.LJLLLL()
        Le:
            r2.e = r1
            if (r1 == 0) goto L17
            X.0hhx r0 = r2.d
            r1.LJIJ(r0)
        L17:
            X.1Anh r0 = r2.e
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r0.LIZ()
            if (r0 == 0) goto L32
            boolean r1 = r0.isPlayingState()
            r0 = 1
            if (r1 != r0) goto L32
        L28:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r2.c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.postValue(r0)
        L31:
            return
        L32:
            r0 = 0
            goto L28
        L34:
            r1 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.playpause.PlayPauseDelegate.LIZ():void");
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) {
        FrameLayout frameLayout;
        C1228700hyD c1228700hyD;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tm1);
        if (viewStub != null) {
            View viewInflate = viewStub.inflate();
            ImageView imageView = null;
            if (viewInflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewInflate;
            } else {
                frameLayout = null;
            }
            this.LJ = frameLayout;
            if (frameLayout != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.tlk);
            }
            this.LJFF = imageView;
            FrameLayout frameLayout2 = this.LJ;
            if (frameLayout2 != null) {
                int iLIZIZ = C1098904Bk.LIZIZ(20);
                Object tag = frameLayout2.getTag(R.id.tmg);
                if (!(tag instanceof C1228700hyD) || (c1228700hyD = (C1228700hyD) tag) == null) {
                    c1228700hyD = new C1228700hyD(frameLayout2);
                    frameLayout2.setTag(R.id.tmg, c1228700hyD);
                }
                c1228700hyD.LIZIZ = iLIZIZ;
                c1228700hyD.LIZJ = iLIZIZ;
                c1228700hyD.LIZLLL = iLIZIZ;
                c1228700hyD.LJ = iLIZIZ;
                c1228700hyD.LIZ();
            }
            FrameLayout frameLayout3 = this.LJ;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS66S0100000_29(this, 37));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayPauseDelegate(MDBaseFragment hostFragment, InterfaceC1363350lTO interfaceC1363350lTO) {
        super(C1363340lTN.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.LIZLLL = interfaceC1363350lTO;
    }
}
