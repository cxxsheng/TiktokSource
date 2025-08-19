package com.ss.android.ugc.aweme.sticker.presenter.handler;

import X.C0RQ2;
import X.C700330RSi;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class FetchUserStickerHandler extends C0RQ2 {
    public final Function3<String, String, Function1<? super String, Unit>, Unit> b;
    public String c;

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FetchUserStickerHandler(Function3<? super String, ? super String, ? super Function1<? super String, Unit>, Unit> fetchUser) {
        Intrinsics.checkNotNullParameter(fetchUser, "fetchUser");
        this.b = fetchUser;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        String strOptString = "";
        if (effect != null && effect.getExtra() != null && !TextUtils.isEmpty(effect.getExtra())) {
            try {
                strOptString = new JSONObject(effect.getExtra()).optString("default_mention", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gmenusid", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (strOptString != null) {
                if (strOptString.length() > 0) {
                    this.b.invoke(session.LIZ.getEffectId(), strOptString, new ALambdaS893S0100000_9(this, 642));
                    return;
                } else {
                    this.c = null;
                    return;
                }
            }
        }
        this.c = null;
    }
}
