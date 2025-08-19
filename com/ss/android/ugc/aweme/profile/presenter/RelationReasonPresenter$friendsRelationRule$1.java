package com.ss.android.ugc.aweme.profile.presenter;

import X.C19315810an;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class RelationReasonPresenter$friendsRelationRule$1 extends FunctionReferenceImpl implements Function1<User, Boolean> {
    public RelationReasonPresenter$friendsRelationRule$1(Object obj) {
        super(1, obj, RelationReasonPresenter.class, "isFollower", "isFollower(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(User p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return Boolean.valueOf(C19315810an.LJIIJ(p0));
    }
}
