package com.ss.android.ugc.aweme.im.streak.widget;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager", f = "ImStreakPetWidgetManager.kt", i = {0, 0, 0, 1, 1}, l = {636, 642}, m = "processWidgetNoPetInfo", n = {"info", "bitmapModel", "showOnline", "info", "bitmapModel"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetNoPetInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImStreakPetWidgetManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetNoPetInfo$1(ImStreakPetWidgetManager imStreakPetWidgetManager, Continuation<? super ImStreakPetWidgetManager$processWidgetNoPetInfo$1> continuation) {
        super(continuation);
        this.this$0 = imStreakPetWidgetManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(null, null, false, this);
    }
}
