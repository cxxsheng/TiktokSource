package com.bytedance.xbridge.cn.gen;

import X.AbstractC1119060f7N;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.ALambdaS343S0300000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_checkDesktopGuideCanShow {
    public static IDLXBridgeMethod create() {
        return new AbstractC1119060f7N() { // from class: X.0f7M
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                long jLongValue;
                InterfaceC1119080f7P params = (InterfaceC1119080f7P) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String sceneName = params.getSceneName();
                String enterFrom = params.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = sceneName;
                }
                String passControlLevel = params.getPassControlLevel();
                if (passControlLevel == null) {
                    passControlLevel = LiveAudienceAvatarConfig.DEFAULT;
                }
                String guideStyleType = params.getGuideStyleType();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Default_");
                String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                if (strTryGetDeviceId == null) {
                    strTryGetDeviceId = "empty";
                }
                sb.append(strTryGetDeviceId);
                sb.append('_');
                sb.append(System.currentTimeMillis());
                DesktopRequestData desktopRequestData = new DesktopRequestData(sceneName, enterFrom, guideStyleType, passControlLevel, "0", StringBuilderCache.release(sb), null);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_form", enterFrom);
                eventMapBuilderNewBuilder.appendParam("scene_name", sceneName);
                eventMapBuilderNewBuilder.appendParam("event_name", this.a);
                eventMapBuilderNewBuilder.appendParam("status", "start");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_app_jsb_status_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.jsb.CheckDesktopGuideCanShowMethod", "com.bytedance.android.ug.legacy.jsb.CheckDesktopGuideCanShowMethod", "handle", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Lcom/bytedance/android/ug/legacy/jsb/AbsCheckDesktopGuideCanShowMethodIDL$CheckDesktopGuideCanShowParamModel;Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;)V", "0");
                DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                Long lLIZ = C200500jA.LIZ();
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 1440;
                }
                Long lValueOf = Long.valueOf(jLongValue);
                ALambdaS343S0300000_25 aLambdaS343S0300000_25 = new ALambdaS343S0300000_25(eventMapBuilderNewBuilder, (EventMapBuilder) this, (C1119050f7M) callback, (CompletionBlock<InterfaceC1119070f7O>) 2);
                desktopAppManager.getClass();
                DesktopAppManager.LIZ(desktopRequestData, null, true, lValueOf, aLambdaS343S0300000_25);
            }
        };
    }
}
