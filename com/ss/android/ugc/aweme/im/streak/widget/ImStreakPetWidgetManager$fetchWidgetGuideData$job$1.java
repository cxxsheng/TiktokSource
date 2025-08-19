package com.ss.android.ugc.aweme.im.streak.widget;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$fetchWidgetGuideData$job$1", f = "ImStreakPetWidgetManager.kt", i = {1}, l = {361, 367}, m = "invokeSuspend", n = {"info"}, s = {"L$3"})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$fetchWidgetGuideData$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $secUid;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImStreakPetWidgetManager$fetchWidgetGuideData$job$1(String str, Function1<? super Boolean, Unit> function1, Context context, Continuation<? super ImStreakPetWidgetManager$fetchWidgetGuideData$job$1> continuation) {
        super(2, continuation);
        this.$secUid = str;
        this.$callback = function1;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImStreakPetWidgetManager$fetchWidgetGuideData$job$1(this.$secUid, this.$callback, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004c -> B:7:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r4 = 2
            r7 = 0
            r2 = 1
            if (r0 == 0) goto L4f
            if (r0 == r2) goto L74
            if (r0 != r4) goto L99
            java.lang.Object r7 = r11.L$3
            java.lang.Object r3 = r11.L$2
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r0 = r11.L$1
            java.lang.Object r8 = r11.L$0
            android.content.Context r8 = (android.content.Context) r8
            kotlin.ResultKt.throwOnFailure(r12)
        L1e:
            java.lang.String r1 = "secUid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "widgetData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0Lev> r1 = X.C552550Lf0.LIZIZ
            r1.put(r0, r7)
        L2d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Lb5
            java.lang.Object r7 = r3.next()
            X.0Lev r7 = (X.C552500Lev) r7
            com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager r6 = com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LIZ
            r9 = 0
            java.lang.String r10 = "guide"
            r11.L$0 = r8
            r11.L$1 = r0
            r11.L$2 = r3
            r11.L$3 = r7
            r11.label = r4
            java.lang.Object r1 = r6.LJIIIZ(r7, r8, r9, r10, r11)
            if (r1 != r5) goto L1e
            return r5
        L4f:
            kotlin.ResultKt.throwOnFailure(r12)
            com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager r6 = com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LIZ
            java.lang.String[] r1 = new java.lang.String[r2]
            java.lang.String r0 = r11.$secUid
            r1[r7] = r0
            java.util.List r3 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            java.lang.String[] r1 = new java.lang.String[r2]
            java.lang.String r0 = r11.$secUid
            r1[r7] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            r11.label = r2
            r6.getClass()
            java.lang.Object r12 = com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LJI(r2, r3, r0, r11)
            if (r12 != r5) goto L77
            return r5
        L74:
            kotlin.ResultKt.throwOnFailure(r12)
        L77:
            com.ss.android.ugc.aweme.im.streak.model.WidgetFriendInfoResponse r12 = (com.ss.android.ugc.aweme.im.streak.model.WidgetFriendInfoResponse) r12
            r3 = 0
            if (r12 == 0) goto La1
            java.util.List r0 = r12.getData()
            if (r0 == 0) goto La1
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La1
            if (r12 == 0) goto Lb5
            java.util.List r1 = r12.getData()
            if (r1 == 0) goto Lb5
            android.content.Context r8 = r11.$context
            java.lang.String r0 = r11.$secUid
            java.util.Iterator r3 = r1.iterator()
            goto L2d
        L99:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La1:
            X.0vUl r2 = X.C1748600vUl.LIZ
            java.lang.String r1 = "ImStreakPetWidgetManager fetchWidgetGuideData success, response is null or empty"
            r0 = 6
            X.C1748600vUl.LJFF(r2, r1, r3, r0)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r11.$callback
            if (r1 == 0) goto Lc0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            r1.invoke(r0)
            goto Lc0
        Lb5:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r11.$callback
            if (r1 == 0) goto Lc0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            r1.invoke(r0)
        Lc0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$fetchWidgetGuideData$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
