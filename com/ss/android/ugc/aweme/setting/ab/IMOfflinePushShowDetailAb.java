package com.ss.android.ugc.aweme.setting.ab;

import X.C0W5X;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aweme_push_with_content")
/* loaded from: classes13.dex */
public final class IMOfflinePushShowDetailAb implements C0W5X {
    public static final IMOfflinePushShowDetailAb a = new IMOfflinePushShowDetailAb();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(883));
    public static volatile int c;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    public final boolean LIZ() {
        if (((Number) b.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        c = 0;
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        c = settings.Y4;
    }

    public static void LIZIZ(boolean z) {
        boolean z2 = true;
        c = !z ? 1 : 0;
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (c != 1) {
            z2 = false;
        }
        iNotificationManagerLIZ.LJJJJJL(z2);
    }
}
