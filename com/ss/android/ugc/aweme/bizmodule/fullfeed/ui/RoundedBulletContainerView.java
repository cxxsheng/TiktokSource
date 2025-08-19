package com.ss.android.ugc.aweme.bizmodule.fullfeed.ui;

import X.AbstractC1001360c3X;
import X.C0XNL;
import X.C969670bEQ;
import X.InterfaceC1016470cRu;
import X.InterfaceC895170YxM;
import X.InterfaceC969680bER;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RoundedBulletContainerView extends BulletContainerView implements InterfaceC969680bER {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public InterfaceC1016470cRu g;

    public final InterfaceC1016470cRu getDiamondContext() {
        return this.g;
    }

    private final Xfermode getMode() {
        return (Xfermode) this.f.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.d.getValue();
    }

    private final Path getPath() {
        return (Path) this.b.getValue();
    }

    private final float[] getRadiusArray() {
        return (float[]) this.e.getValue();
    }

    private final RectF getRectF() {
        return (RectF) this.a.getValue();
    }

    private final Path getTemPath() {
        return (Path) this.c.getValue();
    }

    public final void setDiamondContext(InterfaceC1016470cRu interfaceC1016470cRu) {
        this.g = interfaceC1016470cRu;
    }

    public void setRadius(List<Float> list) {
        C969670bEQ.LIZ(this, list);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    public void setRadius(int i) {
        int length = getRadiusArray().length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            getRadiusArray()[i3] = i;
            i2++;
            i3++;
        }
        invalidate();
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.RoundedBulletContainerView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_RoundedBulletContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedBulletContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        InterfaceC895170YxM contextProviderFactory2 = null;
        if (iKitViewService != null) {
            contextProviderFactory2 = iKitViewService.getContextProviderFactory();
        }
        if ((contextProviderFactory2 instanceof ContextProviderFactory) && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2) != null) {
            contextProviderFactory.registerHolder(AbstractC1001360c3X.class, new AbstractC1001360c3X() { // from class: X.0c3Y
                @Override // X.AbstractC1001360c3X
                public final void LIZ() {
                    InterfaceC1016470cRu diamondContext = this.LIZIZ.getDiamondContext();
                    if (diamondContext != null) {
                        diamondContext.closeAction("close_method");
                    }
                    InterfaceC1016470cRu diamondContext2 = this.LIZIZ.getDiamondContext();
                    if (diamondContext2 != null) {
                        diamondContext2.requireClose(false);
                    }
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(NearbyPageType.TAB_NEARBY);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 1, 0, "", "close", null, null, 48);
                    }
                }

                @Override // X.AbstractC1001360c3X
                public final boolean LIZIZ(long j) {
                    if (j == this.LIZ) {
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedBulletContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(374));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(372));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(375));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(371));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(373));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(370));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getRectF().set(-1.0f, -1.0f, getWidth() + 1.0f, getHeight() + 1.0f);
    }

    @Override // X.InterfaceC969680bER
    public final void setRadius(int i, int i2, int i3, int i4) {
        float f = i;
        float f2 = i2;
        float f3 = i3;
        float f4 = i4;
        getRadiusArray()[0] = f;
        getRadiusArray()[1] = f;
        getRadiusArray()[2] = f2;
        getRadiusArray()[3] = f2;
        getRadiusArray()[4] = f3;
        getRadiusArray()[5] = f3;
        getRadiusArray()[6] = f4;
        getRadiusArray()[7] = f4;
        invalidate();
    }
}
