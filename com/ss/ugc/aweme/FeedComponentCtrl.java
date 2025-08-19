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

/* loaded from: classes49.dex */
public final class FeedComponentCtrl extends Message<FeedComponentCtrl, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("show_anchor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showAnchor;

    @SerializedName("show_hotspot")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean showHotspot;

    @SerializedName("show_mix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean showMix;

    @SerializedName("show_relate_rec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean showRelateRec;

    @SerializedName("show_search")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean showSearch;

    @SerializedName("show_toutiao")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean showToutiao;

    @SerializedName("show_vs")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean showVs;

    @SerializedName("show_xigua")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean showXigua;
    public static final Parcelable.Creator<FeedComponentCtrl> CREATOR = new C445510HSg(FeedComponentCtrl.class);
    public static final ProtoAdapter<FeedComponentCtrl> ADAPTER = new ProtoAdapter_FeedComponentCtrl();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showAnchor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showMix ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showHotspot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showToutiao ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showXigua ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showVs ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showSearch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showRelateRec ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_FeedComponentCtrl extends ProtoAdapter<FeedComponentCtrl> {
        public ProtoAdapter_FeedComponentCtrl() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedComponentCtrl.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedComponentCtrl feedComponentCtrl) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(feedComponentCtrl.showAnchor)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(feedComponentCtrl.showMix)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(feedComponentCtrl.showHotspot)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(feedComponentCtrl.showToutiao)) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(feedComponentCtrl.showXigua)) + protoAdapter.encodedSizeWithTag(6, Boolean.valueOf(feedComponentCtrl.showVs)) + protoAdapter.encodedSizeWithTag(7, Boolean.valueOf(feedComponentCtrl.showSearch)) + protoAdapter.encodedSizeWithTag(8, Boolean.valueOf(feedComponentCtrl.showRelateRec)) + feedComponentCtrl.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedComponentCtrl decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.show_anchor(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.show_mix(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.show_hotspot(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.show_toutiao(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.show_xigua(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.show_vs(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.show_search(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.show_relate_rec(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedComponentCtrl feedComponentCtrl) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedComponentCtrl.showAnchor));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(feedComponentCtrl.showMix));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(feedComponentCtrl.showHotspot));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(feedComponentCtrl.showToutiao));
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(feedComponentCtrl.showXigua));
            protoAdapter.encodeWithTag(protoWriter, 6, Boolean.valueOf(feedComponentCtrl.showVs));
            protoAdapter.encodeWithTag(protoWriter, 7, Boolean.valueOf(feedComponentCtrl.showSearch));
            protoAdapter.encodeWithTag(protoWriter, 8, Boolean.valueOf(feedComponentCtrl.showRelateRec));
            protoWriter.writeBytes(feedComponentCtrl.unknownFields());
        }
    }

    public FeedComponentCtrl() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedComponentCtrl, Builder> {
        public boolean show_anchor;
        public boolean show_hotspot;
        public boolean show_mix;
        public boolean show_relate_rec;
        public boolean show_search;
        public boolean show_toutiao;
        public boolean show_vs;
        public boolean show_xigua;

        @Override // com.squareup.wire.Message.Builder
        public FeedComponentCtrl build() {
            return new FeedComponentCtrl(Boolean.valueOf(this.show_anchor), Boolean.valueOf(this.show_mix), Boolean.valueOf(this.show_hotspot), Boolean.valueOf(this.show_toutiao), Boolean.valueOf(this.show_xigua), Boolean.valueOf(this.show_vs), Boolean.valueOf(this.show_search), Boolean.valueOf(this.show_relate_rec), buildUnknownFields());
        }

        public Builder show_anchor(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_anchor = bool.booleanValue();
            return this;
        }

        public Builder show_hotspot(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_hotspot = bool.booleanValue();
            return this;
        }

        public Builder show_mix(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_mix = bool.booleanValue();
            return this;
        }

        public Builder show_relate_rec(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_relate_rec = bool.booleanValue();
            return this;
        }

        public Builder show_search(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_search = bool.booleanValue();
            return this;
        }

        public Builder show_toutiao(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_toutiao = bool.booleanValue();
            return this;
        }

        public Builder show_vs(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_vs = bool.booleanValue();
            return this;
        }

        public Builder show_xigua(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_xigua = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_anchor = this.showAnchor;
        builder.show_mix = this.showMix;
        builder.show_hotspot = this.showHotspot;
        builder.show_toutiao = this.showToutiao;
        builder.show_xigua = this.showXigua;
        builder.show_vs = this.showVs;
        builder.show_search = this.showSearch;
        builder.show_relate_rec = this.showRelateRec;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showAnchor), Boolean.valueOf(this.showMix), Boolean.valueOf(this.showHotspot), Boolean.valueOf(this.showToutiao), Boolean.valueOf(this.showXigua), Boolean.valueOf(this.showVs), Boolean.valueOf(this.showSearch), Boolean.valueOf(this.showRelateRec));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_anchor=");
        sb.append(this.showAnchor);
        sb.append(", show_mix=");
        sb.append(this.showMix);
        sb.append(", show_hotspot=");
        sb.append(this.showHotspot);
        sb.append(", show_toutiao=");
        sb.append(this.showToutiao);
        sb.append(", show_xigua=");
        sb.append(this.showXigua);
        sb.append(", show_vs=");
        sb.append(this.showVs);
        sb.append(", show_search=");
        sb.append(this.showSearch);
        sb.append(", show_relate_rec=");
        sb.append(this.showRelateRec);
        sb.replace(0, 2, "FeedComponentCtrl{");
        sb.append('}');
        return sb.toString();
    }

    public FeedComponentCtrl(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showAnchor = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.showMix = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.showHotspot = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.showToutiao = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.showXigua = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.showVs = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.showSearch = z7;
        this.showRelateRec = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedComponentCtrl)) {
            return false;
        }
        FeedComponentCtrl feedComponentCtrl = (FeedComponentCtrl) obj;
        if (unknownFields().equals(feedComponentCtrl.unknownFields()) && Internal.equals(Boolean.valueOf(this.showAnchor), Boolean.valueOf(feedComponentCtrl.showAnchor)) && Internal.equals(Boolean.valueOf(this.showMix), Boolean.valueOf(feedComponentCtrl.showMix)) && Internal.equals(Boolean.valueOf(this.showHotspot), Boolean.valueOf(feedComponentCtrl.showHotspot)) && Internal.equals(Boolean.valueOf(this.showToutiao), Boolean.valueOf(feedComponentCtrl.showToutiao)) && Internal.equals(Boolean.valueOf(this.showXigua), Boolean.valueOf(feedComponentCtrl.showXigua)) && Internal.equals(Boolean.valueOf(this.showVs), Boolean.valueOf(feedComponentCtrl.showVs)) && Internal.equals(Boolean.valueOf(this.showSearch), Boolean.valueOf(feedComponentCtrl.showSearch)) && Internal.equals(Boolean.valueOf(this.showRelateRec), Boolean.valueOf(feedComponentCtrl.showRelateRec))) {
            return true;
        }
        return false;
    }

    public FeedComponentCtrl(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8) {
        this(bool, bool2, bool3, bool4, bool5, bool6, bool7, bool8, ByteString.EMPTY);
    }

    public FeedComponentCtrl(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showAnchor = bool.booleanValue();
        this.showMix = bool2.booleanValue();
        this.showHotspot = bool3.booleanValue();
        this.showToutiao = bool4.booleanValue();
        this.showXigua = bool5.booleanValue();
        this.showVs = bool6.booleanValue();
        this.showSearch = bool7.booleanValue();
        this.showRelateRec = bool8.booleanValue();
    }
}
