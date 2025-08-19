package com.ss.android.ugc.aweme.following.group;

import X.C2258008mF;
import X.C851100XKf;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupViewModel;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class FollowingBaseGroupFragment extends AmeBaseFragment implements LazyFragmentPagerAdapter.Laziable {
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d;
    public final Lazy e;
    public String f;

    public abstract View getEmptyView();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/group/FollowingBaseGroupFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FollowingBaseGroupFragment";
    }

    public abstract void initData();

    public abstract void onLoadMore();

    public abstract String uV();

    public abstract void xV(boolean z);

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final C851100XKf vV() {
        return (C851100XKf) this.e.getValue();
    }

    public final FollowingGroupViewModel wV() {
        return (FollowingGroupViewModel) this.d.getValue();
    }

    public void initVM() {
        wV().b.observe(this, new AObjectS158S0100000_20(this, 37));
    }

    public FollowingBaseGroupFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 412));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 411));
        this.f = "";
    }

    public void initView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.j_e);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(vV());
            recyclerView.setNestedScrollingEnabled(false);
        }
        C851100XKf c851100XKfVV = vV();
        String str = this.f;
        if (str == null) {
            str = "";
        }
        c851100XKfVV.getClass();
        c851100XKfVV.y = str;
        vV().o = new InterfaceC1512505pI() { // from class: X.0XKt
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                if (this.a.wV().d.LIZIZ) {
                    this.a.onLoadMore();
                }
            }
        };
        _$_findCachedViewById(R.id.pf9).setVisibility(8);
        _$_findCachedViewById(R.id.j_e).setVisibility(8);
        if (getContext() != null) {
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 2208));
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
            builderCreateDefaultBuilder.setEmptyView(getEmptyView());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = arguments.getString("sec_userid");
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initVM();
        initData();
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aab, viewGroup, false);
    }
}
