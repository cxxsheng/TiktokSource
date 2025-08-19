package com.ss.android.ugc.aweme.profile.follower.api;

import X.C0G0B;
import X.C0G0M;
import X.C471360ITr;
import Y.AConsumerS106S0100000_19;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FollowerNoticeMarkReadApi {
    @JvmStatic
    public static final void LIZ(C471360ITr request, Function1<? super ProfileFollowerNoticeMarkReadResponse, Unit> onSuccess, final Function1<? super Throwable, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C0G0B.LIZ(((IFollowerNoticeMarkReadApi) C0G0M.LIZIZ.create(IFollowerNoticeMarkReadApi.class)).markRead(request)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(onSuccess, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 560), 192), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.profile.follower.api.FollowerNoticeMarkReadApi$markProfileFollowerNoticeReadAsync$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailure;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 192));
    }
}
