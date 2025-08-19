package com.ss.android.ugc.aweme.profile.guide.flow.location.view;

import X.C05HF;
import X.C05HG;
import X.C0G0D;
import X.C0XNL;
import X.C1298280jmR;
import X.InterfaceC1323730kRU;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.profile.guide.flow.FlowDialogNextButton;
import com.ss.android.ugc.aweme.profile.guide.flow.FlowDialogPreviousButton;
import com.ss.android.ugc.aweme.profile.guide.flow.location.ProfileGuideFillFlowLocationAdapter;
import com.ss.android.ugc.aweme.profile.model.SelectedLocationViewModel;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowLocationMainView extends FrameLayout implements InterfaceC1323730kRU {
    public final DmtTextView a;
    public final AutoRTLImageView b;
    public final FlowDialogNextButton c;
    public final FlowDialogPreviousButton d;
    public final DmtStatusView e;
    public final RecyclerView f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public C05HF j;

    private final ProfileGuideFillFlowLocationAdapter getMAdapter() {
        return (ProfileGuideFillFlowLocationAdapter) this.g.getValue();
    }

    private final C1298280jmR getMLocationViewModel() {
        return (C1298280jmR) this.i.getValue();
    }

    private final SelectedLocationViewModel getMSelectedLocationViewModel() {
        return (SelectedLocationViewModel) this.h.getValue();
    }

    public final void LIZLLL() {
        ProfileGuideFillFlowLocationAdapter mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.notifyDataSetChanged();
        }
        this.f.smoothScrollToPosition(0);
    }

    @Override // X.InterfaceC1323730kRU
    public final void onDismiss() {
        this.d.setEnable(true);
        this.c.setEnable(true);
    }

    @Override // X.InterfaceC1323730kRU
    public final void onLoading() {
        this.d.setEnable(false);
        this.c.setEnable(false);
        this.e.showLoading();
    }

    public void setCallback(C05HF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.j = callback;
    }

    @Override // X.InterfaceC1323730kRU
    public final void LIZ(boolean z) {
        if (!z) {
            this.d.setEnable(true);
            this.c.setEnable(true);
        }
        this.e.reset();
    }

    public final void LIZJ(LifecycleOwner owner) {
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1298280jmR mLocationViewModel = getMLocationViewModel();
        if (mLocationViewModel != null && (nextLiveData = mLocationViewModel.b) != null) {
            nextLiveData.observe(owner, new C05HG(new ALambdaS912S0100000_28(this, 342)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.loc2.v.ProfileGuideFillFlowLocationMainView", "com_ss_android_ugc_aweme_profile_guide_flow_location_view_ProfileGuideFillFlowLocationMainView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileGuideFillFlowLocationMainView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ad4, this, true);
        setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084ee3));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eny);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f2h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_k_res_0x7f0a7863);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (FlowDialogNextButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ul4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (FlowDialogPreviousButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(context));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "apply(...)");
        this.e = dmtStatusView;
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS553S0200000_28(context, this, 69));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(context, 590));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(context, 589));
    }

    public final void LIZIZ(String str, boolean z, boolean z2) {
        Boolean value;
        String str2;
        NextLiveData<Boolean> nextLiveData;
        DmtTextView dmtTextView = this.a;
        int i = 0;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = "你现在在哪里？";
        }
        dmtTextView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS40S0100000_2(this, 3486));
        FlowDialogNextButton flowDialogNextButton = this.c;
        if (z) {
            str2 = "完成";
        } else {
            C1298280jmR mLocationViewModel = getMLocationViewModel();
            if (mLocationViewModel != null && (nextLiveData = mLocationViewModel.b) != null) {
                value = nextLiveData.getValue();
            } else {
                value = null;
            }
            if (C0G0D.LIZLLL(value)) {
                str2 = "继续";
            } else {
                str2 = "跳过";
            }
        }
        flowDialogNextButton.setText(str2);
        ViewExtensionFunctionsKt.onDebounceClick(500L, flowDialogNextButton, new ALambdaS886S0100000_2(this, 331));
        flowDialogNextButton.setEnable(true);
        FlowDialogPreviousButton flowDialogPreviousButton = this.d;
        if (z2) {
            i = 8;
        }
        flowDialogPreviousButton.setVisibility(i);
        ViewExtensionFunctionsKt.onDebounceClick(500L, flowDialogPreviousButton, new ALambdaS886S0100000_2(this, 332));
        RecyclerView recyclerView = this.f;
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(getMAdapter());
    }

    public final void LJ(int i, int i2, String str, String str2, boolean z) {
        SelectedLocationViewModel mSelectedLocationViewModel;
        MutableLiveData<ArrayList<RegionLevel>> mutableLiveDataYk1;
        ArrayList<RegionLevel> value;
        RegionLevel regionLevel;
        MutableLiveData<ArrayList<RegionLevel>> mutableLiveDataYk12;
        ArrayList<RegionLevel> value2;
        RegionLevel regionLevel2;
        SelectedLocationViewModel mSelectedLocationViewModel2 = getMSelectedLocationViewModel();
        if (mSelectedLocationViewModel2 != null && (mutableLiveDataYk12 = mSelectedLocationViewModel2.Yk1()) != null && (value2 = mutableLiveDataYk12.getValue()) != null && (regionLevel2 = value2.get(i2)) != null) {
            regionLevel2.setValue(str, str2);
        }
        if (!z && (mSelectedLocationViewModel = getMSelectedLocationViewModel()) != null && (mutableLiveDataYk1 = mSelectedLocationViewModel.Yk1()) != null && (value = mutableLiveDataYk1.getValue()) != null && (regionLevel = value.get(i2 + 1)) != null) {
            regionLevel.setValue("$", "$");
        }
        C05HF c05hf = this.j;
        if (c05hf != null) {
            c05hf.onClickRegion(String.valueOf(i), z);
        }
    }
}
