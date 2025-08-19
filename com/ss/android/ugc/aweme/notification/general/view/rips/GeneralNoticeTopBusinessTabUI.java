package com.ss.android.ugc.aweme.notification.general.view.rips;

import X.C08PE;
import X.C0UUP;
import X.C1173904bm;
import X.C15AJ;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTopBusinessTabUILogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.List;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class GeneralNoticeTopBusinessTabUI extends NestedRipsUI<GeneralNoticeTopBusinessTabUILogic, C0UUP> implements IGeneralNoticeTopBusinessApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty iGeneralNoticeContentApi$delegate;
    public RecyclerView mTopBusinessTab;
    public C08PE mTopBusinessTabAdapter;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3774;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessApi
    public int getCurrentAdapterPosition() {
        return this.mTopBusinessTabAdapter.e;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UUP initialState() {
        return new C0UUP(null);
    }

    public final IGeneralNoticeContentApi getIGeneralNoticeContentApi() {
        return (IGeneralNoticeContentApi) this.iGeneralNoticeContentApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeTopBusinessTabUI.class, "iGeneralNoticeContentApi", "getIGeneralNoticeContentApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeContentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTopBusinessTabUI.observeUIState.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0UUP) obj).a;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C0UUP) obj).a = (List) obj2;
            }
        }).observe(getLifecycleOwner(), new C1173904bm(new ALambdaS925S0100000_41(this, 77)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        observeUIState();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GeneralNoticeTopBusinessTabUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.mTopBusinessTabAdapter = new C08PE();
        this.iGeneralNoticeContentApi$delegate = getInjectionAware().LJIIIZ(this, IGeneralNoticeContentApi.class, null);
    }

    private final void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xd_res_0x7f0aaf27);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        this.mTopBusinessTabAdapter.c = new ALambdaS925S0100000_41(this, 76);
        recyclerView.setAdapter(this.mTopBusinessTabAdapter);
        this.mTopBusinessTab = recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object obj = getInjectionAware().get(Context.class, null);
        if (!(obj instanceof FragmentActivity)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            boolean z = C15AJ.LIZ;
            View viewLIZ = C15AJ.LIZ((Activity) context, layoutResource(), new ALambdaS566S0200000_41(parent, this, 78));
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return super.onCreateView(parent);
    }
}
