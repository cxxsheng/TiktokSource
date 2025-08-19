package com.bytedance.android.shopping.skubuy.platform.schema;

import X.C337620D5h;
import X.InterfaceC349760Dgh;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.buynow.OrderSchemaNotSupportException;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PlatformSkuBuySchemaModel implements InterfaceC349760Dgh, Serializable {
    public transient IEntranceInfo a;
    public final transient Map<String, Object> b;
    public String fixEntranceInfo;
    public Map<String, Object> megaObject;
    public final Set<String> queryNameBlackList;
    public Map<String, Object> timestamps;
    public final UrlBuilderV2 urlBuilder;

    @Override // X.C0D14
    public IEntranceInfo getEntranceInfo() {
        return this.a;
    }

    @Override // X.InterfaceC349760Dgh
    public String getFixEntranceInfoStr() {
        return this.fixEntranceInfo;
    }

    @Override // X.InterfaceC349760Dgh
    public Map<String, Object> getSkuLogData() {
        return this.b;
    }

    @Override // X.InterfaceC349760Dgh
    public Map<String, Object> skuBuyTimestamp() {
        return this.timestamps;
    }

    @Override // X.C0D14
    public Map<String, Object> recordInfo() {
        return C337620D5h.LIZIZ(this.timestamps);
    }

    public String formatToUrl() {
        LJIIJJI();
        return this.urlBuilder.toString();
    }

    public Map<String, String> getAllQueryParams() {
        LJIIJJI();
        return this.urlBuilder.getMMap();
    }

    @Override // X.InterfaceC349760Dgh
    public Map<String, Object> getMegaObject() {
        String str = this.fixEntranceInfo;
        if (str != null) {
            this.megaObject.put("entrance_info", str);
        }
        return this.megaObject;
    }

    public final void LJIIJJI() {
        IEntranceInfo iEntranceInfo = this.a;
        if (iEntranceInfo != null) {
            this.megaObject.put("entrance_info", iEntranceInfo.getEntranceInfoString());
        }
        this.megaObject.put("sku_log_data", this.b.toString());
        this.urlBuilder.addOrReplaceParam("mega_object", this.megaObject.toString());
    }

    @Override // X.InterfaceC349760Dgh
    public Map<String, String> getSimplifyQueryParams() {
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(this.urlBuilder.getMMap());
        mutableMap.remove("mega_object");
        mutableMap.remove("buynow_time");
        mutableMap.remove("log_data");
        mutableMap.remove("entrance_info");
        mutableMap.remove("detail_url");
        mutableMap.put("show_detail_entrance", String.valueOf(C337620D5h.LIZJ(this.urlBuilder.getMMap().get("detail_url"))));
        return mutableMap;
    }

    @Override // X.InterfaceC349760Dgh
    public void setFixEntranceInfoStr(String entranceInfo) {
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        this.fixEntranceInfo = entranceInfo;
    }

    @Override // X.C0D14
    public String getQueryParam(String queryName) {
        Intrinsics.checkNotNullParameter(queryName, "queryName");
        if (this.queryNameBlackList.contains(queryName) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不支持直接获取 ");
            sb.append(queryName);
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException(StringBuilderCache.release(sb)));
        }
        return this.urlBuilder.getMMap().get(queryName);
    }

    public PlatformSkuBuySchemaModel(UrlBuilderV2 urlBuilder) {
        String str;
        Map<String, Object> mapLJIL;
        String str2;
        Map<String, Object> mapLJIL2;
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        this.urlBuilder = urlBuilder;
        Map<String, Object> mapLJIL3 = C337620D5h.LJIL(urlBuilder.getQuery("mega_object"));
        mapLJIL3 = mapLJIL3 == null ? new LinkedHashMap<>() : mapLJIL3;
        this.megaObject = mapLJIL3;
        Object obj = mapLJIL3.get("sku_log_data");
        this.b = (!(obj instanceof String) || (str2 = (String) obj) == null || (mapLJIL2 = C337620D5h.LJIL(str2)) == null) ? new LinkedHashMap<>() : mapLJIL2;
        Object obj2 = this.megaObject.get("buynow_time");
        this.timestamps = (!(obj2 instanceof String) || (str = (String) obj2) == null || (mapLJIL = C337620D5h.LJIL(str)) == null) ? new LinkedHashMap<>() : mapLJIL;
        this.queryNameBlackList = SetsKt__SetsKt.setOf((Object[]) new String[]{"mega_object", "entrance_info", "log_data", "sku_log_data"});
    }

    public final void LJIIL(EntranceInfoScene entranceInfoScene) {
        JSONObject jSONObject;
        IEntranceInfo iEntranceInfo;
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        IEntranceInfo iEntranceInfoInitEntranceInfo = null;
        String str = null;
        if (iEntranceInfoService != null) {
            Object obj = this.megaObject.get("entrance_info");
            if (obj instanceof String) {
                str = (String) obj;
            }
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(entranceInfoScene, str);
        }
        this.a = iEntranceInfoInitEntranceInfo;
        String query = this.urlBuilder.getQuery("entrance_info");
        if (query != null && (jSONObject = StringExtensionsKt.toJSONObject(query)) != null && (iEntranceInfo = this.a) != null) {
            iEntranceInfo.putAll(jSONObject);
        }
        ECMegaUrlDataUtils.INSTANCE.getClass();
        for (String str2 : ECMegaUrlDataUtils.LIZIZ) {
            String query2 = this.urlBuilder.getQuery(str2);
            if (query2 != null) {
                this.megaObject.put(str2, query2);
            }
            this.urlBuilder.removeParam(str2);
        }
        this.megaObject.remove("entrance_info");
        this.megaObject.remove("log_data");
    }

    @Override // X.InterfaceC349760Dgh
    public void putValueInSkuLogData(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.put(key, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformSkuBuySchemaModel(Uri originUrl, EntranceInfoScene entranceInfoScene) {
        this(new UrlBuilderV2(originUrl));
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        LJIIL(entranceInfoScene);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformSkuBuySchemaModel(String originUrl, EntranceInfoScene entranceInfoScene) {
        this(new UrlBuilderV2(originUrl));
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        LJIIL(entranceInfoScene);
    }

    @Override // X.C0D14
    public void replaceOrAppendParam(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.queryNameBlackList.contains(key) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不支持直接更新 ");
            sb.append(key);
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException(StringBuilderCache.release(sb)));
        }
        this.urlBuilder.addOrReplaceParam(key, value);
    }

    @Override // X.C0D14
    public void appendBtmToken(View view, String btmId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(map);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken(btmId, pageFinderVia, bcmParamsFromMap));
        if (strTakeIfNotEmpty != null) {
            this.urlBuilder.addOrReplaceParam("source_btm_token", strTakeIfNotEmpty);
        }
    }
}
