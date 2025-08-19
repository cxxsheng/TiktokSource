package com.ss.android.ugc.aweme.localize.biz.follow;

import X.C376760Ej9;
import X.InterfaceC377210Ejs;
import X.InterfaceC378530Em0;
import com.ss.android.ugc.aweme.localize.biz.follow.FollowEntityRelationLocalModifyListener;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FollowTableDefineService implements ILocalizeTableDefineService {
    public static volatile FollowTableDefineService LIZ;

    public static FollowTableDefineService LIZ() {
        if (LIZ == null) {
            synchronized (FollowTableDefineService.class) {
                if (LIZ == null) {
                    LIZ = new FollowTableDefineService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final InterfaceC377210Ejs LJ() {
        return new InterfaceC378530Em0() { // from class: X.0Em7
            @Override // X.InterfaceC378530Em0
            public final InterfaceC378660EmD LIZIZ() {
                return new InterfaceC378660EmD() { // from class: X.0EpB
                    @Override // X.InterfaceC378660EmD
                    public final InterfaceC377530EkO LIZ(C379630Enm userRow) {
                        Intrinsics.checkNotNullParameter(userRow, "userRow");
                        FollowRelationModel followRelationModel = userRow.LJIILIIL;
                        if (followRelationModel != null) {
                            LocalizeFollowEntity localizeFollowEntity = new LocalizeFollowEntity();
                            localizeFollowEntity.setUid(followRelationModel.getUid());
                            localizeFollowEntity.setFollowStatus(followRelationModel.getFollowStatus());
                            localizeFollowEntity.setFollowType(followRelationModel.getFollowType());
                            return localizeFollowEntity;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC378660EmD
                    public final boolean LIZIZ(InterfaceC377530EkO entity, C379630Enm containerRow) {
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        Intrinsics.checkNotNullParameter(containerRow, "containerRow");
                        if (!(entity instanceof LocalizeFollowEntity)) {
                            return false;
                        }
                        FollowRelationModel followRelationModel = new FollowRelationModel();
                        LocalizeFollowEntity localizeFollowEntity = (LocalizeFollowEntity) entity;
                        followRelationModel.setUid(localizeFollowEntity.getUid());
                        followRelationModel.setFollowStatus(localizeFollowEntity.getFollowStatus());
                        followRelationModel.setFollowType(localizeFollowEntity.getFollowType());
                        containerRow.LJIILIIL = followRelationModel;
                        return true;
                    }
                };
            }

            @Override // X.InterfaceC378530Em0
            public final InterfaceC378570Em4 LIZJ() {
                return FollowEntityRelationLocalModifyListener.LIZ;
            }

            @Override // X.InterfaceC378530Em0
            public final void LIZ(InterfaceC377530EkO from, User to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                if (!(from instanceof LocalizeFollowEntity)) {
                    return;
                }
                LocalizeFollowEntity localizeFollowEntity = (LocalizeFollowEntity) from;
                String uid = localizeFollowEntity.getUid();
                if (uid == null) {
                    uid = "";
                }
                to.setUid(uid);
                to.setFollowStatus(localizeFollowEntity.getFollowStatus());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final C376760Ej9 getConfig() {
        return new C376760Ej9("follow", LocalizeFollowEntity.class, SyncMode.Single, false);
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final boolean isEnable() {
        if (((Boolean) LocalizeFollowTableRefactorEnable.LIZ.getValue()).booleanValue() && !RelationService.INSTANCE.abService().LJJIIJZLJL()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final void LIZLLL(LocalizeNetRequestType type, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
