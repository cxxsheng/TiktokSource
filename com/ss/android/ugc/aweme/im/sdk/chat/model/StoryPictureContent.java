package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0IF4;
import X.C0MPM;
import X.C0MXP;
import X.C1740710vI2;
import X.C1744560vOF;
import X.C1889470z9y;
import X.C1900090zR6;
import X.C559630LqQ;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPicUploadOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.photo.LivePhotoParam;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes29.dex */
public class StoryPictureContent extends ExchangeMediaContent implements IThirdShareContent, Cloneable, C0MXP {
    public static final Parcelable.Creator<StoryPictureContent> CREATOR = new Parcelable.Creator<StoryPictureContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StoryPictureContent[] newArray(int i) {
            return new StoryPictureContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StoryPictureContent createFromParcel(Parcel parcel) {
            return new StoryPictureContent(parcel);
        }
    };

    @SerializedName("aweme_poi_id")
    public String awemePoiId;

    @SerializedName("check_pics")
    public List<String> checkPics;

    @SerializedName("check_texts")
    public List<String> checkTexts;

    @SerializedName("client_key")
    public String clientKey;
    public transient String compressPath;

    @SerializedName("create_timestamp")
    public Double createTimestamp;

    @SerializedName("effect_info")
    public EffectInfo effectInfo;
    public long encodeTime;

    @SerializedName("from_gallery")
    public int fromGallery;

    @SerializedName("cover_height")
    public int height;

    @SerializedName("inline_pic")
    public String inlinePic;

    @SerializedName("inline_sign")
    public String inlineSign;

    @SerializedName("is_aigc")
    public boolean isAigc;

    @SerializedName("is_long_pic")
    public boolean isLongPic;
    public transient boolean isOnceView;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("latitude")
    public Double latitude;

    @SerializedName("live_photo_video")
    public EncryptedVideoContent livePhotoVideo;

    @SerializedName("longitude")
    public Double longitude;

    @SerializedName("mass_msg")
    public int massMsg;

    @SerializedName("md5")
    public String md5;

    @SerializedName("bind_micro_app")
    public MicroGameData microGameData;
    public transient String originFileLocalUri;

    @SerializedName(Constants.PACKAGE_NAME)
    public String packageName;
    public transient String picturePath;

    @SerializedName("poi_address")
    public String poiAddress;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("use_origin_image")
    public boolean sendRaw;

    @SerializedName("source_icon")
    public IMUrlModel sourceIcon;

    @SerializedName("source_title")
    public String sourceTitle;

    @SerializedName("resource_url")
    public EncryptUrlModel url;

