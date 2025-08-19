package com.bytedance.android.shopping.api.anchorv3;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public interface IECAnchorInnerFlowService {
    void addFractionListener(Function2<? super String, ? super Float, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12);

    void removeFractionListener(Function2<? super String, ? super Float, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12);

    void tryCloseInnerPage(String str);
}
