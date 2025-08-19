package com.bytedance.android.shopping.sku.inner.repo.composer;

import X.C599702Fk;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.inner.repo.model.SkuPassThroughItem;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataExParamsComposer {
    public final SkuParams LIZ;
    public final String LIZIZ;
    public final SkuSchemaParams LIZJ;
    public final WeakReference<Object> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0827  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2189
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.inner.repo.composer.SkuYataExParamsComposer.LIZJ():java.util.Map");
    }

    public final List<SkuPassThroughItem> LIZIZ() {
        if (Intrinsics.areEqual(this.LIZIZ, "forDiff")) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String str = this.LIZ.getEventParams().get("entrance_info");
        final Map<String, String> eventParams = this.LIZ.getEventParams();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Lazy lazy = SkuPerformanceOpt.LIZ;
        if (BuyNowPerformanceOpt.LJIIIIZZ()) {
            if (this.LIZ.getActionType() == 2 || this.LIZ.getActionType() == 4) {
                LIZ("api.add.extra", linkedHashMap, new ALambdaS838S0100000_7(this, 981));
            }
            LIZ("api.sku.entrance_info", linkedHashMap, new ALambdaS838S0100000_7(this, 982));
        } else {
            LIZ("api.add.extra", linkedHashMap, new ALambdaS838S0100000_7(this, 983));
            LIZ("track.client.entrance_info", linkedHashMap, new ALambdaS105S1000000_7(str, 82));
            LIZ("url.order.log_data", linkedHashMap, new ALambdaS838S0100000_7(this, 984));
            LIZ("track.client", linkedHashMap, new Function0<String>() { // from class: com.bytedance.android.shopping.sku.inner.repo.composer.SkuYataExParamsComposer$getPassThrough$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(eventParams));
                    Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "null cannot be cast to non-null type kotlin.String");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
            });
            LIZ("api.sku.entrance_info", linkedHashMap, new ALambdaS838S0100000_7(this, 985));
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new SkuPassThroughItem(CollectionsKt__CollectionsJVMKt.listOf(entry.getKey()), (String) entry.getValue(), null));
        }
        return arrayList;
    }

    public final void LIZ(String str, Map map, Function0 function0) {
        SkuSchemaParams skuSchemaParams = this.LIZJ;
        if (skuSchemaParams == null || skuSchemaParams.getPassThroughToKeys().contains(str)) {
            map.put(str, function0.invoke());
        }
    }

    public SkuYataExParamsComposer(SkuParams skuParams, String skuUniqueId, SkuSchemaParams skuSchemaParams, WeakReference<Object> weakReference) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(skuUniqueId, "skuUniqueId");
        this.LIZ = skuParams;
        this.LIZIZ = skuUniqueId;
        this.LIZJ = skuSchemaParams;
        this.LIZLLL = weakReference;
    }
}
