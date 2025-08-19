package com.ss.android.ugc.aweme.setting.ui;

import X.AbstractC336600D1j;
import X.C1513005pN;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.setting.model.AuthInfoModel;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthInfoState;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthListViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes23.dex */
public final class AuthAppListFragment extends AbstractC336600D1j {
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e;
    public C1513005pN f;

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/AuthAppListFragment";
    }

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AuthAppListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public AuthAppListFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AuthListViewModel.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 90));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.05pN] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3336, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hpb);
        float screenHeight = (((UIUtils.getScreenHeight(getContext()) - UIUtils.dip2Px(getContext(), 68.0f)) - UIUtils.dip2Px(getContext(), 52.0f)) / 5) * 2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, (int) screenHeight, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        builderCreateDefaultBuilder.setEmptyView(viewInflate);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3840));
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((ButtonTitleBar) _$_findCachedViewById(R.id.a_o)).getStartBtn(), new ACListenerS40S0100000_2(this, 3838));
        this.f = new JediBaseSingleTypeAdapter<AuthInfoModel>(this) { // from class: X.05pN
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.05pO] */
            {
                super(this, (C1513105pO) new DiffUtil.ItemCallback<AuthInfoModel>() { // from class: X.05pO
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(AuthInfoModel authInfoModel, AuthInfoModel authInfoModel2) {
                        AuthInfoModel p0 = authInfoModel;
                        AuthInfoModel p1 = authInfoModel2;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        Intrinsics.checkNotNullParameter(p1, "p1");
                        return TextUtils.equals(p0.getClientKey(), p1.getClientKey());
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(AuthInfoModel authInfoModel, AuthInfoModel authInfoModel2) {
                        AuthInfoModel p0 = authInfoModel;
                        AuthInfoModel p1 = authInfoModel2;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        Intrinsics.checkNotNullParameter(p1, "p1");
                        return TextUtils.equals(p0.getClientKey(), p1.getClientKey());
                    }
                }, 4);
                Intrinsics.checkNotNullParameter(this, "parent");
            }

            @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter
            public final JediViewHolder LLLLZ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d333d, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C05P7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.ox2);
        C1513005pN c1513005pN = this.f;
        if (c1513005pN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1513005pN = null;
        }
        recyclerView.setAdapter(c1513005pN);
        C1513005pN c1513005pN2 = this.f;
        if (c1513005pN2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1513005pN2 = null;
        }
        c1513005pN2.setShowFooter(false);
        ((RecyclerView) _$_findCachedViewById(R.id.ox2)).setLayoutManager(new LinearLayoutManager(getActivity()));
        ListMiddleware<AuthInfoState, AuthInfoModel, Payload> listMiddleware = ((AuthListViewModel) this.e.getValue()).b;
        C1513005pN c1513005pN3 = this.f;
        if (c1513005pN3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1513005pN3 = null;
        }
        final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 340);
        final ALambdaS939S0100000_2 aLambdaS939S0100000_2 = new ALambdaS939S0100000_2(this, 65);
        final ALambdaS939S0100000_2 aLambdaS939S0100000_22 = new ALambdaS939S0100000_2(this, 66);
        listMiddleware.subscribe(this, c1513005pN3, false, getUniqueOnlyGlobal(), new ListListener<AuthInfoModel, IdentitySubscriber>(aLambdaS886S0100000_2, aLambdaS939S0100000_2, aLambdaS939S0100000_22) { // from class: X.05pL
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends AuthInfoModel>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends AuthInfoModel>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS886S0100000_2;
                this.LIZIZ = aLambdaS939S0100000_2;
                this.LIZJ = aLambdaS939S0100000_22;
            }
        }, null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32b9, viewGroup, false);
    }
}
