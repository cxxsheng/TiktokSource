package com.bytedance.xbridge.cn.gen;

import X.AbstractC1119340f7p;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_luckycatIsCollectWidgetMeetFrequency {
    public static IDLXBridgeMethod create() {
        return new AbstractC1119340f7p() { // from class: X.0f7q
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1119360f7r params = (InterfaceC1119360f7r) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String enterFrom = params.getEnterFrom();
                DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Default_");
                String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                if (strTryGetDeviceId == null) {
                    strTryGetDeviceId = "empty";
                }
                sb.append(strTryGetDeviceId);
                sb.append('_');
                sb.append(System.currentTimeMillis());
                DesktopRequestData desktopRequestData = new DesktopRequestData("ug_incentive", enterFrom, "half_screen", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), null);
                ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(callback, (CompletionBlock<InterfaceC1119330f7o>) 12);
                desktopAppManager.getClass();
                DesktopAppManager.LIZ(desktopRequestData, null, false, null, aLambdaS962S0100000_25);
            }
        };
    }
}
