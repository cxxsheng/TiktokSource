package com.bytedance.locallife.live.lynx.jsb;

import X.AbstractC1511050pJc;
import X.C2321541FnJ;
import X.C2340481Gcl;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CheckLoginStatusMethod extends AbstractC1511050pJc {
    @Override // X.AbstractC1511050pJc
    public final String LIZ() {
        return "checkLoginStatus";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckLoginStatusMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511050pJc
    public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C2321541FnJ c2321541FnJ = this.LIZJ;
            if (c2321541FnJ != null) {
                Context context = c2321541FnJ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "it.context");
                Activity activityLIZ = ContextExtKt.LIZ(context);
                if (activityLIZ != null) {
                    C2340481Gcl.LIZ(activityLIZ, new ALambdaS556S0200000_31(this, (CheckLoginStatusMethod) callback, (Function1<? super Map<String, ? extends Object>, Unit>) 49), null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.js.che15", "hmet", "java/lang/Exception", ProfileManager.VERSION);
            LiveLifeSaaSUtil.LJ().e("CheckLoginStatusMethod", e.getMessage(), e);
            AbstractC1511050pJc.LIZJ("failed", callback);
        }
    }
}
