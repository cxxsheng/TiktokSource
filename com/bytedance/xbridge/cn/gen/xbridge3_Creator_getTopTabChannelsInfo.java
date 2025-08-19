package com.bytedance.xbridge.cn.gen;

import X.AbstractC1006210cBM;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.C2FeedVisibleStateManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.xtab.XTabService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public class xbridge3_Creator_getTopTabChannelsInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1006210cBM() { // from class: X.0cBG
            public final String LIZ() {
                String strCurrentShowTab;
                String showingXTabChannel;
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    if (Intrinsics.areEqual(bottomTabAbility.currentShowTab(), "homepage_home")) {
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            strCurrentShowTab = topTabAbility.currentShowTab(true);
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_xtab")) {
                            XTabService xTabService = XTabService.INSTANCE;
                            if (Intrinsics.areEqual(xTabService.getShowingXTabChannel(), "nearby")) {
                                showingXTabChannel = "homepage_nearby";
                            } else if (Intrinsics.areEqual(xTabService.getShowingXTabChannel(), "douyin_mall")) {
                                showingXTabChannel = "homepage_mall";
                            } else {
                                showingXTabChannel = xTabService.getShowingXTabChannel();
                            }
                        } else {
                            showingXTabChannel = strCurrentShowTab;
                        }
                        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_square")) {
                            return "homepage_hot";
                        }
                        return showingXTabChannel;
                    }
                    return bottomTabAbility.currentShowTab();
                }
                return "";
            }

            /* JADX WARN: Type inference failed for: r0v103, types: [X.0cBJ] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                Fragment fragmentPc1;
                Fragment fragmentPc12;
                boolean zLIZ;
                Boolean boolValueOf;
                NearbyContainerFragment nearbyContainerFragment;
                InterfaceC1002600c5X interfaceC1002600c5XFV;
                InterfaceC994440bsN interfaceC994440bsNLIZJ;
                Boolean boolValueOf2;
                Boolean boolValueOf3;
                Boolean boolValueOf4;
                Integer numValueOf;
                Integer numValueOf2;
                Object obj;
                boolean z2;
                boolean z3;
                Map<String, Pair<String, List<String>>> currentShowTabNameMapId;
                InterfaceC1006220cBN params = (InterfaceC1006220cBN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1006210cBM() { // from class: X.0cBJ
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1006220cBN params2, CompletionBlock<InterfaceC1006200cBL> callback2) {
                            Boolean boolValueOf5;
                            Boolean boolValueOf6;
                            Integer numValueOf3;
                            int iIntValue;
                            Boolean boolValueOf7;
                            Object obj2;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            try {
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1006200cBL.class));
                                InterfaceC1006200cBL interfaceC1006200cBL = (InterfaceC1006200cBL) xBaseModelCreateXModel;
                                C1014810cPE.LIZ().getGrouponTabService().getClass();
                                Boolean bool = Boolean.FALSE;
                                interfaceC1006200cBL.setNearbyTabShow(bool);
                                Boolean bool2 = Boolean.TRUE;
                                interfaceC1006200cBL.setNearbyDual(bool2);
                                C1014810cPE.LIZ().getGrouponTabService().getClass();
                                interfaceC1006200cBL.setNearbyTabName("");
                                ArrayList arrayList = new ArrayList();
                                C1014810cPE.LIZ().getGrouponTabService().getClass();
                                interfaceC1006200cBL.setChannelsInfo(arrayList);
                                C1014810cPE.LIZ().getGrouponTabService().getClass();
                                interfaceC1006200cBL.setCurrentSceneL1("");
                                C1014810cPE.LIZ().getGrouponSearchService().getClass();
                                interfaceC1006200cBL.setInSearch(bool);
                                InterfaceC1006410cBg interfaceC1006410cBg = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                if (interfaceC1006410cBg != null) {
                                    boolValueOf5 = Boolean.valueOf(interfaceC1006410cBg.LJIIIIZZ());
                                } else {
                                    boolValueOf5 = null;
                                }
                                interfaceC1006200cBL.setGrouponTabVisible(boolValueOf5);
                                InterfaceC1006410cBg interfaceC1006410cBg2 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                if (interfaceC1006410cBg2 != null) {
                                    boolValueOf6 = Boolean.valueOf(interfaceC1006410cBg2.LJIIIIZZ());
                                } else {
                                    boolValueOf6 = null;
                                }
                                interfaceC1006200cBL.setGrouponSinglePageVisible(boolValueOf6);
                                Number pageType = params2.getPageType();
                                if (pageType != null) {
                                    numValueOf3 = Integer.valueOf(pageType.intValue());
                                } else {
                                    numValueOf3 = null;
                                }
                                if (numValueOf3 == null) {
                                    iIntValue = 1;
                                } else {
                                    iIntValue = numValueOf3.intValue();
                                }
                                Integer numValueOf4 = Integer.valueOf(iIntValue);
                                Map<NearbyPageType, String> map = C0GCK.LIZ;
                                if (numValueOf4 != null && numValueOf4.intValue() != 1) {
                                    numValueOf4.intValue();
                                }
                                InterfaceC1006410cBg interfaceC1006410cBg3 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                if (interfaceC1006410cBg3 != null) {
                                    Number popupType = params2.getPopupType();
                                    if (popupType != null) {
                                        popupType.intValue();
                                    }
                                    boolValueOf7 = Boolean.valueOf(interfaceC1006410cBg3.LIZ());
                                } else {
                                    boolValueOf7 = null;
                                }
                                interfaceC1006200cBL.setPopUpCanShow(boolValueOf7);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("current_scene_l1", interfaceC1006200cBL.getCurrentSceneL1());
                                if (!Intrinsics.areEqual(interfaceC1006200cBL.isInSearch(), bool2)) {
                                    obj2 = "0";
                                } else {
                                    obj2 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("is_In_search", obj2);
                                linkedHashMap.put("result", ProfileManager.VERSION);
                                C1015280cPz.LIZJ("nearby_tab_info_jsb_result", linkedHashMap);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (InterfaceC1006200cBL) xBaseModelCreateXModel, null, 2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.br.groupon.met.get99", "h", "java/lang/Exception", ProfileManager.VERSION);
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("result", "0");
                                linkedHashMap2.put("msg", String.valueOf(e.getMessage()));
                                C1015280cPz.LIZJ("nearby_tab_info_jsb_result", linkedHashMap2);
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, String.valueOf(e.getMessage()), null, 4, null);
                            }
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                try {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1006200cBL.class));
                    InterfaceC1006200cBL interfaceC1006200cBL = (InterfaceC1006200cBL) xBaseModelCreateXModel;
                    C1BTA c1bta = C1BTA.LIZIZ;
                    boolean z4 = true;
                    if (!c1bta.LJIIJ("homepage_nearby", "homepage_home") && !c1bta.LJIIJ("homepage_nearby", "homepage_xtab")) {
                        z = false;
                    } else {
                        z = true;
                    }
                    interfaceC1006200cBL.setNearbyTabShow(Boolean.valueOf(z));
                    EzHomePage ezHomePage = EzHomePage.INSTANCE;
                    IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
                    if (iMFPageAbility != null) {
                        fragmentPc1 = iMFPageAbility.Pc1();
                    } else {
                        fragmentPc1 = null;
                    }
                    if (fragmentPc1 instanceof NearbyC2FragmentV2) {
                        boolValueOf = Boolean.TRUE;
                    } else {
                        IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                        if (iMFPageAbility2 != null) {
                            fragmentPc12 = iMFPageAbility2.Pc1();
                        } else {
                            fragmentPc12 = null;
                        }
                        if (!(fragmentPc12 instanceof NearbyContainerFragment) || (nearbyContainerFragment = (NearbyContainerFragment) fragmentPc12) == null || (interfaceC1002600c5XFV = nearbyContainerFragment.FV()) == null || (interfaceC994440bsNLIZJ = interfaceC1002600c5XFV.LIZJ()) == null) {
                            zLIZ = false;
                        } else {
                            zLIZ = interfaceC994440bsNLIZJ.LIZ();
                        }
                        boolValueOf = Boolean.valueOf(zLIZ);
                    }
                    interfaceC1006200cBL.setNearbyDual(boolValueOf);
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    String title = "";
                    if (topTabAbility != null) {
                        if (topTabAbility.getTabPosition("homepage_nearby") >= 0) {
                            title = topTabAbility.getTitle("homepage_nearby");
                        } else if (topTabAbility.getTabPosition("homepage_xtab") >= 0 && Intrinsics.areEqual(XTabService.INSTANCE.getShowingXTabChannel(), "nearby")) {
                            title = topTabAbility.getTitle("homepage_xtab");
                        }
                    }
                    interfaceC1006200cBL.setNearbyTabName(title);
                    ArrayList arrayList = new ArrayList();
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null && (currentShowTabNameMapId = topTabAbility2.getCurrentShowTabNameMapId()) != null) {
                        for (Map.Entry<String, Pair<String, List<String>>> entry : currentShowTabNameMapId.entrySet()) {
                            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1006230cBO.class));
                            InterfaceC1006230cBO interfaceC1006230cBO = (InterfaceC1006230cBO) xBaseModelCreateXModel2;
                            interfaceC1006230cBO.setId(entry.getKey());
                            interfaceC1006230cBO.setTitle(entry.getValue().getFirst());
                            arrayList.add((InterfaceC1006230cBO) xBaseModelCreateXModel2);
                        }
                    }
                    interfaceC1006200cBL.setChannelsInfo(arrayList);
                    interfaceC1006200cBL.setCurrentSceneL1(LIZ());
                    ServiceManager serviceManager = ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
                    if (iSearchService != null) {
                        boolValueOf2 = Boolean.valueOf(iSearchService.LLLLZLL());
                    } else {
                        boolValueOf2 = Boolean.FALSE;
                    }
                    interfaceC1006200cBL.setInSearch(boolValueOf2);
                    C972830bJW<C2FeedVisibleStateManager> c972830bJW = C2FeedVisibleStateManager.LIZJ;
                    C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ = C989060bjh.LIZ(NearbyPageType.TAB_GROUP_BUY);
                    if (c2FeedVisibleStateManagerLIZ != null) {
                        if (!c2FeedVisibleStateManagerLIZ.LIZ && c2FeedVisibleStateManagerLIZ.LIZIZ) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolValueOf3 = Boolean.valueOf(z3);
                    } else {
                        boolValueOf3 = Boolean.FALSE;
                    }
                    interfaceC1006200cBL.setGrouponTabVisible(boolValueOf3);
                    C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ2 = C989060bjh.LIZ(NearbyPageType.PAGE_GROUP_BUY);
                    if (c2FeedVisibleStateManagerLIZ2 != null) {
                        if (!c2FeedVisibleStateManagerLIZ2.LIZ && c2FeedVisibleStateManagerLIZ2.LIZIZ) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolValueOf4 = Boolean.valueOf(z2);
                    } else {
                        boolValueOf4 = Boolean.FALSE;
                    }
                    interfaceC1006200cBL.setGrouponSinglePageVisible(boolValueOf4);
                    Number pageType = params.getPageType();
                    if (pageType != null) {
                        numValueOf = Integer.valueOf(pageType.intValue());
                    } else {
                        numValueOf = null;
                    }
                    NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(C547560LSt.LIZIZ(1, numValueOf)));
                    C982360bYt c982360bYt = ICommonResourceAbility.DialogVoidType.Companion;
                    Number popupType = params.getPopupType();
                    if (popupType != null) {
                        numValueOf2 = Integer.valueOf(popupType.intValue());
                    } else {
                        numValueOf2 = null;
                    }
                    int iLIZIZ = C547560LSt.LIZIZ(ICommonResourceAbility.DialogVoidType.COLD_START.getCode(), numValueOf2);
                    c982360bYt.getClass();
                    ICommonResourceAbility.DialogVoidType dialogVoidTypeLIZ = C982360bYt.LIZ(iLIZIZ);
                    C972830bJW<CommonResourceAbility> c972830bJW2 = CommonResourceAbility.LJIILL;
                    CommonResourceAbility commonResourceAbilityLIZ = C980010bV6.LIZ(nearbyPageTypeLIZJ, false, null);
                    if (commonResourceAbilityLIZ != null && !commonResourceAbilityLIZ.LIZIZ(dialogVoidTypeLIZ, "dialog", null).LIZ) {
                        z4 = false;
                    }
                    interfaceC1006200cBL.setPopUpCanShow(Boolean.valueOf(z4));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("current_scene_l1", interfaceC1006200cBL.getCurrentSceneL1());
                    if (!Intrinsics.areEqual(interfaceC1006200cBL.isInSearch(), Boolean.TRUE)) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_In_search", obj);
                    linkedHashMap.put("result", ProfileManager.VERSION);
                    C1002310c54.LIZJ("nearby_tab_info_jsb_result", linkedHashMap);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC1006200cBL) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.bri.get99", "h", "java/lang/Exception", ProfileManager.VERSION);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("result", "0");
                    linkedHashMap2.put("msg", String.valueOf(e.getMessage()));
                    C1002310c54.LIZJ("nearby_tab_info_jsb_result", linkedHashMap2);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, String.valueOf(e.getMessage()), null, 4, null);
                }
            }
        };
    }
}
