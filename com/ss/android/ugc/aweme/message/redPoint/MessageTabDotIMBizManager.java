package com.ss.android.ugc.aweme.message.redPoint;

import X.C03E5;
import X.C03OC;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MessageTabDotIMBizManager extends C03OC {
    public static final MessageTabDotIMBizManager LIZ = new MessageTabDotIMBizManager();
    public static final NextLiveData<Integer> LIZIZ = new NextLiveData<>();
    public static final CopyOnWriteArrayList<Integer> LIZJ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC769202sh
    public final void LIZ(List<Integer> groupList) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(groupList, "groupList");
        if (!groupList.isEmpty()) {
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = LIZJ;
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(groupList);
            NextLiveData<Integer> nextLiveData = LIZIZ;
            Integer value = nextLiveData.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            nextLiveData.postValue(Integer.valueOf(iIntValue + 1));
        }
    }

    public static void LIZIZ(LifecycleOwner lifecycleOwner, Function1 executor) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(executor, "executor");
        LIZIZ.observe(lifecycleOwner, new C03E5(new ALambdaS885S0100000_1(executor, (Function1<? super Boolean, Unit>) 216)));
    }
}
