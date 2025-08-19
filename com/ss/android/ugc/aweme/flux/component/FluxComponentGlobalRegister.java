package com.ss.android.ugc.aweme.flux.component;

import X.C1240920iHv;
import X.C773950UHm;
import X.C789010UqW;
import X.C791750Uuw;
import android.os.Build;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.flux.register.DefaultFluxComponentTargetRegister;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FluxComponentGlobalRegister {
    public static final /* synthetic */ int LIZ = 0;

    public static Set LIZ(C791750Uuw c791750Uuw) {
        if (c791750Uuw == null) {
            return SetsKt__SetsKt.emptySet();
        }
        Set services = ServiceManager.get().getServices(IFluxComponentTargetRegister.class);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        while (it.hasNext()) {
            ((IFluxComponentTargetRegister) it.next()).LIZJ();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
        }
        DefaultFluxComponentTargetRegister defaultFluxComponentTargetRegister = new DefaultFluxComponentTargetRegister();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_flux_component_IFluxComponentSceneRegister = MonsterSingleTon.com_ss_android_ugc_aweme_flux_component_IFluxComponentSceneRegister(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_flux_component_IFluxComponentSceneRegister, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_flux_component_IFluxComponentSceneRegister) {
            IFluxComponentSceneRegister iFluxComponentSceneRegister = (IFluxComponentSceneRegister) obj;
            int i = C773950UHm.LIZ[defaultFluxComponentTargetRegister.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (iFluxComponentSceneRegister.LIZLLL(c791750Uuw) && iFluxComponentSceneRegister.LIZIZ() == SceneType.FORCE) {
                    arrayList.add(obj);
                }
            } else if (iFluxComponentSceneRegister.LIZLLL(c791750Uuw)) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<IFluxComponentRegister> setLIZ = defaultFluxComponentTargetRegister.LIZ();
        linkedHashSet.addAll(setLIZ);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Set<IFluxComponentRegister> setLIZJ = ((IFluxComponentSceneRegister) it2.next()).LIZJ();
            if (setLIZJ == null) {
                setLIZJ = SetsKt__SetsKt.emptySet();
            }
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet2, setLIZJ);
        }
        linkedHashSet.addAll(linkedHashSet2);
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Set<FluxComponentId> setLJ = ((IFluxComponentSceneRegister) it3.next()).LJ();
            if (setLJ == null) {
                setLJ = SetsKt__SetsKt.emptySet();
            }
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet3, setLJ);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            linkedHashSet.removeIf(new C789010UqW(new ALambdaS903S0100000_19(linkedHashSet3, (Set<? extends FluxComponentId>) 468)));
        } else {
            Iterator it4 = linkedHashSet.iterator();
            while (it4.hasNext()) {
                if (linkedHashSet3.contains(((IFluxComponentRegister) it4.next()).id())) {
                    it4.remove();
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Set<FluxComponentId> setLIZ2 = ((IFluxComponentSceneRegister) it5.next()).LIZ();
            if (setLIZ2 != null && (!setLIZ2.isEmpty())) {
                CollectionsKt__MutableCollectionsKt.retainAll(linkedHashSet, new ALambdaS903S0100000_19(setLIZ2, (Set<? extends FluxComponentId>) 467));
            }
        }
        if (setLIZ.isEmpty()) {
            C1240920iHv.LIZJ("FluxComponentGlobalRegister.targetRegisters is empty", MapsKt__MapsKt.mapOf(TuplesKt.to("target_server", defaultFluxComponentTargetRegister.getClass().getSimpleName()), TuplesKt.to("enter_from", c791750Uuw.LIZLLL)));
        }
        StringBuilder sb = new StringBuilder("FluxComponentGlobalRegister.register, targetServer = ");
        sb.append(defaultFluxComponentTargetRegister.getClass().getSimpleName());
        sb.append(", targetRegister size = ");
        sb.append(setLIZ.size());
        sb.append(", sceneServer = ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            arrayList2.add(it6.next().getClass().getSimpleName());
        }
        sb.append(arrayList2);
        sb.append(", result size = ");
        sb.append(linkedHashSet.size());
        C1240920iHv.LJ(sb.toString());
        return linkedHashSet;
    }
}
