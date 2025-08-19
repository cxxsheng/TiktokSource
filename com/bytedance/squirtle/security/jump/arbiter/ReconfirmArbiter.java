package com.bytedance.squirtle.security.jump.arbiter;

import X.AbstractC1236570iAu;
import X.C1235250i8m;
import X.C1236200iAJ;
import X.C1236380iAb;
import X.C1236480iAl;
import X.C1236790iBG;
import X.C1236830iBK;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS105S0400000_27;
import kotlin.jvm.internal.ALambdaS301S0300000_27;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class ReconfirmArbiter extends AbstractC1236570iAu {
    @Override // X.InterfaceC1236460iAj
    public String name() {
        return "reconfirm";
    }

    public static String LIZJ(Context context) {
        Context baseContext;
        Class<?> cls;
        if (context instanceof MutableContextWrapper) {
            baseContext = ((ContextWrapper) context).getBaseContext();
        } else {
            baseContext = context;
        }
        if ((baseContext instanceof Activity) && baseContext != null) {
            cls = baseContext.getClass();
        } else {
            cls = context.getClass();
        }
        return cls.getName();
    }

    public final boolean LIZLLL(Context context, C1236380iAb c1236380iAb) {
        String str;
        String str2;
        String str3;
        String str4;
        C1236790iBG c1236790iBG;
        C1236790iBG c1236790iBG2;
        C1236790iBG c1236790iBG3;
        C1236790iBG c1236790iBG4;
        C1236790iBG c1236790iBG5;
        UIMessage uIMessage = new UIMessage(context, 3);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        uIMessage.LJFF = c1236380iAb.LJ;
        C1236200iAJ c1236200iAJ = c1236380iAb.LJI;
        String str5 = null;
        if (c1236200iAJ != null && (c1236790iBG5 = c1236200iAJ.LIZIZ) != null) {
            str = c1236790iBG5.LIZ;
        } else {
            str = null;
        }
        uIMessage.LIZ = str;
        if (c1236200iAJ != null && (c1236790iBG4 = c1236200iAJ.LIZIZ) != null) {
            str2 = c1236790iBG4.LIZIZ;
        } else {
            str2 = null;
        }
        uIMessage.LIZIZ = str2;
        if (c1236200iAJ != null && (c1236790iBG3 = c1236200iAJ.LIZIZ) != null) {
            str3 = c1236790iBG3.LIZJ;
        } else {
            str3 = null;
        }
        uIMessage.LIZJ = str3;
        if (c1236200iAJ != null && (c1236790iBG2 = c1236200iAJ.LIZIZ) != null) {
            str4 = c1236790iBG2.LIZLLL;
        } else {
            str4 = null;
        }
        uIMessage.LIZLLL = str4;
        if (c1236200iAJ != null && (c1236790iBG = c1236200iAJ.LIZIZ) != null) {
            str5 = c1236790iBG.LJ;
        }
        uIMessage.LJ = str5;
        uIMessage.LJIIIIZZ = new ALambdaS301S0300000_27(this, c1236380iAb, context, 0);
        uIMessage.LJI = new ALambdaS888S0100000_4(booleanRef, 113);
        uIMessage.LJIIJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("jump_event", c1236380iAb));
        uIMessage.LJII = new ALambdaS105S0400000_27(booleanRef, this, c1236380iAb, context, 2);
        boolean zLIZIZ = uIMessage.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showReconfirmDialog: ");
        sb.append(zLIZIZ);
        StringBuilderCache.release(sb);
        return zLIZIZ;
    }

    @Override // X.AbstractC1236570iAu, X.InterfaceC1236460iAj
    public C1236830iBK LIZIZ(Context context, C1236200iAJ c1236200iAJ, C1236380iAb c1236380iAb) {
        ReturnType returnType;
        if (this.LIZ.LIZJ()) {
            boolean zLIZLLL = LIZLLL(context, c1236380iAb);
            if (!zLIZLLL) {
                c1236380iAb.LJJ = "repeat";
            }
            if (C1236480iAl.LIZIZ.LJIILJJIL()) {
                if (zLIZLLL) {
                    returnType = ReturnType.PENDING;
                } else {
                    returnType = ReturnType.BLOCK;
                }
            } else if (zLIZLLL) {
                returnType = ReturnType.PENDING;
            } else {
                returnType = ReturnType.PASS;
            }
        } else {
            C1235250i8m.LIZIZ("JumpTrafficShield", "ReconfirmDialog: Auto Confirm");
            returnType = ReturnType.PASS;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(System.identityHashCode(new Object()));
        return new C1236830iBK(name(), returnType, this.LIZ.LIZIZ(), c1236200iAJ, (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pending_traffic_session", StringBuilderCache.release(sb))));
    }
}
