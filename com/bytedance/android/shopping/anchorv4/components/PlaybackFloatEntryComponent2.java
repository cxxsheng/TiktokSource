package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC333690Cvs;
import X.C322980Ceb;
import X.C331740Csj;
import X.C363000E4x;
import X.InterfaceC327380Clh;
import X.InterfaceC329810Cpc;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.legacy.DragRelativeLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlaybackFloatEntryComponent2 extends AbstractC333690Cvs implements InterfaceC327380Clh {
    public final PdContext c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final Function0<Boolean> f;
    public AnchorV4PlaybackArea g;
    public C322980Ceb h;

    @Override // X.InterfaceC327380Clh
    public final InterfaceC329810Cpc LJFF() {
        return null;
    }

    @Override // X.InterfaceC327380Clh
    public final AnchorV4PlaybackArea LJIIIIZZ() {
        return this.g;
    }

    @Override // X.InterfaceC327380Clh
    public final void LIZIZ(float f) {
        AnchorV4PlaybackArea anchorV4PlaybackArea = this.g;
        if (anchorV4PlaybackArea != null) {
            anchorV4PlaybackArea.LJ(f);
        }
    }

    @Override // X.InterfaceC327380Clh
    public final void onScrolled(int i) {
        AnchorV4PlaybackArea anchorV4PlaybackArea = this.g;
        if (anchorV4PlaybackArea != null) {
            anchorV4PlaybackArea.LIZLLL(i);
        }
    }

    public PlaybackFloatEntryComponent2(PdContext pdContext) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(pdContext, "pdContext");
        this.c = pdContext;
        C331740Csj c331740Csj = pdContext.LJFF;
        if (c331740Csj != null) {
            frameLayout = c331740Csj.LJIIL;
        } else {
            frameLayout = null;
        }
        this.d = frameLayout;
        this.e = c331740Csj != null ? c331740Csj.LJIILIIL : null;
        this.f = new ALambdaS838S0100000_7(this, 289);
    }

    public final void LJJJZ(PlayBackEntryVO playBackEntryVO) {
        FrameLayout frameLayout;
        if (!playBackEntryVO.isShowLiveIcon() && this.c.LIZ()) {
            frameLayout = this.d;
        } else {
            frameLayout = this.e;
        }
        int i = 0;
        AttributeSet attributeSet = null;
        if (playBackEntryVO.enablePlayBackEntryDraggable()) {
            if (frameLayout != null && (!(C363000E4x.LIZJ(0, frameLayout) instanceof DragRelativeLayout))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(frameLayout);
                frameLayout.addView(PluginResourcesKt.inflate(this.c.LIZ, R.layout.__res_0x7f0d33fd, null, false), 0);
                this.g = (AnchorV4PlaybackArea) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.thw);
                return;
            }
            return;
        }
        if (this.g == null) {
            AnchorV4PlaybackArea anchorV4PlaybackArea = new AnchorV4PlaybackArea(this.c.LIZ, attributeSet, 6, i);
            anchorV4PlaybackArea.setVisibility(8);
            this.g = anchorV4PlaybackArea;
        }
        if (frameLayout == null || !(!(C363000E4x.LIZJ(0, frameLayout) instanceof AnchorV4PlaybackArea))) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(frameLayout);
        AnchorV4PlaybackArea anchorV4PlaybackArea2 = this.g;
        if (anchorV4PlaybackArea2 == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        frameLayout.addView(anchorV4PlaybackArea2, layoutParams);
    }

    @Override // X.InterfaceC327380Clh
    public final void LJIIIZ(PlayBackEntryVO playBackEntryVO, AnchorV4VM anchorV4VM) {
        V4NativeParams nativeParams;
        Integer initState;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (playBackEntryVO != null && !playBackEntryVO.isFromCache()) {
            boolean z = false;
            if (this.f.invoke().booleanValue() && (initState = playBackEntryVO.getInitState()) != null && initState.intValue() == 2) {
                playBackEntryVO.setInitState(0);
            }
            AnchorV4Param anchorV4Param = anchorV4VM.e;
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFromLive()) {
                z = true;
            }
            playBackEntryVO.setFromLive(z);
            try {
                LJJJZ(playBackEntryVO);
                this.h = new C322980Ceb(anchorV4VM, playBackEntryVO, this.g);
                AnchorV4PlaybackArea anchorV4PlaybackArea = this.g;
                if (anchorV4PlaybackArea != null) {
                    anchorV4PlaybackArea.LIZ(playBackEntryVO, this.h, this.f, anchorV4VM);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.pla149", "biplbacent1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }
}
