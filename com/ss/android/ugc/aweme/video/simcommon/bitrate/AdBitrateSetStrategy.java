package com.ss.android.ugc.aweme.video.simcommon.bitrate;

import X.C13CV;
import X.C13O7;
import X.C13Q8;
import X.C20049013Px;
import X.InterfaceC20043313Ns;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.simcommon.bitrate.AdBitrateSetStrategy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes36.dex */
public final class AdBitrateSetStrategy implements C13O7 {
    public static final AdBitrateSetStrategy LIZ = new AdBitrateSetStrategy();
    public static final ConcurrentHashMap<String, InterfaceC20043313Ns> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(752));

    static {
        C20049013Px.LJ().LIZJ(new C13CV() { // from class: X.13Q4
            @Override // X.C13CV
            public final void onChange() {
                AdBitrateSetStrategy adBitrateSetStrategy = AdBitrateSetStrategy.LIZ;
                ((C13Q6) AdBitrateSetStrategy.LIZJ.getValue()).LIZ(Integer.valueOf(C20049013Px.LIZLLL()));
            }
        });
    }

    public static void LIZ(List list) {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addAwemeList: ");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        StringBuilderCache.release(sb);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (aweme != null && aweme.isAd() && StringExtKt.isNotNullOrEmpty(aweme.getAid())) {
                    ConcurrentHashMap<String, InterfaceC20043313Ns> concurrentHashMap = LIZIZ;
                    if (!concurrentHashMap.containsKey(aweme.getAid())) {
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        concurrentHashMap.put(aid, C13Q8.LIZ);
                    }
                }
            }
        }
    }
}
