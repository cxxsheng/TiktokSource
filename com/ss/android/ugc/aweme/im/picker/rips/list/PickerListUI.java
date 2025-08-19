package com.ss.android.ugc.aweme.im.picker.rips.list;

import X.C0MR7;
import X.C1123620fEj;
import X.C1653506Ss;
import X.C1842120xvb;
import X.C572400MQh;
import X.C572430MQk;
import X.InterfaceC1512505pI;
import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchBarApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class PickerListUI extends BasePickerListUI implements InterfaceC1512505pI, PickerListUIApi, InterfaceC2276871DxS {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C572400MQh page;
    public final C1123620fEj parentPage;
    public final Lazy realLogic$delegate;
    public final ReadOnlyProperty searchBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public C572430MQk getPageStyleParams() {
        return this.page.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUIApi
    public void forceRefresh() {
        PickerListLogic realLogic = getRealLogic();
        if (realLogic != null) {
            realLogic.forceRefresh();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUIApi
    public List<C1842120xvb> getCurPageData() {
        return getLogic().getUiModelDataList();
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUIApi
    public PickerRepository getCurRepository() {
        PickerListLogic realLogic = getRealLogic();
        if (realLogic != null) {
            return realLogic.getRepository();
        }
        return null;
    }

    public final PickerListLogic getRealLogic() {
        return (PickerListLogic) this.realLogic$delegate.getValue();
    }

    public final PickerSearchBarApi getSearchBarApi() {
        return (PickerSearchBarApi) this.searchBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public boolean hasIndexView() {
        getParams().LJIIIIZZ.getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public boolean hasTopPlace() {
        if (getParams().LJIIIIZZ.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        PickerListLogic realLogic = getRealLogic();
        if (realLogic != null) {
            realLogic.loadData(true, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public PickerListLogic provideLogic() {
        return new PickerListLogic(getInjectionAware(), this.page);
    }

    @Override // X.InterfaceC2276871DxS
    public String scopeName() {
        return String.valueOf(this.page.hashCode());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerListUI.class, "searchBarApi", "getSearchBarApi()Lcom/ss/android/ugc/aweme/im/picker/rips/search/result/PickerSearchBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public void initObserver() {
        super.initObserver();
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1653506Ss(new ALambdaS897S0100000_13(this, 486)));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ce  */
    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initStatusView() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r8.getInjectionAware()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r7 = 0
            java.lang.Object r6 = r1.get(r0, r7)
            android.content.Context r6 = (android.content.Context) r6
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r4 = r8.getStatusView()
            if (r4 == 0) goto Lcd
            X.0xu5 r0 = r8.getParams()
            X.0xv4 r0 = r0.LJII
            if (r0 == 0) goto L2d
            X.0MQp r0 = r0.LIZ
            if (r0 == 0) goto L2d
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super X.0fEk, ? extends android.view.View> r1 = r0.LIZ
            if (r1 == 0) goto L2d
            X.0MQh r0 = r8.page
            java.lang.Object r5 = r1.invoke(r6, r0)
            android.view.View r5 = (android.view.View) r5
            if (r5 != 0) goto L67
        L2d:
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r6)
            r0 = 2131564351(0x7f0d173f, float:1.8754185E38)
            android.view.View r5 = r1.inflate(r0, r7)
            r0 = 2131380289(0x7f0a4841, float:1.8380863E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            X.0xu5 r0 = r8.getParams()
            X.0xv4 r0 = r0.LJII
            if (r0 == 0) goto Lce
            X.0MQp r0 = r0.LIZ
            if (r0 == 0) goto Lce
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super X.0fEk, java.lang.String> r2 = r0.LIZIZ
            if (r2 == 0) goto Lce
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0MQh r0 = r8.page
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lce
        L64:
            r3.setText(r0)
        L67:
            X.0xu5 r0 = r8.getParams()
            r0.getClass()
            com.bytedance.ies.dmt.ui.widget.DmtDefaultView r3 = new com.bytedance.ies.dmt.ui.widget.DmtDefaultView
            r3.<init>(r6, r7)
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus$Builder r7 = new com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus$Builder
            r7.<init>(r6)
            r0 = 2131836322(0x7f113da2, float:1.9305808E38)
            r7.title(r0)
            r0 = 2131836321(0x7f113da1, float:1.9305805E38)
            r7.desc(r0)
            r0 = 2131244170(0x7f08348a, float:1.810478E38)
            r7.LIZLLL(r0)
            r0 = 80
            int r1 = X.C0FDZ.LIZ(r0)
            int r0 = X.C0FDZ.LIZ(r0)
            r7.LJ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.ButtonStyle r2 = com.bytedance.ies.dmt.ui.widget.ButtonStyle.BORDER
            Y.ACListenerS41S0100000_3 r1 = new Y.ACListenerS41S0100000_3
            r0 = 347(0x15b, float:4.86E-43)
            r1.<init>(r8, r0)
            r0 = 2131839081(0x7f114869, float:1.9311403E38)
            r7.button(r2, r0, r1)
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r0 = r7.build()
            r3.setStatus(r0)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r1)
            com.bytedance.ies.dmt.ui.widget.DmtStatusView$Builder r1 = com.bytedance.ies.dmt.ui.widget.DmtStatusView.Builder.createDefaultBuilder(r6)
            r1.setEmptyView(r5)
            r1.setErrorView(r3)
            X.0xu5 r0 = r8.getParams()
            r0.getClass()
            r1.useDefaultLoadingView()
            r4.setBuilder(r1)
        Lcd:
            return
        Lce:
            java.lang.String r0 = ""
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUI.initStatusView():void");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUIApi
    public boolean isSectionSelectedAll(String headId) {
        Intrinsics.checkNotNullParameter(headId, "headId");
        return getLogic().isSectionSelectedAll$contactselect_impl_release(headId);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C0MR7 adapter = getAdapter();
        if (adapter != null) {
            adapter.o = this;
        }
        PickerListLogic realLogic = getRealLogic();
        if (realLogic != null) {
            realLogic.init();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerListUI(InterfaceC1728110uxi ripsContext, C572400MQh page, C1123620fEj c1123620fEj) {
        super(ripsContext, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.parentPage = c1123620fEj;
        this.realLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 529));
        this.searchBarApi$delegate = getInjectionAware().LJIIIZ(this, PickerSearchBarApi.class, null);
    }
}
