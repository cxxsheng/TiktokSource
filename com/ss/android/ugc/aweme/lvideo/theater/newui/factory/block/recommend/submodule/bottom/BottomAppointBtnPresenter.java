package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom;

import X.C09FV;
import X.C09G0;
import X.C09HI;
import X.C2383109Fi;
import X.C2383509Fm;
import X.C2383709Fo;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class BottomAppointBtnPresenter extends C09FV {
    public final C2383709Fo d = new C2383709Fo(this);

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C2383109Fi c2383109Fi;
        Lifecycle lifecycle;
        this.a = null;
        C2383509Fm c2383509Fm = this.b;
        if (c2383509Fm != null && (c2383109Fi = c2383509Fm.h) != null && (lifecycle = c2383109Fi.getLifecycle()) != null) {
            lifecycle.removeObserver(this.d);
        }
    }

    public final void c0() {
        String str;
        String str2;
        String str3;
        HolderRootVM holderRootVMU = U();
        String str4 = null;
        if (holderRootVMU != null) {
            C2383509Fm c2383509Fm = this.b;
            C09HI c09hiW = W();
            if (c09hiW != null) {
                str2 = c09hiW.g;
            } else {
                str2 = null;
            }
            C09HI c09hiW2 = W();
            if (c09hiW2 != null) {
                str3 = c09hiW2.h;
            } else {
                str3 = null;
            }
            holderRootVMU.Zk1(c2383509Fm, str2, str3, new ALambdaS873S0100000_42(this, 399));
        }
        ILVTService iLVTServiceLJJI = LVTServiceImpl.LJJI();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        C09HI c09hiW3 = W();
        if (c09hiW3 != null) {
            str = c09hiW3.h;
        } else {
            str = null;
        }
        C09HI c09hiW4 = W();
        if (c09hiW4 != null) {
            str4 = c09hiW4.g;
        }
        iLVTServiceLJJI.LJIJJLI(fragmentActivityActivity, str, str4);
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        MutableLiveData mutableLiveData;
        StateFlow<Boolean> stateFlow;
        C2383109Fi c2383109Fi;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            mutableLiveData = holderRootVMU.b;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 215));
        C2383509Fm c2383509Fm = this.b;
        if (c2383509Fm != null && (c2383109Fi = c2383509Fm.h) != null && (lifecycle = c2383109Fi.getLifecycle()) != null) {
            lifecycle.addObserver(this.d);
        }
        DuxButton duxButton = (DuxButton) T(R.id.a21);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(this, duxButton, 250));
        }
        HolderRootVM holderRootVMU2 = U();
        if (holderRootVMU2 != null) {
            stateFlow = holderRootVMU2.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new BottomAppointBtnPresenter$onBindInner$3(this, null));
    }

    public final void b0(String type) {
        String str;
        C2383509Fm c2383509Fm = this.b;
        C09HI c09hiW = W();
        String str2 = null;
        if (c09hiW != null) {
            str = c09hiW.g;
        } else {
            str = null;
        }
        C09HI c09hiW2 = W();
        if (c09hiW2 != null) {
            str2 = c09hiW2.h;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C09G0.LIZLLL(eventMapBuilderNewBuilder, c2383509Fm, str, str2);
        eventMapBuilderNewBuilder.appendParam("show_reason", "lvideo");
        eventMapBuilderNewBuilder.appendParam("event_type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "mobNotifyState", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/model/RecommendFeedAwemeModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
