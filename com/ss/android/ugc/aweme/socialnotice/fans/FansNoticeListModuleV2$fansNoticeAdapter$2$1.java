package com.ss.android.ugc.aweme.socialnotice.fans;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class FansNoticeListModuleV2$fansNoticeAdapter$2$1 extends FunctionReferenceImpl implements Function3<Integer, User, String, Unit> {
    public FansNoticeListModuleV2$fansNoticeAdapter$2$1(Object obj) {
        super(3, obj, FansNoticeListModuleV2.class, "removeFans", "removeFans(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, User user, String str) {
        invoke(num.intValue(), user, str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, User user, String p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((FansNoticeListModuleV2) this.receiver).LJIILJJIL(i, user, p2);
    }
}
