package com.ss.android.ugc.aweme.pad_impl.mob.service;

import X.C19252310Dm;
import X.C2380709Ek;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class PadImageMonitorServiceImpl implements IPadImageMonitorService {
    public static volatile PadImageMonitorServiceImpl LIZ;

    public static PadImageMonitorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PadImageMonitorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadImageMonitorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this) {
            HashMap map = (HashMap) ImageMonitor.LIZLLL;
            Object linkedList = map.get(key);
            if (linkedList == null) {
                linkedList = new LinkedList();
                ImageMonitor.LIZ(key);
                map.put(key, linkedList);
            }
            List list = (List) linkedList;
            if (list.size() < C19252310Dm.LIZ(key)) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    Long lValueOf = Long.valueOf(((C2380709Ek) it.next()).LIZJ);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((C2380709Ek) it.next()).LIZJ);
                        if (lValueOf.compareTo(lValueOf2) > 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                    if (lValueOf != null) {
                        if (System.currentTimeMillis() - lValueOf.longValue() > 5000) {
                        }
                    }
                }
                list.add(new C2380709Ek(obj));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService
    public void onCoverEvent(Object obj, Uri uri, Integer num, Integer num2, int i, boolean z, String str) {
        Object next;
        String str2;
        List list;
        Object next2;
        long jIntValue;
        int i2;
        Iterator it = ((HashMap) ImageMonitor.LIZLLL).entrySet().iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                next = it.next();
                Iterable iterable = (Iterable) ((Map.Entry) next).getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((C2380709Ek) it2.next()).LIZ, obj)) {
                            break loop0;
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (str2 = (String) entry.getKey()) != null && (list = (List) ((HashMap) ImageMonitor.LIZLLL).get(str2)) != null) {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (Intrinsics.areEqual(((C2380709Ek) next2).LIZ, obj)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C2380709Ek c2380709Ek = (C2380709Ek) next2;
            if (c2380709Ek != null && c2380709Ek.LIZIZ == null) {
                c2380709Ek.LIZIZ = Boolean.valueOf(z);
                if (num != null && num2 != null) {
                    jIntValue = num.intValue() * num2.intValue();
                } else {
                    jIntValue = -1;
                }
                c2380709Ek.LIZLLL = jIntValue;
                c2380709Ek.LJ = i;
                c2380709Ek.LJFF = str;
                List list2 = (List) ((HashMap) ImageMonitor.LIZLLL).get(str2);
                if (list2 == null || ((list2 instanceof Collection) && list2.isEmpty())) {
                    i2 = 0;
                } else {
                    Iterator it4 = list2.iterator();
                    i2 = 0;
                    while (it4.hasNext()) {
                        if (((C2380709Ek) it4.next()).LIZIZ != null && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                List list3 = (List) ((HashMap) ImageMonitor.LIZLLL).get(str2);
                if (list3 != null && i2 == list3.size() && i2 >= C19252310Dm.LIZ(str2)) {
                    HashMap map = (HashMap) ImageMonitor.LIZJ;
                    Job job = (Job) map.get(str2);
                    if (job != null && job.isCompleted()) {
                        return;
                    }
                    Job job2 = (Job) map.get(str2);
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageMonitor$mark$3(str2, System.currentTimeMillis(), null), 2, null);
                }
            }
        }
    }
}
