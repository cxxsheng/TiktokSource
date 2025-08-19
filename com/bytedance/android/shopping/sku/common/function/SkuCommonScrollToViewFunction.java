package com.bytedance.android.shopping.sku.common.function;

import X.C0E62;
import X.C349920Dgx;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS14S0002000_4;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCommonScrollToViewFunction {
    public final YaTaInstance LIZ;
    public final C0E62 LIZIZ;
    public final RecyclerView LIZJ;
    public final SlcRenderContext LIZLLL;
    public final C349920Dgx LJ;

    public final void LIZ() {
        SkuRunCatchExtKt.LIZ(null, "SkuCommonScrollToViewFunction", new ALambdaS838S0100000_7(this, 944));
    }

    public final void LIZIZ(View view, boolean z) {
        int iIntValue;
        int iIntValue2;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 1);
        if (orNull != null) {
            iIntValue = orNull.intValue();
        } else {
            iIntValue = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZJ, iArr);
        Integer orNull2 = ArraysKt___ArraysKt.getOrNull(iArr, 1);
        if (orNull2 != null) {
            iIntValue2 = orNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuCommonScrollToViewFunction", new ALambdaS14S0002000_4(iIntValue, iIntValue2, 2));
        if (z) {
            this.LIZJ.smoothScrollBy(0, iIntValue - iIntValue2);
        } else {
            this.LIZJ.scrollBy(0, iIntValue - iIntValue2);
        }
    }

    public SkuCommonScrollToViewFunction(YaTaInstance yataInstance, C0E62 input, RecyclerView bodyRecyclerView, SlcRenderContext slcRenderContext, C349920Dgx c349920Dgx) {
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(bodyRecyclerView, "bodyRecyclerView");
        Intrinsics.checkNotNullParameter(slcRenderContext, "slcRenderContext");
        this.LIZ = yataInstance;
        this.LIZIZ = input;
        this.LIZJ = bodyRecyclerView;
        this.LIZLLL = slcRenderContext;
        this.LJ = c349920Dgx;
    }
}
