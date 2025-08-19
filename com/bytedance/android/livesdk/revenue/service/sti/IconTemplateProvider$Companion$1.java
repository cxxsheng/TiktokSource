package com.bytedance.android.livesdk.revenue.service.sti;

import X.C1627930sM8;
import X.InterfaceC1627960sMB;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class IconTemplateProvider$Companion$1 extends FunctionReferenceImpl implements Function1<InterfaceC1627960sMB, C1627930sM8> {
    public static final IconTemplateProvider$Companion$1 INSTANCE = new IconTemplateProvider$Companion$1();

    public IconTemplateProvider$Companion$1() {
        super(1, C1627930sM8.class, "<init>", "<init>(Lcom/bytedance/android/livesdkapi/sti/framework/ICustomIconTemplate;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C1627930sM8 invoke(InterfaceC1627960sMB p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C1627930sM8(p0);
    }
}
