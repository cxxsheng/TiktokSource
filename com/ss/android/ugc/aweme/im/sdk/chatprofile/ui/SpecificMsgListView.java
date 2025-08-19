package com.ss.android.ugc.aweme.im.sdk.chatprofile.ui;

import X.C0XNL;
import X.C395790FXa;
import X.C555410Ljc;
import Y.ACListenerS21S0200000_8;
import Y.AObjectS148S0100000_8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.SpecificMsgListViewModel;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SpecificMsgListView extends FrameLayout {
    public Map<Integer, View> a;
    public String b;
    public C555410Ljc c;
    public C395790FXa d;
    public final Lazy e;
    public final AObjectS148S0100000_8 f;
    public final AObjectS148S0100000_8 g;
    public final AObjectS148S0100000_8 h;
    public final AObjectS148S0100000_8 i;

    public final SpecificMsgListViewModel getViewModel() {
        return (SpecificMsgListViewModel) this.e.getValue();
    }

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.recycler_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.recycler_view), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZIZ() {
        getViewModel().d.removeObserver(this.f);
        getViewModel().f.removeObserver(this.g);
        getViewModel().h.removeObserver(this.h);
        getViewModel().g.removeObserver(this.i);
    }

    public final void LIZLLL() {
        MutableLiveData<String> mutableLiveData = getViewModel().d;
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe((LifecycleOwner) context, this.f);
        MutableLiveData<Integer> mutableLiveData2 = getViewModel().f;
        Object context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData2.observe((LifecycleOwner) context2, this.g);
        MutableLiveData<Boolean> mutableLiveData3 = getViewModel().h;
        Object context3 = getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData3.observe((LifecycleOwner) context3, this.h);
        MutableLiveData<Integer> mutableLiveData4 = getViewModel().g;
        Object context4 = getContext();
        Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData4.observe((LifecycleOwner) context4, this.i);
        getViewModel().init();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.SpecificMsgListView", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_SpecificMsgListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecificMsgListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = "";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS533S0200000_8(context, this, 35));
        View.inflate(context, R.layout.__res_0x7f0d1b4f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS21S0200000_8(context, this, 28));
        this.f = new AObjectS148S0100000_8(this, 7);
        this.g = new AObjectS148S0100000_8(this, 5);
        this.h = new AObjectS148S0100000_8(this, 6);
        this.i = new AObjectS148S0100000_8(this, 8);
    }

    public final void LIZJ(String str, C395790FXa config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (str == null) {
            str = "";
        }
        this.b = str;
        this.d = config;
        SpecificMsgListViewModel viewModel = getViewModel();
        int[] iArr = config.LJ;
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        viewModel.i = iArr;
        getViewModel().o = config.LIZIZ;
        this.c = new C555410Ljc(config);
        RecyclerView recyclerView = (RecyclerView) LIZ();
        if (recyclerView != null) {
            C555410Ljc c555410Ljc = this.c;
            if (c555410Ljc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c555410Ljc = null;
            }
            recyclerView.setAdapter(c555410Ljc);
        }
        RecyclerView recyclerView2 = (RecyclerView) LIZ();
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getContext(), config.LIZIZ));
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = config.LIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }
}
