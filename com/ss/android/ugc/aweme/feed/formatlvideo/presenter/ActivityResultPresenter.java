package com.ss.android.ugc.aweme.feed.formatlvideo.presenter;

import X.C1348700l5l;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public final class ActivityResultPresenter extends C1348700l5l {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 236));

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) this.u.getValue()).f.observe(fragment, new AObserverS238S0100000_4(this, 34));
        ((FeedItemFragmentVM) this.u.getValue()).b.observe(fragment, new AObserverS238S0100000_4(this, 35));
    }
}
