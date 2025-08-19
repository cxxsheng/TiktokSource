package com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop;

import O.O;
import X.C01NA;
import X.C01NB;
import X.C1750190vXK;
import X.C1754270vdu;
import X.InterfaceC2247141Cqb;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.BizCellInfoApi;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S1020000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BizStickTopCommonAbility implements InterfaceC2247141Cqb {
    public static boolean a;
    public static volatile boolean b;
    public static volatile boolean c;
    public static final Lazy d;
    public static final boolean e;
    public static final ConcurrentHashMap<String, Integer> f;
    public static final ConcurrentHashMap<String, Long> g;
    public static final ConcurrentHashMap<String, Long> h;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null && PlatformAbility.LIZIZ.getAwemeMain().I0(fragmentActivity)) {
            LIZ(false);
        }
    }

    static {
        BizStickTopCommonAbility bizStickTopCommonAbility = new BizStickTopCommonAbility();
        boolean z = true;
        a = true;
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(272));
        if (!ImBizCellTopStatusMigrationExp.LIZ() && !IMCSBBoxExp.isEnable()) {
            z = false;
        }
        e = z;
        f = new ConcurrentHashMap<>();
        g = new ConcurrentHashMap<>();
        h = new ConcurrentHashMap<>();
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(bizStickTopCommonAbility);
        }
    }

    public static void LIZLLL(long j) {
        try {
            Long lValueOf = Long.valueOf(j);
            ConcurrentHashMap<String, Long> concurrentHashMap = g;
            concurrentHashMap.put("pigeon_csb", lValueOf);
            C1750190vXK.LIZ().setBizSessionDeleteStatus(concurrentHashMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.bizCell.stickTop.BizStickTopCommonAbility", "updateKevaDeleteSessionData", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SESSION_LIST, O.C("updateKevaDeleteSessionData error: ", th.getMessage()));
        }
    }

    public static void LIZ(boolean z) {
        if (!e && !IMCSBBoxExp.isEnable()) {
            return;
        }
        if (a) {
            a = false;
            IMKevaConfig.Companion.getClass();
            Map<String, Integer> bizSessionStickTopStatus = C1750190vXK.LIZ().getBizSessionStickTopStatus();
            if (bizSessionStickTopStatus != null && (!bizSessionStickTopStatus.isEmpty())) {
                f.putAll(bizSessionStickTopStatus);
            }
            Map<String, Long> bizSessionDeleteStatus = C1750190vXK.LIZ().getBizSessionDeleteStatus();
            if (bizSessionDeleteStatus != null && (!bizSessionDeleteStatus.isEmpty())) {
                g.putAll(bizSessionDeleteStatus);
            }
            Map<String, Long> bizSessionHideStatus = C1750190vXK.LIZ().getBizSessionHideStatus();
            if (bizSessionHideStatus != null && (!bizSessionHideStatus.isEmpty())) {
                h.putAll(bizSessionHideStatus);
            }
        } else if (z) {
            IMKevaConfig.Companion.getClass();
            if ((System.currentTimeMillis() - C1750190vXK.LIZ().getLastFetchBizSessionStateTs()) / 1000 < C1750190vXK.LIZ().getBizSessionStateInterval()) {
                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BizStickTopCommonAbility_fetchAllBizCellInfoStatus, freq limit, abort fetch", null);
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BizStickTopCommonAbility_fetchAllBizCellInfoStatus, start fetch", null);
        Object value = d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((BizCellInfoApi) value).getCellInfo(new C01NB(new C01NA(true, CollectionsKt__CollectionsKt.emptyList()))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(443), 55), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(444), 55));
    }

    public static void LJ(String cellBizTag, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(cellBizTag, "cellBizTag");
        try {
            ConcurrentHashMap<String, Integer> concurrentHashMap = f;
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            concurrentHashMap.put(cellBizTag, Integer.valueOf(i));
            C1750190vXK.LIZ().setBizSessionStickTopStatus(concurrentHashMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.bizCell.stickTop.BizStickTopCommonAbility", "updateKevaStickTopData", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SESSION_LIST, O.C("updateKevaStickTopData2 error: ", th.getMessage()));
        }
    }

    public static boolean LIZIZ(String cellTag, boolean z) {
        Intrinsics.checkNotNullParameter(cellTag, "cellTag");
        Integer num = f.get(cellTag);
        if (num != null) {
            if (num.intValue() == 1) {
                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BizStickTopCommonAbility_isTop, return true", MapsKt__MapsKt.mapOf(TuplesKt.to("cellTag", cellTag), TuplesKt.to("defaultValue", Boolean.valueOf(z))));
                return true;
            }
            if (num.intValue() != 2) {
                return z;
            }
            return false;
        }
        return z;
    }

    public static Observable LIZJ(String tag, boolean z, boolean z2) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object value = d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        BizCellInfoApi bizCellInfoApi = (BizCellInfoApi) value;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        if (z2) {
            str = "user";
        } else {
            str = "default";
        }
        Observable<BaseResponse> observableDoOnError = bizCellInfoApi.updateCellInfo(tag, i, str).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS1S1020000_12(tag, z, z2, 0), 55)).doOnError(new AConsumerS99S0100000_12((Function1) new ALambdaS1S1020000_12(tag, z, z2, 1), 55));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
