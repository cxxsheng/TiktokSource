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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MusicCardTopLabel extends Message<MusicCardTopLabel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.ugc.aweme.MusicCardUrlModel#ADAPTER", tag = 3)
    public MusicCardUrlModel icon;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public List<String> text;

    @SerializedName("trunc_pos")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int truncPos;
    public static final Parcelable.Creator<MusicCardTopLabel> CREATOR = new C445510HSg(MusicCardTopLabel.class);
    public static final ProtoAdapter<MusicCardTopLabel> ADAPTER = new ProtoAdapter_MusicCardTopLabel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeString(this.schema);
        parcel.writeParcelable(this.icon, i);
        parcel.writeStringList(this.text);
        parcel.writeInt(this.truncPos);
    }

    public static final class ProtoAdapter_MusicCardTopLabel extends ProtoAdapter<MusicCardTopLabel> {
        public ProtoAdapter_MusicCardTopLabel() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicCardTopLabel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicCardTopLabel musicCardTopLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, musicCardTopLabel.name) + protoAdapter.encodedSizeWithTag(2, musicCardTopLabel.schema) + MusicCardUrlModel.ADAPTER.encodedSizeWithTag(3, musicCardTopLabel.icon) + protoAdapter.asRepeated().encodedSizeWithTag(4, musicCardTopLabel.text) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(musicCardTopLabel.truncPos)) + musicCardTopLabel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicCardTopLabel decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.trunc_pos(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.text.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.icon(MusicCardUrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicCardTopLabel musicCardTopLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, musicCardTopLabel.name);
            protoAdapter.encodeWithTag(protoWriter, 2, musicCardTopLabel.schema);
            MusicCardUrlModel.ADAPTER.encodeWithTag(protoWriter, 3, musicCardTopLabel.icon);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, musicCardTopLabel.text);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(musicCardTopLabel.truncPos));
            protoWriter.writeBytes(musicCardTopLabel.unknownFields());
        }
    }

    public MusicCardTopLabel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MusicCardTopLabel, Builder> {
        public MusicCardUrlModel icon;
        public String name;
        public String schema;
        public List<String> text = Internal.newMutableList();
        public int trunc_pos;

        @Override // com.squareup.wire.Message.Builder
        public MusicCardTopLabel build() {
            return new MusicCardTopLabel(this.name, this.schema, this.icon, this.text, Integer.valueOf(this.trunc_pos), buildUnknownFields());
        }

        public Builder icon(MusicCardUrlModel musicCardUrlModel) {
            this.icon = musicCardUrlModel;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder text(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.text = list;
            return this;
        }

        public Builder trunc_pos(Integer num) {
            if (num == null) {
                return this;
            }
            this.trunc_pos = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.schema, this.icon, this.text, Integer.valueOf(this.truncPos));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.schema = this.schema;
        builder.icon = this.icon;
        builder.text = Internal.copyOf("text", this.text);
        builder.trunc_pos = this.truncPos;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        List<String> list = this.text;
        if (list != null && !list.isEmpty()) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", trunc_pos=");
        sb.append(this.truncPos);
        sb.replace(0, 2, "MusicCardTopLabel{");
        sb.append('}');
        return sb.toString();
    }

    public MusicCardTopLabel(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.schema = parcel.readString();
        this.icon = (MusicCardUrlModel) parcel.readParcelable(MusicCardUrlModel.class.getClassLoader());
        this.text = parcel.createStringArrayList();
        this.truncPos = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicCardTopLabel)) {
            return false;
        }
        MusicCardTopLabel musicCardTopLabel = (MusicCardTopLabel) obj;
        if (unknownFields().equals(musicCardTopLabel.unknownFields()) && Internal.equals(this.name, musicCardTopLabel.name) && Internal.equals(this.schema, musicCardTopLabel.schema) && Internal.equals(this.icon, musicCardTopLabel.icon) && Internal.equals(this.text, musicCardTopLabel.text) && Internal.equals(Integer.valueOf(this.truncPos), Integer.valueOf(musicCardTopLabel.truncPos))) {
            return true;
        }
        return false;
    }

    public MusicCardTopLabel(String str, String str2, MusicCardUrlModel musicCardUrlModel, List<String> list, Integer num) {
        this(str, str2, musicCardUrlModel, list, num, ByteString.EMPTY);
    }

    public MusicCardTopLabel(String str, String str2, MusicCardUrlModel musicCardUrlModel, List<String> list, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.schema = str2;
        this.icon = musicCardUrlModel;
        this.text = Internal.immutableCopyOf("text", list);
        this.truncPos = num.intValue();
    }
}
