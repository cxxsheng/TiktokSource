package com.ss.android.ugc.aweme.shortvideo.exclude.ui;

import X.C0G5R;
import X.C1403605Up;
import X.C941120aUN;
import X.InterfaceC1367050lZM;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS149S0100000_9;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeSearchViewModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ListViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExcludeSearchFragment extends Fragment implements WeakHandler.IHandler, SceneInterface {
    public Map<Integer, View> c = new LinkedHashMap();
    public ExcludeSearchViewModel d;
    public C1403605Up e;
    public final WeakHandler f;
    public String g;
    public final Lazy h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/exclude/ui/ExcludeSearchFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ExcludeSearchFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final ExcludeAdapter uV() {
        return (ExcludeAdapter) this.h.getValue();
    }

    public ExcludeSearchFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ExcludeSearchFragment_<init>_mWeakHandler");
        this.f = weakHandler;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 405));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            ExcludeSearchViewModel excludeSearchViewModel = this.d;
            if (excludeSearchViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExcludeSearchViewModel");
                excludeSearchViewModel = null;
            }
            excludeSearchViewModel.search(this.g);
        }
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
        MutableLiveData<String> mutableLiveData;
        super.onActivityCreated(bundle);
        this.d = (ExcludeSearchViewModel) ViewModelProviders.of(this).get(ExcludeSearchViewModel.class);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.e = (C1403605Up) ViewModelProviders.of(activity).get(C1403605Up.class);
        }
        C1403605Up c1403605Up = this.e;
        if (c1403605Up != null && (mutableLiveData = c1403605Up.e) != null) {
            mutableLiveData.observe(this, new AObjectS149S0100000_9(this, 18));
        }
        ExcludeSearchViewModel excludeSearchViewModel = this.d;
        if (excludeSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeSearchViewModel");
            excludeSearchViewModel = null;
        }
        ListViewModel.Zk1(excludeSearchViewModel, this, C0G5R.LIZ(new ALambdaS840S0100000_9(this, 227), new ALambdaS893S0100000_9(this, 534), new ALambdaS946S0100000_9(this, 53)), C0G5R.LIZ(new ALambdaS840S0100000_9(this, 228), new ALambdaS893S0100000_9(this, 535), new ALambdaS946S0100000_9(this, 54)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wp4);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(uV());
        final Context context = recyclerView.getContext();
        recyclerView.addOnScrollListener(new C941120aUN(context) { // from class: X.0GU5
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
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.xf__res_0x7f0a9969);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840ac, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3933));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840c0);
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        uV().k = new InterfaceC1367050lZM() { // from class: X.0GU6
            @Override // X.InterfaceC1367050lZM
            public final void loadMore() {
                ExcludeSearchViewModel excludeSearchViewModel = this.a.d;
                if (excludeSearchViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExcludeSearchViewModel");
                    excludeSearchViewModel = null;
                }
                excludeSearchViewModel.loadMore();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1289, viewGroup, false);
    }
}
