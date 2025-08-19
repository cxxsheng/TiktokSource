package com.bytedance.xbridge.cn.gen;

import O.O;
import X.AbstractC517910KCs;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_pad_handoff {
    public static IDLXBridgeMethod create() {
        return new AbstractC517910KCs() { // from class: X.0KOu
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC517920KCt params = (InterfaceC517920KCt) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C109X.LIZLLL("PadHandoffMethodImpl", O.C("params url=", params.getUrl()));
                C0L3C.LIZIZ.LIZIZ(params.getUrl());
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "pitaya24");
                eventMapBuilderNewBuilder.appendParam("from_device_type", "phone");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("call_device_connect_ability", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.screen_cast.idl.PadHandoffMethodImpl", "com.ss.android.ugc.aweme.pad_impl.screen_cast.idl.PadHandoffMethodImpl", "handle", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Lcom/ss/android/ugc/aweme/pad_impl/screen_cast/idl/AbsPadHandoffMethodIDL$PadHandoffParamModel;Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;)V", "0");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC517930KCu.class), null, 2, null);
            }
        };
    }
}
