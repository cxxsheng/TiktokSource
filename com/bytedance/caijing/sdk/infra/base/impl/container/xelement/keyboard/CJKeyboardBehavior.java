package com.bytedance.caijing.sdk.infra.base.impl.container.xelement.keyboard;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJKeyboardBehavior extends Behavior {
    @Override // com.lynx.tasm.behavior.Behavior
    public final ShadowNode createShadowNode() {
        return new CJKeyboardShadowNode();
    }

    public CJKeyboardBehavior(ContextProviderFactory contextProviderFactory) {
        super("cj-keyboard");
    }

    @Override // com.lynx.tasm.behavior.Behavior
    public final LynxUI<?> createUI(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new XCJKeyBoard(context);
    }
}
