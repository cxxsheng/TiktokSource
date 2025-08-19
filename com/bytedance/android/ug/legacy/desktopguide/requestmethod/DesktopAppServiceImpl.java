package com.bytedance.android.ug.legacy.desktopguide.requestmethod;

import X.C1109870esY;
import X.C1109880esZ;
import X.C1110150et0;
import X.C1110190et4;
import X.C1110200et5;
import X.C1110230et8;
import X.C1110250etA;
import X.C1110260etB;
import X.C1110340etJ;
import X.C1110350etK;
import X.C1110420etR;
import X.C1110490etY;
import X.C1110520etb;
import X.C1110630etm;
import X.C1110760etz;
import X.C1114300ezh;
import X.InterfaceC1110430etS;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.api.desktopguide.enums.GuideStrategyEnum;
import com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DesktopAppServiceImpl implements IDesktopAppService {
    public static DesktopAppServiceImpl LJIJ() {
        return new DesktopAppServiceImpl();
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final DesktopAppNormalRequestMethod LJIILJJIL() {
        return new DesktopAppNormalRequestMethod("ug_desktop_guide");
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final C1110490etY LJ() {
        return new C1110490etY(C1110760etz.LJII.getBusinessId());
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final C1110150et0 LJFF() {
        return new C1110150et0(C1110760etz.LJII.getBusinessId());
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJII() {
        DynamicShortcutsManager.LIZ.getClass();
        DynamicShortcutsManager.LIZLLL();
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIILLIIL() {
        DynamicShortcutsManager.LIZ.getClass();
        DynamicShortcutsManager.LIZ();
    }

    public static IDesktopAppService LJIIZILJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDesktopAppService.class, false);
        if (serviceFromMap != null) {
            return (IDesktopAppService) serviceFromMap;
        }
        return new DesktopAppServiceImpl();
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIIJJI(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        C1109870esY c1109870esY = C1109870esY.LIZ;
        C1109870esY.LIZIZ.remove(sceneName);
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LIZJ(InterfaceC1110430etS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1109870esY c1109870esY = C1109870esY.LIZ;
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get("search_ai_business");
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (Intrinsics.areEqual(next, listener)) {
                    if (next != null) {
                        copyOnWriteArrayList.remove(next);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIIL(String guideStyleType) {
        WeakReference<C1114300ezh> weakReference;
        C1114300ezh c1114300ezh;
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        if (Intrinsics.areEqual(guideStyleType, GuideStrategyEnum.IMAGE_SNACKBAR.getType()) && (weakReference = C1114300ezh.LJI) != null && (c1114300ezh = weakReference.get()) != null) {
            c1114300ezh.LIZ();
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LIZIZ(String mobType, String clickTarget) {
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        if (Intrinsics.areEqual(mobType, "show")) {
            C1110190et4.LIZLLL();
        } else {
            if (!Intrinsics.areEqual(mobType, "click")) {
                return;
            }
            C1110190et4.LIZJ(clickTarget);
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LIZLLL(String sceneName, String str) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        C1109870esY c1109870esY = C1109870esY.LIZ;
        if (str == null) {
            str = sceneName;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC1110430etS>> concurrentHashMap = C1109870esY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sceneName);
        sb.append('_');
        sb.append(str);
        concurrentHashMap.remove(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJI(String sceneName, InterfaceC1110430etS listener) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1109870esY c1109870esY = C1109870esY.LIZ;
        ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC1110430etS>> concurrentHashMap = C1109870esY.LIZIZ;
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = concurrentHashMap.get(sceneName);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        concurrentHashMap.put(sceneName, copyOnWriteArrayList);
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final Boolean LJIIJ(DesktopRequestData desktopRequestData, C1110340etJ c1110340etJ) {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        if (c1110340etJ == null) {
            return null;
        }
        return Boolean.valueOf(new C1110630etm().LIZ(new C1110350etK(new C1110420etR(), new C1110520etb(), c1110340etJ, desktopRequestData), new C1110520etb(), c1110340etJ));
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIILIIL(String sceneName, String str, InterfaceC1110430etS listener) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1109870esY c1109870esY = C1109870esY.LIZ;
        if (str == null) {
            str = sceneName;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC1110430etS>> concurrentHashMap = C1109870esY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sceneName);
        sb.append('_');
        sb.append(str);
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = concurrentHashMap.get(StringBuilderCache.release(sb));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(sceneName);
        sb2.append('_');
        sb2.append(str);
        concurrentHashMap.put(StringBuilderCache.release(sb2), copyOnWriteArrayList);
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIILL(String sceneName, String str, InterfaceC1110430etS listener) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1109870esY c1109870esY = C1109870esY.LIZ;
        if (str == null) {
            str = sceneName;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC1110430etS>> concurrentHashMap = C1109870esY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sceneName);
        sb.append('_');
        sb.append(str);
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = concurrentHashMap.get(StringBuilderCache.release(sb));
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1110430etS next = it.next();
                if (Intrinsics.areEqual(next, listener)) {
                    if (next != null) {
                        copyOnWriteArrayList.remove(next);
                    }
                }
            }
            C1109870esY.LIZIZ.put(sceneName + '_' + str, copyOnWriteArrayList);
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIIIIZZ(DesktopRequestData desktopRequestData, String actionName, String str, final Function2<? super Boolean, ? super DesktopRequestData, Unit> function2) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        IPitayaCore core = PitayaCoreFactory.getCore(C1109870esY.LIZJ);
        if (!core.isReady()) {
            JSONObject jSONObject = desktopRequestData.LJI;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                desktopRequestData.LJI = jSONObject;
            }
            jSONObject.put("pitaya_result", "pitaya_not_init");
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, desktopRequestData);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("scene_name", desktopRequestData.LIZ);
        jSONObject2.put("enter_from", desktopRequestData.getEnterFrom());
        jSONObject2.put("guide_style_type", desktopRequestData.LIZJ);
        jSONObject2.put("pass_control_level", desktopRequestData.LIZLLL);
        jSONObject2.put("need_loading", desktopRequestData.LJ);
        JSONObject jSONObject3 = desktopRequestData.LJI;
        if (jSONObject3 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        jSONObject2.put("extra_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        jSONObject2.put("action_name", actionName);
        if (str == null) {
            str = "ug_desktop_guide";
        }
        core.runTask(str, new PTYTaskData(jSONObject2), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.bytedance.android.ug.legacy.pitaya.DesktopAppPitayaUtil$askIntelligenceServer$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
                JSONObject jSONObject4;
                String strOptString;
                JSONObject params;
                if (pTYTaskData == null || (jSONObject4 = pTYTaskData.getParams()) == null) {
                    jSONObject4 = new JSONObject();
                }
                C1109880esZ c1109880esZ = (C1109880esZ) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4), C1109880esZ.class);
                C1109870esY c1109870esY = C1109870esY.LIZ;
                Intrinsics.checkNotNull(c1109880esZ);
                DesktopRequestData desktopRequestDataLIZ = C1109870esY.LIZ(jSONObject4, c1109880esZ);
                if (z) {
                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                        strOptString = params.optString("is_show", "0");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                        Function2<Boolean, DesktopRequestData, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, desktopRequestDataLIZ);
                            return;
                        }
                        return;
                    }
                }
                JSONObject jSONObject5 = desktopRequestDataLIZ.LJI;
                if (jSONObject5 == null) {
                    jSONObject5 = new JSONObject();
                    desktopRequestDataLIZ.LJI = jSONObject5;
                }
                String strLJ = c1109880esZ.LJ();
                if (strLJ == null) {
                    strLJ = "default_refuse";
                }
                jSONObject5.put("pitaya_result", strLJ);
                desktopRequestDataLIZ.LJI = jSONObject5;
                Function2<Boolean, DesktopRequestData, Unit> function23 = function2;
                if (function23 == null) {
                    return;
                }
                function23.invoke(Boolean.FALSE, desktopRequestDataLIZ);
            }
        });
    }

    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LJIIIZ(String mobStyle, DesktopRequestData desktopRequestData, C1110230et8 c1110230et8, C1110250etA c1110250etA) {
        DesktopRequestData desktopRequestData2 = desktopRequestData;
        Intrinsics.checkNotNullParameter(mobStyle, "mobStyle");
        if (desktopRequestData2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Default_");
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            sb.append(strTryGetDeviceId);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            desktopRequestData2 = new DesktopRequestData("", "", "none_guide", "", "0", StringBuilderCache.release(sb), null);
        }
        if (Intrinsics.areEqual(mobStyle, "show")) {
            if (c1110230et8 != null) {
                C1110190et4.LJIIJ(c1110230et8.LJ, c1110230et8.LJFF, c1110230et8.LIZLLL, c1110230et8.LIZ, c1110230et8.LIZIZ, c1110230et8.LIZJ, c1110230et8.LJI, desktopRequestData2.LJFF, null);
            }
        } else {
            if (!Intrinsics.areEqual(mobStyle, "click") || c1110250etA == null) {
                return;
            }
            C1110190et4.LJIIIIZZ(c1110250etA.LJFF, c1110250etA.LJI, c1110250etA.LJ, c1110250etA.LIZ, c1110250etA.LIZIZ, c1110250etA.LIZLLL, c1110250etA.LIZJ, c1110250etA.LJII, desktopRequestData2.LJFF, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService
    public final void LIZ(String mobKey, String toastPopupType, String tutorialType, String midUiType, String isAuthorizedBeforeGuide, String str) {
        String guideMidType = str;
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        Intrinsics.checkNotNullParameter(toastPopupType, "toastPopupType");
        Intrinsics.checkNotNullParameter(tutorialType, "tutorialType");
        Intrinsics.checkNotNullParameter(midUiType, "midUiType");
        Intrinsics.checkNotNullParameter(isAuthorizedBeforeGuide, "isAuthorizedBeforeGuide");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        String str2 = "";
        switch (mobKey.hashCode()) {
            case -1238062157:
                if (mobKey.equals("ug_desktop_client_add_tutorial_play")) {
                    DesktopAppManager.INSTANCE.getClass();
                    C1110260etB c1110260etBLIZLLL = DesktopAppManager.LIZLLL();
                    if (guideMidType.length() == 0 && (guideMidType = c1110260etBLIZLLL.LIZLLL) == null) {
                        guideMidType = "";
                    }
                    String str3 = c1110260etBLIZLLL.LJ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = c1110260etBLIZLLL.LJFF;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = c1110260etBLIZLLL.LIZIZ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = c1110260etBLIZLLL.LIZ;
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str7 = c1110260etBLIZLLL.LIZJ;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_client_add_tutorial_play", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_name", str3), TuplesKt.to("enter_from", str4), TuplesKt.to("pop_type", str2), TuplesKt.to("guide_mid_type", guideMidType), TuplesKt.to("install_name", str6), TuplesKt.to("install_type", str5), TuplesKt.to("tutorial_type", tutorialType)), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppAddTutorialPlay", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    break;
                }
                break;
            case -755547315:
                if (mobKey.equals("recode_desktop_cache_info")) {
                    DesktopAppManager.INSTANCE.getClass();
                    DesktopAppManager.LIZLLL();
                    break;
                }
                break;
            case -523686045:
                if (mobKey.equals("ug_desktop_app_mid_click")) {
                    DesktopAppManager.INSTANCE.getClass();
                    C1110260etB c1110260etBLIZLLL2 = DesktopAppManager.LIZLLL();
                    if (guideMidType.length() == 0 && (guideMidType = c1110260etBLIZLLL2.LIZLLL) == null) {
                        guideMidType = "";
                    }
                    String str8 = c1110260etBLIZLLL2.LJ;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = c1110260etBLIZLLL2.LJFF;
                    if (str9 == null) {
                        str9 = "";
                    }
                    String str10 = c1110260etBLIZLLL2.LIZIZ;
                    if (str10 == null) {
                        str10 = "";
                    }
                    String str11 = c1110260etBLIZLLL2.LIZ;
                    if (str11 == null) {
                        str11 = "";
                    }
                    String str12 = c1110260etBLIZLLL2.LIZJ;
                    if (str12 != null) {
                        str2 = str12;
                    }
                    C1110200et5 c1110200et5 = new C1110200et5(0);
                    c1110200et5.LIZIZ = midUiType;
                    c1110200et5.LIZJ = isAuthorizedBeforeGuide;
                    C1110190et4.LJIIIIZZ(str8, str9, guideMidType, str10, str11, str2, "confirm", null, null, c1110200et5);
                    break;
                }
                break;
            case 1121256174:
                if (mobKey.equals("ug_desktop_client_add_success_popup_show")) {
                    DesktopAppManager.INSTANCE.getClass();
                    C1110260etB c1110260etBLIZLLL3 = DesktopAppManager.LIZLLL();
                    String str13 = c1110260etBLIZLLL3.LJ;
                    if (str13 == null) {
                        str13 = "";
                    }
                    String str14 = c1110260etBLIZLLL3.LJFF;
                    if (str14 == null) {
                        str14 = "";
                    }
                    String str15 = c1110260etBLIZLLL3.LIZLLL;
                    if (str15 == null) {
                        str15 = "";
                    }
                    String str16 = c1110260etBLIZLLL3.LIZIZ;
                    if (str16 == null) {
                        str16 = "";
                    }
                    String str17 = c1110260etBLIZLLL3.LIZ;
                    if (str17 == null) {
                        str17 = "";
                    }
                    String str18 = c1110260etBLIZLLL3.LIZJ;
                    if (str18 != null) {
                        str2 = str18;
                    }
                    C1110190et4.LIZIZ(str13, str14, str15, str16, str17, str2, toastPopupType);
                    break;
                }
                break;
            case 1784695234:
                if (mobKey.equals("ug_desktop_app_mid_show")) {
                    DesktopAppManager.INSTANCE.getClass();
                    C1110260etB c1110260etBLIZLLL4 = DesktopAppManager.LIZLLL();
                    String str19 = c1110260etBLIZLLL4.LJ;
                    if (str19 == null) {
                        str19 = "";
                    }
                    String str20 = c1110260etBLIZLLL4.LJFF;
                    if (str20 == null) {
                        str20 = "";
                    }
                    String str21 = c1110260etBLIZLLL4.LIZLLL;
                    if (str21 == null) {
                        str21 = "";
                    }
                    String str22 = c1110260etBLIZLLL4.LIZIZ;
                    if (str22 == null) {
                        str22 = "";
                    }
                    String str23 = c1110260etBLIZLLL4.LIZ;
                    if (str23 == null) {
                        str23 = "";
                    }
                    String str24 = c1110260etBLIZLLL4.LIZJ;
                    if (str24 != null) {
                        str2 = str24;
                    }
                    C1110200et5 c1110200et52 = new C1110200et5(0);
                    c1110200et52.LIZIZ = midUiType;
                    c1110200et52.LIZJ = isAuthorizedBeforeGuide;
                    C1110190et4.LJIIJ(str19, str20, str21, str22, str23, str2, null, null, c1110200et52);
                    break;
                }
                break;
        }
    }
}
