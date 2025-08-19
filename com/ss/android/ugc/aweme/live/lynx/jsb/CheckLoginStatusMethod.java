package com.ss.android.ugc.aweme.live.lynx.jsb;

import X.AbstractC1510540pIn;
import X.C2321491FnE;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CheckLoginStatusMethod extends AbstractC1510540pIn {
    @Override // X.AbstractC1510540pIn
    public final String LIZ() {
        return "checkLoginStatus";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckLoginStatusMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510540pIn
    public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C2321491FnE c2321491FnE = this.LIZJ;
            if (c2321491FnE != null) {
                Context context = c2321491FnE.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityLIZ = ContextExtKt.LIZ(context);
                if (activityLIZ != null) {
                    LiveLocalLifeUtil.LIZ(activityLIZ, new ALambdaS556S0200000_31(this, (CheckLoginStatusMethod) callback, (Function1<? super Map<String, ? extends Object>, Unit>) 74), null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ly.js.che15", "hmet", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("CheckLoginStatusMethod", e.getMessage(), e);
            AbstractC1510540pIn.LIZJ("failed", callback);
        }
    }
}
