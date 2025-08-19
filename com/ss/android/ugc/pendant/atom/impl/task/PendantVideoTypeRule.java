package com.ss.android.ugc.pendant.atom.impl.task;

import X.AbstractC1103060ehZ;
import X.InterfaceC1101920efj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.pendant.atom.impl.task.PendantVideoTypeRule$listener$1;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class PendantVideoTypeRule extends AbstractC1103060ehZ {
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final PendantVideoTypeRule$listener$1 LJI;
    public final String LJII;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJII;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        CampaignLogger.INSTANCE.d(this.LJII, "videoTypeRule observer");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0egf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                try {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    String str = this.a.LJII;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("videoTypeRule observer ");
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
                    if (obj == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getService not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
                    }
                    C1102960ehP currentVideoInfo = null;
                    if (!(obj instanceof InterfaceC1102510egg)) {
                        obj = null;
                    }
                    if (((InterfaceC1102510egg) obj) == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    campaignLogger.d(str, StringBuilderCache.release(sb));
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
                    if (obj2 == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getService not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb3));
                    }
                    if (!(obj2 instanceof InterfaceC1102510egg)) {
                        obj2 = null;
                    }
                    InterfaceC1102510egg interfaceC1102510egg = (InterfaceC1102510egg) obj2;
                    if (interfaceC1102510egg != null) {
                        interfaceC1102510egg.LIZ(this.a.LJI);
                    }
                    PendantVideoTypeRule$listener$1 pendantVideoTypeRule$listener$1 = this.a.LJI;
                    Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
                    if (obj3 == null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getService not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj3 instanceof InterfaceC1102510egg)) {
                        obj3 = null;
                    }
                    InterfaceC1102510egg interfaceC1102510egg2 = (InterfaceC1102510egg) obj3;
                    if (interfaceC1102510egg2 != null) {
                        currentVideoInfo = interfaceC1102510egg2.getCurrentVideoInfo();
                    }
                    pendantVideoTypeRule$listener$1.LIZ(currentVideoInfo);
                    campaignLogger.d(this.a.LJII, "videoTypeRule registerDataChangeListener");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.ta.PendantVideoTypeRule$observer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.a.LJII;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("error when register video live data ");
                    sb5.append(e);
                    ALog.e(str2, StringBuilderCache.release(sb5));
                }
            }
        });
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ege
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
                    if (obj == null) {
                        C1102220egD.LIZIZ("UGPendantServiceManager", "getService not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
                    }
                    if (!(obj instanceof InterfaceC1102510egg)) {
                        obj = null;
                    }
                    InterfaceC1102510egg interfaceC1102510egg = (InterfaceC1102510egg) obj;
                    if (interfaceC1102510egg != null) {
                        interfaceC1102510egg.LIZIZ(this.a.LJI);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.ta.PendantVideoTypeRule$removeObserver$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(this.a.LJII, "error when unregister video live data " + e);
                }
            }
        });
    }

    public PendantVideoTypeRule(List<String> mVideoTypeRule, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(mVideoTypeRule, "mVideoTypeRule");
        this.LIZLLL = mVideoTypeRule;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = new PendantVideoTypeRule$listener$1(this, z3);
        this.LJII = "PendantVideoTypeRule";
    }
}
