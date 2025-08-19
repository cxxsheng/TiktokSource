package com.bytedance.gamecp.cloudgame_impl.utils;

import X.C124T;
import X.C1681010tjk;
import X.C19613511hi;
import X.C197347123a;
import X.C197358123l;
import X.C197407125i;
import X.C19758012Bz;
import X.C408130Fse;
import android.content.Context;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PreCheckUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(258));
    public static long LIZIZ;

    public static boolean LIZ(CloudGameStartParam cloudGameStartParam) throws JSONException {
        Lazy lazy = LIZ;
        if (!((C124T) lazy.getValue()).LIZ()) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ < ((C124T) lazy.getValue()).LIZJ()) {
            C197347123a.LIZJ("checkInitRequestShake, request too often");
            if (cloudGameStartParam != null) {
                String gameId = cloudGameStartParam.LIZLLL;
                String str = cloudGameStartParam.LJJIFFI;
                if (str == null) {
                    str = "";
                }
                String enterMethod = cloudGameStartParam.LJJ;
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                LiveTracingMonitor.EventModule eventModule = C197407125i.f4001m;
                LiveTracingMonitor.EventType eventType = C197407125i.n;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cg_gameid_gp", gameId);
                jSONObject.put("enter_from", str);
                jSONObject.put("enter_method", enterMethod);
                LiveTracingMonitor.LIZ("ttlive_cg_launch_anti_shake", eventModule, eventType, jSONObject, new JSONObject(), new JSONObject());
                CloudGameInternalDataProvider.U.getClass();
                String strLJIILIIL = C19613511hi.LJIILIIL();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("cg_gameid_gp", gameId);
                jSONObject3.put("enter_from", str);
                jSONObject3.put("enter_method", enterMethod);
                C1681010tjk.LIZ("cloudgaming", "boot", "launch_anti_shake", strLJIILIIL, "", null, null, jSONObject2, jSONObject3);
                return false;
            }
            return false;
        }
        LIZIZ = jCurrentTimeMillis;
        return true;
    }

    public static void LIZIZ(Context ctx, CloudGameStartParam startParam, Function0 next, Function0 fail) {
        C19758012Bz c19758012Bz;
        CGCoreProvider cGCoreProvider;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(fail, "fail");
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(startParam.LIZLLL);
        if ((c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && cGCoreProvider.LJJLI()) || !startParam.LIZLLL() || C408130Fse.LIZ(startParam.LJJ) || Intrinsics.areEqual(startParam.LJIJJ, "same_style")) {
            next.invoke();
            return;
        }
        String str = startParam.LIZLLL;
        String str2 = startParam.LJ;
        if (str2 == null) {
            str2 = "";
        }
        TxLoginInstance.LJIIIZ(ctx, str, str2, new ALambdaS512S0200000_39(startParam, (CloudGameStartParam) next, (Function0<Unit>) 156), new ALambdaS615S0200000_39(next, (Function0<Unit>) fail, (Function0<Unit>) 14));
    }
}
