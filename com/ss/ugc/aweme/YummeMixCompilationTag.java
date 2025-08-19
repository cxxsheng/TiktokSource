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
public final class YummeMixCompilationTag extends Message<YummeMixCompilationTag, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("level1")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String level1;

    @SerializedName("level2")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String level2;

    @SerializedName("level3")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String level3;
    public static final Parcelable.Creator<YummeMixCompilationTag> CREATOR = new C445510HSg(YummeMixCompilationTag.class);
    public static final ProtoAdapter<YummeMixCompilationTag> ADAPTER = new ProtoAdapter_YummeMixCompilationTag();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.level1);
        parcel.writeString(this.level2);
        parcel.writeString(this.level3);
    }

    public static final class ProtoAdapter_YummeMixCompilationTag extends ProtoAdapter<YummeMixCompilationTag> {
        public ProtoAdapter_YummeMixCompilationTag() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeMixCompilationTag.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeMixCompilationTag yummeMixCompilationTag) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, yummeMixCompilationTag.level1) + protoAdapter.encodedSizeWithTag(2, yummeMixCompilationTag.level2) + protoAdapter.encodedSizeWithTag(3, yummeMixCompilationTag.level3) + yummeMixCompilationTag.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeMixCompilationTag decode(ProtoReader protoReader) {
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
                                builder.level3(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.level2(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.level1(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, YummeMixCompilationTag yummeMixCompilationTag) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, yummeMixCompilationTag.level1);
            protoAdapter.encodeWithTag(protoWriter, 2, yummeMixCompilationTag.level2);
            protoAdapter.encodeWithTag(protoWriter, 3, yummeMixCompilationTag.level3);
            protoWriter.writeBytes(yummeMixCompilationTag.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<YummeMixCompilationTag, Builder> {
        public String level1;
        public String level2;
        public String level3;

        @Override // com.squareup.wire.Message.Builder
        public YummeMixCompilationTag build() {
            return new YummeMixCompilationTag(this.level1, this.level2, this.level3, buildUnknownFields());
        }

        public Builder level1(String str) {
            this.level1 = str;
            return this;
        }

        public Builder level2(String str) {
            this.level2 = str;
            return this;
        }

        public Builder level3(String str) {
            this.level3 = str;
            return this;
        }
    }

    public YummeMixCompilationTag() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.level1 = this.level1;
        builder.level2 = this.level2;
        builder.level3 = this.level3;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.level1, this.level2, this.level3);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.level1 != null) {
            sb.append(", level1=");
            sb.append(this.level1);
        }
        if (this.level2 != null) {
            sb.append(", level2=");
            sb.append(this.level2);
        }
        if (this.level3 != null) {
            sb.append(", level3=");
            sb.append(this.level3);
        }
        sb.replace(0, 2, "YummeMixCompilationTag{");
        sb.append('}');
        return sb.toString();
    }

    public YummeMixCompilationTag(Parcel parcel) {
        super(parcel);
        this.level1 = parcel.readString();
        this.level2 = parcel.readString();
        this.level3 = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeMixCompilationTag)) {
            return false;
        }
        YummeMixCompilationTag yummeMixCompilationTag = (YummeMixCompilationTag) obj;
        if (unknownFields().equals(yummeMixCompilationTag.unknownFields()) && Internal.equals(this.level1, yummeMixCompilationTag.level1) && Internal.equals(this.level2, yummeMixCompilationTag.level2) && Internal.equals(this.level3, yummeMixCompilationTag.level3)) {
            return true;
        }
        return false;
    }

    public YummeMixCompilationTag(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public YummeMixCompilationTag(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.level1 = str;
        this.level2 = str2;
        this.level3 = str3;
    }
}
