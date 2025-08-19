package com.bytedance.bpea.entry.api.device.info;

import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class UtilsKt {
    public static final <T> T safeCall(T t2, Function0<? extends T> function0) {
        try {
            t2 = function0.invoke();
            return t2;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.UtilsKt", "safeCall", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return t2;
        }
    }

    public static final String generateMethodKey(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (Object obj : objArr) {
            BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("class=");
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            sb2.append(obj.getClass());
            bPEALogUtil.d(StringBuilderCache.release(sb2));
            sb.append("_");
            sb.append(obj.toString());
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
        return string;
    }

    public static final CheckResult checkDeviceInfoCert(Cert cert, String[] strArr, String str) {
        return BaseAuthEntry.Companion.check(new CertContext(cert, str, strArr, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect"));
    }

    public static final <T> T cacheCall(String str, Object[] objArr, Function0<? extends T> function0) {
        String strGenerateMethodKey = generateMethodKey(str, Arrays.copyOf(objArr, objArr.length));
        try {
            T t2 = (T) CacheManager.INSTANCE.getCache(strGenerateMethodKey);
            BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
            bPEALogUtil.d("DeviceInfo", "getCache<" + strGenerateMethodKey + ">:" + t2);
            if (t2 != null) {
                bPEALogUtil.d("DeviceInfo", "getCache success , return the cache value!");
                return t2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.ent53.api.dev.inf7.UtilsKt", "cacheCall", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        BPEALogUtil.INSTANCE.d("DeviceInfo", "getCache failed , need call system api!");
        T tInvoke = function0.invoke();
        if (tInvoke != null) {
            CacheManager.INSTANCE.saveCache(strGenerateMethodKey, tInvoke);
        }
        return tInvoke;
    }
}
