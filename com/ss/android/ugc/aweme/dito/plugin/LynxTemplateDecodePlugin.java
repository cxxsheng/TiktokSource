package com.ss.android.ugc.aweme.dito.plugin;

import X.C1007370cDE;
import X.C1494240osV;
import X.C1906430zbK;
import X.C508930Jqq;
import android.net.Uri;
import android.os.Looper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public class LynxTemplateDecodePlugin extends AbsDitoLifeCyclePlugin {
    public static final Map<String, Integer> h = new LinkedHashMap();
    public final boolean d;
    public String e = "";
    public String f = "";
    public final Function0<String> g = new ALambdaS862S0100000_31(this, 376);

    public LynxTemplateDecodePlugin(boolean z) {
        this.d = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LIZ().LJJIII().observeForever(new C508930Jqq(new ALambdaS915S0100000_31(this, 172)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Looper.myQueue().addIdleHandler(new C1494240osV(this.e, this.f));
    }

    public final boolean LJIILL(String str) {
        boolean zBooleanValue = false;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        if (this.d) {
            return true;
        }
        try {
            Boolean boolLIZJ = C1007370cDE.LIZJ(Uri.parse(str).getQueryParameter("enable_code_cache_when_page_created"));
            if (boolLIZJ != null) {
                zBooleanValue = boolLIZJ.booleanValue();
                return zBooleanValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.plu.lyn74", "isenacodcawhpagcr", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }
}
