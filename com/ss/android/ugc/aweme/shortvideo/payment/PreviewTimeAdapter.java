package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C1275304s8;
import X.C1389190m94;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreviewTimeAdapter extends C1275304s8 {
    public final C1389190m94 d;
    public List<Integer> e;

    public final void LLLLL(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = new ALambdaS580S0200000_2(this, (PreviewTimeAdapter) listener, (Function1<? super Integer, Unit>) 10);
    }

    public PreviewTimeAdapter(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = (C1389190m94) new ViewModelProvider(activity, new ViewModelProvider.NewInstanceFactory()).get(C1389190m94.class);
    }

    @Override // X.C1275304s8
    public final boolean LLLLJI(int i) {
        Integer num;
        Integer value = this.d.p.getValue();
        List<Integer> list = this.e;
        if (list != null) {
            num = list.get(i);
        } else {
            num = null;
        }
        return Intrinsics.areEqual(value, num);
    }
}
