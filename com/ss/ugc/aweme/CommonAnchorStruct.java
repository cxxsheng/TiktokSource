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
public final class CommonAnchorStruct extends Message<CommonAnchorStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("anchor_scene_info_list")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorSceneInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<AnchorSceneInfo> anchorSceneInfoList;

    @SerializedName("basic_info")
    @WireField(adapter = "com.ss.ugc.aweme.CommonAnchorBasicInfoStruct#ADAPTER", tag = 1)
    public CommonAnchorBasicInfoStruct basicInfo;

    @SerializedName("only_use_common_anchor_struct")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean onlyUseCommonAnchorStruct;
    public static final Parcelable.Creator<CommonAnchorStruct> CREATOR = new C445510HSg(CommonAnchorStruct.class);
    public static final ProtoAdapter<CommonAnchorStruct> ADAPTER = new ProtoAdapter_CommonAnchorStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.basicInfo, i);
        parcel.writeTypedList(this.anchorSceneInfoList);
        parcel.writeByte(this.onlyUseCommonAnchorStruct ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_CommonAnchorStruct extends ProtoAdapter<CommonAnchorStruct> {
        public ProtoAdapter_CommonAnchorStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonAnchorStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommonAnchorStruct commonAnchorStruct) {
            return CommonAnchorBasicInfoStruct.ADAPTER.encodedSizeWithTag(1, commonAnchorStruct.basicInfo) + AnchorSceneInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, commonAnchorStruct.anchorSceneInfoList) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(commonAnchorStruct.onlyUseCommonAnchorStruct)) + commonAnchorStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommonAnchorStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.only_use_common_anchor_struct(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.anchor_scene_info_list.add(AnchorSceneInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.basic_info(CommonAnchorBasicInfoStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommonAnchorStruct commonAnchorStruct) {
            CommonAnchorBasicInfoStruct.ADAPTER.encodeWithTag(protoWriter, 1, commonAnchorStruct.basicInfo);
            AnchorSceneInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, commonAnchorStruct.anchorSceneInfoList);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(commonAnchorStruct.onlyUseCommonAnchorStruct));
            protoWriter.writeBytes(commonAnchorStruct.unknownFields());
        }
    }

    public CommonAnchorStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommonAnchorStruct, Builder> {
        public List<AnchorSceneInfo> anchor_scene_info_list = Internal.newMutableList();
        public CommonAnchorBasicInfoStruct basic_info;
        public boolean only_use_common_anchor_struct;

        @Override // com.squareup.wire.Message.Builder
        public CommonAnchorStruct build() {
            return new CommonAnchorStruct(this.basic_info, this.anchor_scene_info_list, Boolean.valueOf(this.only_use_common_anchor_struct), buildUnknownFields());
        }

        public Builder basic_info(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
            this.basic_info = commonAnchorBasicInfoStruct;
            return this;
        }

        public Builder anchor_scene_info_list(List<AnchorSceneInfo> list) {
            Internal.checkElementsNotNull(list);
            this.anchor_scene_info_list = list;
            return this;
        }

        public Builder only_use_common_anchor_struct(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.only_use_common_anchor_struct = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.basic_info = this.basicInfo;
        builder.anchor_scene_info_list = Internal.copyOf("anchorSceneInfoList", this.anchorSceneInfoList);
        builder.only_use_common_anchor_struct = this.onlyUseCommonAnchorStruct;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.basicInfo, this.anchorSceneInfoList, Boolean.valueOf(this.onlyUseCommonAnchorStruct));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.basicInfo != null) {
            sb.append(", basic_info=");
            sb.append(this.basicInfo);
        }
        List<AnchorSceneInfo> list = this.anchorSceneInfoList;
        if (list != null && !list.isEmpty()) {
            sb.append(", anchor_scene_info_list=");
            sb.append(this.anchorSceneInfoList);
        }
        sb.append(", only_use_common_anchor_struct=");
        sb.append(this.onlyUseCommonAnchorStruct);
        sb.replace(0, 2, "CommonAnchorStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommonAnchorStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.basicInfo = (CommonAnchorBasicInfoStruct) parcel.readParcelable(CommonAnchorBasicInfoStruct.class.getClassLoader());
        this.anchorSceneInfoList = parcel.createTypedArrayList(AnchorSceneInfo.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.onlyUseCommonAnchorStruct = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonAnchorStruct)) {
            return false;
        }
        CommonAnchorStruct commonAnchorStruct = (CommonAnchorStruct) obj;
        if (unknownFields().equals(commonAnchorStruct.unknownFields()) && Internal.equals(this.basicInfo, commonAnchorStruct.basicInfo) && Internal.equals(this.anchorSceneInfoList, commonAnchorStruct.anchorSceneInfoList) && Internal.equals(Boolean.valueOf(this.onlyUseCommonAnchorStruct), Boolean.valueOf(commonAnchorStruct.onlyUseCommonAnchorStruct))) {
            return true;
        }
        return false;
    }

    public CommonAnchorStruct(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, List<AnchorSceneInfo> list, Boolean bool) {
        this(commonAnchorBasicInfoStruct, list, bool, ByteString.EMPTY);
    }

    public CommonAnchorStruct(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, List<AnchorSceneInfo> list, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.basicInfo = commonAnchorBasicInfoStruct;
        this.anchorSceneInfoList = Internal.immutableCopyOf("anchorSceneInfoList", list);
        this.onlyUseCommonAnchorStruct = bool.booleanValue();
    }
}
