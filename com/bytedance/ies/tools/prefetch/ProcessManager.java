package com.bytedance.ies.tools.prefetch;

import O.O;
import X.AbstractC619202Mx;
import X.C02N0;
import X.C02N1;
import X.C02N2;
import X.C02N3;
import X.C02N7;
import X.C02N8;
import X.C02N9;
import X.C02NA;
import X.C617602Mh;
import X.C619102Mw;
import X.C619302My;
import X.C619402Mz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.ILocalStorage;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.ProcessManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ProcessManager implements C02N9 {
    public final C02N7<String, PrefetchProcess> LIZ;
    public final LinkedHashSet<String> LIZIZ = new LinkedHashSet<>();
    public final ILocalStorage LIZJ;
    public final INetworkExecutor LIZLLL;
    public final Executor LJ;

    @Override // X.C02N9
    public final void LIZ() {
        this.LIZ.LIZLLL();
        synchronized (this) {
            ILocalStorage iLocalStorage = this.LIZJ;
            if (iLocalStorage != null) {
                iLocalStorage.putStringSet("__prefetch_cache_key_array", this.LIZIZ);
            }
        }
    }

    @Override // X.C02N9
    public final void LJ(final C02NA c02na) {
        this.LJ.execute(new Runnable() { // from class: X.02N4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILocalStorage iLocalStorage = this.a.LIZJ;
                if (iLocalStorage != null) {
                    Collection<String> stringSet = iLocalStorage.getStringSet("__prefetch_cache_key_array");
                    if (stringSet != null) {
                        synchronized (this.a) {
                            for (String str : stringSet) {
                                String string = iLocalStorage.getString(str);
                                if (string != null) {
                                    try {
                                        PrefetchProcess prefetchProcessLIZ = C02N8.LIZ(new JSONObject(string));
                                        if (ProcessManager.LJI(prefetchProcessLIZ)) {
                                            iLocalStorage.remove(str);
                                        } else {
                                            this.a.LIZ.LIZJ(str, prefetchProcessLIZ);
                                            this.a.LIZIZ.add(str);
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.t.pre3.ProcessManager$init$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                        new StringBuilder();
                                        C617602Mh.LIZJ(O.C("Failed to load cache at ", str), e);
                                    }
                                }
                            }
                        }
                    } else {
                        C617602Mh.LIZIZ("Nothing found in LocalStorage.");
                        iLocalStorage.removeAll();
                        return;
                    }
                }
                c02na.invoke();
            }
        });
    }

    public static boolean LJI(PrefetchProcess prefetchProcess) {
        if ((System.currentTimeMillis() - prefetchProcess.getStartTimeStamp()) - prefetchProcess.getExpires() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C02N9
    public final PrefetchProcess LIZJ(PrefetchRequest prefetchRequest) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Skip Cache to normal fetch for ");
        sb.append(prefetchRequest);
        sb.append('.');
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        return LJII(null, prefetchRequest, -1L, true, true);
    }

    public final void LJIIJ(PrefetchRequest prefetchRequest) {
        String string = prefetchRequest.toString();
        this.LIZ.LIZIZ(string);
        ILocalStorage iLocalStorage = this.LIZJ;
        if (iLocalStorage != null) {
            synchronized (this) {
                if (this.LIZIZ.remove(string)) {
                    iLocalStorage.putStringSet("__prefetch_cache_key_array", this.LIZIZ);
                }
            }
            iLocalStorage.remove(string);
        }
    }

    @Override // X.C02N9
    public final PrefetchProcess LIZIZ(PrefetchRequest prefetchRequest) {
        String string;
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start to get from cache for ");
        sb.append(prefetchRequest);
        sb.append('.');
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        String string2 = prefetchRequest.toString();
        PrefetchProcess prefetchProcessLIZ = this.LIZ.LIZ(string2);
        if (prefetchProcessLIZ == null) {
            C617602Mh.LIZIZ("Not found in lruCache.");
            ILocalStorage iLocalStorage = this.LIZJ;
            if (iLocalStorage != null && (string = iLocalStorage.getString(string2)) != null) {
                try {
                    C02N8 c02n8 = PrefetchProcess.Companion;
                    JSONObject jSONObject = new JSONObject(string);
                    c02n8.getClass();
                    objCreateFailure = C02N8.LIZ(jSONObject);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.t.pre3.pro247", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                PrefetchProcess prefetchProcess = (PrefetchProcess) objCreateFailure;
                if (prefetchProcess != null && !LJI(prefetchProcess)) {
                    C617602Mh.LIZIZ("Found in local storage.");
                    prefetchProcess.setHitState(PrefetchProcess.HitState.CACHED);
                    LJIIIZ(prefetchRequest, prefetchProcess);
                    return prefetchProcess;
                }
                C617602Mh.LIZIZ("Found in local storage but expired.");
                LJIIJ(prefetchRequest);
            }
        } else {
            if (!LJI(prefetchProcessLIZ)) {
                C617602Mh.LIZIZ("Found in lruCache.");
                if (prefetchProcessLIZ.getResponse() != null) {
                    prefetchProcessLIZ.setHitState(PrefetchProcess.HitState.CACHED);
                }
                return prefetchProcessLIZ;
            }
            C617602Mh.LIZIZ("Found in lruCache but expired.");
            LJIIJ(prefetchRequest);
        }
        C617602Mh.LIZIZ("Fallback to normal fetch.");
        return LJII(null, prefetchRequest, -1L, true, true);
    }

    public final void LJIIIZ(PrefetchRequest prefetchRequest, final PrefetchProcess prefetchProcess) {
        if (prefetchProcess.getExpires() <= 0) {
            return;
        }
        final String string = prefetchRequest.toString();
        this.LIZ.LIZJ(string, prefetchProcess);
        this.LJ.execute(new Runnable() { // from class: X.02N5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProcessManager processManager;
                ILocalStorage iLocalStorage;
                if (prefetchProcess.getResponse() != null && (iLocalStorage = (processManager = this.a).LIZJ) != null) {
                    synchronized (processManager) {
                        if (this.a.LIZIZ.add(string)) {
                            iLocalStorage.putStringSet("__prefetch_cache_key_array", this.a.LIZIZ);
                        }
                    }
                    String str = string;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(prefetchProcess.toJSONObject());
                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "process.toJSONObject().toString()");
                    iLocalStorage.putString(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object LJIIJJI(AbstractC619202Mx abstractC619202Mx, String str) {
        ProcessManager$toSpecifiedType$1 processManager$toSpecifiedType$1 = (ProcessManager$toSpecifiedType$1) new Function2<String, Function1<? super String, ? extends Object>, Object>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$toSpecifiedType$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str2, Function1<? super String, ? extends Object> function1) {
                Object objCreateFailure;
                try {
                    objCreateFailure = function1.invoke(str2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.t.pre3.ProcessManager$toSpecifiedType$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to parse param value [");
                    sb.append(str2);
                    sb.append("], keeping as String.");
                    C617602Mh.LIZJ(StringBuilderCache.release(sb), null);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    return objCreateFailure;
                }
                return str2;
            }
        };
        if (str == null) {
            return null;
        }
        String dataType = ((C02N2) abstractC619202Mx).getDataType();
        int iHashCode = dataType.hashCode();
        if (iHashCode != -1034364087) {
            if (iHashCode == 3029738 && dataType.equals("bool")) {
                return processManager$toSpecifiedType$1.invoke(str, new Function1<String, Boolean>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$toSpecifiedType$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                        return Boolean.valueOf(Boolean.parseBoolean(str2));
                    }
                });
            }
            return str;
        }
        if (!dataType.equals("number")) {
            return str;
        }
        return processManager$toSpecifiedType$1.invoke(str, new Function1<String, String>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$toSpecifiedType$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(String str2) throws NumberFormatException {
                double d = Double.parseDouble(str2);
                if (d - Math.floor(d) < 1.0E-10d) {
                    return String.valueOf((long) d);
                }
                return String.valueOf(d);
            }
        });
    }

    @Override // X.C02N9
    public final List LJFF(String str, IMonitor iMonitor) {
        LinkedHashMap linkedHashMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start to get cache by ");
        sb.append(str);
        sb.append('.');
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        C02N7<String, PrefetchProcess> c02n7 = this.LIZ;
        synchronized (c02n7) {
            linkedHashMap = new LinkedHashMap(c02n7.LIZ);
        }
        ArrayList arrayList = null;
        for (PrefetchProcess prefetchProcess : linkedHashMap.values()) {
            if (Intrinsics.areEqual(str, prefetchProcess.getPageUrl())) {
                if (!LJI(prefetchProcess)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(prefetchProcess.getRequest().getUrl());
                    sb2.append(" found in lruCache.");
                    C617602Mh.LIZIZ(StringBuilderCache.release(sb2));
                    if (prefetchProcess.getResponse() != null) {
                        prefetchProcess.setHitState(PrefetchProcess.HitState.CACHED);
                    }
                    prefetchProcess.setBusinessGetDataStartTimeStamp(prefetchProcess.getStartTimeStamp());
                    prefetchProcess.setMonitor(iMonitor);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(prefetchProcess);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(prefetchProcess.getRequest().getUrl());
                    sb3.append(" found in lruCache but expired.");
                    C617602Mh.LIZIZ(StringBuilderCache.release(sb3));
                    LJIIJ(prefetchProcess.getRequest());
                }
            }
        }
        return arrayList;
    }

    public ProcessManager(ILocalStorage iLocalStorage, INetworkExecutor iNetworkExecutor, Executor executor, int i) {
        this.LIZJ = iLocalStorage;
        this.LIZLLL = iNetworkExecutor;
        this.LJ = executor;
        this.LIZ = new C02N7<>(new Function2<String, PrefetchProcess, Boolean>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$lruCache$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(String str, PrefetchProcess prefetchProcess) {
                this.this$0.getClass();
                return Boolean.valueOf(ProcessManager.LJI(prefetchProcess));
            }
        }, i, new Function2<String, PrefetchProcess, Unit>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$lruCache$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, PrefetchProcess prefetchProcess) {
                String str2 = str;
                PrefetchProcess prefetchProcess2 = prefetchProcess;
                ProcessManager processManager = this.this$0;
                ILocalStorage iLocalStorage2 = processManager.LIZJ;
                if (iLocalStorage2 != null) {
                    synchronized (processManager) {
                        iLocalStorage2.remove(str2);
                        this.this$0.LIZIZ.remove(str2);
                        iLocalStorage2.putStringSet("__prefetch_cache_key_array", this.this$0.LIZIZ);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PrefetchRequest ");
                sb.append(prefetchProcess2.getRequest().getUrl());
                sb.append(" expired(expires: ");
                sb.append(prefetchProcess2.getExpires());
                sb.append("), removed from cache.");
                C617602Mh.LIZIZ(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
    }

    public final JSONObject LJIIIIZZ(final SortedMap<String, String> sortedMap, final SortedMap<String, String> sortedMap2, final SortedMap<String, ? extends Object> sortedMap3, final SortedMap<String, AbstractC619202Mx<?>> sortedMap4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Set<Map.Entry<String, AbstractC619202Mx<?>>> setEntrySet = sortedMap4.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "dataMap.entries");
        for (Pair pair : SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(setEntrySet), new Function1<Map.Entry<String, AbstractC619202Mx<?>>, Pair<? extends String, ? extends Object>>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$parsePostBodyToValues$$inlined$also$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Object> invoke(Map.Entry<String, AbstractC619202Mx<?>> entry) throws JSONException {
                Object objLJIIIIZZ;
                Map.Entry<String, AbstractC619202Mx<?>> entry2 = entry;
                String key = entry2.getKey();
                AbstractC619202Mx<?> value = entry2.getValue();
                if (value instanceof C02N0) {
                    objLJIIIIZZ = value.LIZ;
                } else if (value instanceof C02N1) {
                    SortedMap sortedMap5 = sortedMap3;
                    if (sortedMap5 == null) {
                        return null;
                    }
                    objLJIIIIZZ = sortedMap5.get(value.LIZ);
                } else if (value instanceof C619402Mz) {
                    SortedMap sortedMap6 = sortedMap;
                    if (sortedMap6 == null) {
                        return null;
                    }
                    ProcessManager processManager = this.this$0;
                    String str = (String) sortedMap6.get(value.LIZ);
                    processManager.getClass();
                    objLJIIIIZZ = ProcessManager.LJIIJJI(value, str);
                } else if (value instanceof C619302My) {
                    SortedMap sortedMap7 = sortedMap2;
                    if (sortedMap7 == null) {
                        return null;
                    }
                    ProcessManager processManager2 = this.this$0;
                    String str2 = (String) sortedMap7.get(value.LIZ);
                    processManager2.getClass();
                    objLJIIIIZZ = ProcessManager.LJIIJJI(value, str2);
                } else if (value instanceof C619102Mw) {
                    objLJIIIIZZ = this.this$0.LJIIIIZZ(sortedMap, sortedMap2, sortedMap3, (SortedMap) value.LIZ);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (objLJIIIIZZ == null) {
                    return null;
                }
                return new Pair<>(key, objLJIIIIZZ);
            }
        })) {
            String str = (String) pair.getFirst();
            Object second = pair.getSecond();
            jSONObject.put(str, second);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Append param: ");
            sb.append(str);
            sb.append(" = ");
            sb.append(second);
            C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        }
        return jSONObject;
    }

    @Override // X.C02N9
    public final void LIZLLL(String str, final SortedMap<String, String> sortedMap, final SortedMap<String, String> sortedMap2, final SortedMap<String, ? extends Object> sortedMap3, C02N3 c02n3) throws JSONException {
        TreeMap treeMap;
        boolean zLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start request: ");
        sb.append(c02n3);
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        final SortedMap<String, AbstractC619202Mx<?>> sortedMap4 = c02n3.LJ;
        JSONObject jSONObjectLJIIIIZZ = null;
        if (sortedMap4 != null) {
            treeMap = new TreeMap();
            Set<Map.Entry<String, AbstractC619202Mx<?>>> setEntrySet = sortedMap4.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "paramMap.entries");
            for (Pair pair : SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(setEntrySet), new Function1<Map.Entry<String, AbstractC619202Mx<?>>, Pair<? extends String, ? extends Object>>() { // from class: com.bytedance.ies.tools.prefetch.ProcessManager$parseQueryToValues$$inlined$also$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Object> invoke(Map.Entry<String, AbstractC619202Mx<?>> entry) {
                    SortedMap sortedMap5;
                    Object obj;
                    Map.Entry<String, AbstractC619202Mx<?>> entry2 = entry;
                    String key = entry2.getKey();
                    AbstractC619202Mx<?> value = entry2.getValue();
                    if (value instanceof C02N0) {
                        obj = value.LIZ;
                    } else if (value instanceof C02N1) {
                        SortedMap sortedMap6 = sortedMap3;
                        if (sortedMap6 == null) {
                            return null;
                        }
                        obj = sortedMap6.get(value.LIZ);
                    } else if (value instanceof C619402Mz) {
                        SortedMap sortedMap7 = sortedMap;
                        if (sortedMap7 == null) {
                            return null;
                        }
                        obj = sortedMap7.get(value.LIZ);
                    } else {
                        if (!(value instanceof C619302My) || (sortedMap5 = sortedMap2) == null) {
                            return null;
                        }
                        obj = sortedMap5.get(value.LIZ);
                    }
                    if (obj == null) {
                        return null;
                    }
                    return new Pair<>(key, obj);
                }
            })) {
                String key = (String) pair.getFirst();
                Object second = pair.getSecond();
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                treeMap.put(key, second);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Append param: ");
                sb2.append(key);
                sb2.append(" = ");
                sb2.append(second);
                C617602Mh.LIZIZ(StringBuilderCache.release(sb2));
            }
        } else {
            treeMap = null;
        }
        SortedMap<String, AbstractC619202Mx<?>> sortedMap5 = c02n3.LJFF;
        if (sortedMap5 != null) {
            jSONObjectLJIIIIZZ = LJIIIIZZ(sortedMap, sortedMap2, sortedMap3, sortedMap5);
        }
        PrefetchRequest prefetchRequest = new PrefetchRequest(c02n3.LIZ, c02n3.LIZIZ, c02n3.LIZLLL, treeMap, jSONObjectLJIIIIZZ, c02n3.LJII, c02n3.LJIIIIZZ, c02n3.LJIIIZ);
        PrefetchProcess prefetchProcessLIZ = this.LIZ.LIZ(prefetchRequest.toString());
        if (prefetchProcessLIZ != null) {
            zLJI = LJI(prefetchProcessLIZ);
        } else {
            zLJI = true;
        }
        LJII(str, prefetchRequest, c02n3.LJI, false, zLJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.tools.prefetch.PrefetchProcess LJII(java.lang.String r13, final com.bytedance.ies.tools.prefetch.PrefetchRequest r14, long r15, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.ProcessManager.LJII(java.lang.String, com.bytedance.ies.tools.prefetch.PrefetchRequest, long, boolean, boolean):com.bytedance.ies.tools.prefetch.PrefetchProcess");
    }
}
