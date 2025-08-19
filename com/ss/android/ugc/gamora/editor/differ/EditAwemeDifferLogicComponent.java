package com.ss.android.ugc.gamora.editor.differ;

import X.C0R3L;
import X.C0R3M;
import X.C0S1H;
import X.C0S3S;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import Y.AComparatorS70S0000000_17;
import android.view.MotionEvent;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.differ.Scenario;
import com.ss.android.ugc.aweme.shortvideo.edit.interfaces.ActivityEvent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditAwemeDifferLogicComponent extends LogicComponent<C0S3S> implements C0S3S, C0R3L, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public boolean b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final Map<Scenario, NLEModel> g;
    public final Map<Scenario, List<BaseSticker>> h;
    public final EditAwemeDifferLogicComponent i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0R3M) this.e.getValue(this, j[2])).qc0(ActivityEvent.DISPATCH_TOUCH_EVENT, this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditAwemeDifferLogicComponent.class, "previewComponent", "getPreviewComponent()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditAwemeDifferLogicComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditAwemeDifferLogicComponent.class, "editActivityEventApiComponent", "getEditActivityEventApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/interfaces/EditActivityEventApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditAwemeDifferLogicComponent.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.C0S3S
    public final boolean TV(Scenario scenario) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        return s0(scenario);
    }

    @Override // X.C0S3S
    public final void qU0(Scenario scenario) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        pD0(scenario);
        t0(scenario);
    }

    public EditAwemeDifferLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZ(diContainer, AwemeEditPreviewComponent.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, C0R3M.class);
        this.f = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = this;
    }

    @Override // X.C0R3L
    public void onDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.b) {
            qU0(Scenario.INIT);
            this.b = true;
            ((C0R3M) this.e.getValue(this, j[2])).u50(ActivityEvent.DISPATCH_TOUCH_EVENT, this);
        }
    }

    @Override // X.C0S3S
    public final void pD0(Scenario scenario) {
        NLEModel nLEModelLJLLLLLL;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Map<Scenario, NLEModel> map = this.g;
        C0S1H value = ((EditPreviewComponent) this.c.getValue(this, j[0])).N0().getValue();
        if (value != null) {
            nLEModelLJLLLLLL = value.LJLLLLLL();
        } else {
            nLEModelLJLLLLLL = null;
        }
        map.put(scenario, nLEModelLJLLLLLL);
    }

    public final boolean s0(Scenario scenario) {
        NLENode nLENodeLJLLLLLL = (NLENode) ((LinkedHashMap) this.g).get(scenario);
        boolean z = false;
        NLEModel nLEModelLJLLLLLL = null;
        if (nLENodeLJLLLLLL == null) {
            C0S1H value = ((EditPreviewComponent) this.c.getValue(this, j[0])).N0().getValue();
            if (value != null) {
                nLENodeLJLLLLLL = value.LJLLLLLL();
            } else {
                nLENodeLJLLLLLL = null;
            }
        }
        C0S1H value2 = ((EditPreviewComponent) this.c.getValue(this, j[0])).N0().getValue();
        if (value2 != null) {
            nLEModelLJLLLLLL = value2.LJLLLLLL();
        }
        if (nLENodeLJLLLLLL != null && nLENodeLJLLLLLL.unorderEquals(nLEModelLJLLLLLL, false)) {
            z = true;
        }
        boolean z2 = !z;
        CreativeMonitorExperiment.LJII("nle_compare", new ALambdaS87S0110000_17(this, z2, 26));
        return z2;
    }

    public final void t0(Scenario scenario) {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Map<Scenario, List<BaseSticker>> map = this.h;
        ArrayList arrayList = new ArrayList();
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue(this, j[1]);
        if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            Iterator<T> it = listLJLLI.iterator();
            while (it.hasNext()) {
                Object objClone = ((BaseSticker) it.next()).clone();
                if ((objClone instanceof BaseSticker) && objClone != null) {
                    arrayList.add(objClone);
                }
            }
        }
        map.put(scenario, arrayList);
    }

    @Override // X.C0S3S
    public final boolean LN0(Scenario scenario) {
        List listSortedWith;
        boolean z;
        boolean z2;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        List mutableList;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        boolean zS0 = s0(scenario);
        if (((LinkedHashMap) this.h).get(scenario) == null) {
            t0(scenario);
        }
        List list = (List) ((LinkedHashMap) this.h).get(scenario);
        List listSortedWith2 = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((BaseSticker) obj).LJJJJL()) {
                    arrayList.add(obj);
                }
            }
            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(27));
        } else {
            listSortedWith = null;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue(this, j[1]);
        if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJLLI)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : mutableList) {
                if (!((BaseSticker) obj2).LJJJJL()) {
                    arrayList2.add(obj2);
                }
            }
            listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS70S0000000_17(28));
        }
        if (listSortedWith != null && listSortedWith2 != null) {
            if (listSortedWith.size() == listSortedWith2.size()) {
                int i = 0;
                for (Object obj3 : listSortedWith) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(listSortedWith2, i), obj3)) {
                        i = i2;
                    }
                }
                z = false;
            }
            z = true;
            break;
        }
        z = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAwemeEdited = ");
        if (!zS0 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb.append(z2);
        sb.append(", nleChanged = ");
        sb.append(zS0);
        sb.append(", nleIndependentsStickerChanged = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (zS0 || z) {
            return true;
        }
        return false;
    }
}
