package com.bytedance.xbridge.cn.gen;

import X.C0K9W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService;
import com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_showWidgetGuideDialog {
    public static IDLXBridgeMethod create() {
        return new C0K9W() { // from class: X.0K9Y
            public long d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                C0K9X params = (C0K9X) xBaseParamModel;
                String str = "showWidgetGuideDialog";
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                campaignLogger.i("ShowWidgetGuideDialogMethod", "showWidgetGuideDialog is called");
                try {
                    if (this.d + 2000 > System.currentTimeMillis()) {
                        campaignLogger.i("showWidgetGuideDialog", "showWidgetGuideDialog: already called");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "showWidgetGuideDialog: already called", null, 4, null);
                        return;
                    }
                    this.d = System.currentTimeMillis();
                    String taskId = params.getTaskId();
                    boolean zIsReceived = params.isReceived();
                    IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ();
                    if (iWidgetIncentiveTaskServiceLJ != null) {
                        if (!zIsReceived) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iWidgetIncentiveTaskServiceLJ.LIZLLL(taskId, "task_page", null, false, z, true, true);
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K9V.class));
                    ((C0K9V) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.js.sho89", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showWidgetGuideDialog fail, error = ");
                    sb.append(e.getMessage());
                    campaignLogger2.e("showWidgetGuideDialog", StringBuilderCache.release(sb));
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, str, null, 4, null);
                }
            }
        };
    }
}
