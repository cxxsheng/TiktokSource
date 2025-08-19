package com.ss.android.ugc.aweme.shortvideo.cut.videoedit;

import X.C04AB;
import X.C0RKJ;
import X.C0XNL;
import X.C1365770lXI;
import X.C1AMT;
import X.C2182311AMg;
import X.C2182321AMh;
import X.C2182331AMi;
import X.C2182411AMq;
import X.C410370FwG;
import X.C674970QSu;
import X.InterfaceC2182391AMo;
import X.RunnableC2181801AKh;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class VEVideoEditView extends VideoEditView {
    public final float V3;

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.InterfaceC2181971AKy
    public final boolean LJJIJIIJI() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.InterfaceC2181971AKy
    public final void LJJJI() {
        this.g.x.clear();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk
    public long getMultiPlayingPosition() {
        return getPlayingPosition();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk
    public long getMultiSeekTime() {
        return getSingleSeekTime();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk
    public long getSinglePlayingPosition() {
        return getPlayingPosition();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJJIFFI() {
        super.LJJIFFI();
        TimonTransmit.android_view_View_post(this, new RunnableC2181801AKh(this));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJJII() {
        super.LJJII();
        TimonTransmit.android_view_View_post(this, new RunnableC2181801AKh(this));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk
    public long getLeftSeekingValue() {
        return (long) ((this.P + C2182331AMi.LIZJ) * this.D.LJ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LIZ() {
        super.LIZ();
        this.h.d.observe(this.f, new AObjectS182S0100000_46(this, 224));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.InterfaceC2181971AKy
    public final void LJJIJL() {
        this.D.LIZIZ(this.g.el1(), this.g.bl1());
        this.K.LLLLLIL(this.D.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk
    public long getPlayingPosition() {
        return (long) (((this.P + this.f12391t.getStartX()) - this.j.getStartX()) * this.D.LJ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk
    public long getRightSeekingValue() {
        return (long) (((this.P + this.i.getStartX()) - this.j.getStartX()) * this.D.LJ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJIJ() {
        super.LJIJ();
        if (!this.W && this.B) {
            C1365770lXI c1365770lXI = this.j;
            if (c1365770lXI != null) {
                c1365770lXI.setImageDrawable(LJJIJ(true));
            }
            C1365770lXI c1365770lXI2 = this.i;
            if (c1365770lXI2 != null) {
                c1365770lXI2.setImageDrawable(LJJIJ(false));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public Pair<Long, Long> getMultiVideoPlayBoundary() {
        float f = this.P;
        int i = C2182331AMi.LIZJ;
        float f2 = this.D.LJ;
        return new Pair<>(Long.valueOf(LJJJIL(this.g.el1(), (long) ((i + f) * f2))), Long.valueOf(LJJJIL(this.g.el1(), (long) ((f + i + this.Q) * f2))));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJIILIIL() {
        View view;
        float f;
        float f2;
        float startX;
        if (this.q == null) {
            return;
        }
        int i = 0;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.G.findViewHolderForAdapterPosition(0);
        if (this.T == 1) {
            viewHolderFindViewHolderForAdapterPosition = this.F.findViewHolderForAdapterPosition(0);
        }
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        } else {
            view = null;
        }
        float f3 = 0.0f;
        if (view == null) {
            startX = this.j.getStartX();
            if (this.B) {
                f3 = this.V3;
            }
        } else {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolderFindViewHolderForAdapterPosition.itemView, iArr);
            if (iArr[0] < 0) {
                startX = this.j.getStartX();
                if (this.B) {
                    f3 = this.V3;
                }
            } else {
                float startX2 = this.j.getStartX();
                i = iArr[0];
                float f4 = startX2 - i;
                if (this.B) {
                    f = this.V3;
                } else {
                    f = 0.0f;
                }
                float f5 = f4 + f;
                if (f5 >= 0.0f) {
                    f3 = f5;
                }
                f2 = f3;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) f2, this.p2);
                layoutParams.topMargin = this.C2;
                layoutParams.leftMargin = i;
                layoutParams.setMarginStart(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams);
            }
        }
        f2 = startX + f3;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) f2, this.p2);
        layoutParams2.topMargin = this.C2;
        layoutParams2.leftMargin = i;
        layoutParams2.setMarginStart(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams2);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJIIZILJ() {
        this.g.il1(this.L0, this.U);
        C2182321AMh c2182321AMh = this.D;
        c2182321AMh.LIZ.put(this.g.bl1().get(this.U).LJI(true), Float.valueOf(this.L0.LIZLLL));
        VideoSegment videoSegment = this.g.bl1().get(this.U);
        CutMultiVideoViewModel cutMultiVideoViewModel = this.h;
        cutMultiVideoViewModel.b.put(videoSegment.LJI(true), 1);
        if (this.B) {
            VideoEditViewModel videoEditViewModel = this.g;
            int i = this.U;
            int overXScroll = getOverXScroll();
            videoEditViewModel.x.put(videoEditViewModel.v.getValue().getVideoSegmentList().get(i).LJI(true), Integer.valueOf(overXScroll));
            return;
        }
        this.g.jl1(this.U, getOverXScroll());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJIIJ() {
        View view;
        float f;
        float f2;
        if (this.r == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.G.findViewHolderForAdapterPosition(this.L.getItemCount() - 1);
        if (this.T == 1) {
            viewHolderFindViewHolderForAdapterPosition = this.F.findViewHolderForAdapterPosition(this.K.getItemCount() - 1);
        }
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        } else {
            view = null;
        }
        float f3 = 0.0f;
        if (view == null) {
            float startX = (this.b - this.i.getStartX()) - C2182331AMi.LIZJ;
            if (this.B) {
                f2 = this.V3;
            } else {
                f2 = 0.0f;
            }
            f = startX + f2;
        } else {
            int[] iArr = {width, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolderFindViewHolderForAdapterPosition.itemView, iArr);
            int width = iArr[0] + viewHolderFindViewHolderForAdapterPosition.itemView.getWidth();
            float startX2 = width - this.i.getStartX();
            int i = C2182331AMi.LIZJ;
            f = startX2 - i;
            if (f < 0.0f) {
                f = 0.0f;
            }
            float startX3 = ((this.b - this.i.getStartX()) - f) - i;
            if (this.B) {
                f3 = this.V3;
            }
            f3 += startX3;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) f, this.p2);
        layoutParams.topMargin = this.C2;
        layoutParams.gravity = 5;
        int i2 = (int) f3;
        layoutParams.rightMargin = i2;
        layoutParams.setMarginEnd(i2);
        layoutParams.gravity = 8388613;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final boolean LJFF(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.B) {
            return true;
        }
        return super.LJFF(tag);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJJIII(VideoSegment videoSegment) {
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        super.LJJIII(videoSegment);
        TimonTransmit.android_view_View_post(this, new RunnableC2181801AKh(this));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.AbstractC2181831AKk, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoedit.VEVideoEditView", "com_ss_android_ugc_aweme_shortvideo_cut_videoedit_VEVideoEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.InterfaceC2181971AKy
    public final void LJJJ(boolean z) {
        this.B = z;
        LJIJ();
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f12391t, null);
            this.v = false;
            this.F.setVisibility(8);
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        this.j.setTag("startSlide");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, this);
        this.i.setTag("endSlide");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f12391t, this);
        this.v = true;
        this.F.setVisibility(0);
        TimonTransmit.android_view_View_post(this, new RunnableC2181801AKh(this));
    }

    public final Drawable LJJIJ(boolean z) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f.getResources(), R.color.__res_0x7f0624b0);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        float fLIZ = C04AB.LIZ(this.f, 2.0f);
        int i = 1;
        if (C0RKJ.LIZ(this.f)) {
            if (!z) {
                z = true;
            } else {
                z = false;
            }
        }
        float[] fArr = new float[8];
        if (z) {
            fArr[0] = fLIZ;
            fArr[1] = fLIZ;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fLIZ;
            fArr[7] = fLIZ;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = fLIZ;
            fArr[3] = fLIZ;
            fArr[4] = fLIZ;
            fArr[5] = fLIZ;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
        }
        Drawable drawableLIZJ = C674970QSu.LIZJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, fArr);
        if (this.B) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableLIZJ});
            if (z) {
                layerDrawable.setLayerInset(0, (int) this.V3, 0, 0, 0);
                return layerDrawable;
            }
            layerDrawable.setLayerInset(0, 0, 0, (int) this.V3, 0);
            return layerDrawable;
        }
        Drawable[] drawableArr = new Drawable[4];
        int i2 = 0;
        loop0: while (true) {
            Drawable drawableLIZIZ = drawableLIZJ;
            while (true) {
                Intrinsics.checkNotNull(drawableLIZIZ);
                drawableArr[i2] = drawableLIZIZ;
                i2++;
                if (i2 >= 4) {
                    break loop0;
                }
                if (i2 != 0) {
                    drawableLIZIZ = C674970QSu.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0, 0);
                }
            }
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        int i3 = (int) (this.x2 / 3.0f);
        while (true) {
            float f = C2182331AMi.LIZJ / 3.0f;
            float f2 = i * 2.0f;
            float f3 = 3 * 2.0f;
            float f4 = f3 - 1.0f;
            layerDrawable2.setLayerInset(i, (int) ((((f2 - 2.0f) / f4) + 1.0f) * f), i3, (int) (f * (((f3 - f2) / f4) + 1.0f)), i3);
            if (i != 3) {
                i++;
            } else {
                return layerDrawable2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, X.InterfaceC2181971AKy
    public final void LJJIJIL(List<? extends VideoSegment> videoSegmentList) {
        Intrinsics.checkNotNullParameter(videoSegmentList, "videoSegmentList");
        this.T = 1;
        this.g.ll1(1);
        C1AMT c1amt = this.L0;
        if (c1amt != null) {
            c1amt.LIZIZ();
        }
        C2182311AMg c2182311AMg = this.H0;
        if (c2182311AMg != null) {
            c2182311AMg.LIZ = 0.0f;
            c2182311AMg.LIZIZ = 0.0f;
            c2182311AMg.LIZJ = 0;
        }
        Iterator it = ((ArrayList) videoSegmentList).iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            this.D.LIZ.put(videoSegment.LJI(true), Float.valueOf(videoSegment.LJII()));
        }
        this.g.Yk1(videoSegmentList);
        this.D.LIZIZ(this.g.el1(), this.g.bl1());
        LJIIL(0, this.T2, (this.b - r0) - C2182331AMi.LIZJ, true);
        this.G.setVisibility(8);
        InterfaceC2182391AMo interfaceC2182391AMo = this.L.e;
        if (interfaceC2182391AMo != null) {
            interfaceC2182391AMo.LJJIFFI();
        }
        this.F.setVisibility(0);
        this.F.scrollToPosition(0);
        C2182411AMq c2182411AMq = this.K;
        HashMap<String, Float> map = this.D.LIZIZ;
        ((ArrayList) c2182411AMq.f).addAll(videoSegmentList);
        c2182411AMq.LLLLLIL(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0116  */
    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(androidx.core.util.Pair<java.lang.Integer, java.lang.Integer> r12) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VEVideoEditView.LJJIIJ(androidx.core.util.Pair):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEVideoEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.V3 = C04AB.LIZ(context, 6.0f);
        setLoadThumbnailDirectly(true);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView, android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.B) {
            setEnabled(true);
        }
        return super.onTouch(v, event);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView
    public final void LJJI(int i, VideoSegment videoSegment) {
        if (!this.B) {
            setEditViewHeight(false);
            this.F.setVisibility(0);
        }
        this.G.setVisibility(8);
        InterfaceC2182391AMo interfaceC2182391AMo = this.L.e;
        if (interfaceC2182391AMo != null) {
            interfaceC2182391AMo.LJJIFFI();
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.F.scrollToPosition(0);
                    C2182411AMq c2182411AMq = this.K;
                    HashMap<String, Float> map = this.D.LIZIZ;
                    if (!C410370FwG.LIZ(c2182411AMq.f)) {
                        ((ArrayList) c2182411AMq.f).remove(videoSegment);
                        c2182411AMq.LLLLLIL(map);
                    }
                    this.g.q.setValue(videoSegment);
                    return;
                }
                return;
            }
            this.F.scrollToPosition(0);
            this.K.LLLLLIL(this.D.LIZIZ);
            this.g.p.setValue(null);
            return;
        }
        this.g.o.setValue(null);
    }

    public final long LJJJIL(float f, long j) {
        if (this.g.bl1() != null && !this.g.bl1().isEmpty()) {
            List<VideoSegment> listBl1 = this.g.bl1();
            Intrinsics.checkNotNullExpressionValue(listBl1, "getOriginVideoList(...)");
            long jLJ = 0;
            for (VideoSegment videoSegment : listBl1) {
                if (!videoSegment.j) {
                    float fLJ = (videoSegment.LJ() - videoSegment.LJIIIIZZ()) / (videoSegment.LJII() * f);
                    float f2 = j;
                    if (f2 <= fLJ) {
                        return (long) ((jLJ + (f2 * videoSegment.LJII())) * f);
                    }
                    jLJ += videoSegment.LJ() - videoSegment.LJIIIIZZ();
                    j = (long) (f2 - fLJ);
                }
            }
        }
        return 0L;
    }
}
