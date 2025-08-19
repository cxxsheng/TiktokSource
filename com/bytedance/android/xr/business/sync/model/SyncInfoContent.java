package com.bytedance.android.xr.business.sync.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SyncInfoContent {
    public final RequestData requestData;
    public final String roomId;
    public final List<SyncDataWrapper> syncDataContainers;
    public final String uid;

    public final SyncInfoContent copy(String uid, String roomId, List<SyncDataWrapper> list, RequestData requestData) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return new SyncInfoContent(uid, roomId, list, requestData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncInfoContent)) {
            return false;
        }
        SyncInfoContent syncInfoContent = (SyncInfoContent) obj;
        return Intrinsics.areEqual(this.uid, syncInfoContent.uid) && Intrinsics.areEqual(this.roomId, syncInfoContent.roomId) && Intrinsics.areEqual(this.syncDataContainers, syncInfoContent.syncDataContainers) && Intrinsics.areEqual(this.requestData, syncInfoContent.requestData);
    }

    public int hashCode() {
        int iHashCode = ((this.uid.hashCode() * 31) + this.roomId.hashCode()) * 31;
        List<SyncDataWrapper> list = this.syncDataContainers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RequestData requestData = this.requestData;
        return iHashCode2 + (requestData != null ? requestData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncInfoContent(uid=");
        sb.append(this.uid);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", syncDataContainers=");
        sb.append(this.syncDataContainers);
        sb.append(", requestData=");
        sb.append(this.requestData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RequestData getRequestData() {
        return this.requestData;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final List<SyncDataWrapper> getSyncDataContainers() {
        return this.syncDataContainers;
    }

    public final String getUid() {
        return this.uid;
    }

    public SyncInfoContent(String uid, String roomId, List<SyncDataWrapper> list, RequestData requestData) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.uid = uid;
        this.roomId = roomId;
        this.syncDataContainers = list;
        this.requestData = requestData;
    }
}
