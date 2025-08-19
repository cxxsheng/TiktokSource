package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
    public InfiniAudioEffectViewComponent$sceneActions$1$7(Object obj) {
        super(1, obj, InfiniAudioEffectViewComponent.class, "isDefaultEffect", "isDefaultEffect(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke(com.ss.android.ugc.effectmanager.effect.model.Effect r5) {
        /*
            r4 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r3 = r4.receiver
            com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectViewComponent r3 = (com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectViewComponent) r3
            r3.getClass()
            java.lang.String r1 = r5.getUnzipPath()
            X.0S03 r0 = r3.t0()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData r0 = r0.d
            r2 = 0
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.getEffectPath()
        L1d:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L3f
            java.lang.String r1 = r5.getEffectId()
            X.0S03 r0 = r3.t0()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData r0 = r0.d
            if (r0 == 0) goto L33
            java.lang.String r2 = r0.getUploadId()
        L33:
            boolean r0 = android.text.TextUtils.equals(r1, r2)
            if (r0 == 0) goto L3f
            r0 = 1
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3f:
            r0 = 0
            goto L3a
        L41:
            r0 = r2
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectViewComponent$sceneActions$1$7.invoke(com.ss.android.ugc.effectmanager.effect.model.Effect):java.lang.Boolean");
    }
}
