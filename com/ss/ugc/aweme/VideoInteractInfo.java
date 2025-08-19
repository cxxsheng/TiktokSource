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
public final class VideoInteractInfo extends Message<VideoInteractInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("activity_btn_list")
    @WireField(adapter = "com.ss.ugc.aweme.ActivityBtn#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<ActivityBtn> activityBtnList;

    @SerializedName("activity_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String activityName;

    @SerializedName("event_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String eventData;

    @SerializedName("now_timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long nowTimestamp;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String schema;

    @SerializedName("user_state")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public int userState;
    public static final Parcelable.Creator<VideoInteractInfo> CREATOR = new C445510HSg(VideoInteractInfo.class);
    public static final ProtoAdapter<VideoInteractInfo> ADAPTER = new ProtoAdapter_VideoInteractInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.activityName);
        parcel.writeInt(this.userState);
        parcel.writeTypedList(this.activityBtnList);
        parcel.writeString(this.schema);
        parcel.writeLong(this.nowTimestamp);
        parcel.writeString(this.eventData);
    }

    public static final class ProtoAdapter_VideoInteractInfo extends ProtoAdapter<VideoInteractInfo> {
        public ProtoAdapter_VideoInteractInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoInteractInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoInteractInfo videoInteractInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, videoInteractInfo.activityName) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(videoInteractInfo.userState)) + ActivityBtn.ADAPTER.asRepeated().encodedSizeWithTag(3, videoInteractInfo.activityBtnList) + protoAdapter.encodedSizeWithTag(4, videoInteractInfo.schema) + ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(videoInteractInfo.nowTimestamp)) + protoAdapter.encodedSizeWithTag(6, videoInteractInfo.eventData) + videoInteractInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoInteractInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.activity_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.user_state(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.activity_btn_list.add(ActivityBtn.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.now_timestamp(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.event_data(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoInteractInfo videoInteractInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, videoInteractInfo.activityName);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(videoInteractInfo.userState));
            ActivityBtn.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, videoInteractInfo.activityBtnList);
            protoAdapter.encodeWithTag(protoWriter, 4, videoInteractInfo.schema);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(videoInteractInfo.nowTimestamp));
            protoAdapter.encodeWithTag(protoWriter, 6, videoInteractInfo.eventData);
            protoWriter.writeBytes(videoInteractInfo.unknownFields());
        }
    }

    public VideoInteractInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoInteractInfo, Builder> {
        public List<ActivityBtn> activity_btn_list = Internal.newMutableList();
        public String activity_name;
        public String event_data;
        public long now_timestamp;
        public String schema;
        public int user_state;

        @Override // com.squareup.wire.Message.Builder
        public VideoInteractInfo build() {
            return new VideoInteractInfo(this.activity_name, Integer.valueOf(this.user_state), this.activity_btn_list, this.schema, Long.valueOf(this.now_timestamp), this.event_data, buildUnknownFields());
        }

        public Builder activity_name(String str) {
            this.activity_name = str;
            return this;
        }

        public Builder event_data(String str) {
            this.event_data = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder activity_btn_list(List<ActivityBtn> list) {
            Internal.checkElementsNotNull(list);
            this.activity_btn_list = list;
            return this;
        }

        public Builder now_timestamp(Long l) {
            if (l == null) {
                return this;
            }
            this.now_timestamp = l.longValue();
            return this;
        }

        public Builder user_state(Integer num) {
            if (num == null) {
                return this;
            }
            this.user_state = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.activityName, Integer.valueOf(this.userState), this.activityBtnList, this.schema, Long.valueOf(this.nowTimestamp), this.eventData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.activity_name = this.activityName;
        builder.user_state = this.userState;
        builder.activity_btn_list = Internal.copyOf("activityBtnList", this.activityBtnList);
        builder.schema = this.schema;
        builder.now_timestamp = this.nowTimestamp;
        builder.event_data = this.eventData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.activityName != null) {
            sb.append(", activity_name=");
            sb.append(this.activityName);
        }
        sb.append(", user_state=");
        sb.append(this.userState);
        List<ActivityBtn> list = this.activityBtnList;
        if (list != null && !list.isEmpty()) {
            sb.append(", activity_btn_list=");
            sb.append(this.activityBtnList);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", now_timestamp=");
        sb.append(this.nowTimestamp);
        if (this.eventData != null) {
            sb.append(", event_data=");
            sb.append(this.eventData);
        }
        sb.replace(0, 2, "VideoInteractInfo{");
        sb.append('}');
        return sb.toString();
    }

    public VideoInteractInfo(Parcel parcel) {
        super(parcel);
        this.activityName = parcel.readString();
        this.userState = parcel.readInt();
        this.activityBtnList = parcel.createTypedArrayList(ActivityBtn.CREATOR);
        this.schema = parcel.readString();
        this.nowTimestamp = parcel.readLong();
        this.eventData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoInteractInfo)) {
            return false;
        }
        VideoInteractInfo videoInteractInfo = (VideoInteractInfo) obj;
        if (unknownFields().equals(videoInteractInfo.unknownFields()) && Internal.equals(this.activityName, videoInteractInfo.activityName) && Internal.equals(Integer.valueOf(this.userState), Integer.valueOf(videoInteractInfo.userState)) && Internal.equals(this.activityBtnList, videoInteractInfo.activityBtnList) && Internal.equals(this.schema, videoInteractInfo.schema) && Internal.equals(Long.valueOf(this.nowTimestamp), Long.valueOf(videoInteractInfo.nowTimestamp)) && Internal.equals(this.eventData, videoInteractInfo.eventData)) {
            return true;
        }
        return false;
    }

    public VideoInteractInfo(String str, Integer num, List<ActivityBtn> list, String str2, Long l, String str3) {
        this(str, num, list, str2, l, str3, ByteString.EMPTY);
    }

    public VideoInteractInfo(String str, Integer num, List<ActivityBtn> list, String str2, Long l, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.activityName = str;
        this.userState = num.intValue();
        this.activityBtnList = Internal.immutableCopyOf("activityBtnList", list);
        this.schema = str2;
        this.nowTimestamp = l.longValue();
        this.eventData = str3;
    }
}
