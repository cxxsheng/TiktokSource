package com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2;

import X.C04AB;
import X.C0RFP;
import X.C0RKJ;
import X.C0XNL;
import X.C1365770lXI;
import X.C1783040wOJ;
import X.C1AMT;
import X.C1AN2;
import X.C1AN3;
import X.C674970QSu;
import Y.AObserverS273S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class VEVideoEditViewV2 extends C1AN2 {
    public static final /* synthetic */ int p2 = 0;
    public long T1;
    public long V1;
    public boolean b2;
    public Map<String, Boolean> g2;

    @Override // X.InterfaceC2181971AKy
    public final void LJJJI() {
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setCanEdit(boolean z) {
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setUseCustomMaxVideoLengthDirectly(boolean z) {
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public int getEditState() {
        return this.C;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getLeftSeekingValue() {
        return this.U;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getMultiSeekTime() {
        return this.U;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getRightSeekingValue() {
        return this.V;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getSingleSeekTime() {
        return this.U;
    }

    @Override // X.InterfaceC2181971AKy
    public final boolean LJJIJIIJI() {
        return this.p1.booleanValue();
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getMultiPlayingPosition() {
        return getPlayingPosition();
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getSinglePlayingPosition() {
        return getPlayingPosition();
    }

    private Map<String, Boolean> getSingleEditFirstMap() {
        if (this.g2 == null) {
            this.g2 = new HashMap(8);
        }
        return this.g2;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public int getCurrentRotate() {
        int i = this.C;
        if (i != 2 && i != 0) {
            return 0;
        }
        return this.E.LIZJ;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public Pair<Long, Long> getPlayBoundary() {
        if (this.C == 1) {
            return getMultiVideoPlayDur();
        }
        return getSingleVideoPlayDur();
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public float getCurrentSpeed() {
        int i = this.C;
        if (i != 2 && i != 0) {
            return this.s.el1();
        }
        return this.E.LIZLLL;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public long getMaxCutDuration() {
        if (this.C == 1) {
            return LJIJJLI(this.q);
        }
        return (long) (this.q * this.E.LIZLLL);
    }

    public Pair<Long, Long> getMultiVideoPlayDur() {
        return Pair.create(Long.valueOf(LJIJJLI(this.U)), Long.valueOf(LJIJJLI(this.V)));
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public long getPlayingPosition() {
        return (long) ((((this.j.getStartX() - this.i.getStartX()) - C0RFP.LIZJ) * this.w.LIZ) + this.U);
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public float getSelectedTime() {
        long j;
        if (this.p1.booleanValue()) {
            j = this.g1;
        } else {
            j = this.W;
            long j2 = this.q;
            if (j > j2) {
                j = j2;
            }
        }
        return j / 1000.0f;
    }

    public Pair<Long, Long> getSingleVideoPlayDur() {
        float f = this.U;
        float f2 = this.E.LIZLLL;
        return Pair.create(Long.valueOf((long) (f * f2)), Long.valueOf((long) (this.V * f2)));
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public Pair<Float, Float> getSlideX() {
        return new Pair<>(Float.valueOf(this.i.getStartX()), Float.valueOf(this.h.getStartX()));
    }

    public final void LJJI() {
        this.i.setImageResource(R.drawable.__res_0x7f08744b);
        this.h.setImageResource(R.drawable.__res_0x7f08744a);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, this);
        this.i.setTag("startSlide");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.h, this);
        this.h.setTag("endSlide");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        this.j.setTag("curPoint");
        this.v = true;
    }

    public final void LJJII() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.h, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        this.v = false;
        this.i.setImageDrawable(LJIJJ(Boolean.TRUE));
        this.h.setImageDrawable(LJIJJ(Boolean.FALSE));
        LJIIJ();
    }

    public final void LJJIII() {
        int i = 0;
        setEditViewHeight(false);
        this.l.setVisibility(8);
        if (this.p1.booleanValue()) {
            AutoPollRecyclerView autoPollRecyclerView = this.k;
            if (!this.b2) {
                i = 8;
            }
            autoPollRecyclerView.setVisibility(i);
            return;
        }
        this.k.setVisibility(0);
    }

    @Override // X.C1AN2
    public final void LIZJ() {
        super.LIZJ();
        this.f4575t.d.observe(this.r, new AObserverS273S0100000_46(this, 45));
        this.f4575t.e.observe(this.r, new AObserverS273S0100000_46(this, 46));
        this.f4575t.f.observe(this.r, new AObserverS273S0100000_46(this, 47));
        this.f4575t.g.observe(this.r, new AObserverS273S0100000_46(this, 48));
        this.f4575t.h.observe(this.r, new AObserverS273S0100000_46(this, 49));
        this.f4575t.i.observe(this.r, new AObserverS273S0100000_46(this, 50));
        this.f4575t.j.observe(this.r, new AObserverS273S0100000_46(this, 51));
        this.T1 = this.W;
        this.V1 = this.U;
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIJIIJIL() {
        long jLIZIZ = LIZIZ(Math.min(this.T, 3600000L), false);
        this.W = jLIZIZ;
        this.w.LIZIZ = jLIZIZ;
        this.U = 0L;
        this.V = jLIZIZ + 0;
        if (this.p1.booleanValue()) {
            this.V1 = 0L;
            this.T1 = 0L;
        }
        C1AN3 c1an3 = this.w;
        long j = this.T;
        this.s.el1();
        c1an3.LIZJ(j);
        this.k.scrollToPosition(0);
        this.s.gl1(this.B);
        ArrayList arrayList = new ArrayList();
        for (VideoSegment videoSegment : this.s.bl1()) {
            if (!videoSegment.j) {
                arrayList.add(videoSegment);
            }
        }
        C1783040wOJ c1783040wOJ = this.x;
        float f = this.w.LIZ;
        c1783040wOJ.getClass();
        c1783040wOJ.f = new ArrayList(arrayList);
        c1783040wOJ.LLLLIL(f, 0.0f);
        LIZ();
        LJIIJ();
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIJL() {
        int i;
        if (this.p1.booleanValue()) {
            AutoPollRecyclerView autoPollRecyclerView = this.k;
            if (this.b2) {
                i = 0;
            } else {
                i = 8;
            }
            autoPollRecyclerView.setVisibility(i);
            long jLIZ = C1AN3.LIZ(this.s.el1(), this.s.bl1());
            this.T = jLIZ;
            long jLIZIZ = LIZIZ(Math.min(jLIZ, 3600000L), false);
            this.W = jLIZIZ;
            this.U = 0L;
            this.V = jLIZIZ;
            this.l.setVisibility(8);
            C1AN3 c1an3 = this.w;
            c1an3.LIZIZ = this.W;
            long j = this.T;
            this.s.el1();
            c1an3.LIZJ(j);
        } else {
            if (this.C != 1) {
                VideoSegment videoSegment = this.s.bl1().get(0);
                this.E = new C1AMT(videoSegment);
                this.T = (long) (videoSegment.c / videoSegment.LJII());
            } else {
                this.T = C1AN3.LIZ(this.s.el1(), this.s.bl1());
            }
            this.U = this.V1;
            long j2 = this.T1;
            if (j2 == 0) {
                this.W = LIZIZ(Math.min(this.T, 3600000L), false);
            } else {
                this.W = j2;
            }
            long j3 = this.U;
            long j4 = this.W;
            this.V = j3 + j4;
            this.w.LIZIZ = j4;
            if (this.C == 1) {
                this.l.setVisibility(8);
                this.k.setVisibility(0);
                C1AN3 c1an32 = this.w;
                long j5 = this.T;
                this.s.el1();
                c1an32.LIZJ(j5);
            } else {
                this.l.setVisibility(0);
                this.k.setVisibility(8);
                this.w.LIZLLL(this.E.LIZLLL, this.s.bl1().get(0).c);
            }
        }
        this.i.setStartX(this.S);
        C1365770lXI c1365770lXI = this.h;
        int i2 = this.n - this.S;
        int i3 = C0RFP.LIZJ;
        c1365770lXI.setStartX(i2 - i3);
        LJII(this.i.getStartX() + i3, false);
        LJIILIIL((int) this.i.getStartX(), (int) this.h.getStartX());
        if (this.C == 1) {
            ArrayList arrayList = new ArrayList();
            for (VideoSegment videoSegment2 : this.s.bl1()) {
                if (!videoSegment2.j) {
                    arrayList.add(videoSegment2);
                }
            }
            C1783040wOJ c1783040wOJ = this.x;
            float f = this.w.LIZ;
            c1783040wOJ.getClass();
            c1783040wOJ.f = new ArrayList(arrayList);
            c1783040wOJ.LLLLIL(f, 0.0f);
        } else {
            this.y.LLLLIL(this.w.LIZ, this.E.LIZLLL);
        }
        LJIIZILJ();
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setExtractFramesInRoughMode(boolean z) {
        this.P0 = z;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setLoadThumbnailDirectly(boolean z) {
        this.F = z;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setMaxVideoLength(long j) {
        this.q = j;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setMinVideoLength(long j) {
        this.p = j;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setMultiEditEnableForStickPointMode(boolean z) {
        this.b2 = z;
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setDefaultMode(boolean z) {
        this.p1 = Boolean.valueOf(z);
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setCurrentRotate(int i) {
        int i2 = this.C;
        if (i2 == 2 || i2 == 0) {
            this.E.LIZJ = i;
        }
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk
    public void setEditViewHeight(boolean z) {
        super.setEditViewHeight(z);
        if (this.p1.booleanValue()) {
            LJJII();
        } else {
            LJJI();
        }
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJJ(boolean z) {
        if (this.p1.booleanValue() == z) {
            return;
        }
        if (!this.p1.booleanValue()) {
            this.T1 = this.W;
            this.V1 = this.U;
            if (getRecyclerView().a) {
                LIZ();
            }
        }
        this.p1 = Boolean.valueOf(z);
        if (z) {
            LJJII();
        } else {
            LJJI();
        }
        setFocusOnMode(false);
    }

    @Override // X.C1AN2, X.AbstractC2181831AKk, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoeditv2.VEVideoEditViewV2", "com_ss_android_ugc_aweme_shortvideo_cut_videoeditv2_VEVideoEditViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final long LJIJJLI(long j) {
        long jLJ = 0;
        if (this.s.bl1() != null && !this.s.bl1().isEmpty()) {
            for (VideoSegment videoSegment : this.s.bl1()) {
                if (!videoSegment.j) {
                    float fLJ = (videoSegment.LJ() - videoSegment.LJIIIIZZ()) / videoSegment.LJII();
                    float f = j;
                    if (f < fLJ) {
                        return (long) (jLJ + (f * videoSegment.LJII()));
                    }
                    jLJ += videoSegment.LJ() - videoSegment.LJIIIIZZ();
                    j = (long) (f - fLJ);
                }
            }
        }
        return jLJ;
    }

    public final Drawable LJIJJ(Boolean bool) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.r.getResources(), R.color.__res_0x7f0624b0);
        float fLIZ = C04AB.LIZ(this.r, 2.0f);
        boolean zBooleanValue = bool.booleanValue();
        if (C0RKJ.LIZ(this.r)) {
            zBooleanValue = !zBooleanValue;
        }
        if (zBooleanValue) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{C674970QSu.LIZJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, new float[]{fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZ, fLIZ})});
            layerDrawable.setLayerInset(0, (int) this.o, 0, 0, 0);
            return layerDrawable;
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{C674970QSu.LIZJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, new float[]{0.0f, 0.0f, fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f})});
        layerDrawable2.setLayerInset(0, 0, 0, (int) this.o, 0);
        return layerDrawable2;
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIJIL(List<VideoSegment> videoSegmentList) {
        this.C = 1;
        this.s.Yk1(videoSegmentList);
        int i = C0RFP.LIZ;
        String str = ShortVideoConfig.LJJIIZI;
        this.p = 0L;
        long jLIZ = C1AN3.LIZ(this.s.el1(), this.s.bl1());
        this.T = jLIZ;
        long jLIZIZ = LIZIZ(Math.min(jLIZ, 3600000L), false);
        this.W = jLIZIZ;
        C1AN3 c1an3 = this.w;
        c1an3.LIZIZ = jLIZIZ;
        long j = this.T;
        this.s.el1();
        c1an3.LIZJ(j);
        this.U = 0L;
        this.V = this.W + 0;
        this.l.setVisibility(8);
        this.k.setVisibility(0);
        this.k.scrollToPosition(0);
        C1783040wOJ c1783040wOJ = this.x;
        float f = this.w.LIZ;
        c1783040wOJ.getClass();
        Intrinsics.checkNotNullParameter(videoSegmentList, "videoSegmentList");
        if (!Lists.isEmpty(videoSegmentList)) {
            ((ArrayList) c1783040wOJ.f).addAll(videoSegmentList);
            c1783040wOJ.LLLLIL(f, 0.0f);
        }
        this.s.gl1(0.0f);
        if (this.p1.booleanValue()) {
            this.V1 = 0L;
            this.T1 = this.W;
        }
        LJIIJ();
    }

    public VEVideoEditViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void LJJ(VideoSegment videoSegment, boolean z) {
        if (!this.p1.booleanValue() && this.C == 2) {
            if (z) {
                getSingleEditFirstMap().put(videoSegment.LJI(false), Boolean.TRUE);
            } else {
                getSingleEditFirstMap().remove(videoSegment.LJI(false));
            }
        }
    }

    public final void LJJIFFI(float f, int i) {
        C1AMT c1amt = this.E;
        float f2 = c1amt.LIZLLL;
        c1amt.LIZLLL = f;
        VideoSegment videoSegment = this.s.bl1().get(i);
        this.T = (long) (videoSegment.c / f);
        long jLIZIZ = LIZIZ(Math.max((long) ((this.W * f2) / f), this.p), false);
        this.W = jLIZIZ;
        C1AN3 c1an3 = this.w;
        c1an3.LIZIZ = jLIZIZ;
        c1an3.LIZLLL(this.E.LIZLLL, videoSegment.c);
        this.y.LLLLIL(this.w.LIZ, f);
        LJIILL();
        long j = (long) (this.E.LIZ / f);
        this.U = j;
        this.V = j + this.W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIL(VEVideoEditViewV2 vEVideoEditViewV2, Pair pair) {
        vEVideoEditViewV2.C = 2;
        vEVideoEditViewV2.s.ll1(2);
        vEVideoEditViewV2.D = ((Integer) pair.second).intValue();
        int i = C0RFP.LIZ;
        vEVideoEditViewV2.p = 500L;
        VideoSegment videoSegment = vEVideoEditViewV2.s.bl1().get(vEVideoEditViewV2.D);
        C1AMT c1amt = vEVideoEditViewV2.E;
        if (c1amt == null) {
            vEVideoEditViewV2.E = new C1AMT(videoSegment);
        } else {
            c1amt.LIZ(videoSegment);
        }
        vEVideoEditViewV2.H0 = vEVideoEditViewV2.U;
        vEVideoEditViewV2.L0 = vEVideoEditViewV2.V;
        vEVideoEditViewV2.T = (long) (videoSegment.c / videoSegment.LJII());
        vEVideoEditViewV2.setEditViewHeight(true);
        if (vEVideoEditViewV2.p1.booleanValue()) {
            vEVideoEditViewV2.g1 = videoSegment.LJ() - videoSegment.LJIIIIZZ();
            long jLJ = videoSegment.LJ() - videoSegment.LJIIIIZZ();
            vEVideoEditViewV2.W = jLJ;
            if (jLJ < 1000) {
                vEVideoEditViewV2.W = 1000L;
            }
            vEVideoEditViewV2.i.setStartX(vEVideoEditViewV2.S);
            vEVideoEditViewV2.h.setStartX((vEVideoEditViewV2.n - vEVideoEditViewV2.S) - C0RFP.LIZJ);
            vEVideoEditViewV2.LJIILIIL((int) vEVideoEditViewV2.i.getStartX(), (int) vEVideoEditViewV2.h.getStartX());
            C1AN3 c1an3 = vEVideoEditViewV2.w;
            c1an3.LIZIZ = vEVideoEditViewV2.W;
            c1an3.LIZLLL(videoSegment.LJII(), videoSegment.c);
            long jLJIIIIZZ = (long) (videoSegment.LJIIIIZZ() / videoSegment.LJII());
            vEVideoEditViewV2.U = jLJIIIIZZ;
            vEVideoEditViewV2.V = jLJIIIIZZ + vEVideoEditViewV2.W;
        } else {
            VideoSegment videoSegment2 = vEVideoEditViewV2.s.bl1().get(vEVideoEditViewV2.D);
            long jLJ2 = (long) ((videoSegment2.LJ() - videoSegment2.LJIIIIZZ()) / videoSegment2.LJII());
            Boolean bool = vEVideoEditViewV2.getSingleEditFirstMap().get(videoSegment2.LJI(false));
            if (bool == null || !bool.booleanValue()) {
                jLJ2 = Math.min(jLJ2, 3600000L);
            }
            long jLIZIZ = vEVideoEditViewV2.LIZIZ(jLJ2, false);
            vEVideoEditViewV2.W = jLIZIZ;
            C1AN3 c1an32 = vEVideoEditViewV2.w;
            c1an32.LIZIZ = jLIZIZ;
            c1an32.LIZLLL(videoSegment.LJII(), videoSegment.c);
            long jLJIIIIZZ2 = (long) (videoSegment.LJIIIIZZ() / videoSegment.LJII());
            vEVideoEditViewV2.U = jLJIIIIZZ2;
            vEVideoEditViewV2.V = jLJIIIIZZ2 + vEVideoEditViewV2.W;
        }
        vEVideoEditViewV2.LJJIL();
        vEVideoEditViewV2.k.setVisibility(8);
        vEVideoEditViewV2.l.setVisibility(0);
        vEVideoEditViewV2.l.scrollToPosition(0);
        C1783040wOJ c1783040wOJ = vEVideoEditViewV2.y;
        float f = vEVideoEditViewV2.w.LIZ;
        c1783040wOJ.getClass();
        ((ArrayList) c1783040wOJ.f).clear();
        ((ArrayList) c1783040wOJ.f).add(videoSegment);
        c1783040wOJ.LLLLIL(f, 0.0f);
        vEVideoEditViewV2.LJIIZILJ();
        vEVideoEditViewV2.s.n.setValue(pair);
    }
}
