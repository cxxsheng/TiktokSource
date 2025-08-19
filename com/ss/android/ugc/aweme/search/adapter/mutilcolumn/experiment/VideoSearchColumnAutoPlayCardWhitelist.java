package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ABKey("dual_column_autoplay_whitelist_video")
/* loaded from: classes.dex */
public final class VideoSearchColumnAutoPlayCardWhitelist {

    @Group(isDefault = true, value = "未命中实验的情况")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static boolean LIZ() {
        HashMap map;
        Lazy lazy = LIZJ;
        if (lazy.getValue() == null || (map = (HashMap) lazy.getValue()) == null || map.size() <= 0) {
            return false;
        }
        return true;
    }

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("153_dy", new JsonObject());
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("is_mute", (Number) 1);
        jsonObject.add("230_dy", jsonObject2);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("153_dy", new JsonObject());
        jsonObject3.add("230_dy", new JsonObject());
        jsonObject3.add("153_ecom", new JsonObject());
        jsonObject3.add("153_life", new JsonObject());
        LIZIZ = LazyKt__LazyJVMKt.lazy((VideoSearchColumnAutoPlayCardWhitelist$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.VideoSearchColumnAutoPlayCardWhitelist$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonObject invoke() {
                ABManager aBManager = ABManager.getInstance();
                JsonObject jsonObject4 = VideoSearchColumnAutoPlayCardWhitelist.LIZ;
                JsonObject jsonObject5 = (JsonObject) aBManager.getValueSafely(true, "dual_column_autoplay_whitelist_video", 31744, JsonObject.class, jsonObject4);
                if (jsonObject5 == null) {
                    JsonObject jsonObject6 = VideoSearchColumnAutoPlayCardWhitelist.LIZ;
                    return jsonObject4;
                }
                return jsonObject5;
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy((VideoSearchColumnAutoPlayCardWhitelist$dualAutoPlayWhiteList$2) new Function0<HashMap<String, AutoPlayConfig>>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.VideoSearchColumnAutoPlayCardWhitelist$dualAutoPlayWhiteList$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, AutoPlayConfig> invoke() {
                Unit unit;
                HashMap<String, AutoPlayConfig> map = new HashMap<>();
                try {
                    JsonObject jsonObject4 = VideoSearchColumnAutoPlayCardWhitelist.LIZ;
                    Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) VideoSearchColumnAutoPlayCardWhitelist.LIZIZ.getValue()).entrySet();
                    if (setEntrySet != null) {
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            map.put(entry.getKey(), (AutoPlayConfig) new Gson().fromJson((JsonElement) entry.getValue(), AutoPlayConfig.class));
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                    return map;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.VideoSearchColumnAutoPlayCardWhitelist$dualAutoPlayWhiteList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return map;
                }
            }
        });
    }
}
