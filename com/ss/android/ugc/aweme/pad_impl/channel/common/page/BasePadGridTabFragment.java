package com.ss.android.ugc.aweme.pad_impl.channel.common.page;

import O.O;
import X.C05KU;
import X.C0QLV;
import X.C1018000cUN;
import X.C109C;
import X.C109X;
import X.C10BA;
import X.C10BF;
import X.C10BH;
import X.C10BJ;
import X.C10CE;
import X.C10CJ;
import X.C10CM;
import X.C10CQ;
import X.C10DP;
import X.C14HE;
import X.C1690660tzJ;
import X.C19244310Ak;
import X.C19244910Aq;
import X.C19250010Cp;
import X.C20222813xn;
import X.C546770LPs;
import X.C810570VkC;
import X.C920003bv;
import X.C958770awq;
import X.InterfaceC1017880cUB;
import X.InterfaceC1512505pI;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import Y.ACListenerS40S0100000_2;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class BasePadGridTabFragment extends PadBaseFragment implements InterfaceC202384140t {
    public float A;
    public int B;
    public int C;
    public final TransmitHandler D;
    public C10BA E;
    public final C10BF F;
    public boolean G;
    public DmtStatusView p;
    public View q;

    /* renamed from: t, reason: collision with root package name */
    public C10BA f11494t;
    public GridLayoutManager u;
    public InterfaceC1017880cUB v;
    public RecyclerView w;
    public FeedSwipeRefreshLayout x;
    public InterfaceC202449143g y;
    public C10CQ z;
    public C10CJ n = C10CJ.LJIILJJIL;
    public String o = "";
    public String r = "";
    public String s = "";

    public abstract ChannelDataViewModel FV();

    public void GV() {
    }

    public abstract void IV();

    public abstract void OV(BreakPointClass breakPointClass);

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/common/page/BasePadGridTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePadGridTabFragment";
    }

    public void NV() {
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.o = new InterfaceC1512505pI() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment$initLoadMoreListener$1
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    C10BA c10ba2 = this.a.f11494t;
                    if (c10ba2 != null) {
                        c10ba2.showLoadMoreLoading();
                    }
                    this.a.FV().bl1(null, new ALambdaS975S0100000_38(this.a, 13));
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacks2(this.D, this.F);
    }

    public final void HV() {
        if (this.C >= 1) {
            return;
        }
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        this.C++;
    }

    public void KV() {
        FV().e.observe(getViewLifecycleOwner(), new C05KU(new ALambdaS922S0100000_38(this, 618)));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.10BF] */
    public BasePadGridTabFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BasePadGridTabFragment_<init>_mHandler");
        this.D = transmitHandler;
        this.F = new Runnable() { // from class: X.10BF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView;
                BasePadGridTabFragment basePadGridTabFragment = this.a;
                try {
                    RecyclerView recyclerView2 = basePadGridTabFragment.w;
                    if ((recyclerView2 != null && recyclerView2.isComputingLayout()) || (recyclerView = basePadGridTabFragment.w) == null || recyclerView.getScrollState() != 0) {
                        C109X.LJ("BasePadGridTabFragment", "recyclerView is computing layout or scrolling,post delay");
                        basePadGridTabFragment.D.postDelayed(basePadGridTabFragment.F, 50L);
                    } else {
                        C10BA c10ba = basePadGridTabFragment.f11494t;
                        if (c10ba != null) {
                            c10ba.notifyDataSetChanged();
                        }
                    }
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.pag.bas218", "nodsechasaf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    C109X.LIZIZ("BasePadGridTabFragment", O.C("cannot notify dataset change:", e.getMessage()));
                }
            }
        };
    }

    public final C10CJ EV() {
        Object obj;
        HashMap map = (HashMap) GsonUtil.fromJson(this.s, HashMap.class);
        if (map != null) {
            obj = map.get("from_page");
        } else {
            obj = null;
        }
        String strValueOf = String.valueOf(obj);
        C10CE.LIZ.getClass();
        return C10CE.LJ(strValueOf);
    }

    public void MV() {
        C1018000cUN c1018000cUN;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        String str = this.d;
        if (str == null) {
            str = null;
        }
        ChannelDataViewModel channelDataViewModelFV = FV();
        Intrinsics.checkNotNull(str);
        channelDataViewModelFV.el1(str);
        FV().Yk1(LifecycleOwnerKt.getLifecycleScope(this), new ALambdaS922S0100000_38(this, 619));
        InterfaceC202449143g interfaceC202449143g = this.y;
        if (interfaceC202449143g != null && (feedSwipeRefreshLayout = this.x) != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.x;
        if (feedSwipeRefreshLayout2 != null) {
            c1018000cUN = new C1018000cUN(feedSwipeRefreshLayout2);
        } else {
            c1018000cUN = null;
        }
        this.v = c1018000cUN;
        if (feedSwipeRefreshLayout2 != null) {
            feedSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10DR
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.nf(false);
                }
            });
        }
        NV();
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTabName());
        sb.append("_scroll");
        companion.create(StringBuilderCache.release(sb)).startRecyclerView(this.w);
        KV();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(FV()), null, null, new BasePadGridTabFragment$initDataExposureListener$1(this, null), 3, null);
    }

    public void BV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = getActivity();
        c14he.getClass();
        this.B = C14HE.LJ(activity);
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.st5)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            layoutParams.height = this.B;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
        }
        this.A = UIUtils.getStatusBarHeight(getContext()) + UIUtils.dip2Px(getContext(), 44.0f);
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.suw)) != null) {
            if (!this.G) {
                RecyclerView recyclerView = this.w;
                if (recyclerView != null) {
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), this.B);
                }
            } else {
                RecyclerView recyclerView2 = this.w;
                if (recyclerView2 != null) {
                    recyclerView2.setPadding(recyclerView2.getPaddingLeft(), (int) this.A, recyclerView2.getPaddingRight(), this.B);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams2.height = (int) this.A;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void initView() {
        RecyclerView recyclerView;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view = getView();
        Drawable nightDrawable = null;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.st6);
        } else {
            recyclerView = null;
        }
        this.w = recyclerView;
        View view2 = getView();
        if (view2 != null) {
            feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s73);
        } else {
            feedSwipeRefreshLayout = null;
        }
        this.x = feedSwipeRefreshLayout;
        Context context = getContext();
        if (context != null) {
            DmtStatusView dmtStatusView = new DmtStatusView(context);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            String string = context.getString(R.string.__res_0x7f11b48d);
            String string2 = context.getString(R.string.__res_0x7f11b489);
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3306);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            Context context2 = getContext();
            if (context2 != null) {
                nightDrawable = ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f0840bf);
            }
            builder.placeHolderDrawable(nightDrawable);
            builder.LJFF(string);
            builder.LIZJ(string2);
            builder.needLimitedRefreshWhenFestival();
            ButtonStyle buttonStyle = ButtonStyle.BORDER;
            Intrinsics.checkNotNull(aCListenerS40S0100000_2);
            builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
            builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
            builderCreateDefaultBuilder.setColorMode(!this.G ? 1 : 0);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            if (this.G) {
                dmtStatusView.setForceLightTheme(Boolean.TRUE);
            } else {
                dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            }
            this.p = dmtStatusView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            View view3 = getView();
            if (view3 != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.suu)) != null) {
                viewGroup2.addView(this.p, layoutParams);
            }
            View view4 = getView();
            if (view4 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.content_container)) != null) {
                viewGroup.addView(this.p, layoutParams);
            }
        }
        BV();
    }

    @Override // X.C1B2O
    public final void initArguments(Bundle bundle) {
        super.initArguments(bundle);
        this.d = this.o;
    }

    public void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.y = interfaceC202449143g;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.x;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // X.C1B2O
    public boolean nf(boolean z) {
        ChannelDataViewModel.al1(FV(), null, 3);
        GV();
        return true;
    }

    @Subscribe
    public final void reportItemClick(C10CM reportData) {
        Intrinsics.checkNotNullParameter(reportData, "reportData");
        FV().dl1(reportData.LIZ, reportData.LIZIZ, reportData.LIZJ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void showContainerView(C958770awq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(FV()), null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment$showContainerView$1", f = "BasePadGridTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment$showContainerView$1, reason: invalid class name */
    /* loaded from: classes30.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasePadGridTabFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RecyclerView recyclerView = BasePadGridTabFragment.this.w;
                if (recyclerView == null || recyclerView.getVisibility() != 0) {
                    RecyclerView recyclerView2 = BasePadGridTabFragment.this.w;
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(0);
                    }
                    C10CQ c10cq = BasePadGridTabFragment.this.z;
                    if (c10cq != null) {
                        c10cq.LIZIZ();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        RecyclerView recyclerView;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        String scene = this.o;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(C546770LPs.LIZ, scene)) {
            C546770LPs.LIZ = scene;
            Function0<Unit> function0 = C546770LPs.LIZIZ.get(scene);
            if (function0 != null) {
                function0.invoke();
            }
        }
        final C10CQ c10cq = this.z;
        if (c10cq != null && (recyclerView = c10cq.LIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0vp9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c10cq.LIZIZ();
                }
            }, 500L);
        }
    }

    public void CV(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suw)) != null && z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
        }
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.content_container);
        }
        C109C c109cLIZ = C19244310Ak.LIZ(0, z);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), c109cLIZ.LIZJ));
        }
        C109C c109cLIZ2 = C19244310Ak.LIZ(0, z);
        C10BA c10ba = this.E;
        if (c10ba != null) {
            c10ba.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C810570VkC.LIZIZ(this), c109cLIZ2.LIZ);
        }
    }

    public void JV(C10BH c10bh) {
        C10BJ c10bj;
        InterfaceC1017880cUB interfaceC1017880cUB = this.v;
        int size = 0;
        if (interfaceC1017880cUB != null) {
            interfaceC1017880cUB.setRefreshing(false);
        }
        EventBusWrapper.post(new C20222813xn());
        if (c10bh != null && (c10bj = c10bh.LIZ) != null && c10bj.LIZLLL() == 0 && c10bh.LIZ.LIZ() != null) {
            DmtStatusView dmtStatusView = this.p;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            DmtStatusView dmtStatusView2 = this.p;
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
            }
            if (c10bh.LIZ.LIZ().getHasMore()) {
                C10BA c10ba = this.f11494t;
                if (c10ba != null) {
                    c10ba.resetLoadMoreState();
                }
            } else {
                C10BA c10ba2 = this.f11494t;
                if (c10ba2 != null) {
                    c10ba2.LLLLL();
                }
            }
            if (c10bh.LIZJ == -1) {
                HV();
                RecyclerView recyclerView = this.w;
                if (recyclerView != null) {
                    recyclerView.smoothScrollBy(0, -2147483647);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initData response=");
            sb.append(c10bh.LIZ.LIZLLL());
            sb.append(", Thread=");
            sb.append(ThreadMethodProxy.currentThread().getId());
            C109X.LIZ("BasePadGridTabFragment", StringBuilderCache.release(sb));
            C10BA c10ba3 = this.f11494t;
            if (c10ba3 != null) {
                ArrayList<C19244910Aq> sectionList = c10bh.LIZ.LIZ().getSectionList();
                if (sectionList != null) {
                    size = sectionList.size();
                }
                c10ba3.LLLLZLL(size);
            }
            C10BA c10ba4 = this.f11494t;
            if (c10ba4 != null) {
                c10ba4.LLLLZLLIL(c10bh);
                return;
            }
            return;
        }
        HV();
        ArrayMap<String, C19250010Cp> arrayMap = C10DP.LIZ;
        C10DP.LIZ(this.n.LIZ).LIZIZ();
        DmtStatusView dmtStatusView3 = this.p;
        if (dmtStatusView3 == null) {
            return;
        }
        dmtStatusView3.showError();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.onViewCreated(r4, r5)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r3)
            android.os.Bundle r1 = r3.getArguments()
            r2 = 0
            if (r1 == 0) goto L1a
            java.lang.String r0 = "adapter_light_mode"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != 0) goto L30
        L1a:
            android.os.Bundle r1 = r3.getArguments()
            if (r1 == 0) goto L71
            java.lang.String r0 = "enable_light"
            int r0 = r1.getInt(r0, r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2a:
            boolean r0 = X.C09BW.LIZ(r0)
            if (r0 == 0) goto L31
        L30:
            r2 = 1
        L31:
            r3.G = r2
            r3.initView()
            r3.IV()
            boolean r0 = r3.G
            r3.CV(r0)
            r3.MV()
            android.content.Context r0 = r3.getContext()
            com.ss.android.ugc.aweme.base.utils.ScreenUtils.initScreenSize(r0)
            int r0 = X.C19245610Ax.LIZ
            android.content.Context r0 = r3.getContext()
            com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
            android.content.Context r0 = r3.getContext()
            int r1 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth(r0)
            android.app.Activity r0 = X.C810570VkC.LIZ(r3)
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L67
            android.content.res.Configuration r0 = r0.getConfiguration()
        L67:
            X.C19245610Ax.LIZ = r1
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.p
            if (r0 == 0) goto L70
            r0.showLoading()
        L70:
            return
        L71:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            C10CE c10ce = C10CE.LIZ;
            String string = arguments.getString("page_key");
            c10ce.getClass();
            this.n = C10CE.LJ(string);
            String string2 = arguments.getString("page_title");
            String str = "";
            if (string2 == null) {
                string2 = "";
            }
            this.r = string2;
            String string3 = arguments.getString("extra_info");
            if (string3 == null) {
                string3 = "";
            }
            this.s = string3;
            String string4 = arguments.getString("tab_id");
            if (string4 != null) {
                str = string4;
            }
            this.o = str;
        }
        ComponentCallbacks2 componentCallbacks2LIZ = C810570VkC.LIZ(this);
        if (componentCallbacks2LIZ instanceof C0QLV) {
            return ((C0QLV) componentCallbacks2LIZ).getInflater().LIZ(getLayoutResId());
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutResId(), viewGroup, false);
    }
}
