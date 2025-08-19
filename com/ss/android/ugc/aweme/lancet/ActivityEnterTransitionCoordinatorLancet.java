package com.ss.android.ugc.aweme.lancet;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class ActivityEnterTransitionCoordinatorLancet {
    public void onStop() {
        Origin.callVoid();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) This.get()).getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.act45", "osto", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
