package com.bytedance.ies.ugc.aweme.evil.view;

import X.AbstractC1870930yg4;
import X.C0XNL;
import X.C1872900yjF;
import X.C1874560ylv;
import X.InterfaceC1872570yii;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EvilImageView extends SimpleDraweeView implements InterfaceC1872570yii {
    public Function1<? super AnimatedDrawable2, Unit> a;
    public Function1<? super AnimatedDrawable2, Unit> b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public AnimatedDrawable2 e;
    public int f;
    public String g;

    public final Function1<AnimatedDrawable2, Unit> getAnimationStartListener() {
        return this.a;
    }

    public final Function1<AnimatedDrawable2, Unit> getAnimationStopListener() {
        return this.b;
    }

    public final String getLastLoadUrl() {
        return this.g;
    }

    public final int getMLoopCount() {
        return this.f;
    }

    public final Function0<Unit> getOnLoadFail() {
        return this.d;
    }

    public final Function0<Unit> getOnLoadSuccess() {
        return this.c;
    }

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

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void requestLayout() {
        C1872900yjF.LJIIIIZZ(this);
        super.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ImageView, android.view.View
    public int getBaseline() {
        if (getBaselineAlignBottom()) {
            return getMeasuredHeight();
        }
        if (this instanceof TextView) {
            return ((TextView) this).getBaseline();
        }
        return (getMeasuredHeight() * 6) / 7;
    }

    public final void setAnimationStartListener(Function1<? super AnimatedDrawable2, Unit> function1) {
        this.a = function1;
    }

    public final void setAnimationStopListener(Function1<? super AnimatedDrawable2, Unit> function1) {
        this.b = function1;
    }

    @Override // X.InterfaceC1872570yii
    public void setClipsToBounds(boolean z) {
        C1872900yjF.LJIIIZ(this, z);
    }

    @Override // X.InterfaceC1872570yii
    public void setLinearGradientDrawer(C1874560ylv c1874560ylv) {
        C1872900yjF.LJIIJ(this, c1874560ylv);
    }

    public final void setMLoopCount(int i) {
        this.f = i;
    }

    @Override // X.InterfaceC1872570yii
    public void setNodeData(EvilStretchNode evilStretchNode) {
        C1872900yjF.LJIIJJI(this, evilStretchNode);
    }

    public final void setOnLoadFail(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setOnLoadSuccess(Function0<Unit> function0) {
        this.c = function0;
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
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872900yjF.LJI(this, c, new ALambdaS921S0100000_37(this, 208));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvilImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GenericDraweeHierarchy hierarchy = getHierarchy();
        Intrinsics.checkNotNullExpressionValue(hierarchy, "hierarchy");
        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        this.f = 1;
    }

    public final void setLoopCount(Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = 1;
        } else if (num.intValue() == 0) {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        } else {
            iIntValue = num.intValue();
        }
        this.f = iIntValue;
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.EvilImageView", "com_bytedance_ies_ugc_aweme_evil_view_EvilImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872900yjF.LJII(i, i2, new ALambdaS974S0100000_37(this, 7));
    }
}
