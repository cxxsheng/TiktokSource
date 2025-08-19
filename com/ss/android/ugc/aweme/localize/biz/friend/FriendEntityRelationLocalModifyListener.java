package com.ss.android.ugc.aweme.localize.biz.friend;

import X.C376670Ej0;
import X.C377860Ekv;
import X.C378170ElQ;
import X.InterfaceC378570Em4;
import X.InterfaceC378580Em5;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class FriendEntityRelationLocalModifyListener implements InterfaceC378570Em4 {
    public static final FriendEntityRelationLocalModifyListener LIZ = new FriendEntityRelationLocalModifyListener();

    @Override // X.InterfaceC378570Em4
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC378570Em4
    public final Unit LJII() {
        return Unit.INSTANCE;
    }

    public final InterfaceC378580Em5<LocalizeFriendEntity> LJIIIZ() {
        return C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeFriendEntity.class));
    }

    public final C377860Ekv LJIIIIZZ(LocalizeRelationModifyScene localizeRelationModifyScene) {
        return new C377860Ekv(localizeRelationModifyScene.getSceneValue());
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
        boolean z = true;
        if (user.newFriendType != 1) {
            z = false;
        }
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        Object objLJFF = LJFF(localizeRelationModifyScene, uid, z, continuation);
        if (objLJFF == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJFF;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Object LJI(LocalizeRelationModifyScene localizeRelationModifyScene, String str, Continuation<? super Unit> continuation) {
        Object objLIZIZ = LJIIIZ().LIZLLL(LJIIIIZZ(localizeRelationModifyScene), new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(str))).LIZIZ(continuation);
        if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    @Override // X.InterfaceC378570Em4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r9, com.ss.android.ugc.aweme.profile.model.FollowStatus r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.biz.friend.FriendEntityRelationLocalModifyListener.LIZIZ(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene, com.ss.android.ugc.aweme.profile.model.FollowStatus, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC378570Em4
    public final Object LJFF(LocalizeRelationModifyScene localizeRelationModifyScene, String str, boolean z, Continuation<? super Unit> continuation) {
        if (z) {
            LocalizeFriendEntity localizeFriendEntity = new LocalizeFriendEntity();
            localizeFriendEntity.setUid(str);
            Object objLIZIZ = LJIIIZ().LIZ(LJIIIIZZ(localizeRelationModifyScene), CollectionsKt__CollectionsJVMKt.listOf(localizeFriendEntity), LocalizeConflictStrategy.KeepOld).LIZIZ(continuation);
            if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZIZ;
            }
            return Unit.INSTANCE;
        }
        Object objLIZIZ2 = LJIIIZ().LIZLLL(LJIIIIZZ(localizeRelationModifyScene), new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(str))).LIZIZ(continuation);
        if (objLIZIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ2;
        }
        return Unit.INSTANCE;
    }
}
