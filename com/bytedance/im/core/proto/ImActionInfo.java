package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ImActionInfo extends Message<ImActionInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 19)
    public final String action_content;

    @WireField(adapter = "com.bytedance.im.core.proto.ActionInfoType#ADAPTER", tag = 18)
    public final ActionInfoType action_info_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext_data;

    @WireField(adapter = "com.bytedance.im.core.proto.ImDynamicPatch#ADAPTER", tag = 16)
    public final ImDynamicPatch im_dynamic_patch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean is_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.ActionPlatform#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public final ActionPlatform platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String schema;

    @WireField(adapter = "com.bytedance.im.core.proto.LocationType#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final LocationType type;

    @WireField(adapter = "com.bytedance.im.core.proto.UiInfo#ADAPTER", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final UiInfo ui_info;
    public static final ProtoAdapter<ImActionInfo> ADAPTER = new ProtoAdapter_ImActionInfo();
    public static final LocationType DEFAULT_TYPE = LocationType.Message;
    public static final ActionPlatform DEFAULT_PLATFORM = ActionPlatform.H5;
    public static final Boolean DEFAULT_IS_V2 = Boolean.FALSE;
    public static final ActionInfoType DEFAULT_ACTION_INFO_TYPE = ActionInfoType.BulletRecommendCard;

    public static final class ProtoAdapter_ImActionInfo extends ProtoAdapter<ImActionInfo> {
        public final ProtoAdapter<Map<String, String>> ext_data;

        public ProtoAdapter_ImActionInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ImActionInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext_data = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ImActionInfo redact(ImActionInfo imActionInfo) {
            Builder builderNewBuilder = imActionInfo.newBuilder();
            ImDynamicPatch imDynamicPatch = builderNewBuilder.im_dynamic_patch;
            if (imDynamicPatch != null) {
                builderNewBuilder.im_dynamic_patch = ImDynamicPatch.ADAPTER.redact(imDynamicPatch);
            }
            UiInfo uiInfo = builderNewBuilder.ui_info;
            if (uiInfo != null) {
                builderNewBuilder.ui_info = UiInfo.ADAPTER.redact(uiInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImActionInfo imActionInfo) {
            int iEncodedSizeWithTag = LocationType.ADAPTER.encodedSizeWithTag(1, imActionInfo.type) + ActionPlatform.ADAPTER.encodedSizeWithTag(2, imActionInfo.platform);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, imActionInfo.schema) + this.ext_data.encodedSizeWithTag(4, imActionInfo.ext_data) + ProtoAdapter.BOOL.encodedSizeWithTag(15, imActionInfo.is_v2) + ImDynamicPatch.ADAPTER.encodedSizeWithTag(16, imActionInfo.im_dynamic_patch) + UiInfo.ADAPTER.encodedSizeWithTag(17, imActionInfo.ui_info) + ActionInfoType.ADAPTER.encodedSizeWithTag(18, imActionInfo.action_info_type) + protoAdapter.encodedSizeWithTag(19, imActionInfo.action_content) + imActionInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImActionInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    switch (iNextTag) {
                                        case 15:
                                            builder.is_v2(ProtoAdapter.BOOL.decode(protoReader));
                                            break;
                                        case 16:
                                            builder.im_dynamic_patch(ImDynamicPatch.ADAPTER.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            builder.ui_info(UiInfo.ADAPTER.decode(protoReader));
                                            break;
                                        case 18:
                                            try {
                                                builder.action_info_type(ActionInfoType.ADAPTER.decode(protoReader));
                                                break;
                                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.ima19", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                                break;
                                            }
                                        case 19:
                                            builder.action_content(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        default:
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            break;
                                    }
                                } else {
                                    builder.ext_data.putAll(this.ext_data.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.platform(ActionPlatform.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.ima19", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                            }
                        }
                    } else {
                        try {
                            builder.type(LocationType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.i.co.pro2.ima19", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImActionInfo imActionInfo) {
            LocationType.ADAPTER.encodeWithTag(protoWriter, 1, imActionInfo.type);
            ActionPlatform.ADAPTER.encodeWithTag(protoWriter, 2, imActionInfo.platform);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, imActionInfo.schema);
            this.ext_data.encodeWithTag(protoWriter, 4, imActionInfo.ext_data);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, imActionInfo.is_v2);
            ImDynamicPatch.ADAPTER.encodeWithTag(protoWriter, 16, imActionInfo.im_dynamic_patch);
            UiInfo.ADAPTER.encodeWithTag(protoWriter, 17, imActionInfo.ui_info);
            ActionInfoType.ADAPTER.encodeWithTag(protoWriter, 18, imActionInfo.action_info_type);
            protoAdapter.encodeWithTag(protoWriter, 19, imActionInfo.action_content);
            protoWriter.writeBytes(imActionInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ImActionInfo, Builder> {
        public String action_content;
        public ActionInfoType action_info_type;
        public Map<String, String> ext_data = Internal.newMutableMap();
        public ImDynamicPatch im_dynamic_patch;
        public Boolean is_v2;
        public ActionPlatform platform;
        public String schema;
        public LocationType type;
        public UiInfo ui_info;

        @Override // com.squareup.wire.Message.Builder
        public ImActionInfo build() {
            LocationType locationType = this.type;
            if (locationType != null && this.platform != null) {
                return new ImActionInfo(this.type, this.platform, this.schema, this.ext_data, this.is_v2, this.im_dynamic_patch, this.ui_info, this.action_info_type, this.action_content, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(locationType, "type", this.platform, "platform");
        }

        public Builder action_content(String str) {
            this.action_content = str;
            return this;
        }

        public Builder action_info_type(ActionInfoType actionInfoType) {
            this.action_info_type = actionInfoType;
            return this;
        }

        public Builder im_dynamic_patch(ImDynamicPatch imDynamicPatch) {
            this.im_dynamic_patch = imDynamicPatch;
            return this;
        }

        public Builder is_v2(Boolean bool) {
            this.is_v2 = bool;
            return this;
        }

        public Builder platform(ActionPlatform actionPlatform) {
            this.platform = actionPlatform;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder type(LocationType locationType) {
            this.type = locationType;
            return this;
        }

        public Builder ui_info(UiInfo uiInfo) {
            this.ui_info = uiInfo;
            return this;
        }

        public Builder ext_data(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext_data = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.platform = this.platform;
        builder.schema = this.schema;
        builder.ext_data = Internal.copyOf("ext_data", this.ext_data);
        builder.is_v2 = this.is_v2;
        builder.im_dynamic_patch = this.im_dynamic_patch;
        builder.ui_info = this.ui_info;
        builder.action_info_type = this.action_info_type;
        builder.action_content = this.action_content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = ((((unknownFields().hashCode() * 37) + this.type.hashCode()) * 37) + this.platform.hashCode()) * 37;
            String str = this.schema;
            int iHashCode7 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode8 = (((iHashCode6 + iHashCode) * 37) + this.ext_data.hashCode()) * 37;
            Boolean bool = this.is_v2;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode8 + iHashCode2) * 37;
            ImDynamicPatch imDynamicPatch = this.im_dynamic_patch;
            if (imDynamicPatch != null) {
                iHashCode3 = imDynamicPatch.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            UiInfo uiInfo = this.ui_info;
            if (uiInfo != null) {
                iHashCode4 = uiInfo.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            ActionInfoType actionInfoType = this.action_info_type;
            if (actionInfoType != null) {
                iHashCode5 = actionInfoType.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str2 = this.action_content;
            if (str2 != null) {
                iHashCode7 = str2.hashCode();
            }
            int i6 = i5 + iHashCode7;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", platform=");
        sb.append(this.platform);
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (!this.ext_data.isEmpty()) {
            sb.append(", ext_data=");
            sb.append(this.ext_data);
        }
        if (this.is_v2 != null) {
            sb.append(", is_v2=");
            sb.append(this.is_v2);
        }
        if (this.im_dynamic_patch != null) {
            sb.append(", im_dynamic_patch=");
            sb.append(this.im_dynamic_patch);
        }
        if (this.ui_info != null) {
            sb.append(", ui_info=");
            sb.append(this.ui_info);
        }
        if (this.action_info_type != null) {
            sb.append(", action_info_type=");
            sb.append(this.action_info_type);
        }
        if (this.action_content != null) {
            sb.append(", action_content=");
            sb.append(this.action_content);
        }
        sb.replace(0, 2, "ImActionInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImActionInfo)) {
            return false;
        }
        ImActionInfo imActionInfo = (ImActionInfo) obj;
        if (unknownFields().equals(imActionInfo.unknownFields()) && this.type.equals(imActionInfo.type) && this.platform.equals(imActionInfo.platform) && Internal.equals(this.schema, imActionInfo.schema) && this.ext_data.equals(imActionInfo.ext_data) && Internal.equals(this.is_v2, imActionInfo.is_v2) && Internal.equals(this.im_dynamic_patch, imActionInfo.im_dynamic_patch) && Internal.equals(this.ui_info, imActionInfo.ui_info) && Internal.equals(this.action_info_type, imActionInfo.action_info_type) && Internal.equals(this.action_content, imActionInfo.action_content)) {
            return true;
        }
        return false;
    }

    public ImActionInfo(LocationType locationType, ActionPlatform actionPlatform, String str, Map<String, String> map, Boolean bool, ImDynamicPatch imDynamicPatch, UiInfo uiInfo, ActionInfoType actionInfoType, String str2) {
        this(locationType, actionPlatform, str, map, bool, imDynamicPatch, uiInfo, actionInfoType, str2, ByteString.EMPTY);
    }

    public ImActionInfo(LocationType locationType, ActionPlatform actionPlatform, String str, Map<String, String> map, Boolean bool, ImDynamicPatch imDynamicPatch, UiInfo uiInfo, ActionInfoType actionInfoType, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = locationType;
        this.platform = actionPlatform;
        this.schema = str;
        this.ext_data = Internal.immutableCopyOf("ext_data", map);
        this.is_v2 = bool;
        this.im_dynamic_patch = imDynamicPatch;
        this.ui_info = uiInfo;
        this.action_info_type = actionInfoType;
        this.action_content = str2;
    }
}
