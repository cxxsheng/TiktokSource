package com.ss.android.ugc.aweme.search.vision.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import org.json.JSONObject;

@ABKey("enable_ecom_photo_search_delay")
/* loaded from: classes20.dex */
public final class PhotoSearchDelayShowExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(879));

    public static long LIZIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }

    public static boolean LIZ(PhotoEnterModel photoEnterModel) {
        String clientExtra;
        if (photoEnterModel != null && (clientExtra = photoEnterModel.getClientExtra()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(clientExtra);
                if (LIZIZ() > -1) {
                    return false;
                }
                if (jSONObject.optInt("product_detail_auto_show", 0) != 1) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.set1.PhotoSearchDelayShowExperiment", "canResultDelay", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
