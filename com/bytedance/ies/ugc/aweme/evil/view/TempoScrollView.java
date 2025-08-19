package com.bytedance.ies.ugc.aweme.evil.view;

import X.AbstractC1870930yg4;
import X.C0XNL;
import X.C1869010ycy;
import X.C1872900yjF;
import X.C1874560ylv;
import X.InterfaceC1872570yii;
import X.InterfaceC1873650ykS;
import X.InterfaceC1873660ykT;
import X.InterfaceC1873670ykU;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoScrollView extends ScrollView implements InterfaceC1872570yii {
    public final TempoScroll a;

    public void setMDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a.LIZJ(str);
    }

    @Override // X.InterfaceC1872570yii
    public boolean getClipsToBounds() {
        return C1872900yjF.LIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public DrawDecorator getDrawDecorator() {
        return C1872900yjF.LIZIZ(this);
    }

    public double getInitScrollOffset() {
        return this.a.LIZ;
    }

    @Override // X.InterfaceC1872570yii
    public C1874560ylv getLinearGradientDrawer() {
        return C1872900yjF.LIZJ(this);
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

    @Override // X.InterfaceC1872570yii
    public EvilStretchNode getNodeData() {
        return C1872900yjF.LIZLLL(this);
    }

    public String getSlot() {
        return C1872900yjF.LJ(this);
    }

    @Override // X.InterfaceC1872570yii
    public AbstractC1870930yg4 getViewHolder() {
        return C1872900yjF.LJFF(this);
    }

    @Override // X.InterfaceC1872570yii
    public void setClipsToBounds(boolean z) {
        C1872900yjF.LJIIIZ(this, z);
    }

    @Override // X.InterfaceC1872570yii
    public void setLinearGradientDrawer(C1874560ylv c1874560ylv) {
        C1872900yjF.LJIIJ(this, c1874560ylv);
    }

    @Override // X.InterfaceC1872570yii
    public void setNodeData(EvilStretchNode evilStretchNode) {
        C1872900yjF.LJIIJJI(this, evilStretchNode);
    }

    @Override // X.InterfaceC1872570yii
    public void setSlot(String str) {
        C1872900yjF.LJIIL(this, str);
    }

    @Override // X.InterfaceC1872570yii
    public void setViewHolder(AbstractC1870930yg4 abstractC1870930yg4) {
        C1872900yjF.LJIILIIL(this, abstractC1870930yg4);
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
        C1872900yjF.LJI(this, c, new ALambdaS921S0100000_37(this, 212));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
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

    public void setScrollEndListener(InterfaceC1873660ykT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        tempoScroll.LJIJ = listener;
    }

    public void setScrollListener(InterfaceC1873650ykS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        tempoScroll.LJIIZILJ = listener;
    }

    public void setScrollToBounce(InterfaceC1873670ykU listener) {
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.TempoScrollView", "com_bytedance_ies_ugc_aweme_evil_view_TempoScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean zOnTouchEvent;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNullParameter(this, "$this$recordTouchEventAction");
        TempoScroll tempoScroll = this.a;
        tempoScroll.getClass();
        tempoScroll.LJIL = numValueOf;
        if (!getMScrollEnable() && motionEvent != null && motionEvent.getAction() == 2) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.TempoScrollView", "com_bytedance_ies_ugc_aweme_evil_view_TempoScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872900yjF.LJII(i, i2, new ALambdaS974S0100000_37(this, 11));
        AbstractC1870930yg4 abstractC1870930yg4 = this.a.LJFF;
        if (abstractC1870930yg4 != null) {
            C1869010ycy c1869010ycyLJJIII = abstractC1870930yg4.LJJIII(i, i2);
            setMeasuredDimension(c1869010ycyLJJIII.LIZ, c1869010ycyLJJIII.LIZIZ);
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
        this.a.LIZIZ(i, i2, i3, i4, this);
    }
}
