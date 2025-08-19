package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C10G3;
import X.C818150VwQ;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedAlbumTypeDescPresenter extends C818150VwQ {
    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        super.observeVM(fragment);
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0184  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r18) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedAlbumTypeDescPresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
