package com.bytedance.xbridge.cn.gen;

import X.C0KIP;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_queryFreqVisitedUnreadByUid {
    public static IDLXBridgeMethod create() {
        return new C0KIP() { // from class: X.0KIS
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                ?? EmptyList;
                C0KIQ params = (C0KIQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str : params.getUidList()) {
                    Set<C19470910zo<String>> setQuery = C140R.b.query(str);
                    if (setQuery != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : setQuery) {
                            if (((C19470910zo) obj).LIZJ) {
                                arrayList.add(obj);
                            }
                        }
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            EmptyList.add(((C19470910zo) it.next()).LIZ);
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    linkedHashMap.put(str, EmptyList);
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KIO.class);
                ((C0KIO) xBaseModelCreateXModel).setUnReadData(linkedHashMap);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
