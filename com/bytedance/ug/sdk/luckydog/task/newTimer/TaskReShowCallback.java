package com.bytedance.ug.sdk.luckydog.task.newTimer;

import X.InterfaceC20486314zC;
import android.widget.FrameLayout;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS872S0100000_41;

/* loaded from: classes37.dex */
public final class TaskReShowCallback implements InterfaceC20486314zC {
    public final String LIZ;
    public final WeakReference<FrameLayout> LIZIZ;
    public final FrameLayout.LayoutParams LIZJ;
    public final int LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC20486314zC
    public final void LIZ() {
        LuckyDogLogger.i("TaskReShowCallback", "checkTaskPendantShowerIfNeeded reShowPendant");
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 130));
    }

    public TaskReShowCallback(String str, WeakReference<FrameLayout> weakReference, FrameLayout.LayoutParams layoutParams, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = weakReference;
        this.LIZJ = layoutParams;
        this.LIZLLL = i;
        this.LJ = str2;
    }
}
