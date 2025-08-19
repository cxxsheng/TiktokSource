package com.ss.android.ugc.aweme.newui.base.relatedList;

import X.AbstractC2202408dH;
import X.C08F8;
import X.C0M0I;
import X.C23505092u;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.list.RVListDataSourceType;
import com.ss.android.ugc.aweme.modules.relatedList.event.ClickRelatedTabEvent;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* loaded from: classes45.dex */
public abstract class MLRelatedListFragment extends AmeBaseFragment {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(773));
    public RVListDataSourceType d = RVListDataSourceType.RECOMMEND;
    public final Lazy e;
    public final Lazy f;
    public View g;
    public RecyclerView h;
    public final C23505092u j;
    public ViewGroup k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f11448m;
    public boolean n;
    public final boolean o;
    public final boolean p;
    public int q;

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/newui/base/relatedList/MLRelatedListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MLRelatedListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        vV().getClass();
    }

    public final C0M0I uV() {
        return (C0M0I) this.e.getValue();
    }

    public final RelatedVideoViewModel vV() {
        return (RelatedVideoViewModel) this.f.getValue();
    }

    public final void xV() {
        if (!this.o) {
            return;
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.092u] */
    public MLRelatedListFragment() {
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C0M0I.class);
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<C0M0I>() { // from class: X.092q
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0M0I, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final C0M0I invoke() {
                return new ViewModelProvider(this).get(JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getName(), JvmClassMappingKt.getJavaClass(orCreateKotlinClass));
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 591));
        new MutableLiveData();
        this.j = new Object() { // from class: X.092u
        };
        this.n = true;
        this.o = true;
        this.p = true;
    }

    public void wV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        zV(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    public final void zV(Integer num) {
        if (num != null) {
            this.q = num.intValue();
        }
        if (this.p) {
            View view = getView();
            if (view != null) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.q);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), 0);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        if (z) {
            if (!this.n) {
                ClickRelatedTabEvent clickRelatedTabEvent = new ClickRelatedTabEvent();
                uV().getClass();
                clickRelatedTabEvent.LJJIFFI("");
                uV().getClass();
                clickRelatedTabEvent.LJJIIJ(null);
                uV().getClass();
                clickRelatedTabEvent.LJJ("");
                uV().getClass();
                clickRelatedTabEvent.LJIL("enter_method", "");
                Intrinsics.checkNotNull(clickRelatedTabEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
                C08F8.LIZ(clickRelatedTabEvent, getView());
                clickRelatedTabEvent.post();
            }
            this.n = false;
        }
        super.setUserVisibleHint(z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtc);
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        getClass();
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.092p
                public final int a = 10;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C092D.LIZIZ(C300640Bjf.LIZ(context)).getClass();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2c67, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.092r
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                }
            });
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        xV();
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.error_view);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hvv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                getClass();
                layoutParams.gravity = 17;
                getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
        View view2 = this.l;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3247));
        }
        this.f11448m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gle);
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            C08F8.LIZJ(view, new AbstractC2202408dH(activity) { // from class: X.08dI
                @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                public final void w9(C03B7 params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    new InterfaceC1067450dm8(activity) { // from class: X.08dH
                        public final InterfaceC1067450dm8 a;
                        public final InterfaceC1067450dm8 b;

                        @Override // X.InterfaceC1067450dm8
                        public final ITrackContext mh() {
                            return null;
                        }

                        @Override // X.InterfaceC1067450dm8
                        public final InterfaceC1067450dm8 referrerTrackNode() {
                            return null;
                        }

                        @Override // X.InterfaceC1067450dm8
                        public final InterfaceC1067450dm8 parentTrackNode() {
                            return this.a;
                        }

                        {
                            Intrinsics.checkNotNullParameter(activity, "context");
                            this.a = null;
                            this.b = null;
                        }
                    };
                    Intrinsics.checkNotNullParameter(activity, "context");
                }
            });
        }
        wV(view);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }
}
