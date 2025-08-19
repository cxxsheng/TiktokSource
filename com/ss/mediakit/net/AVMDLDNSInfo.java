package com.ss.mediakit.net;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class AVMDLDNSInfo {
    public String mErrorStr;
    public long mExpiredTime;
    public String mHost;
    public String[] mHosts;
    public String mId;
    public String mIpList;
    public int mTaskType;
    public int mType;
    public JSONObject mExtraInfoJson = new JSONObject();
    public String mExtraInfo = "";

    public void setDnsExtInfo(String str, int i) throws JSONException {
        try {
            if (this.mExtraInfoJson == null) {
                this.mExtraInfoJson = new JSONObject();
            }
            this.mExtraInfoJson.put(str, i);
            this.mExtraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mExtraInfoJson);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLDNSInfo", "setDnsExtInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setDnsExtInfo(String str, String str2) throws JSONException {
        try {
            if (this.mExtraInfoJson == null) {
                this.mExtraInfoJson = new JSONObject();
            }
            this.mExtraInfoJson.put(str, str2);
            this.mExtraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mExtraInfoJson);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLDNSInfo", "setDnsExtInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public AVMDLDNSInfo(int i, String str, String str2, long j, String str3, int i2) throws JSONException {
        this.mType = i;
        this.mHost = str;
        this.mIpList = str2;
        this.mExpiredTime = j;
        this.mId = str3;
        this.mTaskType = i2;
        setDnsExtInfo("task_type", i2);
    }

    public AVMDLDNSInfo(int i, String[] strArr, String str, long j, String str2, int i2) throws JSONException {
        this.mType = i;
        this.mHosts = strArr;
        this.mIpList = str;
        this.mExpiredTime = j;
        this.mId = str2;
        this.mTaskType = i2;
        setDnsExtInfo("task_type", i2);
    }

    public AVMDLDNSInfo(int i, String str, String str2, long j, String str3, String str4, int i2) throws JSONException {
        this.mType = i;
        this.mHost = str;
        this.mIpList = str2;
        this.mExpiredTime = j;
        this.mId = str3;
        this.mErrorStr = str4;
        this.mTaskType = i2;
        setDnsExtInfo("task_type", i2);
    }
}
