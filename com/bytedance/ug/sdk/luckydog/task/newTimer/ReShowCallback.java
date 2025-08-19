package com.bytedance.ug.sdk.luckydog.task.newTimer;

import X.InterfaceC20483814yn;
import android.widget.FrameLayout;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS566S0200000_41;

/* loaded from: classes37.dex */
public final class ReShowCallback implements InterfaceC20483814yn {
    public final WeakReference<FrameLayout> LIZ;
    public final FrameLayout.LayoutParams LIZIZ;
    public final int LIZJ;
    public final PendantStyle LIZLLL;

    @Override // X.InterfaceC20483814yn
    public final void LIZ() {
        FrameLayout frameLayout = this.LIZ.get();
        if (frameLayout != null) {
            LuckyDogLogger.i("ReShowCallback", "checkPendantShowerIfNeeded service is null, and reShowPendant self");
            UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(this, frameLayout, 67));
        } else {
            LuckyDogLogger.i("ReShowCallback", "ReShowCallback root is null");
        }
    }

    public ReShowCallback(WeakReference<FrameLayout> weakReference, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        this.LIZ = weakReference;
        this.LIZIZ = layoutParams;
        this.LIZJ = i;
        this.LIZLLL = pendantStyle;
    }
}
