package com.bytedance.express.command;

import X.AbstractC720002kl;
import X.C027W;
import X.C718802kZ;
import X.C720702ks;
import X.C721002kv;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IdentifierCommand extends AbstractC720002kl {
    public final String LIZ;

    @Override // X.InterfaceC719102kc
    public final CommandType type() {
        return CommandType.IdentifierCommand;
    }

    @Override // X.InterfaceC719102kc
    public final Instruction LIZIZ() {
        return new Instruction((CommandType.IdentifierCommand.getCode() << 14) | (Primitive.STRING.getCode() << 10) | 1, this.LIZ);
    }

    public IdentifierCommand(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC719102kc
    public final void LIZ(Stack<Object> stack, C027W c027w, C718802kZ c718802kZ) {
        long jNanoTime = System.nanoTime();
        if (Intrinsics.areEqual("null", this.LIZ)) {
            stack.push(null);
        }
        final Object value = c027w.getValue(this.LIZ);
        c718802kZ.LIZLLL += System.nanoTime() - jNanoTime;
        C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.command.IdentifierCommand$execute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                C721002kv c721002kv2 = c721002kv;
                c721002kv2.LIZIZ = "Execute";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("identifier:");
                sb.append(this.this$0.LIZ);
                sb.append(" result:");
                sb.append(value);
                c721002kv2.LIZ = StringBuilderCache.release(sb);
                c721002kv2.LIZJ = c721002kv2.LIZJ;
                return Unit.INSTANCE;
            }
        });
        stack.push(value);
    }
}
