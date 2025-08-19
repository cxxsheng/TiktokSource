package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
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
public final class DanmakuControlStruct extends Message<DanmakuControlStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("activities")
    @WireField(adapter = "com.ss.ugc.aweme.DanmakuAcivityStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public List<DanmakuAcivityStruct> activities;

    @SerializedName("bonus_scene_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int bonusSceneId;

    @SerializedName("danmaku_cnt")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long danmakuCnt;

    @SerializedName("enable_danmaku")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean enableDanmaku;

    @SerializedName("first_danmaku_offset")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public long firstDanmakuOffset;

    @SerializedName("is_post_denied")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean isPostDenied;

    @SerializedName("last_danmaku_offset")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public long lastDanmakuOffset;

    @SerializedName("pass_through_params")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String passThroughParams;

    @SerializedName("pendant_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int pendantId;

    @SerializedName("placeholder")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String placeholder;

    @SerializedName("post_denied_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String postDeniedReason;

    @SerializedName("post_guide")
    @WireField(adapter = "com.ss.ugc.aweme.DanmakuPostGuideStruct#ADAPTER", tag = 13)
    public DanmakuPostGuideStruct postGuide;

    @SerializedName("post_privilege_level")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int postPrivilegeLevel;

    @SerializedName("skip_danmaku")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean skipDanmaku;

    @SerializedName("smart_mode_decision")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public int smartModeDecision;
    public static final Parcelable.Creator<DanmakuControlStruct> CREATOR = new C445510HSg(DanmakuControlStruct.class);
    public static final ProtoAdapter<DanmakuControlStruct> ADAPTER = new ProtoAdapter_DanmakuControlStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.enableDanmaku ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.postPrivilegeLevel);
        parcel.writeByte(this.isPostDenied ? (byte) 1 : (byte) 0);
        parcel.writeString(this.postDeniedReason);
        parcel.writeInt(this.bonusSceneId);
        parcel.writeInt(this.pendantId);
        parcel.writeByte(this.skipDanmaku ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.danmakuCnt);
        parcel.writeTypedList(this.activities);
        parcel.writeString(this.passThroughParams);
        parcel.writeInt(this.smartModeDecision);
        parcel.writeString(this.placeholder);
        parcel.writeParcelable(this.postGuide, i);
        parcel.writeLong(this.firstDanmakuOffset);
        parcel.writeLong(this.lastDanmakuOffset);
    }

    public static final class ProtoAdapter_DanmakuControlStruct extends ProtoAdapter<DanmakuControlStruct> {
        public ProtoAdapter_DanmakuControlStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DanmakuControlStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DanmakuControlStruct danmakuControlStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(danmakuControlStruct.enableDanmaku));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(danmakuControlStruct.postPrivilegeLevel)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(danmakuControlStruct.isPostDenied));
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, danmakuControlStruct.postDeniedReason) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(danmakuControlStruct.bonusSceneId)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(danmakuControlStruct.pendantId)) + protoAdapter.encodedSizeWithTag(7, Boolean.valueOf(danmakuControlStruct.skipDanmaku));
            ProtoAdapter<Long> protoAdapter4 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(8, Long.valueOf(danmakuControlStruct.danmakuCnt)) + DanmakuAcivityStruct.ADAPTER.asRepeated().encodedSizeWithTag(9, danmakuControlStruct.activities) + protoAdapter3.encodedSizeWithTag(10, danmakuControlStruct.passThroughParams) + protoAdapter2.encodedSizeWithTag(11, Integer.valueOf(danmakuControlStruct.smartModeDecision)) + protoAdapter3.encodedSizeWithTag(12, danmakuControlStruct.placeholder) + DanmakuPostGuideStruct.ADAPTER.encodedSizeWithTag(13, danmakuControlStruct.postGuide) + protoAdapter4.encodedSizeWithTag(16, Long.valueOf(danmakuControlStruct.firstDanmakuOffset)) + protoAdapter4.encodedSizeWithTag(17, Long.valueOf(danmakuControlStruct.lastDanmakuOffset)) + danmakuControlStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DanmakuControlStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.enable_danmaku(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.post_privilege_level(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.is_post_denied(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.post_denied_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.bonus_scene_id(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.pendant_id(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.skip_danmaku(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.danmaku_cnt(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.activities.add(DanmakuAcivityStruct.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.pass_through_params(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.smart_mode_decision(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.placeholder(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.post_guide(DanmakuPostGuideStruct.ADAPTER.decode(protoReader));
                            break;
                        case 14:
                        case 15:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 16:
                            builder.first_danmaku_offset(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.last_danmaku_offset(ProtoAdapter.INT64.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DanmakuControlStruct danmakuControlStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(danmakuControlStruct.enableDanmaku));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(danmakuControlStruct.postPrivilegeLevel));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(danmakuControlStruct.isPostDenied));
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 4, danmakuControlStruct.postDeniedReason);
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(danmakuControlStruct.bonusSceneId));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(danmakuControlStruct.pendantId));
            protoAdapter.encodeWithTag(protoWriter, 7, Boolean.valueOf(danmakuControlStruct.skipDanmaku));
            ProtoAdapter<Long> protoAdapter4 = ProtoAdapter.INT64;
            protoAdapter4.encodeWithTag(protoWriter, 8, Long.valueOf(danmakuControlStruct.danmakuCnt));
            DanmakuAcivityStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, danmakuControlStruct.activities);
            protoAdapter3.encodeWithTag(protoWriter, 10, danmakuControlStruct.passThroughParams);
            protoAdapter2.encodeWithTag(protoWriter, 11, Integer.valueOf(danmakuControlStruct.smartModeDecision));
            protoAdapter3.encodeWithTag(protoWriter, 12, danmakuControlStruct.placeholder);
            DanmakuPostGuideStruct.ADAPTER.encodeWithTag(protoWriter, 13, danmakuControlStruct.postGuide);
            protoAdapter4.encodeWithTag(protoWriter, 16, Long.valueOf(danmakuControlStruct.firstDanmakuOffset));
            protoAdapter4.encodeWithTag(protoWriter, 17, Long.valueOf(danmakuControlStruct.lastDanmakuOffset));
            protoWriter.writeBytes(danmakuControlStruct.unknownFields());
        }
    }

    public DanmakuControlStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DanmakuControlStruct, Builder> {
        public List<DanmakuAcivityStruct> activities = Internal.newMutableList();
        public int bonus_scene_id;
        public long danmaku_cnt;
        public boolean enable_danmaku;
        public long first_danmaku_offset;
        public boolean is_post_denied;
        public long last_danmaku_offset;
        public String pass_through_params;
        public int pendant_id;
        public String placeholder;
        public String post_denied_reason;
        public DanmakuPostGuideStruct post_guide;
        public int post_privilege_level;
        public boolean skip_danmaku;
        public int smart_mode_decision;

        @Override // com.squareup.wire.Message.Builder
        public DanmakuControlStruct build() {
            return new DanmakuControlStruct(Boolean.valueOf(this.enable_danmaku), Integer.valueOf(this.post_privilege_level), Boolean.valueOf(this.is_post_denied), this.post_denied_reason, Integer.valueOf(this.bonus_scene_id), Integer.valueOf(this.pendant_id), Boolean.valueOf(this.skip_danmaku), Long.valueOf(this.danmaku_cnt), this.activities, this.pass_through_params, Integer.valueOf(this.smart_mode_decision), this.placeholder, this.post_guide, Long.valueOf(this.first_danmaku_offset), Long.valueOf(this.last_danmaku_offset), buildUnknownFields());
        }

        public Builder pass_through_params(String str) {
            this.pass_through_params = str;
            return this;
        }

        public Builder placeholder(String str) {
            this.placeholder = str;
            return this;
        }

        public Builder post_denied_reason(String str) {
            this.post_denied_reason = str;
            return this;
        }

        public Builder post_guide(DanmakuPostGuideStruct danmakuPostGuideStruct) {
            this.post_guide = danmakuPostGuideStruct;
            return this;
        }

        public Builder activities(List<DanmakuAcivityStruct> list) {
            Internal.checkElementsNotNull(list);
            this.activities = list;
            return this;
        }

        public Builder bonus_scene_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.bonus_scene_id = num.intValue();
            return this;
        }

        public Builder danmaku_cnt(Long l) {
            if (l == null) {
                return this;
            }
            this.danmaku_cnt = l.longValue();
            return this;
        }

        public Builder enable_danmaku(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable_danmaku = bool.booleanValue();
            return this;
        }

        public Builder first_danmaku_offset(Long l) {
            if (l == null) {
                return this;
            }
            this.first_danmaku_offset = l.longValue();
            return this;
        }

        public Builder is_post_denied(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_post_denied = bool.booleanValue();
            return this;
        }

        public Builder last_danmaku_offset(Long l) {
            if (l == null) {
                return this;
            }
            this.last_danmaku_offset = l.longValue();
            return this;
        }

        public Builder pendant_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.pendant_id = num.intValue();
            return this;
        }

        public Builder post_privilege_level(Integer num) {
            if (num == null) {
                return this;
            }
            this.post_privilege_level = num.intValue();
            return this;
        }

        public Builder skip_danmaku(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.skip_danmaku = bool.booleanValue();
            return this;
        }

        public Builder smart_mode_decision(Integer num) {
            if (num == null) {
                return this;
            }
            this.smart_mode_decision = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.enable_danmaku = this.enableDanmaku;
        builder.post_privilege_level = this.postPrivilegeLevel;
        builder.is_post_denied = this.isPostDenied;
        builder.post_denied_reason = this.postDeniedReason;
        builder.bonus_scene_id = this.bonusSceneId;
        builder.pendant_id = this.pendantId;
        builder.skip_danmaku = this.skipDanmaku;
        builder.danmaku_cnt = this.danmakuCnt;
        builder.activities = Internal.copyOf("activities", this.activities);
        builder.pass_through_params = this.passThroughParams;
        builder.smart_mode_decision = this.smartModeDecision;
        builder.placeholder = this.placeholder;
        builder.post_guide = this.postGuide;
        builder.first_danmaku_offset = this.firstDanmakuOffset;
        builder.last_danmaku_offset = this.lastDanmakuOffset;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.enableDanmaku), Integer.valueOf(this.postPrivilegeLevel), Boolean.valueOf(this.isPostDenied), this.postDeniedReason, Integer.valueOf(this.bonusSceneId), Integer.valueOf(this.pendantId), Boolean.valueOf(this.skipDanmaku), Long.valueOf(this.danmakuCnt), this.activities, this.passThroughParams, Integer.valueOf(this.smartModeDecision), this.placeholder, this.postGuide, Long.valueOf(this.firstDanmakuOffset), Long.valueOf(this.lastDanmakuOffset));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", enable_danmaku=");
        sb.append(this.enableDanmaku);
        sb.append(", post_privilege_level=");
        sb.append(this.postPrivilegeLevel);
        sb.append(", is_post_denied=");
        sb.append(this.isPostDenied);
        if (this.postDeniedReason != null) {
            sb.append(", post_denied_reason=");
            sb.append(this.postDeniedReason);
        }
        sb.append(", bonus_scene_id=");
        sb.append(this.bonusSceneId);
        sb.append(", pendant_id=");
        sb.append(this.pendantId);
        sb.append(", skip_danmaku=");
        sb.append(this.skipDanmaku);
        sb.append(", danmaku_cnt=");
        sb.append(this.danmakuCnt);
        List<DanmakuAcivityStruct> list = this.activities;
        if (list != null && !list.isEmpty()) {
            sb.append(", activities=");
            sb.append(this.activities);
        }
        if (this.passThroughParams != null) {
            sb.append(", pass_through_params=");
            sb.append(this.passThroughParams);
        }
        sb.append(", smart_mode_decision=");
        sb.append(this.smartModeDecision);
        if (this.placeholder != null) {
            sb.append(", placeholder=");
            sb.append(this.placeholder);
        }
        if (this.postGuide != null) {
            sb.append(", post_guide=");
            sb.append(this.postGuide);
        }
        sb.append(", first_danmaku_offset=");
        sb.append(this.firstDanmakuOffset);
        sb.append(", last_danmaku_offset=");
        sb.append(this.lastDanmakuOffset);
        sb.replace(0, 2, "DanmakuControlStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DanmakuControlStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableDanmaku = z;
        this.postPrivilegeLevel = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isPostDenied = z2;
        this.postDeniedReason = parcel.readString();
        this.bonusSceneId = parcel.readInt();
        this.pendantId = parcel.readInt();
        this.skipDanmaku = parcel.readByte() != 0;
        this.danmakuCnt = parcel.readLong();
        this.activities = parcel.createTypedArrayList(DanmakuAcivityStruct.CREATOR);
        this.passThroughParams = parcel.readString();
        this.smartModeDecision = parcel.readInt();
        this.placeholder = parcel.readString();
        this.postGuide = (DanmakuPostGuideStruct) parcel.readParcelable(DanmakuPostGuideStruct.class.getClassLoader());
        this.firstDanmakuOffset = parcel.readLong();
        this.lastDanmakuOffset = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DanmakuControlStruct)) {
            return false;
        }
        DanmakuControlStruct danmakuControlStruct = (DanmakuControlStruct) obj;
        if (unknownFields().equals(danmakuControlStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.enableDanmaku), Boolean.valueOf(danmakuControlStruct.enableDanmaku)) && Internal.equals(Integer.valueOf(this.postPrivilegeLevel), Integer.valueOf(danmakuControlStruct.postPrivilegeLevel)) && Internal.equals(Boolean.valueOf(this.isPostDenied), Boolean.valueOf(danmakuControlStruct.isPostDenied)) && Internal.equals(this.postDeniedReason, danmakuControlStruct.postDeniedReason) && Internal.equals(Integer.valueOf(this.bonusSceneId), Integer.valueOf(danmakuControlStruct.bonusSceneId)) && Internal.equals(Integer.valueOf(this.pendantId), Integer.valueOf(danmakuControlStruct.pendantId)) && Internal.equals(Boolean.valueOf(this.skipDanmaku), Boolean.valueOf(danmakuControlStruct.skipDanmaku)) && Internal.equals(Long.valueOf(this.danmakuCnt), Long.valueOf(danmakuControlStruct.danmakuCnt)) && Internal.equals(this.activities, danmakuControlStruct.activities) && Internal.equals(this.passThroughParams, danmakuControlStruct.passThroughParams) && Internal.equals(Integer.valueOf(this.smartModeDecision), Integer.valueOf(danmakuControlStruct.smartModeDecision)) && Internal.equals(this.placeholder, danmakuControlStruct.placeholder) && Internal.equals(this.postGuide, danmakuControlStruct.postGuide) && Internal.equals(Long.valueOf(this.firstDanmakuOffset), Long.valueOf(danmakuControlStruct.firstDanmakuOffset)) && Internal.equals(Long.valueOf(this.lastDanmakuOffset), Long.valueOf(danmakuControlStruct.lastDanmakuOffset))) {
            return true;
        }
        return false;
    }

    public DanmakuControlStruct(Boolean bool, Integer num, Boolean bool2, String str, Integer num2, Integer num3, Boolean bool3, Long l, List<DanmakuAcivityStruct> list, String str2, Integer num4, String str3, DanmakuPostGuideStruct danmakuPostGuideStruct, Long l2, Long l3) {
        this(bool, num, bool2, str, num2, num3, bool3, l, list, str2, num4, str3, danmakuPostGuideStruct, l2, l3, ByteString.EMPTY);
    }

    public DanmakuControlStruct(Boolean bool, Integer num, Boolean bool2, String str, Integer num2, Integer num3, Boolean bool3, Long l, List<DanmakuAcivityStruct> list, String str2, Integer num4, String str3, DanmakuPostGuideStruct danmakuPostGuideStruct, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.enableDanmaku = bool.booleanValue();
        this.postPrivilegeLevel = num.intValue();
        this.isPostDenied = bool2.booleanValue();
        this.postDeniedReason = str;
        this.bonusSceneId = num2.intValue();
        this.pendantId = num3.intValue();
        this.skipDanmaku = bool3.booleanValue();
        this.danmakuCnt = l.longValue();
        this.activities = Internal.immutableCopyOf("activities", list);
        this.passThroughParams = str2;
        this.smartModeDecision = num4.intValue();
        this.placeholder = str3;
        this.postGuide = danmakuPostGuideStruct;
        this.firstDanmakuOffset = l2.longValue();
        this.lastDanmakuOffset = l3.longValue();
    }
}
