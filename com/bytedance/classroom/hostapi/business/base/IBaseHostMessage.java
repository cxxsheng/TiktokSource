package com.bytedance.classroom.hostapi.business.base;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface IBaseHostMessage {
    void joinClassGroup(String str, String str2, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super String, Unit> function2);

    void jumpToGroupChat(Context context, String str);
}
