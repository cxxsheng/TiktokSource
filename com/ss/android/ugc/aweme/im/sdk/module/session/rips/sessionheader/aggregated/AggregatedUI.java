package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.aggregated;

import X.C1708080uRP;
import X.C1854520yFb;
import X.C1866300yYb;
import X.C1881480yx5;
import X.InterfaceC1728110uxi;
import X.InterfaceC1866290yYa;
import X.InterfaceC1866310yYc;
import X.InterfaceC205129158i;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.SettingsManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabChangedApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class AggregatedUI extends RipsUI<AggregatedLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public RecyclerView aggregateRecyclerView;
    public boolean firstShow;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public InterfaceC1866290yYa iAggregatedPresenter;
    public InterfaceC1866310yYc iNewsPresenter;
    public final C1866300yYb newsView;
    public final ReadOnlyProperty tabChangeApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bf3;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final TabChangedApi getTabChangeApi() {
        return (TabChangedApi) this.tabChangeApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        this.iNewsPresenter.unBindView();
        InterfaceC1866290yYa interfaceC1866290yYa = this.iAggregatedPresenter;
        if (interfaceC1866290yYa != null) {
            interfaceC1866290yYa.LIZLLL();
        }
        this.iAggregatedPresenter = null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        InterfaceC1866290yYa interfaceC1866290yYa;
        super.onResume();
        if (!this.firstShow && (interfaceC1866290yYa = this.iAggregatedPresenter) != null) {
            interfaceC1866290yYa.notifyDataSetChanged();
        }
        this.firstShow = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AggregatedUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AggregatedUI.class, "tabChangeApi", "getTabChangeApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/TabChangedApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        this.iAggregatedPresenter = PlatformAbility.LIZIZ.getSocialNotice().LJ((Context) getInjectionAware().get(Context.class, null), getLifecycleOwner());
        this.iNewsPresenter.LIZ(this.newsView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0yYb] */
    public AggregatedUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.iNewsPresenter = (InterfaceC1866310yYc) getInjectionAware().get(InterfaceC1866310yYc.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.tabChangeApi$delegate = getInjectionAware().LJIIIZ(this, TabChangedApi.class, null);
        this.firstShow = true;
        this.newsView = new InterfaceC205129158i() { // from class: X.0yYb
            @Override // X.InterfaceC205129158i
            public final void LIZ(int i, int i2) {
            }

            @Override // X.InterfaceC205129158i
            public final void LJ() {
                InterfaceC1866290yYa interfaceC1866290yYa = this.LIZ.iAggregatedPresenter;
                if (interfaceC1866290yYa != null) {
                    interfaceC1866290yYa.LJ();
                }
            }

            @Override // X.InterfaceC205129158i
            public final void LIZIZ(int i) {
                InterfaceC1866290yYa interfaceC1866290yYa = this.LIZ.iAggregatedPresenter;
                if (interfaceC1866290yYa != null) {
                    interfaceC1866290yYa.LIZIZ(i);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if ((myView instanceof RecyclerView) && (recyclerView = (RecyclerView) myView) != null) {
            this.aggregateRecyclerView = recyclerView;
            if (SettingsManager.getInstance().getBooleanValue("aggregated_ui_ban_default_animation", false)) {
                recyclerView.setItemAnimator(null);
            }
            InterfaceC1866290yYa interfaceC1866290yYa = this.iAggregatedPresenter;
            if (interfaceC1866290yYa != null) {
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC1866290yYa.LJFF(context, recyclerView);
            }
            PlatformAbility.LIZIZ.getAwemeNotice().LIZIZ();
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 635), true);
            RipsLiveDataDslKt.LJFF(getTabChangeApi().getTabChangedLiveData(), AFLambdaS394S0000000_36.get$arr$(113)).observe(getLifecycleOwner(), new C1881480yx5(new ALambdaS920S0100000_36(this, 307)));
        }
    }
}
