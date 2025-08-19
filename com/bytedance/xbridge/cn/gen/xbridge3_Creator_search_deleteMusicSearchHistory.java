package com.bytedance.xbridge.cn.gen;

import X.AbstractC516800K8l;
import android.text.TextUtils;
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

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_deleteMusicSearchHistory {
    public static IDLXBridgeMethod create() {
        return new AbstractC516800K8l() { // from class: X.0K8o
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "search.deleteMusicSearchHistory";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object next;
                InterfaceC516820K8n params = (InterfaceC516820K8n) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Number type = params.getType();
                if (Intrinsics.areEqual((Object) type, (Object) 2)) {
                    C2239821Cen c2239821CenLJII = C2239821Cen.LJII();
                    ((ArrayList) c2239821CenLJII.LJFF).clear();
                    c2239821CenLJII.LJI();
                } else if (Intrinsics.areEqual((Object) type, (Object) 1)) {
                    List<MusicSearchHistory> listLIZLLL = C2239821Cen.LJII().LIZLLL();
                    Intrinsics.checkNotNullExpressionValue(listLIZLLL, "getSearchHistory(...)");
                    Iterator it = ((ArrayList) listLIZLLL).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (TextUtils.equals(((MusicSearchHistory) next).getKeyword(), params.getText())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C2239821Cen c2239821CenLJII2 = C2239821Cen.LJII();
                    ((ArrayList) c2239821CenLJII2.LJFF).remove(next);
                    c2239821CenLJII2.LJI();
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516790K8k.class);
                ((InterfaceC516790K8k) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
