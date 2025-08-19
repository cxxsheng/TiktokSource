package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.module;

import X.C01I3;
import X.C1206400hOF;
import android.util.SizeF;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes20.dex */
public final /* synthetic */ class AiQueryRootModuleKt$getQueryComponentConfig$2 extends FunctionReferenceImpl implements Function3<Integer, Integer, Boolean, SizeF> {
    public static final AiQueryRootModuleKt$getQueryComponentConfig$2 INSTANCE = new AiQueryRootModuleKt$getQueryComponentConfig$2();

    public AiQueryRootModuleKt$getQueryComponentConfig$2() {
        super(3, C1206400hOF.class, "getImageSize", "getImageSize(IIZ)Landroid/util/SizeF;", 1);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ SizeF invoke(Integer num, Integer num2, Boolean bool) {
        return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
    }

    public final SizeF invoke(int i, int i2, boolean z) {
        if (C01I3.LIZ()) {
            if (i > i2) {
                return new SizeF(128.0f, 96.0f);
            }
            if (i < i2) {
                return new SizeF(96.0f, 128.0f);
            }
            return new SizeF(96.0f, 96.0f);
        }
        if (z) {
            if (i > i2) {
                return new SizeF(160.0f, 120.0f);
            }
            if (i < i2) {
                return new SizeF(120.0f, 160.0f);
            }
            return new SizeF(120.0f, 120.0f);
        }
        if (i > i2) {
            return new SizeF(200.0f, 150.0f);
        }
        if (i < i2) {
            return new SizeF(150.0f, 200.0f);
        }
        return new SizeF(150.0f, 150.0f);
    }
}
