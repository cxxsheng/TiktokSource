package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.C1863970yUq;
import X.C1866330yYe;
import X.C873203Mp;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabChangedApi;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class FullPageMultiTabPagerUI extends BasicMultiTabPagerUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty tabChangedApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI
    public List<C1863970yUq> attachTabPages() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    private final TabChangedApi getTabChangedApi() {
        return (TabChangedApi) this.tabChangedApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FullPageMultiTabPagerUI.class, "tabChangedApi", "getTabChangedApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/TabChangedApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullPageMultiTabPagerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.tabChangedApi$delegate = getInjectionAware().LJI(this, TabChangedApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        LiveData<C1866330yYe> tabChangedLiveData;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        TabChangedApi tabChangedApi = getTabChangedApi();
        if (tabChangedApi != null && (tabChangedLiveData = tabChangedApi.getTabChangedLiveData()) != null) {
            tabChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C873203Mp(new ALambdaS920S0100000_36(this, 305)));
        }
        getViewPager().setCurrentItem(0, false);
    }
}
