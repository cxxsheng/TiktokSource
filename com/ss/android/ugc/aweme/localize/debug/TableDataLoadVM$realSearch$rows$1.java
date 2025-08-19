package com.ss.android.ugc.aweme.localize.debug;

import X.C374520EfX;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$rows$1", f = "OneTableDebugVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TableDataLoadVM$realSearch$rows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C374520EfX>>, Object> {
    public final /* synthetic */ String $keyWord;
    public int label;
    public final /* synthetic */ TableDataLoadVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableDataLoadVM$realSearch$rows$1(TableDataLoadVM tableDataLoadVM, String str, Continuation<? super TableDataLoadVM$realSearch$rows$1> continuation) {
        super(2, continuation);
        this.this$0 = tableDataLoadVM;
        this.$keyWord = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableDataLoadVM$realSearch$rows$1(this.this$0, this.$keyWord, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C374520EfX>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C374520EfX>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C374520EfX>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            if (r0 != 0) goto L7b
            kotlin.ResultKt.throwOnFailure(r14)
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM r0 = r13.this$0
            X.0EfV r0 = r0.LIZLLL
            if (r0 == 0) goto L14
            java.util.List<X.0EfX> r0 = r0.LIZJ
            if (r0 != 0) goto L18
        L14:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L18:
            com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM r9 = r13.this$0
            java.lang.String r8 = r13.$keyWord
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r12 = r0.iterator()
        L25:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r6 = r12.next()
            r11 = r6
            X.0EfX r11 = (X.C374520EfX) r11
            java.lang.String r0 = r9.LIZJ
            int r0 = r0.length()
            r5 = 1
            r10 = 0
            if (r0 <= 0) goto L78
            r0 = 1
        L3d:
            r4 = 0
            r3 = 2
            java.lang.String r2 = "toUpperCase(...)"
            if (r0 == 0) goto L5a
            java.lang.String r0 = r9.LIZJ
            java.lang.String r0 = r11.LIZ(r0)
            java.lang.String r0 = r0.toUpperCase()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r8, r10, r3, r4)
            if (r0 != r5) goto L5a
        L56:
            r7.add(r6)
            goto L25
        L5a:
            java.lang.String r1 = r9.LIZIZ
            java.lang.String r0 = "user"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
            java.lang.String r0 = "nickname"
            java.lang.String r0 = r11.LIZ(r0)
            java.lang.String r0 = r0.toUpperCase()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r8, r10, r3, r4)
            if (r0 != r5) goto L25
            goto L56
        L78:
            r0 = 0
            goto L3d
        L7a:
            return r7
        L7b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$realSearch$rows$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
