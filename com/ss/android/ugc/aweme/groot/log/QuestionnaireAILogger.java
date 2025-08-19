package com.ss.android.ugc.aweme.groot.log;

import X.InterfaceC1240890iHs;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class QuestionnaireAILogger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(310));

    public static void LIZIZ(String where, String what) {
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(what, "what");
        ((InterfaceC1240890iHs) LIZ.getValue()).i(where, what);
    }

    public static void LIZ(String where, String what, Throwable th) {
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(what, "what");
        ((InterfaceC1240890iHs) LIZ.getValue()).e(where, what, th);
    }

    public static void LIZJ(String where, String what, QuestionCache questionCache) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(what, "what");
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) LIZ.getValue();
        if (questionCache != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(questionCache);
        } else {
            jSONObject = null;
        }
        interfaceC1240890iHs.LJFF(where, what, jSONObject);
    }
}
