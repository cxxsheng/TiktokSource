package com.bytedance.kmp.live.router.bizhandler;

import X.C0F3S;
import X.C0FYF;
import X.C384910EwI;
import X.InterfaceC375520Eh9;
import X.InterfaceC846403Ch;
import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LiveTabOperationHandler implements C0F3S {
    @Override // X.C0F3S
    public final boolean LIZIZ(InterfaceC846403Ch url) {
        Intrinsics.checkNotNullParameter(url, "url");
        final boolean zAreEqual = Intrinsics.areEqual(url.getHost(), "webcast_open_operation_page");
        LiveKMPWrapperKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.kmp.live.router.bizhandler.LiveTabOperationHandler$canHandle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C384910EwI c384910EwI = C384910EwI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canHandle: ");
                sb.append(zAreEqual);
                c384910EwI.LJFF("LiveTabOperationHandler", StringBuilderCache.release(sb), false);
                return Unit.INSTANCE;
            }
        });
        return zAreEqual;
    }

    @Override // X.C0F3S
    public final void LIZ(InterfaceC846403Ch url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Map<String, String> searchParams = url.getSearchParams();
        new C0FYF();
        C0FYF.LIZIZ(new ALambdaS892S0100000_8(searchParams, (Map<String, InterfaceC375520Eh9>) 107));
        LiveKMPWrapperKt.LIZ(new ALambdaS839S0100000_8(searchParams, (Map<String, String>) 99));
    }
}
