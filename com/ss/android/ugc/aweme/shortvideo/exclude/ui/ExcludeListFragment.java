package com.ss.android.ugc.aweme.shortvideo.exclude.ui;

import X.C0G5R;
import X.C1403605Up;
import X.C941120aUN;
import X.InterfaceC1367050lZM;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS149S0100000_9;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ListViewModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ExcludeListFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int j = 0;
    public ExcludeListViewModel d;
    public C1403605Up e;
    public int f;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 404));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 226));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/exclude/ui/ExcludeListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ExcludeListFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final ExcludeAdapter uV() {
        return (ExcludeAdapter) this.g.getValue();
    }

    public final void vV() {
        _$_findCachedViewById(R.id.c___res_0x7f0a1968).setVisibility(8);
    }

    public final void refreshData() {
        if (!NetUtils.LIZJ(getContext())) {
            _$_findCachedViewById(R.id.jnw).setVisibility(0);
            ((DmtStatusView) _$_findCachedViewById(R.id.jnw)).showError(false);
            return;
        }
        ExcludeListViewModel excludeListViewModel = this.d;
        List<User> list = null;
        if (excludeListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
            excludeListViewModel = null;
        }
        int i = this.f;
        String str = (String) this.h.getValue();
        C1403605Up c1403605Up = this.e;
        if (c1403605Up != null) {
            list = c1403605Up.a;
        }
        excludeListViewModel.el1(i, str, list);
    }

    public static void wV(boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("empty", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exc7.ui.exc11", "moempsta", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        CreativeMonitorExperiment.LJIIJJI("aweme_exclude_list_monitor", jSONObject);
    }

    public final View _$_findCachedViewById(int i) {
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

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        MutableLiveData<Unit> mutableLiveData;
        MutableLiveData<User> mutableLiveData2;
        MutableLiveData<List<User>> mutableLiveData3;
        MutableLiveData<User> mutableLiveData4;
        super.onActivityCreated(bundle);
        this.d = (ExcludeListViewModel) ViewModelProviders.of(this).get(ExcludeListViewModel.class);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.e = (C1403605Up) ViewModelProviders.of(activity).get(C1403605Up.class);
        }
        C1403605Up c1403605Up = this.e;
        if (c1403605Up != null && (mutableLiveData4 = c1403605Up.f) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new AObjectS149S0100000_9(this, 16));
        }
        C1403605Up c1403605Up2 = this.e;
        if (c1403605Up2 != null && (mutableLiveData3 = c1403605Up2.c) != null) {
            mutableLiveData3.observe(this, new AObjectS142S0100000_2(this, 100));
        }
        C1403605Up c1403605Up3 = this.e;
        if (c1403605Up3 != null && (mutableLiveData2 = c1403605Up3.d) != null) {
            mutableLiveData2.observe(this, new AObjectS149S0100000_9(this, 17));
        }
        C1403605Up c1403605Up4 = this.e;
        if (c1403605Up4 != null && (mutableLiveData = c1403605Up4.i) != null) {
            mutableLiveData.observe(this, new AObjectS142S0100000_2(this, 101));
        }
        ExcludeListViewModel excludeListViewModel = this.d;
        if (excludeListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
            excludeListViewModel = null;
        }
        ListViewModel.Zk1(excludeListViewModel, this, C0G5R.LIZ(new ALambdaS840S0100000_9(this, 224), new ALambdaS893S0100000_9(this, 533), new ALambdaS946S0100000_9(this, 52)), C0G5R.LIZ(new ALambdaS840S0100000_9(this, 225), new ALambdaS893S0100000_9(this, 532), new ALambdaS946S0100000_9(this, 51)));
        refreshData();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            ((TextView) _$_findCachedViewById(R.id.ccd)).setEnabled(true);
            ((TextView) _$_findCachedViewById(R.id.ccd)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            _$_findCachedViewById(R.id.ccd).setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080181));
        }
        ((RecyclerView) _$_findCachedViewById(R.id.wne)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.wne)).setAdapter(uV());
        ((RecyclerView) _$_findCachedViewById(R.id.wne)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id.wne)).setNestedScrollingEnabled(true);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wne);
        final Context context2 = getContext();
        recyclerView.addOnScrollListener(new C941120aUN(context2) { // from class: X.0GSC
            @Override // X.C941120aUN, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                MutableLiveData<Unit> mutableLiveData;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                C1403605Up c1403605Up = this.b.e;
                if (c1403605Up != null && (mutableLiveData = c1403605Up.h) != null) {
                    mutableLiveData.setValue(Unit.INSTANCE);
                }
            }
        });
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.jnw);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840ac, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3932));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder2.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f112b39);
        builderCreateDefaultBuilder2.setEmptyViewStatus(builder.build());
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ccd), new ACListenerS40S0100000_2(this, 3931));
        ((ExcludeFilterView) _$_findCachedViewById(R.id.ipr)).setOnFilterSelectedListener(new ALambdaS893S0100000_9(this, 531));
        uV().k = new InterfaceC1367050lZM() { // from class: X.0G7K
            @Override // X.InterfaceC1367050lZM
            public final void loadMore() {
                ExcludeListFragment excludeListFragment = this.a;
                ExcludeListViewModel excludeListViewModel = excludeListFragment.d;
                if (excludeListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                    excludeListViewModel = null;
                }
                excludeListViewModel.loadMore(excludeListFragment.f);
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1288, viewGroup, false);
    }
}
