package com.ss.android.ugc.aweme.detail.pocket;

import X.AbstractC1696680u91;
import X.C0LMC;
import X.C1351240l9r;
import X.C2002107m4;
import X.C356701Jy;
import X.InterfaceC1362450lRw;
import X.InterfaceC1696360u8V;
import X.InterfaceC1696390u8Y;
import X.InterfaceC1696780u9B;
import X.InterfaceC202373140i;
import X.InterfaceC2137908Ja;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class PocketVideoPlayDetailPageFragment<K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>> extends C1351240l9r implements InterfaceC1362450lRw, InterfaceC2137908Ja, ViewPager.OnPageChangeListener {
    public long T;
    public View U;
    public VerticalViewPager V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public Aweme f9320X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f9321Y = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketVideoPlayDetailPageFragment) this, 246));
    public final Lazy Z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketVideoPlayDetailPageFragment) this, 247));
    public final Lazy H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketVideoPlayDetailPageFragment) this, 248));

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/pocket/PocketVideoPlayDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PocketVideoPlayDetailPageFragment";
    }

    public void initBottomView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract InterfaceC1696390u8Y<Aweme, K, VM> kW();

    public abstract void lW();

    public abstract void mW(long j);

    public boolean nW() {
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final InterfaceC1696780u9B<Aweme, K, VM> getPocketComponent() {
        InterfaceC1696360u8V<Aweme, K, VM> interfaceC1696360u8VHW = hW();
        if (interfaceC1696360u8VHW != null) {
            return interfaceC1696360u8VHW.getPocketComponent();
        }
        return null;
    }

    public final InterfaceC1696360u8V<Aweme, K, VM> hW() {
        return (InterfaceC1696360u8V) this.Z.getValue();
    }

    public final VM jW() {
        return (VM) this.H0.getValue();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.T = SystemClock.elapsedRealtime();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        mW(SystemClock.elapsedRealtime() - this.T);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        VerticalViewPager verticalViewPager = this.V;
        if (verticalViewPager != null) {
            verticalViewPager.LJJIJIL(this);
        }
        InterfaceC1696780u9B<Aweme, K, VM> pocketComponent = getPocketComponent();
        if (pocketComponent != null) {
            pocketComponent.bx(this);
        }
        super.onDestroy();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            this.W = true;
            return;
        }
        this.W = false;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initArguments(getArguments());
        EventBusWrapper.register(this);
        InterfaceC1696780u9B<Aweme, K, VM> pocketComponent = getPocketComponent();
        if (pocketComponent != null) {
            pocketComponent.qd1(this);
        }
    }

    @Override // X.InterfaceC2137908Ja
    public void Uj(Aweme aweme) {
        String aid;
        Aweme aweme2 = this.f9320X;
        if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme)) {
            return;
        }
        this.f9320X = aweme;
        MutableLiveData<String> mutableLiveData = jW().u;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
        hW().updateCurrentAweme(aweme);
    }

    public void oW(PocketDialogShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        hW().show(requireFragmentManager(), type);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable(this) { // from class: X.0u8W
                public CallbackRunnable _d_p;
                public final /* synthetic */ PocketVideoPlayDetailPageFragment<K, VM> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1696780u9B pocketComponent = this.a.getPocketComponent();
                    if (pocketComponent != null) {
                        pocketComponent.hF0(this.a.jW().u.getValue(), false);
                    }
                }
            }, 350L);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        InterfaceC202373140i adapter;
        List<Aweme> items;
        Aweme aweme;
        C0LMC c0lmc = this.u;
        if (c0lmc != null && (adapter = c0lmc.getAdapter()) != null && (items = adapter.getItems()) != null && (aweme = items.get(i)) != null) {
            if (!this.W) {
                aweme.setSlideMethod("nature_slide");
            } else {
                aweme.setSlideMethod("");
            }
        }
        if (Intrinsics.areEqual(this.q.getEnterMethodValue(), "default") && !Intrinsics.areEqual(this.q.getEnterMethodValue(), "simple")) {
            return;
        }
        if (this.W) {
            this.q.setEnterMethodValue("slide");
        } else {
            this.q.setEnterMethodValue("click");
        }
    }

    public void pW(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        VerticalViewPager verticalViewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        pW(view, bundle);
        this.V = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.trd), "findViewById(...)");
        lW();
        initBottomView(view);
        if (nW() && (verticalViewPager = this.V) != null) {
            TimonTransmit.android_view_View_postDelayed(verticalViewPager, new Runnable(this) { // from class: X.0u8Z
                public CallbackRunnable _d_p;
                public final /* synthetic */ PocketVideoPlayDetailPageFragment<FlowAwemeSet, AbstractC1696680u91<Object>> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.oW(PocketDialogShowType.AUTO);
                }
            }, 200L);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2002107m4.Yk1(activity, activity, this);
        }
        VerticalViewPager verticalViewPager2 = this.V;
        if (verticalViewPager2 != null) {
            verticalViewPager2.LJFF(this);
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!((SeriesVideoPlayDetailPageFragment) this).isShareViewModel()) {
            jW().qU(null);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d285e, viewGroup, false);
    }

    @Override // X.InterfaceC1362450lRw
    public void VN(View view, Aweme item, String label, Map<String, ? extends Object> map, Aweme aweme) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        String aid = item.getAid();
        if (aid == null) {
            aid = "";
        }
        feedRecallHelper.getClass();
        if (FeedRecallHelper.LIZIZ(aid)) {
            DmtToast.makeNeutralToast(getContext(), C356701Jy.LIZ()).show();
        } else {
            hW().hide();
        }
    }
}
