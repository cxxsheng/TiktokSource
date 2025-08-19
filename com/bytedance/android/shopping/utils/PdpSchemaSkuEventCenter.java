package com.bytedance.android.shopping.utils;

import X.C0D11;
import X.C0D1E;
import X.C0D1F;
import X.C336450D0u;
import X.C336460D0v;
import X.C336470D0w;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.model.sku.SkuSchemaCategory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpSchemaSkuEventCenter {
    public final AnchorV4VM LIZ;
    public final Map<String, IECJsEventSubscriber> LIZIZ;
    public final Map<String, C0D11> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SkuSchemaCategory.KEY_BIZ_CONTEXT);
        sb.append(".scene_type");
        StringBuilderCache.release(sb);
    }

    public final boolean LIZ(JSONObject jSONObject) {
        return this.LIZJ.containsKey(jSONObject.optString("sku_session_id"));
    }

    public PdpSchemaSkuEventCenter(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1035));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1036));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1034));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1033));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1032));
    }

    public final void LIZIZ(String str, IECJsEventSubscriber iECJsEventSubscriber) {
        if (this.LIZIZ.containsKey(str)) {
            return;
        }
        ECLiveHybridUtil.registerJsEventSubscriber(str, iECJsEventSubscriber);
        this.LIZIZ.put(str, iECJsEventSubscriber);
    }

    public final void LIZJ(String skuSessionId, C0D11 eventParams) {
        Intrinsics.checkNotNullParameter(skuSessionId, "skuSessionId");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (skuSessionId.length() == 0) {
            return;
        }
        LIZIZ("ecom.sku.buynow", (C336450D0u) this.LJI.getValue());
        LIZIZ("ecom.sku.show", (C336460D0v) this.LIZLLL.getValue());
        LIZIZ("ecom.sku.dismiss", (C336470D0w) this.LJFF.getValue());
        LIZIZ("ecom.sku.spec.change", (C0D1E) this.LJ.getValue());
        LIZIZ("ecom.sku.add.cart", (C0D1F) this.LJII.getValue());
        this.LIZJ.put(skuSessionId, eventParams);
    }
}
