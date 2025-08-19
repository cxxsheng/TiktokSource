package com.bytedance.android.livesdk.room.data;

import X.InterfaceC1445020nb7;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class LiveContext {
    public final Map<String, ? super LiveContext> LIZ = new LinkedHashMap();
    public final AbilityCenter LIZIZ = new AbilityCenter();

    public final AbilityCenter getAbilityCenter() {
        return this.LIZIZ;
    }

    public final <T extends InterfaceC1445020nb7> T LIZ(Class<T> classT) {
        Intrinsics.checkNotNullParameter(classT, "classT");
        T t2 = (T) this.LIZIZ.getAbility(classT);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(classT);
        sb.append(" is null, 没有注入，考虑是不是注入时序有问题");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final <T extends LiveContext> T LIZIZ(String businessTagId) {
        T t2;
        Intrinsics.checkNotNullParameter(businessTagId, "businessTagId");
        Object obj = ((LinkedHashMap) this.LIZ).get(businessTagId);
        if ((obj instanceof LiveContext) && (t2 = (T) obj) != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(businessTagId);
        sb.append(" is null, 没有注入，考虑是不是注入时序有问题");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final <T extends InterfaceC1445020nb7> void LIZJ(Class<T> abilityClass, T ability) {
        Intrinsics.checkNotNullParameter(abilityClass, "abilityClass");
        Intrinsics.checkNotNullParameter(ability, "ability");
        if (this.LIZIZ.getAbility(abilityClass) == null) {
            this.LIZIZ.LIZ(abilityClass, ability);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abilityClass);
        sb.append(" 已经注册过");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
