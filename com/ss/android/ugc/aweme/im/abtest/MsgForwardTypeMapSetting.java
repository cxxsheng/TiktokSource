package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@SettingsKey("im_awe_type_forward_remap")
/* loaded from: classes.dex */
public final class MsgForwardTypeMapSetting {

    @Group("默认")
    public static final HashMap<String, Map<String, Double>> LIZ;
    public static final Lazy LIZIZ;

    static {
        HashMap<String, Map<String, Double>> map = new HashMap<>();
        map.put("8", MapsKt__MapsKt.hashMapOf(TuplesKt.to("804", Double.valueOf(800.0d))));
        LIZ = map;
        LIZIZ = LazyKt__LazyJVMKt.lazy((MsgForwardTypeMapSetting$value$2) new Function0<Map<Integer, ? extends Map<Integer, ? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.im.abtest.MsgForwardTypeMapSetting$value$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends Map<Integer, ? extends Integer>> invoke() {
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    HashMap<String, Map<String, Double>> map2 = MsgForwardTypeMapSetting.LIZ;
                    ?? r0 = (Map) settingsManager.getValueSafely("im_awe_type_forward_remap", HashMap.class, map2);
                    if (r0 != 0) {
                        map2 = r0;
                    }
                    return MsgForwardTypeMapSetting.LIZ(map2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.MsgForwardTypeMapSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog2.LIZLLL(IMModuleTag.SHARE, "MsgForwardTypeMapSetting", e);
                    return MsgForwardTypeMapSetting.LIZ(MsgForwardTypeMapSetting.LIZ);
                }
            }
        });
    }

    public static Map LIZ(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Map map3 = (Map) entry.getValue();
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                HashMap map4 = new HashMap();
                map2.put(Integer.valueOf(iIntValue), map4);
                for (Map.Entry entry2 : map3.entrySet()) {
                    Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) entry2.getKey());
                    if (intOrNull2 != null) {
                        map4.put(Integer.valueOf(intOrNull2.intValue()), Integer.valueOf((int) ((Number) entry2.getValue()).doubleValue()));
                    }
                }
            }
        }
        return map2;
    }
}
