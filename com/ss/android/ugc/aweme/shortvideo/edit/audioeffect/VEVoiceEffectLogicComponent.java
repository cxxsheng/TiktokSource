package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C0S0H;
import X.C0SFF;
import X.C0SJ8;
import X.C0SK6;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C709530Rlc;
import X.C715160Ruh;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716010Rw4;
import X.InterfaceC716520Rwt;
import X.InterfaceC718410Rzw;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS174S0400000_17;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class VEVoiceEffectLogicComponent extends LogicComponent<InterfaceC718410Rzw> implements InterfaceC718410Rzw, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public String e;

    @Override // X.C0SJ8
    public final void Jb() {
    }

    @Override // X.C0SJ8
    public final void Kb(Effect effect) {
    }

    @Override // X.C0SJ8
    public final void LIZIZ() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC716520Rwt t0() {
        return (InterfaceC716520Rwt) this.b.getValue(this, f[0]);
    }

    public final VideoPublishEditModel u0() {
        return (VideoPublishEditModel) this.c.getValue(this, f[1]);
    }

    @Override // X.C0SJ8
    public final boolean Rb() {
        AudioEffectParam audioEffectParam;
        if (u0().veAudioEffectParam == null || ((audioEffectParam = u0().veAudioEffectParam) != null && audioEffectParam.m970isVoiceConversion())) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VEVoiceEffectLogicComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VEVoiceEffectLogicComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VEVoiceEffectLogicComponent.class, "editAudioEffectApi", "getEditAudioEffectApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/EditAudioEffectApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        if (u0().veAudioEffectParam != null) {
            AudioEffectParam audioEffectParam = u0().veAudioEffectParam;
            if (audioEffectParam != null && audioEffectParam.m970isVoiceConversion()) {
                return;
            }
            t0().Co(new C715160Ruh("clear", null, 12));
            C709530Rlc.LIZ(u0());
            this.e = "";
            u0().veAudioEffectParam = null;
        }
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        C0SK6.LIZ().getClass();
        return AudioEffectManager.LIZ(effect);
    }

    @Override // X.C0SJ8
    public final boolean Sb(Effect effect) {
        boolean z = false;
        if (effect != null && C0SFF.LIZ(effect)) {
            z = true;
        }
        return !z;
    }

    @Override // X.C0SJ8
    public final boolean Yb(Effect effect) {
        String effectId;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId, this.e) || this.e.length() <= 0) {
            return false;
        }
        return true;
    }

    public VEVoiceEffectLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC716010Rw4.class);
        this.e = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(androidx.fragment.app.FragmentActivity r19, com.ss.android.ugc.effectmanager.effect.model.Effect r20) {
        /*
            r18 = this;
            java.lang.String r0 = "context"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r20 != 0) goto La
            return
        La:
            r2 = r18
            X.0Rwt r0 = r2.t0()
            androidx.lifecycle.MutableLiveData r0 = r0.Ll()
            java.lang.Object r4 = r0.getValue()
            X.0S1H r4 = (X.C0S1H) r4
            if (r4 == 0) goto Laf
            java.lang.String r0 = r20.getUnzipPath()
            int r0 = r0.length()
            r8 = 0
            r1 = 1
            if (r0 <= 0) goto Laf
            X.0Rwt r0 = r2.t0()
            androidx.lifecycle.MutableLiveData r0 = r0.pQ0()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Ldc
            boolean r5 = r0.booleanValue()
        L3c:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r2.u0()
            boolean r3 = r0.isFastImport()
            if (r5 == 0) goto Lc5
            if (r3 == 0) goto Lc5
            int r7 = r4.LJJIJIIJI()
        L4c:
            int r8 = r4.LLILII()
        L50:
            com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam r5 = new com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam
            java.lang.String r6 = r20.getEffectId()
            java.lang.String r9 = r20.getUnzipPath()
            java.lang.String r10 = X.C718380Rzt.LIZ(r20)
            r11 = 0
            int r12 = r4.getDuration()
            kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager> r0 = com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager.LIZ
            com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager r0 = X.C0SK6.LIZ()
            java.lang.String r3 = r20.getUnzipPath()
            r0.getClass()
            if (r3 != 0) goto Lb4
            r13 = 0
        L73:
            r14 = 0
            java.lang.String r16 = ""
            r15 = r11
            r17 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r5.setShowErrorToast(r1)
            X.0Rwt r1 = r2.t0()
            X.0Ruh r0 = X.C715150Rug.LIZ(r5)
            r1.Co(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r2.u0()
            X.C709530Rlc.LIZ(r0)
            X.0ln2 r3 = new X.0ln2
            android.app.Activity r1 = X.C2274291DtI.LJ(r2)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            java.lang.String r0 = X.C0RQX.LIZJ(r20)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS490S0200000_17 r1 = new kotlin.jvm.internal.ALambdaS490S0200000_17
            r0 = 72
            r1.<init>(r5, r2, r0)
            r3.LIZ(r1)
        Laf:
            java.lang.String r0 = ""
            r2.e = r0
            return
        Lb4:
            kotlin.Lazy<X.0SZW> r0 = com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0SZW r0 = (X.C0SZW) r0
            X.0WoD r0 = r0.LIZ
            java.lang.Object r13 = r0.get(r3)
            byte[] r13 = (byte[]) r13
            goto L73
        Lc5:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r2.u0()
            if (r0 == 0) goto Lda
            boolean r0 = r0.isFastImport()
            if (r0 != r1) goto Lda
            r0 = 1
        Ld2:
            r7 = r0 ^ 1
            if (r5 == 0) goto L50
            if (r3 == 0) goto L50
            goto L4c
        Lda:
            r0 = 0
            goto Ld2
        Ldc:
            r5 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.VEVoiceEffectLogicComponent.s0(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            iFoundationAVServiceLIZ.setLastStickerId(effectInList.getEffectId(), effectInList.getResourceId(), -1);
        }
        CreativeMonitorExperiment.LJII("select_voice_effect", new ALambdaS16S2200000_9(effectInList, this, enterMethod, tabName, 3));
    }

    @Override // X.C0SJ8
    public final void Mb(FragmentActivity context, final Effect effect, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> onApplySucceed, Function1<? super Effect, Unit> onApplyFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onApplySucceed, "onApplySucceed");
        Intrinsics.checkNotNullParameter(onApplyFailed, "onApplyFailed");
        if (LLZZ(effect)) {
            if (function12 != null) {
                function12.invoke(effect);
            }
            s0(context, effect);
            onApplySucceed.invoke(effect, this);
            return;
        }
        if (function1 != null) {
            function1.invoke(effect);
        }
        final ALambdaS174S0400000_17 aLambdaS174S0400000_17 = new ALambdaS174S0400000_17((Function1) function12, (Function1<? super Effect, Unit>) this, (VEVoiceEffectLogicComponent) context, (FragmentActivity) onApplySucceed, (Function2<? super Effect, ? super C0SJ8, Unit>) 0);
        final ALambdaS474S0200000_1 aLambdaS474S0200000_1 = new ALambdaS474S0200000_1((Function1) onApplyFailed, (Function1<? super Effect, Unit>) effect, (Effect) 31);
        this.e = effect.getEffectId();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        C0S0H c0s0h = new C0S0H() { // from class: X.0Rzv
            @Override // X.C0S0H
            public final void onSuccess() {
                aLambdaS174S0400000_17.invoke(effect, this);
            }

            @Override // X.C0S0H
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                aLambdaS474S0200000_1.invoke(effect);
            }
        };
        audioEffectManagerLIZ.getClass();
        AudioEffectManager.LIZJ(effect, c0s0h);
    }
}
