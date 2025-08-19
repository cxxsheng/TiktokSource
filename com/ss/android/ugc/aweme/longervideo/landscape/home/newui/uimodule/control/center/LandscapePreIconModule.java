package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.center;

import X.C094N;
import X.C2297808sf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeMixActivityVM;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePreIconModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapePreIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapePreIconModule() {
        super(R.id.n72);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C094N(fragment) { // from class: X.094L
            public final int v;

            @Override // X.C094N
            public final int LLLILZJ() {
                return this.v;
            }

            @Override // X.C094N
            public final boolean LLLIILIL() {
                Aweme aweme;
                LandscapeFeedItem landscapeFeedItem = this.l;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                if (C1694890u68.LJFF(aweme) > 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C094N
            public final void LLLIL() {
                if (LLJZ().z4 > 0) {
                    LLJZ().E4 = 5;
                    LLJZ().Cl1(LLJZ().z4 - 1, Boolean.FALSE);
                    return;
                }
                QListDataSource qListDataSource = LLJZ().jl1().LIZJ;
                if (qListDataSource != null && qListDataSource.hasPre()) {
                    LLLIZZ();
                } else {
                    LLLJ("暂时没有更多视频了");
                }
            }

            @Override // X.C094N
            public final void LLLILZ() {
                Aweme aweme;
                LandscapeMixActivityVM landscapeMixActivityVMLLL = LLL();
                LandscapeFeedItem landscapeFeedItem = this.l;
                CompilationFlow compilationFlowAl1 = landscapeMixActivityVMLLL.al1(landscapeFeedItem);
                if (compilationFlowAl1 != null) {
                    if (landscapeFeedItem != null) {
                        aweme = landscapeFeedItem.getAweme();
                    } else {
                        aweme = null;
                    }
                    long jLJFF = C1694890u68.LJFF(aweme);
                    while (true) {
                        jLJFF--;
                        if (!compilationFlowAl1.Ql1(jLJFF)) {
                            break;
                        }
                        Aweme awemeKl1 = compilationFlowAl1.Kl1(jLJFF);
                        if (awemeKl1 != null) {
                            if (!C21629519e6.LJJJIL(awemeKl1)) {
                                LandscapeFeedItem landscapeFeedItemYk1 = LandscapeMixActivityVM.Yk1(awemeKl1, landscapeFeedItem);
                                if (landscapeFeedItemYk1 != null) {
                                    LLJZ().E4 = 2;
                                    LLJZ().Ql1(landscapeFeedItemYk1);
                                    return;
                                }
                            } else {
                                landscapeMixActivityVMLLL.c.postValue(awemeKl1);
                            }
                        }
                    }
                }
                LandscapeMixActivityVM landscapeMixActivityVMLLL2 = LLL();
                LandscapeFeedItem landscapeFeedItem2 = this.l;
                CompilationFlow compilationFlowAl12 = landscapeMixActivityVMLLL2.al1(landscapeFeedItem2);
                if (compilationFlowAl12 == null) {
                    Log.INSTANCE.d("LandscapeMixActivityVM", "loadMixPre, flow = null");
                    CompilationFlow compilationFlowZk1 = landscapeMixActivityVMLLL2.Zk1(landscapeFeedItem2);
                    if (compilationFlowZk1 != null) {
                        compilationFlowZk1.qU(null);
                    }
                } else {
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadMixPre, flow != null, cancelLast = ");
                    sb.append(true);
                    sb.append(", loadMoreUpwards");
                    log.d("LandscapeMixActivityVM", StringBuilderCache.release(sb));
                    compilationFlowAl12.al1();
                    if (compilationFlowAl12.Zk1()) {
                        compilationFlowAl12.sl1(null);
                    } else {
                        LLLJ("暂时没有更多视频了");
                        return;
                    }
                }
                LLLIZZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.v = 1;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f084425);
        int i = C2297808sf.LJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new ViewGroup.LayoutParams(i, i));
        int i2 = C2297808sf.LJII;
        duxImageView.setPadding(i2, i2, i2, i2);
        return duxImageView;
    }
}
