package com.bytedance.xbridge.cn.gen;

import X.AbstractC523001u5;
import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_sendFEPageLifeCycle {
    public static IDLXBridgeMethod create() {
        return new AbstractC523001u5() { // from class: X.0fEh
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object obj;
                Object obj2;
                Object obj3;
                InterfaceC1123610fEi params = (InterfaceC1123610fEi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(params.getStatus(), "onSuccess") && Intrinsics.areEqual(params.getEnterFrom(), "yumme_watch_later_anchor") && Intrinsics.areEqual(params.getPageName(), "weekly_recommend_page")) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("type", "weekly_landing");
                    Map<String, Object> extra = params.getExtra();
                    if (extra != null) {
                        obj = extra.get("gd_label");
                    } else {
                        obj = null;
                    }
                    eventMapBuilder.appendParam("gd_label", obj);
                    Map<String, Object> extra2 = params.getExtra();
                    if (extra2 != null) {
                        obj2 = extra2.get("source_gids");
                    } else {
                        obj2 = null;
                    }
                    eventMapBuilder.appendParam("source_gids", obj2);
                    Map<String, Object> extra3 = params.getExtra();
                    if (extra3 != null) {
                        obj3 = extra3.get("gids");
                    } else {
                        obj3 = null;
                    }
                    eventMapBuilder.appendParam("gids", obj3);
                    eventMapBuilder.appendParam("duration", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_info_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.jsb.UgSendFEPageLifeCycleMethod", "com.ss.android.ugc.aweme.ml.video.channel.jsb.UgSendFEPageLifeCycleMethod", "handle", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Lcom/ss/android/ugc/aweme/ml/video/channel/jsb/AbsUgSendFEPageLifeCycleMethodIDL$UgSendFEPageLifeCycleParamModel;Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;)V", "0");
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC523101u6.class);
                    ((InterfaceC523101u6) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
                if (Intrinsics.areEqual(params.getStatus(), "onStart") && Intrinsics.areEqual(params.getPageName(), "yumme_billboard_popup")) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (ownerActivity == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
                        return;
                    }
                    DialogShowingManager.Companion.getInstance(ownerActivity).setWeeklyRecommendPanelShowing(true);
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC523101u6.class);
                    ((InterfaceC523101u6) xBaseModelCreateXModel2).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                }
                if (!Intrinsics.areEqual(params.getStatus(), "onRelease") || !Intrinsics.areEqual(params.getPageName(), "yumme_billboard_popup")) {
                    return;
                }
                Activity ownerActivity2 = bridgeContext.getOwnerActivity();
                if (ownerActivity2 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
                    return;
                }
                DialogShowingManager.Companion.getInstance(ownerActivity2).setWeeklyRecommendPanelShowing(false);
                XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC523101u6.class);
                ((InterfaceC523101u6) xBaseModelCreateXModel3).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
            }
        };
    }
}
