package com.ss.android.ugc.aweme.im.streak.pet.util;

import X.C15NB;
import X.C15NF;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatRoomStreakDataCache {
    public static final Map<String, C15NB> LIZ = new LinkedHashMap();

    public static C15NB LIZIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return (C15NB) ((LinkedHashMap) LIZ).get(conversationId);
    }

    public static void LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new ALambdaS85S1000000_34(conversationId, 19));
    }
}
