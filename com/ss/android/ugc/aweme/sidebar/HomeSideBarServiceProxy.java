package com.ss.android.ugc.aweme.sidebar;

import X.C0XD4;
import X.C0XF5;
import X.C0XFF;
import X.C0XFM;
import X.C0XOZ;
import X.C0XPU;
import X.C0XT3;
import X.C0XTA;
import X.C0XUX;
import X.C0XUZ;
import X.C849860XFl;
import X.InterfaceC454260Hkr;
import X.InterfaceC788260UpJ;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import X.InterfaceC849980XFx;
import X.InterfaceC852100XOb;
import X.InterfaceC852160XOh;
import X.InterfaceC852270XOs;
import X.InterfaceC853680XUd;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.sidebar.service.HomeSideBarService;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class HomeSideBarServiceProxy implements IHomeSideBarService {
    public static final HomeSideBarServiceProxy INSTANCE = new HomeSideBarServiceProxy();
    public final /* synthetic */ IHomeSideBarService $$delegate_0 = HomeSideBarService.LIZ();

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void addSideBarAbilityEnableListener(InterfaceC852160XOh<InterfaceC829820Wa9> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0.addSideBarAbilityEnableListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public InterfaceC788260UpJ<JSONObject> apiResponseProcessor() {
        return this.$$delegate_0.apiResponseProcessor();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void businessInHomeSideBar(String businessId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_0.businessInHomeSideBar(businessId, callback);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean canSwipeInLeftTabFullScreen() {
        return this.$$delegate_0.canSwipeInLeftTabFullScreen();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public InterfaceC852100XOb createBaseListSideBarProxyCompo(LifecycleOwner lifeCycleOwner, C849860XFl sContext, C0XFF bridge) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return this.$$delegate_0.createBaseListSideBarProxyCompo(lifeCycleOwner, sContext, bridge);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public <T> InterfaceC849650XEq<T> createCardModuleView(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return this.$$delegate_0.createCardModuleView(sContext);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public <T> InterfaceC828980WXd<T> createTemplateCellView(String moduleUiType, C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(moduleUiType, "moduleUiType");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return this.$$delegate_0.createTemplateCellView(moduleUiType, sContext);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean disableEntranceBadgeShow(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.$$delegate_0.disableEntranceBadgeShow(tabId);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean enable() {
        return this.$$delegate_0.enable();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean enableLeftSideBar() {
        return this.$$delegate_0.enableLeftSideBar();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean findBusinessIdsFromCacheData(List<String> businessIds) {
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        return this.$$delegate_0.findBusinessIdsFromCacheData(businessIds);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public String getDynamicDataByBizId(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return this.$$delegate_0.getDynamicDataByBizId(businessId);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public C0XT3 getGlobalSideBarEntranceAbility() {
        return this.$$delegate_0.getGlobalSideBarEntranceAbility();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public InterfaceC849980XFx getLargeModeManager() {
        return this.$$delegate_0.getLargeModeManager();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public List<String> getLoadedBusinessIds() {
        return this.$$delegate_0.getLoadedBusinessIds();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public String getMiniAppEnterFrom() {
        return this.$$delegate_0.getMiniAppEnterFrom();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public long getServerTime() {
        return this.$$delegate_0.getServerTime();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public C0XOZ getSideBarBridge() {
        return this.$$delegate_0.getSideBarBridge();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public int getSideBarCellPlaceHolderRes(boolean z) {
        return this.$$delegate_0.getSideBarCellPlaceHolderRes(z);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public int getSideBarDefaultIconResIds(boolean z) {
        return this.$$delegate_0.getSideBarDefaultIconResIds(z);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void getSideBarDynamicData(List<String> businessIds, Map<String, String> params, Function1<? super JSONObject, Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.$$delegate_0.getSideBarDynamicData(businessIds, params, onSuccess, onFail);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public C0XF5 getSideBarEntranceAbility(Activity activity) {
        return this.$$delegate_0.getSideBarEntranceAbility(activity);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public Class<? extends CommonPageFragment> getSideBarFragmentClazz() {
        return this.$$delegate_0.getSideBarFragmentClazz();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public C0XFM getSideBarInnerDotHandler(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.getSideBarInnerDotHandler(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public C0XPU getSideBarLogic(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.$$delegate_0.getSideBarLogic(from);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public InterfaceC853680XUd getSideBarOuterDotDataManager(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.getSideBarOuterDotDataManager(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public String getSideBarPageName() {
        return this.$$delegate_0.getSideBarPageName();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public int getSideBarRoundPlaceHolderRes(boolean z) {
        return this.$$delegate_0.getSideBarRoundPlaceHolderRes(z);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public InterfaceC454260Hkr getSideBarSettingManager() {
        return this.$$delegate_0.getSideBarSettingManager();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void initSideBarRepo() {
        this.$$delegate_0.initSideBarRepo();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean isColdStart() {
        return this.$$delegate_0.isColdStart();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean isHomeProfileSideBarExpOpen() {
        return this.$$delegate_0.isHomeProfileSideBarExpOpen();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean isLeftSideBarPageInMain() {
        return this.$$delegate_0.isLeftSideBarPageInMain();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean isSideBarAbilityEnable() {
        return this.$$delegate_0.isSideBarAbilityEnable();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean isSideBarPreFetchExpOpen() {
        return this.$$delegate_0.isSideBarPreFetchExpOpen();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public Pair<Boolean, String> isSupportSideBarEntranceWithReason(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.$$delegate_0.isSupportSideBarEntranceWithReason(tabId);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void mobRecentlyAppsShow(int i, boolean z) {
        this.$$delegate_0.mobRecentlyAppsShow(i, z);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void mobSideBarCellClick(C0XD4 clickEvent, boolean z, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        this.$$delegate_0.mobSideBarCellClick(clickEvent, z, str, map);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void notifySideBarAbilityEnable(boolean z, InterfaceC829820Wa9 interfaceC829820Wa9) {
        this.$$delegate_0.notifySideBarAbilityEnable(z, interfaceC829820Wa9);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void onSideBarPageDestroy() {
        this.$$delegate_0.onSideBarPageDestroy();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public int pageWidth() {
        return this.$$delegate_0.pageWidth();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void removeSideBarAbilityEnableListener(InterfaceC852160XOh<InterfaceC829820Wa9> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0.removeSideBarAbilityEnableListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void resetWidth() {
        this.$$delegate_0.resetWidth();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void setDynamicDataByBizId(String businessId, String data) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.$$delegate_0.setDynamicDataByBizId(businessId, data);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void setIsColdStart(boolean z) {
        this.$$delegate_0.setIsColdStart(z);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void showEntranceAnim(C0XTA config, InterfaceC852270XOs interfaceC852270XOs) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_0.showEntranceAnim(config, interfaceC852270XOs);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean sideBarEnableByAppEnv() {
        return this.$$delegate_0.sideBarEnableByAppEnv();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean touchInScrollHotArea(Context context, float f, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.$$delegate_0.touchInScrollHotArea(context, f, tabId);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void tryShowEntranceCaption(String componentId, C0XUZ sideBarCaptionConfig, C0XUX c0xux) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sideBarCaptionConfig, "sideBarCaptionConfig");
        this.$$delegate_0.tryShowEntranceCaption(componentId, sideBarCaptionConfig, c0xux);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public void tryShowMiniGameEntranceBubble(String appid, String launchFrom, IHomePageBubbleListener iHomePageBubbleListener) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        this.$$delegate_0.tryShowMiniGameEntranceBubble(appid, launchFrom, iHomePageBubbleListener);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public boolean useNewStyle() {
        return this.$$delegate_0.useNewStyle();
    }
}
