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
public final class HotsoonDoubleFlowCardInfoPanel extends Message<HotsoonDoubleFlowCardInfoPanel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("show_live_head")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean showLiveHead;

    @SerializedName("show_nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showNickname;

    @SerializedName("text_line")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int textLine;

    @SerializedName("text_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String textTitle;
    public static final Parcelable.Creator<HotsoonDoubleFlowCardInfoPanel> CREATOR = new C445510HSg(HotsoonDoubleFlowCardInfoPanel.class);
    public static final ProtoAdapter<HotsoonDoubleFlowCardInfoPanel> ADAPTER = new ProtoAdapter_HotsoonDoubleFlowCardInfoPanel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showNickname ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.textLine);
        parcel.writeString(this.textTitle);
        parcel.writeByte(this.showLiveHead ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_HotsoonDoubleFlowCardInfoPanel extends ProtoAdapter<HotsoonDoubleFlowCardInfoPanel> {
        public ProtoAdapter_HotsoonDoubleFlowCardInfoPanel() {
            super(FieldEncoding.LENGTH_DELIMITED, HotsoonDoubleFlowCardInfoPanel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotsoonDoubleFlowCardInfoPanel hotsoonDoubleFlowCardInfoPanel) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(hotsoonDoubleFlowCardInfoPanel.showNickname)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(hotsoonDoubleFlowCardInfoPanel.textLine)) + ProtoAdapter.STRING.encodedSizeWithTag(3, hotsoonDoubleFlowCardInfoPanel.textTitle) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(hotsoonDoubleFlowCardInfoPanel.showLiveHead)) + hotsoonDoubleFlowCardInfoPanel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotsoonDoubleFlowCardInfoPanel decode(ProtoReader protoReader) {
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
                                    builder.show_live_head(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.text_title(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.text_line(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.show_nickname(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotsoonDoubleFlowCardInfoPanel hotsoonDoubleFlowCardInfoPanel) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(hotsoonDoubleFlowCardInfoPanel.showNickname));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(hotsoonDoubleFlowCardInfoPanel.textLine));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, hotsoonDoubleFlowCardInfoPanel.textTitle);
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(hotsoonDoubleFlowCardInfoPanel.showLiveHead));
            protoWriter.writeBytes(hotsoonDoubleFlowCardInfoPanel.unknownFields());
        }
    }

    public HotsoonDoubleFlowCardInfoPanel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotsoonDoubleFlowCardInfoPanel, Builder> {
        public boolean show_live_head;
        public boolean show_nickname;
        public int text_line;
        public String text_title;

        @Override // com.squareup.wire.Message.Builder
        public HotsoonDoubleFlowCardInfoPanel build() {
            return new HotsoonDoubleFlowCardInfoPanel(Boolean.valueOf(this.show_nickname), Integer.valueOf(this.text_line), this.text_title, Boolean.valueOf(this.show_live_head), buildUnknownFields());
        }

        public Builder text_title(String str) {
            this.text_title = str;
            return this;
        }

        public Builder show_live_head(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_live_head = bool.booleanValue();
            return this;
        }

        public Builder show_nickname(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_nickname = bool.booleanValue();
            return this;
        }

        public Builder text_line(Integer num) {
            if (num == null) {
                return this;
            }
            this.text_line = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_nickname = this.showNickname;
        builder.text_line = this.textLine;
        builder.text_title = this.textTitle;
        builder.show_live_head = this.showLiveHead;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showNickname), Integer.valueOf(this.textLine), this.textTitle, Boolean.valueOf(this.showLiveHead));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_nickname=");
        sb.append(this.showNickname);
        sb.append(", text_line=");
        sb.append(this.textLine);
        if (this.textTitle != null) {
            sb.append(", text_title=");
            sb.append(this.textTitle);
        }
        sb.append(", show_live_head=");
        sb.append(this.showLiveHead);
        sb.replace(0, 2, "HotsoonDoubleFlowCardInfoPanel{");
        sb.append('}');
        return sb.toString();
    }

    public HotsoonDoubleFlowCardInfoPanel(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showNickname = z;
        this.textLine = parcel.readInt();
        this.textTitle = parcel.readString();
        this.showLiveHead = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotsoonDoubleFlowCardInfoPanel)) {
            return false;
        }
        HotsoonDoubleFlowCardInfoPanel hotsoonDoubleFlowCardInfoPanel = (HotsoonDoubleFlowCardInfoPanel) obj;
        if (unknownFields().equals(hotsoonDoubleFlowCardInfoPanel.unknownFields()) && Internal.equals(Boolean.valueOf(this.showNickname), Boolean.valueOf(hotsoonDoubleFlowCardInfoPanel.showNickname)) && Internal.equals(Integer.valueOf(this.textLine), Integer.valueOf(hotsoonDoubleFlowCardInfoPanel.textLine)) && Internal.equals(this.textTitle, hotsoonDoubleFlowCardInfoPanel.textTitle) && Internal.equals(Boolean.valueOf(this.showLiveHead), Boolean.valueOf(hotsoonDoubleFlowCardInfoPanel.showLiveHead))) {
            return true;
        }
        return false;
    }

    public HotsoonDoubleFlowCardInfoPanel(Boolean bool, Integer num, String str, Boolean bool2) {
        this(bool, num, str, bool2, ByteString.EMPTY);
    }

    public HotsoonDoubleFlowCardInfoPanel(Boolean bool, Integer num, String str, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showNickname = bool.booleanValue();
        this.textLine = num.intValue();
        this.textTitle = str;
        this.showLiveHead = bool2.booleanValue();
    }
}
