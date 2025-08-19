package com.bytedance.xbridge.cn.gen;

import X.C0KI9;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS218S1100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes38.dex */
public class xbridge3_Creator_startLiveFloatWindow {
    public static IDLXBridgeMethod create() {
        return new C0KI9() { // from class: X.16ML
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Long longOrNull;
                boolean zBooleanValue;
                C16MM params = (C16MM) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C01KH.LIZ()) {
                    new C0KI9() { // from class: X.0KI8
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, C16MM params2, CompletionBlock<C0KI0> callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            try {
                                try {
                                    ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                                    ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).LJ(params2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.br.l.met.xst2", "h", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            } finally {
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KI0.class);
                                ((C0KI0) xBaseModelCreateXModel).setCode(1);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                try {
                    try {
                        InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                        if (params.getRoomId() != null) {
                            HashMap<String, String> map = new HashMap<>();
                            String enterMethod = params.getEnterMethod();
                            if (enterMethod != null) {
                                map.put("enter_method", enterMethod);
                            }
                            String enterFromMerge = params.getEnterFromMerge();
                            if (enterFromMerge != null) {
                                map.put("enter_from_merge", enterFromMerge);
                            }
                            if (params.getExtraParams() instanceof Map) {
                                Object extraParams = params.getExtraParams();
                                Intrinsics.checkNotNull(extraParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                                map.putAll((Map) extraParams);
                            }
                            String roomId = params.getRoomId();
                            if (roomId != null) {
                                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId);
                            } else {
                                longOrNull = null;
                            }
                            innerFloatExtra.setEnterRoomId(longOrNull);
                            Boolean boolIsMute = params.isMute();
                            if (boolIsMute != null) {
                                zBooleanValue = boolIsMute.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            innerFloatExtra.setMute(zBooleanValue);
                            innerFloatExtra.setMobParams(map);
                            String schema = params.getSchema();
                            if (schema != null) {
                                InnerContextEntity.UserCustomJump userCustomJump = new InnerContextEntity.UserCustomJump();
                                userCustomJump.setEnable(true);
                                userCustomJump.setAction(new ALambdaS218S1100000_42(schema, params, 3));
                                innerFloatExtra.setUserCustomJump(userCustomJump);
                            }
                        }
                        C934570aJo.LIZIZ(innerFloatExtra);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.br.xst2", "h", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } finally {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KI0.class);
                    ((C0KI0) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
            }
        };
    }
}
