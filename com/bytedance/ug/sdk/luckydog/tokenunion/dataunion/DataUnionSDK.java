package com.bytedance.ug.sdk.luckydog.tokenunion.dataunion;

import X.C461090Hvs;
import X.C461120Hvv;
import X.C461160Hvz;
import X.C461170Hw0;
import X.C461180Hw1;
import X.C461200Hw3;
import X.C461210Hw4;
import X.C461220Hw5;
import X.C461510HwY;
import X.InterfaceC461100Hvt;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenUnionDepend;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DataUnionSDK {
    public static String getTokenDetail() {
        C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTokenDetail() on call; mInit = ");
        sb.append(c461210Hw4.LIZIZ);
        C461510HwY.LIZIZ("DataUnionManager", StringBuilderCache.release(sb));
        if (!c461210Hw4.LIZIZ) {
            return null;
        }
        String string = C461170Hw0.LIZ(c461210Hw4.LIZ).LIZ.getString("token_detail", null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string);
        sb2.append("; deletedTokenKeyStr : ");
        sb2.append(C461170Hw0.LIZ(c461210Hw4.LIZ).LIZ.getString("delete_invalid_key_list", null));
        return StringBuilderCache.release(sb2);
    }

    public static String LIZIZ(String str) {
        C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnionValueByLocal() on call; mInit = ");
        sb.append(c461210Hw4.LIZIZ);
        C461510HwY.LIZIZ("DataUnionManager", StringBuilderCache.release(sb));
        if (c461210Hw4.LIZIZ) {
            return C461170Hw0.LIZ(c461210Hw4.LIZ).LIZIZ(str);
        }
        return null;
    }

    public static void LIZJ(Context context, C461180Hw1 c461180Hw1) {
        C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init() on call; mInit = ");
        sb.append(c461210Hw4.LIZIZ);
        C461510HwY.LIZIZ("DataUnionManager", StringBuilderCache.release(sb));
        if (!c461210Hw4.LIZIZ) {
            c461210Hw4.LIZ = context;
            if (c461180Hw1 != null) {
                C461160Hvz c461160Hvz = C461090Hvs.LIZ;
                c461160Hvz.LIZ = c461180Hw1.LIZ;
                c461160Hvz.LIZIZ = c461180Hw1.LIZIZ;
                c461210Hw4.LIZIZ = true;
            }
        }
    }

    public static void LIZ(final String str, InterfaceC461100Hvt interfaceC461100Hvt) {
        C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnionValue() on call; key = ");
        sb.append(str);
        sb.append("; mInit = ");
        sb.append(c461210Hw4.LIZIZ);
        C461510HwY.LIZIZ("DataUnionManager", StringBuilderCache.release(sb));
        if (c461210Hw4.LIZIZ) {
            final C461120Hvv c461120Hvv = C461200Hw3.LIZ;
            c461120Hvv.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getUnionValue() on call; key = ");
            sb2.append(str);
            sb2.append("; finishSet: ");
            sb2.append(C461120Hvv.LIZJ(c461120Hvv.LIZ));
            sb2.append("; runningSet : ");
            sb2.append(C461120Hvv.LIZJ(c461120Hvv.LIZIZ));
            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(str) && interfaceC461100Hvt != null) {
                String strLIZIZ = C461170Hw0.LIZ(c461210Hw4.LIZ).LIZIZ(str);
                if (TextUtils.isEmpty(strLIZIZ) && !((HashSet) c461120Hvv.LIZ).contains(str)) {
                    c461120Hvv.LIZJ.add(new WeakReference<>(interfaceC461100Hvt));
                    if (!((HashSet) c461120Hvv.LIZIZ).contains(str)) {
                        ((HashSet) c461120Hvv.LIZIZ).add(str);
                        TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0Hvw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String strLJ;
                                String strLIZIZ2;
                                int i;
                                ITokenUnionDepend iTokenUnionDepend;
                                ITokenUnionDepend iTokenUnionDepend2;
                                C461120Hvv c461120Hvv2 = c461120Hvv;
                                String str2 = str;
                                synchronized (c461120Hvv2) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("doGetUnionValue() key = ");
                                    sb3.append(str2);
                                    C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb3));
                                    Context context = C461220Hw5.LIZ.LIZ;
                                    List<String> clipBoardText = null;
                                    if (context != null && !TextUtils.isEmpty(str2)) {
                                        String strLIZIZ3 = C461170Hw0.LIZ(context).LIZIZ(str2);
                                        if (!TextUtils.isEmpty(strLIZIZ3)) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("doGetUnionValue() DataUnionSettings sp 获取成功： value = ");
                                            sb4.append(strLIZIZ3);
                                            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb4));
                                            c461120Hvv2.LIZ(str2, strLIZIZ3);
                                            return;
                                        }
                                        C461160Hvz c461160Hvz = C461090Hvs.LIZ;
                                        Set<DataUnionStrategy> set = c461160Hvz.LIZIZ;
                                        Set<DataUnionStrategy> hashSet = set;
                                        if (set == null) {
                                            hashSet = new HashSet();
                                        }
                                        if (hashSet.contains(DataUnionStrategy.UNION_ACCOUNT)) {
                                            strLJ = C461060Hvp.LJ(context, str2);
                                        } else {
                                            strLJ = null;
                                        }
                                        if (!TextUtils.isEmpty(strLJ)) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("doGetUnionValue() DataUnionAccountUtils 获取成功： value = ");
                                            sb5.append(strLJ);
                                            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb5));
                                            c461120Hvv2.LIZ(str2, strLJ);
                                            c461120Hvv2.LIZLLL(str2, strLJ);
                                            return;
                                        }
                                        DataUnionStrategy dataUnionStrategy = DataUnionStrategy.UNION_FILE;
                                        if (hashSet.contains(dataUnionStrategy)) {
                                            strLIZIZ2 = C461050Hvo.LIZIZ(context, str2);
                                        } else {
                                            strLIZIZ2 = null;
                                        }
                                        if (!TextUtils.isEmpty(strLIZIZ2)) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("doGetUnionValue() DataUnionFileUtils 获取成功： value = ");
                                            sb6.append(strLIZIZ2);
                                            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb6));
                                            C461110Hvu.onDataUnionEvent(str2, strLIZIZ2, "file", dataUnionStrategy);
                                            c461120Hvv2.LIZ(str2, strLIZIZ2);
                                            c461120Hvv2.LIZLLL(str2, strLIZIZ2);
                                            return;
                                        }
                                        DataUnionStrategy dataUnionStrategy2 = DataUnionStrategy.UNION_CLIPBOARD;
                                        if (hashSet.contains(dataUnionStrategy2)) {
                                            i = 1;
                                        } else {
                                            i = 0;
                                        }
                                        DataUnionStrategy dataUnionStrategy3 = DataUnionStrategy.UNION_PROVIDER;
                                        int i2 = i + (hashSet.contains(dataUnionStrategy3) ? 1 : 0);
                                        if (i2 <= 0) {
                                            c461120Hvv2.LIZ(str2, strLIZIZ2);
                                            return;
                                        }
                                        CountDownLatch countDownLatch = new CountDownLatch(i2);
                                        if (hashSet.contains(dataUnionStrategy2) && (((iTokenUnionDepend = TokenUnionConfigManager.getInstance().LIZ) == null || !iTokenUnionDepend.isBasicMode()) && ((iTokenUnionDepend2 = TokenUnionConfigManager.getInstance().LIZ) == null || !iTokenUnionDepend2.isTeenMode()))) {
                                            C461140Hvx c461140Hvx = new C461140Hvx(c461120Hvv2, str2, countDownLatch);
                                            if (Build.VERSION.SDK_INT >= 29 && !c461160Hvz.LIZJ) {
                                                C461510HwY.LIZIZ("DataUnionConfigManager", "getClipboardText() version > 10, mHasFocus is false, waiting focus");
                                                c461160Hvz.LIZLLL = c461140Hvx;
                                            } else {
                                                ITokenUnionDepend iTokenUnionDepend3 = TokenUnionConfigManager.getInstance().LIZ;
                                                if (iTokenUnionDepend3 != null) {
                                                    clipBoardText = iTokenUnionDepend3.getClipBoardText();
                                                }
                                                c461140Hvx.LIZ(clipBoardText);
                                            }
                                        }
                                        if (hashSet.contains(dataUnionStrategy3)) {
                                            C461080Hvr.LIZ(context, hashSet.contains(DataUnionStrategy.UNION_ACTIVITY), str2, new C461150Hvy(c461120Hvv2, countDownLatch));
                                        }
                                        try {
                                            C461510HwY.LIZIZ("DataUnionHelper", "latch.await() 开始");
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("doGetUnionValue() latch.await finish; 开始回调 耗时：");
                                            sb7.append(jCurrentTimeMillis2);
                                            C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb7));
                                            c461120Hvv2.LIZ(str2, C461170Hw0.LIZ(context).LIZIZ(str2));
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.DataUnionHelper", "doGetUnionValue", "java/lang/Throwable", ProfileManager.VERSION);
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append("doGetUnionValue() error: ");
                                            sb8.append(th.getLocalizedMessage());
                                            C461510HwY.LIZ("DataUnionHelper", StringBuilderCache.release(sb8));
                                        }
                                        return;
                                    }
                                    c461120Hvv2.LIZ(str2, null);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                interfaceC461100Hvt.LIZ(str, strLIZIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getUnionValue() value is not null or is Finish return ; value = ");
                sb3.append(strLIZIZ);
                C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb3));
            }
        }
    }
}
