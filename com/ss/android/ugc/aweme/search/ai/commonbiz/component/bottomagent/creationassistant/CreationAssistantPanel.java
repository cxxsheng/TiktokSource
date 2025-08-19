package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.creationassistant;

import X.C05RP;
import X.C0KIM;
import X.C0XNL;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1203200hJ5;
import X.C1203550hJe;
import X.C1263704qG;
import X.C1511005p3;
import X.C515050K1s;
import X.C517580KBl;
import X.C938603ev;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import defpackage.a3;
import defpackage.q2;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CreationAssistantPanel extends FrameLayout {
    public q2 a;
    public final FragmentActivity b;
    public C1263704qG c;
    public C1203200hJ5 d;
    public C1511005p3 e;

    public final FragmentActivity getActivity() {
        return this.b;
    }

    public final q2 getCreateInfo() {
        return this.a;
    }

    private final C1201570hGS getQueryViewModel() {
        return C0KIM.LIZ(this.b);
    }

    public final SearchAiViewModel getViewModel() {
        return C517580KBl.LIZ(this.b);
    }

    public final void LIZ() {
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAIInputEditBar searchAIInputEditBar2;
        SearchAIInputEditBar searchAIInputEditBar3;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        SearchAIInputEditBar searchAIInputEditBar4;
        SearchAIInputEditBar searchAIInputEditBar5;
        C1203550hJe c1203550hJe;
        SearchAiViewModel viewModel = getViewModel();
        if (viewModel != null && (searchAIInputEditBar5 = viewModel.E) != null && (c1203550hJe = searchAIInputEditBar5.LJJIII) != null) {
            c1203550hJe.LJ(0);
        }
        SearchAiViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.Q = null;
        }
        SearchAiViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (searchAIInputEditBar4 = viewModel3.E) != null) {
            searchAIInputEditBar4.LJIILL.setMaxHeight(searchAIInputEditBar4.LJJJJ);
        }
        setVisibility(8);
        SearchAiViewModel viewModel4 = getViewModel();
        if (viewModel4 != null && (mutableLiveData2 = viewModel4.i) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        SearchAiViewModel viewModel5 = getViewModel();
        if (viewModel5 != null && (mutableLiveData = viewModel5.j) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        SearchAiViewModel viewModel6 = getViewModel();
        if (viewModel6 != null && (searchAIInputEditBar3 = viewModel6.E) != null) {
            searchAIInputEditBar3.LJ();
        }
        SearchAiViewModel viewModel7 = getViewModel();
        if (viewModel7 != null && (searchAIInputEditBar2 = viewModel7.E) != null) {
            searchAIInputEditBar2.LJIILL.setText("");
        }
        SearchAiViewModel viewModel8 = getViewModel();
        if (viewModel8 != null && (searchAIInputEditBar = viewModel8.E) != null) {
            searchAIInputEditBar.LJJII();
        }
    }

    public final void setCreateInfo(q2 q2Var) {
        this.a = q2Var;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.CreationAssistantPanel", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_CreationAssistantPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreationAssistantPanel(FragmentActivity context) throws Throwable {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1201590hGU> mutableLiveData2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ee8, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS63S0100000_26(this, 32));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dwt), new ACListenerS63S0100000_26(this, 33));
        C1201570hGS queryViewModel = getQueryViewModel();
        if (queryViewModel != null && (mutableLiveData2 = queryViewModel.a) != null) {
            mutableLiveData2.observe(context, new C515050K1s(new ALambdaS910S0100000_26(this, 244)));
        }
        SearchAiViewModel viewModel = getViewModel();
        if (viewModel != null && (mutableLiveData = viewModel.h) != null) {
            mutableLiveData.observe(context, new C515050K1s(new ALambdaS910S0100000_26(this, 245)));
        }
    }

    public final void setData(q2 q2Var) {
        String strLIZIZ;
        List<a3> arrayList;
        this.a = q2Var;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fe__res_0x7f0a2785);
        if (q2Var != null) {
            strLIZIZ = q2Var.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        textView.setText(strLIZIZ);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jxq);
        if (q2Var == null || (arrayList = q2Var.LIZ()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() > 8) {
            recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 0));
            recyclerView.setItemAnimator(null);
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1263704qG c1263704qG = new C1263704qG(context, arrayList, new ALambdaS963S0100000_26(this, 23));
        this.c = c1263704qG;
        recyclerView.setAdapter(c1263704qG);
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v4k);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView2.addItemDecoration(new C05RP((int) C938603ev.LIZ(8), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent), false, 12));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1203200hJ5 c1203200hJ5 = new C1203200hJ5(context2, new ALambdaS1012S0100000_26(this, 5));
        this.d = c1203200hJ5;
        recyclerView2.setAdapter(c1203200hJ5);
    }
}
