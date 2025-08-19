package com.bytedance.android.xr.xrsdk_api.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Call implements Serializable {
    public int app_id;
    public long call_id;
    public int call_type;
    public int camera_off;
    public int camera_off_new;
    public Integer capacity;
    public Integer capacity_type;
    public Long con_short_id;
    public long create_at;
    public String ext;
    public Long features;
    public Long host_uid;
    public InitState init_state;
    public List<Participant> participants;
    public String room_id;
    public int room_type;
    public long version;
    public int voip_type;

    public final Call copy(long j, int i, int i2, String room_id, Long l, int i3, Long l2, int i4, int i5, long j2, long j3, InitState initState, int i6, List<Participant> participants, String ext, Integer num, Integer num2, Long l3) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(ext, "ext");
        return new Call(j, i, i2, room_id, l, i3, l2, i4, i5, j2, j3, initState, i6, participants, ext, num, num2, l3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Call)) {
            return false;
        }
        Call call = (Call) obj;
        return this.call_id == call.call_id && this.call_type == call.call_type && this.voip_type == call.voip_type && Intrinsics.areEqual(this.room_id, call.room_id) && Intrinsics.areEqual(this.con_short_id, call.con_short_id) && this.app_id == call.app_id && Intrinsics.areEqual(this.features, call.features) && this.camera_off == call.camera_off && this.camera_off_new == call.camera_off_new && this.create_at == call.create_at && this.version == call.version && Intrinsics.areEqual(this.init_state, call.init_state) && this.room_type == call.room_type && Intrinsics.areEqual(this.participants, call.participants) && Intrinsics.areEqual(this.ext, call.ext) && Intrinsics.areEqual(this.capacity_type, call.capacity_type) && Intrinsics.areEqual(this.capacity, call.capacity) && Intrinsics.areEqual(this.host_uid, call.host_uid);
    }

    public int hashCode() {
        long j = this.call_id;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + this.call_type) * 31) + this.voip_type) * 31) + this.room_id.hashCode()) * 31;
        Long l = this.con_short_id;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.app_id) * 31;
        Long l2 = this.features;
        int iHashCode3 = (((((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31) + this.camera_off) * 31) + this.camera_off_new) * 31;
        long j2 = this.create_at;
        long j3 = this.version;
        int i = (((iHashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        InitState initState = this.init_state;
        int iHashCode4 = (((((((i + (initState == null ? 0 : initState.hashCode())) * 31) + this.room_type) * 31) + this.participants.hashCode()) * 31) + this.ext.hashCode()) * 31;
        Integer num = this.capacity_type;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.capacity;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l3 = this.host_uid;
        return iHashCode6 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        return "Call(call_id=" + this.call_id + ", call_type=" + this.call_type + ", voip_type=" + this.voip_type + ", room_id=" + this.room_id + ", con_short_id=" + this.con_short_id + ", app_id=" + this.app_id + ", features=" + this.features + ", camera_off=" + this.camera_off + ", camera_off_new=" + this.camera_off_new + ", create_at=" + this.create_at + ", version=" + this.version + ", init_state=" + this.init_state + ", room_type=" + this.room_type + ", participants=" + this.participants + ", ext=" + this.ext + ", capacity_type=" + this.capacity_type + ", capacity=" + this.capacity + ", host_uid=" + this.host_uid + ')';
    }

    public final int getApp_id() {
        return this.app_id;
    }

    public final long getCall_id() {
        return this.call_id;
    }

    public final int getCall_type() {
        return this.call_type;
    }

    public final int getCamera_off() {
        return this.camera_off;
    }

    public final int getCamera_off_new() {
        return this.camera_off_new;
    }

    public final Integer getCapacity() {
        return this.capacity;
    }

    public final Integer getCapacity_type() {
        return this.capacity_type;
    }

    public final Long getCon_short_id() {
        return this.con_short_id;
    }

    public final long getCreate_at() {
        return this.create_at;
    }

    public final String getExt() {
        return this.ext;
    }

    public final Long getFeatures() {
        return this.features;
    }

    public final Long getHost_uid() {
        return this.host_uid;
    }

    public final InitState getInit_state() {
        return this.init_state;
    }

    public final List<Participant> getParticipants() {
        return this.participants;
    }

    public final String getRoom_id() {
        return this.room_id;
    }

    public final int getRoom_type() {
        return this.room_type;
    }

    public final long getVersion() {
        return this.version;
    }

    public final int getVoip_type() {
        return this.voip_type;
    }

    public final boolean isPartivipantsFull() {
        if (this.participants.size() >= 6) {
            return true;
        }
        return false;
    }

    public final Integer getCameraOff() {
        int i = this.camera_off;
        if (i == 1 && this.camera_off_new == 0 && this.call_type == 2) {
            return Integer.valueOf(i);
        }
        return Integer.valueOf(this.camera_off_new);
    }

    public Call() {
        this(0L, 0, 0, "", 0L, 0, null, 0, 0, 0L, 0L, null, 0, new ArrayList(), "", null, null, null);
    }

    public final Set<Long> transformToImUidList() {
        List<Participant> list = this.participants;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Participant) it.next()).getIm_user_id()));
        }
        return CollectionsKt___CollectionsKt.toMutableSet(arrayList);
    }

    public final void setApp_id(int i) {
        this.app_id = i;
    }

    public final void setCall_id(long j) {
        this.call_id = j;
    }

    public final void setCall_type(int i) {
        this.call_type = i;
    }

    public final void setCamera_off(int i) {
        this.camera_off = i;
    }

    public final void setCamera_off_new(int i) {
        this.camera_off_new = i;
    }

    public final void setCapacity(Integer num) {
        this.capacity = num;
    }

    public final void setCapacity_type(Integer num) {
        this.capacity_type = num;
    }

    public final void setCon_short_id(Long l) {
        this.con_short_id = l;
    }

    public final void setCreate_at(long j) {
        this.create_at = j;
    }

    public final void setFeatures(Long l) {
        this.features = l;
    }

    public final void setHost_uid(Long l) {
        this.host_uid = l;
    }

    public final void setInit_state(InitState initState) {
        this.init_state = initState;
    }

    public final void setRoom_type(int i) {
        this.room_type = i;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void setVoip_type(int i) {
        this.voip_type = i;
    }

    public final void setExt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ext = str;
    }

    public final void setParticipants(List<Participant> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.participants = list;
    }

    public final void setRoom_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.room_id = str;
    }

    public final Participant getMemberInfo(long j) {
        List<Participant> list = this.participants;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Participant) next).getIm_user_id() == j) {
                obj = next;
                break;
            }
        }
        return (Participant) obj;
    }

    public final Integer getVoipStatusByImUid(long j) {
        Object next;
        Iterator<T> it = this.participants.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (j == ((Participant) next).getIm_user_id()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Participant participant = (Participant) next;
        if (participant == null) {
            return null;
        }
        return Integer.valueOf(participant.getStatus());
    }

    public Call(long j, int i, int i2, String room_id, Long l, int i3, Long l2, int i4, int i5, long j2, long j3, InitState initState, int i6, List<Participant> participants, String ext, Integer num, Integer num2, Long l3) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.call_id = j;
        this.call_type = i;
        this.voip_type = i2;
        this.room_id = room_id;
        this.con_short_id = l;
        this.app_id = i3;
        this.features = l2;
        this.camera_off = i4;
        this.camera_off_new = i5;
        this.create_at = j2;
        this.version = j3;
        this.init_state = initState;
        this.room_type = i6;
        this.participants = participants;
        this.ext = ext;
        this.capacity_type = num;
        this.capacity = num2;
        this.host_uid = l3;
    }
}
