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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class MusicCardInfo extends Message<MusicCardInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("album_cover")
    @WireField(adapter = "com.ss.ugc.aweme.MusicCardUrlModel#ADAPTER", tag = 13)
    public MusicCardUrlModel albumCover;

    @SerializedName("artist_names")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String artistNames;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 999)
    public String extra;

    @SerializedName("fe_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String feData;

    @SerializedName("label_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String labelSchema;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String labelText;

    @SerializedName("later_listen_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String laterListenText;

    @SerializedName("luna_color")
    @WireField(adapter = "com.ss.ugc.aweme.LunaColorKV#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<LunaColorKV> lunaColor;

    @SerializedName("lyric_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String lyricId;

    @SerializedName("offset")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public int offset;

    @SerializedName("share_info")
    @WireField(adapter = "com.ss.ugc.aweme.MusicCardShareInfo#ADAPTER", tag = 2)
    public MusicCardShareInfo shareInfo;

    @SerializedName("song_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String songId;

    @SerializedName("sort_label_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String sortLabelKey;

    @SerializedName("tigger_digg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int tiggerDigg;

    @SerializedName("top_label")
    @WireField(adapter = "com.ss.ugc.aweme.MusicCardTopLabel#ADAPTER", tag = 14)
    public MusicCardTopLabel topLabel;
    public static final Parcelable.Creator<MusicCardInfo> CREATOR = new C445510HSg(MusicCardInfo.class);
    public static final ProtoAdapter<MusicCardInfo> ADAPTER = new ProtoAdapter_MusicCardInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.songId);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeString(this.artistNames);
        parcel.writeTypedList(this.lunaColor);
        parcel.writeString(this.lyricId);
        parcel.writeString(this.sortLabelKey);
        parcel.writeString(this.labelText);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.tiggerDigg);
        parcel.writeString(this.feData);
        parcel.writeString(this.labelSchema);
        parcel.writeString(this.laterListenText);
        parcel.writeParcelable(this.albumCover, i);
        parcel.writeParcelable(this.topLabel, i);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_MusicCardInfo extends ProtoAdapter<MusicCardInfo> {
        public ProtoAdapter_MusicCardInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicCardInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicCardInfo musicCardInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, musicCardInfo.songId) + MusicCardShareInfo.ADAPTER.encodedSizeWithTag(2, musicCardInfo.shareInfo) + protoAdapter.encodedSizeWithTag(3, musicCardInfo.artistNames) + LunaColorKV.ADAPTER.asRepeated().encodedSizeWithTag(4, musicCardInfo.lunaColor) + protoAdapter.encodedSizeWithTag(5, musicCardInfo.lyricId) + protoAdapter.encodedSizeWithTag(6, musicCardInfo.sortLabelKey) + protoAdapter.encodedSizeWithTag(7, musicCardInfo.labelText);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(8, Integer.valueOf(musicCardInfo.offset)) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(musicCardInfo.tiggerDigg)) + protoAdapter.encodedSizeWithTag(10, musicCardInfo.feData) + protoAdapter.encodedSizeWithTag(11, musicCardInfo.labelSchema) + protoAdapter.encodedSizeWithTag(12, musicCardInfo.laterListenText) + MusicCardUrlModel.ADAPTER.encodedSizeWithTag(13, musicCardInfo.albumCover) + MusicCardTopLabel.ADAPTER.encodedSizeWithTag(14, musicCardInfo.topLabel) + protoAdapter.encodedSizeWithTag(999, musicCardInfo.extra) + musicCardInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicCardInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 999) {
                        switch (iNextTag) {
                            case 1:
                                builder.song_id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 2:
                                builder.share_info(MusicCardShareInfo.ADAPTER.decode(protoReader));
                                break;
                            case 3:
                                builder.artist_names(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 4:
                                builder.luna_color.add(LunaColorKV.ADAPTER.decode(protoReader));
                                break;
                            case 5:
                                builder.lyric_id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 6:
                                builder.sort_label_key(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 7:
                                builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 8:
                                builder.offset(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 9:
                                builder.tigger_digg(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 10:
                                builder.fe_data(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 11:
                                builder.label_schema(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 12:
                                builder.later_listen_text(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 13:
                                builder.album_cover(MusicCardUrlModel.ADAPTER.decode(protoReader));
                                break;
                            case 14:
                                builder.top_label(MusicCardTopLabel.ADAPTER.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicCardInfo musicCardInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, musicCardInfo.songId);
            MusicCardShareInfo.ADAPTER.encodeWithTag(protoWriter, 2, musicCardInfo.shareInfo);
            protoAdapter.encodeWithTag(protoWriter, 3, musicCardInfo.artistNames);
            LunaColorKV.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, musicCardInfo.lunaColor);
            protoAdapter.encodeWithTag(protoWriter, 5, musicCardInfo.lyricId);
            protoAdapter.encodeWithTag(protoWriter, 6, musicCardInfo.sortLabelKey);
            protoAdapter.encodeWithTag(protoWriter, 7, musicCardInfo.labelText);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 8, Integer.valueOf(musicCardInfo.offset));
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(musicCardInfo.tiggerDigg));
            protoAdapter.encodeWithTag(protoWriter, 10, musicCardInfo.feData);
            protoAdapter.encodeWithTag(protoWriter, 11, musicCardInfo.labelSchema);
            protoAdapter.encodeWithTag(protoWriter, 12, musicCardInfo.laterListenText);
            MusicCardUrlModel.ADAPTER.encodeWithTag(protoWriter, 13, musicCardInfo.albumCover);
            MusicCardTopLabel.ADAPTER.encodeWithTag(protoWriter, 14, musicCardInfo.topLabel);
            protoAdapter.encodeWithTag(protoWriter, 999, musicCardInfo.extra);
            protoWriter.writeBytes(musicCardInfo.unknownFields());
        }
    }

    public MusicCardInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MusicCardInfo, Builder> {
        public MusicCardUrlModel album_cover;
        public String artist_names;
        public String extra;
        public String fe_data;
        public String label_schema;
        public String label_text;
        public String later_listen_text;
        public List<LunaColorKV> luna_color = Internal.newMutableList();
        public String lyric_id;
        public int offset;
        public MusicCardShareInfo share_info;
        public String song_id;
        public String sort_label_key;
        public int tigger_digg;
        public MusicCardTopLabel top_label;

        @Override // com.squareup.wire.Message.Builder
        public MusicCardInfo build() {
            return new MusicCardInfo(this.song_id, this.share_info, this.artist_names, this.luna_color, this.lyric_id, this.sort_label_key, this.label_text, Integer.valueOf(this.offset), Integer.valueOf(this.tigger_digg), this.fe_data, this.label_schema, this.later_listen_text, this.album_cover, this.top_label, this.extra, buildUnknownFields());
        }

        public Builder album_cover(MusicCardUrlModel musicCardUrlModel) {
            this.album_cover = musicCardUrlModel;
            return this;
        }

        public Builder artist_names(String str) {
            this.artist_names = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder fe_data(String str) {
            this.fe_data = str;
            return this;
        }

        public Builder label_schema(String str) {
            this.label_schema = str;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder later_listen_text(String str) {
            this.later_listen_text = str;
            return this;
        }

        public Builder lyric_id(String str) {
            this.lyric_id = str;
            return this;
        }

        public Builder share_info(MusicCardShareInfo musicCardShareInfo) {
            this.share_info = musicCardShareInfo;
            return this;
        }

        public Builder song_id(String str) {
            this.song_id = str;
            return this;
        }

        public Builder sort_label_key(String str) {
            this.sort_label_key = str;
            return this;
        }

        public Builder top_label(MusicCardTopLabel musicCardTopLabel) {
            this.top_label = musicCardTopLabel;
            return this;
        }

        public Builder luna_color(List<LunaColorKV> list) {
            Internal.checkElementsNotNull(list);
            this.luna_color = list;
            return this;
        }

        public Builder offset(Integer num) {
            if (num == null) {
                return this;
            }
            this.offset = num.intValue();
            return this;
        }

        public Builder tigger_digg(Integer num) {
            if (num == null) {
                return this;
            }
            this.tigger_digg = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.songId, this.shareInfo, this.artistNames, this.lunaColor, this.lyricId, this.sortLabelKey, this.labelText, Integer.valueOf(this.offset), Integer.valueOf(this.tiggerDigg), this.feData, this.labelSchema, this.laterListenText, this.albumCover, this.topLabel, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.song_id = this.songId;
        builder.share_info = this.shareInfo;
        builder.artist_names = this.artistNames;
        builder.luna_color = Internal.copyOf("lunaColor", this.lunaColor);
        builder.lyric_id = this.lyricId;
        builder.sort_label_key = this.sortLabelKey;
        builder.label_text = this.labelText;
        builder.offset = this.offset;
        builder.tigger_digg = this.tiggerDigg;
        builder.fe_data = this.feData;
        builder.label_schema = this.labelSchema;
        builder.later_listen_text = this.laterListenText;
        builder.album_cover = this.albumCover;
        builder.top_label = this.topLabel;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.songId != null) {
            sb.append(", song_id=");
            sb.append(this.songId);
        }
        if (this.shareInfo != null) {
            sb.append(", share_info=");
            sb.append(this.shareInfo);
        }
        if (this.artistNames != null) {
            sb.append(", artist_names=");
            sb.append(this.artistNames);
        }
        List<LunaColorKV> list = this.lunaColor;
        if (list != null && !list.isEmpty()) {
            sb.append(", luna_color=");
            sb.append(this.lunaColor);
        }
        if (this.lyricId != null) {
            sb.append(", lyric_id=");
            sb.append(this.lyricId);
        }
        if (this.sortLabelKey != null) {
            sb.append(", sort_label_key=");
            sb.append(this.sortLabelKey);
        }
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", tigger_digg=");
        sb.append(this.tiggerDigg);
        if (this.feData != null) {
            sb.append(", fe_data=");
            sb.append(this.feData);
        }
        if (this.labelSchema != null) {
            sb.append(", label_schema=");
            sb.append(this.labelSchema);
        }
        if (this.laterListenText != null) {
            sb.append(", later_listen_text=");
            sb.append(this.laterListenText);
        }
        if (this.albumCover != null) {
            sb.append(", album_cover=");
            sb.append(this.albumCover);
        }
        if (this.topLabel != null) {
            sb.append(", top_label=");
            sb.append(this.topLabel);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "MusicCardInfo{");
        sb.append('}');
        return sb.toString();
    }

    public MusicCardInfo(Parcel parcel) {
        super(parcel);
        this.songId = parcel.readString();
        this.shareInfo = (MusicCardShareInfo) parcel.readParcelable(MusicCardShareInfo.class.getClassLoader());
        this.artistNames = parcel.readString();
        this.lunaColor = parcel.createTypedArrayList(LunaColorKV.CREATOR);
        this.lyricId = parcel.readString();
        this.sortLabelKey = parcel.readString();
        this.labelText = parcel.readString();
        this.offset = parcel.readInt();
        this.tiggerDigg = parcel.readInt();
        this.feData = parcel.readString();
        this.labelSchema = parcel.readString();
        this.laterListenText = parcel.readString();
        this.albumCover = (MusicCardUrlModel) parcel.readParcelable(MusicCardUrlModel.class.getClassLoader());
        this.topLabel = (MusicCardTopLabel) parcel.readParcelable(MusicCardTopLabel.class.getClassLoader());
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicCardInfo)) {
            return false;
        }
        MusicCardInfo musicCardInfo = (MusicCardInfo) obj;
        if (unknownFields().equals(musicCardInfo.unknownFields()) && Internal.equals(this.songId, musicCardInfo.songId) && Internal.equals(this.shareInfo, musicCardInfo.shareInfo) && Internal.equals(this.artistNames, musicCardInfo.artistNames) && Internal.equals(this.lunaColor, musicCardInfo.lunaColor) && Internal.equals(this.lyricId, musicCardInfo.lyricId) && Internal.equals(this.sortLabelKey, musicCardInfo.sortLabelKey) && Internal.equals(this.labelText, musicCardInfo.labelText) && Internal.equals(Integer.valueOf(this.offset), Integer.valueOf(musicCardInfo.offset)) && Internal.equals(Integer.valueOf(this.tiggerDigg), Integer.valueOf(musicCardInfo.tiggerDigg)) && Internal.equals(this.feData, musicCardInfo.feData) && Internal.equals(this.labelSchema, musicCardInfo.labelSchema) && Internal.equals(this.laterListenText, musicCardInfo.laterListenText) && Internal.equals(this.albumCover, musicCardInfo.albumCover) && Internal.equals(this.topLabel, musicCardInfo.topLabel) && Internal.equals(this.extra, musicCardInfo.extra)) {
            return true;
        }
        return false;
    }

    public MusicCardInfo(String str, MusicCardShareInfo musicCardShareInfo, String str2, List<LunaColorKV> list, String str3, String str4, String str5, Integer num, Integer num2, String str6, String str7, String str8, MusicCardUrlModel musicCardUrlModel, MusicCardTopLabel musicCardTopLabel, String str9) {
        this(str, musicCardShareInfo, str2, list, str3, str4, str5, num, num2, str6, str7, str8, musicCardUrlModel, musicCardTopLabel, str9, ByteString.EMPTY);
    }

    public MusicCardInfo(String str, MusicCardShareInfo musicCardShareInfo, String str2, List<LunaColorKV> list, String str3, String str4, String str5, Integer num, Integer num2, String str6, String str7, String str8, MusicCardUrlModel musicCardUrlModel, MusicCardTopLabel musicCardTopLabel, String str9, ByteString byteString) {
        super(ADAPTER, byteString);
        this.songId = str;
        this.shareInfo = musicCardShareInfo;
        this.artistNames = str2;
        this.lunaColor = Internal.immutableCopyOf("lunaColor", list);
        this.lyricId = str3;
        this.sortLabelKey = str4;
        this.labelText = str5;
        this.offset = num.intValue();
        this.tiggerDigg = num2.intValue();
        this.feData = str6;
        this.labelSchema = str7;
        this.laterListenText = str8;
        this.albumCover = musicCardUrlModel;
        this.topLabel = musicCardTopLabel;
        this.extra = str9;
    }
}
