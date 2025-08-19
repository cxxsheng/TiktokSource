package com.ss.android.ugc.aweme.profile.presenter;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class RelationReasonPresenter$ruleList$1 extends FunctionReferenceImpl implements Function1<User, Boolean> {
    public RelationReasonPresenter$ruleList$1(Object obj) {
        super(1, obj, RelationReasonPresenter.class, "isNotShow", "isNotShow(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(User p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        boolean z = true;
        if (p0.getUserNotShow() != 2 && !RelationReasonPresenter.LJJJJZI(p0)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
