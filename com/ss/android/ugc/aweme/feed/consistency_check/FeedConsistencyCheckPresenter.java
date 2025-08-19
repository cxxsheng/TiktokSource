package com.ss.android.ugc.aweme.feed.consistency_check;

import X.C1025120cfr;
import X.C1666620tMX;
import X.C1672070tVK;
import X.C1672100tVN;
import X.C1672140tVR;
import X.C513850Jym;
import X.InterfaceC1672090tVM;
import Y.AObserverS263S0100000_33;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedConsistencyCheckPresenter extends FeedKtAsyncPresenter {
    public volatile boolean q;
    public volatile boolean r;
    public boolean s;
    public Aweme v;
    public String w;
    public VideoItemParams x;

    /* renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArraySet<InterfaceC1672090tVM> f9828t = new CopyOnWriteArraySet<>();
    public final C1672100tVN u = new C1672100tVN();
    public final C1672070tVK y = new QIManagerBindListener() { // from class: X.0tVK
        @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
        public final void onBindInnerFinish() {
            final String aid;
            Aweme awemeLJJIJLIJ = this.LIZ.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
            final FeedConsistencyCheckPresenter feedConsistencyCheckPresenter = this.LIZ;
            handlerLIZIZ.post(new Runnable() { // from class: X.0tVJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid2;
                    Aweme awemeLJJIJLIJ2 = feedConsistencyCheckPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        aid2 = awemeLJJIJLIJ2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (!Intrinsics.areEqual(aid2, aid)) {
                        return;
                    }
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final FeedConsistencyCheckPresenter feedConsistencyCheckPresenter2 = feedConsistencyCheckPresenter;
                    final String str = aid;
                    handlerMain.post(new Runnable() { // from class: X.0tVL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String aid3;
                            Aweme awemeLJJIJLIJ3 = feedConsistencyCheckPresenter2.LJJIJLIJ();
                            if (awemeLJJIJLIJ3 != null) {
                                aid3 = awemeLJJIJLIJ3.getAid();
                            } else {
                                aid3 = null;
                            }
                            if (!Intrinsics.areEqual(aid3, str)) {
                                return;
                            }
                            feedConsistencyCheckPresenter2.LJJJLIIL();
                        }
                    });
                }
            });
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        if (((Boolean) FeedConsistencyCheckUnselectedExp.LIZ.getValue()).booleanValue()) {
            LJJJJLL(this.v, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        this.q = false;
        C1672100tVN c1672100tVN = this.u;
        String str = c1672100tVN.LIZ;
        if (Intrinsics.areEqual(str, str)) {
            c1672100tVN.LIZIZ.set(0);
        }
        this.f9828t.clear();
        this.x = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Aweme aweme;
        SimVideoUrlModel simVideoUrlModelLJJIII;
        IFeedViewHolder currentViewHolderP = LJJIZ().mFeedContext.getCurrentViewHolderP();
        String sourceId = null;
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        this.v = aweme;
        ISimPlayer.IVideoInfoProvider videoInfoProvider = LJJIZ().mFeedContext.feedPlayerContext().LJIIJJI().getVideoInfoProvider();
        if (videoInfoProvider != null && (simVideoUrlModelLJJIII = videoInfoProvider.LJJIII()) != null) {
            sourceId = simVideoUrlModelLJJIII.getSourceId();
        }
        this.w = sourceId;
        LJJJLIIL();
    }

    public final void LJJJLIIL() {
        String aid;
        int iIncrementAndGet;
        int i;
        C1672100tVN c1672100tVN = this.u;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Aweme aweme = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        c1672100tVN.getClass();
        if (!Intrinsics.areEqual(aid, c1672100tVN.LIZ)) {
            iIncrementAndGet = 0;
        } else {
            iIncrementAndGet = c1672100tVN.LIZIZ.incrementAndGet();
        }
        if (this.q) {
            if (this.f != null) {
                i = 3;
            } else {
                i = 2;
            }
            if (iIncrementAndGet >= i) {
                IFeedViewHolder currentViewHolderP = LJJIZ().mFeedContext.getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    aweme = currentViewHolderP.getAweme();
                }
                LJJJJLL(aweme, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData = (QLiveData) feedItemFragmentVM.Y6.getValue()) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 101));
        }
        if (this.f != null) {
            if (feedItemFragmentVM != null) {
                C1672140tVR<String> c1672140tVR = feedItemFragmentVM.a7;
                if (c1672140tVR != null) {
                    c1672140tVR.observe(fragment, new C513850Jym(new ALambdaS917S0100000_33(this, 262)));
                }
            } else {
                return;
            }
        } else if (feedItemFragmentVM == null) {
            return;
        }
        MutableLiveData<Boolean> mutableLiveDataYk1 = feedItemFragmentVM.Yk1();
        if (mutableLiveDataYk1 != null) {
            mutableLiveDataYk1.observe(fragment, new C513850Jym(new ALambdaS917S0100000_33(this, 263)));
        }
        QArchLiveData<Boolean> qArchLiveData = feedItemFragmentVM.C3;
        if (qArchLiveData != null) {
            qArchLiveData.observe(fragment, new C513850Jym(new ALambdaS917S0100000_33(this, 264)));
        }
    }

    public final boolean LJJJJLI(InterfaceC1672090tVM interfaceC1672090tVM, boolean z) {
        Fragment fragment;
        C1025120cfr c1025120cfr;
        if (!interfaceC1672090tVM.isAvailable() || (fragment = LJJIZ().fragment) == null || !fragment.isAdded() || (c1025120cfr = LJJIZ().feedItemFragment) == null || !c1025120cfr.isAdded() || !this.q) {
            return false;
        }
        if (!z && !this.r) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        super.mustBind(qModel, qUIManager);
        this.q = true;
        C1672100tVN c1672100tVN = this.u;
        String aid = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        }
        c1672100tVN.LIZ = aid;
        if (!this.s) {
            this.s = true;
            if (qUIManager != null) {
                qUIManager.addBindFinishListener(this.y);
            }
        }
    }

    public final void LJJJJLL(Aweme aweme, boolean z) {
        String aid;
        String aid2;
        String aid3;
        String aid4;
        String aid5 = null;
        if (!z) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                IFeedDataContext iFeedDataContextFeedDataContext = LJJIZ().mFeedContext.feedDataContext();
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    aid3 = awemeLJJIJLIJ2.getAid();
                } else {
                    aid3 = null;
                }
                int awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid3);
                IFeedDataContext iFeedDataContextFeedDataContext2 = LJJIZ().mFeedContext.feedDataContext();
                if (aweme != null) {
                    aid4 = aweme.getAid();
                } else {
                    aid4 = null;
                }
                if (Math.abs(awemePosition - iFeedDataContextFeedDataContext2.getAwemePosition(aid4)) <= 1) {
                    return;
                }
            }
        }
        String str = this.w;
        if (aweme != null) {
            aid5 = aweme.getAid();
        }
        if (!Intrinsics.areEqual(str, aid5)) {
            Exception exc = new Exception("ConsistencyCheckSafeData");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("holder data ");
            String strRelease = "";
            if (aweme != null) {
                User author = aweme.getAuthor();
                if (author == null) {
                    strRelease = String.valueOf(aweme.getAid());
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(aweme.getAid());
                    sb2.append('|');
                    sb2.append(UserNameUtils.LIZIZ(author, ""));
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            sb.append(strRelease);
            sb.append(" != playerId ");
            sb.append(this.w);
            EnsureManager.ensureNotReachHere(exc, StringBuilderCache.release(sb));
            return;
        }
        Iterator<InterfaceC1672090tVM> it = this.f9828t.iterator();
        while (it.hasNext()) {
            InterfaceC1672090tVM next = it.next();
            Intrinsics.checkNotNull(next);
            LJJJJZ(next, aweme, z);
        }
    }

    public final void LJJJJZ(final InterfaceC1672090tVM interfaceC1672090tVM, final Aweme aweme, final boolean z) {
        if (!LJJJJLI(interfaceC1672090tVM, z)) {
            return;
        }
        final String eventType = LJJIZ().getEventType();
        getQuery().LJJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckPresenter$consistencyCheckInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00cc  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckPresenter$consistencyCheckInternal$1.invoke():java.lang.Object");
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckPresenter$consistencyCheckInternal$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Aweme, VideoItemParams> {
                public AnonymousClass1(Object obj) {
                    super(1, obj, FeedConsistencyCheckPresenter.class, "safeModelProducer", "safeModelProducer(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final VideoItemParams invoke(Aweme p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    FeedConsistencyCheckPresenter feedConsistencyCheckPresenter = (FeedConsistencyCheckPresenter) this.receiver;
                    VideoItemParams videoItemParams = feedConsistencyCheckPresenter.x;
                    if (videoItemParams != null && Intrinsics.areEqual(videoItemParams.getAweme().getAid(), p0.getAid())) {
                        return videoItemParams;
                    }
                    VideoItemParams videoItemParamsLIZ = C1666620tMX.LIZ(feedConsistencyCheckPresenter.LJJIZ());
                    if (videoItemParamsLIZ == null) {
                        videoItemParamsLIZ = feedConsistencyCheckPresenter.LJJIZ();
                    }
                    videoItemParamsLIZ.LJJLIIIJJI(p0);
                    feedConsistencyCheckPresenter.x = videoItemParamsLIZ;
                    return videoItemParamsLIZ;
                }
            }
        });
    }
}
