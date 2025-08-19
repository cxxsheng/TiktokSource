package com.ss.android.ugc.aweme.feed.helper;

import X.C16EP;
import X.C1987207jf;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ReportNewUserBehavior {
    public static final RenamedLruCache<String, C1987207jf> LIZ;

    static {
        new ReportNewUserBehavior();
        LIZ = new RenamedLruCache<>(10);
    }

    @JvmStatic
    public static final boolean LIZJ() {
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (TextUtils.isEmpty(deviceId) || TextUtils.equals(deviceId, "0") || ABManager.getInstance().getIntValue(false, "real_time_report_of_new_user", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LIZIZ() {
        Pair pair;
        RenamedLruCache<String, C1987207jf> renamedLruCache = LIZ;
        if (renamedLruCache.size() == 0) {
            return null;
        }
        Map<String, C1987207jf> mapSnapshot = renamedLruCache.snapshot();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C1987207jf> entry : mapSnapshot.entrySet()) {
            int iLIZ = C16EP.LIZ(entry.getValue().LIZLLL);
            if (iLIZ != -1 && (pair = TuplesKt.to(Integer.valueOf(iLIZ), entry.getValue())) != null) {
                arrayList.add(pair);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(297), 30, null);
    }

    @JvmStatic
    public static final void LIZ(C1987207jf behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if (LIZJ()) {
            RenamedLruCache<String, C1987207jf> renamedLruCache = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(behavior.LIZ);
            sb.append(behavior.LIZIZ);
            renamedLruCache.put(StringBuilderCache.release(sb), behavior);
        }
    }
}
