package com.ss.android.ugc.aweme.feed.danmaku;

import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterAbilityService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class DanmakuHunterServiceImpl implements IHunterAbilityService {
    public static volatile DanmakuHunterServiceImpl LIZ;

    public static DanmakuHunterServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DanmakuHunterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DanmakuHunterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbilityService
    public final List<IHunterAbility> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new DanmakuRefreshAbility());
    }
}
