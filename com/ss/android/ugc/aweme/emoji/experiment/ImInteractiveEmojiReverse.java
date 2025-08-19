package com.ss.android.ugc.aweme.emoji.experiment;

import X.C032I;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("reverse_interactive_emojis")
/* loaded from: classes29.dex */
public final class ImInteractiveEmojiReverse {

    @Group(isDefault = true, value = "默认无")
    public static final C032I LIZ;
    public static final Lazy LIZIZ;

    static {
        C032I c032i = new C032I(null);
        c032i.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"猜拳", "摇筛子", "戳一戳"}));
        LIZ = c032i;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(51));
    }

    public static boolean LIZ(String str) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getApplication().isPerformancePoor() && !platformAbility.getApplication().LJIIIIZZ()) {
            Lazy lazy = LIZIZ;
            if (lazy.getValue() != null) {
                C032I c032i = (C032I) lazy.getValue();
                Intrinsics.checkNotNull(c032i);
                List<String> listLIZ = c032i.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    C032I c032i2 = (C032I) lazy.getValue();
                    Intrinsics.checkNotNull(c032i2);
                    List<String> listLIZ2 = c032i2.LIZ();
                    Intrinsics.checkNotNull(listLIZ2);
                    return CollectionsKt___CollectionsKt.contains(listLIZ2, str);
                }
            }
        }
        return false;
    }
}
