package com.ss.android.ugc.aweme.utils;

import X.C840820Wrt;
import Y.ATListenerS6S0100002_4;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.IAppMonitorAbility;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ViewExtentionKt {
    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS6S0100002_4(view, 0.75f, 0));
    }

    public static final int getResToColor(int i) {
        IAppMonitorAbility iAppMonitorAbilityLIZJ = AppMonitorAbility.LIZJ();
        Intrinsics.checkNotNull(iAppMonitorAbilityLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppMonitorAbility");
        Context currentActivity = iAppMonitorAbilityLIZJ.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = C840820Wrt.LIZJ();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, i);
    }

    public static final void LIZIZ(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
