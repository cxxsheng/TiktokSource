package com.ss.android.ugc.pendant.atom.impl.task;

import X.AbstractC1103060ehZ;
import X.C1101940efl;
import X.InterfaceC1101920efj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.atom.impl.task.PendantVideoProgressRule$listener$1;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class PendantVideoProgressRule extends AbstractC1103060ehZ {
    public final C1101940efl LIZLLL;
    public final HashSet<String> LJ;
    public final PendantVideoProgressRule$listener$1 LJFF;
    public final String LJI;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJI;
    }

    public PendantVideoProgressRule(C1101940efl mVideoProgressRule) {
        Intrinsics.checkNotNullParameter(mVideoProgressRule, "mVideoProgressRule");
        this.LIZLLL = mVideoProgressRule;
        this.LJ = new HashSet<>();
        this.LJFF = new PendantVideoProgressRule$listener$1(this);
        this.LJI = "PendantVideoProgressRule";
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0efm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                    if (obj == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getService not found: ");
                        sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
                    }
                    C1102740eh3 c1102740eh3LIZLLL = null;
                    if (!(obj instanceof InterfaceC1102270egI)) {
                        obj = null;
                    }
                    InterfaceC1102270egI interfaceC1102270egI = (InterfaceC1102270egI) obj;
                    if (interfaceC1102270egI != null) {
                        interfaceC1102270egI.LIZ(this.a.LJFF);
                    }
                    PendantVideoProgressRule$listener$1 pendantVideoProgressRule$listener$1 = this.a.LJFF;
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                    if (obj2 == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getService not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (!(obj2 instanceof InterfaceC1102270egI)) {
                        obj2 = null;
                    }
                    InterfaceC1102270egI interfaceC1102270egI2 = (InterfaceC1102270egI) obj2;
                    if (interfaceC1102270egI2 != null) {
                        c1102740eh3LIZLLL = interfaceC1102270egI2.LIZLLL();
                    }
                    pendantVideoProgressRule$listener$1.LIZ(c1102740eh3LIZLLL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.ta.PendantVideoProgressRule$observer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    String str = this.a.LJI;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("error when register player status live data ");
                    sb3.append(e);
                    ALog.e(str, StringBuilderCache.release(sb3));
                }
            }
        });
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0efn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                    if (obj == null) {
                        C1102220egD.LIZIZ("UGPendantServiceManager", "getService not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                    }
                    if (!(obj instanceof InterfaceC1102270egI)) {
                        obj = null;
                    }
                    InterfaceC1102270egI interfaceC1102270egI = (InterfaceC1102270egI) obj;
                    if (interfaceC1102270egI != null) {
                        interfaceC1102270egI.LJ(this.a.LJFF);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.ta.PendantVideoProgressRule$removeObserver$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(this.a.LJI, "error when register player status live data " + e);
                }
            }
        });
    }
}
