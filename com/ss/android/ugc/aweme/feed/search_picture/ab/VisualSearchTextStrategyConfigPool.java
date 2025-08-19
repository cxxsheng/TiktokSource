package com.ss.android.ugc.aweme.feed.search_picture.ab;

import X.C1218200hhH;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("visual_search_text_strategy_config_pool")
/* loaded from: classes20.dex */
public final class VisualSearchTextStrategyConfigPool {

    @Group(isDefault = true, value = "默认不包含任何值")
    public static final Map<String, Object> LIZ = MapsKt__MapsKt.emptyMap();
    public static Map<String, C1218200hhH> LIZIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(369));

    public static ArrayList LIZ(String[] names) {
        Map<String, C1218200hhH> mapMapOf;
        Intrinsics.checkNotNullParameter(names, "names");
        ArrayList arrayList = new ArrayList();
        for (String str : names) {
            if (!LIZIZ.isEmpty()) {
                mapMapOf = LIZIZ;
            } else {
                try {
                    Object objFromJson = GsonHelper.get().fromJson(((Map) LIZJ.getValue()).toString(), new TypeToken<Map<String, ? extends C1218200hhH>>() { // from class: X.0hhJ
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    mapMapOf = (Map) objFromJson;
                    LIZIZ = mapMapOf;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sea296.ab.vis20", "g", "java/lang/Exception", ProfileManager.VERSION);
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_1", new C1218200hhH("default", null, "其他", "识别图片")));
                }
            }
            C1218200hhH c1218200hhH = mapMapOf.get(str);
            if (c1218200hhH != null) {
                arrayList.add(c1218200hhH);
            }
        }
        return arrayList;
    }
}
