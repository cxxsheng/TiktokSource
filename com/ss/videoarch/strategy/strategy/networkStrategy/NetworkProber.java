package com.ss.videoarch.strategy.strategy.networkStrategy;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.NativeObject;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.utils.VeLSUtils;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class NetworkProber extends NativeObject {
    public static volatile NetworkProber sInstance;
    public boolean mSupportQuicConnect;
    public boolean mSupportUdpConnect;
    public final String PROBE_UDP = "probe_udp";
    public final String PROBE_QUIC = "probe_quic";
    public final String UDP_PROTOCOL = "udp";
    public final String TCP_PROTOCOL = "tcp";
    public final int NTP_SERVICE = 2;

    public static class UDPProbeInfo {
        public int number;
        public String domain = "";
        public int port = 8000;
        public int rtt = 50;
        public int succ = 90;
    }

    private native void nativeDestoryProbe();

    private native String nativeGetUdpProbeInfo(String str, int i);

    private native int nativeNetworkReachableProbe(String str, String str2, int i);

    private native void nativeSetProbePackageSize(int i);

    private native void nativeSetProbeResultVaildTime(int i);

    private native void nativeUpdateProbeParamsFromSettings(String str);

    public void destoryProbe() {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        nativeDestoryProbe();
    }

    public static NetworkProber inst() {
        if (sInstance == null) {
            synchronized (NetworkProber.class) {
                if (sInstance == null) {
                    sInstance = new NetworkProber();
                }
            }
        }
        return sInstance;
    }

    public String getUDPProbeInfos() {
        JSONArray jSONArray = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUDPProbeInfos;
        if (jSONArray != null) {
            return jSONArray.toString();
        }
        return "";
    }

    public void initUdpProbe() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableRtmProbe == -1) {
            return;
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableRtmProbe == 0) {
            inst().destoryProbe();
            return;
        }
        inst().setProbePackageSize(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUDPProbePackageSize);
        inst().setProbeResultVaildTime(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUDPProbeResultVaildTime);
        inst().updateProbeParamsFromSettings(getUDPProbeInfos());
    }

    public void setProbePackageSize(int i) {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        nativeSetProbePackageSize(i);
    }

    public void setProbeResultVaildTime(int i) {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        nativeSetProbeResultVaildTime(i);
    }

    public void updateProbeParamsFromSettings(String str) {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        nativeUpdateProbeParamsFromSettings(str);
    }

    public JSONArray getUdpProbeResultInfo(String str, int i) {
        if (TextUtils.isEmpty(str) || !VeLSUtils.isLoadSoSuccess() || LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableRtmProbe != 1) {
            return null;
        }
        try {
            return new JSONArray(nativeGetUdpProbeInfo(str, i));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.NetworkProber", "getUdpProbeResultInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public long networkActionByCommand(int i, String str, int i2, String str2) {
        if (!VeLSUtils.isLoadSoSuccess() || i != 0) {
            return -1L;
        }
        return nativeNetworkReachableProbe(str, "tcp", i2);
    }
}
