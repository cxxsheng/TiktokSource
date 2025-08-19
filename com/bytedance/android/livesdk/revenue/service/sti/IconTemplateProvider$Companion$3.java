package com.bytedance.android.livesdk.revenue.service.sti;

import X.C2405631Ize;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class IconTemplateProvider$Companion$3 extends FunctionReferenceImpl implements Function1<ITiltedTempIconTemplate, C2405631Ize> {
    public static final IconTemplateProvider$Companion$3 INSTANCE = new IconTemplateProvider$Companion$3();

    public IconTemplateProvider$Companion$3() {
        super(1, C2405631Ize.class, "<init>", "<init>(Lcom/bytedance/android/livesdkapi/sti/framework/ITiltedTempIconTemplate;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C2405631Ize invoke(ITiltedTempIconTemplate p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C2405631Ize(p0);
    }
}
