package com.bytedance.squirtle.security.jump.consumer;

import X.C1236380iAb;
import X.C1236860iBN;
import X.InterfaceC1236890iBQ;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UserReconfirmTrigger {
    public final ConcurrentHashMap<String, WeakReference<InterfaceC1236890iBQ>> LIZ = new ConcurrentHashMap<>();
    public final List<InterfaceC1236890iBQ> LIZIZ;
    public final C1236860iBN LIZJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0iBN] */
    public UserReconfirmTrigger() {
        List<InterfaceC1236890iBQ> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkExpressionValueIsNotNull(listSynchronizedList, "Collections.synchronized…OnUserTriggerListener>())");
        this.LIZIZ = listSynchronizedList;
        this.LIZJ = new InterfaceC1236890iBQ() { // from class: X.0iBN
            @Override // X.InterfaceC1236890iBQ
            public final void LIZ(C1236380iAb c1236380iAb, boolean z) {
                Activity currentActivity;
                if (!z && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                    TransmitHandler transmitHandler = CreditIntentFactory.LIZ;
                    new CreditIntentFactory.CreditIntent(c1236380iAb.LIZIZ).LIZ(currentActivity);
                }
            }
        };
    }

    public final void LIZ(final C1236380iAb c1236380iAb, final boolean z) {
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.squirtle.security.jump.consumer.UserReconfirmTrigger$notifyUserHit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1236890iBQ interfaceC1236890iBQ;
                UserReconfirmTrigger userReconfirmTrigger = this.this$0;
                WeakReference<InterfaceC1236890iBQ> weakReferenceRemove = userReconfirmTrigger.LIZ.remove(c1236380iAb.LJJIFFI);
                if (weakReferenceRemove == null || (interfaceC1236890iBQ = weakReferenceRemove.get()) == null) {
                    interfaceC1236890iBQ = userReconfirmTrigger.LIZJ;
                }
                interfaceC1236890iBQ.LIZ(c1236380iAb, z);
                return Unit.INSTANCE;
            }
        });
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iBO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<T> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC1236890iBQ) it.next()).LIZ(c1236380iAb, z);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.con37.UserReconfirmTrigger$notifyUserHit$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        });
    }
}
