package com.ss.android.ugc.aweme.im.streak.widget;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1", f = "ImStreakPetWidgetManager.kt", i = {1, 1}, l = {311, 321}, m = "invokeSuspend", n = {"info", "widgetIdList"}, s = {"L$2", "L$3"})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<String> $setUidList;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1(List<String> list, Context context, Continuation<? super ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1> continuation) {
        super(2, continuation);
        this.$setUidList = list;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1(this.$setUidList, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        if (r1 != 0) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:13:0x0055, B:17:0x0068], limit reached: 77 */
    /* JADX WARN: Path cross not found for [B:21:0x0081, B:17:0x0068], limit reached: 77 */
    /* JADX WARN: Path cross not found for [B:44:0x00d5, B:50:0x00fe], limit reached: 77 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[LOOP:0: B:8:0x0025->B:10:0x002b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x015f -> B:7:0x0021). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
