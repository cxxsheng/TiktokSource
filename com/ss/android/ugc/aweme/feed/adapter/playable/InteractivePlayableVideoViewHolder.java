package com.ss.android.ugc.aweme.feed.adapter.playable;

import X.C09EF;
import X.C1025120cfr;
import X.C13S7;
import X.C14HE;
import X.C1653660t1d;
import X.C1653670t1e;
import X.C1654030t2E;
import X.C1690660tzJ;
import X.C19IT;
import X.C920003bv;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class InteractivePlayableVideoViewHolder extends VideoViewHolder {
    public static final C1653660t1d u4 = new C1653660t1d();
    public static final C1653660t1d v4 = new C1653660t1d();
    public FrameLayout k4;
    public FrameLayout l4;
    public QUIManager m4;
    public QUIModule n4;
    public boolean o4;
    public final Lazy p4;
    public Aweme q4;
    public final AObjectS170S0100000_33 r4;
    public final AObjectS170S0100000_33 s4;
    public final AObjectS170S0100000_33 t4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.q4;
    }

    public final C1654030t2E LJLJI() {
        return (C1654030t2E) this.p4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        LJLJI().d.setValue(Boolean.FALSE);
        getVideoItemParams().mIsCoverEnabled = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        FrameLayout frameLayout;
        super.LJJIZ();
        FrameLayout frameLayout2 = this.C;
        FrameLayout frameLayout3 = null;
        if (frameLayout2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.l4u);
        } else {
            frameLayout = null;
        }
        this.k4 = frameLayout;
        FrameLayout frameLayout4 = this.C;
        if (frameLayout4 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.l4v);
        }
        this.l4 = frameLayout3;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        QUIManager qUIManager;
        super.LJLIL();
        if (C1654030t2E.g) {
            return;
        }
        QUIModule qUIModule = this.n4;
        if (qUIModule != null && (qUIManager = this.m4) != null) {
            qUIManager.unbind(qUIModule.getClass());
        }
        FrameLayout frameLayout = this.k4;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.o4 = false;
        this.H0.p.removeObserver(this.r4);
        this.H0.k.removeObserver(this.s4);
        this.H0.p1.removeObserver(this.t4);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        super.handlePauseP(c1690660tzJ);
        NextLiveData<Pair<Boolean, Integer>> nextLiveData = LJLJI().e;
        Boolean bool = Boolean.FALSE;
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        nextLiveData.setValue(TuplesKt.to(bool, numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        super.handleResumeP(c1690660tzJ);
        NextLiveData<Pair<Boolean, Integer>> nextLiveData = LJLJI().e;
        Boolean bool = Boolean.TRUE;
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        nextLiveData.setValue(TuplesKt.to(bool, numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        LJLJI().d.setValue(Boolean.TRUE);
        C1654030t2E.g = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractivePlayableVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.p4 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 275));
        this.r4 = new AObjectS170S0100000_33(this, 152);
        this.s4 = new AObjectS170S0100000_33(this, 153);
        this.t4 = new AObjectS170S0100000_33(this, 154);
    }

    @JvmStatic
    public static final boolean LJLJJLL(Aweme aweme) {
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        if (!C1653670t1e.LIZ(aweme) || ((author != null && !author.isAdFake()) || (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.pricingType == 2))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        boolean z;
        String operatorClzName;
        Aweme forwardItem = aweme;
        this.q4 = forwardItem;
        View viewRootView = null;
        if (C09EF.LIZIZ(this.eventType) && forwardItem != null && forwardItem.isForwardAweme()) {
            FeedParam feedParamLJ = this.U.LJ();
            if (feedParamLJ != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                forwardItem = forwardItem != null ? forwardItem.getForwardItem() : null;
            }
        }
        super.bind(forwardItem);
        if (!this.o4 && !C1654030t2E.g) {
            this.o4 = true;
            if (this.m4 == null) {
                this.m4 = new QUIManager();
            }
            if (this.n4 == null) {
                this.n4 = InteractivePlayableServiceImpl.LJI().LJFF();
            }
            QUIModule qUIModule = this.n4;
            if (qUIModule != null) {
                QUIManager qUIManager = this.m4;
                if (qUIManager != null) {
                    Context mContext = this.I;
                    Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                    qUIManager.init(qUIModule, mContext, true);
                }
                FrameLayout frameLayout = this.k4;
                if (frameLayout != null) {
                    if (frameLayout.getChildCount() > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                    }
                    QUIManager qUIManager2 = this.m4;
                    if (qUIManager2 != null) {
                        viewRootView = qUIManager2.rootView();
                    }
                    frameLayout.addView(viewRootView);
                }
                QUIManager qUIManager3 = this.m4;
                if (qUIManager3 != null) {
                    Class<?> cls = qUIModule.getClass();
                    Fragment fragment = getVideoItemParams().fragment;
                    Aweme aweme2 = getVideoItemParams().getAweme();
                    int i = C14HE.LJIIL;
                    boolean z2 = C920003bv.LIZ.LJIIIIZZ;
                    if (C14HE.LJIIJJI() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qUIManager3.bind(cls, new C19IT(fragment, aweme2, z2, z, new ALambdaS917S0100000_33(this, 249), new ALambdaS917S0100000_33(this, 250), (InteractivePlayableVideoViewHolder$getInteractivePlayableModel$3) new Function2<Aweme, Long, Unit>() { // from class: com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder$getInteractivePlayableModel$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Aweme aweme3, Long l) {
                            Aweme aweme4 = aweme3;
                            long jLongValue = l.longValue();
                            Intrinsics.checkNotNullParameter(aweme4, "aweme");
                            C13S7.LJIIJ(jLongValue, aweme4);
                            return Unit.INSTANCE;
                        }
                    }, new ALambdaS910S0100000_26(this, 115), new ALambdaS959S0100000_22(this, 31), this.l4, new ALambdaS963S0100000_26(this, 9)));
                }
            }
            QLiveData<String> qLiveData = this.H0.p;
            C1025120cfr mFeedItemFragment = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment, "mFeedItemFragment");
            qLiveData.observe(mFeedItemFragment, this.r4);
            QLiveData<String> qLiveData2 = this.H0.k;
            C1025120cfr mFeedItemFragment2 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment2, "mFeedItemFragment");
            qLiveData2.observe(mFeedItemFragment2, this.s4);
            QLiveData<PlayerEvent> qLiveData3 = this.H0.p1;
            C1025120cfr mFeedItemFragment3 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment3, "mFeedItemFragment");
            qLiveData3.observe(mFeedItemFragment3, this.t4);
        }
    }
}
