package com.bytedance.xbridge.cn.gen;

import X.AbstractC1008110cEQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public class xbridge3_Creator_atomicTask_changeUIComponentState {
    public static IDLXBridgeMethod create() {
        return new AbstractC1008110cEQ() { // from class: X.0cEO
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Type inference failed for: r0v62, types: [X.0cEP] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Boolean boolValueOf;
                int i;
                C781300Ue5 c781300Ue5LIZLLL;
                Boolean boolValueOf2;
                int i2;
                InterfaceC1008120cER params = (InterfaceC1008120cER) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1008110cEQ() { // from class: X.0cEP
                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1008120cER params2, CompletionBlock<InterfaceC1008130cES> callback2) {
                            Boolean boolLJII;
                            Boolean boolLJII2;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            InterfaceC1006410cBg interfaceC1006410cBg = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                            Integer num = 1;
                            if (interfaceC1006410cBg != null) {
                                params2.getPageType();
                                if (interfaceC1006410cBg.LIZJ()) {
                                    String action = params2.getAction();
                                    switch (action.hashCode()) {
                                        case -1326163038:
                                            if (action.equals("on_hide")) {
                                                InterfaceC1006410cBg interfaceC1006410cBg2 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                                if (interfaceC1006410cBg2 != null) {
                                                    params2.getPageType();
                                                    params2.getAction();
                                                    params2.getUiComponentType();
                                                    params2.getUiComponentId();
                                                    Intrinsics.areEqual(params2.getColdLimit(), Boolean.TRUE);
                                                    interfaceC1006410cBg2.LJII();
                                                }
                                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class)), null, 2, null);
                                                return;
                                            }
                                            break;
                                        case -1325835939:
                                            if (action.equals("on_show")) {
                                                InterfaceC1006410cBg interfaceC1006410cBg3 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                                if (interfaceC1006410cBg3 != null) {
                                                    params2.getPageType();
                                                    params2.getAction();
                                                    params2.getUiComponentType();
                                                    params2.getUiComponentId();
                                                    Intrinsics.areEqual(params2.getColdLimit(), Boolean.TRUE);
                                                    interfaceC1006410cBg3.LJII();
                                                }
                                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class)), null, 2, null);
                                                return;
                                            }
                                            break;
                                        case -126454260:
                                            if (action.equals("can_show")) {
                                                InterfaceC1006410cBg interfaceC1006410cBg4 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                                if (interfaceC1006410cBg4 != null) {
                                                    params2.getPageType();
                                                    params2.getAction();
                                                    params2.getUiComponentType();
                                                    params2.getUiComponentId();
                                                    Intrinsics.areEqual(params2.getColdLimit(), Boolean.TRUE);
                                                    boolLJII2 = interfaceC1006410cBg4.LJII();
                                                } else {
                                                    boolLJII2 = null;
                                                }
                                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class));
                                                InterfaceC1008130cES interfaceC1008130cES = (InterfaceC1008130cES) xBaseModelCreateXModel;
                                                if (!Intrinsics.areEqual(boolLJII2, Boolean.TRUE)) {
                                                    num = 0;
                                                }
                                                interfaceC1008130cES.setActionCode(num);
                                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                                return;
                                            }
                                            break;
                                        case 1303241389:
                                            if (action.equals("request_show")) {
                                                InterfaceC1006410cBg interfaceC1006410cBg5 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                                if (interfaceC1006410cBg5 != null) {
                                                    params2.getPageType();
                                                    params2.getAction();
                                                    params2.getUiComponentType();
                                                    params2.getUiComponentId();
                                                    Intrinsics.areEqual(params2.getColdLimit(), Boolean.TRUE);
                                                    boolLJII = interfaceC1006410cBg5.LJII();
                                                } else {
                                                    boolLJII = null;
                                                }
                                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class));
                                                InterfaceC1008130cES interfaceC1008130cES2 = (InterfaceC1008130cES) xBaseModelCreateXModel2;
                                                if (!Intrinsics.areEqual(boolLJII, Boolean.TRUE)) {
                                                    num = 0;
                                                }
                                                interfaceC1008130cES2.setActionCode(num);
                                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                                                return;
                                            }
                                            break;
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "action error", null, 4, null);
                                    return;
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(params2.getPageType());
                            sb.append(" atomicTaskManager is null");
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, StringBuilderCache.release(sb), null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                C979050bTY c979050bTYLIZ = C979170bTk.LIZ(params.getPageType());
                if (c979050bTYLIZ != null) {
                    String action = params.getAction();
                    switch (action.hashCode()) {
                        case -1326163038:
                            if (action.equals("on_hide")) {
                                C979040bTX c979040bTX = c979050bTYLIZ.a;
                                if (c979040bTX == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    c979040bTX = null;
                                }
                                InterfaceC781700Uej interfaceC781700Uej = c979040bTX.LIZLLL;
                                if (interfaceC781700Uej != null) {
                                    interfaceC781700Uej.LIZ(params.getUiComponentType(), params.getUiComponentId());
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class)), null, 2, null);
                                return;
                            }
                            break;
                        case -1325835939:
                            if (action.equals("on_show")) {
                                C979040bTX c979040bTX2 = c979050bTYLIZ.a;
                                if (c979040bTX2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    c979040bTX2 = null;
                                }
                                InterfaceC781700Uej interfaceC781700Uej2 = c979040bTX2.LIZLLL;
                                if (interfaceC781700Uej2 != null) {
                                    interfaceC781700Uej2.LIZJ(Boolean.valueOf(Intrinsics.areEqual(params.getColdLimit(), Boolean.TRUE)), params.getUiComponentType(), params.getUiComponentId());
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class)), null, 2, null);
                                return;
                            }
                            break;
                        case -126454260:
                            if (action.equals("can_show")) {
                                C979040bTX c979040bTX3 = c979050bTYLIZ.a;
                                if (c979040bTX3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    c979040bTX3 = null;
                                }
                                InterfaceC781700Uej interfaceC781700Uej3 = c979040bTX3.LIZLLL;
                                if (interfaceC781700Uej3 != null && (c781300Ue5LIZLLL = interfaceC781700Uej3.LIZLLL(params.getUiComponentType(), params.getUiComponentId(), null, Boolean.valueOf(Intrinsics.areEqual(params.getColdLimit(), Boolean.TRUE)), Boolean.FALSE)) != null) {
                                    boolValueOf = Boolean.valueOf(c781300Ue5LIZLLL.LIZ);
                                } else {
                                    boolValueOf = null;
                                }
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class));
                                InterfaceC1008130cES interfaceC1008130cES = (InterfaceC1008130cES) xBaseModelCreateXModel;
                                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                interfaceC1008130cES.setActionCode(i);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                return;
                            }
                            break;
                        case 1303241389:
                            if (action.equals("request_show")) {
                                C979040bTX c979040bTX4 = c979050bTYLIZ.a;
                                if (c979040bTX4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    c979040bTX4 = null;
                                }
                                InterfaceC781700Uej interfaceC781700Uej4 = c979040bTX4.LIZLLL;
                                if (interfaceC781700Uej4 != null) {
                                    boolValueOf2 = Boolean.valueOf(interfaceC781700Uej4.LIZIZ(params.getUiComponentType(), params.getUiComponentId(), null, Boolean.valueOf(Intrinsics.areEqual(params.getColdLimit(), Boolean.TRUE))));
                                } else {
                                    boolValueOf2 = null;
                                }
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1008130cES.class));
                                InterfaceC1008130cES interfaceC1008130cES2 = (InterfaceC1008130cES) xBaseModelCreateXModel2;
                                if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                interfaceC1008130cES2.setActionCode(i2);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                                return;
                            }
                            break;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "action error", null, 4, null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(params.getPageType());
                sb.append(" atomicTaskManager is null");
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
