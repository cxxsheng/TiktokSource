package com.bytedance.interaction.game.base.monitor;

import X.C1529430pnG;
import X.C1529450pnI;
import X.C497001pt;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.forest.utils.UriParserKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class InteractiveMonitorReport {
    public static final InteractiveMonitorReport LIZJ = new InteractiveMonitorReport("interactive_sdk");
    public final C1529430pnG LIZ;
    public final Lazy LIZIZ;

    public InteractiveMonitorReport(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = new C1529430pnG(bid);
        new ArrayList();
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(183));
    }

    public final void LIZJ(Uri uri, String matchRule, String bid, boolean z) throws JSONException {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(matchRule, "matchRule");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "group");
        C1529450pnI c1529450pnI = new C1529450pnI("bdi_js_file_predefine", uri);
        c1529450pnI.LIZIZ.LIZ(matchRule, "matchRule");
        c1529450pnI.LIZIZ.LIZ(Boolean.valueOf(z), "success");
        c1529450pnI.LIZIZ.LIZ(strSafeGetQueryParameter, "group");
        C497001pt c497001pt = (C497001pt) this.LIZIZ.getValue();
        if (c497001pt != null) {
            objLIZ = c497001pt.LIZ();
        } else {
            objLIZ = "";
        }
        c1529450pnI.LIZIZ.LIZ(objLIZ, "vid");
        c1529450pnI.LIZIZ.LIZ(bid, "bid");
        this.LIZ.LIZ(c1529450pnI);
    }

    public final void LIZLLL(int i, Uri uri, String bid, JSONObject matchRulesRes) throws JSONException {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(matchRulesRes, "matchRulesRes");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "group");
        C1529450pnI c1529450pnI = new C1529450pnI("bdi_js_file_get_finish", uri);
        c1529450pnI.LIZIZ.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(matchRulesRes), "matchRules");
        c1529450pnI.LIZIZ.LIZ(Integer.valueOf(i), "success");
        c1529450pnI.LIZIZ.LIZ(strSafeGetQueryParameter, "group");
        C497001pt c497001pt = (C497001pt) this.LIZIZ.getValue();
        if (c497001pt != null) {
            objLIZ = c497001pt.LIZ();
        } else {
            objLIZ = "";
        }
        c1529450pnI.LIZIZ.LIZ(objLIZ, "vid");
        c1529450pnI.LIZIZ.LIZ(bid, "bid");
        this.LIZ.LIZ(c1529450pnI);
    }

    public final void LIZ(String matchRule, long j, boolean z, boolean z2, String from, Uri uri, String error) throws JSONException {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(matchRule, "matchRule");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(error, "error");
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "group");
        C1529450pnI c1529450pnI = new C1529450pnI("bdi_js_file_load", uri);
        c1529450pnI.LIZIZ.LIZ(matchRule, "matchRule");
        c1529450pnI.LIZIZ.LIZ(Long.valueOf(j), "duration");
        c1529450pnI.LIZIZ.LIZ(Boolean.valueOf(z2), "useOffline");
        c1529450pnI.LIZIZ.LIZ(Boolean.valueOf(z), "loadSuccess");
        c1529450pnI.LIZIZ.LIZ(error, "error");
        c1529450pnI.LIZIZ.LIZ(strSafeGetQueryParameter, "group");
        c1529450pnI.LIZIZ.LIZ(from, "from");
        C497001pt c497001pt = (C497001pt) this.LIZIZ.getValue();
        if (c497001pt != null) {
            objLIZ = c497001pt.LIZ();
        } else {
            objLIZ = "";
        }
        c1529450pnI.LIZIZ.LIZ(objLIZ, "vid");
        this.LIZ.LIZ(c1529450pnI);
    }
}
