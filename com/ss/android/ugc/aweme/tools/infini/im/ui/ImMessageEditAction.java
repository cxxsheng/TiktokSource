package com.ss.android.ugc.aweme.tools.infini.im.ui;

import X.InterfaceC703660Rc9;
import android.content.Context;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS135S0400000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImMessageEditAction {
    public InterfaceC703660Rc9 LIZ;

    public final void LIZ() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS847S0100000_16(this, 1044));
    }

    public final void LIZIZ(Context context, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS135S0400000_16(context, (Context) this, (ImMessageEditAction) function0, function02, (Function0<Unit>) 4));
    }
}
