package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.AbstractC1362670lSI;
import Y.AObserverS238S0100000_4;
import Y.AObserverS259S0100000_29;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longvideoplus.highlights.OSeekBarHighlightNameSwitcher;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class OSeekBarHighlightTitleModule extends BaseOSeekbarUIModule {
    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d22e5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OSeekBarHighlightTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final QIPresenter LJIJ() {
        final OSeekbarConfig oSeekbarConfig = this.a;
        return new AbstractC1362670lSI(oSeekbarConfig) { // from class: X.0lSH
            public List<EpisodeHighlight> i;
            public OSeekBarHighlightNameSwitcher j;
            public final AObserverS238S0100000_4 k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(oSeekbarConfig);
                Intrinsics.checkNotNullParameter(oSeekbarConfig, "config");
                this.k = new AObserverS238S0100000_4(this, 86);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
            public final void V(OISeekbarModel oISeekbarModel) {
                List<EpisodeHighlight> mutableList;
                C2337208z1 c2337208z1T;
                NextLiveData<C2337008yz> nextLiveData;
                OSeekBarHighlightNameSwitcher oSeekBarHighlightNameSwitcher;
                Video video;
                Aweme awemeLJII;
                InterfaceC1366030lXi interfaceC1366030lXi;
                InterfaceC1366030lXi interfaceC1366030lXi2;
                List<EpisodeHighlight> listLJ;
                OISeekbarModel oISeekbarModel2 = this.a;
                List<EpisodeHighlight> list = null;
                if ((oISeekbarModel2 instanceof InterfaceC1366030lXi) && (interfaceC1366030lXi2 = (InterfaceC1366030lXi) oISeekbarModel2) != null && (listLJ = interfaceC1366030lXi2.LJ()) != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ);
                } else {
                    mutableList = null;
                }
                this.i = mutableList;
                try {
                    RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.knt).view();
                    if (recyclerView == null) {
                        oSeekBarHighlightNameSwitcher = null;
                    } else {
                        oSeekBarHighlightNameSwitcher = new OSeekBarHighlightNameSwitcher(recyclerView, T());
                        LifecycleOwner lifeCycleOwner = getQContext().lifecycleOwner();
                        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
                        oSeekBarHighlightNameSwitcher.LJFF(lifeCycleOwner, new AObserverS259S0100000_29(oSeekBarHighlightNameSwitcher, 103));
                    }
                    this.j = oSeekBarHighlightNameSwitcher;
                    if (oSeekBarHighlightNameSwitcher != null) {
                        OISeekbarModel oISeekbarModel3 = this.a;
                        if ((oISeekbarModel3 instanceof InterfaceC1366030lXi) && (interfaceC1366030lXi = (InterfaceC1366030lXi) oISeekbarModel3) != null) {
                            awemeLJII = interfaceC1366030lXi.LJII();
                        } else {
                            awemeLJII = null;
                        }
                        oSeekBarHighlightNameSwitcher.LIZJ = awemeLJII;
                    }
                    OSeekBarHighlightNameSwitcher oSeekBarHighlightNameSwitcher2 = this.j;
                    if (oSeekBarHighlightNameSwitcher2 != null) {
                        Aweme aweme = oSeekBarHighlightNameSwitcher2.LIZJ;
                        long jCoerceAtLeast = 0;
                        if (aweme != null && (video = aweme.getVideo()) != null) {
                            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(video.getDuration(), 0L);
                        }
                        oSeekBarHighlightNameSwitcher2.LIZLLL = jCoerceAtLeast;
                    }
                    OSeekBarHighlightNameSwitcher oSeekBarHighlightNameSwitcher3 = this.j;
                    if (oSeekBarHighlightNameSwitcher3 != null) {
                        List<EpisodeHighlight> list2 = this.i;
                        if (list2 != null && (!list2.isEmpty())) {
                            list = list2;
                        }
                        oSeekBarHighlightNameSwitcher3.LIZIZ(list);
                    }
                    getView().setVisibility(8);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon11.highlights.OSeekBarHighlightTitlePresenter", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                }
                List<EpisodeHighlight> list3 = this.i;
                if (list3 != null && !list3.isEmpty() && (c2337208z1T = T()) != null && (nextLiveData = c2337208z1T.a) != null) {
                    nextLiveData.observe(getQContext().lifecycleOwner(), this.k, this.h.e);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSeekBarHighlightTitleModule(ViewGroup.LayoutParams layoutParams, OSeekbarConfig config) {
        super(R.id.srb, layoutParams, config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
