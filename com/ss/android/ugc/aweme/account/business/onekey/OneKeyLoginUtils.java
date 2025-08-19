package com.ss.android.ugc.aweme.account.business.onekey;

import X.AbstractC804820Vav;
import X.C441920HEl;
import X.C778530UZc;
import X.C778600UZj;
import X.C793650Uy0;
import X.C800460VLl;
import X.C804830Vaw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.ss.android.ugc.aweme.account.business.experiment.AccountCarrierTokenIsCacheSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class OneKeyLoginUtils {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static C778600UZj LIZIZ;
    public static CountDownLatch LIZJ;
    public static String LIZLLL;

    public static boolean LJFF() {
        return LIZ.get();
    }

    public static boolean LJI() {
        if (!((Boolean) AccountCarrierTokenIsCacheSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (LJ()) {
            return true;
        }
        AbstractC804820Vav abstractC804820VavLIZIZ = C804830Vaw.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        if (abstractC804820VavLIZIZ == null || TextUtils.isEmpty(abstractC804820VavLIZIZ.LIZIZ) || abstractC804820VavLIZIZ.LIZJ <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public static C778600UZj LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPhoneOneKeyAuthToken,isPrefetchingOneKeyAuthToken.get() is ");
        AtomicBoolean atomicBoolean = LIZ;
        sb.append(atomicBoolean.get());
        sb.append("AccountIntegratedLoginUtils.isOneKeyAuthTokenValid() is ");
        sb.append(AccountIntegratedLoginUtils.LJFF());
        AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb));
        C778600UZj c778600UZj = null;
        if (!atomicBoolean.get()) {
            if (AccountIntegratedLoginUtils.LJFF()) {
                LIZIZ = null;
                if (!AccountIntegratedLoginUtils.LIZJ.get()) {
                    C778530UZc c778530UZc = AccountIntegratedLoginUtils.LIZIZ;
                    AccountIntegratedLoginUtils.LIZIZ = null;
                    if (c778530UZc != null) {
                        String str = c778530UZc.LIZIZ;
                        if (str == null) {
                            str = "";
                        }
                        long j = c778530UZc.LIZJ;
                        String str2 = c778530UZc.LJFF;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = c778530UZc.LJI;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = c778530UZc.LIZ;
                        if (str4 == null) {
                            str4 = "";
                        }
                        c778600UZj = new C778600UZj(str, j, str2, str3, str4);
                    }
                }
            } else {
                C778600UZj c778600UZj2 = LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getPhoneOneKeyAuthToken,result is ");
                sb2.append(c778600UZj2);
                AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb2));
                LIZIZ = null;
                return c778600UZj2;
            }
        }
        return c778600UZj;
    }

    public static C778600UZj LIZIZ() {
        StringBuilder sb = new StringBuilder("需要等待预取token ");
        AtomicBoolean atomicBoolean = LIZ;
        sb.append(atomicBoolean.get());
        sb.append(' ');
        AccountLog.LIZJ("OneKeyLoginUtils", sb.toString());
        try {
            if (atomicBoolean.get()) {
                try {
                    AccountLog.LIZJ("OneKeyLoginUtils", "等待预取token");
                    CountDownLatch countDownLatch = LIZJ;
                    if (countDownLatch != null) {
                        countDownLatch.await(2L, TimeUnit.SECONDS);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.OneKeyLoginUtils", "getPrefetchingOneKeyAuthToken", "java/lang/Exception", ProfileManager.VERSION);
                    AccountLog.LIZJ("OneKeyLoginUtils", "等待预取token错误, " + e);
                }
            }
            return LIZ();
        } finally {
            AccountLog.LIZJ("OneKeyLoginUtils", "等待预取token结束");
        }
    }

    public static String LIZJ() {
        if (!((Boolean) AccountCarrierTokenIsCacheSettings.LIZ.getValue()).booleanValue()) {
            return "";
        }
        if (!LIZ.get()) {
            if (AccountIntegratedLoginUtils.LJFF()) {
                return "integrate_login_token";
            }
            C778600UZj c778600UZj = LIZIZ;
            if (c778600UZj != null && c778600UZj.LIZ()) {
                String str = LIZLLL;
                if (str == null) {
                    return "";
                }
                return str;
            }
        }
        AbstractC804820Vav abstractC804820VavLIZIZ = C804830Vaw.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        if (abstractC804820VavLIZIZ == null || TextUtils.isEmpty(abstractC804820VavLIZIZ.LIZIZ) || abstractC804820VavLIZIZ.LIZJ <= System.currentTimeMillis()) {
            return "";
        }
        return "sdk_cache";
    }

    public static boolean LJ() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPhoneOneKeyLoginTokenValid,isPrefetchingOneKeyAuthToken.get() is ");
        AtomicBoolean atomicBoolean = LIZ;
        sb.append(atomicBoolean.get());
        sb.append(",AccountIntegratedLoginUtils.isOneKeyAuthTokenValid() is ");
        sb.append(AccountIntegratedLoginUtils.LJFF());
        sb.append("phoneOneKeyAuthToken?.isValid() is ");
        C778600UZj c778600UZj = LIZIZ;
        if (c778600UZj != null) {
            boolValueOf = Boolean.valueOf(c778600UZj.LIZ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb));
        if (!atomicBoolean.get()) {
            if (AccountIntegratedLoginUtils.LJFF()) {
                AccountLog.LIZJ("OneKeyLoginUtils", "AccountIntegratedLoginUtils.isOneKeyAuthTokenValid() is true");
                return true;
            }
            C778600UZj c778600UZj2 = LIZIZ;
            if (c778600UZj2 != null && c778600UZj2.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(String str, String str2) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (str2 == null || str2.length() == 0) {
            return true;
        }
        if (str.length() != str2.length()) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if ((3 > i || i >= 7) && str.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void LJIIIIZZ(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchAuthToken() isPrefetchingOneKeyAuthToken is ");
        AtomicBoolean atomicBoolean = LIZ;
        sb.append(atomicBoolean.get());
        sb.append(", AccountIntegratedLoginUtils.isOneKeyAuthTokenValid() is ");
        sb.append(AccountIntegratedLoginUtils.LJFF());
        sb.append(", AccountIntegratedLoginUtils.isPrefetchingOneKeyLoginParam() is ");
        AtomicBoolean atomicBoolean2 = AccountIntegratedLoginUtils.LIZJ;
        sb.append(atomicBoolean2.get());
        sb.append(",phoneOneKeyAuthToken is ");
        sb.append(LIZIZ);
        sb.append(",ignoreCache=");
        sb.append(z);
        AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb));
        if (!atomicBoolean.get() && !atomicBoolean2.get()) {
            C778600UZj c778600UZj = LIZIZ;
            boolean z2 = false;
            if ((c778600UZj != null && c778600UZj.LIZ()) || AccountIntegratedLoginUtils.LJFF()) {
                z2 = true;
            }
            if (!z && z2) {
                return;
            }
            AccountLog.LIZJ("OneKeyLoginUtils", "do prefetchAuthToken");
            LIZJ = new CountDownLatch(1);
            LIZLLL = scene;
            atomicBoolean.set(true);
            if (!z2) {
                LIZIZ = null;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OneKeyLoginUtils$prefetchAuthToken$1(scene, System.currentTimeMillis(), null), 2, null);
        }
    }

    public static void LJII(long j, String scene, String str, String str2, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c793650Uy0.LIZ(i, "result_value");
        c793650Uy0.LIZLLL("request_scene", scene);
        c793650Uy0.LIZLLL("carrier", C800460VLl.LJIIJJI().getCarrier());
        c793650Uy0.LIZIZ(j, "duration");
        c793650Uy0.LIZLLL("network_type", C441920HEl.LIZIZ(C800460VLl.LJIIJJI().LJII()));
        c793650Uy0.LIZLLL("network_type_detail", NetworkTypeHelper.LIZJ(NetworkTypeHelper.LJ(AppContextManager.INSTANCE.getApplicationContext())));
        if (!z) {
            c793650Uy0.LIZLLL("error_code", str);
            c793650Uy0.LIZLLL("error_msg", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_one_click_login_token_response", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils", "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils", "mobPhoneOneTokenResponse", "(Ljava/lang/String;ZJLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
