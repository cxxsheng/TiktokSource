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
public final class ActivityBtn extends Message<ActivityBtn, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String iconUrl;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String text;

    @SerializedName("user_state")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int userState;
    public static final Parcelable.Creator<ActivityBtn> CREATOR = new C445510HSg(ActivityBtn.class);
    public static final ProtoAdapter<ActivityBtn> ADAPTER = new ProtoAdapter_ActivityBtn();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.userState);
        parcel.writeString(this.text);
        parcel.writeString(this.iconUrl);
    }

    public static final class ProtoAdapter_ActivityBtn extends ProtoAdapter<ActivityBtn> {
        public ProtoAdapter_ActivityBtn() {
            super(FieldEncoding.LENGTH_DELIMITED, ActivityBtn.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ActivityBtn activityBtn) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(activityBtn.userState));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, activityBtn.text) + protoAdapter.encodedSizeWithTag(3, activityBtn.iconUrl) + activityBtn.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ActivityBtn decode(ProtoReader protoReader) {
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
                                builder.icon_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.user_state(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ActivityBtn activityBtn) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(activityBtn.userState));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, activityBtn.text);
            protoAdapter.encodeWithTag(protoWriter, 3, activityBtn.iconUrl);
            protoWriter.writeBytes(activityBtn.unknownFields());
        }
    }

    public ActivityBtn() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ActivityBtn, Builder> {
        public String icon_url;
        public String text;
        public int user_state;

        @Override // com.squareup.wire.Message.Builder
        public ActivityBtn build() {
            return new ActivityBtn(Integer.valueOf(this.user_state), this.text, this.icon_url, buildUnknownFields());
        }

        public Builder icon_url(String str) {
            this.icon_url = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_state = this.userState;
        builder.text = this.text;
        builder.icon_url = this.iconUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.userState), this.text, this.iconUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_state=");
        sb.append(this.userState);
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        sb.replace(0, 2, "ActivityBtn{");
        sb.append('}');
        return sb.toString();
    }

    public ActivityBtn(Parcel parcel) {
        super(parcel);
        this.userState = parcel.readInt();
        this.text = parcel.readString();
        this.iconUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActivityBtn)) {
            return false;
        }
        ActivityBtn activityBtn = (ActivityBtn) obj;
        if (unknownFields().equals(activityBtn.unknownFields()) && Internal.equals(Integer.valueOf(this.userState), Integer.valueOf(activityBtn.userState)) && Internal.equals(this.text, activityBtn.text) && Internal.equals(this.iconUrl, activityBtn.iconUrl)) {
            return true;
        }
        return false;
    }

    public ActivityBtn(Integer num, String str, String str2) {
        this(num, str, str2, ByteString.EMPTY);
    }

    public ActivityBtn(Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userState = num.intValue();
        this.text = str;
        this.iconUrl = str2;
    }
}
