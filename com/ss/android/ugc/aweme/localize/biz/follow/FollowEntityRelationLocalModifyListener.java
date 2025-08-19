package com.ss.android.ugc.aweme.localize.biz.follow;

import X.C376310EiQ;
import X.C376670Ej0;
import X.C377860Ekv;
import X.C378090ElI;
import X.C378170ElQ;
import X.C487001oH;
import X.InterfaceC377890Eky;
import X.InterfaceC378570Em4;
import X.InterfaceC378580Em5;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class FollowEntityRelationLocalModifyListener implements InterfaceC378570Em4 {
    public static final FollowEntityRelationLocalModifyListener LIZ = new FollowEntityRelationLocalModifyListener();

    @Override // X.InterfaceC378570Em4
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC378570Em4
    public final Unit LJII() {
        return Unit.INSTANCE;
    }

    public final InterfaceC378580Em5<LocalizeFollowEntity> LJIIIIZZ() {
        LocalizeFollowEntity.Companion.getClass();
        return C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class));
    }

    @Override // X.InterfaceC378570Em4
    public final Object LIZJ(LocalizeRelationModifyScene localizeRelationModifyScene, User user, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Unit LIZLLL(LocalizeRelationModifyScene localizeRelationModifyScene, String str, String str2) {
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Object LIZ(LocalizeRelationModifyScene localizeRelationModifyScene, User user, Continuation<? super Unit> continuation) {
        Object objLJIIIZ = LJIIIZ(user.getUid(), user.getFollowStatus(), localizeRelationModifyScene, continuation);
        if (objLJIIIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIIIZ;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Object LIZIZ(LocalizeRelationModifyScene localizeRelationModifyScene, FollowStatus followStatus, Continuation<? super Unit> continuation) {
        Object objLJIIIZ = LJIIIZ(followStatus.getUserId(), followStatus.getFollowStatus(), localizeRelationModifyScene, continuation);
        if (objLJIIIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIIIZ;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Object LJI(LocalizeRelationModifyScene localizeRelationModifyScene, String str, Continuation<? super Unit> continuation) {
        if (str != null && str.length() != 0) {
            C377860Ekv c377860Ekv = new C377860Ekv(localizeRelationModifyScene.getSceneValue());
            if (C487001oH.LIZ()) {
                Object objLIZIZ = LJIIIIZZ().LIZJ(c377860Ekv, new C376310EiQ(CollectionsKt__CollectionsJVMKt.listOf(str)), AFLambdaS360S0000000_8.get$arr$(235)).LIZIZ(continuation);
                if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZIZ;
                }
                return Unit.INSTANCE;
            }
            Object objLIZIZ2 = LJIIIIZZ().LIZLLL(c377860Ekv, new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(str))).LIZIZ(continuation);
            if (objLIZIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZIZ2;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Object LJFF(LocalizeRelationModifyScene localizeRelationModifyScene, String str, boolean z, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object LJIIIZ(String str, final int i, LocalizeRelationModifyScene localizeRelationModifyScene, Continuation<? super Unit> continuation) {
        if (str != null && str.length() != 0) {
            C377860Ekv c377860Ekv = new C377860Ekv(localizeRelationModifyScene.getSceneValue());
            if (C487001oH.LIZ()) {
                if (i != 0) {
                    LocalizeFollowEntity localizeFollowEntity = new LocalizeFollowEntity();
                    localizeFollowEntity.setUid(str);
                    localizeFollowEntity.setFollowStatus(i);
                    Object objLIZIZ = LJIIIIZZ().LJ(c377860Ekv, CollectionsKt__CollectionsJVMKt.listOf(localizeFollowEntity), new InterfaceC377890Eky<LocalizeFollowEntity>() { // from class: X.0Em8
                        @Override // X.InterfaceC377890Eky
                        public final Object LIZ(InterfaceC377530EkO interfaceC377530EkO, InterfaceC377530EkO interfaceC377530EkO2) {
                            LocalizeFollowEntity old = (LocalizeFollowEntity) interfaceC377530EkO;
                            Intrinsics.checkNotNullParameter(old, "old");
                            Intrinsics.checkNotNullParameter(interfaceC377530EkO2, "new");
                            old.setFollowStatus(i);
                            return old;
                        }
                    }).LIZIZ(continuation);
                    if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLIZIZ;
                    }
                } else {
                    Object objLIZIZ2 = LJIIIIZZ().LIZLLL(c377860Ekv, new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(str))).LIZIZ(continuation);
                    if (objLIZIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLIZIZ2;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i == 2) {
                LocalizeFollowEntity.Companion.getClass();
                LocalizeFollowEntity localizeFollowEntity2 = (LocalizeFollowEntity) ((C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZLLL(c377860Ekv, str).commit()).LIZ;
                if (localizeFollowEntity2 == null) {
                    localizeFollowEntity2 = new LocalizeFollowEntity();
                }
                localizeFollowEntity2.setUid(str);
                localizeFollowEntity2.setFollowStatus(2);
                Object objLIZIZ3 = LJIIIIZZ().LIZ(c377860Ekv, CollectionsKt__CollectionsJVMKt.listOf(localizeFollowEntity2), LocalizeConflictStrategy.Replace).LIZIZ(continuation);
                if (objLIZIZ3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZIZ3;
                }
                return Unit.INSTANCE;
            }
            Object objLIZIZ4 = LJIIIIZZ().LIZLLL(c377860Ekv, new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(str))).LIZIZ(continuation);
            if (objLIZIZ4 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZIZ4;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
