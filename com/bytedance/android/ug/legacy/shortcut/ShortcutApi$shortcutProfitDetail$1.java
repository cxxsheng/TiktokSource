package com.bytedance.android.ug.legacy.shortcut;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.shortcut.ShortcutApi", f = "ShortCutApi.kt", i = {}, l = {MotionEventCompat.AXIS_BRAKE}, m = "shortcutProfitDetail", n = {}, s = {})
/* loaded from: classes19.dex */
public final class ShortcutApi$shortcutProfitDetail$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShortcutApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutApi$shortcutProfitDetail$1(ShortcutApi shortcutApi, Continuation<? super ShortcutApi$shortcutProfitDetail$1> continuation) {
        super(continuation);
        this.this$0 = shortcutApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
