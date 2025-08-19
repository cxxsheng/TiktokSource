package com.ss.android.ugc.aweme.playlet.push;

import X.C1690660tzJ;
import X.C1B2G;
import X.C788130Up6;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.TcrMatchSeriesInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletCustomPushComponen extends AbsFeedComponent {
    public C1B2G j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletCustomPushComponen";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        C1B2G c1b2g = this.j;
        FragmentActivity nullableActivity = getNullableActivity();
        if (c1b2g != null && nullableActivity != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIZ(C1B2G.class, c1b2g, nullableActivity);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCustomPushComponen(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1B2G c1b2g = this.j;
        if (c1b2g != null) {
            c1b2g.a = this.h;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        C1B2G c1b2g;
        C1B2G c1b2g2;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LIZ;
        if ((i == -1 || i == 1) && (c1b2g = this.j) != null) {
            c1b2g.a = this.h;
            this.a.feedPlayerContext().LJFF();
        }
        super.handlePauseP(params);
        int i2 = params.LIZ;
        if (i2 != -1 && i2 != 1 && (c1b2g2 = this.j) != null) {
            c1b2g2.a = this.h;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Aweme currentAweme;
        TcrMatchSeriesInfo tcrMatchSeriesInfo;
        super.onPageSelected(i);
        Aweme currentAweme2 = getCurrentAweme();
        if ((currentAweme2 != null && !currentAweme2.isSeriesAweme() && (tcrMatchSeriesInfo = currentAweme2.tcrMatchSeriesInfo) != null && tcrMatchSeriesInfo.tcrMatchNativeSeries) || ((currentAweme = getCurrentAweme()) != null && currentAweme.isSeriesAweme())) {
            PlayletPushKevaUtil.LIZ().storeLong("playlet_custom_push_user_watched_last_time", System.currentTimeMillis());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        PlayletCustomPushUtil.LIZ.getClass();
        if (!PlayletCustomPushUtil.LIZIZ) {
            ActivityStack.addAppBackGroundListener(PlayletCustomPushUtil.LJ);
            PlayletCustomPushUtil.LIZIZ = true;
        }
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            c788130Up6.getClass();
            if (C788130Up6.LJFF(C1B2G.class, nullableActivity) == null) {
                C1B2G c1b2g = new C1B2G();
                c788130Up6.getClass();
                C788130Up6.LIZ(C1B2G.class, c1b2g, nullableActivity);
            }
            c788130Up6.getClass();
            this.j = (C1B2G) C788130Up6.LJFF(C1B2G.class, nullableActivity);
        }
    }
}
