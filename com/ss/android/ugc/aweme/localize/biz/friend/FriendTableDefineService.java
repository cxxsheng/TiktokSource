package com.ss.android.ugc.aweme.localize.biz.friend;

import X.C376760Ej9;
import X.InterfaceC377210Ejs;
import X.InterfaceC378530Em0;
import com.ss.android.ugc.aweme.localize.biz.friend.FriendEntityRelationLocalModifyListener;
import com.ss.android.ugc.aweme.localize.biz.friend.LocalizeFriendEntity;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FriendTableDefineService implements ILocalizeTableDefineService {
    public static volatile FriendTableDefineService LIZ;

    public static FriendTableDefineService LIZ() {
        if (LIZ == null) {
            synchronized (FriendTableDefineService.class) {
                if (LIZ == null) {
                    LIZ = new FriendTableDefineService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final InterfaceC377210Ejs LJ() {
        return new InterfaceC378530Em0() { // from class: X.0Em2
            @Override // X.InterfaceC378530Em0
            public final InterfaceC378660EmD LIZIZ() {
                return new InterfaceC378660EmD() { // from class: X.0Ep7
                    @Override // X.InterfaceC378660EmD
                    public final InterfaceC377530EkO LIZ(C379630Enm userRow) {
                        Intrinsics.checkNotNullParameter(userRow, "userRow");
                        FriendModel friendModel = userRow.LIZIZ;
                        if (friendModel != null) {
                            LocalizeFriendEntity localizeFriendEntity = new LocalizeFriendEntity();
                            localizeFriendEntity.setUid(friendModel.getUid());
                            localizeFriendEntity.setAffinityIdx(friendModel.getAffinityIndex());
                            localizeFriendEntity.setCreateTimeIdx(friendModel.getTimeIndex());
                            return localizeFriendEntity;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC378660EmD
                    public final boolean LIZIZ(InterfaceC377530EkO entity, C379630Enm containerRow) {
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        Intrinsics.checkNotNullParameter(containerRow, "containerRow");
                        if (!(entity instanceof LocalizeFriendEntity)) {
                            return false;
                        }
                        FriendModel friendModel = new FriendModel();
                        LocalizeFriendEntity localizeFriendEntity = (LocalizeFriendEntity) entity;
                        friendModel.setUid(localizeFriendEntity.getUid());
                        friendModel.setTimeIndex(localizeFriendEntity.getCreateTimeIdx());
                        friendModel.setAffinityIndex(localizeFriendEntity.getAffinityIdx());
                        return true;
                    }
                };
            }

            @Override // X.InterfaceC378530Em0
            public final InterfaceC378570Em4 LIZJ() {
                return FriendEntityRelationLocalModifyListener.LIZ;
            }

            @Override // X.InterfaceC378530Em0
            public final void LIZ(InterfaceC377530EkO from, User to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final C376760Ej9 getConfig() {
        return new C376760Ej9("friend", LocalizeFriendEntity.class, SyncMode.Single, true);
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final boolean isEnable() {
        if (((Boolean) LocalizeFriendTableRefactorEnable.LIZ.getValue()).booleanValue() && !RelationService.INSTANCE.abService().LJIIZILJ()) {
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
