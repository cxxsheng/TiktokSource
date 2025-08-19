package com.ss.android.ugc.aweme.im.selectpanel.filters;

import X.AbstractC560050Lr6;
import X.C1845500y13;
import com.bytedance.im.core.model.Conversation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MixedFilter extends AbstractC560050Lr6<Object> {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixedFilter(RelationFilterParams parameters) {
        super(parameters);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(parameters, 800));
    }

    public final boolean LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj instanceof Conversation) {
            return ((C1845500y13) this.LIZIZ.getValue()).LIZ((Conversation) obj);
        }
        return true;
    }
}
