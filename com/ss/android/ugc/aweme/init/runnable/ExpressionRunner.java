package com.ss.android.ugc.aweme.init.runnable;

import X.C027W;
import X.C720502kq;
import X.InterfaceC720602kr;
import com.bytedance.express.ExprRunner;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprResponse;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExpressionRunner implements InterfaceC720602kr {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ExpressionRunner$runner$2) new Function0<ExprRunner>() { // from class: com.ss.android.ugc.aweme.init.runnable.ExpressionRunner$runner$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ExprRunner invoke() {
            return new ExprRunner(20, new FunctionManager());
        }
    });

    @Override // X.InterfaceC720602kr
    public final C720502kq LIZ(String expr, final Map<String, ? extends Object> params) {
        boolean z;
        Intrinsics.checkNotNullParameter(expr, "expr");
        Intrinsics.checkNotNullParameter(params, "params");
        ExprResponse exprResponseLIZ = ((ExprRunner) this.LIZIZ.getValue()).LIZ(new C027W(params) { // from class: X.02ko
            public final Map<String, Object> LIZ;

            @Override // X.C027W
            public final Operator LIZ(String str) {
                return null;
            }

            @Override // X.C027W
            public final Func getFunc(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(params, "bcmParams");
                this.LIZ = params;
            }

            @Override // X.C027W
            public final Object getValue(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.LIZ.get(key);
            }
        }, expr);
        if (exprResponseLIZ.getCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        return new C720502kq(z, exprResponseLIZ.getResult());
    }
}
