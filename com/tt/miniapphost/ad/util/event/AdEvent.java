package com.tt.miniapphost.ad.util.event;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.Event;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AdEvent {
    public BdpAppContext mAppContext;
    public String mEvent;
    public JSONObject mParams;

    public void flush() {
        if (!TextUtils.isEmpty(this.mEvent)) {
            BdpPool.executeQuickly(new Runnable() { // from class: com.tt.miniapphost.ad.util.event.AdEvent.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AdEvent adEvent = AdEvent.this;
                    Event.Builder builder = Event.builder(adEvent.mEvent, adEvent.mAppContext, null, null);
                    builder.addKVJsonObject(AdEvent.this.mParams);
                    builder.flush();
                }
            });
        }
    }

    public AdEvent event(String str) {
        this.mEvent = str;
        return this;
    }

    public AdEvent(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public static AdEvent from(BdpAppContext bdpAppContext) {
        return new AdEvent(bdpAppContext);
    }

    public AdEvent kv(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        if (this.mParams == null) {
            this.mParams = new JSONObject();
        }
        try {
            this.mParams.put(str, obj);
            return this;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.ev.ade3", "kv", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }
}
