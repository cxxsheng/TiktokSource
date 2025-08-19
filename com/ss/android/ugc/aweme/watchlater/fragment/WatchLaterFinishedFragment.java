package com.ss.android.ugc.aweme.watchlater.fragment;

import X.C034B;
import X.C1499105n8;
import X.C565170LzM;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class WatchLaterFinishedFragment extends BaseListFragment {
    public static final /* synthetic */ int w = 0;
    public final AObjectS151S0100000_13 v = new AObjectS151S0100000_13(this, 110);

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment, com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/WatchLaterFinishedFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment, com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WatchLaterFinishedFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final Observer<C034B> getObserver() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void JV() {
        NextLiveData<Boolean> nextLiveData;
        C1499105n8 c1499105n8GV = GV();
        if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.g) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void KV() {
        NextLiveData<Boolean> nextLiveData;
        C1499105n8 c1499105n8GV = GV();
        if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.g) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void vV() {
        DmtStatusView dmtStatusViewLJIIJJI;
        C2Feed c2Feed = this.d;
        if (c2Feed != null && (dmtStatusViewLJIIJJI = c2Feed.LJIIJJI()) != null) {
            dmtStatusViewLJIIJJI.showEmpty();
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void AV() {
        if (this.g.LIZJ || !this.k) {
            FunctoolsKt.LIZIZ(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterFinishedFragment$doLoadMoreUpwards$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void jC() {
        if (this.g.LIZ) {
            FunctoolsKt.LIZIZ(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterFinishedFragment$doRefresh$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void zV() {
        if (this.g.LIZIZ || !this.l) {
            FunctoolsKt.LIZIZ(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterFinishedFragment$doLoadMoreDownwards$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void IV(boolean z) {
        NextLiveData<Boolean> nextLiveData;
        C1499105n8 c1499105n8GV = GV();
        if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.g) != null) {
            nextLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment, com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final View CV(Context context) throws Throwable {
        View viewCV = super.CV(context);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCV, R.id.title);
        if (textView != null) {
            textView.setText("暂无已看完内容");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCV, R.id.uvg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCV;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Integer] */
    @Subscribe
    public final void onRemoveVideo(C565170LzM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        callScope.getCallResult();
    }
}
