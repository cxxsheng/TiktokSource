package com.ss.android.ugc.aweme.playlet.feed.bottom;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.feed.bottom.FeedBottomSeriesPresenter;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class FeedBottomSeriesPresenter extends VideoBottomFeedPresenter {
    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    public final void LJJIJL() {
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0kNa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = this.a.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomSeriesPresenter feedBottomSeriesPresenter = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0kNb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String eventType;
                            String aid;
                            FeedBottomSeriesPresenter feedBottomSeriesPresenter2 = feedBottomSeriesPresenter;
                            feedBottomSeriesPresenter2.getClass();
                            Aweme aweme = feedBottomSeriesPresenter2.g;
                            VideoItemParams videoItemParams = feedBottomSeriesPresenter2.i;
                            Long l = null;
                            if (videoItemParams != null) {
                                eventType = videoItemParams.getEventType();
                            } else {
                                eventType = null;
                            }
                            C1695090u6S.LJ(eventType, aweme, null);
                            FeedBottomSeriesPresenter feedBottomSeriesPresenter3 = feedBottomSeriesPresenter;
                            feedBottomSeriesPresenter3.getClass();
                            BottomBarName bottomBarName = BottomBarName.PLAYLET;
                            if (!TextUtils.isEmpty(bottomBarName.getNameValue())) {
                                String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) feedBottomSeriesPresenter3.getQuery().LJIIJ(R.id.z0q).LJJIJIL());
                                String strLJJIIZ = C16EO.LJJIIZ(0, feedBottomSeriesPresenter3.g);
                                String str = "";
                                if (strLJJIIZ == null) {
                                    strLJJIIZ = "";
                                }
                                String str2 = feedBottomSeriesPresenter3.h;
                                if (str2 != null) {
                                    str = str2;
                                }
                                String nameValue = bottomBarName.getNameValue();
                                Aweme aweme2 = feedBottomSeriesPresenter3.g;
                                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                    aid = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                Aweme aweme3 = feedBottomSeriesPresenter3.g;
                                if (aweme3 != null) {
                                    l = aweme3.authorUserId;
                                }
                                C1320800kMl.LJ(str, nameValue, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, new ALambdaS912S0100000_28(feedBottomSeriesPresenter3, 320));
                            }
                        }
                    });
                }
            }
        });
    }

    public final void LJJIL(EventMapBuilder eventMapBuilder) {
        String str = this.h;
        if (str != null) {
            MobTracker mobTracker = MobTracker.INSTANCE;
            Aweme aweme = this.g;
            mobTracker.getClass();
            Map mapLJII = MobTracker.LJII(aweme, str, true);
            if (mapLJII != null) {
                for (Map.Entry entry : mapLJII.entrySet()) {
                    eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(com.ss.android.ugc.aweme.kiwi.model.QModel r12) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedBottomSeriesPresenter.LJJIJIL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
