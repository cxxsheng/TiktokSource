package com.ss.android.ugc.aweme.live.lynx.impl.lynxui;

import X.ViewOnAttachStateChangeListenerC1062303ys;
import android.content.Context;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveLifeDynamicImageUI extends UISimpleView<ViewOnAttachStateChangeListenerC1062303ys> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeDynamicImageUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewOnAttachStateChangeListenerC1062303ys createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewOnAttachStateChangeListenerC1062303ys(context);
    }
}
