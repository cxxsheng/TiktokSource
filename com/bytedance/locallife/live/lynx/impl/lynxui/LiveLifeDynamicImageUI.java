package com.bytedance.locallife.live.lynx.impl.lynxui;

import X.ViewOnAttachStateChangeListenerC1062203yr;
import android.content.Context;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveLifeDynamicImageUI extends UISimpleView<ViewOnAttachStateChangeListenerC1062203yr> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeDynamicImageUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewOnAttachStateChangeListenerC1062203yr createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewOnAttachStateChangeListenerC1062203yr(context);
    }
}
