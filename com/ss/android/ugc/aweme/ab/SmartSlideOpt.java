package com.ss.android.ugc.aweme.ab;

import X.C554701zC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("smart_slide_config")
/* loaded from: classes.dex */
public final class SmartSlideOpt {

    @Group(isDefault = true, value = "所有页面-300ms")
    public static final JsonObject LIZ = C554701zC.LIZ(new Gson(), "{\n      \"homepage_hot\": {\n        \"duration\": 300\n      },\n      \"homepage_hot_container\": {\n        \"duration\": 300\n      },\n      \"homepage_others\": {\n        \"duration\": 300\n      },\n      \"homepage_follow\": {\n        \"duration\": 300\n      },\n      \"homepage_friend\": {\n        \"duration\": 300\n      },\n      \"homepage_groupon\": {\n        \"duration\": 300\n      },\n      \"homepage_nearby\": {\n        \"duration\": 300\n      },\n      \"homepage_mediumvideo\": {\n        \"duration\": 300\n      },\n      \"homepage_tablive\": {\n        \"duration\": 300\n      },\n      \"homepage_hangout\": {\n        \"duration\": 300\n      },\n      \"homepage_pad_hot\": {\n        \"duration\": 300\n      }\n    }");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SmartSlideOpt$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.ab.SmartSlideOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (JsonObject) ABManager.getInstance().getValueSafely(true, "smart_slide_config", 31744, JsonObject.class, SmartSlideOpt.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.SmartSlideOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            JsonObject jsonObject = new JsonObject();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = jsonObject;
            }
            return (JsonObject) objCreateFailure;
        }
    });

    public static int LIZ(String pageName) {
        Object objCreateFailure;
        Integer numValueOf;
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        try {
            JsonObject jsonObject = (JsonObject) LIZIZ.getValue();
            if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject(pageName)) != null) {
                numValueOf = Integer.valueOf(JsonObjectExtensionKt.LJ(asJsonObject, "duration", 600));
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            objCreateFailure = Integer.valueOf(numValueOf.intValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.sma71", "gdufopag", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 600;
        }
        return ((Number) objCreateFailure).intValue();
    }
}
