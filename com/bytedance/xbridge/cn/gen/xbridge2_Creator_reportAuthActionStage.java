package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491950ooo;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.openplatform.auth.AuthMetric;
import com.ss.android.ugc.aweme.openplatform.auth.AuthModelManager;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_reportAuthActionStage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491950ooo() { // from class: X.0oor
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                AbstractC2334861GKz abstractC2334861GKz;
                InterfaceC1491970ooq params = (InterfaceC1491970ooq) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Lazy<AuthModelManager> lazy = AuthModelManager.LIZIZ;
                AuthModelManager authModelManagerLIZ = C1492000oot.LIZ();
                String authId = params.getAuthId();
                authModelManagerLIZ.getClass();
                Intrinsics.checkNotNullParameter(authId, "authId");
                AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) ((Map) authModelManagerLIZ.LIZ.getValue()).get(authId);
                String stage = params.getStage();
                if (authLevelViewModel != null) {
                    abstractC2334861GKz = authLevelViewModel.K;
                } else {
                    abstractC2334861GKz = null;
                }
                if (abstractC2334861GKz != null && stage != null) {
                    AuthMetric.LIZJ(authLevelViewModel.al1(), stage, params.getParams());
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1491940oon.class);
                    ((InterfaceC1491940oon) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1491940oon.class);
                ((InterfaceC1491940oon) xBaseModelCreateXModel2).setCode(0);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            }
        };
    }
}
