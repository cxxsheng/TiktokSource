package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchLFeedInnerTopConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class SearchLEntranceMapConfig<T> {
    public final Map<String, T> LIZ = new LinkedHashMap();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(115));

    public final T LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return (T) SearchLFeedInnerTopDefault.LIZIZ.getValue();
        }
        T t2 = (T) ((LinkedHashMap) this.LIZ).get(str);
        if (t2 != null) {
            return t2;
        }
        Object obj = ((Map) SearchLFeedInnerTopConfig.LJ.getValue()).get(str);
        if (obj == null) {
            return (T) SearchLFeedInnerTopDefault.LIZIZ.getValue();
        }
        try {
            Gson gson = (Gson) this.LIZIZ.getValue();
            String json = ((Gson) this.LIZIZ.getValue()).toJson(obj);
            Type type = new TypeToken<SearchLFeedInnerTopConfig.Config>() { // from class: X.0enV
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            T t3 = (T) gson.fromJson(json, type);
            if (t3 != null) {
                this.LIZ.put(str, t3);
                return t3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.set1.sea410", "g", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("SearchLEntranceMapConfig", String.valueOf(e));
        }
        return (T) SearchLFeedInnerTopDefault.LIZIZ.getValue();
    }
}
