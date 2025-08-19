package com.bytedance.android.shopping.widget.rittag;

import X.C611990Nsg;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class RitTagViewFactory$elementGenerators$1 extends FunctionReferenceImpl implements Function1<Context, C611990Nsg> {
    public static final RitTagViewFactory$elementGenerators$1 INSTANCE = new RitTagViewFactory$elementGenerators$1();

    public RitTagViewFactory$elementGenerators$1() {
        super(1, C611990Nsg.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C611990Nsg invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C611990Nsg(p0);
    }
}
