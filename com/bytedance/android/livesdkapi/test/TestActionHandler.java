package com.bytedance.android.livesdkapi.test;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public interface TestActionHandler {
    boolean canHandle(Bundle bundle);

    void handle(Bundle bundle, Function1<? super HandleResult, Unit> function1);
}
