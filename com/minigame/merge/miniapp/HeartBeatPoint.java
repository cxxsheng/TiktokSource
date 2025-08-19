package com.minigame.merge.miniapp;

import X.C0IZ9;
import X.C472780IZd;
import X.C473260IaP;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.HeartBeatPoint;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.event.origin.OriginHelper;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class HeartBeatPoint extends ContextService<BdpAppContext> {
    public boolean a;
    public Handler excutePointHandler;
    public int index;
    public int interval;

    public void stop() {
        if (this.a) {
            QmiHandler.removeMessages2(this.excutePointHandler, 1);
        }
    }

    public void start() {
        JSONObject jSONObjectOptJSONObject;
        this.index = 0;
        this.a = false;
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.BDP_HEARTBEAT_LOG_REPORT_CONFIG.toString());
        if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("heartBeatPoint")) != null && jSONObjectOptJSONObject.optBoolean("open", false)) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("black_list");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (jSONArrayOptJSONArray.opt(i).equals(getAppContext().getAppInfo().getAppId())) {
                    return;
                }
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("interval", 60) * 1000;
            this.interval = iOptInt;
            this.a = true;
            this.excutePointHandler.sendEmptyMessageDelayed(1, iOptInt);
        }
    }

    public void uploadPoint() {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_stay_duration_heartbeat", getAppContext(), getAppContext().getAppInfo().getSchemeInfo(), getAppContext().getAppInfo().getMetaInfo());
        c473260IaPLIZ.LIZ.kv("order", Integer.valueOf(this.index));
        c473260IaPLIZ.LIZ.kv("duration", Integer.valueOf(this.index * this.interval));
        c473260IaPLIZ.LIZ.addKVJsonObject(((OriginHelper) getAppContext().getService(OriginHelper.class)).getOriginJson());
        c473260IaPLIZ.LIZ();
    }

    public HeartBeatPoint(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.interval = 60000;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0IpQ
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 1) {
                        HeartBeatPoint heartBeatPoint = this.a;
                        heartBeatPoint.index++;
                        heartBeatPoint.uploadPoint();
                        this.a.excutePointHandler.sendEmptyMessageDelayed(1, r0.interval);
                    }
                    return true;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "HeartBeatPoint_<init>_excutePointHandler");
        this.excutePointHandler = transmitHandler;
    }
}
