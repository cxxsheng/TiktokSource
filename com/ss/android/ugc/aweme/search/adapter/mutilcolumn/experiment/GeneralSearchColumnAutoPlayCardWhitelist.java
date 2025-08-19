package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import X.C489001ob;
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

@ABKey("dual_column_autoplay_whitelist_general")
/* loaded from: classes.dex */
public final class GeneralSearchColumnAutoPlayCardWhitelist {

    @Group(isDefault = true, value = "未命中实验的情况")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("153_dy", new JsonObject());
        jsonObject.add("230_dy", new JsonObject());
        jsonObject.add("303_dy", new JsonObject());
        jsonObject.add("325_dy", new JsonObject());
        jsonObject.add("156_dy", new JsonObject());
        jsonObject.add("155_dy", new JsonObject());
        jsonObject.add("165_dy", new JsonObject());
        jsonObject.add("168_dy", new JsonObject());
        jsonObject.add("153_ecom", new JsonObject());
        jsonObject.add("156_ecom", new JsonObject());
        jsonObject.add("280_ecom", new JsonObject());
        jsonObject.add("314_ecom", new JsonObject());
        jsonObject.add("315_ecom", new JsonObject());
        jsonObject.add("303_ecom", new JsonObject());
        jsonObject.add("325_ecom", new JsonObject());
        jsonObject.add("153_life", new JsonObject());
        jsonObject.add("156_life", new JsonObject());
        jsonObject.add("303_life", new JsonObject());
        jsonObject.add("325_life", new JsonObject());
        JsonObject jsonObject2 = new JsonObject();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("is_highlight", (Number) 1);
        jsonObject3.addProperty("highlight_duration", (Number) 5);
        jsonObject2.add("153_dy", jsonObject3);
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.addProperty("is_highlight", (Number) 1);
        jsonObject4.addProperty("highlight_duration", (Number) 5);
        jsonObject2.add("230_dy", jsonObject4);
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("is_mute", (Number) 1);
        jsonObject2.add("156_dy", jsonObject5);
        JsonObject jsonObject6 = new JsonObject();
        JsonObject jsonObject7 = new JsonObject();
        jsonObject7.addProperty("is_highlight", (Number) 1);
        jsonObject7.addProperty("highlight_duration", (Number) 1000);
        jsonObject6.add("153_dy", jsonObject7);
        JsonObject jsonObject8 = new JsonObject();
        jsonObject8.addProperty("is_highlight", (Number) 1);
        jsonObject8.addProperty("highlight_duration", (Number) 1000);
        jsonObject6.add("303_dy", jsonObject8);
        jsonObject6.add("325_dy", new JsonObject());
        jsonObject6.add("303_dy", new JsonObject());
        JsonObject jsonObject9 = new JsonObject();
        jsonObject9.add("153_dy", new JsonObject());
        JsonObject jsonObject10 = new JsonObject();
        jsonObject10.addProperty("is_highlight", (Number) 1);
        jsonObject10.addProperty("highlight_duration", (Number) 10);
        jsonObject9.add("325_dy", jsonObject10);
        JsonObject jsonObject11 = new JsonObject();
        jsonObject11.addProperty("is_highlight", (Number) 1);
        jsonObject11.addProperty("highlight_duration", (Number) 10);
        jsonObject9.add("303_dy", jsonObject11);
        LIZIZ = LazyKt__LazyJVMKt.lazy((GeneralSearchColumnAutoPlayCardWhitelist$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonObject invoke() {
                ABManager aBManager = ABManager.getInstance();
                JsonObject jsonObject12 = GeneralSearchColumnAutoPlayCardWhitelist.LIZ;
                JsonObject jsonObject13 = (JsonObject) aBManager.getValueSafely(true, "dual_column_autoplay_whitelist_general", 31744, JsonObject.class, jsonObject12);
                if (jsonObject13 == null) {
                    JsonObject jsonObject14 = GeneralSearchColumnAutoPlayCardWhitelist.LIZ;
                    return jsonObject12;
                }
                return jsonObject13;
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy((GeneralSearchColumnAutoPlayCardWhitelist$dualAutoPlayWhiteList$2) new Function0<HashMap<String, AutoPlayConfig>>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist$dualAutoPlayWhiteList$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, AutoPlayConfig> invoke() {
                Unit unit;
                HashMap<String, AutoPlayConfig> map = new HashMap<>();
                try {
                    Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) GeneralSearchColumnAutoPlayCardWhitelist.LIZIZ.getValue()).entrySet();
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.GeneralSearchColumnAutoPlayCardWhitelist$dualAutoPlayWhiteList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return map;
                }
            }
        });
    }

    public static boolean LIZ(boolean z) {
        HashMap map;
        if (z) {
            Lazy lazy = LIZJ;
            if (C489001ob.LIZ("303.*", (HashMap) lazy.getValue()) || C489001ob.LIZ("325.*", (HashMap) lazy.getValue())) {
                return true;
            }
            return false;
        }
        Lazy lazy2 = LIZJ;
        if (lazy2.getValue() != null && (map = (HashMap) lazy2.getValue()) != null && map.size() > 0) {
            return true;
        }
        return false;
    }
}
