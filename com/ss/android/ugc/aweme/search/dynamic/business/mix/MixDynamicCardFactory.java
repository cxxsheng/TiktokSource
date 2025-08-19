package com.ss.android.ugc.aweme.search.dynamic.business.mix;

import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class MixDynamicCardFactory extends GenericDynamicCardFactory {
    public final Lazy LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixDynamicCardFactory(DynamicDocument document) {
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(document, 971));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJI(com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r7) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.mix.MixDynamicCardFactory.LJI(com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData):java.lang.String");
    }
}
