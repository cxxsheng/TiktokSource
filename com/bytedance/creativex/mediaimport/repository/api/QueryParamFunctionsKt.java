package com.bytedance.creativex.mediaimport.repository.api;

import X.AbstractC567930M9c;
import X.C0MAW;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QueryParamFunctionsKt {
    public static final AbstractC567930M9c asSelection(Iterable<? extends MimeType> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        AbstractC567930M9c abstractC567930M9cMimeType = null;
        for (MimeType mimeType : iterable) {
            if (abstractC567930M9cMimeType == null || (abstractC567930M9cMimeType = or(abstractC567930M9cMimeType, mimeType)) == null) {
                abstractC567930M9cMimeType = mimeType(mimeType.getMimeType(), UnaryOperator.EQUAL);
            }
        }
        return abstractC567930M9cMimeType;
    }

    public static final AbstractC567930M9c mimeType(String args, UnaryOperator operator) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(operator, "operator");
        return C0MAW.LIZIZ("mime_type", operator, args);
    }

    public static final AbstractC567930M9c or(AbstractC567930M9c abstractC567930M9c, MimeType other) {
        Intrinsics.checkNotNullParameter(abstractC567930M9c, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return C0MAW.LIZ(abstractC567930M9c, mimeType(other.getMimeType(), UnaryOperator.EQUAL));
    }
}
