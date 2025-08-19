package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1737240vCR;
import X.C1739600vGF;
import X.C1740710vI2;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveUseHintContentSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.IDUrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.emoji.model.StickerQuickReply;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGiphyShareMsgHintOptExp;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.random.Random;

/* loaded from: classes29.dex */
public class EmojiContent extends BaseContent implements Parcelable {
    public static final Parcelable.Creator<EmojiContent> CREATOR = new Parcelable.Creator<EmojiContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EmojiContent[] newArray(int i) {
            return new EmojiContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EmojiContent createFromParcel(Parcel parcel) {
            return new EmojiContent(parcel);
        }
    };
    public static String bigEmojiMessageHint = "";

    @SerializedName("activity_scene")
    public String activityScene;

    @SerializedName("animate_url")
    public IDUrlModel animateUrl;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("danmaku_id")
    public String danmakuId;

    @SerializedName("danmaku_text")
    public String danmakuText;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("emoji_from")
    public String emojiFrom;

    @SerializedName("id")
    public String emojiId;

    @SerializedName("emoji_source")
    public String emojiSource;

    @SerializedName("emoji_type")
    public String emojiType;

    @SerializedName("from_emoji_id")
    public String fromEmojiId;

    @SerializedName("height")
    public int height;

    @SerializedName("hint_content")
    public String hintContent;

    @SerializedName("image_id")
    public long imageId;

    @SerializedName("image_type")
    public String imageType;

    @SerializedName("light_icon")
    public String lightIcon;

    @SerializedName("light_id")
    public String lightId;

    @SerializedName("light_url")
    public String lightResUrl;

    @SerializedName("match_uid")
    public String matchUid;

    @SerializedName("message_reply_display_type")
    public int messageReplyDisplayType;

    @SerializedName("package_id")
    public long packageId;

    @SerializedName("potential_static_url_list")
    public List<IDUrlModel> potentialStaticUrlList;

    @SerializedName("replace_nick_user_id")
    public String replaceNickUserId;

    @SerializedName("keyword")
    public String searchKeyword;

    @SerializedName("show_notice")
    public boolean showNotice;

    @SerializedName("source_desc")
    public String sourceDesc;

    @SerializedName("source_schema")
    public String sourceSchema;

    @SerializedName("resource_type")
    public int specialResourceType;

    @SerializedName("sticker_quick_reply")
    public List<StickerQuickReply> stickerQuickReply;

    @SerializedName("sticker_type")
    public int stickerType;

    @SerializedName("top_desc_receiver_v2")
    public String topDescReceiver;

    @SerializedName("top_desc_receiver_v3")
    public String topDescReceiverV3;

    @SerializedName("top_desc_scene_type")
    public int topDescSceneType;

    @SerializedName("top_desc_sender_v2")
    public String topDescSender;

    @SerializedName("top_desc_sender_v3")
    public String topDescSenderV3;

    @SerializedName("top_desc_uid_match")
    public String topDescUidMatch;
    public boolean updateConversationTime;

    @SerializedName("url")
    public IMUrlModel url;

