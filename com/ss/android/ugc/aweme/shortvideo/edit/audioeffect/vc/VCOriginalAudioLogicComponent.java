package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import X.C0HJ8;
import X.C0S06;
import X.C0S07;
import X.C0S7F;
import X.C0SF5;
import X.C0SFF;
import X.C0SJ8;
import X.C1900990zSY;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C718370Rzs;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC722240SEp;
import X.InterfaceC722280SEt;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS174S0400000_17;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class VCOriginalAudioLogicComponent extends LogicComponent<C0S7F> implements C0S7F, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public Effect d;
    public final C680160QfL e;
    public final List<String> f;
    public String g;
    public Function2<? super Effect, ? super C0SJ8, Unit> h;
    public Function1<? super Effect, Unit> i;
    public boolean j;
    public final VCOriginalAudioLogicComponent k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SJ8
    public final void Jb() {
        ((ArrayList) this.f).clear();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.i = null;
        this.h = null;
        ((LinkedHashMap) C0SF5.LIZ).clear();
    }

    public final VideoPublishEditModel u0() {
        return (VideoPublishEditModel) this.c.getValue(this, l[1]);
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        C718370Rzs.LIZJ(u0(), (InterfaceC716520Rwt) this.b.getValue(this, l[0]));
        ((ArrayList) this.f).clear();
    }

    @Override // X.C0SJ8
    public final boolean Rb() {
        AudioEffectParam audioEffectParam = u0().veAudioEffectParam;
        if (audioEffectParam != null && audioEffectParam.m970isVoiceConversion()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VCOriginalAudioLogicComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VCOriginalAudioLogicComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VCOriginalAudioLogicComponent.class, "vcRequestApiComponent", "getVcRequestApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/audioeffect/vc/VoiceConversionRequestApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC722240SEp interfaceC722240SEp;
        super.onCreate();
        if (!C0S07.LIZ(u0()) && (interfaceC722240SEp = (InterfaceC722240SEp) this.e.getValue(this, l[2])) != null) {
            interfaceC722240SEp.Pu0(new InterfaceC722280SEt() { // from class: X.0SEs
                @Override // X.InterfaceC722280SEt
                public final void LIZ(final C722290SEu<?> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.LIZ == 11 && Intrinsics.areEqual(result.LIZIZ, "origin") && (!((ArrayList) this.LIZ.f).isEmpty()) && this.LIZ.f.containsAll(result.LIZLLL)) {
                        final VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent = this.LIZ;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0SEr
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
                                        VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent2 = vCOriginalAudioLogicComponent;
                                        String strT0 = vCOriginalAudioLogicComponent2.t0(vCOriginalAudioLogicComponent2.d);
                                        Pair pair = (Pair) listAsMutableList.get(0);
                                        if (pair == null || (str = (String) pair.getFirst()) == null) {
                                            str = "";
                                        }
                                        C0SF5.LIZLLL(strT0, str);
                                    }
                                    VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent3 = vCOriginalAudioLogicComponent;
                                    Effect effect = vCOriginalAudioLogicComponent3.d;
                                    if (effect != null && (function2 = vCOriginalAudioLogicComponent3.h) != null) {
                                        function2.invoke(effect, vCOriginalAudioLogicComponent3);
                                    }
                                }
                            }
                        });
                    } else {
                        if (result.LIZ < 20 || !Intrinsics.areEqual(result.LIZIZ, "origin") || !(!((ArrayList) this.LIZ.f).isEmpty()) || !this.LIZ.f.containsAll(result.LIZLLL)) {
                            return;
                        }
                        final VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent2 = this.LIZ;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0SEq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1<? super Effect, Unit> function1;
                                VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent3 = vCOriginalAudioLogicComponent2;
                                Effect effect = vCOriginalAudioLogicComponent3.d;
                                if (effect != null && (function1 = vCOriginalAudioLogicComponent3.i) != null) {
                                    function1.invoke(effect);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // X.C0SJ8
    public final void LIZIZ() {
        Long lValueOf;
        if (!C0S07.LIZ(u0()) && C0S06.LIZ(u0())) {
            String strRelease = "";
            for (EditVideoSegment editVideoSegment : u0().getPreviewInfo().getVideoList()) {
                if (new File(editVideoSegment.getVideoPath()).exists()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(C0HJ8.LIZIZ(editVideoSegment.getVideoPath()));
                    VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                    Long lValueOf2 = null;
                    if (videoCutInfo != null) {
                        lValueOf = Long.valueOf(videoCutInfo.getStart());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
                    if (videoCutInfo2 != null) {
                        lValueOf2 = Long.valueOf(videoCutInfo2.getEnd());
                    }
                    sb.append(lValueOf2);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            if (!Intrinsics.areEqual(this.g, strRelease)) {
                this.g = strRelease;
                InterfaceC722240SEp interfaceC722240SEp = (InterfaceC722240SEp) this.e.getValue(this, l[2]);
                if (interfaceC722240SEp != null) {
                    interfaceC722240SEp.Ao0();
                }
            }
        }
    }

    @Override // X.C0SJ8
    public final void Kb(Effect effect) {
        this.d = effect;
    }

    @Override // X.C0SJ8
    public final boolean Yb(Effect effect) {
        if (effect == null) {
            return false;
        }
        return ((ArrayList) this.f).contains(C0SFF.LIZIZ(effect));
    }

    public VCOriginalAudioLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC722240SEp.class);
        this.f = new ArrayList();
        this.g = "";
        this.k = this;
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
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.u0()
            boolean r0 = X.C0S07.LIZ(r0)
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VCOriginalAudioLogicComponent.Sb(com.ss.android.ugc.effectmanager.effect.model.Effect):boolean");
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        AudioEffectParam audioEffectParam;
        String effectId;
        String voiceConversionAudioPath;
        if (!this.j && (audioEffectParam = u0().veAudioEffectParam) != null && audioEffectParam.m970isVoiceConversion() && u0().fromDraft()) {
            String uploadId = null;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            AudioEffectParam audioEffectParam2 = u0().veAudioEffectParam;
            if (audioEffectParam2 != null) {
                uploadId = audioEffectParam2.getUploadId();
            }
            if (Intrinsics.areEqual(effectId, uploadId)) {
                String strT0 = t0(effect);
                AudioEffectParam audioEffectParam3 = u0().veAudioEffectParam;
                if (audioEffectParam3 == null || (voiceConversionAudioPath = audioEffectParam3.getVoiceConversionAudioPath()) == null) {
                    voiceConversionAudioPath = "";
                }
                C0SF5.LIZLLL(strT0, voiceConversionAudioPath);
                this.j = true;
            }
        }
        return C0SF5.LIZ(t0(effect));
    }

    public final String t0(Effect effect) {
        String effectId;
        Long lValueOf;
        Iterator<T> it = u0().getPreviewInfo().getVideoList().iterator();
        String strRelease = "";
        while (true) {
            effectId = null;
            Long lValueOf2 = null;
            if (!it.hasNext()) {
                break;
            }
            EditVideoSegment editVideoSegment = (EditVideoSegment) it.next();
            if (new File(editVideoSegment.getVideoPath()).exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(C0HJ8.LIZIZ(editVideoSegment.getVideoPath()));
                VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                if (videoCutInfo != null) {
                    lValueOf = Long.valueOf(videoCutInfo.getStart());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
                if (videoCutInfo2 != null) {
                    lValueOf2 = Long.valueOf(videoCutInfo2.getEnd());
                }
                sb.append(lValueOf2);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        if (effect != null) {
            effectId = effect.getEffectId();
        }
        sb2.append(effectId);
        return StringBuilderCache.release(sb2);
    }

    public final void s0(FragmentActivity context, Effect effect) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = effect;
        String strLIZJ = C0SF5.LIZJ(t0(effect));
        if (FileUtils.LIZJ(strLIZJ)) {
            C718370Rzs.LIZ(strLIZJ, effect, (InterfaceC716520Rwt) this.b.getValue(this, l[0]), u0());
        }
        ((ArrayList) this.f).clear();
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        VoiceConversionMobHelper.LIZJ.clear();
        C1900990zSY.LJ("effect_name", effectInList.getName());
        Iterator<T> it = u0().getPreviewInfo().getVideoList().iterator();
        while (it.hasNext()) {
            C1900990zSY.LIZIZ("video_duration", ((EditVideoSegment) it.next()).getVideoFileInfo().getDuration());
        }
        C1900990zSY.LJ("speakerID", C0SFF.LIZIZ(effectInList));
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            iFoundationAVServiceLIZ.setLastStickerId(effectInList.getEffectId(), effectInList.getResourceId(), -1);
        }
        CreativeMonitorExperiment.LJII("select_voice_effect", new ALambdaS16S2200000_9(effectInList, this, enterMethod, tabName, 5));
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
            C1900990zSY.LJFF(0);
            onApplySucceed.invoke(effect, this);
            return;
        }
        if (function1 != null) {
            function1.invoke(effect);
        }
        ALambdaS174S0400000_17 aLambdaS174S0400000_17 = new ALambdaS174S0400000_17((Function1) function12, (Function1<? super Effect, Unit>) this, (VCOriginalAudioLogicComponent) context, (FragmentActivity) onApplySucceed, (Function2<? super Effect, ? super C0SJ8, Unit>) 1);
        ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9((Function1) onApplyFailed, (Function1<? super Effect, Unit>) effect, (Effect) 95);
        this.h = aLambdaS174S0400000_17;
        this.i = aLambdaS482S0200000_9;
        this.d = effect;
        String strLIZIZ = C0SFF.LIZIZ(effect);
        if (strLIZIZ.length() == 0) {
            aLambdaS482S0200000_9.invoke(effect);
            return;
        }
        if (!NetUtils.LIZJ(C2274291DtI.LJ(this))) {
            aLambdaS482S0200000_9.invoke(effect);
            return;
        }
        ((ArrayList) this.f).clear();
        ((ArrayList) this.f).add(strLIZIZ);
        InterfaceC722240SEp interfaceC722240SEp = (InterfaceC722240SEp) this.e.getValue(this, l[2]);
        if (interfaceC722240SEp == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strLIZIZ);
        interfaceC722240SEp.x70(arrayList);
    }
}
