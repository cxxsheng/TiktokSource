package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.dylite_video_task.DyliteBoxVideoTaskComponent;
import defpackage.v1;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_luckyCatTaskPagePendantTaskProgress {
    public static IDLXBridgeMethod create() {
        return new v1() { // from class: X.0fD1
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC518160KDr.class));
                InterfaceC518160KDr interfaceC518160KDr = (InterfaceC518160KDr) xBaseModelCreateXModel;
                if (!LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                    Pair<Integer, String> pairLJIILJJIL = LuckyBirdServiceImpl.LIZ().LJIILJJIL();
                    interfaceC518160KDr.setRemainProgress(pairLJIILJJIL.getFirst());
                    interfaceC518160KDr.setCycle(pairLJIILJJIL.getSecond());
                } else {
                    InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) GoldPendantService.INSTANCE.query(InterfaceC1131880fS3.class);
                    if (interfaceC1131880fS3 != null) {
                        numValueOf = Integer.valueOf(interfaceC1131880fS3.LLJLIL());
                    } else {
                        numValueOf = null;
                    }
                    interfaceC518160KDr.setRemainProgress(numValueOf);
                    interfaceC518160KDr.setCycle(DyliteBoxVideoTaskComponent.k);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
