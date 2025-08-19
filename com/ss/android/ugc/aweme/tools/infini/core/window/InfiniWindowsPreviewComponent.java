package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.AbstractC2274651Dts;
import X.AbstractC2401751ItO;
import X.AbstractC2401761ItP;
import X.AbstractC694000R3z;
import X.AbstractC767230TwU;
import X.C0HJY;
import X.C0R40;
import X.C0R66;
import X.C0R9I;
import X.C0RK8;
import X.C0S08;
import X.C0SG4;
import X.C0SKJ;
import X.C0SMV;
import X.C0SOG;
import X.C0SPM;
import X.C0T5S;
import X.C0T77;
import X.C0TXP;
import X.C0U07;
import X.C0U2K;
import X.C1029020cm9;
import X.C1373030lj0;
import X.C1373100lj7;
import X.C1395270mIs;
import X.C1EWL;
import X.C1EWO;
import X.C1EWQ;
import X.C1G59;
import X.C2276561Dwx;
import X.C2401731ItM;
import X.C2402171Iu4;
import X.C421590GYg;
import X.C429210GlY;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C705340Rer;
import X.C724860SOr;
import X.C725320SQl;
import X.C725660SRt;
import X.C731310Sfe;
import X.C736560So7;
import X.C736770SoS;
import X.C758540TiT;
import X.C758590TiY;
import X.C759160TjT;
import X.C760850TmC;
import X.C764390Tru;
import X.C764410Trw;
import X.C766130Tui;
import X.C766840Tvr;
import X.C767150TwM;
import X.C767390Twk;
import X.C767400Twl;
import X.C767430Two;
import X.C767490Twu;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC428940Gl7;
import X.InterfaceC429620GmD;
import X.InterfaceC429750GmQ;
import X.InterfaceC429780GmT;
import X.InterfaceC438330H0q;
import X.InterfaceC677140QaT;
import X.InterfaceC680210QfQ;
import X.InterfaceC717770Ryu;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC760660Tlt;
import X.InterfaceC760890TmG;
import X.InterfaceC767380Twj;
import X.InterfaceC767420Twn;
import Y.AComparatorS69S0000000_16;
import Y.AConsumerS105S0100000_18;
import Y.AObjectS287S0100000_17;
import Y.AObjectS288S0100000_18;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEModelChangeListener;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEventTrace;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.mediapublic.nlesession.NLESingleEditorMediaSessionPublic;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosNotesAutoPlayExperiment;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.editframe.InfiniEditFrameEventOptimize;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.payload.PayloadType;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.property.EditPreDecode;
import com.ss.android.ugc.aweme.property.EditPreDecodeLogicCallType;
import com.ss.android.ugc.aweme.property.FixEditFakeFrameGoneTimeDelay;
import com.ss.android.ugc.aweme.property.FixEditPreDecodeANR;
import com.ss.android.ugc.aweme.property.FixInfiniPlayerOnStartGetPreviewFrameFail;
import com.ss.android.ugc.aweme.property.FixInfiniSwitchBug;
import com.ss.android.ugc.aweme.property.InfiniEditFirstFrameVeEventTrace;
import com.ss.android.ugc.aweme.property.InfiniVeSingleInstanceAsyncRenderForFirstFrame;
import com.ss.android.ugc.aweme.property.NoteEnableMultiSlotSwitchUpdataFrame;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.property.SinglePackFakeFrameFetchTypeOpt;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.editor.CtrlFirstFrameUltraBmpAction;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.EditBeautyUseVeFrame;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.EnableDynamicFps;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewPageScene;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiPlayerInfoListenerList;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import dmt.av.video.SingleImageCoverBitmapData;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS110S0201000_18;
import kotlin.jvm.internal.ALambdaS23S0410000_18;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS2S0000200_16;
import kotlin.jvm.internal.ALambdaS35S0300100_17;
import kotlin.jvm.internal.ALambdaS3S0320000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS81S0210000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class InfiniWindowsPreviewComponent extends LogicComponent<InfiniWindowsPreviewApi> implements InterfaceC680210QfQ, InfiniWindowsPreviewApi, InterfaceC1882870yzK, InterfaceC429750GmQ {
    public static final C766130Tui C3;
    public static final /* synthetic */ KProperty<Object>[] G3;
    public final MutableLiveData<List<InterfaceC741680SwN>> A;
    public final Lazy B;
    public final C694510R5y<Unit> C;
    public boolean C1;
    public final MutableLiveData<InterfaceC741680SwN> C2;
    public final C694510R5y<InfiniWindowsPreviewApi.PackFrom> D;
    public final C694510R5y<LegacyWindowPreviewApi.PackFrom> E;
    public final C694510R5y<Pair<InterfaceC741680SwN, C0SOG>> F;
    public final C694510R5y<Pair<InterfaceC741680SwN, C0SOG>> G;
    public final C694510R5y<Triple<InterfaceC741680SwN, Boolean, Long>> G2;
    public final C694510R5y<Integer> H;
    public final InfiniMultiPlayerInfoListenerList H0;
    public volatile boolean H1;
    public final C694510R5y<Triple<InterfaceC741680SwN, String, Long>> H2;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<C736770SoS> f13233J;
    public InfiniWindowsPreviewApi.LoopMode K;
    public String L;
    public final C694510R5y<Pair<InterfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom>> L0;
    public final C694510R5y<Long> L1;
    public final MutableLiveData<Pair<InfiniWindowsPreviewApi.LoopMode, String>> M;
    public final List<AnimatorSet> N;

    /* renamed from: O, reason: collision with root package name */
    public final Map<InterfaceC741680SwN, InfiniWindowsPreviewApi.LivePlayState> f13234O;
    public boolean P;
    public final Lazy P0;
    public final C694510R5y<Long> P1;
    public final C694510R5y<Pair<String, CtrlFirstFrameUltraBmpAction>> P2;
    public final HashSet<String> Q;
    public final MutableLiveData<C0SPM> R;
    public long S;
    public AbstractC2401761ItP T;
    public final MutableLiveData<Long> T1;
    public final Set<InfiniWindowsPreviewApi.InterceptPlayReason> T2;
    public final MutableLiveData<Pair<AbstractC2401761ItP, Boolean>> U;
    public final MutableLiveData<Pair<AbstractC2401761ItP, Boolean>> V;
    public final HashSet<String> V0;
    public final MutableLiveData<Long> V1;
    public boolean V2;
    public final MutableLiveData<Pair<AbstractC2401751ItO, Boolean>> W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<C764390Tru> f13235X;

    /* renamed from: Y, reason: collision with root package name */
    public final C694510R5y<Pair<Integer, Float>> f13236Y;
    public final C694510R5y<C0T77> Z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final HashSet<String> b1;
    public final C692300Qyv<Boolean> b2;
    public final Lazy c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public InfiniWindowsDealerView g;
    public final C694510R5y<Pair<InterfaceC741680SwN, C731310Sfe>> g1;
    public final C692300Qyv<Boolean> g2;
    public C0HJY h;
    public InfiniMultiNLEHelper i;
    public C736560So7 j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<InterfaceC741680SwN, ConcurrentHashMap<Integer, MutableLiveData<String>>> f13237m;
    public final C694510R5y<Pair<Integer, Integer>> n;
    public Integer o;
    public boolean o3;
    public Disposable p;
    public final C694510R5y<Pair<InterfaceC741680SwN, C0U2K>> p1;
    public final C692300Qyv<Boolean> p2;
    public final C680160QfL q;
    public final CompositeDisposable r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public List<C0SKJ> f13238t;
    public final String u;
    public final C694510R5y<Pair<Boolean, UIAreaManagerReason>> u1;
    public final MutableLiveData<Long> u2;
    public InterfaceC756950Tfu v;
    public boolean v1;
    public final MutableLiveData<C0T5S> v2;
    public final Lazy w;
    public final List<InfiniWindow> x;
    public boolean x1;
    public final MutableLiveData<C0U07> x2;
    public final MutableLiveData<C429210GlY> y;
    public long y1;
    public final C694510R5y<Long> y2;
    public final MutableLiveData<C725660SRt> z;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void Kg1() {
        this.V2 = true;
    }

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y C5() {
        return this.Z;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y EN() {
        return this.G2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final LiveData Ec() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData Ee0() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y Fj() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y Fs0() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y G71() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData GF() {
        return this.x2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C692300Qyv HS() {
        return this.b2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData JD0() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData K51() {
        return this.T1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final List<InfiniWindow> Ky() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData L40() {
        return this.f13235X;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData Nm() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C692300Qyv PP0() {
        return this.g2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C705340Rer Ph() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y Q10() {
        return this.g1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final LiveData R9() {
        return this.V;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y Si1() {
        return this.u1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y Vs0() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData WL() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C705340Rer Y2() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y YR0() {
        return this.p1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final LiveData Yh() {
        return this.V1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y Yh0() {
        return this.P1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y az0() {
        return this.L1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y dh0() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C692300Qyv eI() {
        return this.p2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData f9() {
        return this.f13233J;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y g91() {
        return this.E;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData kP() {
        return this.C2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData oP0() {
        return this.v2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y rl() {
        return this.f13236Y;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData uX() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y vE0() {
        return this.H2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData xM0() {
        return this.u2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final C694510R5y y90() {
        return this.P2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InterfaceC756950Tfu Ae() {
        return vd0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.o3 = false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InfiniWindowsDealerView FW0() {
        InfiniWindowsDealerView infiniWindowsDealerView = this.g;
        if (infiniWindowsDealerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            return null;
        }
        return infiniWindowsDealerView;
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.c.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.k.getValue(this, G3[4]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final boolean isPlaying() {
        return Intrinsics.areEqual(F0(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final Rect k20() {
        InfiniWindowsDealerView infiniWindowsDealerView = this.g;
        if (infiniWindowsDealerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            infiniWindowsDealerView = null;
        }
        return infiniWindowsDealerView.LJI();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void s7() {
        tt0(0L, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
    }

    public final C0SG4 u0() {
        return (C0SG4) this.l.getValue(this, G3[5]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final int vH0() {
        C736560So7 c736560So7 = this.j;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        return c736560So7.LIZ();
    }

    public final InterfaceC756950Tfu vd0() {
        InterfaceC756950Tfu interfaceC756950Tfu = this.v;
        if (interfaceC756950Tfu != null) {
            return interfaceC756950Tfu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("infProject");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void yL() {
        InfiniWindowsDealerView infiniWindowsDealerView = this.g;
        if (infiniWindowsDealerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            infiniWindowsDealerView = null;
        }
        infiniWindowsDealerView.S = true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void LLIL() {
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            iNLEPlayerLIZLLL.LLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final long Op0() {
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            return iNLEPlayerLIZLLL.getDuration();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final int eN0() {
        NLEPlayerState nLEPlayerStateState;
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null && (nLEPlayerStateState = iNLEPlayerLIZLLL.state()) != null) {
            return nLEPlayerStateState.swigValue();
        }
        return -1001;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final long fc1() {
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            return iNLEPlayerLIZLLL.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C736560So7 c736560So7 = this.j;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InterfaceC741680SwN r5() {
        C429210GlY value = this.y.getValue();
        if (value != null) {
            return value.LIZ;
        }
        throw new IllegalStateException("no curPack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void Ci0() {
        long currentPosition;
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
            if (infiniMultiNLEHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            } else {
                infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
            }
            INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelper2.LIZLLL();
            if (iNLEPlayerLIZLLL2 != null) {
                currentPosition = iNLEPlayerLIZLLL2.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            iNLEPlayerLIZLLL.seekTime(currentPosition);
        }
    }

    public final Boolean F0() {
        if (InfiniPreviewPlayStatusFix.LIZ()) {
            Pair<AbstractC2401761ItP, Boolean> value = this.U.getValue();
            if (value != null) {
                return value.getSecond();
            }
            return null;
        }
        Pair<AbstractC2401761ItP, Boolean> value2 = this.V.getValue();
        if (value2 != null) {
            return value2.getSecond();
        }
        return null;
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            iNLEPlayerLIZLLL.LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
        }
        InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
        if (infiniMultiNLEHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
        }
        INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelper2.LIZLLL();
        if (iNLEPlayerLIZLLL2 != null) {
            iNLEPlayerLIZLLL2.LLILIL(NLESurfaceFlag.PREVIEW_EXTERNAL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0TwN] */
    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C736560So7 c736560So7 = this.j;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZJ();
        this.o3 = true;
        if (this.h == null) {
            LifecycleOwner lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(this.b, SceneExtensionsKt.LJ(this.a));
            Activity activityRequireActivity = this.a.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            this.h = new C0HJY(activityRequireActivity, lifecycleOwnerLJIIIIZZ, new InterfaceC438330H0q() { // from class: X.0TwN
                @Override // X.InterfaceC438330H0q
                public final void LIZIZ() {
                    AVPerformance aVPerformance = AVPerformance.a;
                    aVPerformance.LJII("tools_ve_pause", "InfiniEditActivity", "");
                    InfiniMultiNLEHelper infiniMultiNLEHelper = this.LIZ.i;
                    if (infiniMultiNLEHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper = null;
                    }
                    infiniMultiNLEHelper.LJI.LJI(false);
                    aVPerformance.end("tools_ve_pause", "InfiniEditActivity", "");
                }

                @Override // X.InterfaceC438330H0q
                public final void LIZ() {
                    int iIntValue;
                    InfiniWindow infiniWindow;
                    boolean zIsEmpty = this.LIZ.T2.isEmpty();
                    InfiniMultiNLEHelper infiniMultiNLEHelper = null;
                    if (!zIsEmpty) {
                        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                        StringBuilder sb = new StringBuilder("WindowsPreview onResume canplay:");
                        sb.append(zIsEmpty);
                        sb.append(" reasons:");
                        Set<InfiniWindowsPreviewApi.InterceptPlayReason> set = this.LIZ.T2;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                        Iterator<InfiniWindowsPreviewApi.InterceptPlayReason> it = set.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().name());
                        }
                        sb.append(arrayList);
                        sb.append(' ');
                        ToolsLogUtil.d(infiniFramework, sb.toString());
                        InfiniWindowsDealerView infiniWindowsDealerView = this.LIZ.g;
                        if (infiniWindowsDealerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                            infiniWindowsDealerView = null;
                        }
                        AbstractC767230TwU activeWindow = infiniWindowsDealerView.getActiveWindow();
                        if (activeWindow != null) {
                            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.LIZ;
                            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends InterfaceC741680SwN>) infiniWindowsPreviewComponent.vd0().LJJIJLIJ(), activeWindow.k);
                            if (iIndexOf != -1) {
                                InfiniMultiNLEHelper infiniMultiNLEHelper2 = infiniWindowsPreviewComponent.i;
                                if (infiniMultiNLEHelper2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                    infiniMultiNLEHelper2 = null;
                                }
                                INLEPlayer iNLEPlayerLJII = infiniMultiNLEHelper2.LJII(iIndexOf);
                                if (iNLEPlayerLJII != null) {
                                    iNLEPlayerLJII.LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
                                }
                                InfiniMultiNLEHelper infiniMultiNLEHelper3 = infiniWindowsPreviewComponent.i;
                                if (infiniMultiNLEHelper3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                    infiniMultiNLEHelper3 = null;
                                }
                                INLEPlayer iNLEPlayerLJII2 = infiniMultiNLEHelper3.LJII(iIndexOf);
                                if (iNLEPlayerLJII2 != null) {
                                    iNLEPlayerLJII2.LLILIL(NLESurfaceFlag.PREVIEW_EXTERNAL);
                                }
                                InfiniMultiNLEHelper infiniMultiNLEHelper4 = infiniWindowsPreviewComponent.i;
                                if (infiniMultiNLEHelper4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                    infiniMultiNLEHelper4 = null;
                                }
                                INLEPlayer iNLEPlayerLJII3 = infiniMultiNLEHelper4.LJII(iIndexOf);
                                if (iNLEPlayerLJII3 != null) {
                                    iNLEPlayerLJII3.LLILII(activeWindow.LIZIZ(), NLESurfaceFlag.PREVIEW_DEFAULT);
                                }
                                TextureView textureViewLIZJ = activeWindow.LIZJ();
                                if (textureViewLIZJ != null) {
                                    InfiniMultiNLEHelper infiniMultiNLEHelper5 = infiniWindowsPreviewComponent.i;
                                    if (infiniMultiNLEHelper5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                        infiniMultiNLEHelper5 = null;
                                    }
                                    INLEPlayer iNLEPlayerLJII4 = infiniMultiNLEHelper5.LJII(iIndexOf);
                                    if (iNLEPlayerLJII4 != null) {
                                        iNLEPlayerLJII4.LLILLL(textureViewLIZJ, NLESurfaceFlag.PREVIEW_EXTERNAL);
                                    }
                                }
                                InterfaceC741680SwN interfaceC741680SwN = activeWindow.k;
                                if (interfaceC741680SwN != null && activeWindow.LIZLLL(interfaceC741680SwN) && (activeWindow instanceof InfiniWindow) && (infiniWindow = (InfiniWindow) activeWindow) != null) {
                                    infiniWindow.LJIJJ("Arbiter performStart");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(this.LIZ.F0(), Boolean.FALSE)) {
                        InfiniWindowsDealerView infiniWindowsDealerView2 = this.LIZ.g;
                        if (infiniWindowsDealerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                            infiniWindowsDealerView2 = null;
                        }
                        AbstractC767230TwU activeWindow2 = infiniWindowsDealerView2.getActiveWindow();
                        if (activeWindow2 != null) {
                            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this.LIZ;
                            if (infiniWindowsPreviewComponent2.vd0().LJIIIIZZ()) {
                                Integer numValueOf = Integer.valueOf(infiniWindowsPreviewComponent2.vd0().LJJIJLIJ().indexOf(infiniWindowsPreviewComponent2.r5()));
                                if (numValueOf.intValue() >= 0) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if (((Boolean) EditPreDecode.LIZ.getValue()).booleanValue() && ((Boolean) FixEditPreDecodeANR.LIZ.getValue()).booleanValue()) {
                                    InfiniMultiNLEHelper infiniMultiNLEHelper6 = infiniWindowsPreviewComponent2.i;
                                    if (infiniMultiNLEHelper6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                        infiniMultiNLEHelper6 = null;
                                    }
                                    INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper6.LIZLLL();
                                    if (iNLEPlayerLIZLLL == null || iNLEPlayerLIZLLL.play() != 0) {
                                        InfiniMultiNLEHelper infiniMultiNLEHelper7 = infiniWindowsPreviewComponent2.i;
                                        if (infiniMultiNLEHelper7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                        } else {
                                            infiniMultiNLEHelper = infiniMultiNLEHelper7;
                                        }
                                        infiniMultiNLEHelper.LJI.LJIIIIZZ(iIntValue, activeWindow2.LIZIZ(), true, Boolean.valueOf(infiniWindowsPreviewComponent2.vd0().LJJIJIIJIL()), null, NLESurfaceFlag.PREVIEW_DEFAULT, activeWindow2.LIZJ(), NLESurfaceFlag.PREVIEW_EXTERNAL);
                                    }
                                } else {
                                    InfiniMultiNLEHelper infiniMultiNLEHelper8 = infiniWindowsPreviewComponent2.i;
                                    if (infiniMultiNLEHelper8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                    } else {
                                        infiniMultiNLEHelper = infiniMultiNLEHelper8;
                                    }
                                    infiniMultiNLEHelper.LJI.LJIIIIZZ(iIntValue, activeWindow2.LIZIZ(), true, Boolean.valueOf(infiniWindowsPreviewComponent2.vd0().LJJIJIIJIL()), null, NLESurfaceFlag.PREVIEW_DEFAULT, activeWindow2.LIZJ(), NLESurfaceFlag.PREVIEW_EXTERNAL);
                                }
                            } else {
                                InfiniMultiNLEHelper infiniMultiNLEHelper9 = infiniWindowsPreviewComponent2.i;
                                if (infiniMultiNLEHelper9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                } else {
                                    infiniMultiNLEHelper = infiniMultiNLEHelper9;
                                }
                                infiniMultiNLEHelper.LJI.LJ(activeWindow2.LIZIZ(), NLESurfaceFlag.PREVIEW_DEFAULT, activeWindow2.LIZJ(), NLESurfaceFlag.PREVIEW_EXTERNAL);
                            }
                            infiniWindowsPreviewComponent2.V0(infiniWindowsPreviewComponent2.T, true);
                            return;
                        }
                        return;
                    }
                    this.LIZ.getClass();
                    if (this.LIZ.r5().getEditor().LJIJJ.invoke().LJIIJ().state() != NLEPlayerState.ENGINE_NOT_CRATED) {
                        return;
                    }
                    InfiniWindowsDealerView infiniWindowsDealerView3 = this.LIZ.g;
                    if (infiniWindowsDealerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                        infiniWindowsDealerView3 = null;
                    }
                    AbstractC767230TwU activeWindow3 = infiniWindowsDealerView3.getActiveWindow();
                    if (activeWindow3 == null) {
                        return;
                    }
                    InfiniWindowsPreviewComponent infiniWindowsPreviewComponent3 = this.LIZ;
                    InfiniMultiNLEHelper infiniMultiNLEHelper10 = infiniWindowsPreviewComponent3.i;
                    if (infiniMultiNLEHelper10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    } else {
                        infiniMultiNLEHelper = infiniMultiNLEHelper10;
                    }
                    infiniMultiNLEHelper.LJI.LJ(activeWindow3.LIZIZ(), NLESurfaceFlag.PREVIEW_DEFAULT, activeWindow3.LIZJ(), NLESurfaceFlag.PREVIEW_EXTERNAL);
                    infiniWindowsPreviewComponent3.V0(infiniWindowsPreviewComponent3.T, true);
                }
            });
        }
    }

    public final class PlayProgressListener extends C764410Trw {
        public final /* synthetic */ InfiniWindowsPreviewComponent LIZLLL;

        @Override // X.C764410Trw, com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
        public final void onPrepared() {
            super.onPrepared();
            if (this.LIZLLL.H1) {
                return;
            }
            String targetPackUUID = this.LIZLLL.getCreationData().getEditorData().getTargetPackUUID();
            if (targetPackUUID != null && targetPackUUID.length() != 0 && !Intrinsics.areEqual(this.LIZ.getData().getUuid(), this.LIZLLL.getCreationData().getEditorData().getTargetPackUUID())) {
                return;
            }
            this.LIZLLL.H1 = true;
        }

        public final void LIZJ() {
            InterfaceC741680SwN interfaceC741680SwN;
            PackEditorRuntime editor;
            Function0<C725320SQl> function0;
            C725320SQl c725320SQlInvoke;
            INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
            INLEMediaSession iNLEMediaSessionLJIIIZ;
            HashMap<String, NLEEventTrace> mapLIZIZ;
            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.LIZLLL;
            if (infiniWindowsPreviewComponent.v1) {
                return;
            }
            infiniWindowsPreviewComponent.v1 = true;
            if (((Boolean) InfiniEditFirstFrameVeEventTrace.LIZ.getValue()).booleanValue() && (interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZLLL.vd0().LJJIJLIJ())) != null && (editor = interfaceC741680SwN.getEditor()) != null && (function0 = editor.LJIJJ) != null && (c725320SQlInvoke = function0.invoke()) != null && (iNLEMultiEditorMediaSession = c725320SQlInvoke.LIZIZ) != null && (iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(0)) != null && (mapLIZIZ = iNLEMediaSessionLJIIIZ.LIZIZ("edit_first_frame")) != null) {
                this.LIZLLL.getCreationData().getEditorData().getTimeStamp().recordVEEvent(mapLIZIZ);
            }
            if (((Boolean) InfiniEditFrameEventOptimize.LIZ.getValue()).booleanValue()) {
                C0R9I.LIZIZ("[onFirstFrameRender] firstFrameEvent ignore");
                return;
            }
            C0R9I.LIZIZ("[onFirstFrameRender] firstFrameEvent post");
            if (EditorPerfOptSwitch.LIZ().getEditPerfMobOpt() || EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt() || EditorPerfOptSwitch.LIZ().getEditProgressBarComponentLazyLoadOpt() || EditorPerfOptSwitch.LIZ().getEditNoteThumbnailComponentLazyLoadOpt() || EditorPerfOptSwitch.LIZ().getEditPreloadMusicOpt()) {
                ThreadExtensionKt.LJFF(new ALambdaS849S0100000_18(this.LIZLLL, 456));
            }
            if (((Boolean) FixEditFakeFrameGoneTimeDelay.LIZ.getValue()).booleanValue()) {
                C1395270mIs.LIZJ(0L, new ALambdaS849S0100000_18(this.LIZLLL, 457));
            } else {
                C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(this.LIZLLL, 458));
            }
        }

        @Override // X.C764410Trw, com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
        public final void LJI() {
            Object type;
            if (!((Boolean) FixInfiniSwitchBug.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(this.LIZ, this.LIZLLL.r5())) {
                return;
            }
            super.LJI();
            InfiniMultiNLEHelper infiniMultiNLEHelper = this.LIZLLL.i;
            InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
            if (infiniMultiNLEHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper = null;
            }
            C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper.LJIIIZ(this.LIZ);
            if (c764410TrwLJIIIZ != null) {
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.LIZLLL;
                c764410TrwLJIIIZ.LIZJ = true;
                List<InfiniWindow> list = infiniWindowsPreviewComponent.x;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((AbstractC767230TwU) next).j, this.LIZ)) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((InfiniWindow) it2.next()).LJIJJ("onFirstFrameRender");
                }
            }
            InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.LIZLLL.i;
            if (infiniMultiNLEHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper3 = null;
            }
            Long lValueOf = Long.valueOf(infiniMultiNLEHelper3.LJIIJJI);
            if (lValueOf.longValue() != 0) {
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this.LIZLLL;
                long jCurrentTimeMillis = System.currentTimeMillis() - lValueOf.longValue();
                infiniWindowsPreviewComponent2.y2.LJFF(Long.valueOf(jCurrentTimeMillis));
                InfiniMobUtils.Companion.EventBuilder eventBuilderLIZ = InfiniMobUtils.Companion.LIZ(infiniWindowsPreviewComponent2.getCreationData());
                InfiniMobUtils.Companion.EventBuilder.LIZLLL(eventBuilderLIZ);
                eventBuilderLIZ.LIZ();
                eventBuilderLIZ.LIZIZ();
                eventBuilderLIZ.LJ();
                eventBuilderLIZ.LJIIIIZZ();
                eventBuilderLIZ.LJI(Integer.valueOf(infiniWindowsPreviewComponent2.vd0().LJJIJLIJ().indexOf(this.LIZ)), "material_location");
                eventBuilderLIZ.LJI(Long.valueOf(jCurrentTimeMillis), "duration");
                eventBuilderLIZ.LJI(this.LIZ.getMode(), "pack_mode");
                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.getData().getOriginDataList(), 0);
                if (infiniClipOriginalData == null || (type = infiniClipOriginalData.getType()) == null) {
                    type = "unknown";
                }
                eventBuilderLIZ.LJI(type, "resource_mode");
                InfiniMultiNLEHelper infiniMultiNLEHelper4 = infiniWindowsPreviewComponent2.i;
                if (infiniMultiNLEHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    infiniMultiNLEHelper4 = null;
                }
                eventBuilderLIZ.LJII("switch_from", infiniMultiNLEHelper4.LJIIL);
                eventBuilderLIZ.LJI(Integer.valueOf(infiniWindowsPreviewComponent2.vd0().LJJIJLIJ().size()), "total_pack_cnt");
                Iterator<T> it3 = this.LIZ.getEditor().LJIIJ().LLJ().iterator();
                long jLJJIL = 0;
                while (it3.hasNext()) {
                    jLJJIL += ((InterfaceC732090Sgu) it3.next()).LJJIL();
                }
                eventBuilderLIZ.LJI(Long.valueOf(jLJJIL), "video_resource_duration_ms");
                eventBuilderLIZ.LJFF("infini_switch_pack_first_frame");
                InfiniMultiNLEHelper infiniMultiNLEHelper5 = infiniWindowsPreviewComponent2.i;
                if (infiniMultiNLEHelper5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    infiniMultiNLEHelper5 = null;
                }
                infiniMultiNLEHelper5.LJIIJJI = 0L;
                InfiniMultiNLEHelper infiniMultiNLEHelper6 = infiniWindowsPreviewComponent2.i;
                if (infiniMultiNLEHelper6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                } else {
                    infiniMultiNLEHelper2 = infiniMultiNLEHelper6;
                }
                infiniMultiNLEHelper2.getClass();
                infiniMultiNLEHelper2.LJIIL = "";
            }
            C1395270mIs.LIZLLL(0L, new ALambdaS543S0200000_18(this.LIZLLL, this, 46));
            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent3 = this.LIZLLL;
            if (infiniWindowsPreviewComponent3.v1) {
                return;
            }
            infiniWindowsPreviewComponent3.y1 = System.currentTimeMillis();
            ThreadExtensionKt.LJFF(new ALambdaS543S0200000_18(this.LIZLLL, this, 47));
            if (!((Boolean) FixEditFakeFrameGoneTimeDelay.LIZ.getValue()).booleanValue()) {
                LIZJ();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlayProgressListener(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN pack) {
            super(pack);
            Intrinsics.checkNotNullParameter(pack, "pack");
            this.LIZLLL = infiniWindowsPreviewComponent;
        }

        @Override // X.C764410Trw, com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
        public final void LIZ(int i, long j) {
            super.LIZ(i, j);
            InfiniMultiNLEHelper infiniMultiNLEHelper = this.LIZLLL.i;
            InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
            if (infiniMultiNLEHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper = null;
            }
            if (((infiniMultiNLEHelper.LJI instanceof NLESingleEditorMediaSessionPublic) && !Intrinsics.areEqual(this.LIZ, this.LIZLLL.r5())) || i == 1) {
                return;
            }
            InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.LIZLLL.i;
            if (infiniMultiNLEHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            } else {
                infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
            }
            C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper2.LJIIIZ(this.LIZ);
            if (c764410TrwLJIIIZ != null) {
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.LIZLLL;
                if (!c764410TrwLJIIIZ.LIZJ) {
                    c764410TrwLJIIIZ.LIZJ = true;
                    List<InfiniWindow> list = infiniWindowsPreviewComponent.x;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((AbstractC767230TwU) next).j, this.LIZ)) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InfiniWindow) it2.next()).LJIJJ("onPlayTime");
                    }
                }
            }
            this.LIZLLL.f13235X.postValue(new C764390Tru(this.LIZLLL.vd0().LJJIJLIJ().indexOf(this.LIZ), this.LIZLLL.r5().getMode(), j / 1000, this.LIZLLL.r5().getEditor().LJIIJ().getDuration(), "onPlayTime"));
        }
    }

    public final boolean P0() {
        InfiniWindowsPreviewApi.SwitchToModel switchToModelX;
        int i;
        List list = (List) this.P0.getValue();
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS69S0000000_16(23));
        }
        InterfaceC677140QaT interfaceC677140QaT = (InterfaceC677140QaT) CollectionsKt___CollectionsKt.getOrNull((List) this.P0.getValue(), 0);
        if (interfaceC677140QaT != null && (switchToModelX = interfaceC677140QaT.x()) != null && (i = C767490Twu.LIZJ[switchToModelX.ordinal()]) != -1) {
            if (i == 1) {
                return true;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InfiniWindowsPreviewApi.LoopMode YT() {
        if (!((Boolean) this.w.getValue()).booleanValue()) {
            return InfiniWindowsPreviewApi.LoopMode.SINGLE;
        }
        if ((CreationReviewerExtKt.LLLLZLLIL(getCreationData()) || CreationReviewerExtKt.LLLZ(getCreationData())) && !PhotosNotesAutoPlayExperiment.INSTANCE.getEnable()) {
            return InfiniWindowsPreviewApi.LoopMode.SINGLE;
        }
        if (CreationReviewerExtKt.LJIIIIZZ(getCreationData())) {
            return InfiniWindowsPreviewApi.LoopMode.SINGLE;
        }
        if (vd0().LJJIJLIJ().size() == 1) {
            return InfiniWindowsPreviewApi.LoopMode.SINGLE;
        }
        return InfiniWindowsPreviewApi.LoopMode.VIEWPAGER;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void ZL0() {
        int iIndexOf = vd0().LJJIJLIJ().indexOf(r5());
        int i = iIndexOf - 1;
        if (i >= 0 && i < vd0().LJJIJLIJ().size()) {
            uN0(vd0().LJJIJLIJ().get(i), "auto_enhance");
        }
        int i2 = iIndexOf + 1;
        if (i2 >= 0 && i2 < vd0().LJJIJLIJ().size()) {
            uN0(vd0().LJJIJLIJ().get(i2), "auto_enhance");
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429780GmT interfaceC429780GmT;
        InterfaceC429620GmD<InterfaceC429750GmQ> interfaceC429620GmDD60;
        super.onDestroy();
        C736560So7 c736560So7 = null;
        if (EditorAnrCrashFixSwitch.LIZ().getNlePlayerDestroyOpt()) {
            InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
            if (infiniMultiNLEHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper = null;
            }
            infiniMultiNLEHelper.getClass();
            final INLEMultiEditorMediaSession mediaSession = infiniMultiNLEHelper.LJI;
            Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.core.nle.MediaSessionDestroyHelper$destroy$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    mediaSession.destroy();
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    long j = jElapsedRealtime2 - jElapsedRealtime;
                    long j2 = jElapsedRealtime3 - jElapsedRealtime2;
                    C0RK8 c0rk8 = C0RK8.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("destroy mediaSession delayed=");
                    sb.append(j);
                    sb.append("ms, duration=");
                    sb.append(j2);
                    sb.append("ms");
                    C1G59.LJIILJJIL(c0rk8, "MediaSessionDestroyHelper", StringBuilderCache.release(sb));
                    CreativeMonitorExperiment.LJII("media_session_async_destroy", new ALambdaS2S0000200_16(j, j2, 1));
                }
            });
        } else {
            InfiniMultiNLEHelper infiniMultiNLEHelper2 = this.i;
            if (infiniMultiNLEHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper2 = null;
            }
            infiniMultiNLEHelper2.LJI.destroy();
        }
        vd0().LJIJ();
        C736560So7 c736560So72 = this.j;
        if (c736560So72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
        } else {
            c736560So7 = c736560So72;
        }
        c736560So7.LIZIZ();
        this.r.clear();
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJ() && (interfaceC429780GmT = (InterfaceC429780GmT) this.f.getValue(this, G3[3])) != null && (interfaceC429620GmDD60 = interfaceC429780GmT.D60()) != null) {
            interfaceC429620GmDD60.LIZJ(this);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        nU0(0L, "onStop", false, true, false);
        if (this.V2) {
            InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
            InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
            if (infiniMultiNLEHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper = null;
            }
            infiniMultiNLEHelper.LJI.LJI(true);
            if (!getActivity().isFinishing()) {
                InfiniWindowsDealerView infiniWindowsDealerView = this.g;
                if (infiniWindowsDealerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                    infiniWindowsDealerView = null;
                }
                AbstractC767230TwU activeWindow = infiniWindowsDealerView.getActiveWindow();
                if (activeWindow != null) {
                    activeWindow.LJIIL();
                }
                InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
                if (infiniMultiNLEHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                } else {
                    infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
                }
                for (C764410Trw c764410Trw : ((ConcurrentHashMap) infiniMultiNLEHelper2.LJIIJ).values()) {
                    c764410Trw.getClass();
                    c764410Trw.LIZJ = false;
                }
            }
        }
        this.V2 = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "progressPerformanceMonitor", "getProgressPerformanceMonitor()Lcom/ss/android/ugc/tools/performance/ProgressPerformanceMonitor;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "activityApi", "getActivityApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniWindowsPreviewComponent.class, "infiniPackDataApi", "getInfiniPackDataApi()Lcom/ss/android/ugc/aweme/tools/infini/core/pack/InfiniPackDataApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        G3 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        C3 = new C766130Tui();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void h90(InterfaceC767380Twj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.H0.remove((Object) listener);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void jr0(List<? extends C0SKJ> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f13238t = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void nT(C0SKJ lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        List<C0SKJ> list = this.f13238t;
        if (list != null) {
            list.add(lifecycle);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void yT(InterfaceC767380Twj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.H0.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void GI0(InterfaceC677140QaT provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ((List) this.P0.getValue()).add(provider);
    }

    public final void N0(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        pack.getEditor().LJIIJ().LJIILIIL(t0(pack));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void Sg(Function0<Unit> onSeekDone) {
        Intrinsics.checkNotNullParameter(onSeekDone, "onSeekDone");
        dC(0L, "seekTimeAsync", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, onSeekDone);
    }

    public final InfiniWindowsPreviewApi.LivePlayState x0(InterfaceC741680SwN interfaceC741680SwN) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f13234O;
        Object obj = linkedHashMap.get(interfaceC741680SwN);
        if (obj == null) {
            obj = InfiniWindowsPreviewApi.LivePlayState.Stop;
            linkedHashMap.put(interfaceC741680SwN, obj);
        }
        return (InfiniWindowsPreviewApi.LivePlayState) obj;
    }

    public static INLEMultiEditorPlayer.LoopMode z0(InfiniWindowsPreviewApi.LoopMode loopMode) {
        int i = C767490Twu.LIZ[loopMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return INLEMultiEditorPlayer.LoopMode.LOOP_NONE_AND_PLAY_ONE;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return INLEMultiEditorPlayer.LoopMode.LOOP_NONE;
                }
                return INLEMultiEditorPlayer.LoopMode.LOOP_NONE;
            }
            return INLEMultiEditorPlayer.LoopMode.LOOP_SINGLE;
        }
        return INLEMultiEditorPlayer.LoopMode.LOOP_NONE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void n60(InfiniWindowsPreviewApi.InterceptPlayReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.T2.add(reason);
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowsPreview addInterceptAutoPlayEvent:");
        sb.append(reason.name());
        sb.append(' ');
        ToolsLogUtil.d(infiniFramework, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void wX(InfiniWindowsPreviewApi.InterceptPlayReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.T2.remove(reason);
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowsPreview removeInterceptAutoPlayEvent:");
        sb.append(reason.name());
        sb.append(' ');
        ToolsLogUtil.d(infiniFramework, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InterfaceC741680SwN wp0(String uuid) {
        Object next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<T> it = vd0().LJJIJLIJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(((InterfaceC741680SwN) next).getData().getUuid(), uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC741680SwN) next;
    }

    public final void B0(String str) {
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("killSurface ");
        sb.append(str);
        sb.append(' ');
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            iNLEPlayerLIZLLL.LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
        }
        InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
        if (infiniMultiNLEHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper3 = null;
        }
        INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelper3.LIZLLL();
        if (iNLEPlayerLIZLLL2 != null) {
            iNLEPlayerLIZLLL2.LLILIL(NLESurfaceFlag.PREVIEW_EXTERNAL);
        }
        InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
        if (infiniMultiNLEHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper2 = infiniMultiNLEHelper4;
        }
        C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper2.LJIIIZ(r5());
        if (c764410TrwLJIIIZ != null) {
            c764410TrwLJIIIZ.LIZJ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final MutableLiveData FR(InterfaceC741680SwN pack) {
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (((LinkedHashMap) this.f13237m).get(pack) == null) {
            this.f13237m.put(pack, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((LinkedHashMap) this.f13237m).get(pack);
        if ((concurrentHashMap2 == null || concurrentHashMap2.get(1560560) == null) && (concurrentHashMap = (ConcurrentHashMap) ((LinkedHashMap) this.f13237m).get(pack)) != null) {
            concurrentHashMap.put(1560560, new MutableLiveData());
        }
        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) ((LinkedHashMap) this.f13237m).get(pack);
        if (concurrentHashMap3 == null) {
            return null;
        }
        return (MutableLiveData) concurrentHashMap3.get(1560560);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InterfaceC741680SwN ky0(boolean z) {
        int iIndexOf = vd0().LJJIJLIJ().indexOf(r5());
        int size = vd0().LJJIJLIJ().size();
        if (size == 1) {
            return null;
        }
        if (iIndexOf == size - 1) {
            if (!z) {
                return null;
            }
            return (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) vd0().LJJIJLIJ());
        }
        int i = iIndexOf + 1;
        if (i >= size) {
            return null;
        }
        return vd0().LJJIJLIJ().get(i);
    }

    public final int t0(InterfaceC741680SwN pack) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) pack.getData().getOriginDataList());
        if (infiniClipOriginalData == null) {
            return 30;
        }
        int originFps = infiniClipOriginalData.getOriginFps();
        C0TXP c0txp = (C0TXP) this.q.getValue(this, G3[6]);
        if (c0txp != null) {
            fValueOf = Float.valueOf(c0txp.CP0(PayloadType.TYPE_INSTANT));
        } else {
            fValueOf = null;
        }
        Lazy lazy = EnableDynamicFps.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            if (fValueOf == null || fValueOf.floatValue() <= 30.0f) {
                return Math.max(24, originFps);
            }
        } else {
            if (((Number) lazy.getValue()).intValue() != 2) {
                return 30;
            }
            if (fValueOf == null || fValueOf.floatValue() <= 50.0f) {
                return Math.max(30, originFps);
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void mj(AbstractC2401761ItP from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.T.LIZ > from.LIZ) {
            return;
        }
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playControl pause: from ");
        sb.append(Reflection.getOrCreateKotlinClass(from.getClass()).getSimpleName());
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        this.T = from;
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            iNLEPlayerLIZLLL.pause();
        }
        if (Intrinsics.areEqual(from, C1373100lj7.LIZIZ)) {
            InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
            if (infiniMultiNLEHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            } else {
                infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
            }
            INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelper2.LIZLLL();
            if (iNLEPlayerLIZLLL2 != null) {
                iNLEPlayerLIZLLL2.T0(536870912L);
            }
        } else if (Intrinsics.areEqual(from, C2402171Iu4.LIZIZ)) {
            InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
            if (infiniMultiNLEHelper4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            } else {
                infiniMultiNLEHelper2 = infiniMultiNLEHelper4;
            }
            INLEPlayer iNLEPlayerLIZLLL3 = infiniMultiNLEHelper2.LIZLLL();
            if (iNLEPlayerLIZLLL3 != null) {
                iNLEPlayerLIZLLL3.T0(536870912L);
            }
        }
        V0(this.T, false);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void rW(AbstractC2401761ItP from) {
        Intrinsics.checkNotNullParameter(from, "from");
        InfiniMultiNLEHelper infiniMultiNLEHelper = null;
        if (this.T.LIZ > from.LIZ) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playControl resume: fail from ");
            sb.append(Reflection.getOrCreateKotlinClass(from.getClass()).getSimpleName());
            C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
            InfiniMultiNLEHelper infiniMultiNLEHelper2 = this.i;
            if (infiniMultiNLEHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            } else {
                infiniMultiNLEHelper = infiniMultiNLEHelper2;
            }
            INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
            if (iNLEPlayerLIZLLL != null) {
                iNLEPlayerLIZLLL.LLIL();
                return;
            }
            return;
        }
        if (!this.o3 && CreationReviewerExtKt.g(getCreationData())) {
            return;
        }
        ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("playControl resume: from ");
        sb2.append(Reflection.getOrCreateKotlinClass(from.getClass()).getSimpleName());
        C1G59.LJIILIIL(infiniFramework2, StringBuilderCache.release(sb2));
        InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
        if (infiniMultiNLEHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper = infiniMultiNLEHelper3;
        }
        INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL2 != null) {
            iNLEPlayerLIZLLL2.play();
        }
        V0(from, true);
        this.T = C1373030lj0.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void RC(InfiniWindowsPreviewApi.PackFrom packFrom, Function1<? super InterfaceC428940Gl7, Unit> env) {
        Intrinsics.checkNotNullParameter(packFrom, "packFrom");
        Intrinsics.checkNotNullParameter(env, "env");
        env.invoke(this.I.getValue());
    }

    public final void V0(AbstractC2401761ItP abstractC2401761ItP, boolean z) {
        if (InfiniPreviewPlayStatusFix.LIZ()) {
            C620802Nn.LIZ(new ALambdaS81S0210000_18(this, abstractC2401761ItP, z, 3));
        } else {
            C1395270mIs.LIZJ(0L, new ALambdaS81S0210000_18(this, abstractC2401761ItP, z, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void HT0(InterfaceC741680SwN pack, INLEPurePlayer.INLEPurePlayerInfoListener playerInfoListener) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(playerInfoListener, "playerInfoListener");
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper.LJIIIZ(pack);
        if (c764410TrwLJIIIZ != null) {
            ((ConcurrentHashMap) c764410TrwLJIIIZ.LIZIZ).remove(playerInfoListener);
        }
    }

    public final void I0(InterfaceC741680SwN interfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom packFrom) {
        boolean z;
        InterfaceC717770Ryu interfaceC717770Ryu;
        if (packFrom != InfiniWindowsPreviewApi.PackFrom.INIT && Intrinsics.areEqual(r5(), interfaceC741680SwN)) {
            z = false;
        } else {
            z = true;
        }
        if (CreationModelRefactor.LIZ() && (interfaceC717770Ryu = (InterfaceC717770Ryu) this.s.getValue(this, G3[7])) != null) {
            interfaceC717770Ryu.tN0(interfaceC741680SwN);
        }
        this.y.setValue(new C429210GlY(interfaceC741680SwN, z, packFrom));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final int J0(long j, long j2) {
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayRange: start: ");
        sb.append(j);
        sb.append(", end: ");
        sb.append(j2);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            return iNLEPlayerLIZLLL.J0(j, j2);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void X4(InterfaceC741680SwN pack, INLEPurePlayer.INLEPurePlayerInfoListener playerInfoListener) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(playerInfoListener, "playerInfoListener");
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        C764410Trw c764410TrwLJIIIIZZ = infiniMultiNLEHelper.LJIIIIZZ(pack, new ALambdaS543S0200000_18(this, pack, 48));
        ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18(this, pack, 49);
        c764410TrwLJIIIIZZ.getClass();
        if (!((ConcurrentHashMap) c764410TrwLJIIIIZZ.LIZIZ).containsKey(playerInfoListener)) {
            ((ConcurrentHashMap) c764410TrwLJIIIIZZ.LIZIZ).put(playerInfoListener, aLambdaS543S0200000_18);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final InfiniWindowsPreviewApi.LoopMode Mc0(InfiniWindowsPreviewApi.LoopMode loopMode, String from) {
        Intrinsics.checkNotNullParameter(loopMode, "loopMode");
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.K == loopMode && Intrinsics.areEqual(this.L, from)) {
            return this.K;
        }
        InfiniWindowsPreviewApi.LoopMode loopMode2 = this.K;
        this.K = loopMode;
        this.L = from;
        if (CreationReviewerExtKt.J(getCreationData())) {
            this.K = InfiniWindowsPreviewApi.LoopMode.SINGLE;
        }
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowsPreview setLoopMode ");
        sb.append(loopMode.name());
        sb.append(" from ");
        sb.append(from);
        ToolsLogUtil.i(infiniFramework, StringBuilderCache.release(sb));
        this.M.setValue(TuplesKt.to(loopMode, from));
        if (!this.P) {
            InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
            if (infiniMultiNLEHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper = null;
            }
            INLEMultiEditorPlayer.LoopMode loopMode3 = z0(this.K);
            infiniMultiNLEHelper.getClass();
            Intrinsics.checkNotNullParameter(loopMode3, "loopMode");
            infiniMultiNLEHelper.LJI.LIZLLL(loopMode3);
        }
        return loopMode2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final boolean cV(boolean z, InfiniWindowsPreviewApi.PackFrom from) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(from, "from");
        if (vd0().LJJIJLIJ().size() <= 1 || this.P) {
            return false;
        }
        if ((from == InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_AUTO || from == InfiniWindowsPreviewApi.PackFrom.PLAYER_END) && System.currentTimeMillis() - this.S < 2000) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "switchToNext ignore case release focus ");
            return false;
        }
        this.S = 0L;
        InfiniWindowsDealerView infiniWindowsDealerView = null;
        if (vd0().LJJIJLIJ().indexOf(r5()) == vd0().LJJIJLIJ().size() - 1) {
            InfiniWindowsDealerView infiniWindowsDealerView2 = this.g;
            if (infiniWindowsDealerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            } else {
                infiniWindowsDealerView = infiniWindowsDealerView2;
            }
            if (infiniWindowsDealerView.getActiveWindow() != null) {
                InterfaceC741680SwN interfaceC741680SwN = vd0().LJJIJLIJ().get(0);
                Pair<AbstractC2401761ItP, Boolean> value = R9().getValue();
                if (value != null) {
                    zBooleanValue = value.getSecond().booleanValue();
                } else {
                    zBooleanValue = true;
                }
                j70(interfaceC741680SwN, true, true, zBooleanValue, false, false, null, from);
            }
        } else {
            if (z) {
                InfiniWindowsDealerView infiniWindowsDealerView3 = this.g;
                if (infiniWindowsDealerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                } else {
                    infiniWindowsDealerView = infiniWindowsDealerView3;
                }
                if (infiniWindowsDealerView.i != null) {
                    infiniWindowsDealerView.u = true;
                    infiniWindowsDealerView.LJJ(infiniWindowsDealerView.l + 1, 1, true, false);
                }
            } else {
                InfiniWindowsDealerView infiniWindowsDealerView4 = this.g;
                if (infiniWindowsDealerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                } else {
                    infiniWindowsDealerView = infiniWindowsDealerView4;
                }
                if (infiniWindowsDealerView.i != null) {
                    infiniWindowsDealerView.LJJ(infiniWindowsDealerView.l + 1, 1, false, false);
                }
            }
            InterfaceC741680SwN interfaceC741680SwNR5 = r5();
            if (interfaceC741680SwNR5 != null) {
                this.L0.LJI(TuplesKt.to(interfaceC741680SwNR5, from));
                return true;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void rV(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (z) {
            this.Q.add(from);
        } else {
            this.Q.remove(from);
        }
        boolean z2 = !this.Q.isEmpty();
        if (this.P == z2) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WindowsPreview setPackFocused Fail ");
            sb.append(z);
            sb.append(" from ");
            sb.append(from);
            sb.append(" , current focus ");
            sb.append(this.Q);
            ToolsLogUtil.i(infiniFramework, StringBuilderCache.release(sb));
            return;
        }
        this.P = z2;
        if (z2) {
            InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
            if (infiniMultiNLEHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper = null;
            }
            INLEMultiEditorPlayer.LoopMode loopMode = INLEMultiEditorPlayer.LoopMode.LOOP_SINGLE;
            infiniMultiNLEHelper.getClass();
            Intrinsics.checkNotNullParameter(loopMode, "loopMode");
            infiniMultiNLEHelper.LJI.LIZLLL(loopMode);
        } else {
            this.S = System.currentTimeMillis();
            C1395270mIs.LIZJ(2000L, new ALambdaS849S0100000_18(this, 470));
        }
        ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("WindowsPreview setPackFocused Success ");
        sb2.append(z);
        sb2.append(" from ");
        sb2.append(from);
        sb2.append(" , current focus ");
        sb2.append(this.Q);
        ToolsLogUtil.i(infiniFramework2, StringBuilderCache.release(sb2));
        this.R.setValue(new C0SPM(from, this.Q, z2));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void uN0(InterfaceC741680SwN pack, String reason) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(reason, "reason");
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = pack.getEditor().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPreview_");
        sb.append(reason);
        iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL(StringBuilderCache.release(sb));
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshPreview pack");
        sb2.append(pack);
        sb2.append("  reason");
        sb2.append(reason);
        sb2.append("  position");
        sb2.append(vd0().LJJIJLIJ().indexOf(pack));
        sb2.append(' ');
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb2));
        InfiniWindowsDealerView infiniWindowsDealerView = this.g;
        if (infiniWindowsDealerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            infiniWindowsDealerView = null;
        }
        for (InfiniWindow infiniWindow : infiniWindowsDealerView.getMItems()) {
            if (Intrinsics.areEqual(infiniWindow.j, pack)) {
                infiniWindow.LJIIL();
                ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("refreshPreview found ");
                sb3.append(infiniWindow.d);
                sb3.append(' ');
                C1G59.LJIILIIL(infiniFramework2, StringBuilderCache.release(sb3));
            }
        }
    }

    public final void U0(InterfaceC741680SwN interfaceC741680SwN, PreviewFrameConfig.TaskFrom taskFrom) {
        int i;
        Disposable disposable;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = interfaceC741680SwN.getEditor().LJIIJ();
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewBitmap: get bitmap when ");
        sb.append(taskFrom);
        sb.append(" valid ");
        sb.append(iNLEMainTrackEditorRuntimeLJIIJ.LLIFFJFJJ());
        C1G59.LIZJ(infiniFramework, StringBuilderCache.release(sb));
        if (C759160TjT.LIZJ(Boolean.valueOf(iNLEMainTrackEditorRuntimeLJIIJ.LLIFFJFJJ()))) {
            Disposable disposable2 = this.p;
            if (disposable2 != null && C759160TjT.LIZJ(Boolean.valueOf(disposable2.isDisposed())) && (disposable = this.p) != null) {
                disposable.dispose();
            }
            if (C767150TwM.LIZIZ(getCreationData())) {
                this.p = C760850TmC.LIZIZ.LIZ(vd0().LJJIJLIJ().indexOf(interfaceC741680SwN), getActivity(), interfaceC741680SwN, taskFrom, C2276561Dwx.LIZIZ(getCreationData())).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(taskFrom, 480), 50), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(taskFrom, 481), 50));
                return;
            }
            if (((Boolean) SinglePackFakeFrameFetchTypeOpt.LIZ.getValue()).booleanValue() && vd0().LJJIJLIJ().size() == 1) {
                i = 4;
            } else {
                i = 0;
            }
            FragmentActivity activity = getActivity();
            int iIndexOf = vd0().LJJIJLIJ().indexOf(interfaceC741680SwN);
            C760850TmC.LIZIZ.LIZ.getClass();
            this.p = iNLEMainTrackEditorRuntimeLJIIJ.LLIIII(activity, C766840Tvr.LIZ(iIndexOf, 1.0f, i, TuplesKt.to(Integer.valueOf(k20().width()), Integer.valueOf(k20().height())), taskFrom, false, 32)).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(taskFrom, 482), 50), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(taskFrom, 483), 50));
        }
    }

    public InfiniWindowsPreviewComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 459));
        this.d = C680170QfM.LIZ(diContainer, InfiniScenario.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC760660Tlt.class);
        C680170QfM.LIZIZ(diContainer, ProgressPerformanceMonitor.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.k = C680170QfM.LIZ(diContainer, CreationData.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.f13237m = new LinkedHashMap();
        this.n = new C694510R5y<>();
        this.q = C680170QfM.LIZIZ(diContainer, C0TXP.class);
        this.r = new CompositeDisposable();
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC717770Ryu.class);
        this.u = "InfiniWindowsPreviewComponent";
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 460));
        this.x = new ArrayList();
        MutableLiveData<C429210GlY> mutableLiveData = new MutableLiveData<>();
        this.y = mutableLiveData;
        this.z = new MutableLiveData<>();
        mutableLiveData.observe(this, new C1029020cm9(new ALambdaS902S0100000_18(this, 471)));
        this.A = new MutableLiveData<>();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 469));
        this.C = new C694510R5y<>();
        C694510R5y<InfiniWindowsPreviewApi.PackFrom> c694510R5y = new C694510R5y<>();
        this.D = c694510R5y;
        this.E = new C694510R5y<>();
        c694510R5y.observe(this, new AObjectS288S0100000_18(this, 38));
        C694510R5y<Pair<InterfaceC741680SwN, C0SOG>> c694510R5y2 = new C694510R5y<>();
        this.F = c694510R5y2;
        this.G = new C694510R5y<>();
        c694510R5y2.observe(this, new AObjectS287S0100000_17(this, 88));
        this.H = new C694510R5y<>();
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 461));
        this.f13233J = new MutableLiveData<>();
        this.K = InfiniWindowsPreviewApi.LoopMode.VIEWPAGER;
        this.L = "Null";
        this.M = new MutableLiveData<>(TuplesKt.to(this.K, this.L));
        this.N = new ArrayList();
        this.f13234O = new LinkedHashMap();
        HashSet<String> hashSet = new HashSet<>();
        this.Q = hashSet;
        this.R = new MutableLiveData<>(new C0SPM("", hashSet, this.P));
        this.T = C1373030lj0.LIZIZ;
        AbstractC2401761ItP abstractC2401761ItP = this.T;
        Boolean bool = Boolean.TRUE;
        MutableLiveData<Pair<AbstractC2401761ItP, Boolean>> mutableLiveData2 = new MutableLiveData<>(TuplesKt.to(abstractC2401761ItP, bool));
        this.U = mutableLiveData2;
        MutableLiveData<Pair<AbstractC2401761ItP, Boolean>> mutableLiveData3 = new MutableLiveData<>(TuplesKt.to(this.T, bool));
        this.V = mutableLiveData3;
        this.W = new MutableLiveData<>(TuplesKt.to(C2401731ItM.LIZIZ(this.T), bool));
        mutableLiveData2.observe(this, new C1029020cm9(new ALambdaS902S0100000_18(this, 472)));
        mutableLiveData3.observe(this, new C1029020cm9(new ALambdaS902S0100000_18(this, 473)));
        this.f13235X = new MutableLiveData<>();
        this.f13236Y = new C694510R5y<>();
        this.Z = new C694510R5y<>();
        this.H0 = new InfiniMultiPlayerInfoListenerList();
        this.L0 = new C694510R5y<>();
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(567));
        this.V0 = new HashSet<>();
        this.b1 = new HashSet<>();
        this.g1 = new C694510R5y<>();
        this.p1 = new C694510R5y<>();
        this.u1 = new C694510R5y<>();
        this.L1 = new C694510R5y<>();
        this.P1 = new C694510R5y<>();
        this.T1 = new MutableLiveData<>();
        this.V1 = new MutableLiveData<>();
        Boolean bool2 = Boolean.FALSE;
        this.b2 = new C692300Qyv<>(bool2);
        this.g2 = new C692300Qyv<>(bool2);
        this.p2 = new C692300Qyv<>(bool2);
        this.u2 = new MutableLiveData<>();
        MutableLiveData<C0T5S> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(new C0T5S(0));
        this.v2 = mutableLiveData4;
        MutableLiveData<C0U07> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(new C0U07(0L, 0L, 0.0f, 0.0f, 0.0f, 0L, 0L, 0.0f, 0.0f, 0.0f, 0));
        this.x2 = mutableLiveData5;
        this.y2 = new C694510R5y<>();
        this.C2 = new MutableLiveData<>();
        final InfiniWindowsPreviewApi.SwitchBuz switchBuz = InfiniWindowsPreviewApi.SwitchBuz.NORMAL;
        new C692300Qyv(new Object(switchBuz) { // from class: X.0QTV
            public final boolean LIZ;
            public final boolean LIZIZ;
            public final InfiniWindowsPreviewApi.SwitchBuz LIZJ;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0QTV) {
                    return CheckNpe.checkEqual(((C0QTV) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("InfiniNLESessionData:%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(switchBuz, "renderControlBuz");
                this.LIZ = false;
                this.LIZIZ = false;
                this.LIZJ = switchBuz;
            }
        });
        this.G2 = new C694510R5y<>();
        this.H2 = new C694510R5y<>();
        this.P2 = new C694510R5y<>();
        this.T2 = new LinkedHashSet();
        this.o3 = true;
    }

    public static void O0(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN interfaceC741680SwN, InfiniWindowsPreviewApi.LivePlayState livePlayState) {
        if (((LinkedHashMap) infiniWindowsPreviewComponent.f13234O).get(interfaceC741680SwN) != livePlayState) {
            infiniWindowsPreviewComponent.f13234O.put(interfaceC741680SwN, livePlayState);
        }
    }

    public final void s0(InfiniWindow infiniWindow, InterfaceC741680SwN interfaceC741680SwN, boolean z) {
        TextureView textureView = infiniWindow.q;
        if (textureView != null) {
            textureView.setAlpha(0.0f);
        }
        if (z) {
            TextureView textureView2 = infiniWindow.q;
            if (textureView2 != null) {
                textureView2.setScaleX(1.0f);
            }
            TextureView textureView3 = infiniWindow.q;
            if (textureView3 != null) {
                textureView3.setScaleY(1.0f);
            }
            SurfaceView surfaceView = infiniWindow.p;
            if (surfaceView != null) {
                surfaceView.setScaleX(1.0f);
            }
            SurfaceView surfaceView2 = infiniWindow.p;
            if (surfaceView2 != null) {
                surfaceView2.setScaleY(1.0f);
            }
        }
        O0(this, interfaceC741680SwN, InfiniWindowsPreviewApi.LivePlayState.Stop);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void xd(String reason, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z2) {
            if (z) {
                this.V0.remove(reason);
            } else {
                this.V0.add(reason);
            }
        } else if (z) {
            this.b1.add(reason);
        } else {
            this.b1.remove(reason);
        }
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept scale event scaleUp:");
        sb.append(z2);
        sb.append(" play:");
        sb.append(z);
        sb.append(" reason:");
        sb.append(reason);
        StringBuilderCache.release(sb);
        C1G59.LJ(infiniFramework);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void K81(InfiniWindowsPreviewApi.PackFrom packFrom, boolean z, boolean z2, Function1<? super InterfaceC760890TmG, ? extends InterfaceC741680SwN> env) {
        Intrinsics.checkNotNullParameter(packFrom, "packFrom");
        Intrinsics.checkNotNullParameter(env, "env");
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePackList() called with: packFrom = ");
        sb.append(packFrom);
        sb.append(", autoPlay = ");
        sb.append(z2);
        sb.append(", env = ");
        sb.append(env);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        mj(C1373030lj0.LIZIZ);
        this.C.LJI(Unit.INSTANCE);
        InterfaceC741680SwN interfaceC741680SwNInvoke = env.invoke(this.B.getValue());
        if (!Intrinsics.areEqual(interfaceC741680SwNInvoke, r5())) {
            B0("updatePackList");
        }
        vd0().LJJIIZI();
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        InfiniWindowsDealerView infiniWindowsDealerView = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver adapterDataSourceObserver = infiniMultiNLEHelper.LJII.LIZ;
        if (adapterDataSourceObserver != null) {
            adapterDataSourceObserver.LIZIZ();
        }
        InfiniWindowsDealerView infiniWindowsDealerView2 = this.g;
        if (infiniWindowsDealerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            infiniWindowsDealerView2 = null;
        }
        boolean z3 = false;
        if (!infiniWindowsDealerView2.f13231m.isFinished()) {
            infiniWindowsDealerView2.LJ(false);
        }
        InfiniWindowsDealerView infiniWindowsDealerView3 = this.g;
        if (infiniWindowsDealerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            infiniWindowsDealerView3 = null;
        }
        InfiniWindowsDealerView infiniWindowsDealerView4 = this.g;
        if (infiniWindowsDealerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
        } else {
            infiniWindowsDealerView = infiniWindowsDealerView4;
        }
        infiniWindowsDealerView3.LJJII(infiniWindowsDealerView.getWindowOffset(), true);
        if (z2 && this.o3) {
            z3 = true;
        }
        j70(interfaceC741680SwNInvoke, z, true, z3, false, false, null, packFrom);
        I0(interfaceC741680SwNInvoke, packFrom);
        this.D.LJI(packFrom);
        this.A.setValue(vd0().LJJIJLIJ());
    }

    public final void A0(final InfiniWindowsDealerView dealerView, final InterfaceC756950Tfu infProject, String rootDir, InterfaceC741680SwN interfaceC741680SwN) {
        InterfaceC767420Twn interfaceC767420Twn;
        C725320SQl c725320SQlInvoke;
        PackEditorRuntime editor;
        NLEEditor nLEEditor;
        PackEditorRuntime editor2;
        Function0<C725320SQl> function0;
        INLEMediaSettings iNLEMediaSettingsLJFF;
        InterfaceC429780GmT interfaceC429780GmT;
        InterfaceC429620GmD<InterfaceC429750GmQ> interfaceC429620GmDD60;
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(infProject, "infProject");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.g = dealerView;
        this.v = infProject;
        boolean z = false;
        if (interfaceC741680SwN != null && infProject.LJJIJLIJ().contains(interfaceC741680SwN)) {
            int iIndexOf = infProject.LJJIJLIJ().indexOf(interfaceC741680SwN);
            if (iIndexOf != 0) {
                this.o = Integer.valueOf(iIndexOf);
                dealerView.setCurItemBeforeWindowSettle(iIndexOf);
            }
            I0(interfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom.INIT);
        } else {
            I0(infProject.LJJIJLIJ().get(0), InfiniWindowsPreviewApi.PackFrom.INIT);
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJ() && (interfaceC429780GmT = (InterfaceC429780GmT) this.f.getValue(this, G3[3])) != null && (interfaceC429620GmDD60 = interfaceC429780GmT.D60()) != null) {
            interfaceC429620GmDD60.LIZIZ(this);
        }
        dealerView.setPacks(infProject.LJJIJLIJ());
        final List<InterfaceC741680SwN> listLJJIJLIJ = infProject.LJJIJLIJ();
        dealerView.setLayoutManager(new C1EWL(listLJJIJLIJ) { // from class: X.0Twe
            public final List<InterfaceC741680SwN> LIZ;

            @Override // X.C1EWL
            public final void LIZIZ() {
            }

            @Override // X.C1EWL
            public final void LIZJ() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(listLJJIJLIJ, "cards");
                this.LIZ = listLJJIJLIJ;
            }

            @Override // X.C1EWL
            public final boolean LIZ(AbstractC767230TwU item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.size() > 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C1EWL
            public final boolean LIZLLL(AbstractC767230TwU item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.e + item.g == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C1EWL
            public final boolean LJ(AbstractC767230TwU item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.e + item.g == this.LIZ.size() - 1) {
                    return true;
                }
                return false;
            }
        });
        dealerView.setWindowFactory(new C1EWQ() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$init$2$1
            @Override // X.C1EWQ
            public final InfiniWindow LIZIZ() {
                return new InfiniWindow(this.b, infProject.LJJIJLIJ());
            }

            /* JADX WARN: Removed duplicated region for block: B:68:0x0204  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0220  */
            @Override // X.C1EWQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    Method dump skipped, instructions count: 557
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$init$2$1.LIZ():void");
            }

            public final void LIZJ(SurfaceView surfaceView, TextureView textureView) {
                Integer numValueOf;
                Boolean boolValueOf;
                SurfaceHolder holder;
                Surface surface;
                boolean zBooleanValue;
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
                InfiniMultiNLEHelper infiniMultiNLEHelper = null;
                if (infiniWindowsPreviewComponent.o != null) {
                    InfiniMultiNLEHelper infiniMultiNLEHelper2 = infiniWindowsPreviewComponent.i;
                    if (infiniMultiNLEHelper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    } else {
                        infiniMultiNLEHelper = infiniMultiNLEHelper2;
                    }
                    INLEMultiEditorMediaSession iNLEMultiEditorMediaSession = infiniMultiNLEHelper.LJI;
                    Integer num = this.o;
                    Intrinsics.checkNotNull(num);
                    int iIntValue = num.intValue();
                    Boolean boolF0 = this.F0();
                    if (boolF0 != null) {
                        zBooleanValue = boolF0.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    iNLEMultiEditorMediaSession.LJIIIIZZ(iIntValue, surfaceView, zBooleanValue, Boolean.valueOf(InfiniVeSingleInstanceAsyncRenderForFirstFrame.LIZ()), null, NLESurfaceFlag.PREVIEW_DEFAULT, textureView, NLESurfaceFlag.PREVIEW_EXTERNAL);
                } else {
                    InfiniWindowsPreviewComponent.C3.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onWindowSettle: ");
                    if (surfaceView != null) {
                        numValueOf = Integer.valueOf(surfaceView.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" isValid ");
                    if (surfaceView != null && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null) {
                        boolValueOf = Boolean.valueOf(surface.isValid());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    StringBuilderCache.release(sb);
                    if (!Intrinsics.areEqual(this.F0(), Boolean.FALSE)) {
                        if (infProject.LJIIIIZZ()) {
                            InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
                            if (infiniMultiNLEHelper3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            } else {
                                infiniMultiNLEHelper = infiniMultiNLEHelper3;
                            }
                            infiniMultiNLEHelper.LJI.LJIIIIZZ(0, surfaceView, true, Boolean.valueOf(InfiniVeSingleInstanceAsyncRenderForFirstFrame.LIZ()), null, NLESurfaceFlag.PREVIEW_DEFAULT, textureView, NLESurfaceFlag.PREVIEW_EXTERNAL);
                        } else {
                            InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
                            if (infiniMultiNLEHelper4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            } else {
                                infiniMultiNLEHelper = infiniMultiNLEHelper4;
                            }
                            infiniMultiNLEHelper.LJI.LJ(surfaceView, NLESurfaceFlag.PREVIEW_DEFAULT, textureView, NLESurfaceFlag.PREVIEW_EXTERNAL);
                        }
                    }
                }
                this.getCreationData().getEditorData().getTimeStamp().setStartPlayTime(System.currentTimeMillis());
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this;
                infiniWindowsPreviewComponent2.Mc0(infiniWindowsPreviewComponent2.K, "onWindowSettle");
            }
        });
        C1EWO c1ewo = new C1EWO() { // from class: X.0TwO
            @Override // X.C1EWO
            public final void LIZIZ(float f) {
                int i;
                C694510R5y<Pair<Integer, Float>> c694510R5y = this.LIZ.f13236Y;
                AbstractC767230TwU activeWindow = dealerView.getActiveWindow();
                if (activeWindow != null) {
                    i = activeWindow.e + activeWindow.g;
                } else {
                    i = 0;
                }
                c694510R5y.LJFF(TuplesKt.to(Integer.valueOf(i), Float.valueOf(f)));
            }

            @Override // X.C1EWO
            public final void onPageScrollStateChanged(int i, int i2) {
                String str;
                InfiniWindowsPreviewComponent.C3.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageScrollStateChanged: state ");
                sb.append(i);
                sb.append(" , direction ");
                if (i2 == 1) {
                    str = "left";
                } else if (i2 == 2) {
                    str = "right";
                } else {
                    str = "none";
                }
                sb.append(str);
                StringBuilderCache.release(sb);
                if (i == 1 && this.LIZ.isPlaying()) {
                    this.LIZ.Mc0(InfiniWindowsPreviewApi.LoopMode.SINGLE, "dragging");
                    this.LIZ.nU0(0L, "dragging", false, false, false);
                }
                this.LIZ.n.LJI(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
            }

            @Override // X.C1EWO
            public final void LIZ(InfiniWindow focusInfiniWindow, boolean z2, boolean z3) {
                NLEPlayerState nLEPlayerStateState;
                InfiniWindowsPreviewApi.PackFrom packFrom;
                InfiniWindowsPreviewApi.PackFrom packFrom2;
                InfiniWindowsPreviewApi.PackFrom packFrom3;
                InfiniWindowsPreviewApi.PackFrom packFrom4;
                Intrinsics.checkNotNullParameter(focusInfiniWindow, "focusInfiniWindow");
                boolean zBooleanValue = true;
                if (z2) {
                    InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.LIZ;
                    if (focusInfiniWindow.j == null) {
                        Throwable th = new Throwable();
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(th, "Infini onPageSelected error: window.preWorkingPack is null");
                        return;
                    }
                    if (!C767150TwM.LIZIZ(infiniWindowsPreviewComponent.getCreationData())) {
                        CreationData creationData = infiniWindowsPreviewComponent.getCreationData();
                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                        if (!CreationReviewerExtKt.LLLJ(creationData)) {
                            InterfaceC741680SwN interfaceC741680SwN2 = focusInfiniWindow.j;
                            Intrinsics.checkNotNull(interfaceC741680SwN2);
                            if (z3) {
                                packFrom3 = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED_MANUAL;
                            } else {
                                packFrom3 = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED;
                            }
                            infiniWindowsPreviewComponent.I0(interfaceC741680SwN2, packFrom3);
                            C694510R5y<Pair<InterfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom>> c694510R5y = infiniWindowsPreviewComponent.L0;
                            InterfaceC741680SwN interfaceC741680SwN3 = focusInfiniWindow.j;
                            Intrinsics.checkNotNull(interfaceC741680SwN3);
                            if (z3) {
                                packFrom4 = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED_MANUAL;
                            } else {
                                packFrom4 = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED;
                            }
                            c694510R5y.LJI(TuplesKt.to(interfaceC741680SwN3, packFrom4));
                            int i = focusInfiniWindow.e + focusInfiniWindow.g;
                            SurfaceView surfaceView = focusInfiniWindow.p;
                            TextureView textureView = focusInfiniWindow.q;
                            InterfaceC741680SwN interfaceC741680SwN4 = focusInfiniWindow.j;
                            Intrinsics.checkNotNull(interfaceC741680SwN4);
                            if (InfiniPackDataReviewerExtKt.LJJJJZI(interfaceC741680SwN4.getData())) {
                                zBooleanValue = false;
                            } else {
                                Boolean boolF0 = infiniWindowsPreviewComponent.F0();
                                if (boolF0 != null) {
                                    zBooleanValue = boolF0.booleanValue();
                                }
                            }
                            InfiniWindowsPreviewComponent.T0(infiniWindowsPreviewComponent, i, surfaceView, textureView, zBooleanValue, "onPageSelected", Boolean.valueOf(infiniWindowsPreviewComponent.P0()));
                            return;
                        }
                    }
                    int i2 = focusInfiniWindow.g + focusInfiniWindow.e;
                    SurfaceView surfaceView2 = focusInfiniWindow.p;
                    TextureView textureView2 = focusInfiniWindow.q;
                    InterfaceC741680SwN interfaceC741680SwN5 = focusInfiniWindow.j;
                    Intrinsics.checkNotNull(interfaceC741680SwN5);
                    if (InfiniPackDataReviewerExtKt.LJJJJZI(interfaceC741680SwN5.getData())) {
                        zBooleanValue = false;
                    } else {
                        Boolean boolF02 = infiniWindowsPreviewComponent.F0();
                        if (boolF02 != null) {
                            zBooleanValue = boolF02.booleanValue();
                        }
                    }
                    InfiniWindowsPreviewComponent.T0(infiniWindowsPreviewComponent, i2, surfaceView2, textureView2, zBooleanValue, "onPageSelected", Boolean.valueOf(infiniWindowsPreviewComponent.P0()));
                    InterfaceC741680SwN interfaceC741680SwN6 = focusInfiniWindow.j;
                    Intrinsics.checkNotNull(interfaceC741680SwN6);
                    if (z3) {
                        packFrom = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED_MANUAL;
                    } else {
                        packFrom = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED;
                    }
                    infiniWindowsPreviewComponent.I0(interfaceC741680SwN6, packFrom);
                    C694510R5y<Pair<InterfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom>> c694510R5y2 = infiniWindowsPreviewComponent.L0;
                    InterfaceC741680SwN interfaceC741680SwN7 = focusInfiniWindow.j;
                    Intrinsics.checkNotNull(interfaceC741680SwN7);
                    if (z3) {
                        packFrom2 = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED_MANUAL;
                    } else {
                        packFrom2 = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED;
                    }
                    c694510R5y2.LJI(TuplesKt.to(interfaceC741680SwN7, packFrom2));
                    return;
                }
                InfiniMultiNLEHelper infiniMultiNLEHelper = this.LIZ.i;
                if (infiniMultiNLEHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    infiniMultiNLEHelper = null;
                }
                INLEPlayer iNLEPlayerLJII = infiniMultiNLEHelper.LJII(focusInfiniWindow.e + focusInfiniWindow.g);
                if (iNLEPlayerLJII == null || (nLEPlayerStateState = iNLEPlayerLJII.state()) == null) {
                    return;
                }
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this.LIZ;
                if (nLEPlayerStateState == NLEPlayerState.STARTED || nLEPlayerStateState == NLEPlayerState.ENGINE_NOT_CRATED) {
                    return;
                }
                int i3 = focusInfiniWindow.e + focusInfiniWindow.g;
                SurfaceView surfaceView3 = focusInfiniWindow.p;
                TextureView textureView3 = focusInfiniWindow.q;
                Boolean boolF03 = infiniWindowsPreviewComponent2.F0();
                if (boolF03 != null) {
                    zBooleanValue = boolF03.booleanValue();
                }
                InfiniWindowsPreviewComponent.T0(infiniWindowsPreviewComponent2, i3, surfaceView3, textureView3, zBooleanValue, "onPageSelected", Boolean.valueOf(infiniWindowsPreviewComponent2.P0()));
            }
        };
        if (dealerView.Q == null) {
            dealerView.Q = new ArrayList();
        }
        List<C1EWO> list = dealerView.Q;
        Intrinsics.checkNotNull(list);
        ((ArrayList) list).add(c1ewo);
        InfiniMultiNLEHelper infiniMultiNLEHelper = null;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        nLEModelLJIIIZ = null;
        nLEModelLJIIIZ = null;
        NLEModel nLEModelLJIIIZ = null;
        InfiniMultiNLEHelper infiniMultiNLEHelper3 = null;
        dealerView.setAutoScrollDuration((int) PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(null, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(dealerView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Twd
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                this.a.L1.LJFF(Long.valueOf(System.currentTimeMillis()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(dealerView.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = G3;
        InfiniScenario infiniScenario = (InfiniScenario) c680150QfK.getValue(this, kPropertyArr[0]);
        if (infProject.LJIIIIZZ()) {
            interfaceC767420Twn = new InterfaceC767420Twn() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$init$createSinglePlayerInfoListener$1
                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZ(int i, INLEPurePlayer player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(this, "this");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZJ(int i, INLEPurePlayer player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(this, "this");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LJ(int i, INLEPurePlayer player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(this, "this");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZLLL(final int i, INLEPurePlayer player) {
                    INLEPlayer iNLEPlayerLJII;
                    Intrinsics.checkNotNullParameter(player, "player");
                    ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayerStart: [");
                    sb.append(i);
                    sb.append(']');
                    C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
                    Intrinsics.checkNotNullParameter(this, "this");
                    final InterfaceC741680SwN interfaceC741680SwN2 = infProject.LJJIJLIJ().get(i);
                    InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
                    InfiniMultiNLEHelper infiniMultiNLEHelper5 = null;
                    if (infiniMultiNLEHelper4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper4 = null;
                    }
                    C764410Trw c764410TrwLJIIIIZZ = infiniMultiNLEHelper4.LJIIIIZZ(interfaceC741680SwN2, new ALambdaS543S0200000_18(this, interfaceC741680SwN2, 54));
                    Intrinsics.checkNotNull(c764410TrwLJIIIIZZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent.PlayProgressListener");
                    player.LLILLIZIL(c764410TrwLJIIIIZZ);
                    InfiniMultiNLEHelper infiniMultiNLEHelper6 = this.i;
                    if (infiniMultiNLEHelper6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    } else {
                        infiniMultiNLEHelper5 = infiniMultiNLEHelper6;
                    }
                    C767390Twk.LIZ(player, infiniMultiNLEHelper5.LJI(interfaceC741680SwN2, new ALambdaS849S0100000_18(this, 466)));
                    player.getDuration();
                    long j = 1000;
                    c764410TrwLJIIIIZZ.getClass();
                    InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = interfaceC741680SwN2.LJIL();
                    if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLJII = infiniMultiNLEHelperLJIL.LJII(i)) != null) {
                        iNLEPlayerLJII.Q0(new INLEModelChangeListener() { // from class: X.0TwZ
                            @Override // com.bytedance.ies.nle.editor_jni.INLEModelChangeListener
                            public final void LIZ(NLEModel newModel) {
                                Intrinsics.checkNotNullParameter(newModel, "newModel");
                                INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = interfaceC741680SwN2.getEditor().LJIIJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("NLEDownloadCallback[");
                                sb2.append(i);
                                sb2.append(']');
                                iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL(StringBuilderCache.release(sb2));
                            }
                        });
                    }
                    if (!OpenNewBrush.LIZ()) {
                        this.N0(interfaceC741680SwN2);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPlayerStart: [");
                    sb2.append(i);
                    sb2.append("] before post");
                    C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb2));
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    if (InfiniPreviewPlayStatusFix.LIZ()) {
                        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
                        infiniWindowsPreviewComponent.U.setValue(TuplesKt.to(infiniWindowsPreviewComponent.T, Boolean.TRUE));
                    }
                    final InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this;
                    final InfiniWindowsDealerView infiniWindowsDealerView = dealerView;
                    C1395270mIs.LIZJ(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$init$createSinglePlayerInfoListener$1$onPlayerStart$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            AbstractC767230TwU activeWindow;
                            InterfaceC741680SwN interfaceC741680SwN3;
                            InterfaceC741680SwN interfaceC741680SwN4;
                            InterfaceC741680SwN interfaceC741680SwN5;
                            InterfaceC741680SwN interfaceC741680SwN6;
                            if (!InfiniPreviewPlayStatusFix.LIZ()) {
                                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent3 = infiniWindowsPreviewComponent2;
                                infiniWindowsPreviewComponent3.V.setValue(TuplesKt.to(infiniWindowsPreviewComponent3.T, Boolean.TRUE));
                            }
                            boolean zLJJIIJ = infiniWindowsDealerView.LJJIIJ(i, false);
                            ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onPlayerStart: [");
                            sb3.append(i);
                            sb3.append("] after post spend ");
                            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            sb3.append(" changed = ");
                            sb3.append(zLJJIIJ);
                            C1G59.LJIILIIL(infiniFramework2, StringBuilderCache.release(sb3));
                            if (zLJJIIJ) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("windowOffsetByLivePos[");
                                sb4.append(i);
                                sb4.append("] : onPlayerStart ");
                                C1G59.LJIILIIL(infiniFramework2, StringBuilderCache.release(sb4));
                                AbstractC767230TwU activeWindow2 = infiniWindowsDealerView.getActiveWindow();
                                if (activeWindow2 != null && (interfaceC741680SwN6 = activeWindow2.k) != null) {
                                    infiniWindowsPreviewComponent2.I0(interfaceC741680SwN6, InfiniWindowsPreviewApi.PackFrom.PLAYER_START);
                                }
                            }
                            if (!FixInfiniPlayerOnStartGetPreviewFrameFail.LIZ()) {
                                AbstractC767230TwU activeWindow3 = infiniWindowsDealerView.getActiveWindow();
                                if (activeWindow3 != null && (interfaceC741680SwN5 = activeWindow3.k) != null) {
                                    infiniWindowsPreviewComponent2.U0(interfaceC741680SwN5, PreviewFrameConfig.TaskFrom.ON_PLAYER_START);
                                }
                            } else if (C767150TwM.LIZIZ(infiniWindowsPreviewComponent2.getCreationData()) && infiniWindowsPreviewComponent2.v1) {
                                AbstractC767230TwU activeWindow4 = infiniWindowsDealerView.getActiveWindow();
                                if (activeWindow4 != null && (interfaceC741680SwN4 = activeWindow4.k) != null) {
                                    infiniWindowsPreviewComponent2.U0(interfaceC741680SwN4, PreviewFrameConfig.TaskFrom.ON_PLAYER_START);
                                }
                            } else if (EditBeautyUseVeFrame.LIZ() && interfaceC741680SwN2.getData().getInfiniBeautyData().getHasApplyBeauty() && (activeWindow = infiniWindowsDealerView.getActiveWindow()) != null && (interfaceC741680SwN3 = activeWindow.k) != null) {
                                infiniWindowsPreviewComponent2.U0(interfaceC741680SwN3, PreviewFrameConfig.TaskFrom.ON_PLAYER_START);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    this.f13235X.postValue(new C764390Tru(i, this.r5().getMode(), 0.0f, player.getDuration() / j, "onPlayStart"));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LJFF(final int i, INLEPurePlayer player) {
                    boolean z2;
                    INLEPlayer iNLEPlayerLJII;
                    SingleImageCoverBitmapData fakePreviewData;
                    SingleImageCoverBitmapData fakePreviewData2;
                    String sourcePath;
                    String packUUID;
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(this, "this");
                    final InterfaceC741680SwN interfaceC741680SwN2 = infProject.LJJIJLIJ().get(i);
                    SingleImageCoverBitmapData fakePreviewData3 = this.getCreationData().getShootModel().getFakePreviewData();
                    if (fakePreviewData3 != null && true == fakePreviewData3.fromGLCache()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    InfiniMultiNLEHelper infiniMultiNLEHelper4 = null;
                    if (z2) {
                        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
                        if (!(infiniWindowsPreviewComponent.a instanceof InfiniPreviewPageScene) && !CreationReviewerExtKt.LLLZI(infiniWindowsPreviewComponent.getCreationData()) && (((fakePreviewData = this.getCreationData().getShootModel().getFakePreviewData()) == null || (packUUID = fakePreviewData.getPackUUID()) == null || packUUID.length() == 0) && (fakePreviewData2 = this.getCreationData().getShootModel().getFakePreviewData()) != null && (sourcePath = fakePreviewData2.getSourcePath()) != null)) {
                            InterfaceC756950Tfu interfaceC756950Tfu = infProject;
                            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this;
                            ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) interfaceC756950Tfu.LJJIJLIJ())).getEditor().LJIIJ().LJJIJIIJIL(sourcePath);
                            SingleImageCoverBitmapData fakePreviewData4 = infiniWindowsPreviewComponent2.getCreationData().getShootModel().getFakePreviewData();
                            if (fakePreviewData4 != null) {
                                fakePreviewData4.setPackUUID(((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) interfaceC756950Tfu.LJJIJLIJ())).getData().getUuid());
                            }
                        }
                    }
                    if (this.b.LJIILIIL(null, C0S08.class) != null) {
                        InfiniMultiNLEHelper infiniMultiNLEHelper5 = this.i;
                        if (infiniMultiNLEHelper5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            infiniMultiNLEHelper5 = null;
                        }
                        infiniMultiNLEHelper5.LJIIJJI(i, 101);
                    } else {
                        InfiniMultiNLEHelper infiniMultiNLEHelper6 = this.i;
                        if (infiniMultiNLEHelper6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            infiniMultiNLEHelper6 = null;
                        }
                        infiniMultiNLEHelper6.LJIIJJI(i, 100);
                    }
                    InfiniMultiNLEHelper infiniMultiNLEHelper7 = this.i;
                    if (infiniMultiNLEHelper7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper7 = null;
                    }
                    C764410Trw c764410TrwLJIIIIZZ = infiniMultiNLEHelper7.LJIIIIZZ(interfaceC741680SwN2, new ALambdaS543S0200000_18(this, interfaceC741680SwN2, 53));
                    Intrinsics.checkNotNull(c764410TrwLJIIIIZZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent.PlayProgressListener");
                    player.LLILLIZIL(c764410TrwLJIIIIZZ);
                    InfiniMultiNLEHelper infiniMultiNLEHelper8 = this.i;
                    if (infiniMultiNLEHelper8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    } else {
                        infiniMultiNLEHelper4 = infiniMultiNLEHelper8;
                    }
                    C767390Twk.LIZ(player, infiniMultiNLEHelper4.LJI(interfaceC741680SwN2, new ALambdaS849S0100000_18(this, 465)));
                    player.getDuration();
                    c764410TrwLJIIIIZZ.getClass();
                    InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = interfaceC741680SwN2.LJIL();
                    if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLJII = infiniMultiNLEHelperLJIL.LJII(i)) != null) {
                        iNLEPlayerLJII.Q0(new INLEModelChangeListener() { // from class: X.0TwY
                            @Override // com.bytedance.ies.nle.editor_jni.INLEModelChangeListener
                            public final void LIZ(NLEModel newModel) {
                                Intrinsics.checkNotNullParameter(newModel, "newModel");
                                INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = interfaceC741680SwN2.getEditor().LJIIJ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NLEDownloadCallback[");
                                sb.append(i);
                                sb.append(']');
                                iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL(StringBuilderCache.release(sb));
                            }
                        });
                    }
                    if (!OpenNewBrush.LIZ()) {
                        this.N0(interfaceC741680SwN2);
                    }
                    this.C2.postValue(interfaceC741680SwN2);
                    if (EditPageAddBeauty.LIZ() && interfaceC741680SwN2.getData().getInfiniBeautyData().getHasApplyBeauty()) {
                        interfaceC741680SwN2.getEditor().LJIJJ.invoke().LJ().LJJLIIJ();
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r20v0, types: [com.bytedance.ies.nle.editor_jni.INLEPurePlayer, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
                /* JADX WARN: Type inference failed for: r5v12, types: [java.util.List] */
                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZIZ(int i, INLEPurePlayer player, boolean z2) {
                    ?? arrayList;
                    Disposable disposable;
                    INLEPlayer iNLEPlayer;
                    Intrinsics.checkNotNullParameter(player, "player");
                    C767400Twl.LIZ(this, player);
                    if (i != -1) {
                        arrayList = CollectionsKt__CollectionsJVMKt.listOf(infProject.LJJIJLIJ().get(i));
                    } else {
                        InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
                        if (infiniMultiNLEHelper4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            infiniMultiNLEHelper4 = null;
                        }
                        Set setKeySet = ((ConcurrentHashMap) infiniMultiNLEHelper4.LJIIJ).keySet();
                        InterfaceC756950Tfu interfaceC756950Tfu = infProject;
                        arrayList = new ArrayList();
                        for (Object obj : setKeySet) {
                            if (!interfaceC756950Tfu.LJJIJLIJ().contains(obj)) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
                    for (InterfaceC741680SwN pack : arrayList) {
                        InfiniMultiNLEHelper infiniMultiNLEHelper5 = infiniWindowsPreviewComponent.i;
                        if (infiniMultiNLEHelper5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            infiniMultiNLEHelper5 = null;
                        }
                        C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper5.LJIIIZ(pack);
                        if (c764410TrwLJIIIZ != null) {
                            player.LLILZIL(c764410TrwLJIIIZ);
                            c764410TrwLJIIIZ.LIZJ = false;
                        }
                        InfiniMultiNLEHelper infiniMultiNLEHelper6 = infiniWindowsPreviewComponent.i;
                        if (infiniMultiNLEHelper6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            infiniMultiNLEHelper6 = null;
                        }
                        infiniMultiNLEHelper6.getClass();
                        Intrinsics.checkNotNullParameter(pack, "pack");
                        INLEListenerCommon iNLEListenerCommon = (INLEListenerCommon) ((ConcurrentHashMap) infiniMultiNLEHelper6.LJIIIZ).get(pack);
                        if (iNLEListenerCommon != null && (player instanceof INLEPlayer) && (iNLEPlayer = (INLEPlayer) player) != null) {
                            iNLEPlayer.L0(iNLEListenerCommon);
                        }
                        List<InfiniWindow> list2 = infiniWindowsPreviewComponent.x;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((ArrayList) list2).iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(((AbstractC767230TwU) next).j, pack)) {
                                arrayList2.add(next);
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            InfiniWindow infiniWindow = (InfiniWindow) it2.next();
                            infiniWindow.getClass();
                            C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(infiniWindow, 453));
                        }
                    }
                    Disposable disposable2 = this.p;
                    if (disposable2 != null && C759160TjT.LIZJ(Boolean.valueOf(disposable2.isDisposed())) && (disposable = this.p) != null) {
                        disposable.dispose();
                    }
                    if (z2) {
                        float duration = player.getDuration() / 1000;
                        this.f13235X.postValue(new C764390Tru(i, this.r5().getMode(), duration, duration, "onPlayerEnd"));
                        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = this;
                        if (!infiniWindowsPreviewComponent2.P) {
                            C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(infiniWindowsPreviewComponent2, 464));
                        }
                    }
                }
            };
        } else {
            interfaceC767420Twn = new InterfaceC767420Twn() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$init$createMultiPlayerInfoListener$1
                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZ(int i, INLEPurePlayer player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infProject.LJJIJLIJ(), i);
                    if (interfaceC741680SwN2 != null) {
                        this.H0.onPlayerPause(interfaceC741680SwN2);
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZLLL(int i, INLEPurePlayer player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infProject.LJJIJLIJ(), i);
                    if (interfaceC741680SwN2 != null) {
                        this.H0.onPlayerStart(interfaceC741680SwN2);
                    }
                    if (InfiniPreviewPlayStatusFix.LIZ()) {
                        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
                        infiniWindowsPreviewComponent.U.setValue(TuplesKt.to(infiniWindowsPreviewComponent.T, Boolean.TRUE));
                    }
                    C1395270mIs.LIZJ(0L, new ALambdaS110S0201000_18(this, dealerView, i, 4));
                    this.f13235X.postValue(new C764390Tru(i, this.r5().getMode(), 0.0f, player.getDuration() / 1000, "onPlayStart"));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LJFF(final int i, INLEPurePlayer player) {
                    INLEPlayer iNLEPlayerLJII;
                    Intrinsics.checkNotNullParameter(player, "player");
                    final InterfaceC741680SwN interfaceC741680SwN2 = infProject.LJJIJLIJ().get(i);
                    this.H0.onPlayerPrepared(interfaceC741680SwN2);
                    InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = interfaceC741680SwN2.LJIL();
                    if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLJII = infiniMultiNLEHelperLJIL.LJII(i)) != null) {
                        iNLEPlayerLJII.Q0(new INLEModelChangeListener() { // from class: X.0TwX
                            @Override // com.bytedance.ies.nle.editor_jni.INLEModelChangeListener
                            public final void LIZ(NLEModel newModel) {
                                Intrinsics.checkNotNullParameter(newModel, "newModel");
                                INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = interfaceC741680SwN2.getEditor().LJIIJ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NLEDownloadCallback[");
                                sb.append(i);
                                sb.append(']');
                                iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL(StringBuilderCache.release(sb));
                            }
                        });
                    }
                    this.N0(interfaceC741680SwN2);
                    this.C2.postValue(interfaceC741680SwN2);
                    if (EditPageAddBeauty.LIZ() && interfaceC741680SwN2.getData().getInfiniBeautyData().getHasApplyBeauty()) {
                        interfaceC741680SwN2.getEditor().LJIJJ.invoke().LJ().LJJLIIJ();
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZJ(int i, INLEPurePlayer player) {
                    Disposable disposable;
                    INLEPlayer iNLEPlayer;
                    Intrinsics.checkNotNullParameter(player, "player");
                    InterfaceC741680SwN pack = infProject.LJJIJLIJ().get(i);
                    this.H0.onPlayerReleased(pack);
                    InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
                    if (infiniMultiNLEHelper4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper4 = null;
                    }
                    C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper4.LJIIIZ(pack);
                    if (c764410TrwLJIIIZ != null) {
                        player.LLILZIL(c764410TrwLJIIIZ);
                        c764410TrwLJIIIZ.LIZJ = false;
                    }
                    InfiniMultiNLEHelper infiniMultiNLEHelper5 = this.i;
                    if (infiniMultiNLEHelper5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper5 = null;
                    }
                    infiniMultiNLEHelper5.getClass();
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    INLEListenerCommon iNLEListenerCommon = (INLEListenerCommon) ((ConcurrentHashMap) infiniMultiNLEHelper5.LJIIIZ).get(pack);
                    if (iNLEListenerCommon != null && (player instanceof INLEPlayer) && (iNLEPlayer = (INLEPlayer) player) != null) {
                        iNLEPlayer.L0(iNLEListenerCommon);
                    }
                    List<InfiniWindow> list2 = this.x;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) list2).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((AbstractC767230TwU) next).j, pack)) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        InfiniWindow infiniWindow = (InfiniWindow) it2.next();
                        infiniWindow.getClass();
                        C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(infiniWindow, 453));
                    }
                    Disposable disposable2 = this.p;
                    if (disposable2 != null && C759160TjT.LIZJ(Boolean.valueOf(disposable2.isDisposed())) && (disposable = this.p) != null) {
                        disposable.dispose();
                    }
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LJ(int i, INLEPurePlayer player) {
                    SingleImageCoverBitmapData fakePreviewData;
                    String sourcePath;
                    Intrinsics.checkNotNullParameter(player, "player");
                    InterfaceC741680SwN interfaceC741680SwN2 = infProject.LJJIJLIJ().get(i);
                    InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
                    InfiniMultiNLEHelper infiniMultiNLEHelper5 = null;
                    if (infiniMultiNLEHelper4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper4 = null;
                    }
                    C764410Trw c764410TrwLJIIIIZZ = infiniMultiNLEHelper4.LJIIIIZZ(interfaceC741680SwN2, new ALambdaS543S0200000_18(this, interfaceC741680SwN2, 52));
                    Intrinsics.checkNotNull(c764410TrwLJIIIIZZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent.PlayProgressListener");
                    player.LLILLIZIL(c764410TrwLJIIIIZZ);
                    InfiniMultiNLEHelper infiniMultiNLEHelper6 = this.i;
                    if (infiniMultiNLEHelper6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper6 = null;
                    }
                    C767390Twk.LIZ(player, infiniMultiNLEHelper6.LJI(interfaceC741680SwN2, new ALambdaS849S0100000_18(this, 463)));
                    player.getDuration();
                    c764410TrwLJIIIIZZ.getClass();
                    if (CreationReviewerExtKt.LLLLJ(this.getCreationData())) {
                        InterfaceC741680SwN interfaceC741680SwN3 = infProject.LJJIJLIJ().get(i);
                        if (((LinkedHashMap) this.f13237m).get(interfaceC741680SwN3) == null) {
                            this.f13237m.put(interfaceC741680SwN3, new ConcurrentHashMap<>());
                            C620802Nn.LIZ(new ALambdaS542S0200000_17(interfaceC741680SwN3, this, 65));
                        }
                    }
                    SingleImageCoverBitmapData fakePreviewData2 = this.getCreationData().getShootModel().getFakePreviewData();
                    if (fakePreviewData2 != null && true == fakePreviewData2.fromGLCache() && !CreationReviewerExtKt.LLLZI(this.getCreationData()) && (fakePreviewData = this.getCreationData().getShootModel().getFakePreviewData()) != null && (sourcePath = fakePreviewData.getSourcePath()) != null) {
                        ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) infProject.LJJIJLIJ())).getEditor().LJIIJ().LJJIJIIJIL(sourcePath);
                    }
                    if (this.b.LJIILIIL(null, C0S08.class) != null) {
                        InfiniMultiNLEHelper infiniMultiNLEHelper7 = this.i;
                        if (infiniMultiNLEHelper7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        } else {
                            infiniMultiNLEHelper5 = infiniMultiNLEHelper7;
                        }
                        infiniMultiNLEHelper5.LJIIJJI(i, 101);
                        return;
                    }
                    InfiniMultiNLEHelper infiniMultiNLEHelper8 = this.i;
                    if (infiniMultiNLEHelper8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    } else {
                        infiniMultiNLEHelper5 = infiniMultiNLEHelper8;
                    }
                    infiniMultiNLEHelper5.LJIIJJI(i, 100);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
                public final void LIZIZ(int i, INLEPurePlayer player, boolean z2) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    C767400Twl.LIZ(this, player);
                    InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infProject.LJJIJLIJ(), i);
                    if (interfaceC741680SwN2 != null) {
                        this.H0.onPlayerEnd(interfaceC741680SwN2);
                    }
                    if (z2) {
                        float duration = player.getDuration() / 1000;
                        this.f13235X.postValue(new C764390Tru(i, this.r5().getMode(), duration, duration, "onPlayerEnd"));
                        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
                        if (!infiniWindowsPreviewComponent.P) {
                            C1395270mIs.LIZLLL(0L, new ALambdaS849S0100000_18(infiniWindowsPreviewComponent, 462));
                        }
                    }
                }
            };
        }
        this.i = new InfiniMultiNLEHelper(infiniScenario, infProject, rootDir, interfaceC767420Twn, new ALambdaS491S0200000_18(infProject, this, 195), new ALambdaS902S0100000_18(dealerView, 475));
        Mc0(YT(), "Default");
        FragmentActivity activity = getActivity();
        CreationData creationData = getCreationData();
        InfiniScenario infiniScenario2 = (InfiniScenario) this.d.getValue(this, kPropertyArr[0]);
        if (this.d.getValue(this, kPropertyArr[0]) == InfiniScenario.EDIT_COMMON && CreationReviewerExtKt.LLLZ(getCreationData())) {
            z = true;
        }
        C736560So7 c736560So7 = new C736560So7(activity, creationData, infiniScenario2, z, new ALambdaS240S0300000_17(dealerView, infProject, this, 124));
        this.j = c736560So7;
        dealerView.setFullScreenHelper(c736560So7);
        dealerView.setCreationData(getCreationData());
        InfiniMultiNLEHelper infiniMultiNLEHelper4 = this.i;
        if (infiniMultiNLEHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper4 = null;
        }
        infProject.LJJIJIL(infiniMultiNLEHelper4);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "NLE_preload");
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", AFLambdaS371S0000000_16.get$arr$(421));
        InfiniMultiNLEHelper infiniMultiNLEHelper5 = this.i;
        if (infiniMultiNLEHelper5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper5 = null;
        }
        infiniMultiNLEHelper5.LIZ();
        if (infProject.LJIIIIZZ()) {
            InfiniMultiNLEHelper infiniMultiNLEHelper6 = this.i;
            if (infiniMultiNLEHelper6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper6 = null;
            }
            C764410Trw c764410TrwLJIIIIZZ = infiniMultiNLEHelper6.LJIIIIZZ(r5(), new ALambdaS849S0100000_18(this, 467));
            InfiniMultiNLEHelper infiniMultiNLEHelper7 = this.i;
            if (infiniMultiNLEHelper7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper7 = null;
            }
            INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper7.LIZLLL();
            if (iNLEPlayerLIZLLL != null) {
                iNLEPlayerLIZLLL.LLILLIZIL(c764410TrwLJIIIIZZ);
            }
            if (OpenNewBrush.LIZ()) {
                int iT0 = t0(r5());
                InfiniMultiNLEHelper infiniMultiNLEHelper8 = this.i;
                if (infiniMultiNLEHelper8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    infiniMultiNLEHelper8 = null;
                }
                INLEMultiEditorMediaSession iNLEMultiEditorMediaSession = infiniMultiNLEHelper8.LJI;
                INLEMediaSession iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(iNLEMultiEditorMediaSession.LJFF());
                if (iNLEMediaSessionLJIIIZ != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionLJIIIZ.LJFF()) != null) {
                    iNLEMediaSettingsLJFF.LJIILIIL(iT0);
                }
            }
        } else if (!infProject.LJIIIIZZ()) {
            InfiniMultiNLEHelper infiniMultiNLEHelper9 = this.i;
            if (infiniMultiNLEHelper9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper9 = null;
            }
            C764410Trw c764410TrwLJIIIIZZ2 = infiniMultiNLEHelper9.LJIIIIZZ(r5(), new ALambdaS849S0100000_18(this, 468));
            InfiniMultiNLEHelper infiniMultiNLEHelper10 = this.i;
            if (infiniMultiNLEHelper10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                infiniMultiNLEHelper10 = null;
            }
            INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelper10.LIZLLL();
            if (iNLEPlayerLIZLLL2 != null) {
                iNLEPlayerLIZLLL2.LLILLIZIL(c764410TrwLJIIIIZZ2);
            }
        }
        if (((Boolean) EditPreDecode.LIZ.getValue()).booleanValue()) {
            C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "EditPreDecode.enable");
            if (((Boolean) EditPreDecodeLogicCallType.LIZ.getValue()).booleanValue()) {
                InfiniMultiNLEHelper infiniMultiNLEHelper11 = this.i;
                if (infiniMultiNLEHelper11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                } else {
                    infiniMultiNLEHelper2 = infiniMultiNLEHelper11;
                }
                infiniMultiNLEHelper2.LJI.LIZIZ().LIZ(new ALambdaS543S0200000_18(infProject, this, 50));
                return;
            }
            if (infProject.LJIIIIZZ()) {
                InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) infProject.LJJIJLIJ());
                if (interfaceC741680SwN2 != null && (editor2 = interfaceC741680SwN2.getEditor()) != null && (function0 = editor2.LJIJJ) != null) {
                    c725320SQlInvoke = function0.invoke();
                } else {
                    c725320SQlInvoke = null;
                }
                InterfaceC741680SwN interfaceC741680SwN3 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) infProject.LJJIJLIJ());
                if (interfaceC741680SwN3 != null && (editor = interfaceC741680SwN3.getEditor()) != null && (nLEEditor = editor.LIZ) != null) {
                    nLEModelLJIIIZ = nLEEditor.LJIIIZ();
                }
                ThreadExtensionKt.LIZIZ(new ALambdaS543S0200000_18(c725320SQlInvoke, nLEModelLJIIIZ, 51));
                return;
            }
            InfiniMultiNLEHelper infiniMultiNLEHelper12 = this.i;
            if (infiniMultiNLEHelper12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            } else {
                infiniMultiNLEHelper3 = infiniMultiNLEHelper12;
            }
            InfiniMultiNLEHelper.LJIIJ(infiniMultiNLEHelper3);
            return;
        }
        if (infProject.LJIIIIZZ()) {
            return;
        }
        InfiniMultiNLEHelper infiniMultiNLEHelper13 = this.i;
        if (infiniMultiNLEHelper13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper = infiniMultiNLEHelper13;
        }
        InfiniMultiNLEHelper.LJIIJ(infiniMultiNLEHelper);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0 A[LOOP:1: B:26:0x00ca->B:28:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0026 A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H50(X.InterfaceC741680SwN r20, boolean r21, java.lang.String r22, com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom r23) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent.H50(X.0SwN, boolean, java.lang.String, com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f9  */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rL(X.InterfaceC741680SwN r45, X.C767190TwQ r46, boolean r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48) {
        /*
            Method dump skipped, instructions count: 1184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent.rL(X.0SwN, X.0TwQ, boolean, kotlin.jvm.functions.Function0):void");
    }

    public static final void E0(final InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, final InterfaceC741680SwN interfaceC741680SwN, boolean z, InfiniWindow infiniWindow, boolean z2) {
        SurfaceView surfaceView;
        if (!z) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "playLive() show texture immediately");
            infiniWindowsPreviewComponent.getClass();
            TextureView textureView = infiniWindow.q;
            if (textureView != null) {
                textureView.setAlpha(1.0f);
            }
            if (z2) {
                TextureView textureView2 = infiniWindow.q;
                if (textureView2 != null) {
                    textureView2.setScaleX(1.08f);
                }
                TextureView textureView3 = infiniWindow.q;
                if (textureView3 != null) {
                    textureView3.setScaleY(1.08f);
                }
                SurfaceView surfaceView2 = infiniWindow.p;
                if (surfaceView2 != null) {
                    surfaceView2.setScaleX(1.08f);
                }
                SurfaceView surfaceView3 = infiniWindow.p;
                if (surfaceView3 != null) {
                    surfaceView3.setScaleY(1.08f);
                }
            }
            O0(infiniWindowsPreviewComponent, interfaceC741680SwN, InfiniWindowsPreviewApi.LivePlayState.Play);
            return;
        }
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "playLive() show texture by anim");
        TextureView textureView4 = infiniWindow.q;
        if (textureView4 == null || (surfaceView = infiniWindow.p) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textureView4, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textureView4, "scaleX", 1.0f, 1.08f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textureView4, "scaleY", 1.0f, 1.08f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(surfaceView, "scaleX", 1.0f, 1.08f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(surfaceView, "scaleY", 1.0f, 1.08f);
        final AnimatorSet animatorSet = new AnimatorSet();
        if (z2) {
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat);
        }
        animatorSet.setDuration(AVExternalServiceImpl.LIZ().abTestService().getLivePhotoAnimDuration());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Twa
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (this.a.x0(interfaceC741680SwN) == InfiniWindowsPreviewApi.LivePlayState.ToPlayAnim) {
                    InfiniWindowsPreviewComponent.O0(this.a, interfaceC741680SwN, InfiniWindowsPreviewApi.LivePlayState.Play);
                }
                ((ArrayList) this.a.N).remove(animatorSet);
            }
        });
        ((ArrayList) infiniWindowsPreviewComponent.N).add(animatorSet);
        animatorSet.start();
    }

    public static final void Q0(final InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, final InterfaceC741680SwN interfaceC741680SwN, Ref.BooleanRef booleanRef, InfiniWindow infiniWindow, boolean z) {
        SurfaceView surfaceView;
        if (!booleanRef.element) {
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "stopLive() hide texture immediately");
            infiniWindowsPreviewComponent.s0(infiniWindow, interfaceC741680SwN, z);
            return;
        }
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "stopLive() hide texture by anim");
        TextureView textureView = infiniWindow.q;
        if (textureView == null || (surfaceView = infiniWindow.p) == null) {
            return;
        }
        float alpha = textureView.getAlpha();
        float scaleX = textureView.getScaleX();
        float scaleY = textureView.getScaleY();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textureView, "alpha", alpha, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textureView, "scaleX", scaleX, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textureView, "scaleY", scaleY, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(surfaceView, "scaleX", scaleX, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(surfaceView, "scaleY", scaleY, 1.0f);
        final AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat);
        }
        animatorSet.setDuration((long) (alpha * AVExternalServiceImpl.LIZ().abTestService().getLivePhotoAnimDuration()));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Twb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (this.a.x0(interfaceC741680SwN) == InfiniWindowsPreviewApi.LivePlayState.ToStopAnim) {
                    InfiniWindowsPreviewComponent.O0(this.a, interfaceC741680SwN, InfiniWindowsPreviewApi.LivePlayState.Stop);
                }
                ((ArrayList) this.a.N).remove(animatorSet);
            }
        });
        ((ArrayList) infiniWindowsPreviewComponent.N).add(animatorSet);
        animatorSet.start();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final boolean nU0(long j, String from, boolean z, boolean z2, boolean z3) {
        Object next;
        InfiniWindowsPreviewApi.LivePlayState livePlayStateX0;
        Intrinsics.checkNotNullParameter(from, "from");
        C3.getClass();
        C766130Tui.LIZ("stopLive");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = !z2;
        InterfaceC741680SwN interfaceC741680SwNR5 = r5();
        InfiniWindowsPreviewApi.LivePlayState livePlayStateX02 = x0(interfaceC741680SwNR5);
        Iterator it = ((ArrayList) this.x).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbstractC767230TwU) next).k, interfaceC741680SwNR5)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniWindow infiniWindow = (InfiniWindow) next;
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopLive() called with: isPlayingLive = ");
        sb.append(livePlayStateX02);
        sb.append(" immediately = ");
        sb.append(z2);
        sb.append(" from = ");
        sb.append(from);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        if (infiniWindow == null) {
            C1G59.LJIILIIL(infiniFramework, "stopLive() cancel cause targetWindow is null");
            return false;
        }
        InfiniWindowsPreviewApi.LivePlayState livePlayState = InfiniWindowsPreviewApi.LivePlayState.ToStop;
        if (livePlayStateX02 != livePlayState && livePlayStateX02 != InfiniWindowsPreviewApi.LivePlayState.Stop) {
            InfiniWindowsPreviewApi.LivePlayState livePlayState2 = InfiniWindowsPreviewApi.LivePlayState.ToStopAnim;
            if (livePlayStateX02 == livePlayState2 && booleanRef.element) {
                return false;
            }
            if (livePlayStateX02 == InfiniWindowsPreviewApi.LivePlayState.ToPlay) {
                booleanRef.element = false;
            }
            ArrayList arrayList = (ArrayList) this.N;
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                ((AnimatorSet) it2.next()).cancel();
            }
            arrayList.clear();
            if (booleanRef.element) {
                livePlayState = livePlayState2;
            }
            O0(this, interfaceC741680SwNR5, livePlayState);
            List<InfiniWindow> list = this.x;
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = ((ArrayList) list).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (!Intrinsics.areEqual(((AbstractC767230TwU) next2).k, interfaceC741680SwNR5)) {
                    arrayList2.add(next2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                InfiniWindow infiniWindow2 = (InfiniWindow) it4.next();
                InterfaceC741680SwN interfaceC741680SwN = infiniWindow2.k;
                if (interfaceC741680SwN != null && (livePlayStateX0 = x0(interfaceC741680SwN)) != InfiniWindowsPreviewApi.LivePlayState.Stop && livePlayStateX0 != InfiniWindowsPreviewApi.LivePlayState.ToStop && livePlayStateX0 != InfiniWindowsPreviewApi.LivePlayState.ToStopAnim) {
                    InterfaceC741680SwN interfaceC741680SwN2 = infiniWindow2.k;
                    Intrinsics.checkNotNull(interfaceC741680SwN2);
                    s0(infiniWindow2, interfaceC741680SwN2, z3);
                }
            }
            Set setKeySet = ((LinkedHashMap) this.f13234O).keySet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : setKeySet) {
                if (!Intrinsics.areEqual(obj, interfaceC741680SwNR5)) {
                    arrayList3.add(obj);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                InterfaceC741680SwN interfaceC741680SwN3 = (InterfaceC741680SwN) it5.next();
                InfiniWindowsPreviewApi.LivePlayState livePlayStateX03 = x0(interfaceC741680SwN3);
                InfiniWindowsPreviewApi.LivePlayState livePlayState3 = InfiniWindowsPreviewApi.LivePlayState.Stop;
                if (livePlayStateX03 != livePlayState3 && livePlayStateX03 != InfiniWindowsPreviewApi.LivePlayState.ToStop && livePlayStateX03 != InfiniWindowsPreviewApi.LivePlayState.ToStopAnim) {
                    O0(this, interfaceC741680SwN3, livePlayState3);
                }
            }
            if (z) {
                C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "stopLive() go seek");
                dC(j, "seekTimeAsync", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS23S0410000_18(this, interfaceC741680SwNR5, booleanRef, infiniWindow, z3, 1));
                return true;
            }
            Q0(this, interfaceC741680SwNR5, booleanRef, infiniWindow, z3);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopLive() cancel cause livePlayState = ");
        sb2.append(livePlayStateX02);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void oS(long j, boolean z, boolean z2, boolean z3, boolean z4) {
        InfiniWindowsDealerView infiniWindowsDealerView;
        Object next;
        InfiniWindowsPreviewApi.LivePlayState livePlayState;
        C3.getClass();
        C766130Tui.LIZ("playLive");
        boolean z5 = !z2;
        InterfaceC741680SwN interfaceC741680SwNR5 = r5();
        InfiniWindowsPreviewApi.LivePlayState livePlayStateX0 = x0(interfaceC741680SwNR5);
        Iterator it = ((ArrayList) this.x).iterator();
        while (true) {
            infiniWindowsDealerView = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbstractC767230TwU) next).k, interfaceC741680SwNR5)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniWindow infiniWindow = (InfiniWindow) next;
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playLive() called with: seekTimeStamp = ");
        sb.append(j);
        sb.append(", withSeek = ");
        sb.append(z);
        sb.append(", immediately = ");
        sb.append(z2);
        sb.append(" forcePlay = ");
        sb.append(z4);
        sb.append(" from = ");
        sb.append("onPlayTime");
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        if (infiniWindow == null) {
            C1G59.LJIILIIL(infiniFramework, "playLive() cancel cause targetWindow is null");
            return;
        }
        if (!InfiniPackDataReviewerExtKt.LJJJLL(interfaceC741680SwNR5.getData())) {
            C1G59.LJIILIIL(infiniFramework, "playLive() cancel cause targetPack is not live or not validate live");
            return;
        }
        if (InfiniPackDataReviewerExtKt.LJJIJ(interfaceC741680SwNR5.getData())) {
            C1G59.LJIILIIL(infiniFramework, "playLive() cancel cause targetPack has ues generic template");
            return;
        }
        InfiniWindowsPreviewApi.LivePlayState livePlayState2 = InfiniWindowsPreviewApi.LivePlayState.ToPlay;
        if (livePlayStateX0 != livePlayState2 && livePlayStateX0 != (livePlayState = InfiniWindowsPreviewApi.LivePlayState.ToPlayAnim) && livePlayStateX0 != InfiniWindowsPreviewApi.LivePlayState.Play) {
            InfiniWindowsDealerView infiniWindowsDealerView2 = this.g;
            if (infiniWindowsDealerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                infiniWindowsDealerView2 = null;
            }
            if (infiniWindowsDealerView2.getMScrollState() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("playLive() cancel cause mScrollState = ");
                InfiniWindowsDealerView infiniWindowsDealerView3 = this.g;
                if (infiniWindowsDealerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                } else {
                    infiniWindowsDealerView = infiniWindowsDealerView3;
                }
                sb2.append(infiniWindowsDealerView.getMScrollState());
                C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb2));
                return;
            }
            ArrayList arrayList = (ArrayList) this.N;
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                ((AnimatorSet) it2.next()).cancel();
            }
            arrayList.clear();
            if (z5) {
                livePlayState2 = livePlayState;
            }
            O0(this, interfaceC741680SwNR5, livePlayState2);
            if (z) {
                C1G59.LJIILIIL(infiniFramework, "playLive() go seek");
                dC(j, "seekTimeAsync", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS3S0320000_18(this, interfaceC741680SwNR5, z5, infiniWindow, z3, 2));
                return;
            } else {
                E0(this, interfaceC741680SwNR5, z5, infiniWindow, z3);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("playLive() cancel cause livePlayState = ");
        sb3.append(livePlayStateX0);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb3));
    }

    public final void D0(String from, long j, INLEPlayer iNLEPlayer, InterfaceC741680SwN interfaceC741680SwN, int i, C764410Trw c764410Trw) {
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Preview seekTime listener callback, code: ");
        sb.append(i);
        sb.append(", from: ");
        sb.append(from);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        if (i == 0) {
            if (c764410Trw != null && !c764410Trw.LIZJ) {
                Intrinsics.checkNotNullParameter(from, "from");
                c764410Trw.LIZJ = true;
                InfiniWindowsDealerView infiniWindowsDealerView = this.g;
                if (infiniWindowsDealerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                    infiniWindowsDealerView = null;
                }
                InfiniWindow infiniWindow = (InfiniWindow) infiniWindowsDealerView.getActiveWindow();
                if (infiniWindow != null) {
                    infiniWindow.LJIJJ("seekTime");
                }
            }
            this.Z.LJFF(new C0T77(j, from));
            if (!Intrinsics.areEqual(from, "play_control")) {
                C1395270mIs.LIZLLL(0L, new ALambdaS35S0300100_17(this, interfaceC741680SwN, j, iNLEPlayer, 1));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void dC(final long j, final String from, final NLESeekFlag nLESeekFlag, final C0SMV c0smv, final INLEListenerSeek iNLEListenerSeek, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(from, "from");
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Preview seekTimeAsync: ");
        sb.append(C724860SOr.LIZ(j));
        sb.append(", from: ");
        sb.append(from);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        final InterfaceC741680SwN interfaceC741680SwNR5 = r5();
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        final C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper.LJIIIZ(interfaceC741680SwNR5);
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: X.0TwT
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InfiniMultiNLEHelper infiniMultiNLEHelper2 = this.LIZ.i;
                if (infiniMultiNLEHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                    infiniMultiNLEHelper2 = null;
                }
                final INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper2.LIZLLL();
                if (iNLEPlayerLIZLLL == null) {
                    it.onError(new IllegalStateException());
                    return;
                }
                C0SMV c0smv2 = c0smv;
                if (c0smv2 != null) {
                    iNLEPlayerLIZLLL.K0(j, nLESeekFlag, c0smv2.LIZ, c0smv2.LIZIZ);
                    this.LIZ.D0(from, j, iNLEPlayerLIZLLL, interfaceC741680SwNR5, 0, c764410TrwLJIIIZ);
                } else {
                    final long j2 = j;
                    NLESeekFlag nLESeekFlag2 = nLESeekFlag;
                    final InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this.LIZ;
                    final String str = from;
                    final InterfaceC741680SwN interfaceC741680SwN = interfaceC741680SwNR5;
                    final C764410Trw c764410Trw = c764410TrwLJIIIZ;
                    final INLEListenerSeek iNLEListenerSeek2 = iNLEListenerSeek;
                    iNLEPlayerLIZLLL.R0(j2, nLESeekFlag2, new INLEListenerSeek() { // from class: X.0Twg
                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                        public final void LIZ(int i) {
                            infiniWindowsPreviewComponent.D0(str, j2, iNLEPlayerLIZLLL, interfaceC741680SwN, i, c764410Trw);
                            INLEListenerSeek iNLEListenerSeek3 = iNLEListenerSeek2;
                            if (iNLEListenerSeek3 != null) {
                                iNLEListenerSeek3.LIZ(i);
                            }
                        }
                    });
                }
                it.onSuccess(Unit.INSTANCE);
            }
        }).timeout(EditorAnrCrashFixSwitch.LIZ().getSeekTimeOptTimeout(), TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(function0, (Function0<Unit>) 479), 50), new AConsumerS105S0100000_18((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 760), 50));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.r.add(disposableSubscribe);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final int tt0(final long j, final String from, NLESeekFlag nLESeekFlag, C0SMV c0smv, final INLEListenerSeek iNLEListenerSeek, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(from, "from");
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Preview seekTime: ");
        sb.append(C724860SOr.LIZ(j));
        sb.append(", from: ");
        sb.append(from);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        final InterfaceC741680SwN interfaceC741680SwNR5 = r5();
        InfiniMultiNLEHelper infiniMultiNLEHelper = this.i;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        final C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper.LJIIIZ(interfaceC741680SwNR5);
        InfiniMultiNLEHelper infiniMultiNLEHelper3 = this.i;
        if (infiniMultiNLEHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
        }
        final INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelper2.LIZLLL();
        if (iNLEPlayerLIZLLL != null) {
            if (c0smv != null) {
                int iK0 = iNLEPlayerLIZLLL.K0(j, nLESeekFlag, c0smv.LIZ, c0smv.LIZIZ);
                if (function0 != null) {
                    function0.invoke();
                }
                D0(from, j, iNLEPlayerLIZLLL, interfaceC741680SwNR5, 0, c764410TrwLJIIIZ);
                return iK0;
            }
            return iNLEPlayerLIZLLL.R0(j, nLESeekFlag, new INLEListenerSeek() { // from class: X.0Twc
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i) {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.D0(from, j, iNLEPlayerLIZLLL, interfaceC741680SwNR5, i, c764410TrwLJIIIZ);
                    INLEListenerSeek iNLEListenerSeek2 = iNLEListenerSeek;
                    if (iNLEListenerSeek2 != null) {
                        iNLEListenerSeek2.LIZ(i);
                    }
                }
            });
        }
        return -1;
    }

    public static void T0(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, int i, SurfaceView surfaceView, TextureView textureView, boolean z, String from, Boolean bool) {
        InterfaceC741680SwN interfaceC741680SwN;
        INLEMediaSession iNLEMediaSessionLJIIIZ;
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        InterfaceC741680SwN interfaceC741680SwN2;
        InfiniPackData data;
        InfiniBeautyData infiniBeautyData;
        Context context;
        String simpleName;
        String simpleName2;
        String simpleName3;
        Activity activityLIZ;
        Activity activityLIZ2;
        Activity activityLIZ3;
        InfiniMultiNLEHelper infiniMultiNLEHelper = infiniWindowsPreviewComponent.i;
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = null;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        int iLJFF = infiniMultiNLEHelper.LJI.LJFF();
        if (!Intrinsics.areEqual(from, "INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE") && ((CreationReviewerExtKt.LLLZ(infiniWindowsPreviewComponent.vd0().getCreationData()) && ((Boolean) NoteEnableMultiSlotSwitchUpdataFrame.LIZ.getValue()).booleanValue()) || (EditBeautyUseVeFrame.LIZ() && (interfaceC741680SwN2 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infiniWindowsPreviewComponent.vd0().LJJIJLIJ(), iLJFF)) != null && (data = interfaceC741680SwN2.getData()) != null && (infiniBeautyData = data.getInfiniBeautyData()) != null && infiniBeautyData.getHasApplyBeauty()))) {
            if (C767150TwM.LIZIZ(infiniWindowsPreviewComponent.vd0().getCreationData())) {
                InterfaceC741680SwN interfaceC741680SwN3 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infiniWindowsPreviewComponent.vd0().LJJIJLIJ(), iLJFF);
                if (interfaceC741680SwN3 != null) {
                    C760850TmC c760850TmC = C760850TmC.LIZIZ;
                    if (surfaceView != null) {
                        context = surfaceView.getContext();
                    } else {
                        context = null;
                    }
                    c760850TmC.getClass();
                    BaseInfiniPreviewBmpHelper baseInfiniPreviewBmpHelper = c760850TmC.LIZ;
                    baseInfiniPreviewBmpHelper.getClass();
                    Bitmap bitmapLLFZ = interfaceC741680SwN3.getEditor().LJIIJ().LLFZ(iLJFF, PreviewFrameConfig.TaskFrom.PIXEL_MULTI_TEMPLATE);
                    if (bitmapLLFZ != null && interfaceC741680SwN3.getCreationData() != null && C767150TwM.LIZIZ(interfaceC741680SwN3.getCreationData())) {
                        if (context != null && (activityLIZ3 = C421590GYg.LIZ(context)) != null) {
                            simpleName = activityLIZ3.getClass().getSimpleName();
                        } else {
                            simpleName = null;
                        }
                        if (!"AlsBridgeActivity".equals(simpleName)) {
                            if (context != null && (activityLIZ2 = C421590GYg.LIZ(context)) != null) {
                                simpleName2 = activityLIZ2.getClass().getSimpleName();
                            } else {
                                simpleName2 = null;
                            }
                            if (!"CoverChangeActivity".equals(simpleName2)) {
                                if (context != null && (activityLIZ = C421590GYg.LIZ(context)) != null) {
                                    simpleName3 = activityLIZ.getClass().getSimpleName();
                                } else {
                                    simpleName3 = null;
                                }
                                if (!"CoverEditActivity".equals(simpleName3)) {
                                    interfaceC741680SwN3.LJ();
                                    CreationData creationData = interfaceC741680SwN3.getCreationData();
                                    if (creationData != null) {
                                        C758540TiT.LIZ.onEditPageEvent(creationData, new C758590TiY(bitmapLLFZ, interfaceC741680SwN3.getData(), baseInfiniPreviewBmpHelper.LIZIZ));
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                InterfaceC741680SwN interfaceC741680SwN4 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infiniWindowsPreviewComponent.vd0().LJJIJLIJ(), iLJFF);
                if (interfaceC741680SwN4 != null) {
                    interfaceC741680SwN4.getEditor().LJIIJ().LLFZ(iLJFF, PreviewFrameConfig.TaskFrom.PIXEL_MULTI_TEMPLATE);
                }
            }
        } else if (!Intrinsics.areEqual(from, "INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE")) {
            CreationData creationData2 = infiniWindowsPreviewComponent.vd0().getCreationData();
            Intrinsics.checkNotNullParameter(creationData2, "creationData");
            if (CreationReviewerExtKt.LLLJ(creationData2) && (interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(infiniWindowsPreviewComponent.vd0().LJJIJLIJ(), iLJFF)) != null) {
                interfaceC741680SwN.getEditor().LJIIJ().LLFZ(iLJFF, PreviewFrameConfig.TaskFrom.PIXEL_MULTI_TEMPLATE);
            }
        }
        InfiniMultiNLEHelper infiniMultiNLEHelper3 = infiniWindowsPreviewComponent.i;
        if (infiniMultiNLEHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper2 = infiniMultiNLEHelper3;
        }
        infiniMultiNLEHelper2.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniMultiNLEHelper.switchToPos | pos(");
        sb.append(infiniMultiNLEHelper2.LJI.LJFF());
        sb.append(" -> ");
        sb.append(i);
        sb.append("), autoPlay(");
        sb.append(z);
        sb.append(')');
        C1G59.LJIILIIL(c767430Two, StringBuilderCache.release(sb));
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession = infiniMultiNLEHelper2.LJI;
        if (!(iNLEMultiEditorMediaSession instanceof NLESingleEditorMediaSessionPublic) && (iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(iNLEMultiEditorMediaSession.LJFF())) != null && (iNLEMediaRuntimeLJI = iNLEMediaSessionLJIIIZ.LJI()) != null) {
            iNLEMediaRuntimeLJI.LJJJLZIJ();
        }
        infiniMultiNLEHelper2.LJIIJJI = System.currentTimeMillis();
        infiniMultiNLEHelper2.LJIIL = from;
        infiniMultiNLEHelper2.LJI.LJIIIIZZ(i, surfaceView, z, bool, null, NLESurfaceFlag.PREVIEW_DEFAULT, textureView, NLESurfaceFlag.PREVIEW_EXTERNAL);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi
    public final void j70(InterfaceC741680SwN pack, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, InfiniWindowsPreviewApi.PackFrom from) {
        NLEPlayerState nLEPlayerStateState;
        int i;
        String uuid;
        InterfaceC741680SwN interfaceC741680SwN;
        InterfaceC741680SwN interfaceC741680SwN2;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(from, "from");
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchTo() called with: pack = ");
        sb.append(pack);
        sb.append(", needPreview = ");
        sb.append(z);
        sb.append(", needVE = ");
        sb.append(z2);
        sb.append(", autoPlay = ");
        sb.append(z3);
        sb.append(", packsChanged = ");
        sb.append(z4);
        sb.append(", from = ");
        sb.append(from);
        sb.append(" buzPackFocused = ");
        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = this;
        sb.append(infiniWindowsPreviewComponent.P);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        C3.getClass();
        C766130Tui.LIZ("switchTo");
        if (infiniWindowsPreviewComponent.P) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchTo filed by focused ");
            sb2.append(infiniWindowsPreviewComponent.Q);
            C1G59.LJIJ(infiniFramework, StringBuilderCache.release(sb2));
            return;
        }
        if (z5) {
            if (str != null && str.length() != 0) {
                infiniWindowsPreviewComponent.rV(str, true);
            } else {
                C1G59.LJIIIIZZ(infiniFramework, "switchTo() focus need from ", new IllegalAccessException("focus need from"));
            }
        }
        infiniWindowsPreviewComponent.L0.LJI(TuplesKt.to(pack, from));
        InfiniWindowsDealerView infiniWindowsDealerView = infiniWindowsPreviewComponent.g;
        InfiniWindowsDealerView infiniWindowsDealerView2 = null;
        if (infiniWindowsDealerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dealerView");
            infiniWindowsDealerView = null;
        }
        AbstractC767230TwU activeWindow = infiniWindowsDealerView.getActiveWindow();
        if (activeWindow != null) {
            if (!Intrinsics.areEqual(pack, infiniWindowsPreviewComponent.r5())) {
                infiniWindowsPreviewComponent.B0("switchTo2");
            }
            if (!Intrinsics.areEqual(pack, infiniWindowsPreviewComponent.r5()) && InfiniPackDataReviewerExtKt.LJJJLL(infiniWindowsPreviewComponent.r5().getData())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switchTo:");
                sb3.append(from.name());
                infiniWindowsPreviewComponent = infiniWindowsPreviewComponent;
                infiniWindowsPreviewComponent.nU0(0L, StringBuilderCache.release(sb3), false, true, false);
            }
            int iIndexOf = infiniWindowsPreviewComponent.vd0().LJJIJLIJ().indexOf(pack);
            if (!z) {
                T0(infiniWindowsPreviewComponent, iIndexOf, activeWindow.LIZIZ(), activeWindow.LIZJ(), z3, from.name(), Boolean.valueOf(infiniWindowsPreviewComponent.P0()));
            } else if (z2) {
                if (iIndexOf != -1) {
                    InfiniMultiNLEHelper infiniMultiNLEHelper = infiniWindowsPreviewComponent.i;
                    if (infiniMultiNLEHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                        infiniMultiNLEHelper = null;
                    }
                    if (!(infiniMultiNLEHelper.LJI instanceof NLESingleEditorMediaSessionPublic)) {
                        InfiniMultiNLEHelper infiniMultiNLEHelper2 = infiniWindowsPreviewComponent.i;
                        if (infiniMultiNLEHelper2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                            infiniMultiNLEHelper2 = null;
                        }
                        INLEPlayer iNLEPlayerLJII = infiniMultiNLEHelper2.LJII(iIndexOf);
                        if (iNLEPlayerLJII != null && (nLEPlayerStateState = iNLEPlayerLJII.state()) != null && ((i = C767490Twu.LIZIZ[nLEPlayerStateState.ordinal()]) == 1 || i == 2 || i == 3)) {
                            InfiniMultiNLEHelper infiniMultiNLEHelper3 = infiniWindowsPreviewComponent.i;
                            if (infiniMultiNLEHelper3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
                                infiniMultiNLEHelper3 = null;
                            }
                            C764410Trw c764410TrwLJIIIZ = infiniMultiNLEHelper3.LJIIIZ(pack);
                            if (c764410TrwLJIIIZ != null && !c764410TrwLJIIIZ.LIZJ) {
                                c764410TrwLJIIIZ.LIZJ = true;
                            }
                        }
                    }
                }
                activeWindow.LJIIJJI(pack, null);
                T0(infiniWindowsPreviewComponent, iIndexOf, activeWindow.LIZIZ(), activeWindow.LIZJ(), z3, from.name(), Boolean.valueOf(infiniWindowsPreviewComponent.P0()));
            } else {
                activeWindow.LJIIJ(pack);
            }
            InfiniWindowsDealerView infiniWindowsDealerView3 = infiniWindowsPreviewComponent.g;
            if (infiniWindowsDealerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                infiniWindowsDealerView3 = null;
            }
            if (infiniWindowsDealerView3.LJJIIJ(iIndexOf, z4)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("windowOffsetByLivePos[");
                sb4.append(iIndexOf);
                sb4.append("] : switchTo ");
                InfiniWindowsDealerView infiniWindowsDealerView4 = infiniWindowsPreviewComponent.g;
                if (infiniWindowsDealerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                    infiniWindowsDealerView4 = null;
                }
                AbstractC767230TwU activeWindow2 = infiniWindowsDealerView4.getActiveWindow();
                if (activeWindow2 != null && (interfaceC741680SwN2 = activeWindow2.k) != null && (data = interfaceC741680SwN2.getData()) != null) {
                    uuid = data.getUuid();
                } else {
                    uuid = null;
                }
                sb4.append(uuid);
                C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb4));
                InfiniWindowsDealerView infiniWindowsDealerView5 = infiniWindowsPreviewComponent.g;
                if (infiniWindowsDealerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dealerView");
                } else {
                    infiniWindowsDealerView2 = infiniWindowsDealerView5;
                }
                AbstractC767230TwU activeWindow3 = infiniWindowsDealerView2.getActiveWindow();
                if (activeWindow3 != null && (interfaceC741680SwN = activeWindow3.k) != null) {
                    infiniWindowsPreviewComponent.I0(interfaceC741680SwN, from);
                }
            }
        }
    }
}
