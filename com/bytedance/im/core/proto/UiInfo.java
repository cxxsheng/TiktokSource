package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class UiInfo extends Message<UiInfo, Builder> {
    public static final ProtoAdapter<UiInfo> ADAPTER = new ProtoAdapter_UiInfo();
    public static final LocationType DEFAULT_LOCATION_TYPE = LocationType.Message;
    public static final StyleType DEFAULT_STYLE_TYPE = StyleType.Normal;
    public static final Float DEFAULT_ZOOM_LEVEL;
    public static final Float DEFAULT_ZOOM_RATIO;
    public static final Float DEFAULT_ZOOM_SCREEN_HEIGHT;
    public static final Float DEFAULT_ZOOM_SCREEN_WIDTH;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.LocationType#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final LocationType location_type;

    @WireField(adapter = "com.bytedance.im.core.proto.StyleType#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public final StyleType style_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float zoom_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float zoom_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float zoom_screen_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float zoom_screen_width;

    public static final class ProtoAdapter_UiInfo extends ProtoAdapter<UiInfo> {
        public ProtoAdapter_UiInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, UiInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UiInfo redact(UiInfo uiInfo) {
            Builder builderNewBuilder = uiInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UiInfo uiInfo) {
            int iEncodedSizeWithTag = LocationType.ADAPTER.encodedSizeWithTag(1, uiInfo.location_type) + StyleType.ADAPTER.encodedSizeWithTag(2, uiInfo.style_type);
            ProtoAdapter<Float> protoAdapter = ProtoAdapter.FLOAT;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, uiInfo.zoom_screen_width) + protoAdapter.encodedSizeWithTag(4, uiInfo.zoom_screen_height) + protoAdapter.encodedSizeWithTag(5, uiInfo.zoom_ratio) + protoAdapter.encodedSizeWithTag(6, uiInfo.zoom_level) + uiInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UiInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            try {
                                builder.location_type(LocationType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.uii", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 2:
                            try {
                                builder.style_type(StyleType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.uii", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                break;
                            }
                        case 3:
                            builder.zoom_screen_width(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 4:
                            builder.zoom_screen_height(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 5:
                            builder.zoom_ratio(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 6:
                            builder.zoom_level(ProtoAdapter.FLOAT.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UiInfo uiInfo) {
            LocationType.ADAPTER.encodeWithTag(protoWriter, 1, uiInfo.location_type);
            StyleType.ADAPTER.encodeWithTag(protoWriter, 2, uiInfo.style_type);
            ProtoAdapter<Float> protoAdapter = ProtoAdapter.FLOAT;
            protoAdapter.encodeWithTag(protoWriter, 3, uiInfo.zoom_screen_width);
            protoAdapter.encodeWithTag(protoWriter, 4, uiInfo.zoom_screen_height);
            protoAdapter.encodeWithTag(protoWriter, 5, uiInfo.zoom_ratio);
            protoAdapter.encodeWithTag(protoWriter, 6, uiInfo.zoom_level);
            protoWriter.writeBytes(uiInfo.unknownFields());
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        DEFAULT_ZOOM_SCREEN_WIDTH = fValueOf;
        DEFAULT_ZOOM_SCREEN_HEIGHT = fValueOf;
        DEFAULT_ZOOM_RATIO = fValueOf;
        DEFAULT_ZOOM_LEVEL = fValueOf;
    }

    public static final class Builder extends Message.Builder<UiInfo, Builder> {
        public LocationType location_type;
        public StyleType style_type;
        public Float zoom_level;
        public Float zoom_ratio;
        public Float zoom_screen_height;
        public Float zoom_screen_width;

        @Override // com.squareup.wire.Message.Builder
        public UiInfo build() {
            LocationType locationType = this.location_type;
            if (locationType != null && this.style_type != null) {
                return new UiInfo(this.location_type, this.style_type, this.zoom_screen_width, this.zoom_screen_height, this.zoom_ratio, this.zoom_level, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(locationType, "location_type", this.style_type, "style_type");
        }

        public Builder location_type(LocationType locationType) {
            this.location_type = locationType;
            return this;
        }

        public Builder style_type(StyleType styleType) {
            this.style_type = styleType;
            return this;
        }

        public Builder zoom_level(Float f) {
            this.zoom_level = f;
            return this;
        }

        public Builder zoom_ratio(Float f) {
            this.zoom_ratio = f;
            return this;
        }

        public Builder zoom_screen_height(Float f) {
            this.zoom_screen_height = f;
            return this;
        }

        public Builder zoom_screen_width(Float f) {
            this.zoom_screen_width = f;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.location_type = this.location_type;
        builder.style_type = this.style_type;
        builder.zoom_screen_width = this.zoom_screen_width;
        builder.zoom_screen_height = this.zoom_screen_height;
        builder.zoom_ratio = this.zoom_ratio;
        builder.zoom_level = this.zoom_level;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = ((((unknownFields().hashCode() * 37) + this.location_type.hashCode()) * 37) + this.style_type.hashCode()) * 37;
            Float f = this.zoom_screen_width;
            int iHashCode5 = 0;
            if (f != null) {
                iHashCode = f.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Float f2 = this.zoom_screen_height;
            if (f2 != null) {
                iHashCode2 = f2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Float f3 = this.zoom_ratio;
            if (f3 != null) {
                iHashCode3 = f3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Float f4 = this.zoom_level;
            if (f4 != null) {
                iHashCode5 = f4.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", location_type=");
        sb.append(this.location_type);
        sb.append(", style_type=");
        sb.append(this.style_type);
        if (this.zoom_screen_width != null) {
            sb.append(", zoom_screen_width=");
            sb.append(this.zoom_screen_width);
        }
        if (this.zoom_screen_height != null) {
            sb.append(", zoom_screen_height=");
            sb.append(this.zoom_screen_height);
        }
        if (this.zoom_ratio != null) {
            sb.append(", zoom_ratio=");
            sb.append(this.zoom_ratio);
        }
        if (this.zoom_level != null) {
            sb.append(", zoom_level=");
            sb.append(this.zoom_level);
        }
        sb.replace(0, 2, "UiInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UiInfo)) {
            return false;
        }
        UiInfo uiInfo = (UiInfo) obj;
        if (unknownFields().equals(uiInfo.unknownFields()) && this.location_type.equals(uiInfo.location_type) && this.style_type.equals(uiInfo.style_type) && Internal.equals(this.zoom_screen_width, uiInfo.zoom_screen_width) && Internal.equals(this.zoom_screen_height, uiInfo.zoom_screen_height) && Internal.equals(this.zoom_ratio, uiInfo.zoom_ratio) && Internal.equals(this.zoom_level, uiInfo.zoom_level)) {
            return true;
        }
        return false;
    }

    public UiInfo(LocationType locationType, StyleType styleType, Float f, Float f2, Float f3, Float f4) {
        this(locationType, styleType, f, f2, f3, f4, ByteString.EMPTY);
    }

    public UiInfo(LocationType locationType, StyleType styleType, Float f, Float f2, Float f3, Float f4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.location_type = locationType;
        this.style_type = styleType;
        this.zoom_screen_width = f;
        this.zoom_screen_height = f2;
        this.zoom_ratio = f3;
        this.zoom_level = f4;
    }
}
