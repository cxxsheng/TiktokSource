package com.ss.android.ugc.pendant.atom.impl;

import X.InterfaceC1102200egB;
import X.InterfaceC1127930fLg;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PageAtomService implements InterfaceC1127930fLg {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(585));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PageAtomService$urlListeners$2) new Function0<CopyOnWriteArrayList<Function1<? super String, ? extends Unit>>>() { // from class: com.ss.android.ugc.pendant.atom.impl.PageAtomService$urlListeners$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ CopyOnWriteArrayList<Function1<? super String, ? extends Unit>> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    });
    public final ArrayList<Disposable> LIZJ;

    @Override // X.InterfaceC1127930fLg
    public final Activity getCurrentActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    public final CopyOnWriteArrayList<InterfaceC1102200egB> LIZIZ() {
        return (CopyOnWriteArrayList) this.LIZ.getValue();
    }

    public PageAtomService() {
        ArrayList<Disposable> arrayList = new ArrayList<>();
        this.LIZJ = arrayList;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        arrayList.add(appMonitor.getActivityCreatedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 281), 150)));
        arrayList.add(appMonitor.getActivityStartedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 282), 150)));
        arrayList.add(appMonitor.getActivityResumedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 283), 150)));
        arrayList.add(appMonitor.getActivityPausedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 284), 150)));
        arrayList.add(appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 285), 150)));
    }

    @Override // X.InterfaceC1127930fLg
    public final void LIZ(InterfaceC1102200egB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ().add(listener);
    }

    public final void LIZJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                ((Function1) it.next()).invoke(url);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.pag18", "seur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
