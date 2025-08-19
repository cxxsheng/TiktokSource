package com.bytedance.express.command;

import X.C027W;
import X.C718802kZ;
import X.C720702ks;
import X.C721002kv;
import X.InterfaceC719102kc;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.ExprException;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class StubFunctionCommand implements InterfaceC719102kc {
    public FunctionCommand LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final FunctionManager LIZLLL;

    @Override // X.InterfaceC719102kc
    public final CommandType type() {
        return CommandType.FunctionCommand;
    }

    @Override // X.InterfaceC719102kc
    public final Instruction LIZIZ() {
        return new Instruction((CommandType.FunctionCommand.getCode() << 14) | (Primitive.STRING.getCode() << 10) | this.LIZJ, this.LIZIZ);
    }

    public StubFunctionCommand(String str, int i, FunctionManager functionManager) {
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = functionManager;
    }

    @Override // X.InterfaceC719102kc
    public final void LIZ(Stack<Object> stack, C027W c027w, C718802kZ c718802kZ) throws ExprException {
        C720702ks.LIZ(5, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.command.StubFunctionCommand$execute$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                C721002kv c721002kv2 = c721002kv;
                c721002kv2.LIZIZ = "Execute";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("execute stubFunctionCommand functionName = ");
                sb.append(this.this$0.LIZIZ);
                sb.append(" argsCount = ");
                sb.append(this.this$0.LIZJ);
                c721002kv2.LIZ = StringBuilderCache.release(sb);
                return Unit.INSTANCE;
            }
        });
        if (this.LIZ == null) {
            Func funcLIZ = this.LIZLLL.LIZ(this.LIZIZ);
            if (funcLIZ == null && (funcLIZ = c027w.getFunc(this.LIZIZ)) == null) {
                C720702ks.LIZ(6, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.command.StubFunctionCommand$execute$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        C721002kv c721002kv2 = c721002kv;
                        c721002kv2.LIZIZ = "Execute";
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unregistered function = ");
                        sb.append(this.this$0.LIZIZ);
                        c721002kv2.LIZ = StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                });
                StringBuilder sb = StringBuilderCache.get();
                sb.append("function name = ");
                sb.append(this.LIZIZ);
                throw new ExprException(109, StringBuilderCache.release(sb));
            }
            this.LIZ = new FunctionCommand(funcLIZ, this.LIZJ);
        }
        FunctionCommand functionCommand = this.LIZ;
        if (functionCommand != null) {
            functionCommand.LIZ(stack, c027w, c718802kZ);
        }
    }
}
