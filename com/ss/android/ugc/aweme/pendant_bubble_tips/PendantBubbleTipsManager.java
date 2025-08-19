package com.ss.android.ugc.aweme.pendant_bubble_tips;

import X.C1132340fSn;
import X.InterfaceC1132140fST;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PendantBubbleTipsManager implements InterfaceC1132140fST {
    public static String LIZJ;
    public static C1132340fSn LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static final PendantBubbleTipsManager LIZ = new PendantBubbleTipsManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(386));
    public static int LIZLLL = LJIIIZ().getInt("task_id", 0);

    @Override // X.InterfaceC1132140fST
    public final boolean LIZLLL() {
        return LJII;
    }

    @Override // X.InterfaceC1132140fST
    public final boolean LJI() {
        return LJI;
    }

    @Override // X.InterfaceC1132140fST
    public final int getTaskId() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1132140fST
    public final String getTaskKey() {
        return LIZJ;
    }

    @Override // X.InterfaceC1132140fST
    public final void LIZIZ() {
        LJFF = false;
        LJII = false;
    }

    @Override // X.InterfaceC1132140fST
    public final void LIZJ() {
        LJFF = false;
        LJII = false;
    }

    public static Keva LJIIIZ() {
        return (Keva) LIZIZ.getValue();
    }

    @Override // X.InterfaceC1132140fST
    public final int LJFF() {
        C1132340fSn c1132340fSn = LJ;
        if (c1132340fSn != null) {
            return c1132340fSn.LJIILLIIL();
        }
        return 0;
    }

    @Override // X.InterfaceC1132140fST
    public final int LJII() {
        C1132340fSn c1132340fSn = LJ;
        if (c1132340fSn != null) {
            return c1132340fSn.LJFF();
        }
        return 0;
    }

    @Override // X.InterfaceC1132140fST
    public final int getAwardAmount() {
        C1132340fSn c1132340fSn = LJ;
        if (c1132340fSn != null) {
            return c1132340fSn.LIZIZ();
        }
        return 0;
    }

    @Override // X.InterfaceC1132140fST
    public final void LIZ() {
        String strLJIIIIZZ;
        C1132340fSn c1132340fSn = LJ;
        if (c1132340fSn != null) {
            strLJIIIIZZ = c1132340fSn.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        LJFF = !TextUtils.isEmpty(strLJIIIIZZ);
        LJII = true;
    }

    public static void LJIIJJI() {
        LJIIIZ().storeInt("task_id", LIZLLL);
        LJIIIZ().storeString("task_key", LIZJ);
        LJIIIZ().storeBoolean("has_clicked", LJI);
    }

    @Override // X.InterfaceC1132140fST
    public final void LJIIJ() throws JSONException {
        int iLJIIL;
        if (LJFF) {
            C1132340fSn c1132340fSn = LJ;
            if (c1132340fSn != null) {
                iLJIIL = c1132340fSn.LJIIL();
            } else {
                iLJIIL = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("positions", "daily_read_20s");
            jSONObject.put("targetPosition", iLJIIL);
            EventCenter.enqueueEvent(new Event("scroll_to", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            ALog.i("JsEventHelper", "sendVideoAwardRedirectEvent is called， send guide to public welfare event");
            LJI = true;
            LJIIJJI();
        }
    }

    static {
        LIZJ = "";
        String string = LJIIIZ().getString("task_key", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZJ = string;
        LJI = LJIIIZ().getBoolean("has_clicked", false);
    }

    @Override // X.InterfaceC1132140fST
    public final String LJIIIIZZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&scroll_to=daily_read_20s&targetPosition=1");
            return StringBuilderCache.release(sb);
        }
        return schema;
    }

    @Override // X.InterfaceC1132140fST
    public final void LJ(C1132340fSn c1132340fSn) {
        int iLJIILIIL;
        String strLJIILJJIL;
        LJ = c1132340fSn;
        LJFF = false;
        if (c1132340fSn != null) {
            iLJIILIIL = c1132340fSn.LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        LIZLLL = iLJIILIIL;
        if (c1132340fSn == null || (strLJIILJJIL = c1132340fSn.LJIILJJIL()) == null) {
            strLJIILJJIL = "";
        }
        LIZJ = strLJIILJJIL;
        LJI = false;
        LJIIJJI();
    }
}
