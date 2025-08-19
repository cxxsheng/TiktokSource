package com.bytedance.android.shopping.widget.rittag;

import android.content.Context;
import com.bytedance.android.shopping.widget.rittag.viewimpl.RitTagSplitView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class RitTagViewFactory$elementGenerators$3 extends FunctionReferenceImpl implements Function1<Context, RitTagSplitView> {
    public static final RitTagViewFactory$elementGenerators$3 INSTANCE = new RitTagViewFactory$elementGenerators$3();

    public RitTagViewFactory$elementGenerators$3() {
        super(1, RitTagSplitView.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final RitTagSplitView invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new RitTagSplitView(p0);
    }
}
