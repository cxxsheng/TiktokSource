package com.bytedance.locallife.host.poi;

import X.C028K;
import X.C087H;
import X.C1002310c54;
import X.C1218510hhm;
import X.C1490480omR;
import X.C1490550omY;
import X.C1523430pda;
import X.C1532100prZ;
import X.C1532110pra;
import X.C16KL;
import X.C16PI;
import X.C16PK;
import X.C1906260zb3;
import X.C1909230zfq;
import X.C2025607pr;
import X.C2025707ps;
import X.C20807216Nn;
import X.C2263108n4;
import X.C2321541FnJ;
import X.C780230UcM;
import X.InterfaceC1916990zsM;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.PoiLightFullPageHostPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.PoiPerfSmartPredictionPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.delivery.PoiDeliverGoodsDetailPreloadPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.delivery.PoiDeliveryShelfPrefetchDataPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.feed.PoiBusinessFeedsMemoryPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.nearby.PoiBusinessNearbyLifecycleEventPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.nearby.PoiBusinessNearbyPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.pdp.PoiPerfGoodsDetailPreloadPlugin;
import com.bytedance.locallife.host.poi.view.PoiGridFeedAwemeView;
import com.bytedance.memoryx.StringBuilderCache;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.delivery.lynx.PoiShopCartServiceImpl;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingShowStyle;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LifePoiService implements InterfaceC1916990zsM {
    public static final LifePoiService LIZ = new LifePoiService();

    @Override // X.InterfaceC1916990zsM
    public final String LJIILJJIL() {
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null) {
            return poiSettingLIZ.LJIIL();
        }
        return null;
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJIIL() {
        float fLIZIZ;
        C1218510hhm c1218510hhm = C1218510hhm.LIZ;
        if (!C1218510hhm.LIZJ) {
            double dRandom = Math.random();
            C780230UcM c780230UcM = (C780230UcM) SettingsManager.getInstance().getValueSafely("poi_image_settings", C780230UcM.class, null);
            if (c780230UcM != null) {
                fLIZIZ = c780230UcM.LIZIZ();
            } else {
                fLIZIZ = 0.0f;
            }
            if (dRandom < fLIZIZ) {
                FrescoMonitor.LIZ(c1218510hhm);
                FrescoMonitor.addMonitorHookV2(c1218510hhm);
            }
            C1218510hhm.LIZJ = true;
        }
    }

    @Override // X.InterfaceC1916990zsM
    public final Map<String, C1906260zb3> LJIIIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("poi_detail_aweme_video_cell", new C1906260zb3(AFLambdaS457S0000000_42.get$arr$(6), AFLambdaS457S0000000_42.get$arr$(7)));
        linkedHashMap.put("poi_city_feed", new C1906260zb3(AFLambdaS457S0000000_42.get$arr$(8), AFLambdaS436S0000000_23.get$arr$(9)));
        linkedHashMap.put("life_mall_feeds_card", new C1906260zb3(AFLambdaS436S0000000_23.get$arr$(10), AFLambdaS436S0000000_23.get$arr$(11)));
        return linkedHashMap;
    }

    @Override // X.InterfaceC1916990zsM
    public final boolean LJIILIIL(View view) {
        return view instanceof PoiGridFeedAwemeView;
    }

    @Override // X.InterfaceC1916990zsM
    public final void LIZ(View view) {
        C2263108n4 c2263108n4 = (C2263108n4) view;
        if (c2263108n4 != null) {
            c2263108n4.LJI();
        }
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJ(View view) {
        C2263108n4 c2263108n4 = (C2263108n4) view;
        if (c2263108n4 != null) {
            c2263108n4.LJFF();
        }
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJIILL(C2321541FnJ c2321541FnJ) {
        PoiShopCartServiceImpl.LIZLLL().LIZ(c2321541FnJ);
    }

    @Override // X.InterfaceC1916990zsM
    public final boolean LIZJ(View view) {
        C2263108n4 c2263108n4 = (C2263108n4) view;
        if (c2263108n4 != null) {
            return c2263108n4.LIZJ();
        }
        return false;
    }

    @Override // X.InterfaceC1916990zsM
    public final PoiLoadingShowStyle LIZLLL(View view) {
        PoiLoadingShowStyle poiLoadingShowStyle;
        C2263108n4 c2263108n4 = (C2263108n4) view;
        if (c2263108n4 != null && (poiLoadingShowStyle = c2263108n4.e) != null) {
            return poiLoadingShowStyle;
        }
        return null;
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJIIZILJ(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        PoiServiceImpl.LLJJJJLIIL().LLIILII(Uri.parse(scheme));
    }

    @Override // X.InterfaceC1916990zsM
    public final String LJI(String fontName) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        C1532110pra c1532110pra = C1532100prZ.LIZ;
        C1532110pra c1532110pra2 = C1532100prZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fonts/");
        sb.append(fontName);
        sb.append(".ttf");
        Response responseLIZ = c1532110pra2.LIZ(StringBuilderCache.release(sb)).LIZ();
        if (responseLIZ != null && responseLIZ.isSucceed() && !TextUtils.isEmpty(responseLIZ.getFilePath())) {
            return responseLIZ.getFilePath();
        }
        return null;
    }

    @Override // X.InterfaceC1916990zsM
    public final Uri interceptSchema(Uri originSchemaUri) {
        Object obj;
        String string;
        Intrinsics.checkNotNullParameter(originSchemaUri, "originSchemaUri");
        String queryParameter = originSchemaUri.getQueryParameter("request_version");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        C1523430pda.LIZ.LIZLLL();
        if (queryParameter.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始拦截判断，包含requestVersion,url = ");
            sb.append(originSchemaUri);
            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb));
            C087H.LIZ.getClass();
            boolean zLIZ = C087H.LIZ();
            String str2 = ProfileManager.VERSION;
            if (!zLIZ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            HashMap map = new HashMap();
            String string2 = originSchemaUri.toString();
            if (string2 == null) {
                string2 = "";
            }
            map.put("origin_url", string2);
            map.put("enable_request_version", obj);
            map.put("result", "0");
            HashMap map2 = new HashMap();
            if (!C087H.LIZ() || !PoiRequestVersionInterceptManager.LIZJ(originSchemaUri, map)) {
                str2 = "0";
            } else {
                map2.put("disable_gecko", ProfileManager.VERSION);
                map2.put("enable_memory_cache", "0");
                map.put("result", ProfileManager.VERSION);
            }
            map2.put("enable_request_version", obj);
            map2.put("intercept_request_result", str2);
            originSchemaUri = C028K.LIZ(false, map2, originSchemaUri);
            if (originSchemaUri != null && (string = originSchemaUri.toString()) != null) {
                str = string;
            }
            map.put("result_url", str);
            C1002310c54.LIZJ("intercept_gecko_request_version", map);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("完成拦截处理，埋点参数，");
            sb2.append(JsonParseUtils.LIZLLL(map));
            ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb2));
        }
        return originSchemaUri;
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJIIIIZZ(Activity activity, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PoiShopCartServiceImpl.LIZLLL().LIZIZ(activity, params);
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJIIJJI(C1909230zfq builder, String str) {
        String str2;
        int iIntValue;
        Integer numIsBizAccount;
        User author;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null && (author = awemeById.getAuthor()) != null) {
            str2 = author.accountCertInfo;
        } else {
            str2 = null;
        }
        UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str2);
        if (userCertInfoFromJsonString != null && (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) != null) {
            iIntValue = numIsBizAccount.intValue();
        } else {
            iIntValue = 0;
        }
        builder.LIZ(iIntValue, "clue_is_biz_account");
    }

    @Override // X.InterfaceC1916990zsM
    public final String appendCacheUniqueKey(CubeInternalSchemaModel schemaModel, Uri schemaUri) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        String queryParameter = schemaUri.getQueryParameter("request_version");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.length() <= 0 || !Intrinsics.areEqual(schemaUri.getQueryParameter("disable_gecko"), ProfileManager.VERSION)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("-requestVersion");
        sb.append(queryParameter);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1916990zsM
    public final List<AbsDitoPlugin> LJIILLIIL(Boolean bool, Integer num) {
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PoiPerfSmartPredictionPlugin());
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            listMutableListOf.add(new PoiLightFullPageHostPlugin());
        }
        if (num != null && num.intValue() == 1) {
            listMutableListOf.add(new PoiBusinessNearbyPlugin());
        }
        listMutableListOf.add(new PoiBusinessNearbyLifecycleEventPlugin());
        listMutableListOf.add(new PoiBusinessFeedsMemoryPlugin());
        listMutableListOf.add(new PoiPerfGoodsDetailPreloadPlugin());
        if (C20807216Nn.LIZ()) {
            listMutableListOf.add(new PoiDeliveryShelfPrefetchDataPlugin());
        }
        C16PI c16pi = C16PK.LIZ;
        C1490550omY c1490550omY = (C1490550omY) HostServiceUtilsKt.LJIJJ().LIZJ("deliver_goods_detail_preload_ab", C1490550omY.class, C1490480omR.LIZ);
        if (c1490550omY != null && c1490550omY.LIZIZ()) {
            listMutableListOf.add(new PoiDeliverGoodsDetailPreloadPlugin());
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC1916990zsM
    public final C2263108n4 LIZIZ(Context context, PoiLoadingMode poiLoadingMode, PoiSkinMode poiSkinMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiLoadingMode, "poiLoadingMode");
        Intrinsics.checkNotNullParameter(poiSkinMode, "poiSkinMode");
        return new C2263108n4(context, poiLoadingMode, poiSkinMode);
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJFF(HashMap params, Activity activity, C2321541FnJ targetView) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        PoiShopCartServiceImpl.LIZLLL().LIZJ(params, activity, targetView);
    }

    @Override // X.InterfaceC1916990zsM
    public final boolean LJII(int i, Object obj, String requestId) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
        if (iRequestIdServiceLJ == null || !(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getAid());
        sb.append("10");
        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
        return true;
    }

    @Override // X.InterfaceC1916990zsM
    public final void LJIIJ(String str, String enterFrom, Function2<? super String, ? super String, Unit> builder) {
        Aweme awemeById;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!TextUtils.isEmpty(str)) {
            awemeById = AwemeService.LJIJI().getAwemeById(str);
        } else {
            awemeById = null;
        }
        SchoolService schoolService = SchoolService.INSTANCE;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = enterFrom;
        schoolService.LJ(awemeById, new C2025707ps(c2025607pr), builder);
    }
}
