package com.bytedance.ruler.strategy.store;

import X.C0HJB;
import X.C721202kx;
import X.C722202l7;
import X.C722602lB;
import X.C723202lH;
import X.C723302lI;
import X.C723602lL;
import X.C724202lR;
import X.InterfaceC724702lW;
import android.os.Parcel;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.parcel.JsonByteArray;
import com.bytedance.ruler.strategy.utils.RuleParseUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrategyStore {
    public static List<RuleModel> LIZ;
    public static final Lock LJ;
    public static final Lock LJFF;
    public static final Gson LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static final StrategyStore LJIIIZ = new StrategyStore();
    public static final Map<String, C723302lI> LIZIZ = new LinkedHashMap();
    public static final StrategyParseModel LIZJ = StrategyParseModel.PARSE_AT_STORE;
    public static String LIZLLL = "";

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        Lock lock = reentrantReadWriteLock.readLock();
        Intrinsics.checkExpressionValueIsNotNull(lock, "rwLock.readLock()");
        LJ = lock;
        Lock lockWriteLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkExpressionValueIsNotNull(lockWriteLock, "rwLock.writeLock()");
        LJFF = lockWriteLock;
        LJI = new Gson();
    }

    public final String toString() {
        JsonObject jsonObject;
        try {
            jsonObject = new JsonObject();
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setPrettyPrinting();
            Gson gsonCreate = gsonBuilder.create();
            jsonObject.add("strategy_set_map", gsonCreate.toJsonTree(LIZ));
            JsonObject jsonObject2 = new JsonObject();
            for (Map.Entry entry : ((LinkedHashMap) LIZIZ).entrySet()) {
                jsonObject2.add((String) entry.getKey(), (JsonElement) gsonCreate.fromJson(((C723302lI) entry.getValue()).toString(), JsonObject.class));
            }
            jsonObject.add("strategy_set", jsonObject2);
            jsonObject.add("signature", new JsonPrimitive(LIZLLL));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.StrategyStore", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
            jsonObject = new JsonObject();
        }
        String string = jsonObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "toJsonObject().toString()");
        return string;
    }

    public static List LIZJ(final String str) {
        return (List) LJ(new Function0<List<? extends RuleModel>>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$getStrategyMapRules$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends RuleModel> invoke() {
                List<RuleModel> list = StrategyStore.LIZ;
                C723302lI c723302lI = (C723302lI) ((LinkedHashMap) StrategyStore.LIZIZ).get(str);
                if (c723302lI != null) {
                    return c723302lI.LIZ;
                }
                return null;
            }
        });
    }

    public static C723302lI LIZLLL(final String str) {
        return (C723302lI) LJ(new Function0<C723302lI>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$getStrategyScene$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C723302lI invoke() {
                List<RuleModel> list = StrategyStore.LIZ;
                return (C723302lI) ((LinkedHashMap) StrategyStore.LIZIZ).get(str);
            }
        });
    }

    public static Object LJ(Function0 function0) {
        try {
            Lock lock = LJ;
            if (lock.tryLock()) {
                try {
                    Object objInvoke = function0.invoke();
                    lock.unlock();
                    return objInvoke;
                } catch (Throwable th) {
                    LJ.unlock();
                    throw th;
                }
            }
            return null;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.rul3.str.sto.StrategyStore", "rea", "java/lang/InterruptedException", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final String LJI(JsonElement jsonElement) {
        String string = null;
        if (jsonElement instanceof JsonByteArray) {
            byte[] bArr = ((JsonByteArray) jsonElement).a;
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                if (parcelObtain.readInt() != 0) {
                    string = parcelObtain.readString();
                }
                return string;
            } finally {
                parcelObtain.recycle();
            }
        }
        JsonElement jsonElement2 = ((JsonObject) jsonElement).get("sub_signature");
        if (jsonElement2 == null) {
            return null;
        }
        return jsonElement2.getAsString();
    }

    public static void LJII(final List list) {
        long jLongValue;
        Long l;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategies$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0077 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x006b A[SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 429
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategies$1.invoke():java.lang.Object");
            }
        };
        try {
            Lock lock = LJFF;
            lock.lock();
            function0.invoke();
            lock.unlock();
            LJII = true;
            C722602lB c722602lB = C721202kx.LIZIZ;
            if (c722602lB != null && (l = c722602lB.LIZ) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            TransmitHandler transmitHandler = C0HJB.LIZ;
            C0HJB.LIZ(jLongValue, new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategies$$inlined$runInBackground$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    List<RuleModel> list2 = StrategyStore.LIZ;
                    StrategyStore.LJ((StrategyStore$updateStrategies$2$1) new Function0<Result<? extends Unit>>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategies$2$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function0
                        public final Result<? extends Unit> invoke() {
                            Result<? extends Unit> result;
                            String string;
                            boolean z;
                            String strRelease;
                            try {
                                for (Map.Entry entry : ((LinkedHashMap) StrategyStore.LIZIZ).entrySet()) {
                                    if (!StrategyStore.LJIIIIZZ || C721202kx.LIZLLL((String) entry.getKey()).LIZIZ) {
                                        JsonObject jsonObject = ((C723302lI) entry.getValue()).LJII;
                                        if (jsonObject != null) {
                                            string = jsonObject.toString();
                                        } else {
                                            string = null;
                                        }
                                        if (string != null && string.length() != 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (!z) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(StrategyStore.LJI.toJson(((C723302lI) entry.getValue()).LIZ));
                                            sb.append(((C723302lI) entry.getValue()).LJI);
                                            sb.append(((C723302lI) entry.getValue()).LJII);
                                            strRelease = StringBuilderCache.release(sb);
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(StrategyStore.LJI.toJson(((C723302lI) entry.getValue()).LIZ));
                                            sb2.append(((C723302lI) entry.getValue()).LJI);
                                            strRelease = StringBuilderCache.release(sb2);
                                        }
                                        HashMap<String, C724202lR> map = C722202l7.LIZ;
                                        C722202l7.LIZIZ((String) entry.getKey(), strRelease);
                                    }
                                }
                                Unit unit = Unit.INSTANCE;
                                Result.m1866constructorimpl(unit);
                                result = unit;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.StrategyStore$updateStrategies$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                result = objCreateFailure;
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(result);
                            if (thM1869exceptionOrNullimpl != null) {
                                C723202lH.LIZ(StrategyStore.LJIIIZ, thM1869exceptionOrNullimpl, 313, thM1869exceptionOrNullimpl.getLocalizedMessage());
                            }
                            return result;
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        } catch (Throwable th) {
            LJFF.unlock();
            throw th;
        }
    }

    public static void LJIIIIZZ(final Set set) {
        long jLongValue;
        Long l;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategiesV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[Catch: all -> 0x0102, TryCatch #0 {all -> 0x0102, blocks: (B:30:0x0073, B:32:0x0079, B:34:0x0081, B:35:0x0085, B:37:0x0094, B:39:0x009a, B:41:0x00a0, B:42:0x00a4, B:44:0x00aa, B:46:0x00cb, B:48:0x00d1, B:50:0x00e2, B:51:0x00ec, B:56:0x00fc, B:57:0x00fe), top: B:74:0x0073 }] */
            /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0069 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:85:0x005b A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x0115 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:94:0x0017 A[SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 332
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategiesV2$1.invoke():java.lang.Object");
            }
        };
        try {
            Lock lock = LJFF;
            lock.lock();
            function0.invoke();
            lock.unlock();
            LJII = true;
            C722602lB c722602lB = C721202kx.LIZIZ;
            if (c722602lB != null && (l = c722602lB.LIZ) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            TransmitHandler transmitHandler = C0HJB.LIZ;
            C0HJB.LIZ(jLongValue, new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategiesV2$$inlined$runInBackground$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    List<RuleModel> list = StrategyStore.LIZ;
                    StrategyStore.LJ((StrategyStore$updateStrategiesV2$2$1) new Function0<Result<? extends Unit>>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$updateStrategiesV2$2$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function0
                        public final Result<? extends Unit> invoke() {
                            Result<? extends Unit> result;
                            String string;
                            boolean z;
                            String strRelease;
                            try {
                                for (Map.Entry entry : ((LinkedHashMap) StrategyStore.LIZIZ).entrySet()) {
                                    if (!StrategyStore.LJIIIIZZ || C721202kx.LIZLLL((String) entry.getKey()).LIZIZ) {
                                        JsonObject jsonObject = ((C723302lI) entry.getValue()).LJII;
                                        if (jsonObject != null) {
                                            string = jsonObject.toString();
                                        } else {
                                            string = null;
                                        }
                                        if (string != null && string.length() != 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (!z) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(StrategyStore.LJI.toJson(((C723302lI) entry.getValue()).LIZ));
                                            sb.append(((C723302lI) entry.getValue()).LJI);
                                            sb.append(((C723302lI) entry.getValue()).LJII);
                                            strRelease = StringBuilderCache.release(sb);
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(StrategyStore.LJI.toJson(((C723302lI) entry.getValue()).LIZ));
                                            sb2.append(((C723302lI) entry.getValue()).LJI);
                                            strRelease = StringBuilderCache.release(sb2);
                                        }
                                        HashMap<String, C724202lR> map = C722202l7.LIZ;
                                        C722202l7.LIZIZ((String) entry.getKey(), strRelease);
                                    }
                                }
                                Unit unit = Unit.INSTANCE;
                                Result.m1866constructorimpl(unit);
                                result = unit;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.rul3.str.sto.StrategyStore$updateStrategiesV2$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                result = objCreateFailure;
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(result);
                            if (thM1869exceptionOrNullimpl != null) {
                                C723202lH.LIZ(StrategyStore.LJIIIZ, thM1869exceptionOrNullimpl, 313, thM1869exceptionOrNullimpl.getLocalizedMessage());
                            }
                            return result;
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        } catch (Throwable th) {
            LJFF.unlock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final JsonObject LIZ(JsonObject jsonObject) {
        String asString;
        int size;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        JsonElement jsonElement;
        JsonElement jsonElement2 = jsonObject.get("signature");
        List listLIZJ = null;
        if (jsonElement2 != null) {
            asString = jsonElement2.getAsString();
        } else {
            asString = null;
        }
        if (TextUtils.isEmpty(asString)) {
            return null;
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject("strategy_set_map");
        if (asJsonObject != null && (jsonElement = asJsonObject.get("rules")) != null) {
            listLIZJ = RuleParseUtil.LIZJ(jsonElement);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonObject asJsonObject2 = jsonObject.getAsJsonObject("strategy_set");
        if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                C723302lI c723302lI = new C723302lI((String) key);
                Object key2 = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key2, "entry.key");
                Object value = entry.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                JsonObject asJsonObject3 = ((JsonElement) value).getAsJsonObject();
                Intrinsics.checkExpressionValueIsNotNull(asJsonObject3, "entry.value.asJsonObject");
                c723302lI.LIZLLL((String) key2, asJsonObject3, LIZJ);
                Object key3 = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key3, "entry.key");
                linkedHashMap.put(key3, c723302lI);
            }
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("signature", asString);
        StrategyStore$getParcelContent$2$1 strategyStore$getParcelContent$2$1 = (StrategyStore$getParcelContent$2$1) new Function2<Parcel, RuleModel, Unit>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$getParcelContent$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Parcel parcel, RuleModel ruleModel) {
                ruleModel.writeToParcel(parcel, 0);
                return Unit.INSTANCE;
            }
        };
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
        if (listLIZJ == null) {
            size = 0;
        } else {
            try {
                size = listLIZJ.size();
            } finally {
            }
        }
        parcelObtain.writeInt(size);
        if (size > 0) {
            if (listLIZJ == null) {
                Intrinsics.throwNpe();
            }
            Iterator it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                strategyStore$getParcelContent$2$1.invoke(parcelObtain, it2.next());
            }
        }
        byte[] bArrMarshall = parcelObtain.marshall();
        Intrinsics.checkExpressionValueIsNotNull(bArrMarshall, "parcel.marshall()");
        parcelObtain.recycle();
        jsonObject2.add("rules", new JsonByteArray(bArrMarshall));
        StrategyStore$getParcelContent$2$2 strategyStore$getParcelContent$2$2 = (StrategyStore$getParcelContent$2$2) new Function2<Parcel, Map.Entry<? extends String, ? extends C723302lI>, Unit>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$getParcelContent$2$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Parcel parcel, Map.Entry<? extends String, ? extends C723302lI> entry2) {
                Parcel parcel2 = parcel;
                Map.Entry<? extends String, ? extends C723302lI> entry3 = entry2;
                parcel2.writeString(entry3.getKey());
                Parcel parcelObtain2 = Parcel.obtain();
                Intrinsics.checkExpressionValueIsNotNull(parcelObtain2, "Parcel.obtain()");
                try {
                    entry3.getValue().LJ(parcelObtain2);
                    byte[] bArrMarshall2 = parcelObtain2.marshall();
                    parcel2.writeInt(bArrMarshall2.length);
                    parcel2.writeByteArray(bArrMarshall2);
                    parcelObtain2.recycle();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    throw th;
                }
            }
        };
        parcelObtain = Parcel.obtain();
        Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
        try {
            int size2 = linkedHashMap.size();
            parcelObtain.writeInt(size2);
            if (size2 > 0) {
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    strategyStore$getParcelContent$2$2.invoke(parcelObtain, (Map.Entry) it3.next());
                }
            }
            byte[] bArrMarshall2 = parcelObtain.marshall();
            Intrinsics.checkExpressionValueIsNotNull(bArrMarshall2, "parcel.marshall()");
            parcelObtain.recycle();
            jsonObject2.add("strategy_set", new JsonByteArray(bArrMarshall2));
            return jsonObject2;
        } finally {
        }
    }

    public static C723602lL LIZIZ(final String str, final String str2) {
        return (C723602lL) LJ(new Function0<C723602lL>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$getRulesWithGroupName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C723602lL invoke() {
                List<RuleModel> list = StrategyStore.LIZ;
                C723302lI c723302lI = (C723302lI) ((LinkedHashMap) StrategyStore.LIZIZ).get(str);
                if (c723302lI == null) {
                    return null;
                }
                String str3 = str2;
                InterfaceC724702lW interfaceC724702lW = c723302lI.LJIIIIZZ;
                if (interfaceC724702lW == null) {
                    return null;
                }
                return interfaceC724702lW.LIZ(str3);
            }
        });
    }

    @JvmStatic
    public static final List LJFF(JsonObject jsonObject, boolean z) {
        JsonElement jsonElement;
        ArrayList arrayList = null;
        if (z) {
            if (!jsonObject.has("rules")) {
                return null;
            }
            JsonElement jsonElement2 = jsonObject.get("rules");
            if (jsonElement2 != null) {
                byte[] bArr = ((JsonByteArray) jsonElement2).a;
                StrategyStore$rules$1 strategyStore$rules$1 = (StrategyStore$rules$1) new Function1<Parcel, RuleModel>() { // from class: com.bytedance.ruler.strategy.store.StrategyStore$rules$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ RuleModel invoke(Parcel parcel) {
                        return RuleModel.CREATOR.createFromParcel(parcel);
                    }
                };
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
                try {
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    int i = parcelObtain.readInt();
                    if (i != 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < i; i2++) {
                            arrayList.add(strategyStore$rules$1.invoke(parcelObtain));
                        }
                    }
                    return arrayList;
                } finally {
                    parcelObtain.recycle();
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.JsonByteArray");
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject("strategy_set_map");
        if (asJsonObject == null || (jsonElement = asJsonObject.get("rules")) == null) {
            return null;
        }
        return RuleParseUtil.LIZJ(jsonElement);
    }

    @JvmStatic
    public static final C723302lI LJIIIZ(JsonElement jsonElement, String str, boolean z) {
        if (z) {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
            try {
                if (jsonElement != null) {
                    byte[] bArr = ((JsonByteArray) jsonElement).a;
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    C723302lI c723302lI = new C723302lI(str);
                    c723302lI.LIZJ(str, parcelObtain, LIZJ);
                    return c723302lI;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.JsonByteArray");
            } finally {
                parcelObtain.recycle();
            }
        }
        C723302lI c723302lI2 = new C723302lI(str);
        if (jsonElement != null) {
            c723302lI2.LIZLLL(str, (JsonObject) jsonElement, LIZJ);
            return c723302lI2;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
    }
}
