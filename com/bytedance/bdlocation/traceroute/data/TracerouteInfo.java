package com.bytedance.bdlocation.traceroute.data;

import java.util.List;

/* loaded from: classes41.dex */
public class TracerouteInfo {
    public String cmd;
    public String domain;
    public String execInfo;
    public List<HopInfo> hopInfo;
    public String networkType;
    public long timestamp;

    public String getCmd() {
        return this.cmd;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getExecInfo() {
        return this.execInfo;
    }

    public List<HopInfo> getHopInfo() {
        return this.hopInfo;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setExecInfo(String str) {
        this.execInfo = str;
    }

    public void setHopInfo(List<HopInfo> list) {
        this.hopInfo = list;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }
}
