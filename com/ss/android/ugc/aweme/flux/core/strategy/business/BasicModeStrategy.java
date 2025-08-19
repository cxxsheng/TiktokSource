package com.ss.android.ugc.aweme.flux.core.strategy.business;

import X.C791450UuS;
import X.C791740Uuv;
import X.InterfaceC791320UuF;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BasicModeStrategy implements InterfaceC791320UuF<C791740Uuv> {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{FluxComponentId.NICKNAME.getValue(), FluxComponentId.MENSA.getValue(), FluxComponentId.AVATAR.getValue(), FluxComponentId.DIGG.getValue(), FluxComponentId.COMMENT.getValue(), FluxComponentId.COLLECT.getValue(), FluxComponentId.SHARE.getValue(), FluxComponentId.MUSIC_COVER_BLOCK.getValue(), FluxComponentId.MUSIC_COVER.getValue(), FluxComponentId.MUSIC_TITLE.getValue()});

    @Override // X.InterfaceC791320UuF
    public final boolean LIZIZ(C791740Uuv data) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(data, "data");
        C791450UuS c791450UuS = data.b;
        if (c791450UuS != null && (videoItemParams = c791450UuS.LIZ) != null && videoItemParams.isBasicMode) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC791320UuF
    public final Map LIZ(C791740Uuv data, Map map) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(map, "map");
        CollectionsKt__MutableCollectionsKt.retainAll(map.entrySet(), AFLambdaS377S0000000_19.get$arr$(346));
        return map;
    }
}
