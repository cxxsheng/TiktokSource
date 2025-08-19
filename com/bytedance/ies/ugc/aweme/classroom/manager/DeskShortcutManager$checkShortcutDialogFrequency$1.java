package com.bytedance.ies.ugc.aweme.classroom.manager;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager", f = "DeskShortcutManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "checkShortcutDialogFrequency", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DeskShortcutManager$checkShortcutDialogFrequency$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DeskShortcutManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeskShortcutManager$checkShortcutDialogFrequency$1(DeskShortcutManager deskShortcutManager, Continuation<? super DeskShortcutManager$checkShortcutDialogFrequency$1> continuation) {
        super(continuation);
        this.this$0 = deskShortcutManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
