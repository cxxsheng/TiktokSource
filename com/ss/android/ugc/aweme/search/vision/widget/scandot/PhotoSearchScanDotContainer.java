package com.ss.android.ugc.aweme.search.vision.widget.scandot;

import X.C0XNL;
import X.C1056203xt;
import X.C1197950hAc;
import X.C1199830hDe;
import X.C292320BRb;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchScanDotContainer extends FrameLayout {
    public Function1<? super C1199830hDe, Boolean> a;
    public final HashMap<Integer, C1056203xt> b;
    public View c;
    public C1199830hDe d;

    public final Function1<C1199830hDe, Boolean> getPointClickCallback() {
        return this.a;
    }

    public final void setPointClickCallback(Function1<? super C1199830hDe, Boolean> function1) {
        this.a = function1;
    }

    public final void setLastSelectedDotView(View view) {
        View view2 = this.c;
        if (view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
        this.c = view;
        if (view != null) {
            ViewExtensionsKt.LJII(view);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.scandot.PhotoSearchScanDotContainer", "com_ss_android_ugc_aweme_search_vision_widget_scandot_PhotoSearchScanDotContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPoints(List<C1199830hDe> list) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1199830hDe point = (C1199830hDe) obj;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1056203xt c1056203xt = new C1056203xt(context);
                Intrinsics.checkNotNullParameter(point, "point");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                float fLIZ = point.LIZJ.x - C292320BRb.LIZ(c1056203xt.getContext(), 16.0f);
                float fLIZ2 = point.LIZJ.y - C292320BRb.LIZ(c1056203xt.getContext(), 16.0f);
                layoutParams.setMarginStart((int) fLIZ);
                layoutParams.topMargin = (int) fLIZ2;
                addView(c1056203xt, layoutParams);
                C1197950hAc.LIZ(1000L, c1056203xt, new ALambdaS249S0300000_26(this, point, c1056203xt, 25));
                if (i == 0) {
                    setLastSelectedDotView(c1056203xt);
                }
                if (point.LJI) {
                    this.d = point;
                    ViewExtensionsKt.LJII(c1056203xt);
                }
                this.b.put(Integer.valueOf(point.LIZ), c1056203xt);
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchScanDotContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new HashMap<>();
    }
}
