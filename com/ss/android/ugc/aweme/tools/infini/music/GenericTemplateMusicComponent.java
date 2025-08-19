package com.ss.android.ugc.aweme.tools.infini.music;

import X.C0SG2;
import X.C0SGT;
import X.C0SH7;
import X.C0SIA;
import X.C0U7G;
import X.C0U83;
import X.C1895730zK4;
import X.C1DWL;
import X.C512880JxD;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C709960RmJ;
import X.C711680Rp5;
import X.C712670Rqg;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.creationkit.jni.NPVideoSlotInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateImageToVideoMusic;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.SlotVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class GenericTemplateMusicComponent extends LogicComponent<C0SGT> implements InterfaceC680210QfQ, C0SGT, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final ALSComponentFirstFrameMonitor$MonitorScene c;
    public final String d;
    public final C694510R5y<AVMusic> e;
    public final C692300Qyv<AVMusic> f;
    public final C694510R5y<Pair<AVMusic, AVMusic>> g;
    public final C694510R5y<AVMusic> h;
    public final C680150QfK i;
    public final GenericTemplateMusicComponent j;
    public final CreationData k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13416m;
    public final C680160QfL n;
    public float o;
    public final MutableLiveData<Pair<CKGenericTemplateModel, Boolean>> p;
    public final GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1 q;

    @Override // X.C0SGT
    public final MutableLiveData AB() {
        return this.p;
    }

    @Override // X.C0SGT
    public final C692300Qyv Xl0() {
        return this.f;
    }

    @Override // X.C0SGT
    public final C694510R5y co() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return this.c;
    }

    @Override // X.C0SGT
    public final GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1 nF() {
        return this.q;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.C0SGT
    public final C694510R5y vg0() {
        return this.h;
    }

    @Override // X.C0SGT
    public final C694510R5y zZ() {
        return this.e;
    }

    @Override // X.C0SGT
    public final boolean B10() {
        if (this.f.getValue() != null) {
            return true;
        }
        return false;
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, r[0]);
    }

    @Override // X.C0SGT
    public final float Rg1() {
        Float fC5 = u0().r5().getEditor().LJI().C5();
        if (fC5 != null) {
            return fC5.floatValue();
        }
        return this.o;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.p.observe(this, new C512880JxD(new ALambdaS901S0100000_17(this, 507)));
        if (this.a.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.a, C0U7G.class, new ALambdaS901S0100000_17(this, 506));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateMusicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateMusicComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateMusicComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateMusicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericTemplateMusicComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0SGT
    public final boolean Rv(AVMusic aVMusic) {
        if (this.p.getValue() == null) {
            return false;
        }
        s0(aVMusic);
        return true;
    }

    @Override // X.C0SGT
    public final void D50(CKGenericTemplateModel cKGenericTemplateModel) {
        ThreadUtilsKt.runOnMainThread(new ALambdaS542S0200000_17((Function1) new ALambdaS490S0200000_17(this, cKGenericTemplateModel, 320), (Function1<? super CKGenericTemplateModel, Unit>) cKGenericTemplateModel, (CKGenericTemplateModel) 74));
    }

    @Override // X.C0SGT
    public final void sr(float f) {
        this.o = f;
        u0().r5().getEditor().LJI().l5(f, C709960RmJ.LIZJ());
    }

    public GenericTemplateMusicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
        this.d = "GenericTemplateMusicComponent";
        this.e = new C694510R5y<>();
        this.f = new C692300Qyv<>(null);
        this.g = new C694510R5y<>();
        this.h = new C694510R5y<>();
        this.i = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.j = this;
        this.k = (CreationData) diContainer.LJII(null, CreationData.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.f13416m = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.n = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.p = new MutableLiveData<>();
        this.q = new GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1(this);
    }

    public final void A0(AVMusic aVMusic) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        AVMusic aVMusicLIZLLL = this.e.LIZLLL();
        this.e.LJI(aVMusic);
        this.g.LJI(TuplesKt.to(aVMusicLIZLLL, aVMusic));
        this.f.LJFF(aVMusic);
        InfiniEditEffectData editPageEffectData = u0().r5().getData().getEditPageEffectData();
        if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
            TemplateMusicInfo templateMusicInfo = slideGenericTemplateModel.getTemplateMusicInfo();
            boolean z = false;
            if (aVMusic != null && aVMusic.isTemplateMusic) {
                z = true;
            }
            templateMusicInfo.setUsingTemplateMusic(Boolean.valueOf(z));
        }
    }

    @Override // X.C0SGT
    public final void ZH(CKGenericTemplateModel cKGenericTemplateModel) {
        Long lValueOf;
        String template_id;
        CKGenericTemplateModel first;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recoverFromDraft ");
        String template_id2 = null;
        if (cKGenericTemplateModel != null) {
            lValueOf = Long.valueOf(cKGenericTemplateModel.getType());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        Pair<CKGenericTemplateModel, Boolean> value = this.p.getValue();
        if (value != null && (first = value.getFirst()) != null) {
            template_id2 = first.getTemplate_id();
        }
        if (Intrinsics.areEqual(template_id, template_id2)) {
            return;
        }
        ThreadUtilsKt.runOnMainThread(new ALambdaS542S0200000_17((Function1) new ALambdaS490S0200000_17(this, cKGenericTemplateModel, 321), (Function1<? super CKGenericTemplateModel, Unit>) cKGenericTemplateModel, (CKGenericTemplateModel) 74));
    }

    public final void x0(CKGenericTemplateModel cKGenericTemplateModel) {
        String str;
        InterfaceC741680SwN interfaceC741680SwNR5;
        String str2;
        if (cKGenericTemplateModel == null) {
            return;
        }
        AVMusic aVMusicLIZIZ = C1895730zK4.LIZIZ(cKGenericTemplateModel);
        boolean z = true;
        int playDuration = 0;
        if (aVMusicLIZIZ == null || (str2 = aVMusicLIZIZ.path) == null || str2.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentGenericTemplate music:");
            if (aVMusicLIZIZ == null) {
                z = false;
            }
            sb.append(z);
            sb.append(" path:");
            if (aVMusicLIZIZ != null) {
                str = aVMusicLIZIZ.path;
            } else {
                str = null;
            }
            sb.append(str);
            StringBuilderCache.release(sb);
            GenericTemplateMusicFetcher.LIZ.getClass();
            GenericTemplateMusicFetcher.LJ(cKGenericTemplateModel);
            GenericTemplateMusicApplier.LIZLLL(u0().r5().getEditor(), cKGenericTemplateModel, LifecycleOwnerKt.getLifecycleScope(this));
            aVMusicLIZIZ = C1895730zK4.LIZIZ(cKGenericTemplateModel);
            if (aVMusicLIZIZ == null) {
                return;
            }
        }
        if (aVMusicLIZIZ.isTemplateMusic && aVMusicLIZIZ.duration == 0) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) ObjectContainerExtensionsKt.LIZ(this.a, InfiniWindowsPreviewApi.class);
            if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null) {
                playDuration = interfaceC741680SwNR5.getPlayDuration();
            }
            aVMusicLIZIZ.duration = playDuration;
        }
    }

    @Override // X.C0SGT
    public final void Jj0(NPVideoSlotInfo slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (EnableEditKitAudio.LIZ()) {
            double voiceVolume = this.k.getEditorData().getAudioData().getMusicModel().getVoiceVolume();
            InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) this.f13416m.getValue(this, r[3]);
            if (interfaceC725620SRp != null) {
                String slotID = slot.getSlotID();
                Intrinsics.checkNotNullExpressionValue(slotID, "getSlotID(...)");
                interfaceC725620SRp.dr(new C0SIA(new SlotVolumeChangeType(slotID), slot.getVolume()));
            }
            this.k.getEditorData().getAudioData().getMusicModel().setVoiceVolume(voiceVolume);
            return;
        }
        if (this.p.getValue() != null) {
            INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = u0().r5().getEditor().LJI();
            String slotID2 = slot.getSlotID();
            Intrinsics.checkNotNullExpressionValue(slotID2, "getSlotID(...)");
            iNLEEffectEditorRuntimeLJI.o5(slot.getVolume(), slotID2);
            return;
        }
        float volume = slot.getVolume();
        C680160QfL c680160QfL = this.l;
        KProperty<?>[] kPropertyArr = r;
        C0SH7 c0sh7 = (C0SH7) c680160QfL.getValue(this, kPropertyArr[2]);
        if (c0sh7 != null) {
            VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(volume);
            Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
            c0sh7.eV0(vEVolumeChangeOpOfVoice);
        }
        if (this.l.getValue(this, kPropertyArr[2]) != null) {
            return;
        }
        u0().r5().getEditor().LJIIJJI().LJJII(new C712670Rqg(volume));
    }

    @Override // X.C0SGT
    public final void XF(AVMusic aVMusic) {
        AVMusic aVMusicLIZIZ;
        AVMusic aVMusicLIZIZ2;
        Pair<CKGenericTemplateModel, Boolean> value = this.p.getValue();
        Music music = null;
        if (value != null && aVMusic != null) {
            if (!aVMusic.isTemplateMusic) {
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) this.n.getValue(this, r[4]);
                if (infiniMusicPanelComponentApi != null) {
                    CKGenericTemplateModel first = value.getFirst();
                    if (first != null) {
                        aVMusicLIZIZ2 = C1895730zK4.LIZIZ(first);
                    } else {
                        aVMusicLIZIZ2 = null;
                    }
                    infiniMusicPanelComponentApi.xV(aVMusicLIZIZ2, C0SG2.LIZ, null);
                }
                if (EnableEditKitAudio.LIZ()) {
                    AdvanceEditorModel advanceEditorModel = this.k.getAdvanceEditorModel();
                    CKGenericTemplateModel first2 = value.getFirst();
                    if (first2 != null && (aVMusicLIZIZ = C1895730zK4.LIZIZ(first2)) != null) {
                        music = C1DWL.LIZIZ(aVMusicLIZIZ).getMusic();
                    }
                    advanceEditorModel.setAdvanceBgm(music);
                    return;
                }
                return;
            }
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApi2 = (InfiniMusicPanelComponentApi) this.n.getValue(this, r[4]);
            if (infiniMusicPanelComponentApi2 != null) {
                infiniMusicPanelComponentApi2.xV(null, C0SG2.LIZ, null);
            }
            if (EnableEditKitAudio.LIZ()) {
                this.k.getAdvanceEditorModel().setAdvanceBgm(null);
                return;
            }
            return;
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi3 = (InfiniMusicPanelComponentApi) this.n.getValue(this, r[4]);
        if (infiniMusicPanelComponentApi3 != null) {
            infiniMusicPanelComponentApi3.xV(null, C0SG2.LIZ, null);
        }
        if (EnableEditKitAudio.LIZ()) {
            this.k.getAdvanceEditorModel().setAdvanceBgm(null);
        }
    }

    public final void s0(AVMusic aVMusic) {
        AVMusic aVMusic2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C723090SHw musicInfo = ((InterfaceC756950Tfu) this.i.getValue(this, r[1])).getMusicInfo();
        AVMusic aVMusic3 = null;
        if (musicInfo != null) {
            aVMusic2 = musicInfo.LIZ;
        } else {
            aVMusic2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doMusicChosenWithTemplateCheck ");
        if (aVMusic != null) {
            boolValueOf = Boolean.valueOf(aVMusic.isTemplateMusic);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" prev:");
        if (aVMusic2 != null) {
            boolValueOf2 = Boolean.valueOf(aVMusic2.isTemplateMusic);
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (aVMusic == null) {
            if (aVMusic2 != null && !aVMusic2.isTemplateMusic) {
                return;
            }
        } else if (aVMusic.isTemplateMusic) {
            aVMusic3 = aVMusic;
        }
        A0(aVMusic3);
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = u0().r5().getEditor().LJI();
        if (aVMusic != null && !aVMusic.isTemplateMusic) {
            iNLEEffectEditorRuntimeLJI.g5(new C711680Rp5(true, false));
        } else if (B10()) {
            iNLEEffectEditorRuntimeLJI.g5(new C711680Rp5(false, false));
        } else {
            iNLEEffectEditorRuntimeLJI.g5(new C711680Rp5(true, true));
        }
    }

    public final void t0(CKGenericTemplateModel cKGenericTemplateModel, boolean z) {
        float fFloatValue;
        AVMusic aVMusicLIZIZ;
        if (cKGenericTemplateModel != null && GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) cKGenericTemplateModel.getType()))) {
            if (EnableGenericTemplateImageToVideoMusic.LIZ() && C0U83.LJ(cKGenericTemplateModel)) {
                return;
            }
            GenericTemplateMusicApplier.LIZLLL(u0().r5().getEditor(), cKGenericTemplateModel, LifecycleOwnerKt.getLifecycleScope(this));
            Float fC5 = u0().r5().getEditor().LJI().C5();
            if (fC5 != null) {
                fFloatValue = fC5.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            this.o = fFloatValue;
            if (!z) {
                return;
            }
            if (cKGenericTemplateModel != null) {
                aVMusicLIZIZ = C1895730zK4.LIZIZ(cKGenericTemplateModel);
            } else {
                aVMusicLIZIZ = null;
            }
            s0(aVMusicLIZIZ);
        }
    }

    public final void z0(CKGenericTemplateModel cKGenericTemplateModel, boolean z) {
        Long lValueOf;
        CKGenericTemplateModel first = null;
        if (cKGenericTemplateModel == null || !GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) cKGenericTemplateModel.getType())) || (EnableGenericTemplateImageToVideoMusic.LIZ() && C0U83.LJ(cKGenericTemplateModel))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentGenericTemplate setValue null type:");
            if (cKGenericTemplateModel != null) {
                lValueOf = Long.valueOf(cKGenericTemplateModel.getType());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            StringBuilderCache.release(sb);
            this.p.setValue(null);
            return;
        }
        x0(cKGenericTemplateModel);
        Pair<CKGenericTemplateModel, Boolean> value = this.p.getValue();
        if (value != null) {
            first = value.getFirst();
        }
        if (!Intrinsics.areEqual(first, cKGenericTemplateModel)) {
            this.p.setValue(new Pair<>(cKGenericTemplateModel, Boolean.valueOf(z)));
        }
    }
}
