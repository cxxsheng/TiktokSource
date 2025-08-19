package com.bytedance.android.shopping.buynow.eventcenter.handle;

import X.C350500Dht;
import X.C352400Dkx;
import android.content.Context;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfSubmitFunction extends AbsASyncHandleFunction {
    public final Context LIZ;
    public final YaTaInstance LIZIZ;
    public final C352400Dkx LIZJ;
    public final BuyNowFragment LIZLLL;
    public final BuyNowViewModel LJ;
    public final C350500Dht LJFF;
    public Boolean LJI;
    public Map<?, ?> LJII;
    public Map<String, ? extends Object> LJIIIIZZ;
    public final Lazy LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0275  */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.0Dnk] */
    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0E62 r22, kotlin.jvm.functions.Function1<? super X.C0E66, kotlin.Unit> r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.eventcenter.handle.SelfSubmitFunction.LIZJ(X.0E62, kotlin.jvm.functions.Function1):void");
    }

    public SelfSubmitFunction(Context context, YaTaInstance yaTaInstance, C352400Dkx c352400Dkx, BuyNowFragment fragment, BuyNowViewModel buyNowViewModel, C350500Dht c350500Dht) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(buyNowViewModel, "buyNowViewModel");
        this.LIZ = context;
        this.LIZIZ = yaTaInstance;
        this.LIZJ = c352400Dkx;
        this.LIZLLL = fragment;
        this.LJ = buyNowViewModel;
        this.LJFF = c350500Dht;
        this.LJI = Boolean.FALSE;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(339));
    }
}
