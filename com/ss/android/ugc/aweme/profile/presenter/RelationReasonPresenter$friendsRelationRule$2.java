package com.ss.android.ugc.aweme.profile.presenter;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public final /* synthetic */ class RelationReasonPresenter$friendsRelationRule$2 extends FunctionReferenceImpl implements Function1<User, Boolean> {
    public RelationReasonPresenter$friendsRelationRule$2(Object obj) {
        super(1, obj, RelationReasonPresenter.class, "isMarkAsFriend", "isMarkAsFriend(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke(com.ss.android.ugc.aweme.profile.model.User r3) {
        /*
            r2 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r0 = r2.receiver
            r0.getClass()
            X.1D09 r0 = X.C1D09.LIZIZ
            X.10VN r0 = r0.LIZ()
            r0.LIZLLL()
            X.10VP r0 = X.C10VP.LIZ
            boolean r0 = r0.LIZ(r3)
            if (r0 != 0) goto L25
            int r0 = r3.newFriendType
            r1 = 1
            if (r0 != r1) goto L25
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L25:
            r1 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.presenter.RelationReasonPresenter$friendsRelationRule$2.invoke(com.ss.android.ugc.aweme.profile.model.User):java.lang.Boolean");
    }
}
