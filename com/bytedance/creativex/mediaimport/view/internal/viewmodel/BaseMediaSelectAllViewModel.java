package com.bytedance.creativex.mediaimport.view.internal.viewmodel;

import X.AbstractC568110M9u;
import X.C0M99;
import X.C506200JmR;
import X.C568050M9o;
import X.InterfaceC546960LQl;
import X.InterfaceC567940M9d;
import X.InterfaceC568000M9j;
import X.InterfaceC568100M9t;
import X.InterfaceC568420MAz;
import X.InterfaceC568440MBb;
import X.InterfaceC568570MBo;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public abstract class BaseMediaSelectAllViewModel<DATA, FOLDER> implements InterfaceC568570MBo {
    public final InterfaceC568100M9t<DATA, FOLDER> LIZ;
    public final Function2<FOLDER, InterfaceC546960LQl, Boolean> LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public final Map<FOLDER, Map<InterfaceC546960LQl, Boolean>> LJ;
    public final Map<FOLDER, int[]> LJFF;
    public final PublishSubject<AbstractC568110M9u> LJI;

    public abstract List<DATA> LJFF(FOLDER folder, InterfaceC546960LQl interfaceC546960LQl);

    @Override // X.InterfaceC568570MBo
    public final MutableLiveData LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC568570MBo
    public final MutableLiveData LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC568570MBo
    public final Observable<AbstractC568110M9u> LIZIZ() {
        Observable<AbstractC568110M9u> observableHide = this.LJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FOLDER LJIIIIZZ() {
        InterfaceC567940M9d<FOLDER> interfaceC567940M9dLIZLLL;
        MutableLiveData mutableLiveDataFT0;
        Pair pair;
        InterfaceC568100M9t<DATA, FOLDER> interfaceC568100M9t = this.LIZ;
        if (interfaceC568100M9t != null && (interfaceC567940M9dLIZLLL = interfaceC568100M9t.LIZLLL()) != null && (mutableLiveDataFT0 = interfaceC567940M9dLIZLLL.FT0()) != null && (pair = (Pair) mutableLiveDataFT0.getValue()) != null) {
            return (FOLDER) pair.getFirst();
        }
        return null;
    }

    @Override // X.InterfaceC568570MBo
    public final Flow<Integer> LJ() {
        InterfaceC568420MAz<DATA> interfaceC568420MAzLIZ;
        Flow<Integer> flowAw;
        final InterfaceC546960LQl interfaceC546960LQlLJII = LJII();
        FOLDER folderLJIIIIZZ = LJIIIIZZ();
        if (interfaceC546960LQlLJII == null || folderLJIIIIZZ == null) {
            return null;
        }
        List<DATA> listLJFF = LJFF(folderLJIIIIZZ, interfaceC546960LQlLJII);
        if (listLJFF.isEmpty()) {
            return null;
        }
        this.LJI.onNext(new AbstractC568110M9u(interfaceC546960LQlLJII) { // from class: X.0M9z
            public final InterfaceC546960LQl LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC546960LQlLJII, "categoryType");
                this.LIZ = interfaceC546960LQlLJII;
            }
        });
        InterfaceC568100M9t<DATA, FOLDER> interfaceC568100M9t = this.LIZ;
        if (interfaceC568100M9t == null || (interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ()) == null || (flowAw = interfaceC568420MAzLIZ.aw(listLJFF)) == null) {
            return null;
        }
        return FlowKt.onCompletion(flowAw, new BaseMediaSelectAllViewModel$selectAll$1$1(this, interfaceC546960LQlLJII, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC546960LQl LJII() {
        InterfaceC568440MBb<C0M99> interfaceC568440MBbLJ;
        MutableLiveData mutableLiveDataLIZIZ;
        Pair pair;
        InterfaceC568100M9t<DATA, FOLDER> interfaceC568100M9t = this.LIZ;
        if (interfaceC568100M9t != null && (interfaceC568440MBbLJ = interfaceC568100M9t.LJ()) != null && (mutableLiveDataLIZIZ = interfaceC568440MBbLJ.LIZIZ()) != null && (pair = (Pair) mutableLiveDataLIZIZ.getValue()) != null) {
            return ((C0M99) pair.getFirst()).LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC568570MBo
    public final Flow<Integer> cancelAll() {
        InterfaceC568420MAz<DATA> interfaceC568420MAzLIZ;
        Flow<Integer> flowUf1;
        final InterfaceC546960LQl interfaceC546960LQlLJII = LJII();
        FOLDER folderLJIIIIZZ = LJIIIIZZ();
        if (interfaceC546960LQlLJII == null || folderLJIIIIZZ == null) {
            return null;
        }
        List<DATA> listLJFF = LJFF(folderLJIIIIZZ, interfaceC546960LQlLJII);
        if (listLJFF.isEmpty()) {
            return null;
        }
        this.LJI.onNext(new AbstractC568110M9u(interfaceC546960LQlLJII) { // from class: X.0M9w
            public final InterfaceC546960LQl LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC546960LQlLJII, "categoryType");
                this.LIZ = interfaceC546960LQlLJII;
            }
        });
        InterfaceC568100M9t<DATA, FOLDER> interfaceC568100M9t = this.LIZ;
        if (interfaceC568100M9t == null || (interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ()) == null || (flowUf1 = interfaceC568420MAzLIZ.Uf1(listLJFF)) == null) {
            return null;
        }
        return FlowKt.onCompletion(flowUf1, new BaseMediaSelectAllViewModel$cancelAll$1$1(this, interfaceC546960LQlLJII, null));
    }

    public final Map<InterfaceC546960LQl, Boolean> LJIIJJI(FOLDER folder) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJ;
        Object linkedHashMap2 = linkedHashMap.get(folder);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(folder, linkedHashMap2);
        }
        return (Map) linkedHashMap2;
    }

    public final int[] LJIIL(FOLDER folder) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJFF;
        Object obj = linkedHashMap.get(folder);
        Object obj2 = obj;
        if (obj == null) {
            int[] iArr = {0, 0};
            linkedHashMap.put(folder, iArr);
            obj2 = iArr;
        }
        return (int[]) obj2;
    }

    @Override // X.InterfaceC568570MBo
    public final void LIZ(boolean z) {
        InterfaceC546960LQl interfaceC546960LQlLJII;
        if (z) {
            FOLDER folderLJIIIIZZ = LJIIIIZZ();
            if (folderLJIIIIZZ == null || (interfaceC546960LQlLJII = LJII()) == null || !LJIIIZ(folderLJIIIIZZ, interfaceC546960LQlLJII)) {
                return;
            }
            this.LIZLLL.setValue(Boolean.TRUE);
            return;
        }
        this.LIZLLL.setValue(Boolean.FALSE);
    }

    public final void LJIILIIL(FOLDER folder) {
        boolean z;
        BuiltInMaterialType builtInMaterialType = BuiltInMaterialType.VIDEO;
        boolean zLJIIJ = LJIIJ(folder, builtInMaterialType);
        BuiltInMaterialType builtInMaterialType2 = BuiltInMaterialType.IMAGE;
        boolean zLJIIJ2 = LJIIJ(folder, builtInMaterialType2);
        LJIIJJI(folder).put(builtInMaterialType, Boolean.valueOf(!zLJIIJ));
        LJIIJJI(folder).put(builtInMaterialType2, Boolean.valueOf(!zLJIIJ2));
        Map<InterfaceC546960LQl, Boolean> mapLJIIJJI = LJIIJJI(folder);
        BuiltInMaterialType builtInMaterialType3 = BuiltInMaterialType.ALL;
        if (zLJIIJ && zLJIIJ2) {
            z = false;
        } else {
            z = true;
        }
        mapLJIIJJI.put(builtInMaterialType3, Boolean.valueOf(z));
    }

    public final void LJI(FOLDER folder, InterfaceC546960LQl interfaceC546960LQl) {
        boolean zBooleanValue;
        Boolean bool = LJIIJJI(folder).get(interfaceC546960LQl);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LIZJ.setValue(Boolean.valueOf(zBooleanValue));
    }

    public final boolean LJIIIZ(FOLDER folder, InterfaceC546960LQl interfaceC546960LQl) {
        if (!LJFF(folder, interfaceC546960LQl).isEmpty()) {
            Function2<FOLDER, InterfaceC546960LQl, Boolean> function2 = this.LIZIZ;
            if (function2 == null || function2.invoke(folder, interfaceC546960LQl).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJ(Object obj, BuiltInMaterialType builtInMaterialType) {
        int[] iArrLJIIL = LJIIL(obj);
        int i = iArrLJIIL[0];
        int i2 = iArrLJIIL[1];
        List<DATA> listLJFF = LJFF(obj, builtInMaterialType);
        if (builtInMaterialType == BuiltInMaterialType.VIDEO) {
            if (listLJFF.size() != i) {
                return false;
            }
        } else if (builtInMaterialType == BuiltInMaterialType.IMAGE) {
            if (listLJFF.size() != i2) {
                return false;
            }
        } else if (builtInMaterialType == BuiltInMaterialType.ALL) {
            if (listLJFF.size() != i + i2) {
                return false;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("An operation is not implemented: ");
            sb.append("XXY");
            throw new NotImplementedError(StringBuilderCache.release(sb));
        }
        return true;
    }

    public BaseMediaSelectAllViewModel(LifecycleOwner lifecycleOwner, C568050M9o c568050M9o, Function2 function2) {
        MutableLiveData mutableLiveDataFT0;
        MutableLiveData mutableLiveDataLIZIZ;
        MutableLiveData mutableLiveDataUb;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = c568050M9o;
        this.LIZIZ = function2;
        this.LIZJ = new MutableLiveData<>();
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        PublishSubject<AbstractC568110M9u> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJI = publishSubjectCreate;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz = c568050M9o.LJI;
        if (interfaceC568420MAz != null && (mutableLiveDataUb = interfaceC568420MAz.ub()) != null) {
            mutableLiveDataUb.observe(lifecycleOwner, new C506200JmR(new ALambdaS897S0100000_13(this, (BaseMediaSelectAllViewModel<Object, Object>) 45)));
        }
        InterfaceC568440MBb<C0M99> interfaceC568440MBb = c568050M9o.LJII;
        if (interfaceC568440MBb != null && (mutableLiveDataLIZIZ = interfaceC568440MBb.LIZIZ()) != null) {
            mutableLiveDataLIZIZ.observe(lifecycleOwner, new C506200JmR(new ALambdaS897S0100000_13(this, (BaseMediaSelectAllViewModel<Object, Object>) 46)));
        }
        InterfaceC567940M9d<IFolderItem> interfaceC567940M9d = c568050M9o.LJFF;
        if (interfaceC567940M9d != null && (mutableLiveDataFT0 = interfaceC567940M9d.FT0()) != null) {
            mutableLiveDataFT0.observe(lifecycleOwner, new C506200JmR(new ALambdaS897S0100000_13(this, (BaseMediaSelectAllViewModel<Object, Object>) 47)));
        }
    }
}
