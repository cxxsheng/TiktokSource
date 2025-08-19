package com.ss.android.ugc.aweme.profile.tab2.item_show;

import X.C974800bMh;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.experiment.ProfileVisibleItemSettings;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class PageVisibleObserver$lifeObserver$1 implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ C974800bMh a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.LIZIZ.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (ProfileVisibleItemSettings.LIZ()) {
            LIZ();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PageVisibleObserver$lifeObserver$1$onResume$1(this, null), 3, null);
        }
    }

    public final void LIZ() {
        try {
            C974800bMh c974800bMh = this.a;
            c974800bMh.LIZJ.LIZIZ.LIZ(new ALambdaS854S0100000_23(c974800bMh, 431));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.ite1.PageVisibleObserver$lifeObserver$1", "innh", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZJ("PageVisibleObserver", "onResume", e);
        }
    }

    public PageVisibleObserver$lifeObserver$1(C974800bMh c974800bMh) {
        this.a = c974800bMh;
    }
}
