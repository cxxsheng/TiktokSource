package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.C2384709Fy;
import X.InterfaceC2384509Fw;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.api.AppointmentEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class AppointmentPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;
    public final InterfaceC2384509Fw v;
    public final Lazy w;
    public LandscapeFeedItem x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 416));
        IRelatedVideoService.Companion.get().LJIJJ();
        this.v = C2384709Fy.LIZ;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 415));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        this.x = landscapeFeedItem;
        InterfaceC2384509Fw interfaceC2384509Fw = this.v;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            str = "";
        }
        StateFlow<LVideoMetaAppointmentInfo> stateFlowLJ = interfaceC2384509Fw.LJ(str);
        if (stateFlowLJ == null) {
            return;
        }
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(FlowKt.onStart(stateFlowLJ, new AppointmentPresenter$init$1(this, stateFlowLJ, null)), new AppointmentPresenter$init$2(this, null)), LifecycleOwnerKt.getLifecycleScope(getFragment()));
    }

    public final void LLLIILIL(long j, String str, boolean z) {
        LifecycleCoroutineScope lifecycleScope;
        LandscapeFeedItem landscapeFeedItem = this.x;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            this.v.LIZJ(AppointmentEventType.CLICK, aweme, !z, new ALambdaS888S0100000_4(this, 498));
        }
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            CoroutinesUitlsKt.LIZIZ(ResultKt.LJI(FlowKt.onEach(FlowKt.onStart(this.v.LIZIZ(getQContext().context(), j, z, str), new AppointmentPresenter$performAppointmentAction$2$1(this, null)), new AppointmentPresenter$performAppointmentAction$2$2(this, z, null)), new ALambdaS75S0110000_4(this, z, 5)), lifecycleScope);
        }
    }
}
