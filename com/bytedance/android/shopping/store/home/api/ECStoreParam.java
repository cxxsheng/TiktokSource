package com.bytedance.android.shopping.store.home.api;

import X.AnonymousClass0301;
import X.C337620D5h;
import X.C599210NVk;
import X.C599220NVl;
import X.C599230NVm;
import X.C599240NVn;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadType;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote;
import com.bytedance.android.shopping.store.home.preload.data.AIPreloadType;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.slicecard.ShopSlcTemplateManager;
import com.bytedance.android.shopping.store.slicecard.SliceItemType;
import com.bytedance.android.shopping.store.slicecard.dto.ShopSliceItemConfig;
import com.bytedance.android.shopping.store.slicecard.dto.SliceTemplate;
import com.bytedance.android.shopping.store.slicecard.dto.SliceTemplateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECStoreParam extends StoreBaseParam {
    public static final C599230NVm Companion = new Object() { // from class: X.0NVm
    };
    public String apiExtParam;
    public ShopAPIPreloadType apiPreloadType;
    public String btmPageId;
    public int enableCommonAdTrack;
    public String entranceInfo;
    public String extra;
    public Boolean flagHasActivityFloat;
    public final int flagSupportNestedTab;
    public String frame;
    public String inflowProductCardMode;
    public AIPreloadType infoAIPreloadType;
    public String interceptBackProcessType;
    public boolean isCroppedStyle;
    public int isFromAd;
    public boolean isRecycleReBuild;
    public long lifecycleMonitorId;
    public Map<String, String> logExtra;
    public String memberTrackParams;
    public boolean needShowMallBackView;
    public boolean openByFragment;
    public String passthroughHybrid;
    public Integer pickType;
    public String primaryColor;
    public String productTabPassThroughApi;
    public Map<String, String> schemaQueryMap;
    public final String secShopId;
    public String secondaryColor;
    public String shopId;
    public Integer shopType;
    public String shopVersion;
    public String shuffleProductIds;
    public Integer sortType;
    public boolean statusBarDarkFont;
    public Integer storeUITheme;
    public final StoreV3UIParam storeV3UIParam;
    public AIPreloadType tabAIPreloadType;
    public Map<String, String> tabPerfLogExtra;
    public final Map<Integer, TabStyle> tabStyles;
    public String taskRequestParams;
    public Double transparency;
    public Integer valuePreloaderHashCode;
    public boolean viewProductTab;

    public final String getApiExtParam() {
        return this.apiExtParam;
    }

    public final ShopAPIPreloadType getApiPreloadType() {
        return this.apiPreloadType;
    }

    public final String getBtmPageId() {
        return this.btmPageId;
    }

    public final int getEnableCommonAdTrack() {
        return this.enableCommonAdTrack;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Boolean getFlagHasActivityFloat() {
        return this.flagHasActivityFloat;
    }

    public final int getFlagSupportNestedTab() {
        return this.flagSupportNestedTab;
    }

    public final String getFrame() {
        return this.frame;
    }

    public final String getInflowProductCardMode() {
        return this.inflowProductCardMode;
    }

    public final AIPreloadType getInfoAIPreloadType() {
        return this.infoAIPreloadType;
    }

    public final String getInterceptBackProcessType() {
        return this.interceptBackProcessType;
    }

    public final long getLifecycleMonitorId() {
        return this.lifecycleMonitorId;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getMemberTrackParams() {
        return this.memberTrackParams;
    }

    public final boolean getNeedShowMallBackView() {
        return this.needShowMallBackView;
    }

    public final boolean getOpenByFragment() {
        return this.openByFragment;
    }

    public final String getPassthroughHybrid() {
        return this.passthroughHybrid;
    }

    public final Integer getPickType() {
        return this.pickType;
    }

    public final String getPrimaryColor() {
        return this.primaryColor;
    }

    public final String getProductTabPassThroughApi() {
        return this.productTabPassThroughApi;
    }

    public final Map<String, String> getSchemaQueryMap() {
        return this.schemaQueryMap;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final String getSecondaryColor() {
        return this.secondaryColor;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final Integer getShopType() {
        return this.shopType;
    }

    public final String getShopVersion() {
        return this.shopVersion;
    }

    public final String getShuffleProductIds() {
        return this.shuffleProductIds;
    }

    public final Integer getSortType() {
        return this.sortType;
    }

    public final boolean getStatusBarDarkFont() {
        return this.statusBarDarkFont;
    }

    public final Integer getStoreUITheme() {
        return this.storeUITheme;
    }

    public final StoreV3UIParam getStoreV3UIParam() {
        return this.storeV3UIParam;
    }

    public final AIPreloadType getTabAIPreloadType() {
        return this.tabAIPreloadType;
    }

    public final Map<String, String> getTabPerfLogExtra() {
        return this.tabPerfLogExtra;
    }

    public final Map<Integer, TabStyle> getTabStyles() {
        return this.tabStyles;
    }

    public final String getTaskRequestParams() {
        return this.taskRequestParams;
    }

    public final Double getTransparency() {
        return this.transparency;
    }

    public final Integer getValuePreloaderHashCode() {
        return this.valuePreloaderHashCode;
    }

    public final boolean getViewProductTab() {
        return this.viewProductTab;
    }

    public final boolean isCroppedStyle() {
        return this.isCroppedStyle;
    }

    public final int isFromAd() {
        return this.isFromAd;
    }

    public final boolean isRecycleReBuild() {
        return this.isRecycleReBuild;
    }

    public final String getMarketInfo() {
        return this.schemaQueryMap.get("pass_through_marketing_info");
    }

    public final boolean isRedMan() {
        Integer num = this.shopType;
        int type = ShopType.RED_MAN.getType();
        if (num != null && num.intValue() == type) {
            return true;
        }
        return false;
    }

    public final boolean isWhiteBrand() {
        Integer num = this.shopType;
        int type = ShopType.WHITE_BRAND.getType();
        if (num != null && num.intValue() == type) {
            return true;
        }
        return false;
    }

    public final void updateSqlClientData() throws JSONException {
        JSONObject jSONObject;
        Object obj = getPassThroughParams().get("pass_through_api");
        if (obj != null) {
            jSONObject = ECHybridGsonUtilKt.toJSONObject(obj);
            if (jSONObject != null) {
                ECShopDataStorageForRemote eCShopDataStorageForRemote = ECShopDataStorageForRemote.LIZ;
                jSONObject.put("sql_data_from_client", ECShopDataStorageForRemote.LIZIZ(this.secShopId, ECUserService.INSTANCE.getCurrentUserId()));
            }
        } else {
            jSONObject = null;
        }
        getPassThroughParams().put("pass_through_api", String.valueOf(jSONObject));
    }

    public final String getClientParams() {
        HashMap<String, Long> mapLIZ;
        if (ECShopABSettings.LJIIIIZZ() <= 0) {
            return null;
        }
        AnonymousClass0301 anonymousClass0301LIZ = C599210NVk.LIZ();
        HashMap map = new HashMap();
        Lazy lazy = ECStoreSettings.LIZ;
        Object shopSetting = 24;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_invalid_roomid_experation_time", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shop_invalid_roomid_experation_time", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_invalid_roomid_experation_time", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3inv10roo3exp18tim5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        int iIntValue = ((Number) shopSetting).intValue() * 60;
        if (anonymousClass0301LIZ != null && (mapLIZ = anonymousClass0301LIZ.LIZ()) != null) {
            for (Map.Entry<String, Long> entry : mapLIZ.entrySet()) {
                if (((System.currentTimeMillis() - entry.getValue().longValue()) / 1000) / 60 < iIntValue) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        AnonymousClass0301 anonymousClass0301 = new AnonymousClass0301(new HashMap());
        anonymousClass0301.LIZ().putAll(map);
        ECSPService.INSTANCE.putString("sp_key_shop_invalid_room_ids", ECHybridGsonUtilKt.toJSONString(anonymousClass0301));
        Set setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List list = CollectionsKt___CollectionsKt.toList(setKeySet);
        StringBuilder sb = new StringBuilder("");
        int i = 0;
        for (Object obj3 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append((String) obj3);
            if (i != CollectionsKt__CollectionsKt.getLastIndex(list)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        if (!(!list.isEmpty())) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\"error_roomids\":\"");
        sb2.append((Object) sb);
        sb2.append("\"}");
        return StringBuilderCache.release(sb2);
    }

    public final String getLocalVersionWithoutContent() {
        ArrayList arrayList;
        ConcurrentHashMap<String, ShopSliceItemConfig> concurrentHashMap = ShopSlcTemplateManager.LJI;
        if (concurrentHashMap.isEmpty()) {
            long jLIZ = C599240NVn.LIZ("ecom_shop_slice_template");
            List<C599220NVl> list = (List) ShopSlcTemplateManager.LJFF.getValue();
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C599220NVl c599220NVl : list) {
                SliceTemplate sliceTemplate = new SliceTemplate();
                sliceTemplate.setName(c599220NVl.LIZ());
                sliceTemplate.setUrl(c599220NVl.LIZJ());
                sliceTemplate.setVersion(String.valueOf(jLIZ));
                sliceTemplate.setType(SliceTemplateType.GECKO.getType());
                arrayList.add(sliceTemplate);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SliceTemplate sliceTemplate2 = (SliceTemplate) it.next();
                if (CollectionsKt___CollectionsKt.contains(ShopSlcTemplateManager.LIZIZ, sliceTemplate2.getName())) {
                    arrayList4.add(sliceTemplate2);
                }
                if (CollectionsKt___CollectionsKt.contains(ShopSlcTemplateManager.LIZLLL, sliceTemplate2.getName())) {
                    arrayList3.add(sliceTemplate2);
                }
                if (CollectionsKt___CollectionsKt.contains(ShopSlcTemplateManager.LIZJ, sliceTemplate2.getName())) {
                    arrayList5.add(sliceTemplate2);
                }
                if (CollectionsKt___CollectionsKt.contains(ShopSlcTemplateManager.LJ, sliceTemplate2.getName())) {
                    arrayList2.add(sliceTemplate2);
                }
            }
            ConcurrentHashMap<String, ShopSliceItemConfig> concurrentHashMap2 = ShopSlcTemplateManager.LJI;
            String type = SliceItemType.SHOP_PROFILE_CONCISE.getType();
            ShopSliceItemConfig shopSliceItemConfig = new ShopSliceItemConfig();
            shopSliceItemConfig.setTemplates(arrayList2);
            concurrentHashMap2.put(type, shopSliceItemConfig);
            String type2 = SliceItemType.SHOP_PROFILE.getType();
            ShopSliceItemConfig shopSliceItemConfig2 = new ShopSliceItemConfig();
            shopSliceItemConfig2.setTemplates(arrayList3);
            concurrentHashMap2.put(type2, shopSliceItemConfig2);
            String type3 = SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType();
            ShopSliceItemConfig shopSliceItemConfig3 = new ShopSliceItemConfig();
            shopSliceItemConfig3.setTemplates(arrayList4);
            concurrentHashMap2.put(type3, shopSliceItemConfig3);
            String type4 = SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK.getType();
            ShopSliceItemConfig shopSliceItemConfig4 = new ShopSliceItemConfig();
            shopSliceItemConfig4.setTemplates(arrayList5);
            concurrentHashMap2.put(type4, shopSliceItemConfig4);
        } else {
            Collection<ShopSliceItemConfig> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            arrayList = new ArrayList();
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((ShopSliceItemConfig) it2.next()).getTemplates());
            }
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            SliceTemplate sliceTemplate3 = (SliceTemplate) it3.next();
            SliceTemplate sliceTemplate4 = new SliceTemplate();
            sliceTemplate4.setContent(null);
            sliceTemplate4.setName(sliceTemplate3.getName());
            sliceTemplate4.setUrl(sliceTemplate3.getUrl());
            sliceTemplate4.setVersion(sliceTemplate3.getVersion());
            sliceTemplate4.setType(sliceTemplate3.getType());
            sliceTemplate4.setSpanSize(sliceTemplate3.getSpanSize());
            sliceTemplate4.setPredictHeight(sliceTemplate3.getPredictHeight());
            arrayList6.add(sliceTemplate4);
        }
        return ECHybridGsonUtilKt.toJSONString(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6));
    }

    public final void setApiExtParam(String str) {
        this.apiExtParam = str;
    }

    public final void setBtmPageId(String str) {
        this.btmPageId = str;
    }

    public final void setCroppedStyle(boolean z) {
        this.isCroppedStyle = z;
    }

    public final void setEnableCommonAdTrack(int i) {
        this.enableCommonAdTrack = i;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setFlagHasActivityFloat(Boolean bool) {
        this.flagHasActivityFloat = bool;
    }

    public final void setFrame(String str) {
        this.frame = str;
    }

    public final void setFromAd(int i) {
        this.isFromAd = i;
    }

    public final void setInflowProductCardMode(String str) {
        this.inflowProductCardMode = str;
    }

    public final void setInterceptBackProcessType(String str) {
        this.interceptBackProcessType = str;
    }

    public final void setLifecycleMonitorId(long j) {
        this.lifecycleMonitorId = j;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setMemberTrackParams(String str) {
        this.memberTrackParams = str;
    }

    public final void setNeedShowMallBackView(boolean z) {
        this.needShowMallBackView = z;
    }

    public final void setOpenByFragment(boolean z) {
        this.openByFragment = z;
    }

    public final void setPassthroughHybrid(String str) {
        this.passthroughHybrid = str;
    }

    public final void setPickType(Integer num) {
        this.pickType = num;
    }

    public final void setPrimaryColor(String str) {
        this.primaryColor = str;
    }

    public final void setProductTabPassThroughApi(String str) {
        this.productTabPassThroughApi = str;
    }

    public final void setRecycleReBuild(boolean z) {
        this.isRecycleReBuild = z;
    }

    public final void setSecondaryColor(String str) {
        this.secondaryColor = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopType(Integer num) {
        this.shopType = num;
    }

    public final void setShopVersion(String str) {
        this.shopVersion = str;
    }

    public final void setShuffleProductIds(String str) {
        this.shuffleProductIds = str;
    }

    public final void setSortType(Integer num) {
        this.sortType = num;
    }

    public final void setStatusBarDarkFont(boolean z) {
        this.statusBarDarkFont = z;
    }

    public final void setStoreUITheme(Integer num) {
        this.storeUITheme = num;
    }

    public final void setTabPerfLogExtra(Map<String, String> map) {
        this.tabPerfLogExtra = map;
    }

    public final void setTaskRequestParams(String str) {
        this.taskRequestParams = str;
    }

    public final void setTransparency(Double d) {
        this.transparency = d;
    }

    public final void setValuePreloaderHashCode(Integer num) {
        this.valuePreloaderHashCode = num;
    }

    public final void setViewProductTab(boolean z) {
        this.viewProductTab = z;
    }

    public final void setApiPreloadType(ShopAPIPreloadType shopAPIPreloadType) {
        Intrinsics.checkNotNullParameter(shopAPIPreloadType, "<set-?>");
        this.apiPreloadType = shopAPIPreloadType;
    }

    public final void setInfoAIPreloadType(AIPreloadType aIPreloadType) {
        Intrinsics.checkNotNullParameter(aIPreloadType, "<set-?>");
        this.infoAIPreloadType = aIPreloadType;
    }

    public final void setSchemaQueryMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.schemaQueryMap = map;
    }

    public final void setTabAIPreloadType(AIPreloadType aIPreloadType) {
        Intrinsics.checkNotNullParameter(aIPreloadType, "<set-?>");
        this.tabAIPreloadType = aIPreloadType;
    }

    public ECStoreParam(String secShopId) {
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        this.secShopId = secShopId;
        this.schemaQueryMap = new HashMap();
        this.storeV3UIParam = new StoreV3UIParam();
        this.tabStyles = new LinkedHashMap();
        this.lifecycleMonitorId = -1L;
        this.flagSupportNestedTab = 1;
        this.apiPreloadType = ShopAPIPreloadType.NO_PRELOAD;
        AIPreloadType aIPreloadType = AIPreloadType.NO_PRELOAD;
        this.infoAIPreloadType = aIPreloadType;
        this.tabAIPreloadType = aIPreloadType;
    }

    public final JSONObject LIZ(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (isEcShare()) {
            jSONObject.put("is_ec_shopping", 1);
            jSONObject.put("share_content", getShareContent());
            jSONObject.put("share_object", getShareObject());
        }
        if (Intrinsics.areEqual(getShareContent(), "shop")) {
            jSONObject.put("entrance_location", getEntranceLocation());
        }
        Map<String, String> map2 = this.logExtra;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map3 = this.tabPerfLogExtra;
        if (map3 != null) {
            for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (map != null) {
            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                jSONObject.put(entry3.getKey(), entry3.getValue());
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepare(android.net.Uri r11) {
        /*
            r10 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "c.b.a.e.sto.set.ecs1"
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.HashMap r0 = com.bytedance.android.ec.core.utils.SchemaUtilsKt.getQueryMap(r11)
            r10.schemaQueryMap = r0
            kotlin.Lazy r0 = com.bytedance.android.ec.store.setting.ECStoreSettings.LIZ
            r2 = 0
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = "ec_store_api_ext_param_config"
            if (r0 == 0) goto L2d
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L3a
            java.lang.Class<com.google.gson.JsonElement> r1 = com.google.gson.JsonElement.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r3, r1, r2, r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r1 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r3, r0)     // Catch: java.lang.Throwable -> L3a
            goto L41
        L2d:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L3a
            java.lang.Class<com.google.gson.JsonElement> r1 = com.google.gson.JsonElement.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r1 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r3, r1, r2, r0)     // Catch: java.lang.Throwable -> L3a
            goto L41
        L3a:
            r1 = move-exception
            java.lang.String r0 = "getsto5api1ext12par10con7"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r6, r7)
            r1 = r2
        L41:
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            boolean r0 = r1 instanceof com.google.gson.JsonObject
            if (r0 == 0) goto L50
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            X.C5734025h.LIZ(r11, r1)
            java.lang.String r2 = r1.toString()
        L50:
            r10.apiExtParam = r2
            java.util.Map<java.lang.String, java.lang.String> r1 = r10.schemaQueryMap
            java.lang.String r0 = "modal"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "seven_split"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r1 = r10.getEntranceLocation()
            java.lang.String r0 = "video_bind_store"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            r4 = 1
            if (r0 == 0) goto La9
            kotlin.Lazy r0 = com.bytedance.android.ec.store.setting.ECStoreSettings.LIZ
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La2
            java.lang.String r8 = "ec_store_enable_video_anchor_with_cropped_style"
            if (r0 == 0) goto L90
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La2
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r8, r1, r3, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La2
        L8b:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r8, r0, r3)     // Catch: java.lang.Throwable -> La2
            goto Lac
        L90:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La2
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r8, r1, r3, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto Lab
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La2
            goto Lab
        La2:
            r1 = move-exception
            java.lang.String r0 = "get8vidanc1wit1cro4sty1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r6, r7)
            goto Lac
        La9:
            r0 = 1
            goto Lb5
        Lab:
            r3 = r0
        Lac:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 != 0) goto La9
            r0 = 0
        Lb5:
            if (r9 == 0) goto Ld4
            if (r0 == 0) goto Ld4
        Lb9:
            r10.isCroppedStyle = r4
            java.lang.String r0 = "enable_common_ad_track"
            java.lang.String r0 = r11.getQueryParameter(r0)
            int r0 = X.C337620D5h.LJIILJJIL(r0, r2)
            r10.enableCommonAdTrack = r0
            java.lang.String r0 = "is_from_ad"
            java.lang.String r0 = r11.getQueryParameter(r0)
            int r0 = X.C337620D5h.LJIILJJIL(r0, r2)
            r10.isFromAd = r0
            return
        Ld4:
            r4 = 0
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.api.ECStoreParam.prepare(android.net.Uri):void");
    }

    public final Map<String, Object> getTabMetaInfo(Integer num, Map<String, String> map) {
        String string;
        String str;
        double dDoubleValue;
        JSONObject jSONObjectLJIJI;
        String tmpId;
        Pair[] pairArr = new Pair[33];
        String userId = getStoreAccountParam().getUserId();
        String str2 = "";
        if (userId == null) {
            userId = "";
        }
        pairArr[0] = TuplesKt.to("kol_id", userId);
        String secUserId = getStoreAccountParam().getSecUserId();
        if (secUserId == null) {
            secUserId = "";
        }
        pairArr[1] = TuplesKt.to("sec_kol_id", secUserId);
        pairArr[2] = TuplesKt.to("entrance_location", getEntranceLocation());
        pairArr[3] = TuplesKt.to("enter_from", getEntranceLocation());
        String shopName = getShareInfo().getShopName();
        if (shopName == null) {
            shopName = "";
        }
        pairArr[4] = TuplesKt.to("shop_name", shopName);
        pairArr[5] = TuplesKt.to("is_preview", Boolean.valueOf(isPreview()));
        pairArr[6] = TuplesKt.to("brand_verified", 0);
        pairArr[7] = TuplesKt.to("source_page", "store_page");
        Integer followStatus = getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        pairArr[8] = TuplesKt.to("follow_status", string);
        if (isPreview()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[9] = TuplesKt.to("is_enter_preview", str);
        String tempId = getTempId();
        if (tempId == null) {
            tempId = "";
        }
        pairArr[10] = TuplesKt.to("temp_id", tempId);
        String searchParams = getSearchParams();
        if (searchParams == null) {
            searchParams = "";
        }
        pairArr[11] = TuplesKt.to("search_params", searchParams);
        String storeSourcePage = getStoreSourcePage();
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        pairArr[12] = TuplesKt.to("store_source_page", storeSourcePage);
        String storeSourceMethod = getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        pairArr[13] = TuplesKt.to("store_source_method", storeSourceMethod);
        String storeGroupType = getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        pairArr[14] = TuplesKt.to("store_group_type", storeGroupType);
        pairArr[15] = TuplesKt.to("pre_product_id", getPreProductId());
        pairArr[16] = TuplesKt.to("pre_room_id", getPreRoomId());
        pairArr[17] = TuplesKt.to("pre_group_id", getPreGroupId());
        Object passThroughParam = getPassThroughParam("pass_through_api");
        if (passThroughParam == null) {
            passThroughParam = "";
        }
        pairArr[18] = TuplesKt.to("pass_through_api", passThroughParam);
        String str3 = this.shopId;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[19] = TuplesKt.to("shop_id", str3);
        pairArr[20] = TuplesKt.to("sec_shop_id", this.secShopId);
        String userId2 = getStoreAccountParam().getUserId();
        if (userId2 == null) {
            userId2 = "";
        }
        pairArr[21] = TuplesKt.to("author_id", userId2);
        pairArr[22] = TuplesKt.to("is_from_ad", Integer.valueOf(this.isFromAd));
        String str4 = this.schemaQueryMap.get("modal");
        if (str4 == null) {
            str4 = "";
        }
        pairArr[23] = TuplesKt.to("modal", str4);
        String secUserId2 = getStoreAccountParam().getSecUserId();
        if (secUserId2 == null) {
            secUserId2 = "";
        }
        pairArr[24] = TuplesKt.to("sec_author_id", secUserId2);
        String str5 = this.primaryColor;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[25] = TuplesKt.to("primary_color", str5);
        String str6 = this.secondaryColor;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[26] = TuplesKt.to("secondary_color", str6);
        Double d = this.transparency;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 1.0d;
        }
        pairArr[27] = TuplesKt.to("transparency", Double.valueOf(dDoubleValue));
        String token = getProductBasicRequestParam().getToken();
        if (token == null) {
            token = "";
        }
        pairArr[28] = TuplesKt.to("token", token);
        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(this.passthroughHybrid);
        if (jSONObjectLJIJI2 == null) {
            jSONObjectLJIJI2 = new JSONObject();
        }
        pairArr[29] = TuplesKt.to("pass_through_hybrid", jSONObjectLJIJI2);
        pairArr[30] = TuplesKt.to("store_type", "shop");
        String str7 = this.shopVersion;
        if (str7 == null) {
            str7 = "";
        }
        pairArr[31] = TuplesKt.to("shop_version", str7);
        pairArr[32] = TuplesKt.to("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ(map)));
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (num != null) {
            num.intValue();
            TabStyle tabStyle = this.tabStyles.get(num);
            if ((tabStyle != null && (tmpId = tabStyle.getTemplateId()) != null) || (tmpId = getProductBasicRequestParam().getTmpId()) != null) {
                str2 = tmpId;
            }
            mapMutableMapOf.put("tmp_id", str2);
            mapMutableMapOf.put("tab_type", num);
        }
        String str8 = (String) getPassThroughParam("pass_through_api");
        if (str8 != null && (jSONObjectLJIJI = C337620D5h.LJIJI(str8)) != null) {
            String strOptString = jSONObjectLJIJI.optString("ecom_scene_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            mapMutableMapOf.put("ecom_scene_id", strOptString);
        }
        return mapMutableMapOf;
    }
}
