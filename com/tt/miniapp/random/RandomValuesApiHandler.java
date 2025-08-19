package com.tt.miniapp.random;

import X.AbstractC2225541Bwr;
import X.C2225551Bws;
import X.C2225561Bwt;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.SecureRandom;

/* loaded from: classes43.dex */
public class RandomValuesApiHandler extends AbstractC2225541Bwr {
    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public RandomValuesApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // X.AbstractC2225541Bwr
    public void handleApi(C2225551Bws c2225551Bws, ApiInvokeInfo apiInvokeInfo) {
        try {
            int i = c2225551Bws.LIZ.length;
            if (i > 0 && i <= 1048576) {
                byte[] bArr = new byte[i];
                new SecureRandom().nextBytes(bArr);
                String strBytesToHexString = bytesToHexString(bArr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleApi, result = ");
                sb.append(strBytesToHexString);
                BdpLogger.i("RandomValuesApiHandler", StringBuilderCache.release(sb));
                C2225561Bwt c2225561Bwt = new C2225561Bwt();
                c2225561Bwt.LIZ.put("randomValues", strBytesToHexString);
                callbackOk(c2225561Bwt.LIZ);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleApi, illegal length, ");
            sb2.append(i);
            BdpLogger.w("RandomValuesApiHandler", StringBuilderCache.release(sb2));
            callbackRandomValuesIllegalLength();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ran3.ran4", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleApi error. ");
            sb3.append(stackTraceString);
            BdpLogger.e("RandomValuesApiHandler", StringBuilderCache.release(sb3));
            callbackRandomValuesException(stackTraceString);
        }
    }
}
