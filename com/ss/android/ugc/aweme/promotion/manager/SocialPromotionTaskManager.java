package com.ss.android.ugc.aweme.promotion.manager;

import X.C634002Sp;
import X.C787020UnJ;
import X.InterfaceC2254291D5c;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.innerpush.SocialPromotionPushHandler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes44.dex */
public final class SocialPromotionTaskManager {
    public static volatile boolean LIZIZ;
    public static boolean LJFF;
    public static final SocialPromotionTaskManager LIZ = new SocialPromotionTaskManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(544));
    public static final SocialPromotionTaskManager$accountChangeListener$1 LIZLLL = new IAccountUserService.IAccountUserChangeListener() { // from class: com.ss.android.ugc.aweme.promotion.manager.SocialPromotionTaskManager$accountChangeListener$1
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "SocialPromotionTaskManager";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            ALog.i("PromotionTaskManager", "onUserLogin");
            SocialPromotionTaskManager.LIZ.getClass();
            SocialPromotionTaskManager.LIZ();
            SocialPromotionTaskManager.LIZJ(new ALambdaS932S0100000_48(user, 404));
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            ALog.i("PromotionTaskManager", "onUserLogout");
            SocialPromotionTaskManager.LIZ.getClass();
            SocialPromotionTaskManager.LIZ();
            SocialPromotionTaskManager.LIZJ(new ALambdaS932S0100000_48(user, 405));
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            ALog.i("PromotionTaskManager", "onUserInfoUpdate");
            SocialPromotionTaskManager socialPromotionTaskManager = SocialPromotionTaskManager.LIZ;
            ALambdaS520S0200000_48 aLambdaS520S0200000_48 = new ALambdaS520S0200000_48(user, newUser, 106);
            socialPromotionTaskManager.getClass();
            SocialPromotionTaskManager.LIZJ(aLambdaS520S0200000_48);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            ALog.i("PromotionTaskManager", "onUserSwitched");
            SocialPromotionTaskManager.LIZ.getClass();
            SocialPromotionTaskManager.LIZ();
            SocialPromotionTaskManager.LIZJ(new ALambdaS520S0200000_48(oldUser, newUser, 107));
        }
    };
    public static final ActivityStack.OnAppBackGroundListener LJ = new ActivityStack.OnAppBackGroundListener() { // from class: com.ss.android.ugc.aweme.promotion.manager.SocialPromotionTaskManager$appForegroundListener$1
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            ALog.i("PromotionTaskManager", "onAppBackground");
            SocialPromotionTaskManager socialPromotionTaskManager = SocialPromotionTaskManager.LIZ;
            AFLambdaS407S0000000_48 aFLambdaS407S0000000_48 = AFLambdaS407S0000000_48.get$arr$(146);
            socialPromotionTaskManager.getClass();
            SocialPromotionTaskManager.LIZJ(aFLambdaS407S0000000_48);
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            ALog.i("PromotionTaskManager", "onAppForeground");
            SocialPromotionTaskManager socialPromotionTaskManager = SocialPromotionTaskManager.LIZ;
            AFLambdaS407S0000000_48 aFLambdaS407S0000000_48 = AFLambdaS407S0000000_48.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
            socialPromotionTaskManager.getClass();
            SocialPromotionTaskManager.LIZJ(aFLambdaS407S0000000_48);
        }
    };
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(542));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(543));

    public static void LIZ() {
        ALog.i("PromotionTaskManager", "fetchFamiliarSettings");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SocialPromotionTaskManager$fetchFamiliarSettings$1(null), 2, null);
    }

    public static void LIZIZ() {
        if (LIZIZ) {
            return;
        }
        ALog.i("PromotionTaskManager", "initPersistentConnection");
        if (!LJFF) {
            WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) LJI.getValue(), (WsDataReceiveListener) LJII.getValue());
            LJFF = true;
        }
        ActivityStack.addAppBackGroundListener(LJ);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            iAccountUserServiceUserService.addUserChangeListener(LIZLLL);
        }
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).registerInnerPushHandler(new SocialPromotionPushHandler());
        LIZJ(AFLambdaS407S0000000_48.get$arr$(148));
        Set set = (Set) LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(set, "<get-tasks>(...)");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC2254291D5c) it.next()).LIZ();
        }
        LIZIZ = true;
    }

    public static void LIZJ(Function1 function1) {
        Set set = (Set) LIZJ.getValue();
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (((InterfaceC2254291D5c) obj).isValid()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNull(next);
                function1.invoke(next);
            }
        }
    }

    public static void LIZLLL(C634002Sp c634002Sp) {
        List<C787020UnJ> listLIZ;
        ALog.i("PromotionTaskManager", "updateTasks");
        Set<InterfaceC2254291D5c> set = (Set) LIZJ.getValue();
        if (set != null) {
            for (InterfaceC2254291D5c interfaceC2254291D5c : set) {
                if (c634002Sp != null && (listLIZ = c634002Sp.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext() && !Intrinsics.areEqual(((C787020UnJ) it.next()).LIZ(), interfaceC2254291D5c.getType().getActivityType())) {
                    }
                }
                interfaceC2254291D5c.update();
            }
        }
    }
}
