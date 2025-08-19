package com.bytedance.expressecom.command;

import X.AbstractC2302221ExF;
import X.C2302241ExH;
import com.bytedance.expressecom.IEnv;
import com.bytedance.expressecom.util.ExprStack;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class IdentifierCommand extends AbstractC2302221ExF {
    public final String LIZ;

    public IdentifierCommand(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC2302191ExC
    public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) {
        if (Intrinsics.areEqual("null", this.LIZ)) {
            exprStack.push(null);
        }
        Object value = iEnv.getValue(this.LIZ);
        new ALambdaS522S0200000_50(this, value, 16);
        exprStack.push(value);
    }
}
