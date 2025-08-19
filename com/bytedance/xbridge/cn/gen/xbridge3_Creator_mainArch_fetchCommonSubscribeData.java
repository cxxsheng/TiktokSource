package com.bytedance.xbridge.cn.gen;

import X.AbstractC516400K6x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeGetResponse;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModule;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public class xbridge3_Creator_mainArch_fetchCommonSubscribeData {
    public static IDLXBridgeMethod create() {
        return new AbstractC516400K6x() { // from class: X.0FW9
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C0FWA params = (C0FWA) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C390120FBf.LIZ()) {
                    InterfaceC389700F9p<SubscribeGetResponse> interfaceC389700F9p = new InterfaceC389700F9p<SubscribeGetResponse>() { // from class: X.0cBK
                        @Override // X.InterfaceC389700F9p
                        public final void onFailure(Throwable th) {
                            String message;
                            int i;
                            String message2;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            if (Intrinsics.areEqual(message, "no_permission")) {
                                i = -1;
                            } else {
                                i = 0;
                            }
                            CompletionBlock<InterfaceC516410K6y> completionBlock = callback;
                            if (th == null || (message2 = th.getMessage()) == null) {
                                message2 = "";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, message2, null, 4, null);
                        }

                        @Override // X.InterfaceC389700F9p
                        public final void onSuccess(SubscribeGetResponse subscribeGetResponse) {
                            CompletionBlock<InterfaceC516410K6y> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516410K6y.class);
                            InterfaceC516410K6y interfaceC516410K6y = (InterfaceC516410K6y) xBaseModelCreateXModel;
                            try {
                                Json jsonJson$default = JsonKt.Json$default(null, AFLambdaS360S0000000_8.get$arr$(195), 1, null);
                                SerializersModule serializersModule = jsonJson$default.getSerializersModule();
                                KType kTypeNullableTypeOf = Reflection.nullableTypeOf(SubscribeGetResponse.class);
                                MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                                interfaceC516410K6y.setResponseObject(C01ZO.LIZIZ(new JSONObject(jsonJson$default.encodeToString(SerializersKt.serializer(serializersModule, kTypeNullableTypeOf), subscribeGetResponse))));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.com60.br.MainArchFetchCommonSubscribeDataMethodIDL$handleByKmp$fetchCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    };
                    ICommonSubscribeService iCommonSubscribeService = (ICommonSubscribeService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribeService.class));
                    if (iCommonSubscribeService != null) {
                        iCommonSubscribeService.LJJL(params.getServiceAccountId(), interfaceC389700F9p);
                        return;
                    }
                    return;
                }
                C0FVR.LIZIZ.LJI(params.getServiceAccountId(), new InterfaceC390170FBk<com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse>() { // from class: X.0K6z
                    @Override // X.InterfaceC390170FBk
                    public final void onFailure(Throwable th) {
                        String message;
                        int i;
                        String message2;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        if (Intrinsics.areEqual(message, "no_permission")) {
                            i = -1;
                        } else {
                            i = 0;
                        }
                        CompletionBlock<InterfaceC516410K6y> completionBlock = callback;
                        if (th == null || (message2 = th.getMessage()) == null) {
                            message2 = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, message2, null, 4, null);
                    }

                    @Override // X.InterfaceC390170FBk
                    public final void onSuccess(com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse subscribeGetResponse) {
                        Map<String, ? extends Object> mapLIZIZ;
                        JSONObject jSONObject;
                        CompletionBlock<InterfaceC516410K6y> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516410K6y.class);
                        InterfaceC516410K6y interfaceC516410K6y = (InterfaceC516410K6y) xBaseModelCreateXModel;
                        if (subscribeGetResponse != null && (jSONObject = FormatExtensionKtKt.toJSONObject(subscribeGetResponse)) != null) {
                            mapLIZIZ = C01ZO.LIZIZ(jSONObject);
                        } else {
                            mapLIZIZ = null;
                        }
                        interfaceC516410K6y.setResponseObject(mapLIZIZ);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                });
            }
        };
    }
}
