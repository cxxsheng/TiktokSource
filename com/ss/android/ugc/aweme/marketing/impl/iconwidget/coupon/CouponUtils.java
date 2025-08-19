package com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon;

import X.C364601Mz;
import X.C405490FoO;
import X.C783920UiJ;
import X.C783990UiQ;
import X.C784030UiU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class CouponUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(766));
    public static final ReentrantLock LIZIZ = new ReentrantLock();
    public static final ConcurrentHashMap<String, Pair<C364601Mz, Long>> LIZJ = new ConcurrentHashMap<>();

    public static boolean LIZJ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.ab1.cou17", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "ec_widget_coupon_icon", 31744, 0) != 1) {
            return false;
        }
        return true;
    }

    public static long LIZIZ() {
        long jLongValue;
        C784030UiU c784030UiULIZ;
        Long lLIZ;
        C783920UiJ.LIZ.getClass();
        C783990UiQ c783990UiQLIZIZ = C783920UiJ.LIZIZ().LIZIZ();
        if (c783990UiQLIZIZ != null && (c784030UiULIZ = c783990UiQLIZIZ.LIZ()) != null && (lLIZ = c784030UiULIZ.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 5;
        }
        return jLongValue * 60 * 1000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: Exception -> 0x008c, all -> 0x00a2, TryCatch #1 {Exception -> 0x008c, blocks: (B:3:0x000a, B:5:0x0022, B:7:0x0028, B:9:0x0040, B:10:0x0046, B:17:0x007e, B:13:0x004d, B:15:0x0060), top: B:27:0x000a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e A[Catch: Exception -> 0x008c, all -> 0x00a2, TRY_LEAVE, TryCatch #1 {Exception -> 0x008c, blocks: (B:3:0x000a, B:5:0x0022, B:7:0x0028, B:9:0x0040, B:10:0x0046, B:17:0x007e, B:13:0x004d, B:15:0x0060), top: B:27:0x000a, outer: #0 }] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C364601Mz LIZ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r12) {
        /*
            java.lang.String r0 = "desktopRequestData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            java.util.concurrent.locks.ReentrantLock r11 = com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils.LIZIZ     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            r11.lock()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.String r7 = r0.getCurUserId()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlin.Pair<X.01Mz, java.lang.Long>> r6 = com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils.LIZJ     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.Object r10 = r6.get(r7)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            kotlin.Pair r10 = (kotlin.Pair) r10     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            r4 = 1
            if (r10 == 0) goto L4d
            java.lang.Object r0 = r10.getFirst()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            if (r0 == 0) goto L4d
            long r8 = LIZIZ()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.Object r0 = r10.getSecond()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            long r2 = r2 - r0
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            r8 = 0
            if (r0 > 0) goto L4d
            java.lang.Object r0 = r10.getFirst()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            r5.element = r0     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
        L46:
            int r0 = r6.size()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            if (r0 > r4) goto L7e
            goto L7c
        L4d:
            r8 = 1
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils$getPreviewCouponData$2 r1 = new com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils$getPreviewCouponData$2     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            r0 = 0
            r1.<init>(r5, r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            kotlinx.coroutines.BuildersKt.runBlocking$default(r0, r1, r4, r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            T r2 = r5.element     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            r3.<init>(r2, r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            r6.put(r7, r3)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            goto L46
        L7c:
            if (r8 == 0) goto L88
        L7e:
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager r1 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.INSTANCE     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            java.lang.String r0 = "ug_desktop_guide"
            r1.getClass()     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
            com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility.LIZIZ(r12, r0)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> La2
        L88:
            r11.unlock()
            goto L9d
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mar.im.iconwidget.cou.CouponUtils"
            java.lang.String r2 = "getPreviewCouponData"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La2
            java.util.concurrent.locks.ReentrantLock r0 = com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils.LIZIZ
            r0.unlock()
        L9d:
            T r0 = r5.element
            X.01Mz r0 = (X.C364601Mz) r0
            return r0
        La2:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantLock r0 = com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils.LIZIZ
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils.LIZ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData):X.01Mz");
    }

    public static void LIZLLL(int i, long j, long j2) {
        ((ShopIconCouponPopupApi) LIZ.getValue()).notifyServe(new C405490FoO(Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i))).subscribeOn(Schedulers.io()).subscribe();
    }
}
