package com.ss.android.ugc.aweme.homepage.combine.data;

import X.C0AAJ;
import X.C459680Htb;
import X.C548960LYd;
import X.C790860UtV;
import X.InterfaceC548950LYc;
import X.InterfaceC561500LtR;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataStorage;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class HomeCombineDataManager implements InterfaceC548950LYc {
    public static final HomeCombineDataManager LIZ;
    public static final CoroutineScope LIZIZ;
    public static final ConcurrentHashMap<String, InterfaceC548950LYc> LIZJ;
    public static final ConcurrentHashMap<String, Long> LIZLLL;
    public static final Lazy LJ;
    public static final AtomicInteger LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static Job LJIIIZ;
    public static final int LJIIJ;
    public static volatile C548960LYd LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final String LJIILJJIL;

    @Override // X.InterfaceC548950LYc
    public final void LIZIZ(CombineRequestScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataVerifyResult implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataVerifyResult[] $VALUES;
        public static final DataVerifyResult DATA_EMPTY;
        public static final DataVerifyResult FETCH_INTERVAL_INVALID;
        public static final DataVerifyResult HASH_DUPLICATED;
        public static final DataVerifyResult HASH_EMPTY;
        public static final DataVerifyResult RESULT_EMPTY;
        public static final DataVerifyResult STATUS_CODE_ERROR;
        public static final DataVerifyResult SUCCESS;
        public static final DataVerifyResult TIME_LIMIT_INVALID;
        public final int errorCode;
        public final String errorDesc;

        public static EnumEntries<DataVerifyResult> getEntries() {
            return $ENTRIES;
        }

        @Override // X.InterfaceC561500LtR
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // X.InterfaceC561500LtR
        public String getErrorDesc() {
            return this.errorDesc;
        }

        @Override // X.InterfaceC561500LtR
        public int getStatusCode() {
            return getErrorCode() / 1000;
        }

        public static DataVerifyResult[] values() {
            return (DataVerifyResult[]) $VALUES.clone();
        }

        static {
            DataVerifyResult dataVerifyResult = new DataVerifyResult("SUCCESS", 0, 0, "success");
            SUCCESS = dataVerifyResult;
            DataVerifyResult dataVerifyResult2 = new DataVerifyResult("HASH_DUPLICATED", 1, 1, "hash duplicated");
            HASH_DUPLICATED = dataVerifyResult2;
            DataVerifyResult dataVerifyResult3 = new DataVerifyResult("STATUS_CODE_ERROR", 2, 5001, "status code error");
            STATUS_CODE_ERROR = dataVerifyResult3;
            DataVerifyResult dataVerifyResult4 = new DataVerifyResult("DATA_EMPTY", 3, 6001, "data empty");
            DATA_EMPTY = dataVerifyResult4;
            DataVerifyResult dataVerifyResult5 = new DataVerifyResult("RESULT_EMPTY", 4, 6002, "result empty");
            RESULT_EMPTY = dataVerifyResult5;
            DataVerifyResult dataVerifyResult6 = new DataVerifyResult("HASH_EMPTY", 5, 6003, "hash empty");
            HASH_EMPTY = dataVerifyResult6;
            DataVerifyResult dataVerifyResult7 = new DataVerifyResult("TIME_LIMIT_INVALID", 6, 6004, "time limit invalid");
            TIME_LIMIT_INVALID = dataVerifyResult7;
            DataVerifyResult dataVerifyResult8 = new DataVerifyResult("FETCH_INTERVAL_INVALID", 7, 6005, "fetch interval invalid");
            FETCH_INTERVAL_INVALID = dataVerifyResult8;
            DataVerifyResult[] dataVerifyResultArr = {dataVerifyResult, dataVerifyResult2, dataVerifyResult3, dataVerifyResult4, dataVerifyResult5, dataVerifyResult6, dataVerifyResult7, dataVerifyResult8};
            $VALUES = dataVerifyResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dataVerifyResultArr);
        }

        public static DataVerifyResult valueOf(String str) {
            return (DataVerifyResult) Enum.valueOf(DataVerifyResult.class, str);
        }

        public DataVerifyResult(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    @Override // X.InterfaceC548950LYc
    public final String getBusinessId() {
        return LJIILJJIL;
    }

    static {
        HomeCombineDataManager homeCombineDataManager = new HomeCombineDataManager();
        LIZ = homeCombineDataManager;
        LIZIZ = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        ConcurrentHashMap<String, InterfaceC548950LYc> concurrentHashMap = new ConcurrentHashMap<>();
        LIZJ = concurrentHashMap;
        LIZLLL = new ConcurrentHashMap<>();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(650));
        LJFF = new AtomicInteger();
        LJII = true;
        LJIIIIZZ = true;
        LJIIJ = 600;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS310S0000000_13.get$arr$(133));
        LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS310S0000000_13.get$arr$(132));
        concurrentHashMap.put("combine_config", homeCombineDataManager);
        concurrentHashMap.put("hp_config", new InterfaceC548950LYc() { // from class: X.0LtJ
            @Override // X.InterfaceC548950LYc
            public final void LIZIZ(CombineRequestScene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.InterfaceC548950LYc
            public final String getBusinessId() {
                return "hp_config";
            }

            @Override // X.InterfaceC548950LYc
            public final C0AAJ LIZJ(CombineRequestScene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                String string = "";
                if (scene == CombineRequestScene.ACCOUNT_CHANGE) {
                    Keva keva = HomeOperationDataStorage.LIZ;
                    HomeOperationDataStorage.LIZ.storeString("remote_data_hash", "");
                } else {
                    string = HomeOperationDataStorage.LIZ.getString("remote_data_hash", "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                return new C0AAJ(string, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:5:0x0039  */
            @Override // X.InterfaceC548950LYc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.google.gson.JsonObject r23, com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene r24) {
                /*
                    Method dump skipped, instructions count: 832
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C561420LtJ.LIZ(com.google.gson.JsonObject, com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene):void");
            }
        });
        LJIILJJIL = "combine_config";
    }

    public static void LJFF(String str) {
        C790860UtV.LIZIZ.LIZLLL("HomeCombineDataManager", str);
    }

    @Override // X.InterfaceC548950LYc
    public final C0AAJ LIZJ(CombineRequestScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String string = HomeCombineDataStorage.LIZ.getString("combine_hash", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C0AAJ(string, null);
    }

    @Subscribe
    public final void onNetworkChanged(C459680Htb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zLIZ = NetworkStateManager.getInstance().LIZ();
        if (!LJII && zLIZ && !LJIIIIZZ) {
            LIZLLL(CombineRequestScene.NET_CHANGE);
        }
        LJII = zLIZ;
    }

    public static void LJI(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start timing task, interval: ");
        sb.append(j);
        LJFF(StringBuilderCache.release(sb));
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j, LJIIJ * 1000);
        Job job = LJIIIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LJIIIZ = BuildersKt__Builders_commonKt.launch$default(LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HomeCombineDataManager$startTimingTask$1(jCoerceAtLeast, null), 2, null);
    }

    public static void LIZLLL(CombineRequestScene scene) {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare to fetch data auto: ");
        sb.append(scene);
        LJFF(StringBuilderCache.release(sb));
        C548960LYd c548960LYd = LJIIJJI;
        if (c548960LYd == null || (listEmptyList = c548960LYd.LIZLLL()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (scene.needFrequencyControl() && !listEmptyList.contains(scene.getValue())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no trigger fetch data: ");
            sb2.append(scene);
            LJFF(StringBuilderCache.release(sb2));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HomeCombineDataManager$fetchData$1(scene, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0028  */
    @Override // X.InterfaceC548950LYc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.google.gson.JsonObject r20, com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene r21) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager.LIZ(com.google.gson.JsonObject, com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0485 A[Catch: all -> 0x04d7, TryCatch #2 {all -> 0x04d7, blocks: (B:86:0x03ae, B:88:0x03c1, B:109:0x0416, B:112:0x041d, B:115:0x0423, B:116:0x047f, B:118:0x0485, B:127:0x04b0, B:130:0x04b7, B:132:0x04c0, B:126:0x04a6, B:133:0x04ce, B:108:0x040c, B:120:0x0495, B:122:0x049b, B:123:0x049f), top: B:145:0x03ae, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x035c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.util.Map<java.lang.String, X.C0AAJ> r33, com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene r34, int r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager.LJ(java.util.Map, com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
