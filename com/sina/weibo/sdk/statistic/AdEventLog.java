package com.sina.weibo.sdk.statistic;

import java.util.Map;

/* loaded from: classes3.dex */
public class AdEventLog extends EventLog {
    public String mAid = "";
    public String mAppkey = "";
    public Map<String, String> mExtend;
    public String mImei;

    public String getmAid() {
        return this.mAid;
    }

    public String getmAppkey() {
        return this.mAppkey;
    }

    public Map<String, String> getmExtend() {
        return this.mExtend;
    }

    public String getmImei() {
        return this.mImei;
    }

    public void setmAid(String str) {
        this.mAid = str;
    }

    public void setmAppkey(String str) {
        this.mAppkey = str;
    }

    public void setmExtend(Map<String, String> map) {
        this.mExtend = map;
    }

    public void setmImei(String str) {
        this.mImei = str;
    }
}
