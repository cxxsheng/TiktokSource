package com.ss.android.ugc.aweme.interaction.mention.strategy;

import X.C2244031Cla;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.interaction.mention.strategy.base.MentionBaseStrategy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class DefaultMentionStrategy$loadSearchDataWithRefresh$2 extends FunctionReferenceImpl implements Function1<Throwable, RecentFriendModel> {
    public DefaultMentionStrategy$loadSearchDataWithRefresh$2(Object obj) {
        super(1, obj, C2244031Cla.class, "onDefaultErrorReturn", "onDefaultErrorReturn(Ljava/lang/Throwable;)Lcom/ss/android/ugc/aweme/friends/model/RecentFriendModel;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final RecentFriendModel invoke(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((MentionBaseStrategy) this.receiver).LJFF(p0);
    }
}
