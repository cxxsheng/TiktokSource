package com.ss.android.ugc.aweme.resume;

import X.InterfaceC1659530tB6;
import Y.AConsumerS89S0100000_1;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AppResumeCheckComponent extends AbsFeedComponent {
    public static String j;
    public static boolean k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AppResumeCheckComponent";
    }

    static {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(361), 21), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(362), 21));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResumeCheckComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (k) {
            EnsureManager.ensureNotReachHere("AppResumeChecker");
            ALog.i("AppResumeChecker", "fake cold boot, do some clean work");
            k = false;
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_resume_AppFakeColdStartService = MonsterSingleTon.com_ss_android_ugc_aweme_resume_AppFakeColdStartService(false);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_resume_AppFakeColdStartService, "getServices(...)");
            Iterator it = setCom_ss_android_ugc_aweme_resume_AppFakeColdStartService.iterator();
            while (it.hasNext()) {
                ((AppFakeColdStartService) it.next()).LIZ(this.a);
            }
        }
    }
}
