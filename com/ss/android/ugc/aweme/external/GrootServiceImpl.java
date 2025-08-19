package com.ss.android.ugc.aweme.external;

import X.C421590GYg;
import X.C762740TpF;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.external.IGrootService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class GrootServiceImpl implements IGrootService {
    public static final Lazy<GrootServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(107));

    @Override // com.ss.android.ugc.aweme.services.external.IGrootService
    public final JSONObject handle(JSONObject params, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C421590GYg.LIZ(context);
        Class<?> cls = null;
        if (activityLIZ == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Object obj = params.get("action");
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "getActivityId")) {
            int i = C762740TpF.LIZ;
            HashMap<Class<? extends FragmentActivity>, Integer> map = C762740TpF.LIZJ;
            if (activityLIZ instanceof FragmentActivity) {
                cls = activityLIZ.getClass();
            }
            jSONObject.put("shoot_previous_page", map.get(cls));
        }
        return jSONObject;
    }
}
