package com.ss.android.mannor_core;

import X.C190B;
import X.C21502618yj;
import X.C21505918zG;
import X.InterfaceC21505218z9;
import X.InterfaceC215114190j;
import X.InterfaceC215144191n;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS44S1200000_44;
import Y.ARunnableS54S1100000_44;
import android.view.View;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_core.manager.MannorManager;
import com.ss.android.mannor_core.utils.MannorConfigUtils;
import com.ss.android.mannor_data.model.ComponentRelation;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MannorCore implements InterfaceC21505218z9 {
    public C190B mannorConfig;

    @Override // X.InterfaceC21505218z9
    public C190B getConfig() {
        return this.mannorConfig;
    }

    @Override // X.InterfaceC21505218z9
    public InterfaceC215144191n getComponentRelationManager(final C21505918zG mannorPackage) {
        Intrinsics.checkNotNullParameter(mannorPackage, "mannorPackage");
        return new InterfaceC215144191n(mannorPackage) { // from class: X.18zI
            public C21505918zG LIZ;
            public final C21505818zF LIZIZ;

            @Override // X.InterfaceC215144191n
            public final void release() {
                this.LIZIZ.LIZ();
                C21505918zG c21505918zG = this.LIZ;
                if (c21505918zG != null) {
                    c21505918zG.LIZ = null;
                    c21505918zG.LIZIZ = null;
                    c21505918zG.LIZJ = null;
                    c21505918zG.LIZLLL = null;
                    c21505918zG.LJ = null;
                    c21505918zG.LJFF = null;
                    c21505918zG.LJI = null;
                    c21505918zG.LJII = null;
                    c21505918zG.LJIIIIZZ = null;
                    c21505918zG.LJIIIZ = null;
                    c21505918zG.LJIIJ = null;
                    c21505918zG.LJIIJJI = null;
                    c21505918zG.LJIILIIL = null;
                }
                this.LIZ = null;
            }

            {
                this.LIZ = mannorPackage;
                C21505818zF c21505818zF = new C21505818zF();
                this.LIZIZ = c21505818zF;
                c21505818zF.LJI(this.LIZ);
                C21510218zx c21510218zx = c21505818zF.LJIILL;
                c21510218zx.LIZ.putAll(C21495918xe.LIZ());
                c21510218zx.LIZIZ.LIZJ(C21505818zF.class, c21505818zF);
                c21510218zx.LIZIZ.LIZJ(ILokiBus.class, c21505818zF.LJIIL);
            }

            @Override // X.InterfaceC215144191n
            public final void LIZ(String componentId) throws JSONException {
                C21505818zF c21505818zF;
                ComponentRelation componentRelation;
                ComponentRelation.ContainerInfo show2hideContainers;
                Integer numValueOf;
                List<String> listEmptyList;
                View viewZ1;
                List<String> listEmptyList2;
                View viewZ12;
                List<String> listEmptyList3;
                View viewZ13;
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                C21506218zJ c21506218zJ = new C21506218zJ();
                c21506218zJ.LIZ(this.LIZIZ.LJIILL.LIZIZ);
                MannorContextProviderFactory mannorContextProviderFactory = c21506218zJ.LIZ;
                List<String> nameList = null;
                if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (componentRelation = (ComponentRelation) ((LinkedHashMap) c21505818zF.LJII).get(componentId)) != null && (show2hideContainers = componentRelation.getShow2hideContainers()) != null && (numValueOf = Integer.valueOf(show2hideContainers.getAnimationType())) != null) {
                    int iIntValue = numValueOf.intValue();
                    C21506318zK c21506318zK = new C21506318zK();
                    c21506318zK.LIZ(c21505818zF.LJIILL.LIZIZ);
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue == 4) {
                                JSONObject jSONObject = new JSONObject();
                                ComponentRelation.ContainerInfo show2hideContainers2 = componentRelation.getShow2hideContainers();
                                if (show2hideContainers2 == null || (listEmptyList3 = show2hideContainers2.getNameList()) == null) {
                                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList3)).put("animation", "alpha_out");
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_…put(ANIMATION, ALPHA_OUT)");
                                c21506318zK.LIZJ(jSONObjectPut);
                                ComponentRelation.ContainerInfo show2hideContainers3 = componentRelation.getShow2hideContainers();
                                if (show2hideContainers3 != null) {
                                    nameList = show2hideContainers3.getNameList();
                                }
                                C21506218zJ.LIZJ(nameList);
                                InterfaceC21508618zh interfaceC21508618zh = c21505818zF.LJIIJJI;
                                if (interfaceC21508618zh != null && (viewZ13 = interfaceC21508618zh.z1(componentId)) != null) {
                                    TimonTransmit.android_view_View_postDelayed(viewZ13, new ARunnableS44S1200000_44(c21506318zK, c21505818zF, componentId, 2), 290L);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        ComponentRelation.ContainerInfo show2hideContainers4 = componentRelation.getShow2hideContainers();
                        if (show2hideContainers4 == null || (listEmptyList2 = show2hideContainers4.getNameList()) == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        JSONObject jSONObjectPut2 = jSONObject2.put("target_views", new JSONArray((Collection) listEmptyList2)).put("animation", "alpha_out");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject().put(TARGET_…put(ANIMATION, ALPHA_OUT)");
                        c21506318zK.LIZJ(jSONObjectPut2);
                        ComponentRelation.ContainerInfo show2hideContainers5 = componentRelation.getShow2hideContainers();
                        if (show2hideContainers5 != null) {
                            nameList = show2hideContainers5.getNameList();
                        }
                        C21506218zJ.LIZJ(nameList);
                        InterfaceC21508618zh interfaceC21508618zh2 = c21505818zF.LJIIJJI;
                        if (interfaceC21508618zh2 == null || (viewZ12 = interfaceC21508618zh2.z1(componentId)) == null) {
                            return;
                        }
                        TimonTransmit.android_view_View_postDelayed(viewZ12, new ARunnableS44S1200000_44(c21506318zK, c21505818zF, componentId, 1), 290L);
                        return;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    ComponentRelation.ContainerInfo show2hideContainers6 = componentRelation.getShow2hideContainers();
                    if (show2hideContainers6 == null || (listEmptyList = show2hideContainers6.getNameList()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    JSONObject jSONObjectPut3 = jSONObject3.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "left_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "JSONObject().put(TARGET_….put(ANIMATION, LEFT_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut3);
                    ComponentRelation.ContainerInfo show2hideContainers7 = componentRelation.getShow2hideContainers();
                    if (show2hideContainers7 != null) {
                        nameList = show2hideContainers7.getNameList();
                    }
                    C21506218zJ.LIZJ(nameList);
                    InterfaceC21508618zh interfaceC21508618zh3 = c21505818zF.LJIIJJI;
                    if (interfaceC21508618zh3 == null || (viewZ1 = interfaceC21508618zh3.z1(componentId)) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(viewZ1, new ARunnableS54S1100000_44(c21506318zK, componentId, 2), 200L);
                }
            }

            @Override // X.InterfaceC215144191n
            public final void LIZIZ(String componentId) throws JSONException {
                C21505818zF c21505818zF;
                ComponentRelation componentRelation;
                ComponentRelation.ContainerInfo show2hideContainers;
                Integer numValueOf;
                View viewZ1;
                View viewZ12;
                View viewZ13;
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                C21506418zL c21506418zL = new C21506418zL();
                c21506418zL.LIZ(this.LIZIZ.LJIILL.LIZIZ);
                MannorContextProviderFactory mannorContextProviderFactory = c21506418zL.LIZ;
                if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (componentRelation = (ComponentRelation) ((LinkedHashMap) c21505818zF.LJII).get(componentId)) != null && (show2hideContainers = componentRelation.getShow2hideContainers()) != null && (numValueOf = Integer.valueOf(show2hideContainers.getAnimationType())) != null) {
                    int iIntValue = numValueOf.intValue();
                    C21506318zK c21506318zK = new C21506318zK();
                    c21506318zK.LIZ(c21505818zF.LJIILL.LIZIZ);
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue == 4) {
                                JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(c21505818zF, componentId)})).put("animation", "up_out");
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…eComponentsMethod.UP_OUT)");
                                c21506318zK.LIZJ(jSONObjectPut);
                                InterfaceC21508618zh interfaceC21508618zh = c21505818zF.LJIIJJI;
                                if (interfaceC21508618zh != null && (viewZ13 = interfaceC21508618zh.z1(componentId)) != null) {
                                    TimonTransmit.android_view_View_postDelayed(viewZ13, new ARunnableS175S0200000_44(c21506318zK, componentRelation, 22), 200L);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObjectPut2 = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(c21505818zF, componentId)})).put("animation", "down_out");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject().put(MannorM…omponentsMethod.DOWN_OUT)");
                        c21506318zK.LIZJ(jSONObjectPut2);
                        InterfaceC21508618zh interfaceC21508618zh2 = c21505818zF.LJIIJJI;
                        if (interfaceC21508618zh2 == null || (viewZ12 = interfaceC21508618zh2.z1(componentId)) == null) {
                            return;
                        }
                        TimonTransmit.android_view_View_postDelayed(viewZ12, new ARunnableS175S0200000_44(c21506318zK, componentRelation, 21), 290L);
                        return;
                    }
                    JSONObject jSONObjectPut3 = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(c21505818zF, componentId)})).put("animation", "left_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "JSONObject().put(MannorM…omponentsMethod.LEFT_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut3);
                    InterfaceC21508618zh interfaceC21508618zh3 = c21505818zF.LJIIJJI;
                    if (interfaceC21508618zh3 == null || (viewZ1 = interfaceC21508618zh3.z1(componentId)) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(viewZ1, new ARunnableS175S0200000_44(c21506318zK, componentRelation, 20), 200L);
                }
            }
        };
    }

    @Override // X.InterfaceC21505218z9
    public InterfaceC215114190j getMannorManager(C21505918zG mannorPackage) {
        Intrinsics.checkNotNullParameter(mannorPackage, "mannorPackage");
        return new MannorManager(mannorPackage);
    }

    @Override // X.InterfaceC21505218z9
    public void init(C190B c190b) throws JSONException {
        this.mannorConfig = c190b;
        MannorConfigUtils.LIZ(c190b);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("init_result", 1);
        jSONObject.put("status", "mannor_init");
        C21502618yj.LIZIZ("mannor_monitor", jSONObject);
    }
}
