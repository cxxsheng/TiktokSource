package com.bytedance.bdp.service.plug.dynamic_container.service.optimize;

import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpDynamicContainerSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(206));
    public static JSONObject LIZIZ;
    public static String LIZJ;
    public static HashMap<String, List<String>> LIZLLL;
    public static ArrayList<SchemaConfig> LJ;
    public static String LJFF;

    public static JSONObject LIZ() {
        JSONObject miniAppSettings = LIZIZ;
        if (miniAppSettings == null) {
            miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_dynamic_container_config");
            if (miniAppSettings == null) {
                miniAppSettings = new JSONObject();
            }
            LIZIZ = miniAppSettings;
        }
        return miniAppSettings;
    }
}
