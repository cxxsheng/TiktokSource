package com.ss.android.ugc.aweme.profile.presenter;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class RelationReasonPresenter$ruleList$2 extends FunctionReferenceImpl implements Function1<User, Boolean> {
    public RelationReasonPresenter$ruleList$2(Object obj) {
        super(1, obj, RelationReasonPresenter.class, "isNotSee", "isNotSee(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(User p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        boolean z = false;
        if (p0.getUserNotSee() == 1 || RelationReasonPresenter.LJJJJZ(p0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
