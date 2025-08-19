package com.bytedance.xbridge.cn.gen;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.dcard.DCardSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.l0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_localLife_loadDcardLocalLifeInflowPage {
    public static IDLXBridgeMethod create() {
        return new l0() { // from class: X.0cLF
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1012350cLG params = (InterfaceC1012350cLG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Boolean boolLJFF = DCardSettings.LIZ().LJFF();
                if (boolLJFF != null && boolLJFF.booleanValue()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -99, "native rollback", null, 4, null);
                    return;
                }
                if (TextUtils.isEmpty(params.getSchema())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "schema is empty", null, 4, null);
                    return;
                }
                EventBusWrapper.post(new C1011840cKR(params.getSchema(), params.getInitialData()));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012370cLI.class);
                ((InterfaceC1012370cLI) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
