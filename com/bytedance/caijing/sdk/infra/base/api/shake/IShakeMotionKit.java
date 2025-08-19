package com.bytedance.caijing.sdk.infra.base.api.shake;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public interface IShakeMotionKit {
    void start(Context context, Function0<Unit> function0);

    void stop();
}
