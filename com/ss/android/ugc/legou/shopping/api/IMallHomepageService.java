package com.ss.android.ugc.legou.shopping.api;

import X.C2254591D6g;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.MallColdStartTask;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component.MPFMallComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallPreloadCardTask;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallConfigPreloadTask;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public interface IMallHomepageService {
    void LIZ(Integer num, String str, String str2, String str3, Function1<? super Integer, Unit> function1);

    boolean LLIILII(Fragment fragment);

    boolean checkIsMallFragment(Fragment fragment);

    void clearMallRedPointData();

    ShoppingMallEntranceFragment createMallEntranceFragment();

    Class<?> getBottomMallFragmentClazz();

    MPFMallComponent getMPFMallComponent();

    MallColdStartTask getMallColdStartTask();

    MallPreloadCardTask getMallLynxCardPreloadTask();

    C2254591D6g getMallRedPointData();

    MixedMallConfigPreloadTask getMixedMallConfigPreloadTask();

    boolean getTabMallTheme();

    Map<String, Object> handleMallSchema(Uri uri);

    boolean isMultiTabMallFragment(Fragment fragment);

    boolean isTabMallBottomBarTheme();

    void onClickToMall();

    void onMallRouterHandle(Bundle bundle, Map<String, Object> map);

    void prefetchMallApis(String str);

    void preloadMultiTabMallLayout(Context context);

    void registerEcomTopTabMallActionRecordTabEvent();

    void registerLoadMallBottomTabEvent();

    void registerPitayaPredictEnterMall();

    void releaseMallDataEngine(boolean z);

    void setReplaceToBottomMallTab(boolean z);

    void setReplaceToTopMallTab(boolean z);

    boolean showMallTeachPopupWindow(String str, String str2);

    void unRegisterMallPitaya();
}
