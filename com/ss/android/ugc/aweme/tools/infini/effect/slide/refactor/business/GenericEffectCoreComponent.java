package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.AbstractC2274651Dts;
import X.C0GNE;
import X.C0GYI;
import X.C0SGT;
import X.C0SH7;
import X.C0SIA;
import X.C0SM6;
import X.C0SMM;
import X.C0TMU;
import X.C0U6W;
import X.C0U6X;
import X.C0U7G;
import X.C0U80;
import X.C0U83;
import X.C0U8N;
import X.C1028950cm2;
import X.C1098190eZi;
import X.C1373170ljE;
import X.C1748690vUu;
import X.C1895730zK4;
import X.C1G59;
import X.C2122308Da;
import X.C2268221DjV;
import X.C2402041Itr;
import X.C425660Gfp;
import X.C428640Gkd;
import X.C541840L6t;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C712070Rpi;
import X.C713260Rrd;
import X.C713280Rrf;
import X.C714020Rsr;
import X.C723090SHw;
import X.C732100Sgv;
import X.C759160TjT;
import X.C760580Tll;
import X.C761040TmV;
import X.C771070U6k;
import X.C771410U7s;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC731390Sfm;
import X.InterfaceC732090Sgu;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC771110U6o;
import X.InterfaceC771550U8g;
import Y.AConsumerS105S0100000_18;
import Y.AObjectS287S0100000_17;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateImageToVideoMusic;
import com.ss.android.ugc.aweme.property.FixEffectLevelBug;
import com.ss.android.ugc.aweme.property.FixNewSegmentSwitchEffectBug;
import com.ss.android.ugc.aweme.property.PublishCoverDefaultConfig;
import com.ss.android.ugc.aweme.property.TemplateFollowupInheritMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlotInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.template.CreateEnableGenericTemplatePinch;
import com.ss.android.ugc.aweme.tools.infini.core.template.CreateEnableGenericTemplatePinchMob;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.SlideSlipUtilKt;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.experiment.FixSlideSlipApplyTemplateResume;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS30S0500000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class GenericEffectCoreComponent extends LogicComponent<C0U80> implements InterfaceC680210QfQ, C0U80, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] Q;
    public List<? extends Asset> A;
    public boolean B;
    public InterfaceC741680SwN C;
    public Pair<String, ? extends List<PixelMaterialGCC>> D;
    public final Lazy E;
    public List<String> F;
    public final ArrayList<Asset> G;
    public final Object H;
    public Boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C680160QfL f13311J;
    public C0U6X K;
    public final Lazy L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS287S0100000_17 f13312O;
    public final AObjectS287S0100000_17 P;
    public final LifecycleOwner a;
    public final ObjectContainer b;
    public final GenericEffectCoreComponent c;
    public final String d;
    public final C694510R5y<GenericTemplate> e;
    public final C694510R5y<Pair<Effect, TaskStatus>> f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13313m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public InfiniMusicPanelComponentApi f13314t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final C680160QfL w;
    public final C732100Sgv x;
    public float y;
    public float z;

    @Override // X.C0U80
    public final C694510R5y CK() {
        return this.e;
    }

    @Override // X.C0U80
    public final C694510R5y W9() {
        return this.f;
    }

    @Override // X.C0U80
    public final float Y4() {
        return this.y;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U80
    public final void I8() {
        this.I = Boolean.TRUE;
    }

    public final C0SH7 B0() {
        return (C0SH7) this.u.getValue(this, Q[13]);
    }

    public final InfiniSaveDraftApi D0() {
        return (InfiniSaveDraftApi) this.p.getValue(this, Q[9]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, Q[0]);
    }

    public final InterfaceC725620SRp t0() {
        return (InterfaceC725620SRp) this.v.getValue(this, Q[14]);
    }

    public final EditEffectPanelPerfMonitor u0() {
        return (EditEffectPanelPerfMonitor) this.i.getValue(this, Q[2]);
    }

    public final C0SGT x0() {
        return (C0SGT) this.r.getValue(this, Q[11]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, Q[1]);
    }

    public final InfiniMusicPanelComponentApi A0() {
        if (this.f13314t == null) {
            this.f13314t = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        }
        return this.f13314t;
    }

    public final SlideGenericTemplateModel E0() {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        InterfaceC741680SwN interfaceC741680SwN = this.C;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // X.C0U80
    public final void DV0() {
        SlideGenericTemplateModel slideGenericTemplateModelE0;
        List<PixelMaterialGCC> pixelMaterialGCC;
        if (this.D == null && (slideGenericTemplateModelE0 = E0()) != null && (pixelMaterialGCC = slideGenericTemplateModelE0.getPixelMaterialGCC()) != null) {
            SlideGenericTemplateModel slideGenericTemplateModelE02 = E0();
            Intrinsics.checkNotNull(slideGenericTemplateModelE02);
            String templateId = slideGenericTemplateModelE02.getTemplateId();
            if (templateId == null) {
                templateId = "default";
            }
            this.D = new Pair<>(templateId, pixelMaterialGCC);
        }
    }

    public final void P0() {
        PackEditorRuntime editor;
        float f;
        INLEAudioEffectEditorRuntime iNLEAudioEffectEditorRuntimeLIZLLL;
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI;
        AudioParams audioParamsLLILII;
        if (this.N) {
            return;
        }
        this.N = true;
        InterfaceC741680SwN interfaceC741680SwN = this.C;
        if (interfaceC741680SwN != null) {
            editor = interfaceC741680SwN.getEditor();
            if (editor != null && (iNLEMusicEditorRuntimeLJIIJJI = editor.LJIIJJI()) != null && (audioParamsLLILII = iNLEMusicEditorRuntimeLJIIJJI.LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION)) != null) {
                f = audioParamsLLILII.LJIIIZ;
            }
            this.z = f;
            if (editor == null && (iNLEAudioEffectEditorRuntimeLIZLLL = editor.LIZLLL()) != null) {
                iNLEAudioEffectEditorRuntimeLIZLLL.LJJIJIIJI(0.0f);
                return;
            }
        }
        editor = null;
        f = 1.0f;
        this.z = f;
        if (editor == null) {
        }
    }

    public final void Q0() {
        PackEditorRuntime editor;
        if (this.N) {
            InterfaceC741680SwN interfaceC741680SwN = this.C;
            AudioParams audioParamsLLILII = null;
            if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null) {
                INLEAudioEffectEditorRuntime iNLEAudioEffectEditorRuntimeLIZLLL = editor.LIZLLL();
                if (iNLEAudioEffectEditorRuntimeLIZLLL != null) {
                    iNLEAudioEffectEditorRuntimeLIZLLL.LJJIJIIJI(this.z);
                }
                INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = editor.LJIIJJI();
                if (iNLEMusicEditorRuntimeLJIIJJI != null) {
                    audioParamsLLILII = iNLEMusicEditorRuntimeLJIIJJI.LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION);
                }
            }
            if (audioParamsLLILII != null) {
                if (EnableEditKitAudio.LIZ()) {
                    InterfaceC725620SRp interfaceC725620SRpT0 = t0();
                    if (interfaceC725620SRpT0 != null) {
                        interfaceC725620SRpT0.dr(new C0SIA(VoiceVolumeChangeType.LIZ, this.z));
                    }
                } else {
                    InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA0 = A0();
                    if (infiniMusicPanelComponentApiA0 != null) {
                        infiniMusicPanelComponentApiA0.c01(this.z, true, false);
                    }
                }
            }
            this.N = false;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC725620SRp interfaceC725620SRpT0;
        MutableLiveData mutableLiveDataVG;
        super.onCreate();
        this.C = z0().r5();
        if (this.b.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.b, C0U7G.class, new ALambdaS902S0100000_18(this, 572));
        }
        if (EnableEditKitAudio.LIZ() && (interfaceC725620SRpT0 = t0()) != null && (mutableLiveDataVG = interfaceC725620SRpT0.vG()) != null) {
            mutableLiveDataVG.observe(this, new C1028950cm2(new ALambdaS901S0100000_17(this, 465)));
        }
        if (this.b.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.b, C0SH7.class, new ALambdaS902S0100000_18(this, 569));
        }
    }

    @Override // X.C0U80
    public final ArrayList<Asset> PM() {
        boolean z;
        synchronized (this.H) {
            if ((!this.G.isEmpty()) && !Intrinsics.areEqual(this.I, Boolean.TRUE)) {
                return this.G;
            }
            InterfaceC741680SwN interfaceC741680SwNR5 = z0().r5();
            ArrayList<Asset> arrayList = new ArrayList<>();
            try {
                if (getCreationData().getPixelPlasticModel() == null) {
                    if (getCreationData().fromDraft()) {
                        SlideGenericTemplateModel slideGenericTemplateModelE0 = E0();
                        if (slideGenericTemplateModelE0 != null && slideGenericTemplateModelE0.getUseGenericTemplate()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            I0(interfaceC741680SwNR5, arrayList);
                            this.B = true;
                        }
                    }
                    if (C1748690vUu.LIZIZ(this.F)) {
                        N0(arrayList);
                        this.B = true;
                    } else if (interfaceC741680SwNR5.getData().getAiImageExpandData().getStatus() == 1 && interfaceC741680SwNR5.getData().getAiImageExpandData().getRecoveryData() != null) {
                        F0(interfaceC741680SwNR5, arrayList);
                        this.B = true;
                    } else {
                        if (C760580Tll.LJI(interfaceC741680SwNR5) && C0TMU.LIZ(getCreationData())) {
                            O0(interfaceC741680SwNR5, arrayList);
                        } else {
                            int i = 0;
                            for (Object obj : interfaceC741680SwNR5.getEditor().LJIIJ().LLJ()) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                s0(arrayList, (InterfaceC732090Sgu) obj, i, interfaceC741680SwNR5);
                                i = i2;
                            }
                        }
                        this.B = false;
                    }
                } else {
                    I0(interfaceC741680SwNR5, arrayList);
                    this.B = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.GenericEffectCoreComponent", "getGenericTemplateMaterials", "java/lang/Exception", ProfileManager.VERSION);
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("genericTemplate get materials error: ");
                sb.append(Log.getStackTraceString(e));
                ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
            }
            this.A = arrayList;
            if (this.G.isEmpty()) {
                this.G.addAll(arrayList);
            }
            return arrayList;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericEffectCoreComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "infiniPlayControlApi", "getInfiniPlayControlApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniPlayControlApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "pixTemplateApi", "getPixTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/pixel/PixTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(GenericEffectCoreComponent.class, "cKTemplateApplyApi", "getCKTemplateApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/component/ICKTemplateApplyApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        Q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18};
    }

    @Override // X.C0U80
    public final void nk(List<String> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        this.F = paths;
    }

    @Override // X.C0U80
    public final void vo0(List<? extends Asset> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.A = list;
    }

    @Override // X.C0U80
    public final void ff(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LIZJ.LIZJ, C0U6W.LIZIZ)) {
            GenericTemplateMusicApplier.LIZIZ(A0(), t0());
        }
    }

    public final void U0(ArrayList<TrackChangeInfo> arrayList) {
        C0SMM c0smm;
        InterfaceC741680SwN interfaceC741680SwNR5 = this.C;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = z0().r5();
        }
        this.x.LIZ(interfaceC741680SwNR5, arrayList);
        if (!getCreationData().getEditorData().getAdjustmentData().getSlotToTrack() && (c0smm = (C0SMM) this.s.getValue(this, Q[12])) != null) {
            c0smm.vY(z0().r5(), "generic_template", DataBindingBizType.TYPE_ADJUSTMENT);
        }
    }

    public final void N0(ArrayList<Asset> arrayList) {
        if (this.F.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator<Asset> it = arrayList.iterator();
        while (it.hasNext()) {
            Asset next = it.next();
            Pair pair = TuplesKt.to(next.getResourcePath(), next.getLocalId());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map map = MapsKt__MapsKt.toMap(linkedHashMap);
        for (String str : this.F) {
            if (FileUtils.LIZJ(str)) {
                Object obj = map.get(str);
                if (!StringExtKt.isNotNullOrEmpty((String) obj)) {
                    obj = null;
                }
                String str2 = (String) obj;
                if (str2 == null) {
                    str2 = "";
                }
                Asset assetLIZ = C541840L6t.LIZ(str, null, null, str2, 22);
                assetLIZ.setIsUploadType(CreationReviewerExtKt.y(getCreationData()));
                arrayList2.add(assetLIZ);
            }
        }
        if (arrayList2.size() == this.F.size()) {
            arrayList.clear();
            arrayList.addAll(arrayList2);
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "handleFetchTemplateWithMaterialsPath path, replace assets");
            return;
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newAssets.size: ");
        sb.append(arrayList2.size());
        sb.append(", materialsPathForFetchGenericTemplate.size: ");
        sb.append(this.F.size());
        sb.append(", do not match");
        ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    @Override // X.C0U80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t9(boolean r9) {
        /*
            r8 = this;
            X.0eZi r2 = X.C1098190eZi.LIZIZ
            java.lang.String r0 = "bindMaterialId in editSlide"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
            boolean r0 = r8.B
            if (r0 != 0) goto L2b
            if (r9 != 0) goto L2b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bindMaterialId in editSlide return, needBindMaterialID = "
            r1.append(r0)
            boolean r0 = r8.B
            r1.append(r0)
            java.lang.String r0 = ", needRebind = "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
            return
        L2b:
            r5 = 0
            r8.B = r5
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r8.z0()
            X.0SwN r0 = r0.r5()
            boolean r7 = X.C760580Tll.LJI(r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r8.z0()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime r0 = r0.LJIIJ()
            java.util.List r0 = r0.LLJ()
            java.util.Iterator r6 = r0.iterator()
        L52:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r4 = r6.next()
            int r3 = r5 + 1
            if (r5 >= 0) goto L63
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L63:
            X.0Sgu r4 = (X.InterfaceC732090Sgu) r4
            if (r7 == 0) goto Lb7
            java.util.List<? extends com.bytedance.creationkit.domainservice.model.Asset> r0 = r8.A
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.creationkit.domainservice.model.Asset r0 = (com.bytedance.creationkit.domainservice.model.Asset) r0
            if (r0 == 0) goto L77
            java.lang.String r2 = r0.getLocalId()
            if (r2 != 0) goto L79
        L77:
            java.lang.String r2 = ""
        L79:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.d
            r1.append(r0)
            java.lang.String r0 = "_bindRecommendMaterialsId"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.LJIJI(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bindRecommendMaterialsId "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " clipId:"
            r1.append(r0)
            java.lang.String r0 = r4.LJJIJIIJI()
            r1.append(r0)
            java.lang.String r0 = " recommendId:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C545170LJo.LIZ(r0)
            r5 = r3
            goto L52
        Lb7:
            java.util.List<? extends com.bytedance.creationkit.domainservice.model.Asset> r0 = r8.A
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.bytedance.creationkit.domainservice.model.Asset r0 = (com.bytedance.creationkit.domainservice.model.Asset) r0
            if (r0 == 0) goto L77
            java.lang.String r2 = r0.getLocalId()
            if (r2 != 0) goto L79
            goto L77
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.GenericEffectCoreComponent.t9(boolean):void");
    }

    @Override // X.C0U80
    public final void Lv0(C771410U7s config) {
        String strLJJIJIIJI;
        Object next;
        Object next2;
        String strLJJIJIIJI2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LIZLLL.LIZJ, C0U6W.LIZIZ)) {
            InterfaceC741680SwN interfaceC741680SwNR5 = z0().r5();
            if (GenericTemplateExtKt.isTemplateTypeOfGeneric(config.LIZJ)) {
                Intrinsics.checkNotNullParameter(interfaceC741680SwNR5, "<this>");
                if (InfiniPackDataReviewerExtKt.LJJJJLI(interfaceC741680SwNR5.getData()) && !InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwNR5.getData())) {
                    Iterator<T> it = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
                    while (true) {
                        strLJJIJIIJI = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
                    Iterator<T> it2 = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (((InterfaceC732090Sgu) next2).getResourceInfo().getSecond().intValue() == 3) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) next2;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GenericTemplateRepo beforeApply ");
                    if (interfaceC732090Sgu != null) {
                        strLJJIJIIJI2 = interfaceC732090Sgu.LJJIJIIJI();
                    } else {
                        strLJJIJIIJI2 = null;
                    }
                    sb.append(strLJJIJIIJI2);
                    sb.append(" bind ");
                    sb.append(string);
                    sb.append(" LIVE_IMAGE");
                    ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GenericTemplateRepo beforeApply ");
                    if (interfaceC732090Sgu2 != null) {
                        strLJJIJIIJI = interfaceC732090Sgu2.LJJIJIIJI();
                    }
                    sb2.append(strLJJIJIIJI);
                    sb2.append(" bind ");
                    sb2.append(string);
                    sb2.append(" LIVE_VIDEO");
                    ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb2));
                    NLELivePhotoType nLELivePhotoType = NLELivePhotoType.LIVE_IMAGE;
                    if (interfaceC732090Sgu != null) {
                        interfaceC732090Sgu.LJJIII(nLELivePhotoType, string);
                    }
                    NLELivePhotoType nLELivePhotoType2 = NLELivePhotoType.LIVE_VIDEO;
                    if (interfaceC732090Sgu2 != null) {
                        interfaceC732090Sgu2.LJJIII(nLELivePhotoType2, string);
                    }
                }
            }
        }
    }

    public final void V0(GenericTemplate genericTemplate) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        String template_id;
        String title;
        long type;
        boolean z;
        CKGenericTemplateModel genericTemplateModel;
        Object obj;
        String str;
        String req_id;
        int index;
        String loki_id;
        String first;
        List<PixelMaterialGCC> second;
        int iValueOf;
        String fromMvSource;
        String fromMvSource2;
        Boolean boolValueOf;
        InterfaceC741680SwN interfaceC741680SwN;
        PackEditorRuntime editor;
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL;
        Set<String> setLJJIFFI;
        C714020Rsr c714020RsrLLILZLL;
        List<SlotInfo> slotInfo;
        float f;
        float f2;
        float f3;
        float f4;
        PackEditorRuntime editor2;
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL2;
        PackEditorRuntime editor3;
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL3;
        PackEditorRuntime editor4;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        List<InterfaceC732090Sgu> listLLJ;
        List<SlotInfo> slotInfo2;
        List<SlotInfo> slotInfo3;
        String strLJIIIIZZ;
        CKGenericTemplateModel genericTemplateModel2;
        Pair<String, ? extends List<PixelMaterialGCC>> pair;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        CKGenericTemplateModel genericTemplateModel5;
        Map<String, Object> business_data;
        CKGenericTemplateModel genericTemplateModel6;
        CKGenericTemplateModel genericTemplateModel7;
        CKGenericTemplateModel genericTemplateModel8;
        SlideGenericTemplateModel slideGenericTemplateModelE0 = E0();
        Float fLIZ = null;
        if (slideGenericTemplateModelE0 != null) {
            if (genericTemplate != null && (genericTemplateModel8 = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel8.getTemplate_id();
            } else {
                template_id = null;
            }
            slideGenericTemplateModelE0.setTemplateId(template_id);
            if (genericTemplate != null && (genericTemplateModel7 = genericTemplate.getGenericTemplateModel()) != null) {
                title = genericTemplateModel7.getTitle();
            } else {
                title = null;
            }
            slideGenericTemplateModelE0.setTemplateName(title);
            if (genericTemplate != null && (genericTemplateModel6 = genericTemplate.getGenericTemplateModel()) != null) {
                type = genericTemplateModel6.getType();
            } else {
                type = -1;
            }
            slideGenericTemplateModelE0.setType(Long.valueOf(type));
            if (genericTemplate != null) {
                z = true;
            } else {
                z = false;
            }
            slideGenericTemplateModelE0.setUseGenericTemplate(z);
            if (genericTemplate != null) {
                genericTemplateModel = genericTemplate.getGenericTemplateModel();
            } else {
                genericTemplateModel = null;
            }
            slideGenericTemplateModelE0.setGenericTemplateStr(GsonUtil.toJson(genericTemplateModel));
            if (genericTemplate != null && (genericTemplateModel5 = genericTemplate.getGenericTemplateModel()) != null && (business_data = genericTemplateModel5.getBusiness_data()) != null) {
                obj = business_data.get("music_id");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            slideGenericTemplateModelE0.setMusicId(str);
            if (genericTemplate != null && (genericTemplateModel4 = genericTemplate.getGenericTemplateModel()) != null) {
                req_id = genericTemplateModel4.getReq_id();
            } else {
                req_id = null;
            }
            slideGenericTemplateModelE0.setRequestId(req_id);
            if (genericTemplate == null) {
                index = -1;
            } else if (slideGenericTemplateModelE0.isInsertMV()) {
                index = GenericTemplateScene.Follow.getIndex();
            } else {
                index = GenericTemplateScene.Single.getIndex();
            }
            slideGenericTemplateModelE0.setScene(index);
            if (genericTemplate != null && (genericTemplateModel3 = genericTemplate.getGenericTemplateModel()) != null) {
                loki_id = genericTemplateModel3.getLoki_id();
            } else {
                loki_id = null;
            }
            slideGenericTemplateModelE0.setTemplateLokiId(loki_id);
            Pair<String, ? extends List<PixelMaterialGCC>> pair2 = this.D;
            if (pair2 != null) {
                first = pair2.getFirst();
            } else {
                first = null;
            }
            if (Intrinsics.areEqual(first, slideGenericTemplateModelE0.getTemplateId()) && (pair = this.D) != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
            slideGenericTemplateModelE0.setPixelMaterialGCC(second);
            if (genericTemplate != null && GenericTemplateExtKt.isTemplateTypeOfGeneric(genericTemplate)) {
                iValueOf = Integer.valueOf(SlideSlipUtilKt.LIZ(genericTemplate.getGenericTemplateModel()));
            } else {
                iValueOf = 0;
            }
            slideGenericTemplateModelE0.setMvSlotCnt(iValueOf);
            MvMobModel mvMobModel = slideGenericTemplateModelE0.getMvMobModel();
            if (mvMobModel != null) {
                if (genericTemplate != null && (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) != null) {
                    strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel2);
                } else {
                    strLJIIIIZZ = null;
                }
                mvMobModel.setTemplateSubType(strLJIIIIZZ);
            }
            slideGenericTemplateModelE0.setEffect(genericTemplate);
            if (genericTemplate == null) {
                slideGenericTemplateModelE0.setMvSource("");
                MvMobModel mvMobModel2 = slideGenericTemplateModelE0.getMvMobModel();
                if (mvMobModel2 != null) {
                    mvMobModel2.setMvSource("");
                }
            } else if (slideGenericTemplateModelE0.isInsertMV()) {
                MvMobModel mvMobModel3 = slideGenericTemplateModelE0.getMvMobModel();
                if (mvMobModel3 != null) {
                    fromMvSource = mvMobModel3.getFromMvSource();
                } else {
                    fromMvSource = null;
                }
                slideGenericTemplateModelE0.setMvSource(fromMvSource);
                MvMobModel mvMobModel4 = slideGenericTemplateModelE0.getMvMobModel();
                if (mvMobModel4 != null) {
                    MvMobModel mvMobModel5 = slideGenericTemplateModelE0.getMvMobModel();
                    if (mvMobModel5 != null) {
                        fromMvSource2 = mvMobModel5.getFromMvSource();
                    } else {
                        fromMvSource2 = null;
                    }
                    mvMobModel4.setMvSource(fromMvSource2);
                }
            } else {
                slideGenericTemplateModelE0.setMvSource("slide_bar");
                MvMobModel mvMobModel6 = slideGenericTemplateModelE0.getMvMobModel();
                if (mvMobModel6 != null) {
                    mvMobModel6.setMvSource("slide_bar");
                }
            }
            slideGenericTemplateModelE0.setFusionA2B(Boolean.valueOf(C2122308Da.LIZ(genericTemplate)));
            if (E0() != null) {
                SlideGenericTemplateModel slideGenericTemplateModelE02 = E0();
                if (slideGenericTemplateModelE02 != null && (slotInfo3 = slideGenericTemplateModelE02.getSlotInfo()) != null) {
                    slotInfo3.clear();
                }
                SlideGenericTemplateModel slideGenericTemplateModelE03 = E0();
                Intrinsics.checkNotNull(slideGenericTemplateModelE03);
                if (slideGenericTemplateModelE03.getSlotInfo() == null) {
                    SlideGenericTemplateModel slideGenericTemplateModelE04 = E0();
                    Intrinsics.checkNotNull(slideGenericTemplateModelE04);
                    slideGenericTemplateModelE04.setSlotInfo(new ArrayList());
                }
                InterfaceC741680SwN interfaceC741680SwN2 = this.C;
                if (interfaceC741680SwN2 != null && (editor4 = interfaceC741680SwN2.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor4.LJIIJ()) != null && (listLLJ = iNLEMainTrackEditorRuntimeLJIIJ.LLJ()) != null) {
                    for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
                        if (interfaceC732090Sgu.LJII().hasPreMvp()) {
                            ClipPreMvpDecoration clipPreMvpDecorationLJII = interfaceC732090Sgu.LJII();
                            SlideGenericTemplateModel slideGenericTemplateModelE05 = E0();
                            if (slideGenericTemplateModelE05 != null && (slotInfo2 = slideGenericTemplateModelE05.getSlotInfo()) != null) {
                                slotInfo2.add(new SlotInfo(interfaceC732090Sgu.LJJIJIIJI(), null, clipPreMvpDecorationLJII.getPipResourceScale(), clipPreMvpDecorationLJII.getPipResourceTransX(), clipPreMvpDecorationLJII.getPipResourceTransY(), clipPreMvpDecorationLJII.getPipResourceRotation()));
                            }
                        }
                    }
                }
                InterfaceC741680SwN interfaceC741680SwN3 = this.C;
                if (interfaceC741680SwN3 != null && (editor3 = interfaceC741680SwN3.getEditor()) != null && (iNLEPipEditorRuntimeLJIILIIL3 = editor3.LJIILIIL()) != null) {
                    boolValueOf = Boolean.valueOf(iNLEPipEditorRuntimeLJIILIIL3.LJZI());
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf) && (interfaceC741680SwN = this.C) != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEPipEditorRuntimeLJIILIIL = editor.LJIILIIL()) != null && (setLJJIFFI = iNLEPipEditorRuntimeLJIILIIL.LJJIFFI()) != null) {
                    for (String str2 : setLJJIFFI) {
                        InterfaceC741680SwN interfaceC741680SwN4 = this.C;
                        if (interfaceC741680SwN4 != null && (editor2 = interfaceC741680SwN4.getEditor()) != null && (iNLEPipEditorRuntimeLJIILIIL2 = editor2.LJIILIIL()) != null) {
                            c714020RsrLLILZLL = iNLEPipEditorRuntimeLJIILIIL2.LLILZLL(str2);
                        } else {
                            c714020RsrLLILZLL = null;
                        }
                        SlideGenericTemplateModel slideGenericTemplateModelE06 = E0();
                        if (slideGenericTemplateModelE06 != null && (slotInfo = slideGenericTemplateModelE06.getSlotInfo()) != null) {
                            if (c714020RsrLLILZLL != null) {
                                f = c714020RsrLLILZLL.k;
                            } else {
                                f = 1.0f;
                            }
                            if (c714020RsrLLILZLL != null) {
                                f2 = c714020RsrLLILZLL.l;
                                f3 = c714020RsrLLILZLL.f2097m;
                                f4 = c714020RsrLLILZLL.j;
                            } else {
                                f2 = 0.0f;
                                f3 = 0.0f;
                                f4 = 0.0f;
                            }
                            slotInfo.add(new SlotInfo(str2, null, f, f2, f3, f4));
                        }
                    }
                }
            }
        }
        float fLIZ2 = PublishCoverDefaultConfig.LIZ();
        float fLIZIZ = PublishCoverDefaultConfig.LIZIZ();
        InterfaceC741680SwN interfaceC741680SwN5 = this.C;
        if (interfaceC741680SwN5 != null && (data = interfaceC741680SwN5.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
            if (genericTemplate != null) {
                fLIZ = GenericTemplateExtKt.LIZ(genericTemplate, fLIZ2, fLIZIZ);
            }
            editPageEffectData.setCoverTimestamp(fLIZ);
        }
        CreationReviewerExtKt.Y(getCreationData());
    }

    @Override // X.C0U80
    public final void LJJJJL(float f, boolean z) {
        InterfaceC741680SwN interfaceC741680SwNR5 = this.C;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = z0().r5();
        }
        interfaceC741680SwNR5.getEditor().LJI().f5(f);
        if (VolumeAdjustmentOpt.LIZ()) {
            GenericTemplateMusicApplier.LJFF(interfaceC741680SwNR5.getData(), f);
        }
        if (z) {
            this.y = f;
        }
    }

    @Override // X.C0U80
    public final void Vh(C771410U7s config, NPError nPError) {
        Integer numValueOf;
        String msg;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LIZLLL.LIZJ, C0U6W.LIZIZ)) {
            Q0();
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitorU0 = u0();
            GenericTemplate genericTemplate = config.LIZJ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String tabType = null;
            if (nPError != null) {
                numValueOf = Integer.valueOf(nPError.getCode());
                msg = nPError.getMsg();
            } else {
                numValueOf = null;
                msg = null;
            }
            InterfaceC741680SwN interfaceC741680SwN = this.C;
            if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                tabType = editPageSlideEffectMobModel.getTabType();
            }
            EditEffectPanelPerfMonitor.LJIILL(editEffectPanelPerfMonitorU0, genericTemplate, jCurrentTimeMillis, numValueOf, msg, tabType, 32);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba A[PHI: r3
      0x00ba: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:30:0x00b6, B:8:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F0(X.InterfaceC741680SwN r15, java.util.ArrayList r16) {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r15.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData r1 = r0.getAiCommonData()
            r0 = 2
            r1.getRecoverData(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r15.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData r0 = r0.getAiImageExpandData()
            com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData r7 = r0.getRecoveryData()
            r4 = 0
            if (r7 == 0) goto Lb5
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = r7.getOriginalData()
            if (r0 == 0) goto Lb5
            java.lang.String r3 = r0.getDraftDirFilePath()
        L25:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = r7.getOriginalData()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.getOriginAbsolutePath()
        L2f:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La6
            if (r7 == 0) goto Lb3
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = r7.getOriginalData()
            if (r0 == 0) goto Lb3
            java.lang.String r2 = r0.getOriginAbsolutePath()
        L41:
            if (r3 == 0) goto La2
            if (r7 == 0) goto La3
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = r7.getOriginalData()
            if (r0 == 0) goto La3
            long r0 = r0.getAlbumId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L53:
            java.lang.String r1 = r0.toString()
            r0 = 24
            com.bytedance.creationkit.domainservice.model.Asset r5 = X.C541840L6t.LIZ(r3, r2, r1, r4, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r14.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.y(r0)
            r5.setIsUploadType(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r4 = r15.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r15.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData r6 = r0.getAiImageExpandData()
            com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration r12 = new com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration
            java.lang.String r1 = r5.getLocalId()
            java.lang.String r0 = "getLocalId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r12.<init>(r1)
            java.lang.String r8 = r7.clipUUID
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r9 = r7.originalData
            com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration r10 = r7.transformDecoration
            com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration r11 = r7.cropDecoration
            com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration r13 = r7.trimDecoration
            com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData r3 = r7.copy(r8, r9, r10, r11, r12, r13)
            int r2 = r6.status
            java.util.ArrayList<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r6.metaInfo
            java.lang.String r0 = r6.imageExpandPath
            com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData r0 = r6.copy(r2, r3, r1, r0)
            r4.setAiImageExpandData(r0)
            r0 = r16
            r0.add(r5)
        La2:
            return
        La3:
            java.lang.String r0 = "0"
            goto L53
        La6:
            if (r7 == 0) goto Lb3
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = r7.getOriginalData()
            if (r0 == 0) goto Lb3
            java.lang.String r2 = r0.getOriginResourcePath()
            goto L41
        Lb3:
            r2 = r4
            goto L41
        Lb5:
            r3 = r4
            if (r7 == 0) goto Lba
            goto L25
        Lba:
            r0 = r4
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.GenericEffectCoreComponent.F0(X.0SwN, java.util.ArrayList):void");
    }

    public final void I0(InterfaceC741680SwN interfaceC741680SwN, ArrayList arrayList) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        String strLJ;
        Asset assetLIZ;
        int i = 0;
        for (Object obj : interfaceC741680SwN.getData().getOriginDataList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) obj;
            ArrayList<NLETrack> arrayListLJJLIIIJL = interfaceC741680SwN.getEditor().LIZ.LJIIIZ().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it2.hasNext()) {
                    NLESegment nLESegmentLJJLIIIJILLIZJL = it2.next().LJJLIIIJILLIZJL();
                    if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null) {
                        NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
                        if (aVFile != null) {
                            strLJ = aVFile.LJ();
                        } else {
                            strLJ = null;
                        }
                        if (Intrinsics.areEqual(infiniClipOriginalData.getDraftDirFilePath(), strLJ) || Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), strLJ)) {
                            if (FileUtils.LIZJ(strLJ) && (assetLIZ = C761040TmV.LIZ(getCreationData(), infiniClipOriginalData, "SlideBarDraftOrFollow")) != null) {
                                assetLIZ.setIsUploadType(CreationReviewerExtKt.y(getCreationData()));
                                arrayList.add(assetLIZ);
                            }
                            i = i2;
                        }
                    }
                }
            }
            i = i2;
        }
        if (C1748690vUu.LIZIZ(this.F)) {
            N0(arrayList);
        }
    }

    public final void O0(InterfaceC741680SwN interfaceC741680SwN, ArrayList arrayList) {
        int i;
        long videoDuration;
        String originResourcePath;
        String string;
        int i2 = 0;
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData())) {
            Asset assetLIZ = null;
            for (Object obj : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) interfaceC741680SwN.getData().getOriginDataList());
                String first = interfaceC732090Sgu.getResourceInfo().getFirst();
                if (infiniClipOriginalData != null) {
                    originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                } else {
                    originResourcePath = null;
                }
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                if (!StringsKt__StringsJVMKt.startsWith(first, CreativeNPInjectParams.LJIIIZ, true)) {
                    if (infiniClipOriginalData == null || (string = Long.valueOf(infiniClipOriginalData.getAlbumId()).toString()) == null) {
                        string = "";
                    }
                    assetLIZ = C541840L6t.LIZ(first, originResourcePath, string, null, 24);
                    assetLIZ.setIsUploadType(CreationReviewerExtKt.y(getCreationData()));
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GenericTemplateRepo bindMaterialId in GenericTemplateComponent, create genericTemplateMaterials: originPath = ");
                    sb.append(originResourcePath);
                    sb.append(" localId:");
                    sb.append(assetLIZ.getLocalId());
                    ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                    String localId = assetLIZ.getLocalId();
                    Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.d);
                    sb2.append("_handleLivePhotoCompileLivePhoto");
                    interfaceC732090Sgu.LJIJI(localId, StringBuilderCache.release(sb2));
                }
                i2 = i3;
            }
            if (assetLIZ != null) {
                arrayList.add(assetLIZ);
                return;
            }
            return;
        }
        Iterator<InterfaceC732090Sgu> it = interfaceC741680SwN.getEditor().LJIIJ().LLJ().iterator();
        int i4 = 0;
        while (true) {
            i = -1;
            if (it.hasNext()) {
                if (it.next().getResourceInfo().getSecond().intValue() == 1) {
                    break;
                } else {
                    i4++;
                }
            } else {
                i4 = -1;
                break;
            }
        }
        InterfaceC732090Sgu interfaceC732090Sgu2 = interfaceC741680SwN.getEditor().LJIIJ().LLJ().get(i4);
        if (!C760580Tll.LJIIIIZZ(interfaceC741680SwN)) {
            InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
            if (livePhotoData != null) {
                videoDuration = livePhotoData.getVideoDuration();
            } else {
                videoDuration = 0;
            }
            if (videoDuration > ABManager.getInstance().getIntValue(true, "tools_single_live_photo_template_support_mix_duration", 31744, 0)) {
                Iterator<InterfaceC732090Sgu> it2 = interfaceC741680SwN.getEditor().LJIIJ().LLJ().iterator();
                int i5 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (it2.next().getResourceInfo().getSecond().intValue() == 3) {
                        i = i5;
                        break;
                    }
                    i5++;
                }
                interfaceC732090Sgu2 = interfaceC741680SwN.getEditor().LJIIJ().LLJ().get(i);
                i4 = i;
            }
        }
        s0(arrayList, interfaceC732090Sgu2, i4, interfaceC741680SwN);
    }

    @Override // X.C0U80
    public final void gf(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Object next;
        C0SM6 c0sm6;
        long j;
        C723090SHw musicInfo;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LIZJ.LIZJ, C0U6W.LIZIZ)) {
            t9(false);
            Object obj = null;
            V0(null);
            if (config.LIZ == null) {
                U0(arrayList);
                Q0();
                boolean zIsTemplateTypeOfGeneric = GenericTemplateExtKt.isTemplateTypeOfGeneric(config.LIZIZ);
                C0U6X c0u6x = this.K;
                if (c0u6x != null) {
                    c0u6x.LIZ(null);
                }
                if (config.LIZJ.LJ != SwitchFrom.LIVE_PHOTO_CHANGE_TYPE) {
                    InterfaceC771110U6o interfaceC771110U6o = (InterfaceC771110U6o) this.o.getValue(this, Q[8]);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.d);
                    sb.append(" remove template success");
                    interfaceC771110U6o.hI(StringBuilderCache.release(sb), true);
                }
                C680160QfL c680160QfL = this.q;
                KProperty<?>[] kPropertyArr = Q;
                InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) c680160QfL.getValue(this, kPropertyArr[10]);
                if (interfaceC761440Tn9 != null) {
                    interfaceC761440Tn9.VU0(true, z0().r5(), new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("特效")));
                }
                C0SH7 c0sh7B0 = B0();
                if (c0sh7B0 != null) {
                    c0sh7B0.X3();
                }
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA0 = A0();
                if (infiniMusicPanelComponentApiA0 != null) {
                    infiniMusicPanelComponentApiA0.XQ0();
                }
                if (InfiniPackDataReviewerExtKt.LJJLIIIIJ(z0().r5().getData()) && zIsTemplateTypeOfGeneric) {
                    C0SH7 c0sh7B02 = B0();
                    if (c0sh7B02 != null && c0sh7B02.b00() && (musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo()) != null && (infiniMusicPlayInfo = musicInfo.LIZJ) != null) {
                        j = infiniMusicPlayInfo.LIZIZ;
                    } else {
                        j = 5000;
                    }
                    ((EditStickerAdaptApi) this.n.getValue(this, kPropertyArr[7])).jy().getEditor().LJIILL().LIZLLL(Math.min(j, 30000), z0().r5().getData().getUuid(), false);
                }
                if (CreationReviewerExtKt.h(getCreationData()) && getCreationData().getEditorData().getAudioData().getMusic() == null && (c0sm6 = (C0SM6) findReadyComponent(this, C0SM6.class)) != null) {
                    c0sm6.sh(false);
                }
                InterfaceC741680SwN interfaceC741680SwNR5 = this.C;
                if (interfaceC741680SwNR5 == null) {
                    interfaceC741680SwNR5 = z0().r5();
                }
                if (C760580Tll.LJI(interfaceC741680SwNR5) && !InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwNR5.getData())) {
                    Iterator<T> it = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
                    Iterator<T> it2 = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((InterfaceC732090Sgu) next2).getResourceInfo().getSecond().intValue() == 3) {
                            obj = next2;
                            break;
                        }
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) obj;
                    NLELivePhotoType nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                    if (interfaceC732090Sgu != null) {
                        interfaceC732090Sgu.LJJIII(nLELivePhotoType, "");
                    }
                    if (interfaceC732090Sgu2 != null) {
                        interfaceC732090Sgu2.LJJIII(nLELivePhotoType, "");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0U80
    public final void v4(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA0;
        CKGenericTemplateModel genericTemplateModel;
        Observable<AVMusic> observableQp0;
        AVMusic aVMusicLIZ;
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA02;
        MutableLiveData mutableLiveDataBF0;
        C694510R5y c694510R5yJm;
        long j;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        MutableLiveData mutableLiveDataDg02;
        InfiniEditEffectData editPageEffectData;
        DynamicTemplateInfo dynamicTemplateInfo;
        AVMusic dynamicTemplateMusic;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LIZLLL.LIZJ, C0U6W.LIZIZ)) {
            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                ToolsLogUtil.e(C1098190eZi.LIZIZ, "applyGenericTemplate onSuccess but current lifecycle is DESTROYED");
                return;
            }
            V0(config.LIZJ);
            if (ExtensionKt.LIZIZ(config.LIZJ.getGenericTemplateModel()) && (editPageEffectData = z0().r5().getData().getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null && (dynamicTemplateMusic = dynamicTemplateInfo.getDynamicTemplateMusic()) != null) {
                C428640Gkd c428640Gkd = C428640Gkd.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestMusicBeatsInfo apply success it: ");
                sb.append(dynamicTemplateMusic);
                C1G59.LIZJ(c428640Gkd, StringBuilderCache.release(sb));
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA03 = A0();
                if (infiniMusicPanelComponentApiA03 != null) {
                    infiniMusicPanelComponentApiA03.xV(dynamicTemplateMusic, C0GYI.LIZ, null);
                }
            }
            C680160QfL c680160QfL = this.j;
            KProperty<?>[] kPropertyArr = Q;
            C0GNE c0gne = (C0GNE) c680160QfL.getValue(this, kPropertyArr[3]);
            if (c0gne != null) {
                InterfaceC741680SwN interfaceC741680SwN = config.LIZLLL.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add template success ");
                sb2.append(config.LIZLLL.LIZJ.getName());
                c0gne.UR(interfaceC741680SwN, StringBuilderCache.release(sb2));
            }
            z0().r5().getEditor().LJI().h5();
            C0SH7 c0sh7B0 = B0();
            if (c0sh7B0 != null) {
                c0sh7B0.X3();
            }
            U0(arrayList);
            if (GenericTemplateExtKt.isTemplateTypeOfGeneric(config.LIZJ)) {
                if (CreateEnableGenericTemplatePinch.LIZ() && CreateEnableGenericTemplatePinchMob.LIZ()) {
                    z0().r5().getData().getEditedData().setTransformed(false);
                }
                this.y = z0().r5().getEditor().LJI().m5();
                InterfaceC771550U8g interfaceC771550U8g = (InterfaceC771550U8g) this.k.getValue(this, kPropertyArr[4]);
                if (interfaceC771550U8g != null) {
                    interfaceC771550U8g.Tf1("slide_slip");
                }
                C0SH7 c0sh7B02 = B0();
                if ((c0sh7B02 != null && (mutableLiveDataDg02 = c0sh7B02.dg0()) != null && mutableLiveDataDg02.getValue() != 0) || (((infiniMusicPanelComponentApiA0 = A0()) != null && (c694510R5yJm = infiniMusicPanelComponentApiA0.jm()) != null && c694510R5yJm.LIZLLL() != 0) || (EnableEditKitAudio.LIZ() && (infiniMusicPanelComponentApiA02 = A0()) != null && (mutableLiveDataBF0 = infiniMusicPanelComponentApiA02.bF0()) != null && mutableLiveDataBF0.getValue() != 0))) {
                    CKGenericTemplateModel genericTemplateModel2 = config.LIZJ.getGenericTemplateModel();
                    if (EnableGenericTemplateImageToVideoMusic.LIZ() && genericTemplateModel2 != null && C0U83.LJ(genericTemplateModel2)) {
                        InterfaceC741680SwN interfaceC741680SwN2 = config.LIZLLL.LIZIZ;
                        C0SH7 c0sh7B03 = B0();
                        if (c0sh7B03 != null && (mutableLiveDataDg0 = c0sh7B03.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (infiniMusicPlayInfo = c723090SHw.LIZJ) != null) {
                            j = infiniMusicPlayInfo.LIZIZ;
                        } else {
                            j = 5000;
                        }
                        GenericTemplateMusicApplier.LIZ(interfaceC741680SwN2, genericTemplateModel2, j);
                    } else if (!TemplateFollowupInheritMusic.LIZ() || !CreationReviewerExtKt.u(getCreationData())) {
                        if (A0() != null) {
                            GenericTemplateMusicApplier.LJ(A0(), config.LIZJ.getGenericTemplateModel());
                        } else {
                            C0SH7 c0sh7B04 = B0();
                            if (c0sh7B04 != null) {
                                c0sh7B04.Rq0(null, true);
                            }
                        }
                    }
                } else {
                    if (EnableGenericTemplateImageToVideoMusic.LIZ() && (genericTemplateModel = config.LIZJ.getGenericTemplateModel()) != null && C0U83.LJ(genericTemplateModel)) {
                        CKGenericTemplateModel genericTemplateModel3 = config.LIZJ.getGenericTemplateModel();
                        if (genericTemplateModel3 != null && (aVMusicLIZ = C1895730zK4.LIZ(genericTemplateModel3)) != null) {
                            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA04 = A0();
                            if (infiniMusicPanelComponentApiA04 != null) {
                                infiniMusicPanelComponentApiA04.xV(aVMusicLIZ, C0GYI.LIZ, null);
                            }
                        } else {
                            InfiniMusicPreloadApi infiniMusicPreloadApi = (InfiniMusicPreloadApi) this.w.getValue(this, kPropertyArr[16]);
                            if (infiniMusicPreloadApi != null && (observableQp0 = infiniMusicPreloadApi.Qp0("AUTO_LOAD_FIRST", null)) != null) {
                                observableQp0.subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, config, 211), 58));
                            }
                        }
                    }
                    if (((Boolean) FixSlideSlipApplyTemplateResume.LIZ.getValue()).booleanValue()) {
                        z0().mj(C1373170ljE.LIZIZ);
                    }
                    z0().dC(0L, "generic template apply", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS849S0100000_18(this, 565));
                }
                GenericTemplateMusicApplier.LJI(A0(), this.y, t0(), getCreationData());
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiA05 = A0();
                if (infiniMusicPanelComponentApiA05 != null) {
                    infiniMusicPanelComponentApiA05.XQ0();
                }
                P0();
                return;
            }
            InterfaceC731390Sfm interfaceC731390Sfm = (InterfaceC731390Sfm) this.f13313m.getValue(this, kPropertyArr[6]);
            if (interfaceC731390Sfm == null || !interfaceC731390Sfm.Ex0() || z0().isPlaying()) {
                return;
            }
            z0().rW(C2402041Itr.LIZIZ);
        }
    }

    public GenericEffectCoreComponent(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = lifecycleOwner;
        this.b = diContainer;
        this.c = this;
        this.d = "GenericEffectCoreComponent";
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.f13313m = C680170QfM.LIZIZ(diContainer, InterfaceC731390Sfm.class);
        this.n = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC771110U6o.class);
        this.p = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.r = C680170QfM.LIZIZ(diContainer, C0SGT.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0SMM.class);
        this.u = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        C680170QfM.LIZIZ(diContainer, PixTemplateApi.class);
        this.w = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.x = new C732100Sgv(new GenericEffectCoreComponent$trackChangeSynchronizer$1(this));
        this.y = 1.0f;
        this.z = 1.0f;
        this.A = new ArrayList();
        this.B = true;
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(580));
        this.F = new ArrayList();
        this.G = new ArrayList<>();
        this.H = new Object();
        this.f13311J = C680170QfM.LIZIZ(diContainer, C0U7G.class);
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 566));
        this.f13312O = new AObjectS287S0100000_17(this, 90);
        this.P = new AObjectS287S0100000_17(this, 91);
    }

    @Override // X.C0U80
    public final void hn0(Effect effect, Effect effect2, C0U8N c0u8n, SwitchFrom from) {
        String name;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchGenericTemplate: ");
        String name2 = null;
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(' ');
        if (effect2 != null) {
            name2 = effect2.getName();
        }
        sb.append(name2);
        StringBuilderCache.release(sb);
        if (this.b.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.b, C0U7G.class, new ALambdaS30S0500000_18(this, c0u8n, effect, effect2, from, 3));
        }
    }

    public final void s0(ArrayList<Asset> arrayList, InterfaceC732090Sgu interfaceC732090Sgu, int i, InterfaceC741680SwN interfaceC741680SwN) {
        Asset assetLIZ;
        String first = interfaceC732090Sgu.getResourceInfo().getFirst();
        boolean zLIZJ = FileUtils.LIZJ(first);
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindMaterial path: ");
        sb.append(first);
        sb.append(" exist:");
        sb.append(zLIZJ);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        if (!StringsKt__StringsJVMKt.startsWith(first, CreativeNPInjectParams.LJIIIZ, true) && zLIZJ && (assetLIZ = C761040TmV.LIZ(getCreationData(), (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(interfaceC741680SwN.getData().getOriginDataList(), i), "bindMaterial")) != null) {
            String localId = assetLIZ.getLocalId();
            Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.d);
            sb2.append("_bindMaterial");
            interfaceC732090Sgu.LJIJI(localId, StringBuilderCache.release(sb2));
            arrayList.add(assetLIZ);
        }
    }

    public static final boolean T0(GenericEffectCoreComponent genericEffectCoreComponent, GenericTemplate genericTemplate, GenericTemplate genericTemplate2, boolean z) {
        boolean z2;
        String template_id;
        String template_id2;
        String str;
        TaskStatus task;
        TaskStatus task2;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        InterfaceC741680SwN interfaceC741680SwN = genericEffectCoreComponent.C;
        boolean z3 = true;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.isApplied()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean boolValueOf = null;
        if (genericTemplate != null && (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel2.getTemplate_id();
        } else {
            template_id = null;
        }
        if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
            template_id2 = genericTemplateModel.getTemplate_id();
        } else {
            template_id2 = null;
        }
        if (z) {
            str = template_id;
        } else {
            str = template_id2;
        }
        if (!StringExtKt.isNotNullOrEmpty(str) || (Intrinsics.areEqual(template_id, template_id2) && z2 && (genericTemplate2 == null || (task2 = genericTemplate2.getTask()) == null || !task2.needRefresh()))) {
            z3 = false;
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyGenericTemplate check=");
        sb.append(z3);
        sb.append(", isCheckRemove=");
        sb.append(z);
        sb.append(", needRefresh=");
        if (genericTemplate2 != null && (task = genericTemplate2.getTask()) != null) {
            boolValueOf = Boolean.valueOf(task.needRefresh());
        }
        sb.append(boolValueOf);
        sb.append(",curGenericTemplateId=");
        sb.append(template_id);
        sb.append(",applyGenericTemplateId=");
        sb.append(template_id2);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        return z3;
    }

    @Override // X.C0U80
    public final int j61(VEEffectFilterParam vEEffectFilterParam, Effect effect, String currentEffectUUIDInNle, C0U8N c0u8n) {
        String effectId;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        String effectId2;
        String effectId3;
        String effectId4;
        Intrinsics.checkNotNullParameter(currentEffectUUIDInNle, "currentEffectUUIDInNle");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[switchEffect] currentEffect：");
        String effectId5 = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        InterfaceC741680SwN interfaceC741680SwNR5 = z0().r5();
        if (interfaceC741680SwNR5 != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            String str = "remove effect";
            if (vEEffectFilterParam == null) {
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{currentEffectUUIDInNle});
                if (c0u8n != null) {
                    c0u8n.LIZ(null);
                    c0u8n.LIZIZ("");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("infini - VEEffectFilterParam Null,remove ");
                sb2.append(currentEffectUUIDInNle);
                sb2.append(" effect, stop add effect");
                C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb2)));
                C0GNE c0gne = (C0GNE) this.j.getValue(this, Q[3]);
                if (c0gne != null) {
                    c0gne.UR(interfaceC741680SwNR5, "remove effect");
                }
                ToolsLogUtil.i(c1098190eZi, "[switchEffect] param is null clear effect");
                InfiniSaveDraftApi infiniSaveDraftApiD0 = D0();
                if (infiniSaveDraftApiD0 != null) {
                    infiniSaveDraftApiD0.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.EFFECT, "clear_effect", new ALambdaS849S0100000_18(this, 567), null, C425660Gfp.LIZ(getCreationData()));
                    return -1;
                }
                return -1;
            }
            C712070Rpi c712070Rpi = new C712070Rpi();
            c712070Rpi.LIZJ = 0L;
            c712070Rpi.LIZLLL = -2L;
            c712070Rpi.LJ = vEEffectFilterParam.effectPath;
            c712070Rpi.LJFF = vEEffectFilterParam.stickerTag;
            c712070Rpi.LJI = String.valueOf(vEEffectFilterParam.longStickerId);
            if (((Boolean) FixEffectLevelBug.LIZ.getValue()).booleanValue()) {
                c712070Rpi.LJIJI = true;
            }
            String str2 = vEEffectFilterParam.effectPath;
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[switchEffect] start apply template id: ");
                if (effect != null) {
                    effectId4 = effect.getEffectId();
                } else {
                    effectId4 = null;
                }
                sb3.append(effectId4);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb3));
                EditSlideGenericPerfMonitor.LJIILJJIL(effect, System.currentTimeMillis());
                u0().LJJIIJ(effect, System.currentTimeMillis());
                if (currentEffectUUIDInNle.length() == 0) {
                    c712070Rpi.LJIIJJI = Boolean.FALSE;
                    if (FixNewSegmentSwitchEffectBug.LIZ()) {
                        c712070Rpi.LJIJI = true;
                    }
                    if (c0u8n != null) {
                        c0u8n.LIZIZ(iNLEEffectEditorRuntimeLJI.b5(c712070Rpi));
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("infini - pre currentEffectUUIDInNle is null, start add effect, new effect UUID in nle :  ");
                    sb4.append(currentEffectUUIDInNle);
                    C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb4)));
                    str = "add effect";
                } else {
                    if (FixNewSegmentSwitchEffectBug.LIZ()) {
                        iNLEEffectEditorRuntimeLJI.y5(currentEffectUUIDInNle);
                        c712070Rpi.LJIIJJI = Boolean.FALSE;
                        c712070Rpi.LJIJI = true;
                        if (c0u8n != null) {
                            c0u8n.LIZIZ(iNLEEffectEditorRuntimeLJI.b5(c712070Rpi));
                        }
                    } else {
                        c712070Rpi.LIZIZ = currentEffectUUIDInNle;
                        iNLEEffectEditorRuntimeLJI.G5(c712070Rpi);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("infini - pre currentEffectUUIDInNle is not null , start update effect, pre effect UUID is : ");
                    sb5.append(currentEffectUUIDInNle);
                    sb5.append(" , new effect UUID in nle :  ");
                    sb5.append(currentEffectUUIDInNle);
                    C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb5)));
                    str = "update effect";
                }
                EditSlideGenericPerfMonitor.LJIILIIL(effect, System.currentTimeMillis());
                u0().LJJIII(effect, System.currentTimeMillis());
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[switchEffect] end apply template id: ");
                if (effect != null) {
                    effectId5 = effect.getEffectId();
                }
                sb6.append(effectId5);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb6));
            } else {
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{currentEffectUUIDInNle});
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[switchEffect] start remove param.effectPath: ");
                sb7.append(vEEffectFilterParam.effectPath);
                sb7.append(" template id: ");
                if (effect != null) {
                    effectId2 = effect.getEffectId();
                } else {
                    effectId2 = null;
                }
                sb7.append(effectId2);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb7));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (effect != null) {
                    effectId3 = effect.getEffectId();
                } else {
                    effectId3 = null;
                }
                EditSlideGenericPerfMonitor.LJIIZILJ(effect, jCurrentTimeMillis, effectId3, null);
                if (c0u8n != null) {
                    c0u8n.LIZ(null);
                    c0u8n.LIZIZ("");
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("infini - param.effectPath.isNullOrEmpty() ,remove ");
                sb8.append(currentEffectUUIDInNle);
                sb8.append(" effect, stop add effect");
                C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb8)));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("[switchEffect] end remove template id: ");
                if (effect != null) {
                    effectId5 = effect.getEffectId();
                }
                sb9.append(effectId5);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb9));
            }
            C0GNE c0gne2 = (C0GNE) this.j.getValue(this, Q[3]);
            if (c0gne2 != null) {
                c0gne2.UR(interfaceC741680SwNR5, str);
            }
            InfiniSaveDraftApi infiniSaveDraftApiD02 = D0();
            if (infiniSaveDraftApiD02 != null) {
                infiniSaveDraftApiD02.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.EFFECT, "switch_effect", new ALambdaS849S0100000_18(this, 568), null, C425660Gfp.LIZ(getCreationData()));
            }
        }
        return 0;
    }
}
