package com.bytedance.squirtle.security.network;

import X.C1239070iEw;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class NormalizeUrlKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NormalizeUrlKt$charWhiteList$2) new Function0<String>() { // from class: com.bytedance.squirtle.security.network.NormalizeUrlKt$charWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return C1239070iEw.LIZLLL("sec_url_valid_query_chars", "[-_~.]");
        }
    });
}
