package com.ss.android.ugc.aweme.o.oseekbar.uimodule;

import X.AbstractC1362670lSI;
import Y.AObjectS144S0100000_4;
import android.util.TypedValue;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.ChapterConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.chapter.ChapterNameSwitcher;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class ChapterUIModule extends BaseOSeekbarUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ChapterUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final QIPresenter LJIJ() {
        final OSeekbarConfig oSeekbarConfig = this.a;
        return new AbstractC1362670lSI(oSeekbarConfig) { // from class: X.0lXb
            public ChapterConfig i;
            public List<? extends ChapterInfo> j;
            public RecyclerView k;
            public final AObjectS144S0100000_4 l;

            @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                NextLiveData<C2337008yz> nextLiveData;
                super.onUnBind();
                C2337208z1 c2337208z1T = T();
                if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
                    nextLiveData.removeObserver(this.l);
                }
                this.j = null;
                this.i = null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(oSeekbarConfig);
                Intrinsics.checkNotNullParameter(oSeekbarConfig, "config");
                this.l = new AObjectS144S0100000_4(this, 252);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
            public final void V(OISeekbarModel oISeekbarModel) {
                List<ChapterInfo> listLJIIIIZZ;
                C2337208z1 c2337208z1T;
                NextLiveData<C2337008yz> nextLiveData;
                NextLiveData<C1365970lXc> nextLiveData2;
                InterfaceC1366030lXi interfaceC1366030lXi;
                getView().setVisibility(8);
                if (oISeekbarModel != null && oISeekbarModel.LJFF()) {
                    this.i = this.h.getChapterConfig();
                    OISeekbarModel oISeekbarModel2 = this.a;
                    List<? extends ChapterInfo> list = null;
                    if ((oISeekbarModel2 instanceof InterfaceC1366030lXi) && (interfaceC1366030lXi = (InterfaceC1366030lXi) oISeekbarModel2) != null) {
                        listLJIIIIZZ = interfaceC1366030lXi.LJIIIIZZ();
                    } else {
                        listLJIIIIZZ = null;
                    }
                    this.j = C0Y6P.LIZ(listLJIIIIZZ);
                    try {
                        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.sq7).view();
                        this.k = recyclerView;
                        if (recyclerView != null) {
                            FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
                            if (feedFontModeLIZIZ == FeedFontMode.SCALE_115) {
                                ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), recyclerView);
                            } else if (feedFontModeLIZIZ == FeedFontMode.SCALE_130) {
                                ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), recyclerView);
                            }
                        }
                        RecyclerView recyclerView2 = this.k;
                        if (recyclerView2 != null) {
                            ChapterNameSwitcher chapterNameSwitcher = new ChapterNameSwitcher(recyclerView2, getQContext(), this.i, T());
                            List<? extends ChapterInfo> list2 = this.j;
                            if (list2 != null && (!((ArrayList) list2).isEmpty())) {
                                list = list2;
                            }
                            chapterNameSwitcher.LIZJ = list;
                            RecyclerView.Adapter adapter = chapterNameSwitcher.LIZ.getAdapter();
                            if (adapter != null) {
                                adapter.notifyDataSetChanged();
                            }
                            C2337208z1 c2337208z1 = chapterNameSwitcher.LIZIZ;
                            if (c2337208z1 != null && (nextLiveData2 = c2337208z1.b) != null) {
                                C1365970lXc c1365970lXc = new C1365970lXc();
                                if (list != null && (!list.isEmpty())) {
                                    c1365970lXc.LIZ = 0;
                                    c1365970lXc.LIZIZ = 0;
                                } else {
                                    c1365970lXc.LIZ = -1;
                                    c1365970lXc.LIZIZ = -1;
                                }
                                nextLiveData2.setValue(c1365970lXc);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ose.pre.cha52", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    List<? extends ChapterInfo> list3 = this.j;
                    if (list3 != null && !((ArrayList) list3).isEmpty() && (c2337208z1T = T()) != null && (nextLiveData = c2337208z1T.a) != null) {
                        nextLiveData.observe(getQContext().lifecycleOwner(), this.l, this.h.e);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final int LJIIZILJ() {
        this.a.getChapterConfig();
        return R.layout.__res_0x7f0d2768;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterUIModule(OSeekbarConfig config) {
        super(R.id.sq6, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
