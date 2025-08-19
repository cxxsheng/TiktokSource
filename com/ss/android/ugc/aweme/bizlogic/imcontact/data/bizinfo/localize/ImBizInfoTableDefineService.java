package com.ss.android.ugc.aweme.bizlogic.imcontact.data.bizinfo.localize;

import X.C376760Ej9;
import X.C378520Elz;
import X.InterfaceC377210Ejs;
import X.InterfaceC378530Em0;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.bizinfo.BizInfoImUserConverter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactMigrateUCExperiments;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.LocalizeImBizInfoEntity;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.UcTableIMBizInfoEnableSettings;
import com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class ImBizInfoTableDefineService implements ILocalizeTableDefineService {
    public static volatile ImBizInfoTableDefineService LIZ;

    public static ImBizInfoTableDefineService LIZ() {
        if (LIZ == null) {
            synchronized (ImBizInfoTableDefineService.class) {
                if (LIZ == null) {
                    LIZ = new ImBizInfoTableDefineService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final InterfaceC377210Ejs LJ() {
        return new InterfaceC378530Em0() { // from class: X.0Em1
            @Override // X.InterfaceC378530Em0
            public final InterfaceC378660EmD LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC378530Em0
            public final InterfaceC378570Em4 LIZJ() {
                return new InterfaceC378570Em4() { // from class: X.0EmA
                    @Override // X.InterfaceC378570Em4
                    public final boolean LJ() {
                        return false;
                    }

                    @Override // X.InterfaceC378570Em4
                    public final Unit LJII() {
                        return Unit.INSTANCE;
                    }

                    @Override // X.InterfaceC378570Em4
                    public final Object LIZIZ(LocalizeRelationModifyScene localizeRelationModifyScene, FollowStatus followStatus, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }

                    @Override // X.InterfaceC378570Em4
                    public final Unit LIZLLL(LocalizeRelationModifyScene localizeRelationModifyScene, String str, String str2) {
                        return Unit.INSTANCE;
                    }

                    @Override // X.InterfaceC378570Em4
                    public final Object LJI(LocalizeRelationModifyScene localizeRelationModifyScene, String str, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC378570Em4
                    public final Object LIZJ(LocalizeRelationModifyScene localizeRelationModifyScene, User user, Continuation<? super Unit> continuation) {
                        C377860Ekv c377860Ekv = new C377860Ekv(localizeRelationModifyScene.getSceneValue());
                        C378860EmX c378860EmX = LocalizeImBizInfoEntity.Companion;
                        c378860EmX.getClass();
                        LocalizeImBizInfoEntity localizeImBizInfoEntity = (LocalizeImBizInfoEntity) ((C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class)).LIZLLL(c377860Ekv, user.getUid()).commit()).LIZ;
                        if (localizeImBizInfoEntity == null) {
                            localizeImBizInfoEntity = new LocalizeImBizInfoEntity();
                        }
                        Lazy lazy = BizInfoImUserConverter.LIZ;
                        BizInfoImUserConverter.LIZ(IMUser.Companion.fromUser(user), localizeImBizInfoEntity);
                        c378860EmX.getClass();
                        C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class)).LIZ(c377860Ekv, CollectionsKt__CollectionsJVMKt.listOf(localizeImBizInfoEntity), LocalizeConflictStrategy.Replace).commit();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC378570Em4
                    public final Object LIZ(LocalizeRelationModifyScene localizeRelationModifyScene, User user, Continuation<? super Unit> continuation) {
                        C377860Ekv c377860Ekv = new C377860Ekv(localizeRelationModifyScene.getSceneValue());
                        C378860EmX c378860EmX = LocalizeImBizInfoEntity.Companion;
                        c378860EmX.getClass();
                        LocalizeImBizInfoEntity localizeImBizInfoEntity = (LocalizeImBizInfoEntity) ((C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class)).LIZLLL(c377860Ekv, user.getUid()).commit()).LIZ;
                        if (localizeImBizInfoEntity != null) {
                            Lazy lazy = BizInfoImUserConverter.LIZ;
                            InterfaceC378880EmZ interfaceC378880EmZ = (InterfaceC378880EmZ) BizInfoImUserConverter.LIZ.getValue();
                            if (interfaceC378880EmZ != null) {
                                interfaceC378880EmZ.LIZ(user, localizeImBizInfoEntity);
                            }
                            c378860EmX.getClass();
                            C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class)).LIZ(c377860Ekv, CollectionsKt__CollectionsJVMKt.listOf(localizeImBizInfoEntity), LocalizeConflictStrategy.Replace).commit();
                        } else {
                            UserEntityRelationLocalModifyListener.LIZ.getClass();
                            if (UserEntityRelationLocalModifyListener.LJIIJ(user)) {
                                LocalizeImBizInfoEntity localizeImBizInfoEntity2 = new LocalizeImBizInfoEntity();
                                Lazy lazy2 = BizInfoImUserConverter.LIZ;
                                BizInfoImUserConverter.LIZ(IMUser.Companion.fromUser(user), localizeImBizInfoEntity2);
                                c378860EmX.getClass();
                                C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class)).LIZ(c377860Ekv, CollectionsKt__CollectionsJVMKt.listOf(localizeImBizInfoEntity2), LocalizeConflictStrategy.Replace).commit();
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // X.InterfaceC378570Em4
                    public final Object LJFF(LocalizeRelationModifyScene localizeRelationModifyScene, String str, boolean z, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }
                };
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
        C376760Ej9 c376760Ej9 = new C376760Ej9("im_biz_info", LocalizeImBizInfoEntity.class, SyncMode.Single, false);
        c376760Ej9.LJI = new C378520Elz();
        return c376760Ej9;
    }

    @Override // com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService
    public final boolean isEnable() {
        if (((Boolean) IMContactMigrateUCExperiments.LIZ.getValue()).booleanValue() && ((Boolean) UcTableIMBizInfoEnableSettings.LIZ.getValue()).booleanValue()) {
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
