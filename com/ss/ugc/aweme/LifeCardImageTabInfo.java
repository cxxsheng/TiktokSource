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
public final class LifeCardImageTabInfo extends Message<LifeCardImageTabInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int index;

    @SerializedName("tab_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tabName;
    public static final Parcelable.Creator<LifeCardImageTabInfo> CREATOR = new C445510HSg(LifeCardImageTabInfo.class);
    public static final ProtoAdapter<LifeCardImageTabInfo> ADAPTER = new ProtoAdapter_LifeCardImageTabInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.index);
        parcel.writeString(this.tabName);
    }

    public static final class ProtoAdapter_LifeCardImageTabInfo extends ProtoAdapter<LifeCardImageTabInfo> {
        public ProtoAdapter_LifeCardImageTabInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeCardImageTabInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeCardImageTabInfo lifeCardImageTabInfo) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(lifeCardImageTabInfo.index)) + ProtoAdapter.STRING.encodedSizeWithTag(2, lifeCardImageTabInfo.tabName) + lifeCardImageTabInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeCardImageTabInfo decode(ProtoReader protoReader) {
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
                            builder.tab_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.index(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LifeCardImageTabInfo lifeCardImageTabInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(lifeCardImageTabInfo.index));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lifeCardImageTabInfo.tabName);
            protoWriter.writeBytes(lifeCardImageTabInfo.unknownFields());
        }
    }

    public LifeCardImageTabInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LifeCardImageTabInfo, Builder> {
        public int index;
        public String tab_name;

        @Override // com.squareup.wire.Message.Builder
        public LifeCardImageTabInfo build() {
            return new LifeCardImageTabInfo(Integer.valueOf(this.index), this.tab_name, buildUnknownFields());
        }

        public Builder tab_name(String str) {
            this.tab_name = str;
            return this;
        }

        public Builder index(Integer num) {
            if (num == null) {
                return this;
            }
            this.index = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.index = this.index;
        builder.tab_name = this.tabName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.index), this.tabName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", index=");
        sb.append(this.index);
        if (this.tabName != null) {
            sb.append(", tab_name=");
            sb.append(this.tabName);
        }
        sb.replace(0, 2, "LifeCardImageTabInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LifeCardImageTabInfo(Parcel parcel) {
        super(parcel);
        this.index = parcel.readInt();
        this.tabName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeCardImageTabInfo)) {
            return false;
        }
        LifeCardImageTabInfo lifeCardImageTabInfo = (LifeCardImageTabInfo) obj;
        if (unknownFields().equals(lifeCardImageTabInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.index), Integer.valueOf(lifeCardImageTabInfo.index)) && Internal.equals(this.tabName, lifeCardImageTabInfo.tabName)) {
            return true;
        }
        return false;
    }

    public LifeCardImageTabInfo(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public LifeCardImageTabInfo(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.index = num.intValue();
        this.tabName = str;
    }
}
