package com.ss.android.ugc.aweme.teen.homepage.api.viewmodel;

import X.C1000303os;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HomePageTabActivityVM extends ViewModel {
    public static final Companion Companion = new Companion();
    public static Boolean h;
    public final MutableLiveData<List<TabConfig>> a;
    public final List<String> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Pair<Boolean, String>> f;
    public final MutableLiveData<Boolean> g;

    public static final class Companion {
        public final Boolean getLatestRecommendIsC2() {
            return HomePageTabActivityVM.h;
        }

        public final String getRecommendTabDefaultName() {
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                return UiExtKt.LJIILJJIL(R.string.__res_0x7f118801);
            }
            return UiExtKt.LJIILJJIL(R.string.__res_0x7f1187ff);
        }

        public static List LIZ() {
            TabConfig tabConfig = new TabConfig();
            tabConfig.LIZ = "TEEN_TAB_HOME_SUBSCRIBE";
            tabConfig.LIZIZ = UiExtKt.LJIILJJIL(R.string.__res_0x7f118806);
            int i = 0;
            TabConfig tabConfig2 = new TabConfig();
            tabConfig2.LIZ = "TEEN_TAB_HOME_RECOMMEND";
            tabConfig2.LIZIZ = HomePageTabActivityVM.Companion.getRecommendTabDefaultName();
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new TabConfig[]{tabConfig, tabConfig2});
            for (Object obj : listListOf) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                obj.getClass();
                i = i2;
            }
            return listListOf;
        }

        public final void setLatestRecommendIsC2(Boolean bool) {
            HomePageTabActivityVM.h = bool;
        }
    }

    public final MutableLiveData<Integer> getHomePageTopTabPosChangedEvent() {
        return this.d;
    }

    public final MutableLiveData<Boolean> getMainTabSelectedEvent() {
        return this.c;
    }

    public final MutableLiveData<Pair<Boolean, String>> getRecommendC2SelectedEvent() {
        return this.f;
    }

    public final MutableLiveData<Boolean> getRecommendSwitchBubbleShowEvent() {
        return this.g;
    }

    public final MutableLiveData<Boolean> getRecommendTabSelectedEvent() {
        return this.e;
    }

    public final MutableLiveData<List<TabConfig>> getTabConfigs() {
        return this.a;
    }

    public HomePageTabActivityVM() {
        Companion.getClass();
        this.a = new MutableLiveData<>(Companion.LIZ());
        this.b = new ArrayList();
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            getTabConfigs().observeForever(new C1000303os(new ALambdaS912S0100000_28(this, 476)));
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HomePageTabActivityVM_<init>");
            transmitHandler.post(new Runnable() { // from class: X.0jwA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getTabConfigs().observeForever(new C1000303os(new ALambdaS912S0100000_28(this.a, 476)));
                }
            });
        }
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
    }

    public final String getTabType(int i) {
        TabConfig tabConfig;
        List<TabConfig> value = this.a.getValue();
        if (value != null && (tabConfig = value.get(i)) != null) {
            return tabConfig.LIZ;
        }
        return null;
    }

    public final void changeTabName(String tabType, String targetTabName) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(targetTabName, "targetTabName");
        List<TabConfig> value = this.a.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (TabConfig tabConfig : value) {
                if (Intrinsics.areEqual(tabConfig.LIZ, tabType)) {
                    tabConfig.LIZIZ = targetTabName;
                }
                arrayList.add(tabConfig);
            }
            this.a.setValue(arrayList);
        }
    }
}
