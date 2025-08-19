package com.ss.android.ugc.aweme.im.picker.rips.service;

import X.AbstractC549530La8;
import X.C0LQP;
import X.C0LU6;
import X.C0LU9;
import X.C0LUB;
import X.C0LUE;
import X.C0MQ6;
import X.C0MQ7;
import X.C0MQ9;
import X.C0MQA;
import X.C0MQC;
import X.C1841180xu5;
import X.C1842120xvb;
import X.C376110Ei6;
import X.InterfaceC1728110uxi;
import X.InterfaceC1841320xuJ;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.PayloadType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class PickerCellStateServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final C1841180xu5 c;
    public final ReadOnlyProperty d;
    public final List<C1842120xvb> e;
    public final List<String> f;
    public final Map<String, C1842120xvb> g;
    public final MutableLiveData<Map<String, C0MQ9>> h;
    public PickerRepository i;
    public PickerRepository j;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerCellStateServiceLogic.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        PickerRepository pickerRepository = this.i;
        if (pickerRepository != null) {
            pickerRepository.LJ();
        }
        PickerRepository pickerRepository2 = this.j;
        if (pickerRepository2 != null) {
            pickerRepository2.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        PickerRepository pickerRepositoryLJIILLIIL = LJIILLIIL(this.c.LIZ.LIZJ);
        this.i = pickerRepositoryLJIILLIIL;
        LJIJI(pickerRepositoryLJIILLIIL, ChangeType.CHECK_STATE);
        PickerRepository pickerRepositoryLJIILLIIL2 = LJIILLIIL(this.c.LIZ.LIZLLL);
        this.j = pickerRepositoryLJIILLIIL2;
        LJIJI(pickerRepositoryLJIILLIIL2, ChangeType.ENABLE_STATE);
    }

    public final boolean LJIJ(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        for (C1842120xvb c1842120xvb : this.e) {
            if (Intrinsics.areEqual(c1842120xvb.LIZ, modelId)) {
                if (c1842120xvb != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerCellStateServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.d = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new LinkedHashMap();
        this.h = new MutableLiveData<>();
    }

    public static PickerRepository LJIILLIIL(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0MQ7 c0mq7 = (C0MQ7) obj;
            final C0MQC<DataType> c0mqc = c0mq7.LIZ;
            C0LU6<DataType> c0lu6 = new C0LU6<DataType>(c0mqc) { // from class: X.0MQ8
                public final C0MQC<DataType> LIZ;

                @Override // X.C0LU6
                public final Unit LIZIZ() {
                    return Unit.INSTANCE;
                }

                @Override // X.C0LU6
                public final Unit LIZJ() {
                    return Unit.INSTANCE;
                }

                @Override // X.C0LU6
                public final void onInit() {
                    this.LIZ.onInit();
                }

                @Override // X.C0LU6
                public final void onRelease() {
                    this.LIZ.onRelease();
                }

                {
                    Intrinsics.checkNotNullParameter(c0mqc, "injectSource");
                    this.LIZ = c0mqc;
                }

                @Override // X.C0LU6
                public final Object LIZLLL(List list2, Continuation continuation) {
                    return Unit.INSTANCE;
                }

                @Override // X.C0LU6
                public final Object LJ(String str, List<? extends DataType> list2, Continuation<? super C0LUF<DataType>> continuation) throws Exception {
                    C0MQB.LIZIZ();
                    throw null;
                }

                @Override // X.C0LU6
                public final Object LJFF(int i3, long j, Continuation continuation) {
                    return this.LIZ.LIZ();
                }

                @Override // X.C0LU6
                public final Object LIZ(int i3, String str, long j, Continuation continuation) throws Exception {
                    C0MQB.LIZ();
                    throw null;
                }
            };
            C0LU9 c0lu9 = c0mq7.LIZIZ;
            if (!(c0lu9 instanceof C0LU9)) {
                c0lu9 = null;
            }
            C0LUE c0lue = c0mq7.LIZJ;
            if (!(c0lue instanceof C0LUE)) {
                c0lue = null;
            }
            C0LUB<DataType, C1842120xvb> c0lub = c0mq7.LIZLLL;
            Intrinsics.checkNotNull(c0lub, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.data.processor.IPickerDataConverter<kotlin.Any, com.ss.android.ugc.aweme.im.picker.PickerListUIModel>");
            arrayList.add(new SegmentRepository(c0lu6, c0lu9, c0lue, c0lub, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, false, i));
            i = i2;
        }
        PickerRepository pickerRepository = new PickerRepository(arrayList);
        pickerRepository.LIZIZ();
        return pickerRepository;
    }

    public final void LJIJJ(C1842120xvb c1842120xvb) {
        String strLJIILIIL;
        c1842120xvb.LJ = LJIJ(c1842120xvb.LIZ);
        c1842120xvb.LJFF = !((ArrayList) this.f).contains(c1842120xvb.LIZ);
        if (this.c.LJIIIIZZ.LIZIZ instanceof AbstractC549530La8) {
            C1842120xvb c1842120xvb2 = (C1842120xvb) ((LinkedHashMap) this.g).get(c1842120xvb.LIZ);
            if (c1842120xvb2 == null || (strLJIILIIL = c1842120xvb2.LJI) == null) {
                strLJIILIIL = ((AbstractC549530La8) this.c.LJIIIIZZ.LIZIZ).LJIILIIL(c1842120xvb);
            }
            c1842120xvb.LJI = strLJIILIIL;
        }
    }

    public final void LJIIZILJ(List<C0MQ6> list) {
        int i;
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder(list.size());
        for (C0MQ6 c0mq6 : list) {
            ArrayList arrayList = new ArrayList();
            ChangeType changeType = c0mq6.LIZJ;
            if (changeType == null) {
                i = -1;
            } else {
                i = C0LQP.LIZ[changeType.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("uiModelUpdateNotifier changeType not support ");
                        sb.append(c0mq6.LIZJ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    } else {
                        C1842120xvb c1842120xvb = c0mq6.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateItemChange ");
                        sb2.append(c0mq6.LIZIZ);
                        StringBuilderCache.release(sb2);
                        this.g.put(c1842120xvb.LIZ, c1842120xvb);
                        arrayList.add(PayloadType.BUTTON_STATE);
                    }
                } else {
                    C1842120xvb c1842120xvb2 = c0mq6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateItemChange ");
                    sb3.append(c0mq6.LIZIZ);
                    StringBuilderCache.release(sb3);
                    boolean zContains = ((ArrayList) this.f).contains(c1842120xvb2.LIZ);
                    if (zContains != c1842120xvb2.LJFF) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.PICKER;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("changeCheck error isEnable = ");
                        sb4.append(zContains);
                        sb4.append("  data.checked = ");
                        sb4.append(c1842120xvb2.LJFF);
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb4));
                    }
                    c1842120xvb2.LJFF = !zContains;
                    if (zContains) {
                        ((ArrayList) this.f).remove(c1842120xvb2.LIZ);
                    } else {
                        ((ArrayList) this.f).add(c1842120xvb2.LIZ);
                    }
                    this.g.put(c1842120xvb2.LIZ, c1842120xvb2);
                    arrayList.add(PayloadType.IS_ENABLE);
                }
            } else {
                C1842120xvb model = c0mq6.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("updateItemChange ");
                sb5.append(c0mq6.LIZIZ);
                String from = StringBuilderCache.release(sb5);
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(from, "from");
                boolean zLJIJ = LJIJ(model.LIZ);
                if (zLJIJ != model.LJ) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.PICKER;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("changeCheck error isSelected = ");
                    sb6.append(zLJIJ);
                    sb6.append("  data.checked = ");
                    sb6.append(model.LJ);
                    sb6.append(" from=");
                    sb6.append(from);
                    IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb6));
                }
                model.LJ = !zLJIJ;
                if (zLJIJ) {
                    C0MQA.LIZ(this.e, new ALambdaS897S0100000_13(model, 489));
                } else {
                    ((ArrayList) this.e).add(model);
                }
                this.g.put(model.LIZ, model);
                arrayList.add(PayloadType.CHECKBOX);
            }
            C1842120xvb c1842120xvb3 = c0mq6.LIZ;
            mapCreateMapBuilder.put(c1842120xvb3.LIZ, new C0MQ9(c1842120xvb3, arrayList));
        }
        Map<String, C0MQ9> mapBuild = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        if (!mapBuild.isEmpty()) {
            this.h.postValue(mapBuild);
            IMModuleTag iMModuleTag4 = IMModuleTag.PICKER;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("notifySelectedDataListChanged size ");
            sb7.append(((ArrayList) this.e).size());
            sb7.append(' ');
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb7), null);
            InterfaceC1841320xuJ interfaceC1841320xuJ = this.c.LIZIZ;
            if (interfaceC1841320xuJ != null) {
                interfaceC1841320xuJ.LJFF(CollectionsKt___CollectionsKt.toList(this.e));
            }
        }
    }

    public final void LJIJI(PickerRepository pickerRepository, ChangeType changeType) {
        if (pickerRepository == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C376110Ei6(CoroutineExceptionHandler.Key)), null, new PickerCellStateServiceLogic$loadDefaultData$1(pickerRepository, changeType, this, null), 2, null);
    }
}
