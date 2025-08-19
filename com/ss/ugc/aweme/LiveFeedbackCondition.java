package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LiveFeedbackCondition extends Message<LiveFeedbackCondition, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public List<Long> actionIds;

    @SerializedName("action_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long actionType;

    @SerializedName("from_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long fromTime;

    @SerializedName("preview_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long previewTime;

    @SerializedName("to_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long toTime;
    public static final Parcelable.Creator<LiveFeedbackCondition> CREATOR = new C445510HSg(LiveFeedbackCondition.class);
    public static final ProtoAdapter<LiveFeedbackCondition> ADAPTER = new ProtoAdapter_LiveFeedbackCondition();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.fromTime);
        parcel.writeLong(this.toTime);
        parcel.writeList(this.actionIds);
        parcel.writeLong(this.actionType);
        parcel.writeLong(this.previewTime);
    }

    public static final class ProtoAdapter_LiveFeedbackCondition extends ProtoAdapter<LiveFeedbackCondition> {
        public ProtoAdapter_LiveFeedbackCondition() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveFeedbackCondition.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveFeedbackCondition decode(ProtoReader protoReader) {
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
        public int encodedSize(LiveFeedbackCondition liveFeedbackCondition) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(liveFeedbackCondition.fromTime)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(liveFeedbackCondition.toTime)) + protoAdapter.asRepeated().encodedSizeWithTag(3, liveFeedbackCondition.actionIds) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(liveFeedbackCondition.actionType)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(liveFeedbackCondition.previewTime)) + liveFeedbackCondition.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LiveFeedbackCondition liveFeedbackCondition) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(liveFeedbackCondition.fromTime));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(liveFeedbackCondition.toTime));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, liveFeedbackCondition.actionIds);
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(liveFeedbackCondition.actionType));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(liveFeedbackCondition.previewTime));
            protoWriter.writeBytes(liveFeedbackCondition.unknownFields());
        }
    }

    public LiveFeedbackCondition() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveFeedbackCondition, Builder> {
        public List<Long> action_ids = Internal.newMutableList();
        public long action_type;
        public long from_time;
        public long preview_time;
        public long to_time;

        @Override // com.squareup.wire.Message.Builder
        public LiveFeedbackCondition build() {
            return new LiveFeedbackCondition(Long.valueOf(this.from_time), Long.valueOf(this.to_time), this.action_ids, Long.valueOf(this.action_type), Long.valueOf(this.preview_time), buildUnknownFields());
        }

        public Builder action_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.action_ids = list;
            return this;
        }

        public Builder action_type(Long l) {
            if (l == null) {
                return this;
            }
            this.action_type = l.longValue();
            return this;
        }

        public Builder from_time(Long l) {
            if (l == null) {
                return this;
            }
            this.from_time = l.longValue();
            return this;
        }

        public Builder preview_time(Long l) {
            if (l == null) {
                return this;
            }
            this.preview_time = l.longValue();
            return this;
        }

        public Builder to_time(Long l) {
            if (l == null) {
                return this;
            }
            this.to_time = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.fromTime), Long.valueOf(this.toTime), this.actionIds, Long.valueOf(this.actionType), Long.valueOf(this.previewTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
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

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", from_time=");
        sb.append(this.fromTime);
        sb.append(", to_time=");
        sb.append(this.toTime);
        List<Long> list = this.actionIds;
        if (list != null && !list.isEmpty()) {
            sb.append(", action_ids=");
            sb.append(this.actionIds);
        }
        sb.append(", action_type=");
        sb.append(this.actionType);
        sb.append(", preview_time=");
        sb.append(this.previewTime);
        sb.replace(0, 2, "LiveFeedbackCondition{");
        sb.append('}');
        return sb.toString();
    }

    public LiveFeedbackCondition(Parcel parcel) {
        super(parcel);
        this.fromTime = parcel.readLong();
        this.toTime = parcel.readLong();
        this.actionIds = parcel.readArrayList(LiveFeedbackCondition.class.getClassLoader());
        this.actionType = parcel.readLong();
        this.previewTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveFeedbackCondition)) {
            return false;
        }
        LiveFeedbackCondition liveFeedbackCondition = (LiveFeedbackCondition) obj;
        if (unknownFields().equals(liveFeedbackCondition.unknownFields()) && Internal.equals(Long.valueOf(this.fromTime), Long.valueOf(liveFeedbackCondition.fromTime)) && Internal.equals(Long.valueOf(this.toTime), Long.valueOf(liveFeedbackCondition.toTime)) && Internal.equals(this.actionIds, liveFeedbackCondition.actionIds) && Internal.equals(Long.valueOf(this.actionType), Long.valueOf(liveFeedbackCondition.actionType)) && Internal.equals(Long.valueOf(this.previewTime), Long.valueOf(liveFeedbackCondition.previewTime))) {
            return true;
        }
        return false;
    }

    public LiveFeedbackCondition(Long l, Long l2, List<Long> list, Long l3, Long l4) {
        this(l, l2, list, l3, l4, ByteString.EMPTY);
    }

    public LiveFeedbackCondition(Long l, Long l2, List<Long> list, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.fromTime = l.longValue();
        this.toTime = l2.longValue();
        this.actionIds = Internal.immutableCopyOf("actionIds", list);
        this.actionType = l3.longValue();
        this.previewTime = l4.longValue();
    }
}
