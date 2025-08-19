package com.ss.android.ugc.aweme.playlet.tab.landing;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class PlayletSingleTabContinuePlayService implements IContinuePlayService {
    public static final Map<String, Pair<Boolean, Long>> LIZ = new LinkedHashMap();
    public static volatile PlayletSingleTabContinuePlayService LIZIZ;

    public static PlayletSingleTabContinuePlayService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PlayletSingleTabContinuePlayService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayletSingleTabContinuePlayService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Map<String, Pair<Boolean, Long>> map = LIZ;
            Pair pair = (Pair) ((LinkedHashMap) map).get(aid);
            if ((pair == null || !((Boolean) pair.getFirst()).booleanValue() || TextUtils.equals("textureAvailable", "textureAvailable")) && TextUtils.equals(str, "homepage_playlet_stream")) {
                map.remove(aid);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        String aid;
        Pair pair;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
            Pair pair2 = (Pair) linkedHashMap.get(aid);
            if ((pair2 == null || !((Boolean) pair2.getFirst()).booleanValue() || TextUtils.equals(str2, "textureAvailable")) && TextUtils.equals(str, "homepage_playlet_stream") && (pair = (Pair) linkedHashMap.get(aid)) != null) {
                return ((Number) pair.getSecond()).longValue();
            }
            return -1L;
        }
        return -1L;
    }
}
