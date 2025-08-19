package com.ss.android.ugc.aweme.tools.infini.effect.slide;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GNE;
import X.C0GOD;
import X.C0R66;
import X.C0SGT;
import X.C0SH7;
import X.C0SHF;
import X.C0SI3;
import X.C0SMM;
import X.C0TRM;
import X.C0TSE;
import X.C0U7M;
import X.C0U83;
import X.C0U8O;
import X.C0U8R;
import X.C0U8X;
import X.C0U97;
import X.C0U98;
import X.C0UB7;
import X.C0UCF;
import X.C0UCM;
import X.C1098190eZi;
import X.C1340020krl;
import X.C1373260ljN;
import X.C1373400ljb;
import X.C1875830yny;
import X.C1879080ytD;
import X.C1G59;
import X.C2122308Da;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301961Ewp;
import X.C425070Ges;
import X.C501510Jes;
import X.C545170LJo;
import X.C679090Qdc;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C712070Rpi;
import X.C713260Rrd;
import X.C713280Rrf;
import X.C732100Sgv;
import X.C741260Svh;
import X.C758030The;
import X.C759160TjT;
import X.C767150TwM;
import X.C768770Tyy;
import X.C771510U8c;
import X.C771660U8r;
import X.InterfaceC1386040m3z;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429620GmD;
import X.InterfaceC429660GmH;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC717540RyX;
import X.InterfaceC725620SRp;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC731390Sfm;
import X.InterfaceC731710SgI;
import X.InterfaceC732090Sgu;
import X.InterfaceC738070SqY;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC748010TFs;
import X.InterfaceC756950Tfu;
import X.InterfaceC760660Tlt;
import X.InterfaceC761440Tn9;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import X.InterfaceC769300Tzp;
import X.InterfaceC771110U6o;
import X.InterfaceC771180U6v;
import X.InterfaceC771530U8e;
import X.InterfaceC771550U8g;
import X.InterfaceC771620U8n;
import X.InterfaceC771640U8p;
import X.InterfaceC771650U8q;
import X.InterfaceC771740U8z;
import Y.ACListenerS46S0100000_9;
import Y.AObjectS149S0100000_9;
import Y.AObjectS156S0100000_18;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPGenericClearType;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootConfig;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.TemplateStage;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.property.ClearTemplateMemoryCacheOnDestroy;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.property.EditSlideSlipReuseTarotFeature;
import com.ss.android.ugc.aweme.property.FixNewSegmentSwitchEffectBug;
import com.ss.android.ugc.aweme.property.PublishCoverDefaultConfig;
import com.ss.android.ugc.aweme.property.ToolsEditSlideNleListenerOptimize;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image.INLEImageTemplateEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.control.PixelApplyException;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.InfiniNoteTemplateManager;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateShootReuseSafeFrames;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.NlEImageSessionHelper;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.EditorFeature;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class InfiniSlideSlipBottomStickerComponent extends UIGroupLogicComponent<EditSlideSlipBottomStickerApi> implements EditSlideSlipBottomStickerApi, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] W4;
    public final C680160QfL A;
    public float A4;
    public final C680160QfL B;
    public final Lazy B4;
    public final C680150QfK C;
    public final MutableLiveData<Boolean> C1;
    public boolean C2;
    public boolean C3;
    public VEEffectFilterParam C4;
    public final C680150QfK D;
    public final Lazy D4;
    public final C680150QfK E;
    public final Lazy E4;
    public final C680160QfL F;
    public final InfiniSlideSlipBottomStickerComponent F4;
    public final C680150QfK G;
    public Pair<String, ? extends List<PixelMaterialGCC>> G2;
    public final Lazy G3;
    public final Lazy G4;
    public final C680160QfL H;
    public final Lazy H0;
    public final MutableLiveData<Boolean> H1;
    public final Lazy H2;
    public final Lazy H3;
    public final Lazy H4;
    public final C680160QfL I;
    public final Lazy I4;

    /* renamed from: J, reason: collision with root package name */
    public final C680160QfL f13301J;
    public final Lazy J4;
    public final C680160QfL K;
    public final Lazy K4;
    public final C680160QfL L;
    public InterfaceC1386040m3z L0;
    public final Lazy L1;
    public final Lazy L4;
    public final C680160QfL M;
    public InterfaceC741680SwN M4;
    public final C680160QfL N;
    public boolean N4;

    /* renamed from: O, reason: collision with root package name */
    public final C680160QfL f13302O;
    public final Lazy O4;
    public final C680160QfL P;
    public final Lazy P0;
    public final Lazy P1;
    public List<? extends Asset> P2;
    public final Lazy P3;
    public final Lazy P4;
    public final C680160QfL Q;
    public final HashSet<EditSlideSlipBottomStickerApi.HidePointEntranceReason> Q4;
    public final C680160QfL R;
    public boolean R4;
    public InfiniMusicPanelComponentApi S;
    public final C679470QeE S4;
    public final C680150QfK T;
    public boolean T1;
    public final Lazy T2;
    public final Lazy T4;
    public final C680160QfL U;
    public AObjectS149S0100000_9 U4;
    public final C680160QfL V;
    public final Lazy V0;
    public boolean V1;
    public final Lazy V2;
    public boolean V3;
    public AObjectS156S0100000_18 V4;
    public final C680160QfL W;

    /* renamed from: X, reason: collision with root package name */
    public final C680160QfL f13303X;

    /* renamed from: Y, reason: collision with root package name */
    public final C694510R5y<Boolean> f13304Y;
    public boolean Z;
    public View b1;
    public final MutableLiveData<Boolean> b2;
    public final Lazy b4;
    public RemoteImageView g1;
    public final MutableLiveData<Boolean> g2;
    public final AbstractC2274651Dts j;
    public final LifecycleOwner k;
    public final Lazy k4;
    public final List<String> l;
    public boolean l4;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13305m;
    public final Function1<Effect, Boolean> m4;
    public final Lazy n;
    public String n4;
    public final C732100Sgv o;
    public final C680160QfL o3;
    public Effect o4;
    public final Map<String, Boolean> p;
    public DuxTextView p1;
    public final String p2;
    public EditImageTemplateModel p4;
    public final C680160QfL q;
    public final C692300Qyv<Effect> q4;
    public final C680160QfL r;
    public final C694510R5y<Effect> r4;
    public final C680150QfK s;
    public final C694510R5y<Boolean> s4;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13306t;
    public final C694510R5y<Effect> t4;
    public final C680160QfL u;
    public boolean u1;
    public boolean u2;
    public final C694510R5y<Unit> u4;
    public final C680160QfL v;
    public TaskStatus v1;
    public final Lazy v2;
    public final C694510R5y<Boolean> v4;
    public final C680160QfL w;
    public NPApplyTarget w4;
    public final C680160QfL x;
    public final Lazy x1;
    public final Lazy x2;
    public ArrayList<TrackChangeInfo> x4;
    public final C680160QfL y;
    public Pair<? extends List<MaterialFeatureBean>, String> y1;
    public final Lazy y2;
    public String y4;
    public final C680160QfL z;
    public float z4;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d2e3c;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y LJIIJ() {
        return this.r4;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.S4;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y LLLLLLJ() {
        return this.s4;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y e0() {
        return this.t4;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final boolean e2() {
        return this.R4;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.F4;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final Effect getCurrentEffect() {
        return this.o4;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.p2;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final MutableLiveData getPanelStatus() {
        return this.g2;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final LiveData<Boolean> getShowStatus() {
        return this.b2;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y o() {
        return this.v4;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final boolean w4() {
        return this.Z;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final InterfaceC700130RRo K0() {
        return B();
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void W() {
        this.b1 = F0();
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void pf0() {
        N1(this.o4);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FetchGenericTemplateScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FetchGenericTemplateScene[] $VALUES;
        public static final FetchGenericTemplateScene AIRecommendResultTimeout;
        public static final FetchGenericTemplateScene Default;
        public static final FetchGenericTemplateScene RecommendFrameReceived;
        public static final FetchGenericTemplateScene RecommendFrameTimeout;
        public static final FetchGenericTemplateScene ShootReuseSafeFrame;
        public static final FetchGenericTemplateScene UploadReuseTarotFeature;

        public static EnumEntries<FetchGenericTemplateScene> getEntries() {
            return $ENTRIES;
        }

        public static FetchGenericTemplateScene[] values() {
            return (FetchGenericTemplateScene[]) $VALUES.clone();
        }

        static {
            FetchGenericTemplateScene fetchGenericTemplateScene = new FetchGenericTemplateScene("Default", 0);
            Default = fetchGenericTemplateScene;
            FetchGenericTemplateScene fetchGenericTemplateScene2 = new FetchGenericTemplateScene("RecommendFrameReceived", 1);
            RecommendFrameReceived = fetchGenericTemplateScene2;
            FetchGenericTemplateScene fetchGenericTemplateScene3 = new FetchGenericTemplateScene("RecommendFrameTimeout", 2);
            RecommendFrameTimeout = fetchGenericTemplateScene3;
            FetchGenericTemplateScene fetchGenericTemplateScene4 = new FetchGenericTemplateScene("AIRecommendResultTimeout", 3);
            AIRecommendResultTimeout = fetchGenericTemplateScene4;
            FetchGenericTemplateScene fetchGenericTemplateScene5 = new FetchGenericTemplateScene("UploadReuseTarotFeature", 4);
            UploadReuseTarotFeature = fetchGenericTemplateScene5;
            FetchGenericTemplateScene fetchGenericTemplateScene6 = new FetchGenericTemplateScene("ShootReuseSafeFrame", 5);
            ShootReuseSafeFrame = fetchGenericTemplateScene6;
            FetchGenericTemplateScene[] fetchGenericTemplateSceneArr = {fetchGenericTemplateScene, fetchGenericTemplateScene2, fetchGenericTemplateScene3, fetchGenericTemplateScene4, fetchGenericTemplateScene5, fetchGenericTemplateScene6};
            $VALUES = fetchGenericTemplateSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fetchGenericTemplateSceneArr);
        }

        public static FetchGenericTemplateScene valueOf(String str) {
            return (FetchGenericTemplateScene) Enum.valueOf(FetchGenericTemplateScene.class, str);
        }

        public FetchGenericTemplateScene(String str, int i) {
        }
    }

    public final InterfaceC700130RRo B() {
        return (InterfaceC700130RRo) this.V2.getValue();
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final boolean LJIILJJIL() {
        if (o1().getCurrentPanelStatus() == SlipBottomStatus.HORIZONTAL) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final List<InteractStickerStruct> LLD() {
        return ((C0U8R) this.n.getValue()).LIZLLL();
    }

    public final InterfaceC725620SRp O0() {
        return (InterfaceC725620SRp) this.L.getValue(this, W4[23]);
    }

    public final C771510U8c P0() {
        return (C771510U8c) this.E4.getValue();
    }

    public final EditEffectPanelPerfMonitor Q0() {
        return (EditEffectPanelPerfMonitor) this.V0.getValue();
    }

    public final boolean T0() {
        return ((Boolean) this.P0.getValue()).booleanValue();
    }

    public final EditStickerAdaptApi U0() {
        return (EditStickerAdaptApi) this.T.getValue(this, W4[32]);
    }

    public final InterfaceC730710Seg V0() {
        return (InterfaceC730710Seg) this.y.getValue(this, W4[9]);
    }

    public final InterfaceC771110U6o W0() {
        return (InterfaceC771110U6o) this.G.getValue(this, W4[17]);
    }

    public final InterfaceC771550U8g X0() {
        return (InterfaceC771550U8g) this.z.getValue(this, W4[10]);
    }

    public final InfiniGesturesApi Z0() {
        return (InfiniGesturesApi) this.E.getValue(this, W4[15]);
    }

    public final C0U8O a1() {
        return (C0U8O) this.v.getValue(this, W4[6]);
    }

    public final InterfaceC771530U8e b1() {
        return (InterfaceC771530U8e) this.f13301J.getValue(this, W4[21]);
    }

    public final C0GNE c1() {
        return (C0GNE) this.x.getValue(this, W4[8]);
    }

    public final InfiniWindowsPreviewApi d1() {
        return (InfiniWindowsPreviewApi) this.s.getValue(this, W4[2]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.D.getValue(this, W4[14]);
    }

    public final C0SH7 h1() {
        return (C0SH7) this.K.getValue(this, W4[22]);
    }

    public final InterfaceC729650Scy i1() {
        return (InterfaceC729650Scy) this.C.getValue(this, W4[13]);
    }

    public final C0SHF k1() {
        return (C0SHF) this.H.getValue(this, W4[19]);
    }

    public final InterfaceC771620U8n m1() {
        return (InterfaceC771620U8n) this.o3.getValue(this, W4[39]);
    }

    public final SlideSlipBottomStickerScene o1() {
        return (SlideSlipBottomStickerScene) this.H3.getValue();
    }

    public final SlideSlipStickerSourceManager p1() {
        return (SlideSlipStickerSourceManager) this.k4.getValue();
    }

    public final IStickerMob q1() {
        return (IStickerMob) this.f13303X.getValue(this, W4[37]);
    }

    public final boolean s1() {
        return ((Boolean) this.B4.getValue()).booleanValue();
    }

    public final C0UCM w1() {
        return (C0UCM) this.F.getValue(this, W4[16]);
    }

    public final InterfaceC767530Twy x1() {
        return (InterfaceC767530Twy) this.f13306t.getValue(this, W4[3]);
    }

    public final InterfaceC691960QyN z() {
        return (InterfaceC691960QyN) this.f13305m.getValue();
    }

    public final InfiniMusicPanelComponentApi g1() {
        if (this.S == null) {
            this.S = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
        }
        return this.S;
    }

    public final SlideGenericTemplateModel n1() {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        InterfaceC741680SwN interfaceC741680SwN = this.M4;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!EditorPerfOptSwitch.LIZ().getSliceSlipBottomStickerLoadMusicPanelOpt()) {
            C501510Jes.LIZ(100L, new ALambdaS848S0100000_17(this, 569));
        }
    }

    public final boolean t1() {
        if (EditGenericEffectPanelEnable.LIZ() && !CreationReviewerExtKt.B(getCreationData()) && !CreationReviewerExtKt.A(getCreationData())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void ED0() {
        VEEffectFilterParam vEEffectFilterParam = this.C4;
        Effect effect = this.o4;
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            J1(effect);
            return;
        }
        if (effect instanceof ImageEffect) {
            N1(null);
            YD0(effect);
            N1(effect);
        } else {
            H1(null);
            YD0(effect);
            H1(vEEffectFilterParam);
        }
    }

    public final boolean G1() {
        if (EditSlideSlipReuseTarotFeature.LIZ() && CreationReviewerExtKt.y(getCreationData()) && !getCreationData().fromDraft() && !getCreationData().isFromCrash() && getCreationData().getPixelPlasticModel() == null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (C1340020krl.LIZ() && C0TRM.LJIJI()) {
            ((IPoiService) this.G4.getValue()).LJII((C2301961Ewp) this.H4.getValue());
        }
    }

    public final void y1() {
        MutableLiveData mutableLiveDataRR0;
        InterfaceC771620U8n interfaceC771620U8nM1;
        InterfaceC771620U8n interfaceC771620U8nM12 = m1();
        if (interfaceC771620U8nM12 != null && (mutableLiveDataRR0 = interfaceC771620U8nM12.rR0()) != null && Intrinsics.areEqual(mutableLiveDataRR0.getValue(), Boolean.TRUE) && (interfaceC771620U8nM1 = m1()) != null) {
            interfaceC771620U8nM1.AN0();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void C0() {
        this.l4 = true;
        this.v4.LJI(Boolean.TRUE);
        BaseStickerSourceManager.LJIL(p1(), false, true, false, null, false, 61);
        if (p1().isDataEmpty()) {
            LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason.DATA_EMPTY);
            C0UCM c0ucmW1 = w1();
            if (c0ucmW1 != null) {
                c0ucmW1.cl(OptimizeEditToolbarLocalPosition.EFFECT, false);
            }
            Z0().wd1((C741260Svh) this.L4.getValue());
        }
    }

    public final View F0() {
        ComposerFeature composerFeature;
        EditorFeature editorFeature;
        this.g1 = (RemoteImageView) this.j.findViewById(R.id.m_0_res_0x7f0a5950);
        this.p1 = (DuxTextView) this.j.findViewById(R.id.m_2_res_0x7f0a5952);
        if (i1().WD() && C0SI3.LIZIZ(getCreationData())) {
            if (!CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
                if (!CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
                    if (!CreateEnableImageDynamic.LIZ() && !C767150TwM.LIZLLL(getCreationData())) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            if (!CreationReviewerExtKt.j0(getCreationData())) {
                Creation creation = getCreationData().getCreation();
                if (creation == null || (composerFeature = creation.getComposerFeature()) == null || (editorFeature = composerFeature.getEditorFeature()) == null || !Intrinsics.areEqual(editorFeature.getAutoDisplayEditorPreview(), Boolean.TRUE)) {
                    if (!CreationReviewerExtKt.H(getCreationData()) && !CreationReviewerExtKt.A(getCreationData())) {
                        return this.j.findViewById(R.id.lmu);
                    }
                    View viewFindViewById = this.j.findViewById(R.id.lm4);
                    if (viewFindViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS46S0100000_9(this, 51));
                        return viewFindViewById;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LLJLILLLLZIIL() {
        Iterator it = ((ArrayList) this.H2.getValue()).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Asset asset = (Asset) next;
            InterfaceC741680SwN interfaceC741680SwNR5 = this.M4;
            if (interfaceC741680SwNR5 == null) {
                interfaceC741680SwNR5 = d1().r5();
            }
            int i3 = 0;
            for (Object obj : interfaceC741680SwNR5.getEditor().LJIIJ().LLJ()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                String first = interfaceC732090Sgu.getResourceInfo().getFirst();
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                if (!StringsKt__StringsJVMKt.startsWith(first, CreativeNPInjectParams.LJIIIZ, true) && FileUtils.LIZJ(first)) {
                    String localId = asset.getLocalId();
                    Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
                    interfaceC732090Sgu.LJIJI(localId, "");
                }
                i3 = i4;
            }
            i = i2;
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void Qk() {
        GenericTemplate genericTemplate;
        Effect effect;
        SlideGenericTemplateModel slideGenericTemplateModelN1 = n1();
        boolean z = true;
        if (slideGenericTemplateModelN1 != null && slideGenericTemplateModelN1.getUseGenericTemplate() && this.w4 != null) {
            Effect effect2 = this.o4;
            if (effect2 == null || !GenericTemplateExtKt.isGenericTemplate(effect2)) {
                z = false;
            }
            if (z && (effect = this.o4) != null) {
                genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            } else {
                genericTemplate = null;
            }
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            SlideGenericTemplateModel slideGenericTemplateModelN12 = n1();
            Intrinsics.checkNotNull(slideGenericTemplateModelN12);
            GenericTemplate genericTemplate2 = new GenericTemplate((CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModelN12.getGenericTemplateStr(), CKGenericTemplateModel.class));
            NPApplyTarget nPApplyTarget = this.w4;
            Intrinsics.checkNotNull(nPApplyTarget);
            appGenericTemplateService.LJIIJ(genericTemplate, genericTemplate2, nPApplyTarget);
            W1(null);
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApiG1 = g1();
            if (infiniMusicPanelComponentApiG1 != null) {
                infiniMusicPanelComponentApiG1.XQ0();
            }
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService2 = AppGenericTemplateService.LIZ;
        appGenericTemplateService2.LJJIL();
        if (ClearTemplateMemoryCacheOnDestroy.LIZ()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService2.LJIJI(NPGenericClearType.Memory);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        appGenericTemplateService2.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void R2() {
        Boolean boolValueOf;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if (!this.Q4.isEmpty()) {
            C1098190eZi tag = C1098190eZi.LIZIZ;
            HashSet<EditSlideSlipBottomStickerApi.HidePointEntranceReason> hashSet = this.Q4;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator<EditSlideSlipBottomStickerApi.HidePointEntranceReason> it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().name());
            }
            arrayList.toString();
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            return;
        }
        if (CreationReviewerExtKt.LLLLLJLJLL(getCreationData()) || CreationReviewerExtKt.LLLZ(getCreationData()) || !this.V1 || !CreationReviewerExtKt.LLZZLLIL(getCreationData())) {
            return;
        }
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = U0().jy().LJIIIIZZ();
        Effect effect = null;
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            return;
        }
        if (this.b1 == null) {
            this.b1 = F0();
        }
        Effect effect2 = this.o4;
        if (effect2 == null) {
            InfiniEditEffectData editPageEffectData = d1().r5().getData().getEditPageEffectData();
            if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                effect = editPageSlideEffectMobModel.getEffect();
            }
        } else {
            effect = effect2;
        }
        U1(effect, true, false);
        View view = this.b1;
        if (view != null) {
            C679090Qdc.LIZLLL(view);
        }
    }

    public final EditInsertPropConfig oj1() {
        Effect effectLJLIIL;
        Effect effect;
        String effectId;
        Effect effect2;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String propId = "";
        if (getCreationData().fromDraft() && CreationReviewerExtKt.LLLLII(getCreationData())) {
            EditInsertPropParam editInsertPropParam = getCreationData().getRecordPropModel().getEditInsertPropParam();
            if (editInsertPropParam == null) {
                return null;
            }
            if (!GenericTemplateExtKt.isGenericTemplate(this.o4) ? !((effect = this.o4) == null || (effectId = effect.getEffectId()) == null) : !((effect2 = this.o4) == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null)) {
                propId = effectId;
            }
            if (editInsertPropParam.getPropId().length() > 0 && Intrinsics.areEqual(propId, editInsertPropParam.getPropId())) {
                return new EditInsertPropConfig(propId, false, false, (List) null, 24);
            }
            if (editInsertPropParam.getCustomPropIds().contains(propId) || editInsertPropParam.getInsertEditPropIds().contains(propId)) {
                return new EditInsertPropConfig(propId, false, false, (List) CollectionsKt__CollectionsKt.arrayListOf(propId), 24);
            }
        } else {
            if (CreationReviewerExtKt.LLLLII(getCreationData()) && !getCreationData().fromDraft()) {
                EditInsertPropParam editInsertPropParam2 = getCreationData().getRecordPropModel().getEditInsertPropParam();
                if (editInsertPropParam2 == null) {
                    return null;
                }
                if (CreationReviewerExtKt.LLLLLIL(getCreationData())) {
                    ArrayList arrayList = new ArrayList();
                    if (CreationReviewerExtKt.y(getCreationData())) {
                        propId = editInsertPropParam2.getPropId();
                        arrayList.addAll(editInsertPropParam2.getCustomPropIds());
                        if (((C0U97) EnableMultiEffectFollowShootConfig.LIZIZ.getValue()).LIZLLL() && EnableMultiEffectFollowShootConfig.LIZIZ()) {
                            arrayList.addAll(editInsertPropParam2.getInsertEditPropIds());
                        }
                    } else if (!editInsertPropParam2.getInsertEditPropIds().isEmpty()) {
                        arrayList.addAll(editInsertPropParam2.getInsertEditPropIds());
                    }
                    return new EditInsertPropConfig(propId, editInsertPropParam2.getAutoApply(), false, (List) arrayList, 24);
                }
                return new EditInsertPropConfig(editInsertPropParam2.getPropId(), editInsertPropParam2.getAutoApply(), false, (List) editInsertPropParam2.getCustomPropIds(), 24);
            }
            if (CreationReviewerExtKt.LLLLZI(getCreationData()) && (effectLJLIIL = CreationReviewerExtKt.LJLIIL(getCreationData())) != null) {
                return new EditInsertPropConfig(effectLJLIIL.getEffectId(), true, false, (List) null, 28);
            }
        }
        return null;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.onDestroy();
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.w.getValue(this, W4[7]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ((InterfaceC429660GmH) this.b4.getValue());
        }
        Z0().wd1((C741260Svh) this.L4.getValue());
        ((LinkedHashMap) ((NlEImageSessionHelper) this.y2.getValue()).c).clear();
        C0U8R c0u8r = (C0U8R) this.n.getValue();
        C0U98 c0u98 = c0u8r.LJ;
        if (c0u98 != null) {
            c0u98.d.clear();
            c0u98.e.clear();
            c0u98.a = "";
        }
        C0U98 c0u982 = c0u8r.LJ;
        if (c0u982 != null) {
            c0u982.a = "";
            MessageCenter.removeListener(c0u982);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        appGenericTemplateService.LJJIL();
        if (ClearTemplateMemoryCacheOnDestroy.LIZ()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIJI(NPGenericClearType.Memory);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        appGenericTemplateService.LJIILLIIL();
        ((CountDownTimer) this.L1.getValue()).cancel();
        if (C1340020krl.LIZ() && C0TRM.LJIJI()) {
            ((IPoiService) this.G4.getValue()).LJII((C2301961Ewp) this.H4.getValue());
        }
        if (CreationReviewerExtKt.H(getCreationData())) {
            InterfaceC771530U8e interfaceC771530U8eB1 = b1();
            if (interfaceC771530U8eB1 != null) {
                interfaceC771530U8eB1.Dt0(null);
            }
            InfiniNoteTemplateManager.LIZJ(null);
        }
        if (ToolsEditSlideNleListenerOptimize.LIZ()) {
            InterfaceC741680SwN interfaceC741680SwNR5 = this.M4;
            if (interfaceC741680SwNR5 == null) {
                interfaceC741680SwNR5 = d1().r5();
            }
            INLEPlayer iNLEPlayerLJIIIIZZ = interfaceC741680SwNR5.getEditor().LJIJJ.invoke().LJIIIIZZ();
            if (iNLEPlayerLJIIIIZZ != null) {
                iNLEPlayerLJIIIIZZ.L0((INLEListenerCommon) this.P1.getValue());
            }
        }
        C0U7M.LIZ();
        C1879080ytD.LIZ = null;
        ((LinkedHashMap) C425070Ges.LIZ).clear();
        C425070Ges.LIZIZ.clear();
        C425070Ges.LIZJ.clear();
        C425070Ges.LIZLLL.clear();
        NoteMobUtils.LIZ.LIZ();
        AigcTemplateCacheManager.LIZ().clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "loadingApi", "getLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniImageTemplateApi", "getInfiniImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniGenericEffectApi", "getInfiniGenericEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/panel/InfiniGenericEffectApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "brushApi", "getBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniThumpApi", "getInfiniThumpApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniNoteThumbnailApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniFilterApi", "getInfiniFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "framePreProcessApi", "getFramePreProcessApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniGenericTemplatePreProcessFrameApi;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniImageTemplateRecommendApi", "getInfiniImageTemplateRecommendApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/recommend/InfiniImageTemplateRecommendApi;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniPlayControlApi", "getInfiniPlayControlApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniPlayControlApi;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "filterRestoreApi", "getFilterRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "adjustmentRestoreApi", "getAdjustmentRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "_musicPanelOptApi", "get_musicPanelOptApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "pixTemplateApi", "getPixTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/pixel/PixTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniBottomBarApi", "getInfiniBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "stickerMob", "getStickerMob()Lcom/ss/android/ugc/aweme/sticker/mob/IStickerMob;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "infiniDataBindingApi", "getInfiniDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(InfiniSlideSlipBottomStickerComponent.class, "slideEffectGuideApi", "getSlideEffectGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniUserGuideApi;", 0);
        Reflection.property1(propertyReference1Impl40);
        W4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40};
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0217 A[PHI: r2
      0x0217: PHI (r2v13 boolean) = (r2v12 boolean), (r2v15 boolean) binds: [B:23:0x0086, B:29:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z1() {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.z1():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0629 A[PHI: r14
      0x0629: PHI (r14v1 X.0Sgu) = (r14v0 X.0Sgu), (r14v2 X.0Sgu) binds: [B:215:0x0625, B:166:0x0453] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 1662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.onCreate():void");
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LLJJ(boolean z) {
        ((InfiniGeneralGesture) this.L4.getValue()).LJ = z;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.Q4.remove(reason);
    }

    public final boolean C1(String str) {
        InterfaceC771530U8e interfaceC771530U8eB1;
        if (str == null || str.length() == 0 || (interfaceC771530U8eB1 = b1()) == null) {
            return false;
        }
        return interfaceC771530U8eB1.I20(str);
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void J2(boolean z) {
        float f;
        View view = this.b1;
        if (view != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view.setAlpha(f);
            this.u1 = z;
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.Q4.add(reason);
        View view = this.b1;
        if (view != null) {
            C679090Qdc.LIZIZ(view);
        }
    }

    public final void D1(String str) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        EditImageTemplateModel imageTemplateModel;
        if (CreationReviewerExtKt.B(getCreationData())) {
            InterfaceC741680SwN interfaceC741680SwN = this.M4;
            if (interfaceC741680SwN != null && (data2 = interfaceC741680SwN.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null && (imageTemplateModel = editPageEffectData2.getImageTemplateModel()) != null) {
                imageTemplateModel.setEffectUUidInNle(str);
            }
        } else {
            InterfaceC741680SwN interfaceC741680SwN2 = this.M4;
            if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setEffectUUidInNle(str);
            }
        }
        this.n4 = str;
    }

    public final Bundle D0(Effect effect) {
        String strLJIIIIZZ;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        SlideGenericTemplateModel slideGenericTemplateModelN1 = n1();
        if (slideGenericTemplateModelN1 != null) {
            String str = "";
            if (effect == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null) {
                strLJIIIIZZ = "";
            } else {
                strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel);
            }
            if (StringExtKt.isNotNullOrEmpty(slideGenericTemplateModelN1.getFromMVId()) || strLJIIIIZZ.length() > 0) {
                Bundle bundle = new Bundle();
                String fromMVId = slideGenericTemplateModelN1.getFromMVId();
                if (fromMVId != null) {
                    str = fromMVId;
                }
                bundle.putString("from_mv_id", str);
                bundle.putString("mv_ability", strLJIIIIZZ);
                return bundle;
            }
            return null;
        }
        return null;
    }

    public final boolean Lh(Effect effect) {
        View view;
        String id;
        View view2;
        if (!CreationReviewerExtKt.H(getCreationData()) && !CreationReviewerExtKt.A(getCreationData()) && (view = this.b1) != null) {
            if (Intrinsics.areEqual(view, this.j.findViewById(R.id.lmv)) && (view2 = this.b1) != null && view2.getVisibility() == 0) {
                return true;
            }
            if (effect != null) {
                id = GenericEffectPanelModelKt.getId(effect);
            } else {
                id = null;
            }
            if (StringExtKt.isNotNullOrEmpty(id)) {
                return true;
            }
        }
        return false;
    }

    public final int N1(Effect effect) {
        PackEditorRuntime editor;
        INLEImageTemplateEditor iNLEImageTemplateEditor;
        ImageEffect imageEffectLIZ;
        Long lLIZJ;
        InterfaceC741680SwN interfaceC741680SwNR5 = this.M4;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = d1().r5();
        }
        PackEditorRuntime editor2 = interfaceC741680SwNR5.getEditor();
        String string = null;
        if (effect instanceof ImageEffect) {
            if (effect != null && (imageEffectLIZ = C771660U8r.LIZ(effect)) != null && imageEffectLIZ.getResourceInfo() != null) {
                System.currentTimeMillis();
                NlEImageSessionHelper nlEImageSessionHelper = (NlEImageSessionHelper) this.y2.getValue();
                ResourceInfo resourceInfo = imageEffectLIZ.getResourceInfo();
                Intrinsics.checkNotNull(resourceInfo);
                TemplateItem templateItem = imageEffectLIZ.getTemplateItem();
                if (templateItem != null && (lLIZJ = templateItem.LIZJ()) != null) {
                    string = lLIZJ.toString();
                }
                nlEImageSessionHelper.LIZ(resourceInfo, string, new ALambdaS96S0400000_18(this, effect, editor2, imageEffectLIZ, 23));
            }
        } else {
            InterfaceC741680SwN interfaceC741680SwN = this.M4;
            if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEImageTemplateEditor = (INLEImageTemplateEditor) editor.LJJIIJZLJL.getValue()) != null) {
                iNLEImageTemplateEditor.LJIIZILJ();
            }
            SlideImageTemplateModel slideImageTemplateModel = (SlideImageTemplateModel) this.H0.getValue();
            if (slideImageTemplateModel != null) {
                slideImageTemplateModel.setUseImageTemplate(false);
                slideImageTemplateModel.setTemplateStr(null);
                slideImageTemplateModel.setTemplateId(null);
                return 0;
            }
        }
        return 0;
    }

    public final void R1(ArrayList<TrackChangeInfo> arrayList) {
        C0SMM c0smm;
        InterfaceC741680SwN interfaceC741680SwNR5 = this.M4;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = d1().r5();
        }
        this.o.LIZ(interfaceC741680SwNR5, arrayList);
        if (!getCreationData().getEditorData().getAdjustmentData().getSlotToTrack() && (c0smm = (C0SMM) this.M.getValue(this, W4[24])) != null) {
            c0smm.vY(d1().r5(), "generic_template", DataBindingBizType.TYPE_ADJUSTMENT);
        }
    }

    public final void iP(boolean z) {
        if (!MixMaterialEditOneClickFilm.LIZ(getCreationData())) {
            return;
        }
        C0UCF c0ucf = (C0UCF) this.f13302O.getValue(this, W4[26]);
        if (c0ucf != null) {
            c0ucf.iP(z);
        }
        if (EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt()) {
            if (this.b.LIZLLL(C0UCM.class)) {
                whenReadyOrThrowInternal(this.b, C0UCM.class, new ALambdaS88S0110000_18(this, z, 20));
            }
        } else {
            C0UCM c0ucmW1 = w1();
            if (c0ucmW1 == null) {
                return;
            }
            c0ucmW1.jI(OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE, !z);
        }
    }

    public final void t9(boolean z) {
        String localId;
        if (!this.C2 && !z) {
            return;
        }
        ToolsLogUtil.d(C1098190eZi.LIZIZ, "bindMaterialId in editSlide");
        int i = 0;
        this.C2 = false;
        for (Object obj : d1().r5().getEditor().LJIIJ().LLJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
            Asset asset = (Asset) CollectionsKt___CollectionsKt.getOrNull(this.P2, i);
            if (asset == null || (localId = asset.getLocalId()) == null) {
                localId = "";
            }
            interfaceC732090Sgu.LJIJI(localId, "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindRecommendMaterialsId ");
            sb.append(i);
            C545170LJo.LIZ(StringBuilderCache.release(sb));
            i = i2;
        }
    }

    public final boolean F1(FetchGenericTemplateScene fetchGenericTemplateScene) {
        boolean z;
        LiveData<String> liveDataB3;
        String value;
        switch (C0U8X.LIZ[fetchGenericTemplateScene.ordinal()]) {
            case 1:
                if (C0UB7.LIZJ(getCreationData()) && !G1()) {
                    return true;
                }
                return false;
            case 2:
                Boolean value2 = this.H1.getValue();
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(value2, bool) && (!EditSlideSlipReuseTarotFeature.LIZ() || !CreationReviewerExtKt.y(getCreationData()))) {
                    z = true;
                } else {
                    z = false;
                }
                if (C0UB7.LIZJ(getCreationData()) && z && Intrinsics.areEqual(this.C1.getValue(), bool)) {
                    return true;
                }
                return false;
            case 3:
                C0SHF c0shfK1 = k1();
                if ((c0shfK1 == null || (liveDataB3 = c0shfK1.B3()) == null || (value = liveDataB3.getValue()) == null || value.length() == 0) && C0UB7.LIZJ(getCreationData()) && Intrinsics.areEqual(this.C1.getValue(), Boolean.FALSE) && C0TRM.LJI()) {
                    if (!EditSlideSlipReuseTarotFeature.LIZ() || !CreationReviewerExtKt.y(getCreationData())) {
                        return true;
                    }
                    return false;
                }
                return false;
            case 4:
                return false;
            case 5:
                return G1();
            case 6:
                if (GenericTemplateShootReuseSafeFrames.LIZ() && C1875830yny.LJI(getCreationData()) != 1 && CreationReviewerExtKt.LLZLLIL(getCreationData()) && !CreationReviewerExtKt.S(getCreationData())) {
                    return true;
                }
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final int H1(VEEffectFilterParam vEEffectFilterParam) {
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        String effectId;
        C0GNE c0gneC1;
        String effect_id;
        C0GNE c0gneC12;
        InterfaceC741680SwN interfaceC741680SwN = this.M4;
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            String effect_id2 = null;
            String str = "remove effect";
            if (vEEffectFilterParam == null) {
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{this.n4});
                YD0(null);
                D1("");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("infini - VEEffectFilterParam Null,remove ");
                sb.append(this.n4);
                sb.append(" effect, stop add effect");
                C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb)));
                InterfaceC741680SwN interfaceC741680SwN2 = this.M4;
                if (interfaceC741680SwN2 != null && (c0gneC12 = c1()) != null) {
                    c0gneC12.UR(interfaceC741680SwN2, "remove effect");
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
            String str2 = vEEffectFilterParam.effectPath;
            if (str2 != null && str2.length() != 0) {
                if (CreationReviewerExtKt.z(getCreationData())) {
                    TemplateStage templateStage = TemplateStage.START_APPLY;
                    Effect effect = this.o4;
                    if (effect != null) {
                        effect_id = effect.getEffect_id();
                    } else {
                        effect_id = null;
                    }
                    NoteMobUtils.LJJJJLL(templateStage, effect_id, false, 0, false, false, null, 508);
                }
                EditSlideGenericPerfMonitor.LJIILJJIL(this.o4, System.currentTimeMillis());
                Q0().LJJIIJ(this.o4, System.currentTimeMillis());
                String str3 = this.n4;
                if (str3 != null && str3.length() != 0) {
                    if (FixNewSegmentSwitchEffectBug.LIZ()) {
                        iNLEEffectEditorRuntimeLJI.y5(this.n4);
                        c712070Rpi.LJIIJJI = Boolean.FALSE;
                        c712070Rpi.LJIJI = true;
                        D1(iNLEEffectEditorRuntimeLJI.b5(c712070Rpi));
                    } else {
                        c712070Rpi.LIZIZ(this.n4);
                        iNLEEffectEditorRuntimeLJI.G5(c712070Rpi);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("infini - pre currentEffectUUIDInNle is not null , start update effect, pre effect UUID is : ");
                    sb2.append(this.n4);
                    sb2.append(" , new effect UUID in nle :  ");
                    sb2.append(this.n4);
                    C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb2)));
                    str = "update effect";
                } else {
                    c712070Rpi.LJIIJJI = Boolean.FALSE;
                    if (FixNewSegmentSwitchEffectBug.LIZ()) {
                        c712070Rpi.LJIJI = true;
                    }
                    D1(iNLEEffectEditorRuntimeLJI.b5(c712070Rpi));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("infini - pre currentEffectUUIDInNle is null, start add effect, new effect UUID in nle :  ");
                    sb3.append(this.n4);
                    C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb3)));
                    str = "add effect";
                }
                EditSlideGenericPerfMonitor.LJIILIIL(this.o4, System.currentTimeMillis());
                Q0().LJJIII(this.o4, System.currentTimeMillis());
                if (CreationReviewerExtKt.z(getCreationData())) {
                    TemplateStage templateStage2 = TemplateStage.APPLY_FINISH;
                    Effect effect2 = this.o4;
                    if (effect2 != null) {
                        effect_id2 = effect2.getEffect_id();
                    }
                    NoteMobUtils.LJJJJLL(templateStage2, effect_id2, false, 0, false, false, null, 508);
                }
            } else {
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{this.n4});
                Effect effect3 = this.o4;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Effect effect4 = this.o4;
                if (effect4 != null) {
                    effectId = effect4.getEffectId();
                } else {
                    effectId = null;
                }
                EditSlideGenericPerfMonitor.LJIIZILJ(effect3, jCurrentTimeMillis, effectId, null);
                YD0(null);
                D1("");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("infini - param.effectPath.isNullOrEmpty() ,remove ");
                sb4.append(this.n4);
                sb4.append(" effect, stop add effect");
                C713260Rrd.LIZ(new C713280Rrf(StringBuilderCache.release(sb4)));
            }
            InterfaceC741680SwN interfaceC741680SwN3 = this.M4;
            if (interfaceC741680SwN3 != null && (c0gneC1 = c1()) != null) {
                c0gneC1.UR(interfaceC741680SwN3, str);
            }
            this.C4 = vEEffectFilterParam;
        }
        return 0;
    }

    public final void W1(GenericTemplate genericTemplate) {
        CKGenericTemplateModel genericTemplateModel;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        Float fLIZ;
        String template_id;
        String title;
        long type;
        boolean z;
        CKGenericTemplateModel genericTemplateModel2;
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
        String strLJIIIIZZ;
        CKGenericTemplateModel genericTemplateModel3;
        Pair<String, ? extends List<PixelMaterialGCC>> pair;
        CKGenericTemplateModel genericTemplateModel4;
        CKGenericTemplateModel genericTemplateModel5;
        CKGenericTemplateModel genericTemplateModel6;
        Map<String, Object> business_data;
        CKGenericTemplateModel genericTemplateModel7;
        CKGenericTemplateModel genericTemplateModel8;
        CKGenericTemplateModel genericTemplateModel9;
        SlideGenericTemplateModel slideGenericTemplateModelN1 = n1();
        if (slideGenericTemplateModelN1 != null) {
            if (genericTemplate != null && (genericTemplateModel9 = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel9.getTemplate_id();
            } else {
                template_id = null;
            }
            slideGenericTemplateModelN1.setTemplateId(template_id);
            if (genericTemplate != null && (genericTemplateModel8 = genericTemplate.getGenericTemplateModel()) != null) {
                title = genericTemplateModel8.getTitle();
            } else {
                title = null;
            }
            slideGenericTemplateModelN1.setTemplateName(title);
            if (genericTemplate != null && (genericTemplateModel7 = genericTemplate.getGenericTemplateModel()) != null) {
                type = genericTemplateModel7.getType();
            } else {
                type = -1;
            }
            slideGenericTemplateModelN1.setType(Long.valueOf(type));
            if (genericTemplate != null) {
                z = true;
            } else {
                z = false;
            }
            slideGenericTemplateModelN1.setUseGenericTemplate(z);
            if (genericTemplate != null) {
                genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
            } else {
                genericTemplateModel2 = null;
            }
            slideGenericTemplateModelN1.setGenericTemplateStr(GsonUtil.toJson(genericTemplateModel2));
            if (genericTemplate != null && (genericTemplateModel6 = genericTemplate.getGenericTemplateModel()) != null && (business_data = genericTemplateModel6.getBusiness_data()) != null) {
                obj = business_data.get("music_id");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            slideGenericTemplateModelN1.setMusicId(str);
            if (genericTemplate != null && (genericTemplateModel5 = genericTemplate.getGenericTemplateModel()) != null) {
                req_id = genericTemplateModel5.getReq_id();
            } else {
                req_id = null;
            }
            slideGenericTemplateModelN1.setRequestId(req_id);
            if (genericTemplate == null) {
                index = -1;
            } else if (slideGenericTemplateModelN1.isInsertMV()) {
                index = GenericTemplateScene.Follow.getIndex();
            } else {
                index = GenericTemplateScene.Single.getIndex();
            }
            slideGenericTemplateModelN1.setScene(index);
            if (genericTemplate != null && (genericTemplateModel4 = genericTemplate.getGenericTemplateModel()) != null) {
                loki_id = genericTemplateModel4.getLoki_id();
            } else {
                loki_id = null;
            }
            slideGenericTemplateModelN1.setTemplateLokiId(loki_id);
            Pair<String, ? extends List<PixelMaterialGCC>> pair2 = this.G2;
            if (pair2 != null) {
                first = pair2.getFirst();
            } else {
                first = null;
            }
            if (Intrinsics.areEqual(first, slideGenericTemplateModelN1.getTemplateId()) && (pair = this.G2) != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
            slideGenericTemplateModelN1.setPixelMaterialGCC(second);
            if (genericTemplate != null && GenericTemplateExtKt.isTemplateTypeOfGeneric(genericTemplate)) {
                iValueOf = Integer.valueOf(SlideSlipUtilKt.LIZ(genericTemplate.getGenericTemplateModel()));
            } else {
                iValueOf = 0;
            }
            slideGenericTemplateModelN1.setMvSlotCnt(iValueOf);
            MvMobModel mvMobModel = slideGenericTemplateModelN1.getMvMobModel();
            if (mvMobModel != null) {
                if (genericTemplate != null && (genericTemplateModel3 = genericTemplate.getGenericTemplateModel()) != null) {
                    strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel3);
                } else {
                    strLJIIIIZZ = null;
                }
                mvMobModel.setTemplateSubType(strLJIIIIZZ);
            }
            slideGenericTemplateModelN1.setEffect(genericTemplate);
            if (genericTemplate == null) {
                slideGenericTemplateModelN1.setMvSource("");
                MvMobModel mvMobModel2 = slideGenericTemplateModelN1.getMvMobModel();
                if (mvMobModel2 != null) {
                    mvMobModel2.setMvSource("");
                }
            } else if (slideGenericTemplateModelN1.isInsertMV()) {
                MvMobModel mvMobModel3 = slideGenericTemplateModelN1.getMvMobModel();
                if (mvMobModel3 != null) {
                    fromMvSource = mvMobModel3.getFromMvSource();
                } else {
                    fromMvSource = null;
                }
                slideGenericTemplateModelN1.setMvSource(fromMvSource);
                MvMobModel mvMobModel4 = slideGenericTemplateModelN1.getMvMobModel();
                if (mvMobModel4 != null) {
                    MvMobModel mvMobModel5 = slideGenericTemplateModelN1.getMvMobModel();
                    if (mvMobModel5 != null) {
                        fromMvSource2 = mvMobModel5.getFromMvSource();
                    } else {
                        fromMvSource2 = null;
                    }
                    mvMobModel4.setMvSource(fromMvSource2);
                }
            } else {
                slideGenericTemplateModelN1.setMvSource("slide_bar");
                MvMobModel mvMobModel6 = slideGenericTemplateModelN1.getMvMobModel();
                if (mvMobModel6 != null) {
                    mvMobModel6.setMvSource("slide_bar");
                }
            }
            slideGenericTemplateModelN1.setFusionA2B(Boolean.valueOf(C2122308Da.LIZ(genericTemplate)));
        }
        float fLIZ2 = PublishCoverDefaultConfig.LIZ();
        float fLIZIZ = PublishCoverDefaultConfig.LIZIZ();
        InterfaceC741680SwN interfaceC741680SwN = this.M4;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
            if (genericTemplate != null) {
                fLIZ = GenericTemplateExtKt.LIZ(genericTemplate, fLIZ2, fLIZIZ);
            } else {
                fLIZ = null;
            }
            editPageEffectData.setCoverTimestamp(fLIZ);
        }
        CreationReviewerExtKt.Y(getCreationData());
        if (genericTemplate != null) {
            genericTemplateModel = genericTemplate.getGenericTemplateModel();
        } else {
            genericTemplateModel = null;
        }
        if (genericTemplateModel == null) {
            C758030The c758030The = (C758030The) this.I4.getValue();
            if (c758030The != null) {
                c758030The.LIZJ();
            }
            InterfaceC771640U8p interfaceC771640U8p = (InterfaceC771640U8p) this.Q.getValue(this, W4[28]);
            if (interfaceC771640U8p != null) {
                interfaceC771640U8p.XU0(null);
                return;
            }
            return;
        }
        C758030The c758030The2 = (C758030The) this.I4.getValue();
        if (c758030The2 != null) {
            CKGenericTemplateModel genericTemplateModel10 = genericTemplate.getGenericTemplateModel();
            Intrinsics.checkNotNull(genericTemplateModel10);
            c758030The2.LIZ(genericTemplateModel10);
        }
        InterfaceC771640U8p interfaceC771640U8p2 = (InterfaceC771640U8p) this.Q.getValue(this, W4[28]);
        if (interfaceC771640U8p2 == null) {
            return;
        }
        interfaceC771640U8p2.ej0();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void YD0(com.ss.android.ugc.effectmanager.effect.model.Effect r7) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.YD0(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0222  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ytJ, com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$createGenericTemplateApplyCallback$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J1(com.ss.android.ugc.effectmanager.effect.model.Effect r24) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.J1(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LJJJJL(float f, boolean z) {
        InterfaceC741680SwN interfaceC741680SwNR5 = this.M4;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = d1().r5();
        }
        interfaceC741680SwNR5.getEditor().LJI().f5(f);
        if (VolumeAdjustmentOpt.LIZ()) {
            GenericTemplateMusicApplier.LJFF(interfaceC741680SwNR5.getData(), f);
        }
        if (z) {
            this.z4 = f;
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        boolean zBooleanValue;
        int i;
        Boolean bool;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (action instanceof C1373260ljN) {
            Map<String, Object> map = ((C1373260ljN) action).LIZIZ;
            Object obj = null;
            if (map != null) {
                obj = map.get("slide_slip_bottom_sticker_ui_area_key_with_anim");
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                i = 2;
            } else {
                i = -1;
            }
            LLLLLLLZIL("switch_to_other_panel", true, false, true, i);
        }
        return false;
    }

    public static final void A1(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, AVMusic aVMusic) {
        float f;
        if (infiniSlideSlipBottomStickerComponent.getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolumeDisable()) {
            return;
        }
        if (VolumeAdjustmentOpt.LIZ() && !CreationReviewerExtKt.LLIILII(infiniSlideSlipBottomStickerComponent.getCreationData())) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = infiniSlideSlipBottomStickerComponent.M4;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = infiniSlideSlipBottomStickerComponent.d1().r5();
        }
        PackEditorRuntime editor = interfaceC741680SwNR5.getEditor();
        if (aVMusic == null) {
            f = infiniSlideSlipBottomStickerComponent.z4;
        } else {
            f = 0.0f;
        }
        editor.LJI().f5(f);
        if (VolumeAdjustmentOpt.LIZ()) {
            GenericTemplateMusicApplier.LJFF(interfaceC741680SwNR5.getData(), f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.creationkit.jni.NPApplyTarget E0(com.bytedance.ies.nle.editor_jni.NLEModel r6, com.ss.android.ugc.aweme.sticker.template.GenericTemplate r7) {
        /*
            r5 = this;
            com.bytedance.creationkit.jni.NPApplyTarget r3 = new com.bytedance.creationkit.jni.NPApplyTarget
            r3.<init>(r6)
            r4 = 1
            r3.setEnableCloneSlots(r4)
            com.bytedance.creationkit.jni.NPFILLMODE r0 = com.bytedance.creationkit.jni.NPFILLMODE.NPCrop
            r3.setNPFillMode(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r1 = r5.n1()
            if (r1 == 0) goto L56
            java.lang.String r0 = r1.getFromMVId()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L6b
            java.lang.String r1 = r1.getFromMVId()
            if (r7 == 0) goto L69
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r7.getGenericTemplateModel()
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.getTemplate_id()
        L2e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6b
            r0 = 1
        L35:
            r3.setLoopDecode(r0)
            X.0eZi r2 = X.C1098190eZi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "flexibleSlots -- set loopDecode to "
            r1.append(r0)
            boolean r0 = r3.getLoopDecode()
            r1.append(r0)
            java.lang.String r0 = " before apply genericTemplate"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
        L56:
            boolean r0 = r5.s1()
            if (r0 == 0) goto L5f
            r3.setUseTemplateCanvasRatio(r4)
        L5f:
            boolean r0 = com.ss.android.ugc.aweme.template.ExtensionKt.LJIIJ()
            if (r0 == 0) goto L68
            r3.setEnableMattingSlotAdapt(r4)
        L68:
            return r3
        L69:
            r0 = 0
            goto L2e
        L6b:
            r0 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.E0(com.bytedance.ies.nle.editor_jni.NLEModel, com.ss.android.ugc.aweme.sticker.template.GenericTemplate):com.bytedance.creationkit.jni.NPApplyTarget");
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) throws Resources.NotFoundException {
        Object obj;
        Boolean bool;
        Object obj2;
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (action instanceof C1373400ljb) {
            C1373400ljb c1373400ljb = (C1373400ljb) action;
            Map<String, Object> map = c1373400ljb.LIZIZ;
            C768770Tyy c768770Tyy = null;
            if (map != null) {
                obj = map.get("slide_slip_bottom_sticker_ui_area_key_with_anim");
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            Map<String, Object> map2 = c1373400ljb.LIZIZ;
            if (map2 != null) {
                obj2 = map2.get("slide_slip_bottom_sticker_ui_area_key_panel_params");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof C768770Tyy) {
                c768770Tyy = (C768770Tyy) obj2;
            }
            if (bool != null && c768770Tyy != null) {
                boolean z = c768770Tyy.LIZ;
                boolean z2 = c768770Tyy.LIZIZ;
                boolean z3 = c768770Tyy.LIZJ;
                if (bool.booleanValue()) {
                    i = 2;
                } else {
                    i = -1;
                }
                LLLLLLLZIL(c768770Tyy.LJ, z, z2, z3, i);
            }
        }
        return false;
    }

    public final void V1(Effect effect, TaskStatus taskStatus) {
        String template_id;
        this.v1 = taskStatus;
        if (effect != null && taskStatus != null) {
            if (effect instanceof GenericTemplate) {
                GenericTemplate genericTemplate = (GenericTemplate) effect;
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                String template_id2 = null;
                if (genericTemplateModel != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                if (!Intrinsics.areEqual(template_id, taskStatus.getTemplateId())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePreprocessStatus: id error id1=");
                    CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                    if (genericTemplateModel2 != null) {
                        template_id2 = genericTemplateModel2.getTemplate_id();
                    }
                    sb.append(template_id2);
                    sb.append(", id2=");
                    sb.append(taskStatus.getTemplateId());
                    StringBuilderCache.release(sb);
                    return;
                }
            }
            if (!C0U83.LIZJ(effect) && !C0U83.LIZLLL(effect)) {
                o1().showOrHidePreprocessFailedView(false);
            } else {
                o1().updatePreprocessDataWithVideoTemplate(taskStatus);
            }
        }
    }

    public final void S1(final String str, final String str2) {
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        List<InfiniClipOriginalData> originDataList;
        PixelMaterialGCC pixelMaterialGCC;
        InfiniPackData data2;
        List<InfiniClipOriginalData> originDataList2;
        PixelMaterialGCC pixelMaterialGCC2;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLETrack nLETrack;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        if (Intrinsics.areEqual(str, str2)) {
            return;
        }
        NLEModel nLEModelLJIIIZ = d1().r5().getEditor().LIZ.LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null && (nLETrack = (NLETrack) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJL, 0)) != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                it.next().LJJJJJ();
                ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigcClearAll");
            }
        }
        Pair<String, ? extends List<PixelMaterialGCC>> pair = this.G2;
        if (pair != null) {
            if (Intrinsics.areEqual(str, pair.getFirst())) {
                InterfaceC741680SwN interfaceC741680SwN2 = this.M4;
                if (interfaceC741680SwN2 != null && (data2 = interfaceC741680SwN2.getData()) != null && (originDataList2 = data2.getOriginDataList()) != null) {
                    int i = 0;
                    for (Object obj : originDataList2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) obj;
                        List<PixelMaterialGCC> second = pair.getSecond();
                        if (second != null && (pixelMaterialGCC2 = (PixelMaterialGCC) CollectionsKt___CollectionsKt.getOrNull(second, i)) != null && pixelMaterialGCC2.getNeedPrepare() && pixelMaterialGCC2.getOriginPath().length() != 0 && FileUtils.LIZJ(pixelMaterialGCC2.getOriginPath())) {
                            final String clipUUID = infiniClipOriginalData.getClipUUID();
                            final String originPath = pixelMaterialGCC2.getOriginPath();
                            ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$updateFilePath$reallyUpdatePath$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    InterfaceC741680SwN interfaceC741680SwN3 = this.this$0.M4;
                                    if (interfaceC741680SwN3 != null) {
                                        interfaceC741680SwN3.LJIIIZ(clipUUID, originPath, RenderBuz.GENERIC_TEMPLATE);
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("slide slip updateFilePath ");
                                    sb.append(str);
                                    sb.append(' ');
                                    sb.append(str2);
                                    sb.append(" r");
                                    sb.append(clipUUID);
                                    sb.append(' ');
                                    sb.append(originPath);
                                    C545170LJo.LIZ(StringBuilderCache.release(sb));
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                        i = i2;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), str2) && (interfaceC741680SwN = this.M4) != null && (data = interfaceC741680SwN.getData()) != null && (originDataList = data.getOriginDataList()) != null) {
                int i3 = 0;
                for (Object obj2 : originDataList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) obj2;
                    List<PixelMaterialGCC> second2 = pair.getSecond();
                    if (second2 != null && (pixelMaterialGCC = (PixelMaterialGCC) CollectionsKt___CollectionsKt.getOrNull(second2, i3)) != null && pixelMaterialGCC.getNeedPrepare() && pixelMaterialGCC.getPreparePath().length() != 0 && FileUtils.LIZJ(pixelMaterialGCC.getPreparePath())) {
                        final String clipUUID2 = infiniClipOriginalData2.getClipUUID();
                        final String preparePath = pixelMaterialGCC.getPreparePath();
                        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$updateFilePath$reallyUpdatePath$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                InterfaceC741680SwN interfaceC741680SwN3 = this.this$0.M4;
                                if (interfaceC741680SwN3 != null) {
                                    interfaceC741680SwN3.LJIIIZ(clipUUID2, preparePath, RenderBuz.GENERIC_TEMPLATE);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("slide slip updateFilePath ");
                                sb.append(str);
                                sb.append(' ');
                                sb.append(str2);
                                sb.append(" r");
                                sb.append(clipUUID2);
                                sb.append(' ');
                                sb.append(preparePath);
                                C545170LJo.LIZ(StringBuilderCache.release(sb));
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    i3 = i4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U1(com.ss.android.ugc.effectmanager.effect.model.Effect r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.U1(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, boolean):void");
    }

    public static void I0(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, long j, MaterialFeatureSource materialFeatureSource, int i) {
        MaterialFeatureSource materialFeatureSource2 = materialFeatureSource;
        if ((i & 4) != 0) {
            materialFeatureSource2 = MaterialFeatureSource.Preset;
        }
        infiniSlideSlipBottomStickerComponent.getClass();
        if (!C0UB7.LIZIZ(infiniSlideSlipBottomStickerComponent.getCreationData())) {
            infiniSlideSlipBottomStickerComponent.p1().setNeedRefresh(true);
            if (infiniSlideSlipBottomStickerComponent.oj1() != null) {
                infiniSlideSlipBottomStickerComponent.p1().fetchForceInsertEffects();
            }
        }
        LiveData<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>> liveDataGenericTemplateMixSortFetchSticker = infiniSlideSlipBottomStickerComponent.p1().genericTemplateMixSortFetchSticker(new GenericTemplateFetcherRequest(false, null, false, j, 0L, materialFeatureSource2, null, 1307));
        AObjectS149S0100000_9 aObjectS149S0100000_9 = infiniSlideSlipBottomStickerComponent.U4;
        if (aObjectS149S0100000_9 != null) {
            Intrinsics.checkNotNull(aObjectS149S0100000_9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData>>>");
        } else {
            aObjectS149S0100000_9 = new AObjectS149S0100000_9(infiniSlideSlipBottomStickerComponent, 27);
            infiniSlideSlipBottomStickerComponent.U4 = aObjectS149S0100000_9;
        }
        if (liveDataGenericTemplateMixSortFetchSticker != null) {
            liveDataGenericTemplateMixSortFetchSticker.removeObserver(aObjectS149S0100000_9);
            liveDataGenericTemplateMixSortFetchSticker.observe(infiniSlideSlipBottomStickerComponent.k, aObjectS149S0100000_9);
        }
    }

    public static void O1(final InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, Effect effect, final Function1 function1, int i) {
        GenericTemplate genericTemplate;
        final GenericTemplate genericTemplate2;
        if ((i & 4) != 0) {
            function1 = AFLambdaS375S0000000_18.get$arr$(221);
        }
        final InterfaceC741680SwN interfaceC741680SwNR5 = infiniSlideSlipBottomStickerComponent.M4;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = infiniSlideSlipBottomStickerComponent.d1().r5();
        }
        Effect effect2 = infiniSlideSlipBottomStickerComponent.o4;
        String template_id = null;
        if (effect2 != null) {
            genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2);
        } else {
            genericTemplate = null;
        }
        if (effect != null) {
            genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        } else {
            genericTemplate2 = null;
        }
        infiniSlideSlipBottomStickerComponent.YD0(genericTemplate2);
        if (genericTemplate2 != null) {
            TemplateStage templateStage = TemplateStage.START_APPLY;
            CKGenericTemplateModel genericTemplateModel = genericTemplate2.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            }
            NoteMobUtils.LJJJJLL(templateStage, template_id, false, 0, false, false, null, 476);
        }
        ObjectContainer objectContainer = infiniSlideSlipBottomStickerComponent.b;
        Activity activityLJ = C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        C0U7M.LIZIZ(C0R66.LJ(objectContainer, (ComponentActivity) activityLJ, false), interfaceC741680SwNR5, infiniSlideSlipBottomStickerComponent.b).LIZ(genericTemplate, genericTemplate2, new InterfaceC771180U6v() { // from class: X.0U7R
            @Override // X.InterfaceC771180U6v
            public final void LJI() {
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZ() {
                this.LIZ.Q0().LJJI(genericTemplate2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZIZ() {
                this.LIZ.Q0().LJJIJ(genericTemplate2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZJ() {
                this.LIZ.Q0().LJJIII(genericTemplate2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LJFF() {
                this.LIZ.Q0().LJJIIJ(genericTemplate2, System.currentTimeMillis());
            }

            @Override // X.InterfaceC771180U6v
            public final void LIZLLL(PixelApplyException pixelApplyException) {
                String template_id2;
                CKGenericTemplateModel genericTemplateModel2;
                TemplateStage templateStage2 = TemplateStage.APPLY_FINISH;
                GenericTemplate genericTemplate3 = genericTemplate2;
                if (genericTemplate3 != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                    template_id2 = genericTemplateModel2.getTemplate_id();
                } else {
                    template_id2 = null;
                }
                NoteMobUtils.LJJJJLL(templateStage2, template_id2, false, 0, false, false, null, 492);
                this.LIZ.YD0(null);
                InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = this.LIZ;
                infiniSlideSlipBottomStickerComponent2.w4 = null;
                EditEffectPanelPerfMonitor.LJIILL(infiniSlideSlipBottomStickerComponent2.Q0(), genericTemplate2, System.currentTimeMillis(), pixelApplyException.getCode(), pixelApplyException.getMsg(), null, 48);
                EditSlideGenericPerfMonitor.LIZIZ(genericTemplate2, pixelApplyException.getCode(), pixelApplyException.getMsg());
                function1.invoke(Boolean.FALSE);
            }

            /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0123  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0127  */
            @Override // X.InterfaceC771180U6v
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.InterfaceC741680SwN r13, boolean r14) {
                /*
                    Method dump skipped, instructions count: 301
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0U7R.LJ(X.0SwN, boolean):void");
            }
        }, false);
    }

    public static final boolean K1(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, GenericTemplate genericTemplate, GenericTemplate genericTemplate2, boolean z) {
        boolean z2;
        String template_id;
        String template_id2;
        String str;
        TaskStatus task;
        TaskStatus task2;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        SlideGenericTemplateModel slideGenericTemplateModelN1 = infiniSlideSlipBottomStickerComponent.n1();
        boolean z3 = true;
        if (slideGenericTemplateModelN1 != null && slideGenericTemplateModelN1.isApplied()) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSlideSlipBottomStickerComponent(AbstractC2274651Dts parentScene, LifecycleOwner lifecycleOwner, List<String> filterEffectIds, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(filterEffectIds, "filterEffectIds");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = parentScene;
        this.k = lifecycleOwner;
        this.l = filterEffectIds;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f13305m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS849S0100000_18(this, 554));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS849S0100000_18(this, 552));
        this.o = new C732100Sgv(new InfiniSlideSlipBottomStickerComponent$trackChangeSynchronizer$1(this));
        this.p = new LinkedHashMap();
        this.q = C680170QfM.LIZIZ(this.b, C0GOD.class);
        this.r = C680170QfM.LIZIZ(this.b, InterfaceC760660Tlt.class);
        this.s = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.f13306t = C680170QfM.LIZIZ(this.b, InterfaceC767530Twy.class);
        C680170QfM.LIZIZ(this.b, InterfaceC748010TFs.class);
        this.u = C680170QfM.LIZIZ(this.b, InterfaceC731710SgI.class);
        this.v = C680170QfM.LIZIZ(this.b, C0U8O.class);
        this.w = C680170QfM.LIZIZ(this.b, InterfaceC429780GmT.class);
        this.x = C680170QfM.LIZIZ(this.b, C0GNE.class);
        this.y = C680170QfM.LIZIZ(this.b, InterfaceC730710Seg.class);
        this.z = C680170QfM.LIZIZ(this.b, InterfaceC771550U8g.class);
        this.A = C680170QfM.LIZIZ(this.b, InterfaceC717540RyX.class);
        this.B = C680170QfM.LIZIZ(this.b, InterfaceC769300Tzp.class);
        this.C = C680170QfM.LIZ(this.b, InterfaceC729650Scy.class);
        this.D = C680170QfM.LIZ(this.b, CreationData.class);
        this.E = C680170QfM.LIZ(this.b, InfiniGesturesApi.class);
        this.F = C680170QfM.LIZIZ(this.b, C0UCM.class);
        this.G = C680170QfM.LIZ(this.b, InterfaceC771110U6o.class);
        C680170QfM.LIZIZ(this.b, InfiniFilterApi.class);
        this.H = C680170QfM.LIZIZ(this.b, C0SHF.class);
        this.I = C680170QfM.LIZIZ(this.b, InterfaceC771740U8z.class);
        this.f13301J = C680170QfM.LIZIZ(this.b, InterfaceC771530U8e.class);
        this.K = C680170QfM.LIZIZ(this.b, C0SH7.class);
        this.L = C680170QfM.LIZIZ(this.b, InterfaceC725620SRp.class);
        this.M = C680170QfM.LIZIZ(this.b, C0SMM.class);
        this.N = C680170QfM.LIZIZ(this.b, InterfaceC731390Sfm.class);
        this.f13302O = C680170QfM.LIZIZ(this.b, C0UCF.class);
        this.P = C680170QfM.LIZIZ(this.b, InterfaceC761440Tn9.class);
        this.Q = C680170QfM.LIZIZ(this.b, InterfaceC771640U8p.class);
        C680170QfM.LIZIZ(this.b, InterfaceC771650U8q.class);
        this.R = C680170QfM.LIZIZ(this.b, C0SGT.class);
        C680170QfM.LIZIZ(this.b, InfiniMusicPanelComponentApi.class);
        this.T = C680170QfM.LIZ(this.b, EditStickerAdaptApi.class);
        this.U = C680170QfM.LIZIZ(this.b, PixTemplateApi.class);
        this.V = C680170QfM.LIZIZ(this.b, InterfaceC756950Tfu.class);
        C680170QfM.LIZIZ(this.b, C0TSE.class);
        this.W = C680170QfM.LIZIZ(this.b, InterfaceC740260Su5.class);
        this.f13303X = C680170QfM.LIZIZ(this.b, IStickerMob.class);
        this.f13304Y = new C694510R5y<>();
        this.Z = CreationReviewerExtKt.z(getCreationData());
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 570));
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 517));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 516));
        this.u1 = true;
        this.x1 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(574));
        Boolean bool = Boolean.FALSE;
        this.C1 = new MutableLiveData<>(bool);
        this.H1 = new MutableLiveData<>(bool);
        this.L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 560));
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 542));
        this.V1 = true;
        this.b2 = new MutableLiveData<>(bool);
        this.g2 = new MutableLiveData<>(bool);
        this.p2 = "InfiniSlideSlipBottomStickerComponent";
        C680170QfM.LIZIZ(this.b, C0SMM.class);
        this.u2 = true;
        this.v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 526));
        this.x2 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(575));
        this.y2 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(576));
        this.C2 = true;
        this.H2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 527));
        this.P2 = new ArrayList();
        this.T2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 531));
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS534S0200000_9(this, diContainer, 98));
        this.o3 = C680170QfM.LIZIZ(this.b, InterfaceC771620U8n.class);
        this.G3 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 525));
        this.H3 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 548));
        this.P3 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(579));
        this.b4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 539));
        this.k4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 550));
        this.m4 = new ALambdaS902S0100000_18(this, 562);
        this.n4 = "";
        this.q4 = new C692300Qyv<>(null);
        this.r4 = new C694510R5y<>();
        this.s4 = new C694510R5y<>();
        this.t4 = new C694510R5y<>();
        this.u4 = new C694510R5y<>();
        this.v4 = new C694510R5y<>();
        this.y4 = "";
        this.z4 = 1.0f;
        this.A4 = 1.0f;
        this.B4 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(578));
        this.D4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 553));
        this.E4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.F4 = this;
        this.G4 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(577));
        this.H4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 541));
        this.I4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 536));
        this.J4 = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(769));
        this.K4 = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
        this.L4 = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 347));
        this.N4 = true;
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 558));
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 559));
        this.Q4 = new HashSet<>();
        this.S4 = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
        this.T4 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 452));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void N0(com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r12, com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest r13, boolean r14, int r15, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData r16) {
        /*
            kotlin.jvm.internal.ALambdaS4S0211000_18 r6 = new kotlin.jvm.internal.ALambdaS4S0211000_18
            r11 = 1
            r10 = r15
            r9 = r14
            r7 = r13
            r8 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r0 = "tools_edit_generic_template_fetch_list_perf"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r6)
            kotlin.jvm.internal.ALambdaS20S0310000_9 r1 = new kotlin.jvm.internal.ALambdaS20S0310000_9
            r6 = 4
            r5 = r16
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "edit_slide_slip_receive_generic_templates"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.getCreationData()
            boolean r0 = r0.fromDraft()
            if (r0 != 0) goto Le6
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r8.n1()
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel r0 = r0.getMvMobModel()
            if (r0 == 0) goto Le6
            java.util.List r14 = r0.getFromSoftMvIds()
            java.lang.String r10 = r0.getFromSoftMvSource()
            java.util.List r7 = r0.getFromSoftMvIds()
            if (r5 == 0) goto Lb7
            java.util.HashMap r0 = r5.getData_map()
            if (r0 == 0) goto Lb7
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L56:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList r0 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList) r0
            java.util.List r0 = r0.getTemplate()
            if (r0 != 0) goto L72
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L72:
            kotlin.collections.CollectionsKt.addAll(r2, r0)
            goto L56
        L76:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lb7
            if (r7 == 0) goto Lb7
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Lb7
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r2.iterator()
        L8d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r4 = r5.next()
            r3 = r4
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r3 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel) r3
            long r1 = r3.getType()
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.LIZIZ(r0)
            if (r0 == 0) goto L8d
            java.lang.String r0 = r3.getTemplate_id()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r7, r0)
            if (r0 == 0) goto L8d
            r6.add(r4)
            goto L8d
        Lb7:
            r9 = 0
            goto Lbd
        Lb9:
            int r9 = r6.size()
        Lbd:
            java.lang.String r11 = "slide_bar"
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto Lcf
            java.lang.String r12 = r0.getShootWay()
            if (r12 != 0) goto Ld1
        Lcf:
            java.lang.String r12 = ""
        Ld1:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r13 = r0.getCreationId()
            if (r13 != 0) goto Le3
            java.lang.String r13 = X.C500380Jd3.LIZ()
        Le3:
            com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor.LJIIJJI(r9, r10, r11, r12, r13, r14)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.N0(com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent, com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest, boolean, int, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0478 A[PHI: r6
      0x0478: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v6 java.lang.String) binds: [B:170:0x0476, B:168:0x0473] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0484 A[PHI: r6
      0x0484: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String), (r6v5 java.lang.String) binds: [B:170:0x0476, B:172:0x047c, B:174:0x0482] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource, com.ss.android.ugc.effectmanager.effect.model.Effect] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLZIL(java.lang.String r85, boolean r86, boolean r87, boolean r88, int r89) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent.LLLLLLLZIL(java.lang.String, boolean, boolean, boolean, int):void");
    }
}
