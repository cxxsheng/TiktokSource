package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC2274651Dts;
import X.C1G59;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C3160014h;
import X.C717750Rys;
import X.C717950RzC;
import X.C764020TrJ;
import X.C764100TrR;
import X.InterfaceC680210QfQ;
import X.InterfaceC717760Ryt;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniCommonEditGroupScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InfiniScenario b;
    public final CreationData c;
    public final InfiniComposer d;
    public final BussinessData e;
    public final Lazy f;
    public UIGroupLogicComponent<InfiniBusinessRootApi> g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.f.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.d != null) {
            vd0().LJIILLIIL(this.d, C2276561Dwx.LIZIZ(this.c));
            CreationReviewerExtKt.c0(this.d, this.c);
        } else {
            vd0().restore();
        }
        if (vd0().LJJIJLIJ().isEmpty()) {
            C1G59.LJI(C717950RzC.LIZIZ, "InfiniCommonEditGroupScene packs empty!");
            requireActivity().finish();
            return;
        }
        InterfaceC741680SwN interfaceC741680SwN = null;
        C717750Rys c717750Rys = null;
        Object obj = null;
        if (CreationModelRefactor.LIZ() || C3160014h.LIZ()) {
            final MutableLiveData mutableLiveData = new MutableLiveData();
            String targetPackUUID = this.c.getEditorData().getTargetPackUUID();
            if (targetPackUUID != null) {
                Iterator<T> it = vd0().LJJIJLIJ().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (TextUtils.equals(targetPackUUID, ((InterfaceC741680SwN) next).getData().getUuid())) {
                        obj = next;
                        break;
                    }
                }
                interfaceC741680SwN = (InterfaceC741680SwN) obj;
            }
            C764100TrR c764100TrR = new C764100TrR();
            new C764020TrJ(mutableLiveData, new ALambdaS848S0100000_17(interfaceC741680SwN, 488), new ALambdaS901S0100000_17(interfaceC741680SwN, 419)).LIZ(c764100TrR);
            c717750Rys = new C717750Rys(c764100TrR, new InterfaceC717760Ryt() { // from class: com.ss.android.ugc.aweme.tools.infini.core.InfiniCommonEditGroupScene$buildCreationModelManager$packFlowBuilder$1
                @Override // X.InterfaceC717760Ryt
                public final C764100TrR build(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    C764100TrR c764100TrR2 = new C764100TrR();
                    for (InterfaceC741680SwN interfaceC741680SwN2 : this.LIZ.vd0().LJJIJLIJ()) {
                        if (Intrinsics.areEqual(interfaceC741680SwN2.getData().getUuid(), key)) {
                            new C764020TrJ(mutableLiveData, new ALambdaS848S0100000_17(interfaceC741680SwN2, 489), new ALambdaS901S0100000_17(interfaceC741680SwN2, 420)).LIZ(c764100TrR2);
                            return c764100TrR2;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            });
        }
        C2274291DtI.LIZIZ(this, false, new ALambdaS490S0200000_17(c717750Rys, this, 196), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS490S0200000_17(this, c717750Rys, 205));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e17, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public InfiniCommonEditGroupScene(ObjectContainer diContainer, InfiniScenario scenario, CreationData creationData, InfiniComposer infiniComposer, BussinessData bussinessData) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = diContainer;
        this.b = scenario;
        this.c = creationData;
        this.d = infiniComposer;
        this.e = bussinessData;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 490));
    }
}
