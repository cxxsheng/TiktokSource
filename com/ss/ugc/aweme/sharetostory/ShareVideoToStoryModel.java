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
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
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
public class ShareVideoToStoryModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShareVideoToStoryModel> CREATOR = new Parcelable.Creator<ShareVideoToStoryModel>() { // from class: X.0L7t
        @Override // android.os.Parcelable.Creator
        public final ShareVideoToStoryModel[] newArray(int i) {
            return new ShareVideoToStoryModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShareVideoToStoryModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Float fValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            boolean z4;
            Boolean boolValueOf4;
            Integer numValueOf;
            Boolean boolValueOf5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            boolean z5 = true;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            LandingStrategy landingStrategy = (LandingStrategy) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader()));
            }
            Anchor anchor = (Anchor) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            int i5 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList2.add(parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            Activity activity = (Activity) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            Music music = (Music) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            BizData bizData = (BizData) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            Canvas canvas = (Canvas) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            int i7 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList3.add(parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader()));
            }
            int i9 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i9);
            for (int i10 = 0; i10 != i9; i10++) {
                arrayList4.add(parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader()));
            }
            String string21 = parcel.readString();
            int i11 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList5.add(parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            StoryContentModel storyContentModel = (StoryContentModel) parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader());
            String string22 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            String string23 = parcel.readString();
            String string24 = parcel.readString();
            String string25 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z5 = false;
                }
                boolValueOf5 = Boolean.valueOf(z5);
            }
            int i13 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList6.add(parcel.readParcelable(ShareVideoToStoryModel.class.getClassLoader()));
            }
            return new ShareVideoToStoryModel(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string, string2, string3, string4, f, f2, f3, f4, f5, linkedHashMap, arrayListCreateStringArrayList3, boolValueOf, landingStrategy, string5, string6, string7, string8, string9, string10, string11, string12, arrayList, anchor, string13, string14, string15, arrayList2, fValueOf, string16, string17, activity, music, bizData, canvas, boolValueOf2, string18, string19, string20, arrayList3, arrayList4, string21, arrayList5, boolValueOf3, storyContentModel, string22, arrayListCreateStringArrayList4, string23, string24, string25, boolValueOf4, numValueOf, boolValueOf5, arrayList6);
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

    @SerializedName("bitrate")
    public float bitrate;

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

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("current_playing_url_key")
    public String currentPlayingUrlKey;

    @SerializedName("custom_layout")
    public String customLayout;

    @SerializedName("duration")
    public float duration;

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

    @SerializedName("enable_music_module")
    public Boolean enableMusicModule;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("extra_info")
    public Map<String, String> extraInfo;

    @SerializedName("fps")
    public float fps;

    @SerializedName("hash_tag_sticker_configs")
    public List<HashtagStickerConfig> hashTagStickerConfigs;

    @SerializedName("height")
    public float height;

    @SerializedName("image_index")
    public Integer imageIndex;

    @SerializedName("is_dash_video")
    public Boolean isDashVideo;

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

    @SerializedName("use_gradient_background")
    public Boolean useGradientBackground;

    @SerializedName("video_scene")
    public String videoScene;

    @SerializedName("video_url_list")
    public List<String> videoUrlList;

    @SerializedName("video_vid_list")
    public List<String> videoVidList;

    @SerializedName("width")
    public float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.videoUrlList);
        dest.writeStringList(this.videoVidList);
        dest.writeString(this.videoScene);
        dest.writeString(this.shareFromKey);
        dest.writeString(this.shareFromType);
        dest.writeString(this.enterFrom);
        dest.writeFloat(this.duration);
        dest.writeFloat(this.fps);
        dest.writeFloat(this.bitrate);
        dest.writeFloat(this.width);
        dest.writeFloat(this.height);
        Map<String, String> map = this.extraInfo;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeStringList(this.backgroundImageUrlList);
        Boolean bool = this.useGradientBackground;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.landingStrategy, i);
        dest.writeString(this.currentPlayingUrlKey);
        dest.writeString(this.effectPanel);
        dest.writeString(this.effectCategory);
        dest.writeString(this.effectStyleIndex);
        dest.writeString(this.effectId);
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
        dest.writeString(this.coverUrl);
        List<TextStickerConfig> list2 = this.textStickerConfigs;
        dest.writeInt(list2.size());
        Iterator<TextStickerConfig> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        Float f = this.musicDuration;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeString(this.resourceUri);
        dest.writeString(this.unmodifiablePublishParams);
        dest.writeParcelable(this.activity, i);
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
        dest.writeString(this.enterMethod);
        dest.writeString(this.shootEnterFrom);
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
        Boolean bool4 = this.enableMusicModule;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Integer num = this.imageIndex;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool5 = this.isDashVideo;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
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

    public final float getBitrate() {
        return this.bitrate;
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

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getCurrentPlayingUrlKey() {
        return this.currentPlayingUrlKey;
    }

    public final String getCustomLayout() {
        return this.customLayout;
    }

    public final float getDuration() {
        return this.duration;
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

    public final Boolean getEnableMusicModule() {
        return this.enableMusicModule;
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

    public final float getFps() {
        return this.fps;
    }

    public final List<HashtagStickerConfig> getHashTagStickerConfigs() {
        return this.hashTagStickerConfigs;
    }

    public final float getHeight() {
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

    public final Boolean getUseGradientBackground() {
        return this.useGradientBackground;
    }

    public final String getVideoScene() {
        return this.videoScene;
    }

    public final List<String> getVideoUrlList() {
        return this.videoUrlList;
    }

    public final List<String> getVideoVidList() {
        return this.videoVidList;
    }

    public final float getWidth() {
        return this.width;
    }

    public final Boolean isDashVideo() {
        return this.isDashVideo;
    }

    public ShareVideoToStoryModel() {
        this(new ArrayList(), new ArrayList(), "", "", "", "", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, new LinkedHashMap(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList());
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

    public final void setBitrate(float f) {
        this.bitrate = f;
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

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setCurrentPlayingUrlKey(String str) {
        this.currentPlayingUrlKey = str;
    }

    public final void setCustomLayout(String str) {
        this.customLayout = str;
    }

    public final void setDashVideo(Boolean bool) {
        this.isDashVideo = bool;
    }

    public final void setDuration(float f) {
        this.duration = f;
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

    public final void setEnableMusicModule(Boolean bool) {
        this.enableMusicModule = bool;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFps(float f) {
        this.fps = f;
    }

    public final void setHeight(float f) {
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

    public final void setUseGradientBackground(Boolean bool) {
        this.useGradientBackground = bool;
    }

    public final void setWidth(float f) {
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

    public final void setVideoScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoScene = str;
    }

    public final void setVideoUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.videoUrlList = list;
    }

    public final void setVideoVidList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.videoVidList = list;
    }

    public ShareVideoToStoryModel(List<String> videoUrlList, List<String> videoVidList, String videoScene, String shareFromKey, String shareFromType, String enterFrom, float f, float f2, float f3, float f4, float f5, Map<String, String> extraInfo, List<String> backgroundImageUrlList, Boolean bool, LandingStrategy landingStrategy, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<HashtagStickerConfig> hashTagStickerConfigs, Anchor anchor, String str9, String str10, String str11, List<TextStickerConfig> textStickerConfigs, Float f6, String str12, String str13, Activity activity, Music music, BizData bizData, Canvas canvas, Boolean bool2, String str14, String str15, String str16, List<MentionStickerConfig> mentionStickerConfigs, List<PoiStickerConfig> poiStickerConfigs, String str17, List<QuickFlashStickerConfig> quickFlashSticker, Boolean bool3, StoryContentModel storyContentModel, String str18, List<String> originuseravatarurl, String str19, String str20, String str21, Boolean bool4, Integer num, Boolean bool5, List<TextExtra> textExtra) {
        Intrinsics.checkNotNullParameter(videoUrlList, "videoUrlList");
        Intrinsics.checkNotNullParameter(videoVidList, "videoVidList");
        Intrinsics.checkNotNullParameter(videoScene, "videoScene");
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
        this.videoUrlList = videoUrlList;
        this.videoVidList = videoVidList;
        this.videoScene = videoScene;
        this.shareFromKey = shareFromKey;
        this.shareFromType = shareFromType;
        this.enterFrom = enterFrom;
        this.duration = f;
        this.fps = f2;
        this.bitrate = f3;
        this.width = f4;
        this.height = f5;
        this.extraInfo = extraInfo;
        this.backgroundImageUrlList = backgroundImageUrlList;
        this.useGradientBackground = bool;
        this.landingStrategy = landingStrategy;
        this.currentPlayingUrlKey = str;
        this.effectPanel = str2;
        this.effectCategory = str3;
        this.effectStyleIndex = str4;
        this.effectId = str5;
        this.title1 = str6;
        this.title2 = str7;
        this.musicId = str8;
        this.hashTagStickerConfigs = hashTagStickerConfigs;
        this.anchor = anchor;
        this.relatedReviewContent = str9;
        this.stickerText = str10;
        this.coverUrl = str11;
        this.textStickerConfigs = textStickerConfigs;
        this.musicDuration = f6;
        this.resourceUri = str12;
        this.unmodifiablePublishParams = str13;
        this.activity = activity;
        this.music = music;
        this.bizdata = bizData;
        this.canvas = canvas;
        this.showMusicCapsule = bool2;
        this.customLayout = str14;
        this.enterMethod = str15;
        this.shootEnterFrom = str16;
        this.mentionStickerConfigs = mentionStickerConfigs;
        this.poiStickerConfigs = poiStickerConfigs;
        this.publishTitle = str17;
        this.quickFlashSticker = quickFlashSticker;
        this.asStory = bool3;
        this.contentModel = storyContentModel;
        this.dynamicLayout = str18;
        this.originuseravatarurl = originuseravatarurl;
        this.originuseravataruri = str19;
        this.commentusername = str20;
        this.commentcontent = str21;
        this.enableMusicModule = bool4;
        this.imageIndex = num;
        this.isDashVideo = bool5;
        this.textExtra = textExtra;
    }
}
