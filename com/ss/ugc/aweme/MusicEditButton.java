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
public final class MusicEditButton extends Message<MusicEditButton, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("exceed_expire_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String exceedExpireReason;

    @SerializedName("in_music_edit_expire")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean inMusicEditExpire;
    public static final Parcelable.Creator<MusicEditButton> CREATOR = new C445510HSg(MusicEditButton.class);
    public static final ProtoAdapter<MusicEditButton> ADAPTER = new ProtoAdapter_MusicEditButton();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.exceedExpireReason);
        parcel.writeByte(this.inMusicEditExpire ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_MusicEditButton extends ProtoAdapter<MusicEditButton> {
        public ProtoAdapter_MusicEditButton() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicEditButton.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicEditButton musicEditButton) {
            return ProtoAdapter.STRING.encodedSizeWithTag(2, musicEditButton.exceedExpireReason) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(musicEditButton.inMusicEditExpire)) + musicEditButton.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicEditButton decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 2) {
                        if (iNextTag != 3) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.in_music_edit_expire(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.exceed_expire_reason(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicEditButton musicEditButton) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, musicEditButton.exceedExpireReason);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(musicEditButton.inMusicEditExpire));
            protoWriter.writeBytes(musicEditButton.unknownFields());
        }
    }

    public MusicEditButton() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MusicEditButton, Builder> {
        public String exceed_expire_reason;
        public boolean in_music_edit_expire;

        @Override // com.squareup.wire.Message.Builder
        public MusicEditButton build() {
            return new MusicEditButton(this.exceed_expire_reason, Boolean.valueOf(this.in_music_edit_expire), buildUnknownFields());
        }

        public Builder exceed_expire_reason(String str) {
            this.exceed_expire_reason = str;
            return this;
        }

        public Builder in_music_edit_expire(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.in_music_edit_expire = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.exceed_expire_reason = this.exceedExpireReason;
        builder.in_music_edit_expire = this.inMusicEditExpire;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.exceedExpireReason, Boolean.valueOf(this.inMusicEditExpire));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.exceedExpireReason != null) {
            sb.append(", exceed_expire_reason=");
            sb.append(this.exceedExpireReason);
        }
        sb.append(", in_music_edit_expire=");
        sb.append(this.inMusicEditExpire);
        sb.replace(0, 2, "MusicEditButton{");
        sb.append('}');
        return sb.toString();
    }

    public MusicEditButton(Parcel parcel) {
        boolean z;
        super(parcel);
        this.exceedExpireReason = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.inMusicEditExpire = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicEditButton)) {
            return false;
        }
        MusicEditButton musicEditButton = (MusicEditButton) obj;
        if (unknownFields().equals(musicEditButton.unknownFields()) && Internal.equals(this.exceedExpireReason, musicEditButton.exceedExpireReason) && Internal.equals(Boolean.valueOf(this.inMusicEditExpire), Boolean.valueOf(musicEditButton.inMusicEditExpire))) {
            return true;
        }
        return false;
    }

    public MusicEditButton(String str, Boolean bool) {
        this(str, bool, ByteString.EMPTY);
    }

    public MusicEditButton(String str, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.exceedExpireReason = str;
        this.inMusicEditExpire = bool.booleanValue();
    }
}
