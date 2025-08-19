package com.bytedance.xbridge.cn.gen;

import X.AbstractC807940Vfx;
import android.app.Activity;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class xbridge3_Creator_openCardOCR {
    public static IDLXBridgeMethod create() {
        return new AbstractC807940Vfx() { // from class: X.0Vw3
            /* JADX WARN: Type inference failed for: r0v9, types: [X.0Vw4] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int iIntValue;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                boolean zBooleanValue3;
                InterfaceC807960Vfz params = (InterfaceC807960Vfz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC807940Vfx() { // from class: X.0Vw4
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v12, types: [X.0VfN] */
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC807960Vfz params2, final CompletionBlock<InterfaceC807570VfM> callback2) {
                            int iIntValue2;
                            boolean zBooleanValue4;
                            boolean zBooleanValue5;
                            boolean zBooleanValue6;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                            if (!((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZ(AbilityEnum.OCR_SERVICE)) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "no ocr ability", null, 4, null);
                                HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
                                return;
                            }
                            Activity ownerActivity = bridgeContext2.getOwnerActivity();
                            if (ownerActivity == null) {
                                return;
                            }
                            InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                            int iIntValue3 = params2.getCardType().intValue();
                            Number direction = params2.getDirection();
                            if (direction != null) {
                                iIntValue2 = direction.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            Boolean banScan = params2.getBanScan();
                            if (banScan != null) {
                                zBooleanValue4 = banScan.booleanValue();
                            } else {
                                zBooleanValue4 = false;
                            }
                            Boolean banCamera = params2.getBanCamera();
                            if (banCamera != null) {
                                zBooleanValue5 = banCamera.booleanValue();
                            } else {
                                zBooleanValue5 = false;
                            }
                            Boolean banAlbum = params2.getBanAlbum();
                            if (banAlbum != null) {
                                zBooleanValue6 = banAlbum.booleanValue();
                            } else {
                                zBooleanValue6 = false;
                            }
                            interfaceC1507250pDULJJJJI.LJJIIZ(ownerActivity, iIntValue3, iIntValue2, zBooleanValue4, zBooleanValue5, zBooleanValue6);
                            HostServiceUtilsKt.LJJJJI().LJIILLIIL(new InterfaceC207661167s() { // from class: X.0VfN
                                @Override // X.InterfaceC207661167s
                                public final void onFailure(String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, msg, null, 4, null);
                                }

                                @Override // X.InterfaceC207661167s
                                public final void LIZ(String str, Number number, Number number2) {
                                    CompletionBlock<InterfaceC807570VfM> completionBlock = callback2;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC807570VfM.class);
                                    InterfaceC807570VfM interfaceC807570VfM = (InterfaceC807570VfM) xBaseModelCreateXModel;
                                    interfaceC807570VfM.setFrom(number2);
                                    interfaceC807570VfM.setStatus(number);
                                    interfaceC807570VfM.setResult(str);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                }
                            });
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    return;
                }
                int iIntValue2 = params.getCardType().intValue();
                Number direction = params.getDirection();
                if (direction != null) {
                    iIntValue = direction.intValue();
                } else {
                    iIntValue = 0;
                }
                Boolean banScan = params.getBanScan();
                if (banScan != null) {
                    zBooleanValue = banScan.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Boolean banCamera = params.getBanCamera();
                if (banCamera != null) {
                    zBooleanValue2 = banCamera.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                Boolean banAlbum = params.getBanAlbum();
                if (banAlbum != null) {
                    zBooleanValue3 = banAlbum.booleanValue();
                } else {
                    zBooleanValue3 = false;
                }
                C817940Vw5.LIZ(ownerActivity, iIntValue, iIntValue2, zBooleanValue, zBooleanValue2, zBooleanValue3);
                LifeServiceOCRScanActivity.y = callback;
            }
        };
    }
}
