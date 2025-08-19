package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes15.dex */
public final class NormalAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<NormalAnchorInfo> CREATOR = new C445510HSg(NormalAnchorInfo.class);

    @SerializedName("anchor_card_name")
    public String anchorCardName;

    @SerializedName("anchor_status")
    public AnchorStatus anchorStatus;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("ecom_mini_detail_aweme")
    public Aweme miniDetailAweme;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_tag")
    public String titleTag;

    @SerializedName("track_info")
    public TrackInfo trackInfo;

    @SerializedName("ui_info")
    public UiInfo uiInfo;

    @SerializedName("ui_strong_info")
    public UiStrongInfo uiStrongInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.titleTag);
        parcel.writeString(this.openUrl);
        parcel.writeParcelable(this.anchorStatus, i);
        parcel.writeString(this.anchorCardName);
        parcel.writeParcelable(this.uiInfo, i);
        parcel.writeParcelable(this.uiStrongInfo, i);
        parcel.writeParcelable(this.trackInfo, i);
        parcel.writeParcelable(this.extra, i);
        parcel.writeParcelable(this.miniDetailAweme, i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Align implements Serializable, Parcelable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Align[] $VALUES;

        @SerializedName("baseline")
        public static final Align BASELINE;

        @SerializedName("center")
        public static final Align CENTER;
        public static final Parcelable.Creator<Align> CREATOR = new C445510HSg(Align.class);

        @SerializedName("right")
        public static final Align RIGHT;

        @SerializedName("top")
        public static final Align TOP;
        public final String value;

        public Align(Parcel parcel) {
            this.value = parcel.readString();
        }

        public static EnumEntries<Align> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.value);
        }

        public final String getValue() {
            return this.value;
        }

        public static Align[] values() {
            return (Align[]) $VALUES.clone();
        }

        static {
            Align align = new Align("BASELINE", 0, "baseline");
            BASELINE = align;
            Align align2 = new Align("TOP", 1, "top");
            TOP = align2;
            Align align3 = new Align("CENTER", 2, "center");
            CENTER = align3;
            Align align4 = new Align("RIGHT", 3, "right");
            RIGHT = align4;
            Align[] alignArr = {align, align2, align3, align4};
            $VALUES = alignArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alignArr);
        }

        public static Align valueOf(String str) {
            return (Align) Enum.valueOf(Align.class, str);
        }

        public Align(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* loaded from: classes54.dex */
    public static final class AnchorStatus implements Serializable, Parcelable {
        public static final Parcelable.Creator<AnchorStatus> CREATOR = new C445510HSg(AnchorStatus.class);

        @SerializedName("is_normal_jump")
        public Integer isNormalJump;

        @SerializedName("is_normal_track")
        public Integer isNormalTrack;

        @SerializedName("is_normal_ui")
        public Integer isNormalUI;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            if (this.isNormalUI == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.isNormalUI.intValue());
            }
            if (this.isNormalTrack == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.isNormalTrack.intValue());
            }
            if (this.isNormalJump == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.isNormalJump.intValue());
            }
        }

        public AnchorStatus() {
        }

        public final Integer isNormalJump() {
            return this.isNormalJump;
        }

        public final Integer isNormalTrack() {
            return this.isNormalTrack;
        }

        public final Integer isNormalUI() {
            return this.isNormalUI;
        }

        public final void setNormalJump(Integer num) {
            this.isNormalJump = num;
        }

        public final void setNormalTrack(Integer num) {
            this.isNormalTrack = num;
        }

        public final void setNormalUI(Integer num) {
            this.isNormalUI = num;
        }

        public AnchorStatus(Parcel parcel) {
            if (parcel.readByte() == 0) {
                this.isNormalUI = null;
            } else {
                this.isNormalUI = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readByte() == 0) {
                this.isNormalTrack = null;
            } else {
                this.isNormalTrack = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readByte() == 0) {
                this.isNormalJump = null;
            } else {
                this.isNormalJump = Integer.valueOf(parcel.readInt());
            }
        }
    }

    public static final class Component implements Serializable, Parcelable {
        public static final Parcelable.Creator<Component> CREATOR = new C445510HSg(Component.class);

        @SerializedName("component_type")
        public ComponentType componentType;

        @SerializedName("component_ui_info")
        public ComponentUiInfo componentUiInfo;

        @SerializedName("icon_url")
        public UrlModel iconUrl;

        @SerializedName("text")
        public String text;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.componentType, i);
            parcel.writeParcelable(this.iconUrl, i);
            parcel.writeString(this.text);
            parcel.writeParcelable(this.componentUiInfo, i);
        }

        public final ComponentType getComponentType() {
            return this.componentType;
        }

        public final ComponentUiInfo getComponentUiInfo() {
            return this.componentUiInfo;
        }

        public final UrlModel getIconUrl() {
            return this.iconUrl;
        }

        public final String getText() {
            return this.text;
        }

        public Component() {
            this.text = "";
        }

        public final void setComponentType(ComponentType componentType) {
            this.componentType = componentType;
        }

        public final void setComponentUiInfo(ComponentUiInfo componentUiInfo) {
            this.componentUiInfo = componentUiInfo;
        }

        public final void setIconUrl(UrlModel urlModel) {
            this.iconUrl = urlModel;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public Component(Parcel parcel) {
            this.text = "";
            this.componentType = (ComponentType) parcel.readParcelable(ComponentType.class.getClassLoader());
            this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
            this.text = parcel.readString();
            this.componentUiInfo = (ComponentUiInfo) parcel.readParcelable(ComponentUiInfo.class.getClassLoader());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ComponentType implements Serializable, Parcelable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ComponentType[] $VALUES;

        @SerializedName("4")
        public static final ComponentType ARROW;
        public static final Parcelable.Creator<ComponentType> CREATOR = new C445510HSg(ComponentType.class);

        @SerializedName(ProfileManager.VERSION)
        public static final ComponentType ICON;

        @SerializedName("5")
        public static final ComponentType SPLIT;

        @SerializedName("3")
        public static final ComponentType TAG;

        @SerializedName("2")
        public static final ComponentType TEXT;
        public final int value;

        public ComponentType(Parcel parcel) {
            this.value = parcel.readInt();
        }

        public static EnumEntries<ComponentType> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.value);
        }

        public final int getValue() {
            return this.value;
        }

        public static ComponentType[] values() {
            return (ComponentType[]) $VALUES.clone();
        }

        static {
            ComponentType componentType = new ComponentType("ICON", 0, 1);
            ICON = componentType;
            ComponentType componentType2 = new ComponentType("TEXT", 1, 2);
            TEXT = componentType2;
            ComponentType componentType3 = new ComponentType("TAG", 2, 3);
            TAG = componentType3;
            ComponentType componentType4 = new ComponentType("ARROW", 3, 4);
            ARROW = componentType4;
            ComponentType componentType5 = new ComponentType("SPLIT", 4, 5);
            SPLIT = componentType5;
            ComponentType[] componentTypeArr = {componentType, componentType2, componentType3, componentType4, componentType5};
            $VALUES = componentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(componentTypeArr);
        }

        public static ComponentType valueOf(String str) {
            return (ComponentType) Enum.valueOf(ComponentType.class, str);
        }

        public ComponentType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static final class ComponentUiInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<ComponentUiInfo> CREATOR = new C445510HSg(ComponentUiInfo.class);

        @SerializedName("align")
        public Align align;

        @SerializedName("color")
        public String fontColor;

        @SerializedName("color_dark")
        public String fontColorDark;

        @SerializedName("font_size")
        public int fontSize;

        @SerializedName("font_weight")
        public int fontWeight;

        @SerializedName("has_tail")
        public int hasTail;

        @SerializedName("height")
        public int height;

        @SerializedName("icon_size")
        public int iconSize;

        @SerializedName("left_margin")
        public int leftMargin;

        @SerializedName("radius")
        public int radius;

        @SerializedName("right_margin")
        public int rightMargin;

        @SerializedName("tag_background_color")
        public String tagBackgroundColor;

        @SerializedName("tag_background_color_dark")
        public String tagBackgroundColorDark;

        @SerializedName("top_margin")
        public int topMargin;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.height);
            parcel.writeInt(this.radius);
            parcel.writeInt(this.iconSize);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeString(this.fontColor);
            parcel.writeString(this.fontColorDark);
            parcel.writeInt(this.fontSize);
            parcel.writeInt(this.fontWeight);
            parcel.writeString(this.tagBackgroundColor);
            parcel.writeString(this.tagBackgroundColorDark);
            parcel.writeInt(this.hasTail);
            parcel.writeParcelable(this.align, i);
        }

        public ComponentUiInfo() {
        }

        public final Align getAlign() {
            return this.align;
        }

        public final String getFontColor() {
            return this.fontColor;
        }

        public final String getFontColorDark() {
            return this.fontColorDark;
        }

        public final int getFontSize() {
            return this.fontSize;
        }

        public final int getFontWeight() {
            return this.fontWeight;
        }

        public final int getHasTail() {
            return this.hasTail;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getIconSize() {
            return this.iconSize;
        }

        public final int getLeftMargin() {
            return this.leftMargin;
        }

        public final int getRadius() {
            return this.radius;
        }

        public final int getRightMargin() {
            return this.rightMargin;
        }

        public final String getTagBackgroundColor() {
            return this.tagBackgroundColor;
        }

        public final String getTagBackgroundColorDark() {
            return this.tagBackgroundColorDark;
        }

        public final int getTopMargin() {
            return this.topMargin;
        }

        public final void setAlign(Align align) {
            this.align = align;
        }

        public final void setFontColor(String str) {
            this.fontColor = str;
        }

        public final void setFontColorDark(String str) {
            this.fontColorDark = str;
        }

        public final void setFontSize(int i) {
            this.fontSize = i;
        }

        public final void setFontWeight(int i) {
            this.fontWeight = i;
        }

        public final void setHasTail(int i) {
            this.hasTail = i;
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setIconSize(int i) {
            this.iconSize = i;
        }

        public final void setLeftMargin(int i) {
            this.leftMargin = i;
        }

        public final void setRadius(int i) {
            this.radius = i;
        }

        public final void setRightMargin(int i) {
            this.rightMargin = i;
        }

        public final void setTagBackgroundColor(String str) {
            this.tagBackgroundColor = str;
        }

        public final void setTagBackgroundColorDark(String str) {
            this.tagBackgroundColorDark = str;
        }

        public final void setTopMargin(int i) {
            this.topMargin = i;
        }

        public ComponentUiInfo(Parcel parcel) {
            this.height = parcel.readInt();
            this.radius = parcel.readInt();
            this.iconSize = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.fontColor = parcel.readString();
            this.fontColorDark = parcel.readString();
            this.fontSize = parcel.readInt();
            this.fontWeight = parcel.readInt();
            this.tagBackgroundColor = parcel.readString();
            this.tagBackgroundColorDark = parcel.readString();
            this.hasTail = parcel.readInt();
            this.align = (Align) parcel.readParcelable(Align.class.getClassLoader());
        }
    }

    public static final class Extra implements Serializable, Parcelable {
        public static final Parcelable.Creator<Extra> CREATOR = new C445510HSg(Extra.class);

        @SerializedName("jump_inner")
        public boolean clickJumpToInner;

        @SerializedName("has_delivery_product")
        public Boolean hasDeliveryProduct;

        @SerializedName("is_poi_normal_style")
        public Integer isPoiNormalStyle;

        @SerializedName("open_product_id")
        public String openProductId;

        @SerializedName("poi_id")
        public String poiId;

        @SerializedName("schema")
        public String schema;

        @SerializedName("search_params")
        public SearchParams searchParams;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            if (this.hasDeliveryProduct == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeByte(this.hasDeliveryProduct.booleanValue() ? (byte) 1 : (byte) 0);
            }
            if (this.isPoiNormalStyle == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.isPoiNormalStyle.intValue());
            }
            parcel.writeString(this.poiId);
            parcel.writeString(this.schema);
            parcel.writeParcelable(this.searchParams, i);
            parcel.writeString(this.openProductId);
            parcel.writeByte(this.clickJumpToInner ? (byte) 1 : (byte) 0);
        }

        public final boolean getClickJumpToInner() {
            return this.clickJumpToInner;
        }

        public final Boolean getHasDeliveryProduct() {
            return this.hasDeliveryProduct;
        }

        public final String getOpenProductId() {
            return this.openProductId;
        }

        public final String getPoiId() {
            return this.poiId;
        }

        public final String getSchema() {
            return this.schema;
        }

        public final SearchParams getSearchParams() {
            return this.searchParams;
        }

        public final Integer isPoiNormalStyle() {
            return this.isPoiNormalStyle;
        }

        public Extra() {
            this.isPoiNormalStyle = 0;
        }

        public final void setClickJumpToInner(boolean z) {
            this.clickJumpToInner = z;
        }

        public final void setHasDeliveryProduct(Boolean bool) {
            this.hasDeliveryProduct = bool;
        }

        public final void setOpenProductId(String str) {
            this.openProductId = str;
        }

        public final void setPoiId(String str) {
            this.poiId = str;
        }

        public final void setPoiNormalStyle(Integer num) {
            this.isPoiNormalStyle = num;
        }

        public final void setSchema(String str) {
            this.schema = str;
        }

        public final void setSearchParams(SearchParams searchParams) {
            this.searchParams = searchParams;
        }

        public Extra(Parcel parcel) {
            boolean z;
            this.isPoiNormalStyle = 0;
            if (parcel.readByte() == 0) {
                this.hasDeliveryProduct = null;
            } else {
                if (parcel.readByte() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.hasDeliveryProduct = Boolean.valueOf(z);
            }
            if (parcel.readByte() == 0) {
                this.isPoiNormalStyle = null;
            } else {
                this.isPoiNormalStyle = Integer.valueOf(parcel.readInt());
            }
            this.poiId = parcel.readString();
            this.schema = parcel.readString();
            this.searchParams = (SearchParams) parcel.readParcelable(SearchParams.class.getClassLoader());
            this.openProductId = parcel.readString();
            this.clickJumpToInner = parcel.readByte() != 0;
        }
    }

    public static final class LabelInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<LabelInfo> CREATOR = new C445510HSg(LabelInfo.class);

        @SerializedName("component_ui_info")
        public ComponentUiInfo componentUiInfo;

        @SerializedName("components")
        public ArrayList<Component> components;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.componentUiInfo, i);
            parcel.writeList(this.components);
        }

        public LabelInfo() {
        }

        public final ComponentUiInfo getComponentUiInfo() {
            return this.componentUiInfo;
        }

        public final ArrayList<Component> getComponents() {
            return this.components;
        }

        public final void setComponentUiInfo(ComponentUiInfo componentUiInfo) {
            this.componentUiInfo = componentUiInfo;
        }

        public final void setComponents(ArrayList<Component> arrayList) {
            this.components = arrayList;
        }

        public LabelInfo(Parcel parcel) {
            this.componentUiInfo = (ComponentUiInfo) parcel.readParcelable(ComponentUiInfo.class.getClassLoader());
            this.components = parcel.readArrayList(LabelInfo.class.getClassLoader());
        }
    }

    /* loaded from: classes52.dex */
    public static final class SearchParams implements Serializable, Parcelable {
        public static final Parcelable.Creator<SearchParams> CREATOR = new C445510HSg(SearchParams.class);

        @SerializedName("search_id")
        public String searchId;

        @SerializedName("search_result_id")
        public String searchResultId;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.searchId);
            parcel.writeString(this.searchResultId);
        }

        public SearchParams() {
        }

        public final String getSearchId() {
            return this.searchId;
        }

        public final String getSearchResultId() {
            return this.searchResultId;
        }

        public final void setSearchId(String str) {
            this.searchId = str;
        }

        public final void setSearchResultId(String str) {
            this.searchResultId = str;
        }

        public SearchParams(Parcel parcel) {
            this.searchId = parcel.readString();
            this.searchResultId = parcel.readString();
        }
    }

    public static final class StrongButtonInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<StrongButtonInfo> CREATOR = new C445510HSg(StrongButtonInfo.class);

        @SerializedName("button_text")
        public String buttonText;

        @SerializedName("open_url")
        public String openUrl;

        @SerializedName("track_info")
        public TrackInfo trackInfo;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.openUrl);
            parcel.writeString(this.buttonText);
            parcel.writeParcelable(this.trackInfo, i);
        }

        public final String getButtonText() {
            return this.buttonText;
        }

        public final String getOpenUrl() {
            return this.openUrl;
        }

        public final TrackInfo getTrackInfo() {
            return this.trackInfo;
        }

        public StrongButtonInfo() {
            this.openUrl = "";
            this.buttonText = "";
        }

        public final void setButtonText(String str) {
            this.buttonText = str;
        }

        public final void setOpenUrl(String str) {
            this.openUrl = str;
        }

        public final void setTrackInfo(TrackInfo trackInfo) {
            this.trackInfo = trackInfo;
        }

        public StrongButtonInfo(Parcel parcel) {
            this.openUrl = "";
            this.buttonText = "";
            this.openUrl = parcel.readString();
            this.buttonText = parcel.readString();
            this.trackInfo = (TrackInfo) parcel.readParcelable(TrackInfo.class.getClassLoader());
        }
    }

    public static final class TrackEventInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<TrackEventInfo> CREATOR = new C445510HSg(TrackEventInfo.class);

        @SerializedName("track_dict")
        public HashMap<String, Object> trackDict;

        @SerializedName("track_name")
        public String trackName;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.trackName);
            parcel.writeMap(this.trackDict);
        }

        public final HashMap<String, Object> getTrackDict() {
            return this.trackDict;
        }

        public final String getTrackName() {
            return this.trackName;
        }

        public TrackEventInfo() {
            this.trackName = "";
        }

        public final void setTrackDict(HashMap<String, Object> map) {
            this.trackDict = map;
        }

        public final void setTrackName(String str) {
            this.trackName = str;
        }

        public TrackEventInfo(Parcel parcel) {
            this.trackName = "";
            this.trackName = parcel.readString();
            this.trackDict = parcel.readHashMap(TrackEventInfo.class.getClassLoader());
        }
    }

    public static final class TrackInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<TrackInfo> CREATOR = new C445510HSg(TrackInfo.class);

        @SerializedName("btm")
        public String btm;

        @SerializedName("track_click_info")
        public TrackEventInfo[] clickEventInfo;

        @SerializedName("track_show_info")
        public TrackEventInfo[] showEventInfo;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.btm);
            parcel.writeTypedArray(this.clickEventInfo, i);
            parcel.writeTypedArray(this.showEventInfo, i);
        }

        public TrackInfo() {
        }

        public final String getBtm() {
            return this.btm;
        }

        public final TrackEventInfo[] getClickEventInfo() {
            return this.clickEventInfo;
        }

        public final TrackEventInfo[] getShowEventInfo() {
            return this.showEventInfo;
        }

        public final void setBtm(String str) {
            this.btm = str;
        }

        public final void setClickEventInfo(TrackEventInfo[] trackEventInfoArr) {
            this.clickEventInfo = trackEventInfoArr;
        }

        public final void setShowEventInfo(TrackEventInfo[] trackEventInfoArr) {
            this.showEventInfo = trackEventInfoArr;
        }

        public TrackInfo(Parcel parcel) {
            this.btm = parcel.readString();
            Parcelable.Creator<TrackEventInfo> creator = TrackEventInfo.CREATOR;
            this.clickEventInfo = (TrackEventInfo[]) parcel.createTypedArray(creator);
            this.showEventInfo = (TrackEventInfo[]) parcel.createTypedArray(creator);
        }
    }

    public static final class UiInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<UiInfo> CREATOR = new C445510HSg(UiInfo.class);

        @SerializedName("container_view_background_color")
        public String containerViewBackgroundColor;

        @SerializedName("mark_corner_radius")
        public int markCornerRadius;

        @SerializedName("mark_label_text_color")
        public String markLabelTextColor;

        @SerializedName("mark_left_margin")
        public int markLeftMargin;

        @SerializedName("separate_line_background_color")
        public String separateLineBackgroundColor;

        @SerializedName("space_between_tag_and_loc_label")
        public int spaceBetweenTagAndLocLabel;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.markCornerRadius);
            parcel.writeInt(this.markLeftMargin);
            parcel.writeString(this.markLabelTextColor);
            parcel.writeString(this.containerViewBackgroundColor);
            parcel.writeString(this.separateLineBackgroundColor);
            parcel.writeInt(this.spaceBetweenTagAndLocLabel);
        }

        public final String getContainerViewBackgroundColor() {
            return this.containerViewBackgroundColor;
        }

        public final int getMarkCornerRadius() {
            return this.markCornerRadius;
        }

        public final String getMarkLabelTextColor() {
            return this.markLabelTextColor;
        }

        public final int getMarkLeftMargin() {
            return this.markLeftMargin;
        }

        public final String getSeparateLineBackgroundColor() {
            return this.separateLineBackgroundColor;
        }

        public final int getSpaceBetweenTagAndLocLabel() {
            return this.spaceBetweenTagAndLocLabel;
        }

        public UiInfo() {
            this.markCornerRadius = 2;
            this.markLabelTextColor = "";
            this.containerViewBackgroundColor = "";
            this.separateLineBackgroundColor = "";
        }

        public final void setContainerViewBackgroundColor(String str) {
            this.containerViewBackgroundColor = str;
        }

        public final void setMarkCornerRadius(int i) {
            this.markCornerRadius = i;
        }

        public final void setMarkLabelTextColor(String str) {
            this.markLabelTextColor = str;
        }

        public final void setMarkLeftMargin(int i) {
            this.markLeftMargin = i;
        }

        public final void setSeparateLineBackgroundColor(String str) {
            this.separateLineBackgroundColor = str;
        }

        public final void setSpaceBetweenTagAndLocLabel(int i) {
            this.spaceBetweenTagAndLocLabel = i;
        }

        public UiInfo(Parcel parcel) {
            this.markCornerRadius = 2;
            this.markLabelTextColor = "";
            this.containerViewBackgroundColor = "";
            this.separateLineBackgroundColor = "";
            this.markCornerRadius = parcel.readInt();
            this.markLeftMargin = parcel.readInt();
            this.markLabelTextColor = parcel.readString();
            this.containerViewBackgroundColor = parcel.readString();
            this.separateLineBackgroundColor = parcel.readString();
            this.spaceBetweenTagAndLocLabel = parcel.readInt();
        }
    }

    public static final class UiStrongInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<UiStrongInfo> CREATOR = new C445510HSg(UiStrongInfo.class);

        @SerializedName("component_ui_info")
        public ComponentUiInfo componentUiInfo;

        @SerializedName("label_array")
        public ArrayList<LabelInfo> labelArray;

        @SerializedName("right_button_first")
        public StrongButtonInfo rightButtonFirst;

        @SerializedName("right_button_second")
        public StrongButtonInfo rightButtonSecond;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.componentUiInfo, i);
            parcel.writeList(this.labelArray);
            parcel.writeParcelable(this.rightButtonFirst, i);
            parcel.writeParcelable(this.rightButtonSecond, i);
        }

        public UiStrongInfo() {
        }

        public final ComponentUiInfo getComponentUiInfo() {
            return this.componentUiInfo;
        }

        public final ArrayList<LabelInfo> getLabelArray() {
            return this.labelArray;
        }

        public final StrongButtonInfo getRightButtonFirst() {
            return this.rightButtonFirst;
        }

        public final StrongButtonInfo getRightButtonSecond() {
            return this.rightButtonSecond;
        }

        public final void setComponentUiInfo(ComponentUiInfo componentUiInfo) {
            this.componentUiInfo = componentUiInfo;
        }

        public final void setLabelArray(ArrayList<LabelInfo> arrayList) {
            this.labelArray = arrayList;
        }

        public final void setRightButtonFirst(StrongButtonInfo strongButtonInfo) {
            this.rightButtonFirst = strongButtonInfo;
        }

        public final void setRightButtonSecond(StrongButtonInfo strongButtonInfo) {
            this.rightButtonSecond = strongButtonInfo;
        }

        public UiStrongInfo(Parcel parcel) {
            this.componentUiInfo = (ComponentUiInfo) parcel.readParcelable(ComponentUiInfo.class.getClassLoader());
            this.labelArray = parcel.readArrayList(UiStrongInfo.class.getClassLoader());
            this.rightButtonFirst = (StrongButtonInfo) parcel.readParcelable(StrongButtonInfo.class.getClassLoader());
            this.rightButtonSecond = (StrongButtonInfo) parcel.readParcelable(StrongButtonInfo.class.getClassLoader());
        }
    }

    public final String getAnchorCardName() {
        return this.anchorCardName;
    }

    public final AnchorStatus getAnchorStatus() {
        return this.anchorStatus;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final Aweme getMiniDetailAweme() {
        return this.miniDetailAweme;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleTag() {
        return this.titleTag;
    }

    public final TrackInfo getTrackInfo() {
        return this.trackInfo;
    }

    public final UiInfo getUiInfo() {
        return this.uiInfo;
    }

    public final UiStrongInfo getUiStrongInfo() {
        return this.uiStrongInfo;
    }

    public NormalAnchorInfo() {
        this.title = "";
        this.titleTag = "";
        this.openUrl = "";
        this.anchorCardName = "";
    }

    public final void setAnchorCardName(String str) {
        this.anchorCardName = str;
    }

    public final void setAnchorStatus(AnchorStatus anchorStatus) {
        this.anchorStatus = anchorStatus;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setMiniDetailAweme(Aweme aweme) {
        this.miniDetailAweme = aweme;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleTag(String str) {
        this.titleTag = str;
    }

    public final void setTrackInfo(TrackInfo trackInfo) {
        this.trackInfo = trackInfo;
    }

    public final void setUiInfo(UiInfo uiInfo) {
        this.uiInfo = uiInfo;
    }

    public final void setUiStrongInfo(UiStrongInfo uiStrongInfo) {
        this.uiStrongInfo = uiStrongInfo;
    }

    public NormalAnchorInfo(Parcel parcel) {
        this.title = "";
        this.titleTag = "";
        this.openUrl = "";
        this.anchorCardName = "";
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.titleTag = parcel.readString();
        this.openUrl = parcel.readString();
        this.anchorStatus = (AnchorStatus) parcel.readParcelable(AnchorStatus.class.getClassLoader());
        this.anchorCardName = parcel.readString();
        this.uiInfo = (UiInfo) parcel.readParcelable(UiInfo.class.getClassLoader());
        this.uiStrongInfo = (UiStrongInfo) parcel.readParcelable(UiStrongInfo.class.getClassLoader());
        this.trackInfo = (TrackInfo) parcel.readParcelable(TrackInfo.class.getClassLoader());
        this.extra = (Extra) parcel.readParcelable(Extra.class.getClassLoader());
        this.miniDetailAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
    }
}
