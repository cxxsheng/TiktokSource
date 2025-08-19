package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C357840Dtj;
import android.content.Context;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class OrderCommonHeaderShowMenuFunction extends C0E64 {
    public final C0E16 LIZ;
    public final Context LIZIZ;
    public final YaTaInstance LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public Function0<Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Pair] */
    @Override // X.C0E64
    public final C0E66 LIZJ(final C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Pair(Boolean.TRUE, null);
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.LJI(), "OrderCommonHeaderShowMenuFunction-doExecuteSync", new Function0<Unit>() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonHeaderShowMenuFunction$onExecuteSync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0165  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0169  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x016f  */
            /* JADX WARN: Type inference failed for: r2v23, types: [T, kotlin.Pair] */
            /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 750
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonHeaderShowMenuFunction$onExecuteSync$1.invoke():java.lang.Object");
            }
        });
        if (((Boolean) ((Pair) objectRef.element).getFirst()).booleanValue()) {
            return C0E67.LIZJ(false, null, null, 7);
        }
        return C0E67.LIZ(false, false, (String) ((Pair) objectRef.element).getSecond(), null, null, 57);
    }

    public OrderCommonHeaderShowMenuFunction(C0E16 ability, Context context, YaTaInstance yaTaInstance) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = ability;
        this.LIZIZ = context;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = C357840Dtj.LIZIZ(Integer.valueOf(NitaOptAB.OPEN_ALL));
        this.LJ = C357840Dtj.LIZIZ(52);
    }
}
