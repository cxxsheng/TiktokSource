package com.ss.android.ugc.aweme.longvideo;

import X.C1025120cfr;
import X.C2145808Mb;
import Y.AObjectS144S0100000_4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedLandscapePlayPauseModule;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedLandscapeSeekBarModule;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedLandscapeSelectEpisodeModule;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedMicrophoneModule;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedResolutionModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom.LongVideoFeedVerticalLandscapeModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom.LongVideoFeedVerticalSeekBarModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom.LongVideoLandscapeFeedTimeModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom.LongVideoVerticalFeedTimeModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.center.LongVideoFeedVerticalCenterModule;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class CleanModeProxyManager {
    public final Set<Class<? extends QUIModule>> LIZ = new LinkedHashSet();
    public final Set<Class<? extends QUIModule>> LIZIZ;
    public final Set<Class<? extends QUIModule>> LIZJ;
    public final Set<Class<? extends QUIModule>> LIZLLL;
    public Job LJ;
    public final AObjectS144S0100000_4 LJFF;
    public final AObjectS144S0100000_4 LJI;
    public LongVideoFeedItemFragmentVM LJII;
    public QUIManager LJIIIIZZ;
    public VideoItemParams LJIIIZ;

    public final void LIZ() {
        Job job = this.LJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CleanModeProxyManager$autoEnterCleanMode$1(this, null), 2, null);
    }

    public CleanModeProxyManager() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(LongVideoFeedVerticalSeekBarModule.class);
        linkedHashSet.add(LongVideoVerticalFeedTimeModule.class);
        linkedHashSet.add(LongVideoFeedVerticalLandscapeModule.class);
        linkedHashSet.add(LongVideoFeedVerticalCenterModule.class);
        this.LIZIZ = linkedHashSet;
        this.LIZJ = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(LongVideoFeedLandscapeSeekBarModule.class);
        linkedHashSet2.add(LongVideoLandscapeFeedTimeModule.class);
        linkedHashSet2.add(LongVideoFeedLandscapePlayPauseModule.class);
        linkedHashSet2.add(LongVideoFeedMicrophoneModule.class);
        linkedHashSet2.add(LongVideoFeedResolutionModule.class);
        linkedHashSet2.add(LongVideoFeedLandscapeSelectEpisodeModule.class);
        this.LIZLLL = linkedHashSet2;
        this.LJFF = new AObjectS144S0100000_4(this, 172);
        this.LJI = new AObjectS144S0100000_4(this, 171);
    }

    public final void LIZIZ(int i, Class cls) {
        QUIManager qUIManager;
        VideoItemParams videoItemParams;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        C1025120cfr c1025120cfr;
        if (Intrinsics.areEqual(cls, LongVideoFeedVerticalCenterModule.class)) {
            VideoItemParams videoItemParams2 = this.LJIIIZ;
            if (videoItemParams2 != null) {
                c1025120cfr = videoItemParams2.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            if (Intrinsics.areEqual(C2145808Mb.LIZ(c1025120cfr).c.getValue(), Boolean.TRUE)) {
                return;
            }
        }
        if ((!Intrinsics.areEqual(cls, LongVideoFeedLandscapeSelectEpisodeModule.class) || ((videoItemParams = this.LJIIIZ) != null && (aweme = videoItemParams.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.seqsCount > 1)) && (qUIManager = this.LJIIIIZZ) != null) {
            qUIManager.setVisibility(cls, i);
        }
    }
}
