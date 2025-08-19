package com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model;

import X.C010T;
import X.C0MGX;
import X.C0MYH;
import X.C0MZL;
import X.C1707020uPh;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C559630LqQ;
import X.C569720MFz;
import X.C572880MSd;
import X.C575400Mal;
import X.C576670Mco;
import X.InterfaceC558570Loi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ContentFuncExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherImgInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RefMsgHint {
    public static final C576670Mco Companion = new Object() { // from class: X.0Mco
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public transient Message currentMsg;
    public transient ExternalRefInfo externalRefInfo;

    @SerializedName("a:s_async_hide_status")
    @Expose(deserialize = true, serialize = false)
    public String hideStatus;

    @SerializedName("a:s_async_hide_msg")
    @Expose(deserialize = true, serialize = false)
    public String hideTips;
    public transient InvalidReason invalidReason;

    @SerializedName("is_edit")
    public Boolean isEdit;
    public transient boolean isInvalid;
    public transient boolean isRefMsgVisible;

    @SerializedName("itemId")
    public String itemId;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("refmsg_content")
    public JsonElement rawRefMsgContent;
    public transient int refMode;
    public transient BaseContent refMsgContent;
    public transient long refMsgId;
    public transient long refMsgIndex;

    @SerializedName("ref_msg_punish")
    public String refMsgPunish;

    @SerializedName("refmsg_sec_uid")
    public String refMsgSecUid;
    public transient MessageStatus refMsgStatus;

    @SerializedName("refmsg_type")
    public int refMsgType;

    @SerializedName("refmsg_uid")
    public String refMsgUid;

    @SerializedName("scene_type")
    public int sceneType;

    @SerializedName("version")
    public int version;

    private final void reportGetUrlModelResult(String str, boolean z, boolean z2, String str2, String str3) {
    }

    public final String getContent() {
        return this.content;
    }

    public final Message getCurrentMsg() {
        return this.currentMsg;
    }

    public final ExternalRefInfo getExternalRefInfo() {
        return this.externalRefInfo;
    }

    public final String getHideStatus() {
        return this.hideStatus;
    }

    public final String getHideTips() {
        return this.hideTips;
    }

    public final InvalidReason getInvalidReason() {
        return this.invalidReason;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final JsonElement getRawRefMsgContent() {
        return this.rawRefMsgContent;
    }

    public final int getRefMode() {
        return this.refMode;
    }

    public final BaseContent getRefMsgContent() {
        return this.refMsgContent;
    }

    public final long getRefMsgId() {
        return this.refMsgId;
    }

    public final long getRefMsgIndex() {
        return this.refMsgIndex;
    }

    public final String getRefMsgPunish() {
        return this.refMsgPunish;
    }

    public final String getRefMsgSecUid() {
        return this.refMsgSecUid;
    }

    public final MessageStatus getRefMsgStatus() {
        return this.refMsgStatus;
    }

    public final int getRefMsgType() {
        return this.refMsgType;
    }

    public final String getRefMsgUid() {
        return this.refMsgUid;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final int getVersion() {
        return this.version;
    }

    public final Boolean isEdit() {
        return this.isEdit;
    }

    public final boolean isInvalid() {
        return this.isInvalid;
    }

    public final boolean isRefMsgVisible() {
        return this.isRefMsgVisible;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InvalidReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InvalidReason[] $VALUES;
        public static final InvalidReason HIDE_HISTORY_REF_MSG;

        public static EnumEntries<InvalidReason> getEntries() {
            return $ENTRIES;
        }

        public static InvalidReason[] values() {
            return (InvalidReason[]) $VALUES.clone();
        }

        static {
            InvalidReason invalidReason = new InvalidReason();
            HIDE_HISTORY_REF_MSG = invalidReason;
            InvalidReason[] invalidReasonArr = {invalidReason};
            $VALUES = invalidReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(invalidReasonArr);
        }

        public static InvalidReason valueOf(String str) {
            return (InvalidReason) Enum.valueOf(InvalidReason.class, str);
        }
    }

    public final boolean isExternalRefMode() {
        if (this.refMode == 3) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ <T extends BaseContent> T obtainRefMsgContent() {
        T t2 = (T) getRefMsgContent();
        Intrinsics.reifiedOperationMarker(2, "T");
        return t2;
    }

    public RefMsgHint() {
        this.nickname = "";
        this.content = "";
        this.itemId = "";
        this.refMsgSecUid = "";
        this.refMsgStatus = MessageStatus.AVAILABLE;
        this.isRefMsgVisible = true;
    }

    public final String getRefContentTitle() {
        BaseContent refMsgContent = getRefMsgContent();
        if (!(refMsgContent instanceof BaseContent)) {
            refMsgContent = null;
        }
        if (refMsgContent instanceof ShareAwemeContent) {
            String title = ((ShareAwemeContent) refMsgContent).getTitle();
            if (title == null) {
                return "";
            }
            return title;
        }
        if (refMsgContent instanceof RefContent) {
            String title2 = ((RefContent) refMsgContent).getTitle();
            if (title2 == null) {
                return "";
            }
            return title2;
        }
        String str = this.content;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean isBulletWithAwemeMedia() {
        ImBulletViewContent imBulletViewContent;
        String itemId;
        BaseContent refMsgContent = getRefMsgContent();
        if (!(refMsgContent instanceof BaseContent)) {
            refMsgContent = null;
        }
        if (this.refMsgType != 110 || !(refMsgContent instanceof ImBulletViewContent) || (itemId = (imBulletViewContent = (ImBulletViewContent) refMsgContent).getItemId()) == null || itemId.length() == 0 || !ArraysKt___ArraysKt.contains(C010T.LIZ(), imBulletViewContent.getType())) {
            return false;
        }
        return true;
    }

    public final float getCoverHeight() {
        int height;
        BaseContent refMsgContent = getRefMsgContent();
        if (!(refMsgContent instanceof BaseContent)) {
            refMsgContent = null;
        }
        if (refMsgContent instanceof ShareAwemeContent) {
            return ((ShareAwemeContent) refMsgContent).getHeight();
        }
        if (refMsgContent instanceof RefContent) {
            return ((RefContent) refMsgContent).getHeight();
        }
        if (refMsgContent instanceof StoryPictureContent) {
            return ((StoryPictureContent) refMsgContent).getHeight();
        }
        if (refMsgContent instanceof ExchangeVideoContent) {
            ExchangeVideoContent exchangeVideoContent = (ExchangeVideoContent) refMsgContent;
            if (exchangeVideoContent.getRealWidth() > 0 && exchangeVideoContent.getRealHeight() > 0) {
                height = exchangeVideoContent.getRealHeight();
            } else {
                height = exchangeVideoContent.getHeight();
            }
            return height;
        }
        if (refMsgContent instanceof StoryVideoContent) {
            return ((StoryVideoContent) refMsgContent).getHeight();
        }
        if (refMsgContent instanceof ShareCloseFriendContent) {
            return ((ShareCloseFriendContent) refMsgContent).getHeight();
        }
        return 0.0f;
    }

    public final float getCoverWidth() {
        int width;
        BaseContent refMsgContent = getRefMsgContent();
        if (!(refMsgContent instanceof BaseContent)) {
            refMsgContent = null;
        }
        if (refMsgContent instanceof ShareAwemeContent) {
            return ((ShareAwemeContent) refMsgContent).getWidth();
        }
        if (refMsgContent instanceof RefContent) {
            return ((RefContent) refMsgContent).getWidth();
        }
        if (refMsgContent instanceof StoryPictureContent) {
            return ((StoryPictureContent) refMsgContent).getWidth();
        }
        if (refMsgContent instanceof ExchangeVideoContent) {
            ExchangeVideoContent exchangeVideoContent = (ExchangeVideoContent) refMsgContent;
            if (exchangeVideoContent.getRealWidth() > 0 && exchangeVideoContent.getRealHeight() > 0) {
                width = exchangeVideoContent.getRealWidth();
            } else {
                width = exchangeVideoContent.getWidth();
            }
            return width;
        }
        if (refMsgContent instanceof StoryVideoContent) {
            return ((StoryVideoContent) refMsgContent).getWidth();
        }
        if (refMsgContent instanceof ShareCloseFriendContent) {
            return ((ShareCloseFriendContent) refMsgContent).getWidth();
        }
        return 0.0f;
    }

    public final String getRefItemId() {
        BaseContent refMsgContent = getRefMsgContent();
        if (!(refMsgContent instanceof BaseContent)) {
            refMsgContent = null;
        }
        if (refMsgContent instanceof ShareAwemeContent) {
            return ((ShareAwemeContent) refMsgContent).getItemId();
        }
        if (refMsgContent instanceof RefContent) {
            return ((RefContent) refMsgContent).getItemId();
        }
        if (refMsgContent instanceof ShareCloseFriendContent) {
            return ((ShareCloseFriendContent) refMsgContent).getItemId();
        }
        if (refMsgContent instanceof ShareLongVideoContent) {
            return ((ShareLongVideoContent) refMsgContent).getAwemeId();
        }
        if (refMsgContent instanceof StoryPictureContent) {
            if (!C1707020uPh.LIZ()) {
                return null;
            }
            return ((StoryPictureContent) refMsgContent).getItemId();
        }
        if (refMsgContent instanceof StoryVideoContent) {
            if (!C1707020uPh.LIZ()) {
                return null;
            }
            return ((StoryVideoContent) refMsgContent).getItemId();
        }
        if (refMsgContent instanceof ImBulletViewContent) {
            return ((ImBulletViewContent) refMsgContent).getItemId();
        }
        if (!(refMsgContent instanceof CommentShareContent)) {
            return null;
        }
        return ((CommentShareContent) refMsgContent).getAwemeId();
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCurrentMsg(Message message) {
        this.currentMsg = message;
    }

    public final void setEdit(Boolean bool) {
        this.isEdit = bool;
    }

    public final void setExternalRefInfo(ExternalRefInfo externalRefInfo) {
        this.externalRefInfo = externalRefInfo;
    }

    public final void setHideStatus(String str) {
        this.hideStatus = str;
    }

    public final void setHideTips(String str) {
        this.hideTips = str;
    }

    public final void setInvalid(boolean z) {
        this.isInvalid = z;
    }

    public final void setInvalidReason(InvalidReason invalidReason) {
        this.invalidReason = invalidReason;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setRefMode(int i) {
        this.refMode = i;
    }

    public final void setRefMsgId(long j) {
        this.refMsgId = j;
    }

    public final void setRefMsgIndex(long j) {
        this.refMsgIndex = j;
    }

    public final void setRefMsgPunish(String str) {
        this.refMsgPunish = str;
    }

    public final void setRefMsgSecUid(String str) {
        this.refMsgSecUid = str;
    }

    public final void setRefMsgType(int i) {
        this.refMsgType = i;
    }

    public final void setRefMsgUid(String str) {
        this.refMsgUid = str;
    }

    public final void setRefMsgVisible(boolean z) {
        this.isRefMsgVisible = z;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public RefMsgHint(int i) {
        this();
        this.refMode = i;
    }

    public final void setRefMsgStatus(MessageStatus messageStatus) {
        Intrinsics.checkNotNullParameter(messageStatus, "<set-?>");
        this.refMsgStatus = messageStatus;
    }

    private final String getRefGIFSize(EncryptUrlModel encryptUrlModel) {
        if (encryptUrlModel == null) {
            return "thumb";
        }
        String str = "";
        if (!encryptUrlModel.hasUrlList("")) {
            str = "large";
            if (!encryptUrlModel.hasUrlList("large")) {
                str = "medium";
                if (!encryptUrlModel.hasUrlList("medium")) {
                    return "thumb";
                }
            }
        }
        return str;
    }

    private final UrlModel getAwemeContentCover(ShareAwemeContent shareAwemeContent, UrlModel urlModel) {
        UrlModel coverUrlV2;
        if ((shareAwemeContent instanceof SharePhotosContent) && (coverUrlV2 = ((SharePhotosContent) shareAwemeContent).getCoverUrlV2()) != null) {
            urlModel = coverUrlV2;
        }
        UrlModel urlModelCopy = urlModel.copy();
        Intrinsics.checkNotNull(urlModelCopy);
        C0MYH.LIZ(urlModelCopy);
        return urlModelCopy;
    }

    public final void optionRefMsgContent(BaseContent baseContent, boolean z) {
        JsonPrimitive jsonPrimitive;
        this.refMsgContent = baseContent;
        if (z) {
            try {
                jsonPrimitive = new JsonPrimitive(GsonUtil.LJIIJ(baseContent).toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.ref4.mo.ref26", "opt2ref3mscon2", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C559630LqQ.LJFF(message, false, false, false, 14);
                jsonPrimitive = null;
            }
            this.rawRefMsgContent = jsonPrimitive;
        }
    }

    public final C0MZL generateCoverUrlModelWrapper(Message msg, BaseContent baseContent) {
        ImBulletViewContent imBulletViewContent;
        String itemId;
        boolean z;
        String size;
        boolean z2;
        boolean z3;
        int iIntValue;
        String backImageUrl;
        ShootTogetherImgInfo shootTogetherImgInfo;
        boolean z4;
        boolean z5;
        boolean z6;
        BaseContent refMsgContent = baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = null;
        UrlModel awemeContentCover = null;
        url = null;
        EncryptUrlModel url = null;
        String str2 = null;
        if (refMsgContent == null) {
            refMsgContent = getRefMsgContent();
            if (!(refMsgContent instanceof BaseContent)) {
                refMsgContent = null;
            }
        }
        if (refMsgContent instanceof ShareAwemeContent) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            ShareAwemeContent shareAwemeContent = (ShareAwemeContent) refMsgContent;
            shareAwemeContent.getItemId();
            UrlModel coverUrl = shareAwemeContent.getCoverUrl();
            shareAwemeContent.getUser();
            iChatRoomServiceLIZIZ.LLJI(coverUrl, msg);
            if (coverUrl != null) {
                awemeContentCover = getAwemeContentCover(shareAwemeContent, coverUrl);
            }
            UrlModel urlModel = awemeContentCover;
            String itemId2 = shareAwemeContent.getItemId();
            if (itemId2 != null && itemId2.length() != 0 && !ContentFuncExtKt.isLongArticle(shareAwemeContent)) {
                z6 = false;
            } else {
                z6 = true;
            }
            return new C0MZL(urlModel, null, z6, false, shareAwemeContent.getUser(), 106);
        }
        if (refMsgContent instanceof RefContent) {
            RefContent refContent = (RefContent) refMsgContent;
            int type = refContent.getType();
            if (type != 8300) {
                if (type != 8301 && type != 8304) {
                    IMUrlModel coverUrl2 = refContent.getCoverUrl();
                    String itemId3 = refContent.getItemId();
                    if (itemId3 != null && itemId3.length() != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    return new C0MZL(coverUrl2, null, z5, false, refContent.getUser(), 106);
                }
                return new C0MZL(refContent.getCoverUrl(), null, true, false, refContent.getUser(), 106);
            }
            IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
            refContent.getItemId();
            IMUrlModel coverUrl3 = refContent.getCoverUrl();
            refContent.getUser();
            iChatRoomServiceLIZIZ2.LLJI(coverUrl3, msg);
            String itemId4 = refContent.getItemId();
            if (itemId4 != null && itemId4.length() != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            return new C0MZL(coverUrl3, null, z4, false, refContent.getUser(), 106);
        }
        if (refMsgContent instanceof ShootTogetherContent) {
            ShootTogetherContent shootTogetherContent = (ShootTogetherContent) refMsgContent;
            Integer mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus != null && mixPhotosStatus.intValue() == 3) {
                List<ShootTogetherImgInfo> mixedImages = shootTogetherContent.getMixedImages();
                if (mixedImages != null) {
                    if (mixedImages.size() > 0) {
                        shootTogetherImgInfo = mixedImages.get(0);
                    } else {
                        shootTogetherImgInfo = null;
                    }
                    ShootTogetherImgInfo shootTogetherImgInfo2 = shootTogetherImgInfo;
                    if (shootTogetherImgInfo2 != null) {
                        url = shootTogetherImgInfo2.getUrl();
                    }
                }
                return new C0MZL(C0MGX.LJ(EncryptUrlModel.convert(url, "medium"), ""), null, true, false, null, 106);
            }
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            Integer mixPhotosStatus2 = shootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus2 != null) {
                iIntValue = mixPhotosStatus2.intValue();
            } else {
                iIntValue = 0;
            }
            C569720MFz c569720MFzLIZLLL = ShootTogetherHelper.LIZLLL(iIntValue);
            StyleInfo styleInfo = shootTogetherContent.getStyleInfo();
            if (((styleInfo != null && (backImageUrl = styleInfo.getBackImageUrl()) != null && backImageUrl.length() != 0) || (backImageUrl = c569720MFzLIZLLL.LIZ) != null) && C1748690vUu.LIZ(backImageUrl)) {
                UrlModel urlModel2 = new UrlModel();
                ArrayList arrayList = new ArrayList();
                arrayList.add(backImageUrl);
                urlModel2.setUrlList(arrayList);
                return new C0MZL(urlModel2, null, true, false, null, 106);
            }
            return new C0MZL(null, Integer.valueOf(c569720MFzLIZLLL.LIZIZ), true, false, null, 104);
        }
        if (refMsgContent instanceof StoryPictureContent) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) refMsgContent;
            if (storyPictureContent.getType() == 2703) {
                size = getRefGIFSize(storyPictureContent.getOriginUrl());
            } else {
                Pair<Integer, Integer> pairLJFF = MediaViewSizeHelper.LJFF(this);
                pairLJFF.getFirst().intValue();
                pairLJFF.getSecond().intValue();
                ClarityGear clarityGearLJI = LongPictureLoadUtil.LJI(refMsgContent);
                InterfaceC558570Loi originUrl = storyPictureContent.getOriginUrl();
                if (originUrl == null) {
                    originUrl = new C572880MSd();
                }
                size = C575400Mal.LIZIZ(clarityGearLJI, originUrl, "StoryPictureContent").getSize();
            }
            String strFlexibleGetUrlSize = storyPictureContent.flexibleGetUrlSize(size);
            UrlModel urlModelConvert = EncryptUrlModel.convert(storyPictureContent.getOriginUrl(), strFlexibleGetUrlSize);
            if (urlModelConvert != null) {
                str2 = strFlexibleGetUrlSize;
            }
            if (storyPictureContent.getOriginUrl() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            reportGetUrlModelResult("StoryPictureContent", z2, true, size, str2);
            if (storyPictureContent.getType() == 2703) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new C0MZL(urlModelConvert, null, true, z3, null, 98);
        }
        if (refMsgContent instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) refMsgContent;
            String flexibleDisplayPosterSize = storyVideoContent.getFlexibleDisplayPosterSize("medium");
            UrlModel urlModelConvert2 = EncryptUrlModel.convert(storyVideoContent.getPoster(), flexibleDisplayPosterSize);
            if (urlModelConvert2 != null) {
                str = flexibleDisplayPosterSize;
            }
            if (storyVideoContent.getPoster() == null) {
                z = true;
            } else {
                z = false;
            }
            reportGetUrlModelResult("StoryVideoContent", z, true, "medium", str);
            return new C0MZL(urlModelConvert2, null, false, false, null, 42);
        }
        if (refMsgContent instanceof EmojiContent) {
            EmojiContent emojiContent = (EmojiContent) refMsgContent;
            UrlModel localUrl = emojiContent.getLocalUrl(msg);
            if (localUrl == null) {
                localUrl = emojiContent.getUrl();
            }
            return new C0MZL(localUrl, null, true, false, null, 106);
        }
        if (refMsgContent instanceof OnlyPictureContent) {
            OnlyPictureContent onlyPictureContent = (OnlyPictureContent) refMsgContent;
            return new C0MZL(C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath()), null, true, false, null, 106);
        }
        if (refMsgContent instanceof ShareCloseFriendContent) {
            ShareCloseFriendContent shareCloseFriendContent = (ShareCloseFriendContent) refMsgContent;
            return new C0MZL(shareCloseFriendContent.getCoverUrl(), null, shareCloseFriendContent.isPic(), false, null, 106);
        }
        if (refMsgContent instanceof ShareLongVideoContent) {
            return new C0MZL(((ShareLongVideoContent) refMsgContent).getCover(), null, false, false, null, 106);
        }
        if (!(refMsgContent instanceof ImBulletViewContent) || (itemId = (imBulletViewContent = (ImBulletViewContent) refMsgContent).getItemId()) == null || itemId.length() == 0 || imBulletViewContent.getCoverUrl() == null) {
            return null;
        }
        return new C0MZL(imBulletViewContent.getCoverUrl(), null, false, false, null, 106);
    }
}
