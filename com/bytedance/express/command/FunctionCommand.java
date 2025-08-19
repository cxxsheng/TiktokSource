package com.bytedance.express.command;

import X.C027W;
import X.C718802kZ;
import X.C720702ks;
import X.C721002kv;
import X.InterfaceC719102kc;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.ExprException;
import java.util.ArrayList;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class FunctionCommand implements InterfaceC719102kc {
    public final Func LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC719102kc
    public final CommandType type() {
        return CommandType.FunctionCommand;
    }

    @Override // X.InterfaceC719102kc
    public final Instruction LIZIZ() {
        return new Instruction((CommandType.FunctionCommand.getCode() << 14) | (Primitive.STRING.getCode() << 10) | this.LIZIZ, this.LIZ.getSymbol());
    }

    public FunctionCommand(Func func, int i) {
        this.LIZ = func;
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC719102kc
    public final void LIZ(Stack<Object> stack, C027W c027w, C718802kZ c718802kZ) throws ExprException {
        ArrayList arrayList = new ArrayList();
        int i = this.LIZIZ;
        for (int i2 = 0; i2 < i; i2++) {
            if (!stack.empty()) {
                arrayList.add(0, stack.pop());
            } else {
                throw new ExprException(105, "execute error");
            }
        }
        final Object objExecute = this.LIZ.execute(arrayList);
        C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.command.FunctionCommand$execute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                C721002kv c721002kv2 = c721002kv;
                c721002kv2.LIZIZ = "Execute";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("function:");
                sb.append(this.this$0.LIZ.getSymbol());
                sb.append(" result:");
                sb.append(objExecute);
                c721002kv2.LIZ = StringBuilderCache.release(sb);
                c721002kv2.LIZJ = c721002kv2.LIZJ;
                return Unit.INSTANCE;
            }
        });
        stack.push(objExecute);
    }
}
