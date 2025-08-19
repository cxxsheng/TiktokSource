package com.ss.android.ugc.aweme.feed.cache.loader.store.inspector;

import X.InterfaceC1240210iGm;
import com.bytedance.keva.Keva;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MDLDownloadRecorder implements InterfaceC1240210iGm {
    public static final MDLDownloadRecorder LIZ = new MDLDownloadRecorder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MDLDownloadRecorder$repo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.inspector.MDLDownloadRecorder$repo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("cache_mdl_download_record");
        }
    });
    public static final Set<String> LIZJ = new LinkedHashSet();

    public final Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public final synchronized void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        LIZJ.remove(str);
        LIZIZ().erase(str);
    }

    @Override // X.InterfaceC1240210iGm
    public final synchronized void LJIIIIZZ(List<String> keepRosters) {
        Intrinsics.checkNotNullParameter(keepRosters, "keepRosters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : keepRosters) {
            int i = LIZ.LIZIZ().getInt(str, 0);
            if (i > 0) {
                linkedHashMap.put(str, Integer.valueOf(i));
            }
        }
        LIZIZ().clear();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            LIZ.LIZIZ().storeInt((String) entry.getKey(), ((Number) entry.getValue()).intValue());
        }
    }
}
