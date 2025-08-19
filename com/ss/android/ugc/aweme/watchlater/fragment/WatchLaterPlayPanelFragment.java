package com.ss.android.ugc.aweme.watchlater.fragment;

import X.C034B;
import X.C1503905nu;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import java.util.Set;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class WatchLaterPlayPanelFragment extends BasePanelFragment {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f13702t = 0;
    public final AObjectS151S0100000_13 s;

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/WatchLaterPlayPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WatchLaterPlayPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final Observer<C034B> getObserver() {
        return this.s;
    }

    public WatchLaterPlayPanelFragment() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void jC() {
        IDetailDataContext iDetailDataContextDataContext;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.c;
        if (iDetailFeedContext != null && (iDetailDataContextDataContext = iDetailFeedContext.dataContext()) != null) {
            iDetailDataContextDataContext.LLILZLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void zV() {
        IDetailDataContext iDetailDataContextDataContext;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.c;
        if (iDetailFeedContext != null && (iDetailDataContextDataContext = iDetailFeedContext.dataContext()) != null) {
            iDetailDataContextDataContext.C0(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void AV() {
        if (this.g.LIZJ || !this.k) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterPlayPanelFragment$doLoadMoreUpwards$1(this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void MV() {
        Set<String> setKl1;
        int size;
        Set<String> setKl12;
        C1503905nu c1503905nu = this.f;
        if (c1503905nu != null) {
            c1503905nu.setListener(null);
        }
        C1503905nu c1503905nu2 = this.f;
        boolean z = false;
        if (c1503905nu2 != null) {
            WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
            if (watchLaterDataFlow != null && (setKl12 = watchLaterDataFlow.kl1()) != null) {
                size = setKl12.size();
            } else {
                size = 0;
            }
            c1503905nu2.LJIJ(size, true);
        }
        C1503905nu c1503905nu3 = this.f;
        if (c1503905nu3 != null) {
            WatchLaterDataFlow watchLaterDataFlow2 = getWatchLaterDataFlow();
            if (watchLaterDataFlow2 == null || (setKl1 = watchLaterDataFlow2.kl1()) == null || setKl1.isEmpty()) {
                z = true;
            }
            c1503905nu3.setInvalid(!z);
        }
    }

    public WatchLaterPlayPanelFragment(IDetailFeedContext<FeedParam> iDetailFeedContext) {
        super(iDetailFeedContext);
        this.s = new AObjectS151S0100000_13(this, 113);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final View CV(Context context) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCV = super.CV(context);
        if (PadLongPressSpeedExperiment.LIZ().LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCV, R.id.uvg)) != null) {
            ViewExtensionsKt.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCV;
    }
}
