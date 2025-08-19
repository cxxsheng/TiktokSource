package com.ss.android.ugc.aweme.recuser.core.adapter;

import X.AbstractC192319105q;
import X.C0FFU;
import X.C1299160jnr;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;

/* loaded from: classes33.dex */
public final class RecUserAdapter$mainPartGridLayoutInfoProvider$2$1 implements C0FFU {
    public final Lazy a;
    public final Lazy b;

    @Override // X.C0FFU
    public final GridLayoutManager.SpanSizeLookup LJJJLZIJ() {
        return (GridLayoutManager.SpanSizeLookup) this.a.getValue();
    }

    @Override // X.C0FFU
    public final AbstractC192319105q LLJILLL() {
        return (AbstractC192319105q) this.b.getValue();
    }

    @Override // X.C0FFU
    public final int getSpanCount() {
        int i;
        int i2 = C1299160jnr.LIZ;
        int i3 = 0;
        do {
            i3++;
            i = i3 - 1;
        } while ((C1299160jnr.LIZLLL * i3) + (C1299160jnr.LIZIZ * i) + (C1299160jnr.LIZ * 2) <= UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()));
        return i;
    }

    public RecUserAdapter$mainPartGridLayoutInfoProvider$2$1(RecUserAdapter recUserAdapter) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(623));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(recUserAdapter, 645));
    }
}
