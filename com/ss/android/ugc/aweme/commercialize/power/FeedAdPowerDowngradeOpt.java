package com.ss.android.ugc.aweme.commercialize.power;

import X.C385001Uv;
import X.C899603Wt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_ad_power_downgrade_opt")
/* loaded from: classes.dex */
public final class FeedAdPowerDowngradeOpt {

    @Group(isDefault = true, value = "默认")
    public static final JsonObject LIZ = new JsonObject();
    public static final Map<String, C899603Wt> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedAdPowerDowngradeOpt$config$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.commercialize.power.FeedAdPowerDowngradeOpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            return (JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("feed_ad_power_downgrade_opt", "com/ss/android/ugc/aweme/commercialize/power/FeedAdPowerDowngradeOpt", JsonObject.class, FeedAdPowerDowngradeOpt.LIZ, "ExpGroup2");
        }
    });

    @JvmStatic
    public static final C899603Wt LIZ(String scene) {
        JsonElement jsonElement;
        String string;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        Object obj = linkedHashMap.get(scene);
        if (obj == null) {
            JsonObject jsonObject = (JsonObject) LIZJ.getValue();
            obj = null;
            if (jsonObject != null && (jsonElement = jsonObject.get(scene)) != null && (string = jsonElement.toString()) != null) {
                try {
                    objCreateFailure = (C899603Wt) GsonUtil.fromJson(string, C899603Wt.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pow.FeedAdPowerDowngradeOpt", "con", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                obj = (C899603Wt) obj;
            }
            linkedHashMap.put(scene, obj);
        }
        return (C899603Wt) obj;
    }
}
