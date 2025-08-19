package com.bytedance.ruler.quick;

import X.C025X;
import X.C027W;
import X.C02AP;
import X.C02AQ;
import X.C5727025a;
import X.C718802kZ;
import X.C719802kj;
import X.InterfaceC718402kV;
import X.InterfaceC719102kc;
import com.bytedance.express.command.IdentifierCommand;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.models.ExprException;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class QuickAnalyzer {
    public final HashMap<String, InterfaceC718402kV> LIZ = new HashMap<>(1000);

    public QuickAnalyzer() {
        new C02AP();
        new C718802kZ();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.025X] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Object] */
    public static Function1 LIZ(final InterfaceC719102kc interfaceC719102kc) throws ExprException {
        if (interfaceC719102kc instanceof C719802kj) {
            return new Function1<C027W, Object>() { // from class: com.bytedance.ruler.quick.QuickAnalyzer$generate$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    return ((C719802kj) interfaceC719102kc).LIZ;
                }
            };
        }
        if (interfaceC719102kc instanceof IdentifierCommand) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            IdentifierCommand identifierCommand = (IdentifierCommand) interfaceC719102kc;
            ?? LIZ = C02AQ.LIZ(identifierCommand.LIZ);
            objectRef.element = LIZ;
            if (LIZ == 0) {
                objectRef.element = C5727025a.LIZ.get(identifierCommand.LIZ);
            }
            return new Function1<C027W, Object>() { // from class: com.bytedance.ruler.quick.QuickAnalyzer$generate$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C025X c025x = (C025X) objectRef.element;
                    if (c025x != null) {
                        return c025x.getValue();
                    }
                    return null;
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type = ");
        sb.append(interfaceC719102kc.type());
        throw new ExprException(112, StringBuilderCache.release(sb));
    }
}
