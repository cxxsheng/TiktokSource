package com.bytedance.android.xr.group.api.model;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SimpleRoomInfo {
    public int capacity;
    public Map<String, String> extra;
    public List<SimpleInfoUserItem> items;
    public long room_id;

    public Long getActiveAt() {
        return null;
    }

    public Long getCreateAt() {
        return null;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public Map<String, String> getExtras() {
        return this.extra;
    }

    public final List<SimpleInfoUserItem> getItems() {
        return this.items;
    }

    public int getRoomCapacity() {
        return this.capacity;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public List<SimpleInfoUserItem> getSimpleUserList() {
        return this.items;
    }

    public Long getRoomId() {
        return Long.valueOf(this.room_id);
    }

    public final void setCapacity(int i) {
        this.capacity = i;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setRoom_id(long j) {
        this.room_id = j;
    }

    public final void setItems(List<SimpleInfoUserItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public SimpleRoomInfo(long j, int i, List<SimpleInfoUserItem> items, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.room_id = j;
        this.capacity = i;
        this.items = items;
        this.extra = map;
    }
}
