package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor;

import X.C0Z4H;
import X.C0ZHL;
import X.C881050Yaa;
import X.C881060Yab;
import X.C881090Yae;
import X.C898510Z6o;
import Y.AObjectS77S0200000_21;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.ActivityMonitorStatus;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.CardStatusMonitorModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CardStatusMonitorModule extends BaseModule {
    public AutoPlayModule d;
    public C0Z4H<C898510Z6o> e;
    public C881050Yaa f;
    public C881090Yae g;
    public int h;
    public int i = -1;
    public String j;
    public boolean k;
    public final C881060Yab l;

    /* renamed from: m, reason: collision with root package name */
    public int f9524m;
    public final Lazy n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Yab] */
    public CardStatusMonitorModule() {
        ActivityMonitorStatus activityMonitorStatus = ActivityMonitorStatus.UNKNOWN;
        this.l = new Application.ActivityLifecycleCallbacks() { // from class: X.0Yab
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                CardStatusMonitorModule cardStatusMonitorModule = this.a;
                if (cardStatusMonitorModule.h == 0) {
                    cardStatusMonitorModule.h = activity.hashCode();
                }
                CardStatusMonitorModule cardStatusMonitorModule2 = this.a;
                ActivityMonitorStatus activityMonitorStatus2 = ActivityMonitorStatus.UNKNOWN;
                cardStatusMonitorModule2.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                CardStatusMonitorModule cardStatusMonitorModule = this.a;
                int i = cardStatusMonitorModule.h;
                cardStatusMonitorModule.h = activity.hashCode();
                if (i == 0) {
                    CardStatusMonitorModule cardStatusMonitorModule2 = this.a;
                    ActivityMonitorStatus activityMonitorStatus2 = ActivityMonitorStatus.UNKNOWN;
                    cardStatusMonitorModule2.getClass();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                int iHashCode = activity.hashCode();
                CardStatusMonitorModule cardStatusMonitorModule = this.a;
                if (iHashCode == cardStatusMonitorModule.h) {
                    cardStatusMonitorModule.h = 0;
                    ActivityMonitorStatus activityMonitorStatus2 = ActivityMonitorStatus.UNKNOWN;
                    cardStatusMonitorModule.getClass();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                CardStatusMonitorModule cardStatusMonitorModule = this.a;
                int i = cardStatusMonitorModule.h;
                cardStatusMonitorModule.h = activity.hashCode();
                if (i == 0) {
                    CardStatusMonitorModule cardStatusMonitorModule2 = this.a;
                    ActivityMonitorStatus activityMonitorStatus2 = ActivityMonitorStatus.UNKNOWN;
                    cardStatusMonitorModule2.getClass();
                }
                CardStatusMonitorModule cardStatusMonitorModule3 = this.a;
                int i2 = cardStatusMonitorModule3.i;
                if (i == i2 && cardStatusMonitorModule3.h != i2) {
                    cardStatusMonitorModule3.j = activity.getClass().getName();
                    this.a.k = AccountProxyService.loginService().LJJJI(activity);
                    C0ZHL c0zhlB0 = this.a.B0();
                    if (c0zhlB0 != null && this.a.f != null) {
                        C881050Yaa.Zk1(c0zhlB0);
                    }
                    CardStatusMonitorModule cardStatusMonitorModule4 = this.a;
                    ActivityMonitorStatus activityMonitorStatus3 = ActivityMonitorStatus.UNKNOWN;
                    cardStatusMonitorModule4.getClass();
                }
            }
        };
        this.f9524m = -1;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 681));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        Application application = ApplicationHolder.getApplication();
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017c  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.CardStatusMonitorModule.onResume():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        this.o = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof AutoPlayModule)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AutoPlayModule)) {
            next = null;
        }
        this.d = (AutoPlayModule) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        this.e = (C0Z4H) obj;
        Fragment fragment = moduleContext.LIZIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = (C881050Yaa) ViewModelProviders.of(fragment).get(C881050Yaa.class);
        Fragment fragment2 = moduleContext.LIZIZ;
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        this.g = (C881090Yae) ViewModelProviders.of(fragment2).get(C881090Yae.class);
        this.i = moduleContext.LIZJ.hashCode();
        Application application = ApplicationHolder.getApplication();
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.l);
        }
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 19));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
    
        if (r0.LJIIJ() == true) goto L49;
     */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r11) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.CardStatusMonitorModule.onVideoEvent(X.19e5):void");
    }
}
