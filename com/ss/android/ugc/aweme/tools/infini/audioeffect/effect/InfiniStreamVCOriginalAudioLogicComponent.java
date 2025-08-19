package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0S03;
import X.C0S07;
import X.C0SF5;
import X.C0SF9;
import X.C0SFB;
import X.C0SFC;
import X.C0SFD;
import X.C0SFF;
import X.C0SJ8;
import X.C1901000zSZ;
import X.C2274291DtI;
import X.C2402021Itp;
import X.C680150QfK;
import X.C680170QfM;
import X.C718380Rzt;
import X.C718440Rzz;
import X.C722320SEx;
import X.C722600SFz;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import Y.ACListenerS54S0100000_17;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.mob.InfiniVoiceConversionMobHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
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
public final class InfiniStreamVCOriginalAudioLogicComponent extends LogicComponent<C0SFD> implements C0SFD, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final C0S03 b;
    public final CoroutineScope c;
    public boolean d;
    public Effect e;
    public Effect f;
    public InfiniStreamVCDismissLoadingDialog g;
    public boolean h;
    public long i;
    public final C0SFC j;
    public boolean k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13180m;
    public Function1<? super Effect, Unit> n;
    public final List<Pair<Integer, Effect>> o;
    public int p;
    public boolean q;
    public final InfiniStreamVCOriginalAudioLogicComponent r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C0SF9 f13181t;

    @Override // X.C0SJ8
    public final void LIZIZ() {
        this.k = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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
        return (CreationData) this.f13180m.getValue(this, u[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((LinkedHashMap) C0SF5.LIZ).clear();
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        this.e = null;
        if (Yb(null)) {
            ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).cancel();
        }
        u0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniStreamVCOriginalAudioLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniStreamVCOriginalAudioLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void B0() {
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
        INLEPlayer iNLEPlayerLIZLLL;
        ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "removeStreamPlayListener");
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
        if (interfaceC741680SwNLIZIZ != null && (infiniMultiNLEHelperLJIL = interfaceC741680SwNLIZIZ.LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
            iNLEPlayerLIZLLL.LLILZIL(this.f13181t);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
        INLEPlayer iNLEPlayerLIZLLL;
        super.onStop();
        if (!this.d) {
            return;
        }
        ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "onStop, video pause");
        this.k = true;
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
        if (interfaceC741680SwNLIZIZ != null && (infiniMultiNLEHelperLJIL = interfaceC741680SwNLIZIZ.LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
            iNLEPlayerLIZLLL.pause();
        }
    }

    public final void u0() {
        PackEditorRuntime editor;
        INLEAudioEffectEditorRuntime iNLEAudioEffectEditorRuntimeLIZLLL;
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
        if (interfaceC741680SwNLIZIZ != null && (editor = interfaceC741680SwNLIZIZ.getEditor()) != null && (iNLEAudioEffectEditorRuntimeLIZLLL = editor.LIZLLL()) != null) {
            iNLEAudioEffectEditorRuntimeLIZLLL.LJJIJIL();
        }
        C0S03 c0s03 = this.b;
        c0s03.d = null;
        c0s03.LIZIZ().getData().setAudioEffectData(null);
    }

    public final void x0() {
        InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog = this.g;
        if (infiniStreamVCDismissLoadingDialog == null || !infiniStreamVCDismissLoadingDialog.isShowing()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new InfiniStreamVCOriginalAudioLogicComponent$closeLoadingDialog$1(this, null), 3, null);
        ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).destroy();
        B0();
    }

    @Override // X.C0SJ8
    public final void Jb() {
        if (Yb(this.e)) {
            if (this.g == null) {
                InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog = new InfiniStreamVCDismissLoadingDialog(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f110829), R.style.__res_0x7f12016e);
                this.g = infiniStreamVCDismissLoadingDialog;
                infiniStreamVCDismissLoadingDialog.setOnCloseListener(new ACListenerS54S0100000_17(this, 64));
            }
            this.h = false;
            InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog2 = this.g;
            if (infiniStreamVCDismissLoadingDialog2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(infiniStreamVCDismissLoadingDialog2);
            }
        } else {
            if (this.d) {
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).destroy();
            }
            B0();
        }
        this.d = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!this.d) {
            return;
        }
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume, task size:");
        sb.append(((ArrayList) this.o).size());
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        if (this.k) {
            t0(false);
        }
        this.k = false;
        this.s = true;
        if (!this.o.isEmpty()) {
            List<Pair<Integer, Effect>> list = this.o;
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
    }

    @Override // X.C0SJ8
    public final boolean Sb(Effect effect) {
        if (effect != null && C0SFF.LIZ(effect) && C0S07.LIZIZ(getCreationData())) {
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
        this.e = effect;
        this.f = effect;
    }

    public final void t0(boolean z) {
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
        INLEPlayer iNLEPlayerLIZLLL;
        long jLJIIIIZZ = ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).LJIIIIZZ();
        if ((this.s && jLJIIIIZZ >= this.i && !this.k) || z) {
            ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "video play");
            InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
            if (interfaceC741680SwNLIZIZ != null && (infiniMultiNLEHelperLJIL = interfaceC741680SwNLIZIZ.LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
                iNLEPlayerLIZLLL.play();
            }
            this.s = false;
        }
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        InfiniAudioEffectData infiniAudioEffectData;
        String effectId;
        String voiceConversionAudioPath;
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
        if (interfaceC741680SwNLIZIZ == null) {
            return false;
        }
        if (!this.q && (infiniAudioEffectData = this.b.d) != null && infiniAudioEffectData.m971isVoiceConversion() && getCreationData().fromDraft()) {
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
                String strLIZ = C722320SEx.LIZ(interfaceC741680SwNLIZIZ.getEditor(), effect);
                InfiniAudioEffectData infiniAudioEffectData3 = this.b.d;
                if (infiniAudioEffectData3 == null || (voiceConversionAudioPath = infiniAudioEffectData3.getVoiceConversionAudioPath()) == null) {
                    voiceConversionAudioPath = "";
                }
                C0SF5.LIZLLL(strLIZ, voiceConversionAudioPath);
                this.q = true;
            }
        }
        if (!C0SF5.LIZ(C722320SEx.LIZ(interfaceC741680SwNLIZIZ.getEditor(), effect)) || Yb(effect)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0SF9] */
    public InfiniStreamVCOriginalAudioLogicComponent(ObjectContainer diContainer, C0S03 infiniAudioEffectDataApi) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(infiniAudioEffectDataApi, "infiniAudioEffectDataApi");
        this.a = diContainer;
        this.b = infiniAudioEffectDataApi;
        this.c = CoroutineScopeKt.MainScope();
        this.j = new C0SFC();
        this.l = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13180m = C680170QfM.LIZ(diContainer, CreationData.class);
        this.o = new ArrayList();
        this.r = this;
        this.f13181t = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: X.0SF9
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
                InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
                INLEPlayer iNLEPlayerLIZLLL;
                Intrinsics.checkNotNullParameter(this, "this");
                this.LIZ.i = j;
                long jLJIIIIZZ = ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).LJIIIIZZ();
                if (jLJIIIIZZ >= j) {
                    this.LIZ.t0(false);
                    return;
                }
                if (jLJIIIIZZ <= 0) {
                    return;
                }
                InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent = this.LIZ;
                if (!infiniStreamVCOriginalAudioLogicComponent.Yb(infiniStreamVCOriginalAudioLogicComponent.e)) {
                    return;
                }
                this.LIZ.s = true;
                ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video pause, currentDownloadMS:");
                sb.append(jLJIIIIZZ);
                sb.append(" timeStamp:");
                sb.append(j);
                ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
                InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.LIZ.b.LIZIZ();
                if (interfaceC741680SwNLIZIZ != null && (infiniMultiNLEHelperLJIL = interfaceC741680SwNLIZIZ.LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
                    iNLEPlayerLIZLLL.pause();
                }
                this.LIZ.j.getClass();
                C1901000zSZ.LIZ("stream_vc_pause_time", 1);
            }
        };
    }

    public final void s0(FragmentActivity context, Effect effect) {
        String unzipPath;
        String strLIZ;
        PackEditorRuntime editor;
        INLEAudioEffectEditorRuntime iNLEAudioEffectEditorRuntimeLIZLLL;
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL;
        INLEPlayer iNLEPlayerLIZLLL;
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL2;
        INLEPlayer iNLEPlayerLIZLLL2;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.b.LIZIZ();
        if (interfaceC741680SwNLIZIZ == null) {
            return;
        }
        String strLIZJ = C0SF5.LIZJ(C722320SEx.LIZ(interfaceC741680SwNLIZIZ.getEditor(), effect));
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyAudioEffect: ");
        sb.append(strLIZJ);
        sb.append(" pageOnStop:");
        sb.append(this.k);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        if (this.k) {
            InterfaceC741680SwN interfaceC741680SwNLIZIZ2 = this.b.LIZIZ();
            if (interfaceC741680SwNLIZIZ2 != null && (infiniMultiNLEHelperLJIL2 = interfaceC741680SwNLIZIZ2.LJIL()) != null && (iNLEPlayerLIZLLL2 = infiniMultiNLEHelperLJIL2.LIZLLL()) != null) {
                iNLEPlayerLIZLLL2.pause();
            }
            ((ArrayList) this.o).add(new Pair(0, effect));
            return;
        }
        if (FileUtils.LIZJ(strLIZJ)) {
            InterfaceC741680SwN interfaceC741680SwNLIZIZ3 = this.b.LIZIZ();
            if (interfaceC741680SwNLIZIZ3 != null && (infiniMultiNLEHelperLJIL = interfaceC741680SwNLIZIZ3.LJIL()) != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
                iNLEPlayerLIZLLL.M0(0L, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
            }
            InterfaceC741680SwN interfaceC741680SwNLIZIZ4 = this.b.LIZIZ();
            if (interfaceC741680SwNLIZIZ4 != null && (editor = interfaceC741680SwNLIZIZ4.getEditor()) != null && (iNLEAudioEffectEditorRuntimeLIZLLL = editor.LIZLLL()) != null) {
                iNLEAudioEffectEditorRuntimeLIZLLL.LJJLJ(strLIZJ);
            }
            ((InfiniWindowsPreviewApi) this.l.getValue(this, u[0])).rW(C2402021Itp.LIZIZ);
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
    }

    public final void z0(Effect effectInList, Function1 onDownLoadFailed, Function2 onDownloadSuccess) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
        Intrinsics.checkNotNullParameter(onDownLoadFailed, "onDownLoadFailed");
        this.n = onDownLoadFailed;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1(this, effectInList, onDownLoadFailed, onDownloadSuccess, null), 3, null);
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.j.getClass();
        InfiniVoiceConversionMobHelper.LIZJ.clear();
        C0SFC c0sfc = this.j;
        String name = effectInList.getName();
        c0sfc.getClass();
        C0SFC.LIZ("effect_name", name);
        for (InfiniPackData infiniPackData : getCreationData().getEditorData().getPackData()) {
            C0SFC c0sfc2 = this.j;
            int duration = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDuration();
            c0sfc2.getClass();
            C1901000zSZ.LIZ("video_duration", duration);
        }
        C0SFC c0sfc3 = this.j;
        String strLIZIZ = C0SFF.LIZIZ(effectInList);
        c0sfc3.getClass();
        C0SFC.LIZ("speakerID", strLIZIZ);
        this.j.getClass();
        C0SFC.LIZ("retry_time", "0");
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            iFoundationAVServiceLIZ.setLastStickerId(effectInList.getEffectId(), effectInList.getResourceId(), -1);
        }
        C718440Rzz.LIZ(effectInList, getCreationData(), enterMethod, tabName);
    }

    public final void A0(int i, Effect effect, Function1<? super Effect, Unit> function1, String str) {
        String name;
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamFailed-->statusCode:");
        sb.append(i);
        sb.append(" effect:");
        sb.append(effect.getName());
        sb.append(" preEffect:");
        Effect effect2 = this.e;
        if (effect2 != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new InfiniStreamVCOriginalAudioLogicComponent$onStreamFailed$1(this, function1, effect, i, str, null), 3, null);
    }

    @Override // X.C0SJ8
    public final void Mb(FragmentActivity context, Effect effect, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> onApplySucceed, Function1<? super Effect, Unit> onApplyFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onApplySucceed, "onApplySucceed");
        Intrinsics.checkNotNullParameter(onApplyFailed, "onApplyFailed");
        this.p = 0;
        this.h = false;
        if (LLZZ(effect)) {
            if (function12 != null) {
                function12.invoke(effect);
            }
            s0(context, effect);
            this.j.getClass();
            C1901000zSZ.LJ(1);
            onApplySucceed.invoke(effect, this);
            return;
        }
        if (function1 != null) {
            function1.invoke(effect);
        }
        z0(effect, new ALambdaS474S0200000_1((Function1) onApplyFailed, (Function1<? super Effect, Unit>) effect, (Effect) 35), new ALambdaS593S0200000_17((Function1) function12, (Function1<? super Effect, Unit>) onApplySucceed, (Function2<? super Effect, ? super C0SJ8, Unit>) 4));
    }
}
