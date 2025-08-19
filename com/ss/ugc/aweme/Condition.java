package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class Condition extends Message<Condition, Builder> {
    public static final ProtoAdapter<Condition> ADAPTER = new ProtoAdapter_Condition();
    public static final long serialVersionUID = 0;

    @SerializedName("action_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public List<Long> actionIds;

    @SerializedName("action_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public Long actionType;

    @SerializedName("from_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public Long fromTime;

    @SerializedName("preview_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public Long previewTime;

    @SerializedName("to_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public Long toTime;

    public static final class ProtoAdapter_Condition extends ProtoAdapter<Condition> {
        public ProtoAdapter_Condition() {
            super(FieldEncoding.LENGTH_DELIMITED, Condition.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Condition condition) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, condition.fromTime) + protoAdapter.encodedSizeWithTag(2, condition.toTime) + protoAdapter.asRepeated().encodedSizeWithTag(3, condition.actionIds) + protoAdapter.encodedSizeWithTag(4, condition.actionType) + protoAdapter.encodedSizeWithTag(5, condition.previewTime) + condition.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Condition decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.preview_time(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.action_type(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.action_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.to_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.from_time(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Condition condition) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, condition.fromTime);
            protoAdapter.encodeWithTag(protoWriter, 2, condition.toTime);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, condition.actionIds);
            protoAdapter.encodeWithTag(protoWriter, 4, condition.actionType);
            protoAdapter.encodeWithTag(protoWriter, 5, condition.previewTime);
            protoWriter.writeBytes(condition.unknownFields());
        }
    }

    public Condition() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<Condition, Builder> {
        public List<Long> action_ids = Internal.newMutableList();
        public Long action_type;
        public Long from_time;
        public Long preview_time;
        public Long to_time;

        @Override // com.squareup.wire.Message.Builder
        public Condition build() {
            return new Condition(this.from_time, this.to_time, this.action_ids, this.action_type, this.preview_time, buildUnknownFields());
        }

        public Builder action_type(Long l) {
            this.action_type = l;
            return this;
        }

        public Builder from_time(Long l) {
            this.from_time = l;
            return this;
        }

        public Builder preview_time(Long l) {
            this.preview_time = l;
            return this;
        }

        public Builder to_time(Long l) {
            this.to_time = l;
            return this;
        }

        public Builder action_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.action_ids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.from_time = this.fromTime;
        builder.to_time = this.toTime;
        builder.action_ids = Internal.copyOf("actionIds", this.actionIds);
        builder.action_type = this.actionType;
        builder.preview_time = this.previewTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Long l = this.fromTime;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l2 = this.toTime;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode6 = (((i2 + iHashCode2) * 37) + this.actionIds.hashCode()) * 37;
            Long l3 = this.actionType;
            if (l3 != null) {
                iHashCode3 = l3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode6 + iHashCode3) * 37;
            Long l4 = this.previewTime;
            if (l4 != null) {
                iHashCode5 = l4.hashCode();
            }
            int i4 = i3 + iHashCode5;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.fromTime != null) {
            sb.append(", from_time=");
            sb.append(this.fromTime);
        }
        if (this.toTime != null) {
            sb.append(", to_time=");
            sb.append(this.toTime);
        }
        if (!this.actionIds.isEmpty()) {
            sb.append(", action_ids=");
            sb.append(this.actionIds);
        }
        if (this.actionType != null) {
            sb.append(", action_type=");
            sb.append(this.actionType);
        }
        if (this.previewTime != null) {
            sb.append(", preview_time=");
            sb.append(this.previewTime);
        }
        sb.replace(0, 2, "Condition{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Condition)) {
            return false;
        }
        Condition condition = (Condition) obj;
        if (unknownFields().equals(condition.unknownFields()) && Internal.equals(this.fromTime, condition.fromTime) && Internal.equals(this.toTime, condition.toTime) && this.actionIds.equals(condition.actionIds) && Internal.equals(this.actionType, condition.actionType) && Internal.equals(this.previewTime, condition.previewTime)) {
            return true;
        }
        return false;
    }

    public Condition(Long l, Long l2, List<Long> list, Long l3, Long l4) {
        this(l, l2, list, l3, l4, ByteString.EMPTY);
    }

    public Condition(Long l, Long l2, List<Long> list, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.fromTime = l;
        this.toTime = l2;
        this.actionIds = Internal.immutableCopyOf("actionIds", list);
        this.actionType = l3;
        this.previewTime = l4;
    }
}
