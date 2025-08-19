package com.ss.android.ugc.aweme.homepage.operation.data;

import X.C20282214Hp;
import X.C2208601BPj;
import X.C561480LtP;
import X.C561540LtV;
import X.C561600Ltb;
import X.C561610Ltc;
import X.InterfaceC561470LtO;
import X.InterfaceC561500LtR;
import X.InterfaceC807002yn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncSLO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes6.dex */
public final class HomeOperationDataManager {
    public static boolean LJII;
    public static final Lazy LJIILIIL;
    public static final HomeOperationDataManager LIZ = new HomeOperationDataManager();
    public static final HashMap<String, JsonObject> LIZIZ = new HashMap<>();
    public static final HashMap<String, JsonObject> LIZJ = new HashMap<>();
    public static final HashMap<String, InterfaceC807002yn> LIZLLL = new HashMap<>();
    public static final ConcurrentHashMap<String, ReentrantLock> LJ = new ConcurrentHashMap<>();
    public static final C561480LtP LJFF = new C561480LtP();
    public static final CopyOnWriteArrayList<InterfaceC561470LtO> LJI = new CopyOnWriteArrayList<>();
    public static final AtomicReference<OperationDataReqState> LJIIIIZZ = new AtomicReference<>(OperationDataReqState.NONE);
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(134));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(135));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(653));
    public static final CoroutineScope LJIIL = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataVerifyResult implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataVerifyResult[] $VALUES;
        public static final DataVerifyResult BUSINESS_VERIFY_ERROR;
        public static final DataVerifyResult CMD_VERSION_INVALID;
        public static final DataVerifyResult DATA_EMPTY;
        public static final DataVerifyResult DEVICE_CONFIG_LOST;
        public static final DataVerifyResult HASH_DUPLICATED;
        public static final DataVerifyResult HASH_EMPTY;
        public static final DataVerifyResult RESULT_EMPTY;
        public static final DataVerifyResult STATUS_CODE_ERROR;
        public static final DataVerifyResult SUCCESS;
        public static final DataVerifyResult USER_CONFIG_LOST;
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
            DataVerifyResult dataVerifyResult7 = new DataVerifyResult("CMD_VERSION_INVALID", 6, 6004, "cmd version invalid");
            CMD_VERSION_INVALID = dataVerifyResult7;
            DataVerifyResult dataVerifyResult8 = new DataVerifyResult("USER_CONFIG_LOST", 7, 6005, "user config lost");
            USER_CONFIG_LOST = dataVerifyResult8;
            DataVerifyResult dataVerifyResult9 = new DataVerifyResult("DEVICE_CONFIG_LOST", 8, 6006, "device config lost");
            DEVICE_CONFIG_LOST = dataVerifyResult9;
            DataVerifyResult dataVerifyResult10 = new DataVerifyResult("BUSINESS_VERIFY_ERROR", 9, 99001, "business verify error");
            BUSINESS_VERIFY_ERROR = dataVerifyResult10;
            DataVerifyResult[] dataVerifyResultArr = {dataVerifyResult, dataVerifyResult2, dataVerifyResult3, dataVerifyResult4, dataVerifyResult5, dataVerifyResult6, dataVerifyResult7, dataVerifyResult8, dataVerifyResult9, dataVerifyResult10};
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

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(136));
        LJIILIIL = lazy;
        AccountProxyService.get().addLoginOrLogoutListener((C561540LtV) lazy.getValue());
    }

    public static void LJ(String str) {
        C2208601BPj.LIZIZ.LIZLLL("HomeOperationDataManager", str);
    }

    public static void LIZJ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Class clsLIZIZ = C20282214Hp.LIZIZ("tab_config");
        if (clsLIZIZ == null) {
            callback.invoke(null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LJIIL, null, null, new HomeOperationDataManager$getConfigByNameAsync$1(clsLIZIZ, callback, "tab_config", null), 3, null);
        }
    }

    public static void LJI(OperationDataReqState operationDataReqState) {
        LJIIIIZZ.set(operationDataReqState);
        BuildersKt__Builders_commonKt.launch$default(LJIIL, null, null, new HomeOperationDataManager$setOperationReqState$1(operationDataReqState, null), 3, null);
    }

    public static JsonObject LJFF(String str) {
        Object objCreateFailure;
        try {
            LIZ.getClass();
            objCreateFailure = ((JsonParser) LJIIJ.getValue()).parse(str).getAsJsonObject();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.dat.hom2", "paasjobsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JsonObject) objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[Catch: all -> 0x012f, PHI: r2
      0x00de: PHI (r2v8 com.google.gson.JsonObject) = 
      (r2v4 com.google.gson.JsonObject)
      (r2v9 com.google.gson.JsonObject)
      (r2v9 com.google.gson.JsonObject)
      (r2v9 com.google.gson.JsonObject)
     binds: [B:42:0x00dc, B:36:0x00cf, B:38:0x00d5, B:40:0x00d9] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x012f, blocks: (B:18:0x0069, B:22:0x0075, B:24:0x0081, B:27:0x008e, B:29:0x0094, B:32:0x0099, B:34:0x00b6, B:37:0x00d1, B:39:0x00d7, B:43:0x00de, B:45:0x00eb, B:46:0x00f0), top: B:52:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb A[Catch: all -> 0x012f, PHI: r2
      0x00eb: PHI (r2v7 com.google.gson.JsonObject) = (r2v4 com.google.gson.JsonObject), (r2v8 com.google.gson.JsonObject) binds: [B:42:0x00dc, B:44:0x00e9] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x012f, blocks: (B:18:0x0069, B:22:0x0075, B:24:0x0081, B:27:0x008e, B:29:0x0094, B:32:0x0099, B:34:0x00b6, B:37:0x00d1, B:39:0x00d7, B:43:0x00de, B:45:0x00eb, B:46:0x00f0), top: B:52:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC807002yn LIZLLL(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZLLL(java.lang.String):X.02yn");
    }

    public static Object LIZIZ(JsonObject jsonObject, Class cls) {
        Object objCreateFailure;
        try {
            LIZ.getClass();
            objCreateFailure = ((Gson) LJIIJJI.getValue()).fromJson((JsonElement) jsonObject, (Class<Object>) cls);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.dat.hom2", "fjsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    public static JsonObject LIZ(String str, List list, JsonObject jsonObject) {
        JsonObject jsonObjectDeepCopy;
        JsonObject asJsonObject = null;
        try {
            JsonObject jsonObject2 = new JsonObject();
            if (jsonObject == null) {
                jsonObjectDeepCopy = null;
            } else {
                jsonObjectDeepCopy = jsonObject.deepCopy();
            }
            jsonObject2.add(str, jsonObjectDeepCopy);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Intrinsics.areEqual(((C561610Ltc) obj).LIZIZ(), str)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C561610Ltc c561610Ltc = (C561610Ltc) it.next();
                    C561600Ltb.LIZ(c561610Ltc.LIZ(), jsonObject2, c561610Ltc.LIZJ());
                }
            }
            JsonElement jsonElement = jsonObject2.get(str);
            if (jsonElement == null) {
                return null;
            }
            asJsonObject = jsonElement.getAsJsonObject();
            return asJsonObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ope3.dat.hom2", "app1msgtcon", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HomeOperationSyncSLO.LJI(HomeOperationSyncSLO.LJ, HomeOperationSyncSLO.Error.MERGE_ERROR, String.valueOf(thM1869exceptionOrNullimpl.getMessage()));
            }
            if (jsonObject != null) {
                return jsonObject.deepCopy();
            }
            return asJsonObject;
        }
    }
}
