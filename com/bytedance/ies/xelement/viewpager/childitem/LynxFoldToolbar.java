package com.bytedance.ies.xelement.viewpager.childitem;

import X.C2144908Ls;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIParent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxFoldToolbar extends UIGroup<C2144908Ls> {
    public boolean isOverflow;

    public final boolean isOverflow() {
        return this.isOverflow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxFoldToolbar(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2144908Ls createView(Context context) {
        return new C2144908Ls(context);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setNativeInteractionEnabled(boolean z) {
        super.setNativeInteractionEnabled(z);
        ((C2144908Ls) this.mView).setHandleGesture(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(Integer num) {
        super.setOverflow(num);
        Comparable comparable = num;
        if (num == null) {
            comparable = Boolean.FALSE;
        }
        handleOverflow(!Intrinsics.areEqual((Object) comparable, (Object) 1));
    }

    private final void handleOverflow(boolean z) {
        this.isOverflow = z;
        ((ViewGroup) this.mView).setClipChildren(!z);
        if (getParent() instanceof LynxFoldViewNG) {
            UIParent parent = getParent();
            if (parent != null) {
                ((LynxFoldViewNG) parent).handleToolbarOverflow(z);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG");
        }
    }
}
