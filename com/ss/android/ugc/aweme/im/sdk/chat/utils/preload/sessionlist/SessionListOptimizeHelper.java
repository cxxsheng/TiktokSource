package com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist;

import X.AbstractC1334170kiK;
import X.AbstractC1864240yVH;
import X.C08D7;
import X.C1149760fut;
import X.C1300930jqi;
import X.C1737100vCD;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C1859030yMs;
import X.C1864210yVE;
import X.C1864230yVG;
import X.C568800MCl;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.utils.SnapBoostEnterConvUtil;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImSnapFilePreciseOptExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionListOptimizeHelper {
    public static volatile boolean LIZ;
    public static volatile boolean LIZLLL;
    public static boolean LIZIZ = true;
    public static int LIZJ = -1;
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    public static void LIZJ() {
        IIMXRtcProxy xrtcProxy;
        if (!C568800MCl.LJ()) {
            return;
        }
        if (LIZIZ) {
            LIZIZ = false;
            if (((C1737100vCD) ImSnapFilePreciseOptExp.LIZIZ.getValue()).LIZIZ()) {
                SnapBoostEnterConvUtil.LIZLLL("snap_boost_launch_im");
            } else {
                LIZLLL(C1859030yMs.class);
                LIZLLL(C1864210yVE.class);
                LIZLLL(NewSessionListAdapter.class);
                LIZLLL(AbstractC1334170kiK.class);
                LIZLLL(C1854550yFe.class);
                C1754270vdu.LIZIZ().LJIJJ();
            }
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJIL();
            xrtcProxy.LJJJJI(1, null, null);
        }
    }

    public static void LIZLLL(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload instance=");
        sb.append(obj);
        IMLog.LIZIZ("SessionListHelper", StringBuilderCache.release(sb));
    }

    public static void LJ(Activity activity) {
        IIMXRtcProxy xrtcProxy;
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload preloadSessionListClazz loadOnce=");
        sb.append(LIZLLL);
        sb.append(",coldBoot:");
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(String.valueOf(jCurrentTimeMillis - platformAbility.getBootLog().LIZIZ()));
        IMLog.i("ImLog_Preloader", StringBuilderCache.release(sb));
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        int i = C08D7.LIZ;
        if ((i & 8) == 8 && !((C1737100vCD) ImSnapFilePreciseOptExp.LIZIZ.getValue()).LIZIZ()) {
            Observable.just("").subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(activity, 232), 42), new AConsumerS123S0100000_36((Function1) AFLambdaS377S0000000_19.get$arr$(379), 42));
        }
        if ((i & 1) == 1) {
            LIZJ();
            LJFF(2, activity);
            return;
        }
        if (platformAbility.getPerfOpt().LJ()) {
            LIZJ();
            return;
        }
        C568800MCl.LJ();
        platformAbility.getLayoutInflater().LIZIZ();
        LIZLLL(C1859030yMs.class);
        LIZLLL(C1864210yVE.class);
        LIZLLL(NewSessionListAdapter.class);
        LIZLLL(AbstractC1334170kiK.class);
        LIZLLL(C1854550yFe.class);
        C1754270vdu.LIZIZ().LJIJJ();
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy == null || (xrtcProxy = proxy.getXrtcProxy()) == null) {
            return;
        }
        platformAbility.getXrtcAwemeService().LJJJIL();
        xrtcProxy.LJJJJI(1, null, null);
    }

    public static boolean LIZ(Context context, String nitaTag) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        if ((context instanceof Activity) && PlatformAbility.LIZIZ.getPerfOpt().LJ() && Nita.INSTANCE.hasNitaView(nitaTag)) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(int i, Activity activity) {
        boolean zIsDestroyed;
        Object objLJJIFFI;
        if (LIZ) {
            return false;
        }
        LIZ = true;
        if (activity.isFinishing()) {
            zIsDestroyed = true;
        } else {
            zIsDestroyed = activity.isDestroyed();
        }
        if (zIsDestroyed) {
            PlatformAbility.LIZIZ.getPerfOpt().LJJJJL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[message] preloadView ");
            sb.append(i);
            sb.append(' ');
            sb.append(activity);
            sb.append(" finish...");
            IMLog.i("NitaApp", StringBuilderCache.release(sb));
            return false;
        }
        if (LIZJ == -1) {
            LIZJ = PlatformAbility.LIZIZ.getLayoutInflater().LIZ();
        }
        if (LIZJ == 2) {
            objLJJIFFI = PlatformAbility.LIZIZ.getCommonFeed().LJJIFFI();
        } else {
            objLJJIFFI = C1300930jqi.LIZ;
        }
        PlatformAbility.LIZIZ.getPerfOpt().LJJJJL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[message] action:$");
        sb2.append(i);
        sb2.append(" preloadView [");
        sb2.append(LIZIZ);
        sb2.append("][");
        sb2.append(LIZJ);
        sb2.append("] ");
        sb2.append(objLJJIFFI);
        sb2.append(' ');
        sb2.append(activity);
        IMLog.i("NitaApp", StringBuilderCache.release(sb2));
        int i2 = MessagesFragment3.z;
        C1864230yVG c1864230yVG = C1864230yVG.LIZ;
        if (!C1864230yVG.LIZJ && !C1149760fut.LIZ) {
            synchronized (c1864230yVG) {
                if (!C1864230yVG.LIZJ && !C1149760fut.LIZ) {
                    C1864230yVG.LIZJ = true;
                    for (AbstractC1864240yVH abstractC1864240yVH : C1864230yVG.LIZIZ) {
                        if (!C1149760fut.LIZ) {
                            abstractC1864240yVH.LIZLLL(activity);
                        }
                    }
                } else {
                    IMLog.i("duplicate preload ignore2");
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("duplicate preload ignore1 hasPreloadView=");
            sb3.append(C1864230yVG.LIZJ);
            sb3.append(" isFirstFrameFinish=");
            sb3.append(C1149760fut.LIZ);
            IMLog.i(StringBuilderCache.release(sb3));
        }
        c1864230yVG.LIZIZ(activity);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View LIZIZ(android.content.Context r6, int r7, android.view.ViewGroup r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "nitaTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = X.C08D7.LIZ
            r1 = 2
            r0 = r0 & 2
            r5 = 1
            r4 = 0
            if (r0 != r1) goto L4c
            r0 = 1
            r3 = 0
            if (r0 == 0) goto L4c
            boolean r0 = LIZ(r6, r9)
            if (r0 == 0) goto L4c
            com.bytedance.nita.Nita r0 = com.bytedance.nita.Nita.INSTANCE
            com.bytedance.nita.api.INitaView r2 = r0.getNitaView(r9)
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.app.Activity r1 = (android.app.Activity) r1
            r2.getClass()
            android.view.View r1 = X.C1680320tid.LIZ(r2, r7, r1, r5)
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r0 == 0) goto L5c
            if (r1 == 0) goto L46
            android.content.Context r3 = r1.getContext()
        L46:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5c
        L4c:
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r7, r8, r4)
        L58:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            return r1
        L5c:
            if (r1 != 0) goto L58
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.SessionListOptimizeHelper.LIZIZ(android.content.Context, int, android.view.ViewGroup, java.lang.String):android.view.View");
    }
}
