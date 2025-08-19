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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class TabGuideLabelInfo extends Message<TabGuideLabelInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("client_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String clientExtra;

    @SerializedName("component_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String componentId;

    @SerializedName("replace_label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String replaceLabelText;

    @SerializedName("target_tab_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String targetTabId;
    public static final Parcelable.Creator<TabGuideLabelInfo> CREATOR = new C445510HSg(TabGuideLabelInfo.class);
    public static final ProtoAdapter<TabGuideLabelInfo> ADAPTER = new ProtoAdapter_TabGuideLabelInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.replaceLabelText);
        parcel.writeString(this.clientExtra);
        parcel.writeString(this.componentId);
        parcel.writeString(this.targetTabId);
    }

    public static final class ProtoAdapter_TabGuideLabelInfo extends ProtoAdapter<TabGuideLabelInfo> {
        public ProtoAdapter_TabGuideLabelInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, TabGuideLabelInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TabGuideLabelInfo tabGuideLabelInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, tabGuideLabelInfo.replaceLabelText) + protoAdapter.encodedSizeWithTag(2, tabGuideLabelInfo.clientExtra) + protoAdapter.encodedSizeWithTag(3, tabGuideLabelInfo.componentId) + protoAdapter.encodedSizeWithTag(4, tabGuideLabelInfo.targetTabId) + tabGuideLabelInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TabGuideLabelInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.target_tab_id(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.component_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.client_extra(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.replace_label_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TabGuideLabelInfo tabGuideLabelInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, tabGuideLabelInfo.replaceLabelText);
            protoAdapter.encodeWithTag(protoWriter, 2, tabGuideLabelInfo.clientExtra);
            protoAdapter.encodeWithTag(protoWriter, 3, tabGuideLabelInfo.componentId);
            protoAdapter.encodeWithTag(protoWriter, 4, tabGuideLabelInfo.targetTabId);
            protoWriter.writeBytes(tabGuideLabelInfo.unknownFields());
        }
    }

    public TabGuideLabelInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TabGuideLabelInfo, Builder> {
        public String client_extra;
        public String component_id;
        public String replace_label_text;
        public String target_tab_id;

        @Override // com.squareup.wire.Message.Builder
        public TabGuideLabelInfo build() {
            return new TabGuideLabelInfo(this.replace_label_text, this.client_extra, this.component_id, this.target_tab_id, buildUnknownFields());
        }

        public Builder client_extra(String str) {
            this.client_extra = str;
            return this;
        }

        public Builder component_id(String str) {
            this.component_id = str;
            return this;
        }

        public Builder replace_label_text(String str) {
            this.replace_label_text = str;
            return this;
        }

        public Builder target_tab_id(String str) {
            this.target_tab_id = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.replace_label_text = this.replaceLabelText;
        builder.client_extra = this.clientExtra;
        builder.component_id = this.componentId;
        builder.target_tab_id = this.targetTabId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.replaceLabelText, this.clientExtra, this.componentId, this.targetTabId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.replaceLabelText != null) {
            sb.append(", replace_label_text=");
            sb.append(this.replaceLabelText);
        }
        if (this.clientExtra != null) {
            sb.append(", client_extra=");
            sb.append(this.clientExtra);
        }
        if (this.componentId != null) {
            sb.append(", component_id=");
            sb.append(this.componentId);
        }
        if (this.targetTabId != null) {
            sb.append(", target_tab_id=");
            sb.append(this.targetTabId);
        }
        sb.replace(0, 2, "TabGuideLabelInfo{");
        sb.append('}');
        return sb.toString();
    }

    public TabGuideLabelInfo(Parcel parcel) {
        super(parcel);
        this.replaceLabelText = parcel.readString();
        this.clientExtra = parcel.readString();
        this.componentId = parcel.readString();
        this.targetTabId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabGuideLabelInfo)) {
            return false;
        }
        TabGuideLabelInfo tabGuideLabelInfo = (TabGuideLabelInfo) obj;
        if (unknownFields().equals(tabGuideLabelInfo.unknownFields()) && Internal.equals(this.replaceLabelText, tabGuideLabelInfo.replaceLabelText) && Internal.equals(this.clientExtra, tabGuideLabelInfo.clientExtra) && Internal.equals(this.componentId, tabGuideLabelInfo.componentId) && Internal.equals(this.targetTabId, tabGuideLabelInfo.targetTabId)) {
            return true;
        }
        return false;
    }

    public TabGuideLabelInfo(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, ByteString.EMPTY);
    }

    public TabGuideLabelInfo(String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.replaceLabelText = str;
        this.clientExtra = str2;
        this.componentId = str3;
        this.targetTabId = str4;
    }
}
