package com.bytedance.expressecom.command;

import X.C2302241ExH;
import X.InterfaceC2302191ExC;
import com.bytedance.expressecom.IEnv;
import com.bytedance.expressecom.func.FunctionManager;
import com.bytedance.expressecom.util.ExprStack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.models.ExprException;
import kotlin.jvm.internal.ALambdaS934S0100000_50;

/* loaded from: classes47.dex */
public final class StubFunctionCommand implements InterfaceC2302191ExC {
    public FunctionCommand LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final FunctionManager LIZLLL;

    public StubFunctionCommand(String str, int i, FunctionManager functionManager) {
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = functionManager;
    }

    @Override // X.InterfaceC2302191ExC
    public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
        new ALambdaS934S0100000_50(this, 68);
        if (this.LIZ == null) {
            Func func = this.LIZLLL.LIZ.get(this.LIZIZ);
            if (func == null && (func = iEnv.getFunc(this.LIZIZ)) == null) {
                new ALambdaS934S0100000_50(this, 69);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("function name = ");
                sb.append(this.LIZIZ);
                throw new ExprException(109, StringBuilderCache.release(sb));
            }
            this.LIZ = new FunctionCommand(func, this.LIZJ);
        }
        FunctionCommand functionCommand = this.LIZ;
        if (functionCommand != null) {
            functionCommand.LIZ(exprStack, iEnv, c2302241ExH);
        }
    }
}
