package com.ss.android.ugc.aweme.slide.viewmodel;

import Y.AConsumerS107S0100000_20;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.slide.api.WalletSubApi;
import com.ss.android.ugc.aweme.slide.api.WalletSubData;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class WalletSubViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(663));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(664));
    public final MutableLiveData<WalletSubData> c = new MutableLiveData<>();

    public final String getEnterFrom() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_profile")) {
            return "navigation_panel";
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
            return "homepage_notification";
        }
        return "homepage_navigation_panel";
    }

    public final void al1() {
        String subTitle;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        WalletSubData value = this.c.getValue();
        String subTitleType = null;
        if (value != null) {
            subTitle = value.getSubTitle();
        } else {
            subTitle = null;
        }
        eventMapBuilderNewBuilder.appendParam("sub_title", subTitle);
        WalletSubData value2 = this.c.getValue();
        if (value2 != null) {
            subTitleType = value2.getSubTitleType();
        }
        eventMapBuilderNewBuilder.appendParam("sub_title_type", subTitleType);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", appContextManager.getAppId());
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.slide.viewmodel.WalletSubViewModel", "com.ss.android.ugc.aweme.slide.viewmodel.WalletSubViewModel", "reportWalletShow", "()V", "0");
    }

    public static void Yk1(WalletSubViewModel walletSubViewModel) {
        ((WalletSubApi) walletSubViewModel.a.getValue()).getWalletSubInfo("my_menu_list", ComplianceServiceProvider.teenModeService().isTeenModeON() ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(walletSubViewModel, 332), 78), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(192), 78));
    }

    public static void Zk1(WalletSubViewModel walletSubViewModel) {
        ((WalletSubApi) walletSubViewModel.b.getValue()).getWalletSubInfoNew("my_menu_list", ComplianceServiceProvider.teenModeService().isTeenModeON() ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(walletSubViewModel, 333), 78), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(193), 78));
    }
}
