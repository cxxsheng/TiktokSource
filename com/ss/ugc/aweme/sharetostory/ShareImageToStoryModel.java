package com.ss.ugc.aweme.sharetostory;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.canvas.Canvas;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import com.ss.ugc.aweme.sticker.MentionStickerConfig;
import com.ss.ugc.aweme.sticker.PoiStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ShareImageToStoryModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShareImageToStoryModel> CREATOR = new Parcelable.Creator<ShareImageToStoryModel>() { // from class: X.0L7u
        @Override // android.os.Parcelable.Creator
        public final ShareImageToStoryModel[] newArray(int i) {
            return new ShareImageToStoryModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShareImageToStoryModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Boolean boolValueOf;
            Float fValueOf;
            Float fValueOf2;
            Float fValueOf3;
            boolean z3;
            Boolean boolValueOf2;
            boolean z4;
            Boolean boolValueOf3;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            LandingStrategy landingStrategy = (LandingStrategy) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader()));
            }
            Anchor anchor = (Anchor) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf2 = null;
            } else {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            int i5 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList2.add(parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                fValueOf3 = null;
            } else {
                fValueOf3 = Float.valueOf(parcel.readFloat());
            }
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            Activity activity = (Activity) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            Music music = (Music) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            BizData bizData = (BizData) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            Canvas canvas = (Canvas) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf2 = Boolean.valueOf(z3);
            }
            String string18 = parcel.readString();
            int i7 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList3.add(parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader()));
            }
            int i9 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i9);
            for (int i10 = 0; i10 != i9; i10++) {
                arrayList4.add(parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader()));
            }
            String string19 = parcel.readString();
            int i11 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList5.add(parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf3 = Boolean.valueOf(z4);
            }
            StoryContentModel storyContentModel = (StoryContentModel) parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader());
            String string20 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            int i13 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList6.add(parcel.readParcelable(ShareImageToStoryModel.class.getClassLoader()));
            }
            return new ShareImageToStoryModel(arrayListCreateStringArrayList, string, string2, string3, z, linkedHashMap, landingStrategy, arrayListCreateStringArrayList2, string4, string5, string6, string7, string8, string9, string10, arrayList, anchor, string11, string12, boolValueOf, fValueOf, fValueOf2, arrayList2, fValueOf3, string13, string14, activity, string15, string16, string17, music, bizData, canvas, boolValueOf2, string18, arrayList3, arrayList4, string19, arrayList5, boolValueOf3, storyContentModel, string20, arrayListCreateStringArrayList3, string21, string22, string23, numValueOf, arrayList6);
        }
    };

    @SerializedName("activity")
    public Activity activity;

    @SerializedName("anchor")
    public Anchor anchor;

    @SerializedName("as_story")
    public Boolean asStory;

    @SerializedName("background_image_url_list")
    public List<String> backgroundImageUrlList;

    @SerializedName("bizData")
    public BizData bizdata;

    @SerializedName("canvas")
    public Canvas canvas;

    @SerializedName("commentContent")
    public String commentcontent;

    @SerializedName("commentUserName")
    public String commentusername;

    @SerializedName("content_model")
    public StoryContentModel contentModel;

    @SerializedName("content_source")
    public String contentSource;

    @SerializedName("custom_layout")
    public String customLayout;

    @SerializedName("dynamic_layout")
    public String dynamicLayout;

    @SerializedName("effect_category")
    public String effectCategory;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_panel")
    public String effectPanel;

    @SerializedName("effect_style_index")
    public String effectStyleIndex;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("extra_info")
    public Map<String, String> extraInfo;

    @SerializedName("hash_tag_sticker_configs")
    public List<HashtagStickerConfig> hashTagStickerConfigs;

    @SerializedName("height")
    public Float height;

    @SerializedName("image_index")
    public Integer imageIndex;

    @SerializedName("landing_strategy")
    public LandingStrategy landingStrategy;

    @SerializedName("mention_sticker_configs")
    public List<MentionStickerConfig> mentionStickerConfigs;

    @SerializedName("music")
    public Music music;

    @SerializedName("music_duration")
    public Float musicDuration;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("need_image_icon")
    public Boolean needImageIcon;

    @SerializedName("originUserAvatarUri")
    public String originuseravataruri;

    @SerializedName("originUserAvatarUrl")
    public List<String> originuseravatarurl;

    @SerializedName("poi_sticker_configs")
    public List<PoiStickerConfig> poiStickerConfigs;

    @SerializedName("publish_title")
    public String publishTitle;

    @SerializedName("quick_flash_sticker")
    public List<QuickFlashStickerConfig> quickFlashSticker;

    @SerializedName("related_review_content")
    public String relatedReviewContent;

    @SerializedName("resource_uri")
    public String resourceUri;

    @SerializedName("share_from_key")
    public String shareFromKey;

    @SerializedName("share_from_type")
    public String shareFromType;

    @SerializedName("shoot_enter_from")
    public String shootEnterFrom;

    @SerializedName("show_music_capsule")
    public Boolean showMusicCapsule;

    @SerializedName("sticker_text")
    public String stickerText;

    @SerializedName("text_extra")
    public List<TextExtra> textExtra;

    @SerializedName("text_sticker_configs")
    public List<TextStickerConfig> textStickerConfigs;

    @SerializedName("title1")
    public String title1;

    @SerializedName("title2")
    public String title2;

    @SerializedName("unmodifiable_publish_params")
    public String unmodifiablePublishParams;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("use_gradient_background")
    public boolean useGradientBackground;

    @SerializedName("width")
    public Float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.urlList);
        dest.writeString(this.shareFromKey);
        dest.writeString(this.shareFromType);
        dest.writeString(this.enterFrom);
        dest.writeInt(this.useGradientBackground ? 1 : 0);
        Map<String, String> map = this.extraInfo;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeParcelable(this.landingStrategy, i);
        dest.writeStringList(this.backgroundImageUrlList);
        dest.writeString(this.effectCategory);
        dest.writeString(this.effectId);
        dest.writeString(this.effectPanel);
        dest.writeString(this.effectStyleIndex);
        dest.writeString(this.title1);
        dest.writeString(this.title2);
        dest.writeString(this.musicId);
        List<HashtagStickerConfig> list = this.hashTagStickerConfigs;
        dest.writeInt(list.size());
        Iterator<HashtagStickerConfig> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.anchor, i);
        dest.writeString(this.relatedReviewContent);
        dest.writeString(this.stickerText);
        Boolean bool = this.needImageIcon;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Float f = this.width;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.height;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        List<TextStickerConfig> list2 = this.textStickerConfigs;
        dest.writeInt(list2.size());
        Iterator<TextStickerConfig> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        Float f3 = this.musicDuration;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f3.floatValue());
        }
        dest.writeString(this.resourceUri);
        dest.writeString(this.unmodifiablePublishParams);
        dest.writeParcelable(this.activity, i);
        dest.writeString(this.contentSource);
        dest.writeString(this.enterMethod);
        dest.writeString(this.shootEnterFrom);
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.bizdata, i);
        dest.writeParcelable(this.canvas, i);
        Boolean bool2 = this.showMusicCapsule;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.customLayout);
        List<MentionStickerConfig> list3 = this.mentionStickerConfigs;
        dest.writeInt(list3.size());
        Iterator<MentionStickerConfig> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable(it3.next(), i);
        }
        List<PoiStickerConfig> list4 = this.poiStickerConfigs;
        dest.writeInt(list4.size());
        Iterator<PoiStickerConfig> it4 = list4.iterator();
        while (it4.hasNext()) {
            dest.writeParcelable(it4.next(), i);
        }
        dest.writeString(this.publishTitle);
        List<QuickFlashStickerConfig> list5 = this.quickFlashSticker;
        dest.writeInt(list5.size());
        Iterator<QuickFlashStickerConfig> it5 = list5.iterator();
        while (it5.hasNext()) {
            dest.writeParcelable(it5.next(), i);
        }
        Boolean bool3 = this.asStory;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.contentModel, i);
        dest.writeString(this.dynamicLayout);
        dest.writeStringList(this.originuseravatarurl);
        dest.writeString(this.originuseravataruri);
        dest.writeString(this.commentusername);
        dest.writeString(this.commentcontent);
        Integer num = this.imageIndex;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<TextExtra> list6 = this.textExtra;
        dest.writeInt(list6.size());
        Iterator<TextExtra> it6 = list6.iterator();
        while (it6.hasNext()) {
            dest.writeParcelable(it6.next(), i);
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Anchor getAnchor() {
        return this.anchor;
    }

    public final Boolean getAsStory() {
        return this.asStory;
    }

    public final List<String> getBackgroundImageUrlList() {
        return this.backgroundImageUrlList;
    }

    public final BizData getBizdata() {
        return this.bizdata;
    }

    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final String getCommentcontent() {
        return this.commentcontent;
    }

    public final String getCommentusername() {
        return this.commentusername;
    }

    public final StoryContentModel getContentModel() {
        return this.contentModel;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getCustomLayout() {
        return this.customLayout;
    }

    public final String getDynamicLayout() {
        return this.dynamicLayout;
    }

    public final String getEffectCategory() {
        return this.effectCategory;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectPanel() {
        return this.effectPanel;
    }

    public final String getEffectStyleIndex() {
        return this.effectStyleIndex;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final List<HashtagStickerConfig> getHashTagStickerConfigs() {
        return this.hashTagStickerConfigs;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Integer getImageIndex() {
        return this.imageIndex;
    }

    public final LandingStrategy getLandingStrategy() {
        return this.landingStrategy;
    }

    public final List<MentionStickerConfig> getMentionStickerConfigs() {
        return this.mentionStickerConfigs;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final Float getMusicDuration() {
        return this.musicDuration;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final Boolean getNeedImageIcon() {
        return this.needImageIcon;
    }

    public final String getOriginuseravataruri() {
        return this.originuseravataruri;
    }

    public final List<String> getOriginuseravatarurl() {
        return this.originuseravatarurl;
    }

    public final List<PoiStickerConfig> getPoiStickerConfigs() {
        return this.poiStickerConfigs;
    }

    public final String getPublishTitle() {
        return this.publishTitle;
    }

    public final List<QuickFlashStickerConfig> getQuickFlashSticker() {
        return this.quickFlashSticker;
    }

    public final String getRelatedReviewContent() {
        return this.relatedReviewContent;
    }

    public final String getResourceUri() {
        return this.resourceUri;
    }

    public final String getShareFromKey() {
        return this.shareFromKey;
    }

    public final String getShareFromType() {
        return this.shareFromType;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final Boolean getShowMusicCapsule() {
        return this.showMusicCapsule;
    }

    public final String getStickerText() {
        return this.stickerText;
    }

    public final List<TextExtra> getTextExtra() {
        return this.textExtra;
    }

    public final List<TextStickerConfig> getTextStickerConfigs() {
        return this.textStickerConfigs;
    }

    public final String getTitle1() {
        return this.title1;
    }

    public final String getTitle2() {
        return this.title2;
    }

    public final String getUnmodifiablePublishParams() {
        return this.unmodifiablePublishParams;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final boolean getUseGradientBackground() {
        return this.useGradientBackground;
    }

    public final Float getWidth() {
        return this.width;
    }

    public ShareImageToStoryModel() {
        this(new ArrayList(), "", "", "", false, new LinkedHashMap(), null, new ArrayList(), null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList());
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    public final void setAnchor(Anchor anchor) {
        this.anchor = anchor;
    }

    public final void setAsStory(Boolean bool) {
        this.asStory = bool;
    }

    public final void setBizdata(BizData bizData) {
        this.bizdata = bizData;
    }

    public final void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    public final void setCommentcontent(String str) {
        this.commentcontent = str;
    }

    public final void setCommentusername(String str) {
        this.commentusername = str;
    }

    public final void setContentModel(StoryContentModel storyContentModel) {
        this.contentModel = storyContentModel;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setCustomLayout(String str) {
        this.customLayout = str;
    }

    public final void setDynamicLayout(String str) {
        this.dynamicLayout = str;
    }

    public final void setEffectCategory(String str) {
        this.effectCategory = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectPanel(String str) {
        this.effectPanel = str;
    }

    public final void setEffectStyleIndex(String str) {
        this.effectStyleIndex = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setImageIndex(Integer num) {
        this.imageIndex = num;
    }

    public final void setLandingStrategy(LandingStrategy landingStrategy) {
        this.landingStrategy = landingStrategy;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setMusicDuration(Float f) {
        this.musicDuration = f;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setNeedImageIcon(Boolean bool) {
        this.needImageIcon = bool;
    }

    public final void setOriginuseravataruri(String str) {
        this.originuseravataruri = str;
    }

    public final void setPublishTitle(String str) {
        this.publishTitle = str;
    }

    public final void setRelatedReviewContent(String str) {
        this.relatedReviewContent = str;
    }

    public final void setResourceUri(String str) {
        this.resourceUri = str;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShowMusicCapsule(Boolean bool) {
        this.showMusicCapsule = bool;
    }

    public final void setStickerText(String str) {
        this.stickerText = str;
    }

    public final void setTitle1(String str) {
        this.title1 = str;
    }

    public final void setTitle2(String str) {
        this.title2 = str;
    }

    public final void setUnmodifiablePublishParams(String str) {
        this.unmodifiablePublishParams = str;
    }

    public final void setUseGradientBackground(boolean z) {
        this.useGradientBackground = z;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public final void setBackgroundImageUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.backgroundImageUrlList = list;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setExtraInfo(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraInfo = map;
    }

    public final void setHashTagStickerConfigs(List<HashtagStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hashTagStickerConfigs = list;
    }

    public final void setMentionStickerConfigs(List<MentionStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mentionStickerConfigs = list;
    }

    public final void setOriginuseravatarurl(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.originuseravatarurl = list;
    }

    public final void setPoiStickerConfigs(List<PoiStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.poiStickerConfigs = list;
    }

    public final void setQuickFlashSticker(List<QuickFlashStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.quickFlashSticker = list;
    }

    public final void setShareFromKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shareFromKey = str;
    }

    public final void setShareFromType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shareFromType = str;
    }

    public final void setTextExtra(List<TextExtra> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textExtra = list;
    }

    public final void setTextStickerConfigs(List<TextStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textStickerConfigs = list;
    }

    public final void setUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.urlList = list;
    }

    public ShareImageToStoryModel(List<String> urlList, String shareFromKey, String shareFromType, String enterFrom, boolean z, Map<String, String> extraInfo, LandingStrategy landingStrategy, List<String> backgroundImageUrlList, String str, String str2, String str3, String str4, String str5, String str6, String str7, List<HashtagStickerConfig> hashTagStickerConfigs, Anchor anchor, String str8, String str9, Boolean bool, Float f, Float f2, List<TextStickerConfig> textStickerConfigs, Float f3, String str10, String str11, Activity activity, String str12, String str13, String str14, Music music, BizData bizData, Canvas canvas, Boolean bool2, String str15, List<MentionStickerConfig> mentionStickerConfigs, List<PoiStickerConfig> poiStickerConfigs, String str16, List<QuickFlashStickerConfig> quickFlashSticker, Boolean bool3, StoryContentModel storyContentModel, String str17, List<String> originuseravatarurl, String str18, String str19, String str20, Integer num, List<TextExtra> textExtra) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(shareFromKey, "shareFromKey");
        Intrinsics.checkNotNullParameter(shareFromType, "shareFromType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(backgroundImageUrlList, "backgroundImageUrlList");
        Intrinsics.checkNotNullParameter(hashTagStickerConfigs, "hashTagStickerConfigs");
        Intrinsics.checkNotNullParameter(textStickerConfigs, "textStickerConfigs");
        Intrinsics.checkNotNullParameter(mentionStickerConfigs, "mentionStickerConfigs");
        Intrinsics.checkNotNullParameter(poiStickerConfigs, "poiStickerConfigs");
        Intrinsics.checkNotNullParameter(quickFlashSticker, "quickFlashSticker");
        Intrinsics.checkNotNullParameter(originuseravatarurl, "originuseravatarurl");
        Intrinsics.checkNotNullParameter(textExtra, "textExtra");
        this.urlList = urlList;
        this.shareFromKey = shareFromKey;
        this.shareFromType = shareFromType;
        this.enterFrom = enterFrom;
        this.useGradientBackground = z;
        this.extraInfo = extraInfo;
        this.landingStrategy = landingStrategy;
        this.backgroundImageUrlList = backgroundImageUrlList;
        this.effectCategory = str;
        this.effectId = str2;
        this.effectPanel = str3;
        this.effectStyleIndex = str4;
        this.title1 = str5;
        this.title2 = str6;
        this.musicId = str7;
        this.hashTagStickerConfigs = hashTagStickerConfigs;
        this.anchor = anchor;
        this.relatedReviewContent = str8;
        this.stickerText = str9;
        this.needImageIcon = bool;
        this.width = f;
        this.height = f2;
        this.textStickerConfigs = textStickerConfigs;
        this.musicDuration = f3;
        this.resourceUri = str10;
        this.unmodifiablePublishParams = str11;
        this.activity = activity;
        this.contentSource = str12;
        this.enterMethod = str13;
        this.shootEnterFrom = str14;
        this.music = music;
        this.bizdata = bizData;
        this.canvas = canvas;
        this.showMusicCapsule = bool2;
        this.customLayout = str15;
        this.mentionStickerConfigs = mentionStickerConfigs;
        this.poiStickerConfigs = poiStickerConfigs;
        this.publishTitle = str16;
        this.quickFlashSticker = quickFlashSticker;
        this.asStory = bool3;
        this.contentModel = storyContentModel;
        this.dynamicLayout = str17;
        this.originuseravatarurl = originuseravatarurl;
        this.originuseravataruri = str18;
        this.commentusername = str19;
        this.commentcontent = str20;
        this.imageIndex = num;
        this.textExtra = textExtra;
    }
}
