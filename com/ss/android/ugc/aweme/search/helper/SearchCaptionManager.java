package com.ss.android.ugc.aweme.search.helper;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* loaded from: classes.dex */
public final class SearchCaptionManager {
    public static final SearchCaptionManager LIZ = new SearchCaptionManager();
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void cacheCaptionStatus(Aweme aweme, int i) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        if (aweme != null && (concurrentHashMap = LIZIZ) != null) {
            if (concurrentHashMap.size() > 10) {
                if (concurrentHashMap != null) {
                    concurrentHashMap.clear();
                } else {
                    return;
                }
            } else if (concurrentHashMap == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_aweme_id_");
            sb.append(aweme.getAid());
            concurrentHashMap.put(StringBuilderCache.release(sb), Integer.valueOf(i));
        }
    }
}
