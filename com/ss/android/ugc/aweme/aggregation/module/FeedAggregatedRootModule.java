package com.ss.android.ugc.aweme.aggregation.module;

import X.C1655040t3r;
import X.C818380Vwn;
import X.InterfaceC1384330m1E;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAggregatedRootModule extends QUIModule {
    public final Function0<InterfaceC1384330m1E> a;
    public final FeedAggregatedPlayerView b;
    public final QGroupPresenter2 c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAggregatedRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof VideoItemParams) || !((VideoItemParams) qModel).LJJJLL()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setId(R.id._9q_res_0x7f0a05e9);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.aggregation.module.FeedAggregatedRootModule.onCreateView()");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedAggregatedRootModule(View rootView, VideoViewHolderProducerParams params, Function0<? extends InterfaceC1384330m1E> ability) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.a = ability;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._9o_res_0x7f0a05e7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = new FeedAggregatedPlayerView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, params, this.a);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        this.c = qGroupPresenter2;
        qGroupPresenter2.add(new C1655040t3r(rootView));
        qGroupPresenter2.add(new C818380Vwn() { // from class: X.0t21

            /* renamed from: m, reason: collision with root package name */
            public final C1656350t5y f3545m = new InterfaceC1656340t5x() { // from class: X.0t5y
                /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
                @Override // X.InterfaceC1656340t5x
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LJJJJ(kotlin.Triple<java.lang.String, java.lang.String, java.lang.Float> r11) {
                    /*
                        r10 = this;
                        com.ss.android.ugc.aweme.feed.service.IVideoSpeedService r0 = com.ss.android.ugc.aweme.feed.service.VideoSpeedService.LJIIL()
                        X.0Udx r3 = r0.LIZLLL()
                        X.0t21 r0 = r10.LIZ
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.j
                        r9 = 0
                        r1 = 1
                        if (r0 == 0) goto La1
                        boolean r0 = r0.isStory()
                        if (r0 != r1) goto La1
                        r8 = 1
                    L17:
                        X.0t21 r0 = r10.LIZ
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        if (r0 == 0) goto L9a
                        com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LJJJJI()
                        if (r11 == 0) goto L29
                        java.lang.Object r1 = r11.getFirst()
                        if (r1 != 0) goto L35
                    L29:
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LIZJ
                        if (r0 == 0) goto L33
                        java.lang.String r1 = r0.getAid()
                        if (r1 != 0) goto L35
                    L33:
                        java.lang.String r1 = ""
                    L35:
                        java.util.List r0 = X.C0LPM.LIZ(r2)
                        boolean r0 = r0.contains(r1)
                        if (r0 != 0) goto L9f
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LIZJ
                        if (r0 == 0) goto L9d
                        java.lang.String r1 = r0.getStoryWrappedAwemeId()
                    L47:
                        java.lang.String r0 = r2.getAid()
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 != 0) goto L9f
                        r7 = 0
                    L52:
                        X.0t21 r0 = r10.LIZ
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r0.videoItemParams
                        java.lang.String r0 = "access$getVideoItemParams$p$s519719500(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        java.lang.String r6 = r1.getEventType()
                        com.ss.android.ugc.aweme.feed.service.IVideoSpeedService r0 = com.ss.android.ugc.aweme.feed.service.VideoSpeedService.LJIIL()
                        X.0Udx r5 = r0.LIZLLL()
                        java.lang.String r0 = r5.LIZ
                        if (r0 != 0) goto L9b
                        long r3 = java.lang.System.currentTimeMillis()
                        long r0 = r5.LIZIZ
                        long r3 = r3 - r0
                        r1 = 2000(0x7d0, double:9.88E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 >= 0) goto L9b
                        r1 = 1
                    L79:
                        if (r11 == 0) goto L81
                        java.lang.Object r0 = r11.getSecond()
                        if (r0 != 0) goto L83
                    L81:
                        java.lang.String r0 = r5.LIZ
                    L83:
                        if (r6 == 0) goto L9a
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                        if (r0 == 0) goto L9a
                        java.lang.String r0 = r5.LIZ
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                        if (r0 != 0) goto L95
                        if (r1 == 0) goto L9a
                    L95:
                        if (r7 == 0) goto L9a
                        if (r8 == 0) goto L9a
                        r9 = 1
                    L9a:
                        return r9
                    L9b:
                        r1 = 0
                        goto L79
                    L9d:
                        r1 = 0
                        goto L47
                    L9f:
                        r7 = 1
                        goto L52
                    La1:
                        r8 = 0
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1656350t5y.LJJJJ(kotlin.Triple):boolean");
                }
            };

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                C1025120cfr c1025120cfr;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                    C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1656340t5x.class, this.f3545m);
                }
            }
        });
    }
}
