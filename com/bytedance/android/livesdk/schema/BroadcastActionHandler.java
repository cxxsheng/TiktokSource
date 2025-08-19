package com.bytedance.android.livesdk.schema;

import X.C1456800nu7;
import X.C1486070ofK;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.saas.ILiveSDKSaasService;
import com.bytedance.android.livesdk.saas.OptionalFeatures;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.OpenDouyinSchemaModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastActionHandler implements IBaseSchemaHandler<OpenDouyinSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, OpenDouyinSchemaModel openDouyinSchemaModel) {
        Uri uri;
        boolean z;
        if (openDouyinSchemaModel != null) {
            uri = openDouyinSchemaModel.getUri();
        } else {
            uri = null;
        }
        if (uri == null) {
            return false;
        }
        ILiveSDKSaasService iLiveSDKSaasService = (ILiveSDKSaasService) ServiceManager.getService(ILiveSDKSaasService.class);
        if (iLiveSDKSaasService != null && iLiveSDKSaasService.supportFeature(OptionalFeatures.ENABLE_BROADCAST)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LiveTraceSchemaMonitor.LJIIZILJ(BaseMonitor.MonitorEventModule.BROADCAST, LiveTraceSchemaMonitor.Status.BROADCAST_MODULE_NOT_LAUNCH, "开播未打入", uri.toString(), "BroadcastActionHandler", null);
            ToastUtil.centerToast(R.string.__res_0x7f119194);
        } else {
            IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostPlugin.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            if (Intrinsics.areEqual("com.ss.android.open.live.resource", ((IHostPlugin) iServiceLJIIJ).getHostPackageName())) {
                PluginType pluginType = PluginType.SaaSLiveResource;
                if (!pluginType.isInstalled()) {
                    LiveTraceSchemaMonitor.LJIIZILJ(BaseMonitor.MonitorEventModule.BROADCAST, LiveTraceSchemaMonitor.Status.BROADCAST_MODULE_NOT_LAUNCH, "开播插件未就绪", uri.toString(), "BroadcastActionHandler", null);
                    if (!C1456800nu7.LIZIZ) {
                        ToastUtil.centerToast(R.string.__res_0x7f1191c1);
                        pluginType.checkInstall(context, "", C1456800nu7.LIZ, false);
                        return true;
                    }
                }
            }
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startBroadcast(context, new Bundle());
            return true;
        }
        return true;
    }
}
