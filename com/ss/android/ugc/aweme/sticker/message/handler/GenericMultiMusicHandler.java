package com.ss.android.ugc.aweme.sticker.message.handler;

import X.C418520GMl;
import X.C533270Kp0;
import X.InterfaceC714720Rtz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class GenericMultiMusicHandler implements InterfaceC714720Rtz {
    public final Function1<String, Unit> LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC714720Rtz
    public final String LIZ() {
        return (String) this.LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenericMultiMusicHandler(Function1<? super String, Unit> chooseMusic) {
        Intrinsics.checkNotNullParameter(chooseMusic, "chooseMusic");
        this.LIZ = chooseMusic;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(467));
    }

    @Override // X.InterfaceC714720Rtz
    public final boolean LIZJ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.LIZ != 41 || message.LIZIZ != 41 || LIZLLL(message).length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC714720Rtz
    public final void LIZIZ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericMultiMusicHandler handleEffectMessage ");
        sb.append(message);
        ToolsLogUtil.i(c418520GMl, StringBuilderCache.release(sb));
        String strLIZLLL = LIZLLL(message);
        if (strLIZLLL.length() > 0) {
            this.LIZ.invoke(strLIZLLL);
        }
    }

    public static String LIZLLL(C533270Kp0 c533270Kp0) {
        boolean z;
        try {
            String str = c533270Kp0.LIZLLL;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return "";
            }
            String str2 = c533270Kp0.LIZLLL;
            if (str2 == null) {
                str2 = "";
            }
            JSONObject jSONObject = new JSONObject(str2);
            if (!Intrinsics.areEqual(jSONObject.optString("interface"), "music_panel_select")) {
                return "";
            }
            String strOptString = jSONObject.optString("music_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mes.ha.gen44", "gmuid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
