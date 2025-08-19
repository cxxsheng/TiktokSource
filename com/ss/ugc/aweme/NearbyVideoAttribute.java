package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public final class NearbyVideoAttribute implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("enable_feed_dual_play")
    public boolean enableFeedDualPlay;

    @SerializedName("groupon_bottom_right_tag")
    public NearbyTags grouponBottomRightTag;

    @SerializedName("groupon_bottom_tag")
    public NearbyTags grouponBottomTag;

    @SerializedName("groupon_bottom_tag_list")
    public List<GrouponBottomTag> grouponBottomTagList;

    @SerializedName("groupon_express_module")
    public GrouponExpressModule grouponExpressModule;

    @SerializedName("has_ad_tag")
    public boolean hasAdTag;

    @SerializedName("has_spu_service")
    public int hasSpuService;

    @SerializedName("is_promotion_card")
    public boolean isGuideAweme;

    @SerializedName("is_local_life_ext_video")
    public int isLocalLifeExtVideo;

    @SerializedName("is_local_life_video")
    public int isLocalLifeVideo;

    @SerializedName("cache_disable")
    public boolean nearbyItemCacheDisable;

    @SerializedName("nearby_tags")
    public List<NearbyTags> nearbyTags;

    @SerializedName("open_type")
    public int openType;

    @SerializedName("snackbar")
    public String snackbar;

    @SerializedName("title_limit_line")
    public Integer titleLimitLine;
    public static final Parcelable.Creator<NearbyVideoAttribute> CREATOR = new C445510HSg(NearbyVideoAttribute.class);
    public static final ProtoAdapter<NearbyVideoAttribute> ADAPTER = new ProtobufNearbyVideoAttributeStructAdapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isLocalLifeVideo);
        parcel.writeInt(this.hasSpuService);
        parcel.writeString(this.snackbar);
        if (this.titleLimitLine == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.titleLimitLine.intValue());
        }
        parcel.writeByte(this.enableFeedDualPlay ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.nearbyTags);
        parcel.writeParcelable(this.grouponBottomTag, i);
        parcel.writeTypedList(this.grouponBottomTagList);
        parcel.writeParcelable(this.grouponBottomRightTag, i);
        parcel.writeParcelable(this.grouponExpressModule, i);
        parcel.writeByte(this.isGuideAweme ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasAdTag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.nearbyItemCacheDisable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.openType);
        parcel.writeInt(this.isLocalLifeExtVideo);
    }

    /* loaded from: classes14.dex */
    public static class GrouponBottomTag implements Parcelable {
        public static final Parcelable.Creator<GrouponBottomTag> CREATOR = new C445510HSg(GrouponBottomTag.class);

        @SerializedName("background_round")
        public Integer a;

        @SerializedName("background")
        public String b;

        @SerializedName("items")
        public List<GrouponBottomTagItem> c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            if (this.a == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.a.intValue());
            }
            parcel.writeString(this.b);
            parcel.writeTypedList(this.c);
        }

        public GrouponBottomTag() {
        }

        public GrouponBottomTag(Parcel parcel) {
            Integer numValueOf;
            if (parcel.readByte() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            this.a = numValueOf;
            this.b = parcel.readString();
            this.c = parcel.createTypedArrayList(GrouponBottomTagItem.CREATOR);
        }
    }

    /* loaded from: classes14.dex */
    public static class GrouponBottomTagItem implements Parcelable {
        public static final Parcelable.Creator<GrouponBottomTagItem> CREATOR = new C445510HSg(GrouponBottomTagItem.class);

        @SerializedName("type")
        public Integer a;

        @SerializedName("text_info")
        public GrouponTextStruct b;

        @SerializedName("img_info")
        public UrlModel c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            if (this.a == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.a.intValue());
            }
            parcel.writeParcelable(this.b, i);
            parcel.writeParcelable(this.c, i);
        }

        public GrouponBottomTagItem() {
        }

        public GrouponBottomTagItem(Parcel parcel) {
            Integer numValueOf;
            if (parcel.readByte() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            this.a = numValueOf;
            this.b = (GrouponTextStruct) parcel.readParcelable(GrouponTextStruct.class.getClassLoader());
            this.c = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        }
    }

    public static class GrouponExpressModule implements Parcelable {
        public static final Parcelable.Creator<GrouponExpressModule> CREATOR = new C445510HSg(GrouponExpressModule.class);

        @SerializedName(MiPushMessage.KEY_TITLE)
        public GrouponTextStruct a;

        @SerializedName("sub_title")
        public NearbyTags b;

        @SerializedName("bottom")
        public List<NearbyTags> c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.a, i);
            parcel.writeParcelable(this.b, i);
            parcel.writeTypedList(this.c);
        }

        public GrouponExpressModule() {
        }

        public GrouponExpressModule(Parcel parcel) {
            this.a = (GrouponTextStruct) parcel.readParcelable(GrouponTextStruct.class.getClassLoader());
            this.b = (NearbyTags) parcel.readParcelable(NearbyTags.class.getClassLoader());
            this.c = parcel.createTypedArrayList(NearbyTags.CREATOR);
        }
    }

    public static class GrouponTagStruct implements Parcelable {
        public static final Parcelable.Creator<GrouponTagStruct> CREATOR = new C445510HSg(GrouponTagStruct.class);

        @SerializedName("head_icon")
        public UrlModel a;

        @SerializedName("text")
        public GrouponTextStruct b;

        @SerializedName("click_icon")
        public UrlModel c;

        @SerializedName("click_text")
        public GrouponTextStruct d;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.a, i);
            parcel.writeParcelable(this.b, i);
            parcel.writeParcelable(this.c, i);
            parcel.writeParcelable(this.d, i);
        }

        public GrouponTagStruct() {
        }

        public GrouponTagStruct(Parcel parcel) {
            this.a = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
            this.b = (GrouponTextStruct) parcel.readParcelable(GrouponTextStruct.class.getClassLoader());
            this.c = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
            this.d = (GrouponTextStruct) parcel.readParcelable(GrouponTextStruct.class.getClassLoader());
        }
    }

    /* loaded from: classes14.dex */
    public static class GrouponTextStruct implements Parcelable {
        public static final Parcelable.Creator<GrouponTextStruct> CREATOR = new C445510HSg(GrouponTextStruct.class);

        @SerializedName("text")
        public String a;

        @SerializedName("text_color")
        public String b;

        @SerializedName("text_degree")
        public Double c;

        @SerializedName("is_bold")
        public Boolean d;

        @SerializedName("text_size")
        public Integer e;

        @SerializedName("shadow")
        public Shadow f;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            if (this.c == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeDouble(this.c.doubleValue());
            }
            if (this.d == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeByte(this.d.booleanValue() ? (byte) 1 : (byte) 0);
            }
            if (this.e == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.e.intValue());
            }
            parcel.writeParcelable(this.f, i);
        }

        public GrouponTextStruct() {
        }

        public GrouponTextStruct(Parcel parcel) {
            boolean z;
            this.a = parcel.readString();
            this.b = parcel.readString();
            if (parcel.readByte() == 0) {
                this.c = null;
            } else {
                this.c = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readByte() == 0) {
                this.d = null;
            } else {
                if (parcel.readByte() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.d = Boolean.valueOf(z);
            }
            if (parcel.readByte() == 0) {
                this.e = null;
            } else {
                this.e = Integer.valueOf(parcel.readInt());
            }
            this.f = (Shadow) parcel.readParcelable(Shadow.class.getClassLoader());
        }
    }

    /* loaded from: classes14.dex */
    public static class Shadow implements Parcelable {
        public static final Parcelable.Creator<Shadow> CREATOR = new C445510HSg(Shadow.class);

        @SerializedName("radius")
        public Float a;

        @SerializedName("dx")
        public Float b;

        @SerializedName("dy")
        public Float c;

        @SerializedName("color")
        public String d;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            if (this.a == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeFloat(this.a.floatValue());
            }
            if (this.b == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeFloat(this.b.floatValue());
            }
            if (this.c == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeFloat(this.c.floatValue());
            }
            parcel.writeString(this.d);
        }

        public Shadow() {
        }

        public Shadow(Parcel parcel) {
            if (parcel.readByte() == 0) {
                this.a = null;
            } else {
                this.a = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readByte() == 0) {
                this.b = null;
            } else {
                this.b = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readByte() == 0) {
                this.c = null;
            } else {
                this.c = Float.valueOf(parcel.readFloat());
            }
            this.d = parcel.readString();
        }
    }

    public List<NearbyTags> getNearbyTags() {
        return this.nearbyTags;
    }

    public boolean isNearbyItemCacheDisable() {
        return this.nearbyItemCacheDisable;
    }

    public static class NearbyTags implements Parcelable {
        public static final Parcelable.Creator<NearbyTags> CREATOR = new C445510HSg(NearbyTags.class);

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String a;

        @SerializedName("style")
        public int b;

        @SerializedName("first_tag")
        public GrouponTagStruct c;

        @SerializedName("split_url")
        public UrlModel d;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public GrouponTagStruct e;

        @SerializedName("bg_color")
        public String f;

        @SerializedName("bg_degree")
        public Double g;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.c, i);
            parcel.writeParcelable(this.d, i);
            parcel.writeParcelable(this.e, i);
            parcel.writeString(this.f);
            if (this.g == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeDouble(this.g.doubleValue());
            }
        }

        public NearbyTags() {
            this.a = "";
        }

        public NearbyTags(Parcel parcel) {
            Double dValueOf;
            this.a = "";
            this.a = parcel.readString();
            this.b = parcel.readInt();
            this.c = (GrouponTagStruct) parcel.readParcelable(GrouponTagStruct.class.getClassLoader());
            this.d = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
            this.e = (GrouponTagStruct) parcel.readParcelable(GrouponTagStruct.class.getClassLoader());
            this.f = parcel.readString();
            if (parcel.readByte() == 0) {
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            this.g = dValueOf;
        }
    }

    public NearbyVideoAttribute() {
        this.enableFeedDualPlay = true;
    }

    public NearbyVideoAttribute(Parcel parcel) {
        Integer numValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        this.enableFeedDualPlay = true;
        this.isLocalLifeVideo = parcel.readInt();
        this.hasSpuService = parcel.readInt();
        this.snackbar = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.titleLimitLine = numValueOf;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableFeedDualPlay = z;
        this.nearbyTags = parcel.createTypedArrayList(NearbyTags.CREATOR);
        this.grouponBottomTag = (NearbyTags) parcel.readParcelable(NearbyTags.class.getClassLoader());
        this.grouponBottomTagList = parcel.createTypedArrayList(GrouponBottomTag.CREATOR);
        this.grouponBottomRightTag = (NearbyTags) parcel.readParcelable(NearbyTags.class.getClassLoader());
        this.grouponExpressModule = (GrouponExpressModule) parcel.readParcelable(GrouponExpressModule.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isGuideAweme = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.hasAdTag = z3;
        this.nearbyItemCacheDisable = parcel.readByte() != 0;
        this.openType = parcel.readInt();
        this.isLocalLifeExtVideo = parcel.readInt();
    }
}
