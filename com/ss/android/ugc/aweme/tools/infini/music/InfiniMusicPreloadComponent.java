package com.ss.android.ugc.aweme.tools.infini.music;

import X.AbstractC720850S9g;
import X.AbstractC722690SGi;
import X.AnonymousClass0199;
import X.C098S;
import X.C0SG1;
import X.C0SG2;
import X.C0SG3;
import X.C0SG5;
import X.C0SH7;
import X.C0SHF;
import X.C0SPH;
import X.C0TRM;
import X.C0TXP;
import X.C0UC9;
import X.C0UD0;
import X.C1AOH;
import X.C1DWL;
import X.C1G59;
import X.C2259911DQs;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C432510Gqs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C699970RQy;
import X.C708640RkB;
import X.C720860S9h;
import X.C720890S9k;
import X.C721060SAb;
import X.C722500SFp;
import X.C722540SFt;
import X.C722550SFu;
import X.C723090SHw;
import X.C730780Sen;
import X.InterfaceC1882870yzK;
import X.InterfaceC2259851DQm;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC722480SFn;
import X.InterfaceC725620SRp;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC740260Su5;
import X.InterfaceC756950Tfu;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS14S0310000_17;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseRecomConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.musicStream.DraftRestoreDownloadMusicMobHelper;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.property.TemplateFollowupInheritMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.template.MultiMaterialMusicBeatTemplateOptiLoading;
import com.ss.android.ugc.aweme.template.MultiMaterialMusicBeatTemplateTestMusicId;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicMobHelper;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS23S0310000_17;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class InfiniMusicPreloadComponent extends LogicComponent<InfiniMusicPreloadApi> implements InfiniMusicPreloadApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] E;
    public final MutableLiveData<C722540SFt> A;
    public final MutableLiveData<C722540SFt> B;
    public boolean C;
    public AbstractC720850S9g D;
    public final ObjectContainer a;
    public final InfiniMusicPreloadComponent b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13418m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final Lazy r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public long f13419t;
    public Integer u;
    public Boolean v;
    public boolean w;
    public boolean x;
    public final Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> y;
    public final String z;

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void EU() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final AbstractC720850S9g Ve1() {
        return this.D;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.z;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final MutableLiveData kX() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final MutableLiveData tF() {
        return this.A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03df A[LOOP:7: B:151:0x03d9->B:153:0x03df, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0311 A[EDGE_INSN: B:384:0x0311->B:122:0x0311 BREAK  A[LOOP:4: B:117:0x02db->B:387:0x02db], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0167  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ss.android.ugc.aweme.shortvideo.AVMusic] */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 2167
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent.onCreate():void");
    }

    public final C0SH7 B0() {
        return (C0SH7) this.c.getValue(this, E[0]);
    }

    public final InfiniWindowsPreviewApi D0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, E[2]);
    }

    public final InterfaceC756950Tfu E0() {
        return (InterfaceC756950Tfu) this.n.getValue(this, E[10]);
    }

    public final InterfaceC729650Scy F0() {
        return (InterfaceC729650Scy) this.i.getValue(this, E[7]);
    }

    public final C0SHF I0() {
        return (C0SHF) this.h.getValue(this, E[6]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f13418m.getValue(this, E[9]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.s.clear();
    }

    public final C0SPH u0() {
        return (C0SPH) this.f.getValue(this, E[3]);
    }

    public final InfiniAudioModel x0() {
        return (InfiniAudioModel) this.r.getValue();
    }

    public final C708640RkB A0() {
        String shootWay;
        String strLJJIL = CreationReviewerExtKt.LJJIL(getCreationData());
        String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(getCreationData());
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        String enterFrom = null;
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        EditReportModel editReportModel2 = getCreationData().getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        }
        return new C708640RkB(strLJJIL, strLJJIJLIJ, shootWay, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void m0() {
        C722540SFt value = this.A.getValue();
        if (value != null && value.LIZ == InfiniMusicPreloadApi.LoadState.LOADING) {
            this.A.setValue(new C722540SFt(InfiniMusicPreloadApi.LoadState.CANCEL, null, null, 6));
        }
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void KM0() {
        C723090SHw musicInfo;
        AVMusic aVMusic;
        C722540SFt value = this.A.getValue();
        if (value != null && value.LIZ() && (musicInfo = E0().getMusicInfo()) != null && (aVMusic = musicInfo.LIZ) != null && aVMusic.getMusicPriority() == -20) {
            this.A.setValue(new C722540SFt(InfiniMusicPreloadApi.LoadState.CANCEL, null, null, 6));
            InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class);
            if (infiniMusicPanelComponentApi != null) {
                infiniMusicPanelComponentApi.xV(null, C0SG2.LIZ, null);
            } else {
                B0().Rq0(null, true);
                E0().LJIIJ(null, C0SG2.LIZ);
            }
        }
    }

    public final Observable<List<AVMusic>> N0() {
        HashMap<String, String> map = new HashMap<>();
        map.put("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
        map.put("channel_id", "101");
        map.put("creation_id", getCreationData().getEditContextModel().getCreationId());
        map.put("recommend_extra", InfiniMusicMobHelper.LIZ(getCreationData(), null, null, null));
        return C2268221DjV.LIZ().LJLJLLL().LJIILL(map, true, F0().bq());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void lM0() {
        CompositeDisposable compositeDisposable = this.s;
        IAIChooseMusicManager iAIChooseMusicManagerLJJIII = MusicServiceV2Impl.LIZJ().LJJIII();
        long playDuration = B0().getPlayDuration();
        String strLJJIL = CreationReviewerExtKt.LJJIL(getCreationData());
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        compositeDisposable.add(iAIChooseMusicManagerLJJIII.LIZLLL(playDuration, true, strLJJIL, creationId, F0().bq(), F0().UW0(), MapsKt__MapsKt.hashMapOf(TuplesKt.to("recommend_extra", InfiniMusicMobHelper.LIZ(getCreationData(), null, null, null)))).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 525), 18)));
        lu(this.D.LIZ(C720860S9h.LIZIZ));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "infiniDealerApi", "getInfiniDealerApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "advancedEditApi", "getAdvancedEditApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "genericTemplateApi", "getGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniMusicPreloadComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void eC0(AVMusic aVMusic) {
        if (aVMusic != null) {
            O0(aVMusic, this.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void lu(AbstractC720850S9g abstractC720850S9g) {
        Intrinsics.checkNotNullParameter(abstractC720850S9g, "<set-?>");
        this.D = abstractC720850S9g;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void JT(String targetId) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Q0(targetId, this.y);
    }

    public final void V0(boolean z) {
        if (((Boolean) MultiMaterialMusicBeatTemplateOptiLoading.LIZ.getValue()).booleanValue()) {
            whenReady(this, C0UC9.class, new ALambdaS28S0010000_18(z, 13));
        }
    }

    public InfiniMusicPreloadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(785));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(507));
        this.f13418m = C680170QfM.LIZ(diContainer, CreationData.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.o = C680170QfM.LIZIZ(diContainer, InfiniScenario.class);
        C680170QfM.LIZIZ(diContainer, C0TXP.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0UC9.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 611));
        this.s = new CompositeDisposable();
        this.y = new ALambdaS1004S0100000_17(this, 3);
        this.z = "InfiniMusicPreloadComponent";
        InfiniMusicPreloadApi.LoadState loadState = InfiniMusicPreloadApi.LoadState.IDLE;
        this.A = new MutableLiveData<>(new C722540SFt(loadState, null, null, 6));
        this.B = new MutableLiveData<>(new C722540SFt(loadState, null, null, 6));
        this.D = C720890S9k.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4 A[PHI: r10
      0x00d4: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:36:0x00d2, B:34:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T0(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r32) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent.T0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[PHI: r8
      0x002e: PHI (r8v10 java.lang.Object) = (r8v9 java.lang.Object), (r8v0 java.lang.Object) binds: [B:58:0x0177, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(kotlin.coroutines.Continuation<? super X.C428700Gkj> r18) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent.z0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void O0(AVMusic aVMusic, Function3<? super AVMusic, ? super Boolean, ? super AbstractC722690SGi, Unit> function3) {
        InterfaceC756950Tfu interfaceC756950TfuE0 = E0();
        C0SG3 c0sg3 = C0SG3.LIZ;
        interfaceC756950TfuE0.LJIIJ(aVMusic, c0sg3);
        if (function3 != null) {
            function3.invoke(aVMusic, Boolean.FALSE, c0sg3);
        }
        x0().getMusicModel().setPresetMusicSource(1);
    }

    public final void Q0(String str, Function3<? super AVMusic, ? super Boolean, ? super AbstractC722690SGi, Unit> function3) {
        V0(true);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        Lazy lazy = MultiMaterialMusicBeatTemplateTestMusicId.LIZ;
        if (loaderUtil.isNotNullOrEmpty((String) lazy.getValue())) {
            str = (String) lazy.getValue();
        }
        CompositeDisposable compositeDisposable = this.s;
        Intrinsics.checkNotNull(str);
        compositeDisposable.add(Qp0(str, null).doOnSubscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 523), 18)).doOnError(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 524), 18)).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(this, (InfiniMusicPreloadComponent) function3, (Function3<? super AVMusic, ? super Boolean, ? super AbstractC722690SGi, Unit>) 325), 18), new AConsumerS104S0100000_17(new ALambdaS893S0100000_9(this, 970), 18)));
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0190  */
    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.ss.android.ugc.aweme.shortvideo.AVMusic> Qp0(java.lang.String r21, final java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent.Qp0(java.lang.String, java.lang.String):io.reactivex.Observable");
    }

    public final void U0(AVMusic aVMusic, boolean z, AbstractC722690SGi abstractC722690SGi) {
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.AI, aVMusic, null);
        this.A.setValue(C722500SFp.LIZLLL(new C722550SFu(aVMusic, z, abstractC722690SGi)));
        MusicServiceV2Impl.LIZJ().LJIJJ().LIZLLL(E0().getData().getAudioData().getMusicModel().getMusicSelectedFrom(), C1DWL.LIZIZ(aVMusic));
    }

    public final void P0(AVMusic aVMusic, boolean z, AbstractC722690SGi abstractC722690SGi) {
        C694510R5y<TaskStatus> c694510R5yEO;
        Boolean boolValueOf;
        InfiniEditEffectData editPageEffectData;
        DynamicTemplateInfo dynamicTemplateInfo;
        if (((Boolean) MultiMaterialMusicBeatTemplateOptiLoading.LIZ.getValue()).booleanValue() && CreationReviewerExtKt.w0(getCreationData())) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null) {
                boolValueOf = Boolean.valueOf(dynamicTemplateInfo.isUsingDynamicTemplate());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                whenReady(this, C0UD0.class, new ALambdaS23S0310000_17(this, aVMusic, z, abstractC722690SGi, 1));
                return;
            }
        }
        if (TemplateFollowupInheritMusic.LIZ() && CreationReviewerExtKt.u(getCreationData()) && getCreationData().isAigcTemplate()) {
            InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.q.getValue(this, E[14]);
            if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null) {
                c694510R5yEO.observe(this, new AObjectS14S0310000_17(this, aVMusic, z, abstractC722690SGi, 2));
                return;
            }
            return;
        }
        U0(aVMusic, z, abstractC722690SGi);
    }

    public final void t0(final AVMusic aVMusic, final boolean z, final Function3<? super AVMusic, ? super Boolean, ? super AbstractC722690SGi, Unit> function3) {
        String strLIZIZ;
        AbstractC722690SGi abstractC722690SGi;
        String strLIZJ;
        AbstractC722690SGi abstractC722690SGi2;
        String strLIZJ2;
        String urlKey;
        if (aVMusic == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
        String urlKey2 = null;
        if (interfaceC2259851DQmLJ != null) {
            UrlModel urlModel = aVMusic.playUrl;
            if (urlModel != null) {
                strLIZJ2 = C2259911DQs.LIZJ(urlModel);
            } else {
                strLIZJ2 = null;
            }
            UrlModel urlModel2 = aVMusic.playUrl;
            if (urlModel2 != null) {
                urlKey = urlModel2.getUrlKey();
            } else {
                urlKey = null;
            }
            strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZJ2, urlKey);
        } else {
            strLIZIZ = null;
        }
        if (loaderUtil.isNotNullOrEmpty(strLIZIZ)) {
            ToolsLogUtil.i(C432510Gqs.LIZIZ, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : file exist ===");
            C730780Sen c730780Sen = C730780Sen.LIZ;
            UrlModel urlModel3 = aVMusic.playUrl;
            if (urlModel3 != null) {
                strLIZJ = C2259911DQs.LIZJ(urlModel3);
            } else {
                strLIZJ = null;
            }
            UrlModel urlModel4 = aVMusic.playUrl;
            if (urlModel4 != null) {
                urlKey2 = urlModel4.getUrlKey();
            }
            String strLJFF = c730780Sen.LJFF(strLIZJ, urlKey2);
            aVMusic.path = strLJFF;
            aVMusic.duration = C721060SAb.LIZ(aVMusic, strLJFF);
            Boolean bool = Boolean.TRUE;
            if (z) {
                abstractC722690SGi2 = C0SG1.LIZ;
            } else {
                abstractC722690SGi2 = C0SG5.LIZ;
            }
            function3.invoke(aVMusic, bool, abstractC722690SGi2);
            return;
        }
        if (Intrinsics.areEqual(x0().getMusicId(), aVMusic.getMusicId()) && loaderUtil.isNotNullOrEmpty(x0().getMusicFilePath()) && FileUtils.LIZJ(x0().getMusicFilePath())) {
            aVMusic.path = x0().getMusicFilePath();
            aVMusic.duration = C721060SAb.LIZ(aVMusic, x0().getMusicFilePath());
            Boolean bool2 = Boolean.TRUE;
            if (z) {
                abstractC722690SGi = C0SG1.LIZ;
            } else {
                abstractC722690SGi = C0SG5.LIZ;
            }
            function3.invoke(aVMusic, bool2, abstractC722690SGi);
            return;
        }
        if (MusicSupportStreamDownload.LIZ() && TTNetInit.getEffectiveConnectionType() >= C699970RQy.LIZ()) {
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream download when init : [name]:");
            sb.append(aVMusic.getName());
            C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : start stream download ===");
            InterfaceC2259851DQm interfaceC2259851DQmLJ2 = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ2 != null) {
                UrlModel urlModel5 = aVMusic.playUrl;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(InfiniMusicPreloadComponent.class.getSimpleName());
                sb2.append(":download");
                final boolean z2 = true;
                interfaceC2259851DQmLJ2.LIZJ(urlModel5, StringBuilderCache.release(sb2), new InterfaceC722480SFn() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$downloadMusic$3
                    @Override // X.InterfaceC722480SFn
                    public final void onStart() {
                        if (z) {
                            String musicId = aVMusic.getMusicId();
                            Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                            DraftRestoreDownloadMusicMobHelper.LIZLLL(musicId, true);
                        }
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void LIZ(final String str) {
                        final Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> function32 = function3;
                        final AVMusic aVMusic2 = aVMusic;
                        final boolean z3 = z;
                        final Ref.BooleanRef booleanRef2 = booleanRef;
                        final boolean z4 = z2;
                        final long j = jCurrentTimeMillis;
                        final InfiniMusicPreloadComponent infiniMusicPreloadComponent = this;
                        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$downloadMusic$3$onOpenResult$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                AbstractC722690SGi abstractC722690SGi3;
                                Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> function33 = function32;
                                AVMusic aVMusic3 = aVMusic2;
                                String str2 = str;
                                aVMusic3.path = str2;
                                aVMusic3.duration = C721060SAb.LIZ(aVMusic3, str2);
                                Boolean bool3 = Boolean.TRUE;
                                if (z3) {
                                    abstractC722690SGi3 = C0SG1.LIZ;
                                } else {
                                    abstractC722690SGi3 = C0SG5.LIZ;
                                }
                                function33.invoke(aVMusic3, bool3, abstractC722690SGi3);
                                booleanRef2.element = true;
                                String musicId = aVMusic2.getMusicId();
                                Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                                StickPointMobUtilsKt.LIZJ(musicId, String.valueOf(str), z4, System.currentTimeMillis() - j, true, infiniMusicPreloadComponent.A0());
                                if (z3) {
                                    String musicId2 = aVMusic2.getMusicId();
                                    Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                                    DraftRestoreDownloadMusicMobHelper.LIZJ(musicId2, true);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onFinish(String str) {
                        String musicId = aVMusic.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                        StickPointMobUtilsKt.LIZ(musicId, String.valueOf(str), z2, System.currentTimeMillis() - jCurrentTimeMillis, true, false, this.A0());
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onError(final String str, final String str2) {
                        final InfiniMusicPreloadComponent infiniMusicPreloadComponent = this;
                        final Ref.BooleanRef booleanRef2 = booleanRef;
                        final AVMusic aVMusic2 = aVMusic;
                        final boolean z3 = z2;
                        final long j = jCurrentTimeMillis;
                        final boolean z4 = z;
                        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$downloadMusic$3$onError$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                infiniMusicPreloadComponent.E0().LJIIJ(null, C0SG2.LIZ);
                                infiniMusicPreloadComponent.A.setValue(C722500SFp.LIZ(new Exception(str2)));
                                boolean z5 = booleanRef2.element;
                                StickPointMobUtilsKt.LIZIZ(aVMusic2.getMusicId(), String.valueOf(str), z5, System.currentTimeMillis() - j, z3, infiniMusicPreloadComponent.A0());
                                if (z4) {
                                    String musicId = aVMusic2.getMusicId();
                                    Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                                    DraftRestoreDownloadMusicMobHelper.LIZIZ(musicId, str2, true);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
            }
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : end stream download ===");
        } else {
            final boolean z3 = false;
            final boolean z4 = booleanRef.element;
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = true;
            Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.0Gqd
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<String> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
                    ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : start normal download ===");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("download when init : [name]:");
                    sb3.append(aVMusic.getName());
                    C1G59.LIZJ(c432510Gqs2, StringBuilderCache.release(sb3));
                    C0RQS c0rqs = (C0RQS) this.k.getValue();
                    Context contextLJFF = C2274291DtI.LJFF(this);
                    final AVMusic aVMusic2 = aVMusic;
                    final Ref.BooleanRef booleanRef3 = booleanRef2;
                    final boolean z5 = z;
                    c0rqs.LJJJLIIL(contextLJFF, aVMusic2, 6, true, new C1DR4() { // from class: X.0Gqc
                        @Override // X.C1DR4
                        public final void onStart() {
                            if (!booleanRef3.element) {
                                return;
                            }
                            if (z5) {
                                String musicId = aVMusic2.getMusicId();
                                Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                                DraftRestoreDownloadMusicMobHelper.LIZLLL(musicId, false);
                            }
                            ToolsLogUtil.i(C432510Gqs.LIZIZ, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : onStart normal download ===");
                        }

                        @Override // X.C1DR4
                        public final void onProgress(int i) {
                            if (!booleanRef3.element) {
                                return;
                            }
                            C432510Gqs c432510Gqs3 = C432510Gqs.LIZIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : normal download progress:");
                            sb4.append(i);
                            sb4.append(" ===");
                            ToolsLogUtil.i(c432510Gqs3, StringBuilderCache.release(sb4));
                        }

                        @Override // X.C1DR4
                        public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                            Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                            if (!booleanRef3.element) {
                                return;
                            }
                            emitter.onSuccess(musicFile);
                        }

                        @Override // X.C1DR4
                        public final void LIZIZ(Integer num, String str) {
                            if (!booleanRef3.element) {
                                return;
                            }
                            emitter.onError(new Exception(str));
                        }
                    });
                    ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : end normal download ===");
                }
            }).timeout(10L, TimeUnit.SECONDS, new SingleSource() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$normalDownloadMusic$result$2
                @Override // io.reactivex.SingleSource
                public final void subscribe(SingleObserver<? super String> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    final Ref.BooleanRef booleanRef3 = booleanRef2;
                    final InfiniMusicPreloadComponent infiniMusicPreloadComponent = this;
                    final AVMusic aVMusic2 = aVMusic;
                    final boolean z5 = z4;
                    final boolean z6 = z3;
                    final long j = jCurrentTimeMillis;
                    final boolean z7 = z;
                    ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$normalDownloadMusic$result$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                            booleanRef3.element = false;
                            ((C1AOH) infiniMusicPreloadComponent.k.getValue()).LJJJJIZL(aVMusic2.getMusicId());
                            String strLIZJ3 = null;
                            infiniMusicPreloadComponent.E0().LJIIJ(null, C0SG2.LIZ);
                            infiniMusicPreloadComponent.A.setValue(C722500SFp.LIZ(new Exception(C2274291DtI.LJ(infiniMusicPreloadComponent).getResources().getString(R.string.__res_0x7f112187))));
                            boolean z8 = z5;
                            String musicId = aVMusic2.getMusicId();
                            UrlModel urlModel6 = aVMusic2.playUrl;
                            if (urlModel6 != null) {
                                strLIZJ3 = C2259911DQs.LIZJ(urlModel6);
                            }
                            StickPointMobUtilsKt.LIZIZ(musicId, String.valueOf(strLIZJ3), z8, System.currentTimeMillis() - j, z6, infiniMusicPreloadComponent.A0());
                            if (z7) {
                                String string = C2274291DtI.LJ(infiniMusicPreloadComponent).getResources().getString(R.string.__res_0x7f112187);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniMusicPreloadComponent), string);
                                String musicId2 = aVMusic2.getMusicId();
                                Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                                DraftRestoreDownloadMusicMobHelper.LIZIZ(musicId2, string, false);
                            }
                            ToolsLogUtil.i(C432510Gqs.LIZIZ, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : normal download timeout ===");
                            return Unit.INSTANCE;
                        }
                    });
                }
            }).subscribe(new AConsumerS104S0100000_17(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$normalDownloadMusic$result$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    AbstractC722690SGi abstractC722690SGi3;
                    String strLIZJ3;
                    String str2 = str;
                    Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> function32 = function3;
                    AVMusic aVMusic2 = aVMusic;
                    aVMusic2.path = str2;
                    aVMusic2.duration = C721060SAb.LIZ(aVMusic2, str2);
                    Boolean bool3 = Boolean.TRUE;
                    if (z) {
                        abstractC722690SGi3 = C0SG1.LIZ;
                    } else {
                        abstractC722690SGi3 = C0SG5.LIZ;
                    }
                    function32.invoke(aVMusic2, bool3, abstractC722690SGi3);
                    String musicId = aVMusic.getMusicId();
                    Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                    UrlModel urlModel6 = aVMusic.playUrl;
                    if (urlModel6 != null) {
                        strLIZJ3 = C2259911DQs.LIZJ(urlModel6);
                    } else {
                        strLIZJ3 = null;
                    }
                    StickPointMobUtilsKt.LIZ(musicId, String.valueOf(strLIZJ3), z3, System.currentTimeMillis() - jCurrentTimeMillis, true, false, this.A0());
                    if (z) {
                        String musicId2 = aVMusic.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                        DraftRestoreDownloadMusicMobHelper.LIZJ(musicId2, false);
                    }
                    ToolsLogUtil.i(C432510Gqs.LIZIZ, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : normal download success ===");
                    return Unit.INSTANCE;
                }
            }, 18), new AConsumerS104S0100000_17(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$normalDownloadMusic$result$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    String strLIZJ3 = null;
                    this.this$0.E0().LJIIJ(null, C0SG2.LIZ);
                    this.this$0.A.setValue(C722500SFp.LIZ(new Exception(th2.getMessage())));
                    boolean z5 = z4;
                    String musicId = aVMusic.getMusicId();
                    UrlModel urlModel6 = aVMusic.playUrl;
                    if (urlModel6 != null) {
                        strLIZJ3 = C2259911DQs.LIZJ(urlModel6);
                    }
                    StickPointMobUtilsKt.LIZIZ(musicId, String.valueOf(strLIZJ3), z5, System.currentTimeMillis() - jCurrentTimeMillis, z3, this.this$0.A0());
                    if (z) {
                        String musicId2 = aVMusic.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                        DraftRestoreDownloadMusicMobHelper.LIZIZ(musicId2, th2.getMessage(), false);
                    }
                    ToolsLogUtil.i(C432510Gqs.LIZIZ, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.initMusic : normal download failed ===");
                    return Unit.INSTANCE;
                }
            }, 18)), "subscribe(...)");
        }
        this.A.setValue(C722500SFp.LIZIZ());
    }

    public final HashMap<String, String> s0(String str, String str2, String str3, String str4) {
        HashMap<String, String> map = new HashMap<>();
        map.put("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
        map.put("channel_id", "101");
        map.put("creation_id", getCreationData().getEditContextModel().getCreationId());
        if (C0TRM.LJI() && AnonymousClass0199.LIZ() && EditAutoLoadMusicUseRecomConfig.getValue().getEnable()) {
            TuplesKt.to("zip_uri", str);
        } else if (EditAutoLoadMusicUseRecomConfig.getValue().getEnable()) {
            TuplesKt.to("lab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("embedding_uri", str)));
        }
        map.put("recommend_extra", InfiniMusicMobHelper.LIZ(getCreationData(), str3, str2, str4));
        getCreationData().getEditorData().getAudioData().getMusicModel().setMusicRecTypeAutoLoad(1);
        return map;
    }
}
