package com.ss.android.ugc.aweme.im.picker.rips.list;

import X.C0FDV;
import X.C0FDX;
import X.C0LUK;
import X.C0MQ6;
import X.C0MQM;
import X.C0MQN;
import X.C0MQP;
import X.C0MQQ;
import X.C0MQR;
import X.C0MR7;
import X.C1841180xu5;
import X.C1842120xvb;
import X.C2288308r8;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerCellStateServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public abstract class BasePickerListLogic extends BasicRipsLogic<C0MQQ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int PAGE_SIZE;
    public C0MR7 adapter;
    public final MutableSharedFlow<C0FDV> contactLoadResult;
    public final Map<String, C0MQN> listSectionMap;
    public final C1841180xu5 params;
    public final ReadOnlyProperty stateServiceLogic$delegate;
    public List<C1842120xvb> uiModelDataList;

    public abstract boolean isCurrentPage();

    public final C0MR7 getAdapter() {
        return this.adapter;
    }

    public final MutableSharedFlow<C0FDV> getContactLoadResult() {
        return this.contactLoadResult;
    }

    public final Map<String, C0MQN> getListSectionMap() {
        return this.listSectionMap;
    }

    public final int getPAGE_SIZE() {
        return this.PAGE_SIZE;
    }

    public final C1841180xu5 getParams() {
        return this.params;
    }

    public final List<C1842120xvb> getUiModelDataList() {
        return this.uiModelDataList;
    }

    public final PickerCellStateServiceLogic getStateServiceLogic() {
        return (PickerCellStateServiceLogic) this.stateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BasePickerListLogic.class, "stateServiceLogic", "getStateServiceLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerCellStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void observerContactLoadResult() {
        CommonExtKt.LIZ(this.contactLoadResult, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2431771(null));
    }

    public final void observeHeadChange() {
        MutableSharedFlow<C0MQM> mutableSharedFlowLJFF;
        C0MQR c0mqr = this.params.LJIIIIZZ.LIZJ;
        if (c0mqr != null && (mutableSharedFlowLJFF = c0mqr.LJFF()) != null) {
            CommonExtKt.LIZ(mutableSharedFlowLJFF, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AnonymousClass1(null));
        }
    }

    public final void observeItemListChange() {
        getStateServiceLogic().h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288308r8(new ALambdaS897S0100000_13(this, 481)));
    }

    public final void setAdapter(C0MR7 c0mr7) {
        this.adapter = c0mr7;
    }

    public final void setUiModelDataList(List<C1842120xvb> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.uiModelDataList = list;
    }

    public final C0MQN getHeadInfo(String headId) {
        Intrinsics.checkNotNullParameter(headId, "headId");
        C0MQN c0mqn = this.listSectionMap.get(headId);
        if (c0mqn == null) {
            return new C0MQN(headId, (String) null, (C0MQP) null, 14);
        }
        return c0mqn;
    }

    public final boolean isSectionSelectedAll$contactselect_impl_release(String headId) {
        C0MQN c0mqn;
        Intrinsics.checkNotNullParameter(headId, "headId");
        if (!this.listSectionMap.containsKey(headId) || (c0mqn = this.listSectionMap.get(headId)) == null || !c0mqn.LIZJ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePickerListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.params = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.contactLoadResult = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this.uiModelDataList = new ArrayList();
        this.listSectionMap = new LinkedHashMap();
        this.stateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, PickerCellStateServiceLogic.class, null);
        this.PAGE_SIZE = 20;
    }

    public final void updateListSectionMap(List<C1842120xvb> list) {
        Map<String, C0MQN> mapLJ;
        if (this.params.LJIIIIZZ.LIZJ == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            mapLJ = null;
            if (!it.hasNext()) {
                break;
            }
            C1842120xvb c1842120xvb = (C1842120xvb) it.next();
            if (this.listSectionMap.get(c1842120xvb.LIZIZ) == null) {
                this.listSectionMap.put(c1842120xvb.LIZIZ, new C0MQN(c1842120xvb.LIZIZ, (String) null, (C0MQP) null, 14));
            }
        }
        C0MQR c0mqr = this.params.LJIIIIZZ.LIZJ;
        if (c0mqr != null) {
            mapLJ = c0mqr.LJ(this.uiModelDataList);
        }
        Iterator<Map.Entry<String, C0MQN>> it2 = this.listSectionMap.entrySet().iterator();
        while (it2.hasNext()) {
            updateSectionData(it2.next().getValue(), mapLJ);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic$observeHeadChange$1", f = "BasePickerListLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic$observeHeadChange$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C0MQM, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = BasePickerListLogic.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C0MQM c0mqm, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c0mqm, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0MQM c0mqm = (C0MQM) this.L$0;
                IMModuleTag iMModuleTag = IMModuleTag.PICKER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeHeadChange collect from ");
                sb.append(c0mqm.LIZJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (!BasePickerListLogic.this.isCurrentPage()) {
                    return Unit.INSTANCE;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("observeHeadChange collect from ");
                sb2.append(c0mqm.LIZJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                ArrayList arrayList = new ArrayList();
                List<C1842120xvb> uiModelDataList = BasePickerListLogic.this.getUiModelDataList();
                BasePickerListLogic basePickerListLogic = BasePickerListLogic.this;
                for (C1842120xvb c1842120xvb : uiModelDataList) {
                    if (c1842120xvb.LJFF && Intrinsics.areEqual(c1842120xvb.LIZIZ, c0mqm.LIZ.LIZ)) {
                        boolean z2 = c0mqm.LIZ.LIZJ;
                        if (c1842120xvb.LJ && basePickerListLogic.getStateServiceLogic().LJIJ(c1842120xvb.LIZ)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z2 != z) {
                            arrayList.add(new C0MQ6(c1842120xvb, "observeHeadChange", ChangeType.CHECK_STATE));
                        }
                    }
                }
                PickerCellStateServiceLogic stateServiceLogic = BasePickerListLogic.this.getStateServiceLogic();
                stateServiceLogic.getClass();
                stateServiceLogic.LJIIZILJ(arrayList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic$observerContactLoadResult$1", f = "BasePickerListLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic$observerContactLoadResult$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431771 extends SuspendLambda implements Function2<C0FDV, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public C2431771(Continuation<? super C2431771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2431771 c2431771 = BasePickerListLogic.this.new C2431771(continuation);
            c2431771.L$0 = obj;
            return c2431771;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C0FDV c0fdv, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c0fdv, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DataLoadStatus dataLoadStatus;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0FDV c0fdv = (C0FDV) this.L$0;
                IMModuleTag iMModuleTag = IMModuleTag.PICKER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" onContactLoadResult: ");
                sb.append(c0fdv);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (c0fdv instanceof C0LUK) {
                    C0LUK c0luk = (C0LUK) c0fdv;
                    if (c0luk.LIZIZ) {
                        BasePickerListLogic.this.getUiModelDataList().addAll(c0luk.LIZLLL);
                        dataLoadStatus = DataLoadStatus.LOAD_MORE_FINISH;
                    } else {
                        BasePickerListLogic.this.setUiModelDataList(new ArrayList());
                        BasePickerListLogic.this.getListSectionMap().clear();
                        BasePickerListLogic.this.getUiModelDataList().addAll(c0luk.LIZLLL);
                        dataLoadStatus = DataLoadStatus.LOAD_FIRST_PAGE_FINISH;
                    }
                    PickerCellStateServiceLogic stateServiceLogic = BasePickerListLogic.this.getStateServiceLogic();
                    List<C1842120xvb> uiModelDataList = BasePickerListLogic.this.getUiModelDataList();
                    stateServiceLogic.getClass();
                    Intrinsics.checkNotNullParameter(uiModelDataList, "uiModelDataList");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateUIState List from ");
                    sb2.append("observerContactLoadResult");
                    sb2.append(' ');
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    Iterator<T> it = uiModelDataList.iterator();
                    while (it.hasNext()) {
                        stateServiceLogic.LJIJJ((C1842120xvb) it.next());
                    }
                    BasePickerListLogic basePickerListLogic = BasePickerListLogic.this;
                    basePickerListLogic.updateListSectionMap(basePickerListLogic.getUiModelDataList());
                    if (!c0luk.LJ) {
                        BasePickerListLogic.this.getParams().LJIIIIZZ.getClass();
                    }
                    BasePickerListLogic basePickerListLogic2 = BasePickerListLogic.this;
                    basePickerListLogic2.setState(new ALambdaS236S0300000_13(c0fdv, basePickerListLogic2, dataLoadStatus, 22));
                } else if (c0fdv instanceof C0FDX) {
                    if (((C0FDX) c0fdv).LIZJ) {
                        BasePickerListLogic.this.setState(new ALambdaS897S0100000_13(c0fdv, 482));
                    } else {
                        BasePickerListLogic.this.setState(new ALambdaS897S0100000_13(c0fdv, 483));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void updateSectionData(C0MQN c0mqn, Map<String, C0MQN> map) {
        String str;
        C0MQP c0mqp;
        C0MQN c0mqn2;
        C0MQN c0mqn3;
        if (c0mqn == null) {
            return;
        }
        String str2 = c0mqn.LIZ;
        if (map != null && (c0mqn3 = map.get(str2)) != null) {
            str = c0mqn3.LIZIZ;
        } else {
            str = null;
        }
        c0mqn.LIZIZ = str;
        boolean z = false;
        if (map == null || (c0mqn2 = map.get(str2)) == null || (c0mqp = c0mqn2.LIZLLL) == null) {
            c0mqp = new C0MQP(false);
        }
        c0mqn.LIZLLL = c0mqp;
        List<C1842120xvb> list = this.uiModelDataList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1842120xvb c1842120xvb = (C1842120xvb) it.next();
                if (Intrinsics.areEqual(c1842120xvb.LIZIZ, str2) && !c1842120xvb.LJ) {
                    z = true;
                    break;
                }
            }
        }
        IMLog2.LJIIJ(IMModuleTag.PICKER, "PickerListLogic updateSectionData headId = " + str2 + " hasNotSelect = " + z, null);
        c0mqn.LIZJ = z ^ true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void updateSectionData$default(BasePickerListLogic basePickerListLogic, C0MQN c0mqn, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                C0MQR c0mqr = basePickerListLogic.params.LJIIIIZZ.LIZJ;
                if (c0mqr != null) {
                    map = c0mqr.LJ(basePickerListLogic.uiModelDataList);
                } else {
                    map = null;
                }
            }
            basePickerListLogic.updateSectionData(c0mqn, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSectionData");
    }
}
