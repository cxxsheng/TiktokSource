package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.p1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_showHotspotWidgetGuide {
    public static IDLXBridgeMethod create() {
        return new p1() { // from class: X.0KAb
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0esK] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                new Object() { // from class: X.0esK
                    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
                    public final void LIZ() {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        CallResult callResult = callScope.getCallResult();
                        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 126);
                        JSONObject jSONObjectPut = new JSONObject().put("size", "medium");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Default_");
                        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                        if (strTryGetDeviceId == null) {
                            strTryGetDeviceId = "empty";
                        }
                        sb.append(strTryGetDeviceId);
                        sb.append('_');
                        sb.append(System.currentTimeMillis());
                        DesktopRequestData desktopRequestData = new DesktopRequestData("hotspot_board", "hot_search_combine", "snackbar", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), jSONObjectPut);
                        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(aLambdaS909S0100000_25, (Function1<? super Boolean, Unit>) 54);
                        desktopAppManager.getClass();
                        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS941S0100000_4);
                        ?? r1 = Unit.INSTANCE;
                        callResult.value = r1;
                        callScope.setHasMatched(true);
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = r1;
                        }
                        callScope.getCallResult();
                    }
                }.LIZ();
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0KAZ.class), null, 2, null);
            }
        };
    }
}
