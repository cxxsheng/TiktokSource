package com.ss.android.ugc.aweme.usercenter.service;

import X.C1050920dLT;
import X.C378650EmC;
import X.C379350EnK;
import X.C381420Eqf;
import X.InterfaceC19327110cc;
import X.InterfaceC379550Ene;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS106S1000000_8;
import kotlin.jvm.internal.ALambdaS137S1200000_8;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS38S2000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class UCUserRelationStatusLocalUpdateService implements InterfaceC19327110cc {
    public static final UCUserRelationStatusLocalUpdateService LIZ = new UCUserRelationStatusLocalUpdateService();
    public static long LIZIZ;

    public static UserRelationStatusLocalUpdateServiceV2 LJIIIIZZ() {
        if (SystemClock.elapsedRealtime() < LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable local modification until ");
            sb.append(LIZIZ);
            C379350EnK.LIZIZ(StringBuilderCache.release(sb));
            return null;
        }
        return UserRelationStatusLocalUpdateServiceV2.LIZ;
    }

    public static void LJIIJJI(User user) {
        if (user == null) {
            return;
        }
        LJIILIIL("not_show", new ALambdaS839S0100000_8(user, 424));
    }

    public static void LJIIL(User user) {
        if (user == null) {
            return;
        }
        LJIILIIL("not_other_show", new ALambdaS839S0100000_8(user, 425));
    }

    public static boolean LJIIIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<String> listLJ = UserCenterConfigDowngradeSettings.LIZ().LJ();
        if ((listLJ == null || !listLJ.contains(scene)) && UserCenterUtils.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZIZ(String str) {
        UserRelationStatusLocalUpdateServiceV2 userRelationStatusLocalUpdateServiceV2LJIIIIZZ = LJIIIIZZ();
        if (userRelationStatusLocalUpdateServiceV2LJIIIIZZ != null) {
            userRelationStatusLocalUpdateServiceV2LJIIIIZZ.LIZIZ(str);
        }
        if (str.length() == 0) {
            return;
        }
        LJIILIIL("remove_fans", new ALambdaS106S1000000_8(str, 5));
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZJ(FollowStatus followStatus) {
        UserRelationStatusLocalUpdateServiceV2 userRelationStatusLocalUpdateServiceV2LJIIIIZZ = LJIIIIZZ();
        if (userRelationStatusLocalUpdateServiceV2LJIIIIZZ != null) {
            userRelationStatusLocalUpdateServiceV2LJIIIIZZ.LIZJ(followStatus);
        }
        LJIILIIL("follow", new ALambdaS839S0100000_8(followStatus, 423));
    }

    @Override // X.InterfaceC19327110cc
    public final void LJFF(String str) {
        LJIIIIZZ();
        if (str != null && str.length() != 0) {
            LJIILIIL("recommend_dislike", new ALambdaS106S1000000_8(str, 4));
        }
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZLLL(User user) {
        String uid;
        UserRelationStatusLocalUpdateServiceV2 userRelationStatusLocalUpdateServiceV2LJIIIIZZ = LJIIIIZZ();
        if (userRelationStatusLocalUpdateServiceV2LJIIIIZZ != null) {
            userRelationStatusLocalUpdateServiceV2LJIIIIZZ.LIZLLL(user);
        }
        if (user != null && (uid = user.getUid()) != null && uid.length() != 0) {
            LJIILIIL("enter_profile_homepage", new ALambdaS137S1200000_8(user, uid, new C378650EmC("enter_profile_homepage", LocalizeDataNetScene.None, null), 7));
        }
    }

    public final void LJIIJ(C1050920dLT c1050920dLT) {
        String str;
        if (LJIIIIZZ() != null) {
            if (c1050920dLT != null) {
                String str2 = c1050920dLT.LIZ;
                if (str2 != null && str2.length() != 0) {
                    UserRelationStatusLocalUpdateServiceV2.LJI(null, new UserRelationStatusLocalUpdateServiceV2$onBlockChangedModel$1(str2, c1050920dLT, null));
                }
            } else {
                return;
            }
        }
        if (c1050920dLT != null && (str = c1050920dLT.LIZ) != null && str.length() != 0) {
            LJIILIIL("block", new ALambdaS184S1100000_8(c1050920dLT, str, 15));
        }
    }

    @Override // X.InterfaceC19327110cc
    public final void LJ(String str, String str2) {
        UserRelationStatusLocalUpdateServiceV2 userRelationStatusLocalUpdateServiceV2LJIIIIZZ = LJIIIIZZ();
        if (userRelationStatusLocalUpdateServiceV2LJIIIIZZ != null) {
            userRelationStatusLocalUpdateServiceV2LJIIIIZZ.LJ(str, str2);
        }
        if (str != null && str.length() != 0) {
            LJIILIIL("modify_remark_name", new ALambdaS38S2000000_8(str, str2, 5));
        }
    }

    public static void LJI(String str, String str2) {
        int i;
        InterfaceC379550Ene<CloseFriendModel, C381420Eqf> interfaceC379550EneLIZLLL = TableStorageIns.LIZ.LIZLLL();
        C381420Eqf c381420Eqf = (C381420Eqf) interfaceC379550EneLIZLLL.LJI().query(str);
        if (c381420Eqf != null) {
            int i2 = c381420Eqf.LJ;
            if (i2 != 1) {
                if (i2 != 3) {
                    i = i2;
                } else {
                    i = 2;
                }
            } else {
                i = 0;
            }
            c381420Eqf.LJ = i;
            if (i2 != i) {
                interfaceC379550EneLIZLLL.LIZJ(str2).LIZ(CollectionsKt__CollectionsJVMKt.listOf(c381420Eqf));
            }
        }
    }

    public static void LJIILIIL(String str, Function0 function0) {
        if (SystemClock.elapsedRealtime() < LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable local modification until ");
            sb.append(LIZIZ);
            C379350EnK.LIZIZ(StringBuilderCache.release(sb));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", "switch_account_local_write");
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_center_data_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService", "com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService", "onSceneAllow", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "0");
            return;
        }
        if (!LJIIIZ(str)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) UCCoroutineTools.LIZJ.getValue(), null, null, new UCUserRelationStatusLocalUpdateService$onSceneAllow$1(function0, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(java.lang.String r9, java.lang.String r10) {
        /*
            X.1DCZ r0 = X.C1DCZ.LIZIZ
            X.10lD r1 = r0.LIZ()
            java.lang.String r0 = "uc"
            r6 = r9
            boolean r5 = r1.LIZIZ(r0, r6)
            boolean r0 = X.C382040Erf.LIZJ()
            r3 = 1
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns r0 = com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns.LIZ
            X.0Ene r0 = r0.LJIIIIZZ()
            X.0EnO r0 = r0.LJI()
            java.lang.Object r4 = r0.query(r6)
            X.0Ep2 r4 = (X.C380410Ep2) r4
            int r1 = r10.hashCode()
            r0 = -293975397(0xffffffffee7a4a9b, float:-1.9365361E28)
            r2 = 3
            if (r1 == r0) goto L82
            r0 = 93832333(0x597c48d, float:1.4272173E-35)
            if (r1 == r0) goto L96
            r0 = 1098034454(0x4172ad16, float:15.167257)
            if (r1 != r0) goto L9e
            java.lang.String r0 = "cancel_follow"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L9e
            if (r4 == 0) goto L9e
            int r0 = r4.LJ
            if (r0 == r3) goto L4a
            int r0 = r4.LJ
            if (r0 != r2) goto L9e
        L4a:
            com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns r0 = com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns.LIZ
            X.0Ene r0 = r0.LJIIIIZZ()
            X.0Eo0 r2 = r0.LIZJ(r10)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r6)
            r0 = 0
            r2.LJI(r1, r0)
        L5c:
            if (r5 == 0) goto L81
            if (r3 == 0) goto L81
            X.103O r3 = new X.103O
            X.103N r5 = new X.103N
            r7 = 0
            r10 = 0
            r8 = r7
            r9 = r7
            r5.<init>(r6, r7, r8, r9, r10)
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r5)
            X.0Env r1 = new X.0Env
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.<init>(r0)
            java.lang.String r0 = "relative_change"
            r3.<init>(r2, r0, r1)
            com.ss.android.ugc.aweme.relation.mate.MateDataServiceImpl.LIZ(r3)
        L81:
            return
        L82:
            java.lang.String r0 = "remove_fans"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L9e
            if (r4 == 0) goto L9e
            int r1 = r4.LJ
            r0 = 2
            if (r1 == r0) goto L4a
            int r0 = r4.LJ
            if (r0 != r2) goto L9e
            goto L4a
        L96:
            java.lang.String r0 = "block"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4a
        L9e:
            r3 = 0
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService.LJII(java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC19327110cc
    public final void LIZ(String str, Function0 onFinish, boolean z) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        UserRelationStatusLocalUpdateServiceV2 userRelationStatusLocalUpdateServiceV2LJIIIIZZ = LJIIIIZZ();
        if (userRelationStatusLocalUpdateServiceV2LJIIIIZZ != null) {
            userRelationStatusLocalUpdateServiceV2LJIIIIZZ.LIZ(str, onFinish, z);
        }
        if (str != null && str.length() != 0) {
            if (SystemClock.elapsedRealtime() < LIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disable local modification until ");
                sb.append(LIZIZ);
                C379350EnK.LIZIZ(StringBuilderCache.release(sb));
            } else if (LJIIIZ("mark_friend")) {
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) UCCoroutineTools.LIZJ.getValue(), null, null, new UCUserRelationStatusLocalUpdateService$onFriendStatusChange$1(str, z, onFinish, null), 3, null);
                return;
            }
            onFinish.invoke();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(java.lang.String r7, java.lang.Integer r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns r0 = com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns.LIZ
            X.0Ene r6 = r0.LJFF()
            X.0EnO r0 = r6.LJI()
            java.lang.Object r4 = r0.query(r9)
            X.0EpD r4 = (X.C380520EpD) r4
            boolean r0 = X.C487001oH.LIZ()
            r5 = 0
            r3 = 1
            r1 = 2
            if (r0 == 0) goto L63
            if (r8 == 0) goto L32
            int r0 = r8.intValue()
            if (r0 != 0) goto L48
            if (r4 == 0) goto L31
            X.0Eo0 r1 = r6.LIZJ(r7)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r9)
            r1.LJI(r0, r5)
        L31:
            return
        L32:
            if (r10 == 0) goto L31
            if (r4 == 0) goto L31
            int r0 = r4.LJ
            if (r0 != r1) goto L31
            r4.LJ = r3
            X.0Eo0 r1 = r6.LIZJ(r7)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)
            r1.LIZ(r0)
            return
        L48:
            if (r4 != 0) goto L4f
            X.0EpD r4 = new X.0EpD
            r4.<init>()
        L4f:
            r4.LIZLLL = r9
            int r0 = r8.intValue()
            r4.LJ = r0
            X.0Eo0 r1 = r6.LIZJ(r7)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)
            r1.LIZ(r0)
            return
        L63:
            if (r8 == 0) goto La8
            int r0 = r8.intValue()
            if (r0 != r1) goto Lab
        L6b:
            r2 = 1
        L6c:
            if (r4 == 0) goto L91
            int r0 = r4.LJ
            if (r0 == r1) goto L73
            r3 = 0
        L73:
            if (r2 != r3) goto Lad
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateLocalFollowStatus: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ", skip not change, double_follow:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C379350EnK.LIZIZ(r0)
        L90:
            return
        L91:
            if (r2 == 0) goto L90
            X.0EpD r0 = new X.0EpD
            r0.<init>()
            r0.LIZLLL = r9
            r0.LJ = r1
            X.0Eo0 r1 = r6.LIZJ(r7)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r1.LIZ(r0)
            return
        La8:
            if (r10 != 0) goto Lab
            goto L6b
        Lab:
            r2 = 0
            goto L6c
        Lad:
            if (r2 != 0) goto Lbb
            X.0Eo0 r1 = r6.LIZJ(r7)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r9)
            r1.LJI(r0, r5)
            return
        Lbb:
            r4.LJ = r1
            X.0Eo0 r1 = r6.LIZJ(r7)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)
            r1.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService.LJIILJJIL(java.lang.String, java.lang.Integer, java.lang.String, boolean):void");
    }
}
