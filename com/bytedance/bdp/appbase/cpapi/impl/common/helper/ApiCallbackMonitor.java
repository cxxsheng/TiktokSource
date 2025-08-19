package com.bytedance.bdp.appbase.cpapi.impl.common.helper;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ApiCallbackMonitor {
    public static final ApiCallbackMonitor INSTANCE = new ApiCallbackMonitor();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ApiCallbackMonitor$isMonitorOpen$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.appbase.cpapi.impl.common.helper.ApiCallbackMonitor$isMonitorOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_enable_jsb_invocation_guarder");
            if (settingJson != null && settingJson.optInt("enable_invocation_guarder", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isMonitorOpen: ");
            sb.append(z);
            BdpLogger.d("ApiCallbackMonitor", StringBuilderCache.release(sb));
            return Boolean.valueOf(z);
        }
    });

    public final boolean isMultiInvoke(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        synchronized (apiInvokeInfo) {
            int invokeCount = apiInvokeInfo.getInvokeCount();
            apiInvokeInfo.setInvokeCount(invokeCount + 1);
            if (invokeCount <= 0) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isMultiInvoke: ");
            sb.append(apiInvokeInfo.getApiName());
            sb.append(", ");
            sb.append(apiInvokeInfo.getInvokeCount());
            BdpLogger.e("ApiCallbackMonitor", StringBuilderCache.release(sb));
            if (apiInvokeInfo.getInvokeCount() == 2) {
                ApiCallbackMonitor apiCallbackMonitor = INSTANCE;
                String apiName = apiInvokeInfo.getApiName();
                apiCallbackMonitor.getClass();
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_invoke_guard", (IAppInfo) null);
                builder.kv("guard_type", MiPushMessage.KEY_EXTRA);
                builder.kv("api_name", apiName);
                builder.build().flush();
            }
            return true;
        }
    }

    public final boolean isNoCallback(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        synchronized (apiInvokeInfo) {
            if (!(apiInvokeInfo.getApiRuntime() instanceof IApiRuntime)) {
                return false;
            }
            if (((IApiRuntime) apiInvokeInfo.getApiRuntime()).getAppContext().isDestroyed() || !apiInvokeInfo.isAsync() || apiInvokeInfo.getInvokeCount() != 0) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNoCallback: ");
            sb.append(apiInvokeInfo.getApiName());
            BdpLogger.e("ApiCallbackMonitor", StringBuilderCache.release(sb));
            ApiCallbackMonitor apiCallbackMonitor = INSTANCE;
            String apiName = apiInvokeInfo.getApiName();
            apiCallbackMonitor.getClass();
            BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_invoke_guard", (IAppInfo) null);
            builder.kv("guard_type", "none");
            builder.kv("api_name", apiName);
            builder.build().flush();
            apiInvokeInfo.triggerAsyncApiCallback(ApiCallbackData.Builder.Companion.createFail(apiInvokeInfo.getApiName(), "no api callback", 10401, 91, "F").build());
            return true;
        }
    }
}
