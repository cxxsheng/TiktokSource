package com.ss.android.ugc.aweme.profile.viewmodel;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public final /* synthetic */ class FollowViewModel$removeHtsFollower$1$2$3 extends FunctionReferenceImpl implements Function0<Integer> {
    public FollowViewModel$removeHtsFollower$1$2$3(Object obj) {
        super(0, obj, User.class, "getFollowerCount", "getFollowerCount()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(((User) this.receiver).getFollowerCount());
    }
}
