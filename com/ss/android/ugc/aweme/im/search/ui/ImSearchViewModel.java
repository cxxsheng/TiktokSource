package com.ss.android.ugc.aweme.im.search.ui;

import X.AbstractC1857320yK7;
import X.C01G2;
import X.C0LY9;
import X.C1849540y7Z;
import X.C1857240yJz;
import X.C1857290yK4;
import X.C546620LPd;
import X.C559670LqU;
import X.C559680LqV;
import X.InterfaceC546600LPb;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class ImSearchViewModel extends ViewModel implements InterfaceC546600LPb {
    public final int a;
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<LoadMoreStatus> d;
    public String e;
    public String f;
    public C546620LPd<C1857240yJz> g;
    public C546620LPd<C1857290yK4> h;
    public C546620LPd<C559680LqV> i;
    public C559670LqU j;
    public C546620LPd<C559670LqU> k;
    public C546620LPd<C559670LqU> l;

    /* renamed from: m, reason: collision with root package name */
    public int f10885m;
    public final SearchCoordinator n;
    public final List<Integer> o;

    @Override // X.InterfaceC546600LPb
    public final CoroutineScope dI0() {
        return ViewModelKt.getViewModelScope(this);
    }

    @Override // X.InterfaceC546600LPb
    public final boolean pA() {
        if (this.a == 0 && Yk1() == 0) {
            return true;
        }
        return false;
    }

    public final int Yk1() {
        Iterator<T> it = this.o.iterator();
        int iLIZ = 0;
        while (it.hasNext()) {
            iLIZ += C0LY9.LIZ(bl1(((Number) it.next()).intValue()));
        }
        return iLIZ;
    }

    public final int getItemCount() {
        List<? extends Object> list;
        int size;
        if (pA()) {
            return C0LY9.LIZ(this.l);
        }
        int i = this.a;
        if (i == 0) {
            return Yk1();
        }
        C546620LPd<? extends AbstractC1857320yK7> c546620LPdBl1 = bl1(i);
        int i2 = this.a;
        int i3 = 0;
        if (c546620LPdBl1 != null && (list = c546620LPdBl1.LJIIJJI) != null && (size = list.size()) != 0) {
            if (i2 == 4) {
                i3 = 1;
            }
            return size + i3;
        }
        return 0;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ConcurrentHashMap<String, IMUser> concurrentHashMap;
        super.onCleared();
        SearchCoordinator searchCoordinator = this.n;
        Job job = searchCoordinator.LJIJI;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = searchCoordinator.LJIJ;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        if (C01G2.LIZ(1) && (concurrentHashMap = C1849540y7Z.LIZ) != null) {
            concurrentHashMap.clear();
        }
    }

    public final C546620LPd<? extends AbstractC1857320yK7> bl1(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return this.h;
                    }
                    return this.k;
                }
                return this.k;
            }
            return this.i;
        }
        return this.g;
    }

    public final Integer cl1(int i) {
        int iLIZ = 0;
        if (i == 0) {
            return 0;
        }
        if (!this.o.contains(Integer.valueOf(i))) {
            return null;
        }
        Iterator<Integer> it = this.o.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (i == iIntValue) {
                return Integer.valueOf(iLIZ);
            }
            iLIZ += C0LY9.LIZ(bl1(iIntValue));
        }
        return 0;
    }

    public final int dl1(int i) {
        int iIntValue;
        if (pA()) {
            return i;
        }
        if (this.a == 0) {
            Iterator<Integer> it = this.o.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                Integer numAl1 = al1(iIntValue2);
                int iIntValue3 = 0;
                if (numAl1 != null) {
                    iIntValue = numAl1.intValue();
                } else {
                    iIntValue = 0;
                }
                if (i < iIntValue) {
                    Integer numCl1 = cl1(iIntValue2);
                    if (numCl1 != null) {
                        iIntValue3 = numCl1.intValue();
                    }
                    return i - iIntValue3;
                }
            }
            return -1;
        }
        return -1;
    }

    public final Integer al1(int i) {
        if (i == 0) {
            return Integer.valueOf(Yk1());
        }
        if (!this.o.contains(Integer.valueOf(i))) {
            return null;
        }
        Iterator<Integer> it = this.o.iterator();
        int iLIZ = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            iLIZ += C0LY9.LIZ(bl1(iIntValue));
            if (i == iIntValue) {
                return Integer.valueOf(iLIZ);
            }
        }
        return 0;
    }

    public final void el1(String str) {
        ConcurrentHashMap<String, IMUser> concurrentHashMap;
        if (StringsKt__StringsJVMKt.equals(str, this.e, true)) {
            return;
        }
        this.e = str;
        this.b.setValue(str);
        if (TextUtils.isEmpty(str)) {
            this.g = null;
            this.i = null;
            this.k = null;
            this.h = null;
            if (this.a == 0) {
                this.n.LIZLLL(0, this.e);
            } else {
                this.c.setValue(Boolean.TRUE);
            }
            if (C01G2.LIZ(1) && (concurrentHashMap = C1849540y7Z.LIZ) != null) {
                concurrentHashMap.clear();
                return;
            }
            return;
        }
        this.f10885m++;
        this.n.LIZLLL(this.a, this.e);
    }

    public ImSearchViewModel(int i) {
        this.a = i;
        MutableLiveData<LoadMoreStatus> mutableLiveData = new MutableLiveData<>(LoadMoreStatus.IDLE);
        this.d = mutableLiveData;
        new ArrayList(0);
        new LinkedHashSet();
        SearchCoordinator searchCoordinator = new SearchCoordinator(new ALambdaS844S0100000_13(this, 596), new ALambdaS897S0100000_13(this, 535), new ALambdaS897S0100000_13(this, 536), new ALambdaS897S0100000_13(this, 537), new ALambdaS897S0100000_13(this, 538), new ALambdaS897S0100000_13(this, 539), new ALambdaS897S0100000_13(this, 540), mutableLiveData, this);
        this.n = searchCoordinator;
        searchCoordinator.LJIIZILJ = this.f;
        this.o = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5, 3});
    }

    public final AbstractC1857320yK7 Zk1(int i) {
        List<? extends Object> list;
        int iIntValue;
        List<? extends Object> list2;
        List<? extends C559670LqU> list3;
        Object obj = null;
        if (pA()) {
            C546620LPd<C559670LqU> c546620LPd = this.l;
            if (c546620LPd == null || (list3 = c546620LPd.LJIIJJI) == null) {
                return null;
            }
            return list3.get(i);
        }
        int i2 = this.a;
        int i3 = 0;
        if (i2 == 0) {
            Iterator<Integer> it = this.o.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                Integer numAl1 = al1(iIntValue2);
                if (numAl1 != null) {
                    iIntValue = numAl1.intValue();
                } else {
                    iIntValue = 0;
                }
                if (i < iIntValue) {
                    Integer numCl1 = cl1(iIntValue2);
                    if (numCl1 == null) {
                        return null;
                    }
                    int iIntValue3 = i - numCl1.intValue();
                    C546620LPd<? extends AbstractC1857320yK7> c546620LPdBl1 = bl1(iIntValue2);
                    if (c546620LPdBl1 == null || (list2 = c546620LPdBl1.LJIIJJI) == null) {
                        return null;
                    }
                    if (iIntValue3 >= 0 && iIntValue3 < list2.size()) {
                        obj = list2.get(iIntValue3);
                    }
                    return (AbstractC1857320yK7) obj;
                }
            }
            return null;
        }
        C546620LPd<? extends AbstractC1857320yK7> c546620LPdBl12 = bl1(i2);
        if (c546620LPdBl12 == null || (list = c546620LPdBl12.LJIIJJI) == null) {
            return null;
        }
        if (i2 == 4) {
            i3 = 1;
        }
        int i4 = i - i3;
        if (i4 >= 0 && i4 < list.size()) {
            obj = list.get(i4);
        }
        return (AbstractC1857320yK7) obj;
    }
}
