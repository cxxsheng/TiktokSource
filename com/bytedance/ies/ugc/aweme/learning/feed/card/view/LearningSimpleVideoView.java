package com.bytedance.ies.ugc.aweme.learning.feed.card.view;

import X.AbstractC20184013rX;
import X.C0LOC;
import X.C0XNL;
import X.C0YVD;
import X.C105Y;
import X.C20184813rf;
import X.InterfaceC20182813rL;
import X.InterfaceC20184413rb;
import X.InterfaceC20184513rc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LearningSimpleVideoView extends SimpleVideoView {
    public InterfaceC20184413rb o;
    public final List<InterfaceC20184513rc> p;

    public final InterfaceC20184413rb getPlayControl() {
        return this.o;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13rf] */
    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView
    public final C20184813rf LJFF() {
        return new AbstractC20184013rX(this) { // from class: X.13rf
            @Override // X.AbstractC20184013rX
            public final void LJII() {
                q.a.LIZ.LJ(LJ());
            }

            @Override // X.AbstractC20184013rX
            public final String LJ() {
                String identifier;
                InterfaceC882380Ycj interfaceC882380Ycj = this.LIZ;
                String aid = null;
                if (interfaceC882380Ycj != null) {
                    identifier = interfaceC882380Ycj.getIdentifier();
                } else {
                    identifier = null;
                }
                Aweme aweme = this.LIZLLL;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                String strLIZ = p.LIZ(identifier, aid);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "buildShareId(...)");
                return strLIZ;
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [X.13rg] */
            @Override // X.AbstractC20184013rX
            public final C20184913rg LIZJ() {
                Aweme aweme = this.LIZLLL;
                if (aweme == null) {
                    return null;
                }
                String strLJ = LJ();
                p pVar = new p(aweme, new C0Y1C(1), strLJ);
                q.a.LIZ.LIZLLL(pVar, strLJ);
                pVar.LIZIZ = ((PlayStatusHelper) this.LJIIIZ.getValue()).LIZ;
                return new InterfaceC20182813rL(pVar) { // from class: X.13rg
                    public final p LIZ;

                    @Override // X.InterfaceC20182813rL
                    public final void LIZ() {
                        this.LIZ.LIZLLL = -1L;
                    }

                    @Override // X.InterfaceC20182813rL
                    public final void LIZIZ() {
                        this.LIZ.LJII();
                    }

                    @Override // X.InterfaceC20182813rL
                    public final long LIZLLL() {
                        return this.LIZ.LIZLLL;
                    }

                    @Override // X.InterfaceC20182813rL
                    public final IPlayerManager getPlayer() {
                        return this.LIZ.LJI;
                    }

                    @Override // X.InterfaceC20182813rL
                    public final void LIZJ(int i) {
                        this.LIZ.LIZIZ = i;
                    }

                    @Override // X.InterfaceC20182813rL
                    public final void setPlayer(IPlayerManager iPlayerManager) {
                        this.LIZ.LJI = iPlayerManager;
                    }

                    {
                        Intrinsics.checkNotNullParameter(pVar, "info");
                        this.LIZ = pVar;
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "playCore");
            }
        };
    }

    private final int getProgress() {
        String aid;
        long jY0 = 0;
        if (getCurrentProgress() != 0) {
            return (int) getCurrentProgress();
        }
        InterfaceC20184413rb interfaceC20184413rb = this.o;
        if (interfaceC20184413rb != null) {
            Aweme aweme = getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            jY0 = interfaceC20184413rb.Y0(aid);
        }
        return (int) jY0;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView
    public final void LJII() {
        IPlayerManager player;
        boolean mute;
        InterfaceC20182813rL interfaceC20182813rLLJFF = getDataProvider().LJFF();
        if (interfaceC20182813rLLJFF != null) {
            player = interfaceC20182813rLLJFF.getPlayer();
        } else {
            player = null;
        }
        if (getPlayer() != null && player != null && !Intrinsics.areEqual(player, getPlayer())) {
            C105Y.LIZ(this, "playVideoInternal: current player is different from sharePlayer ");
            LJIIIZ();
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getPlayer());
            getPlayVideoHelper().LJIILJJIL(null);
            setPlayer(null);
        }
        getDataProvider().LIZLLL();
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            if (((InterfaceC20184513rc) it.next()).intercept()) {
                return;
            }
        }
        InterfaceC20184413rb interfaceC20184413rb = this.o;
        if (interfaceC20184413rb != null) {
            mute = interfaceC20184413rb.getMute();
        } else {
            mute = false;
        }
        setMute(mute);
        muteVideo(getMute());
        getPlayVideoHelper().LJIIIZ(getProgress());
        IPlayerManager player2 = getPlayer();
        if (player2 != null) {
            player2.startSamplePlayProgress();
        }
    }

    public final void setPlayControl(InterfaceC20184413rb interfaceC20184413rb) {
        this.o = interfaceC20184413rb;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        boolean mute;
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        InterfaceC20184413rb interfaceC20184413rb = this.o;
        if (interfaceC20184413rb != null) {
            mute = interfaceC20184413rb.getMute();
        } else {
            mute = false;
        }
        setMute(mute);
        muteVideo(getMute());
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.v.LearningSimpleVideoView", "com_bytedance_ies_ugc_aweme_learning_feed_card_view_LearningSimpleVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningSimpleVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = new ArrayList();
    }
}
