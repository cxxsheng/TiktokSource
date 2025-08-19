package com.ss.android.ugc.aweme.usercenter.service;

import X.C378500Elx;
import X.C379630Enm;
import X.C382040Erf;
import X.C453470Hja;
import X.InterfaceC378530Em0;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCenterAdjustment;
import com.ss.android.ugc.aweme.usercenter.experiment.UCTablePrivacyEnableExperiment;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableCloseFriendEnableSettings;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import com.ss.android.ugc.aweme.usercenter.model.BlockModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.NotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.NotShowModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseBlockModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseNotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserCenterOtherServiceImpl implements IUserCenterOtherService {
    public static volatile UserCenterOtherServiceImpl LIZ;

    public static UserCenterOtherServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (UserCenterOtherServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserCenterOtherServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final boolean LIZLLL() {
        return ((Boolean) UCTablePrivacyEnableExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final String LIZIZ(String str) {
        return C453470Hja.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final InterfaceC378530Em0 LIZ(Class<?> entityClass) {
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        return C378500Elx.LIZ(entityClass);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final User LIZJ(C379630Enm model) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        User user = new User();
        FamiliarModel familiarModel = model.LIZ;
        if (familiarModel != null) {
            user.setUid(familiarModel.getUid());
            user.setRecommendReason(familiarModel.getRecommendReason());
            user.recommendTemplate = familiarModel.getRecommendTemplateStruct();
            user.recommendReasonData = familiarModel.getRecommendReasonData();
            UserCenterAdjustment userCenterAdjustment = user.getUserCenterAdjustment();
            if (userCenterAdjustment != null) {
                userCenterAdjustment.setReasonCode(familiarModel.getReasonCode());
            }
        }
        BasicUserModel basicUserModel = model.LIZJ;
        int iIntValue = 0;
        String str = "";
        boolean z2 = true;
        if (basicUserModel != null) {
            String uid = basicUserModel.getUid();
            if (uid == null) {
                uid = "";
            }
            user.setUid(uid);
            user.setSecUid(basicUserModel.getSecUid());
            user.setShortId(basicUserModel.getShortId());
            user.setUniqueId(basicUserModel.getUniqueId());
            user.setNickname(basicUserModel.getNickname());
            user.setAvatarThumb(basicUserModel.getAvatarThumb());
            user.setRemarkName(basicUserModel.getRemarkName());
            user.setFollowStatus(basicUserModel.getFollowStatus());
            user.setFollowerStatus(basicUserModel.getFollowerStatus());
            user.setSignature(basicUserModel.getSignature());
            user.setCustomVerify(basicUserModel.getCustomVerify());
            user.setEnterpriseVerifyReason(basicUserModel.getEnterpriseVerifyReason());
            user.accountCertInfo = basicUserModel.getAccountCertInfo();
            user.setVerificationType(basicUserModel.getVerificationType());
            if (basicUserModel.getSecret() == 1) {
                z = true;
            } else {
                z = false;
            }
            user.setSecret(z);
            user.setGender(basicUserModel.getGender());
        }
        FriendModel friendModel = model.LIZIZ;
        if (friendModel != null) {
            user.setUid(friendModel.getUid());
            user.newFriendType = 1;
            if (!((Boolean) UcTableCloseFriendEnableSettings.LIZ.getValue()).booleanValue()) {
                user.setIsCloseFriend(friendModel.isCloseFriend());
            }
        }
        FollowRelationModel followRelationModel = model.LJIILIIL;
        if (followRelationModel != null) {
            user.setUid(followRelationModel.getUid());
            user.setFollowStatus(followRelationModel.getFollowStatus());
        }
        ColorRingModel colorRingModel = model.LJI;
        CloseFriendModel closeFriendModel = model.LJII;
        if (closeFriendModel != null) {
            String uid2 = closeFriendModel.getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            user.setUid(uid2);
            user.setCloseFriendType(closeFriendModel.getCloseFriendType());
            if (closeFriendModel.getCloseFriendType() != 1 && closeFriendModel.getCloseFriendType() != 3) {
                i = 0;
            } else {
                i = 1;
            }
            user.setIsCloseFriend(i);
        }
        BlockModel blockModel = model.LJIIIIZZ;
        if (blockModel != null) {
            String originUid = blockModel.getOriginUid();
            if (originUid != null) {
                user.setUid(originUid);
            }
            user.isBlock = true;
        }
        ReverseBlockModel reverseBlockModel = model.LJIIIZ;
        if (reverseBlockModel != null) {
            String decryptedUid = reverseBlockModel.getDecryptedUid();
            if (decryptedUid != null) {
                user.setUid(decryptedUid);
            }
            user.setBlocked(true);
        }
        NotShowModel notShowModel = model.LJIIJ;
        if (notShowModel != null) {
            String originUid2 = notShowModel.getOriginUid();
            if (originUid2 != null) {
                user.setUid(originUid2);
            }
            user.userNotSee = 1;
        }
        NotOtherShowModel notOtherShowModel = model.LJIIJJI;
        if (notOtherShowModel != null) {
            String originUid3 = notOtherShowModel.getOriginUid();
            if (originUid3 != null) {
                user.setUid(originUid3);
            }
            user.userNotShow = 2;
        }
        ReverseNotOtherShowModel reverseNotOtherShowModel = model.LJIIL;
        if (reverseNotOtherShowModel != null) {
            String decryptedUid2 = reverseNotOtherShowModel.getDecryptedUid();
            if (decryptedUid2 != null) {
                user.setUid(decryptedUid2);
            }
            user.setIsNotShow(true);
        }
        MateModel mateModel = model.LIZLLL;
        if (mateModel != null) {
            user.setUid(mateModel.getUid());
            if (C382040Erf.LIZJ()) {
                user.setMateRelation(C382040Erf.LIZ(mateModel.getStatus()));
            }
        }
        BasicUserV2Model basicUserV2Model = model.LJ;
        if (basicUserV2Model != null) {
            String uid3 = basicUserV2Model.getUid();
            if (uid3 == null) {
                uid3 = "";
            }
            user.setUid(uid3);
            user.setSecUid(basicUserV2Model.getSecUid());
            user.setShortId(basicUserV2Model.getShortId());
            user.setUniqueId(basicUserV2Model.getUniqueId());
            user.setNickname(basicUserV2Model.getNickname());
            user.setAvatarThumb(basicUserV2Model.getAvatarThumb());
            user.setRemarkName(basicUserV2Model.getRemarkName());
            user.setFollowStatus(basicUserV2Model.getFollowStatus());
            user.setFollowerStatus(basicUserV2Model.getFollowerStatus());
            user.setSignature(basicUserV2Model.getSignature());
            user.setCustomVerify(basicUserV2Model.getCustomVerify());
            user.setEnterpriseVerifyReason(basicUserV2Model.getEnterpriseVerifyReason());
            user.accountCertInfo = basicUserV2Model.getAccountCertInfo();
            user.setVerificationType(basicUserV2Model.getVerificationType());
            if (basicUserV2Model.getSecret() != 1) {
                z2 = false;
            }
            user.setSecret(z2);
            user.setGender(basicUserV2Model.getGender());
        }
        FamiliarConfidenceModel familiarConfidenceModel = model.LJFF;
        if (familiarConfidenceModel != null) {
            String uid4 = familiarConfidenceModel.getUid();
            if (uid4 != null) {
                str = uid4;
            }
            user.setUid(str);
            Integer relationType = familiarConfidenceModel.getRelationType();
            if (relationType != null) {
                iIntValue = relationType.intValue();
            }
            user.setSocialRealRelationType(iIntValue);
        }
        return user;
    }
}
