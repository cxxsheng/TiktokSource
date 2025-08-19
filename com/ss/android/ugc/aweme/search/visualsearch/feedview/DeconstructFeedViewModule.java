package com.ss.android.ugc.aweme.search.visualsearch.feedview;

import X.C0YI4;
import X.C0YN2;
import X.C0Z4H;
import X.C0Z65;
import X.C0ZH2;
import X.C0ZHL;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C879440YVf;
import X.C891230Yr0;
import X.C891240Yr1;
import X.C894700Ywb;
import X.C896120Yyt;
import X.C898510Z6o;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DeconstructFeedViewModule extends GeneralCachalotFeedViewModule implements C0ZH2 {
    public C0Z4H<C898510Z6o> D;
    public View E;
    public final int F;
    public final int G;
    public Integer H;
    public final AObjectS159S0100000_21 I;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void U0(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final int tQ() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final int vL() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(15), new C894700Ywb() { // from class: X.0YrC
            @Override // X.C894700Ywb
            public final int LJII() {
                Integer maxPreloadCount = ((SearchVisualCardPreloadExperiment.Config) SearchVisualCardPreloadExperiment.LIZIZ.getValue()).getMaxPreloadCount();
                if (maxPreloadCount != null) {
                    return maxPreloadCount.intValue();
                }
                return 2;
            }
        }, new C2295541EmT("vision_general"), false, false, 50), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final Integer o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Integer.valueOf(this.F);
    }

    public DeconstructFeedViewModule(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
        this.F = -1;
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F5F5F5");
        this.I = new AObjectS159S0100000_21(this, 351);
    }

    public final void b1(int i) {
        Integer num = this.H;
        if (num == null || num.intValue() != i) {
            this.H = Integer.valueOf(i);
            View view = this.E;
            if (view != null) {
                view.setBackgroundColor(i);
            }
        }
    }

    @Override // X.C0ZH2
    public final void q(C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        C891240Yr1.LIZIZ(savedState, "search_feed_model", K0());
        C891240Yr1.LIZIZ(savedState, "background_color", this.H);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        GeneralFeedContainerCore generalFeedContainerCore;
        GeneralFeedContainerCore generalFeedContainerCore2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z65 c0z65 = this.f;
        Object obj = null;
        if ((c0z65 instanceof GeneralFeedContainerCore) && (generalFeedContainerCore2 = (GeneralFeedContainerCore) c0z65) != null) {
            CachalotContext cachalotContext = generalFeedContainerCore2.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LIZJ("CACHALOT_AUTOPLAY_MODULE", new C879440YVf());
            }
        }
        C0Z65 c0z652 = this.f;
        if ((c0z652 instanceof GeneralFeedContainerCore) && (generalFeedContainerCore = (GeneralFeedContainerCore) c0z652) != null) {
            CachalotContext cachalotContext2 = generalFeedContainerCore.k;
            Intrinsics.checkNotNull(cachalotContext2);
            if (cachalotContext2 != null) {
                cachalotContext2.LIZJ("CACHALOT_JUMP_DETAIL", new C0YI4() { // from class: X.0YI1
                    @Override // X.C0YI4
                    public final FeedStructModel LJIJI(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        return null;
                    }

                    @Override // X.C0YI4
                    public final C0YI3 LJIJJ(C898510Z6o data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        return null;
                    }
                });
            }
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.D = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 352));
        }
    }

    @Override // X.C0ZH2
    public final void LLLZIIL(C891240Yr1 savedState) {
        Integer num;
        Fragment fragment;
        View view;
        C898510Z6o c898510Z6o;
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Object objLIZ = savedState.LIZ("search_feed_model");
        if ((objLIZ instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) objLIZ) != null) {
            T0(c898510Z6o, null);
        }
        Object objLIZ2 = savedState.LIZ("background_color");
        if ((objLIZ2 instanceof Integer) && (num = (Integer) objLIZ2) != null) {
            final int iIntValue = num.intValue();
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (view = fragment.getView()) != null) {
                C0YN2.LJIIIIZZ(view, new Runnable() { // from class: X.0YVg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b1(iIntValue);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        C896120Yyt c896120YytLIZ;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w6d);
        b1(this.F);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (c896120YytLIZ = C891230Yr0.LIZ(fragment)) != null && (nextLiveData = c896120YytLIZ.a) != null) {
            nextLiveData.observe(fragment, this.I);
        }
    }
}
