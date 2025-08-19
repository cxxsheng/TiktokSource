package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.module;

import X.C1206400hOF;
import android.util.SizeF;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes20.dex */
public final /* synthetic */ class AiQueryRootModuleKt$getQueryComponentConfig$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Boolean, SizeF> {
    public static final AiQueryRootModuleKt$getQueryComponentConfig$1 INSTANCE = new AiQueryRootModuleKt$getQueryComponentConfig$1();

    public AiQueryRootModuleKt$getQueryComponentConfig$1() {
        super(3, C1206400hOF.class, "getImageSizeForTitle", "getImageSizeForTitle(IIZ)Landroid/util/SizeF;", 1);
    }

    public final SizeF invoke(int i, int i2, boolean z) {
        if (i > i2) {
            return new SizeF(128.0f, 96.0f);
        }
        if (i < i2) {
            return new SizeF(96.0f, 128.0f);
        }
        return new SizeF(96.0f, 96.0f);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ SizeF invoke(Integer num, Integer num2, Boolean bool) {
        return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
    }
}
