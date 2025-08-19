package com.ss.android.ugc.aweme.services.publish;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ExtensionDataRepo extends ViewModel {
    public final MutableLiveData<Boolean> addLifeGoodsAnchorFromComposer;
    public final MutableLiveData<Boolean> addedTagsInfo;
    public final MutableLiveData<Boolean> anchorExtension;
    public final MutableLiveData<Boolean> anchorForceDisable;
    public final MutableLiveData<Object> anchorListChange;
    public final MutableLiveData<Boolean> anchorState;
    public final MutableLiveData<Boolean> arExtension;
    public final MutableLiveData<Boolean> beautyExtension;
    public final MutableLiveData<Boolean> bookAnchorShow;
    public final MutableLiveData<Boolean> couponExtension;
    public final MutableLiveData<Boolean> ecAnchorState;
    public final MutableLiveData<Boolean> enterpriseMarketingExtension;
    public final MutableLiveData<Boolean> enterpriseMarketingToolSelected;
    public final MutableLiveData<Boolean> enterpriseMarketingToolState;
    public final MutableLiveData<Boolean> gameExtension;
    public final MutableLiveData<Boolean> generalExtension;
    public final MutableLiveData<Boolean> goodsExtension;
    public final MutableLiveData<Boolean> goodsState;
    public final MutableLiveData<Boolean> hasPoiActivity;
    public final MutableLiveData<Boolean> hideTCPoiLayerView;
    public final MutableLiveData<Boolean> i18nShopExtension;
    public IPermissionAction iPermissionAction;
    public final MutableLiveData<Boolean> interceptCheckStarAtlasOrder;
    public final MutableLiveData<Boolean> isClickSugView;
    public final MutableLiveData<Boolean> isECAnchorAdd;
    public final MutableLiveData<Boolean> isGoodsAdd;
    public final MutableLiveData<Boolean> isJingxuanAnchorAdd;
    public final MutableLiveData<Boolean> isPoiAdd;
    public final MutableLiveData<Boolean> isPoiGoodsAdd;
    public final MutableLiveData<Boolean> isPoiListAdd;
    public final MutableLiveData<Boolean> linkExtension;
    public final MutableLiveData<Boolean> linkState;
    public final MutableLiveData<Boolean> liveExtension;
    public final MutableLiveData<Boolean> locationActivityExtension;
    public final MutableLiveData<Boolean> locationActivityVisible;
    public final MutableLiveData<Boolean> locationDialogShow;
    public final MutableLiveData<Boolean> locationState;
    public final MutableLiveData<Boolean> mediumExtension;
    public final MutableLiveData<Boolean> microAppExtension;
    public final MutableLiveData<Boolean> movieExtension;
    public final NextLiveData<Integer> payTypeVideoTypeChanged;
    public final NextLiveData<Integer> permissionChanged;
    public final MutableLiveData<Boolean> poiDefaultSelectedState;
    public final MutableLiveData<Boolean> poiExtension;
    public final MutableLiveData<ExtensionState> poiGoodsState;
    public final MutableLiveData<Boolean> poiLandingCheck;
    public final MutableLiveData<ExtensionState> poiTaskState;
    public final MutableLiveData<String> poiUserType;
    public final MutableLiveData<Boolean> postExtension;
    public final MutableLiveData<Boolean> seedingExtension;
    public final MutableLiveData<PoiStruct> selectPoi;
    public Function1<? super Integer, Boolean> showPermissionAction;
    public final MutableLiveData<Boolean> starAtlasExtension;
    public final MutableLiveData<Boolean> starAtlasState;
    public final MutableLiveData<Boolean> wikiExtension;
    public final MutableLiveData<Boolean> withPoiOrGoodsAnchor;
    public final MutableLiveData<Boolean> withStarAtlasAnchor;
    public final MutableLiveData<Boolean> withStarAtlasMission;
    public final MutableLiveData<Boolean> withStarAtlasOrderGoods;
    public final MutableLiveData<Boolean> withStarAtlasOrderLink;
    public final MutableLiveData<Boolean> withStarAtlasOrderPoi;
    public final MutableLiveData<Boolean> xtExtension;
    public Function0<Unit> resetPoiAction = AFLambdaS340S0000000_42.get$arr$(279);
    public Function0<Unit> resetLinkAction = AFLambdaS340S0000000_42.get$arr$(278);
    public Function0<Unit> recordLinkAction = AFLambdaS340S0000000_42.get$arr$(273);
    public Function0<Unit> revertLinkAction = AFLambdaS340S0000000_42.get$arr$(280);
    public Function0<Unit> resetGoodsAction = AFLambdaS340S0000000_42.get$arr$(277);
    public Function0<Unit> resetAnchor = AFLambdaS340S0000000_42.get$arr$(275);
    public Function1<? super POIModel, Unit> setPoiActivity = AFLambdaS401S0000000_42.get$arr$(104);
    public Function0<Unit> addStarAtlasTag = AFLambdaS340S0000000_42.get$arr$(272);
    public Function2<? super POIModel, ? super Integer, Unit> updatePoiModel = AFLambdaS422S0000000_9.get$arr$(43);
    public Function0<Unit> removeStarAtlasTag = AFLambdaS340S0000000_42.get$arr$(274);
    public Function1<? super String, Unit> updateLink = AFLambdaS401S0000000_42.get$arr$(105);
    public MutableLiveData<String> restoreGoodsPublishModel = new MutableLiveData<>();
    public Function0<Unit> resetECCommonAnchorAction = AFLambdaS340S0000000_42.get$arr$(276);
    public MutableLiveData<String> zipUrl = new MutableLiveData<>();
    public MutableLiveData<String> embeddingUri = new MutableLiveData<>();
    public final AnchorUpdater updateAnchor = new AnchorUpdater();
    public final MutableLiveData<AnchorTransData> recommendAnchor = new MutableLiveData<>();
    public MutableLiveData<Boolean> anchorExtensionShowPoi = new MutableLiveData<>();
    public final MutableLiveData<Unit> removeExtraAnchor = new MutableLiveData<>();
    public final MutableLiveData<Unit> clearAnchor = new MutableLiveData<>();

    public final MutableLiveData<Boolean> getAddLifeGoodsAnchorFromComposer() {
        return this.addLifeGoodsAnchorFromComposer;
    }

    public final Function0<Unit> getAddStarAtlasTag() {
        return this.addStarAtlasTag;
    }

    public final MutableLiveData<Boolean> getAddedTagsInfo() {
        return this.addedTagsInfo;
    }

    public final MutableLiveData<Boolean> getAnchorExtension() {
        return this.anchorExtension;
    }

    public final MutableLiveData<Boolean> getAnchorExtensionShowPoi() {
        return this.anchorExtensionShowPoi;
    }

    public final MutableLiveData<Boolean> getAnchorForceDisable() {
        return this.anchorForceDisable;
    }

    public final MutableLiveData<Object> getAnchorListChange() {
        return this.anchorListChange;
    }

    public final MutableLiveData<Boolean> getAnchorState() {
        return this.anchorState;
    }

    public final MutableLiveData<Boolean> getArExtension() {
        return this.arExtension;
    }

    public final MutableLiveData<Boolean> getBeautyExtension() {
        return this.beautyExtension;
    }

    public final MutableLiveData<Boolean> getBookAnchorShow() {
        return this.bookAnchorShow;
    }

    public final MutableLiveData<Unit> getClearAnchor() {
        return this.clearAnchor;
    }

    public final MutableLiveData<Boolean> getCouponExtension() {
        return this.couponExtension;
    }

    public final MutableLiveData<Boolean> getEcAnchorState() {
        return this.ecAnchorState;
    }

    public final MutableLiveData<String> getEmbeddingUri() {
        return this.embeddingUri;
    }

    public final MutableLiveData<Boolean> getEnterpriseMarketingExtension() {
        return this.enterpriseMarketingExtension;
    }

    public final MutableLiveData<Boolean> getEnterpriseMarketingToolSelected() {
        return this.enterpriseMarketingToolSelected;
    }

    public final MutableLiveData<Boolean> getEnterpriseMarketingToolState() {
        return this.enterpriseMarketingToolState;
    }

    public final MutableLiveData<Boolean> getGameExtension() {
        return this.gameExtension;
    }

    public final MutableLiveData<Boolean> getGeneralExtension() {
        return this.generalExtension;
    }

    public final MutableLiveData<Boolean> getGoodsExtension() {
        return this.goodsExtension;
    }

    public final MutableLiveData<Boolean> getGoodsState() {
        return this.goodsState;
    }

    public final MutableLiveData<Boolean> getHasPoiActivity() {
        return this.hasPoiActivity;
    }

    public final MutableLiveData<Boolean> getHideTCPoiLayerView() {
        return this.hideTCPoiLayerView;
    }

    public final MutableLiveData<Boolean> getI18nShopExtension() {
        return this.i18nShopExtension;
    }

    public final IPermissionAction getIPermissionAction() {
        return this.iPermissionAction;
    }

    public final MutableLiveData<Boolean> getInterceptCheckStarAtlasOrder() {
        return this.interceptCheckStarAtlasOrder;
    }

    public final MutableLiveData<Boolean> getLinkExtension() {
        return this.linkExtension;
    }

    public final MutableLiveData<Boolean> getLinkState() {
        return this.linkState;
    }

    public final MutableLiveData<Boolean> getLiveExtension() {
        return this.liveExtension;
    }

    public final MutableLiveData<Boolean> getLocationActivityExtension() {
        return this.locationActivityExtension;
    }

    public final MutableLiveData<Boolean> getLocationActivityVisible() {
        return this.locationActivityVisible;
    }

    public final MutableLiveData<Boolean> getLocationDialogShow() {
        return this.locationDialogShow;
    }

    public final MutableLiveData<Boolean> getLocationState() {
        return this.locationState;
    }

    public final MutableLiveData<Boolean> getMediumExtension() {
        return this.mediumExtension;
    }

    public final MutableLiveData<Boolean> getMicroAppExtension() {
        return this.microAppExtension;
    }

    public final MutableLiveData<Boolean> getMovieExtension() {
        return this.movieExtension;
    }

    public final NextLiveData<Integer> getPayTypeVideoTypeChanged() {
        return this.payTypeVideoTypeChanged;
    }

    public final NextLiveData<Integer> getPermissionChanged() {
        return this.permissionChanged;
    }

    public final MutableLiveData<Boolean> getPoiDefaultSelectedState() {
        return this.poiDefaultSelectedState;
    }

    public final MutableLiveData<Boolean> getPoiExtension() {
        return this.poiExtension;
    }

    public final MutableLiveData<ExtensionState> getPoiGoodsState() {
        return this.poiGoodsState;
    }

    public final MutableLiveData<Boolean> getPoiLandingCheck() {
        return this.poiLandingCheck;
    }

    public final MutableLiveData<ExtensionState> getPoiTaskState() {
        return this.poiTaskState;
    }

    public final MutableLiveData<String> getPoiUserType() {
        return this.poiUserType;
    }

    public final MutableLiveData<Boolean> getPostExtension() {
        return this.postExtension;
    }

    public final MutableLiveData<AnchorTransData> getRecommendAnchor() {
        return this.recommendAnchor;
    }

    public final Function0<Unit> getRecordLinkAction() {
        return this.recordLinkAction;
    }

    public final MutableLiveData<Unit> getRemoveExtraAnchor() {
        return this.removeExtraAnchor;
    }

    public final Function0<Unit> getRemoveStarAtlasTag() {
        return this.removeStarAtlasTag;
    }

    public final Function0<Unit> getResetAnchor() {
        return this.resetAnchor;
    }

    public final Function0<Unit> getResetECCommonAnchorAction() {
        return this.resetECCommonAnchorAction;
    }

    public final Function0<Unit> getResetGoodsAction() {
        return this.resetGoodsAction;
    }

    public final Function0<Unit> getResetLinkAction() {
        return this.resetLinkAction;
    }

    public final Function0<Unit> getResetPoiAction() {
        return this.resetPoiAction;
    }

    public final MutableLiveData<String> getRestoreGoodsPublishModel() {
        return this.restoreGoodsPublishModel;
    }

    public final Function0<Unit> getRevertLinkAction() {
        return this.revertLinkAction;
    }

    public final MutableLiveData<Boolean> getSeedingExtension() {
        return this.seedingExtension;
    }

    public final MutableLiveData<PoiStruct> getSelectPoi() {
        return this.selectPoi;
    }

    public final Function1<POIModel, Unit> getSetPoiActivity() {
        return this.setPoiActivity;
    }

    public final Function1<Integer, Boolean> getShowPermissionAction() {
        return this.showPermissionAction;
    }

    public final MutableLiveData<Boolean> getStarAtlasExtension() {
        return this.starAtlasExtension;
    }

    public final MutableLiveData<Boolean> getStarAtlasState() {
        return this.starAtlasState;
    }

    public final AnchorUpdater getUpdateAnchor() {
        return this.updateAnchor;
    }

    public final Function1<String, Unit> getUpdateLink() {
        return this.updateLink;
    }

    public final Function2<POIModel, Integer, Unit> getUpdatePoiModel() {
        return this.updatePoiModel;
    }

    public final MutableLiveData<Boolean> getWikiExtension() {
        return this.wikiExtension;
    }

    public final MutableLiveData<Boolean> getWithPoiOrGoodsAnchor() {
        return this.withPoiOrGoodsAnchor;
    }

    public final MutableLiveData<Boolean> getWithStarAtlasAnchor() {
        return this.withStarAtlasAnchor;
    }

    public final MutableLiveData<Boolean> getWithStarAtlasMission() {
        return this.withStarAtlasMission;
    }

    public final MutableLiveData<Boolean> getWithStarAtlasOrderGoods() {
        return this.withStarAtlasOrderGoods;
    }

    public final MutableLiveData<Boolean> getWithStarAtlasOrderLink() {
        return this.withStarAtlasOrderLink;
    }

    public final MutableLiveData<Boolean> getWithStarAtlasOrderPoi() {
        return this.withStarAtlasOrderPoi;
    }

    public final MutableLiveData<Boolean> getXtExtension() {
        return this.xtExtension;
    }

    public final MutableLiveData<String> getZipUrl() {
        return this.zipUrl;
    }

    public final MutableLiveData<Boolean> isClickSugView() {
        return this.isClickSugView;
    }

    public final MutableLiveData<Boolean> isECAnchorAdd() {
        return this.isECAnchorAdd;
    }

    public final MutableLiveData<Boolean> isGoodsAdd() {
        return this.isGoodsAdd;
    }

    public final MutableLiveData<Boolean> isJingxuanAnchorAdd() {
        return this.isJingxuanAnchorAdd;
    }

    public final MutableLiveData<Boolean> isPoiAdd() {
        return this.isPoiAdd;
    }

    public final MutableLiveData<Boolean> isPoiGoodsAdd() {
        return this.isPoiGoodsAdd;
    }

    public final MutableLiveData<Boolean> isPoiListAdd() {
        return this.isPoiListAdd;
    }

    public ExtensionDataRepo() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.isGoodsAdd = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.isECAnchorAdd = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.hasPoiActivity = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(bool);
        this.isClickSugView = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(bool);
        this.isJingxuanAnchorAdd = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        mutableLiveData6.setValue(bool);
        this.isPoiAdd = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        mutableLiveData7.setValue(bool);
        this.isPoiGoodsAdd = mutableLiveData7;
        MutableLiveData<PoiStruct> mutableLiveData8 = new MutableLiveData<>();
        mutableLiveData8.setValue(null);
        this.selectPoi = mutableLiveData8;
        MutableLiveData<Boolean> mutableLiveData9 = new MutableLiveData<>();
        mutableLiveData9.setValue(bool);
        this.isPoiListAdd = mutableLiveData9;
        MutableLiveData<String> mutableLiveData10 = new MutableLiveData<>();
        mutableLiveData10.setValue("ugc");
        this.poiUserType = mutableLiveData10;
        MutableLiveData<Boolean> mutableLiveData11 = new MutableLiveData<>();
        mutableLiveData11.setValue(bool);
        this.poiLandingCheck = mutableLiveData11;
        this.poiTaskState = new MutableLiveData<>();
        this.poiGoodsState = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData12 = new MutableLiveData<>();
        mutableLiveData12.setValue(bool);
        this.poiDefaultSelectedState = mutableLiveData12;
        MutableLiveData<Boolean> mutableLiveData13 = new MutableLiveData<>();
        mutableLiveData13.setValue(bool);
        this.withStarAtlasOrderPoi = mutableLiveData13;
        MutableLiveData<Boolean> mutableLiveData14 = new MutableLiveData<>();
        mutableLiveData14.setValue(bool);
        this.withStarAtlasOrderGoods = mutableLiveData14;
        MutableLiveData<Boolean> mutableLiveData15 = new MutableLiveData<>();
        mutableLiveData15.setValue(bool);
        this.withStarAtlasOrderLink = mutableLiveData15;
        MutableLiveData<Boolean> mutableLiveData16 = new MutableLiveData<>();
        mutableLiveData16.setValue(bool);
        this.withStarAtlasAnchor = mutableLiveData16;
        MutableLiveData<Boolean> mutableLiveData17 = new MutableLiveData<>();
        mutableLiveData17.setValue(bool);
        this.withStarAtlasMission = mutableLiveData17;
        MutableLiveData<Boolean> mutableLiveData18 = new MutableLiveData<>();
        mutableLiveData18.setValue(bool);
        this.withPoiOrGoodsAnchor = mutableLiveData18;
        Boolean bool2 = Boolean.TRUE;
        this.starAtlasState = new MutableLiveData<>(bool2);
        MutableLiveData<Boolean> mutableLiveData19 = new MutableLiveData<>();
        mutableLiveData19.setValue(bool);
        this.starAtlasExtension = mutableLiveData19;
        MutableLiveData<Boolean> mutableLiveData20 = new MutableLiveData<>();
        mutableLiveData20.setValue(bool2);
        this.locationState = mutableLiveData20;
        MutableLiveData<Boolean> mutableLiveData21 = new MutableLiveData<>();
        mutableLiveData21.setValue(bool2);
        this.goodsState = mutableLiveData21;
        MutableLiveData<Boolean> mutableLiveData22 = new MutableLiveData<>();
        mutableLiveData22.setValue(bool2);
        this.linkState = mutableLiveData22;
        MutableLiveData<Boolean> mutableLiveData23 = new MutableLiveData<>();
        mutableLiveData23.setValue(bool);
        this.locationActivityVisible = mutableLiveData23;
        MutableLiveData<Boolean> mutableLiveData24 = new MutableLiveData<>();
        mutableLiveData24.setValue(bool2);
        this.anchorState = mutableLiveData24;
        MutableLiveData<Boolean> mutableLiveData25 = new MutableLiveData<>();
        mutableLiveData25.setValue(bool);
        this.anchorForceDisable = mutableLiveData25;
        MutableLiveData<Boolean> mutableLiveData26 = new MutableLiveData<>();
        mutableLiveData26.setValue(bool2);
        this.enterpriseMarketingToolState = mutableLiveData26;
        MutableLiveData<Boolean> mutableLiveData27 = new MutableLiveData<>();
        mutableLiveData27.setValue(bool);
        this.enterpriseMarketingToolSelected = mutableLiveData27;
        this.anchorListChange = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData28 = new MutableLiveData<>();
        mutableLiveData28.setValue(bool);
        this.movieExtension = mutableLiveData28;
        MutableLiveData<Boolean> mutableLiveData29 = new MutableLiveData<>();
        mutableLiveData29.setValue(bool);
        this.postExtension = mutableLiveData29;
        MutableLiveData<Boolean> mutableLiveData30 = new MutableLiveData<>();
        mutableLiveData30.setValue(bool);
        this.seedingExtension = mutableLiveData30;
        MutableLiveData<Boolean> mutableLiveData31 = new MutableLiveData<>();
        mutableLiveData31.setValue(bool);
        this.linkExtension = mutableLiveData31;
        MutableLiveData<Boolean> mutableLiveData32 = new MutableLiveData<>();
        mutableLiveData32.setValue(bool);
        this.goodsExtension = mutableLiveData32;
        MutableLiveData<Boolean> mutableLiveData33 = new MutableLiveData<>();
        mutableLiveData33.setValue(bool);
        this.i18nShopExtension = mutableLiveData33;
        MutableLiveData<Boolean> mutableLiveData34 = new MutableLiveData<>();
        mutableLiveData34.setValue(bool);
        this.wikiExtension = mutableLiveData34;
        MutableLiveData<Boolean> mutableLiveData35 = new MutableLiveData<>();
        mutableLiveData35.setValue(bool);
        this.gameExtension = mutableLiveData35;
        MutableLiveData<Boolean> mutableLiveData36 = new MutableLiveData<>();
        mutableLiveData36.setValue(bool);
        this.liveExtension = mutableLiveData36;
        MutableLiveData<Boolean> mutableLiveData37 = new MutableLiveData<>();
        mutableLiveData37.setValue(bool);
        this.arExtension = mutableLiveData37;
        MutableLiveData<Boolean> mutableLiveData38 = new MutableLiveData<>();
        mutableLiveData38.setValue(bool);
        this.locationActivityExtension = mutableLiveData38;
        MutableLiveData<Boolean> mutableLiveData39 = new MutableLiveData<>();
        mutableLiveData39.setValue(bool);
        this.anchorExtension = mutableLiveData39;
        MutableLiveData<Boolean> mutableLiveData40 = new MutableLiveData<>();
        mutableLiveData40.setValue(bool);
        this.couponExtension = mutableLiveData40;
        MutableLiveData<Boolean> mutableLiveData41 = new MutableLiveData<>();
        mutableLiveData41.setValue(bool);
        this.generalExtension = mutableLiveData41;
        MutableLiveData<Boolean> mutableLiveData42 = new MutableLiveData<>();
        mutableLiveData42.setValue(bool);
        this.poiExtension = mutableLiveData42;
        MutableLiveData<Boolean> mutableLiveData43 = new MutableLiveData<>();
        mutableLiveData43.setValue(bool);
        this.mediumExtension = mutableLiveData43;
        MutableLiveData<Boolean> mutableLiveData44 = new MutableLiveData<>();
        mutableLiveData44.setValue(bool);
        this.microAppExtension = mutableLiveData44;
        MutableLiveData<Boolean> mutableLiveData45 = new MutableLiveData<>();
        mutableLiveData45.setValue(bool);
        this.locationDialogShow = mutableLiveData45;
        MutableLiveData<Boolean> mutableLiveData46 = new MutableLiveData<>();
        mutableLiveData46.setValue(bool);
        this.enterpriseMarketingExtension = mutableLiveData46;
        MutableLiveData<Boolean> mutableLiveData47 = new MutableLiveData<>();
        mutableLiveData47.setValue(bool);
        this.hideTCPoiLayerView = mutableLiveData47;
        MutableLiveData<Boolean> mutableLiveData48 = new MutableLiveData<>();
        mutableLiveData48.setValue(bool);
        this.addedTagsInfo = mutableLiveData48;
        MutableLiveData<Boolean> mutableLiveData49 = new MutableLiveData<>();
        mutableLiveData49.setValue(bool);
        this.ecAnchorState = mutableLiveData49;
        this.permissionChanged = new NextLiveData<>();
        this.payTypeVideoTypeChanged = new NextLiveData<>();
        this.xtExtension = new MutableLiveData<>(bool);
        this.beautyExtension = new MutableLiveData<>(bool);
        MutableLiveData<Boolean> mutableLiveData50 = new MutableLiveData<>();
        mutableLiveData50.setValue(bool);
        this.bookAnchorShow = mutableLiveData50;
        MutableLiveData<Boolean> mutableLiveData51 = new MutableLiveData<>();
        mutableLiveData51.setValue(bool);
        this.interceptCheckStarAtlasOrder = mutableLiveData51;
        MutableLiveData<Boolean> mutableLiveData52 = new MutableLiveData<>();
        mutableLiveData52.setValue(bool);
        this.addLifeGoodsAnchorFromComposer = mutableLiveData52;
    }

    public final void setIPermissionAction(IPermissionAction iPermissionAction) {
        this.iPermissionAction = iPermissionAction;
    }

    public final void setShowPermissionAction(Function1<? super Integer, Boolean> function1) {
        this.showPermissionAction = function1;
    }

    public final void setAddStarAtlasTag(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.addStarAtlasTag = function0;
    }

    public final void setAnchorExtensionShowPoi(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.anchorExtensionShowPoi = mutableLiveData;
    }

    public final void setEmbeddingUri(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.embeddingUri = mutableLiveData;
    }

    public final void setRecordLinkAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.recordLinkAction = function0;
    }

    public final void setRemoveStarAtlasTag(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.removeStarAtlasTag = function0;
    }

    public final void setResetAnchor(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.resetAnchor = function0;
    }

    public final void setResetECCommonAnchorAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.resetECCommonAnchorAction = function0;
    }

    public final void setResetGoodsAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.resetGoodsAction = function0;
    }

    public final void setResetLinkAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.resetLinkAction = function0;
    }

    public final void setResetPoiAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.resetPoiAction = function0;
    }

    public final void setRestoreGoodsPublishModel(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.restoreGoodsPublishModel = mutableLiveData;
    }

    public final void setRevertLinkAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.revertLinkAction = function0;
    }

    public final void setSetPoiActivity(Function1<? super POIModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setPoiActivity = function1;
    }

    public final void setUpdateLink(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.updateLink = function1;
    }

    public final void setUpdatePoiModel(Function2<? super POIModel, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.updatePoiModel = function2;
    }

    public final void setZipUrl(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.zipUrl = mutableLiveData;
    }
}
