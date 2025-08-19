package com.bytedance.xbridge.cn.gen;

import X.AbstractC20789416Gr;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_getAlbumErrorPhotosMethod {
    public static IDLXBridgeMethod create() {
        return new AbstractC20789416Gr() { // from class: X.16Gq
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String string;
                String string2;
                InterfaceC20789516Gs params = (InterfaceC20789516Gs) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (params.getPoiEnterId().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "poiEnterId is empty", null, 4, null);
                    return;
                }
                String key = params.getPoiEnterId();
                Intrinsics.checkNotNullParameter(key, "key");
                List<PhotoData> arrayList = C20790116Gy.LIZIZ.get(key);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<PhotoData> it = arrayList.iterator();
                while (true) {
                    String string3 = null;
                    if (it.hasNext()) {
                        PhotoData next = it.next();
                        Pair[] pairArr = new Pair[12];
                        pairArr[0] = TuplesKt.to("url", next.getUrlJEPG());
                        Float picScore = next.getPicScore();
                        if (picScore != null) {
                            string = picScore.toString();
                        } else {
                            string = null;
                        }
                        pairArr[1] = TuplesKt.to("pic_quality_confidence", string);
                        Float picScore2 = next.getPicScore();
                        if (picScore2 != null) {
                            string2 = picScore2.toString();
                        } else {
                            string2 = null;
                        }
                        pairArr[2] = TuplesKt.to("pic_score", string2);
                        pairArr[3] = TuplesKt.to("pic_source", next.getPicSource());
                        Integer picSourceInt = next.getPicSourceInt();
                        if (picSourceInt != null) {
                            string3 = picSourceInt.toString();
                        }
                        pairArr[4] = TuplesKt.to("source", string3);
                        pairArr[5] = TuplesKt.to("tab_name", next.getTabName());
                        pairArr[6] = TuplesKt.to("uploader_id", next.getUpLoaderId());
                        pairArr[7] = TuplesKt.to("uploader_nick_name", next.getUpLoaderName());
                        pairArr[8] = TuplesKt.to("uri", next.getUri());
                        pairArr[9] = TuplesKt.to("pic_id", next.getPicId());
                        pairArr[10] = TuplesKt.to("tab_id", next.getTabId());
                        pairArr[11] = TuplesKt.to("index", String.valueOf(next.getIndex()));
                        arrayList2.add(MapsKt__MapsKt.hashMapOf(pairArr));
                    } else {
                        InterfaceC20789616Gt interfaceC20789616Gt = (InterfaceC20789616Gt) XBridgeKTXKt.createXModel(InterfaceC20789616Gt.class);
                        interfaceC20789616Gt.setErrorPhotos(SerializeUtilKt.stringify(arrayList2));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC20789616Gt, null, 2, null);
                        return;
                    }
                }
            }
        };
    }
}
