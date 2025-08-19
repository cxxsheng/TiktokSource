package com.bytedance.xbridge.cn.gen;

import X.C0KFN;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.example.ug.explore.api.widget.AppWidgetKey;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_luckycatRefreshWidget {
    public static IDLXBridgeMethod create() {
        return new C0KFN() { // from class: X.0KFQ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KFO params = (C0KFO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                List<String> installNameList = params.getInstallNameList();
                Bundle bundle = new Bundle();
                bundle.putString("data_from", "luckycatWidgetReload");
                Iterator<T> it = installNameList.iterator();
                while (it.hasNext()) {
                    AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ((String) it.next());
                    if (appWidgetKeyLIZIZ != null && appWidgetKeyLIZIZ.getValue().length() > 0) {
                        C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), bundle, appWidgetKeyLIZIZ);
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KFM.class));
                ((C0KFM) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
