package com.bytedance.xbridge.cn.gen;

import X.AbstractC1388690m8G;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_fetchEffect {
    public static IDLXBridgeMethod create() {
        return new AbstractC1388690m8G() { // from class: X.0m8F
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final InterfaceC1388700m8H params = (InterfaceC1388700m8H) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                C0GU1 c0gu1 = (C0GU1) contextProviderFactory.provideInstance(C0GU1.class);
                if (c0gu1 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "IEffectPlatform not found", null, 4, null);
                    return;
                }
                final C706280RgN c706280RgN = (C706280RgN) contextProviderFactory.provideInstance(C706280RgN.class);
                if (c706280RgN == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "BulletViewProvider not found", null, 4, null);
                    return;
                }
                final DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "DynamicRecordContext not found", null, 4, null);
                } else {
                    C2268221DjV.LIZ().LJIILLIIL().getEffectService().stickerFetcher(c0gu1).fetchEffect(params.getEffectID(), "", new IEffectDownloadProgressListener() { // from class: X.0m8I
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect) {
                            C1388880m8Z.LIZLLL(c706280RgN, params.getCallID(), 1, 0, 0, "onStart");
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect) {
                            Effect effect2 = effect;
                            if (effect2 != null) {
                                DynamicRecordContext dynamicRecordContext2 = dynamicRecordContext;
                                InterfaceC1388700m8H interfaceC1388700m8H = params;
                                C706280RgN c706280RgN2 = c706280RgN;
                                dynamicRecordContext2.g.LIZJ(effect2, interfaceC1388700m8H.getEffectID());
                                C1388880m8Z.LIZLLL(c706280RgN2, interfaceC1388700m8H.getCallID(), 3, 0, 100, "onSuccess");
                                return;
                            }
                            C1388880m8Z.LIZLLL(c706280RgN, params.getCallID(), 3, -1, 100, "onSuccess, effect is null");
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C706280RgN c706280RgN2 = c706280RgN;
                            String callID = params.getCallID();
                            int errorCode = e.getErrorCode();
                            String msg = e.getMsg();
                            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                            C1388880m8Z.LIZLLL(c706280RgN2, callID, 3, errorCode, 0, msg);
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                        public final void onProgress(Effect effect, int i, long j) {
                            C1388880m8Z.LIZLLL(c706280RgN, params.getCallID(), 2, 0, i, "onProgress");
                        }
                    });
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1388720m8J.class), null, 2, null);
                }
            }
        };
    }
}
