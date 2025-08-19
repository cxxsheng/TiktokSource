package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes40.dex */
public final class CommonAnchorBasicInfoStruct extends Message<CommonAnchorBasicInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorAction#ADAPTER", tag = 11)
    public AnchorAction action;

    @SerializedName("animation")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorAnimation#ADAPTER", tag = 10)
    public AnchorAnimation animation;

    @SerializedName("container")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorContainer#ADAPTER", tag = 12)
    public AnchorContainer container;

    @SerializedName("desc")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 6)
    public AnchorTextInfo desc;

    @SerializedName("display_strategy")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorDisplayStrategy#ADAPTER", tag = 16)
    public AnchorDisplayStrategy displayStrategy;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String extra;

    @SerializedName("func_desc")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 9)
    public AnchorTextInfo funcDesc;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorIconInfo#ADAPTER", tag = 4)
    public AnchorIconInfo icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String id;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public String scene;

    @SerializedName("sub_desc")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 7)
    public AnchorTextInfo subDesc;

    @SerializedName("sub_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_LTRIGGER)
    public int subType;

    @SerializedName("suffix")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 8)
    public AnchorTextInfo suffix;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 5)
    public AnchorTextInfo title;

    @SerializedName("tracer_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String tracerInfo;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public int type;
    public static final Parcelable.Creator<CommonAnchorBasicInfoStruct> CREATOR = new C445510HSg(CommonAnchorBasicInfoStruct.class);
    public static final ProtoAdapter<CommonAnchorBasicInfoStruct> ADAPTER = new ProtoAdapter_CommonAnchorBasicInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeString(this.id);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.title, i);
        parcel.writeParcelable(this.desc, i);
        parcel.writeParcelable(this.subDesc, i);
        parcel.writeParcelable(this.suffix, i);
        parcel.writeParcelable(this.funcDesc, i);
        parcel.writeParcelable(this.animation, i);
        parcel.writeParcelable(this.action, i);
        parcel.writeParcelable(this.container, i);
        parcel.writeString(this.extra);
        parcel.writeString(this.tracerInfo);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.displayStrategy, i);
        parcel.writeInt(this.subType);
        parcel.writeString(this.scene);
    }

    public static final class ProtoAdapter_CommonAnchorBasicInfoStruct extends ProtoAdapter<CommonAnchorBasicInfoStruct> {
        public ProtoAdapter_CommonAnchorBasicInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonAnchorBasicInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, commonAnchorBasicInfoStruct.name) + protoAdapter.encodedSizeWithTag(3, commonAnchorBasicInfoStruct.id) + AnchorIconInfo.ADAPTER.encodedSizeWithTag(4, commonAnchorBasicInfoStruct.icon);
            ProtoAdapter<AnchorTextInfo> protoAdapter2 = AnchorTextInfo.ADAPTER;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, commonAnchorBasicInfoStruct.title) + protoAdapter2.encodedSizeWithTag(6, commonAnchorBasicInfoStruct.desc) + protoAdapter2.encodedSizeWithTag(7, commonAnchorBasicInfoStruct.subDesc) + protoAdapter2.encodedSizeWithTag(8, commonAnchorBasicInfoStruct.suffix) + protoAdapter2.encodedSizeWithTag(9, commonAnchorBasicInfoStruct.funcDesc) + AnchorAnimation.ADAPTER.encodedSizeWithTag(10, commonAnchorBasicInfoStruct.animation) + AnchorAction.ADAPTER.encodedSizeWithTag(11, commonAnchorBasicInfoStruct.action) + AnchorContainer.ADAPTER.encodedSizeWithTag(12, commonAnchorBasicInfoStruct.container) + protoAdapter.encodedSizeWithTag(13, commonAnchorBasicInfoStruct.extra) + protoAdapter.encodedSizeWithTag(14, commonAnchorBasicInfoStruct.tracerInfo);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(15, Integer.valueOf(commonAnchorBasicInfoStruct.type)) + AnchorDisplayStrategy.ADAPTER.encodedSizeWithTag(16, commonAnchorBasicInfoStruct.displayStrategy) + protoAdapter3.encodedSizeWithTag(17, Integer.valueOf(commonAnchorBasicInfoStruct.subType)) + protoAdapter.encodedSizeWithTag(18, commonAnchorBasicInfoStruct.scene) + commonAnchorBasicInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommonAnchorBasicInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 3:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.icon(AnchorIconInfo.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.title(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.desc(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.sub_desc(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.suffix(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.func_desc(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.animation(AnchorAnimation.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.action(AnchorAction.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.container(AnchorContainer.ADAPTER.decode(protoReader));
                            break;
                        case 13:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.tracer_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 16:
                            builder.display_strategy(AnchorDisplayStrategy.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.sub_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 18:
                            builder.scene(ProtoAdapter.STRING.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, commonAnchorBasicInfoStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 3, commonAnchorBasicInfoStruct.id);
            AnchorIconInfo.ADAPTER.encodeWithTag(protoWriter, 4, commonAnchorBasicInfoStruct.icon);
            ProtoAdapter<AnchorTextInfo> protoAdapter2 = AnchorTextInfo.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 5, commonAnchorBasicInfoStruct.title);
            protoAdapter2.encodeWithTag(protoWriter, 6, commonAnchorBasicInfoStruct.desc);
            protoAdapter2.encodeWithTag(protoWriter, 7, commonAnchorBasicInfoStruct.subDesc);
            protoAdapter2.encodeWithTag(protoWriter, 8, commonAnchorBasicInfoStruct.suffix);
            protoAdapter2.encodeWithTag(protoWriter, 9, commonAnchorBasicInfoStruct.funcDesc);
            AnchorAnimation.ADAPTER.encodeWithTag(protoWriter, 10, commonAnchorBasicInfoStruct.animation);
            AnchorAction.ADAPTER.encodeWithTag(protoWriter, 11, commonAnchorBasicInfoStruct.action);
            AnchorContainer.ADAPTER.encodeWithTag(protoWriter, 12, commonAnchorBasicInfoStruct.container);
            protoAdapter.encodeWithTag(protoWriter, 13, commonAnchorBasicInfoStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 14, commonAnchorBasicInfoStruct.tracerInfo);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 15, Integer.valueOf(commonAnchorBasicInfoStruct.type));
            AnchorDisplayStrategy.ADAPTER.encodeWithTag(protoWriter, 16, commonAnchorBasicInfoStruct.displayStrategy);
            protoAdapter3.encodeWithTag(protoWriter, 17, Integer.valueOf(commonAnchorBasicInfoStruct.subType));
            protoAdapter.encodeWithTag(protoWriter, 18, commonAnchorBasicInfoStruct.scene);
            protoWriter.writeBytes(commonAnchorBasicInfoStruct.unknownFields());
        }
    }

    public CommonAnchorBasicInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommonAnchorBasicInfoStruct, Builder> {
        public AnchorAction action;
        public AnchorAnimation animation;
        public AnchorContainer container;
        public AnchorTextInfo desc;
        public AnchorDisplayStrategy display_strategy;
        public String extra;
        public AnchorTextInfo func_desc;
        public AnchorIconInfo icon;
        public String id;
        public String name;
        public String scene;
        public AnchorTextInfo sub_desc;
        public int sub_type;
        public AnchorTextInfo suffix;
        public AnchorTextInfo title;
        public String tracer_info;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public CommonAnchorBasicInfoStruct build() {
            return new CommonAnchorBasicInfoStruct(this, buildUnknownFields());
        }

        public Builder action(AnchorAction anchorAction) {
            this.action = anchorAction;
            return this;
        }

        public Builder animation(AnchorAnimation anchorAnimation) {
            this.animation = anchorAnimation;
            return this;
        }

        public Builder container(AnchorContainer anchorContainer) {
            this.container = anchorContainer;
            return this;
        }

        public Builder desc(AnchorTextInfo anchorTextInfo) {
            this.desc = anchorTextInfo;
            return this;
        }

        public Builder display_strategy(AnchorDisplayStrategy anchorDisplayStrategy) {
            this.display_strategy = anchorDisplayStrategy;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder func_desc(AnchorTextInfo anchorTextInfo) {
            this.func_desc = anchorTextInfo;
            return this;
        }

        public Builder icon(AnchorIconInfo anchorIconInfo) {
            this.icon = anchorIconInfo;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder scene(String str) {
            this.scene = str;
            return this;
        }

        public Builder sub_desc(AnchorTextInfo anchorTextInfo) {
            this.sub_desc = anchorTextInfo;
            return this;
        }

        public Builder suffix(AnchorTextInfo anchorTextInfo) {
            this.suffix = anchorTextInfo;
            return this;
        }

        public Builder title(AnchorTextInfo anchorTextInfo) {
            this.title = anchorTextInfo;
            return this;
        }

        public Builder tracer_info(String str) {
            this.tracer_info = str;
            return this;
        }

        public Builder sub_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.sub_type = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.id, this.icon, this.title, this.desc, this.subDesc, this.suffix, this.funcDesc, this.animation, this.action, this.container, this.extra, this.tracerInfo, Integer.valueOf(this.type), this.displayStrategy, Integer.valueOf(this.subType), this.scene);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.id = this.id;
        builder.icon = this.icon;
        builder.title = this.title;
        builder.desc = this.desc;
        builder.sub_desc = this.subDesc;
        builder.suffix = this.suffix;
        builder.func_desc = this.funcDesc;
        builder.animation = this.animation;
        builder.action = this.action;
        builder.container = this.container;
        builder.extra = this.extra;
        builder.tracer_info = this.tracerInfo;
        builder.type = this.type;
        builder.display_strategy = this.displayStrategy;
        builder.sub_type = this.subType;
        builder.scene = this.scene;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.subDesc != null) {
            sb.append(", sub_desc=");
            sb.append(this.subDesc);
        }
        if (this.suffix != null) {
            sb.append(", suffix=");
            sb.append(this.suffix);
        }
        if (this.funcDesc != null) {
            sb.append(", func_desc=");
            sb.append(this.funcDesc);
        }
        if (this.animation != null) {
            sb.append(", animation=");
            sb.append(this.animation);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (this.container != null) {
            sb.append(", container=");
            sb.append(this.container);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.tracerInfo != null) {
            sb.append(", tracer_info=");
            sb.append(this.tracerInfo);
        }
        sb.append(", type=");
        sb.append(this.type);
        if (this.displayStrategy != null) {
            sb.append(", display_strategy=");
            sb.append(this.displayStrategy);
        }
        sb.append(", sub_type=");
        sb.append(this.subType);
        if (this.scene != null) {
            sb.append(", scene=");
            sb.append(this.scene);
        }
        sb.replace(0, 2, "CommonAnchorBasicInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommonAnchorBasicInfoStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.id = parcel.readString();
        this.icon = (AnchorIconInfo) parcel.readParcelable(AnchorIconInfo.class.getClassLoader());
        this.title = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.desc = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.subDesc = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.suffix = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.funcDesc = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.animation = (AnchorAnimation) parcel.readParcelable(AnchorAnimation.class.getClassLoader());
        this.action = (AnchorAction) parcel.readParcelable(AnchorAction.class.getClassLoader());
        this.container = (AnchorContainer) parcel.readParcelable(AnchorContainer.class.getClassLoader());
        this.extra = parcel.readString();
        this.tracerInfo = parcel.readString();
        this.type = parcel.readInt();
        this.displayStrategy = (AnchorDisplayStrategy) parcel.readParcelable(AnchorDisplayStrategy.class.getClassLoader());
        this.subType = parcel.readInt();
        this.scene = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonAnchorBasicInfoStruct)) {
            return false;
        }
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) obj;
        if (unknownFields().equals(commonAnchorBasicInfoStruct.unknownFields()) && Internal.equals(this.name, commonAnchorBasicInfoStruct.name) && Internal.equals(this.id, commonAnchorBasicInfoStruct.id) && Internal.equals(this.icon, commonAnchorBasicInfoStruct.icon) && Internal.equals(this.title, commonAnchorBasicInfoStruct.title) && Internal.equals(this.desc, commonAnchorBasicInfoStruct.desc) && Internal.equals(this.subDesc, commonAnchorBasicInfoStruct.subDesc) && Internal.equals(this.suffix, commonAnchorBasicInfoStruct.suffix) && Internal.equals(this.funcDesc, commonAnchorBasicInfoStruct.funcDesc) && Internal.equals(this.animation, commonAnchorBasicInfoStruct.animation) && Internal.equals(this.action, commonAnchorBasicInfoStruct.action) && Internal.equals(this.container, commonAnchorBasicInfoStruct.container) && Internal.equals(this.extra, commonAnchorBasicInfoStruct.extra) && Internal.equals(this.tracerInfo, commonAnchorBasicInfoStruct.tracerInfo) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(commonAnchorBasicInfoStruct.type)) && Internal.equals(this.displayStrategy, commonAnchorBasicInfoStruct.displayStrategy) && Internal.equals(Integer.valueOf(this.subType), Integer.valueOf(commonAnchorBasicInfoStruct.subType)) && Internal.equals(this.scene, commonAnchorBasicInfoStruct.scene)) {
            return true;
        }
        return false;
    }

    public CommonAnchorBasicInfoStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = builder.name;
        this.id = builder.id;
        this.icon = builder.icon;
        this.title = builder.title;
        this.desc = builder.desc;
        this.subDesc = builder.sub_desc;
        this.suffix = builder.suffix;
        this.funcDesc = builder.func_desc;
        this.animation = builder.animation;
        this.action = builder.action;
        this.container = builder.container;
        this.extra = builder.extra;
        this.tracerInfo = builder.tracer_info;
        this.type = builder.type;
        this.displayStrategy = builder.display_strategy;
        this.subType = builder.sub_type;
        this.scene = builder.scene;
    }
}
