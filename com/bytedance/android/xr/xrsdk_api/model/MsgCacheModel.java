package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MsgCacheModel {
    public final XrMsgModel model;
    public final long msgId;
    public final String roomId;
    public final String uid;

    public final MsgCacheModel copy(long j, String str, String str2, XrMsgModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new MsgCacheModel(j, str, str2, model);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgCacheModel)) {
            return false;
        }
        MsgCacheModel msgCacheModel = (MsgCacheModel) obj;
        return this.msgId == msgCacheModel.msgId && Intrinsics.areEqual(this.uid, msgCacheModel.uid) && Intrinsics.areEqual(this.roomId, msgCacheModel.roomId) && Intrinsics.areEqual(this.model, msgCacheModel.model);
    }

    public int hashCode() {
        long j = this.msgId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.uid;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.roomId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.model.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgCacheModel(msgId=");
        sb.append(this.msgId);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", model=");
        sb.append(this.model);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final XrMsgModel getModel() {
        return this.model;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getUid() {
        return this.uid;
    }

    public MsgCacheModel(long j, String str, String str2, XrMsgModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.msgId = j;
        this.uid = str;
        this.roomId = str2;
        this.model = model;
    }
}
