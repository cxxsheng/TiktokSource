package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C1025120cfr;
import X.C1073000dv5;
import X.C1328480kZ9;
import X.C21607119aU;
import X.C21642619gD;
import X.InterfaceC1328530kZE;
import X.InterfaceC860503Hs;
import Y.AObserverS272S0100000_44;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.ugc.aweme.MusicCardInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes40.dex */
public final class MusicCardFeedDiggPresenter extends C21607119aU {
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 239));

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.P.getValue());
        }
    }

    @Override // X.C21607119aU, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        super.LJJIJLIJ(fragment);
        this.C = getQContext().context();
        if (fragment != null) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS272S0100000_44(this, 18));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCardLikeEvent(C21642619gD c21642619gD) {
        String str;
        ?? r3;
        MusicCardInfo musicCardInfo;
        if (c21642619gD != null && Intrinsics.areEqual(c21642619gD.LIZIZ, NetMediaType.TRACK.getServerValue())) {
            Aweme aweme = this.h;
            String str2 = c21642619gD.LIZ;
            if (C1073000dv5.LIZJ(aweme) && !TextUtils.isEmpty(str2)) {
                if (aweme != null && (musicCardInfo = aweme.musicCardInfo) != null) {
                    str = musicCardInfo.songId;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, str2)) {
                    Aweme aweme2 = this.h;
                    if (c21642619gD.LIZJ == CollectStatus.COLLECTED.getStatusValue()) {
                        r3 = 1;
                    } else {
                        r3 = 0;
                    }
                    if (aweme2.isLike() == r3) {
                        return;
                    }
                    LJJLL(r3, false, true, aweme2);
                    aweme2.setUserDigg(r3);
                    aweme2.setDiggClicked(1);
                    if (r3 != 0) {
                        RelationService.INSTANCE.feedService().LJIIL(aweme2.getAid(), "like");
                        Lazy lazy = FeedExposureStatusManager.LIZ;
                        FeedExposureStatusManager.LIZIZ(aweme2, this.i);
                    }
                    LJJLIIIJJI(r3);
                }
            }
        }
    }
}
