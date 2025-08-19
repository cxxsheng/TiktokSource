package com.ss.android.sdk.webview;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("gecko_clean_ak_extra")
/* loaded from: classes.dex */
public final class GeckoCleanAk {

    @Group(isDefault = true, value = "默认无")
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GeckoCleanAk$CleanAk$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.sdk.webview.GeckoCleanAk$CleanAk$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            try {
                return (Map) ABManager.getInstance().getValueSafely(true, "gecko_clean_ak_extra", 31744, Map.class, GeckoCleanAk.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.sd.we.GeckoCleanAk$CleanAk$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return GeckoCleanAk.LIZ;
            }
        }
    });
}
