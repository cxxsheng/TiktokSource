package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0G0H;
import X.C0MGZ;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C559630LqQ;
import X.C568800MCl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public class ShootTogetherContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("mix_photo_wait_generate_text")
    public String mixPhotoWaitGenerateText;
    public transient List<ShootTogetherImgInfo> mixedImages;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("style_info")
    public StyleInfo styleInfo;
    public transient List<CollaboratePhotosUserInfo> userInfo;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description = "";

    @SerializedName("play_id")
    public Long playID = 0L;
    public transient String mixStyle = "";
    public transient Integer playProgressNumerator = 0;
    public transient Integer playProgressDenominator = 0;
    public transient Integer mixPhotosStatus = 0;
    public transient String photoType = "0";

    public final String getDescription() {
        return this.description;
    }

    public final String getMixPhotoWaitGenerateText() {
        return this.mixPhotoWaitGenerateText;
    }

    public final Integer getMixPhotosStatus() {
        return this.mixPhotosStatus;
    }

    public final String getMixStyle() {
        return this.mixStyle;
    }

    public final List<ShootTogetherImgInfo> getMixedImages() {
        return this.mixedImages;
    }

    public final String getPhotoType() {
        return this.photoType;
    }

    public final Long getPlayID() {
        return this.playID;
    }

    public final Integer getPlayProgressDenominator() {
        return this.playProgressDenominator;
    }

    public final Integer getPlayProgressNumerator() {
        return this.playProgressNumerator;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final StyleInfo getStyleInfo() {
        return this.styleInfo;
    }

    public final List<CollaboratePhotosUserInfo> getUserInfo() {
        return this.userInfo;
    }

    public final boolean needEncrypt() {
        String str = this.photoType;
        if (str != null && !Intrinsics.areEqual(str, "0")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.description;
        if (str == null) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a2c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }

    public boolean shouldInsertToFeed() {
        Integer num = this.mixPhotosStatus;
        if (num != null && num.intValue() == 3 && C1748690vUu.LIZIZ(this.userInfo)) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            if (!ShootTogetherHelper.LJIIIZ(false)) {
                return true;
            }
        }
        return false;
    }

    public boolean shouldShowPublishInFeedDetail() {
        Boolean boolLJIIIIZZ;
        List<CollaboratePhotosUserInfo> list;
        long jLIZLLL = C568800MCl.LIZLLL();
        if (this.userInfo == null) {
            return false;
        }
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        C0MGZ c0mgzLJFF = ShootTogetherHelper.LJFF();
        if (c0mgzLJFF != null && (boolLJIIIIZZ = c0mgzLJFF.LJIIIIZZ()) != null && (!boolLJIIIIZZ.booleanValue()) && (list = this.userInfo) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Long uid = ((CollaboratePhotosUserInfo) next).getUid();
                if (uid != null && uid.longValue() == jLIZLLL) {
                    if (next != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setMixPhotoWaitGenerateText(String str) {
        this.mixPhotoWaitGenerateText = str;
    }

    public final void setMixPhotosStatus(Integer num) {
        this.mixPhotosStatus = num;
    }

    public final void setMixStyle(String str) {
        this.mixStyle = str;
    }

    public final void setMixedImages(List<ShootTogetherImgInfo> list) {
        this.mixedImages = list;
    }

    public final void setPhotoType(String str) {
        this.photoType = str;
    }

    public final void setPlayID(Long l) {
        this.playID = l;
    }

    public final void setPlayProgressDenominator(Integer num) {
        this.playProgressDenominator = num;
    }

    public final void setPlayProgressNumerator(Integer num) {
        this.playProgressNumerator = num;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setStyleInfo(StyleInfo styleInfo) {
        this.styleInfo = styleInfo;
    }

    public final void setUserInfo(List<CollaboratePhotosUserInfo> list) {
        this.userInfo = list;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        ShootTogetherContent shootTogetherContent = new ShootTogetherContent();
        shootTogetherContent.type = this.type;
        shootTogetherContent.description = this.description;
        shootTogetherContent.pushDetail = this.pushDetail;
        shootTogetherContent.playID = this.playID;
        shootTogetherContent.mixPhotoWaitGenerateText = this.mixPhotoWaitGenerateText;
        shootTogetherContent.styleInfo = this.styleInfo;
        return shootTogetherContent;
    }

    public static final class Companion {
        public final void parseContentFromMsg(Message msg, ShootTogetherContent content) {
            int size;
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(content, "content");
            parsePhotoInfoToContent(msg, content);
            parseUserInfoToContent(msg, content);
            content.setMixPhotosStatus(Integer.valueOf(C0G0H.LIZ(msg.getExtValue("a:mix_photo_generate_status"))));
            content.setPlayID(Long.valueOf(C0G0H.LIZIZ(msg.getExtValue("a:mix_photo_play_id"))));
            List<CollaboratePhotosUserInfo> userInfo = content.getUserInfo();
            if (userInfo != null) {
                size = userInfo.size();
            } else {
                size = 0;
            }
            content.setPlayProgressNumerator(Integer.valueOf(size));
            content.setMixPhotoWaitGenerateText(msg.getExtValue("a:mix_photo_wait_generate_text"));
            String strLJIIL = GsonUtil.LJIIL(content);
            if (!Intrinsics.areEqual(msg.getContent(), strLJIIL)) {
                ShootTogetherHelper.LJIILLIIL("ShootTogetherContent, updateMessage to db");
                msg.setContent(strLJIIL);
            }
        }

        private final void parsePhotoInfoToContent(Message message, ShootTogetherContent shootTogetherContent) {
            List<String> originUrlList;
            String extValue = message.getExtValue("a:mix_photos_info");
            if (extValue != null && extValue.length() != 0) {
                try {
                    ShootTogetherPhotoInfo shootTogetherPhotoInfo = (ShootTogetherPhotoInfo) GsonUtil.LJ(ShootTogetherPhotoInfo.class, extValue);
                    if (shootTogetherPhotoInfo != null) {
                        shootTogetherContent.setMixStyle(shootTogetherPhotoInfo.getMixStyle());
                        shootTogetherContent.setMixedImages(shootTogetherPhotoInfo.getMixedImages());
                        shootTogetherContent.setPlayProgressDenominator(shootTogetherPhotoInfo.getPlayProgressDenominator());
                        shootTogetherContent.setPhotoType(shootTogetherPhotoInfo.getPhotoType());
                    } else {
                        C559630LqQ.LJI(new NullPointerException("shootTogetherPhotoExtContent null"), false, false, 14);
                    }
                    if (C1748690vUu.LIZIZ(shootTogetherContent.getMixedImages())) {
                        List<ShootTogetherImgInfo> mixedImages = shootTogetherContent.getMixedImages();
                        Intrinsics.checkNotNull(mixedImages);
                        for (ShootTogetherImgInfo shootTogetherImgInfo : mixedImages) {
                            EncryptUrlModel url = shootTogetherImgInfo.getUrl();
                            if (url != null) {
                                EncryptUrlModel url2 = shootTogetherImgInfo.getUrl();
                                if (url2 != null) {
                                    originUrlList = url2.getOriginUrlList();
                                } else {
                                    originUrlList = null;
                                }
                                url.setUrlList(originUrlList);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sho64", "paphitcon2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }

        private final void parseUserInfoToContent(Message message, ShootTogetherContent shootTogetherContent) {
            int iIntValue;
            String extValue;
            boolean z;
            Object obj;
            List<String> extKeysByPrefix = message.getExtKeysByPrefix("a:mix_photo_user");
            if (extKeysByPrefix != null && !extKeysByPrefix.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str : extKeysByPrefix) {
                    int size = arrayList.size();
                    Integer playProgressDenominator = shootTogetherContent.getPlayProgressDenominator();
                    if (playProgressDenominator != null) {
                        iIntValue = playProgressDenominator.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (size <= iIntValue && (extValue = message.getExtValue(str)) != null && extValue.length() != 0) {
                        Intrinsics.checkNotNull(str);
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() >= 4) {
                            try {
                                ShootTogetherImgInfo shootTogetherImgInfo = (ShootTogetherImgInfo) GsonUtil.LJ(ShootTogetherImgInfo.class, extValue);
                                if (shootTogetherImgInfo != null) {
                                    CollaboratePhotosUserInfo collaboratePhotosUserInfo = new CollaboratePhotosUserInfo(0L, null);
                                    if (2 >= listSplit$default.size()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    Object obj2 = "0";
                                    if (!z) {
                                        obj = "0";
                                    } else {
                                        obj = listSplit$default.get(2);
                                    }
                                    collaboratePhotosUserInfo.setUid(Long.valueOf(C0G0H.LIZIZ((String) obj)));
                                    collaboratePhotosUserInfo.setUrl(shootTogetherImgInfo.getUrl());
                                    if (3 < listSplit$default.size()) {
                                        obj2 = listSplit$default.get(3);
                                    }
                                    collaboratePhotosUserInfo.setCreateTime((String) obj2);
                                    arrayList.add(collaboratePhotosUserInfo);
                                } else {
                                    C559630LqQ.LJI(new NullPointerException("shootTogetherUserExtContent null"), false, false, 14);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sho64", "pausitcon2", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                }
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent$Companion$parseUserInfoToContent$2
                    @Override // java.util.Comparator
                    public final int compare(CollaboratePhotosUserInfo collaboratePhotosUserInfo2, CollaboratePhotosUserInfo collaboratePhotosUserInfo3) {
                        if (C0G0H.LIZIZ(collaboratePhotosUserInfo2.getCreateTime()) > C0G0H.LIZIZ(collaboratePhotosUserInfo3.getCreateTime())) {
                            return 1;
                        }
                        if (C0G0H.LIZIZ(collaboratePhotosUserInfo2.getCreateTime()) < C0G0H.LIZIZ(collaboratePhotosUserInfo3.getCreateTime())) {
                            return -1;
                        }
                        return 0;
                    }
                });
                shootTogetherContent.setUserInfo(arrayList);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (z2) {
            String str2 = this.pushDetail;
            if (str2 == null) {
                return getMsgHint();
            }
            return str2;
        }
        return getMsgHint();
    }
}
