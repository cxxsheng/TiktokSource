package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C097Y;
import Y.AObjectS144S0100000_4;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;

/* loaded from: classes45.dex */
public final class LandscapeFeedCachePresenter extends LandscapeActivityBasePresenter {
    public boolean g;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        Y(U().q, new AObjectS144S0100000_4(this, 124));
        Y(U().i, new AObjectS144S0100000_4(this, 125));
        Y(V().B, new Observer() { // from class: X.08zl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LandscapeFeedCacheManager.LIZ.getClass();
                LandscapeFeedCacheManager.LIZJ((String) obj);
            }
        });
        C097Y.LIZ(QPresenterKt.LIZ(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.DEFAULT, new LandscapeFeedCachePresenter$onBind$4(this, null));
        C097Y.LIZ(QPresenterKt.LIZ(this), EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new LandscapeFeedCachePresenter$onBind$5(this, null));
        Y(V().B, new AObjectS144S0100000_4(this, 126));
    }

    public final void b0(String str) {
        Object objCreateFailure;
        FragmentActivity fragmentActivity;
        try {
            fragmentActivity = (FragmentActivity) getQContext().activityNullable();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.pre.act.lan43", "stca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (fragmentActivity == null || fragmentActivity.isFinishing() || V().Bl1()) {
            return;
        }
        LandscapeFeedCacheManager landscapeFeedCacheManager = LandscapeFeedCacheManager.LIZ;
        List<LandscapeFeedItem> list = V().jl1().getList();
        landscapeFeedCacheManager.getClass();
        LandscapeFeedCacheManager.LIZLLL(str, list);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
