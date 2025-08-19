package com.bytedance.xbridge.cn.gen;

import X.AbstractC1490880on5;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poi_f_task {
    public static IDLXBridgeMethod create() {
        return new AbstractC1490880on5() { // from class: X.0omy
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String str;
                Context context;
                ContextProviderFactory contextProviderFactory;
                InterfaceC1490820omz params = (InterfaceC1490820omz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String fTask = params.getF_task_type();
                String fTaskSceneName = params.getF_scene_type();
                if (Intrinsics.areEqual(fTaskSceneName, "f_normal_task")) {
                    str = "lifeservice_task_page";
                } else {
                    str = "lifeservice_task_game";
                }
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
                    XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                    if (contextProviderFactory3 != null) {
                        context = (Context) contextProviderFactory3.provideInstance(Context.class);
                    } else {
                        context = null;
                    }
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//detail");
                Bundle bundle = new Bundle();
                bundle.putString("video_from", "lifeservice_task_page");
                bundle.putString("enter_from", str);
                C16DW c16dw = new C16DW();
                Intrinsics.checkNotNullParameter(fTask, "fTask");
                c16dw.LJJLIIIJLLLLLLLZ = fTask;
                Intrinsics.checkNotNullParameter(fTaskSceneName, "fTaskSceneName");
                c16dw.LJJLIIJ = fTaskSceneName;
                bundle.putSerializable("poi_feed_param", c16dw.LIZIZ());
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1490830on0.class), null, 2, null);
            }
        };
    }
}
