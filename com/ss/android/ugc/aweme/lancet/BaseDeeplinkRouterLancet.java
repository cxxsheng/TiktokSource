package com.ss.android.ugc.aweme.lancet;

import X.C1BQP;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class BaseDeeplinkRouterLancet {
    public Intent buildIntentLancet(String str, Map<String, Object> map, Context context) {
        Intent intent = (Intent) Origin.call();
        try {
            C1BQP.LJIIJ(intent, Uri.parse(str), "BaseDeeplinkRouter_");
            return intent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.BaseDeeplinkRouterLancet", "buildIntentLancet", "java/lang/Throwable", ProfileManager.VERSION);
            return intent;
        }
    }
}
