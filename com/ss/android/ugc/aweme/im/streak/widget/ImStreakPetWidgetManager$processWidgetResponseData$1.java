package com.ss.android.ugc.aweme.im.streak.widget;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager", f = "ImStreakPetWidgetManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {419, 445, 448, 455, 460}, m = "processWidgetResponseData", n = {"this", "info", "context", "processFrom", "currentPetInfo", "currentDynamicConfig", "bitmapModel", "showOnline", "this", "info", "context", "currentPetInfo", "bitmapModel", "showOnline", "this", "info", "context", "currentPetInfo", "bitmapModel", "showOnline", "this", "info", "context", "currentPetInfo", "bitmapModel", "showOnline", "this", "info", "context", "bitmapModel"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetResponseData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImStreakPetWidgetManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetResponseData$1(ImStreakPetWidgetManager imStreakPetWidgetManager, Continuation<? super ImStreakPetWidgetManager$processWidgetResponseData$1> continuation) {
        super(continuation);
        this.this$0 = imStreakPetWidgetManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, null, false, null, this);
    }
}
