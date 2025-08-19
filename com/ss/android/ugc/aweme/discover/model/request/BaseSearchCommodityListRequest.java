package com.ss.android.ugc.aweme.discover.model.request;

import X.C1181680gkN;
import com.ss.android.ugc.aweme.discover.model.RealTimePushTriggerInfo;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public class BaseSearchCommodityListRequest<RESPONSE> extends C1181680gkN<RESPONSE> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty allShowDoc$delegate;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty btm$delegate;
    public final ReadWriteProperty clientEngineExtra$delegate;
    public final ReadWriteProperty containerParams$delegate;
    public final ReadWriteProperty currentPage$delegate;
    public final ReadWriteProperty docReportInfos$delegate;
    public final ReadWriteProperty ecSearchAbParams$delegate;
    public final ReadWriteProperty ecomMarketAddress$delegate;
    public final ReadWriteProperty ecomSceneId$delegate;
    public final ReadWriteProperty ecomSearchAllPassThrough$delegate;
    public final ReadWriteProperty ecomSearchPassThrough$delegate;
    public final ReadWriteProperty ecomTheme$delegate;
    public final ReadWriteProperty enableSrpScene$delegate;
    public final ReadWriteProperty enterFromSecond$delegate;
    public final ReadWriteProperty entranceTab$delegate;
    public final ReadWriteProperty extra$delegate;
    public final ReadWriteProperty format$delegate;
    public final ReadWriteProperty hasSideBar$delegate;
    public final ReadWriteProperty hybridOnsaleTab$delegate;
    public final ReadWriteProperty instantAddress$delegate;
    public final ReadWriteProperty isLargeFontMode$delegate;
    public final ReadWriteProperty isTabFilter$delegate;
    public final ReadWriteProperty level$delegate;
    public final ReadWriteProperty lynxSSRProps$delegate;
    public final ReadWriteProperty mallSourceType$delegate;
    public final ReadWriteProperty middleTabType$delegate;
    public final ReadWriteProperty miniPack$delegate;
    public final ReadWriteProperty originSearchId$delegate;
    public final ReadWriteProperty pitayaEcomFeature$delegate;
    public final ReadWriteProperty preFetchBtm$delegate;
    public final ReadWriteProperty preTab$delegate;
    public final ReadWriteProperty realTimePushTriggerInfo$delegate;
    public final ReadWriteProperty rebackParams$delegate;
    public final ReadWriteProperty requestType$delegate;
    public final ReadWriteProperty searchFilter$delegate;
    public final ReadWriteProperty searchForceInsertInfo$delegate;
    public final ReadWriteProperty searchSessionId$delegate;
    public final ReadWriteProperty showGuideSearchWords$delegate;
    public final ReadWriteProperty shownCount$delegate;
    public final ReadWriteProperty sortFilterStatus$delegate;
    public final ReadWriteProperty sortParams$delegate;
    public final ReadWriteProperty targetTab$delegate;

    public final void LJJJJIZL() {
        this.containerParams$delegate.setValue(this, $$delegatedProperties[18], null);
    }

    public final void LJJZZIII() {
        this.searchFilter$delegate.setValue(this, $$delegatedProperties[1], 1);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "requestType", "getRequestType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "searchFilter", "getSearchFilter()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "level", "getLevel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "originSearchId", "getOriginSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "sortParams", "getSortParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "sortFilterStatus", "getSortFilterStatus()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "ecomTheme", "getEcomTheme()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, MiPushMessage.KEY_EXTRA, "getExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "shownCount", "getShownCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "format", "getFormat()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "ecomSceneId", "getEcomSceneId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "currentPage", "getCurrentPage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "rebackParams", "getRebackParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "preTab", "getPreTab()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "ecomMarketAddress", "getEcomMarketAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "entranceTab", "getEntranceTab()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "containerParams", "getContainerParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "clientEngineExtra", "getClientEngineExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "docReportInfos", "getDocReportInfos()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "ecomSearchPassThrough", "getEcomSearchPassThrough()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "ecomSearchAllPassThrough", "getEcomSearchAllPassThrough()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "showGuideSearchWords", "getShowGuideSearchWords()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        MutablePropertyReference1Impl mutablePropertyReference1Impl25 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "searchForceInsertInfo", "getSearchForceInsertInfo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl25);
        MutablePropertyReference1Impl mutablePropertyReference1Impl26 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "realTimePushTriggerInfo", "getRealTimePushTriggerInfo()Lcom/ss/android/ugc/aweme/discover/model/RealTimePushTriggerInfo;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl26);
        MutablePropertyReference1Impl mutablePropertyReference1Impl27 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "lynxSSRProps", "getLynxSSRProps()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl27);
        MutablePropertyReference1Impl mutablePropertyReference1Impl28 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "targetTab", "getTargetTab()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl28);
        MutablePropertyReference1Impl mutablePropertyReference1Impl29 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl29);
        MutablePropertyReference1Impl mutablePropertyReference1Impl30 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "btm", "getBtm()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl30);
        MutablePropertyReference1Impl mutablePropertyReference1Impl31 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "mallSourceType", "getMallSourceType()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl31);
        MutablePropertyReference1Impl mutablePropertyReference1Impl32 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "allShowDoc", "getAllShowDoc()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl32);
        MutablePropertyReference1Impl mutablePropertyReference1Impl33 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "instantAddress", "getInstantAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl33);
        MutablePropertyReference1Impl mutablePropertyReference1Impl34 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "miniPack", "getMiniPack()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl34);
        MutablePropertyReference1Impl mutablePropertyReference1Impl35 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "hybridOnsaleTab", "getHybridOnsaleTab()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl35);
        MutablePropertyReference1Impl mutablePropertyReference1Impl36 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "enableSrpScene", "getEnableSrpScene()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl36);
        MutablePropertyReference1Impl mutablePropertyReference1Impl37 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "searchSessionId", "getSearchSessionId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl37);
        MutablePropertyReference1Impl mutablePropertyReference1Impl38 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "pitayaEcomFeature", "getPitayaEcomFeature()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl38);
        MutablePropertyReference1Impl mutablePropertyReference1Impl39 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "middleTabType", "getMiddleTabType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl39);
        MutablePropertyReference1Impl mutablePropertyReference1Impl40 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "preFetchBtm", "getPreFetchBtm()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl40);
        MutablePropertyReference1Impl mutablePropertyReference1Impl41 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "isTabFilter", "isTabFilter()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl41);
        MutablePropertyReference1Impl mutablePropertyReference1Impl42 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "hasSideBar", "getHasSideBar()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl42);
        MutablePropertyReference1Impl mutablePropertyReference1Impl43 = new MutablePropertyReference1Impl(BaseSearchCommodityListRequest.class, "ecSearchAbParams", "getEcSearchAbParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl43);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24, mutablePropertyReference1Impl25, mutablePropertyReference1Impl26, mutablePropertyReference1Impl27, mutablePropertyReference1Impl28, mutablePropertyReference1Impl29, mutablePropertyReference1Impl30, mutablePropertyReference1Impl31, mutablePropertyReference1Impl32, mutablePropertyReference1Impl33, mutablePropertyReference1Impl34, mutablePropertyReference1Impl35, mutablePropertyReference1Impl36, mutablePropertyReference1Impl37, mutablePropertyReference1Impl38, mutablePropertyReference1Impl39, mutablePropertyReference1Impl40, mutablePropertyReference1Impl41, mutablePropertyReference1Impl42, mutablePropertyReference1Impl43};
    }

    public final void LJJJI(String str) {
        this.allShowDoc$delegate.setValue(this, $$delegatedProperties[31], str);
    }

    public final void LJJJIL(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[28], str);
    }

    public final void LJJJJ(String str) {
        this.btm$delegate.setValue(this, $$delegatedProperties[29], str);
    }

    public final void LJJJJI(String str) {
        this.clientEngineExtra$delegate.setValue(this, $$delegatedProperties[19], str);
    }

    public final void LJJJJJ(String str) {
        this.currentPage$delegate.setValue(this, $$delegatedProperties[13], str);
    }

    public final void LJJJJJL(String str) {
        this.docReportInfos$delegate.setValue(this, $$delegatedProperties[20], str);
    }

    public final void LJJJJL(String str) {
        this.ecSearchAbParams$delegate.setValue(this, $$delegatedProperties[42], str);
    }

    public final void LJJJJLI(String str) {
        this.ecomMarketAddress$delegate.setValue(this, $$delegatedProperties[16], str);
    }

    public final void LJJJJLL(String str) {
        this.ecomSceneId$delegate.setValue(this, $$delegatedProperties[12], str);
    }

    public final void LJJJJZ(String str) {
        this.ecomSearchAllPassThrough$delegate.setValue(this, $$delegatedProperties[22], str);
    }

    public final void LJJJJZI(String str) {
        this.ecomSearchPassThrough$delegate.setValue(this, $$delegatedProperties[21], str);
    }

    public final void LJJJLIIL(String str) {
        this.ecomTheme$delegate.setValue(this, $$delegatedProperties[6], str);
    }

    public final void LJJJLL(Integer num) {
        this.enableSrpScene$delegate.setValue(this, $$delegatedProperties[35], num);
    }

    public final void LJJJLZIJ(String str) {
        this.enterFromSecond$delegate.setValue(this, $$delegatedProperties[9], str);
    }

    public final void LJJJZ(String str) {
        this.entranceTab$delegate.setValue(this, $$delegatedProperties[17], str);
    }

    public final void LJJL(String str) {
        this.extra$delegate.setValue(this, $$delegatedProperties[7], str);
    }

    public final void LJJLI(String str) {
        this.format$delegate.setValue(this, $$delegatedProperties[11], str);
    }

    public final void LJJLIIIIJ(boolean z) {
        this.hasSideBar$delegate.setValue(this, $$delegatedProperties[41], Boolean.valueOf(z));
    }

    public final void LJJLIIIJ(Integer num) {
        this.hybridOnsaleTab$delegate.setValue(this, $$delegatedProperties[34], num);
    }

    public final void LJJLIIIJILLIZJL(String str) {
        this.instantAddress$delegate.setValue(this, $$delegatedProperties[32], str);
    }

    public final void LJJLIIIJJI(String str) {
        this.level$delegate.setValue(this, $$delegatedProperties[2], str);
    }

    public final void LJJLIIIJJIZ(String str) {
        this.lynxSSRProps$delegate.setValue(this, $$delegatedProperties[26], str);
    }

    public final void LJJLIIIJL(Integer num) {
        this.mallSourceType$delegate.setValue(this, $$delegatedProperties[30], num);
    }

    public final void LJJLIIIJLJLI(String str) {
        this.middleTabType$delegate.setValue(this, $$delegatedProperties[38], str);
    }

    public final void LJJLIIIJLLLLLLLZ(Integer num) {
        this.miniPack$delegate.setValue(this, $$delegatedProperties[33], num);
    }

    public final void LJJLIIJ(String str) {
        this.originSearchId$delegate.setValue(this, $$delegatedProperties[3], str);
    }

    public final void LJJLIL(String str) {
        this.pitayaEcomFeature$delegate.setValue(this, $$delegatedProperties[37], str);
    }

    public final void LJJLJ(String str) {
        this.preFetchBtm$delegate.setValue(this, $$delegatedProperties[39], str);
    }

    public final void LJJLJLI(String str) {
        this.preTab$delegate.setValue(this, $$delegatedProperties[15], str);
    }

    public final void LJJLL(RealTimePushTriggerInfo realTimePushTriggerInfo) {
        this.realTimePushTriggerInfo$delegate.setValue(this, $$delegatedProperties[25], realTimePushTriggerInfo);
    }

    public final void LJJZ(String str) {
        this.rebackParams$delegate.setValue(this, $$delegatedProperties[14], str);
    }

    public final void LJJZZI(int i) {
        this.requestType$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public final void LJL(String str) {
        this.searchForceInsertInfo$delegate.setValue(this, $$delegatedProperties[24], str);
    }

    public final void LJLI(String str) {
        this.searchSessionId$delegate.setValue(this, $$delegatedProperties[36], str);
    }

    public final void LJLIIIL(int i) {
        this.showGuideSearchWords$delegate.setValue(this, $$delegatedProperties[23], Integer.valueOf(i));
    }

    public final void LJLIIL(int i) {
        this.shownCount$delegate.setValue(this, $$delegatedProperties[8], Integer.valueOf(i));
    }

    public final void LJLIL(String str) {
        this.sortParams$delegate.setValue(this, $$delegatedProperties[4], str);
    }

    public final void LJLILLLLZI(Integer num) {
        this.isTabFilter$delegate.setValue(this, $$delegatedProperties[40], num);
    }

    public final void LJLJI(String str) {
        this.targetTab$delegate.setValue(this, $$delegatedProperties[27], str);
    }

    public BaseSearchCommodityListRequest(String str) {
        super(str);
        int i = 0;
        this.requestType$delegate = LIZJ(0, "request_type");
        this.searchFilter$delegate = LIZJ(0, "search_filter");
        this.level$delegate = LIZLLL(null, "level");
        this.originSearchId$delegate = LIZLLL(null, "original_search_id");
        this.sortParams$delegate = LIZLLL(null, "sort_params");
        this.sortFilterStatus$delegate = LIZLLL(null, "sort_filter_status");
        this.ecomTheme$delegate = LIZLLL(null, "ecom_theme");
        this.extra$delegate = LIZLLL(null, MiPushMessage.KEY_EXTRA);
        this.shownCount$delegate = LIZJ(0, "shown_count");
        this.enterFromSecond$delegate = LIZLLL(null, "enter_from_second");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            i = 1;
        }
        this.isLargeFontMode$delegate = LIZJ(Integer.valueOf(i), "large_font_mode");
        this.format$delegate = LIZLLL(null, "format");
        this.ecomSceneId$delegate = LIZLLL(null, "ecom_scene_id");
        this.currentPage$delegate = LIZLLL(null, "current_page");
        this.rebackParams$delegate = LIZLLL(null, "reback_params");
        this.preTab$delegate = LIZLLL(null, "pre_tab");
        this.ecomMarketAddress$delegate = LIZLLL(null, "address");
        this.entranceTab$delegate = LIZLLL(null, "entrance_tab");
        this.containerParams$delegate = LIZLLL(null, "container_params");
        this.clientEngineExtra$delegate = LIZLLL(null, "client_engine_extra");
        this.docReportInfos$delegate = LIZLLL(null, "doc_report_infos");
        this.ecomSearchPassThrough$delegate = LIZLLL(null, "ecom_search_pass_through");
        this.ecomSearchAllPassThrough$delegate = LIZLLL(null, "ecom_search_all_pass_through");
        this.showGuideSearchWords$delegate = LIZJ(1, "show_guide_search_words");
        this.searchForceInsertInfo$delegate = LIZLLL(null, "search_force_insert_info");
        this.realTimePushTriggerInfo$delegate = LIZLLL(null, "real_time_push_trigger_info");
        this.lynxSSRProps$delegate = LIZLLL(null, "lynx_ssr_props");
        this.targetTab$delegate = LIZLLL(null, "target_tab");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
        this.btm$delegate = LIZLLL(null, "btm");
        this.mallSourceType$delegate = LIZLLL(null, "mall_source_type");
        this.allShowDoc$delegate = LIZLLL(null, "show_docs");
        this.instantAddress$delegate = LIZLLL(null, "instant_address");
        this.miniPack$delegate = LIZLLL(null, "mini_pack");
        this.hybridOnsaleTab$delegate = LIZLLL(null, "hybrid_onsale_tab");
        this.enableSrpScene$delegate = LIZLLL(null, "enable_srp_search_scene");
        this.searchSessionId$delegate = LIZLLL(null, "search_session_id");
        this.pitayaEcomFeature$delegate = LIZLLL(null, "pitaya_ecom_feature");
        this.middleTabType$delegate = LIZLLL(null, "middle_tab_type");
        this.preFetchBtm$delegate = LIZLLL(null, "prefetch-btm");
        this.isTabFilter$delegate = LIZLLL(null, "is_tab_filter");
        this.hasSideBar$delegate = LIZJ(Boolean.FALSE, "has_sidebar");
        this.ecSearchAbParams$delegate = LIZLLL(null, "ec_search_ab_params");
        LJJII("goods");
    }
}
