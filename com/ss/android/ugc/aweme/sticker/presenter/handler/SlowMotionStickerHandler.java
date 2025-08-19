package com.ss.android.ugc.aweme.sticker.presenter.handler;

import X.C0ROB;
import X.C0RQ2;
import X.C0RQX;
import X.C688990Qta;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C700330RSi;
import X.InterfaceC699930RQu;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class SlowMotionStickerHandler extends C0RQ2 implements C0ROB {
    public final LifecycleOwner b;
    public final C689040Qtf<Boolean> c;
    public final Function0<Effect> d;
    public final C692300Qyv<C688990Qta> e;
    public final C692300Qyv f;
    public volatile boolean g;
    public final Function2<Boolean, Float, Unit> h;
    public final AObjectS286S0100000_16 i;

    @Override // X.C0RQ2
    public final void LJ() {
        this.c.LIZ(this.i);
        this.h.invoke(Boolean.FALSE, Float.valueOf(-1.0f));
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJJIJIIJIL(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.c.observe(this.b, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlowMotionStickerHandler(LifecycleOwner lifecycleOwner, C689040Qtf<Boolean> recordHasStopped, Function0<? extends Effect> currentSticker) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recordHasStopped, "recordHasStopped");
        Intrinsics.checkNotNullParameter(currentSticker, "currentSticker");
        this.b = lifecycleOwner;
        this.c = recordHasStopped;
        this.d = currentSticker;
        C692300Qyv<C688990Qta> c692300Qyv = new C692300Qyv<>(new C688990Qta(0));
        this.e = c692300Qyv;
        this.f = c692300Qyv;
        this.h = new ALambdaS953S0100000_16(this, 63);
        this.i = new AObjectS286S0100000_16(this, 398);
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        boolean z;
        float f;
        if (C0RQX.LJJIJIIJIL(this.d.invoke()) && i == 72) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive speed change message,arg3:");
            sb.append(str);
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
            boolean z2 = false;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    f = (float) JSONObjectProtectorUtils.getDouble(new JSONObject(str), "recordRate");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pre.ha.slo4", "res5recspe1", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                f = -1.0f;
            }
            Function2<Boolean, Float, Unit> function2 = this.h;
            if (f != -1.0f && f != 1.0f) {
                z2 = true;
            }
            function2.invoke(Boolean.valueOf(z2), Float.valueOf(f));
        }
    }
}
