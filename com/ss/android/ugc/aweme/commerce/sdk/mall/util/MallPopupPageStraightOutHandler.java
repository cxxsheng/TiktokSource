package com.ss.android.ugc.aweme.commerce.sdk.mall.util;

import O.O;
import X.AnonymousClass0000;
import X.C02EJ;
import X.C02EM;
import X.C0N2Y;
import X.C0N30;
import X.C0NEH;
import X.C0NGB;
import X.C591760N2t;
import X.C595470NHa;
import X.C595490NHc;
import X.C595500NHd;
import X.C626502Ps;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.StorageItemDataProvider;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallDeliveryConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallDeliveryConfigAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSetting;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSettingKeva;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS111S1000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class MallPopupPageStraightOutHandler {
    public static final Lazy<IBootInfo> LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(44));
    public static final Lazy<String> LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(486));
    public final Context LIZ;
    public final Map<String, Object> LIZIZ;
    public final boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public Function0<Unit> LJI;
    public PageFinder LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public final C595470NHa LJIIJ;
    public boolean LJIIJJI;
    public final String LJIIL;
    public boolean LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final int LJIJJLI;
    public final String LJIL;
    public final C595490NHc LJJ;

    public final void LIZ() {
        IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
        if (iECStoreService != null) {
            iECStoreService.unregisterTabKitEventListener(this.LJIL);
        }
    }

    public final boolean LIZIZ() {
        if (LIZLLL() && this.LJIJJLI == 1 && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (LIZLLL() && this.LJIJJLI == 2 && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        if (!this.LJIILIIL && LIZJ()) {
            ALog.i(this.LJIIL, "加载商城");
            this.LJI.invoke();
            this.LJIILIIL = true;
        }
    }

    public final void LJIIIIZZ() {
        if (!LIZLLL()) {
            return;
        }
        LJIIIZ();
        C595470NHa c595470NHa = this.LJIIJ;
        c595470NHa.getClass();
        c595470NHa.LIZIZ = "visible";
        this.LJIIJ.LIZJ();
        C595470NHa c595470NHa2 = this.LJIIJ;
        if (!c595470NHa2.LIZJ) {
            c595470NHa2.LIZJ = true;
            c595470NHa2.LIZIZ("ec_mall_delivery_leave_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - c595470NHa2.LIZ)), TuplesKt.to("delivery_channel_tag", c595470NHa2.LIZ()), TuplesKt.to("delivery_page_type", Integer.valueOf(c595470NHa2.LJ.LJIJJLI))));
        }
    }

    public final boolean LIZLLL() {
        Integer mallDeliveryEnableNative;
        ArrayList<String> arrayList;
        JsonElement jsonElement;
        if (this.LIZ == null) {
            ALog.i(this.LJIIL, "没有context");
            return false;
        }
        Lazy lazy = MallDeliveryConfigAB.LIZ;
        MallDeliveryConfig mallDeliveryConfig = (MallDeliveryConfig) lazy.getValue();
        if (mallDeliveryConfig != null && (mallDeliveryEnableNative = mallDeliveryConfig.getMallDeliveryEnableNative()) != null && mallDeliveryEnableNative.intValue() == 1) {
            String type = this.LJIILJJIL;
            Intrinsics.checkNotNullParameter(type, "type");
            MallDeliveryConfig mallDeliveryConfig2 = (MallDeliveryConfig) lazy.getValue();
            if (mallDeliveryConfig2 == null || (arrayList = mallDeliveryConfig2.getMallDeliveryEnableTypes()) == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(type)) {
                ALog.i(this.LJIIL, "type 不在配置列表里面");
                return false;
            }
            String channel = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(channel, "channel");
            try {
                JsonObject jsonObjectLIZ = MallDeliveryConfigAB.LIZ(channel);
                if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("enable_native")) != null) {
                    if (jsonElement.getAsInt() == 1) {
                        if (this.LJIJJLI == 0) {
                            ALog.i(this.LJIIL, "没有查到对应实验的native_type");
                            return false;
                        }
                        if (Intrinsics.areEqual(this.LJIIIIZZ, "top") && C0NEH.LIZIZ) {
                            ALog.i(this.LJIIL, "热切到top，不处理");
                            return false;
                        }
                        if (!Intrinsics.areEqual(this.LJIIIIZZ, "bottom") || !C0NEH.LIZJ) {
                            return true;
                        }
                        ALog.i(this.LJIIL, "热切到bottom，不处理");
                        return false;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "ischa2ena", "java/lang/Exception", ProfileManager.VERSION);
            }
            ALog.i(this.LJIIL, "对应频道的enable_native不为1");
            return false;
        }
        ALog.i(this.LJIIL, "总开关没有开启");
        return false;
    }

    public final String LJI() {
        boolean z;
        String strLIZ = "";
        ALog.i(this.LJIIL, O.C("deliveryType ==> ", this.LJIILJJIL));
        try {
            String str = this.LJIILJJIL;
            if (Intrinsics.areEqual(str, "tabkit")) {
                strLIZ = LJII();
            } else if (Intrinsics.areEqual(str, "schema")) {
                boolean z2 = true;
                if (this.LJIILL.length() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (this.LJIILL.length() != 0) {
                        z2 = false;
                    }
                    if (!z2) {
                        String strDecode = Uri.decode(this.LJIILL);
                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                        strLIZ = C626502Ps.LIZ(3, LJ(strDecode), this.LIZLLL, this.LJ, "");
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.uti.mal15", "gscbty", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(this.LJIIL, O.C("生成schema错误", e.getMessage()));
            StackTraceElement[] stackTrace = e.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement : stackTrace) {
                ALog.i(this.LJIIL, stackTraceElement.toString());
            }
        }
        ALog.i(this.LJIIL, O.C("最后的schema为 ", strLIZ));
        return strLIZ;
    }

    public final String LJII() {
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.LJIILL.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strDecode = Uri.decode(this.LJIILL);
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{"&"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List list = (List) it2.next();
                if (list.size() >= 2) {
                    linkedHashMap.put(list.get(0), Uri.decode((String) list.get(1)));
                }
            }
            Uri uri = Uri.parse(Uri.decode(this.LJIILL));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            linkedHashMap.putAll(C626502Ps.LJI(uri));
        }
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, ? extends String>>() { // from class: X.01mm
        }.getType();
        if (this.LJIIZILJ.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Object objFromJson = GsonProtectorUtils.fromJson(gson, this.LJIIZILJ, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            linkedHashMap.putAll((Map) objFromJson);
        }
        if (this.LJIJ.length() > 0) {
            Object objFromJson2 = GsonProtectorUtils.fromJson(gson, this.LJIJ, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
            linkedHashMap.putAll((Map) objFromJson2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (linkedHashMap.containsKey("entrance_info") && linkedHashMap.get("entrance_info") != null) {
            String str = (String) linkedHashMap.get("entrance_info");
            if (str == null) {
                str = "";
            }
            Object objFromJson3 = GsonProtectorUtils.fromJson(gson, Uri.decode(str), type);
            Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
            linkedHashMap2.putAll((Map) objFromJson3);
        }
        linkedHashMap2.put("ecom_scene_id", LJFF(this.LIZ, this.LJ));
        linkedHashMap.put("entrance_info", GsonProtectorUtils.toJson(gson, linkedHashMap2));
        if (this.LJIJJLI == 2) {
            linkedHashMap.put("page_modal", "0");
        } else {
            linkedHashMap.put("page_modal", ProfileManager.VERSION);
        }
        if (linkedHashMap.containsKey("enter_from")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append('.');
            sb.append(this.LJ);
            sb.append('.');
            String str2 = (String) linkedHashMap.get("enter_from");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            linkedHashMap.put("enter_from", StringBuilderCache.release(sb));
        }
        LJIIJ(linkedHashMap);
        linkedHashMap.put("disable_up_full_screen", "0");
        linkedHashMap.put("disable_pull_down_close", "0");
        linkedHashMap.put("lifecycle_listener_id", this.LJIL);
        LJIILIIL(linkedHashMap);
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://ecom_tabkit").buildUpon();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return C626502Ps.LIZ(3, string, this.LIZLLL, this.LJ, "");
    }

    public final boolean LJIIJJI() {
        int asInt;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        JsonElement jsonElement2;
        String str = "";
        try {
            if (!LIZLLL()) {
                ALog.i(this.LJIIL, "引流直出条件不满足");
                return false;
            }
            String strLJI = LJI();
            if (strLJI.length() == 0) {
                ALog.i(this.LJIIL, "没有生成最后的schema");
                return false;
            }
            ALog.i(this.LJIIL, "准备打开");
            PageFinder pageFinder = this.LJII;
            if (pageFinder != null) {
                if (Intrinsics.areEqual(this.LJIJJ, "")) {
                    Lazy lazy = MallDeliveryConfigAB.LIZ;
                    String channel = this.LJIILLIIL;
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    try {
                        JsonObject jsonObjectLIZ2 = MallDeliveryConfigAB.LIZ(channel);
                        if (jsonObjectLIZ2 != null && (jsonElement2 = jsonObjectLIZ2.get("btm_d")) != null) {
                            String asString = jsonElement2.getAsString();
                            if (asString != null) {
                                str = asString;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gbtmd", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    str = this.LJIJJ;
                }
                C0N2Y c0n2y = C0N2Y.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c366460.");
                sb.append(str);
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", StringBuilderCache.release(sb)), TuplesKt.to("bcm", new LinkedHashMap()));
                Context context = this.LIZ;
                c0n2y.getClass();
                strLJI = C0N2Y.LIZ(strLJI, mapMapOf, pageFinder, context, false);
            }
            String str2 = this.LJIIIZ;
            if (str2 != null && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
                mallDeliveryMonitorLJ.LJFF(str2, "real_open_time");
            }
            C0N30 c0n30 = C0N30.LIZIZ;
            Context context2 = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("deliverySessionId", this.LJIIIZ);
            linkedHashMap.put("open_type", "native");
            c0n30.LIZIZ(context2, strLJI, linkedHashMap);
            this.LJIIJJI = true;
            this.LJIIJ.LIZ = System.currentTimeMillis();
            this.LJIIJ.LIZLLL(strLJI);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MallPopupPageStraightOutHandler_open");
            TransmitHandler transmitHandler2 = transmitHandler;
            Runnable runnable = new Runnable() { // from class: X.0NHb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.a;
                    if (mallPopupPageStraightOutHandler.LIZLLL()) {
                        mallPopupPageStraightOutHandler.LJIIIZ();
                        C595470NHa c595470NHa = mallPopupPageStraightOutHandler.LJIIJ;
                        c595470NHa.getClass();
                        c595470NHa.LIZIZ = "timer";
                        mallPopupPageStraightOutHandler.LJIIJ.LIZJ();
                    }
                }
            };
            Lazy lazy2 = MallDeliveryConfigAB.LIZ;
            String channel2 = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(channel2, "channel");
            try {
                jsonObjectLIZ = MallDeliveryConfigAB.LIZ(channel2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "glazloti", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("delivery_lazy_load_time")) != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = ReportExperiment.REPORT_RANDOM_MAX;
            }
            transmitHandler2.postDelayed(runnable, asInt);
            IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
            if (iECStoreService != null) {
                iECStoreService.registerTabKitEventListener(this.LJIL, this.LJJ);
            }
            return true;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.uti.mal15", "op", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(Map<String, String> map) {
        String str;
        String str2 = this.LJIIIZ;
        if (str2 != null) {
            map.put("delivery_session_id", str2);
        }
        Object obj = this.LIZIZ.get("delivery_channel_tag");
        if ((obj instanceof String) && obj != null) {
            map.put("delivery_channel_tag", obj);
        }
        if (this.LJIJJLI == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("auto_half_page", str);
    }

    public final void LJIILIIL(Map<String, String> map) {
        map.put("mall_homepage_popup", "2");
        map.put("mall_homepage_open_time", this.LJFF);
        map.put("mall_open_page_time", String.valueOf(System.currentTimeMillis()));
        map.put("mall_click_enter_time", this.LJIJI);
        map.putAll(C0NGB.LIZJ());
    }

    public final void LJIIL(Map<String, Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        if (this.LJIIJJI && LIZJ()) {
            queryMap.put("native_open_full_popup_page", 1);
        } else {
            queryMap.put("native_open_full_popup_page", 0);
        }
        if (this.LJIIJJI && LIZIZ()) {
            queryMap.put("native_open_7_popup_page", 1);
        } else {
            queryMap.put("native_open_7_popup_page", 0);
        }
        queryMap.put("marketing_compensate", 1);
        queryMap.putAll(C0NGB.LIZJ());
    }

    public final String LJ(String str) {
        boolean z;
        String strRelease;
        boolean z2;
        boolean z3;
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(C626502Ps.LJI(uri));
        String str2 = mutableMap.get("enter_from");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append('.');
            sb.append(this.LJ);
            sb.append('.');
            sb.append(Uri.decode(str2));
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append('.');
            sb2.append(this.LJ);
            strRelease = StringBuilderCache.release(sb2);
        }
        mutableMap.put("enter_from", strRelease);
        String strLJFF = LJFF(this.LIZ, this.LJ);
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, ? extends String>>() { // from class: X.01ml
        }.getType();
        String str4 = mutableMap.get("entrance_info");
        if (str4 == null) {
            str4 = "";
        }
        if (str4.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            String asString = ((JsonObject) GsonProtectorUtils.fromJson(gson, str4, JsonObject.class)).get("ecom_scene_id").getAsString();
            if (asString == null) {
                asString = "";
            }
            if (asString.length() > 0 && !Intrinsics.areEqual(asString, strLJFF)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strLJFF);
                sb3.append(',');
                sb3.append(asString);
                strLJFF = StringBuilderCache.release(sb3);
            }
        } else {
            String str5 = mutableMap.get("ecom_scene_id");
            if (str5 == null) {
                str5 = "";
            }
            if (str5.length() > 0 && !Intrinsics.areEqual(str5, strLJFF)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strLJFF);
                sb4.append(',');
                sb4.append(str5);
                strLJFF = StringBuilderCache.release(sb4);
            }
        }
        mutableMap.put("entrance_info", GsonProtectorUtils.toJson(gson, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_scene_id", strLJFF))));
        LJIIJ(mutableMap);
        if (this.LJIIZILJ.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            Object objFromJson = GsonProtectorUtils.fromJson(gson, this.LJIIZILJ, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            mutableMap.putAll((Map) objFromJson);
        }
        if (this.LJIJ.length() > 0) {
            Object objFromJson2 = GsonProtectorUtils.fromJson(gson, this.LJIJ, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
            mutableMap.putAll((Map) objFromJson2);
        }
        LJIILIIL(mutableMap);
        mutableMap.put("lifecycle_listener_id", this.LJIL);
        String str6 = mutableMap.get("url");
        if (str6 == null) {
            str6 = "";
        }
        if (str6.length() > 0) {
            mutableMap.put("url", LJ(str6));
        }
        String str7 = mutableMap.get("surl");
        if (str7 != null) {
            str3 = str7;
        }
        if (str3.length() > 0) {
            mutableMap.put("surl", LJ(str3));
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (Map.Entry<String, String> entry : mutableMap.entrySet()) {
            builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderClearQuery.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LJFF(Context context, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecom_scene_id_storage_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Object obj = new StorageItemDataProvider(context).LIZ(CollectionsKt__CollectionsJVMKt.listOf(strRelease)).get(strRelease);
        if (obj == null) {
            obj = "";
        }
        if (!(obj instanceof String) || (str2 = (String) obj) == null) {
            return "1099,1031";
        }
        return str2;
    }

    /* JADX WARN: Type inference failed for: r0v108, types: [X.0NHc] */
    public MallPopupPageStraightOutHandler(Context context, Map<String, ? extends Object> routeParams) {
        String str;
        Object objFromJson;
        Object hostSettings;
        Object objFromJson2;
        String str2;
        String string;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(routeParams, "routeParams");
        this.LIZ = context;
        this.LIZIZ = routeParams;
        this.LIZJ = C591760N2t.LIZIZ.getIHybridHostUserService().isLogin();
        String str7 = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = String.valueOf(System.currentTimeMillis());
        this.LJI = AFLambdaS311S0000000_14.get$arr$(584);
        this.LJIIIIZZ = "";
        Object obj = routeParams.get("delivery_session_id");
        Object valueByKey = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.LJIIIZ = str;
        this.LJIIJ = new C595470NHa(this);
        this.LJIIL = "[BigTotoro]";
        Object obj2 = routeParams.get("delivery_type");
        this.LJIILJJIL = (!(obj2 instanceof String) || (str6 = (String) obj2) == null) ? "" : str6;
        Object obj3 = routeParams.get("delivery_value");
        this.LJIILL = (!(obj3 instanceof String) || (str5 = (String) obj3) == null) ? "" : str5;
        Object obj4 = routeParams.get("delivery_channel_tag");
        String str8 = (!(obj4 instanceof String) || (str8 = (String) obj4) == null) ? "" : str8;
        this.LJIILLIIL = str8;
        Object obj5 = routeParams.get("delivery_extra_params");
        this.LJIIZILJ = (!(obj5 instanceof String) || (str4 = (String) obj5) == null) ? "" : str4;
        Object obj6 = routeParams.get("passthrough_extra_params");
        this.LJIJ = (!(obj6 instanceof String) || (str3 = (String) obj6) == null) ? "" : str3;
        Object obj7 = routeParams.get("mall_click_enter_time");
        this.LJIJI = (obj7 == null || (string = obj7.toString()) == null) ? "" : string;
        Object obj8 = routeParams.get("delivery_btm_d");
        if ((obj8 instanceof String) && (str2 = (String) obj8) != null) {
            str7 = str2;
        }
        this.LJIJJ = str7;
        Lazy lazy = MallDeliveryConfigAB.LIZ;
        int iIntValue = 0;
        if (str8.length() != 0) {
            try {
                OptSetting optSetting = OptSetting.LIZ;
                String strConcat = str8.concat("_native_type");
                Integer num = 1;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
                    if (!copyOnWriteArraySet.contains(strConcat)) {
                        copyOnWriteArraySet.add(strConcat);
                    }
                    optSetting.getClass();
                    if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                        OptSettingKeva.LJ();
                    }
                    if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                        if (OptSettingKeva.LIZ(strConcat)) {
                            try {
                                valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), strConcat, num.intValue(), false));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        } else if (OptSettingKeva.LIZIZ(strConcat)) {
                            if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey(strConcat)) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14(strConcat, 3));
                            }
                            valueByKey = C02EM.LJ.LJ(strConcat);
                        } else {
                            valueByKey = num;
                        }
                    } else {
                        valueByKey = ConfigCenter.getInstance().getValueByKey(strConcat, false);
                    }
                    if (!(valueByKey instanceof JsonElement)) {
                        if (!(valueByKey instanceof Integer)) {
                            if (valueByKey != null) {
                                EnsureManager.ensureNotReachHere("OptSettings-zyh: " + strConcat + " type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                                try {
                                    objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                                    Intrinsics.checkNotNull(objFromJson2);
                                    valueByKey = objFromJson2;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: " + strConcat + " type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                                }
                            }
                            valueByKey = num;
                        }
                    } else {
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    hostSettings = OptSettingManager.getHostSettings(strConcat, valueByKey, num);
                } else {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
                    if (!copyOnWriteArraySet2.contains(strConcat)) {
                        copyOnWriteArraySet2.add(strConcat);
                    }
                    optSetting.getClass();
                    if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                        OptSettingKeva.LJ();
                    }
                    if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                        if (OptSettingKeva.LIZ(strConcat)) {
                            try {
                                valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), strConcat, num.intValue(), false));
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            }
                        } else if (OptSettingKeva.LIZIZ(strConcat)) {
                            if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey(strConcat)) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14(strConcat, 3));
                            }
                            valueByKey = C02EM.LJ.LJ(strConcat);
                        } else {
                            valueByKey = num;
                        }
                    } else {
                        valueByKey = ConfigCenter.getInstance().getValueByKey(strConcat, false);
                    }
                    if (!(valueByKey instanceof JsonElement)) {
                        hostSettings = num;
                        if (valueByKey instanceof Integer) {
                            hostSettings = valueByKey;
                        } else if (valueByKey != null) {
                            EnsureManager.ensureNotReachHere("OptSettings-zyh: " + strConcat + " type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                            try {
                                objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                                Intrinsics.checkNotNull(objFromJson);
                                hostSettings = objFromJson;
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: " + strConcat + " type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                                hostSettings = num;
                            }
                        }
                    } else {
                        try {
                            objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson);
                            hostSettings = objFromJson;
                        } catch (Exception e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
                            hostSettings = num;
                        }
                    }
                }
                iIntValue = ((Number) hostSettings).intValue();
            } catch (Exception e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.com2.sd.ma.ab.mal2", "gpagty", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.LJIJJLI = iIntValue;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        this.LJIL = string2;
        this.LJJ = new C595500NHd() { // from class: X.0NHc
            @Override // com.bytedance.android.ec.store.api.ITabKitEventListener
            public final void onLoadFinish() {
                MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.LIZ;
                if (mallPopupPageStraightOutHandler.LIZLLL()) {
                    mallPopupPageStraightOutHandler.LJIIIZ();
                    C595470NHa c595470NHa = mallPopupPageStraightOutHandler.LJIIJ;
                    c595470NHa.getClass();
                    c595470NHa.LIZIZ = "delivery_rendered";
                    mallPopupPageStraightOutHandler.LJIIJ.LIZJ();
                }
            }
        };
    }
}
