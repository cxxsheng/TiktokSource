package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1435805cv;
import X.C1720910um6;
import X.C1720930um8;
import X.C1720990umE;
import X.C1754270vdu;
import X.C2309708ua;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class ThreadProfileUI extends RipsUI<ThreadProfileLogical, C1720990umE> implements InterfaceC1720920um7 {
    public final C1720990umE initState;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d36fc;
    }

    @Override // X.InterfaceC1720920um7
    public void onHide() {
    }

    @Override // X.InterfaceC1720920um7
    public void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720990umE initialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720990umE provideInitialState() {
        return this.initState;
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(48, 44);
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        Boolean userSubscribe;
        C1720990umE value = getUiState().getValue();
        if (value == null) {
            value = this.initState;
        }
        if (!value.a || (userSubscribe = ImThreadConfigsSetting.LIZIZ().getUserSubscribe()) == null || !userSubscribe.booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadProfileUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.initState = new C1720990umE(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C1754270vdu.LJFF().LJJIIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS18S0200000_4(this, myView, 184));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1720990umE) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2309708ua(new ALambdaS918S0100000_34(this, 472)));
        C1435805cv.LIZJ(myView, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f1144ab));
    }
}
