package com.bytedance.locallife.tempo2.view;

import X.C0XNL;
import X.C1870540yfR;
import X.C1872930yjI;
import X.InterfaceC1871030ygE;
import X.InterfaceC1872950yjK;
import X.InterfaceC1873630ykQ;
import X.InterfaceC1873680ykV;
import X.InterfaceC1873690ykW;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoScrollView extends ScrollView implements InterfaceC1871030ygE {
    public final TempoScroll a;

    public void setMDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a.LIZLLL(str);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    public double getInitScrollOffset() {
        return this.a.LIZ;
    }

    public String getMDirection() {
        return this.a.LIZIZ;
    }

    public boolean getMEnableScrollBar() {
        return this.a.LJIIIZ;
    }

    public int getMScrollBarBackgroundColor() {
        return this.a.LJIILJJIL;
    }

    public int getMScrollBarContentColor() {
        return this.a.LJIILL;
    }

    public double getMScrollBarContentLength() {
        return this.a.LJIILLIIL;
    }

    public double getMScrollBarLength() {
        return this.a.LJIIL;
    }

    public double getMScrollBarOffset() {
        return this.a.LJIIJ;
    }

    public double getMScrollBarRadius() {
        return this.a.LJIILIIL;
    }

    public double getMScrollBarWidth() {
        return this.a.LJIIJJI;
    }

    public boolean getMScrollEnable() {
        return this.a.LJIIIIZZ;
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
    }

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    public void setInitScrollOffset(double d) {
        this.a.LIZ = d;
    }

    public void setMEnableScrollBar(boolean z) {
        this.a.LJIIIZ = z;
    }

    public void setMScrollBarContentLength(double d) {
        this.a.LJIILLIIL = d;
    }

    public void setMScrollBarLength(double d) {
        this.a.LJIIL = d;
    }

    public void setMScrollBarOffset(double d) {
        this.a.LJIIJ = d;
    }

    public void setMScrollBarRadius(double d) {
        this.a.LJIILIIL = d;
    }

    public void setMScrollBarWidth(double d) {
        this.a.LJIIJJI = d;
    }

    public void setMScrollEnable(boolean z) {
        this.a.LJIIIIZZ = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872930yjI.LJIIIIZZ(this, c, new ALambdaS921S0100000_37(this, 286));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.LIZ(this, canvas);
    }

    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tempoScroll.LJ, listener);
    }

    public void setMScrollBarBackgroundColor(int i) {
        TempoScroll tempoScroll = this.a;
        tempoScroll.LJIILJJIL = i;
        tempoScroll.LJIJJ.setColor(i);
    }

    public void setMScrollBarContentColor(int i) {
        TempoScroll tempoScroll = this.a;
        tempoScroll.LJIILL = i;
        tempoScroll.LJIJJLI.setColor(i);
    }

    public void setScrollEndListener(InterfaceC1873680ykV listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        tempoScroll.LJIJ = listener;
    }

    public void setScrollListener(InterfaceC1873630ykQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        tempoScroll.LJIIZILJ = listener;
    }

    public void setScrollToBounce(InterfaceC1873690ykW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        tempoScroll.LJIJI = listener;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (!getMScrollEnable()) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.TempoScrollView", "com_bytedance_locallife_tempo2_view_TempoScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L34
            int r0 = r7.getAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        La:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.locallife.tempo2.view.TempoScroll r0 = r6.a
            r0.LIZJ(r6, r1)
            boolean r0 = r6.getMScrollEnable()
            if (r0 != 0) goto L2f
            r2 = 1
            if (r7 == 0) goto L2f
            int r1 = r7.getAction()
            r0 = 2
            if (r1 != r0) goto L2f
        L24:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L55
            boolean r5 = r0.booleanValue()
            goto L36
        L2f:
            boolean r2 = super.onTouchEvent(r7)
            goto L24
        L34:
            r1 = 0
            goto La
        L36:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L48
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L54
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L48
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L54
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L48
            return r5
        L48:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.tempo2.v.TempoScrollView"
            java.lang.String r0 = "com_bytedance_locallife_tempo2_view_TempoScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L54:
            return r5
        L55:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.TempoScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872930yjI.LJIIIZ(this, i, i2, new ALambdaS974S0100000_37(this, 21));
        NodeViewHolder nodeViewHolder = this.a.LJFF;
        if (nodeViewHolder != null) {
            C1870540yfR c1870540yfRLJIJJ = nodeViewHolder.LJIJJ(i, i2);
            setMeasuredDimension(c1870540yfRLJIJJ.LIZ, c1870540yfRLJIJJ.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoScrollView(Context context, TempoScroll tempoScroll) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempoScroll, "tempoScroll");
        this.a = tempoScroll;
        setScrollBarSize(0);
        setScrollBarStyle(0);
        setOverScrollMode(2);
        setClipToPadding(false);
        setClipChildren(false);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.a.LIZIZ(i, i2, i3, i4, this, this);
    }
}
