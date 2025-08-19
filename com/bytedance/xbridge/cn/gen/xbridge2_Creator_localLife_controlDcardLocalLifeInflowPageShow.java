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
import defpackage.j0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_localLife_controlDcardLocalLifeInflowPageShow {
    public static IDLXBridgeMethod create() {
        return new j0() { // from class: X.0cLE
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1012380cLJ params = (InterfaceC1012380cLJ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Boolean boolLJFF = DCardSettings.LIZ().LJFF();
                if (boolLJFF != null && boolLJFF.booleanValue()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "native rollback", null, 4, null);
                    return;
                }
                if (TextUtils.isEmpty(params.getScene())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "have no scene", null, 4, null);
                    return;
                }
                String scene = params.getScene();
                if (Intrinsics.areEqual(scene, "show")) {
                    EventBusWrapper.post(new C1011890cKW("show"));
                } else if (Intrinsics.areEqual(scene, "hide")) {
                    EventBusWrapper.post(new C1011890cKW("hide"));
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1012360cLH.class);
                ((InterfaceC1012360cLH) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
