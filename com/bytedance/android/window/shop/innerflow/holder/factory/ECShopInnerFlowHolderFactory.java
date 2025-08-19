package com.bytedance.android.window.shop.innerflow.holder.factory;

import X.AbstractC608080NmN;
import X.AbstractC608220Nmb;
import X.C611510Nru;
import android.app.Activity;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowHolderFactory {
    public static final Map<Integer, Function1<Activity, AbstractC608080NmN<? extends AbstractC608220Nmb>>> LIZ;

    static {
        C611510Nru c611510Nru = C611510Nru.LIZ;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(2, new ECShopInnerFlowHolderFactory$holderGenerators$1(c611510Nru)), TuplesKt.to(3, new ECShopInnerFlowHolderFactory$holderGenerators$2(c611510Nru)), TuplesKt.to(4, new ECShopInnerFlowHolderFactory$holderGenerators$3(c611510Nru)));
    }
}
