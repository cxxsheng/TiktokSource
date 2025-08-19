package com.bytedance.xbridge.cn.gen;

import X.AbstractC518940KGr;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayCacheHelper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayLocalCacheExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_getLocalAwemeProgress {
    public static IDLXBridgeMethod create() {
        return new AbstractC518940KGr() { // from class: X.0KGv
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                List<? extends InterfaceC518970KGu> listFilterNotNull;
                InterfaceC518970KGu interfaceC518970KGu;
                PlayProgressStruct playProgressStruct;
                InterfaceC518970KGu interfaceC518970KGu2;
                InterfaceC518930KGq params = (InterfaceC518930KGq) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                List<String> ids = params.getIds();
                InterfaceC518950KGs interfaceC518950KGs = (InterfaceC518950KGs) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC518950KGs.class));
                if (ids.isEmpty()) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC518950KGs, null, 2, null);
                    return;
                }
                boolean z = true;
                if (((C0KKE) ContinuePlayLocalCacheExp.LIZIZ.getValue()).LIZ() != 1 && !ContinuePlayDiskCacheExp.LIZ()) {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ids, 10));
                    for (String str : ids) {
                        Lazy lazy = ContinuePlayCacheHelper.LIZ;
                        PlayProgressStruct playProgressStructLIZLLL = ContinuePlayCacheHelper.LIZLLL(str);
                        if (playProgressStructLIZLLL != null) {
                            interfaceC518970KGu2 = (InterfaceC518970KGu) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC518970KGu.class));
                            interfaceC518970KGu2.setAwemeId(str);
                            interfaceC518970KGu2.setPlayProgress(Long.valueOf(playProgressStructLIZLLL.playProgress));
                            interfaceC518970KGu2.setLastModifiedTime(Long.valueOf(playProgressStructLIZLLL.lastModifiedTime));
                        } else {
                            interfaceC518970KGu2 = null;
                        }
                        arrayList.add(interfaceC518970KGu2);
                    }
                    listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                } else {
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ids, 10));
                    for (String str2 : ids) {
                        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(str2);
                        if (awemeById != null && (playProgressStruct = awemeById.playProgress) != null) {
                            interfaceC518970KGu = (InterfaceC518970KGu) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC518970KGu.class));
                            interfaceC518970KGu.setAwemeId(str2);
                            interfaceC518970KGu.setPlayProgress(Long.valueOf(playProgressStruct.playProgress));
                            interfaceC518970KGu.setLastModifiedTime(Long.valueOf(playProgressStruct.lastModifiedTime));
                        } else {
                            interfaceC518970KGu = null;
                        }
                        arrayList2.add(interfaceC518970KGu);
                    }
                    listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
                }
                interfaceC518950KGs.setItems(listFilterNotNull);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC518950KGs, null, 2, null);
            }
        };
    }
}
