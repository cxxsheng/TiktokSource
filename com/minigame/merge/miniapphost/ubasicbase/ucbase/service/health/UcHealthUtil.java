package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.health;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UcHealthUtil extends HealthUtil {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcHealthUtil(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.minigame.merge.miniapp.game.health.util.HealthUtil
    public void exitMiniGame(FragmentActivity fragmentActivity) {
        super.exitMiniGame(fragmentActivity);
        if (fragmentActivity != null) {
            fragmentActivity.finishAndRemoveTask();
        }
    }
}
