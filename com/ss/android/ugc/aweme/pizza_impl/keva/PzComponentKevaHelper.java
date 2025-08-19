package com.ss.android.ugc.aweme.pizza_impl.keva;

import O.O;
import X.C1790060wZd;
import X.C1790570waS;
import X.C403001aj;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class PzComponentKevaHelper {
    public static final PzComponentKevaHelper LIZ = new PzComponentKevaHelper();
    public static final AtomicInteger LIZIZ = new AtomicInteger();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(193));

    public static boolean LIZIZ() {
        return PzKevaManager.LIZ().getBoolean("has_component_table_migrated_to_keva_new", false);
    }

    public static void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PzComponentKevaHelper$migrateComponentInfoToKeva$1(null), 2, null);
    }

    public static void LIZLLL(C1790060wZd info) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            C403001aj.LIZJ(info.LIZ(), info.LIZIZ(), info.LJ(), GsonUtil.getGson().toJson(info));
            C1790570waS c1790570waS = C1790570waS.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateComponentInfo success, component info: ");
            sb.append(info);
            c1790570waS.LIZJ("Local", StringBuilderCache.release(sb));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.kev.PzComponentKevaHelper", "updateComponentInfo$pizza_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1790570waS c1790570waS2 = C1790570waS.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateComponentInfo error, ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            c1790570waS2.LIZIZ("Local", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
        }
    }

    public static List LIZ(String componentId, String domain, boolean z) {
        String curSecUserId;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (!z) {
            curSecUserId = null;
        } else {
            try {
                curSecUserId = AccountProxyService.userService().getCurSecUserId();
                if (TextUtils.isEmpty(curSecUserId)) {
                    curSecUserId = "0";
                }
                Intrinsics.checkNotNull(curSecUserId);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.kev.PzComponentKevaHelper", "getComponentInfoList$pizza_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1790570waS.LIZ.LIZIZ("Local", O.C("getComponentInfoList error, ", thM1869exceptionOrNullimpl.getMessage()), thM1869exceptionOrNullimpl);
                }
                return null;
            }
        }
        List listLIZ = C403001aj.LIZ(componentId, domain, curSecUserId);
        if (listLIZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add((C1790060wZd) GsonUtil.getGson().fromJson((String) it.next(), C1790060wZd.class));
        }
        return arrayList;
    }
}
