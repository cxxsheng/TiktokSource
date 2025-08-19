package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1749500vWD;
import X.InterfaceC1749520vWF;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes29.dex */
public final class GroupMemberTagIncrementalUpdateDBChain implements InterfaceC1749520vWF {
    @Override // X.InterfaceC1749520vWF
    public final Object LIZ(C1749500vWD c1749500vWD, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(c1749500vWD.LIZ, new GroupMemberTagIncrementalUpdateDBChain$process$2(c1749500vWD, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
