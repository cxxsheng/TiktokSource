package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MZA;
import X.C568800MCl;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangeVideoContent extends StoryVideoContent {

    @SerializedName("real_height")
    public int realHeight;

    @SerializedName("real_width")
    public int realWidth;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<ExchangeVideoContent> CREATOR = new Parcelable.Creator<ExchangeVideoContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExchangeVideoContent[] newArray(int i) {
            return new ExchangeVideoContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExchangeVideoContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExchangeVideoContent(parcel);
        }
    };

    public ExchangeVideoContent() {
    }

    public final int getRealHeight() {
        return this.realHeight;
    }

    public final int getRealWidth() {
        return this.realWidth;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent copyWithoutRef() {
        ExchangeVideoContent exchangeVideoContent = new ExchangeVideoContent();
        exchangeVideoContent.type = this.type;
        exchangeVideoContent.extContent = this.extContent;
        exchangeVideoContent.createdAt = this.createdAt;
        exchangeVideoContent.isCard = this.isCard;
        exchangeVideoContent.rootId = this.rootId;
        exchangeVideoContent.prevId = this.prevId;
        exchangeVideoContent.setVideo(getVideo());
        exchangeVideoContent.setPoster(getPoster());
        exchangeVideoContent.setHeight(getHeight());
        exchangeVideoContent.setWidth(getWidth());
        exchangeVideoContent.setCheckPics(getCheckPics());
        exchangeVideoContent.setCheckTexts(getCheckTexts());
        exchangeVideoContent.setFromGallery(getFromGallery());
        exchangeVideoContent.setDuration(getDuration());
        exchangeVideoContent.setMassMsg(getMassMsg());
        exchangeVideoContent.setMd5(getMd5());
        exchangeVideoContent.setAigc(isAigc());
        exchangeVideoContent.setSendRaw(isSendRaw());
        exchangeVideoContent.setOnceView(isOnceView());
        exchangeVideoContent.setItemId(getItemId());
        exchangeVideoContent.setLocalVideo(getLocalVideo());
        exchangeVideoContent.setLocalCheckPic(getLocalCheckPic());
        exchangeVideoContent.setLocalPoster(getLocalPoster());
        exchangeVideoContent.setNeedVerify(getNeedVerify());
        exchangeVideoContent.setHasPlayerCached(getHasPlayerCached());
        exchangeVideoContent.setXAppMsgVideo(isXAppMsgVideo());
        exchangeVideoContent.setEdited(getEdited());
        exchangeVideoContent.realHeight = this.realHeight;
        exchangeVideoContent.realWidth = this.realWidth;
        exchangeVideoContent.setCreateTimeStamp(null);
        return exchangeVideoContent;
    }

    public final void setRealHeight(int i) {
        this.realHeight = i;
    }

    public final void setRealWidth(int i) {
        this.realWidth = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExchangeVideoContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.realWidth = parcel.readInt();
        this.realHeight = parcel.readInt();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message != null && message.getMsgType() == 116) {
            this.isChangeView = true;
        }
        super.fillContent(message);
        return this;
    }

    public static final class Companion {
        private final ExchangeVideoContent fromLocalSharePackage(SharePackage sharePackage) {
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
                IMLog.i("ExchangeVideoContent", "fromLocalSharePackage, load toolsPlugin");
                mediaModel = mediaModel;
                z = true;
                MediaHelper.LIZ(MediaHelper.INSTANCE, mediaModel, true, true, null, 8);
            } else {
                IMLog.e("ExchangeVideoContent", "fromLocalSharePackage, not load toolsPlugin ,not accurateSize");
                platformAbility.getAvTools().LJIIIZ(false, null, null, null);
            }
            return obtain(sharePackage, mediaModel, z);
        }

        public final ExchangeVideoContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            if (serializable != null && !(serializable instanceof EncryptUrlModel)) {
                return fromLocalSharePackage(sharePackage);
            }
            ExchangeVideoContent exchangeVideoContent = new ExchangeVideoContent();
            exchangeVideoContent.setPoster((EncryptUrlModel) sharePackage.getExtras().getSerializable("video_cover"));
            exchangeVideoContent.setHeight(sharePackage.getExtras().getInt("aweme_height"));
            exchangeVideoContent.setWidth(sharePackage.getExtras().getInt("aweme_width"));
            try {
                if (sharePackage.getExtras().containsKey(UGCMonitor.TYPE_VIDEO)) {
                    exchangeVideoContent.setVideo((EncryptedVideoContent) GsonUtil.LJ(EncryptedVideoContent.class, sharePackage.getExtras().getString(UGCMonitor.TYPE_VIDEO)));
                    return exchangeVideoContent;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.exc17", "fshpac", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return exchangeVideoContent;
        }

        public final ExchangeVideoContent obtain(VideoParam videoParam) {
            Intrinsics.checkNotNullParameter(videoParam, "videoParam");
            ExchangeVideoContent exchangeVideoContent = new ExchangeVideoContent();
            exchangeVideoContent.setCheckTexts(videoParam.getCheckTexts());
            exchangeVideoContent.setLocalCheckPic(videoParam.getCheckPic());
            exchangeVideoContent.setLocalPoster(videoParam.getThumbnailPath());
            exchangeVideoContent.setFromGallery(videoParam.getFromGallery());
            exchangeVideoContent.setDuration(String.valueOf(videoParam.getDuration() / 1000.0d));
            exchangeVideoContent.setLocalVideo(videoParam.getVideoPath());
            exchangeVideoContent.setMd5(videoParam.getSrcVideoMD5());
            exchangeVideoContent.setHeight(videoParam.getHeight());
            exchangeVideoContent.setWidth(videoParam.getWidth());
            exchangeVideoContent.setRealHeight(videoParam.getHeight());
            exchangeVideoContent.setRealWidth(videoParam.getWidth());
            exchangeVideoContent.setMassMsg(0);
            if (videoParam.isOnceView()) {
                exchangeVideoContent.setOnceView(videoParam.isOnceView());
                exchangeVideoContent.type = 0;
            } else if (videoParam.isChangeView) {
                exchangeVideoContent.tryInjectChangeableParam(videoParam);
                return exchangeVideoContent;
            }
            return exchangeVideoContent;
        }

        private final ExchangeVideoContent obtain(MediaModel mediaModel, boolean z) {
            if (!mediaModel.isVideo()) {
                return null;
            }
            ExchangeVideoContent exchangeVideoContent = new ExchangeVideoContent();
            exchangeVideoContent.setLocalCheckPic(mediaModel.getThumbnail());
            exchangeVideoContent.setCheckTexts(mediaModel.getCheckTexts());
            exchangeVideoContent.setLocalVideo(mediaModel.getFilePath());
            exchangeVideoContent.setLocalPoster(mediaModel.getThumbnail());
            exchangeVideoContent.setWidth(mediaModel.getWidth());
            exchangeVideoContent.setHeight(mediaModel.getHeight());
            exchangeVideoContent.setDuration(String.valueOf(mediaModel.getDuration() / 1000.0d));
            exchangeVideoContent.setFromGallery(1);
            exchangeVideoContent.setMassMsg(0);
            exchangeVideoContent.setNeedVerify(true);
            exchangeVideoContent.setSendRaw(z);
            exchangeVideoContent.setEdited(mediaModel.getEdited());
            return exchangeVideoContent;
        }

        private final ExchangeVideoContent obtain(SharePackage sharePackage, MediaModel mediaModel, boolean z) {
            ExchangeVideoContent exchangeVideoContentObtain = obtain(mediaModel, z);
            if (exchangeVideoContentObtain != null) {
                if (C0MZA.LIZ() && sharePackage.getExtras().containsKey("create_timestamp")) {
                    exchangeVideoContentObtain.setCreateTimeStamp(Double.valueOf(sharePackage.getExtras().getDouble("create_timestamp")));
                }
                return exchangeVideoContentObtain;
            }
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent, com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.realWidth);
        parcel.writeInt(this.realHeight);
    }
}
