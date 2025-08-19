package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1340970ktI;
import X.C1341050ktQ;
import X.InterfaceC1340110kru;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class AwemeCollectAllowChecker$getCheckFunctions$7 extends FunctionReferenceImpl implements Function4<InterfaceC1340110kru, C1341050ktQ, Function0<? extends Unit>, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit>, Boolean> {
    public AwemeCollectAllowChecker$getCheckFunctions$7(Object obj) {
        super(4, obj, C1340970ktI.class, "checkOnlyFriendPermission", "checkOnlyFriendPermission(Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectClient;Lcom/ss/android/ugc/aweme/platform/collect/imp/aweme/CollectDataAweme;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1340110kru interfaceC1340110kru, C1341050ktQ c1341050ktQ, Function0<? extends Unit> function0, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit> function2) {
        return invoke2(interfaceC1340110kru, c1341050ktQ, (Function0<Unit>) function0, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke2(X.InterfaceC1340110kru r3, X.C1341050ktQ r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super android.content.Context, kotlin.Unit>, kotlin.Unit> r6) {
        /*
            r2 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "p1"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "p2"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "p3"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r2.receiver
            r0.getClass()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.LIZ
            boolean r0 = r1.isCollected()
            if (r0 != 0) goto L51
            boolean r0 = X.C21629519e6.LJJJJLL(r1)
            if (r0 != 0) goto L51
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJIIJJI(r1)
            if (r0 == 0) goto L51
            X.07hn r0 = X.C1975607hn.LIZ
            r0.getClass()
            boolean r0 = X.C1975607hn.LIZ(r1)
            if (r0 != 0) goto L51
            r0 = 8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 504(0x1f8, float:7.06E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r0
            r6.invoke(r1, r0)
            r0 = 0
        L4c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L51:
            r0 = 1
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectAllowChecker$getCheckFunctions$7.invoke2(X.0kru, X.0ktQ, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):java.lang.Boolean");
    }
}
