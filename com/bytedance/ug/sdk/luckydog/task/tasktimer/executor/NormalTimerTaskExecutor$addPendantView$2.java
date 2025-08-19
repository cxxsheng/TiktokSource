package com.bytedance.ug.sdk.luckydog.task.tasktimer.executor;

import X.C20486514zE;
import X.InterfaceC20490714zu;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NormalTimerTaskExecutor$addPendantView$2 implements InterfaceC20490714zu {
    public final /* synthetic */ NormalTimerTaskExecutor LIZ;
    public final /* synthetic */ FrameLayout LIZIZ;

    @Override // X.InterfaceC20490714zu
    public final void onAttach() {
    }

    @Override // X.InterfaceC20490714zu
    public final void LIZ(FrameLayout frameLayout) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addPendantView onDetach remove root = ");
        sb.append(this.LIZIZ);
        sb.append(", view = ");
        sb.append(frameLayout);
        LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
        NormalTimerTaskExecutor normalTimerTaskExecutor = this.LIZ;
        normalTimerTaskExecutor.LJI = null;
        if (Intrinsics.areEqual(normalTimerTaskExecutor.LIZLLL.get(this.LIZIZ), frameLayout)) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "addPendantView onDetach inner");
            UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 133));
            C20486514zE.LIZJ.LIZJ(2);
        }
    }

    public NormalTimerTaskExecutor$addPendantView$2(NormalTimerTaskExecutor normalTimerTaskExecutor, FrameLayout frameLayout) {
        this.LIZ = normalTimerTaskExecutor;
        this.LIZIZ = frameLayout;
    }
}
