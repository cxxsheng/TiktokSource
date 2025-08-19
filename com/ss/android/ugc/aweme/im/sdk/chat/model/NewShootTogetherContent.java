package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FQE;
import X.C0G0H;
import X.C0MGZ;
import X.C0MPM;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C559630LqQ;
import X.C568800MCl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct;
import com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotRoleType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class NewShootTogetherContent extends ShootTogetherContent {
    public static final Companion Companion = new Companion();
    public transient String loraTaskId;
    public transient List<AiPortraitSlotDetailStruct> loraUserInfo;
    public transient String publishSchema;
    public transient EncryptUrlModel resultCoverUrl;
    public transient Long updateTime;

    public final String getLoraTaskId() {
        return this.loraTaskId;
    }

    public final List<AiPortraitSlotDetailStruct> getLoraUserInfo() {
        return this.loraUserInfo;
    }

    public final String getPublishSchema() {
        return this.publishSchema;
    }

    public final EncryptUrlModel getResultCoverUrl() {
        return this.resultCoverUrl;
    }

    public final Long getUpdateTime() {
        return this.updateTime;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("ai_group_photo");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String description = getDescription();
        if (description == null) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a2c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return description;
    }

    public final boolean isLoraTemplate() {
        String styleType;
        StyleInfo styleInfo = getStyleInfo();
        if (styleInfo != null) {
            styleType = styleInfo.getStyleType();
        } else {
            styleType = null;
        }
        return Intrinsics.areEqual(styleType, ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent
    public boolean shouldInsertToFeed() {
        if (!isLoraTemplate()) {
            return super.shouldInsertToFeed();
        }
        Integer mixPhotosStatus = getMixPhotosStatus();
        if (mixPhotosStatus == null || mixPhotosStatus.intValue() != 3 || !C1748690vUu.LIZIZ(this.loraUserInfo)) {
            return false;
        }
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (ShootTogetherHelper.LJIIIZ(false)) {
            return false;
        }
        return true;
    }

    public final boolean hasCurrentUserParticipated() {
        List<CollaboratePhotosUserInfo> userInfo;
        String string;
        List<AiPortraitSlotDetailStruct> list;
        String strLIZ = C0FQE.LIZ();
        if (isLoraTemplate()) {
            List<AiPortraitSlotDetailStruct> list2 = this.loraUserInfo;
            if (list2 == null || list2.isEmpty() || (list = this.loraUserInfo) == null) {
                return false;
            }
            for (Object obj : list) {
                if (Intrinsics.areEqual(((AiPortraitSlotDetailStruct) obj).getUserId(), strLIZ)) {
                    if (obj == null) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }
        List<CollaboratePhotosUserInfo> userInfo2 = getUserInfo();
        if (userInfo2 == null || userInfo2.isEmpty() || (userInfo = getUserInfo()) == null) {
            return false;
        }
        for (Object obj2 : userInfo) {
            Long uid = ((CollaboratePhotosUserInfo) obj2).getUid();
            if (uid != null) {
                string = uid.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, strLIZ)) {
                if (obj2 == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean isCurrentUserSponsor() {
        CollaboratePhotosUserInfo collaboratePhotosUserInfo;
        Long uid;
        String strLIZ = C0FQE.LIZ();
        String string = null;
        if (isLoraTemplate()) {
            List<AiPortraitSlotDetailStruct> list = this.loraUserInfo;
            if (list != null) {
                for (Object obj : list) {
                    AiPortraitSlotDetailStruct aiPortraitSlotDetailStruct = (AiPortraitSlotDetailStruct) obj;
                    if (aiPortraitSlotDetailStruct.getRoleType() != null) {
                        Integer roleType = aiPortraitSlotDetailStruct.getRoleType();
                        int value = AiPortraitSlotRoleType.AiPortraitSlotRoleTypeInitiator.getValue();
                        if (roleType != null && roleType.intValue() == value && aiPortraitSlotDetailStruct.getUserId() != null && Intrinsics.areEqual(aiPortraitSlotDetailStruct.getUserId(), strLIZ)) {
                            if (obj != null) {
                                return true;
                            }
                            return false;
                        }
                    }
                }
                return false;
            }
            return false;
        }
        List<CollaboratePhotosUserInfo> userInfo = getUserInfo();
        if (userInfo != null && !userInfo.isEmpty()) {
            List<CollaboratePhotosUserInfo> userInfo2 = getUserInfo();
            if (userInfo2 != null && (collaboratePhotosUserInfo = userInfo2.get(0)) != null && (uid = collaboratePhotosUserInfo.getUid()) != null) {
                string = uid.toString();
            }
            if (Intrinsics.areEqual(string, strLIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent
    public boolean shouldShowPublishInFeedDetail() {
        C0MGZ c0mgzLJFF;
        Boolean boolLJIIIIZZ;
        C0MGZ c0mgzLJFF2;
        Boolean boolLJI;
        if (!isLoraTemplate()) {
            return super.shouldShowPublishInFeedDetail();
        }
        if (this.publishSchema == null) {
            return false;
        }
        long jLIZLLL = C568800MCl.LIZLLL();
        if (this.loraUserInfo == null) {
            return false;
        }
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        StyleInfo styleInfo = getStyleInfo();
        String styleType = null;
        if (styleInfo != null) {
            styleType = styleInfo.getStyleType();
        }
        if (!Intrinsics.areEqual(ProfileManager.VERSION, styleType) ? (c0mgzLJFF = ShootTogetherHelper.LJFF()) == null || (boolLJIIIIZZ = c0mgzLJFF.LJIIIIZZ()) == null || !(!boolLJIIIIZZ.booleanValue()) : (c0mgzLJFF2 = ShootTogetherHelper.LJFF()) == null || (boolLJI = c0mgzLJFF2.LJI()) == null || boolLJI.booleanValue()) {
            return false;
        }
        List<AiPortraitSlotDetailStruct> list = this.loraUserInfo;
        if (list == null) {
            return false;
        }
        for (Object obj : list) {
            if (Intrinsics.areEqual(((AiPortraitSlotDetailStruct) obj).getUserId(), String.valueOf(jLIZLLL))) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void setLoraTaskId(String str) {
        this.loraTaskId = str;
    }

    public final void setLoraUserInfo(List<AiPortraitSlotDetailStruct> list) {
        this.loraUserInfo = list;
    }

    public final void setPublishSchema(String str) {
        this.publishSchema = str;
    }

    public final void setResultCoverUrl(EncryptUrlModel encryptUrlModel) {
        this.resultCoverUrl = encryptUrlModel;
    }

    public final void setUpdateTime(Long l) {
        this.updateTime = l;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        NewShootTogetherContent newShootTogetherContent = new NewShootTogetherContent();
        newShootTogetherContent.type = this.type;
        newShootTogetherContent.setDescription(getDescription());
        newShootTogetherContent.setPushDetail(getPushDetail());
        newShootTogetherContent.setPlayID(getPlayID());
        newShootTogetherContent.setMixPhotoWaitGenerateText(getMixPhotoWaitGenerateText());
        newShootTogetherContent.setStyleInfo(getStyleInfo());
        return newShootTogetherContent;
    }

    public static final class Companion {
        public final void parseContentFromMsg(Message msg, NewShootTogetherContent content) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(content, "content");
            parsePhotoInfoToContent(msg, content);
            parseUserInfoToContent(msg, content);
            content.setMixPhotosStatus(Integer.valueOf(C0G0H.LIZ(msg.getExtValue("a:mix_photo_generate_status"))));
            content.setPlayID(Long.valueOf(C0G0H.LIZIZ(msg.getExtValue("a:mix_photo_play_id"))));
            content.setMixPhotoWaitGenerateText(msg.getExtValue("a:mix_photo_wait_generate_text"));
            String strLJIIL = GsonUtil.LJIIL(content);
            if (!Intrinsics.areEqual(msg.getContent(), strLJIIL)) {
                ShootTogetherHelper.LJIILLIIL("NewShootTogetherContent, updateMessage to db");
                msg.setContent(strLJIIL);
            }
        }

        private final void parsePhotoInfoToContent(Message message, NewShootTogetherContent newShootTogetherContent) {
            List<String> originUrlList;
            String extValue = message.getExtValue("a:mix_photos_info");
            if (extValue != null && extValue.length() != 0) {
                try {
                    ShootTogetherPhotoInfo shootTogetherPhotoInfo = (ShootTogetherPhotoInfo) GsonUtil.LJ(ShootTogetherPhotoInfo.class, extValue);
                    if (shootTogetherPhotoInfo != null) {
                        newShootTogetherContent.setMixStyle(shootTogetherPhotoInfo.getMixStyle());
                        newShootTogetherContent.setMixedImages(shootTogetherPhotoInfo.getMixedImages());
                        newShootTogetherContent.setPublishSchema(shootTogetherPhotoInfo.getPublishSchema());
                        newShootTogetherContent.setResultCoverUrl(shootTogetherPhotoInfo.getPreviewUrl());
                        newShootTogetherContent.setLoraTaskId(shootTogetherPhotoInfo.getLoraTaskId());
                        newShootTogetherContent.setUpdateTime(shootTogetherPhotoInfo.getUpdateTime());
                        newShootTogetherContent.setPlayProgressDenominator(shootTogetherPhotoInfo.getPlayProgressDenominator());
                    } else {
                        C559630LqQ.LJI(new NullPointerException("shootTogetherPhotoExtContent null"), false, false, 14);
                    }
                    if (C1748690vUu.LIZIZ(newShootTogetherContent.getMixedImages())) {
                        List<ShootTogetherImgInfo> mixedImages = newShootTogetherContent.getMixedImages();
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.new37", "paphitcon2", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parsePhotoInfoToContent, e=");
                    sb.append(e);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }
            }
        }

        private final void parseUserInfoToContent(Message message, NewShootTogetherContent newShootTogetherContent) {
            String styleType;
            int iValueOf;
            int iIntValue;
            String extValue;
            boolean z;
            Object obj;
            StyleInfo styleInfo = newShootTogetherContent.getStyleInfo();
            EncryptUrlModel encryptUrlModel = null;
            Integer numValueOf = null;
            if (styleInfo != null) {
                styleType = styleInfo.getStyleType();
            } else {
                styleType = null;
            }
            if (Intrinsics.areEqual(styleType, ProfileManager.VERSION)) {
                String extValue2 = message.getExtValue("a:lora_mix_photo_users");
                if (extValue2 != null) {
                    try {
                        List<AiPortraitSlotDetailStruct> list = (List) GsonUtil.LJFF(extValue2, new TypeToken<List<? extends AiPortraitSlotDetailStruct>>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent$Companion$parseUserInfoToContent$type$1
                        }.getType());
                        newShootTogetherContent.setLoraUserInfo(list);
                        if (list != null) {
                            numValueOf = Integer.valueOf(list.size());
                        }
                        newShootTogetherContent.setPlayProgressNumerator(numValueOf);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.new37", "pausitcon2", "java/lang/Exception", ProfileManager.VERSION);
                        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseUserInfoToContent, e=");
                        sb.append(e);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        return;
                    }
                }
                return;
            }
            List<String> extKeysByPrefix = message.getExtKeysByPrefix("a:mix_photo_user");
            if (extKeysByPrefix != null && !extKeysByPrefix.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str : extKeysByPrefix) {
                    int size = arrayList.size();
                    Integer playProgressDenominator = newShootTogetherContent.getPlayProgressDenominator();
                    if (playProgressDenominator != null) {
                        iIntValue = playProgressDenominator.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (size <= iIntValue && (extValue = message.getExtValue(str)) != null && extValue.length() != 0) {
                        Intrinsics.checkNotNull(str);
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) encryptUrlModel);
                        if (listSplit$default.size() >= 4) {
                            try {
                                ShootTogetherImgInfo shootTogetherImgInfo = (ShootTogetherImgInfo) GsonUtil.LJ(ShootTogetherImgInfo.class, extValue);
                                if (shootTogetherImgInfo != null) {
                                    CollaboratePhotosUserInfo collaboratePhotosUserInfo = new CollaboratePhotosUserInfo(0L, encryptUrlModel);
                                    if (2 >= listSplit$default.size()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (!z) {
                                        obj = "0";
                                    } else {
                                        obj = listSplit$default.get(2);
                                    }
                                    collaboratePhotosUserInfo.setUid(Long.valueOf(C0G0H.LIZIZ((String) obj)));
                                    collaboratePhotosUserInfo.setUrl(shootTogetherImgInfo.getUrl());
                                    Object obj2 = "0";
                                    if (3 < listSplit$default.size()) {
                                        obj2 = listSplit$default.get(3);
                                    }
                                    collaboratePhotosUserInfo.setCreateTime((String) obj2);
                                    arrayList.add(collaboratePhotosUserInfo);
                                } else {
                                    C559630LqQ.LJI(new NullPointerException("shootTogetherUserExtContent null"), false, false, 14);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.mo.new37", "pausitcon2", "java/lang/Exception", ProfileManager.VERSION);
                                IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("parseUserInfoToContent, e=");
                                sb2.append(e2);
                                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                            }
                        }
                    }
                    encryptUrlModel = null;
                }
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent$Companion$parseUserInfoToContent$2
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
                newShootTogetherContent.setUserInfo(arrayList);
                List<CollaboratePhotosUserInfo> userInfo = newShootTogetherContent.getUserInfo();
                if (userInfo != null) {
                    iValueOf = Integer.valueOf(userInfo.size());
                } else {
                    iValueOf = 0;
                }
                newShootTogetherContent.setPlayProgressNumerator(iValueOf);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (z2) {
            String pushDetail = getPushDetail();
            if (pushDetail == null) {
                return getMsgHint();
            }
            return pushDetail;
        }
        return getMsgHint();
    }
}
