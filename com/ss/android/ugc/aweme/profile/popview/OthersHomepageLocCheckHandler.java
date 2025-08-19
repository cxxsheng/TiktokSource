package com.ss.android.ugc.aweme.profile.popview;

import X.AbstractC21647719h2;
import X.C565630M0g;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OthersHomepageLocCheckHandler implements IPizzaLocCheckHandler {
    public static volatile OthersHomepageLocCheckHandler LIZ;

    public static OthersHomepageLocCheckHandler LIZJ() {
        if (LIZ == null) {
            synchronized (OthersHomepageLocCheckHandler.class) {
                if (LIZ == null) {
                    LIZ = new OthersHomepageLocCheckHandler();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final String LIZIZ() {
        return "others_homepage";
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler
    public final boolean LIZ(String originLoc) {
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof UserProfileActivity) {
            return true;
        }
        try {
            if (!(currentActivity instanceof IMainActivity)) {
                ALog.i("PizzaPopView", "currentActivity:" + currentActivity + " not Main. id: others_homepage, originLoc:" + originLoc);
                return false;
            }
            AbstractC21647719h2.w.getClass();
            return Intrinsics.areEqual(C565630M0g.LIZ((FragmentActivity) currentActivity).getCurrentPagerName(), "page_profile");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pop1.OthersHomepageLocCheckHandler", "checkLoc", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ALog.i("PizzaPopView", "isInFeed error. message: " + thM1869exceptionOrNullimpl.getMessage() + ". cause: " + thM1869exceptionOrNullimpl.getCause());
            }
            return false;
        }
    }
}
