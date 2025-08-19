package com.ss.android.ugc.aweme.im.proto;

import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MsgRequest extends AndroidMessage<MsgRequest, Builder> {
    public static final ProtoAdapter<MsgRequest> ADAPTER;
    public static final Parcelable.Creator<MsgRequest> CREATOR;
    public static final MsgCMD DEFAULT_CMD;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.proto.MsgCMD#ADAPTER", tag = 1)
    public final MsgCMD cmd;

    public static final class ProtoAdapter_MsgRequest extends ProtoAdapter<MsgRequest> {
        public ProtoAdapter_MsgRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, MsgRequest.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MsgRequest redact(MsgRequest msgRequest) {
            Builder builderNewBuilder = msgRequest.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MsgRequest msgRequest) {
            return MsgCMD.ADAPTER.encodedSizeWithTag(1, msgRequest.cmd) + msgRequest.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MsgRequest decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        try {
                            builder.cmd(MsgCMD.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pro2.msg19", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MsgRequest msgRequest) {
            MsgCMD.ADAPTER.encodeWithTag(protoWriter, 1, msgRequest.cmd);
            protoWriter.writeBytes(msgRequest.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MsgRequest, Builder> {
        public MsgCMD cmd;

        @Override // com.squareup.wire.Message.Builder
        public MsgRequest build() {
            return new MsgRequest(this.cmd, buildUnknownFields());
        }

        public Builder cmd(MsgCMD msgCMD) {
            this.cmd = msgCMD;
            return this;
        }
    }

    static {
        ProtoAdapter_MsgRequest protoAdapter_MsgRequest = new ProtoAdapter_MsgRequest();
        ADAPTER = protoAdapter_MsgRequest;
        CREATOR = AndroidMessage.newCreator(protoAdapter_MsgRequest);
        DEFAULT_CMD = MsgCMD.None;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            MsgCMD msgCMD = this.cmd;
            if (msgCMD != null) {
                iHashCode = msgCMD.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd = this.cmd;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cmd != null) {
            sb.append(", cmd=");
            sb.append(this.cmd);
        }
        sb.replace(0, 2, "MsgRequest{");
        sb.append('}');
        return sb.toString();
    }

    public MsgRequest(MsgCMD msgCMD) {
        this(msgCMD, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MsgRequest)) {
            return false;
        }
        MsgRequest msgRequest = (MsgRequest) obj;
        if (unknownFields().equals(msgRequest.unknownFields()) && Internal.equals(this.cmd, msgRequest.cmd)) {
            return true;
        }
        return false;
    }

    public MsgRequest(MsgCMD msgCMD, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd = msgCMD;
    }
}
