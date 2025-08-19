package com.bytedance.android.ug.legacy.shortcut;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager", f = "DynamicShortcutsManager.kt", i = {0, 0}, l = {234}, m = "createRealShortCutInfoForWidthDraw", n = {"this", "dynamicShortcutsInfo"}, s = {"L$0", "L$1"})
/* loaded from: classes45.dex */
public final class DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DynamicShortcutsManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1(DynamicShortcutsManager dynamicShortcutsManager, Continuation<? super DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1> continuation) {
        super(continuation);
        this.this$0 = dynamicShortcutsManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
