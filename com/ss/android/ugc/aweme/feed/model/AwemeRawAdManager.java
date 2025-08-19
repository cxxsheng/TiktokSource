package com.ss.android.ugc.aweme.feed.model;

import X.C399650Fey;
import android.util.SparseArray;
import com.bytedance.apm.ApmAgent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeRawAdManager {
    public static final AwemeRawAdManager INSTANCE = new AwemeRawAdManager();
    public static final HashMap<String, SparseArray<AwemeRawAd>> awemeRawAdMap = new HashMap<>();

    public static AwemeRawAd LIZIZ(Aweme aweme) {
        Object objLIZ;
        if (aweme != null) {
            objLIZ = C399650Fey.LIZ(aweme);
            if (objLIZ != null && !(objLIZ instanceof AwemeRawAd)) {
                ApmAgent.monitorEvent("awemerawad_error", null, null, null);
                return null;
            }
        } else {
            objLIZ = null;
        }
        return (AwemeRawAd) objLIZ;
    }

    public static void LIZLLL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        SparseArray<AwemeRawAd> sparseArray = awemeRawAdMap.get(aid);
        if (sparseArray != null) {
            sparseArray.clear();
        }
    }

    public static AwemeRawAd LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAd;
        if (aweme == null) {
            return null;
        }
        String str = aweme.aid;
        if (str == null) {
            return LIZIZ(aweme);
        }
        SparseArray<AwemeRawAd> sparseArray = awemeRawAdMap.get(str);
        if (sparseArray == null || (awemeRawAd = sparseArray.get(2)) == null) {
            return LIZIZ(aweme);
        }
        return awemeRawAd;
    }

    public static void LIZJ(int i, Aweme aweme) {
        String str;
        if (aweme == null || (str = aweme.aid) == null || i == 0) {
            return;
        }
        HashMap<String, SparseArray<AwemeRawAd>> map = awemeRawAdMap;
        SparseArray<AwemeRawAd> sparseArray = map.get(str);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>(1);
            map.put(str, sparseArray);
        }
        sparseArray.put(i, LIZIZ(aweme));
    }
}
