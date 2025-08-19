package com.bytedance.android.shopping.anchorv4.schemav2;

import X.C0CU7;
import X.C2399551Ipq;
import X.C280700Asb;
import X.C318440CTn;
import X.C322150CdG;
import X.C324210Cga;
import X.C325680Cix;
import X.C327570Cm0;
import X.C333150Cv0;
import X.C333840Cw7;
import X.C334320Cwt;
import X.C335160CyF;
import X.C335170CyG;
import X.C335320CyV;
import X.C335350CyY;
import X.C335450Cyi;
import X.C335560Cyt;
import X.C335570Cyu;
import X.C335610Cyy;
import X.C335620Cyz;
import X.C335630Cz0;
import X.C335640Cz1;
import X.C335650Cz2;
import X.C335720Cz9;
import X.C335730CzA;
import X.C335750CzC;
import X.C335980CzZ;
import X.C337110D3i;
import X.C337620D5h;
import X.C346720Dbn;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.repository.api.SchemaPackRequest;
import com.bytedance.android.shopping.anchorv4.components.WindowConfig;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.ECShareFission;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpSchemaProcessor {
    public final Context LIZ;
    public final Uri LIZIZ;
    public JSONObject LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public String LJIILJJIL;

    public final C335720Cz9 LJ() {
        return (C335720Cz9) this.LJIIIZ.getValue();
    }

    public final C335610Cyy LJFF() {
        return (C335610Cyy) this.LJ.getValue();
    }

    public final C335160CyF LJI() {
        return (C335160CyF) this.LJI.getValue();
    }

    public final C335320CyV LJII() {
        return (C335320CyV) this.LJIIIIZZ.getValue();
    }

    public final C335560Cyt LJIIIIZZ() {
        return (C335560Cyt) this.LJII.getValue();
    }

    public final C335450Cyi LJIIJ() {
        return (C335450Cyi) this.LJIIJJI.getValue();
    }

    public final C335620Cyz LJIIJJI() {
        return (C335620Cyz) this.LJIIJ.getValue();
    }

    public final C335170CyG LJIIL() {
        return (C335170CyG) this.LIZLLL.getValue();
    }

    public final C335640Cz1 LJIILJJIL() {
        return (C335640Cz1) this.LJFF.getValue();
    }

    public final boolean LJIILL() {
        String str = LJFF().LJFF;
        if ((str != null && C337620D5h.LIZJ(str)) || TextUtils.equals(LJI().LIZLLL, "live")) {
            return true;
        }
        return false;
    }

    public final SchemaPackRequest LIZJ() {
        return new SchemaPackRequest(ProfileManager.VERSION, LJIIL().LIZJ(), LJFF().LIZJ(), LJI().LIZJ(), LJIILJJIL().LIZJ(), LJ().LIZJ(), LJIIIIZZ().LIZJ(), LJII().LIZJ(), LJIIJJI().LIZJ(), LJIIJ().LIZIZ(), ((PdpSchemaParam) this.LJIIL.getValue()).LIZJ(), "2.24", this.LJIILJJIL, null);
    }

    public final JSONObject LJIIIZ() {
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(LJIIL().LIZJ, LJIIL().LIZJ());
            jSONObject2.put(LJFF().LIZJ, LJFF().LIZJ());
            jSONObject2.put(LJIILJJIL().LIZJ, LJIILJJIL().LIZJ());
            jSONObject2.put(LJI().LIZJ, LJI().LIZJ());
            jSONObject2.put(LJIIIIZZ().LIZJ, LJIIIIZZ().LIZJ());
            jSONObject2.put(LJII().LIZJ, LJII().LIZJ());
            jSONObject2.put(LJ().LIZJ, LJ().LIZJ());
            jSONObject2.put(LJIIJJI().LJ, LJIIJJI().LIZJ());
            jSONObject2.put(LJIIJ().LJI, LJIIJ().LIZIZ());
            jSONObject2.put(((C335730CzA) this.LJIIL.getValue()).LIZJ, ((PdpSchemaParam) this.LJIIL.getValue()).LIZJ());
            this.LIZJ = jSONObject2;
            return jSONObject2;
        }
        return jSONObject;
    }

    public final String LJIILIIL() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
        return eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(string, "product_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIIL().LIZJ())), "biz_context", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF().LIZJ())), "user_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIILJJIL().LIZJ())), "chain_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJI().LIZJ())), "custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIIIIZZ().LIZJ())), "client_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJII().LIZJ())), "pass_through", LJIIJ().LIZIZ().toString());
    }

    public final void LIZ(PdpCustomizableParams params) {
        String strTakeIfNotEmpty;
        String strTakeIfNotEmpty2;
        String strTakeIfNotEmpty3;
        String strTakeIfNotEmpty4;
        String strTakeIfNotEmpty5;
        String strTakeIfNotEmpty6;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer fullMode = params.getFullMode();
        if (fullMode != null) {
            LJII().LIZ(Integer.valueOf(fullMode.intValue()), "full_mode");
        }
        Integer heightPercent = params.getHeightPercent();
        if (heightPercent != null) {
            LJII().LIZ(Integer.valueOf(heightPercent.intValue()), "height_percent");
        }
        ((PdpSchemaParam) this.LJIIL.getValue()).LIZ(Integer.valueOf(params.isPreload() ? 1 : 0), "is_preload_req");
        String strTakeIfNotEmpty7 = StringUtilsKt.takeIfNotEmpty(params.getFollowStatus());
        if (strTakeIfNotEmpty7 != null) {
            LJIILJJIL().LIZ(strTakeIfNotEmpty7, "follow_status");
        }
        JSONObject entranceInfo = params.getEntranceInfo();
        if (entranceInfo != null) {
            LJIIJ().LJ("client.native_params.entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(entranceInfo));
        }
        String liveWindowRoomId = params.getLiveWindowRoomId();
        if (liveWindowRoomId != null && (strTakeIfNotEmpty6 = StringUtilsKt.takeIfNotEmpty(liveWindowRoomId)) != null) {
            LJII().LIZ(strTakeIfNotEmpty6, "live_window_room_id");
        }
        String coverImgUrl = params.getCoverImgUrl();
        if (coverImgUrl != null && (strTakeIfNotEmpty5 = StringUtilsKt.takeIfNotEmpty(coverImgUrl)) != null) {
            LJIIL().LIZ(strTakeIfNotEmpty5, "cover_img");
        }
        String covImageUri = params.getCovImageUri();
        if (covImageUri != null && (strTakeIfNotEmpty4 = StringUtilsKt.takeIfNotEmpty(covImageUri)) != null) {
            LJIIL().LIZ(strTakeIfNotEmpty4, "cover_img_uri");
        }
        Boolean clientCacheDisable = params.getClientCacheDisable();
        if (clientCacheDisable != null) {
            LJII().LIZ(Boolean.valueOf(clientCacheDisable.booleanValue()), "client_cache_disable");
        }
        String fractionListenerId = params.getFractionListenerId();
        if (fractionListenerId != null && (strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(fractionListenerId)) != null) {
            LJII().LIZ(strTakeIfNotEmpty3, "fraction_listener_id");
        }
        JSONObject v3EventAdditions = params.getV3EventAdditions();
        if (v3EventAdditions != null) {
            LJIIJ().LJ("client.native_params.event_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(v3EventAdditions));
        }
        String enterFrom = params.getEnterFrom();
        if (enterFrom != null && (strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(enterFrom)) != null) {
            LJI().LIZ(strTakeIfNotEmpty2, "enter_from");
        }
        String sceneTransitionData = params.getSceneTransitionData();
        if (sceneTransitionData != null) {
            LJII().LIZ(sceneTransitionData, "scene_transition_data");
        }
        String sourceBtmToken = params.getSourceBtmToken();
        if (sourceBtmToken != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(sourceBtmToken)) != null) {
            this.LJIILJJIL = strTakeIfNotEmpty;
        }
    }

    public final V4NativeParams LIZIZ(long j) {
        boolean zBooleanValue;
        boolean z;
        boolean zBooleanValue2;
        int iIntValue;
        boolean z2;
        String strOptString;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIIJ().LIZJ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Boolean bool = LJII().LIZLLL;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zLJIILL = LJIILL();
        if (LJIILL() && Intrinsics.areEqual(LJI().LJIILIIL, "live_list_card") && !Intrinsics.areEqual(LJIIJ().LIZLLL.optString("live_list_channel"), "ecom_coupon_use")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = LJI().LJIILIIL;
        String str3 = LJIIL().LIZLLL;
        String str4 = LJFF().LIZLLL;
        String str5 = LJIIL().LJII;
        String str6 = LJII().LJIJI;
        String str7 = LJII().LJIIJ;
        if (str7 == null || !C337620D5h.LIZJ(str7)) {
            str7 = LJFF().LJFF;
        }
        String str8 = LJIIL().LJFF;
        String str9 = LJIIL().LJI;
        String str10 = LJI().LIZLLL;
        String str11 = LJII().LJIIIIZZ;
        WireFrameSchemaInfo wireFrameSchemaInfo = LJIIL().LJIIIIZZ;
        ECSceneTransitionData eCSceneTransitionData = LJII().LJIIZILJ;
        Boolean bool2 = LJIIJJI().LIZJ;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        Integer num = LJII().LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String str12 = LJII().LJIJ;
        boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(LJII().LJIIJJI);
        C335160CyF c335160CyFLJI = LJI();
        if (Intrinsics.areEqual(c335160CyFLJI.LJIIJ, "guess_you_like_product") && Intrinsics.areEqual(c335160CyFLJI.LIZLLL, "product_flow_page")) {
            z2 = true;
        } else {
            z2 = false;
        }
        C324210Cga c324210Cga = WindowConfig.Companion;
        Context context = this.LIZ;
        Boolean bool3 = LJII().LJ;
        String str13 = LJII().LJIIJ;
        Boolean bool4 = LJII().LJIIL;
        boolean zLJIILL2 = LJIILL();
        Boolean bool5 = LJII().LJIIJJI;
        Boolean bool6 = LJII().LIZLLL;
        c324210Cga.getClass();
        WindowConfig windowConfigLIZ = C324210Cga.LIZ(context, bool3, str13, bool4, zLJIILL2, bool5, bool6);
        C0CU7 c0cu7 = C0CU7.LIZ;
        Context context2 = this.LIZ;
        c0cu7.getClass();
        Map mapLIZ = C0CU7.LIZ(context2);
        Map mapLIZJ = C0CU7.LIZJ(this.LIZ);
        int screenWidth = UIUtils.getScreenWidth(this.LIZ);
        int screenHeight = UIUtils.getScreenHeight(this.LIZ);
        ECAnchorV3ExtraData eCAnchorV3ExtraData = new ECAnchorV3ExtraData(Long.valueOf(j), false, null, LJIIL().LJII);
        String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
        String str14 = LJII().LJIIIZ;
        int iLJI = C337620D5h.LJI(LJII().LJFF);
        int iLJI2 = C337620D5h.LJI(LJII().LJIILLIIL);
        JSONObject jSONObject = LJIIIIZZ().LJ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("ad_ui_control_param");
        } else {
            strOptString = null;
        }
        AdNationalTaskInfo adNationalTaskInfo = new AdNationalTaskInfo(LJIIL().LIZLLL, LJIIL().LJ, LJI().LIZLLL, LJI().LJIIIZ, LJFF().LJ);
        ECShareFission eCShareFission = new ECShareFission(LJII().LJIILIIL, LJII().LJIILJJIL);
        C335560Cyt c335560CytLJIIIIZZ = LJIIIIZZ();
        c335560CytLJIIIIZZ.getClass();
        JSONObject jSONObject2 = c335560CytLJIIIIZZ.LJ;
        if (jSONObject2 != null) {
            boolValueOf = Boolean.valueOf(jSONObject2.optBoolean("is_from_ad", false));
        } else {
            boolValueOf = null;
        }
        Integer numValueOf = Integer.valueOf(C337620D5h.LJIILIIL(boolValueOf));
        JSONObject jSONObject3 = c335560CytLJIIIIZZ.LJ;
        if (jSONObject3 != null) {
            boolValueOf2 = Boolean.valueOf(jSONObject3.optBoolean("enable_common_ad_track", false));
        } else {
            boolValueOf2 = null;
        }
        if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        return new V4NativeParams(zBooleanValue, zLJIILL, z, str3, str4, str5, str6, str7, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, zLJIIIIZZ, str10, str2, null, eCShareFission, new ECAdLogParams(numValueOf, str), mapLIZ, mapLIZJ, z2, str8, str9, false, str11, eCSceneTransitionData, wireFrameSchemaInfo, zBooleanValue2, iIntValue, strOptString, windowConfigLIZ, str12, null, null, Integer.valueOf(screenWidth), Integer.valueOf(screenHeight), eCAnchorV3ExtraData, currentUserId, str14, iLJI, adNationalTaskInfo, this.LJIILJJIL, null, null, Integer.valueOf(iLJI2), false, null, this.LIZIZ.getQueryParameter("pendant_params"), LJI().LJIILLIIL, LJII().LJIJJ);
    }

    public PdpSchemaProcessor(Context context, Uri pdpSchema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdpSchema, "pdpSchema");
        this.LIZ = context;
        this.LIZIZ = pdpSchema;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 402));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 394));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 403));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 395));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 397));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 396));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 393));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 401));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 399));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 398));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 400));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object] */
    public final void LIZLLL(String str, boolean z) throws JSONException {
        List<PassThroughStruct> arrayList;
        Object shopSetting;
        Object obj;
        Object obj2;
        Object objValueOf;
        Object objValueOf2;
        Map mapEmptyMap;
        float fFloatValue;
        boolean z2;
        Object objCreateFailure;
        ECAdInfo latestRecommendFeedAdInfo$default;
        String logExtra;
        String strTakeIfNotEmpty;
        Long longOrNull;
        List<String> to;
        String strFilterEntranceInfoInLocalTest;
        LJIIL().LJ();
        C335610Cyy c335610CyyLJFF = LJFF();
        c335610CyyLJFF.LIZLLL = c335610CyyLJFF.LIZJ().optString("item_id");
        c335610CyyLJFF.LJ = c335610CyyLJFF.LIZJ().optString("author_id");
        c335610CyyLJFF.LJFF = c335610CyyLJFF.LIZJ().optString("live_room_id");
        c335610CyyLJFF.LIZJ().optString("sec_author_id");
        C335640Cz1 c335640Cz1LJIILJJIL = LJIILJJIL();
        c335640Cz1LJIILJJIL.LIZLLL = Integer.valueOf(c335640Cz1LJIILJJIL.LIZJ().optInt("follow_status"));
        LJI().LJ();
        C335560Cyt c335560CytLJIIIIZZ = LJIIIIZZ();
        c335560CytLJIIIIZZ.LIZLLL = c335560CytLJIIIIZZ.LIZJ().optJSONObject("cps_params");
        c335560CytLJIIIIZZ.LJ = c335560CytLJIIIIZZ.LIZJ().optJSONObject("ad_params");
        LJII().LJ();
        LJ().getClass();
        LJIIJJI().getClass();
        C335450Cyi c335450CyiLJIIJ = LJIIJ();
        c335450CyiLJIIJ.getClass();
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            JSONArray jSONArrayLIZIZ = c335450CyiLJIIJ.LIZIZ();
            int length = jSONArrayLIZIZ.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLIZIZ, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                try {
                    PassThroughStruct passThroughStruct = (PassThroughStruct) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new TypeToken<PassThroughStruct>() { // from class: X.02HR
                    }.getType());
                    if (passThroughStruct != null && (to = passThroughStruct.getTo()) != null && to.contains("client.native_params.entrance_info")) {
                        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
                        if (iEntranceInfoService != null) {
                            strFilterEntranceInfoInLocalTest = iEntranceInfoService.filterEntranceInfoInLocalTest(passThroughStruct.getData());
                        } else {
                            strFilterEntranceInfoInLocalTest = null;
                        }
                        String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(strFilterEntranceInfoInLocalTest);
                        if (strTakeIfNotEmpty2 == null) {
                            strTakeIfNotEmpty2 = passThroughStruct.getData();
                        }
                        KtSafeMethodExtensionKt.safePut(jSONObject, "data", strTakeIfNotEmpty2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.sch1.pdp2", "filenti", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        try {
            Object objFromJson = new Gson().fromJson(c335450CyiLJIIJ.LIZIZ().toString(), new TypeToken<List<? extends PassThroughStruct>>() { // from class: X.02FV
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) objFromJson);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.sch1.pdp2", "sanatp", "java/lang/Exception", ProfileManager.VERSION);
            arrayList = new ArrayList<>();
        }
        c335450CyiLJIIJ.LJFF = arrayList;
        for (PassThroughStruct passThroughStruct2 : arrayList) {
            List<String> to2 = passThroughStruct2.getTo();
            if (to2 != null) {
                for (String str2 : to2) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -1559663180) {
                        if (iHashCode != 838197103) {
                            if (iHashCode == 2135765448 && str2.equals("custom_params.ad_params")) {
                                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(passThroughStruct2.getData());
                                if (jSONObjectLJIJI == null) {
                                    jSONObjectLJIJI = new JSONObject();
                                }
                                c335450CyiLJIIJ.LJ = jSONObjectLJIJI;
                            }
                        } else if (str2.equals("client.native_params.event_additions")) {
                            JSONObject jSONObject2 = c335450CyiLJIIJ.LIZJ;
                            C280700Asb.LIZIZ(jSONObject2, C337620D5h.LJIIZILJ(passThroughStruct2.getData()), false);
                            c335450CyiLJIIJ.LIZJ = jSONObject2;
                        }
                    } else if (str2.equals("client.native_params.entrance_info")) {
                        JSONObject jSONObject3 = c335450CyiLJIIJ.LIZLLL;
                        C280700Asb.LIZIZ(jSONObject3, C337620D5h.LJIIZILJ(passThroughStruct2.getData()), false);
                        c335450CyiLJIIJ.LIZLLL = jSONObject3;
                    }
                }
            }
        }
        this.LJIIL.getValue().getClass();
        C335650Cz2 c335650Cz2 = (C335650Cz2) this.LJIILIIL.getValue();
        String queryParameter = c335650Cz2.LIZJ.getQueryParameter("pre_page_click_start");
        if (queryParameter != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter)) != null) {
            c335650Cz2.LJ = new C335570Cyu(Long.valueOf(longOrNull.longValue()));
        }
        String strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(this.LIZIZ.getQueryParameter("source_btm_token"));
        if (strTakeIfNotEmpty3 != null && this.LJIILJJIL == null) {
            this.LJIILJJIL = strTakeIfNotEmpty3;
        }
        String searchId = C2399551Ipq.LIZIZ.getSearchId(LJI().LIZLLL);
        if (searchId != null) {
            LJI().LIZ(searchId, "search_id");
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("iesec_new_goods_detail_edition", "6");
        C333840Cw7.LIZ.getClass();
        jSONObject4.put("iesec_detail_head_search_plan", String.valueOf(C333840Cw7.LIZIZ));
        jSONObject4.put("window_reposition", String.valueOf(BusinessSample.getIESEC_SMALL_WINDOW_REPOSITION()));
        C322150CdG.LIZ.getClass();
        jSONObject4.put("iesec_goods_detail_image_tab_optimize", String.valueOf(C322150CdG.LIZIZ));
        C318440CTn.LIZ.getClass();
        jSONObject4.put("iesec_goods_detail_optimize", String.valueOf(7));
        jSONObject4.put("iesec_pdp_bff_optimize", String.valueOf(BusinessSample.LJIJ()));
        C335750CzC.LIZ.getClass();
        jSONObject4.put("iesec_pdp_slice_gecko", String.valueOf(C335750CzC.LIZIZ));
        jSONObject4.put("iesec_saas_balance_exchange", String.valueOf(ECExperiments.LJJIJ()));
        jSONObject4.put("iesec_saas_live_replay", String.valueOf(ECExperiments.LJJIJIIJI()));
        Iterator<T> it = ECSettingKeys.getEC_SAAS_AB_KEY_LIST().iterator();
        while (true) {
            shopSetting = "";
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj3 = ExperimentEntityUtiilKt.setting(str3, String.class, "", Setting.INSTANCE.isSticky());
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting(str3, obj3, "");
                } else {
                    Object obj4 = ExperimentEntityUtiilKt.setting(str3, String.class, "", Setting.INSTANCE.isSticky());
                    if (obj4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.sch1.pdp6", "apabp", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONObject4.put(str3, shopSetting);
        }
        jSONObject4.put("iesec_saas_shop_recommend", String.valueOf(ECExperiments.LJJIJIIJIL()));
        PlayAbilityUtil.LIZ.getClass();
        jSONObject4.put("need_adapt_addr", String.valueOf(PlayAbilityUtil.LIZJ() ? 1 : 0));
        jSONObject4.put("iesec_pdp_replay_ui_opt", String.valueOf(C325680Cix.LIZ));
        jSONObject4.put("iesec_header_category_b", ECSettingKeys.getEC_BIG_HEADER_WHITE_LIST_B());
        boolean z3 = C335630Cz0.LIZ;
        jSONObject4.put("iesec_chunk_not_include_service_panel", String.valueOf(BusinessSample.LJJIIJZLJL()));
        jSONObject4.put("iesec_header_category_scene", ECSettingKeys.getEC_BIG_HEADER_WHITE_LIST());
        String str4 = "0";
        if (!BusinessSample.LJIIJ()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject4.put("iesec_kol_video_evaluation_detail", obj);
        jSONObject4.put("iesec_pdp_find_same_opt", String.valueOf(BusinessSample.LJIJI()));
        jSONObject4.put("iesec_ecom_pdp_video_opt", String.valueOf(ECSettingKeys.getEC_PDP_FLOAT_VIDEO_OPT()));
        jSONObject4.put("iesec_ecom_live_list_ab", String.valueOf(ECExperiments.LJJIFFI()));
        jSONObject4.put("iesec_ad_brand_popup", String.valueOf(BusinessSample.LJIIIZ()));
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService == null || !iEShoppingHostService.isTabMallTabSupported()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        jSONObject4.put("iesec_aweme_tab_mall", obj2);
        jSONObject4.put("iesec_auto_coupon_opt_ab", String.valueOf(ECSettingKeys.getIESEC_AUTO_COUPON_OPT_AB()));
        jSONObject4.put("iesec_pdp_top_nav_slice", String.valueOf(C327570Cm0.LJ));
        jSONObject4.put("iesec_pdp_bottom_nav_slice", String.valueOf(C327570Cm0.LJFF));
        jSONObject4.put("iesec_pdp_new_style_top", String.valueOf(C335350CyY.LIZIZ));
        jSONObject4.put("iesec_pdp_new_style_bottom", String.valueOf(C335350CyY.LIZJ));
        jSONObject4.put("iesec_ecom_pdp_update_exp", String.valueOf(C335350CyY.LIZLLL));
        jSONObject4.put("iesec_slice_fit_width", String.valueOf(C335350CyY.LIZIZ()));
        jSONObject4.put("iesec_pdp_gallery_buy", String.valueOf(C333150Cv0.LIZ));
        Boolean bool = LJII().LIZLLL;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            objValueOf = "0";
        } else {
            objValueOf = String.valueOf(C335980CzZ.LIZIZ);
        }
        jSONObject4.put("iesec_half_pdp_head_has_comment", objValueOf);
        if (Intrinsics.areEqual(LJII().LIZLLL, bool2)) {
            objValueOf2 = "0";
        } else {
            objValueOf2 = String.valueOf(C335980CzZ.LIZJ);
        }
        jSONObject4.put("iesec_half_pdp_title_single_line", objValueOf2);
        jSONObject4.put("ec_pdp_head_view_async_scroll", String.valueOf(C334320Cwt.LJ));
        jSONObject4.put("enable_pdp_pendant_layout_new_style", String.valueOf(C334320Cwt.LJFF));
        jSONObject4.put("iesec_pdp_perf_opt_reverse_2025", BusinessSample.LJI());
        LJ().LIZ(jSONObject4, "client_abs");
        LJIIJJI().LIZLLL = Boolean.valueOf(z);
        C335320CyV c335320CyVLJII = LJII();
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        c335320CyVLJII.LIZ(Integer.valueOf(((IECHostService) eCServiceManager.getService(IECHostService.class)).getRecommendStatus() ? 1 : 0), "is_recommend_enable");
        ECLocationHelper eCLocationHelper = ECLocationHelper.INSTANCE;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        c335320CyVLJII.LIZ(Integer.valueOf(eCLocationHelper.isLocationEnabled(eCAppInfoService.getApplicationContext()) ? 1 : 0), "gps_on");
        c335320CyVLJII.LIZ(Integer.valueOf(UIUtils.getScreenWidth(this.LIZ)), "width");
        c335320CyVLJII.LIZ(Integer.valueOf(UIUtils.getScreenWidth(this.LIZ)), "height");
        C0CU7 c0cu7 = C0CU7.LIZ;
        Context context = this.LIZ;
        c0cu7.getClass();
        Map mapPlus = MapsKt__MapsKt.plus(C0CU7.LIZIZ(context), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_scene_id", LJI().LJIILL)));
        Context context2 = this.LIZ;
        if (ECSettingKeys.getECOM_PDP_PACK_DETAIL_IMG_CONSTRAINTS()) {
            mapEmptyMap = C0CU7.LIZ(context2);
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String jsonOrNull = JsonUtil.INSTANCE.toJsonOrNull(MapsKt__MapsKt.plus(mapPlus, mapEmptyMap));
        if (jsonOrNull != null) {
            c335320CyVLJII.LIZ(jsonOrNull, "pack_api_images_constraint");
        }
        c335320CyVLJII.LIZ(Boolean.valueOf(eCAppInfoService.fontLargeScale()), "large_font_scale");
        Float currentFontScale = eCAppInfoService.getCurrentFontScale();
        if (currentFontScale != null) {
            fFloatValue = currentFontScale.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        c335320CyVLJII.LIZ(Float.valueOf(fFloatValue), "font_scale");
        String str5 = LJIIL().LJFF;
        if (str5 == null) {
            str5 = "";
        }
        c335320CyVLJII.LIZ(str5, "cover_img");
        c335320CyVLJII.LIZ(ECHybridGsonUtilKt.toJSONString(LJIIL().LJIIIIZZ), "product_pre_info");
        Device.LIZ.getClass();
        c335320CyVLJII.LIZ(Boolean.valueOf(Device.LIZ()), "is_short_screen");
        c335320CyVLJII.LIZ(Integer.valueOf(ScreenUtils.getScreenWidth2Dp()), "useful_screen_width");
        c335320CyVLJII.LIZ(Integer.valueOf(ScreenUtils.getScreenHeight2Dp()), "useful_screen_height");
        c335320CyVLJII.LIZ(String.valueOf(39600), "ecom_sdk_version");
        c335320CyVLJII.LIZ("native", "ecom_page_type");
        ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
        String appId = eCBaseHostService.getIECHostAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        c335320CyVLJII.LIZ(appId, "ecom_appid");
        if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
            z2 = false;
        } else {
            z2 = eCBaseHostService.getIECSPService().getBoolean("bff_snapshot_switch", false);
        }
        c335320CyVLJII.LIZ(Boolean.valueOf(z2), "bff_snapshot_switch");
        if (str != null) {
            c335320CyVLJII.LIZ(str, "pdp_session_id");
        }
        if (((IECHostService) eCServiceManager.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
            str4 = ProfileManager.VERSION;
        }
        c335320CyVLJII.LIZ(str4, "is_auth");
        try {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("share_control_times", String.valueOf(ECSPService.INSTANCE.getInt("share_button_bubble_times", 0)));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            c335320CyVLJII.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "native_control_flags");
            boolean z4 = C337110D3i.LIZ;
            String strLIZ = C337110D3i.LIZ(this.LIZ);
            if (strLIZ == null) {
                strLIZ = MapsKt__MapsKt.emptyMap().toString();
            }
            c335320CyVLJII.LIZ(strLIZ, "pdp_frequency_control");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.sch1.pdp6", "apclip", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        C335640Cz1 c335640Cz1LJIILJJIL2 = LJIILJJIL();
        ECUserService eCUserService = ECUserService.INSTANCE;
        c335640Cz1LJIILJJIL2.LIZ(eCUserService.getCurrentUserId(), "user_id");
        LJIILJJIL().LIZ(eCUserService.getCurrentSecUserId(), "sec_user_id");
        String strTakeIfNotEmpty4 = StringUtilsKt.takeIfNotEmpty(LJI().LJII);
        if (strTakeIfNotEmpty4 == null) {
            strTakeIfNotEmpty4 = LJIIJ().LIZLLL.optString("share_content");
        }
        String strTakeIfNotEmpty5 = StringUtilsKt.takeIfNotEmpty(LJI().LJIIIIZZ);
        if (strTakeIfNotEmpty5 == null) {
            strTakeIfNotEmpty5 = LJIIJ().LIZLLL.optString("share_object");
        }
        String strOptString = LJIIJ().LIZLLL.optString("share_previous_page");
        if (Intrinsics.areEqual(strTakeIfNotEmpty4, "product_detail")) {
            if (Intrinsics.areEqual(strTakeIfNotEmpty5, "copy") && Intrinsics.areEqual(LJI().LIZLLL, "new_h5_product_detail")) {
                C346720Dbn c346720Dbn = C346720Dbn.LIZIZ;
                if (strTakeIfNotEmpty4 == null) {
                    strTakeIfNotEmpty4 = "";
                }
                if (strTakeIfNotEmpty5 != null) {
                    shopSetting = strTakeIfNotEmpty5;
                }
                c346720Dbn.reportBack(strTakeIfNotEmpty4, shopSetting, false, LJII().LJIILL);
            } else if (Intrinsics.areEqual(strTakeIfNotEmpty5, "qr_code") && Intrinsics.areEqual(strOptString, "order_detail")) {
                C346720Dbn c346720Dbn2 = C346720Dbn.LIZIZ;
                if (strTakeIfNotEmpty4 == null) {
                    strTakeIfNotEmpty4 = "";
                }
                if (strTakeIfNotEmpty5 != null) {
                    shopSetting = strTakeIfNotEmpty5;
                }
                c346720Dbn2.reportBack(strTakeIfNotEmpty4, shopSetting, false, LJII().LJIILL);
            } else if (Intrinsics.areEqual(strTakeIfNotEmpty5, "share_to_story")) {
                C346720Dbn c346720Dbn3 = C346720Dbn.LIZIZ;
                if (strTakeIfNotEmpty4 == null) {
                    strTakeIfNotEmpty4 = "";
                }
                if (strTakeIfNotEmpty5 != null) {
                    shopSetting = strTakeIfNotEmpty5;
                }
                IECAnchorV3HostService.DefaultImpls.reportBack$default(c346720Dbn3, strTakeIfNotEmpty4, shopSetting, true, null, 8, null);
            }
        }
        if (C337620D5h.LIZJ(LJIIIIZZ().LJ()) && LJIIJ().LJ.optString("log_extra") == null && (latestRecommendFeedAdInfo$default = IEShoppingHostService.DefaultImpls.getLatestRecommendFeedAdInfo$default(C2399551Ipq.LIZIZ, null, 1, null)) != null && (logExtra = latestRecommendFeedAdInfo$default.getLogExtra()) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(logExtra)) != null) {
            C335450Cyi c335450CyiLJIIJ2 = LJIIJ();
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("log_extra", strTakeIfNotEmpty);
            c335450CyiLJIIJ2.LJ("custom_params.ad_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
        }
    }
}
