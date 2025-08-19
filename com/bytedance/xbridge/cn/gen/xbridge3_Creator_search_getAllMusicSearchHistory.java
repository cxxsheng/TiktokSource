package com.bytedance.xbridge.cn.gen;

import X.AbstractC557001zZ;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public class xbridge3_Creator_search_getAllMusicSearchHistory {
    public static IDLXBridgeMethod create() {
        return new AbstractC557001zZ() { // from class: X.01zc
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "search.getAllMusicSearchHistory";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ArrayList arrayList = new ArrayList();
                List<MusicSearchHistory> listLIZLLL = C2239821Cen.LJII().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(listLIZLLL, "getSearchHistory(...)");
                Iterator it = ((ArrayList) listLIZLLL).iterator();
                while (it.hasNext()) {
                    MusicSearchHistory musicSearchHistory = (MusicSearchHistory) it.next();
                    String keyword = musicSearchHistory.getKeyword();
                    if (keyword != null && !StringsKt__StringsKt.isBlank(keyword)) {
                        String keyword2 = musicSearchHistory.getKeyword();
                        Intrinsics.checkNotNull(keyword2);
                        arrayList.add(keyword2);
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC556901zY.class);
                InterfaceC556901zY interfaceC556901zY = (InterfaceC556901zY) xBaseModelCreateXModel;
                interfaceC556901zY.setCode(1);
                interfaceC556901zY.setData(arrayList);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
