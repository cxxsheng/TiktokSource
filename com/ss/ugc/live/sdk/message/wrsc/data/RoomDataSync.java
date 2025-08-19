package com.ss.ugc.live.sdk.message.wrsc.data;

import com.ss.ugc.live.sdk.message.data.IDataSync;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* loaded from: classes27.dex */
public final class RoomDataSync implements IDataSync {
    public final String bizLogId;
    public long consumeTime;
    public long decodeEndTime;
    public long decodeStartTime;
    public final Object decodeValue;
    public long enqueueDispatchTime;
    public long httpSendTime;
    public final String key;
    public final long msgId;
    public final ByteString rawValue;
    public long receiveTime;
    public final long roomId;
    public final long version;

    public final String getBizLogId() {
        return this.bizLogId;
    }

    public final long getConsumeTime() {
        return this.consumeTime;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IDataSync
    public Object getData() {
        return this.decodeValue;
    }

    public final long getDecodeEndTime() {
        return this.decodeEndTime;
    }

    public final long getDecodeStartTime() {
        return this.decodeStartTime;
    }

    public final Object getDecodeValue() {
        return this.decodeValue;
    }

    public final long getEnqueueDispatchTime() {
        return this.enqueueDispatchTime;
    }

    public final long getHttpSendTime() {
        return this.httpSendTime;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final ByteString getRawValue() {
        return this.rawValue;
    }

    public final long getReceiveTime() {
        return this.receiveTime;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IDataSync
    public long getRoomId() {
        return this.roomId;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IDataSync
    public String getSyncKey() {
        return this.key;
    }

    public final <T> T getTypedValue() {
        return (T) this.decodeValue;
    }

    public final long getVersion() {
        return this.version;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IDataSync
    public long getWRDSVersion() {
        return this.version;
    }

    /* renamed from: getRawValue, reason: collision with other method in class */
    public final byte[] m1038getRawValue() {
        byte[] byteArray;
        ByteString byteString = this.rawValue;
        if (byteString != null && (byteArray = byteString.toByteArray()) != null) {
            return byteArray;
        }
        return new byte[0];
    }

    public final void setConsumeTime$wrds_release(long j) {
        this.consumeTime = j;
    }

    public final void setDecodeEndTime$wrds_release(long j) {
        this.decodeEndTime = j;
    }

    public final void setDecodeStartTime$wrds_release(long j) {
        this.decodeStartTime = j;
    }

    public final void setEnqueueDispatchTime$wrds_release(long j) {
        this.enqueueDispatchTime = j;
    }

    public final void setHttpSendTime$wrds_release(long j) {
        this.httpSendTime = j;
    }

    public final void setReceiveTime$wrds_release(long j) {
        this.receiveTime = j;
    }

    public RoomDataSync(long j, String key, WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValue, Object obj) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(webcastRoomDataSyncKeyValue, "webcastRoomDataSyncKeyValue");
        this.roomId = j;
        this.key = key;
        Long l = webcastRoomDataSyncKeyValue.version;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        this.version = jLongValue;
        Long l2 = webcastRoomDataSyncKeyValue.msgID;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        this.msgId = jLongValue2;
        String str = webcastRoomDataSyncKeyValue.bizLogID;
        this.bizLogId = str == null ? "" : str;
        this.rawValue = webcastRoomDataSyncKeyValue.payload;
        this.decodeValue = obj;
    }
}
