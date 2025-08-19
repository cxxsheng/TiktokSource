package com.bytedance.xbridge.cn.gen;

import X.AbstractC20789916Gw;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_deleteAlbumPhotoMethod {
    public static IDLXBridgeMethod create() {
        return new AbstractC20789916Gw() { // from class: X.16Gv
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Iterator<PhotoData> it;
                AlbumPageInfo albumPageInfo;
                List<PhotoData> photoData;
                PhotoData photoData2;
                InterfaceC20790016Gx params = (InterfaceC20790016Gx) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (params.getPoiEnterId().length() > 0) {
                    JSONObject jSONObject = new JSONObject(params.getErrorPhoto());
                    String tabId = jSONObject.optString("tab_id");
                    int iOptInt = jSONObject.optInt("index", -1);
                    if (iOptInt < 0) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "error photo index is invalid", null, 4, null);
                        return;
                    }
                    String key = params.getPoiEnterId();
                    Intrinsics.checkNotNull(tabId);
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    ConcurrentHashMap<String, HashMap<String, AlbumPageInfo>> concurrentHashMap = C20790116Gy.LIZ;
                    if (concurrentHashMap.containsKey(key)) {
                        ConcurrentHashMap<String, List<PhotoData>> concurrentHashMap2 = C20790116Gy.LIZIZ;
                        if (concurrentHashMap2.containsKey(key)) {
                            HashMap<String, AlbumPageInfo> map = concurrentHashMap.get(key);
                            List<PhotoData> list = concurrentHashMap2.get(key);
                            if (map != null && (albumPageInfo = map.get(tabId)) != null && (photoData = albumPageInfo.getPhotoData()) != null && (photoData2 = photoData.get(iOptInt)) != null) {
                                photoData2.setSelected(false);
                            }
                            if (list != null && (it = list.iterator()) != null) {
                                while (it.hasNext()) {
                                    Integer index = it.next().getIndex();
                                    if (index != null && index.intValue() == iOptInt) {
                                        it.remove();
                                    }
                                }
                                C20790116Gy.LIZJ.put(key, Boolean.TRUE);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC20790216Gz.class), null, 2, null);
                                return;
                            }
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "error photo not find", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "poiEnterId is empty", null, 4, null);
            }
        };
    }
}
