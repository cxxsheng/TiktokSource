package com.ss.android.ugc.aweme.profile.viewmodel;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public final /* synthetic */ class FollowViewModel$removeHtsFollower$1$2$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public FollowViewModel$removeHtsFollower$1$2$4(Object obj) {
        super(1, obj, User.class, "setFollowerCount", "setFollowerCount(I)V", 0);
    }

    public final void invoke(int i) {
        ((User) this.receiver).setFollowerCount(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
