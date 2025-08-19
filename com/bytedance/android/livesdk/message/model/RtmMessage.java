package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RTMMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RtmMessage extends FlexModelBase<IRtmMessageBridge> implements IRtmMessageBridge {

    @SerializedName("header")
    public Header mHeader;

    @SerializedName("payload")
    public byte[] mPayload;

    @ProtoMessage("webcast.data.RTMMessage.Header")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Header extends FlexModelBase<IRtmMessageBridge.Header> implements IRtmMessageBridge.Header {

        @SerializedName("create_time")
        public long mCreateTime;

        @SerializedName("method")
        public String mMethod;

        @SerializedName("msg_id")
        public long mMsgId;

        @SerializedName("room_id")
        public long mRoomId;

        @Override // com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge.Header
        public long getCreateTime() {
            return this.mCreateTime;
        }

        @Override // com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge.Header
        public String getMethod() {
            return this.mMethod;
        }

        @Override // com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge.Header
        public long getMsgId() {
            return this.mMsgId;
        }

        @Override // com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge.Header
        public long getRoomId() {
            return this.mRoomId;
        }

        public Header() {
            super(IRtmMessageBridge.Header.class);
        }
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge
    public IRtmMessageBridge.Header getHeader() {
        return this.mHeader;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge
    public byte[] getPayload() {
        return this.mPayload;
    }

    public RtmMessage() {
        super(IRtmMessageBridge.class);
    }
}
