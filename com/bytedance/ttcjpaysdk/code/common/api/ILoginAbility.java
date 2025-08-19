package com.bytedance.ttcjpaysdk.code.common.api;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public interface ILoginAbility extends IHostAbility {
    void checkLogin(Context context, LoginParams loginParams, Function0<Unit> function0, Function0<Unit> function02);

    boolean isHostLogin();
}
