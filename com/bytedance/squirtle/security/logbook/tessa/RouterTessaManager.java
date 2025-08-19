package com.bytedance.squirtle.security.logbook.tessa;

import X.C02HY;
import X.C1235250i8m;
import X.C1241910iJW;
import X.C1242060iJl;
import X.C1242120iJr;
import X.C1242140iJt;
import X.C1242150iJu;
import X.C1242170iJw;
import X.C1242180iJx;
import X.C447801hx;
import X.C465380I6r;
import X.InterfaceC1241000iI3;
import X.RunnableC1242160iJv;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.logbook.log.RouterRelatedLog;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessa;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessaUsage;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouterTessaManager {
    public static long LIZJ;
    public static long LIZLLL;
    public static final long LJ;
    public static final long LJFF;
    public static final Lazy LJI;
    public static final RouterTessaManager LJII = new RouterTessaManager();
    public static final Map<String, RouterTessa> LIZ = new LinkedHashMap();
    public static final ConcurrentHashMap<String, RouterTessa> LIZIZ = new ConcurrentHashMap<>();

    static {
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        long j = 1000;
        LJ = C1242120iJr.LIZIZ.LJFF() * j;
        LJFF = C1242120iJr.LIZIZ.LJIIIIZZ() * j;
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(267));
    }

    public static void LIZIZ() {
        boolean z;
        if (System.currentTimeMillis() - LIZLLL < LJFF) {
            C1242150iJu.LIZIZ.LIZ();
            return;
        }
        Iterator<C1242140iJt> it = C1242150iJu.LIZ.iterator();
        while (it.hasNext()) {
            C1242140iJt next = it.next();
            RouterTessa routerTessaLIZJ = next.LIZJ();
            synchronized (routerTessaLIZJ) {
                if (routerTessaLIZJ.LIZ() != 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                ThreadUtils.LIZLLL(new RunnableC1242160iJv(next));
            }
        }
        C1242150iJu.LIZ.clear();
        ((InterfaceC1241000iI3) C1242180iJx.LIZIZ.LIZ.getValue()).clear();
        LIZLLL = System.currentTimeMillis();
    }

    public static void LJ() {
        ArrayList arrayList;
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        if (!C1242120iJr.LIZIZ.LIZLLL() || System.currentTimeMillis() - LIZJ < LJ) {
            return;
        }
        C1242170iJw c1242170iJw = new C1242170iJw();
        Map<String, RouterTessa> map = LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((RouterTessa) entry.getValue()).LIZ == RouterTessa.TessaStatus.Dirty) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(((Map.Entry) it.next()).getKey());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            final String str = (String) it2.next();
            RouterTessa routerTessa = (RouterTessa) ((LinkedHashMap) LIZ).get(str);
            if (routerTessa != null) {
                routerTessa.LIZ = RouterTessa.TessaStatus.Clean;
                c1242170iJw.LIZ = System.nanoTime();
                c1242170iJw.LIZIZ = 0L;
                Set<String> setLJIIIIZZ = routerTessa.LJIIIIZZ();
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it3 = setLJIIIIZZ.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(it3.next(), "Web")) {
                        linkedHashSet.add("hy");
                    } else {
                        linkedHashSet.add("rou");
                    }
                }
                final String json = GsonProtectorUtils.toJson((Gson) LJI.getValue(), routerTessa);
                C02HY c02hy = C02HY.LIZJ;
                long length = json.length();
                if (C02HY.LIZIZ == null) {
                    c02hy.LIZLLL();
                } else {
                    c02hy.getClass();
                }
                ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap = C02HY.LIZIZ;
                if (concurrentHashMap == null) {
                    Intrinsics.throwNpe();
                }
                RouterTessaUsage routerTessaUsage = concurrentHashMap.get(str);
                if (routerTessaUsage != null) {
                    routerTessaUsage.LIZ.set(7, Long.valueOf(length));
                }
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                ThreadUtils.LIZLLL(new Runnable() { // from class: X.0I6t
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
                        String raw = json;
                        Intrinsics.checkExpressionValueIsNotNull(raw, "raw");
                        byte[] bytes = raw.getBytes("UTF-8");
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        byte[] bArr = new byte[12];
                        SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
                        C465360I6p.LIZ.getClass();
                        cipher.init(1, C465360I6p.LIZ(), new GCMParameterSpec(128, bArr));
                        byte[] bArrDoFinal = cipher.doFinal(bytes);
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrDoFinal.length + 16);
                        byteBufferAllocate.putInt(12);
                        byteBufferAllocate.put(bArr);
                        byteBufferAllocate.put(bArrDoFinal);
                        String strEncodeToString = Base64.encodeToString(byteBufferAllocate.array(), 0);
                        if (strEncodeToString != null) {
                            C1242060iJl c1242060iJl = C1242060iJl.LIZIZ;
                            ((InterfaceC1241000iI3) c1242060iJl.LIZ.getValue()).LIZJ(str, strEncodeToString);
                        }
                    }
                });
                long jNanoTime = c1242170iJw.LIZIZ + (System.nanoTime() - c1242170iJw.LIZ);
                c1242170iJw.LIZIZ = jNanoTime;
                c1242170iJw.LIZ = 0L;
                final long j = jNanoTime / 1000;
                final int length2 = json.length();
                ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iJp
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "enc";

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        boolean z = C1236240iAN.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("asset_type", CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, "|", null, null, 0, null, null, 62, null));
                        jSONObject.put("phase", this.b);
                        jSONObject.put("duration", j);
                        jSONObject.put("size", length2);
                        jSONObject.put("report_version", "v2");
                        C1241910iJW c1241910iJW2 = C1242120iJr.LIZ;
                        C1236240iAN.LIZIZ(jSONObject, Integer.valueOf(C1242120iJr.LIZIZ.LJII()), "squirtle_perf_event");
                    }
                });
                c1242170iJw.LIZIZ = 0L;
            }
        }
        C02HY.LIZJ.getClass();
        ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap2 = C02HY.LIZIZ;
        if (concurrentHashMap2 != null) {
            arrayList = new ArrayList(concurrentHashMap2.size());
            for (Map.Entry<String, RouterTessaUsage> entry2 : concurrentHashMap2.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry2.getKey());
                sb.append(" => ");
                sb.append(entry2.getValue());
                arrayList.add(StringBuilderCache.release(sb));
            }
        } else {
            arrayList = null;
        }
        Objects.toString(arrayList);
        ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap3 = C02HY.LIZIZ;
        if (concurrentHashMap3 != null) {
            for (Map.Entry<String, RouterTessaUsage> entry3 : concurrentHashMap3.entrySet()) {
                ((InterfaceC1241000iI3) C02HY.LIZJ.LIZ.getValue()).LIZJ(entry3.getKey(), entry3.getValue().toString());
            }
        }
        LIZJ = System.currentTimeMillis();
    }

    public final synchronized void LIZLLL(Map<String, String> map) {
        List listLIZJ = LIZJ(map);
        if (!((ArrayList) listLIZJ).isEmpty()) {
            LJ();
            C1242150iJu.LIZ.addAll(listLIZJ);
        }
        LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZJ(Map map) {
        Object objCreateFailure;
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            String strLIZIZ = ((InterfaceC1241000iI3) C1242060iJl.LIZIZ.LIZ.getValue()).LIZIZ(str);
            if (strLIZIZ != null) {
                try {
                    Object objFromJson = ((Gson) LJI.getValue()).fromJson(C465380I6r.LIZ(strLIZIZ), RouterTessa.class);
                    ((RouterTessa) objFromJson).LIZ = RouterTessa.TessaStatus.Clean;
                    RouterTessa tessa = (RouterTessa) objFromJson;
                    Map<String, RouterTessa> map2 = LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(tessa, "tessa");
                    map2.put(str, tessa);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.logbook.tessa.RouterTessaManager", "readFromKeva", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse tessa failed: ");
                    sb.append(str);
                    C1235250i8m.LIZ("RouterTessaManager", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
                }
                Result.m1872isFailureimpl(objCreateFailure);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str2 = (String) entry.getValue();
            RouterTessa routerTessa = LIZIZ.get(key);
            if (routerTessa != null) {
                Map<String, RouterTessa> map3 = LIZ;
                if (map3.containsKey(key)) {
                    Object obj = ((LinkedHashMap) map3).get(key);
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    C1242140iJt c1242140iJtLJIIIZ = ((RouterTessa) obj).LJIIIZ(routerTessa, str2);
                    if (c1242140iJtLJIIIZ != null) {
                        arrayList.add(c1242140iJtLJIIIZ);
                    }
                } else {
                    map3.put(key, routerTessa.LIZIZ());
                    arrayList.add(new C1242140iJt(routerTessa.LIZIZ(), str2, "add"));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Finally extract failed */
    public final synchronized void LIZ(List<RouterRelatedLog> list) {
        int readHoldCount;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        RouterTessa routerTessaPutIfAbsent;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RouterRelatedLog routerRelatedLog : list) {
            C02HY.LIZJ.LIZIZ(routerRelatedLog.LIZ);
            String str = routerRelatedLog.LJIIJJI;
            ConcurrentHashMap<String, RouterTessa> concurrentHashMap = LIZIZ;
            RouterTessa routerTessa = concurrentHashMap.get(str);
            if (routerTessa == null && (routerTessaPutIfAbsent = concurrentHashMap.putIfAbsent(str, (routerTessa = new RouterTessa(str, new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), new LinkedHashMap(), new LinkedHashMap())))) != null) {
                routerTessa = routerTessaPutIfAbsent;
            }
            RouterTessa routerTessa2 = routerTessa;
            ReentrantReadWriteLock reentrantReadWriteLock = routerTessa2.LIZIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                Set<String> setLJIIIIZZ = routerTessa2.LJIIIIZZ();
                Set<RouterRelatedLog.TrafficType> set = routerRelatedLog.LJFF;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RouterRelatedLog.TrafficType) it.next()).getDesc());
                }
                if (!setLJIIIIZZ.addAll(arrayList)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!routerTessa2.LJ().addAll(SetsKt___SetsKt.plus(((LinkedHashMap) routerRelatedLog.LJI).keySet(), (Iterable) routerRelatedLog.LJIIIIZZ)) && !z) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!routerTessa2.LIZLLL().addAll(routerRelatedLog.LJII) && !z2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!C447801hx.LIZIZ(routerTessa2.LJFF(), routerRelatedLog.LJI) && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (C447801hx.LIZIZ(routerTessa2.LJII(), routerRelatedLog.LJIIIZ) || z4) {
                    linkedHashMap.put(str, routerRelatedLog.LJ);
                }
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        LIZLLL(linkedHashMap);
    }
}
