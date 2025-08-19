package com.bytedance.push;

import X.C0HZA;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.interfaze.IPushCommonEventSender;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MultiProcessEventSenderService implements IMultiProcessEventSenderService {
    public final String TAG = "MultiProcessEventSenderService";

    @Override // com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService
    public void onEventV3(String str, JSONObject jSONObject) throws JSONException {
        onEventV3(false, str, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService
    public void onEventV3(boolean z, String str, JSONObject jSONObject) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report event by http: event name is ");
            sb.append(str);
            sb.append(" params is ");
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C0HZA.LJI("MultiProcessEventSenderService", StringBuilderCache.release(sb));
            PushServiceManager.get().getIAllianceService().onEventV3WithHttp(true, str, jSONObject);
        }
        if (ToolUtils.LJJIFFI(pushCommonConfiguration.mApplication)) {
            IPushCommonEventSender iPushCommonEventSender = pushCommonConfiguration.mIPushCommonEventSender;
            if (iPushCommonEventSender != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report event by appLog: event name is ");
                sb2.append(str);
                sb2.append(" params is ");
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                C0HZA.LJI("MultiProcessEventSenderService", StringBuilderCache.release(sb2));
                iPushCommonEventSender.onEventV3(str, jSONObject);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("report event by pushLog: event name is ");
        sb3.append(str);
        sb3.append(" params is ");
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        C0HZA.LJI("MultiProcessEventSenderService", StringBuilderCache.release(sb3));
        PushLog.onEventV3(pushCommonConfiguration.mApplication, str, jSONObject);
    }
}
