package com.ss.android.ugc.aweme.services.composer.edit;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InfoStickerConfigCompatPoll {
    public static final InfoStickerConfigCompatPoll INSTANCE = new InfoStickerConfigCompatPoll();
    public static Map<String, Pair<Effect, Effect>> compatEffectMap = new LinkedHashMap();

    public final Map<String, Pair<Effect, Effect>> getCompatEffectMap() {
        return compatEffectMap;
    }

    public final void setCompatEffectMap(Map<String, Pair<Effect, Effect>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        compatEffectMap = map;
    }
}
