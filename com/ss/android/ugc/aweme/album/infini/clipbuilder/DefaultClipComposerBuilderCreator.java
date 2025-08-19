package com.ss.android.ugc.aweme.album.infini.clipbuilder;

import X.C703520Rbv;
import X.C760970TmO;
import X.InterfaceC760980TmP;
import X.InterfaceC760990TmQ;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DefaultClipComposerBuilderCreator {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(18));

    public static InterfaceC760980TmP LIZ(C703520Rbv context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((List) LIZ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC760990TmQ) next).LIZ(context)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC760990TmQ interfaceC760990TmQ = (InterfaceC760990TmQ) next;
        if (interfaceC760990TmQ == null) {
            interfaceC760990TmQ = C760970TmO.LIZ;
        }
        return interfaceC760990TmQ.LIZIZ(context);
    }
}
