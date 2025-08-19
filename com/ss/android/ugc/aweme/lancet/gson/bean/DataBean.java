package com.ss.android.ugc.aweme.lancet.gson.bean;

import com.google.gson.JsonObject;
import java.util.Set;

/* loaded from: classes48.dex */
public class DataBean {
    public JsonObject all_event_sample;
    public JsonObject check_filter;
    public int duration;
    public long enable_switch;
    public Set<String> host_list;
    public int setting_id;
    public int update_time;

    public JsonObject getAllEventSample() {
        return this.all_event_sample;
    }

    public JsonObject getCheckFilter() {
        return this.check_filter;
    }

    public int getDuration() {
        return this.duration;
    }

    public long getEnableSwitch() {
        return this.enable_switch;
    }

    public Set<String> getHostList() {
        return this.host_list;
    }

    public int getSettingId() {
        return this.setting_id;
    }

    public int getUpdateTime() {
        return this.update_time;
    }

    public void setAllEventSample(JsonObject jsonObject) {
        this.all_event_sample = jsonObject;
    }

    public void setCheckFilter(JsonObject jsonObject) {
        this.check_filter = jsonObject;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setEnableSwitch(long j) {
        this.enable_switch = j;
    }

    public void setHostList(Set<String> set) {
        this.host_list = set;
    }

    public void setSettingId(int i) {
        this.setting_id = i;
    }

    public void setUpdateTime(int i) {
        this.update_time = i;
    }
}
