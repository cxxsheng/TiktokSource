package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497470oxi;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.experiment.PredictExp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_hotspot_predictSearch {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497470oxi() { // from class: X.0oxl
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1497480oxj params = (InterfaceC1497480oxj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strLIZJ = C21579419Qn.LIZJ();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null) {
                    Uri uriBuild = Uri.parse(params.getSearchSchema()).buildUpon().appendQueryParameter("is_predict", "true").appendQueryParameter("predict_id", strLIZJ).appendQueryParameter("predict_type", params.getPrefetchType()).build();
                    Intrinsics.checkNotNull(uriBuild);
                    if (PredictExp.LIZ()) {
                        C1IUN.LIZJ.LL().LIZ(uriBuild);
                    } else {
                        SmartRouter.buildRoute(ownerActivity, uriBuild.toString()).open();
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1497460oxh.class));
                    ((InterfaceC1497460oxh) xBaseModelCreateXModel).setPrefetchTag(strLIZJ);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
