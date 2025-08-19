package com.ss.android.ugc.aweme.im.live;

import X.InterfaceC505000JkV;
import X.InterfaceC505020JkX;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMChatProxy implements InterfaceC505020JkX {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;

    public final InterfaceC505000JkV LIZ() {
        return (InterfaceC505000JkV) this.LIZIZ.getValue();
    }

    public IMChatProxy(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 145));
    }

    public final <T> void LIZIZ(List<? extends T> list, List<? extends T> list2) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (LIZ().BX0(list, list2)) {
            LIZ().tr("imSessionListUpdate");
            LIZ().l41(true);
        }
    }
}
