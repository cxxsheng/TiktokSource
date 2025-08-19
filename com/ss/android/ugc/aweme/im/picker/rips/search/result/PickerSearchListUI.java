package com.ss.android.ugc.aweme.im.picker.rips.search.result;

import X.C0MQQ;
import X.C2275608p5;
import X.C572430MQk;
import X.InterfaceC1728110uxi;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class PickerSearchListUI extends BasePickerListUI implements PickerSearchListApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty searchLogic$delegate;
    public MutableStateFlow<Boolean> showSearch;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public boolean hasIndexView() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public boolean hasTopPlace() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListApi
    public Flow<Boolean> isListShow() {
        return FlowKt.filterNotNull(this.showSearch);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        initShowObserver();
    }

    private final PickerSearchLogicApi getSearchLogic() {
        return (PickerSearchLogicApi) this.searchLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public C572430MQk getPageStyleParams() {
        return getParams().LIZJ.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public BasePickerListLogic provideLogic() {
        return new PickerSearchListLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerSearchListUI.class, "searchLogic", "getSearchLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/search/result/PickerSearchLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void initBg() {
        Drawable drawable;
        DmtStatusView statusView;
        C572430MQk pageStyleParams = getPageStyleParams();
        if (pageStyleParams != null && (drawable = pageStyleParams.LIZIZ) != null && (statusView = getStatusView()) != null) {
            statusView.setBackground(drawable);
        }
    }

    private final void initMargin() {
        RectF rectF;
        C572430MQk pageStyleParams = getPageStyleParams();
        if (pageStyleParams != null && (rectF = pageStyleParams.LIZJ) != null) {
            IMViewExtKt.LIZLLL(getStatusView(), (int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
    }

    private final void initShowObserver() {
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2275608p5(new ALambdaS897S0100000_13(this, 488)));
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI
    public void initObserver() {
        super.initObserver();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListUI.initObserver.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0MQQ) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2275608p5(new ALambdaS897S0100000_13(this, 487)));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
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
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r5 = r8.getStatusView()
            if (r5 == 0) goto Lbb
            X.0xu5 r0 = r8.getParams()
            X.0xv4 r0 = r0.LJII
            if (r0 == 0) goto L2b
            X.0MQp r0 = r0.LIZIZ
            if (r0 == 0) goto L2b
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super X.0fEk, ? extends android.view.View> r0 = r0.LIZ
            if (r0 == 0) goto L2b
            java.lang.Object r4 = r0.invoke(r6, r7)
            android.view.View r4 = (android.view.View) r4
            if (r4 != 0) goto L63
        L2b:
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r6)
            r0 = 2131564351(0x7f0d173f, float:1.8754185E38)
            android.view.View r4 = r1.inflate(r0, r7)
            r0 = 2131380289(0x7f0a4841, float:1.8380863E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            X.0xu5 r0 = r8.getParams()
            X.0xv4 r0 = r0.LJII
            if (r0 == 0) goto Lc2
            X.0MQp r0 = r0.LIZIZ
            if (r0 == 0) goto Lc2
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super X.0fEk, java.lang.String> r2 = r0.LIZIZ
            if (r2 == 0) goto Lc2
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r2.invoke(r1, r7)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lc2
        L60:
            r3.setText(r0)
        L63:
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
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 354(0x162, float:4.96E-43)
            r1.<init>(r8, r0)
            r0 = 2131839081(0x7f114869, float:1.9311403E38)
            r7.button(r2, r0, r1)
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r0 = r7.build()
            r3.setStatus(r0)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r1)
            com.bytedance.ies.dmt.ui.widget.DmtStatusView$Builder r0 = com.bytedance.ies.dmt.ui.widget.DmtStatusView.Builder.createDefaultBuilder(r6)
            r0.useDefaultLoadingView()
            r0.setEmptyView(r4)
            r0.setErrorView(r3)
            r5.setBuilder(r0)
        Lbb:
            r8.initBg()
            r8.initMargin()
            return
        Lc2:
            java.lang.String r0 = ""
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListUI.initStatusView():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerSearchListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.showSearch = StateFlowKt.MutableStateFlow(null);
        this.searchLogic$delegate = getInjectionAware().LJIIIZ(this, PickerSearchLogicApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0MQi
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (i == 1) {
                        KeyboardUtils.dismissKeyboard(recyclerView2);
                    }
                }
            });
        }
    }

    public final void showSearch(boolean z) {
        CommonExtKt.LIZIZ(this.showSearch, LifecycleOwnerKt.getLifecycleScope(getLifecycleOwner()), Boolean.valueOf(z));
        getSearchLogic().onShowChange(z);
    }
}
