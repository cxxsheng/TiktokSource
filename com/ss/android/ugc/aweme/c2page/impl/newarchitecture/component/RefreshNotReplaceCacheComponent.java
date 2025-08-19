package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C03GB;
import X.C0MEN;
import X.C1231890i3M;
import X.C1B8J;
import X.C2205101BBx;
import X.C551960Le3;
import X.InterfaceC551120Lch;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class RefreshNotReplaceCacheComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 85));

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        C2FeedAbsFlow c2FeedAbsFlow = (C2FeedAbsFlow) this.b.getValue();
        Fragment fragment = LJIILIIL().getFragment();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (c2FeedAbsFlow != null) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            C2205101BBx c2205101BBx = (C2205101BBx) C1231890i3M.LIZIZ(C2205101BBx.class, fragment);
            C0MEN c0men = (C0MEN) C1231890i3M.LIZIZ(C0MEN.class, fragment);
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(fragment, 84));
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            if (c2205101BBx != null && (nextLiveData = c2205101BBx.a) != null) {
                nextLiveData.observe(fragment, new C03GB(new ALambdaS91S0400000_13(booleanRef2, booleanRef, (Ref.BooleanRef) lazy, (Lazy<? extends DoubleBallSwipeRefreshLayout>) lazy2, (Lazy<? extends ViewGroup>) 2)));
            }
            c2FeedAbsFlow.Ql1(new ALambdaS91S0400000_13(c0men, (C0MEN) booleanRef, booleanRef2, (Ref.BooleanRef) c2FeedAbsFlow, (C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet>) 3));
            c2FeedAbsFlow.Il1(new C551960Le3(new ALambdaS486S0200000_13(c0men, booleanRef, 23)));
        }
    }
}
