package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C0MXP;
import X.C0MZ2;
import X.C0MZA;
import X.C1712290uYC;
import X.C1731260v2n;
import X.C1740710vI2;
import X.C1900090zR6;
import X.C559630LqQ;
import X.C568800MCl;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class StoryVideoContent extends ExchangeMediaContent implements C0MXP {

    @SerializedName("ai_type")
    public String aiType;

    @SerializedName("check_pics")
    public List<String> checkPics;

    @SerializedName("check_texts")
    public List<String> checkTexts;

    @SerializedName("create_timestamp")
    public Double createTimeStamp;

    @SerializedName("duration")
    public String duration;
    public transient boolean edited;

    @SerializedName("effect_info")
    public EffectInfo effectInfo;

    @SerializedName("from_gallery")
    public int fromGallery;
    public transient boolean hasPlayerCached;

    @SerializedName("height")
    public int height;

    @SerializedName("inline_pic")
    public String inlinePic;

    @SerializedName("inline_sign")
    public String inlineSign;

    @SerializedName("is_aigc")
    public boolean isAigc;
    public transient boolean isOnceView;

    @SerializedName("use_origin_video")
    public boolean isSendRaw;
    public transient boolean isXAppMsgVideo;

    @SerializedName("item_id")
    public String itemId;
    public transient String localCheckPic;
    public transient String localPoster;
    public transient String localVideo;

    @SerializedName("mass_msg")
    public int massMsg;

    @SerializedName("md5")
    public String md5;
    public transient boolean needVerify;
    public transient String originFileLocalUri;

    @SerializedName("poster")
    public EncryptUrlModel poster;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public EncryptedVideoContent video;

    @SerializedName("width")
    public int width;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<StoryVideoContent> CREATOR = new Parcelable.Creator<StoryVideoContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StoryVideoContent[] newArray(int i) {
            return new StoryVideoContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StoryVideoContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StoryVideoContent(parcel);
        }
    };

    @JvmStatic
    public static final StoryVideoContent copyWithoutRef(StoryVideoContent storyVideoContent) {
        return Companion.copyWithoutRef(storyVideoContent);
    }

    @JvmStatic
    public static final StoryVideoContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    @JvmStatic
    public static final StoryVideoContent obtain(VideoParam videoParam) {
        return Companion.obtain(videoParam);
    }

    @JvmStatic
    public static final StoryVideoContent obtain(MediaModel mediaModel, boolean z) {
        return Companion.obtain(mediaModel, z);
    }

    @JvmStatic
    public static final StoryVideoContent obtain(SharePackage sharePackage, MediaModel mediaModel, boolean z) {
        return Companion.obtain(sharePackage, mediaModel, z);
    }

    @JvmStatic
    public static final List<Attachment> obtainAttachmentList(StoryVideoContent storyVideoContent) {
        return Companion.obtainAttachmentList(storyVideoContent);
    }

    @Override // X.C0MXO
    public float getMediaCoverHeight() {
        return this.height;
    }

    @Override // X.C0MXO
    public float getMediaCoverWidth() {
        return this.width;
    }

    public final String getAiType() {
        return this.aiType;
    }

    public final List<String> getCheckPics() {
        return this.checkPics;
    }

    public final List<String> getCheckTexts() {
        return this.checkTexts;
    }

    public final Double getCreateTimeStamp() {
        return this.createTimeStamp;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final boolean getEdited() {
        return this.edited;
    }

    public final EffectInfo getEffectInfo() {
        return this.effectInfo;
    }

    public final int getFromGallery() {
        return this.fromGallery;
    }

    public final boolean getHasPlayerCached() {
        return this.hasPlayerCached;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getInlinePic() {
        return this.inlinePic;
    }

    public final String getInlineSign() {
        return this.inlineSign;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLocalCheckPic() {
        return this.localCheckPic;
    }

    public final String getLocalPoster() {
        return this.localPoster;
    }

    public final String getLocalVideo() {
        return this.localVideo;
    }

    public final int getMassMsg() {
        return this.massMsg;
    }

    public final String getMd5() {
        return this.md5;
    }

    @Override // X.C0MXO
    public UrlModel getMediaCoverUrl() {
        return this.poster;
    }

    @Override // X.C0MXP
    public EncryptUrlModel getMediaEncryptCoverUrl() {
        return this.poster;
    }

    public final boolean getNeedVerify() {
        return this.needVerify;
    }

    public final String getOriginFileLocalUri() {
        return this.originFileLocalUri;
    }

    public final EncryptUrlModel getPoster() {
        return this.poster;
    }

    public final EncryptedVideoContent getVideo() {
        return this.video;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAigc() {
        return this.isAigc;
    }

    public final boolean isOnceView() {
        return this.isOnceView;
    }

    public final boolean isSendRaw() {
        return this.isSendRaw;
    }

    public final boolean isXAppMsgVideo() {
        return this.isXAppMsgVideo;
    }

    public final boolean isFromGallery() {
        if (this.fromGallery == 1) {
            return true;
        }
        return false;
    }

    public StoryVideoContent() {
        this.createTimeStamp = Double.valueOf(-1.0d);
    }

    public final boolean canGenerateInline() {
        if (!this.isChangeView && !this.isOnceView) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent copyWithoutRef() {
        StoryVideoContent storyVideoContentCopyWithoutRef = Companion.copyWithoutRef(this);
        storyVideoContentCopyWithoutRef.createTimeStamp = null;
        return storyVideoContentCopyWithoutRef;
    }

    public final boolean hasCaptions() {
        EncryptedVideoContent encryptedVideoContent = this.video;
        if (encryptedVideoContent == null || encryptedVideoContent.getCaptionStatus() != 1) {
            return false;
        }
        return true;
    }

    public final List<String> getCheckPicList() {
        if (this.checkPics == null) {
            this.checkPics = new ArrayList();
        }
        List<String> list = this.checkPics;
        Intrinsics.checkNotNull(list);
        return list;
    }

    public final long getCreateTimeStampLong() {
        try {
            Double d = this.createTimeStamp;
            if (d != null) {
                return (long) d.doubleValue();
            }
            return -1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.mo.sto32", "gctista8lon", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return -1L;
        }
    }

    public final boolean hasLocalVideo() {
        String str = this.localVideo;
        if (str != null && str.length() > 0 && C1900090zR6.LIZ(this.localVideo)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        if (this.checkPics == null || !(!r0.isEmpty()) || this.poster == null || this.video == null) {
            return false;
        }
        return true;
    }

    public final boolean isValidLocalFile() {
        if (IMExtensionsKt.isNonNullOrEmpty(this.localCheckPic) && IMExtensionsKt.isNonNullOrEmpty(this.localPoster) && IMExtensionsKt.isNonNullOrEmpty(this.localVideo)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryInit() {
        /*
            r2 = this;
            boolean r0 = r2.isOnceView
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.im.sdk.abtest.OnceVedioPicNewHintSetting r0 = com.ss.android.ugc.aweme.im.sdk.abtest.OnceVedioPicNewHintSetting.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.OnceVedioPicNewHintSetting.LIZ()
            if (r0 == 0) goto L1d
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838380(0x7f1145ac, float:1.9309982E38)
            java.lang.String r0 = r1.getString(r0)
        L1a:
            r2.msgHint = r0
            return
        L1d:
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131839819(0x7f114b4b, float:1.93129E38)
            java.lang.String r0 = r1.getString(r0)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent.tryInit():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("story_video");
        Bundle extras = sharePackageLIZ.getExtras();
        EncryptUrlModel encryptUrlModel = this.poster;
        if (encryptUrlModel != null) {
            extras.putSerializable("video_cover", encryptUrlModel);
            extras.putInt("aweme_width", this.width);
            extras.putInt("aweme_height", this.height);
            extras.putString(UGCMonitor.TYPE_VIDEO, GsonUtil.LJIIJJI(this.video));
        } else {
            UrlModel urlModel = new UrlModel();
            if (C1900090zR6.LJIILL(this.localCheckPic)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(this.localCheckPic);
                urlModel.setUri(StringBuilderCache.release(sb));
            } else {
                urlModel.setUri(this.localCheckPic);
            }
            extras.putSerializable("video_cover", urlModel);
            extras.putString("localCheckPic", this.localCheckPic);
            extras.putString("localVideo", this.localVideo);
            extras.putString("localPoster", this.localPoster);
        }
        EffectInfo effectInfo = this.effectInfo;
        if (effectInfo != null) {
            extras.putSerializable("key_im_social_ffect_info", effectInfo);
        }
        extras.putBoolean("is_aigc_to_im_share", this.isAigc);
        return sharePackageLIZ;
    }

    public final void setAiType(String str) {
        this.aiType = str;
    }

    public final void setAigc(boolean z) {
        this.isAigc = z;
    }

    public final void setCheckPics(List<String> list) {
        this.checkPics = list;
    }

    public final void setCheckTexts(List<String> list) {
        this.checkTexts = list;
    }

    public final void setCreateTimeStamp(Double d) {
        this.createTimeStamp = d;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setEdited(boolean z) {
        this.edited = z;
    }

    public final void setEffectInfo(EffectInfo effectInfo) {
        this.effectInfo = effectInfo;
    }

    public final void setFromGallery(int i) {
        this.fromGallery = i;
    }

    public final void setHasPlayerCached(boolean z) {
        this.hasPlayerCached = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setInlinePic(String str) {
        this.inlinePic = str;
    }

    public final void setInlineSign(String str) {
        this.inlineSign = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setLocalCheckPic(String str) {
        this.localCheckPic = str;
    }

    public final void setLocalPoster(String str) {
        this.localPoster = str;
    }

    public final void setLocalVideo(String str) {
        this.localVideo = str;
    }

    public final void setMassMsg(int i) {
        this.massMsg = i;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setNeedVerify(boolean z) {
        this.needVerify = z;
    }

    public final void setOnceView(boolean z) {
        this.isOnceView = z;
    }

    public final void setOriginFileLocalUri(String str) {
        this.originFileLocalUri = str;
    }

    public final void setPoster(EncryptUrlModel encryptUrlModel) {
        this.poster = encryptUrlModel;
    }

    public final void setSendRaw(boolean z) {
        this.isSendRaw = z;
    }

    public final void setVideo(EncryptedVideoContent encryptedVideoContent) {
        this.video = encryptedVideoContent;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setXAppMsgVideo(boolean z) {
        this.isXAppMsgVideo = z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        return copyWithoutRef();
    }

    @Override // X.C0MXP
    public UrlModel getMediaCoverUrl(String size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return getDisplayPoster(size);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message != null) {
            if (message.getMsgType() == 92) {
                this.isOnceView = true;
            } else if (message.getMsgType() == 30) {
                C0MZ2.LIZ(this, message);
            }
        }
        super.fillContent(message);
        return this;
    }

    public static final class Companion {
        public final String localVideo(Message message) {
            int size;
            Attachment attachment;
            Intrinsics.checkNotNullParameter(message, "message");
            List<Attachment> attachments = message.getAttachments();
            if (attachments != null) {
                size = attachments.size();
            } else {
                size = 0;
            }
            if (size < 2 || (attachment = message.getAttachments().get(1)) == null) {
                return null;
            }
            return attachment.getLocalPath();
        }

        private final StoryVideoContent fromLocalSharePackage(SharePackage sharePackage) {
            UrlModel urlModel = (UrlModel) sharePackage.getExtras().getSerializable("video_cover");
            if (urlModel == null) {
                return null;
            }
            String uri = urlModel.getUri();
            MediaModel mediaModel = new MediaModel(0L);
            boolean z = true;
            mediaModel.setType(1);
            mediaModel.setFilePath(uri);
            mediaModel.setThumbnail(uri);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAvTools().LJIIZILJ()) {
                MediaHelper.LIZ(MediaHelper.INSTANCE, mediaModel, true, false, null, 12);
            } else if (!C568800MCl.LJFF()) {
                IMLog.i("StoryVideoContent", "fromLocalSharePackage, load toolsPlugin");
                mediaModel = mediaModel;
                z = true;
                MediaHelper.LIZ(MediaHelper.INSTANCE, mediaModel, true, true, null, 8);
            } else {
                IMLog.e("StoryVideoContent", "fromLocalSharePackage, not load toolsPlugin ,not accurateSize");
                platformAbility.getAvTools().LJIIIZ(false, null, null, null);
            }
            return obtain(sharePackage, mediaModel, z);
        }

        @JvmStatic
        public final List<Attachment> obtainAttachmentList(StoryVideoContent storyVideoContent) {
            Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
            Attachment attachment = new Attachment();
            Attachment attachment2 = new Attachment();
            Attachment attachment3 = new Attachment();
            attachment.setIndex(0);
            attachment2.setIndex(1);
            attachment3.setIndex(2);
            attachment.setLocalPath(storyVideoContent.getLocalCheckPic());
            attachment2.setLocalPath(storyVideoContent.getLocalVideo());
            attachment3.setLocalPath(storyVideoContent.getLocalPoster());
            if (storyVideoContent.getNeedVerify()) {
                attachment.setStatus(-1);
                attachment2.setStatus(-1);
                attachment3.setStatus(-1);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            arrayList.add(attachment2);
            arrayList.add(attachment3);
            return arrayList;
        }

        @JvmStatic
        public final StoryVideoContent copyWithoutRef(StoryVideoContent oldContent) {
            Intrinsics.checkNotNullParameter(oldContent, "oldContent");
            StoryVideoContent storyVideoContent = new StoryVideoContent();
            storyVideoContent.type = oldContent.type;
            storyVideoContent.extContent = oldContent.extContent;
            storyVideoContent.createdAt = oldContent.createdAt;
            storyVideoContent.isCard = oldContent.isCard;
            storyVideoContent.rootId = oldContent.rootId;
            storyVideoContent.prevId = oldContent.prevId;
            storyVideoContent.setVideo(oldContent.getVideo());
            storyVideoContent.setPoster(oldContent.getPoster());
            storyVideoContent.setHeight(oldContent.getHeight());
            storyVideoContent.setWidth(oldContent.getWidth());
            storyVideoContent.setCheckPics(oldContent.getCheckPics());
            storyVideoContent.setCheckTexts(oldContent.getCheckTexts());
            storyVideoContent.setFromGallery(oldContent.getFromGallery());
            storyVideoContent.setDuration(oldContent.getDuration());
            storyVideoContent.setMassMsg(oldContent.getMassMsg());
            storyVideoContent.setEffectInfo(oldContent.getEffectInfo());
            storyVideoContent.setMd5(oldContent.getMd5());
            storyVideoContent.setAigc(oldContent.isAigc());
            storyVideoContent.setSendRaw(oldContent.isSendRaw());
            storyVideoContent.setOnceView(oldContent.isOnceView());
            storyVideoContent.setItemId(oldContent.getItemId());
            storyVideoContent.setLocalVideo(oldContent.getLocalVideo());
            storyVideoContent.setLocalCheckPic(oldContent.getLocalCheckPic());
            storyVideoContent.setLocalPoster(oldContent.getLocalPoster());
            storyVideoContent.setNeedVerify(oldContent.getNeedVerify());
            storyVideoContent.setHasPlayerCached(oldContent.getHasPlayerCached());
            storyVideoContent.setXAppMsgVideo(oldContent.isXAppMsgVideo());
            storyVideoContent.setEdited(oldContent.getEdited());
            storyVideoContent.setInlinePic(oldContent.getInlinePic());
            storyVideoContent.setInlineSign(oldContent.getInlineSign());
            return storyVideoContent;
        }

        @JvmStatic
        public final StoryVideoContent fromSharePackage(SharePackage sharePackage) {
            EffectInfo effectInfo;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            if (serializable != null && !(serializable instanceof EncryptUrlModel)) {
                return fromLocalSharePackage(sharePackage);
            }
            StoryVideoContent storyVideoContent = new StoryVideoContent();
            storyVideoContent.setPoster((EncryptUrlModel) sharePackage.getExtras().getSerializable("video_cover"));
            storyVideoContent.setHeight(sharePackage.getExtras().getInt("aweme_height"));
            storyVideoContent.setWidth(sharePackage.getExtras().getInt("aweme_width"));
            if (sharePackage.getExtras().containsKey("key_im_social_ffect_info")) {
                Serializable serializable2 = sharePackage.getExtras().getSerializable("key_im_social_ffect_info");
                if (serializable2 instanceof EffectInfo) {
                    effectInfo = (EffectInfo) serializable2;
                } else {
                    effectInfo = null;
                }
                storyVideoContent.setEffectInfo(effectInfo);
            }
            storyVideoContent.setAigc(sharePackage.getExtras().getBoolean("is_aigc_to_im_share"));
            if (sharePackage.getExtras().containsKey(UGCMonitor.TYPE_VIDEO)) {
                storyVideoContent.setVideo((EncryptedVideoContent) GsonUtil.LJ(EncryptedVideoContent.class, sharePackage.getExtras().getString(UGCMonitor.TYPE_VIDEO)));
            }
            return storyVideoContent;
        }

        @JvmStatic
        public final StoryVideoContent obtain(VideoParam videoParam) {
            EffectInfo effectInfoConvert;
            Intrinsics.checkNotNullParameter(videoParam, "videoParam");
            StoryVideoContent storyVideoContent = new StoryVideoContent();
            storyVideoContent.setCheckTexts(videoParam.getCheckTexts());
            storyVideoContent.setLocalCheckPic(videoParam.getCheckPic());
            storyVideoContent.setLocalPoster(videoParam.getThumbnailPath());
            storyVideoContent.setFromGallery(videoParam.getFromGallery());
            storyVideoContent.setDuration(String.valueOf(videoParam.getDuration() / 1000.0d));
            storyVideoContent.setLocalVideo(MediaHelper.INSTANCE.getAvailableUploadPath(videoParam, 2));
            storyVideoContent.setOriginFileLocalUri(videoParam.getRelativePath());
            storyVideoContent.setMd5(videoParam.getSrcVideoMD5());
            storyVideoContent.setHeight(videoParam.getHeight());
            storyVideoContent.setWidth(videoParam.getWidth());
            storyVideoContent.setAigc(videoParam.isAigc());
            storyVideoContent.setMassMsg(0);
            com.ss.android.ugc.aweme.im.camera.EffectInfo effectInfo = videoParam.getEffectInfo();
            if (effectInfo != null) {
                effectInfoConvert = EffectInfoKt.convert(effectInfo);
            } else {
                effectInfoConvert = null;
            }
            storyVideoContent.setEffectInfo(effectInfoConvert);
            if (videoParam.isOnceView()) {
                storyVideoContent.setOnceView(videoParam.isOnceView());
                storyVideoContent.type = 0;
            } else if (videoParam.isChangeView) {
                storyVideoContent.tryInjectChangeableParam(videoParam);
                if (Intrinsics.areEqual(videoParam.isFromGroup(), Boolean.TRUE)) {
                    storyVideoContent.setFollowBatch(Long.valueOf(videoParam.getFollowBatchId()));
                    return storyVideoContent;
                }
            }
            return storyVideoContent;
        }

        public final String getLocalVideoPath(StoryVideoContent storyVideoContent, Message message) {
            String localVideo;
            if (storyVideoContent != null) {
                localVideo = storyVideoContent.getLocalVideo();
            } else {
                localVideo = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(localVideo)) {
                if (storyVideoContent == null) {
                    return null;
                }
                return storyVideoContent.getLocalVideo();
            }
            if (message == null) {
                return null;
            }
            return localVideo(message);
        }

        @JvmStatic
        public final StoryVideoContent obtain(MediaModel mediaModel, boolean z) {
            Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
            if (!mediaModel.isVideo()) {
                return null;
            }
            StoryVideoContent storyVideoContent = new StoryVideoContent();
            storyVideoContent.setLocalCheckPic(mediaModel.getThumbnail());
            storyVideoContent.setCheckTexts(mediaModel.getCheckTexts());
            storyVideoContent.setLocalVideo(MediaHelper.INSTANCE.getAvailableUploadPath(mediaModel, 2));
            storyVideoContent.setOriginFileLocalUri(mediaModel.getRelativePath());
            storyVideoContent.setLocalPoster(mediaModel.getThumbnail());
            storyVideoContent.setWidth(mediaModel.getWidth());
            storyVideoContent.setHeight(mediaModel.getHeight());
            storyVideoContent.setFromGallery(1);
            storyVideoContent.setDuration(String.valueOf(mediaModel.getDuration() / 1000.0d));
            storyVideoContent.setMassMsg(0);
            storyVideoContent.setNeedVerify(true);
            storyVideoContent.setSendRaw(z);
            storyVideoContent.setEdited(mediaModel.getEdited());
            return storyVideoContent;
        }

        public final void updateContentLocal(StoryVideoContent storyVideoContent, Message message) {
            Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
            Intrinsics.checkNotNullParameter(message, "message");
            List<Attachment> attachments = message.getAttachments();
            if (attachments != null) {
                int i = 0;
                for (Object obj : attachments) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Attachment attachment = (Attachment) obj;
                    if (i == 0) {
                        if (attachment != null && !C1900090zR6.LIZ(storyVideoContent.getLocalCheckPic())) {
                            storyVideoContent.setLocalCheckPic(attachment.getLocalPath());
                        }
                    } else if (i == 1) {
                        if (attachment != null && !C1900090zR6.LIZ(storyVideoContent.getLocalVideo())) {
                            storyVideoContent.setLocalVideo(attachment.getLocalPath());
                        }
                    } else if (i == 2 && attachment != null) {
                        String str = message.getLocalExt().get("origin_video_poster_local_path");
                        if (C1900090zR6.LIZ(str)) {
                            storyVideoContent.setLocalPoster(str);
                        }
                    }
                    i = i2;
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateContentLocal localPoster ");
            sb.append(storyVideoContent.getLocalPoster());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }

        @JvmStatic
        public final StoryVideoContent obtain(SharePackage sharePackage, MediaModel mediaModel, boolean z) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
            StoryVideoContent storyVideoContentObtain = obtain(mediaModel, z);
            if (storyVideoContentObtain != null) {
                if (C0MZA.LIZ() && sharePackage.getExtras().containsKey("create_timestamp")) {
                    storyVideoContentObtain.setCreateTimeStamp(Double.valueOf(sharePackage.getExtras().getDouble("create_timestamp")));
                }
                return storyVideoContentObtain;
            }
            return null;
        }
    }

    public final String getFlexibleDisplayPosterSize(String expectSize) {
        Intrinsics.checkNotNullParameter(expectSize, "expectSize");
        EncryptUrlModel encryptUrlModel = this.poster;
        if (encryptUrlModel == null) {
            return null;
        }
        if (!encryptUrlModel.hasUrlList(expectSize)) {
            expectSize = "";
            if (!encryptUrlModel.hasUrlList("")) {
                expectSize = "large";
                if (!encryptUrlModel.hasUrlList("large")) {
                    expectSize = "medium";
                    if (!encryptUrlModel.hasUrlList("medium")) {
                        expectSize = "thumb";
                        if (!encryptUrlModel.hasUrlList("thumb")) {
                            return null;
                        }
                    }
                }
            }
        }
        return expectSize;
    }

    public final void tryRecordLocalFileFromSharePackage(SharePackage sharePackage) {
        boolean z;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle extras = sharePackage.getExtras();
        this.localCheckPic = extras.getString("localCheckPic");
        this.localVideo = extras.getString("localVideo");
        this.localPoster = extras.getString("localPoster");
        String str = this.md5;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        this.needVerify = z;
    }

    public final UrlModel getDisplayPoster(String str) {
        EncryptUrlModel encryptUrlModel = this.poster;
        if (encryptUrlModel == null) {
            return null;
        }
        if (str == null) {
            if (encryptUrlModel.hasUrlList("")) {
                return getDisplayPoster("");
            }
            EncryptUrlModel encryptUrlModel2 = this.poster;
            if (encryptUrlModel2 != null && encryptUrlModel2.hasUrlList("large")) {
                return getDisplayPoster("large");
            }
            EncryptUrlModel encryptUrlModel3 = this.poster;
            if (encryptUrlModel3 != null && encryptUrlModel3.hasUrlList("medium")) {
                return getDisplayPoster("medium");
            }
            EncryptUrlModel encryptUrlModel4 = this.poster;
            if (encryptUrlModel4 == null || !encryptUrlModel4.hasUrlList("thumb")) {
                return null;
            }
            return getDisplayPoster("thumb");
        }
        UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModel, str);
        if (urlModelConvert == null) {
            return null;
        }
        return urlModelConvert;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryVideoContent(Parcel parcel) {
        EncryptedVideoContent encryptedVideoContent;
        boolean z;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.createTimeStamp = Double.valueOf(-1.0d);
        Serializable serializable = parcel.readSerializable();
        if (serializable instanceof EncryptedVideoContent) {
            encryptedVideoContent = (EncryptedVideoContent) serializable;
        } else {
            encryptedVideoContent = null;
        }
        this.video = encryptedVideoContent;
        this.poster = (EncryptUrlModel) parcel.readParcelable(EncryptUrlModel.class.getClassLoader());
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, getClass().getClassLoader());
        this.checkPics = arrayList;
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, getClass().getClassLoader());
        this.checkTexts = arrayList2;
        this.duration = parcel.readString();
        this.fromGallery = parcel.readInt();
        this.massMsg = parcel.readInt();
        this.md5 = parcel.readString();
        if (parcel.readInt() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.isSendRaw = z;
        this.itemId = parcel.readString();
        this.createTimeStamp = Double.valueOf(parcel.readDouble());
        this.isAigc = parcel.readInt() == 1;
        this.inlinePic = parcel.readString();
        this.inlineSign = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeSerializable(this.video);
        parcel.writeParcelable(this.poster, i);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeList(this.checkPics);
        parcel.writeList(this.checkTexts);
        parcel.writeString(this.duration);
        parcel.writeInt(this.fromGallery);
        parcel.writeInt(this.massMsg);
        parcel.writeString(this.md5);
        parcel.writeInt(this.isSendRaw ? 1 : 0);
        parcel.writeString(this.itemId);
        Double d = this.createTimeStamp;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        parcel.writeDouble(dDoubleValue);
        parcel.writeInt(this.isAigc ? 1 : 0);
        parcel.writeString(this.inlinePic);
        parcel.writeString(this.inlineSign);
    }

    public static /* synthetic */ UrlModel getDisplayPoster$default(StoryVideoContent storyVideoContent, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return storyVideoContent.getDisplayPoster(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDisplayPoster");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (C1712290uYC.LIZ(this, Long.valueOf(this.createdAt)) && z) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114483);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (this instanceof ExchangeVideoContent) {
            return ExchangeMediaContent.generateChangeableMsgHint$default(this, z, true, false, false, 12, null);
        }
        if (C1731260v2n.LIZ(message)) {
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b4c);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String strWrapMsgHint = super.wrapMsgHint(z, z2, str, i, message);
        Intrinsics.checkNotNull(strWrapMsgHint);
        return strWrapMsgHint;
    }
}
