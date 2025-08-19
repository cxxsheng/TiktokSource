package com.ss.android.ugc.aweme.control.progressbar.presenter;

import X.C1020003s3;
import X.C1028270ckw;
import X.C1657890t8S;
import X.C1659560tB9;
import X.C1672530tW4;
import X.C1681930tlE;
import X.C21629519e6;
import X.C2299408sv;
import X.C2337008yz;
import X.C2337208z1;
import X.C509130JrA;
import X.InterfaceC1665600tKt;
import X.InterfaceC1681720tkt;
import X.RunnableC1657940t8X;
import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.control.progressbar.module.StoryProgressModule;
import com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class StoryProgressPresenter extends BaseStoryProgressPresenter {
    public long L = 300;
    public final String M = "StoryProgress";
    public boolean N = true;

    /* renamed from: O, reason: collision with root package name */
    public long f9280O;
    public final TransmitHandler P;
    public final RunnableC1657940t8X Q;
    public long R;

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public String b0() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.C818380Vwn
    public final void unBind() throws JSONException {
        super.unBind();
        StoryListProgressBar storyListProgressBar = this.f9278m;
        if (storyListProgressBar != null) {
            storyListProgressBar.setTag(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0t8X] */
    public StoryProgressPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StoryProgressPresenter_<init>_uiHandler");
        this.P = transmitHandler;
        this.Q = new Runnable() { // from class: X.0t8X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StoryProgressPresenter storyProgressPresenter = this.a;
                StoryListProgressBar storyListProgressBar = storyProgressPresenter.f9278m;
                if (storyListProgressBar != null) {
                    storyListProgressBar.LJ(0, 0.999f, storyProgressPresenter.f9280O, true);
                }
            }
        };
    }

    public final void s0() {
        InterfaceC1681720tkt interfaceC1681720tkt;
        String aid;
        C1657890t8S c1657890t8S = this.H;
        if (c1657890t8S != null) {
            interfaceC1681720tkt = c1657890t8S.a;
        } else {
            interfaceC1681720tkt = null;
        }
        if (Intrinsics.areEqual(interfaceC1681720tkt, this.K)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" on StoryProgress HolderUnSelected, reset mISeekbar aid ");
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            ALog.e("StoryProgressPtr", StringBuilderCache.release(sb));
            C1657890t8S c1657890t8S2 = this.H;
            if (c1657890t8S2 != null) {
                c1657890t8S2.Yk1(null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter
    public final void i0(C1028270ckw event) {
        Intrinsics.checkNotNullParameter(event, "event");
        o0((float) event.LIZ, 0, false);
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter
    public final void m0(boolean z) {
        super.m0(z);
        if (z) {
            QmiHandler.removeCallbacks2(this.P, this.Q);
        } else {
            this.N = true;
        }
    }

    @Subscribe
    public final void onChapterRepeatEvent(C2299408sv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            StoryListProgressBar storyListProgressBar = this.f9278m;
            if (storyListProgressBar != null) {
                storyListProgressBar.setProgressColor(CollectionsKt__CollectionsKt.mutableListOf(new Pair("#33FFFFFF", "#14FFFFFF")));
                return;
            }
            return;
        }
        StoryListProgressBar storyListProgressBar2 = this.f9278m;
        if (storyListProgressBar2 == null) {
            return;
        }
        storyListProgressBar2.setProgressColor(CollectionsKt__CollectionsKt.mutableListOf(new Pair("", "")));
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<C2337008yz> nextLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<Pair<Long, String>> qLiveData4;
        QLiveData<Pair<Float, String>> qLiveData5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData5 = feedItemFragmentVM.v2) != null) {
            qLiveData5.observe(fragment, new AObjectS170S0100000_33(this, 124));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData4 = feedItemFragmentVM2.x2) != null) {
            qLiveData4.observe(fragment, new AObjectS166S0100000_29(this, 111));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.p) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 125));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData2 = feedItemFragmentVM4.s) != null) {
            qLiveData2.observe(fragment, new AObjectS170S0100000_33(this, 126));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.e;
        if (feedItemFragmentVM5 != null && (qLiveData = feedItemFragmentVM5.b) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 86));
        }
        C1681930tlE c1681930tlE = this.r;
        if (c1681930tlE != null && (c2337208z1LIZIZ = c1681930tlE.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.a) != null) {
            nextLiveData.observe(fragment, new C509130JrA(new ALambdaS913S0100000_29(this, 290)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAwemePermissionChangedEvent(C1672530tW4 event) {
        Aweme aweme;
        StoryListProgressBar storyListProgressBar;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = event.LIZIZ;
        if (aweme2 != null && (aweme = this.videoItemParams.getAweme()) != null && C1020003s3.LIZ(aweme2.getAid(), aweme.getAid()) && !aweme2.isStory() && PrivacyPermissionService.LIZIZ.LJFF(aweme2) && (storyListProgressBar = this.f9278m) != null && storyListProgressBar.getVisibility() == 0) {
            getQContext().getUiManager().setVisibility(StoryProgressModule.class, 8);
            s0();
        }
    }

    public void r0(boolean z) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(b0());
        sb.append(" on page selected ");
        sb.append(z);
        ALog.e("StoryProgressPtr", StringBuilderCache.release(sb));
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" on StoryProgress HolderSelected, set mISeekbar aid ");
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            ALog.e("StoryProgressPtr", StringBuilderCache.release(sb2));
            C1657890t8S c1657890t8S = this.H;
            if (c1657890t8S != null) {
                c1657890t8S.Yk1(this.K);
                return;
            }
            return;
        }
        s0();
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) throws JSONException {
        StoryListProgressBar storyListProgressBar;
        String aid;
        Aweme aweme;
        Video video;
        StoryListProgressBar storyListProgressBar2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        StoryProgressBar storyProgressBar;
        Set<InterfaceC1665600tKt> customProgressDrawer;
        Aweme aweme2;
        StoryProgressBar storyProgressBar2;
        super.bind(videoItemParams);
        StoryListProgressBar storyListProgressBar3 = this.f9278m;
        if (storyListProgressBar3 != null) {
            storyListProgressBar3.LJII(1);
        }
        StoryListProgressBar storyListProgressBar4 = this.f9278m;
        if (storyListProgressBar4 != null) {
            int childCount = storyListProgressBar4.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(storyListProgressBar4, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof StoryProgressBar) && (storyProgressBar2 = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                    storyProgressBar2.f9734m = true;
                }
            }
        }
        StoryListProgressBar storyListProgressBar5 = this.f9278m;
        if (storyListProgressBar5 != null) {
            storyListProgressBar5.h0(0);
        }
        StoryListProgressBar storyListProgressBar6 = this.f9278m;
        if ((storyListProgressBar6 == null || storyListProgressBar6.getTag() == null) && (storyListProgressBar = this.f9278m) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story_progress_bar:");
            Aweme aweme3 = this.j;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            storyListProgressBar.setTag(StringBuilderCache.release(sb));
        }
        StoryListProgressBar storyListProgressBar7 = this.f9278m;
        if (storyListProgressBar7 != null && storyListProgressBar7.getChildCount() == 1) {
            StoryListProgressBar storyListProgressBar8 = this.f9278m;
            if (storyListProgressBar8 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(storyListProgressBar8, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) && (storyProgressBar = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (customProgressDrawer = storyProgressBar.getCustomProgressDrawer()) != null) {
                for (InterfaceC1665600tKt interfaceC1665600tKt : customProgressDrawer) {
                    if (interfaceC1665600tKt != null) {
                        if (videoItemParams != null) {
                            aweme2 = videoItemParams.getAweme();
                        } else {
                            aweme2 = null;
                        }
                        interfaceC1665600tKt.LIZIZ(aweme2);
                    }
                }
            }
        }
        this.L = C1659560tB9.LIZ(this.j);
        n0(videoItemParams);
        if (ChapterService.Companion.get().LIZ() != null && (storyListProgressBar2 = this.f9278m) != null) {
            storyListProgressBar2.setProgressColor(CollectionsKt__CollectionsKt.mutableListOf(new Pair("#33FFFFFF", "#14FFFFFF")));
        }
        long jCoerceAtLeast = 0;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (video = aweme.getVideo()) != null) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(video.getDuration(), 0L);
        }
        this.R = jCoerceAtLeast;
    }

    public final void q0(Pair<Float, String> pair) {
        String aid;
        int duration;
        float f;
        Music music;
        String second = pair.getSecond();
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!C1020003s3.LIZ(second, aid)) {
            String second2 = pair.getSecond();
            Aweme aweme2 = this.videoItemParams.forwardOriginAweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (!C1020003s3.LIZ(second2, aid2)) {
                return;
            }
        }
        if (this.I) {
            return;
        }
        float fFloatValue = pair.getFirst().floatValue();
        if (C21629519e6.LJJJJI(this.j)) {
            Aweme aweme3 = this.j;
            if (aweme3 != null && (music = aweme3.getMusic()) != null) {
                duration = music.getDuration();
            } else {
                duration = 0;
            }
        } else {
            duration = (int) this.R;
        }
        long j = duration;
        long j2 = this.L;
        if (j > j2 && fFloatValue != 0.0f) {
            f = ((j2 / duration) * 100) + fFloatValue;
            if (fFloatValue < 100.0f && f >= 100.0f) {
                fFloatValue = 99.9f;
                f = fFloatValue;
            }
        } else {
            f = fFloatValue;
        }
        long j3 = (long) (duration * (1 - (f / 100)));
        this.f9280O = j3;
        if (j3 <= j2) {
            this.P.postDelayed(this.Q, j2);
        }
        o0(f, 0, true);
    }
}
