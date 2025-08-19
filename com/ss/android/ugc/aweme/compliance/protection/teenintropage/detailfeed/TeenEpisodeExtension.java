package com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed;

import X.C1312810k9s;
import X.InterfaceC21575019Ov;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api.TeenContentIntroApi;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenEpisodeExtension extends DetailFeedUIExtension<TeenAlbumDetailFeedParam> {
    public static final C1312810k9s Companion = new Object() { // from class: X.0k9s
    };

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.LIZ = bool;
        detailUIConfig.LIZIZ = bool;
        detailUIConfig.LIZJ = bool;
        detailUIConfig.setShowTitle(bool);
        detailUIConfig.LJII = bool;
        detailUIConfig.setEnablePullUp2Leave(bool);
        detailUIConfig.setDisableCoinPendant(true);
        Boolean bool2 = Boolean.TRUE;
        detailUIConfig.setEnableAutoPlay(bool2);
        detailUIConfig.LJIIIIZZ = bool2;
        detailUIConfig.LJIIJ = "暂时没有更多了";
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new TeenEpisodeBarUIModule(i, getDetailFeedContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public boolean interceptOnBack(InterfaceC21575019Ov resumeAfterInterception) {
        Aweme aweme;
        String aid;
        TeenAlbumInfo teenAlbumInfo;
        String albumId;
        TeenAlbumInfo teenAlbumInfo2;
        TeenAlbumStatus status;
        Integer currentEpisode;
        Intrinsics.checkNotNullParameter(resumeAfterInterception, "resumeAfterInterception");
        IFeedViewHolder currentViewHolderP = getFeedContext().getCurrentViewHolderP();
        TeenAlbumInfo teenAlbumInfoCopy = null;
        TeenAlbumStatus teenAlbumStatusCopy = null;
        if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null && (aid = aweme.getAid()) != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null && (albumId = teenAlbumInfo.getAlbumId()) != null && (teenAlbumInfo2 = aweme.teenAlbumInfo) != null && (status = teenAlbumInfo2.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
            int iIntValue = currentEpisode.intValue();
            int iCurrentPosition = getFeedContext().feedPlayerContext().currentPosition(aweme) / 1000;
            TeenAlbumInfo teenAlbumInfo3 = aweme.teenAlbumInfo;
            if (teenAlbumInfo3 != null) {
                TeenAlbumStatus status2 = teenAlbumInfo3.getStatus();
                if (status2 != null) {
                    teenAlbumStatusCopy = status2.copy(status2.currentEpisode, Integer.valueOf(iIntValue), status2.totalEpisode, Long.valueOf(iCurrentPosition), status2.playTimes);
                }
                teenAlbumInfoCopy = teenAlbumInfo3.copy(teenAlbumInfo3.albumId, teenAlbumInfo3.title, teenAlbumInfo3.coverUrlModel, teenAlbumInfo3.autoGenCover, teenAlbumInfo3.dynamicCover, teenAlbumStatusCopy, teenAlbumInfo3.orientation, teenAlbumInfo3.icon, teenAlbumInfo3.source, teenAlbumInfo3.collectStatus, teenAlbumInfo3.ipExtraInfo, teenAlbumInfo3.fakeAlbumType, teenAlbumInfo3.clipCover, teenAlbumInfo3.pageToken);
            }
            aweme.teenAlbumInfo = teenAlbumInfoCopy;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptOnBack, recordMinorAlbumProgress: album=");
            sb.append(albumId);
            sb.append(", item=");
            sb.append(aid);
            sb.append(", episode=");
            sb.append(iIntValue);
            sb.append(", progress=");
            sb.append(iCurrentPosition);
            ALog.i("TeenEpisodeExtension", StringBuilderCache.release(sb));
            TeenContentIntroApi.LIZ.recordMinorAlbumProgress(albumId, aid, iIntValue, iCurrentPosition, false, ((TeenAlbumDetailFeedParam) getFeedParam()).getFakeAlbumType()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Observer<BaseResponse>() { // from class: X.02NL
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ALog.w("TeenEpisodeExtension", "recordMinorAlbumProgress fail", e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    ALog.i("TeenEpisodeExtension", "recordMinorAlbumProgress success");
                }
            });
        }
        return super.interceptOnBack(resumeAfterInterception);
    }
}
