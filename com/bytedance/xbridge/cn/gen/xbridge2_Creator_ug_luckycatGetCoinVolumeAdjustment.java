package com.bytedance.xbridge.cn.gen;

import X.AbstractC1122620fD7;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge2_Creator_ug_luckycatGetCoinVolumeAdjustment {
    public static IDLXBridgeMethod create() {
        return new AbstractC1122620fD7() { // from class: X.0fD9
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, final CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                SmartService service = SmartServiceManager.Companion.instance().getService("smart_task_volume_adjustment");
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                if (service != null && service.enable()) {
                    service.LJIIJJI(0L, new SmartInputData(0, 1, null), new SmartService.Callback() { // from class: X.0fD5
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                            float fFloatValue = 0.0f;
                            if (smartOutputData != null && smartOutputData.success()) {
                                Ref.FloatRef floatRef2 = floatRef;
                                Float value = smartOutputData.getValue();
                                if (value != null) {
                                    fFloatValue = value.floatValue();
                                }
                                floatRef2.element = fFloatValue;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("smartService success volumeAdjustment: ");
                                sb.append(floatRef.element);
                                ALog.i("ug.luckycatGetCoinVolumeAdjustment", StringBuilderCache.release(sb));
                            } else {
                                floatRef.element = 0.0f;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("smartService failed volumeAdjustment: ");
                                sb2.append(floatRef.element);
                                ALog.i("ug.luckycatGetCoinVolumeAdjustment", StringBuilderCache.release(sb2));
                            }
                            CompletionBlock<InterfaceC1122610fD6> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1122610fD6.class));
                            ((InterfaceC1122610fD6) xBaseModelCreateXModel).setValue(Float.valueOf(floatRef.element));
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    });
                    return;
                }
                floatRef.element = 0.0f;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1122610fD6.class));
                ((InterfaceC1122610fD6) xBaseModelCreateXModel).setValue(Float.valueOf(floatRef.element));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("smartService is null or not enable, volumeAdjustment: ");
                sb.append(floatRef.element);
                ALog.i("ug.luckycatGetCoinVolumeAdjustment", StringBuilderCache.release(sb));
            }
        };
    }
}
