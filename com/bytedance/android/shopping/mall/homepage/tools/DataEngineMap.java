package com.bytedance.android.shopping.mall.homepage.tools;

import X.C0NF3;
import X.C0NF5;
import X.C582620MmP;
import X.InterfaceC618500O7p;
import Y.ACallableS401S0100000_14;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DataEngineMap {
    public static final DataEngineMap LIZ = new DataEngineMap();
    public static final Map<String, DataEngineWrapper> LIZIZ = new LinkedHashMap();
    public static String LIZJ;

    public static final class UserChangeListener implements InterfaceC618500O7p {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(331));

        @Override // X.InterfaceC618500O7p
        public final void onLogout() {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "UserChangeListener#onLogout()");
            LIZLLL();
        }

        public final void LIZLLL() {
            try {
                if (!((Boolean) this.LIZ.getValue()).booleanValue()) {
                    return;
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "UserStateChanged, release all data engines");
                Iterator it = ((LinkedHashMap) DataEngineMap.LIZIZ).values().iterator();
                while (it.hasNext()) {
                    ECHybridDataEngine eCHybridDataEngine = ((DataEngineWrapper) it.next()).LIZ;
                    if (eCHybridDataEngine != null) {
                        eCHybridDataEngine.LJIIZILJ(true);
                    }
                }
                ((LinkedHashMap) DataEngineMap.LIZIZ).clear();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.dat50", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // X.InterfaceC618500O7p
        public final void LIZJ(String str) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NF5.LIZIZ, "UserChangeListener#onSwitch()");
            LIZLLL();
            DataEngineMap.LIZJ = str;
        }

        @Override // X.InterfaceC618500O7p
        public final void LIZ(String str) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NF5 c0nf5 = C0NF5.LIZIZ;
            ECMallLogUtil.LIZLLL(c0nf5, "UserChangeListener#onInfoUpdate()");
            String str2 = DataEngineMap.LIZJ;
            if (str2 != null && str2.length() != 0 && str != null && str.length() != 0 && !Intrinsics.areEqual(DataEngineMap.LIZJ, str)) {
                ECMallLogUtil.LIZLLL(c0nf5, "UserChangeListener#onInfoUpdate() start relase");
                LIZLLL();
            }
            DataEngineMap.LIZJ = str;
        }

        @Override // X.InterfaceC618500O7p
        public final void LIZIZ(String str) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NF5 c0nf5 = C0NF5.LIZIZ;
            ECMallLogUtil.LIZLLL(c0nf5, "UserChangeListener#onLogin()");
            if (str != null && str.length() != 0 && !Intrinsics.areEqual(DataEngineMap.LIZJ, str)) {
                ECMallLogUtil.LIZLLL(c0nf5, "UserChangeListener#onLogin() start relase");
                LIZLLL();
            }
            DataEngineMap.LIZJ = str;
        }
    }

    static {
        IHybridHostService iHybridHostServiceObtainECHostService;
        IHybridHostUserService iHybridHostUserService;
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI() && (iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null && (iHybridHostUserService = iHybridHostServiceObtainECHostService.getIHybridHostUserService()) != null) {
            iHybridHostUserService.LIZLLL(new UserChangeListener());
        }
        Set<String> set = C582620MmP.LIZ;
        AFLambdaS311S0000000_14 action = AFLambdaS311S0000000_14.get$arr$(329);
        Intrinsics.checkNotNullParameter(action, "action");
        Set<String> set2 = C582620MmP.LIZ;
        if (!set2.contains("DataEngineMap#registerGeckoChangedListener")) {
            set2.add("DataEngineMap#registerGeckoChangedListener");
            Single.fromCallable(new ACallableS401S0100000_14((Function0) action, 15)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
        }
    }

    public static void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineMap#releaseDataEngine(), key = ");
        sb.append(key);
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        Map<String, DataEngineWrapper> map = LIZIZ;
        DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) ((LinkedHashMap) map).get(key);
        if (dataEngineWrapper != null) {
            ECHybridDataEngine eCHybridDataEngine = dataEngineWrapper.LIZ;
            if (eCHybridDataEngine != null) {
                Lazy<Boolean> lazy2 = ECHybridDataEngine.LJIJ;
                if (!eCHybridDataEngine.LJIIZILJ(false)) {
                    return;
                }
            }
            map.remove(key);
        }
    }

    public static DataEngineWrapper LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineMap#getDataEngineWrapper(), key = ");
        sb.append(key);
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        Map<String, DataEngineWrapper> map = LIZIZ;
        if (map.containsKey(key)) {
            Object obj = ((LinkedHashMap) map).get(key);
            Intrinsics.checkNotNull(obj);
            return (DataEngineWrapper) obj;
        }
        DataEngineWrapper dataEngineWrapper = new DataEngineWrapper();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineMap#getDataEngineWrapper(), generate new instance, key = ");
        sb2.append(key);
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb2));
        map.put(key, dataEngineWrapper);
        return dataEngineWrapper;
    }
}
