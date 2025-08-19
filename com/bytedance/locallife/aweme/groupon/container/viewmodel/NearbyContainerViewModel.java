package com.bytedance.locallife.aweme.groupon.container.viewmodel;

import X.AbstractC976330bPA;
import X.C2035807rV;
import X.C635702Tg;
import X.C973600bKl;
import X.C979800bUl;
import X.C982290bYm;
import X.C984140bbl;
import X.C989900bl3;
import X.C994200brz;
import X.InterfaceC983030bZy;
import X.InterfaceC983050ba0;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyFeedStyleConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyContainerViewModel extends AbstractC976330bPA {
    public final MutableLiveData<C973600bKl> _c2RefreshEventLD;
    public final MutableLiveData<C2035807rV> _dualSwitchDidMountEventLD;
    public final MutableLiveData<C994200brz> _fullSwitchDidMountEventLD;
    public final MutableLiveData<String> _livePlayGid;
    public final MutableLiveData<NearbyPendantStruct> _nearbyActivityPendant;
    public final MutableLiveData<Boolean> _showSearchLD;
    public final MutableLiveData<Boolean> _showSwitchBtnLD;
    public final MutableLiveData<SwitchFeedStyleEvent> _switchFeedStyleLD;
    public final MutableLiveData<Aweme> _transportAwemeLD;
    public MutableLiveData<Integer> appBarVerticalOffset;
    public boolean banSnackbar;
    public boolean bottomDialogPinTopShow;
    public final LiveData<C973600bKl> c2RefreshEventLD;
    public InterfaceC983050ba0 cacheGuideTask;
    public MutableLiveData<Integer> clickTime;
    public C982290bYm dualSkylightBg;
    public final LiveData<C2035807rV> dualSwitchDidMountEvent;
    public boolean enInsertCard;
    public boolean enableSwitchPullType;
    public String extraInfo;
    public Map<String, Object> extraMap;
    public final Map<String, C984140bbl> frequencyInfoMap;
    public C982290bYm fullSkylightBg;
    public final LiveData<C994200brz> fullSwitchDidMountEvent;
    public InterfaceC983030bZy guideCardConfig;
    public final MutableLiveData<Boolean> guideCheckEnable;
    public InterfaceC983030bZy guideConfig;
    public final MutableLiveData<Boolean> guideCustomUiShow;
    public boolean hasTriggerFeedStyleSwitch;
    public MutableLiveData<Integer> hideGuideUp;
    public MutableLiveData<Boolean> hideLiveWindow;
    public MutableLiveData<Boolean> isAppBarHeaderTouchScrolling;
    public MutableLiveData<Boolean> isAppbarLayoutNotCollapsed;
    public boolean isC2DiamondDarkMode;
    public boolean isFirstRefreshDiamondForSwitch;
    public boolean isFirstRefreshFeedForSwitch;
    public String lifeGuideActType;
    public final LiveData<String> livePlayGid;
    public final LiveData<NearbyPendantStruct> nearbyActivityPendant;
    public boolean noNeedToWaitFmpForDirectStrategy;
    public MutableLiveData<Bundle> onActivityCreated;
    public MutableLiveData<String> onC2FullPageClick;
    public MutableLiveData<Pair<String, String>> onEnter;
    public MutableLiveData<Boolean> onEnterNearby;
    public MutableLiveData<Set<String>> pinTopStrategy;
    public MutableLiveData<Integer> setAppbarLayoutOffset;
    public final LiveData<Boolean> showSearchLD;
    public final LiveData<Boolean> showSwitchBtnLD;
    public MutableLiveData<Integer> stayTime;
    public Map<String, Set<String>> strategyRelationMap;
    public final LiveData<SwitchFeedStyleEvent> switchFeedStyleLD;
    public final LiveData<Aweme> transportAwemeLD;
    public MutableLiveData<Boolean> tryShowGuideUp;
    public final MutableLiveData<Boolean> waitToPreconditionSatisfied;
    public final MutableLiveData<Integer> watchedOuterAndInFeedNum;
    public final MutableLiveData<Integer> watchedOuterFeedNum;

    public final MutableLiveData<Integer> getAppBarVerticalOffset() {
        return this.appBarVerticalOffset;
    }

    public final boolean getBanSnackbar() {
        return this.banSnackbar;
    }

    public final boolean getBottomDialogPinTopShow() {
        return this.bottomDialogPinTopShow;
    }

    public final LiveData<C973600bKl> getC2RefreshEventLD() {
        return this.c2RefreshEventLD;
    }

    public final InterfaceC983050ba0 getCacheGuideTask() {
        return this.cacheGuideTask;
    }

    public final MutableLiveData<Integer> getClickTime() {
        return this.clickTime;
    }

    public final C982290bYm getDualSkylightBg() {
        return this.dualSkylightBg;
    }

    public final LiveData<C2035807rV> getDualSwitchDidMountEvent() {
        return this.dualSwitchDidMountEvent;
    }

    public final boolean getEnInsertCard() {
        return this.enInsertCard;
    }

    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final Map<String, Object> getExtraMap() {
        return this.extraMap;
    }

    public final Map<String, C984140bbl> getFrequencyInfoMap() {
        return this.frequencyInfoMap;
    }

    public final C982290bYm getFullSkylightBg() {
        return this.fullSkylightBg;
    }

    public final LiveData<C994200brz> getFullSwitchDidMountEvent() {
        return this.fullSwitchDidMountEvent;
    }

    public final InterfaceC983030bZy getGuideCardConfig() {
        return this.guideCardConfig;
    }

    public final MutableLiveData<Boolean> getGuideCheckEnable() {
        return this.guideCheckEnable;
    }

    public final InterfaceC983030bZy getGuideConfig() {
        return this.guideConfig;
    }

    public final MutableLiveData<Boolean> getGuideCustomUiShow() {
        return this.guideCustomUiShow;
    }

    public final boolean getHasTriggerFeedStyleSwitch() {
        return this.hasTriggerFeedStyleSwitch;
    }

    public final MutableLiveData<Integer> getHideGuideUp() {
        return this.hideGuideUp;
    }

    public final MutableLiveData<Boolean> getHideLiveWindow() {
        return this.hideLiveWindow;
    }

    public final String getLifeGuideActType() {
        return this.lifeGuideActType;
    }

    public final LiveData<String> getLivePlayGid() {
        return this.livePlayGid;
    }

    public final LiveData<NearbyPendantStruct> getNearbyActivityPendant() {
        return this.nearbyActivityPendant;
    }

    public final boolean getNoNeedToWaitFmpForDirectStrategy() {
        return this.noNeedToWaitFmpForDirectStrategy;
    }

    public final MutableLiveData<Bundle> getOnActivityCreated() {
        return this.onActivityCreated;
    }

    public final MutableLiveData<String> getOnC2FullPageClick() {
        return this.onC2FullPageClick;
    }

    public final MutableLiveData<Pair<String, String>> getOnEnter() {
        return this.onEnter;
    }

    public final MutableLiveData<Boolean> getOnEnterNearby() {
        return this.onEnterNearby;
    }

    public final MutableLiveData<Set<String>> getPinTopStrategy() {
        return this.pinTopStrategy;
    }

    public final MutableLiveData<Integer> getSetAppbarLayoutOffset() {
        return this.setAppbarLayoutOffset;
    }

    public final LiveData<Boolean> getShowSearchLD() {
        return this.showSearchLD;
    }

    public final LiveData<Boolean> getShowSwitchBtnLD() {
        return this.showSwitchBtnLD;
    }

    public final MutableLiveData<Integer> getStayTime() {
        return this.stayTime;
    }

    public final Map<String, Set<String>> getStrategyRelationMap() {
        return this.strategyRelationMap;
    }

    public final LiveData<SwitchFeedStyleEvent> getSwitchFeedStyleLD() {
        return this.switchFeedStyleLD;
    }

    public final LiveData<Aweme> getTransportAwemeLD() {
        return this.transportAwemeLD;
    }

    public final MutableLiveData<Boolean> getTryShowGuideUp() {
        return this.tryShowGuideUp;
    }

    public final MutableLiveData<Boolean> getWaitToPreconditionSatisfied() {
        return this.waitToPreconditionSatisfied;
    }

    public final MutableLiveData<Integer> getWatchedOuterAndInFeedNum() {
        return this.watchedOuterAndInFeedNum;
    }

    public final MutableLiveData<Integer> getWatchedOuterFeedNum() {
        return this.watchedOuterFeedNum;
    }

    public final MutableLiveData<Boolean> isAppBarHeaderTouchScrolling() {
        return this.isAppBarHeaderTouchScrolling;
    }

    public final MutableLiveData<Boolean> isAppbarLayoutNotCollapsed() {
        return this.isAppbarLayoutNotCollapsed;
    }

    public final boolean isC2DiamondDarkMode() {
        return this.isC2DiamondDarkMode;
    }

    public final void resetTransportAweme() {
        this._transportAwemeLD.setValue(null);
    }

    public final int getDiamondSwitchPullType() {
        if (!this.enableSwitchPullType) {
            return 0;
        }
        if (this.isFirstRefreshDiamondForSwitch) {
            this.isFirstRefreshDiamondForSwitch = false;
            return 1;
        }
        return 2;
    }

    public final boolean getEnableSearch() {
        return Intrinsics.areEqual(this._showSearchLD.getValue(), Boolean.TRUE);
    }

    public final int getFeedSwitchPullType() {
        if (!this.enableSwitchPullType) {
            return 0;
        }
        if (this.isFirstRefreshFeedForSwitch) {
            this.isFirstRefreshFeedForSwitch = false;
            return 1;
        }
        return 2;
    }

    public final boolean getEnableSwitchFeedStyle() {
        Boolean value = this._showSwitchBtnLD.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void changeSearchVisibility() {
        NearbyFeedStyleConfig nearbyFeedStyleConfig;
        Boolean boolLIZ;
        C979800bUl c979800bUlLJI = C989900bl3.LJI(getPageType());
        if (c979800bUlLJI != null && (nearbyFeedStyleConfig = c979800bUlLJI.LIZ) != null && (boolLIZ = nearbyFeedStyleConfig.LIZ()) != null) {
            boolean zBooleanValue = boolLIZ.booleanValue();
            if (Intrinsics.areEqual(this._showSearchLD.getValue(), Boolean.valueOf(zBooleanValue))) {
                return;
            }
            showSearchUI(zBooleanValue);
        }
    }

    public final void changeSwitchBtnVisibility() {
        NearbyFeedStyleConfig nearbyFeedStyleConfig;
        Boolean boolLIZIZ;
        C979800bUl c979800bUlLJI = C989900bl3.LJI(getPageType());
        if (c979800bUlLJI != null && (nearbyFeedStyleConfig = c979800bUlLJI.LIZ) != null && (boolLIZIZ = nearbyFeedStyleConfig.LIZIZ()) != null) {
            boolean zBooleanValue = boolLIZIZ.booleanValue();
            if (Intrinsics.areEqual(this._showSwitchBtnLD.getValue(), Boolean.valueOf(zBooleanValue))) {
                return;
            }
            showSwitchBtnUI(zBooleanValue);
        }
    }

    public NearbyContainerViewModel() {
        MutableLiveData<C973600bKl> mutableLiveData = new MutableLiveData<>();
        this._c2RefreshEventLD = mutableLiveData;
        this.c2RefreshEventLD = mutableLiveData;
        MutableLiveData<SwitchFeedStyleEvent> mutableLiveData2 = new MutableLiveData<>();
        this._switchFeedStyleLD = mutableLiveData2;
        this.switchFeedStyleLD = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this._showSearchLD = mutableLiveData3;
        this.showSearchLD = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._showSwitchBtnLD = mutableLiveData4;
        this.showSwitchBtnLD = mutableLiveData4;
        MutableLiveData<C994200brz> mutableLiveData5 = new MutableLiveData<>();
        this._fullSwitchDidMountEventLD = mutableLiveData5;
        this.fullSwitchDidMountEvent = mutableLiveData5;
        MutableLiveData<C2035807rV> mutableLiveData6 = new MutableLiveData<>();
        this._dualSwitchDidMountEventLD = mutableLiveData6;
        this.dualSwitchDidMountEvent = mutableLiveData6;
        MutableLiveData<Aweme> mutableLiveData7 = new MutableLiveData<>();
        this._transportAwemeLD = mutableLiveData7;
        this.transportAwemeLD = mutableLiveData7;
        MutableLiveData<String> mutableLiveData8 = new MutableLiveData<>();
        this._livePlayGid = mutableLiveData8;
        this.livePlayGid = mutableLiveData8;
        MutableLiveData<NearbyPendantStruct> mutableLiveData9 = new MutableLiveData<>();
        this._nearbyActivityPendant = mutableLiveData9;
        this.nearbyActivityPendant = mutableLiveData9;
        this.waitToPreconditionSatisfied = new MutableLiveData<>();
        this.guideCheckEnable = new MutableLiveData<>();
        this.guideCustomUiShow = new MutableLiveData<>();
        this.lifeGuideActType = "";
        this.extraMap = new LinkedHashMap();
        this.pinTopStrategy = new MutableLiveData<>();
        this.stayTime = new MutableLiveData<>();
        this.clickTime = new MutableLiveData<>();
        this.enInsertCard = true;
        this.frequencyInfoMap = new LinkedHashMap();
        this.strategyRelationMap = new LinkedHashMap();
        this.watchedOuterFeedNum = new MutableLiveData<>();
        this.watchedOuterAndInFeedNum = new MutableLiveData<>();
        this.onC2FullPageClick = new MutableLiveData<>();
        this.hideLiveWindow = new MutableLiveData<>();
        this.hideGuideUp = new MutableLiveData<>();
        this.tryShowGuideUp = new MutableLiveData<>();
        this.onEnterNearby = new MutableLiveData<>();
        this.onEnter = new MutableLiveData<>();
        this.onActivityCreated = new MutableLiveData<>();
        this.setAppbarLayoutOffset = new MutableLiveData<>();
        this.isAppbarLayoutNotCollapsed = new MutableLiveData<>();
        this.appBarVerticalOffset = new MutableLiveData<>();
        this.isAppBarHeaderTouchScrolling = new MutableLiveData<>();
        this.isFirstRefreshDiamondForSwitch = true;
        this.isFirstRefreshFeedForSwitch = true;
    }

    public final void setBanSnackbar(boolean z) {
        this.banSnackbar = z;
    }

    public final void setBottomDialogPinTopShow(boolean z) {
        this.bottomDialogPinTopShow = z;
    }

    public final void setC2DiamondDarkMode(boolean z) {
        this.isC2DiamondDarkMode = z;
    }

    public final void setCacheGuideTask(InterfaceC983050ba0 interfaceC983050ba0) {
        this.cacheGuideTask = interfaceC983050ba0;
    }

    public final void setEnInsertCard(boolean z) {
        this.enInsertCard = z;
    }

    public final void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public final void setGuideCardConfig(InterfaceC983030bZy interfaceC983030bZy) {
        this.guideCardConfig = interfaceC983030bZy;
    }

    public final void setGuideConfig(InterfaceC983030bZy interfaceC983030bZy) {
        this.guideConfig = interfaceC983030bZy;
    }

    public final void setNoNeedToWaitFmpForDirectStrategy(boolean z) {
        this.noNeedToWaitFmpForDirectStrategy = z;
    }

    public final void updateEnableSwitchPullType(boolean z) {
        setEnableSwitchPullType(z);
    }

    public final void setAppBarHeaderTouchScrolling(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isAppBarHeaderTouchScrolling = mutableLiveData;
    }

    public final void setAppBarVerticalOffset(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.appBarVerticalOffset = mutableLiveData;
    }

    public final void setAppbarLayoutNotCollapsed(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isAppbarLayoutNotCollapsed = mutableLiveData;
    }

    public final void setClickTime(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.clickTime = mutableLiveData;
    }

    public final void setExtraMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraMap = map;
    }

    public final void setHideGuideUp(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.hideGuideUp = mutableLiveData;
    }

    public final void setHideLiveWindow(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.hideLiveWindow = mutableLiveData;
    }

    public final void setLifeGuideActType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lifeGuideActType = str;
    }

    public final void setNearbyPendantStruct(NearbyPendantStruct nearbyPendantStruct) {
        this._nearbyActivityPendant.setValue(nearbyPendantStruct);
    }

    public final void setOnActivityCreated(MutableLiveData<Bundle> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.onActivityCreated = mutableLiveData;
    }

    public final void setOnC2FullPageClick(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.onC2FullPageClick = mutableLiveData;
    }

    public final void setOnEnter(MutableLiveData<Pair<String, String>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.onEnter = mutableLiveData;
    }

    public final void setOnEnterNearby(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.onEnterNearby = mutableLiveData;
    }

    public final void setPinTopStrategy(MutableLiveData<Set<String>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.pinTopStrategy = mutableLiveData;
    }

    public final void setSetAppbarLayoutOffset(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.setAppbarLayoutOffset = mutableLiveData;
    }

    public final void setStayTime(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.stayTime = mutableLiveData;
    }

    public final void setStrategyRelationMap(Map<String, Set<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.strategyRelationMap = map;
    }

    public final void setTryShowGuideUp(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.tryShowGuideUp = mutableLiveData;
    }

    private final void setEnableSwitchPullType(boolean z) {
        this.enableSwitchPullType = z;
        if (!z) {
            this.isFirstRefreshDiamondForSwitch = true;
            this.isFirstRefreshFeedForSwitch = true;
        }
    }

    @Override // X.AbstractC976330bPA
    public void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
    }

    public final void refreshC2(C973600bKl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C635702Tg.LIZ(this._c2RefreshEventLD, event);
    }

    public final void sendDualSwitchDidMountEvent(C2035807rV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._dualSwitchDidMountEventLD.setValue(event);
    }

    public final void sendFullSwitchDidMountEvent(C994200brz c994200brz) {
        if (c994200brz == null) {
            return;
        }
        this._fullSwitchDidMountEventLD.setValue(c994200brz);
    }

    public final void setLivePlayGid(String gid) {
        Intrinsics.checkNotNullParameter(gid, "gid");
        this._livePlayGid.setValue(gid);
    }

    public final void showSearchUI(boolean z) {
        this._showSearchLD.setValue(Boolean.valueOf(z));
    }

    public final void showSwitchBtnUI(boolean z) {
        this._showSwitchBtnLD.setValue(Boolean.valueOf(z));
    }

    public final void updateHasTriggerFeedStyleSwitch(boolean z) {
        this.hasTriggerFeedStyleSwitch = true;
        if (z) {
            setEnableSwitchPullType(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSkylightBg(com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r6) {
        /*
            r5 = this;
            X.0bYm r0 = X.C982300bYn.LIZ(r6)
            r5.fullSkylightBg = r0
            com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils r1 = com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils.LIZ
            boolean r0 = r5.isC2DiamondDarkMode
            r1.getClass()
            r4 = 0
            if (r0 != 0) goto L26
            if (r6 == 0) goto L31
            com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct r0 = r6.tabActivityBgStruct
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.share.command.UrlStruct r3 = r0.getLightActivityBgUrl()
        L1a:
            X.0bYm r2 = new X.0bYm
            r1 = 2131105175(0x7f061597, float:1.7822865E38)
            r0 = 0
            r2.<init>(r4, r3, r1, r0)
            r5.dualSkylightBg = r2
            return
        L26:
            if (r6 == 0) goto L31
            com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct r0 = r6.tabActivityBgStruct
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.share.command.UrlStruct r3 = r0.getDarkActivityBgUrl()
            goto L1a
        L31:
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel.updateSkylightBg(com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse):void");
    }

    public final void switchFeedStyle(SwitchFeedStyleEvent event, Aweme aweme) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._switchFeedStyleLD.setValue(event);
        if (aweme != null && aweme.getAwemeType() != 121 && aweme.getAwemeType() != 123 && aweme.getAwemeType() != 130) {
            this._transportAwemeLD.setValue(aweme);
        }
    }
}
