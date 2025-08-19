package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1321470kNq;
import X.C1025120cfr;
import X.C1318760kJT;
import X.C1348720l5n;
import X.C1690660tzJ;
import X.C979703lY;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.aweme.fluent.FluentInject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class FeedKtAsyncPresenter extends QAsyncPresenter implements QIMust, FluentInject {
    public Aweme g;
    public String h;
    public int i;
    public C1318760kJT j;
    public VideoItemParams k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10037m;
    public boolean n;
    public boolean o;
    public boolean p;

    public void LJJIJ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LJJIJIL() {
    }

    public void LJJIJL() {
    }

    public void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LJJJJ() {
    }

    public void LJJJJI(int i) {
    }

    public void LJJJJIZL(int i) {
    }

    public void LJJJJJL(QModel qModel) {
    }

    @Override // com.bytedance.aweme.fluent.FluentInject
    public void fluentInject() {
    }

    public void mustUnbind() {
    }

    public void onHolderPauseP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void onHolderResumeP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    static {
        new Object() { // from class: X.0tZd
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZI() {
        if (this.o) {
            this.o = false;
        }
    }

    public final boolean LJJJ() {
        if (this.k != null) {
            return true;
        }
        return false;
    }

    public final boolean isVideoItemParamInitialized() {
        if (this.k != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        if (this.n) {
            LJJJJ();
            this.n = false;
        }
    }

    public final C1318760kJT LJJIL() {
        C1318760kJT c1318760kJT = this.j;
        if (c1318760kJT != null) {
            return c1318760kJT;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
        return null;
    }

    public final VideoItemParams LJJIZ() {
        VideoItemParams videoItemParams = this.k;
        if (videoItemParams != null) {
            return videoItemParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoItemParams");
        return null;
    }

    public final VideoItemParams LJJJJL() {
        if (isVideoItemParamInitialized()) {
            return LJJIZ();
        }
        return null;
    }

    public final Aweme LJJIJLIJ() {
        Aweme aweme = this.g;
        if (aweme == null) {
            return null;
        }
        if (this.f != null && C1348720l5n.LIZ) {
            VideoItemParams videoItemParamsLJJIZ = LJJIZ();
            if (videoItemParamsLJJIZ == null) {
                return null;
            }
            return videoItemParamsLJJIZ.getAweme();
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public QModel LJJIIJZLJL(QModel qModel) {
        QLiveData<VideoItemParams> qLiveData;
        if (qModel == null) {
            return null;
        }
        if (this.f != null) {
            boolean z = C1348720l5n.LIZ;
            if (C1348720l5n.LIZ) {
                return qModel;
            }
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = ((VideoItemParams) qModel).feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        if (feedItemFragmentVM == null || (qLiveData = feedItemFragmentVM.H0) == null) {
            return null;
        }
        return qLiveData.getValue();
    }

    public final void LJJIJIIJIL(QModel qModel) {
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.g = videoItemParams.getAweme();
        C1318760kJT mDataCenter = videoItemParams.mDataCenter;
        Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
        this.j = mDataCenter;
        this.i = videoItemParams.getPageType();
        this.h = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(videoItemParams.LJIJI(), "getEnterMethodValue(...)");
        this.l = videoItemParams.LJI();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        boolean z;
        if (qModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" presenter class ");
            sb.append(getClass());
            CrashlyticsWrapper.log(3, "FeedKtAsyncPresenter", StringBuilderCache.release(sb));
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        Intrinsics.checkNotNullParameter(videoItemParams, "<set-?>");
        this.k = videoItemParams;
        this.g = LJJIZ().getAweme();
        if (LJJIZ().feedItemFragment.getActivity() == null || C979703lY.LIZ(LJJIZ())) {
            return;
        }
        LJJJJJL(qModel);
        if (!this.p) {
            this.p = true;
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            if (videoItemParams.LJIILIIL() == null && videoItemParams.LJJIII() == null && !videoItemParams.isDetailPagePanelShow) {
                if (feedItemFragmentVM != null) {
                    QLiveData<Boolean> qLiveData = feedItemFragmentVM.b;
                    if (qLiveData != null && qLiveData.getValue() != null && this.f != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (feedItemFragmentVM != null) {
                        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.b;
                        if (qLiveData2 != null) {
                            C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
                            qLiveData2.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0tZX
                                @Override // X.AbstractC1321470kNq
                                public final void LIZ(Boolean bool) {
                                    if (bool.booleanValue()) {
                                        this.a.LJJIJIL();
                                    } else {
                                        this.a.LJJIJL();
                                    }
                                }
                            }, z);
                        }
                        QLiveData<Integer> qLiveData3 = feedItemFragmentVM.e;
                        if (qLiveData3 != null) {
                            C1025120cfr feedItemFragment3 = videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
                            qLiveData3.observe(feedItemFragment3, new AbstractC1321470kNq<Integer>() { // from class: X.0tZY
                                @Override // X.AbstractC1321470kNq
                                public final void LIZ(Integer num) {
                                    this.a.LJJJJIZL(num.intValue());
                                }
                            });
                        }
                        QLiveData<Integer> qLiveData4 = feedItemFragmentVM.f;
                        if (qLiveData4 != null) {
                            C1025120cfr feedItemFragment4 = videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment4, "feedItemFragment");
                            qLiveData4.observe(feedItemFragment4, new AbstractC1321470kNq<Integer>() { // from class: X.0tZZ
                                @Override // X.AbstractC1321470kNq
                                public final void LIZ(Integer num) {
                                    this.a.LJJJJI(num.intValue());
                                }
                            });
                        }
                        QLiveData<C1690660tzJ> qLiveData5 = feedItemFragmentVM.K4;
                        if (qLiveData5 != null) {
                            C1025120cfr feedItemFragment5 = videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment5, "feedItemFragment");
                            qLiveData5.observe(feedItemFragment5, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.0tZa
                                @Override // X.AbstractC1321470kNq
                                public final void LIZ(C1690660tzJ c1690660tzJ) {
                                    C1690660tzJ data = c1690660tzJ;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    this.a.onHolderResumeP(data);
                                }
                            });
                        }
                        QLiveData<C1690660tzJ> qLiveData6 = feedItemFragmentVM.L4;
                        if (qLiveData6 != null) {
                            C1025120cfr feedItemFragment6 = videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment6, "feedItemFragment");
                            qLiveData6.observe(feedItemFragment6, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.0tZb
                                @Override // X.AbstractC1321470kNq
                                public final void LIZ(C1690660tzJ c1690660tzJ) {
                                    C1690660tzJ data = c1690660tzJ;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    this.a.onHolderPauseP(data);
                                }
                            });
                        }
                    }
                }
                C1025120cfr feedItemFragment7 = LJJIZ().feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment7, "feedItemFragment");
                LJJJI(feedItemFragment7);
            } else {
                return;
            }
        }
        this.o = true;
    }

    public void mustBind(final QModel qModel, QUIManager qUIManager) {
        if (qModel != null) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            Intrinsics.checkNotNullParameter(videoItemParams, "<set-?>");
            this.k = videoItemParams;
        }
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0tZc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJIIJIL(qModel);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" asyncBind presenter class ");
            sb.append(getClass());
            CrashlyticsWrapper.log(3, "FeedKtAsyncPresenter", StringBuilderCache.release(sb));
            return;
        }
        this.n = true;
        if (!this.f10037m) {
            LJJIJ(view, qModel);
            fluentInject();
            this.f10037m = true;
        }
        LJJIJIIJIL(qModel);
        LJJJIL(view, qModel);
    }
}
