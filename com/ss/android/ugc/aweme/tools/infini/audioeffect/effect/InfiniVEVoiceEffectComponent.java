package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.AbstractC2274651Dts;
import X.C0RQX;
import X.C0S00;
import X.C0S03;
import X.C0S0H;
import X.C0SFF;
import X.C0SJ8;
import X.C0SK6;
import X.C1375530ln2;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C714660Rtt;
import X.C718380Rzt;
import X.C718440Rzz;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS174S0400000_17;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniVEVoiceEffectComponent extends LogicComponent<C0S00> implements C0S00, C0SJ8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C0S03 b;
    public final InfiniVEVoiceEffectComponent c;
    public String d;
    public final C680150QfK e;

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
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SJ8
    public final boolean Rb() {
        InfiniAudioEffectData infiniAudioEffectData = this.b.d;
        if (infiniAudioEffectData == null || infiniAudioEffectData.m971isVoiceConversion()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniVEVoiceEffectComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        InfiniAudioEffectData infiniAudioEffectData = this.b.d;
        if (infiniAudioEffectData != null && !infiniAudioEffectData.m971isVoiceConversion()) {
            this.b.LIZIZ().getEditor().LIZLLL().LLZLLLL();
            t0();
            this.d = "";
            C0S03 c0s03 = this.b;
            c0s03.d = null;
            c0s03.LIZIZ().getData().setAudioEffectData(null);
        }
    }

    public final void t0() {
        CreationData creationData = (CreationData) this.e.getValue(this, f[0]);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        ArrayList arrayList = new ArrayList();
        ChallengeCenter challengeCenter = creationData.getEditChallengeModel().getChallengeCenter();
        if (challengeCenter != null) {
            Iterator<AVChallenge> it = challengeCenter.getChallenges(IChallengeCenter.Type.AUDIO_EFFECT).iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (challengeCenter.removeChallenge(next)) {
                    EditChallengeModel editChallengeModel = creationData.getEditChallengeModel();
                    List<AVChallenge> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) creationData.getEditChallengeModel().getChallengeList());
                    mutableList.remove(next);
                    editChallengeModel.setChallengeList(mutableList);
                    CreationReviewerExtKt.a0(creationData, next);
                    arrayList.add(next);
                }
            }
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
        if (!Intrinsics.areEqual(effectId, this.d) || this.d.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void s0(FragmentActivity context, Effect effect) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (effect == null) {
            return;
        }
        PackEditorRuntime editor = this.b.LIZIZ().getEditor();
        if (effect.getUnzipPath().length() > 0) {
            C714660Rtt c714660Rtt = new C714660Rtt();
            c714660Rtt.LIZ = effect.getUnzipPath();
            editor.LIZLLL().LJLJJL(c714660Rtt);
            this.b.LIZ(new InfiniAudioEffectData(effect.getEffectId(), effect.getUnzipPath(), C718380Rzt.LIZ(effect), 0, "", ""));
            t0();
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C1375530ln2((FragmentActivity) activityLJ, C0RQX.LIZJ(effect)).LIZ(new ALambdaS901S0100000_17(this, 403));
        }
        this.d = "";
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C718440Rzz.LIZ(effectInList, (CreationData) this.e.getValue(this, f[0]), enterMethod, tabName);
    }

    public InfiniVEVoiceEffectComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C0S03 infiniAudioEffectDataApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(infiniAudioEffectDataApi, "infiniAudioEffectDataApi");
        this.a = diContainer;
        this.b = infiniAudioEffectDataApi;
        this.c = this;
        this.d = "";
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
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
        final ALambdaS174S0400000_17 aLambdaS174S0400000_17 = new ALambdaS174S0400000_17((Function1) function12, (Function1<? super Effect, Unit>) this, (InfiniVEVoiceEffectComponent) context, (FragmentActivity) onApplySucceed, (Function2<? super Effect, ? super C0SJ8, Unit>) 3);
        final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(onApplyFailed, (Function1<? super Boolean, Unit>) 284);
        this.d = effect.getEffectId();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        C0S0H c0s0h = new C0S0H() { // from class: X.0Rzy
            @Override // X.C0S0H
            public final void onSuccess() {
                aLambdaS174S0400000_17.invoke(effect, this);
            }

            @Override // X.C0S0H
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                aLambdaS885S0100000_1.invoke(effect);
            }
        };
        audioEffectManagerLIZ.getClass();
        AudioEffectManager.LIZJ(effect, c0s0h);
    }
}
