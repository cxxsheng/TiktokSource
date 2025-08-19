package com.ss.android.ugc.aweme.wavepublish.wavetools;

import X.C0GHI;
import X.C1G59;
import X.InterfaceC620502Nk;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ALogReporter implements InterfaceC620502Nk {
    @Override // X.InterfaceC620502Nk
    public final void report(String spaceName, Map<String, String> fields) {
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(fields, "fields");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(spaceName);
        sb.append(" | ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(fields.entrySet(), null, null, null, 0, null, (AnonymousClass1) new Function1<Map.Entry<String, String>, CharSequence>() { // from class: com.ss.android.ugc.aweme.wavepublish.wavetools.ALogReporter.report.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, String> entry) {
                Map.Entry<String, String> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(it.getKey());
                sb2.append(':');
                sb2.append(it.getValue());
                return StringBuilderCache.release(sb2);
            }
        }, 31, null));
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }
}
