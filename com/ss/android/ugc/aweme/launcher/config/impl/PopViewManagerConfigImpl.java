package com.ss.android.ugc.aweme.launcher.config.impl;

import X.C154700bm;
import X.C155400bt;
import X.C155500bu;
import X.C190700ha;
import X.C190800hb;
import X.C191000hd;
import X.C191100he;
import X.C19822412aJ;
import X.C20854116cK;
import X.C215293197g;
import X.C215800ld;
import X.C2252541CzJ;
import X.C3055010g;
import X.C997103oM;
import X.InterfaceC1271790j5i;
import X.InterfaceC19527211Lf;
import X.InterfaceC19819212Zn;
import X.InterfaceC19819512Zq;
import X.InterfaceC19820012Zv;
import X.InterfaceC19822512aK;
import X.InterfaceC320650Caq;
import X.InterfaceC856030XbK;
import android.content.Context;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.IConfigProvider;
import com.bytedance.ies.popviewmanager.PopViewManagerConfig;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.debug.DebugData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.PopViewCustomTaskConflictOptExp;
import com.ss.android.ugc.aweme.experiment.PopViewCustomTaskMobShowOptExp;
import com.ss.android.ugc.aweme.experiment.PopViewDiskRepoExpKt;
import com.ss.android.ugc.aweme.experiment.PopViewExceptionHandlerExp;
import com.ss.android.ugc.aweme.experiment.PopViewInterceptorsDemotionStrategySettings;
import com.ss.android.ugc.aweme.experiment.PopViewMobTriggerEndExp;
import com.ss.android.ugc.aweme.experiment.PopViewTimeCostOptABExp;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFeedPageSelected;
import com.ss.android.ugc.aweme.feed.popview.RecommendFeedVvTrigger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.popview.service.DynamicPopViewServiceImpl;
import com.ss.android.ugc.aweme.homepage.touch.ab.HomepageBubbleEnableInterceptMobExp;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PopViewManagerConfigImpl implements IConfigProvider {
    public static final /* synthetic */ int LIZ = 0;

    public static PopViewManagerConfigImpl LIZIZ() {
        return new PopViewManagerConfigImpl();
    }

    @Override // com.bytedance.ies.popviewmanager.IConfigProvider
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    /* JADX WARN: Type inference failed for: r0v80, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.popviewmanager.IConfigProvider
    public final PopViewManagerConfig LIZ() {
        IDynamicPopViewService iDynamicPopViewServiceLIZ;
        InterfaceC320650Caq interfaceC320650CaqLJIIIIZZ;
        IHomepageService iHomepageServiceLJII;
        InterfaceC19820012Zv interfaceC19820012ZvLJJIIZ;
        InterfaceC19819512Zq interfaceC19819512ZqLJI;
        InterfaceC19822512aK interfaceC19822512aKLJIIL;
        InterfaceC19822512aK interfaceC19822512aKLIZLLL;
        InterfaceC1271790j5i interfaceC1271790j5iLJI;
        InterfaceC1271790j5i interfaceC1271790j5iLJIILLIIL;
        PopViewManagerConfig.Builder builder = new PopViewManagerConfig.Builder();
        builder.LIZIZ = false;
        builder.LIZ = false;
        builder.LIZJ = false;
        builder.LJIILLIIL = C154700bm.LIZ;
        builder.LJJ = C190800hb.LIZ;
        PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$1 popViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$1 = (PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$1) new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.launcher.config.impl.PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                String tag = str;
                String msg = str2;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(4, tag, msg);
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(popViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$1, "<set-?>");
        builder.LIZLLL = popViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$1;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(146);
        Intrinsics.checkNotNullParameter(aFLambdaS362S0000000_9, "<set-?>");
        builder.LJ = aFLambdaS362S0000000_9;
        builder.LJI = LegoExecutor.INSTANCE.getLegoHandler();
        boolean z = C215800ld.LIZ;
        builder.LJJIFFI = z;
        builder.LJJI = z;
        builder.LJJII = C191100he.LIZ;
        builder.LJJIIJZLJL = C191000hd.LIZ;
        builder.LJJIIZ = C155500bu.LIZ;
        builder.LJJIIZI = ((Boolean) PopViewCustomTaskConflictOptExp.LIZ.getValue()).booleanValue();
        List<? extends InterfaceC1271790j5i> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C215293197g.LIZIZ.LJIL(), DeepLinkServiceImpl.LIZ().getLowUserPopInterceptor());
        IHomepageService iHomepageServiceLJII2 = HomepageCommonService.LJII();
        if (iHomepageServiceLJII2 != null && (interfaceC1271790j5iLJIILLIIL = iHomepageServiceLJII2.LJIILLIIL()) != null) {
            listMutableListOf.add(interfaceC1271790j5iLJIILLIIL);
        }
        IHomepageService iHomepageServiceLJII3 = HomepageCommonService.LJII();
        if (iHomepageServiceLJII3 != null && (interfaceC1271790j5iLJI = iHomepageServiceLJII3.LJI()) != null) {
            listMutableListOf.add(interfaceC1271790j5iLJI);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        builder.LJIJJ = listMutableListOf;
        ArrayList arrayList = new ArrayList();
        IHomepageService iHomepageServiceLJII4 = HomepageCommonService.LJII();
        if (iHomepageServiceLJII4 != null && (interfaceC19822512aKLIZLLL = iHomepageServiceLJII4.LIZLLL()) != null) {
            arrayList.add(interfaceC19822512aKLIZLLL);
        }
        IHomepageService iHomepageServiceLJII5 = HomepageCommonService.LJII();
        if (iHomepageServiceLJII5 != null && (interfaceC19822512aKLJIIL = iHomepageServiceLJII5.LJIIL()) != null) {
            arrayList.add(interfaceC19822512aKLJIIL);
        }
        builder.LJIJJLI = arrayList;
        builder.LJII = new InterfaceC19527211Lf() { // from class: X.11Lg
            @Override // X.InterfaceC19527211Lf
            public final void LIZ(C19522511Jk exceptionMessage) {
                Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
                if (((Boolean) PopViewExceptionHandlerExp.LIZ.getValue()).booleanValue()) {
                    Ensure.ensureNotReachHereWithLogType("PopViewException", exceptionMessage.LIZ, exceptionMessage.LIZIZ);
                }
            }
        };
        builder.LJIIZILJ = PopViewDiskRepoExpKt.LIZ();
        builder.LJIJ = ((Boolean) PopViewMobTriggerEndExp.LIZ.getValue()).booleanValue();
        builder.LJJIII = ((Boolean) PopViewTimeCostOptABExp.LIZ.getValue()).booleanValue();
        builder.LJJIIJ = C997103oM.LIZ.LJIIIIZZ;
        builder.LJIJI = ((Boolean) PopViewCustomTaskMobShowOptExp.LIZ.getValue()).booleanValue();
        builder.LJIL = ((C19822412aJ) PopViewInterceptorsDemotionStrategySettings.LIZIZ.getValue()).LIZ();
        if (builder.LIZIZ || builder.LIZJ) {
            builder.LJIIL = new InterfaceC19819212Zn() { // from class: X.12aA
                @Override // X.InterfaceC19819212Zn
                public final void LIZ(String name) {
                    LocalTestApi localTestApi;
                    Intrinsics.checkNotNullParameter(name, "name");
                    if (C215800ld.LIZ && (localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)) != null) {
                        localTestApi.uploadImg(name);
                    }
                }

                @Override // X.InterfaceC19819212Zn
                public final void uploadVersionData(DebugData debugData) {
                    LocalTestApi localTestApi;
                    if (C215800ld.LIZ && (localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)) != null) {
                        localTestApi.uploadVersionData(debugData);
                    }
                }

                @Override // X.InterfaceC19819212Zn
                public final void uploadCustomTaskDismissCheck(String id, String type, String message, boolean z2) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(message, "message");
                    LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
                    if (localTestApi != null) {
                        localTestApi.uploadCustomTaskDismissCheck(id, type, message, z2);
                    }
                }
            };
        }
        if (!C190700ha.LIZ) {
            builder.LJIIIZ = new C20854116cK();
            builder.LJIIIIZZ = (PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$6) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.launcher.config.impl.PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$6
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ JsonObject invoke() {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    JsonObject jsonObject = C3055010g.LIZ;
                    JsonObject jsonObject2 = (JsonObject) settingsManager.getValueSafely("popview_settings", JsonObject.class, jsonObject);
                    if (jsonObject2 != null) {
                        return jsonObject2;
                    }
                    return jsonObject;
                }
            };
        }
        ArrayList arrayList2 = new ArrayList();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDynamicPopViewService.class, false);
        if (serviceFromMap != null) {
            iDynamicPopViewServiceLIZ = (IDynamicPopViewService) serviceFromMap;
        } else {
            iDynamicPopViewServiceLIZ = DynamicPopViewServiceImpl.LIZ();
        }
        if (iDynamicPopViewServiceLIZ != null && (interfaceC19819512ZqLJI = iDynamicPopViewServiceLIZ.LJI()) != null) {
            arrayList2.add(interfaceC19819512ZqLJI);
        }
        builder.LJIIJ = arrayList2;
        builder.LJIILJJIL = C155400bt.LIZ;
        builder.LJIILIIL = (PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$8) new Function2<String, HashMap<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.launcher.config.impl.PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$8
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
                String event = str;
                HashMap<String, String> map2 = map;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(map2, "map");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.launcher.config.impl.PopViewManagerConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.PopViewManagerConfigImpl$Companion$buildPopViewManagerConfig$1$8", "invoke", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
                return Unit.INSTANCE;
            }
        };
        HashSet<Trigger> hashSet = new HashSet<>();
        hashSet.add(RecommendFeedVvTrigger.LIZ);
        hashSet.add(FamiliarFeedPageSelected.LIZ);
        builder.LJIILL = hashSet;
        C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
        if (c2252541CzJ.LIZIZ()) {
            ArrayList arrayList3 = new ArrayList();
            InterfaceC856030XbK interfaceC856030XbKLIZ = c2252541CzJ.LIZ();
            if (interfaceC856030XbKLIZ != null) {
                arrayList3.add(interfaceC856030XbKLIZ);
            }
            builder.LJIIJJI = arrayList3;
        }
        IHomepageService iHomepageServiceLJII6 = HomepageCommonService.LJII();
        if (iHomepageServiceLJII6 != null) {
            interfaceC320650CaqLJIIIIZZ = iHomepageServiceLJII6.LJIIIIZZ();
        } else {
            interfaceC320650CaqLJIIIIZZ = null;
        }
        builder.LJJIJ = interfaceC320650CaqLJIIIIZZ;
        ArrayList arrayList4 = new ArrayList();
        if (((Boolean) HomepageBubbleEnableInterceptMobExp.LIZ.getValue()).booleanValue() && (iHomepageServiceLJII = HomepageCommonService.LJII()) != null && (interfaceC19820012ZvLJJIIZ = iHomepageServiceLJII.LJJIIZ()) != null) {
            arrayList4.add(interfaceC19820012ZvLJJIIZ);
        }
        builder.LJJIJIIJI = arrayList4;
        return new PopViewManagerConfig(builder);
    }
}
