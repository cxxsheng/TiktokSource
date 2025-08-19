package com.bytedance.ug.sdk.luckycat.impl.utils;

import X.C0WDG;
import X.C1154750g2w;
import X.C818870Vxa;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes19.dex */
public final class LuckyCatALogHelper {
    public static final /* synthetic */ KProperty[] LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final Lazy LJFF;
    public static final LuckyCatALogHelper LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyCatALogHelper.class), "logHandler", "getLogHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJI = new LuckyCatALogHelper();
        LIZIZ = true;
        LIZLLL = true;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(104));
    }

    public static void LIZ(final int i, final String str, final String str2) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        C1154750g2w c1154750g2w = C0WDG.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(c1154750g2w, "LuckyCatManager.getInstance()");
        if (!c1154750g2w.LIZIZ) {
            return;
        }
        if (c1154750g2w.LIZIZ) {
            if (LJ) {
                zBooleanValue2 = LIZLLL;
            } else {
                LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                luckyCatSettingsManger.getClass();
                Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_alog");
                if (objLJIIJ instanceof Boolean) {
                    zBooleanValue2 = ((Boolean) objLJIIJ).booleanValue();
                } else {
                    zBooleanValue2 = true;
                }
                LIZLLL = zBooleanValue2;
                LJ = true;
            }
            if (!zBooleanValue2) {
                return;
            }
        }
        if (c1154750g2w.LJIIIIZZ && c1154750g2w.LIZIZ) {
            if (LIZJ) {
                zBooleanValue = LIZIZ;
            } else {
                LuckyCatSettingsManger luckyCatSettingsManger2 = C818870Vxa.LIZ;
                luckyCatSettingsManger2.getClass();
                Object objLJIIJ2 = luckyCatSettingsManger2.LJIIJ("common", "enable_async_alog");
                if (objLJIIJ2 instanceof Boolean) {
                    zBooleanValue = ((Boolean) objLJIIJ2).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                LIZIZ = zBooleanValue;
                LIZJ = true;
            }
            if (zBooleanValue) {
                try {
                    Lazy lazy = LJFF;
                    KProperty[] kPropertyArr = LIZ;
                    ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.0g8L
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                            int i2 = i;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("LUCKY_DOG_ALOG_");
                            sb.append(str);
                            luckyCatConfigManager.onALogEvent(i2, StringBuilderCache.release(sb), str2);
                        }
                    });
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.LuckyCatALogHelper", "reportALogInner", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LUCKY_DOG_ALOG_");
                    sb.append(str);
                    luckyCatConfigManager.onALogEvent(i, StringBuilderCache.release(sb), str2);
                    return;
                }
            }
        }
        LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LUCKY_DOG_ALOG_");
        sb2.append(str);
        luckyCatConfigManager2.onALogEvent(i, StringBuilderCache.release(sb2), str2);
    }
}
