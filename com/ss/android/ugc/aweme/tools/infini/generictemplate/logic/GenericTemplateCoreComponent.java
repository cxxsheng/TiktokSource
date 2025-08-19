package com.ss.android.ugc.aweme.tools.infini.generictemplate.logic;

import X.AbstractC770990U6c;
import X.C098S;
import X.C0GNE;
import X.C0GYI;
import X.C0L4K;
import X.C0SGT;
import X.C0SH7;
import X.C0SMM;
import X.C0U6I;
import X.C0U6P;
import X.C0U6Q;
import X.C0U7G;
import X.C0U7K;
import X.C0U83;
import X.C0UC9;
import X.C0UCP;
import X.C0UCU;
import X.C1028960cm3;
import X.C1098190eZi;
import X.C181100g2;
import X.C1876170yoW;
import X.C1876220yob;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C425170Gf2;
import X.C428640Gkd;
import X.C501510Jes;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C732100Sgv;
import X.C771020U6f;
import X.C771050U6i;
import X.C771060U6j;
import X.C771070U6k;
import X.C771410U7s;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC771000U6d;
import X.InterfaceC771100U6n;
import X.InterfaceC771270U7e;
import X.InterfaceC771450U7w;
import X.InterfaceC771550U8g;
import X.InterfaceC771640U8p;
import X.InterfaceC771650U8q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateImageToVideoMusic;
import com.ss.android.ugc.aweme.property.PublishCoverDefaultConfig;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.GeneralPostThemeData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAlbumAutoFilmData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableFixAutoFilmMusicStatus;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.HideMusicBeatFrom;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS137S0400000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class GenericTemplateCoreComponent extends LogicComponent<InterfaceC771270U7e> implements InterfaceC771270U7e, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public CKGenericTemplateModel b;
    public CKGenericTemplateModel c;
    public final C732100Sgv d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public InfiniMusicPanelComponentApi j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13357m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final CreationData p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13358t;
    public final String u;
    public float v;
    public float w;
    public InterfaceC771000U6d x;
    public final C680160QfL y;
    public final Lazy z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC771270U7e
    public final CKGenericTemplateModel O91() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC771270U7e
    public final NPApplyTarget xQ() {
        return I0();
    }

    public final C0U7G A0() {
        return (C0U7G) this.y.getValue(this, A[15]);
    }

    public final C0UC9 B0() {
        return (C0UC9) this.n.getValue(this, A[10]);
    }

    public final InfiniWindowsPreviewApi D0() {
        return (InfiniWindowsPreviewApi) this.k.getValue(this, A[5]);
    }

    public final C0SH7 F0() {
        return (C0SH7) this.e.getValue(this, A[0]);
    }

    public final InterfaceC725620SRp z0() {
        return (InterfaceC725620SRp) this.f.getValue(this, A[1]);
    }

    public final NPApplyTarget I0() {
        return new NPApplyTarget(D0().r5().getEditor().LIZ.LJIIIZ());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((LinkedHashMap) TemplateMob.LIZ).clear();
        TemplateMob.LIZIZ = "";
        TemplateMob.LIZJ = "";
        TemplateMob.LJFF = 0L;
        TemplateMob.LJI = 0L;
        TemplateMob.LJ = true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!EditorPerfOptSwitch.LIZ().getSliceSlipBottomStickerLoadMusicPanelOpt()) {
            C501510Jes.LIZ(100L, new ALambdaS848S0100000_17(this, 587));
        }
    }

    public final InfiniMusicPanelComponentApi E0() {
        if (this.j == null && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.j = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        }
        return this.j;
    }

    public final AbstractC770990U6c x0() {
        if (!CreationReviewerExtKt.LIZIZ(this.p) && !CreationReviewerExtKt.LLLILZJ(this.p)) {
            if (((Boolean) this.f13358t.getValue()).booleanValue()) {
                return C771060U6j.LIZIZ;
            }
            return C771050U6i.LIZIZ;
        }
        return C771020U6f.LIZIZ;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean z;
        Object next;
        C0L4K c0l4k;
        InterfaceC725620SRp interfaceC725620SRpZ0;
        MutableLiveData mutableLiveDataVG;
        super.onCreate();
        if (this.p.getPixelPlasticModel() != null || this.p.getAlbumAutoFilmData() != null) {
            if (this.p.getAlbumAutoFilmData() != null) {
                z = true;
            } else {
                z = false;
            }
            if (!TemplateMob.LJ) {
                if (z) {
                    TemplateMob.LIZJ = "AlbumAutoFilm";
                } else {
                    TemplateMob.LIZJ = "TemplateFollow";
                }
                try {
                    List list = (List) ((LinkedHashMap) TemplateMob.LIZ).get(TemplateMob.LIZIZ);
                    Unit unit = null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                        if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("jump_edit_page")) != null) {
                            c0l4k.LJ = 0;
                            c0l4k.LIZLLL = System.currentTimeMillis();
                            unit = Unit.INSTANCE;
                        }
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endJumpEditPage", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            TemplateMob.LJIJJ();
        }
        D0().Yh().observe(this, new C1028960cm3(new ALambdaS902S0100000_18(this, 638)));
        if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS902S0100000_18(this, 636));
        }
        if (EnableEditKitAudio.LIZ() && (interfaceC725620SRpZ0 = z0()) != null && (mutableLiveDataVG = interfaceC725620SRpZ0.vG()) != null) {
            mutableLiveDataVG.observe(this, new C1028960cm3(new ALambdaS901S0100000_17(this, 469)));
        }
        C0U7G c0u7gA0 = A0();
        if (c0u7gA0 != null) {
            c0u7gA0.l3(CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC771450U7w() { // from class: X.0U6a
                public final C771030U6g LIZ = C771030U6g.LJ;

                @Override // X.InterfaceC771450U7w
                public final AbstractC771170U6u getScene() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC771450U7w, X.C0U79
                public final void LIZ(C771410U7s config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                }

                @Override // X.InterfaceC771450U7w
                public final boolean LJI(C0U6I config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    return this.LIZIZ.t0(config);
                }

                @Override // X.InterfaceC771450U7w, X.C0U79
                public final void LIZIZ(C771070U6k config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    C771150U6s.LIZ(this, "beforeRemove", config.LIZJ.LIZJ, this.LIZ.LIZ);
                    this.LIZIZ.ff(config);
                }

                @Override // X.InterfaceC771450U7w, X.C0U79
                public final void LIZLLL(C771410U7s config, TaskStatus taskStatus) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
                    InterfaceC771000U6d interfaceC771000U6d = this.LIZIZ.x;
                    if (interfaceC771000U6d != null) {
                        interfaceC771000U6d.LIZIZ(config.LIZJ, taskStatus);
                    }
                }

                @Override // X.InterfaceC771450U7w, X.C0U79
                public final void LJ(C771410U7s config, NPError nPError) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    this.LIZIZ.Vh(config, nPError);
                    InterfaceC771000U6d interfaceC771000U6d = this.LIZIZ.x;
                    if (interfaceC771000U6d != null) {
                        interfaceC771000U6d.LJ("apply fail", config.LIZJ);
                    }
                }

                @Override // X.InterfaceC771450U7w, X.C0U79
                public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, this.LIZ.LIZ);
                    this.LIZIZ.gf(config, arrayList);
                }

                @Override // X.InterfaceC771450U7w, X.C0U79
                public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, this.LIZ.LIZ);
                    this.LIZIZ.v4(config, arrayList);
                    InterfaceC771000U6d interfaceC771000U6d = this.LIZIZ.x;
                    if (interfaceC771000U6d != null) {
                        interfaceC771000U6d.LIZ(config.LIZJ);
                    }
                }
            }));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "filterRestoreApi", "getFilterRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "adjustmentRestoreApi", "getAdjustmentRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "genericTemplateApi", "getGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "pixTemplateApi", "getPixTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/pixel/PixTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "infiniDataBindingApi", "getInfiniDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(GenericTemplateCoreComponent.class, "cKTemplateApplyApi", "getCKTemplateApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/component/ICKTemplateApplyApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    @Override // X.InterfaceC771270U7e
    public final void Jp0(CKGenericTemplateModel cKGenericTemplateModel) {
        this.c = cKGenericTemplateModel;
    }

    @Override // X.InterfaceC771270U7e
    public final void Jc0(CKGenericTemplateModel genericTemplate) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        this.b = genericTemplate;
    }

    @Override // X.InterfaceC771270U7e
    public final void Vh1(InterfaceC771100U6n callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((List) this.s.getValue()).add(callback);
    }

    @Override // X.InterfaceC771270U7e
    public final void ff(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (t0(config.LIZJ)) {
            GenericTemplateMusicApplier.LIZIZ(E0(), z0());
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void FL0(Function3<? super String, ? super Long, ? super Long, Unit> durationCallBack) {
        MutableLiveData<CKGenericTemplateModel> mutableLiveDataQI;
        Intrinsics.checkNotNullParameter(durationCallBack, "durationCallBack");
        this.c = null;
        C0U7G c0u7gA0 = A0();
        if (c0u7gA0 != null && (mutableLiveDataQI = c0u7gA0.qI()) != null) {
            mutableLiveDataQI.postValue(null);
        }
        CKGenericTemplateModel cKGenericTemplateModel = this.b;
        if (cKGenericTemplateModel != null) {
            C620802Nn.LIZ(new ALambdaS543S0200000_18(this, cKGenericTemplateModel, 62));
        }
        this.b = null;
    }

    public final boolean t0(C0U6I c0u6i) {
        if (!Intrinsics.areEqual(c0u6i.LIZJ, C771050U6i.LIZIZ) && !Intrinsics.areEqual(c0u6i.LIZJ, C771060U6j.LIZIZ) && !Intrinsics.areEqual(c0u6i.LIZJ, C771020U6f.LIZIZ)) {
            return false;
        }
        return true;
    }

    public final void O0(ArrayList<TrackChangeInfo> arrayList) {
        C0SMM c0smm;
        this.d.LIZ(D0().r5(), arrayList);
        if (!this.p.getEditorData().getAdjustmentData().getSlotToTrack() && (c0smm = (C0SMM) this.h.getValue(this, A[3])) != null) {
            c0smm.vY(D0().r5(), "generic_template", DataBindingBizType.TYPE_ADJUSTMENT);
        }
    }

    public GenericTemplateCoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.d = new C732100Sgv(new GenericTemplateCoreComponent$trackChangeSynchronizer$1(this));
        this.e = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SMM.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0SGT.class);
        this.k = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC771640U8p.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC771650U8q.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.f13357m = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0UC9.class);
        C680170QfM.LIZIZ(diContainer, PixTemplateApi.class);
        C680170QfM.LIZIZ(diContainer, C0SMM.class);
        C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.o = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.p = (CreationData) diContainer.LJII(null, CreationData.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 655));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 656));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(621));
        this.f13358t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 654));
        this.u = "GenericTemplateCoreComponent";
        this.v = 1.0f;
        this.w = 1.0f;
        this.y = C680170QfM.LIZIZ(diContainer, C0U7G.class);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 657));
    }

    public final void P0(GenericTemplate genericTemplate) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        String template_id;
        String title;
        Long lValueOf;
        Boolean boolValueOf;
        boolean z;
        CKGenericTemplateModel genericTemplateModel;
        Object obj;
        String str;
        String req_id;
        boolean zZM;
        int index;
        String fromMvSource;
        String fromMvSource2;
        String loki_id;
        CKGenericTemplateModel genericTemplateModel2;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        CKGenericTemplateModel genericTemplateModel5;
        Map<String, Object> business_data;
        CKGenericTemplateModel genericTemplateModel6;
        CKGenericTemplateModel genericTemplateModel7;
        CKGenericTemplateModel genericTemplateModel8;
        CKGenericTemplateModel genericTemplateModel9;
        InfiniEditEffectData editPageEffectData = D0().r5().getData().getEditPageEffectData();
        Float fLIZ = null;
        if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
            if (genericTemplate != null && (genericTemplateModel9 = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel9.getTemplate_id();
            } else {
                template_id = null;
            }
            slideGenericTemplateModel.setTemplateId(template_id);
            if (genericTemplate != null && (genericTemplateModel8 = genericTemplate.getGenericTemplateModel()) != null) {
                title = genericTemplateModel8.getTitle();
            } else {
                title = null;
            }
            slideGenericTemplateModel.setTemplateName(title);
            if (genericTemplate != null && (genericTemplateModel7 = genericTemplate.getGenericTemplateModel()) != null) {
                lValueOf = Long.valueOf(genericTemplateModel7.getType());
            } else {
                lValueOf = null;
            }
            slideGenericTemplateModel.setType(lValueOf);
            if (genericTemplate != null && (genericTemplateModel6 = genericTemplate.getGenericTemplateModel()) != null) {
                boolValueOf = Boolean.valueOf(ExtensionKt.LIZIZ(genericTemplateModel6));
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                slideGenericTemplateModel.setTemplateSubType(GenericTemplateSubType.MusicBeat);
            } else {
                slideGenericTemplateModel.setTemplateSubType(GenericTemplateSubType.Normal);
            }
            if (genericTemplate != null) {
                z = true;
            } else {
                z = false;
            }
            slideGenericTemplateModel.setUseGenericTemplate(z);
            if (genericTemplate != null) {
                genericTemplateModel = genericTemplate.getGenericTemplateModel();
            } else {
                genericTemplateModel = null;
            }
            slideGenericTemplateModel.setGenericTemplateStr(GsonUtil.toJson(genericTemplateModel));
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
            slideGenericTemplateModel.setMusicId(str);
            if (genericTemplate != null && (genericTemplateModel4 = genericTemplate.getGenericTemplateModel()) != null) {
                req_id = genericTemplateModel4.getReq_id();
            } else {
                req_id = null;
            }
            slideGenericTemplateModel.setRequestId(req_id);
            C0U7K c0u7k = (C0U7K) this.f13357m.getValue(this, A[9]);
            if (c0u7k != null) {
                zZM = c0u7k.zM();
            } else {
                zZM = false;
            }
            slideGenericTemplateModel.setConvertToClips(zZM);
            if (slideGenericTemplateModel.isInsertMV()) {
                index = GenericTemplateScene.Follow.getIndex();
            } else {
                index = GenericTemplateScene.MultiToOne.getIndex();
            }
            slideGenericTemplateModel.setScene(index);
            if (StringExtKt.isNotNullOrEmpty(CreationReviewerExtKt.LJJJJJ(this.p, null))) {
                slideGenericTemplateModel.setMvSource(CreationReviewerExtKt.LJJJJJ(this.p, null));
                MvMobModel mvMobModel = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel != null) {
                    mvMobModel.setMvSource(CreationReviewerExtKt.LJJJJJ(this.p, null));
                }
            } else if (slideGenericTemplateModel.isInsertMV()) {
                MvMobModel mvMobModel2 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel2 != null) {
                    fromMvSource = mvMobModel2.getFromMvSource();
                } else {
                    fromMvSource = null;
                }
                slideGenericTemplateModel.setMvSource(fromMvSource);
                MvMobModel mvMobModel3 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel3 != null) {
                    MvMobModel mvMobModel4 = slideGenericTemplateModel.getMvMobModel();
                    if (mvMobModel4 != null) {
                        fromMvSource2 = mvMobModel4.getFromMvSource();
                    } else {
                        fromMvSource2 = null;
                    }
                    mvMobModel3.setMvSource(fromMvSource2);
                }
            } else if (CreationReviewerExtKt.L(this.p)) {
                slideGenericTemplateModel.setMvSource("edit_ai_video_upload");
                MvMobModel mvMobModel5 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel5 != null) {
                    mvMobModel5.setMvSource("edit_ai_video_upload");
                }
            } else {
                slideGenericTemplateModel.setMvSource("edit_ai_upload");
                MvMobModel mvMobModel6 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel6 != null) {
                    mvMobModel6.setMvSource("edit_ai_upload");
                }
            }
            MvMobModel mvMobModel7 = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel7 != null) {
                if (genericTemplate != null) {
                    genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
                } else {
                    genericTemplateModel3 = null;
                }
                mvMobModel7.setTemplateSubType(C0U83.LJIIIIZZ(genericTemplateModel3));
            }
            slideGenericTemplateModel.setApplied(true);
            if (genericTemplate != null && (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) != null) {
                loki_id = genericTemplateModel2.getLoki_id();
            } else {
                loki_id = null;
            }
            slideGenericTemplateModel.setTemplateLokiId(loki_id);
            InfiniAlbumAutoFilmData albumAutoFilmData = this.p.getAlbumAutoFilmData();
            if (albumAutoFilmData != null) {
                albumAutoFilmData.setApplyTemplateIng(false);
            }
            GeneralPostThemeData generalPostThemeData = this.p.getGeneralPostThemeData();
            if (generalPostThemeData != null) {
                generalPostThemeData.setApplyTemplateIng(false);
            }
        }
        float fLIZ2 = PublishCoverDefaultConfig.LIZ();
        float fLIZIZ = PublishCoverDefaultConfig.LIZIZ();
        InfiniEditEffectData editPageEffectData2 = D0().r5().getData().getEditPageEffectData();
        if (editPageEffectData2 != null) {
            if (genericTemplate != null) {
                fLIZ = GenericTemplateExtKt.LIZ(genericTemplate, fLIZ2, fLIZIZ);
            }
            editPageEffectData2.setCoverTimestamp(fLIZ);
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void LJJJJL(float f, boolean z) {
        InterfaceC741680SwN interfaceC741680SwNR5 = D0().r5();
        interfaceC741680SwNR5.getEditor().LJI().f5(f);
        if (VolumeAdjustmentOpt.LIZ()) {
            GenericTemplateMusicApplier.LJFF(interfaceC741680SwNR5.getData(), f);
        }
        if (z) {
            this.v = f;
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void Vh(C771410U7s config, NPError nPError) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
        Integer numValueOf;
        String msg;
        Intrinsics.checkNotNullParameter(config, "config");
        if (t0(config.LIZLLL)) {
            C0UC9 c0uc9B0 = B0();
            if (c0uc9B0 != null) {
                c0uc9B0.Tm(HideMusicBeatFrom.ApplyFailed);
            }
            D0().r5().getEditor().LIZLLL().LJJIJIIJI(this.w);
            C0UC9 c0uc9B02 = B0();
            String msg2 = null;
            if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd1 = c0uc9B02.Wd1()) != null) {
                GenericTemplate genericTemplate = config.LIZJ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (nPError != null) {
                    numValueOf = Integer.valueOf(nPError.getCode());
                    msg = nPError.getMsg();
                } else {
                    numValueOf = null;
                    msg = null;
                }
                EditEffectPanelPerfMonitor.LJIILL(editEffectPanelPerfMonitorWd1, genericTemplate, jCurrentTimeMillis, numValueOf, msg, null, 48);
            }
            InterfaceC771000U6d interfaceC771000U6d = this.x;
            if (interfaceC771000U6d != null) {
                GenericTemplate genericTemplate2 = config.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("apply fail:");
                if (nPError != null) {
                    msg2 = nPError.getMsg();
                }
                sb.append(msg2);
                interfaceC771000U6d.LJ(StringBuilderCache.release(sb), genericTemplate2);
            }
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void cR(CKGenericTemplateModel template, C0UCP c0ucp) {
        Intrinsics.checkNotNullParameter(template, "template");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCoreComponent preload: fetchGenericTemplate templateId=");
        sb.append(template.getTemplate_id());
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        GenericTemplate genericTemplate = new GenericTemplate(template);
        C2268221DjV.LIZ().LJJJLZIJ();
        if (!AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate)) {
            u0(genericTemplate, false, c0ucp);
        } else {
            if (c0ucp == null) {
                return;
            }
            c0ucp.LIZ(new GenericTemplate(template));
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void gf(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        C0SH7 c0sh7F0;
        Intrinsics.checkNotNullParameter(config, "config");
        if (t0(config.LIZJ)) {
            if (config.LIZ != null) {
                Iterator it = ((List) this.s.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC771100U6n) it.next()).onRemove();
                }
                P0(null);
                return;
            }
            P0(null);
            O0(arrayList);
            D0().r5().getEditor().LIZLLL().LJJIJIIJI(this.w);
            if (EnableEditKitAudio.LIZ() && (c0sh7F0 = F0()) != null) {
                c0sh7F0.X3();
            }
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE0 = E0();
            if (infiniMusicPanelComponentApiE0 != null) {
                infiniMusicPanelComponentApiE0.XQ0();
            }
            InfiniEditEffectData editPageEffectData = D0().r5().getData().getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                slideGenericTemplateModel.clear();
            }
        }
    }

    public final void s0(final GenericTemplate genericTemplate, InterfaceC771000U6d interfaceC771000U6d) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCoreComponent applyGenericTemplateWhenReady start ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        NPApplyTarget nPApplyTargetI0 = I0();
        CKGenericTemplateModel cKGenericTemplateModel = this.b;
        if (cKGenericTemplateModel != null) {
            C0U7G c0u7gA0 = A0();
            if (c0u7gA0 != null) {
                c0u7gA0.G8(new C771070U6k(genericTemplate, new GenericTemplate(cKGenericTemplateModel), new C0U6I(nPApplyTargetI0, D0().r5(), x0(), null, 24), null, 24));
            }
            this.b = null;
        }
        this.b = genericTemplate.getGenericTemplateModel();
        this.x = interfaceC771000U6d;
        C0UC9 c0uc9B0 = B0();
        if (c0uc9B0 != null && (editEffectPanelPerfMonitorWd1 = c0uc9B0.Wd1()) != null) {
            editEffectPanelPerfMonitorWd1.LJJIIJ(genericTemplate, System.currentTimeMillis());
        }
        TemplateMob.LJIJ(genericTemplate.getGenericTemplateModel(), x0().LIZ);
        C0U7G c0u7gA02 = A0();
        if (c0u7gA02 != null) {
            c0u7gA02.Xe(new C771410U7s((String) this.q.getValue(), genericTemplate, new C0U6I(nPApplyTargetI0, D0().r5(), x0(), null, 24), null, new C0U6P(new C0U6Q() { // from class: X.0U6b
                @Override // X.C0U6Q
                public final void LIZ() {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                    C0UC9 c0uc9B02 = this.LIZ.B0();
                    if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B02.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd12.LJJI(genericTemplate, System.currentTimeMillis());
                    }
                }

                @Override // X.C0U6Q
                public final void LIZIZ() {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                    TemplateMob.LJIJJ();
                    C0UC9 c0uc9B02 = this.LIZ.B0();
                    if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B02.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd12.LJJIJ(genericTemplate, System.currentTimeMillis());
                    }
                }

                @Override // X.C0U6Q
                public final void LIZJ() {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                    TemplateMob.LIZIZ(0, null);
                    C0UC9 c0uc9B02 = this.LIZ.B0();
                    if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B02.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd12.LJJIII(genericTemplate, System.currentTimeMillis());
                    }
                }

                @Override // X.C0U6Q
                public final void LJ(String str) {
                    TemplateMob.LIZIZ(1, str);
                }

                @Override // X.C0U6Q
                public final void LJFF(List<C0U82> list) {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                    C0UC9 c0uc9B02 = this.LIZ.B0();
                    if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B02.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd12.LJJ(genericTemplate, list);
                    }
                }

                @Override // X.C0U6Q
                public final void LIZLLL(Map<String, ? extends Object> map) {
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                    GenericTemplate genericTemplate2;
                    C1877020ypt c1877020ypt;
                    Intrinsics.checkNotNullParameter(map, "map");
                    C0UC9 c0uc9B02 = this.LIZ.B0();
                    if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B02.Wd1()) != null && (genericTemplate2 = genericTemplate) != null && (c1877020ypt = editEffectPanelPerfMonitorWd12.LIZJ.get(EditEffectPanelPerfMonitor.LJIIIZ(genericTemplate2))) != null) {
                        c1877020ypt.LJJJI = map;
                    }
                }
            }), 80));
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void v4(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        DynamicTemplateInfo dynamicTemplateInfo;
        AVMusic dynamicTemplateMusic;
        Intrinsics.checkNotNullParameter(config, "config");
        if (t0(config.LIZLLL)) {
            GenericTemplate genericTemplate = config.LIZJ;
            P0(genericTemplate);
            if (ExtensionKt.LIZIZ(genericTemplate.getGenericTemplateModel())) {
                InfiniEditEffectData editPageEffectData = D0().r5().getData().getEditPageEffectData();
                if (editPageEffectData != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null && (dynamicTemplateMusic = dynamicTemplateInfo.getDynamicTemplateMusic()) != null) {
                    C428640Gkd c428640Gkd = C428640Gkd.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestMusicBeatsInfo apply success it: ");
                    sb.append(dynamicTemplateMusic);
                    C1G59.LIZJ(c428640Gkd, StringBuilderCache.release(sb));
                    InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE0 = E0();
                    if (infiniMusicPanelComponentApiE0 != null) {
                        infiniMusicPanelComponentApiE0.xV(dynamicTemplateMusic, C0GYI.LIZ, null);
                    }
                }
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C181100g2.LIZ());
                C0UC9 c0uc9B0 = B0();
                if (c0uc9B0 != null) {
                    c0uc9B0.Tm(HideMusicBeatFrom.ApplySuccess);
                }
            }
            C0GNE c0gne = (C0GNE) this.l.getValue(this, A[8]);
            if (c0gne != null) {
                InterfaceC741680SwN interfaceC741680SwN = config.LIZLLL.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add template success ");
                sb2.append(config.LIZLLL.LIZJ.getName());
                c0gne.UR(interfaceC741680SwN, StringBuilderCache.release(sb2));
            }
            D0().dC(0L, "generic template multi", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS137S0400000_18(this, (GenericTemplateCoreComponent) arrayList, (ArrayList<TrackChangeInfo>) D0().r5().getEditor(), (PackEditorRuntime) genericTemplate, (GenericTemplate) 3));
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void Ij0(CKGenericTemplateIdRequest requestModel, HashMap map, C0UCU listener) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJII(requestModel, map, listener);
    }

    public final void u0(final GenericTemplate genericTemplate, final boolean z, final InterfaceC771000U6d interfaceC771000U6d) {
        ResourcePriorityStrategy resourcePriorityStrategy;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            EditSlideGenericPerfMonitor.LJIILLIIL(genericTemplate, jCurrentTimeMillis);
            C0UC9 c0uc9B0 = B0();
            if (c0uc9B0 != null && (editEffectPanelPerfMonitorWd1 = c0uc9B0.Wd1()) != null) {
                editEffectPanelPerfMonitorWd1.LJJII(genericTemplate, jCurrentTimeMillis);
            }
        }
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplateCoreComponent fetchGenericTemplateAndApply start");
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        appGenericTemplateService.LJIILL(genericTemplate);
        TemplateMob.LJIJI();
        C2268221DjV.LIZ().LJJJLZIJ();
        if (z) {
            resourcePriorityStrategy = ResourcePriorityStrategy.InsertFrontAndPauseRunning;
        } else {
            resourcePriorityStrategy = ResourcePriorityStrategy.InsertFrontOnly;
        }
        appGenericTemplateService.LJIIIIZZ(genericTemplate, resourcePriorityStrategy, new NPGenericTemplatePresetProcessCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.GenericTemplateCoreComponent$fetchGenericTemplateAndApply$1
            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onProgress(float f) {
                String template_id;
                super.onProgress(f);
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplateCoreComponent fetchGenericTemplateAndApply onProgress ");
                sb.append(C1876170yoW.LIZ(genericTemplate));
                sb.append(" progress=");
                sb.append(f);
                ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                CKGenericTemplateModel cKGenericTemplateModel = this.c;
                String template_id2 = null;
                if (cKGenericTemplateModel != null) {
                    template_id = cKGenericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    template_id2 = genericTemplateModel.getTemplate_id();
                }
                if (!Intrinsics.areEqual(template_id, template_id2)) {
                    ToolsLogUtil.d(c1098190eZi, "GenericTemplateCoreComponent current selected template changed, skip");
                    return;
                }
                InterfaceC771000U6d interfaceC771000U6d2 = interfaceC771000U6d;
                if (interfaceC771000U6d2 != null) {
                    interfaceC771000U6d2.LIZJ(f, genericTemplate);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onSuccess(NPPreset nPPreset) {
                String template_id;
                String str;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                super.onSuccess(nPPreset);
                String template_id2 = null;
                TemplateMob.LIZJ(0, 0, null);
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplateCoreComponent fetchGenericTemplateAndApply onSuccess ");
                sb.append(C1876170yoW.LIZ(genericTemplate));
                sb.append(", apply: ");
                sb.append(z);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService.LIZ.LJIILJJIL(genericTemplate, nPPreset);
                if (z) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    EditSlideGenericPerfMonitor.LJIILL(genericTemplate, jCurrentTimeMillis2);
                    C0UC9 c0uc9B02 = this.B0();
                    if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B02.Wd1()) != null) {
                        editEffectPanelPerfMonitorWd12.LJJIFFI(genericTemplate, jCurrentTimeMillis2);
                    }
                }
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    long j = jCurrentTimeMillis;
                    if (z) {
                        str = "Apply";
                    } else {
                        str = "Preload";
                    }
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, false, true, j, str, null, 1, false, 128);
                }
                CKGenericTemplateModel cKGenericTemplateModel = this.c;
                if (cKGenericTemplateModel != null) {
                    template_id = cKGenericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    template_id2 = genericTemplateModel2.getTemplate_id();
                }
                if (!Intrinsics.areEqual(template_id, template_id2)) {
                    ToolsLogUtil.i(c1098190eZi, "GenericTemplateCoreComponent current selected template changed, skip");
                    InterfaceC771000U6d interfaceC771000U6d2 = interfaceC771000U6d;
                    if (interfaceC771000U6d2 != null) {
                        interfaceC771000U6d2.LIZLLL();
                        return;
                    }
                    return;
                }
                if (z) {
                    C620802Nn.LIZ(new ALambdaS292S0300000_18(interfaceC771000U6d, this, genericTemplate, 55));
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onFailure(NPError nPError) {
                Integer numValueOf;
                String msg;
                Integer numValueOf2;
                String msg2;
                String template_id;
                String str;
                Integer numValueOf3;
                String msg3;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
                Integer numValueOf4;
                String msg4;
                C0UC9 c0uc9B02;
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd13;
                super.onFailure(nPError);
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplateCoreComponent fetchGenericTemplateAndApply onFailure ");
                sb.append(C1876170yoW.LIZ(genericTemplate));
                sb.append(" code=");
                String template_id2 = null;
                if (nPError != null) {
                    numValueOf = Integer.valueOf(nPError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" msg=");
                if (nPError != null) {
                    msg = nPError.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                if (nPError != null) {
                    numValueOf2 = Integer.valueOf(nPError.getCode());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                sb2.append(' ');
                if (nPError != null) {
                    msg2 = nPError.getMsg();
                } else {
                    msg2 = null;
                }
                sb2.append(msg2);
                TemplateMob.LIZJ(1, 0, StringBuilderCache.release(sb2));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (nPError != null && nPError.getCode() == -108) {
                    if (z && (c0uc9B02 = this.B0()) != null && (editEffectPanelPerfMonitorWd13 = c0uc9B02.Wd1()) != null) {
                        GenericTemplate genericTemplate2 = genericTemplate;
                        String msg5 = nPError.getMsg();
                        String msg6 = nPError.getMsg();
                        if (msg6 == null) {
                            msg6 = "fetchGenericTemplate callback cancel event";
                        }
                        editEffectPanelPerfMonitorWd13.LJIJJ(genericTemplate2, jCurrentTimeMillis2, -108, msg5, msg6, false);
                        return;
                    }
                    return;
                }
                if (z) {
                    GenericTemplate genericTemplate3 = genericTemplate;
                    if (nPError != null) {
                        numValueOf3 = Integer.valueOf(nPError.getCode());
                        msg3 = nPError.getMsg();
                    } else {
                        numValueOf3 = null;
                        msg3 = null;
                    }
                    EditSlideGenericPerfMonitor.LIZJ(genericTemplate3, numValueOf3, msg3);
                    C0UC9 c0uc9B03 = this.B0();
                    if (c0uc9B03 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B03.Wd1()) != null) {
                        GenericTemplate genericTemplate4 = genericTemplate;
                        if (nPError != null) {
                            numValueOf4 = Integer.valueOf(nPError.getCode());
                            msg4 = nPError.getMsg();
                        } else {
                            numValueOf4 = null;
                            msg4 = null;
                        }
                        EditEffectPanelPerfMonitor.LJIL(editEffectPanelPerfMonitorWd12, genericTemplate4, jCurrentTimeMillis2, numValueOf4, msg4, null, null, 48);
                    }
                }
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    long j = jCurrentTimeMillis;
                    if (z) {
                        str = "Apply";
                    } else {
                        str = "Preload";
                    }
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, false, false, j, str, nPError, 1, false, 128);
                }
                CKGenericTemplateModel cKGenericTemplateModel = this.c;
                if (cKGenericTemplateModel != null) {
                    template_id = cKGenericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    template_id2 = genericTemplateModel2.getTemplate_id();
                }
                if (!Intrinsics.areEqual(template_id, template_id2)) {
                    ToolsLogUtil.i(c1098190eZi, "GenericTemplateCoreComponent current selected template changed, skip");
                    return;
                }
                InterfaceC771000U6d interfaceC771000U6d2 = interfaceC771000U6d;
                if (interfaceC771000U6d2 != null) {
                    interfaceC771000U6d2.LJ("download fail", genericTemplate);
                }
            }
        });
    }

    public static final void N0(GenericTemplateCoreComponent genericTemplateCoreComponent, InfiniMusicPanelComponentApi infiniMusicPanelComponentApi, AVMusic aVMusic) {
        float f;
        CKGenericTemplateModel cKGenericTemplateModel;
        long j;
        InterfaceC741680SwN interfaceC741680SwNR5 = genericTemplateCoreComponent.D0().r5();
        if (EnableGenericTemplateImageToVideoMusic.LIZ() && (cKGenericTemplateModel = genericTemplateCoreComponent.b) != null && C0U83.LJ(cKGenericTemplateModel)) {
            CKGenericTemplateModel cKGenericTemplateModel2 = genericTemplateCoreComponent.b;
            Intrinsics.checkNotNull(cKGenericTemplateModel2);
            if (aVMusic != null) {
                j = aVMusic.duration;
            } else {
                j = 5000;
            }
            GenericTemplateMusicApplier.LIZ(interfaceC741680SwNR5, cKGenericTemplateModel2, j);
        }
        if (genericTemplateCoreComponent.p.getEditorData().getAudioData().getMusicModel().getVoiceVolumeDisable()) {
            return;
        }
        Lazy lazy = EnableFixAutoFilmMusicStatus.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue() && !CreationReviewerExtKt.LLIILII(genericTemplateCoreComponent.p)) {
            return;
        }
        PackEditorRuntime editor = interfaceC741680SwNR5.getEditor();
        if (aVMusic == null) {
            f = genericTemplateCoreComponent.v;
        } else {
            f = 0.0f;
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            infiniMusicPanelComponentApi.c01(f, false, false);
        } else {
            editor.LJI().f5(f);
        }
        if (VolumeAdjustmentOpt.LIZ()) {
            GenericTemplateMusicApplier.LJFF(interfaceC741680SwNR5.getData(), f);
        }
    }

    @Override // X.InterfaceC771270U7e
    public final void fl(CKGenericTemplateModel template, InterfaceC771000U6d interfaceC771000U6d, GenericTemplate genericTemplate) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd1;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorWd12;
        MutableLiveData<CKGenericTemplateModel> mutableLiveDataQI;
        Intrinsics.checkNotNullParameter(template, "template");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCoreComponent applyGenericTemplate templateId=");
        sb.append(template.getTemplate_id());
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        if (genericTemplate == null) {
            genericTemplate = new GenericTemplate(template);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        boolean zIsGenericTemplateReady = AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate);
        EditSlideGenericPerfMonitor.LJIJ(System.currentTimeMillis(), genericTemplate, zIsGenericTemplateReady);
        C1876220yob c1876220yob = EditSlideGenericPerfMonitor.LIZ.get(EditSlideGenericPerfMonitor.LJFF(genericTemplate));
        if (c1876220yob != null) {
            c1876220yob.LJIILIIL = 1;
        }
        C0U7G c0u7gA0 = A0();
        if (c0u7gA0 != null && (mutableLiveDataQI = c0u7gA0.qI()) != null) {
            mutableLiveDataQI.postValue(template);
        }
        this.c = template;
        if (zIsGenericTemplateReady) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0UC9 c0uc9B0 = B0();
            if (c0uc9B0 != null && (editEffectPanelPerfMonitorWd12 = c0uc9B0.Wd1()) != null) {
                editEffectPanelPerfMonitorWd12.LJJII(genericTemplate, jCurrentTimeMillis);
            }
            C0UC9 c0uc9B02 = B0();
            if (c0uc9B02 != null && (editEffectPanelPerfMonitorWd1 = c0uc9B02.Wd1()) != null) {
                editEffectPanelPerfMonitorWd1.LJJIFFI(genericTemplate, jCurrentTimeMillis);
            }
            TemplateMob.LJIJI();
            TemplateMob.LIZJ(0, 1, null);
            s0(genericTemplate, interfaceC771000U6d);
            return;
        }
        u0(genericTemplate, true, interfaceC771000U6d);
    }
}
