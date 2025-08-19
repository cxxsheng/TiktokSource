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

/* loaded from: classes49.dex */
public final class FeedComponentHideCtrl extends Message<FeedComponentHideCtrl, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("feed_rec_label_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public int feedRecLabelShow;

    @SerializedName("feed_shop_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public int feedShopShow;

    @SerializedName("feed_soc_label_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public int feedSocLabelShow;

    @SerializedName("feed_title_line_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public int feedTitleLineNum;

    @SerializedName("hide_anchor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hideAnchor;

    @SerializedName("hide_btn_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public List<String> hideBtnList;

    @SerializedName("hide_hotspot")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean hideHotspot;

    @SerializedName("hide_mix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean hideMix;

    @SerializedName("hide_playlist")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean hidePlaylist;

    @SerializedName("hide_relate_rec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean hideRelateRec;

    @SerializedName("hide_search")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean hideSearch;

    @SerializedName("hide_toutiao")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean hideToutiao;

    @SerializedName("hide_vs")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean hideVs;

    @SerializedName("hide_xigua")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean hideXigua;

    @SerializedName("show_btn_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public List<String> showBtnList;

    @SerializedName("use_common_anchor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public boolean useCommonAnchor;
    public static final Parcelable.Creator<FeedComponentHideCtrl> CREATOR = new C445510HSg(FeedComponentHideCtrl.class);
    public static final ProtoAdapter<FeedComponentHideCtrl> ADAPTER = new ProtoAdapter_FeedComponentHideCtrl();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hideAnchor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideMix ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideHotspot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideToutiao ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideXigua ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideVs ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideSearch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideRelateRec ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hidePlaylist ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.hideBtnList);
        parcel.writeStringList(this.showBtnList);
        parcel.writeByte(this.useCommonAnchor ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.feedShopShow);
        parcel.writeInt(this.feedRecLabelShow);
        parcel.writeInt(this.feedSocLabelShow);
        parcel.writeInt(this.feedTitleLineNum);
    }

    public static final class ProtoAdapter_FeedComponentHideCtrl extends ProtoAdapter<FeedComponentHideCtrl> {
        public ProtoAdapter_FeedComponentHideCtrl() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedComponentHideCtrl.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedComponentHideCtrl feedComponentHideCtrl) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(feedComponentHideCtrl.hideAnchor)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(feedComponentHideCtrl.hideMix)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(feedComponentHideCtrl.hideHotspot)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(feedComponentHideCtrl.hideToutiao)) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(feedComponentHideCtrl.hideXigua)) + protoAdapter.encodedSizeWithTag(6, Boolean.valueOf(feedComponentHideCtrl.hideVs)) + protoAdapter.encodedSizeWithTag(7, Boolean.valueOf(feedComponentHideCtrl.hideSearch)) + protoAdapter.encodedSizeWithTag(8, Boolean.valueOf(feedComponentHideCtrl.hideRelateRec)) + protoAdapter.encodedSizeWithTag(9, Boolean.valueOf(feedComponentHideCtrl.hidePlaylist));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.asRepeated().encodedSizeWithTag(10, feedComponentHideCtrl.hideBtnList) + protoAdapter2.asRepeated().encodedSizeWithTag(11, feedComponentHideCtrl.showBtnList) + protoAdapter.encodedSizeWithTag(12, Boolean.valueOf(feedComponentHideCtrl.useCommonAnchor));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(13, Integer.valueOf(feedComponentHideCtrl.feedShopShow)) + protoAdapter3.encodedSizeWithTag(14, Integer.valueOf(feedComponentHideCtrl.feedRecLabelShow)) + protoAdapter3.encodedSizeWithTag(15, Integer.valueOf(feedComponentHideCtrl.feedSocLabelShow)) + protoAdapter3.encodedSizeWithTag(16, Integer.valueOf(feedComponentHideCtrl.feedTitleLineNum)) + feedComponentHideCtrl.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedComponentHideCtrl decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.hide_anchor(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.hide_mix(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.hide_hotspot(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.hide_toutiao(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.hide_xigua(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.hide_vs(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.hide_search(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.hide_relate_rec(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.hide_playlist(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 10:
                            builder.hide_btn_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.show_btn_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.use_common_anchor(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 13:
                            builder.feed_shop_show(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 14:
                            builder.feed_rec_label_show(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 15:
                            builder.feed_soc_label_show(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 16:
                            builder.feed_title_line_num(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedComponentHideCtrl feedComponentHideCtrl) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedComponentHideCtrl.hideAnchor));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(feedComponentHideCtrl.hideMix));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(feedComponentHideCtrl.hideHotspot));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(feedComponentHideCtrl.hideToutiao));
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(feedComponentHideCtrl.hideXigua));
            protoAdapter.encodeWithTag(protoWriter, 6, Boolean.valueOf(feedComponentHideCtrl.hideVs));
            protoAdapter.encodeWithTag(protoWriter, 7, Boolean.valueOf(feedComponentHideCtrl.hideSearch));
            protoAdapter.encodeWithTag(protoWriter, 8, Boolean.valueOf(feedComponentHideCtrl.hideRelateRec));
            protoAdapter.encodeWithTag(protoWriter, 9, Boolean.valueOf(feedComponentHideCtrl.hidePlaylist));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 10, feedComponentHideCtrl.hideBtnList);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 11, feedComponentHideCtrl.showBtnList);
            protoAdapter.encodeWithTag(protoWriter, 12, Boolean.valueOf(feedComponentHideCtrl.useCommonAnchor));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 13, Integer.valueOf(feedComponentHideCtrl.feedShopShow));
            protoAdapter3.encodeWithTag(protoWriter, 14, Integer.valueOf(feedComponentHideCtrl.feedRecLabelShow));
            protoAdapter3.encodeWithTag(protoWriter, 15, Integer.valueOf(feedComponentHideCtrl.feedSocLabelShow));
            protoAdapter3.encodeWithTag(protoWriter, 16, Integer.valueOf(feedComponentHideCtrl.feedTitleLineNum));
            protoWriter.writeBytes(feedComponentHideCtrl.unknownFields());
        }
    }

    public FeedComponentHideCtrl() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedComponentHideCtrl, Builder> {
        public int feed_rec_label_show;
        public int feed_shop_show;
        public int feed_soc_label_show;
        public int feed_title_line_num;
        public boolean hide_anchor;
        public boolean hide_hotspot;
        public boolean hide_mix;
        public boolean hide_playlist;
        public boolean hide_relate_rec;
        public boolean hide_search;
        public boolean hide_toutiao;
        public boolean hide_vs;
        public boolean hide_xigua;
        public boolean use_common_anchor;
        public List<String> hide_btn_list = Internal.newMutableList();
        public List<String> show_btn_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FeedComponentHideCtrl build() {
            return new FeedComponentHideCtrl(this, buildUnknownFields());
        }

        public Builder hide_btn_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.hide_btn_list = list;
            return this;
        }

        public Builder show_btn_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.show_btn_list = list;
            return this;
        }

        public Builder feed_rec_label_show(Integer num) {
            if (num == null) {
                return this;
            }
            this.feed_rec_label_show = num.intValue();
            return this;
        }

        public Builder feed_shop_show(Integer num) {
            if (num == null) {
                return this;
            }
            this.feed_shop_show = num.intValue();
            return this;
        }

        public Builder feed_soc_label_show(Integer num) {
            if (num == null) {
                return this;
            }
            this.feed_soc_label_show = num.intValue();
            return this;
        }

        public Builder feed_title_line_num(Integer num) {
            if (num == null) {
                return this;
            }
            this.feed_title_line_num = num.intValue();
            return this;
        }

        public Builder hide_anchor(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_anchor = bool.booleanValue();
            return this;
        }

        public Builder hide_hotspot(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_hotspot = bool.booleanValue();
            return this;
        }

        public Builder hide_mix(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_mix = bool.booleanValue();
            return this;
        }

        public Builder hide_playlist(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_playlist = bool.booleanValue();
            return this;
        }

        public Builder hide_relate_rec(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_relate_rec = bool.booleanValue();
            return this;
        }

        public Builder hide_search(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_search = bool.booleanValue();
            return this;
        }

        public Builder hide_toutiao(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_toutiao = bool.booleanValue();
            return this;
        }

        public Builder hide_vs(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_vs = bool.booleanValue();
            return this;
        }

        public Builder hide_xigua(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_xigua = bool.booleanValue();
            return this;
        }

        public Builder use_common_anchor(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.use_common_anchor = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hide_anchor = this.hideAnchor;
        builder.hide_mix = this.hideMix;
        builder.hide_hotspot = this.hideHotspot;
        builder.hide_toutiao = this.hideToutiao;
        builder.hide_xigua = this.hideXigua;
        builder.hide_vs = this.hideVs;
        builder.hide_search = this.hideSearch;
        builder.hide_relate_rec = this.hideRelateRec;
        builder.hide_playlist = this.hidePlaylist;
        builder.hide_btn_list = Internal.copyOf("hideBtnList", this.hideBtnList);
        builder.show_btn_list = Internal.copyOf("showBtnList", this.showBtnList);
        builder.use_common_anchor = this.useCommonAnchor;
        builder.feed_shop_show = this.feedShopShow;
        builder.feed_rec_label_show = this.feedRecLabelShow;
        builder.feed_soc_label_show = this.feedSocLabelShow;
        builder.feed_title_line_num = this.feedTitleLineNum;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hideAnchor), Boolean.valueOf(this.hideMix), Boolean.valueOf(this.hideHotspot), Boolean.valueOf(this.hideToutiao), Boolean.valueOf(this.hideXigua), Boolean.valueOf(this.hideVs), Boolean.valueOf(this.hideSearch), Boolean.valueOf(this.hideRelateRec), Boolean.valueOf(this.hidePlaylist), this.hideBtnList, this.showBtnList, Boolean.valueOf(this.useCommonAnchor), Integer.valueOf(this.feedShopShow), Integer.valueOf(this.feedRecLabelShow), Integer.valueOf(this.feedSocLabelShow), Integer.valueOf(this.feedTitleLineNum));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", hide_anchor=");
        sb.append(this.hideAnchor);
        sb.append(", hide_mix=");
        sb.append(this.hideMix);
        sb.append(", hide_hotspot=");
        sb.append(this.hideHotspot);
        sb.append(", hide_toutiao=");
        sb.append(this.hideToutiao);
        sb.append(", hide_xigua=");
        sb.append(this.hideXigua);
        sb.append(", hide_vs=");
        sb.append(this.hideVs);
        sb.append(", hide_search=");
        sb.append(this.hideSearch);
        sb.append(", hide_relate_rec=");
        sb.append(this.hideRelateRec);
        sb.append(", hide_playlist=");
        sb.append(this.hidePlaylist);
        List<String> list = this.hideBtnList;
        if (list != null && !list.isEmpty()) {
            sb.append(", hide_btn_list=");
            sb.append(this.hideBtnList);
        }
        List<String> list2 = this.showBtnList;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", show_btn_list=");
            sb.append(this.showBtnList);
        }
        sb.append(", use_common_anchor=");
        sb.append(this.useCommonAnchor);
        sb.append(", feed_shop_show=");
        sb.append(this.feedShopShow);
        sb.append(", feed_rec_label_show=");
        sb.append(this.feedRecLabelShow);
        sb.append(", feed_soc_label_show=");
        sb.append(this.feedSocLabelShow);
        sb.append(", feed_title_line_num=");
        sb.append(this.feedTitleLineNum);
        sb.replace(0, 2, "FeedComponentHideCtrl{");
        sb.append('}');
        return sb.toString();
    }

    public FeedComponentHideCtrl(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideAnchor = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hideMix = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.hideHotspot = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.hideToutiao = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.hideXigua = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.hideVs = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.hideSearch = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.hideRelateRec = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.hidePlaylist = z9;
        this.hideBtnList = parcel.createStringArrayList();
        this.showBtnList = parcel.createStringArrayList();
        this.useCommonAnchor = parcel.readByte() != 0;
        this.feedShopShow = parcel.readInt();
        this.feedRecLabelShow = parcel.readInt();
        this.feedSocLabelShow = parcel.readInt();
        this.feedTitleLineNum = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedComponentHideCtrl)) {
            return false;
        }
        FeedComponentHideCtrl feedComponentHideCtrl = (FeedComponentHideCtrl) obj;
        if (unknownFields().equals(feedComponentHideCtrl.unknownFields()) && Internal.equals(Boolean.valueOf(this.hideAnchor), Boolean.valueOf(feedComponentHideCtrl.hideAnchor)) && Internal.equals(Boolean.valueOf(this.hideMix), Boolean.valueOf(feedComponentHideCtrl.hideMix)) && Internal.equals(Boolean.valueOf(this.hideHotspot), Boolean.valueOf(feedComponentHideCtrl.hideHotspot)) && Internal.equals(Boolean.valueOf(this.hideToutiao), Boolean.valueOf(feedComponentHideCtrl.hideToutiao)) && Internal.equals(Boolean.valueOf(this.hideXigua), Boolean.valueOf(feedComponentHideCtrl.hideXigua)) && Internal.equals(Boolean.valueOf(this.hideVs), Boolean.valueOf(feedComponentHideCtrl.hideVs)) && Internal.equals(Boolean.valueOf(this.hideSearch), Boolean.valueOf(feedComponentHideCtrl.hideSearch)) && Internal.equals(Boolean.valueOf(this.hideRelateRec), Boolean.valueOf(feedComponentHideCtrl.hideRelateRec)) && Internal.equals(Boolean.valueOf(this.hidePlaylist), Boolean.valueOf(feedComponentHideCtrl.hidePlaylist)) && Internal.equals(this.hideBtnList, feedComponentHideCtrl.hideBtnList) && Internal.equals(this.showBtnList, feedComponentHideCtrl.showBtnList) && Internal.equals(Boolean.valueOf(this.useCommonAnchor), Boolean.valueOf(feedComponentHideCtrl.useCommonAnchor)) && Internal.equals(Integer.valueOf(this.feedShopShow), Integer.valueOf(feedComponentHideCtrl.feedShopShow)) && Internal.equals(Integer.valueOf(this.feedRecLabelShow), Integer.valueOf(feedComponentHideCtrl.feedRecLabelShow)) && Internal.equals(Integer.valueOf(this.feedSocLabelShow), Integer.valueOf(feedComponentHideCtrl.feedSocLabelShow)) && Internal.equals(Integer.valueOf(this.feedTitleLineNum), Integer.valueOf(feedComponentHideCtrl.feedTitleLineNum))) {
            return true;
        }
        return false;
    }

    public FeedComponentHideCtrl(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hideAnchor = builder.hide_anchor;
        this.hideMix = builder.hide_mix;
        this.hideHotspot = builder.hide_hotspot;
        this.hideToutiao = builder.hide_toutiao;
        this.hideXigua = builder.hide_xigua;
        this.hideVs = builder.hide_vs;
        this.hideSearch = builder.hide_search;
        this.hideRelateRec = builder.hide_relate_rec;
        this.hidePlaylist = builder.hide_playlist;
        this.hideBtnList = Internal.immutableCopyOf("hideBtnList", builder.hide_btn_list);
        this.showBtnList = Internal.immutableCopyOf("showBtnList", builder.show_btn_list);
        this.useCommonAnchor = builder.use_common_anchor;
        this.feedShopShow = builder.feed_shop_show;
        this.feedRecLabelShow = builder.feed_rec_label_show;
        this.feedSocLabelShow = builder.feed_soc_label_show;
        this.feedTitleLineNum = builder.feed_title_line_num;
    }
}
