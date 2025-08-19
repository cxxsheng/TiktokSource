package com.ss.android.ugc.aweme.localize.biz.user;

import X.C377860Ekv;
import X.C378090ElI;
import X.C378230ElW;
import X.InterfaceC378570Em4;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactMigrateUCExperiments;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserEntityRelationLocalModifyListener implements InterfaceC378570Em4 {
    public static final UserEntityRelationLocalModifyListener LIZ = new UserEntityRelationLocalModifyListener();

    @Override // X.InterfaceC378570Em4
    public final Unit LJII() {
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final boolean LJ() {
        return !IMContactMigrateUCExperiments.LIZ();
    }

    public final C377860Ekv LJIIIIZZ(LocalizeRelationModifyScene localizeRelationModifyScene) {
        return new C377860Ekv(localizeRelationModifyScene.getSceneValue());
    }

    public static boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.getFollowStatus() != 1 && user.getFollowStatus() != 2 && user.getFollowStatus() != 4 && (!IMContactMigrateUCExperiments.LIZ() || !IMProxy.get().getContactService().LJIJ())) {
            return false;
        }
        return true;
    }

    public static void LJIIIZ(boolean z, LocalizeRelationModifyScene localizeRelationModifyScene) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("table", "user");
        eventMapBuilderNewBuilder.appendParam("is_existed", ObjectExtKt.toInt(z));
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, localizeRelationModifyScene.getSceneValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_db_data_update", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener", "com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener", "mobUserNotExist", "(ZLcom/ss/android/ugc/aweme/localize/LocalizeRelationModifyScene;)V", "0");
    }

    public static void LJIIL(User user, LocalizeUserEntity localizeUserEntity) {
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        localizeUserEntity.setUidValue(uid);
        localizeUserEntity.setSecUidValue(user.getSecUid());
        localizeUserEntity.setShortId(user.getShortId());
        localizeUserEntity.setUniqueId(user.getUniqueId());
        localizeUserEntity.setNicknameValue(user.getNickname());
        localizeUserEntity.setAvatarThumb(user.getAvatarThumb());
        localizeUserEntity.setRemarkNameValue(user.getRemarkName());
        localizeUserEntity.setFollowStatusValue(user.getFollowStatus());
        localizeUserEntity.setFollowerStatus(user.getFollowerStatus());
        localizeUserEntity.setSignature(user.getSignature());
        localizeUserEntity.setCustomVerify(user.getCustomVerify());
        localizeUserEntity.setEnterpriseVerifyReason(user.getEnterpriseVerifyReason());
        localizeUserEntity.setAccountCertInfo(user.accountCertInfo);
        localizeUserEntity.setVerificationType(user.getVerificationType());
        localizeUserEntity.setSecret(ObjectExtKt.toInt(user.isSecret()));
        localizeUserEntity.setGender(user.getGender());
        localizeUserEntity.setCommerceUserLevel(user.getCommerceUserLevel());
        localizeUserEntity.setMateAddPermission(user.mateAddPermission);
        localizeUserEntity.setAvatarSmall(user.avatar168x168);
    }

    @Override // X.InterfaceC378570Em4
    public final Object LIZ(LocalizeRelationModifyScene localizeRelationModifyScene, User user, Continuation<? super Unit> continuation) {
        Object objLJIIJJI = LJIIJJI(localizeRelationModifyScene, user, LJIIJ(user), continuation);
        if (objLJIIJJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIIJJI;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378570Em4
    public final Object LIZJ(LocalizeRelationModifyScene localizeRelationModifyScene, User user, Continuation<? super Unit> continuation) {
        if (IMContactMigrateUCExperiments.LIZ()) {
            Object objLJIIJJI = LJIIJJI(localizeRelationModifyScene, user, IMContactMigrateUCExperiments.LIZ(), continuation);
            if (objLJIIJJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJIIJJI;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC378570Em4
    public final Unit LIZLLL(LocalizeRelationModifyScene localizeRelationModifyScene, String str, String str2) {
        boolean z;
        C378230ElW c378230ElW = LocalizeUserEntity.Companion;
        c378230ElW.getClass();
        LocalizeUserEntity localizeUserEntity = (LocalizeUserEntity) ((C378090ElI) C378230ElW.LIZ().LIZLLL(LJIIIIZZ(localizeRelationModifyScene), str).commit()).LIZ;
        if (localizeUserEntity != null) {
            localizeUserEntity.setRemarkNameValue(str2);
            c378230ElW.getClass();
            C378230ElW.LIZIZ().LIZ(LJIIIIZZ(localizeRelationModifyScene), CollectionsKt__CollectionsJVMKt.listOf(localizeUserEntity), LocalizeConflictStrategy.Replace).commit();
            z = true;
        } else {
            z = false;
        }
        LJIIIZ(z, localizeRelationModifyScene);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    @Override // X.InterfaceC378570Em4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r8, com.ss.android.ugc.aweme.profile.model.FollowStatus r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onFollowStatusChange$1
            if (r0 == 0) goto Laa
            r5 = r10
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onFollowStatusChange$1 r5 = (com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onFollowStatusChange$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Laa
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r3 = 1
            if (r0 == 0) goto L28
            if (r0 == r3) goto L59
            if (r0 != r6) goto Lb1
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r2 = r9.getUserId()
            if (r2 == 0) goto Lbc
            int r0 = r2.length()
            if (r0 == 0) goto Lbc
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0ElP r1 = X.C378230ElW.LIZ()
            X.0Ekv r0 = r7.LJIIIIZZ(r8)
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r0 = r1.LIZLLL(r0, r2)
            r5.L$0 = r7
            r5.L$1 = r8
            r5.L$2 = r9
            r5.label = r3
            java.lang.Object r1 = r0.LIZIZ(r5)
            if (r1 != r4) goto L57
            return r4
        L57:
            r2 = r7
            goto L68
        L59:
            java.lang.Object r9 = r5.L$2
            com.ss.android.ugc.aweme.profile.model.FollowStatus r9 = (com.ss.android.ugc.aweme.profile.model.FollowStatus) r9
            java.lang.Object r8 = r5.L$1
            com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r8 = (com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene) r8
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener r2 = (com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L68:
            X.0ElI r1 = (X.C378090ElI) r1
            V r1 = r1.LIZ
            com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity r1 = (com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity) r1
            if (r1 == 0) goto Lb9
            int r0 = r9.getFollowStatus()
            if (r0 != r6) goto L79
            r1.setFollowerStatus(r3)
        L79:
            int r0 = r9.getFollowStatus()
            r1.setFollowStatusValue(r0)
            r2.getClass()
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0Em5 r3 = X.C378230ElW.LIZIZ()
            X.0Ekv r2 = r2.LJIIIIZZ(r8)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy r0 = com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy.Replace
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r1 = r3.LIZ(r2, r1, r0)
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.L$2 = r0
            r5.label = r6
            java.lang.Object r0 = r1.LIZIZ(r5)
            if (r0 != r4) goto L25
            return r4
        Laa:
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onFollowStatusChange$1 r5 = new com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onFollowStatusChange$1
            r5.<init>(r7, r10)
            goto L12
        Lb1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener.LIZIZ(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene, com.ss.android.ugc.aweme.profile.model.FollowStatus, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    @Override // X.InterfaceC378570Em4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r11, java.lang.String r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onRemoveFollower$1
            if (r0 == 0) goto La5
            r7 = r13
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onRemoveFollower$1 r7 = (com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onRemoveFollower$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La5
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 0
            r8 = 2
            r2 = 1
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L5d
            if (r0 != r8) goto Lac
            java.lang.Object r4 = r7.L$2
            java.lang.Object r11 = r7.L$1
            com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r11 = (com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene) r11
            java.lang.Object r9 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L2e:
            if (r4 == 0) goto L31
            r5 = 1
        L31:
            r9.getClass()
            LJIIIZ(r5, r11)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0ElP r1 = X.C378230ElW.LIZ()
            X.0Ekv r0 = r10.LJIIIIZZ(r11)
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r0 = r1.LIZLLL(r0, r12)
            r7.L$0 = r10
            r7.L$1 = r11
            r7.label = r2
            java.lang.Object r1 = r0.LIZIZ(r7)
            if (r1 != r6) goto L5b
            return r6
        L5b:
            r9 = r10
            goto L68
        L5d:
            java.lang.Object r11 = r7.L$1
            com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r11 = (com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene) r11
            java.lang.Object r9 = r7.L$0
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener r9 = (com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L68:
            X.0ElI r1 = (X.C378090ElI) r1
            V r4 = r1.LIZ
            com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity r4 = (com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity) r4
            if (r4 == 0) goto L31
            r4.setFollowerStatus(r5)
            int r0 = r4.getFollowStatusValue()
            if (r0 != r8) goto L7c
            r4.setFollowStatusValue(r2)
        L7c:
            r9.getClass()
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0Em5 r3 = X.C378230ElW.LIZIZ()
            X.0Ekv r2 = r9.LJIIIIZZ(r11)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r4)
            com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy r0 = com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy.Replace
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r0 = r3.LIZ(r2, r1, r0)
            r7.L$0 = r9
            r7.L$1 = r11
            r7.L$2 = r4
            r7.label = r8
            java.lang.Object r0 = r0.LIZIZ(r7)
            if (r0 != r6) goto L2e
            return r6
        La5:
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onRemoveFollower$1 r7 = new com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$onRemoveFollower$1
            r7.<init>(r10, r13)
            goto L12
        Lac:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener.LJI(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC378570Em4
    public final Object LJFF(LocalizeRelationModifyScene localizeRelationModifyScene, String str, boolean z, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene r10, com.ss.android.ugc.aweme.profile.model.User r11, boolean r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$tryWrite$1
            if (r0 == 0) goto Lc5
            r4 = r13
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$tryWrite$1 r4 = (com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$tryWrite$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc5
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r7 = 3
            r8 = 2
            r2 = 1
            if (r0 == 0) goto L2b
            if (r0 == r2) goto L56
            if (r0 == r8) goto Ld4
            if (r0 != r7) goto Lcc
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0Ekv r6 = r9.LJIIIIZZ(r10)
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0ElP r1 = X.C378230ElW.LIZ()
            java.lang.String r0 = r11.getUid()
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r0 = r1.LIZLLL(r6, r0)
            r4.L$0 = r9
            r4.L$1 = r11
            r4.L$2 = r6
            r4.Z$0 = r12
            r4.label = r2
            java.lang.Object r1 = r0.LIZIZ(r4)
            if (r1 != r3) goto L54
            return r3
        L54:
            r0 = r9
            goto L65
        L56:
            boolean r12 = r4.Z$0
            java.lang.Object r6 = r4.L$2
            X.0Ekv r6 = (X.C377860Ekv) r6
            java.lang.Object r11 = r4.L$1
            com.ss.android.ugc.aweme.profile.model.User r11 = (com.ss.android.ugc.aweme.profile.model.User) r11
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L65:
            X.0ElI r1 = (X.C378090ElI) r1
            V r1 = r1.LIZ
            com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity r1 = (com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity) r1
            r5 = 0
            if (r1 == 0) goto L96
            r0.getClass()
            LJIIL(r11, r1)
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0Em5 r2 = X.C378230ElW.LIZIZ()
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy r0 = com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy.Replace
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r0 = r2.LIZ(r6, r1, r0)
            r4.L$0 = r5
            r4.L$1 = r5
            r4.L$2 = r5
            r4.label = r8
            java.lang.Object r0 = r0.LIZIZ(r4)
            if (r0 != r3) goto Ld7
            return r3
        L96:
            if (r12 == 0) goto Lda
            com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity r1 = new com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity
            r1.<init>()
            r0.getClass()
            LJIIL(r11, r1)
            X.0ElW r0 = com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity.Companion
            r0.getClass()
            X.0Em5 r2 = X.C378230ElW.LIZIZ()
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy r0 = com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy.Replace
            com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable r0 = r2.LIZ(r6, r1, r0)
            r4.L$0 = r5
            r4.L$1 = r5
            r4.L$2 = r5
            r4.label = r7
            java.lang.Object r0 = r0.LIZIZ(r4)
            if (r0 != r3) goto L28
            return r3
        Lc5:
            com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$tryWrite$1 r4 = new com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener$tryWrite$1
            r4.<init>(r9, r13)
            goto L12
        Lcc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld4:
            kotlin.ResultKt.throwOnFailure(r1)
        Ld7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lda:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener.LJIIJJI(com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene, com.ss.android.ugc.aweme.profile.model.User, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
