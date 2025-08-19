package com.loc;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public final class dd {
    public eh b;
    public List<ei> a = new ArrayList();
    public ArrayList<ei> c = new ArrayList<>();

    public static List<ei> a(List<ei> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            ei eiVar = list.get(i);
            map.put(Integer.valueOf(eiVar.c), eiVar);
        }
        arrayList.addAll(map.values());
        return arrayList;
    }

    private boolean a(eh ehVar) {
        float f = ehVar.g;
        float f2 = 10.0f;
        if (f > 10.0f) {
            f2 = 200.0f;
        } else if (f > 2.0f) {
            f2 = 50.0f;
        }
        return ehVar.a(this.b) > ((double) f2);
    }

    public static boolean a(eh ehVar, long j, long j2) {
        return j > 0 && j2 - j < ((long) ((ehVar.g > 10.0f ? 1 : (ehVar.g == 10.0f ? 0 : -1)) >= 0 ? Constants.ASSEMBLE_PUSH_RETRY_INTERVAL : 3500));
    }

    public static boolean a(List<ei> list, List<ei> list2) {
        if (list != null && list2 != null) {
            int size = list.size();
            int size2 = list2.size();
            int i = size + size2;
            if (size <= size2) {
                list2 = list;
                list = list2;
            }
            HashMap map = new HashMap(list.size());
            Iterator<ei> it = list.iterator();
            while (it.hasNext()) {
                map.put(Long.valueOf(it.next().a), 1);
            }
            Iterator<ei> it2 = list2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (map.get(Long.valueOf(it2.next().a)) != null) {
                    i2++;
                }
            }
            if (i2 * 2.0d >= i * 0.5d) {
                return true;
            }
        }
        return false;
    }

    private List<ei> b(List<ei> list) {
        Collections.sort(list, new Comparator<ei>() { // from class: com.loc.dd.1
            public static int a(ei eiVar, ei eiVar2) {
                return eiVar2.c - eiVar.c;
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(ei eiVar, ei eiVar2) {
                return a(eiVar, eiVar2);
            }
        });
        return list;
    }

    private void b(List<ei> list, List<ei> list2) {
        list.clear();
        if (list2 != null) {
            List<ei> listA = a(list2);
            b(listA);
            int size = listA.size();
            if (size > 40) {
                size = 40;
            }
            for (int i = 0; i < size; i++) {
                list.add(listA.get(i));
            }
        }
    }

    private boolean b(eh ehVar, List<ei> list, boolean z, long j, long j2) {
        if (!z || !a(ehVar, j, j2) || list == null || list.size() <= 0) {
            return false;
        }
        if (this.b == null) {
            return true;
        }
        boolean zA = a(ehVar);
        return !zA ? true ^ a(list, this.a) : zA;
    }

    public final List<ei> a(eh ehVar, List<ei> list, boolean z, long j, long j2) {
        if (!b(ehVar, list, z, j, j2)) {
            return null;
        }
        b(this.c, list);
        this.a.clear();
        this.a.addAll(list);
        this.b = ehVar;
        return this.c;
    }
}
