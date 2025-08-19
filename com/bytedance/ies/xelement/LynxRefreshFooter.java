package com.bytedance.ies.xelement;

import android.content.Context;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LynxRefreshFooter extends UIGroup<AndroidView> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxRefreshFooter(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        return new AndroidView(context);
    }
}
