package com.ss.android.ugc.aweme.social.utils;

import X.C10M6;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabRefreshFixSettings;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes33.dex */
public final class PrivateTabManager {
    public static C10M6 LIZIZ;
    public static final ConcurrentHashMap<String, C10M6> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, List<UrlModel>> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, CombineMixListResponse> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashSet<String> LJ = new ConcurrentHashSet<>();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(697));

    public static boolean LIZJ() {
        C10M6 c10m6LIZ = LIZ(AccountProxyService.userService().getCurUserId());
        if (c10m6LIZ == null || c10m6LIZ.LIZ <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL() {
        /*
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            r4 = 1
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r0.getProfileTabInfoStruct()
            if (r0 == 0) goto L4f
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L4f
            java.util.Iterator r3 = r0.iterator()
        L1b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r1 = r0.getId()
            r0 = 10
            if (r1 != r0) goto L1b
        L30:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r2 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r2
            if (r2 == 0) goto L4f
            com.ss.android.ugc.aweme.profile.model.TabMergedGuidance r0 = r2.getTabMergedGuidance()
            if (r0 == 0) goto L4f
            java.lang.Boolean r1 = r0.getBubbleGuidance()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L44:
            boolean r0 = LIZJ()
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
            return r4
        L4d:
            r2 = 0
            goto L30
        L4f:
            r1 = 0
            goto L44
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.utils.PrivateTabManager.LIZLLL():boolean");
    }

    public static C10M6 LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C10M6 c10m6 = null;
        if (z) {
            return null;
        }
        if (LIZIZ == null) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                c10m6 = new C10M6(curUser.privateCombine, curUser.publishTipsMoveUp, curUser.needPrivateAwemeCount);
            }
            LIZIZ = c10m6;
        }
        C10M6 c10m62 = LIZIZ;
        ConcurrentHashMap<String, C10M6> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(str) == null && c10m62 != null) {
            concurrentHashMap.put(str, c10m62);
        }
        return concurrentHashMap.get(str);
    }

    public static void LIZIZ(Function0 function0) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return;
        }
        ConcurrentHashSet<String> concurrentHashSet = LJ;
        if (concurrentHashSet.contains(curUserId)) {
            if (((Boolean) PrivateTabRefreshFixSettings.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                function0.invoke();
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PrivateTabManager$initCombineMixListRespCacheForFirstTime$1(function0, null), 3, null);
                return;
            }
        }
        concurrentHashSet.add(curUserId);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PrivateTabManager$initCombineMixListRespCacheForFirstTime$2(curUserId, function0, null), 3, null);
    }
}
