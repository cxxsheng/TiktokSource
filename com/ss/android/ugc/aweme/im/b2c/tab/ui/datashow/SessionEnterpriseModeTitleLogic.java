package com.ss.android.ugc.aweme.im.b2c.tab.ui.datashow;

import X.C1750190vXK;
import X.C1831510xeU;
import X.C1865650yXY;
import Y.AConsumerS123S0100000_36;
import Y.AObserverS266S0100000_36;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.b2c.api.B2cApi;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeStatisticResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class SessionEnterpriseModeTitleLogic extends BasicRipsLogic<C1865650yXY> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final String ENTERPRISE_MODE_TITLE_DATA;
    public final ReadOnlyProperty tabClickFromOutsideApi$delegate;

    private final MessageTabEventObservableApi getTabClickFromOutsideApi() {
        return (MessageTabEventObservableApi) this.tabClickFromOutsideApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SessionEnterpriseModeTitleLogic.class, "tabClickFromOutsideApi", "getTabClickFromOutsideApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void fetchData() {
        ((B2cApi) C1831510xeU.LIZ(B2cApi.class)).getStatistic().subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 94), 8), new AConsumerS123S0100000_36((Function1) AFLambdaS377S0000000_19.get$arr$(361), 8));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        LiveData<Object> onMessageTabClickFromOutside;
        super.onCreate();
        IMKevaConfig.Companion.getClass();
        ConsultingModeStatisticResponse consultingModeStatisticResponse = (ConsultingModeStatisticResponse) GsonUtil.LJII(ConsultingModeStatisticResponse.class, C1750190vXK.LIZ().getUidKeva().getString(this.ENTERPRISE_MODE_TITLE_DATA, ""));
        if (consultingModeStatisticResponse != null && consultingModeStatisticResponse.getItems() != null) {
            postState(new ALambdaS920S0100000_36(consultingModeStatisticResponse, 95));
        }
        MessageTabEventObservableApi tabClickFromOutsideApi = getTabClickFromOutsideApi();
        if (tabClickFromOutsideApi != null && (onMessageTabClickFromOutside = tabClickFromOutsideApi.getOnMessageTabClickFromOutside()) != null) {
            onMessageTabClickFromOutside.observeForever(new AObserverS266S0100000_36(this, 1));
        }
        fetchData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionEnterpriseModeTitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.tabClickFromOutsideApi$delegate = getInjectionAware().LJI(this, MessageTabEventObservableApi.class, null);
        this.ENTERPRISE_MODE_TITLE_DATA = "enterprise_mode_title_data";
    }
}
