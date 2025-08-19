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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class EntertainmentBlockCardInfo extends Message<EntertainmentBlockCardInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cover_label")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentItemLabel#ADAPTER", tag = 7)
    public EntertainmentItemLabel coverLabel;

    @SerializedName("cover_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel coverUrl;

    @SerializedName("flow_bottom_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public List<EntertainmentButtonInfo> flowBottomButtons;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> subTitle;

    @SerializedName("tip_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> tipText;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;

    @SerializedName("title_icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 5)
    public UrlModel titleIconUrl;
    public static final Parcelable.Creator<EntertainmentBlockCardInfo> CREATOR = new C445510HSg(EntertainmentBlockCardInfo.class);
    public static final ProtoAdapter<EntertainmentBlockCardInfo> ADAPTER = new ProtoAdapter_EntertainmentBlockCardInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeStringList(this.subTitle);
        parcel.writeStringList(this.tipText);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeParcelable(this.titleIconUrl, i);
        parcel.writeTypedList(this.flowBottomButtons);
        parcel.writeParcelable(this.coverLabel, i);
    }

    public static final class ProtoAdapter_EntertainmentBlockCardInfo extends ProtoAdapter<EntertainmentBlockCardInfo> {
        public ProtoAdapter_EntertainmentBlockCardInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentBlockCardInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentBlockCardInfo entertainmentBlockCardInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, entertainmentBlockCardInfo.title) + protoAdapter.asRepeated().encodedSizeWithTag(2, entertainmentBlockCardInfo.subTitle) + protoAdapter.asRepeated().encodedSizeWithTag(3, entertainmentBlockCardInfo.tipText);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, entertainmentBlockCardInfo.coverUrl) + protoAdapter2.encodedSizeWithTag(5, entertainmentBlockCardInfo.titleIconUrl) + EntertainmentButtonInfo.ADAPTER.asRepeated().encodedSizeWithTag(6, entertainmentBlockCardInfo.flowBottomButtons) + EntertainmentItemLabel.ADAPTER.encodedSizeWithTag(7, entertainmentBlockCardInfo.coverLabel) + entertainmentBlockCardInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentBlockCardInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.sub_title.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.tip_text.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.cover_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.title_icon_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.flow_bottom_buttons.add(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.cover_label(EntertainmentItemLabel.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, EntertainmentBlockCardInfo entertainmentBlockCardInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, entertainmentBlockCardInfo.title);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, entertainmentBlockCardInfo.subTitle);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, entertainmentBlockCardInfo.tipText);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 4, entertainmentBlockCardInfo.coverUrl);
            protoAdapter2.encodeWithTag(protoWriter, 5, entertainmentBlockCardInfo.titleIconUrl);
            EntertainmentButtonInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, entertainmentBlockCardInfo.flowBottomButtons);
            EntertainmentItemLabel.ADAPTER.encodeWithTag(protoWriter, 7, entertainmentBlockCardInfo.coverLabel);
            protoWriter.writeBytes(entertainmentBlockCardInfo.unknownFields());
        }
    }

    public EntertainmentBlockCardInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentBlockCardInfo, Builder> {
        public EntertainmentItemLabel cover_label;
        public UrlModel cover_url;
        public String title;
        public UrlModel title_icon_url;
        public List<String> sub_title = Internal.newMutableList();
        public List<String> tip_text = Internal.newMutableList();
        public List<EntertainmentButtonInfo> flow_bottom_buttons = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentBlockCardInfo build() {
            return new EntertainmentBlockCardInfo(this.title, this.sub_title, this.tip_text, this.cover_url, this.title_icon_url, this.flow_bottom_buttons, this.cover_label, buildUnknownFields());
        }

        public Builder cover_label(EntertainmentItemLabel entertainmentItemLabel) {
            this.cover_label = entertainmentItemLabel;
            return this;
        }

        public Builder cover_url(UrlModel urlModel) {
            this.cover_url = urlModel;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder title_icon_url(UrlModel urlModel) {
            this.title_icon_url = urlModel;
            return this;
        }

        public Builder flow_bottom_buttons(List<EntertainmentButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.flow_bottom_buttons = list;
            return this;
        }

        public Builder sub_title(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.sub_title = list;
            return this;
        }

        public Builder tip_text(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.tip_text = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.subTitle, this.tipText, this.coverUrl, this.titleIconUrl, this.flowBottomButtons, this.coverLabel);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.sub_title = Internal.copyOf("subTitle", this.subTitle);
        builder.tip_text = Internal.copyOf("tipText", this.tipText);
        builder.cover_url = this.coverUrl;
        builder.title_icon_url = this.titleIconUrl;
        builder.flow_bottom_buttons = Internal.copyOf("flowBottomButtons", this.flowBottomButtons);
        builder.cover_label = this.coverLabel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        List<String> list = this.subTitle;
        if (list != null && !list.isEmpty()) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        List<String> list2 = this.tipText;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", tip_text=");
            sb.append(this.tipText);
        }
        if (this.coverUrl != null) {
            sb.append(", cover_url=");
            sb.append(this.coverUrl);
        }
        if (this.titleIconUrl != null) {
            sb.append(", title_icon_url=");
            sb.append(this.titleIconUrl);
        }
        List<EntertainmentButtonInfo> list3 = this.flowBottomButtons;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", flow_bottom_buttons=");
            sb.append(this.flowBottomButtons);
        }
        if (this.coverLabel != null) {
            sb.append(", cover_label=");
            sb.append(this.coverLabel);
        }
        sb.replace(0, 2, "EntertainmentBlockCardInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentBlockCardInfo(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.subTitle = parcel.createStringArrayList();
        this.tipText = parcel.createStringArrayList();
        this.coverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.titleIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.flowBottomButtons = parcel.createTypedArrayList(EntertainmentButtonInfo.CREATOR);
        this.coverLabel = (EntertainmentItemLabel) parcel.readParcelable(EntertainmentItemLabel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentBlockCardInfo)) {
            return false;
        }
        EntertainmentBlockCardInfo entertainmentBlockCardInfo = (EntertainmentBlockCardInfo) obj;
        if (unknownFields().equals(entertainmentBlockCardInfo.unknownFields()) && Internal.equals(this.title, entertainmentBlockCardInfo.title) && Internal.equals(this.subTitle, entertainmentBlockCardInfo.subTitle) && Internal.equals(this.tipText, entertainmentBlockCardInfo.tipText) && Internal.equals(this.coverUrl, entertainmentBlockCardInfo.coverUrl) && Internal.equals(this.titleIconUrl, entertainmentBlockCardInfo.titleIconUrl) && Internal.equals(this.flowBottomButtons, entertainmentBlockCardInfo.flowBottomButtons) && Internal.equals(this.coverLabel, entertainmentBlockCardInfo.coverLabel)) {
            return true;
        }
        return false;
    }

    public EntertainmentBlockCardInfo(String str, List<String> list, List<String> list2, UrlModel urlModel, UrlModel urlModel2, List<EntertainmentButtonInfo> list3, EntertainmentItemLabel entertainmentItemLabel) {
        this(str, list, list2, urlModel, urlModel2, list3, entertainmentItemLabel, ByteString.EMPTY);
    }

    public EntertainmentBlockCardInfo(String str, List<String> list, List<String> list2, UrlModel urlModel, UrlModel urlModel2, List<EntertainmentButtonInfo> list3, EntertainmentItemLabel entertainmentItemLabel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subTitle = Internal.immutableCopyOf("subTitle", list);
        this.tipText = Internal.immutableCopyOf("tipText", list2);
        this.coverUrl = urlModel;
        this.titleIconUrl = urlModel2;
        this.flowBottomButtons = Internal.immutableCopyOf("flowBottomButtons", list3);
        this.coverLabel = entertainmentItemLabel;
    }
}
