package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1511405p7;
import X.C1849320y7D;
import X.C1856430yIg;
import X.C1866710yZG;
import X.C514980K1l;
import X.InterfaceC1728110uxi;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class EnableImGuideUI extends RipsUI<EnableImGuideLogic, C1856430yIg> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Context context;
    public final FragmentActivity fragmentActivity;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public ViewGroup mEnableImLayout;
    public DuxTextView mTextView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1aa1;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1856430yIg initialState() {
        return new C1856430yIg(false);
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EnableImGuideUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.EnableImGuideUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1856430yIg) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(426)), getLifecycleOwner(), new AObjectS173S0100000_36(this, 50));
    }

    private final void initView() {
        ViewGroup viewGroup;
        View myView = getMyView();
        if (myView instanceof ViewGroup) {
            viewGroup = (ViewGroup) myView;
        } else {
            viewGroup = null;
        }
        this.mEnableImLayout = viewGroup;
        C1511405p7.LIZ(R.drawable.im_bg_cell_ripple_transparent_banner, viewGroup);
        ViewGroup viewGroup2 = this.mEnableImLayout;
        if (viewGroup2 != null) {
            ViewExtensionKt.LIZJ(viewGroup2, new ALambdaS920S0100000_36(this, 313));
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._18x_res_0x7f0ab73c);
        this.mTextView = duxTextView;
        if (duxTextView != null) {
            duxTextView.setText(this.context.getResources().getString(R.string.__res_0x7f113ebc));
        }
    }

    public final void mobEnableImGuideBanner(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI("enter_from", "homepage_message");
        C1866710yZG.LJFF("message_privacy_notify_guide", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnableImGuideUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.fragmentActivity = (FragmentActivity) getInjectionAware().LIZ(FragmentActivity.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.EnableImGuideUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1856430yIg) obj).a);
            }
        }).observe(getLifecycleOwner(), new C514980K1l(new ALambdaS920S0100000_36(this, 314)));
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe(getLifecycleOwner(), new C514980K1l(new ALambdaS920S0100000_36(this, 315)));
        }
    }
}