    @SerializedName("cover_width")
    public int width;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class MicroGameData implements Serializable {

        @SerializedName("anchor_type")
        public String anchorType = "";

        @SerializedName("anchor_scene_name")
        public String anchorSceneName = "";

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title = "";

        @SerializedName("schema")
        public String schema = "";

        @SerializedName("icon")
        public String iconUrl = "";

        @SerializedName("iconV2")
        public String iconUrlV2 = "";

        @SerializedName("mp_id")
        public String id = "";

        @SerializedName("param_for_special")
        public String paramForSpecial = "";

        @SerializedName("title_prefix")
        public String titlePrefix = "";

        public String getAnchorSceneName() {
            return this.anchorSceneName;
        }

        public String getAnchorType() {
            return this.anchorType;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getIconUrlV2() {
            return this.iconUrlV2;
        }

        public String getId() {
            return this.id;
        }

        public String getParamForSpecial() {
            return this.paramForSpecial;
        }

        public String getSchema() {
            return this.schema;
        }

        public String getTitle() {
            return this.title;
        }

        public String getTitlePrefix() {
            return this.titlePrefix;
        }

        public String getRealIconUrl() {
            String str = this.iconUrlV2;
            if (str != null && !str.isEmpty()) {
                return this.iconUrlV2;
            }
            return this.iconUrl;
        }

        public Boolean validAnchorType() {
            boolean z;
            if (!this.anchorType.equals(ProfileManager.VERSION) && !this.anchorType.equals("2")) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        public void setAnchorSceneName(String str) {
            this.anchorSceneName = str;
        }

        public void setAnchorType(String str) {
            this.anchorType = str;
        }

        public void setIconUrl(String str) {
            this.iconUrl = str;
        }

        public void setIconUrlV2(String str) {
            this.iconUrlV2 = str;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setParamForSpecial(String str) {
            this.paramForSpecial = str;
        }

        public void setSchema(String str) {
            this.schema = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setTitlePrefix(String str) {
            this.titlePrefix = str;
        }
    }

    public String getAwemePoiId() {
        return this.awemePoiId;
    }

    public List<String> getCheckPics() {
        return this.checkPics;
    }

    public List<String> getCheckTexts() {
        return this.checkTexts;
    }

    public String getClientKey() {
        return this.clientKey;
    }

    public Double getCreateTimestamp() {
        return this.createTimestamp;
    }

    public long getEncodeTime() {
        return this.encodeTime;
    }

    public int getFromGallery() {
        return this.fromGallery;
    }

    public int getHeight() {
        return this.height;
    }

    public String getInlinePic() {
        return this.inlinePic;
    }

    public String getInlineSign() {
        return this.inlineSign;
    }

    public String getItemId() {
        return this.itemId;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public EncryptedVideoContent getLivePhotoVideo() {
        return this.livePhotoVideo;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public int getMassMsg() {
        return this.massMsg;
    }

    public String getMd5() {
        return this.md5;
    }

    public MicroGameData getMicroGameData() {
        return this.microGameData;
    }

    public String getOriginFileLocalUri() {
        return this.originFileLocalUri;
    }

    public EncryptUrlModel getOriginUrl() {
        return this.url;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPoiAddress() {
        return this.poiAddress;
    }

    public String getPoiName() {
        return this.poiName;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent
    public String getSDKClientKey() {
        return this.clientKey;
    }

    public UrlModel getSourceIcon() {
        return this.sourceIcon;
    }

    public String getSourceTitle() {
        return this.sourceTitle;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAigc() {
        return this.isAigc;
    }

    public boolean isLongPic() {
        return this.isLongPic;
    }

    public boolean isOnceView() {
        return this.isOnceView;
    }

    public boolean isSendRaw() {
        return this.sendRaw;
    }

    @Override // X.C0MXO
    public float getMediaCoverHeight() {
        return getHeight();
    }

    @Override // X.C0MXO
    public float getMediaCoverWidth() {
        return getWidth();
    }

    @Override // X.C0MXP
    public EncryptUrlModel getMediaEncryptCoverUrl() {
        return getOriginUrl();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        return this.msgHint;
    }

    public boolean canGenerateInline() {
        if (!this.isChangeView && !this.isOnceView) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent copyWithoutRef() {
        StoryPictureContent storyPictureContentCopyWithoutRef = copyWithoutRef(this);
        storyPictureContentCopyWithoutRef.setCreateTimestamp(null);
        return storyPictureContentCopyWithoutRef;
    }

    @Override // X.C0MXO
    public UrlModel getMediaCoverUrl() {
        return getUrl();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LJIILJJIL()) + ContentParseSetting.LIZ());
    }

    public boolean isGif() {
        if (2703 == this.type) {
            return true;
        }
        return false;
    }

    public boolean isOnceViewGif() {
        if (9101 == this.type) {
            return true;
        }
        return false;
    }

    public StoryPictureContent() {
        this.createTimestamp = Double.valueOf(-1.0d);
        Double dValueOf = Double.valueOf(0.0d);
        this.latitude = dValueOf;
        this.longitude = dValueOf;
        this.isAigc = false;
        this.isLongPic = false;
        this.effectInfo = null;
        this.isOnceView = false;
    }

    public boolean isExchangeLocation() {
        int i = this.type;
        if (i != 11102 && i != 11103 && i != 11105) {
            return false;
        }
        return true;
    }

    public boolean isOutCheck() {
        int i = this.type;
        if (i != 2702 && i != 2703 && !this.isOnceView && !this.isChangeView && i != 9101 && i != 2704) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        if (isOutCheck()) {
            if (this.url != null) {
                return true;
            }
            return false;
        }
        if (this.url != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        if (TextUtils.isEmpty(this.msgHint)) {
            this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b44);
        }
    }

    public Long getCreateTimestampLong() {
        try {
            Double d = this.createTimestamp;
            if (d != null) {
                return Long.valueOf(Double.valueOf(d.doubleValue()).longValue());
            }
            return -1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.mo.sto17", "gctim3lon", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJ(th);
            return -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("pic");
        Bundle extras = sharePackageLIZ.getExtras();
        UrlModel url = getUrl();
        if (url == null) {
            url = new UrlModel();
            if (C1900090zR6.LJIILL(this.picturePath)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(this.picturePath);
                url.setUri(StringBuilderCache.release(sb));
            } else {
                url.setUri(this.picturePath);
            }
        }
        extras.putSerializable("video_cover", url);
        sharePackageLIZ.getExtras().putInt("aweme_width", getWidth());
        sharePackageLIZ.getExtras().putInt("aweme_height", getHeight());
        sharePackageLIZ.getExtras().putBoolean("is_aigc_to_im_share", isAigc());
        if (this.effectInfo != null) {
            sharePackageLIZ.getExtras().putSerializable("key_im_social_ffect_info", this.effectInfo);
        }
        return sharePackageLIZ;
    }

    public ArrayList<UrlModel> getAllUrlModeList() {
        if (this.url == null) {
            return null;
        }
        ArrayList<UrlModel> arrayList = new ArrayList<>();
        if (this.url.hasUrlList("")) {
            arrayList.add(getUrl(""));
        }
        if (this.url.hasUrlList("large")) {
            arrayList.add(getUrl("large"));
        }
        if (this.url.hasUrlList("medium")) {
            arrayList.add(getUrl("medium"));
        }
        if (this.url.hasUrlList("thumb")) {
            arrayList.add(getUrl("thumb"));
        }
        return arrayList;
    }

    public UrlModel getUrl() {
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel == null) {
            return null;
        }
        if (encryptUrlModel.hasUrlList("")) {
            return getUrl("");
        }
        if (this.url.hasUrlList("large")) {
            return getUrl("large");
        }
        if (this.url.hasUrlList("medium")) {
            return getUrl("medium");
        }
        if (!this.url.hasUrlList("thumb")) {
            return null;
        }
        return getUrl("thumb");
    }

    public UrlModel getUrlLargeFirst() {
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel == null) {
            return null;
        }
        if (encryptUrlModel.hasUrlList("large")) {
            return getUrl("large");
        }
        if (this.url.hasUrlList("")) {
            return getUrl("");
        }
        if (this.url.hasUrlList("medium")) {
            return getUrl("medium");
        }
        if (!this.url.hasUrlList("thumb")) {
            return null;
        }
        return getUrl("thumb");
    }

    public void setAigc(boolean z) {
        this.isAigc = z;
    }

    public void setAwemePoiId(String str) {
        this.awemePoiId = str;
    }

    public void setCheckPics(List<String> list) {
        this.checkPics = list;
    }

    public void setCheckTexts(List<String> list) {
        this.checkTexts = list;
    }

    public void setClientKey(String str) {
        this.clientKey = str;
    }

    public void setCompressPath(String str) {
        this.compressPath = str;
    }

    public void setCreateTimestamp(Double d) {
        this.createTimestamp = d;
    }

    public void setEncodeTime(long j) {
        this.encodeTime = j;
    }

    public void setFromGallery(int i) {
        this.fromGallery = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setInlinePic(String str) {
        this.inlinePic = str;
    }

    public void setInlineSign(String str) {
        this.inlineSign = str;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public void setLatitude(Double d) {
        this.latitude = d;
    }

    public void setLivePhotoVideo(EncryptedVideoContent encryptedVideoContent) {
        this.livePhotoVideo = encryptedVideoContent;
    }

    public void setLongPic(boolean z) {
        this.isLongPic = z;
    }

    public void setLongitude(Double d) {
        this.longitude = d;
    }

    public void setMassMsg(int i) {
        this.massMsg = i;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setMicroGameData(MicroGameData microGameData) {
        this.microGameData = microGameData;
    }

    public void setOnceView(boolean z) {
        this.isOnceView = z;
    }

    public void setOriginFileLocalUri(String str) {
        this.originFileLocalUri = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPicturePath(String str) {
        this.picturePath = str;
    }

    public void setPoiAddress(String str) {
        this.poiAddress = str;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    public void setSendRaw(boolean z) {
        this.sendRaw = z;
    }

    public void setSourceTitle(String str) {
        this.sourceTitle = str;
    }

    public void setUrl(EncryptUrlModel encryptUrlModel) {
        this.url = encryptUrlModel;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        return copyWithoutRef();
    }

    @Override // X.C0MXP
    public UrlModel getMediaCoverUrl(String str) {
        return getUrl(str);
    }

    public void setSourceIcon(UrlModel urlModel) {
        this.sourceIcon = new IMUrlModel(urlModel);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message.getMsgType() == 91) {
            this.isOnceView = true;
        }
        super.fillContent(message);
        return this;
    }

    public static List<Attachment> obtainAttachmentList(StoryPictureContent storyPictureContent) {
        Attachment attachment = new Attachment();
        attachment.setIndex(0);
        attachment.setLocalPath(storyPictureContent.compressPath);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        return arrayList;
    }

    public String getCompressPath(Message message) {
        if (!TextUtils.isEmpty(this.compressPath)) {
            return this.compressPath;
        }
        if (message != null) {
            return message.getLocalExt().get("ext_picture_local_compress_path");
        }
        return this.compressPath;
    }

    public String getPicturePath(Message message) {
        if (!TextUtils.isEmpty(this.picturePath)) {
            return this.picturePath;
        }
        if (message != null) {
            return message.getLocalExt().get("ext_picture_local_path");
        }
        return this.picturePath;
    }

    public UrlModel getUrl(String str) {
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel == null) {
            return null;
        }
        return EncryptUrlModel.convert(encryptUrlModel, str);
    }

    public String flexibleGetUrlSize(String str) {
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel == null) {
            return null;
        }
        if (encryptUrlModel.hasUrlList(str)) {
            return str;
        }
        if (this.url.hasUrlList("")) {
            return "";
        }
        if (this.url.hasUrlList("large")) {
            return "large";
        }
        if (this.url.hasUrlList("medium")) {
            return "medium";
        }
        if (!this.url.hasUrlList("thumb")) {
            return null;
        }
        return "thumb";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public List<String> getUrlListForSize(String str) {
        if (str == null) {
            return Collections.emptyList();
        }
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel != null) {
            switch (str.hashCode()) {
                case -1078030475:
                    if (str.equals("medium")) {
                        return encryptUrlModel.getMediumUrlList();
                    }
                    break;
                case 0:
                    if (str.equals("")) {
                        return encryptUrlModel.getOriginUrlList();
                    }
                    break;
                case 102742843:
                    if (str.equals("large")) {
                        return encryptUrlModel.getLargeUrlList();
                    }
                    break;
                case 109765032:
                    if (str.equals("still")) {
                        return encryptUrlModel.getStillUrlList();
                    }
                    break;
                case 110342614:
                    if (str.equals("thumb")) {
                        return encryptUrlModel.getThumbUrlList();
                    }
                    break;
            }
        }
        return Collections.emptyList();
    }

    public StoryPictureContent(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.createTimestamp = Double.valueOf(-1.0d);
        Double dValueOf = Double.valueOf(0.0d);
        this.latitude = dValueOf;
        this.longitude = dValueOf;
        this.isAigc = false;
        this.isLongPic = false;
        this.effectInfo = null;
        this.isOnceView = false;
        this.url = (EncryptUrlModel) parcel.readParcelable(EncryptUrlModel.class.getClassLoader());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.checkPics = parcel.createStringArrayList();
        this.checkTexts = parcel.createStringArrayList();
        this.fromGallery = parcel.readInt();
        this.massMsg = parcel.readInt();
        this.md5 = parcel.readString();
        this.itemId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.createTimestamp = null;
        } else {
            this.createTimestamp = Double.valueOf(parcel.readDouble());
        }
        this.sourceTitle = parcel.readString();
        this.sourceIcon = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.packageName = parcel.readString();
        this.clientKey = parcel.readString();
        this.awemePoiId = parcel.readString();
        this.poiName = parcel.readString();
        this.poiAddress = parcel.readString();
        if (parcel.readByte() == 0) {
            this.latitude = null;
        } else {
            this.latitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.longitude = null;
        } else {
            this.longitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.sendRaw = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isAigc = z2;
        this.isLongPic = parcel.readByte() != 0;
        this.inlinePic = parcel.readString();
        this.inlineSign = parcel.readString();
    }

    public static StoryPictureContent copyWithoutRef(StoryPictureContent storyPictureContent) {
        StoryPictureContent storyPictureContent2 = new StoryPictureContent();
        storyPictureContent2.setMd5(storyPictureContent.md5);
        storyPictureContent2.setInlinePic(storyPictureContent.inlinePic);
        storyPictureContent2.setInlineSign(storyPictureContent.inlineSign);
        storyPictureContent2.setFromGallery(storyPictureContent.fromGallery);
        storyPictureContent2.setCheckTexts(storyPictureContent.checkTexts);
        storyPictureContent2.setPicturePath(storyPictureContent.picturePath);
        storyPictureContent2.setHeight(storyPictureContent.height);
        storyPictureContent2.setWidth(storyPictureContent.width);
        storyPictureContent2.setCheckPics(storyPictureContent.checkPics);
        storyPictureContent2.setCompressPath(storyPictureContent.compressPath);
        storyPictureContent2.setClientKey(storyPictureContent.clientKey);
        storyPictureContent2.setMassMsg(storyPictureContent.massMsg);
        storyPictureContent2.setEncodeTime(storyPictureContent.encodeTime);
        storyPictureContent2.setItemId(storyPictureContent.itemId);
        storyPictureContent2.setOnceView(storyPictureContent.isOnceView);
        storyPictureContent2.isChangeView = storyPictureContent.isChangeView;
        storyPictureContent2.setPackageName(storyPictureContent.packageName);
        storyPictureContent2.setSendRaw(storyPictureContent.sendRaw);
        storyPictureContent2.setAigc(storyPictureContent.isAigc);
        storyPictureContent2.effectInfo = storyPictureContent.effectInfo;
        storyPictureContent2.setSourceIcon(storyPictureContent.sourceIcon);
        storyPictureContent2.setSourceTitle(storyPictureContent.sourceTitle);
        storyPictureContent2.setUrl(storyPictureContent.url);
        storyPictureContent2.setType(storyPictureContent.type);
        storyPictureContent2.setSystem(storyPictureContent.extContent);
        storyPictureContent2.setCreatedAt(storyPictureContent.createdAt);
        storyPictureContent2.isCard = storyPictureContent.isCard;
        storyPictureContent2.rootId = storyPictureContent.rootId;
        storyPictureContent2.prevId = storyPictureContent.prevId;
        if (C1744560vOF.LIZ()) {
            storyPictureContent2.isLongPic = storyPictureContent.isLongPic;
        }
        storyPictureContent2.livePhotoVideo = storyPictureContent.livePhotoVideo;
        storyPictureContent2.setAiExt(storyPictureContent.getAiExt());
        storyPictureContent2.microGameData = storyPictureContent.microGameData;
        return storyPictureContent2;
    }

    public static StoryPictureContent obtain(PhotoParam photoParam) {
        StoryPictureContent storyPictureContent = new StoryPictureContent();
        String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 2);
        storyPictureContent.setMd5(C0IF4.LIZIZ(availableUploadPath));
        storyPictureContent.setFromGallery(photoParam.getFromGallery());
        storyPictureContent.setCheckTexts(photoParam.getCheckTexts());
        storyPictureContent.setPicturePath(availableUploadPath);
        storyPictureContent.setOriginFileLocalUri(photoParam.getRelativePath());
        storyPictureContent.setHeight(photoParam.getHeight());
        storyPictureContent.setWidth(photoParam.getWidth());
        storyPictureContent.setAigc(photoParam.isAigc);
        storyPictureContent.setMassMsg(0);
        storyPictureContent.effectInfo = EffectInfoKt.convert(photoParam.effectInfo);
        if (!CollectionUtils.isEmpty(photoParam.getCheckTexts())) {
            ArrayList arrayList = new ArrayList();
            storyPictureContent.checkTexts = arrayList;
            arrayList.addAll(photoParam.getCheckTexts());
        }
        if (photoParam.isOnceView()) {
            if (C1889470z9y.LIZIZ(availableUploadPath)) {
                storyPictureContent.setType(9101);
            } else {
                storyPictureContent.setType(0);
            }
            storyPictureContent.setOnceView(photoParam.isOnceView());
        } else if (photoParam.isChangeView) {
            storyPictureContent.tryInjectChangeableParam(photoParam);
            fillLocationInfo(photoParam, storyPictureContent);
            if (Boolean.TRUE.equals(photoParam.isFromGroup())) {
                storyPictureContent.setFollowBatch(Long.valueOf(photoParam.getFollowBatchId()));
                return storyPictureContent;
            }
        } else {
            if (C1889470z9y.LIZIZ(availableUploadPath)) {
                storyPictureContent.setType(2703);
                return storyPictureContent;
            }
            if ((photoParam instanceof LivePhotoParam) && !TextUtils.isEmpty(photoParam.getPath())) {
                storyPictureContent.setType(2704);
                return storyPictureContent;
            }
            if (ImPicUploadOptExperiment.LIZ()) {
                storyPictureContent.setType(2702);
                return storyPictureContent;
            }
            storyPictureContent.setType(2700);
            return storyPictureContent;
        }
        return storyPictureContent;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage r10) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent.fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
    }

    public static /* synthetic */ void lambda$fromSharePackage$0(String[] strArr, String str) {
        strArr[0] = str;
    }

    public UrlModel getUrl(String str, boolean z) {
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel == null) {
            return null;
        }
        return EncryptUrlModel.convert(encryptUrlModel, str, z);
    }

    public static void fillLocationInfo(PhotoParam photoParam, StoryPictureContent storyPictureContent) {
        storyPictureContent.setAwemePoiId(photoParam.getAwemePoiId());
        storyPictureContent.setPoiName(photoParam.getPoiName());
        storyPictureContent.setPoiAddress(photoParam.getPoiAddress());
        storyPictureContent.setLatitude(photoParam.getLatitude());
        storyPictureContent.setLongitude(photoParam.getLongitude());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.url, i);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeStringList(this.checkPics);
        parcel.writeStringList(this.checkTexts);
        parcel.writeInt(this.fromGallery);
        parcel.writeInt(this.massMsg);
        parcel.writeString(this.md5);
        parcel.writeString(this.itemId);
        if (this.createTimestamp == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.createTimestamp.doubleValue());
        }
        parcel.writeString(this.sourceTitle);
        parcel.writeParcelable(this.sourceIcon, i);
        parcel.writeString(this.packageName);
        parcel.writeString(this.clientKey);
        parcel.writeString(this.awemePoiId);
        parcel.writeString(this.poiName);
        parcel.writeString(this.poiAddress);
        if (this.latitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.latitude.doubleValue());
        }
        if (this.longitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.longitude.doubleValue());
        }
        parcel.writeByte(this.sendRaw ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAigc ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLongPic ? (byte) 1 : (byte) 0);
        parcel.writeString(this.inlinePic);
        parcel.writeString(this.inlineSign);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String wrapMsgHint(boolean r3, boolean r4, java.lang.String r5, int r6, com.bytedance.im.core.model.Message r7) {
        /*
            r2 = this;
            long r0 = r2.createdAt
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = X.C1712290uYC.LIZ(r2, r0)
            if (r0 == 0) goto L1e
            if (r3 == 0) goto L1e
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838083(0x7f114483, float:1.930938E38)
            java.lang.String r0 = r1.getString(r0)
            r2.msgHint = r0
        L1b:
            java.lang.String r0 = r2.msgHint
            return r0
        L1e:
            boolean r0 = r2.isOnceView
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.im.sdk.abtest.OnceVedioPicNewHintSetting r0 = com.ss.android.ugc.aweme.im.sdk.abtest.OnceVedioPicNewHintSetting.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.OnceVedioPicNewHintSetting.LIZ()
            if (r0 == 0) goto L3b
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838379(0x7f1145ab, float:1.930998E38)
            java.lang.String r0 = r1.getString(r0)
            r2.msgHint = r0
            goto L1b
        L3b:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent
            if (r0 == 0) goto L4f
            java.lang.String r0 = r2.poiName
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = r0 ^ 1
            r0 = 0
            java.lang.String r0 = r2.generateChangeableMsgHint(r3, r0, r1, r0)
            r2.msgHint = r0
            goto L1b
        L4f:
            boolean r0 = X.C1731260v2n.LIZ(r7)
            if (r0 == 0) goto L63
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131839813(0x7f114b45, float:1.9312888E38)
            java.lang.String r0 = r1.getString(r0)
            r2.msgHint = r0
            goto L1b
        L63:
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJJJ(r2)
            if (r0 == 0) goto L77
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131839821(0x7f114b4d, float:1.9312904E38)
            java.lang.String r0 = r1.getString(r0)
            r2.msgHint = r0
            goto L1b
        L77:
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131839812(0x7f114b44, float:1.9312886E38)
            java.lang.String r0 = r1.getString(r0)
            r2.msgHint = r0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent.wrapMsgHint(boolean, boolean, java.lang.String, int, com.bytedance.im.core.model.Message):java.lang.String");
    }
}
