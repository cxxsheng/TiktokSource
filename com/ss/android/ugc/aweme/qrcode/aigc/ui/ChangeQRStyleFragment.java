package com.ss.android.ugc.aweme.qrcode.aigc.ui;

import X.C03WC;
import X.C0LXN;
import X.C0LXO;
import X.C0LXR;
import X.C2281908q6;
import X.C548690LXc;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS100S0100000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ManageBtnState;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChangeQRStyleFragment extends Fragment implements SceneInterface {
    public ChangeQRStyleAdapter g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 665));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 662));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 664));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 663));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 666));
    public final CompositeDisposable j = new CompositeDisposable();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/aigc/ui/ChangeQRStyleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChangeQRStyleFragment";
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.j.clear();
    }

    public final ChangeQRStyleFragmentVM vV() {
        return (ChangeQRStyleFragmentVM) this.h.getValue();
    }

    public final boolean uV() {
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV = vV();
        if (changeQRStyleFragmentVMVV != null && changeQRStyleFragmentVMVV.Zk1()) {
            ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV2 = vV();
            if (changeQRStyleFragmentVMVV2 != null) {
                changeQRStyleFragmentVMVV2.el1();
            }
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RecyclerView recyclerView;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<C0LXN> mutableLiveData2;
        MutableLiveData<ManageBtnState> mutableLiveData3;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV = vV();
        if (changeQRStyleFragmentVMVV != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            changeQRStyleFragmentVMVV.h = viewLifecycleOwner;
            if (viewLifecycleOwner != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(changeQRStyleFragmentVMVV);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0LY5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(requireContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF(" ");
        builder.desc(R.string.__res_0x7f112b39);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(requireContext());
        builder2.title(R.string.__res_0x7f11b48d);
        builder2.desc(R.string.__res_0x7f11b489);
        builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 488));
        builderCreateDefaultBuilder.setErrorViewStatus(builder2.build());
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        View view2 = (View) this.d.getValue();
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, AFLambdaS367S0000000_13.get$arr$(188));
        }
        DuxButtonTitleBar duxButtonTitleBar = (DuxButtonTitleBar) this.c.getValue();
        if (duxButtonTitleBar != null) {
            duxButtonTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0LXj
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view3) {
                    FragmentActivity activity;
                    RelationLog.i("qr_log", "style onBackClick");
                    if (!this.a.uV() && (activity = this.a.getActivity()) != null) {
                        activity.finish();
                    }
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view3) {
                    RelationLog.i("qr_log", "style onEndBtnClick");
                    ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV2 = this.a.vV();
                    if (changeQRStyleFragmentVMVV2 != null) {
                        changeQRStyleFragmentVMVV2.el1();
                    }
                }
            });
        }
        View view3 = getView();
        if (view3 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vf5);
            if (recyclerView != null) {
                DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
                defaultItemAnimator.setSupportsChangeAnimations(false);
                recyclerView.setItemAnimator(defaultItemAnimator);
            }
        } else {
            recyclerView = null;
        }
        ChangeQRStyleAdapter changeQRStyleAdapter = new ChangeQRStyleAdapter(new C548690LXc(this));
        this.g = changeQRStyleAdapter;
        changeQRStyleAdapter.y = new ALambdaS897S0100000_13(this, 615);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
            recyclerView.setAdapter(this.g);
        }
        Observable<C0LXR> observableObserveOn = C0LXO.LIZ.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        C03WC.LIZ(observableObserveOn.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 616), 95), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(187), 95)), this.j);
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV2 = vV();
        if (changeQRStyleFragmentVMVV2 != null && (mutableLiveData3 = changeQRStyleFragmentVMVV2.e) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C2281908q6(new ALambdaS897S0100000_13(this, 617)));
        }
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV3 = vV();
        if (changeQRStyleFragmentVMVV3 != null && (mutableLiveData2 = changeQRStyleFragmentVMVV3.a) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C2281908q6(new ALambdaS897S0100000_13(this, 618)));
        }
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV4 = vV();
        if (changeQRStyleFragmentVMVV4 != null && (mutableLiveData = changeQRStyleFragmentVMVV4.c) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C2281908q6(new ALambdaS897S0100000_13(this, 619)));
        }
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMVV5 = vV();
        if (changeQRStyleFragmentVMVV5 != null) {
            changeQRStyleFragmentVMVV5.load();
        }
        TrackerAttributionWrapper.LIZLLL("enter_change_style_page", "com.ss.android.ugc.aweme.qrcode.aigc.ui.ChangeQRStyleFragment", "com.ss.android.ugc.aweme.qrcode.aigc.ui.ChangeQRStyleFragment", "initData", "()V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1276, viewGroup, false);
    }
}
