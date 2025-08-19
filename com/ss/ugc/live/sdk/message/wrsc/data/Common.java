package com.ss.ugc.live.sdk.message.wrsc.data;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class Common extends AndroidMessage<Common, Builder> {
    public static final ProtoAdapter<Common> ADAPTER;
    public static final Parcelable.Creator<Common> CREATOR;
    public static final Long DEFAULT_CHANNEL_ID;
    public static final Long DEFAULT_CREATE_TIME;
    public static final Long DEFAULT_MSG_ID;
    public static final Long DEFAULT_ROOM_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String method;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long msg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long room_id;

    public static final class ProtoAdapter_Common extends ProtoAdapter<Common> {
        public ProtoAdapter_Common() {
            super(FieldEncoding.LENGTH_DELIMITED, Common.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Common redact(Common common) {
            Builder builderNewBuilder = common.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Common common) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, common.method);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, common.msg_id) + protoAdapter.encodedSizeWithTag(3, common.room_id) + protoAdapter.encodedSizeWithTag(4, common.create_time) + protoAdapter.encodedSizeWithTag(4, common.channel_id) + common.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Common decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 21) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.channel_id(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.room_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.msg_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.method(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Common common) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, common.method);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, common.msg_id);
            protoAdapter.encodeWithTag(protoWriter, 3, common.room_id);
            protoAdapter.encodeWithTag(protoWriter, 4, common.create_time);
            protoAdapter.encodeWithTag(protoWriter, 21, common.channel_id);
            protoWriter.writeBytes(common.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Common, Builder> {
        public String method = "";
        public Long msg_id = 0L;
        public Long room_id = 0L;
        public Long create_time = 0L;
        public Long channel_id = 0L;

        @Override // com.squareup.wire.Message.Builder
        public Common build() {
            return new Common(this.method, this.msg_id, this.room_id, this.create_time, this.channel_id, buildUnknownFields());
        }

        public Builder channel_id(Long l) {
            this.channel_id = l;
            return this;
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder method(String str) {
            this.method = str;
            return this;
        }

        public Builder msg_id(Long l) {
            this.msg_id = l;
            return this;
        }

        public Builder room_id(Long l) {
            this.room_id = l;
            return this;
        }
    }

    static {
        ProtoAdapter_Common protoAdapter_Common = new ProtoAdapter_Common();
        ADAPTER = protoAdapter_Common;
        CREATOR = AndroidMessage.newCreator(protoAdapter_Common);
        DEFAULT_MSG_ID = 0L;
        DEFAULT_ROOM_ID = 0L;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_CHANNEL_ID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.method = this.method;
        builder.msg_id = this.msg_id;
        builder.room_id = this.room_id;
        builder.create_time = this.create_time;
        builder.channel_id = this.channel_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            String str = this.method;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.msg_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.room_id;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l3 = this.create_time;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l4 = this.channel_id;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.method != null) {
            sb.append(", method=");
            sb.append(this.method);
        }
        if (this.msg_id != null) {
            sb.append(", msg_id=");
            sb.append(this.msg_id);
        }
        if (this.room_id != null) {
            sb.append(", room_id=");
            sb.append(this.room_id);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.channel_id != null) {
            sb.append(", channel_id=");
            sb.append(this.channel_id);
        }
        sb.replace(0, 2, "Common{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Common)) {
            return false;
        }
        Common common = (Common) obj;
        if (unknownFields().equals(common.unknownFields()) && Internal.equals(this.method, common.method) && Internal.equals(this.msg_id, common.msg_id) && Internal.equals(this.room_id, common.room_id) && Internal.equals(this.create_time, common.create_time) && Internal.equals(this.channel_id, common.channel_id)) {
            return true;
        }
        return false;
    }

    public Common(String str, Long l, Long l2, Long l3, Long l4) {
        this(str, l, l2, l3, l4, ByteString.EMPTY);
    }

    public Common(String str, Long l, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.method = str;
        this.msg_id = l;
        this.room_id = l2;
        this.create_time = l3;
        this.channel_id = l4;
    }
}
