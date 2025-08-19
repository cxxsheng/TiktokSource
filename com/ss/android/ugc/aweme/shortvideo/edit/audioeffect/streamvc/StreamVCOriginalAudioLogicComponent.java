package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc;

import X.C0HJ8;
import X.C0S07;
import X.C0S1H;
import X.C0S7E;
import X.C0SF5;
import X.C0SF6;
import X.C0SFA;
import X.C0SFB;
import X.C0SFF;
import X.C0SJ8;
import X.C1114490f00;
import X.C1900990zSY;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C712410RqG;
import X.C718370Rzs;
import X.C722600SFz;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import Y.ACListenerS54S0100000_17;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS593S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class StreamVCOriginalAudioLogicComponent extends LogicComponent<C0S7E> implements C0S7E, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final CoroutineScope d;
    public boolean e;
    public Effect f;
    public Effect g;
    public DismissLoadingDialog h;
    public boolean i;
    public long j;
    public final C0SF6 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Effect, Unit> f12415m;
    public final List<Pair<Integer, Effect>> n;
    public boolean o;
    public final StreamVCOriginalAudioLogicComponent p;
    public boolean q;
    public final C0SFA r;

    @Override // X.C0SJ8
    public final void LIZIZ() {
        this.l = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC716520Rwt A0() {
        return (InterfaceC716520Rwt) this.b.getValue(this, s[0]);
    }

    public final VideoPublishEditModel B0() {
        return (VideoPublishEditModel) this.c.getValue(this, s[1]);
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new StreamVCOriginalAudioLogicComponent$clearAudioEffect$1(this, null), 3, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((LinkedHashMap) C0SF5.LIZ).clear();
    }

    public final void u0() {
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new StreamVCOriginalAudioLogicComponent$clearAudioEffectWithoutCancel$1(this, null), 3, null);
    }

    @Override // X.C0SJ8
    public final boolean Rb() {
        AudioEffectParam audioEffectParam;
        VideoPublishEditModel videoPublishEditModelB0 = B0();
        if (videoPublishEditModelB0 != null && (audioEffectParam = videoPublishEditModelB0.veAudioEffectParam) != null && audioEffectParam.m970isVoiceConversion()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StreamVCOriginalAudioLogicComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StreamVCOriginalAudioLogicComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void D0() {
        C1114490f00 c1114490f00;
        C712410RqG c712410RqGLLJJIJI;
        INLEMediaSession iNLEMediaSession;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "removeStreamPlayListener");
        VEVideoEditor vEVideoEditorSA = A0().sA();
        C0S1H c0s1hLJJ = null;
        if (vEVideoEditorSA != null) {
            c0s1hLJJ = vEVideoEditorSA.LJJ();
        }
        if ((c0s1hLJJ instanceof C1114490f00) && (c1114490f00 = (C1114490f00) c0s1hLJJ) != null && (c712410RqGLLJJIJI = c1114490f00.LLJJIJI()) != null && (iNLEMediaSession = c712410RqGLLJJIJI.LIZIZ) != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ()) != null) {
            iNLEPlayerLJIIIIZZ.LLILZIL(this.r);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        if (!this.e) {
            return;
        }
        ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "onStop, video pause");
        this.l = true;
        VEVideoEditor vEVideoEditorSA = A0().sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJJ().pause();
        }
    }

    public final void x0() {
        DismissLoadingDialog dismissLoadingDialog = this.h;
        if (dismissLoadingDialog == null || !dismissLoadingDialog.isShowing()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new StreamVCOriginalAudioLogicComponent$closeLoadingDialog$1(this, null), 3, null);
        ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).destroy();
        D0();
    }

    @Override // X.C0SJ8
    public final void Jb() {
        if (Yb(this.f)) {
            if (this.h == null) {
                DismissLoadingDialog dismissLoadingDialog = new DismissLoadingDialog(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f110829), R.style.__res_0x7f12016e);
                this.h = dismissLoadingDialog;
                dismissLoadingDialog.setOnCloseListener(new ACListenerS54S0100000_17(this, 41));
            }
            this.i = false;
            DismissLoadingDialog dismissLoadingDialog2 = this.h;
            if (dismissLoadingDialog2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dismissLoadingDialog2);
            }
        } else {
            if (this.e) {
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).destroy();
            }
            D0();
        }
        this.e = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!this.e) {
            return;
        }
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume, task size:");
        sb.append(((ArrayList) this.n).size());
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        this.l = false;
        this.q = true;
        if (!this.n.isEmpty()) {
            List<Pair<Integer, Effect>> list = this.n;
            ArrayList arrayList = new ArrayList();
            for (Pair<Integer, Effect> pair : list) {
                if (pair.getFirst().intValue() == 0) {
                    arrayList.add(pair);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair2 = (Pair) it.next();
                Activity activityLJ = C2274291DtI.LJ(this);
                Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                s0((FragmentActivity) activityLJ, (Effect) pair2.getSecond());
            }
        }
        t0(false);
    }

    @Override // X.C0SJ8
    public final boolean Sb(Effect effect) {
        if (effect != null && C0SFF.LIZ(effect) && C0S07.LIZ(B0())) {
            return true;
        }
        return false;
    }

    @Override // X.C0SJ8
    public final boolean Yb(Effect effect) {
        String strLIZIZ = null;
        C0SFB c0sfb = (C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null);
        if (effect != null) {
            strLIZIZ = C0SFF.LIZIZ(effect);
        }
        return c0sfb.LJ(strLIZIZ);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0SFA] */
    public StreamVCOriginalAudioLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = CoroutineScopeKt.MainScope();
        this.k = new C0SF6();
        this.n = new ArrayList();
        this.p = this;
        this.r = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: X.0SFA
            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
                Intrinsics.checkNotNullParameter(this, "this");
                this.LIZ.j = j;
                long jLJIIIIZZ = ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).LJIIIIZZ();
                if (jLJIIIIZZ >= j) {
                    this.LIZ.t0(false);
                    return;
                }
                if (jLJIIIIZZ <= 0) {
                    return;
                }
                StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent = this.LIZ;
                if (!streamVCOriginalAudioLogicComponent.Yb(streamVCOriginalAudioLogicComponent.f)) {
                    return;
                }
                this.LIZ.q = true;
                ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "video pause");
                VEVideoEditor vEVideoEditorSA = this.LIZ.A0().sA();
                if (vEVideoEditorSA != null) {
                    vEVideoEditorSA.LJJ().pause();
                }
                this.LIZ.k.getClass();
                C1900990zSY.LIZIZ("stream_vc_pause_time", 1L);
            }
        };
    }

    @Override // X.C0SJ8
    public final void Kb(Effect effect) {
        String name;
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeEffect:");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        this.f = effect;
        this.g = effect;
    }

    public final void t0(boolean z) {
        long jLJIIIIZZ = ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).LJIIIIZZ();
        if ((this.q && jLJIIIIZZ >= this.j && !this.l) || z) {
            ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "video play");
            VEVideoEditor vEVideoEditorSA = A0().sA();
            if (vEVideoEditorSA != null) {
                vEVideoEditorSA.LJJ().play();
            }
            this.q = false;
        }
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        VideoPublishEditModel videoPublishEditModelB0;
        AudioEffectParam audioEffectParam;
        VideoPublishEditModel videoPublishEditModelB02;
        String effectId;
        String voiceConversionAudioPath;
        AudioEffectParam audioEffectParam2;
        AudioEffectParam audioEffectParam3;
        if (!this.o && (videoPublishEditModelB0 = B0()) != null && (audioEffectParam = videoPublishEditModelB0.veAudioEffectParam) != null && audioEffectParam.m970isVoiceConversion() && (videoPublishEditModelB02 = B0()) != null && videoPublishEditModelB02.fromDraft()) {
            String uploadId = null;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            VideoPublishEditModel videoPublishEditModelB03 = B0();
            if (videoPublishEditModelB03 != null && (audioEffectParam3 = videoPublishEditModelB03.veAudioEffectParam) != null) {
                uploadId = audioEffectParam3.getUploadId();
            }
            if (Intrinsics.areEqual(effectId, uploadId)) {
                String strZ0 = z0(effect);
                VideoPublishEditModel videoPublishEditModelB04 = B0();
                if (videoPublishEditModelB04 == null || (audioEffectParam2 = videoPublishEditModelB04.veAudioEffectParam) == null || (voiceConversionAudioPath = audioEffectParam2.getVoiceConversionAudioPath()) == null) {
                    voiceConversionAudioPath = "";
                }
                C0SF5.LIZLLL(strZ0, voiceConversionAudioPath);
                this.o = true;
            }
        }
        if (!C0SF5.LIZ(z0(effect)) || Yb(effect)) {
            return false;
        }
        return true;
    }

    public final String z0(Effect effect) {
        EditPreviewInfo previewInfo;
        List<EditVideoSegment> videoList;
        Long lValueOf;
        Long lValueOf2;
        VideoPublishEditModel videoPublishEditModelB0 = B0();
        String effectId = null;
        String strRelease = "";
        if (videoPublishEditModelB0 != null && (previewInfo = videoPublishEditModelB0.getPreviewInfo()) != null && (videoList = previewInfo.getVideoList()) != null) {
            for (EditVideoSegment editVideoSegment : videoList) {
                if (FileUtils.LIZJ(editVideoSegment.getVideoPath())) {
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
                    } else {
                        lValueOf2 = null;
                    }
                    sb.append(lValueOf2);
                    strRelease = StringBuilderCache.release(sb);
                }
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
        VEVideoEditor vEVideoEditorSA;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = C0SF5.LIZJ(z0(effect));
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyAudioEffect: ");
        sb.append(strLIZJ);
        sb.append(" pageOnStop:");
        sb.append(this.l);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        if (this.l) {
            VEVideoEditor vEVideoEditorSA2 = A0().sA();
            if (vEVideoEditorSA2 != null) {
                vEVideoEditorSA2.LJJ().pause();
            }
            ((ArrayList) this.n).add(new Pair(0, effect));
            return;
        }
        if (FileUtils.LIZJ(strLIZJ)) {
            InterfaceC716520Rwt interfaceC716520RwtA0 = A0();
            if (interfaceC716520RwtA0 != null && (vEVideoEditorSA = interfaceC716520RwtA0.sA()) != null) {
                vEVideoEditorSA.LJJ().LJJJJZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
            }
            C718370Rzs.LIZ(strLIZJ, effect, A0(), B0());
        }
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        EditPreviewInfo previewInfo;
        List<EditVideoSegment> videoList;
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.k.getClass();
        VoiceConversionMobHelper.LIZJ.clear();
        C0SF6 c0sf6 = this.k;
        String name = effectInList.getName();
        c0sf6.getClass();
        C0SF6.LIZ("effect_name", name);
        VideoPublishEditModel videoPublishEditModelB0 = B0();
        if (videoPublishEditModelB0 != null && (previewInfo = videoPublishEditModelB0.getPreviewInfo()) != null && (videoList = previewInfo.getVideoList()) != null) {
            for (EditVideoSegment editVideoSegment : videoList) {
                C0SF6 c0sf62 = this.k;
                long duration = editVideoSegment.getVideoFileInfo().getDuration();
                c0sf62.getClass();
                C1900990zSY.LIZIZ("video_duration", duration);
            }
        }
        C0SF6 c0sf63 = this.k;
        String strLIZIZ = C0SFF.LIZIZ(effectInList);
        c0sf63.getClass();
        C0SF6.LIZ("speakerID", strLIZIZ);
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            iFoundationAVServiceLIZ.setLastStickerId(effectInList.getEffectId(), effectInList.getResourceId(), -1);
        }
        CreativeMonitorExperiment.LJII("select_voice_effect", new ALambdaS16S2200000_9(effectInList, this, enterMethod, tabName, 4));
    }

    @Override // X.C0SJ8
    public final void Mb(FragmentActivity context, Effect effect, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> onApplySucceed, Function1<? super Effect, Unit> onApplyFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onApplySucceed, "onApplySucceed");
        Intrinsics.checkNotNullParameter(onApplyFailed, "onApplyFailed");
        this.i = false;
        if (LLZZ(effect)) {
            if (function12 != null) {
                function12.invoke(effect);
            }
            s0(context, effect);
            if (B0() != null) {
                this.k.getClass();
                C1900990zSY.LJFF(1);
            }
            onApplySucceed.invoke(effect, this);
            return;
        }
        if (function1 != null) {
            function1.invoke(effect);
        }
        ALambdaS593S0200000_17 aLambdaS593S0200000_17 = new ALambdaS593S0200000_17((Function1) function12, (Function1<? super Effect, Unit>) onApplySucceed, (Function2<? super Effect, ? super C0SJ8, Unit>) 1);
        ALambdaS474S0200000_1 aLambdaS474S0200000_1 = new ALambdaS474S0200000_1((Function1) onApplyFailed, (Function1<? super Effect, Unit>) effect, (Effect) 32);
        this.f12415m = aLambdaS474S0200000_1;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StreamVCOriginalAudioLogicComponent$downloadEffect$1(this, effect, aLambdaS474S0200000_1, aLambdaS593S0200000_17, null), 3, null);
    }
}
