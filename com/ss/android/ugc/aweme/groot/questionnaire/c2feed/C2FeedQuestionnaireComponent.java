package com.ss.android.ugc.aweme.groot.questionnaire.c2feed;

import X.C13I1;
import X.C1B63;
import X.C1B8J;
import Y.AObserverS270S0100000_40;
import Y.ASListenerS28S0100000_40;
import android.os.Bundle;
import android.view.View;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.vm.C2FeedQuestionnaireState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class C2FeedQuestionnaireComponent extends C1B8J {
    public static final Keva j = Keva.getRepo("square_feed_question");
    public static final Keva k = Keva.getRepo("hangout_feed_question");
    public boolean b;
    public long c;
    public long d = -1;
    public Aweme e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    @Override // X.C1B8J
    public final void LJIJ() {
        LJIILIIL().y31().LJIIIIZZ(new ALambdaS924S0100000_40(this, 146));
        LJIILIIL().y31().LJIIIZ(new ALambdaS924S0100000_40(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        C13I1.LIZ(LJIILIIL().getFragment()).a.observe(LJIILIIL().getFragment(), new AObserverS270S0100000_40(this, 10));
    }

    public final void LJJIIZI(Aweme aweme) {
        C2FeedQuestionnaireState c2FeedQuestionnaireState;
        this.e = aweme;
        QLiveData<C2FeedQuestionnaireState> qLiveData = C13I1.LIZ(LJIILIIL().getFragment()).b;
        if (this.e != null) {
            c2FeedQuestionnaireState = C2FeedQuestionnaireState.PENDING;
        } else {
            c2FeedQuestionnaireState = C2FeedQuestionnaireState.CONSUMED;
        }
        qLiveData.postValue(c2FeedQuestionnaireState);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053 A[PHI: r6
      0x0053: PHI (r6v6 int) = (r6v5 int), (r6v8 int) binds: [B:59:0x00f3, B:28:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00ec -> B:27:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnaireComponent.LJJIIJZLJL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.addOnScrollListener(new ASListenerS28S0100000_40(this, 5));
        }
    }
}
