package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C0T11;
import X.C744200T1b;
import com.GlobalProxyLancet;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes10.dex */
public final class EffectTextBean extends C744200T1b {
    public InnerEffectTextLayoutConfig LIZJ;
    public Set<EffectTextFontBean> LIZLLL;
    public final C0T11 LJ;

    public EffectTextBean() {
        throw null;
    }

    public final int hashCode() {
        return this.LIZ.getEffectId().hashCode();
    }

    @Override // X.C744200T1b
    public final boolean LIZIZ() {
        if (!this.LJ.LIZ() && !this.LJ.LIZIZ && !super.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectTextBean) {
            return Intrinsics.areEqual(((C744200T1b) obj).LIZ.getEffectId(), this.LIZ.getEffectId());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$isNeedDownload$1
            if (r0 == 0) goto L45
            r4 = r6
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$isNeedDownload$1 r4 = (com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$isNeedDownload$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L45
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L4b
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 != 0) goto L43
        L2a:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r0 = r5.LIZIZ()
            if (r0 != 0) goto L43
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r5.LIZ
            r4.label = r1
            java.lang.Object r3 = com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt.LIZ(r0, r4)
            if (r3 != r2) goto L22
            return r2
        L43:
            r1 = 0
            goto L2a
        L45:
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$isNeedDownload$1 r4 = new com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean$isNeedDownload$1
            r4.<init>(r5, r6)
            goto L12
        L4b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public EffectTextBean(Effect effect, C0T11 effectExtra) {
        HashSet hashSet = new HashSet();
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(effectExtra, "effectExtra");
        super(effect);
        this.LIZJ = null;
        this.LIZLLL = hashSet;
        this.LJ = effectExtra;
    }

    public final Object LIZLLL(List<EffectTextFontBean> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new EffectTextBean$parseEffectTextRes$2(this, list, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
