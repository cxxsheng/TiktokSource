package com.bytedance.xbridge.cn.gen;

import X.AbstractC1119000f7H;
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
public class xbridge3_Creator_getDesktopGuideData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1119000f7H() { // from class: X.0f7I
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                long jLongValue;
                InterfaceC1119020f7J params = (InterfaceC1119020f7J) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String sceneName = params.getSceneName();
                String enterFrom = params.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = params.getSceneName();
                }
                String guideStyleType = params.getGuideStyleType();
                String passControlLevel = params.getPassControlLevel();
                if (passControlLevel == null) {
                    passControlLevel = LiveAudienceAvatarConfig.DEFAULT;
                }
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
                String enterFrom2 = params.getEnterFrom();
                if (enterFrom2 == null) {
                    enterFrom2 = params.getSceneName();
                }
                eventMapBuilderNewBuilder.appendParam("enter_form", enterFrom2);
                eventMapBuilderNewBuilder.appendParam("scene_name", params.getSceneName());
                eventMapBuilderNewBuilder.appendParam("event_name", this.a);
                eventMapBuilderNewBuilder.appendParam("status", "start");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_app_jsb_status_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.jsb.GetDesktopGuideDataMethod", "com.bytedance.android.ug.legacy.jsb.GetDesktopGuideDataMethod", "handle", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Lcom/bytedance/android/ug/legacy/jsb/AbsGetDesktopGuideDataMethodIDL$GetDesktopGuideDataParamModel;Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;)V", "0");
                DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                Long lLIZ = C200500jA.LIZ();
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 1440;
                }
                Long lValueOf = Long.valueOf(jLongValue);
                ALambdaS343S0300000_25 aLambdaS343S0300000_25 = new ALambdaS343S0300000_25(eventMapBuilderNewBuilder, (EventMapBuilder) this, (C1119010f7I) callback, (CompletionBlock<InterfaceC1118990f7G>) 3);
                desktopAppManager.getClass();
                DesktopAppManager.LJIILIIL(desktopRequestData, lValueOf, null, aLambdaS343S0300000_25);
            }
        };
    }
}
