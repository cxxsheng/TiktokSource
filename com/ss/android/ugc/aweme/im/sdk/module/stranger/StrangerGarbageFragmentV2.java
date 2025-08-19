package com.ss.android.ugc.aweme.im.sdk.module.stranger;

import X.AbstractC2386941IPh;
import X.C1233080i5H;
import X.C1363380lTR;
import X.C1384350m1G;
import X.C1408230mdm;
import X.C1738730vEq;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1857590yKY;
import X.C20456014uJ;
import X.C20456214uL;
import X.C3205016a;
import X.InterfaceC1512505pI;
import X.InterfaceC1738710vEo;
import X.InterfaceC1847080y3b;
import X.InterfaceC205063155u;
import X.InterfaceC205068155z;
import Y.AObjectS178S0100000_41;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public final class StrangerGarbageFragmentV2 extends Fragment implements InterfaceC1512505pI, InterfaceC1738710vEo, InterfaceC205063155u, SceneInterface {
    public static final /* synthetic */ int p = 0;
    public C1857590yKY d;
    public RecyclerView e;
    public View f;
    public DuxTextView g;
    public ImTextTitleBar h;
    public View k;
    public C1233080i5H l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC205068155z f10769m;
    public final C20456214uL c = new C20456214uL(ImThreadManager.LJI());
    public final AObjectS178S0100000_41 j = new AObjectS178S0100000_41(this, 2);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 183));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(414));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/stranger/StrangerGarbageFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StrangerGarbageFragmentV2";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1738730vEq.LIZJ(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.a.LIZIZ().unregister();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (this.c.isLoading()) {
            return;
        }
        C1857590yKY c1857590yKY = this.d;
        if (c1857590yKY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY = null;
        }
        c1857590yKY.showLoadMoreLoading();
        this.c.cj(GsonUtil.LJIIJJI(new C1384350m1G(1, Integer.valueOf(CommonExtKt.LIZ() ? 1 : 0))));
    }

    @Override // X.InterfaceC1738710vEo
    public final void refreshUnReadCount(int i) {
        ImTextTitleBar imTextTitleBar = this.h;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        imTextTitleBar.setLeftUnReadCount(i);
    }

    @Override // X.InterfaceC205063155u
    public final <T extends AbstractC2386941IPh> PriorityManager lf(Class<T> clazzPriority) {
        Intrinsics.checkNotNullParameter(clazzPriority, "clazzPriority");
        PriorityManager priorityManager = (PriorityManager) ((HashMap) this.o.getValue()).get(clazzPriority);
        if (priorityManager == null) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return null;
            }
            PriorityManager priorityManager2 = new PriorityManager(activity, this);
            ((HashMap) this.o.getValue()).put(clazzPriority, priorityManager2);
            return priorityManager2;
        }
        return priorityManager;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1669, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = imTextTitleBar;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.155s
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                FragmentActivity activity2 = this.LIZ.getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
            }
        });
        ImTextTitleBar imTextTitleBar2 = this.h;
        if (imTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar2 = null;
        }
        imTextTitleBar2.setLeftUnReadCount(C1738730vEq.LIZ());
        C1738730vEq.LIZIZ(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b07);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DuxTextView duxTextView = this.g;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockCustomWords");
            duxTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: X.0FRv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC394440FRv.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC394440FRv viewOnClickListenerC394440FRv, View view) {
                String simpleName;
                viewOnClickListenerC394440FRv.getClass();
                C16ET c16etLIZ = C1726060uuP.LIZ("aweme://setting/block_message_setting_self_defined", "privacy_chat_block_custom_words");
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZJ.putExtra("enter_from", "stranger_message_trashbin");
                c16etLIZ.LIZJ.putExtra("previous_page", "stranger_message");
                c16etLIZ.LIZIZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC394440FRv.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.StrangerGarbageFragmentV2$initViews$2", "com_ss_android_ugc_aweme_im_sdk_module_stranger_StrangerGarbageFragmentV2$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y_b);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.e = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        List<Integer> list = C3205016a.LIZ;
        if (C1748690vUu.LIZIZ(list) && (activity = getActivity()) != null) {
            this.l = (C1233080i5H) new ViewModelProvider(activity).get(C1233080i5H.class);
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StrangerSafeLinearLayoutManager strangerSafeLinearLayoutManager = new StrangerSafeLinearLayoutManager(context);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(strangerSafeLinearLayoutManager);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        this.d = new C1857590yKY(recyclerView3, this, strangerSafeLinearLayoutManager);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        C1857590yKY c1857590yKY = this.d;
        if (c1857590yKY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY = null;
        }
        recyclerView4.setAdapter(c1857590yKY);
        if (getActivity() != null) {
            RecyclerView recyclerView5 = this.e;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView5 = null;
            }
            recyclerView5.addOnScrollListener(new C1363380lTR(getActivity()));
        }
        new C1408230mdm();
        C1857590yKY c1857590yKY2 = this.d;
        if (c1857590yKY2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY2 = null;
        }
        c1857590yKY2.getClass();
        C1857590yKY c1857590yKY3 = this.d;
        if (c1857590yKY3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY3 = null;
        }
        c1857590yKY3.o = this;
        C1857590yKY c1857590yKY4 = this.d;
        if (c1857590yKY4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY4 = null;
        }
        RecyclerView recyclerView6 = this.e;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView6 = null;
        }
        c1857590yKY4.LLLLLLZ(recyclerView6, false, "上拉加载更多");
        C1857590yKY c1857590yKY5 = this.d;
        if (c1857590yKY5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY5 = null;
        }
        c1857590yKY5.setShowFooter(C1754270vdu.LIZ().LIZ().needSessionListShowMore());
        this.c.e.observe(getViewLifecycleOwner(), this.j);
        if (C1748690vUu.LIZIZ(list)) {
            View view = this.k;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.155t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C20517515Ac) this.a.n.getValue()).LIZLLL();
                }
            }, 500L);
        }
        if (!this.c.isLoading()) {
            C1384350m1G c1384350m1G = new C1384350m1G(1, Integer.valueOf(CommonExtKt.LIZ() ? 1 : 0));
            C20456014uJ.LIZIZ = 0L;
            C20456014uJ.LIZJ = 0;
            C20456014uJ.LIZ = 0L;
            C20456014uJ.LIZLLL = 0L;
            C20456014uJ.LJFF = false;
            C20456014uJ.LIZ = System.currentTimeMillis();
            if (C20456014uJ.LIZ()) {
                C20456014uJ.LIZIZ = System.currentTimeMillis();
            }
            this.c.il1(GsonUtil.LJIIJJI(c1384350m1G));
        }
        View view2 = this.k;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04jX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewEventTracker.onViewClick(view3);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view3);
                } else {
                    OperateMonitor.onClick(view3, ViewOnClickListenerC1222004jX.class.getName());
                    LIZ(this, view3);
                }
            }

            public static void LIZ(ViewOnClickListenerC1222004jX viewOnClickListenerC1222004jX, View view3) {
                String simpleName;
                viewOnClickListenerC1222004jX.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1222004jX.toString());
                        sb.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.StrangerGarbageFragmentV2$onCreateView$1", "com_ss_android_ugc_aweme_im_sdk_module_stranger_StrangerGarbageFragmentV2$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view3;
    }
}
