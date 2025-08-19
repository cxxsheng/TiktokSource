package com.ss.android.ugc.aweme.sidebar.business.activity;

import X.C0XF7;
import X.C1BQX;
import X.C849520XEd;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.tips.manager.SideBarDotTimeManager;
import com.ss.android.ugc.aweme.sidebar.tips.manager.SideBarTitleTimeManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ActivitySideBarEntryComponent extends BaseSideBarEntranceComponent {
    public SideBarTitleTimeManager f;
    public SideBarDotTimeManager g;
    public C0XF7 h;
    public final CompositeDisposable i;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILL() {
        this.i.dispose();
        SideBarTitleTimeManager sideBarTitleTimeManager = this.f;
        if (sideBarTitleTimeManager != null) {
            sideBarTitleTimeManager.LIZ();
        }
        SideBarDotTimeManager sideBarDotTimeManager = this.g;
        if (sideBarDotTimeManager != null) {
            sideBarDotTimeManager.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        if (!this.a.LIZLLL.isEmpty() && this.h == null) {
            Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(this, 8)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 57));
            Intrinsics.checkNotNull(disposableSubscribe);
            LJIJI(disposableSubscribe);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIL() {
        boolean z;
        if (!LIZIZ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XF3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0XF5 c0xf5LJ = this.a.LJ();
                    if (c0xf5LJ != null) {
                        c0xf5LJ.LJI(this.a.a.LIZIZ);
                    }
                }
            });
            return;
        }
        if (this.a.LIZLLL.get("dot_tip_config") != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.g == null && !z) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1bqx.getClass();
                PLog.LJFF("ActivitySideBarEntryComponent", "no dot tip config");
                return;
            }
            return;
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(this, 7)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 56));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJIJI(disposableSubscribe);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        long jLongValue;
        long jLongValue2;
        if (this.a.LIZLLL.isEmpty()) {
            return false;
        }
        try {
            Long lLJ = FormatExtensionKtKt.LJ("start_time", this.a.LIZLLL);
            if (lLJ != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLJ2 = FormatExtensionKtKt.LJ("end_time", this.a.LIZLLL);
            if (lLJ2 != null) {
                jLongValue2 = lLJ2.longValue();
            } else {
                jLongValue2 = 0;
            }
            long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            if (serverTime <= 0) {
                TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            }
            if (jLongValue > 0) {
                if (jLongValue2 <= 0 || jLongValue > serverTime || serverTime >= jLongValue2) {
                    return false;
                }
            } else {
                if (jLongValue != 0) {
                    return false;
                }
                if (jLongValue2 > 0) {
                    if (serverTime >= jLongValue2) {
                        return false;
                    }
                } else if (jLongValue2 != 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.bu.act.act64", "canlobenv1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canLoadByEnvironment():");
            sb.append(e);
            c1bqx.LIZ("ActivitySideBarEntryComponent", StringBuilderCache.release(sb));
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivitySideBarEntryComponent(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new CompositeDisposable();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 725));
    }
}
