package com.bytedance.ies.ugc.classroom_host_impl.foundation;

import android.content.Context;
import android.graphics.Point;
import com.bytedance.classroom.hostapi.foundation.IHostPad;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ClassroomHostPad implements IHostPad {
    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostPad
    public final boolean isPad() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    public ClassroomHostPad() {
        new HashSet();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.IHostPad
    public final Point getScreenSize(Context context, Point layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        return IPadCommonServiceDelegate.INSTANCE.getScreenSize(context, layoutParams);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.IHostPad
    public final void executeOperationInDifferentMode(Function0<Unit> phoneOperation, Function0<Unit> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        PadCommonServiceImpl.LIZJ().executeOperationInDifferentMode(new ALambdaS881S0100000_50(phoneOperation, (Function0<Unit>) 106), new ALambdaS881S0100000_50(padOperation, (Function0<Unit>) 107));
    }
}
