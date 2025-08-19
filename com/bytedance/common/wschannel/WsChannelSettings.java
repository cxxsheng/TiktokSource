package com.bytedance.common.wschannel;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.WsChannelMultiProcessSharedProvider;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class WsChannelSettings {
    public static final String TAG = WsChannelSettings.class.getName();
    public static volatile WsChannelSettings mInstance;
    public static OkOpaqueCallback sOkOpaqueCallback;
    public final WsChannelMultiProcessSharedProvider.MultiProcessShared multiProcessShared;

    public interface OkOpaqueCallback {
        Map<String, String> onCallToWSPayloadOpaque(Map<String, String> map);

        Map<String, String> onCallToWsRequestOpaque(String str, Map<String, List<String>> map);
    }

    public static OkOpaqueCallback getOkOpaqueCallback() {
        return sOkOpaqueCallback;
    }

    public long getRetryDelay() {
        return this.multiProcessShared.getLong("key_retry_send_msg_delay", 0L);
    }

    public long getSocketReadLimitSize() {
        return this.multiProcessShared.getLong("key_io_limit_size", 102400L);
    }

    public String getWsApp() {
        return this.multiProcessShared.getString("ws_apps", "");
    }

    public boolean isEnable() {
        return this.multiProcessShared.getBoolean("frontier_enabled", true);
    }

    public boolean isEnableOfflineDetect() {
        return this.multiProcessShared.getBoolean("key_enable_offline_detect", false);
    }

    public boolean isOkChannelEnable() {
        return this.multiProcessShared.getBoolean("key_ok_impl_enable", true);
    }

    public boolean isReportAppStateEnable() {
        return this.multiProcessShared.getBoolean("enableAppStateChangeReport", false);
    }

    public ArrayList<Integer> getAutoConnectDisabledChannelIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        String string = this.multiProcessShared.getString("auto_connect_disabled", "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArray, i)));
            }
            Logger.debug();
            return arrayList;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelSettings", "getAutoConnectDisabledChannelIds", "org/json/JSONException", ProfileManager.VERSION);
            return arrayList;
        }
    }

    public static void setOkOpaqueCallback(OkOpaqueCallback okOpaqueCallback) {
        sOkOpaqueCallback = okOpaqueCallback;
    }

    public WsChannelSettings(Context context) {
        this.multiProcessShared = WsChannelMultiProcessSharedProvider.getMultiprocessShared(context.getApplicationContext());
    }

    public void setEnable(boolean z) {
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putBoolean("frontier_enabled", z);
        editorEdit.commit();
    }

    public void setEnableOfflineDetect(boolean z) {
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putBoolean("key_enable_offline_detect", z);
        editorEdit.commit();
    }

    public void setOKChannelEnable(boolean z) {
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putBoolean("key_ok_impl_enable", z);
        editorEdit.commit();
    }

    public void setReportAppStateEnable(boolean z) {
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putBoolean("enableAppStateChangeReport", z);
        editorEdit.apply();
    }

    public void setRetrySendMsgDelay(long j) {
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putLong("key_retry_send_msg_delay", j);
        editorEdit.commit();
    }

    public void setWsApp(String str) {
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putString("ws_apps", str);
        editorEdit.commit();
    }

    public static WsChannelSettings inst(Context context) {
        if (mInstance == null) {
            synchronized (WsChannelSettings.class) {
                if (mInstance == null) {
                    mInstance = new WsChannelSettings(context);
                }
            }
        }
        return mInstance;
    }

    public void setSocketReadLimitSize(long j) {
        if (j <= 0) {
            return;
        }
        WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
        editorEdit.putLong("key_io_limit_size", j);
        editorEdit.commit();
    }

    public void setAutoConnectDisabledChannelIds(ArrayList<Integer> arrayList) {
        if (arrayList == null) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().intValue());
            }
            WsChannelMultiProcessSharedProvider.Editor editorEdit = this.multiProcessShared.edit();
            editorEdit.putString("auto_connect_disabled", jSONArray.toString());
            editorEdit.commit();
            Logger.debug();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelSettings", "setAutoConnectDisabledChannelIds", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
