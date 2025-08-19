package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus;

import X.C06UD;
import X.C1866970yZg;
import X.C1866990yZi;
import X.InterfaceC1728110uxi;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class LoadingStatusUI extends RipsUI<LoadingStatusLogic, C1866990yZi> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public DmtDefaultView emptyView;
    public C1866970yZg mStatusView;
    public DmtStatusView.Builder mStatusViewBuilder;
    public final ReadOnlyProperty sessionListLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bf9;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final SessionListLogicApi getSessionListLogic() {
        return (SessionListLogicApi) this.sessionListLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1866990yZi initialState() {
        return new C1866990yZi(0, 0);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LoadingStatusUI.class, "sessionListLogic", "getSessionListLogic()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1866990yZi) obj).a);
            }
        }), AFLambdaS353S0000000_1.get$arr$(320)), getLifecycleOwner(), new AObjectS173S0100000_36(this, 46));
    }

    private final void tryInitStatusView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mStatusView = new C1866970yZg((DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder((Context) getInjectionAware().get(Context.class, null));
        builder.title(R.string.__res_0x7f114985);
        builder.desc(R.string.__res_0x7f114984);
        DmtDefaultView dmtDefaultView = new DmtDefaultView((Context) getInjectionAware().get(Context.class, null), null);
        this.emptyView = dmtDefaultView;
        dmtDefaultView.setStatus(builder.build());
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder((Context) getInjectionAware().get(Context.class, null));
        builderCreateDefaultBuilder.setEmptyView(this.emptyView);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840ac, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS41S0100000_3(this, 355));
        this.mStatusViewBuilder = builderCreateDefaultBuilder;
        C1866970yZg c1866970yZg = this.mStatusView;
        if (c1866970yZg != null) {
            c1866970yZg.LIZ.setBuilder(builderCreateDefaultBuilder);
        }
    }

    public final void updateStatusView(int i) {
        DmtStatusView.Builder builder = this.mStatusViewBuilder;
        if (builder != null) {
            builder.setEmptyView(this.emptyView);
        }
        C1866970yZg c1866970yZg = this.mStatusView;
        if (c1866970yZg != null) {
            DmtStatusView.Builder builder2 = this.mStatusViewBuilder;
            Intrinsics.checkNotNull(builder2);
            Intrinsics.checkNotNullParameter(builder2, "builder");
            c1866970yZg.LIZ.setBuilder(builder2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingStatusUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionListLogic$delegate = getInjectionAware().LJIIIZ(this, SessionListLogicApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        tryInitStatusView();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1866990yZi) obj).b);
            }
        }).observe(getLifecycleOwner(), new C06UD(new ALambdaS920S0100000_36(this, 303)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1866990yZi) obj).a);
            }
        }).observe(getLifecycleOwner(), new C06UD(new ALambdaS920S0100000_36(this, 304)));
    }
}
