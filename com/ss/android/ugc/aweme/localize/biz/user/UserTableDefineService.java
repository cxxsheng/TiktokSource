package com.ss.android.ugc.aweme.localize.biz.user;

import X.C374530EfY;
import X.C376760Ej9;
import X.C378520Elz;
import X.InterfaceC377210Ejs;
import X.InterfaceC378530Em0;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserTableDefineService implements ILocalizeTableDefineService {
    public static volatile UserTableDefineService LIZ;

    public static UserTableDefineService LIZ() {
        if (LIZ == null) {
            synchronized (UserTableDefineService.class) {
                if (LIZ == null) {
                    LIZ = new UserTableDefineService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final InterfaceC377210Ejs LJ() {
        return new InterfaceC378530Em0() { // from class: X.0Eqt
            @Override // X.InterfaceC378530Em0
            public final InterfaceC378660EmD LIZIZ() {
                return new InterfaceC378660EmD() { // from class: X.0Eqs
                    @Override // X.InterfaceC378660EmD
                    public final InterfaceC377530EkO LIZ(C379630Enm userRow) {
                        Intrinsics.checkNotNullParameter(userRow, "userRow");
                        BasicUserModel basicUserModel = userRow.LIZJ;
                        if (basicUserModel != null) {
                            LocalizeUserEntity localizeUserEntity = new LocalizeUserEntity();
                            String uid = basicUserModel.getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            localizeUserEntity.setUidValue(uid);
                            localizeUserEntity.setSecUidValue(basicUserModel.getSecUid());
                            localizeUserEntity.setShortId(basicUserModel.getShortId());
                            localizeUserEntity.setUniqueId(basicUserModel.getUniqueId());
                            localizeUserEntity.setNicknameValue(basicUserModel.getNickname());
                            localizeUserEntity.setAvatarThumb(basicUserModel.getAvatarThumb());
                            localizeUserEntity.setRemarkNameValue(basicUserModel.getRemarkName());
                            localizeUserEntity.setFollowStatusValue(basicUserModel.getFollowStatus());
                            localizeUserEntity.setFollowerStatus(basicUserModel.getFollowerStatus());
                            localizeUserEntity.setSignature(basicUserModel.getSignature());
                            localizeUserEntity.setCustomVerify(basicUserModel.getCustomVerify());
                            localizeUserEntity.setEnterpriseVerifyReason(basicUserModel.getEnterpriseVerifyReason());
                            localizeUserEntity.setAccountCertInfo(basicUserModel.getAccountCertInfo());
                            localizeUserEntity.setVerificationType(basicUserModel.getVerificationType());
                            localizeUserEntity.setSecret(basicUserModel.getSecret());
                            localizeUserEntity.setGender(basicUserModel.getGender());
                            return localizeUserEntity;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC378660EmD
                    public final boolean LIZIZ(InterfaceC377530EkO entity, C379630Enm containerRow) {
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        Intrinsics.checkNotNullParameter(containerRow, "containerRow");
                        if (!(entity instanceof LocalizeUserEntity)) {
                            return false;
                        }
                        BasicUserModel basicUserModel = new BasicUserModel();
                        LocalizeUserEntity localizeUserEntity = (LocalizeUserEntity) entity;
                        String uidValue = localizeUserEntity.getUidValue();
                        if (uidValue == null) {
                            uidValue = "";
                        }
                        basicUserModel.setUid(uidValue);
                        basicUserModel.setSecUid(localizeUserEntity.getSecUidValue());
                        basicUserModel.setShortId(localizeUserEntity.getShortId());
                        basicUserModel.setUniqueId(localizeUserEntity.getUniqueId());
                        basicUserModel.setNickname(localizeUserEntity.getNicknameValue());
                        basicUserModel.setAvatarThumb(localizeUserEntity.getAvatarThumb());
                        basicUserModel.setRemarkName(localizeUserEntity.getRemarkNameValue());
                        basicUserModel.setFollowStatus(localizeUserEntity.getFollowStatusValue());
                        basicUserModel.setFollowerStatus(localizeUserEntity.getFollowerStatus());
                        basicUserModel.setSignature(localizeUserEntity.getSignature());
                        basicUserModel.setCustomVerify(localizeUserEntity.getCustomVerify());
                        basicUserModel.setEnterpriseVerifyReason(localizeUserEntity.getEnterpriseVerifyReason());
                        basicUserModel.setAccountCertInfo(localizeUserEntity.getAccountCertInfo());
                        basicUserModel.setVerificationType(localizeUserEntity.getVerificationType());
                        basicUserModel.setSecret(localizeUserEntity.getSecret());
                        basicUserModel.setGender(localizeUserEntity.getGender());
                        containerRow.LIZJ = basicUserModel;
                        return true;
                    }
                };
            }

            @Override // X.InterfaceC378530Em0
            public final InterfaceC378570Em4 LIZJ() {
                return UserEntityRelationLocalModifyListener.LIZ;
            }

            @Override // X.InterfaceC378530Em0
            public final void LIZ(InterfaceC377530EkO from, User to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                if (!(from instanceof LocalizeUserEntity)) {
                    return;
                }
                LocalizeUserEntity localizeUserEntity = (LocalizeUserEntity) from;
                String uidValue = localizeUserEntity.getUidValue();
                if (uidValue == null) {
                    uidValue = "";
                }
                to.setUid(uidValue);
                to.setSecUid(localizeUserEntity.getSecUidValue());
                to.setShortId(localizeUserEntity.getShortId());
                to.setUniqueId(localizeUserEntity.getUniqueId());
                to.setNickname(localizeUserEntity.getNicknameValue());
                to.setAvatarThumb(localizeUserEntity.getAvatarThumb());
                to.setRemarkName(localizeUserEntity.getRemarkNameValue());
                to.setFollowStatus(localizeUserEntity.getFollowStatusValue());
                to.setFollowerStatus(localizeUserEntity.getFollowerStatus());
                to.setSignature(localizeUserEntity.getSignature());
                to.setCustomVerify(localizeUserEntity.getCustomVerify());
                to.setEnterpriseVerifyReason(localizeUserEntity.getEnterpriseVerifyReason());
                to.accountCertInfo = localizeUserEntity.getAccountCertInfo();
                to.setVerificationType(localizeUserEntity.getVerificationType());
                boolean z = true;
                if (localizeUserEntity.getSecret() != 1) {
                    z = false;
                }
                to.setSecret(z);
                to.setGender(localizeUserEntity.getGender());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final boolean isEnable() {
        if (((Boolean) LocalizeUserTableRefactorEnable.LIZ.getValue()).booleanValue() && !RelationService.INSTANCE.abService().LJJI()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final C376760Ej9 getConfig() {
        C376760Ej9 c376760Ej9 = new C376760Ej9("user", LocalizeUserEntity.class, SyncMode.Single, false, new C374530EfY(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"uid", "nickname", "remark_name", "follow_status", "follower_status", "init_letter", "need_fts"})), UserTableDiffChecker.LIZ);
        c376760Ej9.LJI = new C378520Elz();
        return c376760Ej9;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final void LIZLLL(LocalizeNetRequestType type, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
