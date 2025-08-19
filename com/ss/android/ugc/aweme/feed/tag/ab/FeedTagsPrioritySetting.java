package com.ss.android.ugc.aweme.feed.tag.ab;

import X.C20351714dU;
import X.C20352014dX;
import X.C20352114dY;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("feed_tags_priority")
/* loaded from: classes37.dex */
public final class FeedTagsPrioritySetting {

    @Group(isDefault = true, value = "默认优先级")
    public static final C20352014dX LIZ = new C20352014dX(new C20351714dU(0, 0, 0, 0, 100000), new C20352114dY(1401, 1406, 3401, 3406, 3411, 3421, 3426, 3431, 5401, 5406, 5411, 5416, 7401, 7406, 7406, 9401, 9406, 9411, 9421, 9426, 9431, 9436, 2500, 11401, 11406, 11411, 100000));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(319));

    public static C20351714dU LIZ() {
        C20351714dU c20351714dULIZ = ((C20352014dX) LIZIZ.getValue()).LIZ();
        if (c20351714dULIZ == null) {
            return new C20351714dU(0L, 0L, 0L, 0L, 100000L);
        }
        return c20351714dULIZ;
    }

    public static C20352114dY LIZIZ() {
        C20352114dY c20352114dYLIZIZ = ((C20352014dX) LIZIZ.getValue()).LIZIZ();
        if (c20352114dYLIZIZ == null) {
            return new C20352114dY(1401L, 1406L, 3401L, 3406L, 3411L, 3421L, 3426L, 3431L, 5401L, 5406L, 5411L, 5416L, 7401L, 7406L, 7406L, 9401L, 9406L, 9411L, 9421L, 9426L, 9431L, 9436L, 2500L, 11401L, 11406L, 11411L, 100000L);
        }
        return c20352114dYLIZIZ;
    }
}
