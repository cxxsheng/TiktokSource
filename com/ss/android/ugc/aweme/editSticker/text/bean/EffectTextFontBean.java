package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C744200T1b;
import X.C744260T1h;
import com.GlobalProxyLancet;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes10.dex */
public final class EffectTextFontBean extends C744200T1b {
    public final C744260T1h LIZJ;

    public final int hashCode() {
        return this.LIZ.getEffectId().hashCode();
    }

    public final Object LIZJ(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new EffectTextFontBean$isFontFileExit$2(this, null), continuation);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectTextBean) {
            return Intrinsics.areEqual(((C744200T1b) obj).LIZ.getResourceId(), this.LIZ.getResourceId());
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextFontBean(Effect effect, C744260T1h extra) {
        super(effect);
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZJ = extra;
    }
}
