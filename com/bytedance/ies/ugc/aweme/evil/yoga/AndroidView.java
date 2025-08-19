package com.bytedance.ies.ugc.aweme.evil.yoga;

import X.AbstractC1870930yg4;
import X.C0XNL;
import X.C1869010ycy;
import X.C1872900yjF;
import X.C1874560ylv;
import X.InterfaceC1872570yii;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AndroidView extends ViewGroup implements InterfaceC1872570yii {
    @Override // X.InterfaceC1872570yii
    public boolean getClipsToBounds() {
        return C1872900yjF.LIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public DrawDecorator getDrawDecorator() {
        return C1872900yjF.LIZIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public C1874560ylv getLinearGradientDrawer() {
        return C1872900yjF.LIZJ(this);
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

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C1872900yjF.LJI(this, canvas, new ALambdaS921S0100000_37(this, 234));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundColor(0);
        setClipToPadding(false);
        setClipChildren(false);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.yoga.AndroidView", "com_bytedance_ies_ugc_aweme_evil_yoga_AndroidView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        AbstractC1870930yg4 viewHolder = getViewHolder();
        if (viewHolder != null) {
            C1869010ycy c1869010ycyLJJIII = viewHolder.LJJIII(i, i2);
            setMeasuredDimension(c1869010ycyLJJIII.LIZ, c1869010ycyLJJIII.LIZIZ);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC1870930yg4 viewHolder = getViewHolder();
        if (viewHolder != null) {
            viewHolder.LJJIFFI();
        }
    }
}
