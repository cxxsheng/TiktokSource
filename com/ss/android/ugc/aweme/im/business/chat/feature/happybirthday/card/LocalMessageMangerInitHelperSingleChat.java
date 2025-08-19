package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card;

import X.InterfaceC1725690uto;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class LocalMessageMangerInitHelperSingleChat {
    public final WeakHandler LIZ;
    public final InterfaceC1725690uto LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final Lazy LJII;

    public boolean LIZ() {
        if (this.LIZJ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public synchronized void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInit initFinished  ");
        sb.append(this.LJI);
        sb.append("  loadMessageFinished ");
        sb.append(this.LJ);
        sb.append(" userInfoFetched ");
        sb.append(this.LIZJ);
        sb.append(" userLabelInfoFetched ");
        sb.append(this.LIZLLL);
        IMLog.i(StringBuilderCache.release(sb));
        if (this.LJI) {
            return;
        }
        if (this.LJFF || (this.LJ && LIZ())) {
            this.LIZIZ.onInitFinish();
            this.LJI = true;
            QmiHandler.removeCallbacks2(this.LIZ, (Runnable) this.LJII.getValue());
        }
    }

    public LocalMessageMangerInitHelperSingleChat(WeakHandler weakHandler, InterfaceC1725690uto initCallback) {
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        this.LIZ = weakHandler;
        this.LIZIZ = initCallback;
        this.LIZLLL = true;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 260));
    }
}
