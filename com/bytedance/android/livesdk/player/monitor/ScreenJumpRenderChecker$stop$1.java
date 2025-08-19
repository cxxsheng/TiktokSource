package com.bytedance.android.livesdk.player.monitor;

import X.C906690Zaq;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes16.dex */
public final class ScreenJumpRenderChecker$stop$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ ScreenJumpRenderChecker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenJumpRenderChecker$stop$1(ScreenJumpRenderChecker screenJumpRenderChecker) {
        super(0);
        this.this$0 = screenJumpRenderChecker;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        this.this$0.LJ.LIZ.clear();
        Iterator it = ((LinkedHashMap) this.this$0.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            ((C906690Zaq) ((Map.Entry) it.next()).getValue()).LIZ();
        }
        return Unit.INSTANCE;
    }
}
