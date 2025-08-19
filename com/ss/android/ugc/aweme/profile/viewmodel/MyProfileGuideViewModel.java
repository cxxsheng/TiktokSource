package com.ss.android.ugc.aweme.profile.viewmodel;

import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MyProfileGuideViewModel extends JediViewModel<MyProfileGuideState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MyProfileGuideState(false, false, false, false, null, null, null, false, null, false, true, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), 0L);
    }

    public final void Zk1(Function1<? super MyProfileGuideState, MyProfileGuideState> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        setState(reducer);
    }

    public final void Yk1(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JediViewModel.subscribe$default(this, null, new ALambdaS922S0100000_38(subscriber, (Function1<? super FriendSearchHint, Unit>) 789), 1, null);
    }
}
