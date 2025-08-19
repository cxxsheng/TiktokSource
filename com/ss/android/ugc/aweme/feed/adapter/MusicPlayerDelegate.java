package com.ss.android.ugc.aweme.feed.adapter;

import X.C01VX;
import X.C08ES;
import X.C1114440ezv;
import X.C1675980tbd;
import X.C1675990tbe;
import X.C20078413aV;
import X.InterfaceC1114450ezw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class MusicPlayerDelegate {
    public final InterfaceC1114450ezw LIZ;
    public final Lazy LIZIZ;
    public final C20078413aV LIZJ;
    public boolean LIZLLL;
    public CompositeDisposable LJ;
    public boolean LJFF;

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public final void LIZ() {
        LIZIZ(0);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Subscribe
    public final void onMusicFeedEvent(C1675990tbe event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZLLL) {
            return;
        }
        int i = event.LIZ;
        if (i != 0) {
            if (i == 1) {
                LIZIZ(3);
                return;
            }
            return;
        }
        LIZIZ(2);
    }

    @Subscribe
    public final void onHalfChatEvent(C08ES c08es) {
        if (c08es == null) {
            return;
        }
        int i = c08es.LIZ;
        if (i == 0) {
            if (this.LIZLLL) {
                this.LJFF = true;
                this.LIZLLL = false;
                LIZIZ(2);
                return;
            }
            return;
        }
        if (i != 3 || !this.LJFF) {
            return;
        }
        this.LJFF = false;
        this.LIZLLL = true;
        LIZIZ(3);
    }

    public MusicPlayerDelegate(InterfaceC1114450ezw playerHost) {
        Intrinsics.checkNotNullParameter(playerHost, "playerHost");
        this.LIZ = playerHost;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 269));
        this.LIZIZ = lazy;
        C01VX.LIZ().createSimKit().getClass();
        C20078413aV c20078413aV = new C20078413aV(new C1675980tbd());
        c20078413aV.LJI("MusicPlayerDelegate", CollectionsKt__CollectionsJVMKt.listOf(lazy.getValue()));
        this.LIZJ = c20078413aV;
        this.LJ = new CompositeDisposable();
    }

    public final void LIZIZ(int i) {
        RelationLog.i("MusicPlayerDelegate", "operatePlayer: action=" + i);
        if (this.LJFF && i == 3) {
            return;
        }
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    this.LIZJ.release();
                                    this.LIZLLL = false;
                                    return;
                                }
                                return;
                            }
                            this.LIZJ.stop();
                            return;
                        }
                        this.LIZJ.resume();
                        return;
                    }
                    this.LIZJ.pause();
                    return;
                }
                this.LIZJ.LIZ((C1114440ezv) this.LIZIZ.getValue());
                return;
            }
            this.LIZJ.LIZLLL(this.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.mus106", "opepla", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("MusicPlayerDelegate", e.getStackTrace().toString());
        }
    }
}
