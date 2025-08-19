package com.ss.android.ugc.aweme.localize.core.storage.db;

import X.C376950EjS;
import X.C376970EjU;
import X.C377800Ekp;
import X.InterfaceC376580Eir;
import X.InterfaceC378030ElC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeDbManager {
    public static boolean LIZIZ;
    public static final ConcurrentHashMap<String, InterfaceC376580Eir> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(274));

    public static ReentrantReadWriteLock.WriteLock LJ() {
        return ((ReentrantReadWriteLock) LIZJ.getValue()).writeLock();
    }

    public static void LIZ() {
        ConcurrentHashMap<String, InterfaceC376580Eir> concurrentHashMap = LIZ;
        Set<Map.Entry<String, InterfaceC376580Eir>> setEntrySet = concurrentHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setEntrySet);
        concurrentHashMap.clear();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            ((InterfaceC376580Eir) ((Map.Entry) it.next()).getValue()).close();
        }
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("relation_uc_v3_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Eiq] */
    public static InterfaceC376580Eir LIZIZ(String str) {
        C376950EjS c376950EjSLIZ = LocalizeLog.LIZ();
        C376970EjU c376970EjU = C376970EjU.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createDb ");
        sb.append(str);
        c376950EjSLIZ.LIZ(c376970EjU, StringBuilderCache.release(sb));
        return C377800Ekp.LIZIZ.LIZJ().LIZ(str, new InterfaceC378030ElC() { // from class: X.0Eiq
            @Override // X.InterfaceC378030ElC
            public final List<C376760Ej9> LIZIZ() {
                return TableConfigHelper.LIZJ();
            }

            @Override // X.InterfaceC378030ElC
            public final void LIZ(String tableName, boolean z) {
                String str2;
                Intrinsics.checkNotNullParameter(tableName, "tableName");
                if (z) {
                    boolean z2 = C376540Ein.LIZIZ;
                    if (C376540Ein.LIZ != 0) {
                        Set<String> set = C376540Ein.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(tableName);
                        sb2.append('_');
                        sb2.append(OutAbilityKt.LIZ().LIZ());
                        if (!set.contains(StringBuilderCache.release(sb2)) && LocalizeUtils.LIZJ() && C376790EjC.LJFF(tableName)) {
                            C376550Eio c376550Eio = new C376550Eio(tableName);
                            if (C376540Ein.LIZIZ) {
                                str2 = "switch_account";
                            } else {
                                str2 = "launch";
                            }
                            c376550Eio.LIZIZ = str2;
                            c376550Eio.LIZJ = false;
                            C376540Ein.LIZ(c376550Eio);
                        }
                    }
                }
            }
        });
    }

    public static InterfaceC376580Eir LIZLLL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Lazy lazy = LIZJ;
        ((ReentrantReadWriteLock) lazy.getValue()).readLock().lock();
        try {
            ConcurrentHashMap<String, InterfaceC376580Eir> concurrentHashMap = LIZ;
            InterfaceC376580Eir interfaceC376580Eir = concurrentHashMap.get(uid);
            ((ReentrantReadWriteLock) lazy.getValue()).readLock().unlock();
            if (interfaceC376580Eir != null) {
                return interfaceC376580Eir;
            }
            LJ().lock();
            try {
                InterfaceC376580Eir interfaceC376580EirLIZIZ = concurrentHashMap.get(uid);
                if (interfaceC376580EirLIZIZ == null) {
                    interfaceC376580EirLIZIZ = LIZIZ(LIZJ(uid));
                    concurrentHashMap.put(uid, interfaceC376580EirLIZIZ);
                }
                return interfaceC376580EirLIZIZ;
            } finally {
                LJ().unlock();
            }
        } catch (Throwable th) {
            ((ReentrantReadWriteLock) LIZJ.getValue()).readLock().unlock();
            throw th;
        }
    }
}
