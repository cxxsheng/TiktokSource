package com.ss.android.ugc.campaign.coin.fusion;

import O.O;
import X.C04CE;
import X.C04CT;
import X.C0LZ6;
import X.C0UKK;
import X.C1033403uD;
import X.C1034803uR;
import X.C1037303uq;
import X.C1039703vE;
import X.C1103270ehu;
import X.C1107600eot;
import X.C1107890epM;
import X.C1107940epR;
import X.C1133690fUy;
import X.C1134720fWd;
import X.C1135790fYM;
import X.C1137170faa;
import X.C964640b6J;
import X.InterfaceC1039503vC;
import X.InterfaceC1095010eUa;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107750ep8;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean;
import com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantClientAiHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager;
import com.ss.android.ugc.campaign.coin.service.DyDataAssistantService;
import com.ss.android.ugc.campaign.coin.task.helper.CoinGetTaskRequestTagHelper$getRequestTag$buildBDNetworkTag$1;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class FusionCoinAdapterImpl implements IFusionCoinAdapter {
    public static volatile FusionCoinAdapterImpl LJIIIZ;
    public boolean LIZ = true;
    public Disposable LIZIZ;
    public volatile String LIZJ;
    public volatile String LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public C1107600eot LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public static FusionCoinAdapterImpl LIZ() {
        if (LJIIIZ == null) {
            synchronized (FusionCoinAdapterImpl.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new FusionCoinAdapterImpl();
                }
            }
        }
        return LJIIIZ;
    }

    public final Keva LIZJ() {
        return (Keva) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final List<String> getAvoidCountVideoList() {
        return ((InterfaceC1095010eUa) this.LJIIIIZZ.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final List<String> getPageList() {
        return ((C1103270ehu) this.LJ.getValue()).LIZIZ;
    }

    public final InterfaceC1107750ep8 LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return new InterfaceC1107750ep8() { // from class: X.0eov
                @Override // X.InterfaceC1107750ep8
                public final void LIZ(String str) {
                }

                @Override // X.InterfaceC1107750ep8
                public final void LIZLLL(String str) {
                }

                @Override // X.InterfaceC1107750ep8
                public final void LJI() {
                }

                @Override // X.InterfaceC1107750ep8
                public final void LJ() {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_done", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "mobDoneEvent", "()V", "0");
                }

                @Override // X.InterfaceC1107750ep8
                public final void LIZIZ() {
                    C1107600eot c1107600eot;
                    int iIntValue;
                    String strLJI;
                    String str;
                    String str2;
                    C1025390cgI c1025390cgI;
                    Integer numLIZ;
                    C1039703vE.LIZ.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inject not found: ");
                        sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                    }
                    String strLJIJ = null;
                    if (!(obj instanceof C0UKK)) {
                        obj = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                    if (interfaceC1103330ei0 != null) {
                        c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue();
                    } else {
                        c1107600eot = null;
                    }
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inject not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (!(obj2 instanceof InterfaceC1106530enA)) {
                        obj2 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
                    if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (c1107600eot != null) {
                        strLJI = c1107600eot.LJI();
                    } else {
                        strLJI = null;
                    }
                    Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                    if (obj3 == null) {
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                        campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    if (!(obj3 instanceof InterfaceC1102640egt)) {
                        obj3 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj3;
                    if (interfaceC1103330ei02 == null || (c1025390cgI = (C1025390cgI) interfaceC1103330ei02.getValue()) == null || (str = c1025390cgI.LIZ) == null) {
                        str = "";
                    }
                    if (c1107600eot != null) {
                        str2 = c1107600eot.LJJIIJ;
                        strLJIJ = c1107600eot.LJIJ();
                    } else {
                        str2 = null;
                    }
                    LJIIIIZZ(this, Integer.valueOf(iIntValue), strLJI, str, str2, strLJIJ);
                }

                @Override // X.InterfaceC1107750ep8
                public final void LIZJ() {
                    C1107600eot c1107600eot;
                    int iIntValue;
                    String strLJI;
                    String str;
                    C1025390cgI c1025390cgI;
                    Integer numLIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    JsonObject jsonObject = null;
                    sb.append((String) null);
                    sb.append(';');
                    sb.append((String) null);
                    String strRelease = StringBuilderCache.release(sb);
                    C1039703vE.LIZ.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inject not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (!(obj instanceof C0UKK)) {
                        obj = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                    if (interfaceC1103330ei0 != null) {
                        c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue();
                    } else {
                        c1107600eot = null;
                    }
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    if (!(obj2 instanceof InterfaceC1106530enA)) {
                        obj2 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
                    if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (c1107600eot != null) {
                        strLJI = c1107600eot.LJI();
                    } else {
                        strLJI = null;
                    }
                    Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                    if (obj3 == null) {
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                        campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj3 instanceof InterfaceC1102640egt)) {
                        obj3 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj3;
                    if (interfaceC1103330ei02 == null || (c1025390cgI = (C1025390cgI) interfaceC1103330ei02.getValue()) == null || (str = c1025390cgI.LIZ) == null) {
                        str = "";
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_login", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI);
                    eventMapBuilderNewBuilder.appendParam("status", "");
                    eventMapBuilderNewBuilder.appendParam("bar_body_status", "open");
                    eventMapBuilderNewBuilder.appendParam("page", str);
                    eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, strRelease);
                    eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
                    eventMapBuilderNewBuilder.appendParam("activity_name", "");
                    eventMapBuilderNewBuilder.appendParam("task_id", "");
                    eventMapBuilderNewBuilder.appendParam("timer_status", "");
                    eventMapBuilderNewBuilder.appendParam("coin_business_type", String.valueOf(0));
                    Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
                    if (obj4 == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName());
                    }
                    if (!(obj4 instanceof InterfaceC786540UmX)) {
                        obj4 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj4;
                    if (interfaceC1103330ei03 != null) {
                        jsonObject = (JsonObject) interfaceC1103330ei03.getValue();
                    }
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    LJII(jsonObject, eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "mobBubbleShowEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
                }

                @Override // X.InterfaceC1107750ep8
                public final void LJFF() {
                    C1107600eot c1107600eot;
                    int iIntValue;
                    String strLJI;
                    String str;
                    String str2;
                    String strLJIJ;
                    C1025390cgI c1025390cgI;
                    Integer numLIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    JsonObject jsonObject = null;
                    sb.append((String) null);
                    sb.append(';');
                    sb.append((String) null);
                    String strRelease = StringBuilderCache.release(sb);
                    C1039703vE.LIZ.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inject not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (!(obj instanceof C0UKK)) {
                        obj = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                    if (interfaceC1103330ei0 != null) {
                        c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue();
                    } else {
                        c1107600eot = null;
                    }
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    if (!(obj2 instanceof InterfaceC1106530enA)) {
                        obj2 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
                    if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (c1107600eot != null) {
                        strLJI = c1107600eot.LJI();
                    } else {
                        strLJI = null;
                    }
                    Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                    if (obj3 == null) {
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                        campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj3 instanceof InterfaceC1102640egt)) {
                        obj3 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj3;
                    if (interfaceC1103330ei02 == null || (c1025390cgI = (C1025390cgI) interfaceC1103330ei02.getValue()) == null || (str = c1025390cgI.LIZ) == null) {
                        str = "";
                    }
                    if (c1107600eot != null) {
                        str2 = c1107600eot.LJJIIJ;
                        strLJIJ = c1107600eot.LJIJ();
                    } else {
                        str2 = null;
                        strLJIJ = null;
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_login", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI);
                    eventMapBuilderNewBuilder.appendParam("status", "");
                    eventMapBuilderNewBuilder.appendParam("bar_body_status", "open");
                    eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, strRelease);
                    eventMapBuilderNewBuilder.appendParam("page", str);
                    eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
                    eventMapBuilderNewBuilder.appendParam("activity_name", "");
                    eventMapBuilderNewBuilder.appendParam("task_id", "");
                    eventMapBuilderNewBuilder.appendParam("timer_status", "");
                    eventMapBuilderNewBuilder.appendParam("coin_business_type", String.valueOf(0));
                    Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
                    if (obj4 == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName());
                    }
                    if (!(obj4 instanceof InterfaceC786540UmX)) {
                        obj4 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj4;
                    if (interfaceC1103330ei03 != null) {
                        jsonObject = (JsonObject) interfaceC1103330ei03.getValue();
                    }
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    LJII(jsonObject, eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_bubble_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "mobBubbleClickEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
                    LJIIIIZZ(this, Integer.valueOf(iIntValue), strLJI, str, str2, strLJIJ);
                }

                public static void LJII(JsonObject jsonObject, EventMapBuilder eventMapBuilder) {
                    String string;
                    if (jsonObject == null) {
                        return;
                    }
                    try {
                        Set<String> setKeySet = jsonObject.keySet();
                        if (setKeySet != null && !setKeySet.isEmpty()) {
                            for (String str : setKeySet) {
                                try {
                                    eventMapBuilder.appendParam(str, jsonObject.get(str).getAsString());
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.fus.dy.DyEvent", "aletp", "java/lang/Throwable", ProfileManager.VERSION);
                                    JsonElement jsonElement = jsonObject.get(str);
                                    if (jsonElement != null) {
                                        string = jsonElement.toString();
                                    } else {
                                        string = null;
                                    }
                                    eventMapBuilder.appendParam(str, string);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.fus.dy.DyEvent", "aletp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                public static void LJIIIIZZ(C1107620eov c1107620eov, Integer num, String str, String str2, String str3, String str4) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_login", num);
                    eventMapBuilderNewBuilder.appendParam("pendant_id", str);
                    eventMapBuilderNewBuilder.appendParam("status", "");
                    eventMapBuilderNewBuilder.appendParam("body_status", "open");
                    eventMapBuilderNewBuilder.appendParam("bubble", "show");
                    eventMapBuilderNewBuilder.appendParam("page", str2);
                    eventMapBuilderNewBuilder.appendParam("activity_name", "");
                    eventMapBuilderNewBuilder.appendParam("task_id", "");
                    eventMapBuilderNewBuilder.appendParam("timer_status", "");
                    eventMapBuilderNewBuilder.appendParam("widget_style", str3);
                    eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
                    eventMapBuilderNewBuilder.appendParam("timer_style", str4);
                    JsonObject jsonObject = null;
                    eventMapBuilderNewBuilder.appendParam("show_side", (String) null);
                    eventMapBuilderNewBuilder.appendParam("click_hand", (String) null);
                    eventMapBuilderNewBuilder.appendParam("coin_business_type", String.valueOf(0));
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
                    if (obj == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
                    }
                    if (!(obj instanceof InterfaceC786540UmX)) {
                        obj = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                    if (interfaceC1103330ei0 != null) {
                        jsonObject = (JsonObject) interfaceC1103330ei0.getValue();
                    }
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    LJII(jsonObject, eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "com.ss.android.ugc.campaign.coin.fusion.dy.DyEvent", "mobClickEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
                }
            };
        }
        return (InterfaceC1107750ep8) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final Pair<Float, Float> getNowPositionXY() {
        return new Pair<>(Float.valueOf(((CoinPendantClientAiHelper) this.LJII.getValue()).LJI()), Float.valueOf(((CoinPendantClientAiHelper) this.LJII.getValue()).LJII()));
    }

    public FusionCoinAdapterImpl() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(550));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(549));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(548));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(547));
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void closePendant() {
        String strLJI;
        String strLJI2;
        C1137170faa.LIZ(4, "FusionCoinAdapterImpl", "closePendant");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        C1137170faa.LIZ(4, "FusionCoinAdapterImpl", "1douyin closePendant");
        StringBuilder sb = StringBuilderCache.get();
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        sb.append(serverTime - ((28800 + serverTime) % 86400));
        C1107600eot c1107600eot = this.LJI;
        String strLJI3 = null;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        sb.append(strLJI);
        String strRelease = StringBuilderCache.release(sb);
        LIZJ().storeLong(strRelease, LIZJ().getLong(strRelease, 0L) + 1);
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("close_count");
        C1107600eot c1107600eot2 = this.LJI;
        if (c1107600eot2 != null) {
            strLJI2 = c1107600eot2.LJI();
        } else {
            strLJI2 = null;
        }
        sb2.append(strLJI2);
        long j = kevaLIZJ.getLong(StringBuilderCache.release(sb2), 0L) + 1;
        Keva kevaLIZJ2 = LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("close_count");
        C1107600eot c1107600eot3 = this.LJI;
        if (c1107600eot3 != null) {
            strLJI3 = c1107600eot3.LJI();
        }
        sb3.append(strLJI3);
        kevaLIZJ2.storeLong(StringBuilderCache.release(sb3), j);
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportSubPendantClickEvent(String str) {
        LIZIZ().LIZ(str);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportSubPendantShowEvent(String str) {
        LIZIZ().LIZLLL(str);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void openSchemaDialog(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C0LZ6.LIZ(schema);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void setNotActivate(boolean z) {
        String str;
        CoinTempStateManager.LIZ = z;
        if (z && (str = CoinTempStateManager.LIZIZ) != null) {
            CoinTempStateManager.LIZ(str);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void activePendant(Function1<? super Boolean, Unit> callback) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
        this.LIZIZ = CoinRemoteServer.LIZ("pendant").subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS885S0100000_1(callback, (Function1<? super Boolean, Unit>) 328), 135), new AConsumerS112S0100000_25((Function1) new ALambdaS885S0100000_1(callback, (Function1<? super Boolean, Unit>) 329), 135));
    }

    public static FusionCoinAdapterBean LIZLLL(C1034803uR c1034803uR) {
        String nextToken;
        CoinCountVideoTask countVideoTask;
        Long lLJFF = c1034803uR.LJFF();
        String strLJI = c1034803uR.LJI();
        CoinPendantConf coinPendantConfLIZIZ = c1034803uR.LIZIZ();
        if (coinPendantConfLIZIZ != null && (countVideoTask = coinPendantConfLIZIZ.getCountVideoTask()) != null) {
            nextToken = countVideoTask.getNextToken();
        } else {
            nextToken = null;
        }
        return new FusionCoinAdapterBean(lLJFF, strLJI, nextToken, c1034803uR.LIZIZ(), c1034803uR.LIZLLL(), C1135790fYM.LIZIZ.getPageList(), Intrinsics.areEqual(C04CT.LIZ, Boolean.TRUE), c1034803uR.LIZJ(), "source_origin_info", 0, null, null, null, -1, null);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void doOriginClick(Context context) {
        String strLJFF;
        C1107600eot value;
        Context currentActivity = context;
        try {
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            Object obj2 = null;
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            C0UKK c0ukk = (C0UKK) obj;
            if (c0ukk != null && (value = c0ukk.getValue()) != null) {
                strLJFF = value.LJFF();
            } else {
                strLJFF = null;
            }
            if (currentActivity == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
                currentActivity = ActivityStack.getTopActivity();
            }
            if (strLJFF != null && strLJFF.length() != 0 && currentActivity != null) {
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class));
                if (obj3 == null) {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inject not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class).getQualifiedName());
                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                }
                if (obj3 instanceof InterfaceC1039503vC) {
                    obj2 = obj3;
                }
                InterfaceC1039503vC interfaceC1039503vC = (InterfaceC1039503vC) obj2;
                if (interfaceC1039503vC != null) {
                    interfaceC1039503vC.LIZ(currentActivity, strLJFF, "coin_pendant_view", null, null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.fus.FusionCoinAdapterImpl", "doOriginClick", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryJumpToTaskPage: parse extra err, ");
            sb3.append(th);
            ALog.e("FusionCoinAdapterImpl", StringBuilderCache.release(sb3));
        }
        LIZIZ().LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void requestPendantData(Function1<? super FusionCoinAdapterBean, Unit> callback) throws ExecutionException, InterruptedException {
        String strLJIJ;
        Boolean bool;
        List<String> listLIZLLL;
        C964640b6J assistantGuide;
        Intrinsics.checkNotNullParameter(callback, "callback");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1107600eot c1107600eot = this.LJI;
            C964640b6J assistantGuide2 = null;
            if (c1107600eot != null) {
                strLJIJ = c1107600eot.LJIJ();
            } else {
                strLJIJ = null;
            }
            if (!Intrinsics.areEqual(strLJIJ, "pendant")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pendant not show coinData:");
                sb.append(this.LJI);
                C1137170faa.LIZ(4, "FusionCoinAdapterImpl", StringBuilderCache.release(sb));
                callback.invoke(null);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1037303uq.LIZ = (jCurrentTimeMillis - ((28800000 + jCurrentTimeMillis) % 86400000)) / 86400000;
            Server.CoinApi coinApi = Server.LIZ;
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new CoinGetTaskRequestTagHelper$getRequestTag$buildBDNetworkTag$1(C1107890epM.LIZ)).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            String str = (String) second;
            String launchMode = CoinStrategyParamsServiceImpl.LIZ().getLaunchMode();
            String pendantFoldState = C04CE.LIZIZ.getPendantFoldState();
            if (CoinHideManager.LIZ) {
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
            C1033403uD c1033403uD = coinApi.getTask(str, LiveAudienceAvatarConfig.DEFAULT, launchMode, "", pendantFoldState, bool).get();
            if (c1033403uD != null && c1033403uD.LJ()) {
                FusionCoinAdapterBean fusionCoinAdapterBeanLIZLLL = LIZLLL(c1033403uD.LIZ());
                this.LIZJ = fusionCoinAdapterBeanLIZLLL.getNextToken();
                this.LIZLLL = fusionCoinAdapterBeanLIZLLL.getSlideToken();
                callback.invoke(fusionCoinAdapterBeanLIZLLL);
                C1107940epR c1107940epR = C1107940epR.LIZIZ;
                CoinPendantConf coinPendantConfLIZIZ = c1033403uD.LIZ().LIZIZ();
                if (coinPendantConfLIZIZ != null && (assistantGuide = coinPendantConfLIZIZ.getAssistantGuide()) != null) {
                    listLIZLLL = assistantGuide.LIZLLL();
                } else {
                    listLIZLLL = null;
                }
                c1107940epR.updateTriggerGuideTypes(listLIZLLL);
                IDataAssistantService iDataAssistantServiceLIZ = DyDataAssistantService.LIZ();
                CoinPendantConf coinPendantConfLIZIZ2 = c1033403uD.LIZ().LIZIZ();
                if (coinPendantConfLIZIZ2 != null) {
                    assistantGuide2 = coinPendantConfLIZIZ2.getAssistantGuide();
                }
                iDataAssistantServiceLIZ.notifyLuckyBagGuideTime(assistantGuide2);
            } else {
                callback.invoke(null);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void notifyPositionChange(float f, float f2) {
        ((CoinPendantClientAiHelper) this.LJII.getValue()).LJIIIZ(f, f2);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportOldPendantClickEvent(boolean z, Object obj) {
        if (z) {
            LIZIZ().LJFF();
        } else {
            LIZIZ().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportOldPendantShowEvent(boolean z, Object obj) {
        if (z) {
            LIZIZ().LIZJ();
        } else {
            LIZIZ().LJI();
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void updatePendantData(Object obj, Function1<? super FusionCoinAdapterBean, Unit> callback) {
        String strLJIJ;
        C1034803uR c1034803uR;
        List<String> listLIZLLL;
        C964640b6J assistantGuide;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1107600eot c1107600eot = this.LJI;
        C964640b6J assistantGuide2 = null;
        if (c1107600eot != null) {
            strLJIJ = c1107600eot.LJIJ();
        } else {
            strLJIJ = null;
        }
        if (!Intrinsics.areEqual(strLJIJ, "pendant")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pendant not show coinData:");
            sb.append(this.LJI);
            C1137170faa.LIZ(4, "FusionCoinAdapterImpl", StringBuilderCache.release(sb));
            callback.invoke(null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1037303uq.LIZ = (jCurrentTimeMillis - ((28800000 + jCurrentTimeMillis) % 86400000)) / 86400000;
        if ((obj instanceof C1034803uR) && (c1034803uR = (C1034803uR) obj) != null) {
            FusionCoinAdapterBean fusionCoinAdapterBeanLIZLLL = LIZLLL(c1034803uR);
            this.LIZJ = fusionCoinAdapterBeanLIZLLL.getNextToken();
            this.LIZLLL = fusionCoinAdapterBeanLIZLLL.getSlideToken();
            callback.invoke(fusionCoinAdapterBeanLIZLLL);
            C1107940epR c1107940epR = C1107940epR.LIZIZ;
            CoinPendantConf coinPendantConfLIZIZ = c1034803uR.LIZIZ();
            if (coinPendantConfLIZIZ != null && (assistantGuide = coinPendantConfLIZIZ.getAssistantGuide()) != null) {
                listLIZLLL = assistantGuide.LIZLLL();
            } else {
                listLIZLLL = null;
            }
            c1107940epR.updateTriggerGuideTypes(listLIZLLL);
            IDataAssistantService iDataAssistantServiceLIZ = DyDataAssistantService.LIZ();
            CoinPendantConf coinPendantConfLIZIZ2 = c1034803uR.LIZIZ();
            if (coinPendantConfLIZIZ2 != null) {
                assistantGuide2 = coinPendantConfLIZIZ2.getAssistantGuide();
            }
            iDataAssistantServiceLIZ.notifyLuckyBagGuideTime(assistantGuide2);
            return;
        }
        callback.invoke(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dealCoinConf(X.C1107600eot r14, X.C1107670ep0 r15) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.fusion.FusionCoinAdapterImpl.dealCoinConf(X.0eot, X.0ep0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void doneTask(boolean z, Function1<? super FusionCoinAdapterBean, Unit> callback) throws ExecutionException, InterruptedException {
        String strLJII;
        String str;
        C1107600eot c1107600eot;
        T tSubscribe;
        String str2;
        C1133690fUy c1133690fUy;
        Intrinsics.checkNotNullParameter(callback, "callback");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            String str3 = "";
            String strLJII2 = null;
            if (z) {
                C1134720fWd c1134720fWdLJIIIIZZ = LuckyBirdServiceImpl.LIZ().LJIIIIZZ();
                if (c1134720fWdLJIIIIZZ != null && (c1133690fUy = c1134720fWdLJIIIIZZ.LIZ) != null) {
                    strLJII2 = c1133690fUy.LJII();
                }
                if (Intrinsics.areEqual(strLJII2, "auto_cash_refactor_202503") && this.LIZ) {
                    this.LIZ = false;
                    str2 = "coldstart_first";
                } else {
                    str2 = LiveAudienceAvatarConfig.DEFAULT;
                }
                CoinRemoteServer.ICoinApi iCoinApi = CoinRemoteServer.LIZ;
                String str4 = this.LIZLLL;
                if (str4 != null) {
                    str3 = str4;
                }
                tSubscribe = CoinRemoteServer.LIZIZ(str3, str2).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25((Function1) callback, (Function1<? super FusionCoinAdapterBean, Unit>) this, (FusionCoinAdapterImpl) 61), 135), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(callback, (Function1<? super RemoteViews, Unit>) 235), 135));
            } else {
                Server.CoinApi coinApi = Server.LIZ;
                String str5 = this.LIZJ;
                if (str5 == null) {
                    str5 = "";
                }
                C1039703vE.LIZ.getClass();
                Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                if (obj == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inject not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                }
                if (!(obj instanceof C0UKK)) {
                    obj = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                if (interfaceC1103330ei0 == null || (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) == null || (strLJII = c1107600eot.LJII()) == null) {
                    strLJII = "";
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = (jCurrentTimeMillis - ((28800000 + jCurrentTimeMillis) % 86400000)) / 86400000;
                if (j > C1037303uq.LIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C1037303uq.LIZ = j;
                C1033403uD c1033403uD = coinApi.uploadTask(LiveAudienceAvatarConfig.DEFAULT, str5, strLJII, str, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode(), C04CE.LIZIZ.getPendantFoldState()).get();
                if (c1033403uD != null) {
                    if (c1033403uD.LJ()) {
                        LIZIZ().LJ();
                        FusionCoinAdapterBean fusionCoinAdapterBeanLIZLLL = LIZLLL(c1033403uD.LIZ());
                        this.LIZJ = fusionCoinAdapterBeanLIZLLL.getNextToken();
                        callback.invoke(fusionCoinAdapterBeanLIZLLL);
                    } else {
                        callback.invoke(null);
                    }
                    tSubscribe = Unit.INSTANCE;
                } else {
                    callback.invoke(null);
                    tSubscribe = Unit.INSTANCE;
                }
            }
            callResult.value = tSubscribe;
        }
        callScope.getCallResult();
    }
}
