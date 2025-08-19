package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.SourceType;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import defpackage.x1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_updatePendant {
    public static IDLXBridgeMethod create() {
        return new x1() { // from class: X.0K8b
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                final InterfaceC516690K8a params = (InterfaceC516690K8a) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ALog.i("ug.updatePendant", params.getPendantData());
                String pendantData = params.getPendantData();
                if (pendantData != null && pendantData.length() != 0) {
                    ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0epT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                                ConcurrentHashMap<SourceType, InterfaceC1137420faz> concurrentHashMap = TaskDataModel.LIZ;
                                TaskDataModel.LJ(GsonUtil.fromJson(params.getPendantData(), C1034803uR.class), TaskDataModel.LIZ.get(SourceType.COLD_START));
                            } else {
                                InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
                                if (currentCoinManager == null) {
                                    return;
                                }
                                currentCoinManager.updatePendantData(params.getPendantData());
                            }
                        }
                    });
                } else {
                    ALog.w("ug.updatePendant", "123empty data");
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K8Z.class));
                ((C0K8Z) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
