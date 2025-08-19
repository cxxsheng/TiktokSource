package com.ss.android.ugc.aweme.memories.ui.list;

import X.C0R1K;
import X.C1383300lzZ;
import X.C426190Ggg;
import X.C674560QRf;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.InterfaceC1386740m57;
import X.InterfaceC1387110m5i;
import X.InterfaceC674680QRr;
import X.InterfaceC680210QfQ;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS18S0300000_17;
import Y.ACListenerS54S0100000_17;
import Y.ACListenerS7S2200000_17;
import Y.AObjectS122S0000000_29;
import Y.AObjectS289S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryHideMore;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesAdapter;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesListFooterViewHolder;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesListViewHolder;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.widgetcompat.WrapGridLayoutManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes24.dex */
public final class MemoriesListScene extends Scene implements CoroutineScope, BaseJediView, InterfaceC680210QfQ, InterfaceC1386740m57 {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Lazy A;
    public final AObjectS122S0000000_29 B;
    public final ASListenerS19S0100000_29 C;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11235m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11236t;
    public final Lazy u;
    public final Lazy v;
    public final String w;
    public final String x;
    public boolean y;
    public Memento z;

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final MemoriesAdapter LLJJJ() {
        return (MemoriesAdapter) this.p.getValue();
    }

    public final FrameLayout LLJJJIL() {
        return (FrameLayout) this.u.getValue();
    }

    public final InterfaceC1387110m5i LLJJL() {
        return (InterfaceC1387110m5i) this.d.getValue(this, D[1]);
    }

    public final ConstraintLayout LLJLIL() {
        return (ConstraintLayout) this.h.getValue();
    }

    public final RelativeLayout LLJLLIL() {
        return (RelativeLayout) this.g.getValue();
    }

    public final TextView LLJLLL() {
        return (TextView) this.q.getValue();
    }

    public final LaunchMemoriesListConfig LLJZIJLIL() {
        return (LaunchMemoriesListConfig) this.e.getValue(this, D[2]);
    }

    public final RecyclerView LLL() {
        return (RecyclerView) this.f11235m.getValue();
    }

    public final TextView LLLFF() {
        return (TextView) this.r.getValue();
    }

    public final TextView LLLII() {
        return (TextView) this.s.getValue();
    }

    public final ConstraintLayout LLLIIIIL() {
        return (ConstraintLayout) this.f.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.c.getValue(this, D[0]);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.b);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        MemoriesDataCenter.LJIIIIZZ(this);
        LLL().getRecycledViewPool().clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesListScene.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesListScene.class, "dataFetcherApi", "getDataFetcherApi()Lcom/ss/android/ugc/aweme/memories/ui/list/MemoriesFetchApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesListScene.class, "pageConfig", "getPageConfig()Lcom/ss/android/ugc/aweme/memories/data/pastmemory/LaunchMemoriesListConfig;", 0);
        Reflection.property1(propertyReference1Impl3);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LLJJIJIL() {
        float f;
        String string = getActivity().getString(R.string.__res_0x7f11150d);
        LLJLLL().setText(string);
        LLJLLL().setContentDescription(string);
        int i = 8;
        if (((Number) this.A.getValue()).intValue() == 8) {
            f = 16.0f;
        } else {
            f = 8.0f;
        }
        TextView textViewLLJLLL = LLJLLL();
        Intrinsics.checkNotNullExpressionValue(textViewLLJLLL, "<get-manageBt>(...)");
        LLLIILIL((int) UIUtils.dip2Px(getActivity(), f), textViewLLJLLL);
        ((View) this.o.getValue()).setVisibility(((Number) this.A.getValue()).intValue());
        ((View) this.n.getValue()).setVisibility(0);
        LLLFF().setVisibility(8);
        LLLFF().setText(this.w);
        LLLII().setVisibility(8);
        LLLII().setText(this.w);
        ((View) this.f11236t.getValue()).setVisibility(8);
        LLJJJIL().setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.dpz);
        if (!PastMemoryOptimize.LIZ()) {
            i = 4;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        LLJJJ().LLLLLLLLL(false);
        this.y = false;
    }

    public final void LLLIIL() {
        int i;
        int size;
        boolean zHasMore = LLJJL().hasMore();
        TextView textViewLLLFF = LLLFF();
        int i2 = 0;
        if (LLJJJ().g && !zHasMore && !PastMemoryOptimize.LIZ()) {
            i = 0;
        } else {
            i = 8;
        }
        textViewLLLFF.setVisibility(i);
        TextView textViewLLLII = LLLII();
        if (!LLJJJ().g || zHasMore || !PastMemoryOptimize.LIZ()) {
            i2 = 8;
        }
        textViewLLLII.setVisibility(i2);
        if (zHasMore && !LLJJJ().c && (LLL().getLayoutManager() instanceof WrapGridLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) LLL().getLayoutManager();
            Intrinsics.checkNotNull(linearLayoutManager);
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            MemoriesAdapter memoriesAdapterLLJJJ = LLJJJ();
            if (memoriesAdapterLLJJJ.c) {
                size = ((ArrayList) memoriesAdapterLLJJJ.f).size() - 1;
            } else {
                size = ((ArrayList) memoriesAdapterLLJJJ.f).size();
            }
            if (size - iFindLastVisibleItemPosition < 20) {
                LLJJL().Pe1(null);
            }
        }
    }

