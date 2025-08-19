package com.ss.android.ugc.aweme.discover.model.request;

import X.C2397761Imx;
import X.C860140Xhx;
import X.C881810Ybo;
import X.C881820Ybp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMusicFormatLuna;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchDslSimplify;
import com.ss.android.ugc.aweme.search.abtest.experiment.AvoidUserChapter;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public abstract class SearchMixFeedListCommonRequest<T> extends AbstractSearchRequest<T> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty anchorItemId$delegate;
    public final ReadWriteProperty avoidUserChapter$delegate;
    public final ReadWriteProperty backtrace$delegate;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty challengeId$delegate;
    public final ReadWriteProperty city$delegate;
    public final ReadWriteProperty cityCode$delegate;
    public final ReadWriteProperty clientEngineExtra$delegate;
    public final ReadWriteProperty clientExtra$delegate;
    public final ReadWriteProperty clientHeight$delegate;
    public final ReadWriteProperty clientHistoryNeedStore$delegate;
    public final ReadWriteProperty clientPrefetchType$delegate;
    public final ReadWriteProperty clientServerExtra$delegate;
    public final ReadWriteProperty clientWidth$delegate;
    public final ReadWriteProperty containerPageName$delegate;
    public final ReadWriteProperty correctType$delegate;
    public final ReadWriteProperty customStyle$delegate;
    public final ReadWriteProperty disableDoubleColumn$delegate;
    public final ReadWriteProperty disableGeneralPerformanceOptFromClient$delegate;
    public final ReadWriteProperty disableHotSpotNewCard$delegate;
    public final ReadWriteProperty disableServerForecast$delegate;
    public final ReadWriteProperty disableSynthesis$delegate;
    public final ReadWriteProperty doubleColumnExperienceOptimize$delegate;
    public final ReadWriteProperty doubleColumnMode$delegate;
    public final ReadWriteProperty doubleColumnModeScene$delegate;
    public final ReadWriteProperty dynamicType$delegate;
    public final ReadWriteProperty effectSdkVersion$delegate;
    public final ReadWriteProperty enableDslSimplify$delegate;
    public final ReadWriteProperty enableHistory$delegate;
    public final ReadWriteProperty enterFromSecond$delegate;
    public final ReadWriteProperty epidemicCardType$delegate;
    public final ReadWriteProperty extra$delegate;
    public final ReadWriteProperty extraCommentSearch$delegate;
    public final ReadWriteProperty extraServerClientParams$delegate;
    public final ReadWriteProperty filterCard$delegate;
    public final ReadWriteProperty filterSelected$delegate;
    public final ReadWriteProperty fromAuthorId$delegate;
    public final ReadWriteProperty generalSearchInnerRerank$delegate;
    public final ReadWriteProperty generalSearchLayoutType$delegate;
    public final ReadWriteProperty goodsInfoCount$delegate;
    public final ReadWriteProperty goodsInfoVersion$delegate;
    public final ReadWriteProperty hotSearch$delegate;
    public final ReadWriteProperty hotspotChallengeId$delegate;
    public final ReadWriteProperty instantAddress$delegate;
    public final ReadWriteProperty isAccessibility$delegate;
    public final ReadWriteProperty isAdaptElder$delegate;
    public final ReadWriteProperty isCoin$delegate;
    public final ReadWriteProperty isFilterSearch$delegate;
    public final ReadWriteProperty isInnerSearch$delegate;
    public final ReadWriteProperty isLargeFontMode$delegate;
    public final ReadWriteProperty isQualityStyle$delegate;
    public final ReadWriteProperty isRefreshRequest$delegate;
    public final ReadWriteProperty layoutColumnNum$delegate;
    public final ReadWriteProperty lifeCommonTransInfo$delegate;
    public final ReadWriteProperty lifeGrouponTrackParam$delegate;
    public final ReadWriteProperty loadmoreRerank$delegate;
    public final ReadOnlyProperty locationPermission$delegate;
    public final ReadWriteProperty lynxSSRApiVersion$delegate;
    public final ReadWriteProperty lynxSSRProps$delegate;
    public final ReadWriteProperty macAddress$delegate;
    public final ReadWriteProperty multiMode$delegate;
    public final ReadWriteProperty musicFormatType$delegate;
    public final ReadWriteProperty nearbyExtraData$delegate;
    public final ReadWriteProperty needFilterSettings$delegate;
    public final ReadWriteProperty offset$delegate;
    public final ReadWriteProperty paramsToEngine$delegate;
    public final ReadWriteProperty prefetchId$delegate;
    public final ReadWriteProperty previousSearchQuery$delegate;
    public final ReadWriteProperty previousSearchTS$delegate;
    public final ReadWriteProperty previousSource$delegate;
    public final ReadWriteProperty pullRefresh$delegate;
    public final ReadWriteProperty searchAlbumStyle$delegate;
    public final ReadWriteProperty searchSessionId$delegate;
    public final ReadWriteProperty sentence$delegate;
    public final ReadWriteProperty sentenceId$delegate;
    public final ReadWriteProperty startSession$delegate;
    public final ReadWriteProperty subChannel$delegate;
    public final ReadWriteProperty suggestWordsLogExtra$delegate;
    public final ReadWriteProperty uiMode$delegate;
    public final ReadWriteProperty userAvatarShrink$delegate;
    public final ReadWriteProperty userAvatarShrinkDouble$delegate;
    public final ReadWriteProperty videoCoverShrink$delegate;
    public final ReadWriteProperty videoCoverShrinkDouble$delegate;

    public final Integer LJJIZ() {
        return (Integer) this.loadmoreRerank$delegate.getValue(this, $$delegatedProperties[67]);
    }

    public final void LJJJJIZL() {
        this.challengeId$delegate.setValue(this, $$delegatedProperties[52], null);
    }

    public final void LJJJJJ() {
        this.city$delegate.setValue(this, $$delegatedProperties[21], null);
    }

    public final void LJJJJJL() {
        this.cityCode$delegate.setValue(this, $$delegatedProperties[22], null);
    }

    public final void LJJJZ() {
        this.containerPageName$delegate.setValue(this, $$delegatedProperties[80], null);
    }

    public final void LJLILLLLZI() {
        this.hotspotChallengeId$delegate.setValue(this, $$delegatedProperties[51], null);
    }

    public final void LJLJJLL() {
        this.layoutColumnNum$delegate.setValue(this, $$delegatedProperties[81], null);
    }

    public final void LLFII() {
        this.sentence$delegate.setValue(this, $$delegatedProperties[50], null);
    }

    public final void LLFZ() {
        this.sentenceId$delegate.setValue(this, $$delegatedProperties[49], null);
    }

    public final void LLIFFJFJJ() {
        this.subChannel$delegate.setValue(this, $$delegatedProperties[48], null);
    }

    public final void LJJIL() {
        ((Number) this.epidemicCardType$delegate.getValue(this, $$delegatedProperties[20])).intValue();
    }

    public final void LJJLIIIJJIZ() {
        this.disableSynthesis$delegate.setValue(this, $$delegatedProperties[14], 0);
    }

    public final void LJJLIIIJLLLLLLLZ() {
        this.dynamicType$delegate.setValue(this, $$delegatedProperties[19], 0);
    }

    public final void LJJLJ() {
        this.epidemicCardType$delegate.setValue(this, $$delegatedProperties[20], 0);
    }

    public final void LJJZZI() {
        this.filterCard$delegate.setValue(this, $$delegatedProperties[16], 0);
    }

    public final void LJLLJ() {
        this.multiMode$delegate.setValue(this, $$delegatedProperties[15], 0);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "offset", "getOffset()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "pullRefresh", "getPullRefresh()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "generalSearchLayoutType", "getGeneralSearchLayoutType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "disableServerForecast", "getDisableServerForecast()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "disableDoubleColumn", "getDisableDoubleColumn()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "generalSearchInnerRerank", "getGeneralSearchInnerRerank()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isInnerSearch", "isInnerSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "disableHotSpotNewCard", "getDisableHotSpotNewCard()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "macAddress", "getMacAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isFilterSearch", "isFilterSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "filterSelected", "getFilterSelected()Lorg/json/JSONObject;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "disableSynthesis", "getDisableSynthesis()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "multiMode", "getMultiMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "filterCard", "getFilterCard()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientWidth", "getClientWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientHeight", "getClientHeight()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "dynamicType", "getDynamicType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "epidemicCardType", "getEpidemicCardType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "city", "getCity()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "cityCode", "getCityCode()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "uiMode", "getUiMode()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        MutablePropertyReference1Impl mutablePropertyReference1Impl25 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "anchorItemId", "getAnchorItemId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl25);
        MutablePropertyReference1Impl mutablePropertyReference1Impl26 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "backtrace", "getBacktrace()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl26);
        MutablePropertyReference1Impl mutablePropertyReference1Impl27 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "extraCommentSearch", "getExtraCommentSearch()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl27);
        MutablePropertyReference1Impl mutablePropertyReference1Impl28 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "fromAuthorId", "getFromAuthorId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl28);
        MutablePropertyReference1Impl mutablePropertyReference1Impl29 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "previousSearchQuery", "getPreviousSearchQuery()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl29);
        MutablePropertyReference1Impl mutablePropertyReference1Impl30 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "previousSearchTS", "getPreviousSearchTS()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl30);
        MutablePropertyReference1Impl mutablePropertyReference1Impl31 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "previousSource", "getPreviousSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl31);
        MutablePropertyReference1Impl mutablePropertyReference1Impl32 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "effectSdkVersion", "getEffectSdkVersion()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl32);
        MutablePropertyReference1Impl mutablePropertyReference1Impl33 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isAccessibility", "isAccessibility()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl33);
        MutablePropertyReference1Impl mutablePropertyReference1Impl34 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isAdaptElder", "isAdaptElder()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl34);
        MutablePropertyReference1Impl mutablePropertyReference1Impl35 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "needFilterSettings", "getNeedFilterSettings()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl35);
        MutablePropertyReference1Impl mutablePropertyReference1Impl36 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "goodsInfoVersion", "getGoodsInfoVersion()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl36);
        MutablePropertyReference1Impl mutablePropertyReference1Impl37 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "enableHistory", "getEnableHistory()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl37);
        MutablePropertyReference1Impl mutablePropertyReference1Impl38 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientExtra", "getClientExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl38);
        MutablePropertyReference1Impl mutablePropertyReference1Impl39 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isLargeFontMode", "isLargeFontMode()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl39);
        MutablePropertyReference1Impl mutablePropertyReference1Impl40 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "goodsInfoCount", "getGoodsInfoCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl40);
        MutablePropertyReference1Impl mutablePropertyReference1Impl41 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, MiPushMessage.KEY_EXTRA, "getExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl41);
        MutablePropertyReference1Impl mutablePropertyReference1Impl42 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "paramsToEngine", "getParamsToEngine()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl42);
        MutablePropertyReference1Impl mutablePropertyReference1Impl43 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientEngineExtra", "getClientEngineExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl43);
        MutablePropertyReference1Impl mutablePropertyReference1Impl44 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientServerExtra", "getClientServerExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl44);
        MutablePropertyReference1Impl mutablePropertyReference1Impl45 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "suggestWordsLogExtra", "getSuggestWordsLogExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl45);
        MutablePropertyReference1Impl mutablePropertyReference1Impl46 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "lynxSSRApiVersion", "getLynxSSRApiVersion()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl46);
        MutablePropertyReference1Impl mutablePropertyReference1Impl47 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "lynxSSRProps", "getLynxSSRProps()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl47);
        MutablePropertyReference1Impl mutablePropertyReference1Impl48 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "disableGeneralPerformanceOptFromClient", "getDisableGeneralPerformanceOptFromClient()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl48);
        MutablePropertyReference1Impl mutablePropertyReference1Impl49 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "subChannel", "getSubChannel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl49);
        MutablePropertyReference1Impl mutablePropertyReference1Impl50 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "sentenceId", "getSentenceId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl50);
        MutablePropertyReference1Impl mutablePropertyReference1Impl51 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "sentence", "getSentence()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl51);
        MutablePropertyReference1Impl mutablePropertyReference1Impl52 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "hotspotChallengeId", "getHotspotChallengeId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl52);
        MutablePropertyReference1Impl mutablePropertyReference1Impl53 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "challengeId", "getChallengeId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl53);
        MutablePropertyReference1Impl mutablePropertyReference1Impl54 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "customStyle", "getCustomStyle()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl54);
        MutablePropertyReference1Impl mutablePropertyReference1Impl55 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isCoin", "isCoin()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl55);
        MutablePropertyReference1Impl mutablePropertyReference1Impl56 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientPrefetchType", "getClientPrefetchType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl56);
        MutablePropertyReference1Impl mutablePropertyReference1Impl57 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "prefetchId", "getPrefetchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl57);
        MutablePropertyReference1Impl mutablePropertyReference1Impl58 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "doubleColumnMode", "getDoubleColumnMode()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl58);
        MutablePropertyReference1Impl mutablePropertyReference1Impl59 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "doubleColumnModeScene", "getDoubleColumnModeScene()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl59);
        MutablePropertyReference1Impl mutablePropertyReference1Impl60 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "extraServerClientParams", "getExtraServerClientParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl60);
        MutablePropertyReference1Impl mutablePropertyReference1Impl61 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "userAvatarShrink", "getUserAvatarShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl61);
        MutablePropertyReference1Impl mutablePropertyReference1Impl62 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "videoCoverShrink", "getVideoCoverShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl62);
        MutablePropertyReference1Impl mutablePropertyReference1Impl63 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "userAvatarShrinkDouble", "getUserAvatarShrinkDouble()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl63);
        MutablePropertyReference1Impl mutablePropertyReference1Impl64 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "videoCoverShrinkDouble", "getVideoCoverShrinkDouble()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl64);
        MutablePropertyReference1Impl mutablePropertyReference1Impl65 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "clientHistoryNeedStore", "getClientHistoryNeedStore()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl65);
        MutablePropertyReference1Impl mutablePropertyReference1Impl66 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "searchAlbumStyle", "getSearchAlbumStyle()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl66);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SearchMixFeedListCommonRequest.class, "locationPermission", "getLocationPermission()I", 0);
        Reflection.property1(propertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl67 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "loadmoreRerank", "getLoadmoreRerank()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl67);
        MutablePropertyReference1Impl mutablePropertyReference1Impl68 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isRefreshRequest", "isRefreshRequest()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl68);
        MutablePropertyReference1Impl mutablePropertyReference1Impl69 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "nearbyExtraData", "getNearbyExtraData()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl69);
        MutablePropertyReference1Impl mutablePropertyReference1Impl70 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "lifeGrouponTrackParam", "getLifeGrouponTrackParam()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl70);
        MutablePropertyReference1Impl mutablePropertyReference1Impl71 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "lifeCommonTransInfo", "getLifeCommonTransInfo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl71);
        MutablePropertyReference1Impl mutablePropertyReference1Impl72 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl72);
        MutablePropertyReference1Impl mutablePropertyReference1Impl73 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "instantAddress", "getInstantAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl73);
        MutablePropertyReference1Impl mutablePropertyReference1Impl74 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "searchSessionId", "getSearchSessionId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl74);
        MutablePropertyReference1Impl mutablePropertyReference1Impl75 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "startSession", "getStartSession()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl75);
        MutablePropertyReference1Impl mutablePropertyReference1Impl76 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "isQualityStyle", "isQualityStyle()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl76);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SearchMixFeedListCommonRequest.class, "enableDslSimplify", "getEnableDslSimplify()I", 0);
        Reflection.property1(propertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl77 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "musicFormatType", "getMusicFormatType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl77);
        MutablePropertyReference1Impl mutablePropertyReference1Impl78 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "doubleColumnExperienceOptimize", "getDoubleColumnExperienceOptimize()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl78);
        MutablePropertyReference1Impl mutablePropertyReference1Impl79 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "containerPageName", "getContainerPageName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl79);
        MutablePropertyReference1Impl mutablePropertyReference1Impl80 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "layoutColumnNum", "getLayoutColumnNum()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl80);
        MutablePropertyReference1Impl mutablePropertyReference1Impl81 = new MutablePropertyReference1Impl(SearchMixFeedListCommonRequest.class, "avoidUserChapter", "getAvoidUserChapter()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl81);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24, mutablePropertyReference1Impl25, mutablePropertyReference1Impl26, mutablePropertyReference1Impl27, mutablePropertyReference1Impl28, mutablePropertyReference1Impl29, mutablePropertyReference1Impl30, mutablePropertyReference1Impl31, mutablePropertyReference1Impl32, mutablePropertyReference1Impl33, mutablePropertyReference1Impl34, mutablePropertyReference1Impl35, mutablePropertyReference1Impl36, mutablePropertyReference1Impl37, mutablePropertyReference1Impl38, mutablePropertyReference1Impl39, mutablePropertyReference1Impl40, mutablePropertyReference1Impl41, mutablePropertyReference1Impl42, mutablePropertyReference1Impl43, mutablePropertyReference1Impl44, mutablePropertyReference1Impl45, mutablePropertyReference1Impl46, mutablePropertyReference1Impl47, mutablePropertyReference1Impl48, mutablePropertyReference1Impl49, mutablePropertyReference1Impl50, mutablePropertyReference1Impl51, mutablePropertyReference1Impl52, mutablePropertyReference1Impl53, mutablePropertyReference1Impl54, mutablePropertyReference1Impl55, mutablePropertyReference1Impl56, mutablePropertyReference1Impl57, mutablePropertyReference1Impl58, mutablePropertyReference1Impl59, mutablePropertyReference1Impl60, mutablePropertyReference1Impl61, mutablePropertyReference1Impl62, mutablePropertyReference1Impl63, mutablePropertyReference1Impl64, mutablePropertyReference1Impl65, mutablePropertyReference1Impl66, propertyReference1Impl, mutablePropertyReference1Impl67, mutablePropertyReference1Impl68, mutablePropertyReference1Impl69, mutablePropertyReference1Impl70, mutablePropertyReference1Impl71, mutablePropertyReference1Impl72, mutablePropertyReference1Impl73, mutablePropertyReference1Impl74, mutablePropertyReference1Impl75, mutablePropertyReference1Impl76, propertyReference1Impl2, mutablePropertyReference1Impl77, mutablePropertyReference1Impl78, mutablePropertyReference1Impl79, mutablePropertyReference1Impl80, mutablePropertyReference1Impl81};
    }

    public final void LJJJ(Integer num) {
        this.isAccessibility$delegate.setValue(this, $$delegatedProperties[32], num);
    }

    public final void LJJJI(Integer num) {
        this.isAdaptElder$delegate.setValue(this, $$delegatedProperties[33], num);
    }

    public final void LJJJIL(String str) {
        this.anchorItemId$delegate.setValue(this, $$delegatedProperties[24], str);
    }

    public final void LJJJJ(String str) {
        this.backtrace$delegate.setValue(this, $$delegatedProperties[25], str);
    }

    public final void LJJJJI(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[72], str);
    }

    public final void LJJJJL(String str) {
        this.clientEngineExtra$delegate.setValue(this, $$delegatedProperties[42], str);
    }

    public final void LJJJJLI(String str) {
        this.clientExtra$delegate.setValue(this, $$delegatedProperties[37], str);
    }

    public final void LJJJJLL(int i) {
        this.clientHeight$delegate.setValue(this, $$delegatedProperties[18], Integer.valueOf(i));
    }

    public final void LJJJJZ(Integer num) {
        this.clientHistoryNeedStore$delegate.setValue(this, $$delegatedProperties[64], num);
    }

    public final void LJJJJZI(String str) {
        this.clientPrefetchType$delegate.setValue(this, $$delegatedProperties[55], str);
    }

    public final void LJJJLIIL(String str) {
        this.clientServerExtra$delegate.setValue(this, $$delegatedProperties[43], str);
    }

    public final void LJJJLL(int i) {
        this.clientWidth$delegate.setValue(this, $$delegatedProperties[17], Integer.valueOf(i));
    }

    public final void LJJJLZIJ(Integer num) {
        this.isCoin$delegate.setValue(this, $$delegatedProperties[54], num);
    }

    public final void LJJL(int i) {
        this.correctType$delegate.setValue(this, $$delegatedProperties[10], Integer.valueOf(i));
    }

    public final void LJJLI(String str) {
        this.customStyle$delegate.setValue(this, $$delegatedProperties[53], str);
    }

    public final void LJJLIIIIJ(int i) {
        this.disableDoubleColumn$delegate.setValue(this, $$delegatedProperties[6], Integer.valueOf(i));
    }

    public final void LJJLIIIJ(Integer num) {
        this.disableGeneralPerformanceOptFromClient$delegate.setValue(this, $$delegatedProperties[47], num);
    }

    public final void LJJLIIIJILLIZJL(int i) {
        this.disableHotSpotNewCard$delegate.setValue(this, $$delegatedProperties[9], Integer.valueOf(i));
    }

    public final void LJJLIIIJJI(int i) {
        this.disableServerForecast$delegate.setValue(this, $$delegatedProperties[5], Integer.valueOf(i));
    }

    public final void LJJLIIIJL(Integer num) {
        this.doubleColumnMode$delegate.setValue(this, $$delegatedProperties[57], num);
    }

    public final void LJJLIIIJLJLI(String str) {
        this.doubleColumnModeScene$delegate.setValue(this, $$delegatedProperties[58], str);
    }

    public final void LJJLIIJ(String str) {
        this.effectSdkVersion$delegate.setValue(this, $$delegatedProperties[31], str);
    }

    public final void LJJLIL(String str) {
        this.enterFromSecond$delegate.setValue(this, $$delegatedProperties[0], str);
    }

    public final void LJJLJLI(String str) {
        this.extra$delegate.setValue(this, $$delegatedProperties[40], str);
    }

    public final void LJJLL(String str) {
        this.extraCommentSearch$delegate.setValue(this, $$delegatedProperties[26], str);
    }

    public final void LJJZ(String str) {
        this.extraServerClientParams$delegate.setValue(this, $$delegatedProperties[59], str);
    }

    public final void LJJZZIII(int i) {
        this.isFilterSearch$delegate.setValue(this, $$delegatedProperties[12], Integer.valueOf(i));
    }

    public final void LJL(JSONObject jSONObject) {
        this.filterSelected$delegate.setValue(this, $$delegatedProperties[13], jSONObject);
    }

    public final void LJLI(String str) {
        this.fromAuthorId$delegate.setValue(this, $$delegatedProperties[27], str);
    }

    public final void LJLIIIL(int i) {
        this.generalSearchInnerRerank$delegate.setValue(this, $$delegatedProperties[7], Integer.valueOf(i));
    }

    public final void LJLIIL(int i) {
        this.generalSearchLayoutType$delegate.setValue(this, $$delegatedProperties[4], Integer.valueOf(i));
    }

    public final void LJLIL(int i) {
        this.hotSearch$delegate.setValue(this, $$delegatedProperties[3], Integer.valueOf(i));
    }

    public final void LJLJI(int i) {
        this.isInnerSearch$delegate.setValue(this, $$delegatedProperties[8], Integer.valueOf(i));
    }

    public final void LJLJJI(String str) {
        this.instantAddress$delegate.setValue(this, $$delegatedProperties[73], null);
    }

    public final void LJLJJL(Integer num) {
        this.isLargeFontMode$delegate.setValue(this, $$delegatedProperties[38], num);
    }

    public final void LJLJL(String str) {
        this.lifeCommonTransInfo$delegate.setValue(this, $$delegatedProperties[71], str);
    }

    public final void LJLJLJ(String str) {
        this.lifeGrouponTrackParam$delegate.setValue(this, $$delegatedProperties[70], str);
    }

    public final void LJLJLLL(Integer num) {
        this.loadmoreRerank$delegate.setValue(this, $$delegatedProperties[67], num);
    }

    public final void LJLL(String str) {
        this.lynxSSRApiVersion$delegate.setValue(this, $$delegatedProperties[45], str);
    }

    public final void LJLLI(String str) {
        this.lynxSSRProps$delegate.setValue(this, $$delegatedProperties[46], str);
    }

    public final void LJLLILLLL(String str) {
        this.macAddress$delegate.setValue(this, $$delegatedProperties[11], str);
    }

    public final void LJLLL(String str) {
        this.nearbyExtraData$delegate.setValue(this, $$delegatedProperties[69], str);
    }

    public final void LJLLLL(Integer num) {
        this.needFilterSettings$delegate.setValue(this, $$delegatedProperties[34], num);
    }

    public final void LJLLLLLL(int i) {
        this.offset$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    public final void LJLZ(String str) {
        this.paramsToEngine$delegate.setValue(this, $$delegatedProperties[41], str);
    }

    public final void LJZ(String str) {
        this.prefetchId$delegate.setValue(this, $$delegatedProperties[56], str);
    }

    public final void LJZI(String str) {
        this.previousSearchQuery$delegate.setValue(this, $$delegatedProperties[28], str);
    }

    public final void LJZL(Long l) {
        this.previousSearchTS$delegate.setValue(this, $$delegatedProperties[29], l);
    }

    public final void LL(String str) {
        this.previousSource$delegate.setValue(this, $$delegatedProperties[30], str);
    }

    public final void LLD(int i) {
        this.pullRefresh$delegate.setValue(this, $$delegatedProperties[2], 0);
    }

    public final void LLF(Integer num) {
        this.isRefreshRequest$delegate.setValue(this, $$delegatedProperties[68], num);
    }

    public final void LLFF(Integer num) {
        this.searchAlbumStyle$delegate.setValue(this, $$delegatedProperties[65], num);
    }

    public final void LLFFF(String str) {
        this.searchSessionId$delegate.setValue(this, $$delegatedProperties[74], str);
    }

    public final void LLI(Integer num) {
        this.startSession$delegate.setValue(this, $$delegatedProperties[75], num);
    }

    public final void LLII(String str) {
        this.suggestWordsLogExtra$delegate.setValue(this, $$delegatedProperties[44], str);
    }

    public final void LLIIII(String str) {
        this.uiMode$delegate.setValue(this, $$delegatedProperties[23], str);
    }

    public final void LLIIIILZ(String str) {
        this.userAvatarShrink$delegate.setValue(this, $$delegatedProperties[60], str);
    }

    public final void LLIIIJ(String str) {
        this.userAvatarShrinkDouble$delegate.setValue(this, $$delegatedProperties[62], str);
    }

    public final void LLIIIL(String str) {
        this.videoCoverShrink$delegate.setValue(this, $$delegatedProperties[61], str);
    }

    public final void LLIIIZ(String str) {
        this.videoCoverShrinkDouble$delegate.setValue(this, $$delegatedProperties[63], str);
    }

    public SearchMixFeedListCommonRequest(String str) {
        super(str);
        this.enterFromSecond$delegate = LIZLLL(null, "enter_from_second");
        this.offset$delegate = LIZJ(0, "offset");
        this.pullRefresh$delegate = LIZJ(0, "is_pull_refresh");
        this.hotSearch$delegate = LIZJ(0, "hot_search");
        this.generalSearchLayoutType$delegate = LIZJ(0, "general_search_layout_type");
        this.disableServerForecast$delegate = LIZJ(0, "disable_server_forecast");
        this.disableDoubleColumn$delegate = LIZJ(0, "disable_double_column");
        this.generalSearchInnerRerank$delegate = LIZJ(0, "general_search_inner_rerank");
        this.isInnerSearch$delegate = LIZJ(0, "is_inner_search");
        this.disableHotSpotNewCard$delegate = LIZJ(0, "disable_hotspot_new_card");
        this.correctType$delegate = LIZJ(0, "query_correct_type");
        this.macAddress$delegate = LIZLLL(null, "mac_address");
        this.isFilterSearch$delegate = LIZJ(0, "is_filter_search");
        this.filterSelected$delegate = LIZLLL(null, "filter_selected");
        this.disableSynthesis$delegate = LIZJ(0, "disable_synthesis");
        this.multiMode$delegate = LIZJ(0, "multi_mod");
        this.filterCard$delegate = LIZJ(0, "single_filter_aladdin");
        this.clientWidth$delegate = LIZJ(0, "client_width");
        this.clientHeight$delegate = LIZJ(0, "client_height");
        this.dynamicType$delegate = LIZJ(0, "dynamic_type");
        this.epidemicCardType$delegate = LIZJ(0, "epidemic_card_type");
        this.city$delegate = LIZLLL(null, "city");
        this.cityCode$delegate = LIZLLL(null, "city_code");
        this.uiMode$delegate = LIZLLL(null, "mode");
        this.anchorItemId$delegate = LIZLLL(null, "anchor_item_id");
        this.backtrace$delegate = LIZLLL(null, "backtrace");
        this.extraCommentSearch$delegate = LIZLLL(null, "extra_comment_search");
        this.fromAuthorId$delegate = LIZLLL(null, "from_author_id");
        this.previousSearchQuery$delegate = LIZLLL(null, "previous_search_query");
        this.previousSearchTS$delegate = LIZLLL(null, "previous_search_ts");
        this.previousSource$delegate = LIZLLL(null, "previous_source");
        this.effectSdkVersion$delegate = LIZLLL(null, "effect_sdk_version");
        this.isAccessibility$delegate = LIZLLL(0, "is_accessibility");
        this.isAdaptElder$delegate = LIZLLL(0, "is_adapt_elder");
        this.needFilterSettings$delegate = LIZLLL(0, "need_filter_settings");
        C881820Ybp c881820Ybp = C881810Ybo.LIZ;
        this.goodsInfoVersion$delegate = LIZJ(Integer.valueOf(c881820Ybp.LIZJ()), "goods_info_version");
        this.enableHistory$delegate = LIZLLL(Integer.valueOf(C2397761Imx.LIZIZ.hasViewHistoryPermission() ? 1 : 0), "enable_history");
        this.clientExtra$delegate = LIZLLL(null, "client_extra");
        this.isLargeFontMode$delegate = LIZLLL(0, "large_font_mode");
        this.goodsInfoCount$delegate = LIZJ(Integer.valueOf(c881820Ybp.LIZ()), "goods_info_count");
        this.extra$delegate = LIZLLL(null, MiPushMessage.KEY_EXTRA);
        this.paramsToEngine$delegate = LIZLLL(null, "params_to_engine");
        this.clientEngineExtra$delegate = LIZLLL(null, "client_engine_extra");
        this.clientServerExtra$delegate = LIZLLL(null, "client_server_extra");
        this.suggestWordsLogExtra$delegate = LIZLLL(null, "suggest_words_log_extra");
        this.lynxSSRApiVersion$delegate = LIZLLL(null, "ssr_api_version");
        this.lynxSSRProps$delegate = LIZLLL(null, "lynx_ssr_props");
        this.disableGeneralPerformanceOptFromClient$delegate = LIZLLL(null, "disable_general_performance_opt_from_client");
        this.subChannel$delegate = LIZLLL(null, "sub_channel");
        this.sentenceId$delegate = LIZLLL(null, "sentence_id");
        this.sentence$delegate = LIZLLL(null, "sentence");
        this.hotspotChallengeId$delegate = LIZLLL(null, "hot_spot_challenge_id");
        this.challengeId$delegate = LIZLLL(null, "challenge_id");
        this.customStyle$delegate = LIZLLL(null, "custom_style");
        this.isCoin$delegate = LIZLLL(null, "is_coin");
        this.clientPrefetchType$delegate = LIZLLL(null, "client_prefetch_type");
        this.prefetchId$delegate = LIZLLL(null, "prefetch_id");
        this.doubleColumnMode$delegate = LIZLLL(null, "double_column_mode");
        this.doubleColumnModeScene$delegate = LIZLLL("", "double_column_mode_scene");
        this.extraServerClientParams$delegate = LIZLLL(null, "extra_server_client_params");
        this.userAvatarShrink$delegate = LIZLLL(null, "user_avatar_shrink");
        this.videoCoverShrink$delegate = LIZLLL(null, "video_cover_shrink");
        this.userAvatarShrinkDouble$delegate = LIZLLL(null, "user_avatar_shrink_double");
        this.videoCoverShrinkDouble$delegate = LIZLLL(null, "video_cover_shrink_double");
        this.clientHistoryNeedStore$delegate = LIZLLL(null, "client_history_need_store");
        this.searchAlbumStyle$delegate = LIZLLL(null, "search_album_style");
        this.locationPermission$delegate = LIZ("location_permission", new ALambdaS857S0100000_26(this, 117));
        this.loadmoreRerank$delegate = LIZLLL(null, "loadmore_rerank");
        this.isRefreshRequest$delegate = LIZLLL(0, "is_refresh_request");
        this.nearbyExtraData$delegate = LIZLLL(null, "nearby_extra_data");
        this.lifeGrouponTrackParam$delegate = LIZLLL(null, "life_groupon_track_param");
        this.lifeCommonTransInfo$delegate = LIZLLL(null, "common_trans_info");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
        this.instantAddress$delegate = LIZLLL(null, "instant_address");
        this.searchSessionId$delegate = LIZLLL(null, "search_session_id");
        this.startSession$delegate = LIZLLL(null, "start_session");
        this.isQualityStyle$delegate = LIZLLL(Integer.valueOf(C860140Xhx.LIZ() ? 1 : 0), "is_quality_style");
        this.enableDslSimplify$delegate = LIZJ(Integer.valueOf(SearchDslSimplify.LIZ() ? 1 : 0), "simplify_mix_card_data");
        this.musicFormatType$delegate = LIZLLL(SearchMusicFormatLuna.LIZ.getValue(), "music_format_type");
        this.doubleColumnExperienceOptimize$delegate = LIZJ(Integer.valueOf(DoubleColumnExperienceOptimize.LIZ()), "double_column_experience_optimize");
        this.containerPageName$delegate = LIZLLL(null, "container_page_name");
        this.layoutColumnNum$delegate = LIZLLL(null, "layout_column_num");
        this.avoidUserChapter$delegate = LIZJ(Integer.valueOf(((Number) AvoidUserChapter.LIZ.getValue()).intValue()), "avoid_user_chapter");
        LJJII("general");
    }
}
