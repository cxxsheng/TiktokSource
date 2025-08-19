package com.ss.android.ugc.aweme.hotsearch.base;

import X.C1330330kc8;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class AppBarStateChangeListener implements AppBarLayout.OnOffsetChangedListener {
    public State a = State.IDLE;

    /* loaded from: classes20.dex */
    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            State state = this.a;
            State state2 = State.EXPANDED;
            if (state != state2) {
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                Intrinsics.checkNotNullParameter(state2, "state");
            }
            this.a = state2;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            State state3 = this.a;
            State state4 = State.COLLAPSED;
            if (state3 != state4) {
                Intrinsics.checkNotNullParameter(state4, "state");
            }
            this.a = state4;
        } else {
            State state5 = this.a;
            State state6 = State.IDLE;
            if (state5 != state6) {
                Intrinsics.checkNotNullParameter(state6, "state");
            }
            this.a = state6;
        }
        C1330330kc8 c1330330kc8 = (C1330330kc8) this;
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        if (i == 0) {
            AbsTitleBarWidget absTitleBarWidget = c1330330kc8.b.FV().l;
            if (absTitleBarWidget != null) {
                absTitleBarWidget.setAlpha(0.0f);
            }
            ChallengeHeaderWidget challengeHeaderWidget = c1330330kc8.b.l;
            if (challengeHeaderWidget != null) {
                challengeHeaderWidget.LJJI(0.0f);
                return;
            }
            return;
        }
        float fAbs = Math.abs((i * 1.0f) / totalScrollRange);
        if (fAbs <= 0.5d) {
            return;
        }
        float f = (2 * fAbs) - 1;
        AbsTitleBarWidget absTitleBarWidget2 = c1330330kc8.b.FV().l;
        if (absTitleBarWidget2 != null) {
            absTitleBarWidget2.setAlpha(f);
        }
        ChallengeHeaderWidget challengeHeaderWidget2 = c1330330kc8.b.l;
        if (challengeHeaderWidget2 == null) {
            return;
        }
        challengeHeaderWidget2.LJJI(f);
    }
}