    public final void LLJJIJIIJIL() {
        int i;
        String str;
        UIConfig ui;
        String publishBtn;
        String string = getActivity().getString(R.string.__res_0x7f1114d9);
        LLJLLL().setText(string);
        LLJLLL().setContentDescription(string);
        TextView textViewLLJLLL = LLJLLL();
        Intrinsics.checkNotNullExpressionValue(textViewLLJLLL, "<get-manageBt>(...)");
        LLLIILIL((int) UIUtils.dip2Px(getActivity(), 16.0f), textViewLLJLLL);
        int i2 = 8;
        if (PastMemoryOptimize.LIZ()) {
            LLLII().setVisibility(0);
            LLLII().setText(this.w);
            LLLFF().setVisibility(8);
            LLLFF().setText(this.w);
            ((View) this.n.getValue()).setVisibility(0);
            LLJLLL().setVisibility(8);
        } else {
            TextView textViewLLLFF = LLLFF();
            if (LLJJL().hasMore()) {
                i = 8;
            } else {
                i = 0;
            }
            textViewLLLFF.setVisibility(i);
            LLLFF().setText(this.w);
            ((View) this.n.getValue()).setVisibility(8);
        }
        if (!PastMemoryOptimize.LIZ()) {
            ((View) this.o.getValue()).setVisibility(8);
        } else if (PastMemoryOptimize.LIZ() && ((Boolean) PastMemoryHideMore.LIZ.getValue()).booleanValue()) {
            ((View) this.o.getValue()).setVisibility(8);
        }
        TextView textView = (TextView) this.f11236t.getValue();
        if (LLJJJ().LLLLL().size() == 0) {
            str = "";
        } else {
            String string2 = getActivity().getString(R.string.__res_0x7f11239b);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(LLJJJ().LLLLL().size())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        textView.setText(str);
        textView.setContentDescription(str);
        textView.setVisibility(0);
        LLJJJIL().setVisibility(0);
        LLJJJIL().setBackgroundResource(R.color.__res_0x7f0603d9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.dpz);
        if (!PastMemoryOptimize.LIZ()) {
            i2 = 4;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        LLJJJ().LLLLLLLLL(true);
        TextView textView2 = (TextView) this.v.getValue();
        View view = (View) this.v.getValue();
        view.setAlpha(0.4f);
        view.setTag(Float.valueOf(0.4f));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
        LaunchConfig playerConfig = LLJZIJLIL().getPlayerConfig();
        if (playerConfig != null && (ui = playerConfig.getUi()) != null && (publishBtn = ui.getPublishBtn()) != null && (!StringsKt__StringsKt.isBlank(publishBtn))) {
            textView2.setText(publishBtn);
        }
        Intrinsics.checkNotNull(textView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS18S0300000_17(textView2, this, textView2, 1));
        LLLIIL();
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
    }

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
        LLJJIJIL();
        MemoriesAdapter memoriesAdapterLLJJJ = LLJJJ();
        int iIndexOf = ((ArrayList) memoriesAdapterLLJJJ.f).indexOf(memento);
        ((ArrayList) memoriesAdapterLLJJJ.f).remove(memento);
        memoriesAdapterLLJJJ.notifyItemRemoved(iIndexOf);
        int itemCount = memoriesAdapterLLJJJ.getItemCount() - iIndexOf;
        if (itemCount > 0) {
            memoriesAdapterLLJJJ.notifyItemRangeChanged(iIndexOf, itemCount);
        }
    }

    public MemoriesListScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1387110m5i.class);
        this.e = C680170QfM.LIZ(diContainer, LaunchMemoriesListConfig.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 570));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 563));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 560));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 559));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 558));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 561));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 562));
        this.f11235m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 566));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 556));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 565));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 555));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 564));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 567));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 568));
        this.f11236t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 569));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 557));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 68));
        String string = getActivity().getString(R.string.__res_0x7f11150f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.w = string;
        String string2 = getActivity().getString(R.string.__res_0x7f11150e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.x = string2;
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(423));
        this.B = new AObjectS122S0000000_29(1);
        this.C = new ASListenerS19S0100000_29(this, 12);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        LLL().addItemDecoration(new C674560QRf(3, (int) UIUtils.dip2Px(getActivity(), 4.0f), true));
        GridLayoutManager.SpanSizeLookup spanSizeLookup = new GridLayoutManager.SpanSizeLookup() { // from class: X.0m5A
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                if (this.LIZ.LLJJJ().getItemViewType(i2) != -2) {
                    return 1;
                }
                return 3;
            }
        };
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(getActivity(), 3);
        wrapGridLayoutManager.setSpanSizeLookup(spanSizeLookup);
        LLL().setLayoutManager(wrapGridLayoutManager);
        LLL().setAdapter(LLJJJ());
        LLL().setHasFixedSize(true);
        LLL().setItemViewCacheSize(3);
        LLL().setRecycledViewPool(C426190Ggg.LIZ(getActivity()));
        LLL().addOnScrollListener(this.C);
        LLJLIL().setVisibility(8);
        LLJLLIL().setVisibility(8);
        View view = (View) this.n.getValue();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS54S0100000_17(this, 32));
        View view2 = (View) this.o.getValue();
        int iIntValue = ((Number) this.A.getValue()).intValue();
        if (iIntValue == 8) {
            TextView textViewLLJLLL = LLJLLL();
            Intrinsics.checkNotNullExpressionValue(textViewLLJLLL, "<get-manageBt>(...)");
            LLLIILIL((int) UIUtils.dip2Px(getActivity(), 16.0f), textViewLLJLLL);
        }
        view2.setVisibility(iIntValue);
        if (!PastMemoryOptimize.LIZ()) {
            view2.setBackgroundResource(R.drawable.__res_0x7f080c6c);
        }
        Intrinsics.checkNotNull(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iDip2Px = (int) UIUtils.dip2Px(getActivity(), 28.0f);
            marginLayoutParams.width = iDip2Px;
            marginLayoutParams.height = iDip2Px;
            int iDip2Px2 = (int) UIUtils.dip2Px(getActivity(), 5.0f);
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(getActivity(), 16.0f);
            view2.setPadding(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS54S0100000_17(this, 33));
            LLJJJ().b = new InterfaceC674680QRr() { // from class: X.0m5f
                @Override // X.InterfaceC674680QRr
                public final void LIZ(int i2, MemoriesBaseViewHolder memoriesBaseViewHolder) {
                    String enterFrom;
                    LaunchConfig playerConfig;
                    Mob mob;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (memoriesBaseViewHolder instanceof MemoriesListViewHolder) {
                        MemoriesDataCenter.LJI(1, i2, null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onItemClick -step<OnItemClickListener><1> ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1387700m6f.LIZ(StringBuilderCache.release(sb));
                        Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
                        boolean zCheckLocalMemoryPermission = C1387290m60.LIZ().checkLocalMemoryPermission(this.LIZ.getActivity());
                        LaunchConfig playerConfig2 = this.LIZ.LLJZIJLIL().getPlayerConfig();
                        if (playerConfig2 == null || (mob = playerConfig2.getMob()) == null || (enterFrom = mob.getEnterFrom()) == null) {
                            enterFrom = "unknown";
                        }
                        LaunchMemoriesListConfig launchMemoriesListConfigLLJZIJLIL = this.LIZ.LLJZIJLIL();
                        if (launchMemoriesListConfigLLJZIJLIL != null && (playerConfig = launchMemoriesListConfigLLJZIJLIL.getPlayerConfig()) != null) {
                            playerConfig.getScene();
                        }
                        MemoriesPlayerMob.LJIILJJIL("click_gridview_content", enterFrom, zCheckLocalMemoryPermission, this.LIZ.LLJZIJLIL().getPlayerConfig());
                        this.LIZ.getActivity().finish();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onItemClick -step<OnItemClickListener><2> ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1387700m6f.LIZ(StringBuilderCache.release(sb2));
                    }
                    if (memoriesBaseViewHolder instanceof MemoriesListFooterViewHolder) {
                        this.LIZ.LLJJL().Pe1(null);
                    }
                }
            };
            TextView textViewLLJLLL2 = LLJLLL();
            if (PastMemoryOptimize.LIZ()) {
                i = 8;
            } else {
                i = 0;
            }
            textViewLLJLLL2.setVisibility(i);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textViewLLJLLL2, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLLJLLL2, new ACListenerS54S0100000_17(this, 34));
            TextView textViewLLLII = LLLII();
            String string = getActivity().getString(R.string.__res_0x7f11150f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getActivity().getString(R.string.__res_0x7f11150e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textViewLLLII.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textViewLLLII, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLLLII, new ACListenerS7S2200000_17(string, textViewLLLII, this, string2, 0));
            TextView textViewLLLFF = LLLFF();
            String string3 = getActivity().getString(R.string.__res_0x7f11150f);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = getActivity().getString(R.string.__res_0x7f11150e);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            textViewLLLFF.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textViewLLLFF, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLLLFF, new ACListenerS7S2200000_17(string3, textViewLLLFF, this, string4, 1));
            ((View) this.f11236t.getValue()).setVisibility(0);
            LLJJJ().i.observe(getActivity(), new AObjectS289S0100000_29(this, 19));
            MemoriesDataCenter.LJ(this);
            LLJJL().Id().observe(getActivity(), new AObjectS289S0100000_29(this, 20));
            LLJJL().D6().observe(getActivity(), new AObjectS289S0100000_29(this, 21));
            LLJJL().kY0().observe(getActivity(), new AObjectS289S0100000_29(this, 22));
            LLJJL().Jj1(null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
    }

    public static void LLLIILIL(int i, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> pair, int i, IThumbnailFling.FlingStatus flingStatus) {
        C1383300lzZ.LIZ(pair, flingStatus);
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i, int i2, Pair curAwemePos) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2e48, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setImportantForAccessibility(1);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
