package com.ss.android.ugc.aweme.usercenter.service;

import X.C377860Ekv;
import X.C378090ElI;
import X.C378230ElW;
import X.InterfaceC19327110cc;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.localize.LocalizeRelationModifyScene;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2 implements InterfaceC19327110cc {
    public static final UserRelationStatusLocalUpdateServiceV2 LIZ = new UserRelationStatusLocalUpdateServiceV2();

    @Override // X.InterfaceC19327110cc
    public final void LJFF(String str) {
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZIZ(String str) {
        LJI(null, new UserRelationStatusLocalUpdateServiceV2$onRemoveFollower$1(str, null));
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZJ(FollowStatus followStatus) {
        LJI(null, new UserRelationStatusLocalUpdateServiceV2$onFollowStatusChange$1(followStatus, null));
    }

    public static void LJIIIIZZ(User user) {
        if (user == null) {
            return;
        }
        LJI(new UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$2(user, null), new UserRelationStatusLocalUpdateServiceV2$onMyUserInfoUpdate$1(user, null));
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZLLL(User user) {
        if (user == null) {
            return;
        }
        LJI(new UserRelationStatusLocalUpdateServiceV2$onFullUserLoaded$2(user, null), new UserRelationStatusLocalUpdateServiceV2$onFullUserLoaded$1(user, null));
    }

    @Override // X.InterfaceC19327110cc
    public final void LJ(String str, String str2) {
        if (str != null) {
            LJI(null, new UserRelationStatusLocalUpdateServiceV2$onRemarkNameChange$1(str, str2, null));
        }
    }

    public static void LJI(Function1 function1, Function3 function3) {
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UserRelationStatusLocalUpdateServiceV2$loopTables$1(function1, function3, null), 3, null);
    }

    public static void LJII(String str, LocalizeRelationModifyScene localizeRelationModifyScene) {
        if (str != null && str.length() != 0 && IMProxy.get().getContactService().LJI()) {
            LocalizeUserEntity.Companion.getClass();
            if (((C378090ElI) C378230ElW.LIZ().LIZLLL(new C377860Ekv(localizeRelationModifyScene.getSceneValue()), str).commit()).LIZ != 0) {
                IMProxy.get().getContactService().LJ().LIZ(str);
            }
        }
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZ(String str, Function0 onFinish, boolean z) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UserRelationStatusLocalUpdateServiceV2$onFriendStatusChange$1(onFinish, str, z, null), 3, null);
    }
}
