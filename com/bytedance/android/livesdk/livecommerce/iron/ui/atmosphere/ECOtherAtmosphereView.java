package com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere;

import X.C0OKY;
import X.C0ORW;
import X.C0XNL;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.model.response.ECAtmosphereItem;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECOtherAtmosphereView extends FrameLayout {
    public ECAtmosphereItem a;
    public C0OKY b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    private final Paint getBorderPaint() {
        return (Paint) this.g.getValue();
    }

    private final int[] getDefaultBgColors() {
        return (int[]) this.h.getValue();
    }

    private final int[] getDefaultBorderColors() {
        return (int[]) this.i.getValue();
    }

    private final ECCustomizedElementView getElementView() {
        return (ECCustomizedElementView) this.c.getValue();
    }

    private final Path getPath() {
        return (Path) this.e.getValue();
    }

    private final Paint getSolidPaint() {
        return (Paint) this.f.getValue();
    }

    public final float getStrokeWidth() {
        return ((Number) this.d.getValue()).floatValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0OKY c0oky = this.b;
        if (c0oky != null) {
            ECAtmosphereItem eCAtmosphereItem = this.a;
            if (eCAtmosphereItem != null) {
                eCAtmosphereItem.getEventParam();
            }
            c0oky.LIZJ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0OKY c0oky = this.b;
        if (c0oky != null) {
            ECAtmosphereItem eCAtmosphereItem = this.a;
            if (eCAtmosphereItem != null) {
                eCAtmosphereItem.getEventParam();
            }
            c0oky.LIZLLL();
        }
    }

    public static int[] LIZIZ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(str);
                if (numLIZIZ != null) {
                    arrayList.add(Integer.valueOf(numLIZIZ.intValue()));
                }
            }
        }
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        if (intArray.length == 0) {
            return null;
        }
        return intArray;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.atm.ECOtherAtmosphereView", "com_bytedance_android_livesdk_livecommerce_iron_ui_atmosphere_ECOtherAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere.ECOtherAtmosphereView.onDraw(android.graphics.Canvas):void");
    }

    public final void LIZ(ECAtmosphereItem atmosphere, C0ORW c0orw) {
        Object obj;
        Intrinsics.checkNotNullParameter(atmosphere, "atmosphere");
        this.a = atmosphere;
        this.b = c0orw;
        try {
            List<ECCustomizedElement> content = atmosphere.getContent();
            if (content != null) {
                getElementView().LIZ(content, false);
            }
            Result.m1866constructorimpl(atmosphere);
            obj = atmosphere;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ir.ui.atm.ECOtherAtmosphereView", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(obj) != null) {
            setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECOtherAtmosphereView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(context, 124));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 43));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(150));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(151));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, BuildConfig.VERSION_CODE));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(context, 122));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(context, 123));
        setWillNotDraw(false);
        addView(getElementView());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }
}
