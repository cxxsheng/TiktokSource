package com.ss.android.ugc.aweme.usercenter.internal.net;

import X.C08CP;
import X.C1388370m7k;
import X.C1787870wW6;
import X.C378490Elw;
import X.C379350EnK;
import X.C379750Eny;
import X.C380210Eoi;
import X.C556160Lkp;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.UserCenterKeepAliveConnectionDisableSettings;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalDataCenterSettings;
import com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDbStorage;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService;
import com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class UserCenterObserverManager {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(371));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(374));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(375));

    public static void LIZ() {
        C379350EnK.LIZIZ("UserCenterObserverManager init");
        if (!LIZ) {
            LIZ = true;
            AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterObserverManager$initUserChangeListener$1
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "UserCenterObserverManager";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) {
                    BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UserCenterObserverManager$initUserChangeListener$1$onUserLogin$1(null), 3, null);
                    C378490Elw.LIZIZ.initService().LIZIZ();
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UserCenterObserverManager$initUserChangeListener$1$onUserLogout$1(null), 3, null);
                    UCUserRelationStatusLocalUpdateService.LIZIZ = SystemClock.elapsedRealtime() + TimeUnit.SECONDS.toMillis(LocalDataCenterSettings.LIZ().LIZ());
                    C378490Elw.LIZIZ.initService().LIZIZ();
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    if (Intrinsics.areEqual(newUser.getUid(), AccountProxyService.userService().getCurUserId())) {
                        UserRelationStatusLocalUpdateServiceV2.LJIIIIZZ(newUser);
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UserCenterObserverManager$initUserChangeListener$1$onUserSwitched$1(null), 3, null);
                    UCUserRelationStatusLocalUpdateService.LIZIZ = SystemClock.elapsedRealtime() + TimeUnit.SECONDS.toMillis(LocalDataCenterSettings.LIZ().LIZ());
                    C378490Elw.LIZIZ.initService().LIZIZ();
                }
            });
        }
        if (UserCenterUtils.LIZ() && !LIZIZ) {
            LIZIZ = true;
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LIZJ(new Observer() { // from class: X.0Ens
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    UCUserRelationStatusLocalUpdateService.LIZ.LJIIJ((C1050920dLT) obj);
                }
            });
            iUserService.LJJIJLIJ(new Observer() { // from class: X.0Ent
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    UCUserRelationStatusLocalUpdateService.LJIIJJI((User) obj);
                }
            });
            iUserService.LJ(C08CP.LIZ(AFLambdaS360S0000000_8.get$arr$(341)), new Observer() { // from class: X.0Enu
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    UCUserRelationStatusLocalUpdateService.LJIIL((User) obj);
                }
            });
            if (!((Boolean) UserCenterKeepAliveConnectionDisableSettings.LIZ.getValue()).booleanValue()) {
                C379350EnK.LIZIZ("UserCenterObserverManager register fronted");
                WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) LIZLLL.getValue(), (WsDataReceiveListener) LJ.getValue());
            } else {
                C379350EnK.LIZIZ("UserCenterObserverManager register fronted, skip");
            }
            ((C1388370m7k) LIZJ.getValue()).LIZ(AFLambdaS304S0000000_8.get$arr$(372), AFLambdaS304S0000000_8.get$arr$(373));
        }
    }

    public static void LIZIZ() {
        Unit unit;
        if (!UserCenterUtils.LIZ()) {
            return;
        }
        C379350EnK.LIZIZ("releaseWhenAccountChange");
        C379750Eny.LIZIZ();
        C1787870wW6 c1787870wW6 = (C1787870wW6) UserCenterDbStorage.LIZ.getValue();
        Set<Map.Entry<String, C380210Eoi>> setEntrySet = c1787870wW6.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        List list = CollectionsKt___CollectionsKt.toList(setEntrySet);
        Set<Map.Entry<String, C380210Eoi>> setEntrySet2 = c1787870wW6.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
        List list2 = CollectionsKt___CollectionsKt.toList(setEntrySet2);
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C380210Eoi c380210Eoi = (C380210Eoi) ((Map.Entry) next).getValue();
            if (c380210Eoi != null) {
                str = c380210Eoi.LIZJ;
            }
            if (!Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
                arrayList.add(next);
            }
        }
        C379350EnK.LIZIZ("close all db, all:" + list.size() + ", otherDbs:" + arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            c1787870wW6.LIZ.remove(((Map.Entry) it2.next()).getKey());
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            try {
                C380210Eoi c380210Eoi2 = (C380210Eoi) ((Map.Entry) it3.next()).getValue();
                if (c380210Eoi2 != null) {
                    c380210Eoi2.LIZIZ();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.db.use19", "clooth", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
