package com.ss.android.ugc.aweme.commercialize.feed.lifecycle;

import X.C1357030lJC;
import X.C13YT;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C18UZ;
import X.C20091913cg;
import X.C20141313ke;
import X.C20279914Gs;
import X.C21393118h4;
import X.C21401018iL;
import X.C501040Je7;
import X.C778540UZd;
import X.C813980Vph;
import X.InterfaceC1659530tB6;
import X.InterfaceC21401718iS;
import X.InterfaceC791210Uu4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdCommonVideoVMDisable;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdFeedPlayerDelegate implements C18UZ {
    public final IFeedViewHolder LIZ;
    public final Fragment LIZIZ;
    public final Fragment LIZJ;
    public final InterfaceC21401718iS LIZLLL;
    public final Function1<String, Unit> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public QPlayVM LJII;
    public final Lazy LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public final Lazy LJIIJ;
    public final C20141313ke LJIIJJI;
    public boolean LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public ArrayList<C21393118h4> LJJIIJ;

    public final C21401018iL LIZLLL() {
        return (C21401018iL) this.LJI.getValue();
    }

    public final AdFeedPlayerVM LJ() {
        return (AdFeedPlayerVM) this.LJFF.getValue();
    }

    @Override // X.C18UZ
    public final int LIZ() {
        C20279914Gs c20279914Gs;
        VideoItemParams videoItemParams = this.LIZ.getVideoItemParams();
        if (videoItemParams != null && (c20279914Gs = videoItemParams.mFeedAllScreenHelper) != null) {
            return c20279914Gs.LIZ;
        }
        return -1;
    }

    public final FeedPlayerContext LJFF() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.LIZ.getVideoItemParams();
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            return interfaceC1659530tB6.feedPlayerContext();
        }
        return null;
    }

    @Override // X.C18UZ
    public final int Z0() {
        C20279914Gs c20279914Gs;
        VideoItemParams videoItemParams = this.LIZ.getVideoItemParams();
        if (videoItemParams != null && (c20279914Gs = videoItemParams.mFeedAllScreenHelper) != null) {
            return c20279914Gs.LIZIZ;
        }
        return -1;
    }

    public final void LJII() {
        QPlayVM qPlayVM = this.LJII;
        if (qPlayVM == null) {
            return;
        }
        qPlayVM.c.removeObserver((Observer) this.LJIIJ.getValue());
        qPlayVM.e.removeObserver((Observer) this.LJIILIIL.getValue());
        qPlayVM.mPausePlay.removeObserver((Observer) this.LJIILJJIL.getValue());
        qPlayVM.f.removeObserver((Observer) this.LJIILL.getValue());
        qPlayVM.h.removeObserver((Observer) this.LJIILLIIL.getValue());
        qPlayVM.f10002m.removeObserver((Observer) this.LJIIZILJ.getValue());
        qPlayVM.l.removeObserver((Observer) this.LJIJ.getValue());
        qPlayVM.n.removeObserver((Observer) this.LJIJI.getValue());
        qPlayVM.q.removeObserver((Observer) this.LJIJJ.getValue());
        C813980Vph<C13YT> c813980Vph = C20091913cg.LJIJI.LJIILL;
        C20141313ke c20141313ke = this.LJIIJJI;
        if (c20141313ke != null) {
            c813980Vph.LIZIZ.remove(c20141313ke);
        } else {
            c813980Vph.getClass();
        }
        this.LJII = null;
    }

    @Override // X.C18UZ
    public final void c1(final C501040Je7 taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        LIZJ("addTimerTask");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.18iJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                Aweme aweme = this.a.LIZLLL.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, taskInfo.LIZ)) {
                    C501040Je7 c501040Je7 = taskInfo;
                    if (c501040Je7.LIZJ >= 1) {
                        this.a.LJJIIJ.add(new C21393118h4(c501040Je7));
                    }
                }
            }
        });
    }

    public static void LIZJ(String str) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AdFeedPlayerDelegate ");
            sb.append(str);
            sb.append(" in workThread");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public final boolean LIZIZ(String str) {
        String aid;
        Aweme aweme = this.LIZLLL.getAweme();
        String repostGroupId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            Aweme aweme2 = this.LIZLLL.getAweme();
            if (aweme2 != null) {
                repostGroupId = aweme2.getRepostGroupId();
            }
            if (!Intrinsics.areEqual(repostGroupId, str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.C18UZ
    public final C1674810tZk Y0(String str) {
        IPlayerManager iPlayerManagerLJIIJ;
        String sourceId;
        FeedPlayerContext feedPlayerContextLJFF = LJFF();
        if (feedPlayerContextLJFF == null || (iPlayerManagerLJIIJ = feedPlayerContextLJFF.LJIIJ()) == null) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModelLJJII = iPlayerManagerLJIIJ.LJJII();
        if (simVideoUrlModelLJJII != null) {
            sourceId = simVideoUrlModelLJJII.getSourceId();
        } else {
            sourceId = null;
        }
        if (!Intrinsics.areEqual(sourceId, str)) {
            return null;
        }
        long currentPosition = iPlayerManagerLJIIJ.getCurrentPosition();
        return new C1674810tZk(currentPosition, str, (currentPosition * 100.0f) / iPlayerManagerLJIIJ.getDuration());
    }

    @Override // X.C18UZ
    public final C778540UZd a1(String str) {
        IPlayerManager iPlayerManagerLJIIJ;
        String sourceId;
        FeedPlayerContext feedPlayerContextLJFF = LJFF();
        if (feedPlayerContextLJFF == null || (iPlayerManagerLJIIJ = feedPlayerContextLJFF.LJIIJ()) == null) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModelLJJII = iPlayerManagerLJIIJ.LJJII();
        if (simVideoUrlModelLJJII != null) {
            sourceId = simVideoUrlModelLJJII.getSourceId();
        } else {
            sourceId = null;
        }
        if (!Intrinsics.areEqual(sourceId, str)) {
            return null;
        }
        return new C778540UZd(str, iPlayerManagerLJIIJ.getWatchedDuration());
    }

    @Override // X.C18UZ
    public final C778540UZd b1(String str) {
        IPlayerManager iPlayerManagerLJIIJ;
        String sourceId;
        FeedPlayerContext feedPlayerContextLJFF = LJFF();
        if (feedPlayerContextLJFF == null || (iPlayerManagerLJIIJ = feedPlayerContextLJFF.LJIIJ()) == null) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModelLJJII = iPlayerManagerLJIIJ.LJJII();
        if (simVideoUrlModelLJJII != null) {
            sourceId = simVideoUrlModelLJJII.getSourceId();
        } else {
            sourceId = null;
        }
        if (!Intrinsics.areEqual(sourceId, str)) {
            return null;
        }
        return new C778540UZd(str, iPlayerManagerLJIIJ.getDuration());
    }

    public final void LJI(String str) {
        String aid;
        C1673830tYA<Boolean> c1673830tYA;
        if (LIZIZ(str)) {
            Aweme aweme = this.LIZLLL.getAweme();
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!this.LJIIIZ) {
                this.LJ.invoke(aid);
            }
            C1673740tY1 c1673740tY1 = (C1673740tY1) this.LJIIIIZZ.getValue();
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
                Aweme aweme2 = this.LIZLLL.getAweme();
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                LJIIIIZZ(aid2, "onRenderReady");
            }
        }
    }

    public final void LJIIIIZZ(String str, String str2) {
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        QArchLiveData<Integer> qArchLiveData;
        QArchLiveData qArchLiveData2;
        MutableLiveData<Long> mutableLiveData;
        C1673830tYA<String> c1673830tYA;
        AwemeRawAd awemeRawAdLIZIZ2;
        LIZJ("tryDispatchRenderFirstFrame");
        if (this.LJIIIZ) {
            return;
        }
        Aweme aweme = this.LIZLLL.getAweme();
        Long lValueOf = null;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ2.getCreativeId();
        } else {
            creativeId = null;
        }
        if (creativeId != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch FirstFrame event from: ");
            sb.append(str2);
            sb.append(", awemeId:");
            sb.append(str);
            sb.append(", cid:");
            sb.append(creativeId);
            AdALogHelper.LJIIIIZZ("AdFeedLifecycleDelegate", StringBuilderCache.release(sb));
        }
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme aweme2 = this.LIZLLL.getAweme();
        if (aweme2 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "AdFeedLifecycleDelegate", ComponentTraceHelper.CommonProcess.REAL_FIRST_FRAME.getProcess(), null);
        this.LJIIIZ = true;
        AdFeedPlayerVM adFeedPlayerVMLJ = LJ();
        if (adFeedPlayerVMLJ != null && (c1673830tYA = adFeedPlayerVMLJ.d) != null) {
            c1673830tYA.setValue(str);
        }
        if (FeedAdCommonVideoVMDisable.LIZ()) {
            C21401018iL c21401018iLLIZLLL = LIZLLL();
            if (c21401018iLLIZLLL != null && (mutableLiveData = c21401018iLLIZLLL.b) != null) {
                Aweme aweme3 = this.LIZLLL.getAweme();
                Intrinsics.checkNotNullExpressionValue(this.LIZ.getVideoPlayerView(), "getVideoPlayerView(...)");
                C1357030lJC.LIZ.getClass();
                mutableLiveData.setValue(Long.valueOf(C1357030lJC.LIZIZ(aweme3)));
            }
            C21401018iL c21401018iLLIZLLL2 = LIZLLL();
            if (c21401018iLLIZLLL2 != null && (qArchLiveData2 = c21401018iLLIZLLL2.c) != null) {
                C1674810tZk c1674810tZkY0 = Y0(str);
                if (c1674810tZkY0 != null) {
                    lValueOf = Long.valueOf(c1674810tZkY0.LIZJ);
                }
                qArchLiveData2.setValue(lValueOf);
            }
            C21401018iL c21401018iLLIZLLL3 = LIZLLL();
            if (c21401018iLLIZLLL3 != null && (qArchLiveData = c21401018iLLIZLLL3.a) != null) {
                qArchLiveData.setValue(1);
            }
        }
        this.LJIIL = false;
        if (this.LJJIIJ.isEmpty()) {
            return;
        }
        Iterator<C21393118h4> it = this.LJJIIJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C21393118h4 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C21393118h4 c21393118h4 = next;
            C501040Je7 c501040Je7 = c21393118h4.LIZ;
            if (!Intrinsics.areEqual(c501040Je7.LIZ, str)) {
                c21393118h4.LIZLLL = true;
            } else {
                int i = c21393118h4.LIZIZ;
                if (c21393118h4.LIZJ + i < c501040Je7.LIZJ && !c21393118h4.LIZLLL) {
                    c21393118h4.LIZIZ = i + 1;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.13ke] */
    public AdFeedPlayerDelegate(IFeedViewHolder viewHolder, Fragment feedItemFragment, Fragment feedFragment, InterfaceC21401718iS dataProvider, Function1<? super String, Unit> beforeFirstFrame) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedFragment, "feedFragment");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(beforeFirstFrame, "beforeFirstFrame");
        this.LIZ = viewHolder;
        this.LIZIZ = feedItemFragment;
        this.LIZJ = feedFragment;
        this.LIZLLL = dataProvider;
        this.LJ = beforeFirstFrame;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 217));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 216));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 220));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 230));
        this.LJIIJJI = new InterfaceC791210Uu4() { // from class: X.13ke
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                this.a.LJI(((C13YT) obj).LIZIZ);
            }
        };
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 232));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 223));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 229));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 228));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 225));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 224));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 226));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 219));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 227));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 222));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 231));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 233));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 221));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 234));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 218));
        this.LJJIIJ = new ArrayList<>();
    }
}
