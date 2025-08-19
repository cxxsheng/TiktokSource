package com.bytedance.locallife.biz.plugin;

import X.C1494120osJ;
import X.C1504030p8I;
import X.C1906380zbF;
import Y.AObserverS261S0100000_31;
import android.net.Uri;
import android.os.Looper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public class LynxTemplateDecodePlugin extends AbsDitoLifeCyclePlugin {
    public static final Map<String, Integer> h = new LinkedHashMap();
    public final boolean d;
    public String e = "";
    public String f = "";
    public final Function0<String> g = new ALambdaS862S0100000_31(this, 229);

    public LynxTemplateDecodePlugin(boolean z) {
        this.d = z;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJIII().observeForever(new AObserverS261S0100000_31(this, 0));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Looper.myQueue().addIdleHandler(new C1494120osJ(this.e, this.f));
    }

    public final boolean LJIJI(String str) {
        boolean zBooleanValue = false;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        if (this.d) {
            return true;
        }
        try {
            Boolean boolLIZJ = C1504030p8I.LIZJ(Uri.parse(str).getQueryParameter("enable_code_cache_when_page_created"));
            if (boolLIZJ != null) {
                zBooleanValue = boolLIZJ.booleanValue();
                return zBooleanValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.plu.lyn74", "isenacodcawhpagcr", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }
}
