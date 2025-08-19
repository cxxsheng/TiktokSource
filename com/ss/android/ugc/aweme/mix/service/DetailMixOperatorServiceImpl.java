package com.ss.android.ugc.aweme.mix.service;

import X.AbstractC1023460cdB;
import X.AbstractC554310Lhq;
import X.C1301570jrk;
import X.C1301580jrl;
import X.C554280Lhn;
import X.InterfaceC1351250l9s;
import Y.AObjectS83S0200000_28;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DetailMixOperatorServiceImpl implements IDetailMixOperatorService {
    public static volatile DetailMixOperatorServiceImpl LIZ;

    public static DetailMixOperatorServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DetailMixOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailMixOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0jrk] */
    @Override // com.ss.android.ugc.aweme.mix.service.IDetailMixOperatorService
    public final C1301570jrk LIZ(AbstractC1023460cdB abstractC1023460cdB) {
        final C1301580jrl c1301580jrl;
        if (abstractC1023460cdB instanceof C1301580jrl) {
            c1301580jrl = (C1301580jrl) abstractC1023460cdB;
        } else {
            c1301580jrl = null;
        }
        return new InterfaceC1351250l9s(c1301580jrl) { // from class: X.0jrk
            public final C1301580jrl a;
            public FragmentActivity b;

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean cannotLoadLatest() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean cannotLoadMore() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean deleteItem(String aid) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean deleteItemByUid(String str) {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final int getPageType(int i) {
                return 0;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean inOriginState() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean isHasMore() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean isLoadMoreWhileDelete() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final void unInit() {
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean isLoading() {
                MixPlaybackViewModel mixPlaybackViewModel;
                C1301580jrl c1301580jrl2 = this.a;
                if (c1301580jrl2 != null && (mixPlaybackViewModel = c1301580jrl2.a) != null) {
                    return mixPlaybackViewModel.h;
                }
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final Object getViewModel() {
                MixPlaybackViewModel mixPlaybackViewModel;
                MutableLiveData<C1301530jrg> mutableLiveData;
                C1301580jrl c1301580jrl2 = this.a;
                if (c1301580jrl2 != null && (mixPlaybackViewModel = c1301580jrl2.a) != null && (mutableLiveData = mixPlaybackViewModel.b) != null) {
                    return mutableLiveData.getValue();
                }
                return null;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean isDataEmpty() {
                MixPlaybackViewModel mixPlaybackViewModel;
                C1301530jrg value;
                ArrayList<Aweme> arrayList;
                C1301580jrl c1301580jrl2 = this.a;
                if (c1301580jrl2 == null || (mixPlaybackViewModel = c1301580jrl2.a) == null || (value = mixPlaybackViewModel.b.getValue()) == null || (arrayList = value.LIZIZ) == null) {
                    return true;
                }
                return arrayList.isEmpty();
            }

            {
                this.a = c1301580jrl;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean init(Fragment owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.b = owner.getActivity();
                if (this.a != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
                C1301580jrl c1301580jrl2;
                MixPlaybackViewModel mixPlaybackViewModel;
                MixPlaybackViewModel mixPlaybackViewModel2;
                MutableLiveData<C1301530jrg> mutableLiveData;
                C1301530jrg value;
                Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
                C1301580jrl c1301580jrl3 = this.a;
                if (c1301580jrl3 != null && (mixPlaybackViewModel2 = c1301580jrl3.a) != null && (mutableLiveData = mixPlaybackViewModel2.b) != null && (value = mutableLiveData.getValue()) != null) {
                    detailFragmentPanel.onRefreshResult(value.LIZIZ, this.a.a.f);
                }
                FragmentActivity fragmentActivity = this.b;
                if (fragmentActivity != null && (c1301580jrl2 = this.a) != null && (mixPlaybackViewModel = c1301580jrl2.a) != null) {
                    mixPlaybackViewModel.b.observe(fragmentActivity, new AObjectS83S0200000_28(mixPlaybackViewModel, detailFragmentPanel, 22));
                }
            }

            @Override // X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                C1301580jrl c1301580jrl2;
                MixPlaybackViewModel mixPlaybackViewModel;
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                if ((i != 1 && i != 4) || (c1301580jrl2 = this.a) == null || (mixPlaybackViewModel = c1301580jrl2.a) == null) {
                    return;
                }
                mixPlaybackViewModel.Zk1(0, MixPlaybackViewModel.j);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IDetailMixOperatorService
    public final C554280Lhn LIZIZ(Object obj) {
        AbstractC554310Lhq abstractC554310Lhq;
        if (!(obj instanceof CompilationFlow) || (abstractC554310Lhq = (AbstractC554310Lhq) obj) == null) {
            return null;
        }
        return new C554280Lhn(abstractC554310Lhq);
    }
}
