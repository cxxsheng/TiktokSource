package com.bytedance.classroom.hostapi.foundation;

import android.content.Context;
import android.graphics.Point;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostPad;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public interface IHostPad extends IBaseHostPad {
    void executeOperationInDifferentMode(Function0<Unit> function0, Function0<Unit> function02);

    Point getScreenSize(Context context, Point point);
}