    @SerializedName("version")
    public String version;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IDUrlModel getAnimateUrl() {
        return this.animateUrl;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getEmojiId() {
        return this.emojiId;
    }

    public String getEmojiSource() {
        return this.emojiSource;
    }

    public int getHeight() {
        return this.height;
    }

    public long getImageId() {
        return this.imageId;
    }

    public String getImageType() {
        return this.imageType;
    }

    public String getLightIcon() {
        return this.lightIcon;
    }

    public String getLightId() {
        return this.lightId;
    }

    public String getLightResUrl() {
        return this.lightResUrl;
    }

    public int getMessageReplyDisplayType() {
        return this.messageReplyDisplayType;
    }

    public long getPackageId() {
        return this.packageId;
    }

    public List<IDUrlModel> getPotentialStaticUrlList() {
        return this.potentialStaticUrlList;
    }

    public boolean getShowNotice() {
        return this.showNotice;
    }

    public String getSourceDesc() {
        return this.sourceDesc;
    }

    public String getSourceSchema() {
        return this.sourceSchema;
    }

    public int getSpecialResourceType() {
        return this.specialResourceType;
    }

    public List<StickerQuickReply> getStickerQuickReply() {
        return this.stickerQuickReply;
    }

    public int getStickerType() {
        return this.stickerType;
    }

    public UrlModel getUrl() {
        return this.url;
    }

    public String getVersion() {
        return this.version;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isUpdateConversationTime() {
        return this.updateConversationTime;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent copyWithoutRef() {
        return copy(true, this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return getDisplayName();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (ContentParseSetting.LIZJ().LJ() + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("gif");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putSerializable("video_cover", getUrl());
        extras.putInt("aweme_type", getType());
        return sharePackageLIZ;
    }

    public boolean isUrlValid() {
        IMUrlModel iMUrlModel = this.url;
        if (iMUrlModel != null && iMUrlModel.getUrlList() != null && !this.url.getUrlList().isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        Context contextLIZJ;
        if (TextUtils.isEmpty(bigEmojiMessageHint) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            bigEmojiMessageHint = contextLIZJ.getString(R.string.__res_0x7f113baf);
        }
    }

    public EmojiContent() {
        this.matchUid = "";
        this.topDescUidMatch = "";
        this.topDescSenderV3 = "";
        this.topDescReceiverV3 = "";
        this.replaceNickUserId = "";
        this.sourceDesc = "";
        this.sourceSchema = "";
        this.emojiSource = "";
        this.activityScene = "";
        this.hintContent = "";
        this.danmakuText = "";
        this.danmakuId = "";
        this.updateConversationTime = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (501 == getType()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e99));
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        if (514 == getType()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b53));
            sb2.append("]");
            return StringBuilderCache.release(sb2);
        }
        if (505 == getType()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f111277);
        }
        if (518 == getType()) {
            String hintName = DanmuEmojiSetting.LIZ().getHintName();
            if (TextUtils.isEmpty(hintName)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[");
                sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e43));
                sb3.append("]");
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[");
            sb4.append(hintName);
            sb4.append("]");
            return StringBuilderCache.release(sb4);
        }
        if (507 == getType() && ((Boolean) InteractiveUseHintContentSetting.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(this.hintContent)) {
            if (((Boolean) IMGiphyShareMsgHintOptExp.LIZ.getValue()).booleanValue()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[表情]");
                sb5.append(this.hintContent);
                return StringBuilderCache.release(sb5);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[");
            sb6.append(this.hintContent);
            sb6.append("]");
            return StringBuilderCache.release(sb6);
        }
        if (!StringUtils.isEmpty(getDisplayName())) {
            if (((Boolean) IMGiphyShareMsgHintOptExp.LIZ.getValue()).booleanValue()) {
                if (507 != getType() && 508 != getType() && 511 != getType()) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("[");
                    sb7.append(getDisplayName());
                    sb7.append("]");
                    return StringBuilderCache.release(sb7);
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("[表情]");
                sb8.append(getDisplayName());
                return StringBuilderCache.release(sb8);
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[");
            sb9.append(getDisplayName());
            sb9.append("]");
            return StringBuilderCache.release(sb9);
        }
        super.getMsgHint();
        return bigEmojiMessageHint;
    }

    public void setAnimateUrl(IDUrlModel iDUrlModel) {
        this.animateUrl = iDUrlModel;
    }

    public void setAuthorId(String str) {
        this.authorId = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setEmojiId(String str) {
        this.emojiId = str;
    }

    public void setEmojiSource(String str) {
        this.emojiSource = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImageId(long j) {
        this.imageId = j;
    }

    public void setImageType(String str) {
        this.imageType = str;
    }

    public void setLightIcon(String str) {
        this.lightIcon = str;
    }

    public void setLightId(String str) {
        this.lightId = str;
    }

    public void setLightResUrl(String str) {
        this.lightResUrl = str;
    }

    public void setMessageReplyDisplayType(int i) {
        this.messageReplyDisplayType = i;
    }

    public void setPackageId(long j) {
        this.packageId = j;
    }

    public void setPotentialStaticUrlList(List<IDUrlModel> list) {
        this.potentialStaticUrlList = list;
    }

    public void setShowNotice(boolean z) {
        this.showNotice = z;
    }

    public void setSourceDesc(String str) {
        this.sourceDesc = str;
    }

    public void setSourceSchema(String str) {
        this.sourceSchema = str;
    }

    public void setSpecialResourceType(int i) {
        this.specialResourceType = i;
    }

    public void setStickerQuickReply(List<StickerQuickReply> list) {
        this.stickerQuickReply = list;
    }

    public void setStickerType(int i) {
        this.stickerType = i;
    }

    public void setUpdateConversationTime(boolean z) {
        this.updateConversationTime = z;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setUrl(UrlModel urlModel) {
        this.url = new IMUrlModel(urlModel);
    }

    public static IDUrlModel randomResultOf(List<IDUrlModel> list) {
        if (list != null && !list.isEmpty()) {
            return list.get(Random.Default.nextInt(list.size()));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.base.model.UrlModel getLocalUrl(com.bytedance.im.core.model.Message r13) {
        /*
            r12 = this;
            int r1 = r12.getType()
            r0 = 502(0x1f6, float:7.03E-43)
            r5 = 0
            if (r1 != r0) goto La
            return r5
        La:
            int r3 = r12.getType()
            r2 = 501(0x1f5, float:7.02E-43)
            java.lang.String r1 = "ext_generate_emoji_unique_word"
            r0 = 5
            if (r3 != r2) goto L82
            r6 = 0
            java.lang.String r10 = "0"
            long r8 = r12.imageId
            java.lang.String r11 = r12.imageType
            java.lang.String r2 = X.C1734850v8a.LIZJ(r6, r8, r10, r11)
        L21:
            if (r2 == 0) goto Lda
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            boolean r3 = r3.exists()
            if (r3 == 0) goto Lda
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "file://"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r6.add(r3)
            r5.setUrlList(r6)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r5.setUri(r2)
            if (r13 == 0) goto L81
            int r2 = r13.getMsgType()
            if (r2 != r0) goto L81
            java.util.Map r0 = r13.getExt()
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L81
            r1 = 300(0x12c, float:4.2E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r5.setHeight(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r5.setWidth(r0)
        L81:
            return r5
        L82:
            int r3 = r12.getType()
            r2 = 507(0x1fb, float:7.1E-43)
            if (r3 != r2) goto L9c
            java.lang.String r4 = r12.displayName
            java.lang.String r3 = r12.imageType
            com.ss.android.ugc.aweme.emoji.service.IEmojiService r2 = com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy.get()
            r2.LJJIL()
            X.0vCR r2 = X.C1737240vCR.LIZ
            java.lang.String r2 = r2.LJII(r4, r3)
            goto L21
        L9c:
            if (r13 == 0) goto Lcc
            int r2 = r13.getMsgType()
            if (r2 != r0) goto Lbe
            java.util.Map r2 = r13.getExt()
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto Lbe
            java.util.Map r3 = r13.getLocalExt()
            if (r3 == 0) goto Lda
            java.lang.String r2 = "ext_generate_emoji_local_path"
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L21
        Lbe:
            boolean r2 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJI(r13)
            if (r2 == 0) goto Lcc
            java.lang.String r2 = "ext_generate_danmu_emoji_local_path"
            java.lang.String r2 = r13.getLocalExtValue(r2)
            goto L21
        Lcc:
            long r6 = r12.packageId
            java.lang.String r10 = r12.version
            long r8 = r12.imageId
            java.lang.String r11 = r12.imageType
            java.lang.String r2 = X.C1734850v8a.LIZJ(r6, r8, r10, r11)
            goto L21
        Lda:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent.getLocalUrl(com.bytedance.im.core.model.Message):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    public EmojiContent(Parcel parcel) {
        super(parcel);
        this.matchUid = "";
        this.topDescUidMatch = "";
        this.topDescSenderV3 = "";
        this.topDescReceiverV3 = "";
        this.replaceNickUserId = "";
        this.sourceDesc = "";
        this.sourceSchema = "";
        this.emojiSource = "";
        this.activityScene = "";
        this.hintContent = "";
        this.danmakuText = "";
        this.danmakuId = "";
        this.updateConversationTime = true;
        this.packageId = parcel.readLong();
        this.imageId = parcel.readLong();
        this.imageType = parcel.readString();
        this.version = parcel.readString();
        this.url = (IMUrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.animateUrl = (IDUrlModel) parcel.readParcelable(IDUrlModel.class.getClassLoader());
        if (this.potentialStaticUrlList == null) {
            this.potentialStaticUrlList = new ArrayList();
        }
        parcel.readTypedList(this.potentialStaticUrlList, IDUrlModel.CREATOR);
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.displayName = parcel.readString();
        this.lightId = parcel.readString();
        this.lightIcon = parcel.readString();
        this.lightResUrl = parcel.readString();
        this.emojiId = parcel.readString();
        this.authorId = parcel.readString();
        this.emojiType = parcel.readString();
        this.stickerType = parcel.readInt();
        this.emojiFrom = parcel.readString();
        this.fromEmojiId = parcel.readString();
        this.searchKeyword = parcel.readString();
        this.showNotice = parcel.readByte() != 0;
        this.specialResourceType = parcel.readInt();
        this.topDescSender = parcel.readString();
        this.topDescReceiver = parcel.readString();
        this.matchUid = parcel.readString();
        this.topDescUidMatch = parcel.readString();
        this.topDescSenderV3 = parcel.readString();
        this.topDescReceiverV3 = parcel.readString();
        this.replaceNickUserId = parcel.readString();
        this.topDescSceneType = parcel.readInt();
        this.messageReplyDisplayType = parcel.readInt();
        this.sourceDesc = parcel.readString();
        this.sourceSchema = parcel.readString();
        this.activityScene = parcel.readString();
        this.hintContent = parcel.readString();
        this.danmakuText = parcel.readString();
        this.danmakuId = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.stickerQuickReply = arrayList;
        parcel.readTypedList(arrayList, StickerQuickReply.CREATOR);
    }

    public static EmojiContent obtain(Emoji emoji) {
        if (emoji.getStickerType() == 20) {
            return AudioEmojiContent.obtain(emoji);
        }
        EmojiContent emojiContent = new EmojiContent();
        IDUrlModel iDUrlModelRandomResultOf = randomResultOf(emoji.getStaticUrlList());
        if (emoji.isRandomResultEmojiType() && iDUrlModelRandomResultOf != null) {
            emojiContent.setUrl(iDUrlModelRandomResultOf.getUrlModel());
            emojiContent.setImageId(iDUrlModelRandomResultOf.getId());
            emojiContent.setImageType(iDUrlModelRandomResultOf.getImageType());
        } else {
            emojiContent.setImageId(emoji.getId());
            emojiContent.setImageType(emoji.getAnimateType());
            emojiContent.setUrl(emoji.getAnimateUrl());
        }
        emojiContent.setDisplayName(C1739600vGF.LIZIZ(emoji));
        emojiContent.setPackageId(emoji.getResourcesId());
        emojiContent.setVersion(emoji.getVersion());
        emojiContent.setWidth(emoji.getWidth());
        emojiContent.setHeight(emoji.getHeight());
        emojiContent.setSourceDesc(emoji.getSourceDesc());
        emojiContent.setSourceSchema(emoji.getSourceSchema());
        emojiContent.activityScene = emoji.getActivityScene();
        emojiContent.hintContent = emoji.getHintContent();
        emojiContent.danmakuText = emoji.getDanmakuText();
        emojiContent.danmakuId = emoji.getDanmakuId();
        String singleHeyCanId = emoji.getSingleHeyCanId();
        if (singleHeyCanId == null || singleHeyCanId.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(emoji.getId());
            sb.append("");
            singleHeyCanId = StringBuilderCache.release(sb);
        }
        emojiContent.setEmojiId(singleHeyCanId);
        emojiContent.setAuthorId(emoji.getAuthorId());
        if (emoji.isRandomResultEmojiType()) {
            IDUrlModel iDUrlModel = new IDUrlModel();
            iDUrlModel.setId(emoji.getId());
            iDUrlModel.setImageType(emoji.getAnimateType());
            iDUrlModel.setUrlModel(emoji.getAnimateUrl());
            emojiContent.setAnimateUrl(iDUrlModel);
            emojiContent.setPotentialStaticUrlList(emoji.getStaticUrlList());
        }
        if (emoji.getStickerType() == 2) {
            emojiContent.setType(501);
        } else if (emoji.getStickerType() == 12) {
            emojiContent.setType(507);
            if (emoji.isSpecialEmojiType()) {
                emojiContent.setSpecialResourceType(emoji.getResourceType());
                return emojiContent;
            }
        } else {
            if (emoji.getStickerType() == 13) {
                emojiContent.setType(508);
                return emojiContent;
            }
            if (emoji.getStickerType() != 14 && !"heycan_others".equals(emoji.getStickerInfoSource())) {
                if (emoji.getStickerType() == 18) {
                    emojiContent.setType(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
                    return emojiContent;
                }
                if (emoji.getStickerType() == 19) {
                    emojiContent.setType(515);
                    return emojiContent;
                }
                if (emoji.getStickerType() == 21) {
                    emojiContent.setType(516);
                    return emojiContent;
                }
                if (emoji.getStickerType() == 22) {
                    emojiContent.setType(518);
                    return emojiContent;
                }
                if (emoji.getStickerType() == 23) {
                    emojiContent.setType(519);
                    return emojiContent;
                }
                emojiContent.setType(LivePhotoEditExperiments.DEFAULT);
                return emojiContent;
            }
            emojiContent.setType(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
            return emojiContent;
        }
        return emojiContent;
    }

    public static EmojiContent copy(boolean z, EmojiContent emojiContent) {
        EmojiContent emojiContent2 = new EmojiContent();
        emojiContent2.setDisplayName(emojiContent.displayName);
        emojiContent2.setPackageId(emojiContent.packageId);
        emojiContent2.setVersion(emojiContent.version);
        emojiContent2.setWidth(emojiContent.width);
        emojiContent2.setHeight(emojiContent.height);
        emojiContent2.setAnimateUrl(emojiContent.animateUrl);
        emojiContent2.setPotentialStaticUrlList(emojiContent.potentialStaticUrlList);
        emojiContent2.setType(emojiContent.type);
        emojiContent2.setSpecialResourceType(emojiContent.specialResourceType);
        if (z) {
            emojiContent2.setUrl(emojiContent.url);
            emojiContent2.setImageId(emojiContent.imageId);
            emojiContent2.setImageType(emojiContent.imageType);
            return emojiContent2;
        }
        IDUrlModel iDUrlModelRandomResultOf = randomResultOf(emojiContent2.potentialStaticUrlList);
        if (iDUrlModelRandomResultOf != null) {
            emojiContent2.setUrl(iDUrlModelRandomResultOf.getUrlModel());
            emojiContent2.setImageId(iDUrlModelRandomResultOf.getId());
            emojiContent2.setImageType(iDUrlModelRandomResultOf.getImageType());
            return emojiContent2;
        }
        IMLog.LIZJ("EmojiContent.copy 随机结果集缺失，无法random");
        return emojiContent2;
    }

    public static EmojiContent obtain(Emoji emoji, int i) {
        EmojiContent emojiContent = new EmojiContent();
        emojiContent.setUrl(emoji.getAnimateUrl());
        emojiContent.setImageId(emoji.getId());
        emojiContent.setDisplayName(C1739600vGF.LIZIZ(emoji));
        emojiContent.setImageType(emoji.getAnimateType());
        emojiContent.setPackageId(emoji.getResourcesId());
        emojiContent.setVersion(emoji.getVersion());
        emojiContent.setWidth(emoji.getWidth());
        emojiContent.setHeight(emoji.getHeight());
        emojiContent.setType(i);
        return emojiContent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeBaseToParcel(parcel, i);
        parcel.writeLong(this.packageId);
        parcel.writeLong(this.imageId);
        parcel.writeString(this.imageType);
        parcel.writeString(this.version);
        parcel.writeParcelable(this.url, i);
        parcel.writeParcelable(this.animateUrl, i);
        parcel.writeTypedList(this.potentialStaticUrlList);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.displayName);
        parcel.writeString(this.lightId);
        parcel.writeString(this.lightIcon);
        parcel.writeString(this.lightResUrl);
        parcel.writeString(this.emojiId);
        parcel.writeString(this.authorId);
        parcel.writeString(this.emojiType);
        parcel.writeInt(this.stickerType);
        parcel.writeString(this.emojiFrom);
        parcel.writeString(this.fromEmojiId);
        parcel.writeString(this.searchKeyword);
        parcel.writeByte(this.showNotice ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.specialResourceType);
        parcel.writeString(this.topDescSender);
        parcel.writeString(this.topDescReceiver);
        parcel.writeString(this.matchUid);
        parcel.writeString(this.topDescUidMatch);
        parcel.writeString(this.topDescSenderV3);
        parcel.writeString(this.topDescReceiverV3);
        parcel.writeString(this.replaceNickUserId);
        parcel.writeInt(this.topDescSceneType);
        parcel.writeInt(this.messageReplyDisplayType);
        parcel.writeString(this.sourceDesc);
        parcel.writeString(this.sourceSchema);
        parcel.writeString(this.activityScene);
        parcel.writeString(this.hintContent);
        parcel.writeString(this.danmakuText);
        parcel.writeString(this.danmakuId);
        parcel.writeTypedList(this.stickerQuickReply);
    }

    public UrlModel getLocalPathUrlModel(String str, long j, String str2) {
        if (j == 0) {
            return null;
        }
        EmojiServiceProxy.get().LJJIL();
        String strLJII = C1737240vCR.LIZ.LJII(str, str2);
        if (!new File(strLJII).exists()) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(strLJII);
        arrayList.add(StringBuilderCache.release(sb));
        urlModel.setUrlList(arrayList);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("file://");
        sb2.append(strLJII);
        urlModel.setUri(StringBuilderCache.release(sb2));
        return urlModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (getType() == 504) {
            if (z) {
                this.msgHint = contextLIZJ.getString(R.string.__res_0x7f1112d7);
            } else if (i == IMEnum.ConversationType.GROUP_CHAT) {
                this.msgHint = contextLIZJ.getString(R.string.__res_0x7f1112d4);
            } else {
                this.msgHint = contextLIZJ.getString(R.string.__res_0x7f1112dd);
            }
            return this.msgHint;
        }
        return getMsgHint();
    }
}
