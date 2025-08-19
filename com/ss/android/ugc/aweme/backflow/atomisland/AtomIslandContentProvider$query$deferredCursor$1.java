package com.ss.android.ugc.aweme.backflow.atomisland;

import android.database.CrossProcessCursorWrapper;
import android.database.MatrixCursor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.atomisland.AtomIslandContentProvider$query$deferredCursor$1", f = "AtomIslandContentProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AtomIslandContentProvider$query$deferredCursor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CrossProcessCursorWrapper>, Object> {
    public final /* synthetic */ MatrixCursor $resultCursor;
    public final /* synthetic */ String[] $selectionArgs;
    public int label;
    public final /* synthetic */ AtomIslandContentProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtomIslandContentProvider$query$deferredCursor$1(AtomIslandContentProvider atomIslandContentProvider, String[] strArr, MatrixCursor matrixCursor, Continuation<? super AtomIslandContentProvider$query$deferredCursor$1> continuation) {
        super(2, continuation);
        this.this$0 = atomIslandContentProvider;
        this.$selectionArgs = strArr;
        this.$resultCursor = matrixCursor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AtomIslandContentProvider$query$deferredCursor$1(this.this$0, this.$selectionArgs, this.$resultCursor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CrossProcessCursorWrapper> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3 A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:5:0x0011, B:9:0x0080, B:11:0x008d, B:16:0x0098, B:19:0x00a4, B:22:0x00ac, B:23:0x00b0, B:25:0x00b7, B:31:0x00c4, B:36:0x00cf, B:53:0x0151, B:55:0x0159, B:59:0x0171, B:60:0x017a, B:37:0x00e3, B:39:0x00ea, B:41:0x00f0, B:42:0x00f6, B:44:0x00fc, B:46:0x0123, B:47:0x0138, B:49:0x0140, B:51:0x0148, B:52:0x014b), top: B:70:0x0011 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.atomisland.AtomIslandContentProvider$query$deferredCursor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
