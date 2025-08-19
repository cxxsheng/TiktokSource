package com.bytedance.ies.ugc.aweme.learning.page.fullscreen;

import X.AnonymousClass1047;
import X.C1008830cFa;
import X.C1009230cGE;
import X.C1758560vkp;
import X.C1AHU;
import X.C1ER5;
import X.C2181121AHr;
import X.C2181151AHu;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC1659530tB6;
import X.InterfaceC933910aIk;
import Y.AContinuationS322S0200000_46;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedListOldChunkExperiment;
import com.bytedance.ies.ugc.aweme.learning.model.ExternalFlowType;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningApi;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningFetchModel;
import com.bytedance.ies.ugc.aweme.learning.model.FlowType;
import com.bytedance.ies.ugc.aweme.learning.model.PullType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedLearningExtensionsFactory implements FullFeedExtensionsFactory {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(26));

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "homepage_learn";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        return new FeedDataPresenterProvider() { // from class: com.bytedance.ies.ugc.aweme.learning.page.fullscreen.FeedLearningExtensionsFactory$getDataFetcher$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJFF(FeedItemList feedItemList) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJJIII(C1008830cFa request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJIILJJIL(FeedItemList feedItemList) {
                boolean z;
                List<Aweme> items;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processData isListEmpty=");
                if (feedItemList != null && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                sb.append(z);
                C1758560vkp.LIZ("LearnXTabExtensionsFactory", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) throws InterruptedException {
                PullType pullType;
                Intrinsics.checkNotNullParameter(request, "request");
                if (request.LIZ == 1) {
                    pullType = PullType.REFRESH;
                } else {
                    EventBusWrapper.post(new Object() { // from class: X.14Dg
                    });
                    pullType = PullType.LOAD_MORE;
                }
                FeedLearningFetchModel feedLearningFetchModel = (FeedLearningFetchModel) this.a.a.getValue();
                C1AHU c1ahu = new C1AHU(pullType, FlowType.INTERNAL, 0, null, false, ExternalFlowType.FULL_SCREEN, 0, null, false, null, 988);
                feedLearningFetchModel.getClass();
                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    return null;
                }
                if (c1ahu.LIZ == PullType.LOAD_MORE) {
                    if (feedLearningFetchModel.d.get()) {
                        C2181121AHr c2181121AHr = feedLearningFetchModel.c;
                        if (c2181121AHr.LJ) {
                            c2181121AHr.LIZLLL.await();
                        }
                        feedLearningFetchModel.d.set(false);
                        if (feedLearningFetchModel.c.LIZIZ != null) {
                            return Observable.just(feedLearningFetchModel.c.LIZIZ);
                        }
                        return feedLearningFetchModel.LJIJJ(c1ahu);
                    }
                    return feedLearningFetchModel.LJIJJ(c1ahu);
                }
                if (((Number) LearningFeedListOldChunkExperiment.LIZ.getValue()).intValue() == 1) {
                    C2181151AHu.LIZ();
                    FeedLearningApi.LIZ.getClass();
                    if (AnonymousClass1047.LIZ().fetchLearningFeedWithChunk(c1ahu.LIZJ, c1ahu.LIZIZ.getType(), c1ahu.LIZLLL, c1ahu.LJ, c1ahu.LIZ.getType(), c1ahu.LJFF.getType(), Integer.valueOf(c1ahu.LJI), c1ahu.LJII, Boolean.valueOf(c1ahu.LJIIIIZZ), c1ahu.LJIIIZ, 1).continueWith(new AContinuationS322S0200000_46(feedLearningFetchModel, c1ahu, 1)) != null) {
                        C2181121AHr c2181121AHr2 = feedLearningFetchModel.c;
                        if (c2181121AHr2.LJ) {
                            c2181121AHr2.LIZJ.await();
                        }
                        return Observable.just(feedLearningFetchModel.c.LIZ);
                    }
                    throw new RuntimeException("task can not be null");
                }
                return feedLearningFetchModel.LJIJJ(c1ahu);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJ(FeedItemList feedItemList, int i) {
                LJIILJJIL(feedItemList);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return new SkyViewProvider() { // from class: com.bytedance.ies.ugc.aweme.learning.page.fullscreen.FeedLearningExtensionsFactory$getSkyViewProvider$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final String CR() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final boolean IQ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void WR(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider, X.InterfaceC994480bsR
            public final String f1() {
                return "FullScreenFeedLearningFragment";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final String fz() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void gF(View view) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void jT() {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final boolean kJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void qN() {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void vg(View view) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void yo(View view, String str, String str2) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final Drawable KQ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void Ln(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void Gf(C1ER5 controller, View view) {
                Intrinsics.checkNotNullParameter(controller, "controller");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void II(Context context, View view) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void Ot(View view, List<? extends Aweme> data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final View ec(Context context, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void CO(Context context, String str, View view) {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new FeedMobDataContributor() { // from class: com.bytedance.ies.ugc.aweme.learning.page.fullscreen.FeedLearningExtensionsFactory$getMobDataContributor$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final String getEventType() {
                return "homepage_learn";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final int getPageType() {
                return 31;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new InterfaceC1009080cFz() { // from class: X.10Du
            @Override // X.InterfaceC1009080cFz, X.InterfaceC994470bsQ
            public final String getChannelName() {
                return "learn";
            }

            @Override // X.InterfaceC994470bsQ
            public final /* synthetic */ boolean isDarkMode() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final boolean l3() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final void s(String str, String str2) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }
}
