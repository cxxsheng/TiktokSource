package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes31.dex */
public final class ItemSharingParam {
    public Integer guest_sliding_off;
    public Integer host_sliding_off;
    public String room_ab_map;
    public Integer room_feature;
    public Long sharing_id;
    public Long sharing_user;
    public Integer sharing_version;
    public Integer version;

    public final Integer getGuest_sliding_off() {
        return this.guest_sliding_off;
    }

    public final Integer getHost_sliding_off() {
        return this.host_sliding_off;
    }

    public final String getRoomABMap() {
        return this.room_ab_map;
    }

    public final String getRoom_ab_map() {
        return this.room_ab_map;
    }

    public final Integer getRoom_feature() {
        return this.room_feature;
    }

    public final Long getSharing_id() {
        return this.sharing_id;
    }

    public final Long getSharing_user() {
        return this.sharing_user;
    }

    public final Integer getSharing_version() {
        return this.sharing_version;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sharing_id=");
        sb.append(this.sharing_id);
        sb.append(",sharing_user=");
        sb.append(this.sharing_user);
        sb.append(",version=");
        sb.append(this.version);
        sb.append(",room_feature=");
        sb.append(this.room_feature);
        sb.append(",sharing_version=");
        sb.append(this.sharing_version);
        sb.append(",room_ab_map=");
        sb.append(this.room_ab_map);
        sb.append(",guest_sliding_off=");
        sb.append(this.guest_sliding_off);
        sb.append("host_sliding_off=");
        sb.append(this.host_sliding_off);
        return StringBuilderCache.release(sb);
    }

    public final void setGuest_sliding_off(Integer num) {
        this.guest_sliding_off = num;
    }

    public final void setHost_sliding_off(Integer num) {
        this.host_sliding_off = num;
    }

    public final void setRoom_ab_map(String str) {
        this.room_ab_map = str;
    }

    public final void setRoom_feature(Integer num) {
        this.room_feature = num;
    }

    public final void setSharing_id(Long l) {
        this.sharing_id = l;
    }

    public final void setSharing_user(Long l) {
        this.sharing_user = l;
    }

    public final void setSharing_version(Integer num) {
        this.sharing_version = num;
    }

    public final void setVersion(Integer num) {
        this.version = num;
    }

    public ItemSharingParam(Long l, Long l2, Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5) {
        this.sharing_id = l;
        this.sharing_user = l2;
        this.version = num;
        this.room_feature = num2;
        this.sharing_version = num3;
        this.room_ab_map = str;
        this.guest_sliding_off = num4;
        this.host_sliding_off = num5;
    }
}
