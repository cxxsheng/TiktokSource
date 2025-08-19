package com.bytedance.xbridge.cn.gen;

import X.AbstractC1020060cXh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge2_Creator_ug_taskPageSmartPredict {
    public static IDLXBridgeMethod create() {
        return new AbstractC1020060cXh() { // from class: X.0fDC
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, final CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    SmartService service = SmartServiceManager.Companion.instance().getService("smart_task_page_predict_v1");
                    SmartInputData smartInputData = new SmartInputData(0, 1, null);
                    smartInputData.importantMap().put("task_page_enter_times_today", Integer.valueOf(C1122690fDE.LIZIZ.LIZIZ()));
                    if (service != null && service.enable()) {
                        service.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.0cXk
                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                            public final void onSmartResult(SmartOutputData smartOutputData) {
                                if (smartOutputData != null && smartOutputData.success()) {
                                    Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry<String, Object> entry : mapLIZJ.entrySet()) {
                                        String key = entry.getKey();
                                        Object value = entry.getValue();
                                        if (value != null && (value instanceof Boolean)) {
                                            linkedHashMap.put(key, value);
                                        }
                                    }
                                    CompletionBlock<InterfaceC1020050cXg> completionBlock = callback;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1020050cXg.class));
                                    ((InterfaceC1020050cXg) xBaseModelCreateXModel).setResult(linkedHashMap);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("taskPageSmartPredict success, smart result is ");
                                    sb.append(linkedHashMap);
                                    ALog.i("taskPageSmartPredict", StringBuilderCache.release(sb));
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "smart result is not success", null, 4, null);
                                ALog.i("taskPageSmartPredict", "taskPageSmartPredict fail, smart result is not success");
                            }
                        });
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "smart service is unable", null, 4, null);
                        ALog.i("taskPageSmartPredict", "taskPageSmartPredict fail, smart service is unable");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.ugt1", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "taskPageSmartPredict";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, message, null, 4, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("taskPageSmartPredict fail, error:");
                    sb.append(e.getMessage());
                    ALog.i("taskPageSmartPredict", StringBuilderCache.release(sb));
                }
            }
        };
    }
}
