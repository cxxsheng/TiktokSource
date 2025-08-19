package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.ShareContentType;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShareToStoryType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ShareToStoryModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShareToStoryModel> CREATOR = new Parcelable.Creator<ShareToStoryModel>() { // from class: X.0TTh
        @Override // android.os.Parcelable.Creator
        public final ShareToStoryModel[] newArray(int i) {
            return new ShareToStoryModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShareToStoryModel createFromParcel(Parcel parcel) {
            ShareToStoryType shareToStoryTypeValueOf;
            ShareContentType shareContentTypeValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf;
            Integer numValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            boolean z4;
            Boolean boolValueOf4;
            boolean z5;
            Boolean boolValueOf5;
            Integer numValueOf3;
            Integer numValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf6 = null;
            if (parcel.readInt() == 0) {
                shareToStoryTypeValueOf = null;
            } else {
                shareToStoryTypeValueOf = ShareToStoryType.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                shareContentTypeValueOf = null;
            } else {
                shareContentTypeValueOf = ShareContentType.valueOf(parcel.readString());
            }
            boolean z6 = true;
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
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            String string4 = parcel.readString();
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
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            CanvasParam canvasParam = (CanvasParam) parcel.readParcelable(ShareToStoryModel.class.getClassLoader());
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            String string18 = parcel.readString();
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
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf5 = Boolean.valueOf(z5);
            }
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            String string24 = parcel.readString();
            String string25 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z6 = false;
                }
                boolValueOf6 = Boolean.valueOf(z6);
            }
            return new ShareToStoryModel(shareToStoryTypeValueOf, shareContentTypeValueOf, boolValueOf, string, string2, string3, i, string4, boolValueOf2, string5, string6, string7, numValueOf, numValueOf2, string8, string9, string10, canvasParam, string11, string12, string13, string14, string15, string16, string17, string18, boolValueOf3, boolValueOf4, string19, string20, string21, boolValueOf5, string22, string23, numValueOf3, numValueOf4, string24, string25, boolValueOf6, parcel.readString());
        }
    };

    @SerializedName("anim_end_time")
    public Integer animEndTime;

    @SerializedName("anim_path")
    public String animPath;

    @SerializedName("anim_start_time")
    public Integer animStartTime;

    @SerializedName("animation_json")
    public String animationJson;

    @SerializedName("api_download_url")
    public String apiDownloadUrl;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("bg_end_color")
    public String bgEndColor;

    @SerializedName("bg_start_color")
    public String bgStartColor;

    @SerializedName("canvas_new_style_array")
    public String canvasNewStyleArray;

    @SerializedName("canvas_param")
    public CanvasParam canvasParam;

    @SerializedName("current_index")
    public int currentIndex;

    @SerializedName("custom_layout")
    public String customLayout;

    @SerializedName("dynamic_layout")
    public String dynamicLayout;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("enable_interact")
    public Boolean enableInteract;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("has_edit")
    public Boolean hasEdit;

    @SerializedName("image_index")
    public String imageIndex;

    @SerializedName("is_own_video")
    public Boolean isOwnVideo;

    @SerializedName("is_quick_share_to_edit_page")
    public Boolean isQuickShareToEditPage;

    @SerializedName("is_quick_share_to_story_publish")
    public Boolean isQuickShareToStoryPublish;

    @SerializedName("is_share_origin_video")
    public Boolean isShareOriginVideo;

    @SerializedName("open_platform_key")
    public String openPlatformKey;

    @SerializedName("origin_aweme_id")
    public String originAwemeId;
    public Integer originHeight;

    @SerializedName("origin_video_resource_id")
    public String originVideoResourceId;
    public Integer originWidth;

    @SerializedName("pre_creation_id")
    public String preCreationId;

    @SerializedName("remote_video_resource_id")
    public String remoteVideoResourceId;

    @SerializedName("remote_video_scene")
    public String remoteVideoScene;

    @SerializedName("sec_author_id")
    public String secAuthorId;

    @SerializedName("share_content_type")
    public ShareContentType shareContentType;

    @SerializedName("share_from_key")
    public String shareFromKey;

    @SerializedName("share_from_type")
    public String shareFromType;
    public String shareMusicId;

    @SerializedName("share_type")
    public ShareToStoryType shareType;

    @SerializedName("title1")
    public String title1;

    @SerializedName("title2")
    public String title2;

    @SerializedName("video_share_info_struct")
    public VideoShareInfoStruct videoShareInfoStruct;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ShareToStoryType shareToStoryType = this.shareType;
        if (shareToStoryType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(shareToStoryType.name());
        }
        ShareContentType shareContentType = this.shareContentType;
        if (shareContentType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(shareContentType.name());
        }
        Boolean bool = this.enableInteract;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.customLayout);
        dest.writeString(this.dynamicLayout);
        dest.writeString(this.openPlatformKey);
        dest.writeInt(this.currentIndex);
        dest.writeString(this.remoteVideoScene);
        Boolean bool2 = this.isOwnVideo;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.animPath);
        dest.writeString(this.animationJson);
        dest.writeString(this.effectId);
        Integer num = this.animStartTime;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.animEndTime;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.canvasNewStyleArray);
        dest.writeString(this.title1);
        dest.writeString(this.title2);
        dest.writeParcelable(this.canvasParam, i);
        dest.writeString(this.awemeId);
        dest.writeString(this.authorId);
        dest.writeString(this.secAuthorId);
        dest.writeString(this.authorName);
        dest.writeString(this.imageIndex);
        dest.writeString(this.shareFromKey);
        dest.writeString(this.shareFromType);
        dest.writeString(this.extra);
        Boolean bool3 = this.isQuickShareToEditPage;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isQuickShareToStoryPublish;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.preCreationId);
        dest.writeString(this.originVideoResourceId);
        dest.writeString(this.remoteVideoResourceId);
        Boolean bool5 = this.hasEdit;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.apiDownloadUrl);
        dest.writeString(this.shareMusicId);
        Integer num3 = this.originWidth;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.originHeight;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeString(this.bgStartColor);
        dest.writeString(this.bgEndColor);
        Boolean bool6 = this.isShareOriginVideo;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.originAwemeId);
    }

    public final Integer getAnimEndTime() {
        return this.animEndTime;
    }

    public final String getAnimPath() {
        return this.animPath;
    }

    public final Integer getAnimStartTime() {
        return this.animStartTime;
    }

    public final String getAnimationJson() {
        return this.animationJson;
    }

    public final String getApiDownloadUrl() {
        return this.apiDownloadUrl;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getBgEndColor() {
        return this.bgEndColor;
    }

    public final String getBgStartColor() {
        return this.bgStartColor;
    }

    public final String getCanvasNewStyleArray() {
        return this.canvasNewStyleArray;
    }

    public final CanvasParam getCanvasParam() {
        return this.canvasParam;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final String getCustomLayout() {
        return this.customLayout;
    }

    public final String getDynamicLayout() {
        return this.dynamicLayout;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Boolean getEnableInteract() {
        return this.enableInteract;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Boolean getHasEdit() {
        return this.hasEdit;
    }

    public final String getImageIndex() {
        return this.imageIndex;
    }

    public final String getOpenPlatformKey() {
        return this.openPlatformKey;
    }

    public final String getOriginAwemeId() {
        return this.originAwemeId;
    }

    public final Integer getOriginHeight() {
        return this.originHeight;
    }

    public final String getOriginVideoResourceId() {
        return this.originVideoResourceId;
    }

    public final Integer getOriginWidth() {
        return this.originWidth;
    }

    public final String getPreCreationId() {
        return this.preCreationId;
    }

    public final String getRemoteVideoResourceId() {
        return this.remoteVideoResourceId;
    }

    public final String getRemoteVideoScene() {
        return this.remoteVideoScene;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final ShareContentType getShareContentType() {
        return this.shareContentType;
    }

    public final String getShareFromKey() {
        return this.shareFromKey;
    }

    public final String getShareFromType() {
        return this.shareFromType;
    }

    public final String getShareMusicId() {
        return this.shareMusicId;
    }

    public final ShareToStoryType getShareType() {
        return this.shareType;
    }

    public final String getTitle1() {
        return this.title1;
    }

    public final String getTitle2() {
        return this.title2;
    }

    public final VideoShareInfoStruct getVideoShareInfoStruct() {
        return this.videoShareInfoStruct;
    }

    public final Boolean isOwnVideo() {
        return this.isOwnVideo;
    }

    public final Boolean isQuickShareToEditPage() {
        return this.isQuickShareToEditPage;
    }

    public final Boolean isQuickShareToStoryPublish() {
        return this.isQuickShareToStoryPublish;
    }

    public final Boolean isShareOriginVideo() {
        return this.isShareOriginVideo;
    }

    public ShareToStoryModel() {
        this(ShareToStoryType.NONE, ShareContentType.VIDEO, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAnimEndTime(Integer num) {
        this.animEndTime = num;
    }

    public final void setAnimPath(String str) {
        this.animPath = str;
    }

    public final void setAnimStartTime(Integer num) {
        this.animStartTime = num;
    }

    public final void setAnimationJson(String str) {
        this.animationJson = str;
    }

    public final void setApiDownloadUrl(String str) {
        this.apiDownloadUrl = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAuthorName(String str) {
        this.authorName = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setBgEndColor(String str) {
        this.bgEndColor = str;
    }

    public final void setBgStartColor(String str) {
        this.bgStartColor = str;
    }

    public final void setCanvasNewStyleArray(String str) {
        this.canvasNewStyleArray = str;
    }

    public final void setCanvasParam(CanvasParam canvasParam) {
        this.canvasParam = canvasParam;
    }

    public final void setCurrentIndex(int i) {
        this.currentIndex = i;
    }

    public final void setCustomLayout(String str) {
        this.customLayout = str;
    }

    public final void setDynamicLayout(String str) {
        this.dynamicLayout = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEnableInteract(Boolean bool) {
        this.enableInteract = bool;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setHasEdit(Boolean bool) {
        this.hasEdit = bool;
    }

    public final void setImageIndex(String str) {
        this.imageIndex = str;
    }

    public final void setOpenPlatformKey(String str) {
        this.openPlatformKey = str;
    }

    public final void setOriginAwemeId(String str) {
        this.originAwemeId = str;
    }

    public final void setOriginHeight(Integer num) {
        this.originHeight = num;
    }

    public final void setOriginVideoResourceId(String str) {
        this.originVideoResourceId = str;
    }

    public final void setOriginWidth(Integer num) {
        this.originWidth = num;
    }

    public final void setOwnVideo(Boolean bool) {
        this.isOwnVideo = bool;
    }

    public final void setPreCreationId(String str) {
        this.preCreationId = str;
    }

    public final void setQuickShareToEditPage(Boolean bool) {
        this.isQuickShareToEditPage = bool;
    }

    public final void setQuickShareToStoryPublish(Boolean bool) {
        this.isQuickShareToStoryPublish = bool;
    }

    public final void setRemoteVideoResourceId(String str) {
        this.remoteVideoResourceId = str;
    }

    public final void setRemoteVideoScene(String str) {
        this.remoteVideoScene = str;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setShareContentType(ShareContentType shareContentType) {
        this.shareContentType = shareContentType;
    }

    public final void setShareFromKey(String str) {
        this.shareFromKey = str;
    }

    public final void setShareFromType(String str) {
        this.shareFromType = str;
    }

    public final void setShareMusicId(String str) {
        this.shareMusicId = str;
    }

    public final void setShareOriginVideo(Boolean bool) {
        this.isShareOriginVideo = bool;
    }

    public final void setShareType(ShareToStoryType shareToStoryType) {
        this.shareType = shareToStoryType;
    }

    public final void setTitle1(String str) {
        this.title1 = str;
    }

    public final void setTitle2(String str) {
        this.title2 = str;
    }

    public final void setVideoShareInfoStruct(VideoShareInfoStruct videoShareInfoStruct) {
        this.videoShareInfoStruct = videoShareInfoStruct;
    }

    public ShareToStoryModel(ShareToStoryType shareToStoryType, ShareContentType shareContentType, Boolean bool, String str, String str2, String str3, int i, String str4, Boolean bool2, String str5, String str6, String str7, Integer num, Integer num2, String str8, String str9, String str10, CanvasParam canvasParam, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, Boolean bool3, Boolean bool4, String str19, String str20, String str21, Boolean bool5, String str22, String str23, Integer num3, Integer num4, String str24, String str25, Boolean bool6, String str26) {
        this.shareType = shareToStoryType;
        this.shareContentType = shareContentType;
        this.enableInteract = bool;
        this.customLayout = str;
        this.dynamicLayout = str2;
        this.openPlatformKey = str3;
        this.currentIndex = i;
        this.remoteVideoScene = str4;
        this.isOwnVideo = bool2;
        this.animPath = str5;
        this.animationJson = str6;
        this.effectId = str7;
        this.animStartTime = num;
        this.animEndTime = num2;
        this.canvasNewStyleArray = str8;
        this.title1 = str9;
        this.title2 = str10;
        this.canvasParam = canvasParam;
        this.awemeId = str11;
        this.authorId = str12;
        this.secAuthorId = str13;
        this.authorName = str14;
        this.imageIndex = str15;
        this.shareFromKey = str16;
        this.shareFromType = str17;
        this.extra = str18;
        this.isQuickShareToEditPage = bool3;
        this.isQuickShareToStoryPublish = bool4;
        this.preCreationId = str19;
        this.originVideoResourceId = str20;
        this.remoteVideoResourceId = str21;
        this.hasEdit = bool5;
        this.apiDownloadUrl = str22;
        this.shareMusicId = str23;
        this.originWidth = num3;
        this.originHeight = num4;
        this.bgStartColor = str24;
        this.bgEndColor = str25;
        this.isShareOriginVideo = bool6;
        this.originAwemeId = str26;
    }
}
