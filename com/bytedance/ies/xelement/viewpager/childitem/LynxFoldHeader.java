package com.bytedance.ies.xelement.viewpager.childitem;

import X.C2144708Lq;
import X.C2288521Eb9;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIParent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxFoldHeader extends UIGroup<C2144708Lq> {
    public static final C2288521Eb9 Companion = new Object() { // from class: X.1Eb9
    };
    public boolean isOverflow;

    public final boolean isOverflow() {
        return this.isOverflow;
    }

    @LynxProp(defaultBoolean = false, name = "android-consume-gesture")
    public final void setHandleGesture(boolean z) {
        ((C2144708Lq) this.mView).setHandleGesture(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxFoldHeader(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2144708Lq createView(Context context) {
        return new C2144708Lq(context);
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
                ((LynxFoldViewNG) parent).handleHeaderOverflow(z);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG");
        }
    }
}
