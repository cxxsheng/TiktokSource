package com.bytedance.xbridge.cn.gen;

import X.AbstractC1012020cKj;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCardStats;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_dcardUpdateStats {
    public static IDLXBridgeMethod create() {
        return new AbstractC1012020cKj() { // from class: X.0cKg
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                PoiDcardStruct poiDcardStruct;
                InterfaceC1012010cKi params = (InterfaceC1012010cKi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Aweme aweme = (Aweme) C1012160cKx.LIZJ(this, Aweme.class);
                if (aweme != null && (poiDcardStruct = aweme.poiDcardStruct) != null) {
                    String str = poiDcardStruct.scene;
                    if (str != null && str.length() != 0) {
                        String aid = aweme.getAid();
                        if (aid != null && aid.length() != 0) {
                            DCardStats.Companion.getClass();
                            DCardStats dCardStats = DCardStats.allStats.get(aid);
                            if (dCardStats == null) {
                                dCardStats = new DCardStats();
                                dCardStats.setScene(str);
                            }
                            Boolean boolIsDislike = params.isDislike();
                            if (boolIsDislike != null) {
                                dCardStats.setDislike(boolIsDislike.booleanValue());
                            }
                            Boolean boolIsSkip = params.isSkip();
                            if (boolIsSkip != null) {
                                dCardStats.setSkip(boolIsSkip.booleanValue());
                            }
                            Number lastSelectTimestamp = params.getLastSelectTimestamp();
                            if (lastSelectTimestamp != null) {
                                dCardStats.setLastSelectTimestamp(lastSelectTimestamp.longValue());
                            }
                            List<String> poiIDs = params.getPoiIDs();
                            if (poiIDs != null) {
                                dCardStats.setPoiIds(new ArrayList<>(poiIDs));
                            }
                            C1011970cKe.LIZ(aid, dCardStats);
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012070cKo.class);
                            ((InterfaceC1012070cKo) xBaseModelCreateXModel).setCode(1);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "aweme id is null", null, 4, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "aweme has no scene.", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "No related aweme or no poi dcard struct found.", null, 4, null);
            }
        };
    }
}
