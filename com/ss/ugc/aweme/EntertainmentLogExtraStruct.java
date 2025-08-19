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
public final class EntertainmentLogExtraStruct extends Message<EntertainmentLogExtraStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("free_watch_from_channels")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String freeWatchFromChannels;

    @SerializedName("log_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String logExtra;
    public static final Parcelable.Creator<EntertainmentLogExtraStruct> CREATOR = new C445510HSg(EntertainmentLogExtraStruct.class);
    public static final ProtoAdapter<EntertainmentLogExtraStruct> ADAPTER = new ProtoAdapter_EntertainmentLogExtraStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.freeWatchFromChannels);
    }

    public static final class ProtoAdapter_EntertainmentLogExtraStruct extends ProtoAdapter<EntertainmentLogExtraStruct> {
        public ProtoAdapter_EntertainmentLogExtraStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentLogExtraStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentLogExtraStruct entertainmentLogExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, entertainmentLogExtraStruct.logExtra) + protoAdapter.encodedSizeWithTag(2, entertainmentLogExtraStruct.freeWatchFromChannels) + entertainmentLogExtraStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentLogExtraStruct decode(ProtoReader protoReader) {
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
                            builder.free_watch_from_channels(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.log_extra(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentLogExtraStruct entertainmentLogExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, entertainmentLogExtraStruct.logExtra);
            protoAdapter.encodeWithTag(protoWriter, 2, entertainmentLogExtraStruct.freeWatchFromChannels);
            protoWriter.writeBytes(entertainmentLogExtraStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EntertainmentLogExtraStruct, Builder> {
        public String free_watch_from_channels;
        public String log_extra;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentLogExtraStruct build() {
            return new EntertainmentLogExtraStruct(this.log_extra, this.free_watch_from_channels, buildUnknownFields());
        }

        public Builder free_watch_from_channels(String str) {
            this.free_watch_from_channels = str;
            return this;
        }

        public Builder log_extra(String str) {
            this.log_extra = str;
            return this;
        }
    }

    public EntertainmentLogExtraStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.log_extra = this.logExtra;
        builder.free_watch_from_channels = this.freeWatchFromChannels;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.logExtra, this.freeWatchFromChannels);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.logExtra != null) {
            sb.append(", log_extra=");
            sb.append(this.logExtra);
        }
        if (this.freeWatchFromChannels != null) {
            sb.append(", free_watch_from_channels=");
            sb.append(this.freeWatchFromChannels);
        }
        sb.replace(0, 2, "EntertainmentLogExtraStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentLogExtraStruct(Parcel parcel) {
        super(parcel);
        this.logExtra = parcel.readString();
        this.freeWatchFromChannels = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentLogExtraStruct)) {
            return false;
        }
        EntertainmentLogExtraStruct entertainmentLogExtraStruct = (EntertainmentLogExtraStruct) obj;
        if (unknownFields().equals(entertainmentLogExtraStruct.unknownFields()) && Internal.equals(this.logExtra, entertainmentLogExtraStruct.logExtra) && Internal.equals(this.freeWatchFromChannels, entertainmentLogExtraStruct.freeWatchFromChannels)) {
            return true;
        }
        return false;
    }

    public EntertainmentLogExtraStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public EntertainmentLogExtraStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.logExtra = str;
        this.freeWatchFromChannels = str2;
    }
}
