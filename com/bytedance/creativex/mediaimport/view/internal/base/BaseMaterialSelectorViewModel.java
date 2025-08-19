package com.bytedance.creativex.mediaimport.view.internal.base;

import X.AbstractC547050LQu;
import X.C0LQ3;
import X.C23624097j;
import X.C546880LQd;
import X.C546910LQg;
import X.C546930LQi;
import X.C547010LQq;
import X.InterfaceC546890LQe;
import X.InterfaceC546900LQf;
import X.InterfaceC546920LQh;
import X.InterfaceC546940LQj;
import X.InterfaceC546950LQk;
import X.InterfaceC546960LQl;
import X.InterfaceC547080LQx;
import X.InterfaceC568420MAz;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.MultiSelectStrategy;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public abstract class BaseMaterialSelectorViewModel<DATA> extends HumbleViewModel implements InterfaceC568420MAz<DATA>, InterfaceC547080LQx<DATA>, CoroutineScope {
    public final /* synthetic */ CoroutineScope a;
    public final List<DATA> b;
    public final Lazy c;
    public final Lazy d;
    public final MutableLiveData<List<DATA>> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Pair<List<DATA>, MaterialSelectedState>> g;
    public final MutableLiveData<Pair<MultiSelectStrategy, MultiSelectStrategy>> h;
    public final MutableLiveData<List<DATA>> i;
    public final Map<InterfaceC546960LQl, MutableLiveData<Boolean>> j;
    public final PublishSubject k;
    public final List<InterfaceC546900LQf<DATA>> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC546900LQf<DATA>> f7477m;
    public final List<InterfaceC546940LQj<DATA>> n;
    public final List<InterfaceC546950LQk<DATA>> o;
    public final C0LQ3 p;

    public abstract List<DATA> Zk1(List<? extends DATA> list, InterfaceC546960LQl interfaceC546960LQl);

    public List<DATA> bl1(int i, int i2) {
        return null;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    public abstract InterfaceC546920LQh<DATA> il1();

    public abstract AbstractC547050LQu jl1();

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC568420MAz
    public final MutableLiveData Q71() {
        return this.e;
    }

    @Override // X.InterfaceC568420MAz
    public final MutableLiveData kK0() {
        return this.f;
    }

    @Override // X.InterfaceC568420MAz
    public final MutableLiveData o50() {
        return this.h;
    }

    @Override // X.InterfaceC568420MAz
    public final MutableLiveData ub() {
        return this.g;
    }

    @Override // X.InterfaceC568420MAz
    public final int SO0() {
        return dl1().size() - 1;
    }

    @Override // X.InterfaceC568420MAz
    public final Observable<List<DATA>> Y31() {
        Observable<List<DATA>> observable = (Observable<List<DATA>>) this.k.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    @Override // X.InterfaceC568420MAz
    public final void Z20() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new BaseMaterialSelectorViewModel$requestConfirm$1(this, null), 3, null);
    }

    public final List<DATA> dl1() {
        return fl1().ng();
    }

    public final InterfaceC546920LQh<DATA> el1() {
        return (InterfaceC546920LQh) this.c.getValue();
    }

    public final InterfaceC546890LQe<DATA> fl1() {
        return (InterfaceC546890LQe) this.d.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    @Override // X.InterfaceC568420MAz
    public final boolean HY0(DATA data) {
        return nl1(data);
    }

    @Override // X.InterfaceC568420MAz
    public final MediatorLiveData JO(InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        return C23624097j.LIZ(ll1(categoryType));
    }

    @Override // X.InterfaceC568420MAz
    public final boolean My(DATA data) {
        return ((ArrayList) this.b).contains(data);
    }

    @Override // X.InterfaceC568420MAz
    public final void Tu(InterfaceC546940LQj<DATA> validator) {
        Intrinsics.checkNotNullParameter(validator, "validator");
        ((ArrayList) this.n).add(validator);
    }

    @Override // X.InterfaceC568420MAz
    public final MaterialSelectedState dV0(DATA data) {
        return C546930LQi.LIZ(el1(), data);
    }

    @Override // X.InterfaceC568420MAz
    public final int mg(DATA data) {
        return fl1().mg(data);
    }

    @Override // X.InterfaceC568420MAz
    public final void wV(C546910LQg validator) {
        Intrinsics.checkNotNullParameter(validator, "validator");
        ((ArrayList) this.o).add(validator);
    }

    @Override // X.InterfaceC568420MAz
    public final void Ng(DATA data) {
        if (!el1().LIZIZ(data)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new BaseMaterialSelectorViewModel$cancel$1(this, data, null), 3, null);
    }

    @Override // X.InterfaceC568420MAz
    public final Flow<Integer> Uf1(List<? extends DATA> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        return FlowKt.onCompletion(FlowKt.flow(new BaseMaterialSelectorViewModel$cancelMultiple$1(list, this, arrayList, null)), new BaseMaterialSelectorViewModel$cancelMultiple$2(arrayList, this, null));
    }

    @Override // X.InterfaceC568420MAz
    public final Flow<Integer> aw(List<? extends DATA> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        return FlowKt.onCompletion(FlowKt.flow(new BaseMaterialSelectorViewModel$selectMultiple$1(list, this, arrayList, null)), new BaseMaterialSelectorViewModel$selectMultiple$2(this, arrayList, null));
    }

    @Override // X.InterfaceC568420MAz
    public final void kl(InterfaceC546900LQf<DATA> validator) {
        Intrinsics.checkNotNullParameter(validator, "validator");
        if (validator.LIZLLL()) {
            ((ArrayList) this.f7477m).add(validator);
        }
        validator.LIZJ();
        ((ArrayList) this.l).add(validator);
    }

    public final MutableLiveData<Boolean> ll1(InterfaceC546960LQl interfaceC546960LQl) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.j;
        Object mutableLiveData = linkedHashMap.get(interfaceC546960LQl);
        if (mutableLiveData == null) {
            mutableLiveData = new MutableLiveData();
            linkedHashMap.put(interfaceC546960LQl, mutableLiveData);
        }
        return (MutableLiveData) mutableLiveData;
    }

    @Override // X.InterfaceC568420MAz
    public final LiveData<List<DATA>> ps0(InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        return Transformations.map(this.i, new ALambdaS486S0200000_13((BaseMaterialSelectorViewModel) this, categoryType, (InterfaceC546960LQl) 15));
    }

    @Override // X.InterfaceC568420MAz
    public final void wY(DATA data) {
        if (dV0(data).isSelected()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new BaseMaterialSelectorViewModel$selectSingle$1(this, data, null), 3, null);
    }

    public final boolean nl1(DATA data) {
        int i = C546880LQd.LIZ[this.p.LIZ.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!((C547010LQq) this).nz0(data)) {
                return true;
            }
            return false;
        }
        return ((C547010LQq) this).nz0(data);
    }

    @Override // X.InterfaceC568420MAz
    public final boolean k31(DATA data) {
        if (!this.f7477m.isEmpty()) {
            return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new BaseMaterialSelectorViewModel$getSelectable$1(this, data, null), 1, null)).booleanValue();
        }
        if (((C547010LQq) this).nz0(data)) {
            Boolean value = ll1(BuiltInMaterialType.VIDEO).getValue();
            if (value == null || !value.booleanValue()) {
                return true;
            }
            return false;
        }
        Boolean value2 = ll1(BuiltInMaterialType.IMAGE).getValue();
        if (value2 == null || !value2.booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = CoroutineScopeKt.MainScope();
        this.b = new ArrayList();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 27));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 28));
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new LinkedHashMap();
        new LinkedHashMap();
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.k = publishSubjectCreate;
        this.l = new ArrayList();
        this.f7477m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new C0LQ3();
    }

    public MaterialSelectedState cl1(DATA data, MaterialSelectedState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        return currentState.toggle();
    }

    @Override // X.InterfaceC568420MAz
    public final void gs0(Object obj, Function1 onChecked) {
        Intrinsics.checkNotNullParameter(onChecked, "onChecked");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new BaseMaterialSelectorViewModel$preCheckValid$1(onChecked, this, obj, false, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ql1(Object obj, MaterialSelectedState materialSelectedState) {
        if (materialSelectedState.isSelected()) {
            el1().LIZLLL(obj);
        } else {
            el1().LIZJ(obj);
        }
    }

    public static boolean pl1(MutableLiveData mutableLiveData, boolean z) {
        boolean z2;
        T value = mutableLiveData.getValue();
        if (value == 0) {
            if (!z) {
                return false;
            }
        } else {
            if (value != 0 && !Intrinsics.areEqual(value, Boolean.valueOf(z))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (0 == 0 && !z2) {
                return false;
            }
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
        return true;
    }

    @Override // X.InterfaceC568420MAz
    public final void le1(DATA data, MaterialSelectedState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (cl1(data, currentState).isSelected()) {
            if (!el1().LIZ(data)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new BaseMaterialSelectorViewModel$select$1(this, data, null), 3, null);
            return;
        }
        Ng(data);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object kl1(java.util.List<? extends DATA> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$requestConfirmActual$1
            if (r0 == 0) goto L86
            r4 = r9
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$requestConfirmActual$1 r4 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$requestConfirmActual$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L86
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r0 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r3 = 1
            if (r1 == 0) goto L3b
            if (r1 != r3) goto L8c
            java.lang.Object r2 = r4.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r8 = r4.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r6 = r4.L$0
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel r6 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel) r6
            kotlin.ResultKt.throwOnFailure(r0)
        L2e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.List<X.0LQk<DATA>> r1 = r7.o
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L56
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L56
            r6 = r7
        L4e:
            io.reactivex.subjects.PublishSubject r0 = r6.k
            r0.onNext(r8)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r2 = r1.iterator()
            r6 = r7
        L5d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r1 = r2.next()
            X.0LQk r1 = (X.InterfaceC546950LQk) r1
            X.0LQe r0 = r6.fl1()
            r0.og()
            X.0LQe r0 = r6.fl1()
            r0.pg()
            r4.L$0 = r6
            r4.L$1 = r8
            r4.L$2 = r2
            r4.label = r3
            java.lang.Object r0 = r1.check(r8)
            if (r0 != r5) goto L2e
            return r5
        L86:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$requestConfirmActual$1 r4 = new com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$requestConfirmActual$1
            r4.<init>(r7, r9)
            goto L12
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel.kl1(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ml1(DATA r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectSingleActual$1
            if (r0 == 0) goto L96
            r5 = r10
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectSingleActual$1 r5 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectSingleActual$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L96
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r7 = 1
            r3 = 0
            if (r0 == 0) goto L33
            if (r0 == r7) goto L29
            if (r0 != r6) goto L9d
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r9 = r5.L$1
            java.lang.Object r1 = r5.L$0
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel r1 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L85
        L33:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0LQ3 r0 = r8.p
            X.0LQ4 r0 = r0.LIZJ
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L84
            java.util.List r0 = r8.dl1()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L82
            X.0LQe r1 = r8.fl1()
            r0 = 0
            java.lang.Object r2 = r1.LIZJ(r0)
        L53:
            java.util.List r1 = kotlin.collections.CollectionsKt.createListBuilder()
            if (r2 == 0) goto L61
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState.NON_SELECTED
            r8.ql1(r2, r0)
            r1.add(r2)
        L61:
            com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r0 = com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState.SELECTED
            r8.ql1(r9, r0)
            r1.add(r9)
            java.util.List r2 = kotlin.collections.CollectionsKt.build(r1)
            X.0LQe r1 = r8.fl1()
            r0 = -1
            r1.add(r0, r9)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r7
            java.lang.Object r0 = r8.Yk1(r2, r5)
            if (r0 != r4) goto L84
            return r4
        L82:
            r2 = r3
            goto L53
        L84:
            r1 = r8
        L85:
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r9)
            r5.L$0 = r3
            r5.L$1 = r3
            r5.label = r6
            java.lang.Object r0 = r1.kl1(r0, r5)
            if (r0 != r4) goto L26
            return r4
        L96:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectSingleActual$1 r5 = new com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$selectSingleActual$1
            r5.<init>(r8, r10)
            goto L12
        L9d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel.ml1(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:13:0x0039, B:33:0x0087], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:18:0x0042, B:32:0x0085], limit reached: 48 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0082 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(java.util.List<? extends DATA> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel.Yk1(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public List<DATA> al1(boolean z, DATA data, Function2<? super Pair<? extends DATA, Integer>, ? super Integer, Unit> addWithPosition) {
        Intrinsics.checkNotNullParameter(addWithPosition, "addWithPosition");
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(data);
            addWithPosition.invoke(TuplesKt.to(data, -1), -1);
        } else {
            Integer numValueOf = Integer.valueOf(fl1().mg(data));
            if (numValueOf.intValue() >= 0 && 1 != 0) {
                int iIntValue = numValueOf.intValue();
                arrayList.add(dl1().get(iIntValue));
                addWithPosition.invoke(null, Integer.valueOf(iIntValue));
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ol1(DATA r7, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$tryChangeSelectState$1
            if (r0 == 0) goto L5f
            r5 = r9
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$tryChangeSelectState$1 r5 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$tryChangeSelectState$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L3a
            if (r0 != r3) goto L65
            java.lang.Object r8 = r5.L$2
            java.lang.Object r7 = r5.L$1
            java.lang.Object r0 = r5.L$0
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel r0 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.util.List<DATA>, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState>> r1 = r0.g
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r7)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r8)
            r1.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r2 = r8.isSelected()
            kotlin.jvm.internal.ALambdaS950S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS950S0100000_13
            r0 = 2
            r1.<init>(r6, r0)
            java.util.List r0 = r6.al1(r2, r7, r1)
            r6.ql1(r7, r8)
            r5.L$0 = r6
            r5.L$1 = r7
            r5.L$2 = r8
            r5.label = r3
            java.lang.Object r0 = r6.Yk1(r0, r5)
            if (r0 != r4) goto L5d
            return r4
        L5d:
            r0 = r6
            goto L2a
        L5f:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$tryChangeSelectState$1 r5 = new com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$tryChangeSelectState$1
            r5.<init>(r6, r9)
            goto L12
        L65:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel.ol1(java.lang.Object, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC568420MAz
    public final void gY0(int i, int i2, boolean z, boolean z2) {
        List<DATA> listBl1;
        if (i >= 0 && i2 >= 0) {
            if (z) {
                this.e.setValue(CollectionsKt___CollectionsKt.toList(dl1()));
                List<DATA> listBl12 = bl1(i, i2);
                if (listBl12 != null) {
                    this.i.setValue(listBl12);
                    return;
                }
                return;
            }
            fl1().add(i2, fl1().LIZJ(i));
            this.e.setValue(CollectionsKt___CollectionsKt.toList(dl1()));
            if (!z2 || (listBl1 = bl1(i, i2)) == null) {
                return;
            }
            this.i.setValue(listBl1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object gl1(java.util.List<? extends X.InterfaceC546900LQf<DATA>> r11, DATA r12, boolean r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidates$1
            r4 = r10
            if (r0 == 0) goto L3e
            r9 = r14
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidates$1 r9 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidates$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r9.label = r2
        L13:
            java.lang.Object r3 = r9.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r0 = 1
            if (r1 == 0) goto L2e
            if (r1 != r0) goto L44
            kotlin.ResultKt.throwOnFailure(r3)
        L23:
            boolean[] r3 = (boolean[]) r3
            boolean r0 = kotlin.collections.ArraysKt.first(r3)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            r8 = 0
            r9.label = r0
            r7 = r13
            r6 = r12
            r5 = r11
            java.lang.Object r3 = r4.hl1(r5, r6, r7, r8, r9)
            if (r3 != r2) goto L23
            return r2
        L3e:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidates$1 r9 = new com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidates$1
            r9.<init>(r4, r14)
            goto L13
        L44:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel.gl1(java.util.List, java.lang.Object, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0092 -> B:11:0x003f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hl1(java.util.List<? extends X.InterfaceC546900LQf<DATA>> r16, DATA r17, boolean r18, boolean r19, kotlin.coroutines.Continuation<? super boolean[]> r20) {
        /*
            r15 = this;
            r7 = r16
            r4 = r20
            r9 = r17
            r13 = r18
            r3 = r19
            boolean r0 = r4 instanceof com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1
            if (r0 == 0) goto L95
            r14 = r4
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1 r14 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1) r14
            int r2 = r14.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L95
            int r2 = r2 - r1
            r14.label = r2
        L1c:
            java.lang.Object r8 = r14.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L55
            if (r0 != r4) goto La1
            boolean r3 = r14.Z$1
            boolean r13 = r14.Z$0
            java.lang.Object r7 = r14.L$3
            X.0LQf r7 = (X.InterfaceC546900LQf) r7
            java.lang.Object r2 = r14.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r9 = r14.L$1
            java.lang.Object r1 = r14.L$0
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel r1 = (com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel) r1
            kotlin.ResultKt.throwOnFailure(r8)
        L3f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 != 0) goto L5f
            if (r3 == 0) goto L9b
            boolean r0 = r7.LIZIZ()
            if (r0 == 0) goto L9b
            boolean[] r0 = new boolean[r5]
            r0 = {x00b0: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            return r0
        L55:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.util.Iterator r2 = r7.iterator()
            r1 = r15
        L5f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r8 = r2.next()
            X.0LQf r8 = (X.InterfaceC546900LQf) r8
            java.util.List r10 = r1.dl1()
            X.0LQe r0 = r1.fl1()
            java.util.List r11 = r0.og()
            X.0LQe r0 = r1.fl1()
            java.util.List r12 = r0.pg()
            r14.L$0 = r1
            r14.L$1 = r9
            r14.L$2 = r2
            r14.L$3 = r8
            r14.Z$0 = r13
            r14.Z$1 = r3
            r14.label = r4
            r7 = r8
            java.lang.Object r8 = r8.LJ(r9, r10, r11, r12, r13, r14)
            if (r8 != r6) goto L3f
            return r6
        L95:
            com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1 r14 = new com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1
            r14.<init>(r15, r4)
            goto L1c
        L9b:
            boolean[] r0 = new boolean[r5]
            r0 = {x00b6: FILL_ARRAY_DATA , data: [0, 1} // fill-array
            return r0
        La1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La9:
            boolean[] r0 = new boolean[r5]
            r0 = {x00bc: FILL_ARRAY_DATA , data: [1, 1} // fill-array
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel.hl1(java.util.List, java.lang.Object, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
