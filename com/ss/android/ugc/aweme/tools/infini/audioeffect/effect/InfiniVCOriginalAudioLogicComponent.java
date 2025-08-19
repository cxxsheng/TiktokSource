package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0S03;
import X.C0S06;
import X.C0S07;
import X.C0SF0;
import X.C0SF1;
import X.C0SF2;
import X.C0SF5;
import X.C0SFF;
import X.C0SJ8;
import X.C1901000zSZ;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C718380Rzt;
import X.C718440Rzz;
import X.C722320SEx;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.mob.InfiniVoiceConversionMobHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS174S0400000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class InfiniVCOriginalAudioLogicComponent extends LogicComponent<C0SF2> implements C0SF2, C0SJ8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C0S03 b;
    public final InfiniVoiceConversionRequestLogicComponent c;
    public final InfiniVCOriginalAudioLogicComponent d;
    public final C680150QfK e;
    public final List<String> f;
    public Effect g;
    public Function2<? super Effect, ? super C0SJ8, Unit> h;
    public Function1<? super Effect, Unit> i;
    public boolean j;
    public String k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SJ8
    public final void Jb() {
        ((ArrayList) this.f).clear();
    }

    @Override // X.C0SJ8
    public final boolean Rb() {
        InfiniAudioEffectData infiniAudioEffectData = this.b.d;
        if (infiniAudioEffectData == null || !infiniAudioEffectData.m971isVoiceConversion()) {
            return false;
        }
        return true;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, l[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.i = null;
        this.h = null;
        ((LinkedHashMap) C0SF5.LIZ).clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniVCOriginalAudioLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent = this.c;
        if (infiniVoiceConversionRequestLogicComponent != null) {
            C0SF1 c0sf1 = new C0SF1() { // from class: X.0SEy
                @Override // X.C0SF1
                public final void LIZ(final C722290SEu<?> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.LIZ == 11 && Intrinsics.areEqual(result.LIZIZ, "origin") && (!((ArrayList) this.LIZ.f).isEmpty()) && this.LIZ.f.containsAll(result.LIZLLL)) {
                        final InfiniVCOriginalAudioLogicComponent infiniVCOriginalAudioLogicComponent = this.LIZ;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0SEw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function2<? super Effect, ? super C0SJ8, Unit> function2;
                                String str;
                                if (TypeIntrinsics.isMutableList(result.LIZJ)) {
                                    T t2 = result.LIZJ;
                                    Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Pair<kotlin.String, kotlin.String>?>");
                                    List listAsMutableList = TypeIntrinsics.asMutableList(t2);
                                    if (listAsMutableList.size() > 0) {
                                        String strLIZ = C722320SEx.LIZ(infiniVCOriginalAudioLogicComponent.b.LIZIZ().getEditor(), infiniVCOriginalAudioLogicComponent.g);
                                        Pair pair = (Pair) listAsMutableList.get(0);
                                        if (pair == null || (str = (String) pair.getFirst()) == null) {
                                            str = "";
                                        }
                                        C0SF5.LIZLLL(strLIZ, str);
                                    }
                                    InfiniVCOriginalAudioLogicComponent infiniVCOriginalAudioLogicComponent2 = infiniVCOriginalAudioLogicComponent;
                                    Effect effect = infiniVCOriginalAudioLogicComponent2.g;
                                    if (effect != null && (function2 = infiniVCOriginalAudioLogicComponent2.h) != null) {
                                        function2.invoke(effect, infiniVCOriginalAudioLogicComponent2);
                                    }
                                }
                            }
                        });
                    } else {
                        if (result.LIZ < 20 || !Intrinsics.areEqual(result.LIZIZ, "origin") || !(!((ArrayList) this.LIZ.f).isEmpty()) || !this.LIZ.f.containsAll(result.LIZLLL)) {
                            return;
                        }
                        final InfiniVCOriginalAudioLogicComponent infiniVCOriginalAudioLogicComponent2 = this.LIZ;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0SEz
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1<? super Effect, Unit> function1;
                                InfiniVCOriginalAudioLogicComponent infiniVCOriginalAudioLogicComponent3 = infiniVCOriginalAudioLogicComponent2;
                                Effect effect = infiniVCOriginalAudioLogicComponent3.g;
                                if (effect != null && (function1 = infiniVCOriginalAudioLogicComponent3.i) != null) {
                                    function1.invoke(effect);
                                }
                            }
                        });
                    }
                }
            };
            if (!((ArrayList) infiniVoiceConversionRequestLogicComponent.d).contains(c0sf1)) {
                ((ArrayList) infiniVoiceConversionRequestLogicComponent.d).add(c0sf1);
            }
        }
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        PackEditorRuntime editor;
        INLEAudioEffectEditorRuntime iNLEAudioEffectEditorRuntimeLIZLLL;
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
        if (interfaceC741680SwNLIZIZ != null && (editor = interfaceC741680SwNLIZIZ.getEditor()) != null && (iNLEAudioEffectEditorRuntimeLIZLLL = editor.LIZLLL()) != null) {
            iNLEAudioEffectEditorRuntimeLIZLLL.LJJIJIL();
        }
        ((ArrayList) this.f).clear();
        C0S03 c0s03 = this.b;
        c0s03.d = null;
        c0s03.LIZIZ().getData().setAudioEffectData(null);
    }

    @Override // X.C0SJ8
    public final void LIZIZ() {
        if (C0S06.LIZIZ(getCreationData()) && !C0S07.LIZIZ(getCreationData())) {
            C722320SEx.LIZIZ(this.b.LIZIZ().getEditor());
            if (!Intrinsics.areEqual(this.k, "")) {
                this.k = "";
                InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent = this.c;
                if (infiniVoiceConversionRequestLogicComponent != null) {
                    C0SF0.LIZJ.LIZ("infini start preUploadOrigin");
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniVoiceConversionRequestLogicComponent$preUploadOrigin$1(infiniVoiceConversionRequestLogicComponent, System.currentTimeMillis(), null), 3, null);
                }
            }
        }
    }

    @Override // X.C0SJ8
    public final void Kb(Effect effect) {
        this.g = effect;
    }

    @Override // X.C0SJ8
    public final boolean Yb(Effect effect) {
        if (effect == null) {
            return false;
        }
        return ((ArrayList) this.f).contains(C0SFF.LIZIZ(effect));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // X.C0SJ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Sb(com.ss.android.ugc.effectmanager.effect.model.Effect r4) {
        /*
            r3 = this;
            r1 = 1
            r2 = 0
            if (r4 == 0) goto L22
            boolean r0 = X.C0SFF.LIZ(r4)
            if (r0 != r1) goto L17
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.getCreationData()
            boolean r0 = X.C0S07.LIZIZ(r0)
            if (r0 != 0) goto L15
            return r1
        L15:
            if (r4 == 0) goto L22
        L17:
            java.util.List<java.lang.String> r1 = r3.f
            java.lang.String r0 = X.C0SFF.LIZIZ(r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.remove(r0)
        L22:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVCOriginalAudioLogicComponent.Sb(com.ss.android.ugc.effectmanager.effect.model.Effect):boolean");
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        InfiniAudioEffectData infiniAudioEffectData;
        String effectId;
        String voiceConversionAudioPath;
        if (!this.j && (infiniAudioEffectData = this.b.d) != null && infiniAudioEffectData.m971isVoiceConversion() && getCreationData().fromDraft()) {
            String uploadId = null;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            InfiniAudioEffectData infiniAudioEffectData2 = this.b.d;
            if (infiniAudioEffectData2 != null) {
                uploadId = infiniAudioEffectData2.getUploadId();
            }
            if (Intrinsics.areEqual(effectId, uploadId)) {
                String strLIZ = C722320SEx.LIZ(this.b.LIZIZ().getEditor(), effect);
                InfiniAudioEffectData infiniAudioEffectData3 = this.b.d;
                if (infiniAudioEffectData3 == null || (voiceConversionAudioPath = infiniAudioEffectData3.getVoiceConversionAudioPath()) == null) {
                    voiceConversionAudioPath = "";
                }
                C0SF5.LIZLLL(strLIZ, voiceConversionAudioPath);
                this.j = true;
            }
        }
        return C0SF5.LIZ(C722320SEx.LIZ(this.b.LIZIZ().getEditor(), effect));
    }

    public final void s0(FragmentActivity context, Effect effect) {
        String unzipPath;
        String strLIZ;
        INLEPlayer iNLEPlayerLIZLLL;
        INLEPlayer iNLEPlayerLIZLLL2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = effect;
        String strLIZJ = C0SF5.LIZJ(C722320SEx.LIZ(this.b.LIZIZ().getEditor(), effect));
        if (FileUtils.LIZJ(strLIZJ)) {
            InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = this.b.LIZIZ().LJIL();
            if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLIZLLL2 = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
                iNLEPlayerLIZLLL2.stop();
            }
            this.b.LIZIZ().getEditor().LIZLLL().LJJLJ(strLIZJ);
            InfiniMultiNLEHelper infiniMultiNLEHelperLJIL2 = this.b.LIZIZ().LJIL();
            if (infiniMultiNLEHelperLJIL2 != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL2.LIZLLL()) != null) {
                iNLEPlayerLIZLLL.play();
            }
            C0S03 c0s03 = this.b;
            String effectId = null;
            if (effect != null) {
                effectId = effect.getEffectId();
                unzipPath = effect.getUnzipPath();
                strLIZ = C718380Rzt.LIZ(effect);
            } else {
                unzipPath = null;
                strLIZ = null;
            }
            c0s03.LIZ(new InfiniAudioEffectData(effectId, unzipPath, strLIZ, 1, strLIZJ, ""));
        }
        ((ArrayList) this.f).clear();
    }

    public InfiniVCOriginalAudioLogicComponent(ObjectContainer diContainer, C0S03 infiniAudioEffectDataApi, InfiniVoiceConversionRequestLogicComponent vcRequestApiComponent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(infiniAudioEffectDataApi, "infiniAudioEffectDataApi");
        Intrinsics.checkNotNullParameter(vcRequestApiComponent, "vcRequestApiComponent");
        this.a = diContainer;
        this.b = infiniAudioEffectDataApi;
        this.c = vcRequestApiComponent;
        this.d = this;
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = new ArrayList();
        this.k = "";
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        InfiniVoiceConversionMobHelper.LIZJ.clear();
        C1901000zSZ.LIZLLL("effect_name", effectInList.getName());
        Iterator<T> it = getCreationData().getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            C1901000zSZ.LIZ("video_duration", ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) it.next()).getOriginDataList())).getDuration());
        }
        C1901000zSZ.LIZLLL("speakerID", C0SFF.LIZIZ(effectInList));
        C718440Rzz.LIZ(effectInList, getCreationData(), enterMethod, tabName);
    }

    @Override // X.C0SJ8
    public final void Mb(FragmentActivity context, Effect effect, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> onApplySucceed, Function1<? super Effect, Unit> onApplyFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onApplySucceed, "onApplySucceed");
        Intrinsics.checkNotNullParameter(onApplyFailed, "onApplyFailed");
        if (LLZZ(effect)) {
            if (function12 != null) {
                function12.invoke(effect);
            }
            s0(context, effect);
            C1901000zSZ.LJ(0);
            onApplySucceed.invoke(effect, this);
            return;
        }
        if (function1 != null) {
            function1.invoke(effect);
        }
        ALambdaS174S0400000_17 aLambdaS174S0400000_17 = new ALambdaS174S0400000_17((Function1) function12, (Function1<? super Effect, Unit>) this, (InfiniVCOriginalAudioLogicComponent) context, (FragmentActivity) onApplySucceed, (Function2<? super Effect, ? super C0SJ8, Unit>) 2);
        ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9((Function1) onApplyFailed, 773);
        this.h = aLambdaS174S0400000_17;
        this.i = aLambdaS893S0100000_9;
        this.g = effect;
        String strLIZIZ = C0SFF.LIZIZ(effect);
        if (strLIZIZ.length() == 0) {
            aLambdaS893S0100000_9.invoke(effect);
            return;
        }
        if (!NetUtils.LIZJ(C2274291DtI.LJ(this))) {
            aLambdaS893S0100000_9.invoke(effect);
            return;
        }
        ((ArrayList) this.f).clear();
        ((ArrayList) this.f).add(strLIZIZ);
        InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent = this.c;
        if (infiniVoiceConversionRequestLogicComponent == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strLIZIZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0SF0.LIZJ.LIZ("start fetchVoiceConversionForOrigin");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1(infiniVoiceConversionRequestLogicComponent, arrayList, jCurrentTimeMillis, null), 3, null);
    }
}
