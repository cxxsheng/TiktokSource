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
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface IHomeSideBarService {
    void addSideBarAbilityEnableListener(InterfaceC852160XOh<InterfaceC829820Wa9> interfaceC852160XOh);

    InterfaceC788260UpJ<JSONObject> apiResponseProcessor();

    void businessInHomeSideBar(String str, Function1<? super Boolean, Unit> function1);

    boolean canSwipeInLeftTabFullScreen();

    InterfaceC852100XOb createBaseListSideBarProxyCompo(LifecycleOwner lifecycleOwner, C849860XFl c849860XFl, C0XFF c0xff);

    <T> InterfaceC849650XEq<T> createCardModuleView(C849860XFl c849860XFl);

    <T> InterfaceC828980WXd<T> createTemplateCellView(String str, C849860XFl c849860XFl);

    boolean disableEntranceBadgeShow(String str);

    boolean enable();

    boolean enableLeftSideBar();

    boolean findBusinessIdsFromCacheData(List<String> list);

    String getDynamicDataByBizId(String str);

    C0XT3 getGlobalSideBarEntranceAbility();

    InterfaceC849980XFx getLargeModeManager();

    List<String> getLoadedBusinessIds();

    String getMiniAppEnterFrom();

    long getServerTime();

    C0XOZ getSideBarBridge();

    int getSideBarCellPlaceHolderRes(boolean z);

    int getSideBarDefaultIconResIds(boolean z);

    void getSideBarDynamicData(List<String> list, Map<String, String> map, Function1<? super JSONObject, Unit> function1, Function1<? super String, Unit> function12);

    C0XF5 getSideBarEntranceAbility(Activity activity);

    Class<? extends CommonPageFragment> getSideBarFragmentClazz();

    C0XFM getSideBarInnerDotHandler(FragmentActivity fragmentActivity);

    C0XPU getSideBarLogic(String str);

    InterfaceC853680XUd getSideBarOuterDotDataManager(FragmentActivity fragmentActivity);

    String getSideBarPageName();

    int getSideBarRoundPlaceHolderRes(boolean z);

    InterfaceC454260Hkr getSideBarSettingManager();

    void initSideBarRepo();

    boolean isColdStart();

    boolean isHomeProfileSideBarExpOpen();

    boolean isLeftSideBarPageInMain();

    boolean isSideBarAbilityEnable();

    boolean isSideBarPreFetchExpOpen();

    Pair<Boolean, String> isSupportSideBarEntranceWithReason(String str);

    void mobRecentlyAppsShow(int i, boolean z);

    void mobSideBarCellClick(C0XD4 c0xd4, boolean z, String str, Map<String, String> map);

    void notifySideBarAbilityEnable(boolean z, InterfaceC829820Wa9 interfaceC829820Wa9);

    void onSideBarPageDestroy();

    int pageWidth();

    void removeSideBarAbilityEnableListener(InterfaceC852160XOh<InterfaceC829820Wa9> interfaceC852160XOh);

    void resetWidth();

    void setDynamicDataByBizId(String str, String str2);

    void setIsColdStart(boolean z);

    void showEntranceAnim(C0XTA c0xta, InterfaceC852270XOs interfaceC852270XOs);

    boolean sideBarEnableByAppEnv();

    boolean touchInScrollHotArea(Context context, float f, String str);

    void tryShowEntranceCaption(String str, C0XUZ c0xuz, C0XUX c0xux);

    void tryShowMiniGameEntranceBubble(String str, String str2, IHomePageBubbleListener iHomePageBubbleListener);

    boolean useNewStyle();
}
