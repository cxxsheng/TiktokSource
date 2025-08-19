package com.bytedance.android.livesdk.revenue.service.sti;

import X.C1627940sM9;
import X.InterfaceC1627950sMA;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class IconTemplateProvider$Companion$2 extends FunctionReferenceImpl implements Function1<InterfaceC1627950sMA, C1627940sM9> {
    public static final IconTemplateProvider$Companion$2 INSTANCE = new IconTemplateProvider$Companion$2();

    public IconTemplateProvider$Companion$2() {
        super(1, C1627940sM9.class, "<init>", "<init>(Lcom/bytedance/android/livesdkapi/sti/framework/ITiltedIconTemplate;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C1627940sM9 invoke(InterfaceC1627950sMA p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C1627940sM9(p0);
    }
}
