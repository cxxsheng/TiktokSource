package com.bytedance.android.marketing.sdk.impl.data;

import X.C21238817xH;
import X.C2339091GaW;
import X.C2339101GaX;
import X.C2339251Gam;
import X.C496101pk;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class RitDataWrapper {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final String LIZ;
    public final C2339091GaW LIZIZ;
    public final Map<String, C2339101GaX> LIZJ;
    public String LIZLLL;
    public Set<String> LJ;
    public WeakReference<FrameLayout> LJFF;
    public String LJI;
    public Map<String, ? extends Object> LJII;
    public Map<String, ? extends Object> LJIIIIZZ;
    public String LJIIIZ;
    public JSONObject LJIIJ;

    public final void LIZIZ(String str) {
        Boolean boolLJ;
        Iterator it = ((LinkedHashMap) this.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            C2339101GaX c2339101GaX = (C2339101GaX) ((Map.Entry) it.next()).getValue();
            RitDataWrapper ritDataWrapperLJIIIIZZ = c2339101GaX.LJIIIIZZ();
            if (ritDataWrapperLJIIIIZZ != null) {
                if (Intrinsics.areEqual(ritDataWrapperLJIIIIZZ.LJIIIZ, "v4")) {
                    C21238817xH c21238817xH = c2339101GaX.LJ;
                    if (c21238817xH == null || (boolLJ = c21238817xH.LJ()) == null || boolLJ.booleanValue()) {
                        C2339101GaX.LJIIL(c2339101GaX, null, null, null, str, 7);
                    }
                } else {
                    Set<String> set = ritDataWrapperLJIIIIZZ.LJ;
                    if (set != null && set.contains(c2339101GaX.LIZJ)) {
                        C2339101GaX.LJIIL(c2339101GaX, null, null, null, str, 7);
                    }
                }
            }
        }
    }

    public final void LIZ(String str, String str2) {
        for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
            if (!C2339251Gam.LIZ(str) || Intrinsics.areEqual(entry.getKey(), str)) {
                C2339101GaX c2339101GaX = (C2339101GaX) entry.getValue();
                c2339101GaX.getClass();
                C2339101GaX.LJIIL(c2339101GaX, null, null, null, str2, 7);
            }
        }
    }

    public RitDataWrapper(String pageId, String rit, C2339091GaW pageWrapper) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(rit, "rit");
        Intrinsics.checkNotNullParameter(pageWrapper, "pageWrapper");
        this.LIZ = pageId;
        this.LIZIZ = pageWrapper;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = "";
        this.LJ = new LinkedHashSet();
    }

    public final void LIZJ(String rit, String compName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(rit, "rit");
        Intrinsics.checkNotNullParameter(compName, "compName");
        if (jSONObject == null) {
            return;
        }
        C2339101GaX c2339101GaX = (C2339101GaX) ((LinkedHashMap) this.LIZJ).get(compName);
        if (c2339101GaX == null) {
            c2339101GaX = new C2339101GaX(this.LIZ, rit, compName, new ALambdaS882S0100000_51(this, 143));
        }
        this.LIZJ.put(compName, c2339101GaX);
        try {
            c2339101GaX.LJFF = jSONObject;
            Gson gson = C496101pk.LIZ;
            c2339101GaX.LJ = (C21238817xH) C496101pk.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C21238817xH.class);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.dat.com48", "ucom30d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
