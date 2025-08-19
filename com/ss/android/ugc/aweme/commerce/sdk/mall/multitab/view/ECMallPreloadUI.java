package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view;

import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ECMallPreloadUI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECMallPreloadUI$preloadLayoutList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallPreloadUI$preloadLayoutList$2
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.List] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.layout.__res_0x7f0d0743), Integer.valueOf(R.layout.__res_0x7f0d343d)});
            }
            return (List) callScope.getCallResult().value;
        }
    });
}
