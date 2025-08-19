package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C04G6;
import X.C0A26;
import X.C0G48;
import X.C0G4A;
import X.C0GJ3;
import X.C0GLM;
import X.C0GLR;
import X.C0GLS;
import X.C0GLT;
import X.C0GLV;
import X.C0GNE;
import X.C0GOD;
import X.C0GU1;
import X.C0GUF;
import X.C0RQX;
import X.C0SH7;
import X.C0U8H;
import X.C0U93;
import X.C1289670jYY;
import X.C1373250ljM;
import X.C1373290ljQ;
import X.C1373390lja;
import X.C1373490ljk;
import X.C1374920lm3;
import X.C1776250wDM;
import X.C1FDV;
import X.C1FE2;
import X.C1FE8;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301291Evk;
import X.C2307341FDd;
import X.C2318591FiY;
import X.C416920GGh;
import X.C417890GKa;
import X.C418080GKt;
import X.C418320GLr;
import X.C418540GMn;
import X.C445820HTl;
import X.C500380Jd3;
import X.C542850LAq;
import X.C677850Qbc;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C699860RQn;
import X.C712040Rpf;
import X.C712070Rpi;
import X.C722540SFt;
import X.C723090SHw;
import X.C725320SQl;
import X.C756220Tej;
import X.C759160TjT;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC418200GLf;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import Y.AConsumerS97S0100000_9;
import Y.ARunnableS47S1200000_50;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.property.AICreationEnableSuite;
import com.ss.android.ugc.aweme.property.AICreationMultipleStyles;
import com.ss.android.ugc.aweme.property.AICreationMultipleStylesExtraEffectCount;
import com.ss.android.ugc.aweme.property.AICreationMultipleStylesMaxRegenerateCount;
import com.ss.android.ugc.aweme.property.AICreationReducedRequestOptimization;
import com.ss.android.ugc.aweme.property.AICreationReducedRequestOptimizationConfig;
import com.ss.android.ugc.aweme.property.AICreationSuiteMaxCount;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCamera;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.setting.MobAigcFileDeleteExp;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationMultipleStylesSlotModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AISuiteSlotModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationExportProp$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationMultipleStylesSingleDownload$1;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.utils.AVChallengeUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS361S0000000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class InfiniAICreationComponent extends LogicComponent<C0GLT> implements C0GLT, InterfaceC680210QfQ, CoroutineScope, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] T2;
    public boolean A;
    public final Lazy B;
    public String C;
    public final InfiniAICreationComponent$actionConfig$1 C1;
    public final Function2<String, Map<String, String>, Unit> C2;
    public Effect D;
    public int E;
    public int F;
    public int G;
    public final Function1<Boolean, Unit> G2;
    public boolean H;
    public final CompositeDisposable H0;
    public boolean H1;
    public Long H2;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f13265J;
    public List<SlipEffect.SlipAIResult> K;
    public final HashMap<Integer, AICreationSlotState> L;
    public boolean L0;
    public final C0GLM L1;
    public final HashMap<Integer, Integer> M;
    public final HashMap<Integer, String> N;

    /* renamed from: O, reason: collision with root package name */
    public final HashMap<Integer, Boolean> f13266O;
    public final HashMap<Integer, Integer> P;
    public final List<Effect> P0;
    public final Lazy P1;
    public final C679470QeE P2;
    public final AtomicBoolean Q;
    public final Set<String> R;
    public boolean S;
    public long T;
    public int T1;
    public boolean U;
    public int V;
    public long V0;
    public final String V1;
    public final Set<Integer> W;

    /* renamed from: X, reason: collision with root package name */
    public long f13267X;

    /* renamed from: Y, reason: collision with root package name */
    public int f13268Y;
    public Disposable Z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final Lazy b1;
    public boolean b2;
    public final int c;
    public final EditPageSlideEffectMobModel d;
    public final CoroutineContext e;
    public final C680150QfK f;
    public final Lazy g;
    public final C694510R5y<Effect> g1;
    public String g2;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13269m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final Lazy p1;
    public final Lazy p2;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13270t;
    public boolean u;
    public final Lazy u1;
    public final Function2<Integer, Integer, Unit> u2;
    public boolean v;
    public final Lazy v1;
    public final Function1<List<String>, Unit> v2;
    public boolean w;
    public boolean x;
    public final Lazy x1;
    public final Function6<Integer, Integer, String, String, String, Map<String, String>, Unit> x2;
    public boolean y;
    public final Lazy y1;
    public final Function5<Integer, String, Integer, String, Boolean, Unit> y2;
    public boolean z;

    @Override // X.C0GLT
    public final void AS0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // X.InterfaceC418100GKv
    public final void Fc(C416920GGh c416920GGh) {
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0GLT
    public final C694510R5y LJIIJ() {
        return this.g1;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.P2;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.V1;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC418200GLf g1() {
        return (InterfaceC418200GLf) this.l.getValue(this, T2[5]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.s.getValue(this, T2[13]);
    }

    public final C0GU1 getEffectPlatform() {
        return (C0GU1) this.B.getValue();
    }

    public final InterfaceC741680SwN h1() {
        return (InterfaceC741680SwN) this.g.getValue();
    }

    public final InfiniWindowsPreviewApi i1() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, T2[0]);
    }

    public final InfiniMusicPreloadApi p1() {
        return (InfiniMusicPreloadApi) this.p.getValue(this, T2[10]);
    }

    @Override // X.C0GLT
    public final AICreationSlotState r0() {
        return this.L.get(Integer.valueOf(this.F));
    }

    public final C0GLR s1() {
        return (C0GLR) this.y1.getValue();
    }

    public final InterfaceC767530Twy t1() {
        return (InterfaceC767530Twy) this.h.getValue(this, T2[1]);
    }

    public final void I50() {
        if (this.b.LIZLLL(InfiniSaveDraftApi.class)) {
            whenReadyOrThrowInternal(this.b, InfiniSaveDraftApi.class, new ALambdaS361S0000000_9(2));
        }
    }

    @Override // X.C0GLT
    public final void Tg1() {
        Cc(-1, "", false, false);
        if (this.D != null) {
            dq0(null, true, "", "", false, false);
        }
        w1();
    }

    @Override // X.C0GLT
    public final SlipAIResultType v0() {
        SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.K, this.F);
        if (slipAIResult != null) {
            return slipAIResult.getType();
        }
        return null;
    }

    public final boolean F0() {
        AIGCNewPipelineData newPipelineData;
        Effect effect = this.D;
        if (effect != null && C418540GMn.LJJJJIZL(effect)) {
            return true;
        }
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel != null && (newPipelineData = aiCreationEditModel.getNewPipelineData()) != null && Intrinsics.areEqual(newPipelineData.getCurrentNewPipeLine(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final int k1() {
        int size;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        if (this.x) {
            int i = (this.A ? 1 : 0) + (this.z ? 1 : 0);
            AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
            if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null) {
                size = multipleStylesSlotModels.size();
            } else {
                size = 1;
            }
            return i + size;
        }
        return 0;
    }

    public final int m1() {
        boolean z = this.A;
        if (!this.x) {
            return z ? 1 : 0;
        }
        if (!getCreationData().realFromDraft()) {
            return z ? 1 : 0;
        }
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel == null) {
            return z ? 1 : 0;
        }
        Integer lastSelectedIndex = aiCreationEditModel.getLastSelectedIndex();
        if (lastSelectedIndex != null) {
            return lastSelectedIndex.intValue();
        }
        return z ? 1 : 0;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        C1FDV.LJ = null;
        Disposable disposable2 = this.Z;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.Z) != null) {
            disposable.dispose();
        }
        this.Z = null;
        if (!this.H0.isDisposed()) {
            this.H0.dispose();
        }
    }

    public final void w1() {
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = T2;
        ((C0GLV) c680150QfK.getValue(this, kPropertyArr[4])).kB(CukaieManifest.LIZ().getString(R.string.__res_0x7f1103b2), false);
        ((InfiniGesturesApi) this.n.getValue(this, kPropertyArr[6])).pK(null);
    }

    public final void z1() {
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        if (musicInfo != null) {
            ((C0SH7) this.o.getValue(this, T2[8])).LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, 0L, 0L, false, false, 0, 31, null));
        }
    }

    public final void N1() {
        PackEditorRuntime editor;
        Function0<C725320SQl> function0;
        C725320SQl c725320SQlInvoke;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
        INLEMediaSession iNLEMediaSessionLJIIIZ;
        PackEditorRuntime editor2;
        Function0<C725320SQl> function02;
        C725320SQl c725320SQlInvoke2;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession2;
        InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) this.r.getValue(this, T2[12]);
        Boolean boolValueOf = null;
        if (interfaceC756950Tfu != null) {
            boolValueOf = Boolean.valueOf(interfaceC756950Tfu.LJIIIIZZ());
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            InterfaceC741680SwN interfaceC741680SwNH1 = h1();
            if (interfaceC741680SwNH1 != null && (editor2 = interfaceC741680SwNH1.getEditor()) != null && (function02 = editor2.LJIJJ) != null && (c725320SQlInvoke2 = function02.invoke()) != null && (iNLEMultiEditorMediaSession2 = c725320SQlInvoke2.LIZIZ) != null) {
                iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession2.LJIIIZ(0);
            } else {
                return;
            }
        } else {
            InterfaceC741680SwN interfaceC741680SwNH12 = h1();
            if (interfaceC741680SwNH12 == null || (editor = interfaceC741680SwNH12.getEditor()) == null || (function0 = editor.LJIJJ) == null || (c725320SQlInvoke = function0.invoke()) == null || (iNLEMultiEditorMediaSession = c725320SQlInvoke.LIZIZ) == null) {
                return;
            } else {
                iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(-1);
            }
        }
        if (iNLEMediaSessionLJIIIZ != null) {
            C1FDV.LIZIZ(iNLEMediaSessionLJIIIZ, this.y);
        }
    }

    @Override // X.C0GLT
    public final void k8() {
        String imgPath;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        try {
            Effect effect = this.D;
            if (effect != null && C418540GMn.LJJJJIZL(effect)) {
                return;
            }
            Unit unit = null;
            if (this.x) {
                AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
                if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(this.F))) != null) {
                    imgPath = aICreationMultipleStylesSlotModel.getResultImagePath();
                }
                Result.m1866constructorimpl(unit);
            }
            imgPath = ((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(this.F)).getImgPath();
            if (imgPath != null) {
                O0(imgPath);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.inf16", "exp4aicrepro4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void x0() {
        AICreationEditModel aiCreationEditModel;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        Collection<AICreationMultipleStylesSlotModel> collectionValues;
        if (getCreationData().realFromDraft() && !this.S && (aiCreationEditModel = this.d.getAiCreationEditModel()) != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (collectionValues = multipleStylesSlotModels.values()) != null) {
            Iterator<AICreationMultipleStylesSlotModel> it = collectionValues.iterator();
            while (it.hasNext()) {
                String effectCachePath = it.next().getEffectCachePath();
                if (effectCachePath != null) {
                    String parent = new File(effectCachePath).getParent();
                    if (parent == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(parent);
                    sb.append("_copy");
                    String strRelease = StringBuilderCache.release(sb);
                    File file = new File(parent);
                    if (file.exists()) {
                        FilesKt__UtilsKt.copyRecursively$default(file, new File(strRelease), true, null, 4, null);
                    }
                }
            }
            this.S = true;
        }
    }

    public final void y1() {
        this.L.clear();
        this.M.clear();
        this.f13266O.clear();
        int size = this.K.size();
        for (int i = 0; i < size; i++) {
            if (((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getType() != SlipAIResultType.ORIGINAL && ((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getType() != SlipAIResultType.PLUS) {
                z0(i, AICreationSlotState.LOADING, null, null, null);
            } else {
                z0(i, AICreationSlotState.SUCCESS, null, null, null);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAICreationComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAICreationComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAICreationComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAICreationComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAICreationComponent.class, "editAIStickerGuideApi", "getEditAIStickerGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniEditAIStickerGuideApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAICreationComponent.class, "aiCreationQueueApi", "getAiCreationQueueApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/AICreationQueueApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAICreationComponent.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAICreationComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAICreationComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAICreationComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniAICreationComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniAICreationComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniAICreationComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniAICreationComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl14);
        T2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
    }

    @Override // X.C0GLT
    public final void LLJL() {
        String imgPath;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        if (F0()) {
            return;
        }
        if (AigcRefactorMultiModeEnable.LIZ() && getCreationData().getPublishModel().isCoverImageEdited()) {
            return;
        }
        String draftDirFilePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) h1().getData().getOriginDataList())).getDraftDirFilePath();
        SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.K, this.F);
        if (slipAIResult == null) {
            return;
        }
        if (this.x) {
            AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
            if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(this.F))) != null) {
                imgPath = aICreationMultipleStylesSlotModel.getResultImagePath();
            } else {
                imgPath = null;
            }
        } else {
            imgPath = slipAIResult.getImgPath();
        }
        if (Intrinsics.areEqual(imgPath, draftDirFilePath)) {
            imgPath = null;
        }
        if (getCreationData().getPublishModel().isCoverImageEdited()) {
            getCreationData().getPublishModel().setCoverImageEdited(false);
            String coverImagePath = getCreationData().getPublishModel().getCoverImagePath();
            if (coverImagePath != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(coverImagePath));
            }
        }
        if (getCreationData().getPublishModel().getCoverImagePath() != null) {
            getCreationData().getPublishModel().setCoverImagePath(null);
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null) {
            infiniPackData.setCoverUrl(imgPath);
        }
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        if (imgPath != null) {
            imagePipeline.evictFromCache(Uri.parse(imgPath));
        }
        C445820HTl.LIZIZ(imgPath);
    }

    @Override // X.C0GLT
    public final void w0() {
        Effect effect;
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            Integer num = this.P.get(Integer.valueOf(this.F));
            if (num == null) {
                num = 0;
            }
            aiCreationEditModel.setTryAgainCount(num);
        }
        int i = this.F;
        if (i >= 0 && i < ((ArrayList) this.K).size()) {
            if (this.L.get(Integer.valueOf(this.F)) != AICreationSlotState.SUCCESS && (effect = this.D) != null && C418540GMn.LJJJ(effect)) {
                for (InfiniPackData infiniPackData : getCreationData().getEditorData().getPackData()) {
                    String effectId = ((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(this.F)).getEffect().getEffectId();
                    InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                    if (editPageEffectData != null) {
                        editPageEffectData.setMStickerID(effectId);
                    }
                }
            }
            E0();
        }
    }

    public final void E0() {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        StickerInfo stickerInfo;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        InfiniPackData data3;
        InfiniEditEffectData editPageEffectData3;
        String mStickerID;
        InfiniPackData data4;
        InfiniEditEffectData editPageEffectData4;
        StickerInfo stickerInfo2;
        InfiniPackData data5;
        InfiniEditEffectData editPageEffectData5;
        InfiniPackData data6;
        InfiniEditEffectData editPageEffectData6;
        StickerInfo stickerInfo3;
        InfiniPackData data7;
        InfiniEditEffectData editPageEffectData7;
        int i = this.F;
        if (i >= 0 && i < this.K.size()) {
            String str = "";
            if (this.K.get(this.F).getType() != SlipAIResultType.ORIGINAL && this.L.get(Integer.valueOf(this.F)) == AICreationSlotState.SUCCESS) {
                InterfaceC741680SwN interfaceC741680SwNH1 = h1();
                if (interfaceC741680SwNH1 != null && (data3 = interfaceC741680SwNH1.getData()) != null && (editPageEffectData3 = data3.getEditPageEffectData()) != null && (mStickerID = editPageEffectData3.getMStickerID()) != null && mStickerID.length() == 0) {
                    C1G59.LJIILJJIL(ToolsLogBusiness.InfiniBusinessRoot.LIZIZ, "aigc_effect", "sticker empty append");
                    if (this.w) {
                        InterfaceC741680SwN interfaceC741680SwNH12 = h1();
                        if (interfaceC741680SwNH12 != null && (data7 = interfaceC741680SwNH12.getData()) != null && (editPageEffectData7 = data7.getEditPageEffectData()) != null) {
                            Effect effect = this.d.getEffect();
                            String effect_id = null;
                            if (effect != null) {
                                effect_id = effect.getEffect_id();
                            }
                            if (this.w && effect_id != null && effect_id.length() != 0 && effect_id != null) {
                                str = effect_id;
                            } else {
                                String effectListString = this.d.getEffectListString();
                                if (effectListString != null) {
                                    str = effectListString;
                                }
                            }
                            editPageEffectData7.setMStickerID(str);
                        }
                        InterfaceC741680SwN interfaceC741680SwNH13 = h1();
                        if (interfaceC741680SwNH13 != null && (data6 = interfaceC741680SwNH13.getData()) != null && (editPageEffectData6 = data6.getEditPageEffectData()) != null && (stickerInfo3 = editPageEffectData6.getStickerInfo()) != null) {
                            stickerInfo3.setPropSource("aigc");
                            return;
                        }
                        return;
                    }
                    InterfaceC741680SwN interfaceC741680SwNH14 = h1();
                    if (interfaceC741680SwNH14 != null && (data5 = interfaceC741680SwNH14.getData()) != null && (editPageEffectData5 = data5.getEditPageEffectData()) != null) {
                        String effectListString2 = this.d.getEffectListString();
                        if (effectListString2 != null) {
                            str = effectListString2;
                        }
                        editPageEffectData5.setMStickerID(str);
                    }
                    InterfaceC741680SwN interfaceC741680SwNH15 = h1();
                    if (interfaceC741680SwNH15 == null || (data4 = interfaceC741680SwNH15.getData()) == null || (editPageEffectData4 = data4.getEditPageEffectData()) == null || (stickerInfo2 = editPageEffectData4.getStickerInfo()) == null) {
                        return;
                    }
                    stickerInfo2.setPropSource("aigc");
                    return;
                }
                return;
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.InfiniBusinessRoot.LIZIZ, "aigc_effect", "current origin or not success, remove sticker id");
            InterfaceC741680SwN interfaceC741680SwNH16 = h1();
            if (interfaceC741680SwNH16 != null && (data2 = interfaceC741680SwNH16.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null) {
                editPageEffectData2.setMStickerID("");
            }
            InterfaceC741680SwN interfaceC741680SwNH17 = h1();
            if (interfaceC741680SwNH17 != null && (data = interfaceC741680SwNH17.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (stickerInfo = editPageEffectData.getStickerInfo()) != null) {
                stickerInfo.setPropSource("");
            }
            ChallengeCenter challengeCenter = getCreationData().getEditChallengeModel().getChallengeCenter();
            if (challengeCenter != null) {
                challengeCenter.removeChallenge(IChallengeCenter.Type.EDIT_EFFECT);
            }
            this.b2 = true;
        }
    }

    @Override // X.InterfaceC418100GKv
    public final void clearEffectCache() {
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        C712040Rpf c712040RpfLJ;
        String str;
        String taskId;
        String effectId;
        Integer numValueOf;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        String str2;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", "clearEffectCache");
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (c712040RpfLJ = iNLEEffectEditorRuntimeLJI.LJ(this.C)) != null && (str = c712040RpfLJ.LJIIL) != null && FileUtils.LIZ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearEffectCache path=");
            sb.append(str);
            C1G59.LJII(c1776250wDM, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb));
            if (getCreationData().realFromDraft() && ((str2 = this.g2) == null || str2.length() == 0)) {
                this.g2 = StringsKt__StringsJVMKt.replaceFirst$default(str, "effect_cache", "effect_cache_copy", false, 4, (Object) null);
                new File(str).renameTo(new File(this.g2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("copy path=");
                sb2.append(this.g2);
                C1G59.LJII(c1776250wDM, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb2));
            }
            if (MobAigcFileDeleteExp.INSTANCE.getEnable()) {
                String str3 = this.g2;
                String creationId = getCreationData().getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
                Integer numValueOf2 = null;
                if (aiCreationEditModel != null && (aiCreationQueueInfo2 = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                    taskId = aiCreationQueueInfo2.getTaskId();
                } else {
                    taskId = null;
                }
                Effect effect = this.d.getEffect();
                if (effect != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
                if (aiCreationEditModel2 != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                    numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
                } else {
                    numValueOf = null;
                }
                AICreationEditModel aiCreationEditModel3 = this.d.getAiCreationEditModel();
                if (aiCreationEditModel3 != null) {
                    numValueOf2 = Integer.valueOf(aiCreationEditModel3.getAigcType());
                }
                InfiniAIStickerMobExtKt.LJI(numValueOf, str3, numValueOf2, creationId, taskId, effectId, Log.getStackTraceString(new Throwable()));
            }
            FileUtils.LJIIIZ(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_REMOVE);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Effect effect;
        AICreationEditModel aiCreationEditModel;
        String aigcFromGroupId;
        Effect effect2;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ;
        super.onCreate();
        if (this.b.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.b, EditSlideSlipBottomStickerApi.class, new ALambdaS361S0000000_9(3));
        }
        if (this.b.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.b, C0U8H.class, new ALambdaS361S0000000_9(4));
        }
        C1FDV.LIZJ = null;
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = iNLEEffectEditorRuntimeLJI.LIZ()) != null) {
            nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ.LIZLLL();
        }
        Effect effect3 = this.d.getEffect();
        if ((effect3 == null || !C418540GMn.LJJJJIZL(effect3)) && C417890GKa.LIZ(this.d.getEffect()) && (effect = this.d.getEffect()) != null && C418080GKt.LIZ(effect) && (((aiCreationEditModel = this.d.getAiCreationEditModel()) == null || aiCreationEditModel.getAiCreationQueueInfo() == null) && !getCreationData().realFromDraft())) {
            this.f13269m = true;
            this.x = false;
            String draftDirFilePath = getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
            AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel2 != null) {
                aiCreationEditModel2.setCurRecommendMobModel(C2318591FiY.LIZIZ());
            }
            if (!C0GUF.LIZJ.LIZ() && (effect2 = this.d.getEffect()) != null && C418080GKt.LIZIZ(effect2)) {
                InterfaceC418200GLf interfaceC418200GLfG1 = g1();
                if (interfaceC418200GLfG1 != null) {
                    interfaceC418200GLfG1.ub0(draftDirFilePath, QueueState.CountLimit);
                    return;
                }
                return;
            }
            InterfaceC418200GLf interfaceC418200GLfG12 = g1();
            if (interfaceC418200GLfG12 != null) {
                interfaceC418200GLfG12.ub0(draftDirFilePath, QueueState.Waiting);
            }
            AICreationEditModel aiCreationEditModel3 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                aiCreationEditModel3.setAiCreationQueueInfo(new AICreationQueueInfo(true, 0, "", 60000L, null, 0L, "", null, "", "", 0, null));
            }
            AICreationEditModel aiCreationEditModel4 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel4 != null) {
                aiCreationEditModel4.setAigcFromGroupId(C1289670jYY.LIZIZ());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update from_group_id when queue:  ");
            AICreationEditModel aiCreationEditModel5 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel5 != null) {
                aigcFromGroupId = aiCreationEditModel5.getAigcFromGroupId();
            } else {
                aigcFromGroupId = null;
            }
            sb.append(aigcFromGroupId);
            StringBuilderCache.release(sb);
        }
        if (this.b.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.b, InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 809));
        }
    }

    @Override // X.InterfaceC418100GKv
    public final void wh() {
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        Collection<AICreationMultipleStylesSlotModel> collectionValues;
        String taskId;
        String effectId;
        Integer numValueOf;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        AICreationQueueInfo aiCreationQueueInfo3;
        AICreationEditModel aiCreationEditModel;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels2;
        Collection<AICreationMultipleStylesSlotModel> collectionValues2;
        AICreationQueueInfo aiCreationQueueInfo4;
        if (!getCreationData().realFromDraft() || ((aiCreationEditModel = this.d.getAiCreationEditModel()) != null && (aiCreationQueueInfo4 = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo4.isInProgress())) {
            AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel2 != null && (aiCreationQueueInfo3 = aiCreationEditModel2.getAiCreationQueueInfo()) != null && aiCreationQueueInfo3.isInProgress()) {
                return;
            }
            if (this.x) {
                C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "aigc_unifyedit-effect-cache", "clearEffectCacheForNewMultipleStyles start");
                AICreationEditModel aiCreationEditModel3 = this.d.getAiCreationEditModel();
                if (aiCreationEditModel3 == null || (multipleStylesSlotModels = aiCreationEditModel3.getMultipleStylesSlotModels()) == null || (collectionValues = multipleStylesSlotModels.values()) == null) {
                    return;
                }
                Iterator<AICreationMultipleStylesSlotModel> it = collectionValues.iterator();
                while (it.hasNext()) {
                    String effectCachePath = it.next().getEffectCachePath();
                    if (effectCachePath != null && FileUtils.LIZ(effectCachePath)) {
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clearEffectCacheForNewMultipleStyles path = ");
                        sb.append(effectCachePath);
                        C1G59.LJIILJJIL(c1776250wDM, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb));
                        FileUtils.LJIIIZ(effectCachePath);
                        if (MobAigcFileDeleteExp.INSTANCE.getEnable()) {
                            String creationId = getCreationData().getEditContextModel().getCreationId();
                            if (creationId == null) {
                                creationId = C500380Jd3.LIZ();
                            }
                            AICreationEditModel aiCreationEditModel4 = this.d.getAiCreationEditModel();
                            Integer numValueOf2 = null;
                            if (aiCreationEditModel4 != null && (aiCreationQueueInfo2 = aiCreationEditModel4.getAiCreationQueueInfo()) != null) {
                                taskId = aiCreationQueueInfo2.getTaskId();
                            } else {
                                taskId = null;
                            }
                            Effect effect = this.d.getEffect();
                            if (effect != null) {
                                effectId = effect.getEffectId();
                            } else {
                                effectId = null;
                            }
                            AICreationEditModel aiCreationEditModel5 = this.d.getAiCreationEditModel();
                            if (aiCreationEditModel5 != null && (aiCreationQueueInfo = aiCreationEditModel5.getAiCreationQueueInfo()) != null) {
                                numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
                            } else {
                                numValueOf = null;
                            }
                            AICreationEditModel aiCreationEditModel6 = this.d.getAiCreationEditModel();
                            if (aiCreationEditModel6 != null) {
                                numValueOf2 = Integer.valueOf(aiCreationEditModel6.getAigcType());
                            }
                            InfiniAIStickerMobExtKt.LJI(numValueOf, effectCachePath, numValueOf2, creationId, taskId, effectId, Log.getStackTraceString(new Throwable()));
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(effectCachePath);
                        NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_REMOVE);
                    }
                }
                C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "aigc_unifyedit-effect-cache", "clearEffectCacheForNewMultipleStyles end");
                return;
            }
            clearEffectCache();
            return;
        }
        int i = this.V;
        if (i > -1) {
            H1(i, "AIGCSelect");
        }
        if (this.x) {
            AICreationEditModel aiCreationEditModel7 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel7 == null || (multipleStylesSlotModels2 = aiCreationEditModel7.getMultipleStylesSlotModels()) == null || (collectionValues2 = multipleStylesSlotModels2.values()) == null) {
                return;
            }
            Iterator<AICreationMultipleStylesSlotModel> it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                String effectCachePath2 = it2.next().getEffectCachePath();
                if (effectCachePath2 != null) {
                    String parent = new File(effectCachePath2).getParent();
                    if (parent == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(parent);
                    sb2.append("_copy");
                    File file = new File(StringBuilderCache.release(sb2));
                    if (file.exists()) {
                        FilesKt__UtilsKt.copyRecursively$default(file, new File(parent), true, null, 4, null);
                    }
                }
            }
            return;
        }
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        C1G59.LJII(c1776250wDM2, "AI_Creation_aigc_unify_old", "restoreDraftEffectCache");
        if (!FileUtils.LIZ(this.g2)) {
            return;
        }
        clearEffectCache();
        String strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(this.g2, "effect_cache_copy", "effect_cache", false, 4, (Object) null);
        new File(this.g2).renameTo(new File(strReplaceFirst$default));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("copyEffectCache src=");
        sb3.append(strReplaceFirst$default);
        sb3.append(" dest=");
        sb3.append(this.g2);
        C1G59.LJII(c1776250wDM2, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb3));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(strReplaceFirst$default);
        NLEMediaUtil.LIZ(arrayList2, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_ADD);
    }

    @Override // X.InterfaceC418100GKv
    public final void vh(C0GJ3 resultGetter) {
        Intrinsics.checkNotNullParameter(resultGetter, "resultGetter");
    }

    public static boolean B0(Effect effect) {
        if (AICreationEnableSuite.LIZ() && C0RQX.LJIIJ(effect)) {
            return true;
        }
        return false;
    }

    public static final void V1(InfiniAICreationComponent infiniAICreationComponent) {
        infiniAICreationComponent.U = true;
        infiniAICreationComponent.E = infiniAICreationComponent.A ? 1 : 0;
        infiniAICreationComponent.K1(0);
        infiniAICreationComponent.G = 0;
        infiniAICreationComponent.y1();
        infiniAICreationComponent.R1(false);
        AICreationEditModel aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setAiCreationQueueInfo(null);
        }
    }

    public final void J1(String str) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (data = interfaceC741680SwNH1.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setEffectUUidInNle(str);
        }
        this.C = str;
    }

    public final void R1(boolean z) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (data = interfaceC741680SwNH1.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setCustomizedKeywordsPassCheck(z);
        }
        this.L0 = z;
    }

    public final void D1(final Function0 function0) {
        PackEditorRuntime editor;
        Function0<C725320SQl> function02;
        C725320SQl c725320SQlInvoke;
        INLEPlayer iNLEPlayerLJIIJ;
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (function02 = editor.LJIJJ) != null && (c725320SQlInvoke = function02.invoke()) != null && (iNLEPlayerLJIIJ = c725320SQlInvoke.LJIIJ()) != null) {
            iNLEPlayerLJIIJ.R0(0L, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$refreshFrame$1
                public final /* synthetic */ boolean LIZ = true;

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i) {
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("seekTimeDone ret=");
                    sb.append(i);
                    C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
                    if (this.LIZ) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(function0, (Function0<? extends ArrayList<C0A26>>) 344));
                    } else {
                        function0.invoke();
                    }
                }
            });
        }
    }

    public final void F1(int i) {
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        Effect effect;
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(i))) != null && (effect = aICreationMultipleStylesSlotModel.getEffect()) != null && !this.R.contains(effect.getEffectId())) {
            s1().removeDownloadTaskStateCache(effect.getEffectId());
        }
    }

    public final void G1(int i) {
        AICreationSlotState aICreationSlotState = this.L.get(Integer.valueOf(i));
        w1();
        AICreationSlotState aICreationSlotState2 = AICreationSlotState.LOADING;
        z0(i, aICreationSlotState2, null, null, null);
        H1(i, "AIGCRequestAgain");
        if (this.x && aICreationSlotState != null) {
            z0(i, aICreationSlotState, null, null, null);
            z0(this.F, aICreationSlotState2, null, null, null);
        }
    }

    public final void O1(int i) {
        AICreationEditModel aiCreationEditModel;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        if (this.x && (aiCreationEditModel = this.d.getAiCreationEditModel()) != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(i))) != null) {
            this.d.setCustomizedKeywords(aICreationMultipleStylesSlotModel.getCustomizedKeywords());
        }
    }

    public final void X1(Effect effect) {
        boolean zLIZ;
        this.w = B0(effect);
        this.x = D0(effect);
        if (!B0(effect) && !AigcUgcFusionMainConfig.LIZ()) {
            zLIZ = AICreationAddEnable.LIZ();
        } else {
            zLIZ = false;
        }
        this.z = zLIZ;
        this.A = true;
    }

    public final void S1(boolean z) {
        Long lValueOf;
        String strLJIIJ;
        String strLJIIIZ;
        if (this.f13269m) {
            return;
        }
        ((C0GLV) this.k.getValue(this, T2[4])).yj(z);
        if (z) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        } else {
            Long l = this.H2;
            lValueOf = null;
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                String effectListString = this.d.getEffectListString();
                boolean zFromDraft = getCreationData().fromDraft();
                boolean z2 = this.x;
                Effect effect = this.d.getEffect();
                if (effect != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect);
                } else {
                    strLJIIJ = null;
                }
                Effect effect2 = this.d.getEffect();
                if (effect2 != null) {
                    strLJIIIZ = C418540GMn.LJIIIZ(effect2);
                } else {
                    strLJIIIZ = null;
                }
                CreativeMonitorExperiment.LJII("ai_creation_edit_loading", new InfiniAIStickerMobExtKt$mobAICreationEditLoading$1(jCurrentTimeMillis, effectListString, zFromDraft, strLJIIJ, strLJIIIZ, z2));
            }
        }
        this.H2 = lValueOf;
    }

    public final void YD0(Effect effect) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (data2 = interfaceC741680SwNH1.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel2.setEffect(effect);
        }
        InterfaceC741680SwN interfaceC741680SwNH12 = h1();
        if (interfaceC741680SwNH12 != null && (data = interfaceC741680SwNH12.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            String effect_source_id = null;
            if (!this.w && effect != null && (effect_source_id = effect.getEffect_source_id()) == null) {
                effect_source_id = effect.getEffect_id();
            }
            editPageSlideEffectMobModel.setTemplateId(effect_source_id);
        }
        this.g1.LJFF(effect);
        this.D = effect;
    }

    public final void lq(int i) {
        if ((!((ArrayList) this.K).isEmpty()) && i >= 0 && i < ((ArrayList) this.K).size()) {
            C0GLR c0glrS1 = s1();
            List<SlipEffect.SlipAIResult> list = this.K;
            c0glrS1.scrollGeneralEntrance(list, (SlipEffect) ((ArrayList) list).get(i), null, -1, false, false, "", false);
            s1().setCurrentChooseEffect((SlipEffect) ((ArrayList) this.K).get(i));
        }
    }

    public final boolean D0(Effect effect) {
        String fromScenario;
        Boolean boolIsNewMultipleStyles;
        boolean z = true;
        if (effect != null && C418540GMn.LJJJJIZL(effect)) {
            return false;
        }
        if (!this.f13269m) {
            AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
            String fromScenario2 = null;
            if (aiCreationEditModel == null || aiCreationEditModel.getAiCreationQueueInfo() == null) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkIsCurrentNewMultipleStyles: AICreationSupportMainCamera.isEnabled = ");
                sb.append(AICreationSupportMainCamera.LIZ());
                sb.append(", fromScenario = ");
                AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
                if (aiCreationEditModel2 != null) {
                    fromScenario = aiCreationEditModel2.getFromScenario();
                } else {
                    fromScenario = null;
                }
                sb.append(fromScenario);
                C1G59.LJIILJJIL(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
                if (AICreationSupportMainCamera.LIZ()) {
                    AICreationEditModel aiCreationEditModel3 = this.d.getAiCreationEditModel();
                    if (aiCreationEditModel3 != null) {
                        fromScenario2 = aiCreationEditModel3.getFromScenario();
                    }
                    if (Intrinsics.areEqual(fromScenario2, "record")) {
                        return false;
                    }
                }
                AICreationEditModel aiCreationEditModel4 = this.d.getAiCreationEditModel();
                if (aiCreationEditModel4 != null && (boolIsNewMultipleStyles = aiCreationEditModel4.isNewMultipleStyles()) != null) {
                    return boolIsNewMultipleStyles.booleanValue();
                }
                if (!getCreationData().fromDraft() ? !AICreationMultipleStyles.LIZ() || effect == null || !C418540GMn.LJJJJJ(effect) : effect == null || !C418540GMn.LJJJJJ(effect)) {
                    z = false;
                }
                AICreationEditModel aiCreationEditModel5 = this.d.getAiCreationEditModel();
                if (aiCreationEditModel5 != null) {
                    aiCreationEditModel5.setNewMultipleStyles(Boolean.valueOf(z));
                }
                return z;
            }
        }
        AICreationEditModel aiCreationEditModel6 = this.d.getAiCreationEditModel();
        if (aiCreationEditModel6 != null) {
            aiCreationEditModel6.setNewMultipleStyles(Boolean.FALSE);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(String str) {
        Observable<AVMusic> observableQp0;
        Disposable disposableSubscribe;
        MutableLiveData mutableLiveDataTF;
        C722540SFt c722540SFt;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        if (str != null && str.length() != 0) {
            String musicId = null;
            if (musicInfo != null && (aVMusic2 = musicInfo.LIZ) != null) {
                musicId = aVMusic2.getMusicId();
            }
            if (!Intrinsics.areEqual(str, musicId)) {
                if (!Intrinsics.areEqual(getCreationData().getEditorData().getAudioData().getAutoLoadMusicId(), str)) {
                    InfiniMusicPreloadApi infiniMusicPreloadApiP1 = p1();
                    if (infiniMusicPreloadApiP1 != null && (mutableLiveDataTF = infiniMusicPreloadApiP1.tF()) != null && (c722540SFt = (C722540SFt) mutableLiveDataTF.getValue()) != null && c722540SFt.LIZ() && musicInfo != null && (aVMusic = musicInfo.LIZ) != null && aVMusic.getMusicPriority() == -20) {
                        InfiniMusicPreloadApi infiniMusicPreloadApiP12 = p1();
                        if (infiniMusicPreloadApiP12 != null) {
                            infiniMusicPreloadApiP12.KM0();
                        }
                    } else {
                        InfiniMusicPreloadApi infiniMusicPreloadApiP13 = p1();
                        if (infiniMusicPreloadApiP13 != null) {
                            infiniMusicPreloadApiP13.m0();
                        }
                    }
                }
                this.H0.clear();
                InfiniMusicPreloadApi infiniMusicPreloadApiP14 = p1();
                if (infiniMusicPreloadApiP14 != null && (observableQp0 = infiniMusicPreloadApiP14.Qp0(str, null)) != null && (disposableSubscribe = observableQp0.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 800), 90), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 801), 90))) != null) {
                    this.H0.add(disposableSubscribe);
                    return;
                }
                return;
            }
        }
        z1();
    }

    public final void K1(int i) {
        SlipAIResultType type;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        StickerInfo stickerInfo;
        InfiniPackData data3;
        InfiniEditEffectData editPageEffectData3;
        InfiniPackData data4;
        InfiniEditEffectData editPageEffectData4;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        InfiniPackData data5;
        InfiniEditEffectData editPageEffectData5;
        StickerInfo stickerInfo2;
        InfiniPackData data6;
        InfiniEditEffectData editPageEffectData6;
        InfiniPackData data7;
        InfiniEditEffectData editPageEffectData7;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4;
        AICreationEditModel aiCreationEditModel;
        InfiniPackData data8;
        InfiniEditEffectData editPageEffectData8;
        StickerInfo stickerInfo3;
        InfiniPackData data9;
        InfiniEditEffectData editPageEffectData9;
        InfiniPackData data10;
        InfiniEditEffectData editPageEffectData10;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel5;
        SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.K, i);
        String effectListString = null;
        if (slipAIResult != null) {
            type = slipAIResult.getType();
        } else {
            type = null;
        }
        String str = "";
        if (type == SlipAIResultType.ORIGINAL) {
            InterfaceC741680SwN interfaceC741680SwNH1 = h1();
            if (interfaceC741680SwNH1 != null && (data10 = interfaceC741680SwNH1.getData()) != null && (editPageEffectData10 = data10.getEditPageEffectData()) != null && (editPageSlideEffectMobModel5 = editPageEffectData10.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel5.setAICreationProp(false);
            }
            InterfaceC741680SwN interfaceC741680SwNH12 = h1();
            if (interfaceC741680SwNH12 != null && (data9 = interfaceC741680SwNH12.getData()) != null && (editPageEffectData9 = data9.getEditPageEffectData()) != null) {
                editPageEffectData9.setMStickerID("");
            }
            InterfaceC741680SwN interfaceC741680SwNH13 = h1();
            if (interfaceC741680SwNH13 != null && (data8 = interfaceC741680SwNH13.getData()) != null && (editPageEffectData8 = data8.getEditPageEffectData()) != null && (stickerInfo3 = editPageEffectData8.getStickerInfo()) != null) {
                stickerInfo3.setPropSource("");
            }
        } else if (this.w) {
            InterfaceC741680SwN interfaceC741680SwNH14 = h1();
            if (interfaceC741680SwNH14 != null && (data7 = interfaceC741680SwNH14.getData()) != null && (editPageEffectData7 = data7.getEditPageEffectData()) != null && (editPageSlideEffectMobModel3 = editPageEffectData7.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel3.setAICreationProp(true);
            }
            InterfaceC741680SwN interfaceC741680SwNH15 = h1();
            if (interfaceC741680SwNH15 != null && (data6 = interfaceC741680SwNH15.getData()) != null && (editPageEffectData6 = data6.getEditPageEffectData()) != null) {
                Effect effect = this.d.getEffect();
                if (effect != null) {
                    effectListString = effect.getEffect_id();
                }
                if ((this.w && effectListString != null && effectListString.length() != 0 && effectListString != null) || (effectListString = this.d.getEffectListString()) != null) {
                    str = effectListString;
                }
                editPageEffectData6.setMStickerID(str);
            }
            InterfaceC741680SwN interfaceC741680SwNH16 = h1();
            if (interfaceC741680SwNH16 != null && (data5 = interfaceC741680SwNH16.getData()) != null && (editPageEffectData5 = data5.getEditPageEffectData()) != null && (stickerInfo2 = editPageEffectData5.getStickerInfo()) != null) {
                stickerInfo2.setPropSource("aigc");
            }
        } else {
            InterfaceC741680SwN interfaceC741680SwNH17 = h1();
            if (interfaceC741680SwNH17 != null && (data = interfaceC741680SwNH17.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && !editPageSlideEffectMobModel.isAICreationProp()) {
                InterfaceC741680SwN interfaceC741680SwNH18 = h1();
                if (interfaceC741680SwNH18 != null && (data4 = interfaceC741680SwNH18.getData()) != null && (editPageEffectData4 = data4.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData4.getEditPageSlideEffectMobModel()) != null) {
                    editPageSlideEffectMobModel2.setAICreationProp(true);
                }
                InterfaceC741680SwN interfaceC741680SwNH19 = h1();
                if (interfaceC741680SwNH19 != null && (data3 = interfaceC741680SwNH19.getData()) != null && (editPageEffectData3 = data3.getEditPageEffectData()) != null) {
                    String effectListString2 = this.d.getEffectListString();
                    if (effectListString2 != null) {
                        str = effectListString2;
                    }
                    editPageEffectData3.setMStickerID(str);
                }
                InterfaceC741680SwN interfaceC741680SwNH110 = h1();
                if (interfaceC741680SwNH110 != null && (data2 = interfaceC741680SwNH110.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null && (stickerInfo = editPageEffectData2.getStickerInfo()) != null) {
                    stickerInfo.setPropSource("aigc");
                }
            }
        }
        if (this.x && (aiCreationEditModel = this.d.getAiCreationEditModel()) != null) {
            aiCreationEditModel.setLastSelectedIndex(Integer.valueOf(i));
        }
        InfiniEditEffectData editPageEffectData11 = h1().getData().getEditPageEffectData();
        if (editPageEffectData11 != null && (editPageSlideEffectMobModel4 = editPageEffectData11.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel4.setAICreationForSave(true);
        }
        this.F = i;
    }

    public final void O0(String inPath) {
        boolean z;
        String unzipPath;
        final String effect_id;
        C2307341FDd c2307341FDdLIZ;
        final String effectListString = this.d.getEffectListString();
        final String customizedPropId = this.d.getCustomizedPropId();
        String propOutPath = this.d.getCustomizedPropIconPath();
        final String customizedPropPath = this.d.getCustomizedPropPath();
        String coverOutPath = this.d.getCustomizedPropCoverPath();
        if (effectListString != null && effectListString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && propOutPath != null && propOutPath.length() != 0 && customizedPropPath != null && customizedPropPath.length() != 0 && coverOutPath != null && coverOutPath.length() != 0 && this.L0) {
            Effect effect = this.d.getEffect();
            if (effect != null && (unzipPath = effect.getUnzipPath()) != null) {
                Intrinsics.checkNotNullParameter(inPath, "inPath");
                Intrinsics.checkNotNullParameter(propOutPath, "propOutPath");
                Intrinsics.checkNotNullParameter(coverOutPath, "coverOutPath");
                try {
                    if (com.ss.android.ugc.tools.utils.FileUtils.LIZJ(inPath)) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(inPath);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            Bitmap bitmapLIZIZ = C04G6.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                            if (bitmapLIZIZ != null) {
                                C542850LAq.LJIIJ(100, Bitmap.CompressFormat.PNG, bitmapLIZIZ, new File(propOutPath));
                            }
                            Bitmap bitmapLIZ = C04G6.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                            if (bitmapLIZ != null) {
                                C542850LAq.LJIIJ(100, Bitmap.CompressFormat.PNG, bitmapLIZ, new File(coverOutPath));
                            }
                            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.aic12", "geicfi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                N1();
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", "exportCustomizedProp start");
                Effect effect2 = this.D;
                if (effect2 != null) {
                    effect_id = effect2.getEffect_id();
                } else {
                    effect_id = null;
                }
                final List<String> customizedKeywords = this.d.getCustomizedKeywords();
                final boolean z2 = this.x;
                AFLambdaS305S0000000_9 onSuccess = AFLambdaS305S0000000_9.get$arr$(745);
                AFLambdaS305S0000000_9 onError = AFLambdaS305S0000000_9.get$arr$(746);
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onError, "onError");
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                final ALambdaS534S0200000_9 aLambdaS534S0200000_9 = new ALambdaS534S0200000_9(onSuccess, (Function0<Unit>) taskCompletionSource, (TaskCompletionSource<Object>) 66);
                final ALambdaS534S0200000_9 aLambdaS534S0200000_92 = new ALambdaS534S0200000_9(onError, (Function0<Unit>) taskCompletionSource, (TaskCompletionSource<Object>) 67);
                if (customizedPropPath == null || (c2307341FDdLIZ = C1FDV.LIZ(unzipPath)) == null) {
                    aLambdaS534S0200000_92.invoke();
                } else {
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#saveSticker templatePropId:");
                    sb.append(effectListString);
                    sb.append(";customizedPropId:");
                    sb.append(customizedPropId);
                    sb.append(";destination:");
                    sb.append(customizedPropPath);
                    C1G59.LJII(c1776250wDM, "CustomizedPropParser", StringBuilderCache.release(sb));
                    ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS47S1200000_50(c2307341FDdLIZ, customizedPropPath, new C1FE2() { // from class: X.02Ss
                        @Override // X.C1FE7
                        public final void onSuccess() {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#saveSticker onSuccess;templatePropId:");
                            sb2.append(effectListString);
                            sb2.append(";customizedPropId:");
                            sb2.append(customizedPropId);
                            sb2.append(";duration:");
                            sb2.append(jElapsedRealtime2);
                            sb2.append(";destination:");
                            sb2.append(customizedPropPath);
                            C1G59.LJII(c1776250wDM2, "CustomizedPropParser", StringBuilderCache.release(sb2));
                            aLambdaS534S0200000_9.invoke();
                            CreativeMonitorExperiment.LJII("ai_creation_export_prop", new InfiniAIStickerMobExtKt$mobAICreationExportProp$1(0, jElapsedRealtime2, effect_id, null, customizedKeywords, z2));
                        }

                        @Override // X.C1FE1
                        public final void LIZ(UIAnnotationErrorCode uIAnnotationErrorCode) {
                            Integer numValueOf;
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#saveSticker onError:errorCode:");
                            sb2.append(uIAnnotationErrorCode);
                            sb2.append(";templatePropId:");
                            sb2.append(effectListString);
                            sb2.append(";customizedPropId:");
                            sb2.append(customizedPropId);
                            sb2.append(";duration:");
                            sb2.append(jElapsedRealtime2);
                            sb2.append(";destination:");
                            sb2.append(customizedPropPath);
                            C1G59.LJII(c1776250wDM2, "CustomizedPropParser", StringBuilderCache.release(sb2));
                            aLambdaS534S0200000_92.invoke();
                            String str = effect_id;
                            if (uIAnnotationErrorCode != null) {
                                numValueOf = Integer.valueOf(uIAnnotationErrorCode.swigValue());
                            } else {
                                numValueOf = null;
                            }
                            CreativeMonitorExperiment.LJII("ai_creation_export_prop", new InfiniAIStickerMobExtKt$mobAICreationExportProp$1(1, jElapsedRealtime2, str, numValueOf, customizedKeywords, z2));
                        }
                    }, 4));
                    C1FE8.LIZ("EEUIAnnotationParser: The async task of save sticker has been added to the thread pool");
                }
                Task<Object> task = taskCompletionSource.getTask();
                Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                C1FDV.LIZJ = task;
                return;
            }
            return;
        }
        C1G59.LJII(C1776250wDM.LIZIZ, "AI_Creation_aigc_unify_old", "exportCustomizedProp error");
    }

    public final void U1(int i) {
        String string;
        if (i != this.F) {
            return;
        }
        if (this.L.get(Integer.valueOf(i)) == AICreationSlotState.FAILURE) {
            Integer num = this.M.get(Integer.valueOf(i));
            if (num != null && num.intValue() == 1) {
                string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1103b3);
            } else {
                Integer num2 = this.M.get(Integer.valueOf(i));
                String str = null;
                if (num2 != null && num2.intValue() == 2) {
                    String str2 = this.N.get(Integer.valueOf(i));
                    String str3 = str2;
                    if (str3 != null && str3.length() != 0) {
                        str = str2;
                    }
                    string = str;
                    if (string == null) {
                        string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1103b2);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    IntRange intRange = new IntRange(3, 5);
                    Integer num3 = this.M.get(Integer.valueOf(i));
                    if (num3 != null && intRange.contains(num3.intValue())) {
                        String str4 = this.N.get(Integer.valueOf(i));
                        String str5 = str4;
                        if (str5 != null && str5.length() != 0) {
                            str = str4;
                        }
                        string = str;
                        if (string == null) {
                            string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1103b1);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                    } else {
                        string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1103b2);
                    }
                }
            }
            Intrinsics.checkNotNull(string);
            C680150QfK c680150QfK = this.k;
            KProperty<?>[] kPropertyArr = T2;
            ((C0GLV) c680150QfK.getValue(this, kPropertyArr[4])).kB(string, true);
            IntRange intRange2 = new IntRange(3, 5);
            Integer num4 = this.M.get(Integer.valueOf(i));
            if (num4 != null && intRange2.contains(num4.intValue())) {
                return;
            }
            ((InfiniGesturesApi) this.n.getValue(this, kPropertyArr[6])).pK((C0GLS) this.p2.getValue());
            return;
        }
        w1();
    }

    public final int n1(Effect effect) {
        String sdkExtra;
        Integer intOrNull;
        int iIntValue;
        int iMin;
        String effectId;
        AICreationEditModel aiCreationEditModel;
        Integer maxCount;
        int iLIZ;
        int iLIZ2;
        if (this.x) {
            return 1;
        }
        Effect effect2 = this.D;
        String effect_source_id = null;
        if (effect2 != null) {
            sdkExtra = effect2.getSdkExtra();
        } else {
            sdkExtra = null;
        }
        String strLIZLLL = C699860RQn.LIZLLL(sdkExtra, "AIGCPicNum");
        if (strLIZLLL != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZLLL);
        } else {
            intOrNull = null;
        }
        if (this.w && effect != null && C418540GMn.LJJJI(effect)) {
            Effect effect3 = this.D;
            if (effect3 != null && C418540GMn.LJIIIIZZ(effect3) != null) {
                iLIZ = ((ArrayList) this.P0).size();
            } else {
                iLIZ = AICreationSuiteMaxCount.LIZ();
            }
            if (intOrNull != null) {
                iLIZ2 = intOrNull.intValue();
            } else {
                iLIZ2 = AICreationSuiteMaxCount.LIZ();
            }
            iMin = Math.min(iLIZ, Math.min(iLIZ2, AICreationSuiteMaxCount.LIZ()));
        } else {
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 4;
            }
            iMin = Math.min(iIntValue, ((Number) AICreationImageCountMax.LIZ.getValue()).intValue());
        }
        if (getCreationData().realFromDraft() && (aiCreationEditModel = this.d.getAiCreationEditModel()) != null && (maxCount = aiCreationEditModel.getMaxCount()) != null) {
            int iIntValue2 = maxCount.intValue();
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMaxCount: from draft: maxCount = ");
            sb.append(iIntValue2);
            C1G59.LJIILJJIL(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
            return iIntValue2;
        }
        if (!((Boolean) AICreationReducedRequestOptimization.LIZ.getValue()).booleanValue()) {
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getMaxCount: no optimization, maxCount = ");
            sb2.append(iMin);
            C1G59.LJIILJJIL(c1776250wDM2, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb2));
            o1(this, iMin);
            return iMin;
        }
        Map map = (Map) AICreationReducedRequestOptimizationConfig.LIZIZ.getValue();
        if (this.w) {
            if (effect != null) {
                if (C418540GMn.LJJJI(effect)) {
                    Integer num = (Integer) map.get(C418540GMn.LJII(effect));
                    if (num != null) {
                        int iIntValue3 = num.intValue();
                        int iMin2 = Math.min(iMin, iIntValue3);
                        C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getMaxCount: found settings for suite, fallbackCount = ");
                        sb3.append(iMin);
                        sb3.append(", settings = ");
                        sb3.append(iIntValue3);
                        sb3.append(", maxCount = ");
                        sb3.append(iMin2);
                        C1G59.LJIILJJIL(c1776250wDM3, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb3));
                        o1(this, iMin2);
                        return iMin2;
                    }
                    if (effect == null) {
                    }
                }
                effectId = effect.getEffectId();
            }
            effectId = null;
        } else if (effect == null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        Integer num2 = (Integer) map.get(effectId);
        if (num2 != null) {
            iMin = num2.intValue();
        } else {
            if (effect != null) {
                effect_source_id = effect.getEffect_source_id();
            }
            Integer num3 = (Integer) map.get(effect_source_id);
            if (num3 != null) {
                iMin = num3.intValue();
            }
        }
        C1776250wDM c1776250wDM4 = C1776250wDM.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getMaxCount: maxCount = ");
        sb4.append(iMin);
        C1G59.LJIILJJIL(c1776250wDM4, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb4));
        o1(this, iMin);
        return iMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    public final void x1(List<? extends Effect> list) {
        String effectListString;
        Object next;
        String effectId;
        String str;
        List<AISuiteSlotModel> suiteSlotModels;
        ?? EmptyList = list;
        if (!this.w) {
            return;
        }
        ((ArrayList) this.P0).clear();
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setAISuite(Boolean.TRUE);
        }
        if (getCreationData().realFromDraft()) {
            AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel2 != null && (suiteSlotModels = aiCreationEditModel2.getSuiteSlotModels()) != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(suiteSlotModels, 10));
                for (AISuiteSlotModel aISuiteSlotModel : suiteSlotModels) {
                    Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    String effectId2 = aISuiteSlotModel.getEffectId();
                    String str2 = "";
                    if (effectId2 == null) {
                        effectId2 = "";
                    }
                    effect.setEffectId(effectId2);
                    String effectName = aISuiteSlotModel.getEffectName();
                    if (effectName == null) {
                        effectName = "";
                    }
                    effect.setName(effectName);
                    String sdkExtra = aISuiteSlotModel.getSdkExtra();
                    if (sdkExtra != null) {
                        str2 = sdkExtra;
                    }
                    effect.setSdkExtra(str2);
                    effect.setChallenge(aISuiteSlotModel.getChallenge());
                    effect.setMusic(aISuiteSlotModel.getMusic());
                    List<String> iconUrlList = aISuiteSlotModel.getIconUrlList();
                    if (iconUrlList != null) {
                        effect.getIcon_url().setUrl_list(iconUrlList);
                    }
                    String extra = aISuiteSlotModel.getExtra();
                    if (extra != null) {
                        effect.setExtra(extra);
                    }
                    EmptyList.add(effect);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        AICreationEditModel aiCreationEditModel3 = this.d.getAiCreationEditModel();
        if (aiCreationEditModel3 == null || (effectListString = aiCreationEditModel3.getSuiteEffectId()) == null) {
            effectListString = this.d.getEffectListString();
        }
        Iterator it = EmptyList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Effect effect2 = (Effect) next;
                if (Intrinsics.areEqual(effect2.getEffectId(), effectListString) && C418540GMn.LJJIZ(effect2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Effect effect3 = (Effect) next;
        if (effect3 != null) {
            ((ArrayList) this.P0).add(effect3);
            s0(effect3, false);
            if (!getCreationData().realFromDraft()) {
                List<String> music = effect3.getMusic();
                if (music != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
                } else {
                    str = null;
                }
                u0(str);
            }
        }
        for (Effect effect4 : EmptyList) {
            String effectId3 = effect4.getEffectId();
            if (effect3 != null) {
                effectId = effect3.getEffectId();
            } else {
                effectId = null;
            }
            if (!Intrinsics.areEqual(effectId3, effectId) && C418540GMn.LJJIZ(effect4)) {
                ((ArrayList) this.P0).add(effect4);
            }
        }
        if (!getCreationData().realFromDraft()) {
            int iN1 = n1(this.d.getEffect());
            AICreationEditModel aiCreationEditModel4 = this.d.getAiCreationEditModel();
            if (aiCreationEditModel4 != null) {
                List<Effect> list2 = this.P0;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (Effect effect5 : list2) {
                    arrayList.add(new AISuiteSlotModel(effect5.getEffectId(), effect5.getName(), effect5.getSdkExtra(), effect5.getChallenge(), effect5.getMusic(), effect5.getIcon_url().getUrl_list(), effect5.getExtra()));
                }
                aiCreationEditModel4.setSuiteSlotModels(CollectionsKt___CollectionsKt.take(arrayList, iN1));
            }
            I50();
        }
    }

    public static final Effect U0(InfiniAICreationComponent infiniAICreationComponent, Effect effect) {
        if (infiniAICreationComponent.w && effect != null && C418540GMn.LJJIZ(effect)) {
            String strLJII = C418540GMn.LJII(effect);
            if (strLJII == null) {
                strLJII = "";
            }
            return (Effect) ((LinkedHashMap) C0G4A.LIZ).get(strLJII);
        }
        return effect;
    }

    public static final void T0(InfiniAICreationComponent infiniAICreationComponent, Effect effect) {
        infiniAICreationComponent.S1(false);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = "特效下载失败，请稍后重试";
        CreativeStyleToastFactory.LIZ(applicationLIZIZ, c677850Qbc).show();
        if (infiniAICreationComponent.x && infiniAICreationComponent.getCreationData().fromDraft() && effect != null) {
            W0(infiniAICreationComponent, effect);
            infiniAICreationComponent.Cc(-1, "", true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void V0(com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent r3, com.ss.android.ugc.effectmanager.effect.model.Effect r4) {
        /*
            java.lang.String r2 = ""
            if (r4 == 0) goto La
            java.lang.String r1 = X.C418540GMn.LJIIIIZZ(r4)
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r4 == 0) goto L14
        Ld:
            java.lang.String r0 = X.C418540GMn.LJI(r4)
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            java.util.List r0 = X.C0G4A.LIZJ(r1, r2)
            if (r0 != 0) goto L1e
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L1e:
            r3.x1(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent.V0(com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent, com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    public static final void b1(InfiniAICreationComponent infiniAICreationComponent, Effect effect) {
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        Effect effect2;
        AICreationEditModel aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel == null || (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) == null || (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(infiniAICreationComponent.F + 1))) == null || (effect2 = aICreationMultipleStylesSlotModel.getEffect()) == null || infiniAICreationComponent.getEffectPlatform().LJJ(effect, true, false)) {
            return;
        }
        infiniAICreationComponent.Z0(effect2, null);
    }

    public static final void o1(InfiniAICreationComponent infiniAICreationComponent, int i) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveMaxCount: value = ");
        sb.append(i);
        C1G59.LJIILJJIL(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
        AICreationEditModel aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setMaxCount(Integer.valueOf(i));
        }
        infiniAICreationComponent.I50();
    }

    public static final void q1(InfiniAICreationComponent infiniAICreationComponent, int i) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savePreloadCount: value = ");
        sb.append(i);
        C1G59.LJIILJJIL(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
        AICreationEditModel aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setPreloadCount(Integer.valueOf(i));
        }
        infiniAICreationComponent.I50();
    }

    public final Object N0(String str, Continuation<? super Effect> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
        IFetchEffectListener iFetchEffectListener = new IFetchEffectListener() { // from class: X.0G1F
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Continuation<Effect> continuation2 = safeContinuation;
                Result.m1866constructorimpl(effect);
                continuation2.resumeWith(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadEffect from effectId onFail: failed to download effect: e = ");
                sb.append(e);
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
                Continuation<Effect> continuation2 = safeContinuation;
                Exception exception = e.getException();
                Intrinsics.checkNotNullExpressionValue(exception, "getException(...)");
                Object objCreateFailure = ResultKt.createFailure(exception);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }
        };
        aICreationEffectDownloader.getClass();
        AICreationEffectDownloader.LIZ(str, iFetchEffectListener);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static final boolean Q0(InfiniAICreationComponent infiniAICreationComponent, Effect effect) {
        List<? extends Effect> list;
        String aigcCreateWay;
        if (infiniAICreationComponent.w) {
            if (effect == null) {
                return false;
            }
            if (!infiniAICreationComponent.getCreationData().realFromDraft()) {
                String strLJIIIIZZ = C418540GMn.LJIIIIZZ(effect);
                String str = "";
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
                String strLJI = C418540GMn.LJI(effect);
                if (strLJI != null) {
                    str = strLJI;
                }
                if (C0G4A.LIZJ(strLJIIIIZZ, str) == null) {
                    return false;
                }
            }
        } else if (infiniAICreationComponent.x) {
            if (effect == null) {
                return false;
            }
            if (!infiniAICreationComponent.getCreationData().realFromDraft()) {
                if (!C418540GMn.LJJIJIIJIL(effect) && (aigcCreateWay = infiniAICreationComponent.d.getAigcCreateWay()) != null && aigcCreateWay.length() != 0) {
                    list = C0G48.LIZIZ;
                } else {
                    list = C0G48.LIZ;
                }
                if (list == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void Z0(final Effect effect, Function0<Unit> function0) {
        if (getEffectPlatform().LJJ(effect, true, false)) {
            this.R.remove(effect.getEffectId());
            s1().onSuccess(effect, null);
            if (function0 != null) {
                function0.invoke();
            }
            b1(this, effect);
            return;
        }
        if (this.R.contains(effect.getEffectId())) {
            s1().onDownloading(effect, null);
            return;
        }
        if (this.R.contains(effect.getEffectId())) {
            return;
        }
        this.R.add(effect.getEffectId());
        s1().onDownloading(effect, null);
        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
        String effectId = effect.getEffectId();
        IEffectDownloadProgressListener iEffectDownloadProgressListener = new IEffectDownloadProgressListener() { // from class: X.0GLQ
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                String effectId2;
                Set<String> set = this.LIZ.R;
                if (effect2 == null || (effectId2 = effect2.getEffectId()) == null) {
                    effectId2 = "";
                }
                set.add(effectId2);
                this.LIZ.s1().onDownloading(effect2, null);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) throws JSONException {
                Effect effect3 = effect2;
                String effectId2 = null;
                this.LIZ.s1().onSuccess(effect3, null);
                if (effect3 != null) {
                    this.LIZ.R.remove(effect.getEffectId());
                    InfiniAICreationComponent infiniAICreationComponent = this.LIZ;
                    String effectId3 = effect3.getEffectId();
                    Effect effect4 = this.LIZ.D;
                    if (effect4 != null) {
                        effectId2 = effect4.getEffectId();
                    }
                    infiniAICreationComponent.H1 = Intrinsics.areEqual(effectId3, effectId2);
                    InfiniAICreationComponent infiniAICreationComponent2 = this.LIZ;
                    if (infiniAICreationComponent2.H1) {
                        infiniAICreationComponent2.Q.compareAndSet(false, true);
                        this.LIZ.dq0(null, false, "", "", false, false);
                        InfiniAICreationComponent infiniAICreationComponent3 = this.LIZ;
                        infiniAICreationComponent3.D1(new ALambdaS534S0200000_9(effect3, infiniAICreationComponent3, 68));
                    } else {
                        infiniAICreationComponent2.Q.compareAndSet(false, true);
                        this.LIZ.dq0(null, false, "", "", false, false);
                        InfiniAICreationComponent.a1(this.LIZ, effect3);
                    }
                }
                InfiniAICreationComponent.b1(this.LIZ, effect);
                CreativeMonitorExperiment.LJII("ai_creation_multi_styles_single_download", new InfiniAIStickerMobExtKt$mobAICreationMultipleStylesSingleDownload$1(0L, effect.getEffectId(), 0, true));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
                AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
                Effect effect3;
                Intrinsics.checkNotNullParameter(e, "e");
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchEffectForMultipleStyles onFail: failed to download effect: e = ");
                sb.append(e);
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
                String effectId2 = null;
                this.LIZ.s1().onFailed(effect2, e, null);
                this.LIZ.R.remove(effect.getEffectId());
                CreativeMonitorExperiment.LJII("ai_creation_multi_styles_single_download", new InfiniAIStickerMobExtKt$mobAICreationMultipleStylesSingleDownload$1(0L, effect.getEffectId(), 1, true));
                String effectId3 = effect.getEffectId();
                AICreationEditModel aiCreationEditModel = this.LIZ.d.getAiCreationEditModel();
                if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(this.LIZ.F))) != null && (effect3 = aICreationMultipleStylesSlotModel.getEffect()) != null) {
                    effectId2 = effect3.getEffectId();
                }
                if (Intrinsics.areEqual(effectId3, effectId2)) {
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = "特效下载失败，请稍后重试";
                    CreativeStyleToastFactory.LIZ(applicationLIZIZ, c677850Qbc).show();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                this.LIZ.s1().onProgress(effect2, i, null);
            }
        };
        aICreationEffectDownloader.getClass();
        AICreationEffectDownloader.LIZ(effectId, iEffectDownloadProgressListener);
    }

    public final String d1(Integer num, String str) {
        if (num != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(num);
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(getCreationData().getEditContextModel().getCreationId(), DraftResourceType.ROOT));
        sb2.append(str);
        sb2.append("/effect_cache/");
        return StringBuilderCache.release(sb2);
    }

    public static final void a1(InfiniAICreationComponent infiniAICreationComponent, Effect effect) throws JSONException {
        String effectId;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        Effect effect2;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels2;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel2;
        Effect effect3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyDownloadedEffect: target effect id = ");
        sb.append(effect.getEffectId());
        sb.append(", current effect id: ");
        AICreationEditModel aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel();
        String effectId2 = null;
        if (aiCreationEditModel != null && (multipleStylesSlotModels2 = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel2 = multipleStylesSlotModels2.get(Integer.valueOf(infiniAICreationComponent.F))) != null && (effect3 = aICreationMultipleStylesSlotModel2.getEffect()) != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        StringBuilderCache.release(sb);
        String effectId3 = effect.getEffectId();
        AICreationEditModel aiCreationEditModel2 = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel2 != null && (multipleStylesSlotModels = aiCreationEditModel2.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(infiniAICreationComponent.F))) != null && (effect2 = aICreationMultipleStylesSlotModel.getEffect()) != null) {
            effectId2 = effect2.getEffectId();
        }
        if (!Intrinsics.areEqual(effectId3, effectId2)) {
            return;
        }
        infiniAICreationComponent.t0(effect, false);
        infiniAICreationComponent.O1(infiniAICreationComponent.F);
        infiniAICreationComponent.A1(infiniAICreationComponent.F, true, AICreationSlotState.LOADING);
    }

    public final void H1(int i, String str) throws JSONException {
        boolean z;
        SlipAIResultType type;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ;
        if (i >= 0 && i < ((ArrayList) this.K).size()) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getType() != SlipAIResultType.PLUS) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("interface", "messageExchange");
            jSONObject.put("stickerName", "AIGCCreation");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", str);
            jSONObject2.put("selectedIndex", i);
            jSONObject.put("data", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendEffectMsg::msg=");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(" isGlobal=");
            sb.append(this.y);
            C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
            InterfaceC741680SwN interfaceC741680SwNH1 = h1();
            if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = iNLEEffectEditorRuntimeLJI.LIZ()) != null) {
                nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ.LJJIIZI(41, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 41L, 10001L, this.y);
                return;
            }
            return;
        }
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendIndexEffectMsg error, index=");
        sb2.append(i);
        sb2.append(", type=");
        SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.K, i);
        if (slipAIResult != null) {
            type = slipAIResult.getType();
        } else {
            type = null;
        }
        sb2.append(type);
        C1G59.LJII(c1776250wDM2, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb2));
    }

    public final void P0(Effect effect, boolean z) {
        Effect effectU0;
        boolean z2;
        boolean z3;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        if (effect != null && C418540GMn.LJJJJIZL(effect)) {
            return;
        }
        if (this.w && effect != null) {
            effectU0 = U0(this, effect);
        } else {
            effectU0 = effect;
        }
        if (effectU0 != null && getEffectPlatform().LJJ(effectU0, true, false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
        if (aiCreationEditModel2 == null || aiCreationEditModel2.getAiCreationQueueInfo() == null || ((aiCreationEditModel = this.d.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.isSuccess())) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zQ0 = Q0(this, effectU0);
        if (z2 && zQ0 && z3) {
            if (effectU0 != null) {
                X1(effectU0);
                V0(this, effectU0);
                W0(this, effectU0);
                t0(effectU0, z);
                InfiniEditEffectData infiniEditEffectData = (InfiniEditEffectData) this.b1.getValue();
                if (infiniEditEffectData != null) {
                    C418540GMn.LJJJJZI(infiniEditEffectData, new ALambdaS893S0100000_9(effectU0, 802));
                    return;
                }
                return;
            }
            return;
        }
        String effectListString = this.d.getEffectListString();
        if (effectListString != null && effectListString.length() != 0) {
            S1(true);
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new InfiniAICreationComponent$fetchEffect$2(effectU0, this, effect, z, null), 3, null);
        } else {
            T0(this, effectU0);
        }
    }

    public final void s0(Effect effect, boolean z) {
        Disposable disposable;
        List<String> challenge;
        ChallengeCenter challengeCenter;
        ArrayList<AVChallenge> challenges;
        String text;
        String text2;
        String strReplaceFirst$default;
        String text3;
        if (effect != null && C418540GMn.LJJJJIZL(effect)) {
            return;
        }
        if (!this.w || (effect != null && C418540GMn.LJJIZ(effect))) {
            if (z && (challengeCenter = getCreationData().getEditChallengeModel().getChallengeCenter()) != null && (challenges = challengeCenter.getChallenges(IChallengeCenter.Type.EDIT_EFFECT)) != null) {
                Iterator<AVChallenge> it = challenges.iterator();
                while (it.hasNext()) {
                    AVChallenge next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("applyChallenge: original text = ");
                    PublishModel publishModel = getCreationData().getPublishModel();
                    if (publishModel != null) {
                        text = publishModel.getText();
                    } else {
                        text = null;
                    }
                    sb.append(text);
                    StringBuilderCache.release(sb);
                    PublishModel publishModel2 = getCreationData().getPublishModel();
                    if (publishModel2 != null) {
                        PublishModel publishModel3 = getCreationData().getPublishModel();
                        if (publishModel3 != null && (text3 = publishModel3.getText()) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('#');
                            sb2.append(next.challengeName);
                            strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(text3, StringBuilderCache.release(sb2), "", false, 4, (Object) null);
                        } else {
                            strReplaceFirst$default = null;
                        }
                        publishModel2.setText(strReplaceFirst$default);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("applyChallenge: replaced text = ");
                    PublishModel publishModel4 = getCreationData().getPublishModel();
                    if (publishModel4 != null) {
                        text2 = publishModel4.getText();
                    } else {
                        text2 = null;
                    }
                    sb3.append(text2);
                    StringBuilderCache.release(sb3);
                }
            }
            ChallengeCenter challengeCenter2 = getCreationData().getEditChallengeModel().getChallengeCenter();
            if (challengeCenter2 != null) {
                challengeCenter2.removeChallenge(IChallengeCenter.Type.EDIT_EFFECT);
            }
            if (effect != null && (challenge = effect.getChallenge()) != null) {
                this.Z = AVChallengeUtils.LIZ(challenge, new ALambdaS893S0100000_9(this, 799));
                return;
            }
            Disposable disposable2 = this.Z;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.Z) != null) {
                disposable.dispose();
            }
            this.Z = null;
        }
    }

    public static final void W0(InfiniAICreationComponent infiniAICreationComponent, Effect effect) {
        List<? extends Effect> listEmptyList;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        String aigcCreateWay;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels2;
        if (!infiniAICreationComponent.x) {
            return;
        }
        if (infiniAICreationComponent.getCreationData().fromDraft()) {
            infiniAICreationComponent.G = infiniAICreationComponent.k1();
            infiniAICreationComponent.K1(infiniAICreationComponent.E);
            return;
        }
        AICreationEditModel aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setMultipleStylesSlotModels(new LinkedHashMap());
        }
        AICreationEditModel aiCreationEditModel2 = infiniAICreationComponent.d.getAiCreationEditModel();
        if (aiCreationEditModel2 != null && (multipleStylesSlotModels2 = aiCreationEditModel2.getMultipleStylesSlotModels()) != null) {
            multipleStylesSlotModels2.put(Integer.valueOf(infiniAICreationComponent.E), new AICreationMultipleStylesSlotModel(effect, infiniAICreationComponent.d.getCustomizedKeywords(), infiniAICreationComponent.d1(Integer.valueOf(infiniAICreationComponent.E), effect.getEffectId()), null));
        }
        if (!C418540GMn.LJJIJIIJIL(effect) && (aigcCreateWay = infiniAICreationComponent.d.getAigcCreateWay()) != null && aigcCreateWay.length() != 0) {
            listEmptyList = C0G48.LIZIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = C0G48.LIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            Effect effect2 = (Effect) obj;
            if (!Intrinsics.areEqual(effect2.getEffectId(), effect.getEffectId()) && C418540GMn.LJJJJJ(effect2)) {
                arrayList.add(obj);
            }
        }
        Lazy lazy = AICreationMultipleStylesExtraEffectCount.LIZ;
        List listTake = CollectionsKt___CollectionsKt.take(arrayList, ((Number) AICreationMultipleStylesExtraEffectCount.LIZ.getValue()).intValue());
        int size = listTake.size();
        for (int i = 0; i < size; i++) {
            int i2 = infiniAICreationComponent.E + i + 1;
            AICreationEditModel aiCreationEditModel3 = infiniAICreationComponent.d.getAiCreationEditModel();
            if (aiCreationEditModel3 != null && (multipleStylesSlotModels = aiCreationEditModel3.getMultipleStylesSlotModels()) != null) {
                multipleStylesSlotModels.put(Integer.valueOf(i2), new AICreationMultipleStylesSlotModel((Effect) listTake.get(i), infiniAICreationComponent.d.getCustomizedKeywords(), infiniAICreationComponent.d1(Integer.valueOf(i2), ((Effect) listTake.get(i)).getEffectId()), null));
            }
        }
        infiniAICreationComponent.G = infiniAICreationComponent.k1();
        infiniAICreationComponent.K1(infiniAICreationComponent.E);
        infiniAICreationComponent.I50();
    }

    public final void t0(Effect effect, boolean z) {
        long jLongValue;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        StickerInfo stickerInfo;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        InfiniEditEffectData editPageEffectData3;
        boolean z2 = true;
        if (effect != null && C418540GMn.LJJJJIZL(effect)) {
            return;
        }
        S1(false);
        this.f13267X = System.currentTimeMillis();
        YD0(effect);
        int iLJ = C699860RQn.LJ(10, effect.getSdk_extra(), "AIGCVideoDuration");
        long j = iLJ * 1000;
        h1().getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, j, 0L, j, "AICreationApplyEffect");
        getCreationData().getPublishModel().setCoverTsp(iLJ);
        InfiniPackData data3 = h1().getData();
        if (data3 != null && (editPageEffectData3 = data3.getEditPageEffectData()) != null) {
            editPageEffectData3.setCoverTimestamp(Float.valueOf(C699860RQn.LIZ(-1.0f, effect.getExtra())));
        }
        VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
        vEEffectFilterParam.effectPath = effect.getUnzipPath();
        vEEffectFilterParam.useLongId = true;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffectId());
        long jLongValue2 = 0;
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        vEEffectFilterParam.longStickerId = jLongValue;
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffectId());
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        }
        vEEffectFilterParam.longRequestId = jLongValue2;
        String extra = effect.getExtra();
        String str = "";
        if (extra == null) {
            extra = "";
        }
        vEEffectFilterParam.stickerTag = extra;
        vEEffectFilterParam.needReload = false;
        this.y = C699860RQn.LJIILJJIL(effect.getSdk_extra(), "is_full_screen");
        dq0(vEEffectFilterParam, z, effect.getEffectId(), effect.getResourceId(), C699860RQn.LJIILIIL(effect, "needDraftCacheDir"), this.y);
        this.d.setEffect(effect);
        this.d.setEffectListString(effect.getEffect_id());
        this.d.setEffectUUidInNle(this.C);
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (data2 = interfaceC741680SwNH1.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null) {
            String effectListString = this.d.getEffectListString();
            if (effectListString != null) {
                str = effectListString;
            }
            editPageEffectData2.setMStickerID(str);
        }
        InterfaceC741680SwN interfaceC741680SwNH12 = h1();
        if (interfaceC741680SwNH12 != null && (data = interfaceC741680SwNH12.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (stickerInfo = editPageEffectData.getStickerInfo()) != null) {
            stickerInfo.setPropSource("aigc");
        }
        Effect effect2 = this.D;
        if (!this.x && this.w) {
            z2 = false;
        }
        s0(effect2, z2);
    }

    @Override // X.C0GLT
    public final boolean af(int i, int i2, Intent intent) {
        return this.L1.onActivityResult(i, i2, intent);
    }

    public static final void X0(InfiniAICreationComponent infiniAICreationComponent, boolean z, Effect effect) {
        Effect effectU0;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        if (infiniAICreationComponent.getCreationData().realFromDraft()) {
            if (infiniAICreationComponent.C != null) {
                InterfaceC741680SwN interfaceC741680SwNH1 = infiniAICreationComponent.h1();
                if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
                    iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{infiniAICreationComponent.C});
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeNormalEffect ");
                sb.append(infiniAICreationComponent.C);
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
            }
            infiniAICreationComponent.J1("");
        }
        infiniAICreationComponent.X1(effect);
        if (infiniAICreationComponent.w) {
            effectU0 = U0(infiniAICreationComponent, effect);
        } else {
            effectU0 = effect;
        }
        if (effectU0 != null) {
            W0(infiniAICreationComponent, effectU0);
            infiniAICreationComponent.t0(effectU0, z);
        }
        InfiniEditEffectData infiniEditEffectData = (InfiniEditEffectData) infiniAICreationComponent.b1.getValue();
        if (infiniEditEffectData != null) {
            C418540GMn.LJJJJZI(infiniEditEffectData, new ALambdaS893S0100000_9(effect, 803));
        }
    }

    public final void A1(int i, boolean z, AICreationSlotState aICreationSlotState) throws JSONException {
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        Effect effect;
        List<String> music;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        String effectListString;
        Integer num;
        Boolean bool;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String imgPath;
        if (i >= 0 && i < ((ArrayList) this.K).size() && ((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getType() != SlipAIResultType.PLUS) {
            String draftDirFilePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) h1().getData().getOriginDataList())).getDraftDirFilePath();
            InfiniEditEffectData editPageEffectData2 = h1().getData().getEditPageEffectData();
            if (editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                if (this.x) {
                    draftDirFilePath = imgPath;
                    editPageSlideEffectMobModel.setAiCreationSelectedImgPath(draftDirFilePath);
                } else {
                    draftDirFilePath = imgPath;
                    editPageSlideEffectMobModel.setAiCreationSelectedImgPath(draftDirFilePath);
                }
            }
        }
        if (this.L.get(Integer.valueOf(i)) == AICreationSlotState.FAILURE && (((num = this.M.get(Integer.valueOf(i))) == null || num.intValue() != 1) && (((bool = this.f13266O.get(Integer.valueOf(i))) == null || bool.booleanValue()) && !this.x))) {
            G1(i);
        } else if (!this.x) {
            H1(i, "AIGCSelect");
        }
        String str = null;
        if (this.w && i >= 0 && i < ((ArrayList) this.K).size()) {
            this.d.setEffect(((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getEffect());
            InterfaceC741680SwN interfaceC741680SwNH1 = h1();
            if (interfaceC741680SwNH1 != null && (data = interfaceC741680SwNH1.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
                Effect effect2 = this.d.getEffect();
                if (effect2 != null) {
                    effectListString = effect2.getEffect_id();
                } else {
                    effectListString = null;
                }
                if ((!this.w || effectListString == null || effectListString.length() == 0) && (effectListString = this.d.getEffectListString()) == null) {
                    effectListString = "";
                }
                editPageEffectData.setMStickerID(effectListString);
            }
            if (aICreationSlotState == AICreationSlotState.SUCCESS) {
                this.d.getEffect();
            }
            if (z) {
                List<String> music2 = ((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getEffect().getMusic();
                if (music2 != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music2);
                }
                u0(str);
            }
            s0(((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(i)).getEffect(), true);
            return;
        }
        if (this.x && i >= 0 && i < ((ArrayList) this.K).size()) {
            if (!z) {
                return;
            }
            AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
            if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(i))) != null && (effect = aICreationMultipleStylesSlotModel.getEffect()) != null && (music = effect.getMusic()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
            }
            u0(str);
            return;
        }
        z1();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I0(com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r37, java.lang.String r38, kotlin.coroutines.Continuation<? super java.lang.Boolean> r39) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent.I0(com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final SlipEffect.SlipAIResult c1(SlipAIResultType slipAIResultType, String str, Effect effect) {
        Effect effect2;
        boolean z;
        UrlModel iconUrl;
        List<String> urlList;
        String str2;
        String str3 = str;
        int i = this.T1;
        this.T1 = i + 1;
        if (effect == null) {
            effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        } else {
            effect2 = effect;
        }
        if (this.x && effect != null && (iconUrl = effect.getIconUrl()) != null && (urlList = iconUrl.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && str2.length() != 0 && str2 != null) {
            str3 = str2;
        }
        if (slipAIResultType == SlipAIResultType.EFFECT && !this.x) {
            z = true;
        } else {
            z = false;
        }
        return new SlipEffect.SlipAIResult(i, slipAIResultType, effect2, "aigc", str3, z);
    }

    /* JADX WARN: Type inference failed for: r0v75, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$actionConfig$1] */
    public InfiniAICreationComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C418320GLr initData) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.i7g;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = initData.LIZ;
        this.d = editPageSlideEffectMobModel;
        this.e = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 341));
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.k = C680170QfM.LIZ(diContainer, C0GLV.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC418200GLf.class);
        this.n = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.o = C680170QfM.LIZ(diContainer, C0SH7.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.p = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.s = C680170QfM.LIZ(diContainer, CreationData.class);
        this.w = B0(editPageSlideEffectMobModel.getEffect());
        this.x = D0(editPageSlideEffectMobModel.getEffect());
        if (!B0(editPageSlideEffectMobModel.getEffect()) && !AigcUgcFusionMainConfig.LIZ()) {
            zLIZ = AICreationAddEnable.LIZ();
        } else {
            zLIZ = false;
        }
        this.z = zLIZ;
        editPageSlideEffectMobModel.getEffect();
        this.A = true;
        CreativeNetworkFactory.LIZLLL();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(743));
        this.C = "";
        this.E = m1();
        this.K = new ArrayList();
        this.L = new HashMap<>();
        this.M = new HashMap<>();
        this.N = new HashMap<>();
        this.f13266O = new HashMap<>();
        this.P = new HashMap<>();
        this.Q = new AtomicBoolean(false);
        this.R = new LinkedHashSet();
        this.U = true;
        this.V = -1;
        this.W = new LinkedHashSet();
        this.H0 = new CompositeDisposable();
        this.P0 = new ArrayList();
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 342));
        this.g1 = new C694510R5y<>();
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 342));
        this.u1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(744));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 343));
        this.x1 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 339));
        this.y1 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 346));
        this.C1 = new IActionConfig() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$actionConfig$1
            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJJ() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJJI() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJJIII(String str) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJJLI() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final C2301291Evk LJJLJLI() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJLLILLLL(float f, float f2) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final boolean LLFF() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLILZ() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLJILJILJ(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLJJIII() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final boolean LLJLLIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final boolean LLLII(MotionEvent motionEvent) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLILZJ() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLJL(SlipEffect slipEffect) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLLLLIL() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLLLLZ() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLLLZ() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLZ() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void cancelEffect() {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void d(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final boolean h() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void l(Effect effect) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void onEffectDownloadFinish(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void s(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void startMonitorFps(String str) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLILZ(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void a0(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final boolean h0(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJLIIL(String clickMethod) {
                Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
                this.a.Cc(-1, "", false, false);
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLIZLLLIL(Long l, String str) {
                IActionConfig.DefaultImpls.mobApplyStepTime(this, str, l);
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void n(int i, SlipEffect data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLIILIL(int i, SlipEffect slipEffect) {
                boolean z;
                Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
                if ((slipEffect instanceof SlipEffect.SlipAIResult) && !this.a.W.contains(Integer.valueOf(i))) {
                    int i2 = i - 1;
                    boolean z2 = false;
                    if (((SlipEffect.SlipAIResult) ((ArrayList) this.a.K).get(i2)).getType() == SlipAIResultType.PLUS) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (((SlipEffect.SlipAIResult) ((ArrayList) this.a.K).get(i2)).getType() == SlipAIResultType.ORIGINAL) {
                        z2 = true;
                    }
                    if (!z && !z2) {
                        this.a.W.add(Integer.valueOf(i));
                        InfiniAIStickerMobExtKt.LIZLLL(this.a.getCreationData(), i, this.a.x, ((SlipEffect.SlipAIResult) slipEffect).getEffect().getEffect_id());
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJJJJJ(int i, SlipEffect slipEffect) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
                long jCurrentTimeMillis = System.currentTimeMillis();
                InfiniAICreationComponent infiniAICreationComponent = this.a;
                int iIntValue2 = 0;
                if (jCurrentTimeMillis - infiniAICreationComponent.V0 <= 500) {
                    return;
                }
                infiniAICreationComponent.V0 = jCurrentTimeMillis;
                int i2 = i - 1;
                if (infiniAICreationComponent.x) {
                    infiniAICreationComponent.x0();
                    if (this.a.L.get(Integer.valueOf(i2)) == AICreationSlotState.LOADING) {
                        Activity activityLJ = C2274291DtI.LJ(this.a);
                        C677850Qbc c677850Qbc = new C677850Qbc();
                        c677850Qbc.LIZ.LIZ = C2274291DtI.LJFF(this.a).getString(R.string.__res_0x7f1103b4);
                        CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
                    } else {
                        HashMap<Integer, Integer> map = this.a.P;
                        Integer numValueOf = Integer.valueOf(i2);
                        Integer num = map.get(numValueOf);
                        if (num == null) {
                            num = 0;
                            map.put(numValueOf, num);
                        }
                        if (num.intValue() >= ((Number) AICreationMultipleStylesMaxRegenerateCount.LIZ.getValue()).intValue()) {
                            Activity activityLJ2 = C2274291DtI.LJ(this.a);
                            C677850Qbc c677850Qbc2 = new C677850Qbc();
                            c677850Qbc2.LIZ.LIZ = C2274291DtI.LJFF(this.a).getString(R.string.__res_0x7f110448);
                            CreativeStyleToastFactory.LIZ(activityLJ2, c677850Qbc2).show();
                        } else if (Intrinsics.areEqual(this.a.f13266O.get(Integer.valueOf(i2)), Boolean.FALSE)) {
                            Activity activityLJ3 = C2274291DtI.LJ(this.a);
                            C677850Qbc c677850Qbc3 = new C677850Qbc();
                            c677850Qbc3.LIZ.LIZ = C2274291DtI.LJFF(this.a).getString(R.string.__res_0x7f1103aa);
                            CreativeStyleToastFactory.LIZ(activityLJ3, c677850Qbc3).show();
                        } else {
                            HashMap<Integer, Integer> map2 = this.a.P;
                            Integer numValueOf2 = Integer.valueOf(i2);
                            Integer num2 = this.a.P.get(Integer.valueOf(i2));
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            map2.put(numValueOf2, Integer.valueOf(iIntValue + 1));
                            this.a.G1(1);
                        }
                    }
                    if (slipEffect instanceof SlipEffect.SlipAIResult) {
                        CreationData creationData = this.a.getCreationData();
                        InfiniAICreationComponent infiniAICreationComponent2 = this.a;
                        boolean z = infiniAICreationComponent2.x;
                        Integer num3 = infiniAICreationComponent2.P.get(Integer.valueOf(i2));
                        if (num3 != null) {
                            iIntValue2 = num3.intValue();
                        }
                        InfiniAIStickerMobExtKt.LIZIZ(creationData, i, iIntValue2, ((SlipEffect.SlipAIResult) slipEffect).getEffect().getEffect_id(), z);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LJI(List<? extends Effect> list, List<String> list2, List<Integer> list3) {
                IActionConfig.DefaultImpls.mobPropSkip(this, list, list2, list3);
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z) {
                IActionConfig.DefaultImpls.LIZLLL(slipBottomStatus, str);
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void a(String str, int i, Effect effect) {
                IActionConfig.DefaultImpls.LIZIZ(effect, str);
            }

            /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x018b  */
            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LLZLL(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r21, com.ss.android.ugc.effectmanager.effect.model.Effect r22, X.C0RVP r23, com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig r24) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 663
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$actionConfig$1.LLZLL(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, com.ss.android.ugc.effectmanager.effect.model.Effect, X.0RVP, com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig):boolean");
            }

            @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
            public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
                IActionConfig.DefaultImpls.showBubbleView(this, z, view, f, i, i2);
            }
        };
        this.L1 = new C0GLM(this);
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(742));
        this.V1 = "InfiniAICreationComponent";
        this.g2 = "";
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 345));
        this.u2 = new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onPropReady$1
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:104:0x0295  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x02a6  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0380  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x03ae A[PHI: r6
              0x03ae: PHI (r6v29 java.lang.Integer) = (r6v28 java.lang.Integer), (r6v37 java.lang.Integer) binds: [B:131:0x037e, B:135:0x038c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:167:0x049e  */
            /* JADX WARN: Removed duplicated region for block: B:199:0x0545  */
            /* JADX WARN: Removed duplicated region for block: B:202:0x0550  */
            /* JADX WARN: Removed duplicated region for block: B:205:0x05a8  */
            /* JADX WARN: Removed duplicated region for block: B:212:0x05c9  */
            /* JADX WARN: Removed duplicated region for block: B:218:0x05eb  */
            /* JADX WARN: Removed duplicated region for block: B:225:0x0610  */
            /* JADX WARN: Removed duplicated region for block: B:242:0x0649  */
            /* JADX WARN: Removed duplicated region for block: B:256:0x06e5  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x017b  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0189 A[PHI: r12
              0x0189: PHI (r12v16 java.lang.Integer) = (r12v15 java.lang.Integer), (r12v17 java.lang.Integer) binds: [B:102:0x028d, B:65:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0196  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x01c7  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0267  */
            /* JADX WARN: Type inference failed for: r12v5, types: [boolean] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r41, java.lang.Integer r42) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1830
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onPropReady$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        this.v2 = new ALambdaS893S0100000_9(this, 811);
        this.x2 = new Function6<Integer, Integer, String, String, String, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onGetAIGCImg$1
            {
                super(6);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0117  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0156  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0178  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0191  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x01aa  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x01ad  */
            @Override // kotlin.jvm.functions.Function6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r98, java.lang.Integer r99, java.lang.String r100, java.lang.String r101, java.lang.String r102, java.util.Map<java.lang.String, ? extends java.lang.String> r103) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 776
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onGetAIGCImg$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        this.y2 = new Function5<Integer, String, Integer, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onAIFailed$1
            {
                super(5);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
            @Override // kotlin.jvm.functions.Function5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r20, java.lang.String r21, java.lang.Integer r22, java.lang.String r23, java.lang.Boolean r24) {
                /*
                    Method dump skipped, instructions count: 294
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onAIFailed$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        this.C2 = new ALambdaS946S0100000_9(this, 65);
        this.G2 = new ALambdaS893S0100000_9(this, 814);
        this.P2 = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0GLT
    public final void Cc(int i, String enterMethod, boolean z, boolean z2) throws Resources.NotFoundException {
        List<C1373490ljk> listLIZIZ;
        C0U93 c0u93LIZIZ;
        C0U93 c0u93LIZIZ2;
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        Pair pair;
        C0U93 c0u93LIZLLL2;
        int i2;
        int i3;
        Effect effect;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        String effectId;
        Effect effect2;
        Effect effect3;
        List<AISuiteSlotModel> suiteSlotModels;
        AISuiteSlotModel aISuiteSlotModel;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Effect effect4 = this.D;
        if ((effect4 != null && C418540GMn.LJJJJIZL(effect4) && z) || this.G == 0) {
            return;
        }
        if (((Boolean) this.u1.getValue()).booleanValue()) {
            if (!this.a.isAdded((Scene) this.x1.getValue())) {
                this.a.add(this.c, (Scene) this.x1.getValue(), "AI_Creation_aigc_unify_old");
            }
        } else if (!this.a.isAdded((Scene) this.p1.getValue())) {
            this.a.add(this.c, (Scene) this.p1.getValue(), "AI_Creation_aigc_unify_old");
        }
        Object first = null;
        if (z && this.U) {
            this.U = false;
            String draftDirFilePath = getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
            ArrayList arrayList = new ArrayList();
            if (this.A) {
                arrayList.add(c1(SlipAIResultType.ORIGINAL, draftDirFilePath, null));
            }
            if (this.w) {
                int i4 = this.G;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (getCreationData().realFromDraft()) {
                        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
                        if (aiCreationEditModel != null && (suiteSlotModels = aiCreationEditModel.getSuiteSlotModels()) != null && (aISuiteSlotModel = (AISuiteSlotModel) CollectionsKt___CollectionsKt.getOrNull(suiteSlotModels, i5)) != null) {
                            effect3 = effect;
                            Effect effect5 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                            String effectId2 = aISuiteSlotModel.getEffectId();
                            String str = "";
                            if (effectId2 == null) {
                                effectId2 = "";
                            }
                            effect3.setEffectId(effectId2);
                            String effectName = aISuiteSlotModel.getEffectName();
                            if (effectName == null) {
                                effectName = "";
                            }
                            effect3.setName(effectName);
                            String sdkExtra = aISuiteSlotModel.getSdkExtra();
                            if (sdkExtra != null) {
                                str = sdkExtra;
                            }
                            effect3.setSdkExtra(str);
                            effect3.setChallenge(aISuiteSlotModel.getChallenge());
                            effect3.setMusic(aISuiteSlotModel.getMusic());
                            List<String> iconUrlList = aISuiteSlotModel.getIconUrlList();
                            if (iconUrlList != null) {
                                effect3.getIcon_url().setUrl_list(iconUrlList);
                            }
                            String extra = aISuiteSlotModel.getExtra();
                            if (extra != null) {
                                effect3.setExtra(extra);
                            }
                        } else {
                            effect3 = null;
                        }
                    } else {
                        effect3 = (Effect) CollectionsKt___CollectionsKt.getOrNull(this.P0, i5);
                    }
                    arrayList.add(c1(SlipAIResultType.EFFECT, draftDirFilePath, effect3));
                }
            } else if (this.x) {
                if (this.z) {
                    i3 = this.G - 1;
                } else {
                    i3 = this.G;
                }
                for (int i6 = 1; i6 < i3; i6++) {
                    SlipAIResultType slipAIResultType = SlipAIResultType.EFFECT;
                    AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
                    if (aiCreationEditModel2 != null && (multipleStylesSlotModels = aiCreationEditModel2.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(i6))) != null) {
                        effect = aICreationMultipleStylesSlotModel.getEffect();
                    } else {
                        effect = null;
                    }
                    arrayList.add(c1(slipAIResultType, draftDirFilePath, effect));
                }
            } else {
                if (this.z) {
                    i2 = this.G - 1;
                } else {
                    i2 = this.G;
                }
                for (int i7 = 1; i7 < i2; i7++) {
                    arrayList.add(c1(SlipAIResultType.EFFECT, draftDirFilePath, null));
                }
            }
            if (this.z) {
                arrayList.add(c1(SlipAIResultType.PLUS, null, null));
            }
            s1().changeSlipData(arrayList);
            this.K = arrayList;
            y1();
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDefaultSlideData, imgCount=");
            sb.append(this.G);
            sb.append(", slideData.size=");
            sb.append(((ArrayList) this.K).size());
            C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
            lq(this.E);
            if (!this.v) {
                this.v = true;
                CreationData creationData = getCreationData();
                int i8 = this.E;
                boolean z3 = this.x;
                SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.K, i8);
                if (slipAIResult != null && (effect2 = slipAIResult.getEffect()) != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
                InfiniAIStickerMobExtKt.LJ(creationData, effectId, i8, z3, false);
            }
        }
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showSlideSlipStickerView show=");
        sb2.append(z);
        sb2.append(", uiAreaManager=");
        InterfaceC767530Twy interfaceC767530TwyT1 = t1();
        if (interfaceC767530TwyT1 != null && (c0u93LIZLLL2 = C768780Tyz.LIZLLL(interfaceC767530TwyT1)) != null) {
            listLIZIZ = c0u93LIZLLL2.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        sb2.append(C768780Tyz.LIZJ(listLIZIZ));
        C1G59.LJII(c1776250wDM2, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb2));
        InterfaceC767530Twy interfaceC767530TwyT12 = t1();
        if (interfaceC767530TwyT12 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyT12)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null && (pair = (Pair) c1374920lm3LJ.getValue()) != null) {
            first = pair.getFirst();
        }
        boolean z4 = !Intrinsics.areEqual(first, C1373290ljQ.LIZ);
        if (z && z4 && !CreationReviewerExtKt.Z(getCreationData())) {
            InterfaceC767530Twy interfaceC767530TwyT13 = t1();
            if (interfaceC767530TwyT13 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyT13)) != null) {
                c0u93LIZIZ2.LJFF(new C1373390lja(C0GLT.class), UIAreaManagerReason.AICreation);
            }
            s1().showSlideSlip(false, i, SlipBottomStatus.HORIZONTAL, false, true, AFLambdaS305S0000000_9.get$arr$(630));
            try {
                s1().updateSlideToolView(((SlipEffect.SlipAIResult) ((ArrayList) this.K).get(this.F)).getEffect(), false);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.inf16", "sslsli4stiv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            i1().rV("aigcProp", true);
            return;
        }
        InterfaceC767530Twy interfaceC767530TwyT14 = t1();
        if (interfaceC767530TwyT14 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyT14)) != null) {
            c0u93LIZIZ.LJFF(new C1373250ljM(C0GLT.class), UIAreaManagerReason.AICreation);
        }
        s1().closeSlideSlip(i, SlipBottomStatus.GONE, AFLambdaS305S0000000_9.get$arr$(629), z2, true);
        i1().rV("aigcProp", false);
    }

    public final void z0(int i, AICreationSlotState aICreationSlotState, Integer num, String str, Boolean bool) {
        this.L.get(Integer.valueOf(i));
        this.L.put(Integer.valueOf(i), aICreationSlotState);
        if (aICreationSlotState == AICreationSlotState.SUCCESS) {
            this.M.remove(Integer.valueOf(i));
        } else if (num != null) {
            this.M.put(Integer.valueOf(i), num);
        }
        if (bool != null) {
            this.f13266O.put(Integer.valueOf(i), bool);
        }
        if (str != null && str.length() != 0) {
            this.N.put(Integer.valueOf(i), str);
        }
    }

    public final int dq0(VEEffectFilterParam vEEffectFilterParam, boolean z, String str, String str2, boolean z2, boolean z3) {
        Boolean boolValueOf;
        boolean z4;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        C0GNE c0gne;
        String strD1;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        C0GNE c0gne2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchEffect isNewAIGCPipeLine=");
        Effect effect = this.D;
        if (effect != null) {
            boolValueOf = Boolean.valueOf(C418540GMn.LJJJJIZL(effect));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        Effect effect2 = this.D;
        boolean z5 = true;
        if (effect2 != null && C418540GMn.LJJJJIZL(effect2)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            return -1;
        }
        InterfaceC741680SwN interfaceC741680SwNH1 = h1();
        if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            if (z) {
                clearEffectCache();
            }
            String str3 = "remove effect";
            if (vEEffectFilterParam == null) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("old remove effect ");
                sb2.append(this.C);
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb2));
                String str4 = this.C;
                if (str4 == null || str4.length() == 0) {
                    return -1;
                }
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{this.C});
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", "old remove effect success");
                YD0(null);
                J1("");
                if (z) {
                    V1(this);
                }
                InterfaceC741680SwN interfaceC741680SwNH12 = h1();
                if (interfaceC741680SwNH12 != null && (c0gne2 = (C0GNE) this.j.getValue(this, T2[3])) != null) {
                    c0gne2.UR(interfaceC741680SwNH12, "remove effect");
                }
                return -1;
            }
            N1();
            C712070Rpi c712070Rpi = new C712070Rpi();
            c712070Rpi.LIZJ = 0L;
            c712070Rpi.LIZLLL = -2L;
            c712070Rpi.LJ = vEEffectFilterParam.effectPath;
            c712070Rpi.LJFF = vEEffectFilterParam.stickerTag;
            c712070Rpi.LJI = String.valueOf(vEEffectFilterParam.longStickerId);
            if (z2 && str != null && str.length() != 0) {
                if (this.x) {
                    AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
                    if (aiCreationEditModel != null && (multipleStylesSlotModels = aiCreationEditModel.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(this.F))) != null) {
                        strD1 = aICreationMultipleStylesSlotModel.getEffectCachePath();
                    } else {
                        strD1 = null;
                    }
                } else {
                    strD1 = d1(null, str);
                }
                c712070Rpi.LJIIL = strD1;
                if (strD1 != null) {
                    File file = new File(strD1);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(file.getAbsolutePath());
                    sb3.append("/customized_prop");
                    this.f13265J = StringBuilderCache.release(sb3);
                    C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("operateGlobalAllowedPaths add path=");
                    sb4.append(strD1);
                    C1G59.LJII(c1776250wDM2, "edit-effect-cache", StringBuilderCache.release(sb4));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strD1);
                    NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_ADD);
                }
            }
            boolean z6 = this.H1;
            if (z6) {
                c712070Rpi.LJIILIIL = z6;
                this.H1 = false;
            }
            String str5 = vEEffectFilterParam.effectPath;
            if (str5 != null && str5.length() != 0) {
                String str6 = this.C;
                if (str6 != null && str6.length() != 0) {
                    z5 = false;
                }
                if (z5) {
                    c712070Rpi.LJIIJJI = Boolean.valueOf(!z3);
                    J1(iNLEEffectEditorRuntimeLJI.b5(c712070Rpi));
                    C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("addNormalEffect ");
                    sb5.append(this.C);
                    sb5.append(" isGlobal: ");
                    sb5.append(z3);
                    C1G59.LJII(c1776250wDM3, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb5));
                    str3 = "add effect";
                } else {
                    c712070Rpi.LIZIZ(this.C);
                    iNLEEffectEditorRuntimeLJI.G5(c712070Rpi);
                    C1776250wDM c1776250wDM4 = C1776250wDM.LIZIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("updateNormalEffect ");
                    sb6.append(this.C);
                    sb6.append(" isGlobal: ");
                    sb6.append(z3);
                    C1G59.LJII(c1776250wDM4, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb6));
                    str3 = "update effect";
                }
                C756220Tej.LIZ(25, str);
                C756220Tej.LIZ(26, str2);
            } else {
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{this.C});
                YD0(null);
                J1("");
                V1(this);
                C1776250wDM c1776250wDM5 = C1776250wDM.LIZIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("remove effect ");
                sb7.append(this.C);
                C1G59.LJII(c1776250wDM5, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb7));
            }
            InterfaceC741680SwN interfaceC741680SwNH13 = h1();
            if (interfaceC741680SwNH13 != null && (c0gne = (C0GNE) this.j.getValue(this, T2[3])) != null) {
                c0gne.UR(interfaceC741680SwNH13, str3);
            }
        }
        return 0;
    }
}
