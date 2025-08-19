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
public final class ShowFollowButton extends Message<ShowFollowButton, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("show_button")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showButton;

    @SerializedName("show_tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int showTag;
    public static final Parcelable.Creator<ShowFollowButton> CREATOR = new C445510HSg(ShowFollowButton.class);
    public static final ProtoAdapter<ShowFollowButton> ADAPTER = new ProtoAdapter_ShowFollowButton();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showButton ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showTag);
    }

    public static final class ProtoAdapter_ShowFollowButton extends ProtoAdapter<ShowFollowButton> {
        public ProtoAdapter_ShowFollowButton() {
            super(FieldEncoding.LENGTH_DELIMITED, ShowFollowButton.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ShowFollowButton showFollowButton) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(showFollowButton.showButton)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(showFollowButton.showTag)) + showFollowButton.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ShowFollowButton decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.show_tag(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.show_button(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ShowFollowButton showFollowButton) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(showFollowButton.showButton));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(showFollowButton.showTag));
            protoWriter.writeBytes(showFollowButton.unknownFields());
        }
    }

    public ShowFollowButton() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ShowFollowButton, Builder> {
        public boolean show_button;
        public int show_tag;

        @Override // com.squareup.wire.Message.Builder
        public ShowFollowButton build() {
            return new ShowFollowButton(Boolean.valueOf(this.show_button), Integer.valueOf(this.show_tag), buildUnknownFields());
        }

        public Builder show_button(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_button = bool.booleanValue();
            return this;
        }

        public Builder show_tag(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_tag = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_button = this.showButton;
        builder.show_tag = this.showTag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showButton), Integer.valueOf(this.showTag));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_button=");
        sb.append(this.showButton);
        sb.append(", show_tag=");
        sb.append(this.showTag);
        sb.replace(0, 2, "ShowFollowButton{");
        sb.append('}');
        return sb.toString();
    }

    public ShowFollowButton(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showButton = z;
        this.showTag = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShowFollowButton)) {
            return false;
        }
        ShowFollowButton showFollowButton = (ShowFollowButton) obj;
        if (unknownFields().equals(showFollowButton.unknownFields()) && Internal.equals(Boolean.valueOf(this.showButton), Boolean.valueOf(showFollowButton.showButton)) && Internal.equals(Integer.valueOf(this.showTag), Integer.valueOf(showFollowButton.showTag))) {
            return true;
        }
        return false;
    }

    public ShowFollowButton(Boolean bool, Integer num) {
        this(bool, num, ByteString.EMPTY);
    }

    public ShowFollowButton(Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showButton = bool.booleanValue();
        this.showTag = num.intValue();
    }
}
