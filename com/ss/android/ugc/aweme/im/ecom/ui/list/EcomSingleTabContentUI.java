package com.ss.android.ugc.aweme.im.ecom.ui.list;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class EcomSingleTabContentUI extends NestedRipsUI<EcomSessionContentLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public ViewStub mPullDownStub;
    public final ReadOnlyProperty sessionListUIApi$delegate;
    public final ReadOnlyProperty tabSessionRootApi$delegate;

    private final void observeOnScroll() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c01;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        bindRips();
    }

    private final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final SessionListUIApi getSessionListUIApi() {
        return (SessionListUIApi) this.sessionListUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final TabSessionRootApi getTabSessionRootApi() {
        return (TabSessionRootApi) this.tabSessionRootApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final void bindRips() {
        attach(new ALambdaS867S0100000_36(this, 300));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcomSingleTabContentUI.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcomSingleTabContentUI.class, "sessionListUIApi", "getSessionListUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EcomSingleTabContentUI.class, "tabSessionRootApi", "getTabSessionRootApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/TabSessionRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        observeOnScroll();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EcomSingleTabContentUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.layoutManagerApi$delegate = getInjectionAware().LJIIIZ(this, LayoutManagerApi.class, null);
        this.sessionListUIApi$delegate = getInjectionAware().LJIIIZ(this, SessionListUIApi.class, null);
        this.tabSessionRootApi$delegate = getInjectionAware().LJIIIZ(this, TabSessionRootApi.class, null);
    }
}
