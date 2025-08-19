package com.bytedance.common.wschannel.model;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.MessageAckEvent;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class WsChannelMsg implements Parcelable {
    public static final Parcelable.Creator<WsChannelMsg> CREATOR = new Parcelable.Creator<WsChannelMsg>() { // from class: com.bytedance.common.wschannel.model.WsChannelMsg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WsChannelMsg[] newArray(int i) {
            return new WsChannelMsg[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WsChannelMsg createFromParcel(Parcel parcel) {
            return new WsChannelMsg(parcel);
        }
    };
    public static WsChannelMsg EMPTY = new WsChannelMsg();
    public int channelId;
    public boolean isAckMsg;
    public long logId;
    public String logInfo;
    public int method;
    public List<MsgHeader> msgHeaders;
    public String msgId;
    public NewMsgTimeHolder newMsgTimeHolder;
    public byte[] payload;
    public String payloadEncoding;
    public String payloadType;
    public transient long receiveDataFromIpcTs;
    public ComponentName replayToComponentName;
    public long seqId;
    public String serverTiming;
    public int service;
    public MessageAckEvent.MessageState state;
    public String uuid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class MsgHeader implements Parcelable {
        public static final Parcelable.Creator<MsgHeader> CREATOR = new Parcelable.Creator<MsgHeader>() { // from class: com.bytedance.common.wschannel.model.WsChannelMsg.MsgHeader.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MsgHeader[] newArray(int i) {
                return new MsgHeader[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MsgHeader createFromParcel(Parcel parcel) {
                MsgHeader msgHeader = new MsgHeader();
                msgHeader.key = parcel.readString();
                msgHeader.value = parcel.readString();
                return msgHeader;
            }
        };
        public String key;
        public String value;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getKey() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MsgHeader{key='");
            sb.append(this.key);
            sb.append('\'');
            sb.append(", value='");
            sb.append(this.value);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setValue(String str) {
            this.value = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.key);
            parcel.writeString(this.value);
        }
    }

    public int getChannelId() {
        return this.channelId;
    }

    public long getLogId() {
        return this.logId;
    }

    public String getLogInfo() {
        return this.logInfo;
    }

    public int getMethod() {
        return this.method;
    }

    public List<MsgHeader> getMsgHeaders() {
        return this.msgHeaders;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public NewMsgTimeHolder getNewMsgTimeHolder() {
        return this.newMsgTimeHolder;
    }

    public String getPayloadEncoding() {
        return this.payloadEncoding;
    }

    public String getPayloadType() {
        return this.payloadType;
    }

    public ComponentName getReplayToComponentName() {
        return this.replayToComponentName;
    }

    public long getSeqId() {
        return this.seqId;
    }

    public String getServerTiming() {
        return this.serverTiming;
    }

    public int getService() {
        return this.service;
    }

    public MessageAckEvent.MessageState getState() {
        return this.state;
    }

    public String getUUID() {
        return this.uuid;
    }

    public boolean isAckMsg() {
        return this.isAckMsg;
    }

    public WsChannelMsg() {
        this.state = MessageAckEvent.MessageState.Default;
    }

    public byte[] getPayload() {
        if (this.payload == null) {
            this.payload = new byte[1];
        }
        return this.payload;
    }

    public static final class Builder {
        public long logId;
        public final int mChannelId;
        public int method;
        public byte[] payload;
        public ComponentName replyComponentName;
        public long seqId;
        public int service;
        public Map<String, String> headers = new HashMap();
        public String payloadType = "";
        public String payloadEncoding = "";

        public WsChannelMsg build() {
            if (this.mChannelId > 0) {
                if (this.service >= 0) {
                    if (this.method > 0) {
                        if (this.payload != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Map.Entry<String, String> entry : this.headers.entrySet()) {
                                MsgHeader msgHeader = new MsgHeader();
                                msgHeader.setKey(entry.getKey());
                                msgHeader.setValue(entry.getValue());
                                arrayList.add(msgHeader);
                            }
                            return new WsChannelMsg(this.mChannelId, this.seqId, this.logId, this.service, this.method, arrayList, this.payloadEncoding, this.payloadType, this.payload, this.replyComponentName);
                        }
                        throw new IllegalArgumentException("illegal payload");
                    }
                    throw new IllegalArgumentException("illegal method");
                }
                throw new IllegalArgumentException("illegal service");
            }
            throw new IllegalArgumentException("illegal channelId");
        }

        public Builder setLogId(long j) {
            this.logId = j;
            return this;
        }

        public Builder setMethod(int i) {
            this.method = i;
            return this;
        }

        public Builder setPayload(byte[] bArr) {
            this.payload = bArr;
            return this;
        }

        public Builder setPayloadEncoding(String str) {
            this.payloadEncoding = str;
            return this;
        }

        public Builder setPayloadType(String str) {
            this.payloadType = str;
            return this;
        }

        public Builder setReplyComponentName(ComponentName componentName) {
            this.replyComponentName = componentName;
            return this;
        }

        public Builder setSeqId(long j) {
            this.seqId = j;
            return this;
        }

        public Builder setService(int i) {
            this.service = i;
            return this;
        }

        public static Builder create(int i) {
            return new Builder(i);
        }

        public Builder(int i) {
            this.mChannelId = i;
        }

        public Builder addMsgHeader(String str, String str2) {
            this.headers.put(str, str2);
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WsChannelMsg{, channelId = ");
        sb.append(this.channelId);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(", service=");
        sb.append(this.service);
        sb.append(", method=");
        sb.append(this.method);
        sb.append(", msgHeaders=");
        sb.append(this.msgHeaders);
        sb.append(", payloadEncoding='");
        sb.append(this.payloadEncoding);
        sb.append('\'');
        sb.append(", payloadType='");
        sb.append(this.payloadType);
        sb.append('\'');
        sb.append(", payload=");
        sb.append(Arrays.toString(this.payload));
        sb.append(", replayToComponentName=");
        sb.append(this.replayToComponentName);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Map<String, String> toMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("seqId", String.valueOf(this.seqId));
        linkedHashMap.put("logId", String.valueOf(this.logId));
        linkedHashMap.put("service", String.valueOf(this.service));
        linkedHashMap.put("method", String.valueOf(this.method));
        linkedHashMap.put("payloadEncoding", this.payloadEncoding);
        linkedHashMap.put("payloadType", this.payloadType);
        try {
            linkedHashMap.put("payload_md5", Utils.byte2HexStr(MessageDigest.getInstance("MD5").digest(this.payload), ""));
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.mo.WsChannelMsg", "tma", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        linkedHashMap.put("channelId", String.valueOf(this.channelId));
        for (MsgHeader msgHeader : this.msgHeaders) {
            linkedHashMap.put(msgHeader.key, msgHeader.value);
        }
        return linkedHashMap;
    }

    public void setChannelId(int i) {
        this.channelId = i;
    }

    public void setIsAckMsg(boolean z) {
        this.isAckMsg = z;
    }

    public void setLogId(long j) {
        this.logId = j;
    }

    public void setLogInfo(String str) {
        this.logInfo = str;
    }

    public void setMethod(int i) {
        this.method = i;
    }

    public void setMsgHeaders(List<MsgHeader> list) {
        this.msgHeaders = list;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setNewMsgTimeHolder(NewMsgTimeHolder newMsgTimeHolder) {
        this.newMsgTimeHolder = newMsgTimeHolder;
    }

    public void setPayload(byte[] bArr) {
        this.payload = bArr;
    }

    public void setPayloadEncoding(String str) {
        this.payloadEncoding = str;
    }

    public void setPayloadType(String str) {
        this.payloadType = str;
    }

    public void setReplayToComponentName(ComponentName componentName) {
        this.replayToComponentName = componentName;
    }

    public void setSeqId(long j) {
        this.seqId = j;
    }

    public void setServerTiming(String str) {
        this.serverTiming = str;
    }

    public void setService(int i) {
        this.service = i;
    }

    public void setState(MessageAckEvent.MessageState messageState) {
        this.state = messageState;
    }

    public void setUUID(String str) {
        this.uuid = str;
    }

    public WsChannelMsg(WsChannelMsg wsChannelMsg) {
        this.state = MessageAckEvent.MessageState.Default;
        setSeqId(wsChannelMsg.getSeqId());
        setLogId(wsChannelMsg.getLogId());
        setService(wsChannelMsg.getService());
        setMethod(wsChannelMsg.getMethod());
        setMsgHeaders(wsChannelMsg.getMsgHeaders());
        setPayload(wsChannelMsg.getPayload());
        setPayloadEncoding(wsChannelMsg.getPayloadEncoding());
        setPayloadType(wsChannelMsg.getPayloadType());
        setChannelId(wsChannelMsg.getChannelId());
        setReplayToComponentName(wsChannelMsg.getReplayToComponentName());
        setNewMsgTimeHolder(wsChannelMsg.getNewMsgTimeHolder());
        setIsAckMsg(wsChannelMsg.isAckMsg());
        setUUID(wsChannelMsg.getUUID());
        setState(wsChannelMsg.getState());
        setLogInfo(wsChannelMsg.logInfo);
        setServerTiming(wsChannelMsg.serverTiming);
        setMsgId(wsChannelMsg.msgId);
    }

    public WsChannelMsg(Parcel parcel) {
        boolean z;
        this.state = MessageAckEvent.MessageState.Default;
        this.seqId = parcel.readLong();
        this.logId = parcel.readLong();
        this.service = parcel.readInt();
        this.method = parcel.readInt();
        this.msgHeaders = parcel.createTypedArrayList(MsgHeader.CREATOR);
        this.payloadEncoding = parcel.readString();
        this.payloadType = parcel.readString();
        this.payload = parcel.createByteArray();
        this.replayToComponentName = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
        this.channelId = parcel.readInt();
        this.uuid = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAckMsg = z;
        this.state = MessageAckEvent.MessageState.valueOf(parcel.readInt());
        this.newMsgTimeHolder = (NewMsgTimeHolder) parcel.readParcelable(NewMsgTimeHolder.class.getClassLoader());
        this.logInfo = parcel.readString();
        this.serverTiming = parcel.readString();
        this.msgId = parcel.readString();
    }

    public void addHeader(String str, String str2) {
        MsgHeader msgHeader = new MsgHeader();
        msgHeader.setKey(str);
        msgHeader.setValue(str2);
        this.msgHeaders.add(msgHeader);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.seqId);
        parcel.writeLong(this.logId);
        parcel.writeInt(this.service);
        parcel.writeInt(this.method);
        parcel.writeTypedList(this.msgHeaders);
        parcel.writeString(this.payloadEncoding);
        parcel.writeString(this.payloadType);
        parcel.writeByteArray(this.payload);
        parcel.writeParcelable(this.replayToComponentName, i);
        parcel.writeInt(this.channelId);
        parcel.writeString(this.uuid);
        parcel.writeByte(this.isAckMsg ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.state.getTypeValue());
        parcel.writeParcelable(this.newMsgTimeHolder, i);
        parcel.writeString(this.logInfo);
        parcel.writeString(this.serverTiming);
        parcel.writeString(this.msgId);
    }

    public WsChannelMsg(int i, int i2, int i3, String str, boolean z) {
        this.state = MessageAckEvent.MessageState.Default;
        this.channelId = i;
        this.service = i2;
        this.method = i3;
        this.uuid = str;
        this.isAckMsg = z;
    }

    public WsChannelMsg(int i, long j, long j2, int i2, int i3, List<MsgHeader> list, String str, String str2, byte[] bArr, ComponentName componentName) {
        this.state = MessageAckEvent.MessageState.Default;
        this.channelId = i;
        this.seqId = j;
        this.logId = j2;
        this.service = i2;
        this.method = i3;
        this.msgHeaders = list;
        this.payloadEncoding = str;
        this.payloadType = str2;
        this.payload = bArr;
        this.replayToComponentName = componentName;
    }
}
