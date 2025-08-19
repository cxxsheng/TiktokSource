package com.ss.videoarch.live;

import android.os.Looper;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class LiveIOManagerPort {

    public interface LiveIOALogListener extends LiveIOListener {
        void onALog(String str);
    }

    public interface LiveIOListener {
    }

    public interface LiveIOStatisticsListener extends LiveIOListener {
        void onStatistics(String str, String str2);
    }

    public interface LiveIOStrategySDKListener extends LiveIOListener {
        JSONObject executeCommand(int i, JSONObject jSONObject);

        String getP2pStrategyInfo();

        void notifyPreConnectInfo(String str);
    }

    public interface LiveIOTTNetListener extends LiveIOListener {
        String getDomainUrl(String str);

        int getEffectiveConnectionType();

        List<String> ttDnsResolve(String str);
    }

    public abstract void close();

    public abstract long getLongValue(int i);

    public abstract long getLongValueByStr(String str, int i);

    public abstract String getStringValue(int i);

    public abstract String getStringValueByStr(String str, int i);

    public abstract String getStringValueByStr2(String str, int i, String str2);

    public abstract boolean isRunning();

    public abstract void loadDemuxer(String str, String str2);

    public abstract void notifyFinish(String str, String str2);

    public abstract void preConnect(String str, String str2);

    public abstract void prepare(String str, String str2);

    public abstract void setConfig(int i, String str);

    public abstract void setInt64ValueByStrKey(int i, String str, long j);

    public abstract void setIntValue(int i, int i2);

    public abstract void setListener(int i, LiveIOListener liveIOListener);

    public abstract void setLongValue(int i, long j);

    public abstract void setStringValue(int i, String str);

    public abstract void setStringValueByStr(int i, String str, String str2);

    public abstract int start(Looper looper);

    public abstract void unloadDemuxer(String str, String str2);
}
