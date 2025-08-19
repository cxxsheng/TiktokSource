package com.monitor.cloudmessage;

import X.AbstractC1279970jIu;
import X.C0H5W;
import X.C0HRK;
import X.C0HSF;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.services.apm.api.WidgetParams;
import com.bytedance.services.slardar.config.IConfigManager;
import com.bytedance.services.slardar.config.IResponseConfigListener;
import com.monitor.cloudmessage.CloudMessageManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CloudMessageWidget extends AbstractC1279970jIu implements IResponseConfigListener, C0HSF {
    public Context b;
    public C0H5W c;
    public boolean d;
    public final List<String> e = Arrays.asList("timer", "count", "disk", "memory", "cpu", "fps", "traffic", "start", "page_load", "image_monitor", "api_all", "api_error", "common_log", "service_monitor", "performance_monitor", "ui_action");

    @Override // com.bytedance.services.apm.api.IWidget
    public final boolean isOnlyMainProcess() {
        return true;
    }

    @Override // X.AbstractC1279970jIu, com.bytedance.services.apm.api.IWidget
    public final void start() {
    }

    @Override // X.AbstractC1279970jIu, com.bytedance.services.apm.api.IWidget
    public final void stop() {
    }

    @Override // X.AbstractC1279970jIu, com.bytedance.services.apm.api.IWidget
    public final String getTag() {
        return "CloudMessageWidget";
    }

    @Override // X.AbstractC1279970jIu, com.bytedance.services.apm.api.IWidget
    public final void destroy() {
        super.destroy();
        try {
            C0H5W c0h5w = this.c;
            if (c0h5w != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.b, c0h5w);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H5W] */
    @Override // X.AbstractC1279970jIu, com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
        if (this.d) {
            return;
        }
        this.d = true;
        if ((this.a != null && !TextUtils.isEmpty("close_cloud_request") && this.a.optInt("close_cloud_request") == 1) || !ApmContext.isMainProcess()) {
            return;
        }
        this.c = new BroadcastReceiver() { // from class: X.0H5W
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(final Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0HRL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (NetUtils.isNetworkAvailable(context)) {
                                CloudMessageManager.getInstance().LIZ();
                            }
                        }
                    });
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.b, this.c, intentFilter);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0HSD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CloudMessageManager.getInstance().LIZ();
            }
        });
    }

    @Override // com.bytedance.services.slardar.config.IResponseConfigListener
    public final void onResponse(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cloud_commands");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                CloudMessageManager.getInstance().handleCloudMessage(jSONArrayOptJSONArray.optString(i));
            }
        }
    }

    @Override // X.AbstractC1279970jIu, com.bytedance.services.apm.api.IWidget
    public final void init(Context context) {
        this.b = context;
        CloudMessageManager.LIZIZ(context);
        ((IConfigManager) ServiceManager.getService(IConfigManager.class)).registerResponseConfigListener(this);
        if (CloudMessageManager.LJIILL) {
            CloudMessageManager.getInstance().LJ(this);
        } else {
            CloudMessageManager.LJIIL = this;
        }
        ActivityLifeObserver.getInstance().register(this);
        IConfigManager iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
        if (iConfigManager != null) {
            iConfigManager.registerConfigListener(this);
        }
    }

    @Override // com.bytedance.services.apm.api.IWidget
    public final void notifyParams(WidgetParams widgetParams) {
        if (widgetParams != null && !CollectionUtils.isEmpty(widgetParams.getReportDomain())) {
            try {
                URL url = new URL(widgetParams.getReportDomain().get(0));
                C0HRK.LIZ = String.format("%s://%s/%s", url.getProtocol(), url.getHost(), "monitor/collect/c/cloudcontrol/file");
            } catch (MalformedURLException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.AbstractC1279970jIu, com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        if ((this.a != null && !TextUtils.isEmpty("close_cloud_request") && this.a.optInt("close_cloud_request") == 1) || !ApmContext.isMainProcess()) {
            return;
        }
        AsyncEventManager.getInstance().postDelay(new Runnable() { // from class: X.0HSE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CloudMessageManager.getInstance().LIZ();
            }
        }, 2000L);
    }
}
