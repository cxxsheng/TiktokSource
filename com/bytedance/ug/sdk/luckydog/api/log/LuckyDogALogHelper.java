package com.bytedance.ug.sdk.luckydog.api.log;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes19.dex */
public final class LuckyDogALogHelper {
    public static final /* synthetic */ KProperty[] LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final Lazy LJFF;
    public static final LuckyDogALogHelper LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyDogALogHelper.class), "logHandler", "getLogHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJI = new LuckyDogALogHelper();
        LIZIZ = true;
        LIZLLL = true;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(106));
    }

    public static void LIZ(final int i, final String str, final String str2, final Throwable th) {
        boolean pref;
        boolean pref2;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJIJJ && LuckyDogApiConfigManager.INSTANCE.getAppContext() != null) {
            if (LJ) {
                pref2 = LIZLLL;
            } else {
                pref2 = SharePrefHelper.getInstance().getPref("enable_alog", Boolean.TRUE);
                LIZLLL = pref2;
                LJ = true;
            }
            if (!pref2) {
                return;
            }
        }
        LuckyDogSDKApiManager luckyDogSDKApiManager2 = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager2, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager2.LJIJJ && LuckyDogApiConfigManager.INSTANCE.getAppContext() != null) {
            if (LIZJ) {
                pref = LIZIZ;
            } else {
                pref = SharePrefHelper.getInstance().getPref("enable_async_alog", Boolean.TRUE);
                LIZIZ = pref;
                LIZJ = true;
            }
            if (pref) {
                try {
                    Lazy lazy = LJFF;
                    KProperty[] kPropertyArr = LIZ;
                    ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.0g8M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                            int i2 = i;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("LUCKY_DOG_ALOG_");
                            sb.append(str);
                            luckyDogApiConfigManager.onALogEvent(i2, StringBuilderCache.release(sb), str2, th);
                        }
                    });
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.log.LuckyDogALogHelper", "reportALogInner", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LUCKY_DOG_ALOG_");
                    sb.append(str);
                    luckyDogApiConfigManager.onALogEvent(i, StringBuilderCache.release(sb), str2, th2);
                    return;
                }
            }
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager2 = LuckyDogApiConfigManager.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LUCKY_DOG_ALOG_");
        sb2.append(str);
        luckyDogApiConfigManager2.onALogEvent(i, StringBuilderCache.release(sb2), str2, th);
    }
}
