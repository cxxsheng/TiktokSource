package com.bytedance.expressecom.command;

import X.C2302241ExH;
import X.InterfaceC2302191ExC;
import com.bytedance.expressecom.IEnv;
import com.bytedance.expressecom.util.ExprStack;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.models.ExprException;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS522S0200000_50;

/* loaded from: classes47.dex */
public final class FunctionCommand implements InterfaceC2302191ExC {
    public final Func LIZ;
    public final int LIZIZ;

    public FunctionCommand(Func func, int i) {
        this.LIZ = func;
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC2302191ExC
    public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
        ArrayList arrayList = new ArrayList();
        int i = this.LIZIZ;
        for (int i2 = 0; i2 < i; i2++) {
            if (!exprStack.empty()) {
                arrayList.add(0, exprStack.pop());
            } else {
                throw new ExprException(105, "execute error");
            }
        }
        Object objExecute = this.LIZ.execute(iEnv.getExprContext(), arrayList);
        new ALambdaS522S0200000_50(this, objExecute, 15);
        exprStack.push(objExecute);
    }
}
