package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E64;
import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonPageConfig;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonTransformLocationFunction extends C0E64 {
    public final C0E16 LIZ;
    public final YaTaInstance LIZIZ;

    public final Map<?, ?> LIZLLL(View view) {
        View viewLJIJI;
        if (view == null || (viewLJIJI = this.LIZ.LJIJI()) == null) {
            return null;
        }
        SlcDisplayMetrics slcDisplayMetricsLIZ = OrderCommonPageConfig.LIZ();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("width", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(view.getWidth()), slcDisplayMetricsLIZ))), TuplesKt.to("height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(view.getHeight()), slcDisplayMetricsLIZ))), TuplesKt.to("top", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(LJFF(view, viewLJIJI)), slcDisplayMetricsLIZ))), TuplesKt.to("left", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(LJ(view, viewLJIJI)), slcDisplayMetricsLIZ))));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6 A[PHI: r1
      0x00c6: PHI (r1v6 android.view.View) = (r1v5 android.view.View), (r1v8 android.view.View) binds: [B:42:0x00b2, B:49:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0E64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0E66 LIZJ(X.C0E62 r8) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonTransformLocationFunction.LIZJ(X.0E62):X.0E66");
    }

    public OrderCommonTransformLocationFunction(C0E16 ability, YaTaInstance yaTaInstance) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
        this.LIZIZ = yaTaInstance;
    }

    public static int LJ(View view, View view2) {
        View view3;
        if (view != null) {
            if (Intrinsics.areEqual(view.getParent(), view2)) {
                return view.getLeft();
            }
            int left = view.getLeft();
            Object parent = view.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
            return left + LJ(view3, view2);
        }
        return 0;
    }

    public static int LJFF(View view, View view2) {
        View view3;
        if (view != null) {
            if (Intrinsics.areEqual(view.getParent(), view2)) {
                return view.getTop();
            }
            int top = view.getTop();
            Object parent = view.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
            return top + LJFF(view3, view2);
        }
        return 0;
    }
}
