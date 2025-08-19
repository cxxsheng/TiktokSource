package com.ss.android.ugc.aweme.search.op.standard;

import X.C1183580gnR;
import X.C1183750gni;
import X.C1183760gnj;
import X.C1183770gnk;
import X.C1183900gnx;
import X.C1183910gny;
import X.C1IUN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public abstract class AbstractSearchRequest<T> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1183580gnR Companion;
    public static final float DEVICE_SCORE;
    public transient Map<String, String> LIZIZ;
    public transient boolean LIZJ;
    public final ReadOnlyProperty addressBookAccess$delegate;
    public final ReadWriteProperty clientServerPassForOnce$delegate;
    public final ReadWriteProperty correctedLevel$delegate;
    public final ReadWriteProperty count$delegate;
    public final ReadOnlyProperty deviceScore$delegate;
    public final ReadWriteProperty docLayoutType$delegate;
    public final ReadWriteProperty enterFrom$delegate;
    public final ReadWriteProperty fromGroupId$delegate;
    public final ReadWriteProperty historySendBackDocs$delegate;
    public final ReadWriteProperty initSearchId$delegate;
    public final ReadWriteProperty initSearchKeyword$delegate;
    public final ReadWriteProperty initSearchSource$delegate;
    public final ReadWriteProperty innerAbstractAiBot$delegate;
    public final ReadWriteProperty isAfterLocate$delegate;
    public final ReadWriteProperty isDoubleColumnLeft$delegate;
    public final ReadWriteProperty keyword$delegate;
    public final ReadOnlyProperty locationAccess$delegate;
    public final ReadWriteProperty newSearchFrameworkParams$delegate;
    public final ReadWriteProperty originQuery$delegate;
    public final ReadWriteProperty preGeneralSearchId$delegate;
    public final ReadWriteProperty previousSearchId$delegate;
    public final ReadOnlyProperty privacySearch$delegate;
    public final ReadWriteProperty searchChannel$delegate;
    public final ReadWriteProperty searchId$delegate;
    public final ReadWriteProperty searchScene$delegate;
    public final ReadWriteProperty searchSource$delegate;
    public final ReadWriteProperty switchTabFrom$delegate;
    public final ReadWriteProperty tabGuideExtra$delegate;
    public final ReadWriteProperty templateExtraInfo$delegate;
    public final transient C1183750gni LIZ = new C1183750gni();
    public final ReadWriteProperty niceSearchType$delegate = LIZLLL(null, "nice_search_type");

    public final String LJFF() {
        return (String) this.enterFrom$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final String LJI() {
        return (String) this.keyword$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Integer LJII() {
        return (Integer) this.locationAccess$delegate.getValue(this, $$delegatedProperties[27]);
    }

    public final String LJIIIIZZ() {
        return (String) this.niceSearchType$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final String LJIIIZ() {
        return (String) this.previousSearchId$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final String LJIIJ() {
        return (String) this.searchChannel$delegate.getValue(this, $$delegatedProperties[11]);
    }

    public final String LJIIJJI() {
        return (String) this.searchId$delegate.getValue(this, $$delegatedProperties[14]);
    }

    public final String LJIIL() {
        return (String) this.searchScene$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final String LJIILIIL() {
        return (String) this.searchSource$delegate.getValue(this, $$delegatedProperties[12]);
    }

    public final int LJ() {
        return ((Number) this.count$delegate.getValue(this, $$delegatedProperties[2])).intValue();
    }

    public final Map<String, String> LJJIJLIJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : this.LIZ.LIZ.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(key, value.toString());
            }
        }
        Map<String, String> map = this.LIZIZ;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v60, types: [X.0gnR] */
    static {
        float orUpdateDeviceScore;
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "niceSearchType", "getNiceSearchType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "keyword", "getKeyword()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "count", "getCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "searchScene", "getSearchScene()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "previousSearchId", "getPreviousSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "preGeneralSearchId", "getPreGeneralSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "initSearchId", "getInitSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "initSearchSource", "getInitSearchSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "initSearchKeyword", "getInitSearchKeyword()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "switchTabFrom", "getSwitchTabFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "searchChannel", "getSearchChannel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "searchSource", "getSearchSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "fromGroupId", "getFromGroupId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "searchId", "getSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "tabGuideExtra", "getTabGuideExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "isAfterLocate", "isAfterLocate()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "isDoubleColumnLeft", "isDoubleColumnLeft()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "correctedLevel", "getCorrectedLevel()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "originQuery", "getOriginQuery()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "historySendBackDocs", "getHistorySendBackDocs()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "docLayoutType", "getDocLayoutType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "innerAbstractAiBot", "getInnerAbstractAiBot()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "clientServerPassForOnce", "getClientServerPassForOnce()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        MutablePropertyReference1Impl mutablePropertyReference1Impl25 = new MutablePropertyReference1Impl(AbstractSearchRequest.class, "templateExtraInfo", "getTemplateExtraInfo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractSearchRequest.class, "newSearchFrameworkParams", "getNewSearchFrameworkParams()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbstractSearchRequest.class, "addressBookAccess", "getAddressBookAccess()I", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AbstractSearchRequest.class, "locationAccess", "getLocationAccess()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AbstractSearchRequest.class, "privacySearch", "getPrivacySearch()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AbstractSearchRequest.class, "deviceScore", "getDeviceScore()F", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24, mutablePropertyReference1Impl25, propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        Companion = new Object() { // from class: X.0gnR
        };
        try {
            orUpdateDeviceScore = DeviceScoreCacheManager.getOrUpdateDeviceScore();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.op.sta7.AbstractSearchRequest", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "Fail to getByteBenchDeviceScore");
            orUpdateDeviceScore = -1.0f;
        }
        DEVICE_SCORE = orUpdateDeviceScore;
    }

    public final C1183760gnj LIZIZ(Function0 getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        C1183750gni c1183750gni = this.LIZ;
        c1183750gni.getClass();
        return new C1183760gnj(c1183750gni, getter);
    }

    public final void LJIILJJIL(boolean z) {
        this.isAfterLocate$delegate.setValue(this, $$delegatedProperties[16], Boolean.valueOf(z));
    }

    public final void LJIILL(int i) {
        this.count$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(i));
    }

    public final void LJIILLIIL(String str) {
        this.docLayoutType$delegate.setValue(this, $$delegatedProperties[21], str);
    }

    public final void LJIIZILJ(Integer num) {
        this.isDoubleColumnLeft$delegate.setValue(this, $$delegatedProperties[17], num);
    }

    public final void LJIJ(String str) {
        this.enterFrom$delegate.setValue(this, $$delegatedProperties[10], str);
    }

    public final void LJIJI(String str) {
        this.fromGroupId$delegate.setValue(this, $$delegatedProperties[13], str);
    }

    public final void LJIJJ(String str) {
        this.historySendBackDocs$delegate.setValue(this, $$delegatedProperties[20], str);
    }

    public final void LJIJJLI(String str) {
        this.initSearchId$delegate.setValue(this, $$delegatedProperties[6], str);
    }

    public final void LJIL(String str) {
        this.initSearchKeyword$delegate.setValue(this, $$delegatedProperties[8], str);
    }

    public final void LJJ(String str) {
        this.initSearchSource$delegate.setValue(this, $$delegatedProperties[7], str);
    }

    public final void LJJI(String str) {
        this.innerAbstractAiBot$delegate.setValue(this, $$delegatedProperties[22], str);
    }

    public final void LJJIFFI(String str) {
        this.keyword$delegate.setValue(this, $$delegatedProperties[1], str);
    }

    public final void LJJII(String str) {
        this.niceSearchType$delegate.setValue(this, $$delegatedProperties[0], str);
    }

    public final void LJJIII(String str) {
        this.preGeneralSearchId$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    public final void LJJIIJ(String str) {
        this.previousSearchId$delegate.setValue(this, $$delegatedProperties[4], str);
    }

    public final void LJJIIZ(String str) {
        this.searchChannel$delegate.setValue(this, $$delegatedProperties[11], str);
    }

    public final void LJJIIZI(String str) {
        this.searchId$delegate.setValue(this, $$delegatedProperties[14], str);
    }

    public final void LJJIJ(String str) {
        this.searchScene$delegate.setValue(this, $$delegatedProperties[3], str);
    }

    public final void LJJIJIIJI(String str) {
        this.searchSource$delegate.setValue(this, $$delegatedProperties[12], str);
    }

    public final void LJJIJIIJIL(String str) {
        this.switchTabFrom$delegate.setValue(this, $$delegatedProperties[9], str);
    }

    public final void LJJIJIL(String str) {
        this.tabGuideExtra$delegate.setValue(this, $$delegatedProperties[15], str);
    }

    public final void LJJIJL(String str) {
        this.templateExtraInfo$delegate.setValue(this, $$delegatedProperties[24], str);
    }

    public final void LJJIIJZLJL(QueryCorrectInfo queryCorrectInfo) {
        if (queryCorrectInfo != null) {
            Integer numValueOf = Integer.valueOf(queryCorrectInfo.getCorrectedLevel());
            ReadWriteProperty readWriteProperty = this.correctedLevel$delegate;
            KProperty<?>[] kPropertyArr = $$delegatedProperties;
            readWriteProperty.setValue(this, kPropertyArr[18], numValueOf);
            this.originQuery$delegate.setValue(this, kPropertyArr[19], queryCorrectInfo.getOriginQuery());
        }
    }

    public AbstractSearchRequest(String str) {
        String groupId;
        String jSONString = null;
        this.keyword$delegate = LIZLLL(str == null ? "" : str, "keyword");
        this.count$delegate = LIZJ(10, "count");
        this.searchScene$delegate = LIZLLL(null, "search_scene");
        this.previousSearchId$delegate = LIZLLL(null, "previous_searchid");
        this.preGeneralSearchId$delegate = LIZLLL(null, "pre_general_search_id");
        this.initSearchId$delegate = LIZLLL(null, "init_search_id");
        this.initSearchSource$delegate = LIZLLL(null, "init_search_source");
        this.initSearchKeyword$delegate = LIZLLL(null, "init_search_keyword");
        this.switchTabFrom$delegate = LIZLLL(null, "switch_tab_from");
        this.enterFrom$delegate = LIZLLL(null, "enter_from");
        this.searchChannel$delegate = LIZLLL(null, "search_channel");
        this.searchSource$delegate = LIZLLL(null, "search_source");
        this.fromGroupId$delegate = LIZLLL("", "from_group_id");
        this.searchId$delegate = LIZLLL(null, "search_id");
        this.tabGuideExtra$delegate = LIZLLL(null, "tab_guide_extra");
        this.isAfterLocate$delegate = LIZJ(Boolean.FALSE, "is_after_locate");
        this.isDoubleColumnLeft$delegate = LIZLLL(0, "is_double_column_left");
        this.correctedLevel$delegate = LIZLLL(null, "correct_level");
        this.originQuery$delegate = LIZLLL(null, "origin_query");
        this.historySendBackDocs$delegate = LIZLLL(null, "history_send_back_docs");
        this.docLayoutType$delegate = LIZLLL(null, "doc_layout_type");
        this.innerAbstractAiBot$delegate = LIZLLL(null, "inner_abstract_ai_bot");
        this.clientServerPassForOnce$delegate = LIZLLL(null, "client_server_pass_for_once");
        this.templateExtraInfo$delegate = LIZLLL(null, "template_extra_info");
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("new_search_framework_page", "vertical_result_page");
            jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap);
        }
        this.newSearchFrameworkParams$delegate = LIZLLL(jSONString, "new_search_framework_params");
        this.addressBookAccess$delegate = LIZ("address_book_access", AFLambdaS317S0000000_19.get$arr$(872));
        this.locationAccess$delegate = LIZ("location_access", AFLambdaS305S0000000_9.get$arr$(461));
        this.privacySearch$delegate = LIZ("no_trace_search_switch", AFLambdaS324S0000000_26.get$arr$(779));
        this.deviceScore$delegate = LIZ("device_score", AFLambdaS324S0000000_26.get$arr$(778));
        this.LIZJ = true;
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null && (groupId = searchEnterParamLLIIIILZ.getGroupId()) != null && groupId.length() > 0) {
            LJIJI(groupId);
        }
    }

    public final C1183910gny LIZLLL(Object obj, String serializedName) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        C1183750gni c1183750gni = this.LIZ;
        c1183750gni.getClass();
        return new C1183910gny(c1183750gni, serializedName, obj);
    }

    public final C1183770gnk LIZ(String serializedName, Function0 getter) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        Intrinsics.checkNotNullParameter(getter, "getter");
        C1183750gni c1183750gni = this.LIZ;
        c1183750gni.getClass();
        return new C1183770gnk(c1183750gni, serializedName, getter);
    }

    public final C1183900gnx LIZJ(Object defaultValue, String serializedName) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        C1183750gni c1183750gni = this.LIZ;
        c1183750gni.getClass();
        return new C1183900gnx(c1183750gni, serializedName, defaultValue);
    }
}
