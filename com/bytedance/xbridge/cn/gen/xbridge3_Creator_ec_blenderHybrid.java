package com.bytedance.xbridge.cn.gen;

import X.AbstractC533201vj;
import android.app.Activity;
import com.bytedance.android.blender.base.core.ECBlenderActivity;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_ec_blenderHybrid {
    public static IDLXBridgeMethod create() {
        return new AbstractC533201vj() { // from class: X.01x9
            public final ConcurrentHashMap<String, InterfaceC541901x8> d;

            {
                ConcurrentHashMap<String, InterfaceC541901x8> concurrentHashMap = new ConcurrentHashMap<>();
                this.d = concurrentHashMap;
                concurrentHashMap.put("executeAtomicAbility", new InterfaceC541901x8() { // from class: X.01x7
                    @Override // X.InterfaceC541901x8
                    public final void LIZ(C1EGP c1egp, IBDXBridgeContext bridgeContext, InterfaceC533501vm params, CompletionBlock<InterfaceC533001vh> callback) {
                        AnonymousClass0294 anonymousClass0294;
                        String str;
                        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        String service = params.getService();
                        if (StringExtKt.isNotNullOrEmpty(service) && (anonymousClass0294 = (AnonymousClass0294) c1egp.getService(AnonymousClass0294.class)) != null) {
                            String str2 = "";
                            if (service == null) {
                                str = "";
                            } else {
                                str = service;
                            }
                            InterfaceC542101xA interfaceC542101xALJJIL = anonymousClass0294.LJJIL(str);
                            if (interfaceC542101xALJJIL != null && StringExtKt.isNotNullOrEmpty(params.getAction())) {
                                String action = params.getAction();
                                if (action != null) {
                                    str2 = action;
                                }
                                interfaceC542101xALJJIL.LIZ(new C413401cP(str2, params.getParams()), c1egp, bridgeContext, new C533101vi(callback));
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("no match service for ");
                            sb.append(service);
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                        }
                    }
                });
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC533401vl params = (InterfaceC533401vl) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String function = params.getFunction();
                    InterfaceC533501vm params2 = params.getParams();
                    C1EGP c1egp = (C1EGP) bridgeContext.getService(C1EGP.class);
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (c1egp == null) {
                        String str = Logger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("not found blenderContext, pageActivity: ");
                        sb.append(ownerActivity);
                        sb.append(", activity already destroyed, currentTimestamp: ");
                        sb.append(System.currentTimeMillis());
                        sb.append(" hybridParams: ");
                        sb.append(params2);
                        Logger.LJ(StringBuilderCache.release(sb), "HybridContextError");
                        if ((ownerActivity instanceof ECBlenderActivity) && ((ECBlenderActivity) ownerActivity).isDestroyed()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("activity already destroyed, currentTimestamp: ");
                            sb2.append(System.currentTimeMillis());
                            sb2.append(" hybridParams: ");
                            sb2.append(params2);
                            Logger.LJ(StringBuilderCache.release(sb2), "BlenderHybridContextError");
                            return;
                        }
                        return;
                    }
                    InterfaceC541901x8 interfaceC541901x8 = this.d.get(function);
                    if (interfaceC541901x8 != null) {
                        interfaceC541901x8.LIZ(c1egp, bridgeContext, params2, callback);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.br.ecb9", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZIZ("[engine][jsb] jsb error", th);
                }
            }
        };
    }
}
