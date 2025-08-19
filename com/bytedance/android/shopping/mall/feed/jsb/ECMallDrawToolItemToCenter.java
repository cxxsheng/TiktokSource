package com.bytedance.android.shopping.mall.feed.jsb;

import X.AbstractC590900Mzl;
import X.C0N0A;
import X.C584940Mq9;
import X.InterfaceC497900JXt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.headercard.HeaderCardViewHolder;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallDrawToolItemToCenter extends C0N0A {
    public final String d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallDrawToolItemToCenter(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = "ec.mallDrawToolItemToCenter";
    }

    @Override // X.C0N0A
    public final void LJ(IBDXBridgeContext bridgeContext, C584940Mq9 mallJsbContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        String str;
        boolean z;
        BaseViewHolder baseViewHolderFindViewHolderById;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = params.get("componentID");
        Object obj2 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            linkedHashMap.put("code", 0);
            linkedHashMap.put("data", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err_message", "componentID is null or empty.")));
            callback.invoke(linkedHashMap);
            return;
        }
        ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
        if (eCHybridListEngine != null) {
            baseViewHolderFindViewHolderById = eCHybridListEngine.findViewHolderById("multi_in_one_section", "multi_in_one_item");
        } else {
            baseViewHolderFindViewHolderById = null;
        }
        if (baseViewHolderFindViewHolderById instanceof HeaderCardViewHolder) {
            HeaderCardViewHolder headerCardViewHolder = (HeaderCardViewHolder) baseViewHolderFindViewHolderById;
            headerCardViewHolder.getClass();
            Iterator it = ((ArrayList) headerCardViewHolder.f7172t).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((AbstractC590900Mzl) next).getName(), "TOOL_AREA")) {
                    obj2 = next;
                    break;
                }
            }
            Object obj3 = (AbstractC590900Mzl) obj2;
            if (obj3 instanceof InterfaceC497900JXt) {
                ((InterfaceC497900JXt) obj3).LIZIZ(str, new ALambdaS474S0200000_1((Map) linkedHashMap, (Map<String, Object>) callback, (IDLXBridgeMethod.Callback) 5));
                return;
            }
            linkedHashMap.put("code", 1);
            linkedHashMap.put("data", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err_message", "can't find native toolAreaComponent")));
            callback.invoke(linkedHashMap);
            return;
        }
        linkedHashMap.put("code", 1);
        linkedHashMap.put("data", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err_message", "can't find native header card")));
        callback.invoke(linkedHashMap);
    }
}
