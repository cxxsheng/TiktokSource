package com.ss.android.ugc.aweme.feed.model.live;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedList;

/* loaded from: classes16.dex */
public final class AppointmentSubscribeList implements Serializable {

    @SerializedName("appointment_id")
    public Long appointmentId;

    @SerializedName("appointment_id_str")
    public String appointmentIdStr;

    @SerializedName("total")
    public Long total;

    @SerializedName("typ")
    public Integer type;

    @SerializedName("user_list")
    public LinkedList<AppointmentUserItem> users;

    public final Long getAppointmentId() {
        return this.appointmentId;
    }

    public final String getAppointmentIdStr() {
        return this.appointmentIdStr;
    }

    public final Long getTotal() {
        return this.total;
    }

    public final Integer getType() {
        return this.type;
    }

    public final LinkedList<AppointmentUserItem> getUsers() {
        return this.users;
    }

    public final void setAppointmentId(Long l) {
        this.appointmentId = l;
    }

    public final void setAppointmentIdStr(String str) {
        this.appointmentIdStr = str;
    }

    public final void setTotal(Long l) {
        this.total = l;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUsers(LinkedList<AppointmentUserItem> linkedList) {
        this.users = linkedList;
    }
}
