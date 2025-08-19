package com.ss.android.ugc.aweme.tools.infini.sticker;

import X.AbstractC2274651Dts;
import X.AbstractC735080Slj;
import X.AbstractC767230TwU;
import X.C0GNE;
import X.C0QMF;
import X.C0S4R;
import X.C0SE3;
import X.C0SFP;
import X.C0SHF;
import X.C0SKJ;
import X.C0SXE;
import X.C0U7G;
import X.C0UD2;
import X.C1373100lj7;
import X.C2268221DjV;
import X.C425660Gfp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C701330RWe;
import X.C731020SfB;
import X.C731040SfD;
import X.C731290Sfc;
import X.C731310Sfe;
import X.C731340Sfh;
import X.C731400Sfn;
import X.C731410Sfo;
import X.C732290ShE;
import X.C732420ShR;
import X.C732670Shq;
import X.C733190Sig;
import X.C733600SjL;
import X.C734570Sku;
import X.C736350Snm;
import X.C736430Snu;
import X.C736840SoZ;
import X.C737090Soy;
import X.C737260SpF;
import X.C737920SqJ;
import X.C739020Ss5;
import X.C739640St5;
import X.C743850Szs;
import X.C759160TjT;
import X.C760580Tll;
import X.InterfaceC1882870yzK;
import X.InterfaceC417940GKf;
import X.InterfaceC691070Qww;
import X.InterfaceC717540RyX;
import X.InterfaceC722080SDz;
import X.InterfaceC723110SHy;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC731370Sfk;
import X.InterfaceC731390Sfm;
import X.InterfaceC731620Sg9;
import X.InterfaceC732640Shn;
import X.InterfaceC732660Shp;
import X.InterfaceC732680Shr;
import X.InterfaceC733870Sjm;
import X.InterfaceC733880Sjn;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC737490Spc;
import X.InterfaceC738070SqY;
import X.InterfaceC740260Su5;
import X.InterfaceC740660Suj;
import X.InterfaceC741090SvQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC761990To2;
import X.InterfaceC764920Tsl;
import Y.AObjectS10S1400000_17;
import Y.AObjectS141S0100000_1;
import Y.AObjectS281S0100000_8;
import Y.AObjectS287S0100000_17;
import Y.AObjectS351S0200000_17;
import Y.AUListenerS0S0302001_17;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniSurfaceCompanionView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableForbidEnterTextPanel;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniGestureServiceDelegate;
import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniStickerEditPageEventsDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.info.MobClickUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerApiHolder;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS16S0120000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes10.dex */
public final class InfiniEditStickerAdaptComponent extends UIGroupLogicComponent<EditStickerAdaptApi> implements EditStickerAdaptApi, C0SKJ, C0UD2, InterfaceC730710Seg, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] C1;
    public final C680160QfL A;
    public InterfaceC730710Seg B;
    public final C680160QfL C;
    public final C680160QfL D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final MutableLiveData<Pair<C731290Sfc, Function0<StickerContainer>>> H;
    public final CompositeDisposable H0;
    public final C694510R5y<EditStickerAdaptApi.WindowStateChangeEvent> I;

    /* renamed from: J, reason: collision with root package name */
    public final C694510R5y<Boolean> f13466J;
    public final C694510R5y<String> K;
    public final C694510R5y<Unit> L;
    public boolean L0;
    public final C694510R5y<Unit> M;
    public final C694510R5y<Unit> N;

    /* renamed from: O, reason: collision with root package name */
    public final C694510R5y<Pair<TextStickerV2, EditStickerAdaptApi.StickerEventType>> f13467O;
    public final C694510R5y<Pair<C733600SjL, EditStickerAdaptApi.StickerEventType>> P;
    public final Lazy P0;
    public final C694510R5y<BaseSticker> Q;
    public final C694510R5y<Integer> R;
    public final C694510R5y<Status> S;
    public final C694510R5y<Unit> T;
    public final C694510R5y<C731410Sfo> U;
    public final C680150QfK V;
    public final Lazy V0;
    public final C680150QfK W;

    /* renamed from: X, reason: collision with root package name */
    public List<InfiniWindow> f13468X;

    /* renamed from: Y, reason: collision with root package name */
    public final List<Function0<Unit>> f13469Y;
    public final Map<String, Observer<Set<String>>> Z;
    public final Lazy b1;
    public final Lazy g1;
    public final /* synthetic */ InterfaceC730710Seg j;
    public final EditStickerApiHolder k;
    public final Function1<EditStickerAdaptApi.StickerEnvironmentConfig, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13470m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final Lazy p1;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13471t;
    public final C680160QfL u;
    public final String u1;
    public final C680160QfL v;
    public boolean v1;
    public final C680160QfL w;
    public final C680160QfL x;
    public final C0SE3 x1;
    public final C680160QfL y;
    public Pair<? extends InterfaceC741680SwN, C731310Sfe> y1;
    public final C680160QfL z;

    public InfiniEditStickerAdaptComponent() {
        throw null;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d2e1a;
    }

    @Override // X.InterfaceC730710Seg
    public final void Aq0(View view, float f, float f2, float f3) {
        this.j.Aq0(view, f, f2, f3);
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<String> B3() {
        return this.j.B3();
    }

    @Override // X.InterfaceC730710Seg
    public final void B71() {
        this.j.B71();
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> BT0() {
        return this.j.BT0();
    }

    @Override // X.InterfaceC730710Seg
    public final void Ba1() {
        this.j.Ba1();
    }

    @Override // X.InterfaceC730710Seg
    public final void ER(ViewGroup.MarginLayoutParams params, int i, int i2) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.ER(params, i, i2);
    }

    @Override // X.InterfaceC730710Seg
    public final void Ed(BaseSticker baseSticker) {
        this.j.Ed(baseSticker);
    }

    @Override // X.InterfaceC730710Seg
    public final void Gl0(boolean z) {
        this.j.Gl0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean IT() {
        return this.j.IT();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean LJJIJLIJ() {
        return this.j.LJJIJLIJ();
    }

    @Override // X.InterfaceC730710Seg
    public final void LLZILL() {
        this.j.LLZILL();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean M60() {
        return this.j.M60();
    }

    @Override // X.InterfaceC730710Seg
    public final C731040SfD OA() {
        return this.j.OA();
    }

    @Override // X.InterfaceC730710Seg
    public final void QK() {
        this.j.QK();
    }

    @Override // X.InterfaceC730710Seg
    public final void TP(C737260SpF enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.j.TP(enterParams);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean Ua() {
        return this.j.Ua();
    }

    @Override // X.InterfaceC730710Seg
    public final void ZS0(boolean z) {
        this.j.ZS0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final void a2() {
        this.j.a2();
    }

    @Override // X.InterfaceC730710Seg
    public final void aW0() {
        this.j.aW0();
    }

    @Override // X.InterfaceC730710Seg
    public final void bO(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.j.bO(url);
    }

    @Override // X.InterfaceC730710Seg
    public final void bp0(boolean z) {
        this.j.bp0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<Function0<InterfaceC733950Sju>> ce() {
        return this.j.ce();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean f10(String str) {
        return this.j.f10(str);
    }

    @Override // X.InterfaceC730710Seg
    public final void fb0(float f, float f2, float f3, View view, int i, boolean z) {
        this.j.fb0(f, f2, f3, view, i, z);
    }

    @Override // X.InterfaceC730710Seg
    public final void hc1() {
        this.j.hc1();
    }

    @Override // X.InterfaceC730710Seg
    public final InterfaceC737140Sp3 hf0() {
        return this.j.hf0();
    }

    @Override // X.InterfaceC730710Seg
    public final void i90(Context context, CustomSticker sticker, String path, StickerMobParams stickerMobParams, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(path, "path");
        this.j.i90(context, sticker, path, stickerMobParams, str);
    }

    @Override // X.InterfaceC730710Seg
    public final void init() {
        this.j.init();
    }

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // X.InterfaceC730710Seg
    public final void k61(int i) {
        this.j.k61(i);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean mx() {
        return this.j.mx();
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Boolean> n51() {
        return this.j.n51();
    }

    @Override // X.InterfaceC730710Seg
    public final void nK() {
        this.j.nK();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean ne() {
        return this.j.ne();
    }

    @Override // X.InterfaceC730710Seg
    public final void oQ(List<String> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.j.oQ(packs);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean oa1() {
        return this.j.oa1();
    }

    @Override // X.InterfaceC730710Seg
    public final void qi1() {
        this.j.qi1();
    }

    @Override // X.InterfaceC730710Seg
    public final void qr0(boolean z) {
        this.j.qr0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final void xW0(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.xW0(params);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final MutableLiveData Ak() {
        return this.H;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Br0() {
        return this.U;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y K71() {
        return this.f13466J;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Qi0() {
        return this.N;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Ri0() {
        return this.T;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Rt0() {
        return this.S;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y TI() {
        return this.R;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y U71() {
        return this.K;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y a70() {
        return this.f13467O;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u1;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733870Sjm hT0() {
        return this.x1;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y iR() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y jo0() {
        return this.P;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y rO0() {
        return this.I;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733880Sjn x60() {
        return new InterfaceC733880Sjn() { // from class: X.0Sfq
            @Override // X.InterfaceC733880Sjn
            public final void LIZIZ(C733600SjL textSticker) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                C731440Sfr c731440Sfr = C731440Sfr.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStickerAdd: ");
                sb.append(textSticker);
                C1G59.LIZJ(c731440Sfr, StringBuilderCache.release(sb));
                this.LIZ.P.LJI(new Pair<>(textSticker, EditStickerAdaptApi.StickerEventType.STICKER_ADD));
            }

            @Override // X.InterfaceC733880Sjn
            public final void LIZ(C733600SjL textSticker, int i) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                C731440Sfr c731440Sfr = C731440Sfr.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStickerRemoved: ");
                sb.append(textSticker);
                sb.append(' ');
                sb.append(i);
                C1G59.LIZJ(c731440Sfr, StringBuilderCache.release(sb));
                if (i != 0) {
                    this.LIZ.P.LJI(new Pair<>(textSticker, EditStickerAdaptApi.StickerEventType.STICKER_REMOVE));
                }
            }

            @Override // X.InterfaceC733880Sjn
            public final void LIZJ(C733600SjL textSticker, EditStickerAdaptApi.StickerEventType eventType) {
                TextTemplateParams textTemplateParams;
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                C731440Sfr c731440Sfr = C731440Sfr.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStickerUpdate: ");
                sb.append(textSticker);
                sb.append(' ');
                sb.append(eventType);
                C1G59.LIZJ(c731440Sfr, StringBuilderCache.release(sb));
                this.LIZ.P.LJI(new Pair<>(textSticker, eventType));
                INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = this.LIZ.O0().r5().getEditor().LJIILJJIL();
                BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(textSticker.L.LIZIZ.getUuid());
                if (C731460Sft.LIZIZ[eventType.ordinal()] == 1 && (baseStickerParamsLJIJI instanceof TextTemplateParams) && (textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI) != null) {
                    InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = this.LIZ;
                    Map<TextTemplateParams.TextTemplateBizDataKey, String> mutableMap = MapsKt__MapsKt.toMutableMap(textTemplateParams.z);
                    for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
                        switch (C731460Sft.LIZ[textTemplateBizDataKey.ordinal()]) {
                            case 1:
                                mutableMap.put(textTemplateBizDataKey, String.valueOf(textSticker.L.LIZIZ.getHasReadTextAudio()));
                                break;
                            case 2:
                                mutableMap.put(textTemplateBizDataKey, textSticker.L.LIZIZ.getNleAudioTrackUuid());
                                break;
                            case 3:
                                mutableMap.put(textTemplateBizDataKey, String.valueOf(textSticker.L.LIZIZ.getAudioTrackDuration()));
                                break;
                            case 4:
                                break;
                            case 5:
                                mutableMap.put(textTemplateBizDataKey, textSticker.L.LIZIZ.getSpeakerID());
                                break;
                            case 6:
                                mutableMap.put(textTemplateBizDataKey, textSticker.L.LIZIZ.getVoiceEffectId());
                                break;
                            case 7:
                                C433200Grz c433200Grz = C433200Grz.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(infiniEditStickerAdaptComponent.u1);
                                sb2.append(" it.templateTTSBindId = ");
                                sb2.append(textSticker.L.LIZIZ.getTemplateTTSBindId());
                                C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb2));
                                mutableMap.put(textTemplateBizDataKey, textSticker.L.LIZIZ.getTemplateTTSBindId());
                                break;
                            case 8:
                                C433200Grz c433200Grz2 = C433200Grz.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(infiniEditStickerAdaptComponent.u1);
                                sb3.append(" it.templateOriginalSlotId = ");
                                sb3.append(textSticker.L.LIZIZ.getTemplateOriginalSlotId());
                                C1G59.LIZJ(c433200Grz2, StringBuilderCache.release(sb3));
                                mutableMap.put(textTemplateBizDataKey, textSticker.L.LIZIZ.getTemplateOriginalSlotId());
                                break;
                            case 9:
                                C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(infiniEditStickerAdaptComponent.u1);
                                sb4.append(" it.audioTrackFilePath = ");
                                sb4.append(textSticker.L.LIZIZ.getAudioTrackFilePath());
                                C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb4));
                                mutableMap.put(textTemplateBizDataKey, textSticker.L.LIZIZ.getAudioTrackFilePath());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    }
                    Intrinsics.checkNotNullParameter(mutableMap, "<set-?>");
                    textTemplateParams.z = mutableMap;
                    iNLEStickerEditorRuntimeLJIILJJIL.j5(textTemplateParams);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final InfiniStickerEditPageEventsDelegate jy() {
        return (InfiniStickerEditPageEventsDelegate) this.p1.getValue();
    }

    public final InfiniGestureServiceDelegate I0() {
        return (InfiniGestureServiceDelegate) jy().e.getValue();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final boolean Mf0() {
        return CreationReviewerExtKt.LLLZ(getCreationData());
    }

    public final InterfaceC729650Scy N0() {
        return (InterfaceC729650Scy) this.n.getValue(this, C1[1]);
    }

    public final InfiniWindowsPreviewApi O0() {
        return (InfiniWindowsPreviewApi) this.f13470m.getValue(this, C1[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.V.getValue(this, C1[17]);
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f13468X.clear();
        this.H0.dispose();
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.W.getValue(this, C1[18]);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final EditStickerAdaptApi.StickerEnvironmentConfig F41() {
        EditStickerAdaptApi.StickerEnvironmentConfig.PageType curPage = ((EditStickerAdaptApi.StickerEnvironmentConfig) this.g1.getValue()).LIZ;
        Intrinsics.checkNotNullParameter(curPage, "curPage");
        return new EditStickerAdaptApi.StickerEnvironmentConfig(curPage);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final boolean LJLJJLL() {
        if (!CreationReviewerExtKt.LLLZ(getCreationData())) {
            if (CreationReviewerExtKt.LLIILII(getCreationData()) && ToolsVideoTemplateMainRatio.LIZ()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean D0() {
        if ((C0QMF.LIZ() && CreationReviewerExtKt.j(getCreationData())) || O0().Ae().LJJIJLIJ().size() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void AX() {
        InterfaceC733950Sju interfaceC733950SjuM6;
        StickerContainer container;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        StickerContainer stickerContainer;
        Pair<? extends InterfaceC741680SwN, C731310Sfe> pair = this.y1;
        if (pair != null) {
            C731310Sfe second = pair.getSecond();
            InterfaceC732660Shp editStickerServiceApi = hf0().getEditStickerServiceApi();
            if (editStickerServiceApi != null && (stickerContainerServiceImplPE0 = editStickerServiceApi.pE0()) != null && (stickerContainer = stickerContainerServiceImplPE0.LIZ) != null) {
                V0(second, stickerContainer);
            }
            InterfaceC732660Shp editStickerServiceApi2 = hf0().getEditStickerServiceApi();
            if (editStickerServiceApi2 != null && (interfaceC733950SjuM6 = editStickerServiceApi2.M6(pair.getFirst().getData().getUuid())) != null && (container = interfaceC733950SjuM6.getContainer()) != null) {
                V0(second, container);
                Object parent = container.getParent();
                if ((parent instanceof ViewGroup) && (view = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lva)) != null) {
                    V0(second, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "imageAdjustApi", "getImageAdjustApi()Lcom/ss/android/ugc/aweme/tools/infini/imageadjust/InfiniImageAdjustApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "brushApi", "getBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "eraseApi", "getEraseApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "beautyApi", "getBeautyApi()Lcom/ss/android/ugc/aweme/tools/infini/beauty/InfiniBeautyPanelApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "infiniPlayControlApi", "getInfiniPlayControlApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniPlayControlApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "livePhotoApi", "getLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "stickerInterceptApi", "getStickerInterceptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/InfiniEditStickerActionInterceptApiComponent;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "fusionRenderBorderApi", "getFusionRenderBorderApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/FusionRenderBorderApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "mob", "getMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InfiniEditStickerAdaptComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl19);
        C1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniGesturesApi infiniGesturesApi;
        C694510R5y<TaskStatus> c694510R5yEO;
        MutableLiveData mutableLiveDataDj;
        C694510R5y c694510R5yZ40;
        C694510R5y c694510R5yLG0;
        LiveData<String> liveDataB3;
        super.onCreate();
        C743850Szs.LIZJ.LJIILLIIL("EditStickerAdapt", "onCreate", "infini edit page");
        O0().Ec().observe(this, new AObjectS287S0100000_17(this, 129));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = O0().Ae().LJJIJLIJ().size();
        O0().Ph().observe(this, new AObjectS351S0200000_17(this, intRef, 15));
        if (TextTemplateStickerTransformOpt.LIZ()) {
            hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS901S0100000_17(this, 644));
        }
        if (CreationReviewerExtKt.LLIZ(getCreationData())) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new AnonymousClass4(null), 2, null);
        }
        O0().Yh().observe(this, new AObjectS281S0100000_8(this, 2));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass6(null), 2, null);
        C680160QfL c680160QfL = this.p;
        KProperty<?>[] kPropertyArr = C1;
        C0SHF c0shf = (C0SHF) c680160QfL.getValue(this, kPropertyArr[3]);
        if (c0shf != null && (liveDataB3 = c0shf.B3()) != null) {
            liveDataB3.observe(this, new AObjectS287S0100000_17(this, 130));
        }
        C0SHF c0shf2 = (C0SHF) this.p.getValue(this, kPropertyArr[3]);
        if (c0shf2 != null && (c694510R5yLG0 = c0shf2.lG0()) != null) {
            c694510R5yLG0.observe(this, new AObjectS287S0100000_17(this, 131));
        }
        O0().Fs0().observe(this, new AObjectS287S0100000_17(this, 132));
        O0().Q10().observe(this, new AObjectS287S0100000_17(this, 125));
        InterfaceC723110SHy interfaceC723110SHy = (InterfaceC723110SHy) this.r.getValue(this, kPropertyArr[5]);
        if (interfaceC723110SHy != null && (c694510R5yZ40 = interfaceC723110SHy.z40()) != null) {
            c694510R5yZ40.observe(this, new AObjectS287S0100000_17(this, 126));
        }
        InterfaceC764920Tsl interfaceC764920Tsl = (InterfaceC764920Tsl) this.z.getValue(this, kPropertyArr[13]);
        if (interfaceC764920Tsl != null && (mutableLiveDataDj = interfaceC764920Tsl.dj()) != null) {
            mutableLiveDataDj.observe(this, new AObjectS287S0100000_17(this, NitaOptAB.OPEN_ALL));
        }
        if (this.b.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.b, C0U7G.class, new ALambdaS901S0100000_17(this, 642));
        }
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.w.getValue(this, kPropertyArr[10]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null) {
            c694510R5yEO.observe(this, new AObjectS287S0100000_17(this, 128));
        }
        InfiniGesturesApi infiniGesturesApi2 = (InfiniGesturesApi) this.q.getValue(this, kPropertyArr[4]);
        if (infiniGesturesApi2 != null) {
            infiniGesturesApi2.ht0((C732420ShR) this.P0.getValue());
        }
        if (CoverFusionExperiment.INSTANCE.coverEditEnable() && (infiniGesturesApi = (InfiniGesturesApi) this.q.getValue(this, kPropertyArr[4])) != null) {
            infiniGesturesApi.QE0((C731400Sfn) this.V0.getValue());
        }
        InfiniGesturesApi infiniGesturesApi3 = (InfiniGesturesApi) this.q.getValue(this, kPropertyArr[4]);
        if (infiniGesturesApi3 != null) {
            infiniGesturesApi3.hK(new InterfaceC732640Shn() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent.onCreate.15
                @Override // X.InterfaceC732640Shn
                public final void LIZ(View touchLayer, final float f, final float f2, final float f3, final float f4) {
                    Boolean boolValueOf;
                    Boolean boolValueOf2;
                    InterfaceC732660Shp editStickerServiceApi;
                    LiveData<Boolean> liveDataLIZLLL;
                    LiveData<Boolean> liveDataIsShowing;
                    LiveData<Boolean> liveDataLIZLLL2;
                    InterfaceC733950Sju interfaceC733950SjuXw0;
                    InterfaceC733950Sju interfaceC733950SjuXw02;
                    Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    InterfaceC732660Shp editStickerServiceApi2 = InfiniEditStickerAdaptComponent.this.hf0().getEditStickerServiceApi();
                    if (editStickerServiceApi2 != null && (interfaceC733950SjuXw02 = editStickerServiceApi2.Xw0()) != null) {
                        boolValueOf = Boolean.valueOf(interfaceC733950SjuXw02.LJII());
                    } else {
                        boolValueOf = null;
                    }
                    InterfaceC732660Shp editStickerServiceApi3 = InfiniEditStickerAdaptComponent.this.hf0().getEditStickerServiceApi();
                    if (editStickerServiceApi3 != null && (interfaceC733950SjuXw0 = editStickerServiceApi3.Xw0()) != null) {
                        interfaceC733950SjuXw0.LJIIJ();
                    }
                    InterfaceC737140Sp3 interfaceC737140Sp3Hf0 = InfiniEditStickerAdaptComponent.this.hf0();
                    final InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = InfiniEditStickerAdaptComponent.this;
                    interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731370Sfk.class, new Function1<InterfaceC731370Sfk, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$15$onClick$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC731370Sfk interfaceC731370Sfk) {
                            C733190Sig c733190SigCT;
                            Boolean boolValueOf3;
                            InterfaceC733950Sju interfaceC733950SjuM6;
                            InterfaceC731370Sfk it = interfaceC731370Sfk;
                            Intrinsics.checkNotNullParameter(it, "it");
                            InterfaceC731370Sfk pixelTemplateResourceSlotApi = infiniEditStickerAdaptComponent.hf0().getPixelTemplateResourceSlotApi();
                            if (pixelTemplateResourceSlotApi != null && (c733190SigCT = pixelTemplateResourceSlotApi.cT(infiniEditStickerAdaptComponent.O0().r5().getData().getUuid(), f, f2)) != null) {
                                InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent2 = infiniEditStickerAdaptComponent;
                                if (C0S4R.LIZ()) {
                                    InterfaceC732660Shp editStickerServiceApi4 = infiniEditStickerAdaptComponent2.hf0().getEditStickerServiceApi();
                                    if (editStickerServiceApi4 != null && (interfaceC733950SjuM6 = editStickerServiceApi4.M6(infiniEditStickerAdaptComponent2.O0().r5().getData().getUuid())) != null) {
                                        interfaceC733950SjuM6.LJJJ(c733190SigCT);
                                    }
                                } else {
                                    InterfaceC731370Sfk pixelTemplateResourceSlotApi2 = infiniEditStickerAdaptComponent2.hf0().getPixelTemplateResourceSlotApi();
                                    if (pixelTemplateResourceSlotApi2 != null) {
                                        boolValueOf3 = Boolean.valueOf(pixelTemplateResourceSlotApi2.nS(c733190SigCT.L.LIZIZ.getStickerUuid(), infiniEditStickerAdaptComponent2.O0().r5().getData().getUuid()));
                                    } else {
                                        boolValueOf3 = null;
                                    }
                                    C759160TjT.LIZLLL(boolValueOf3);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(boolValueOf, bool) || InfiniEditStickerAdaptComponent.this.N0().nA0()) {
                        return;
                    }
                    if (((Boolean) EnableForbidEnterTextPanel.LIZ.getValue()).booleanValue() && InfiniEditStickerAdaptComponent.this.N0().eH()) {
                        return;
                    }
                    CreationData creationData = InfiniEditStickerAdaptComponent.this.getCreationData();
                    Intrinsics.checkNotNullParameter(creationData, "<this>");
                    if (C701330RWe.LJJIJIIJIL(creationData.getEditReportModel().getShootWay())) {
                        return;
                    }
                    InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent2 = InfiniEditStickerAdaptComponent.this;
                    C680160QfL c680160QfL2 = infiniEditStickerAdaptComponent2.x;
                    KProperty<?>[] kPropertyArr2 = InfiniEditStickerAdaptComponent.C1;
                    InterfaceC731390Sfm interfaceC731390Sfm = (InterfaceC731390Sfm) c680160QfL2.getValue(infiniEditStickerAdaptComponent2, kPropertyArr2[11]);
                    if (interfaceC731390Sfm != null && interfaceC731390Sfm.Ex0() && InfiniEditStickerAdaptComponent.this.N0().eH()) {
                        if (InfiniEditStickerAdaptComponent.this.O0().isPlaying()) {
                            InfiniEditStickerAdaptComponent.this.O0().mj(C1373100lj7.LIZIZ);
                            VideoEditPageMobHelper.LLII(InfiniEditStickerAdaptComponent.this.getCreationData(), InfiniEditStickerAdaptComponent.this.O0().r5().getPlayDuration() / 1000, "pause");
                            return;
                        }
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent3 = InfiniEditStickerAdaptComponent.this;
                        InterfaceC731390Sfm interfaceC731390Sfm2 = (InterfaceC731390Sfm) infiniEditStickerAdaptComponent3.x.getValue(infiniEditStickerAdaptComponent3, kPropertyArr2[11]);
                        if (interfaceC731390Sfm2 != null) {
                            interfaceC731390Sfm2.resume();
                        }
                        VideoEditPageMobHelper.LLII(InfiniEditStickerAdaptComponent.this.getCreationData(), InfiniEditStickerAdaptComponent.this.O0().r5().getPlayDuration() / 1000, "play");
                        return;
                    }
                    if (InfiniEditStickerAdaptComponent.this.N0().getStickerText() && !CreationReviewerExtKt.Z(InfiniEditStickerAdaptComponent.this.getCreationData())) {
                        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = InfiniEditStickerAdaptComponent.this.jy().LJIIIIZZ();
                        if (interfaceC738070SqYLJIIIIZZ != null) {
                            boolValueOf2 = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
                        } else {
                            boolValueOf2 = null;
                        }
                        if (C759160TjT.LIZLLL(boolValueOf2) || (editStickerServiceApi = InfiniEditStickerAdaptComponent.this.hf0().getEditStickerServiceApi()) == null) {
                            return;
                        }
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent4 = InfiniEditStickerAdaptComponent.this;
                        InterfaceC740660Suj interfaceC740660Suj = (InterfaceC740660Suj) infiniEditStickerAdaptComponent4.A.getValue(infiniEditStickerAdaptComponent4, kPropertyArr2[14]);
                        if (interfaceC740660Suj != null && interfaceC740660Suj.ur0()) {
                            return;
                        }
                        if (!editStickerServiceApi.Xw0().LJIILL()) {
                            C0SXE.LIZ(null, "InfiniEditStickerAdaptComponent");
                            return;
                        }
                        InterfaceC737490Spc interfaceC737490SpcLJIIJ = InfiniEditStickerAdaptComponent.this.jy().LJIIJ();
                        if (interfaceC737490SpcLJIIJ != null && interfaceC737490SpcLJIIJ.LIZJ()) {
                            return;
                        }
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent5 = InfiniEditStickerAdaptComponent.this;
                        InterfaceC717540RyX interfaceC717540RyX = (InterfaceC717540RyX) infiniEditStickerAdaptComponent5.s.getValue(infiniEditStickerAdaptComponent5, kPropertyArr2[6]);
                        if (interfaceC717540RyX != null && (liveDataLIZLLL2 = interfaceC717540RyX.LIZLLL()) != null && Intrinsics.areEqual(liveDataLIZLLL2.getValue(), bool)) {
                            return;
                        }
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent6 = InfiniEditStickerAdaptComponent.this;
                        InterfaceC761990To2 interfaceC761990To2 = (InterfaceC761990To2) infiniEditStickerAdaptComponent6.f13471t.getValue(infiniEditStickerAdaptComponent6, kPropertyArr2[7]);
                        if (interfaceC761990To2 != null && (liveDataIsShowing = interfaceC761990To2.isShowing()) != null && Intrinsics.areEqual(liveDataIsShowing.getValue(), bool)) {
                            return;
                        }
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent7 = InfiniEditStickerAdaptComponent.this;
                        InterfaceC691070Qww interfaceC691070Qww = (InterfaceC691070Qww) infiniEditStickerAdaptComponent7.u.getValue(infiniEditStickerAdaptComponent7, kPropertyArr2[8]);
                        if (interfaceC691070Qww != null && (liveDataLIZLLL = interfaceC691070Qww.LIZLLL()) != null && Intrinsics.areEqual(liveDataLIZLLL.getValue(), bool)) {
                            return;
                        }
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent8 = InfiniEditStickerAdaptComponent.this;
                        InterfaceC417940GKf interfaceC417940GKf = (InterfaceC417940GKf) infiniEditStickerAdaptComponent8.v.getValue(infiniEditStickerAdaptComponent8, kPropertyArr2[9]);
                        if (interfaceC417940GKf != null && interfaceC417940GKf.gg()) {
                            InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent9 = InfiniEditStickerAdaptComponent.this;
                            InterfaceC417940GKf interfaceC417940GKf2 = (InterfaceC417940GKf) infiniEditStickerAdaptComponent9.v.getValue(infiniEditStickerAdaptComponent9, kPropertyArr2[9]);
                            if (interfaceC417940GKf2 != null && interfaceC417940GKf2.f41()) {
                                return;
                            }
                        }
                        InfiniEditStickerAdaptComponent.this.xW0(new C737920SqJ(jElapsedRealtime, C734570Sku.LIZIZ));
                        InfiniEditStickerAdaptComponent.this.hc1();
                        VideoEditPageMobHelper.LJJJJZ(InfiniEditStickerAdaptComponent.this.getCreationData(), "click_main", false, false);
                    }
                }
            });
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getMain().getImmediate(), null, new AnonymousClass16(null), 2, null);
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZJ()) {
            getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Sfj
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_STOP) {
                        onRootSceneStop();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onRootSceneStop() {
                    this.a.LJJIJLIJ();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void QW0(boolean z) {
        this.f13466J.LJI(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void SI0(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.K.LJI(packUuid);
    }

    public final boolean W0(InterfaceC741680SwN interfaceC741680SwN) {
        if (!C760580Tll.LJII(interfaceC741680SwN) && !C760580Tll.LJ(interfaceC741680SwN)) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$6", f = "InfiniStickerAdaptComponent.kt", i = {}, l = {554, 555}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$6, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InfiniEditStickerAdaptComponent.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$6$1", f = "InfiniStickerAdaptComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$6$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ InfiniEditStickerAdaptComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = infiniEditStickerAdaptComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.T0("back_up");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                long longValue = ABManager.getInstance().getLongValue(true, "infini_first_frame_backup_duration", 31744, 2000L);
                this.label = 1;
                if (DelayKt.delay(longValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(InfiniEditStickerAdaptComponent.this, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$4", f = "InfiniStickerAdaptComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$4, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InfiniEditStickerAdaptComponent.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InfiniEditStickerAdaptComponent.this.T0("immediate_init");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(composer, this, 76);
        if (this.L0) {
            aLambdaS542S0200000_17.invoke();
        } else {
            ((ArrayList) this.f13469Y).add(aLambdaS542S0200000_17);
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733950Sju M6(String curPackUuid) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        InterfaceC732660Shp editStickerServiceApi = hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null) {
            return editStickerServiceApi.M6(curPackUuid);
        }
        return null;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void yL0(InterfaceC741090SvQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, listener, 77);
        if (this.L0) {
            aLambdaS542S0200000_17.invoke();
        } else {
            ((ArrayList) this.f13469Y).add(aLambdaS542S0200000_17);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$16", f = "InfiniStickerAdaptComponent.kt", i = {}, l = {780}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$16, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass16 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass16(Continuation<? super AnonymousClass16> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InfiniEditStickerAdaptComponent.this.new AnonymousClass16(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowDebounce = FlowKt.debounce(InfiniEditStickerAdaptComponent.this.I0().i, 32L);
                final InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = InfiniEditStickerAdaptComponent.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0ShU
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C732440ShT c732440ShT = (C732440ShT) obj2;
                        InterfaceC741680SwN interfaceC741680SwN = c732440ShT.LIZ;
                        infiniEditStickerAdaptComponent.Ga0(c732440ShT.LIZIZ, interfaceC741680SwN.getData().getUuid(), EditStickerAdaptApi.StickerEventType.POSITION_CHANGE);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDebounce.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final boolean a1(BaseSticker baseSticker) {
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        TextStickerV2 textStickerV2;
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        if (baseSticker.LJJJJL() || ((baseSticker instanceof TextStickerV2) && (textStickerV2 = (TextStickerV2) baseSticker) != null && (c0sfpLLIILII = textStickerV2.LLIILII()) != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null && textStickerModel.getHasReadTextAudio())) {
            return true;
        }
        if ((baseSticker instanceof C733600SjL) && (c733600SjL = (C733600SjL) baseSticker) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && textTemplateStickerModel.getHasReadTextAudio()) {
            return true;
        }
        return false;
    }

    public final StickerContainer E0(String str) {
        Object next;
        InfiniSurfaceCompanionView infiniSurfaceCompanionView;
        String uuid;
        InfiniPackData data;
        Iterator<T> it = this.f13468X.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC741680SwN interfaceC741680SwN = ((AbstractC767230TwU) next).k;
                if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null) {
                    uuid = data.getUuid();
                } else {
                    uuid = null;
                }
                if (Intrinsics.areEqual(uuid, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniWindow infiniWindow = (InfiniWindow) next;
        if (infiniWindow == null || (infiniSurfaceCompanionView = infiniWindow.f13228t) == null) {
            return null;
        }
        return infiniSurfaceCompanionView.getStickerContainer();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, X.0Seg] */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 639));
        UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(this, childComponentsContainer, 370));
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ != null) {
            Object objLJII = objectContainerLJIIIIZZ.LJII(null, InterfaceC730710Seg.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            ?? r1 = (InterfaceC730710Seg) objLJII;
            this.B = r1;
            this.k.LIZ = r1;
        }
    }

    public final void T0(String str) {
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasInit:");
        sb.append(this.L0);
        c743850Szs.LJIILLIIL("EditStickerAdapt", "firstFrameNLERenderEvent", StringBuilderCache.release(sb));
        if (!this.L0) {
            init();
            CreativeMonitorExperiment.LJII("sticker_adapt_component_init", new ALambdaS67S1000000_16(str, 40));
            ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 690);
            if (this.H.getValue() == null && getCreationData().fromDraft() && ((Boolean) AdjustStickerRestoreTimeSetting.LIZ.getValue()).booleanValue()) {
                c743850Szs.LJIIJ("safeRestoreMultiPackStickers else branch");
                IMExtKt.LJIIJ(this.H, this, new AObjectS141S0100000_1(aLambdaS848S0100000_17, 68));
            } else {
                aLambdaS848S0100000_17.invoke();
            }
            nK();
            Iterator it = ((ArrayList) this.f13469Y).iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            ((ArrayList) this.f13469Y).clear();
            MobClickUtils.LIZ();
            C743850Szs.LIZJ.LJIILIIL("EditStickerAdapt", "firstFrameRender", "init edit sticker component");
            this.L0 = true;
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final RectF F91(boolean z) {
        int originalHeightOnSurface;
        if (CreationReviewerExtKt.LLLZ(getCreationData()) || (CreationReviewerExtKt.LLIILII(getCreationData()) && ToolsVideoTemplateMainRatio.LIZ())) {
            InterfaceC741680SwN interfaceC741680SwNR5 = O0().r5();
            Triple<Integer, Integer, int[]> previewInfo = jy().LJIIJJI().getPreviewInfo();
            PreviewRenderInfo previewRenderInfoRd = jy().LJIIJJI().Rd(interfaceC741680SwNR5.getData().getUuid());
            if (previewRenderInfoRd != null) {
                int originWidthOnSurface = interfaceC741680SwNR5.getEditor().LJIIJ().LJJIII().getPreviewInfo().getOriginWidthOnSurface();
                int originalHeightOnSurface2 = interfaceC741680SwNR5.getEditor().LJIIJ().LJJIII().getPreviewInfo().getOriginalHeightOnSurface();
                float canvasWidthOnSurface = previewRenderInfoRd.getCanvasWidthOnSurface();
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(previewRenderInfoRd.getCanvasHeightOnSurface(), (canvasWidthOnSurface / originWidthOnSurface) * originalHeightOnSurface2);
                float f = 2;
                float fFloatValue = (previewInfo.getSecond().floatValue() - fCoerceAtMost) / f;
                float fFloatValue2 = (previewInfo.getFirst().floatValue() - canvasWidthOnSurface) / f;
                return new RectF(fFloatValue2, fFloatValue, canvasWidthOnSurface + fFloatValue2, fCoerceAtMost + fFloatValue);
            }
            return new RectF(0.0f, 0.0f, previewInfo.getFirst().intValue(), previewInfo.getSecond().intValue());
        }
        Rect rectK20 = O0().k20();
        InterfaceC741680SwN interfaceC741680SwNR52 = O0().r5();
        int iWidth = rectK20.width();
        int iHeight = rectK20.height();
        if (interfaceC741680SwNR52.getEditor().LIZ.LJIIIZ().LJJJJLI() != 0.5625f) {
            iHeight = MathKt__MathJVMKt.roundToInt(iWidth / interfaceC741680SwNR52.getEditor().LIZ.LJIIIZ().LJJJJLI());
        }
        PreviewRenderInfo previewInfo2 = interfaceC741680SwNR52.getEditor().LJIIJ().LJJIII().getPreviewInfo();
        float fHeight = rectK20.height() * 0.5f;
        if (z) {
            originalHeightOnSurface = previewInfo2.getCanvasHeightOnSurface();
        } else {
            originalHeightOnSurface = previewInfo2.getOriginalHeightOnSurface();
        }
        float fMin = Math.min(originalHeightOnSurface, iHeight) * 0.5f;
        return new RectF(rectK20.left, fHeight - fMin, rectK20.right, fHeight + fMin);
    }

    @Override // X.C0SKJ
    public final void LJLJLLL(InfiniWindowsDealerView dealerView, List<InfiniWindow> windows) {
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.f13468X = windows;
    }

    public final void Q0(String str, boolean z) {
        InfiniPackCoverModel coverModel;
        String videoCoverSource;
        NewCoverMob newCoverMob;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (coverModel = infiniPackData.getCoverModel()) != null && (videoCoverSource = coverModel.getVideoCoverSource()) != null && (newCoverMob = (NewCoverMob) this.D.getValue(this, C1[16])) != null) {
            newCoverMob.LJIILJJIL(videoCoverSource, str, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.editSticker.model.StickerItemModel> Z0(com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent r8, X.InterfaceC741680SwN r9) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent.Z0(com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent, X.0SwN):java.util.List");
    }

    public final void V0(final C731310Sfe c731310Sfe, final View view) {
        boolean z;
        if (!c731310Sfe.LIZ) {
            return;
        }
        final int iIntValue = jy().LJIIJJI().Dd().getFirst().intValue();
        final int iIntValue2 = jy().LJIIJJI().getPreviewInfo().getFirst().intValue();
        final float f = c731310Sfe.LJI;
        final float f2 = c731310Sfe.LJII;
        float f3 = c731310Sfe.LIZJ;
        if (view.getScaleX() == c731310Sfe.LIZLLL && view.getTranslationY() == c731310Sfe.LJIIIIZZ) {
            return;
        }
        float scaleX = view.getScaleX();
        float f4 = c731310Sfe.LIZLLL;
        if (scaleX == f4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(c731310Sfe.LJIIJJI);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0302001_17(f2, iIntValue, iIntValue2, view, c731310Sfe, this, 0));
            valueAnimatorOfFloat.start();
            return;
        }
        if (!c731310Sfe.LJIIL && !c731310Sfe.LJIILIIL) {
            if (c731310Sfe.LJIIJJI == 0) {
                Aq0(view, c731310Sfe.LIZLLL, P0(1.0f, f4, iIntValue, iIntValue2), c731310Sfe.LJIIIIZZ);
                return;
            }
            if (c731310Sfe.LJIILL) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f3, f4);
                valueAnimatorOfFloat2.setDuration(c731310Sfe.LJIIJJI);
                valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Sff
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animation) {
                        float fP0;
                        float animatedFraction;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (C0S4R.LIZ()) {
                            InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = this.a;
                            int i = iIntValue;
                            int i2 = iIntValue2;
                            float f5 = c731310Sfe.LIZLLL;
                            infiniEditStickerAdaptComponent.getClass();
                            fP0 = (InfiniEditStickerAdaptComponent.P0(1.0f, f5, i, i2) - f) * animation.getAnimatedFraction();
                            animatedFraction = f;
                        } else {
                            fP0 = f;
                            animatedFraction = (c731310Sfe.LJIIIZ - fP0) * animation.getAnimatedFraction();
                        }
                        float f6 = animatedFraction + fP0;
                        float f7 = f2;
                        float animatedFraction2 = f7 + ((c731310Sfe.LJIIIIZZ - f7) * animation.getAnimatedFraction());
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent2 = this.a;
                        Object animatedValue = animation.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        infiniEditStickerAdaptComponent2.Aq0(view, ((Float) animatedValue).floatValue(), f6, animatedFraction2);
                    }
                });
                valueAnimatorOfFloat2.start();
                return;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f3, f4);
            valueAnimatorOfFloat3.setDuration(c731310Sfe.LJIIJJI);
            valueAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS0S0302001_17(f2, iIntValue, iIntValue2, view, c731310Sfe, this, 1));
            valueAnimatorOfFloat3.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f3, f4);
        valueAnimatorOfFloat4.setDuration(c731310Sfe.LJIIJJI);
        valueAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Sfg
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                float animatedFraction;
                float animatedFraction2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                C731310Sfe c731310Sfe2 = c731310Sfe;
                if (c731310Sfe2.LIZIZ) {
                    animatedFraction = 1 - animation.getAnimatedFraction();
                    animatedFraction2 = c731310Sfe.LJIILJJIL;
                } else {
                    animatedFraction = c731310Sfe2.LJIIJ;
                    animatedFraction2 = animation.getAnimatedFraction();
                }
                float f5 = animatedFraction * animatedFraction2;
                InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = this;
                C731310Sfe c731310Sfe3 = c731310Sfe;
                infiniEditStickerAdaptComponent.fb0(fFloatValue, c731310Sfe3.LJIIIZ, c731310Sfe3.LJIIIIZZ, view, (int) f5, c731310Sfe3.LJIILIIL);
            }
        });
        valueAnimatorOfFloat4.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(InterfaceC741680SwN interfaceC741680SwN, StickerContainer container) {
        Pair<Integer, Integer> pairDd = jy().LJIIJJI().Dd();
        pairDd.getFirst().intValue();
        int iIntValue = pairDd.getSecond().intValue();
        Triple<Integer, Integer, int[]> previewInfo = jy().LJIIJJI().getPreviewInfo();
        previewInfo.getFirst().intValue();
        int iIntValue2 = previewInfo.getSecond().intValue();
        PreviewRenderInfo previewInfo2 = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo();
        C736350Snm c736350Snm = C736350Snm.LIZ;
        int canvasWidthOnSurface = previewInfo2.getCanvasWidthOnSurface();
        int canvasHeightOnSurface = previewInfo2.getCanvasHeightOnSurface();
        int i = (iIntValue2 - iIntValue) / 2;
        boolean zLIZ = TextTemplateStickerTransformOpt.LIZ();
        c736350Snm.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap = C736350Snm.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey().get(), container)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            if (zLIZ) {
                C736350Snm.LJIILL(container, new C732670Shq(3, (Function1) null));
                C736350Snm.LIZIZ(container);
                ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap2 = C736350Snm.LJ;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry2 : concurrentHashMap2.entrySet()) {
                    if (Intrinsics.areEqual(entry2.getKey().get(), container)) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                if (!linkedHashMap2.isEmpty()) {
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        C736350Snm.LJ.put(entry3.getKey(), C736430Snu.LIZ((C736430Snu) entry3.getValue(), 0, 0, 0, 0, canvasWidthOnSurface, canvasHeightOnSurface, i, 15));
                    }
                }
            } else {
                C736350Snm.LIZIZ(container);
            }
        } else {
            for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                C736350Snm.LJ.put(entry4.getKey(), C736430Snu.LIZ((C736430Snu) entry4.getValue(), 0, 0, 0, 0, canvasWidthOnSurface, canvasHeightOnSurface, i, 15));
            }
        }
        C736350Snm.LIZ(container, "updateContainerCanvasSize");
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public void onStickerEvent(BaseSticker baseSticker, String packUuid, EditStickerAdaptApi.StickerEventType eventType) {
        Object objCreateFailure;
        C0GNE c0gne;
        Object next;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (baseSticker == null) {
            return;
        }
        try {
            Ga0(baseSticker, packUuid, eventType);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.st.inf35", "ostie", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C743850Szs.LIZJ.LJII(thM1869exceptionOrNullimpl);
        }
        if (eventType == EditStickerAdaptApi.StickerEventType.STICKER_ADD) {
            C694510R5y<Unit> c694510R5y = this.N;
            Unit unit = Unit.INSTANCE;
            c694510R5y.LJI(unit);
            if ((baseSticker instanceof AbstractC735080Slj) && ((AbstractC735080Slj) baseSticker).LLIILII()) {
                this.M.LJI(unit);
            } else {
                this.L.LJI(unit);
            }
        } else if (eventType == EditStickerAdaptApi.StickerEventType.STICKER_REMOVE) {
            this.Q.LJI(baseSticker);
        }
        if (!Intrinsics.areEqual(packUuid, "project")) {
            if (((baseSticker instanceof AbstractC735080Slj) && ((AbstractC735080Slj) baseSticker).LLIILII()) || (c0gne = (C0GNE) this.o.getValue(this, C1[2])) == null) {
                return;
            }
            Iterator<T> it = O0().Ae().LJJIJLIJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), packUuid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
            if (interfaceC741680SwN != null) {
                c0gne.UR(interfaceC741680SwN, eventType.name());
            } else {
                c0gne.UR(O0().r5(), eventType.name());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v78, types: [X.0SE3] */
    public InfiniEditStickerAdaptComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer, Function1 configBuilder) {
        EditStickerApiHolder editStickerApiHolder = new EditStickerApiHolder();
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        super(parentGroupScene, diContainer);
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC730710Seg.class.getClassLoader(), new Class[]{InterfaceC730710Seg.class}, new C731020SfB(editStickerApiHolder));
        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
            this.j = (InterfaceC730710Seg) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
            this.k = editStickerApiHolder;
            this.l = configBuilder;
            this.f13470m = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
            this.n = C680170QfM.LIZ(this.b, InterfaceC729650Scy.class);
            this.o = C680170QfM.LIZIZ(this.b, C0GNE.class);
            this.p = C680170QfM.LIZIZ(this.b, C0SHF.class);
            this.q = C680170QfM.LIZIZ(this.b, InfiniGesturesApi.class);
            this.r = C680170QfM.LIZIZ(this.b, InterfaceC723110SHy.class);
            this.s = C680170QfM.LIZIZ(this.b, InterfaceC717540RyX.class);
            this.f13471t = C680170QfM.LIZIZ(this.b, InterfaceC761990To2.class);
            this.u = C680170QfM.LIZIZ(this.b, InterfaceC691070Qww.class);
            this.v = C680170QfM.LIZIZ(this.b, InterfaceC417940GKf.class);
            this.w = C680170QfM.LIZIZ(this.b, InterfaceC740260Su5.class);
            this.x = C680170QfM.LIZIZ(this.b, InterfaceC731390Sfm.class);
            this.y = C680170QfM.LIZIZ(this.b, InfiniSaveDraftApi.class);
            this.z = C680170QfM.LIZIZ(this.b, InterfaceC764920Tsl.class);
            this.A = C680170QfM.LIZIZ(this.b, InterfaceC740660Suj.class);
            this.C = C680170QfM.LIZIZ(this.b, InterfaceC732680Shr.class);
            this.D = C680170QfM.LIZIZ(this.b, NewCoverMob.class);
            this.H = new MutableLiveData<>();
            this.I = new C694510R5y<>();
            this.f13466J = new C694510R5y<>();
            this.K = new C694510R5y<>();
            this.L = new C694510R5y<>();
            this.M = new C694510R5y<>();
            this.N = new C694510R5y<>();
            this.f13467O = new C694510R5y<>();
            this.P = new C694510R5y<>();
            this.Q = new C694510R5y<>();
            this.R = new C694510R5y<>();
            this.S = new C694510R5y<>();
            this.T = new C694510R5y<>();
            this.U = new C694510R5y<>();
            this.V = C680170QfM.LIZ(this.b, CreationData.class);
            this.W = C680170QfM.LIZ(this.b, InterfaceC756950Tfu.class);
            this.f13468X = new ArrayList();
            this.f13469Y = new ArrayList();
            this.Z = new LinkedHashMap();
            this.H0 = new CompositeDisposable();
            this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 684));
            this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 689));
            this.b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(804));
            this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 683));
            this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(diContainer, 686));
            this.u1 = "InfiniEditStickerAdaptComponent";
            this.x1 = new InterfaceC733870Sjm() { // from class: X.0SE3
                @Override // X.InterfaceC733870Sjm
                public final void LIZJ(TextStickerV2 textSticker) {
                    Object next;
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                    Rect rectK20 = this.LIZ.O0().k20();
                    Iterator<T> it = this.LIZ.O0().Ae().LJJIJLIJ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), textSticker.j)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
                    if (interfaceC741680SwN != null) {
                        C713750RsQ c713750RsQLIZ = C722070SDy.LIZ(interfaceC741680SwN, rectK20.width(), rectK20.height(), textSticker);
                        interfaceC741680SwN.getEditor().LJIILJJIL().A5(c713750RsQLIZ);
                        textSticker.LLIILII().LIZIZ.setStickerNleUuid(c713750RsQLIZ.LIZJ);
                    }
                    this.LIZ.f13467O.LJI(new Pair<>(textSticker, EditStickerAdaptApi.StickerEventType.STICKER_ADD));
                }

                @Override // X.InterfaceC733870Sjm
                public final void LIZ(TextStickerV2 textSticker, int i) {
                    Object next;
                    String stickerNleUuid;
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                    Iterator<T> it = this.LIZ.O0().Ae().LJJIJLIJ().iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (!Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), textSticker.j));
                    InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
                    if (interfaceC741680SwN != null && (stickerNleUuid = textSticker.LLIILII().LIZIZ.getStickerNleUuid()) != null && stickerNleUuid.length() > 0) {
                        interfaceC741680SwN.getEditor().LJIILJJIL().U4(stickerNleUuid);
                    }
                    if (i != 0) {
                        this.LIZ.f13467O.LJI(new Pair<>(textSticker, EditStickerAdaptApi.StickerEventType.STICKER_REMOVE));
                    }
                }

                @Override // X.InterfaceC733870Sjm
                public final void LIZIZ(TextStickerV2 textSticker, EditStickerAdaptApi.StickerEventType eventType) {
                    Object next;
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    Rect rectK20 = this.LIZ.O0().k20();
                    Iterator<T> it = this.LIZ.O0().Ae().LJJIJLIJ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), textSticker.j)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
                    if (interfaceC741680SwN != null) {
                        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = this.LIZ;
                        C713750RsQ c713750RsQLIZ = C722070SDy.LIZ(interfaceC741680SwN, rectK20.width(), rectK20.height(), textSticker);
                        interfaceC741680SwN.getEditor().LJIILJJIL().V4(c713750RsQLIZ);
                        textSticker.LLIILII().LIZIZ.setStickerNleUuid(c713750RsQLIZ.LIZJ);
                        infiniEditStickerAdaptComponent.onStickerEvent(textSticker, interfaceC741680SwN.getData().getUuid(), eventType);
                        infiniEditStickerAdaptComponent.f13467O.LJI(new Pair<>(textSticker, eventType));
                    }
                }
            };
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerApiV2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void Ga0(BaseSticker sticker, String packUuid, EditStickerAdaptApi.StickerEventType eventType) {
        MutableLiveData mutableLiveDataWk;
        MutableLiveData mutableLiveDataWk2;
        Set set;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuM6;
        List<BaseSticker> listLJLLI;
        Object objCreateFailure;
        InteractStickerData interactStickerDataG00;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC741680SwN interfaceC741680SwNWp0 = O0().wp0(packUuid);
        if (interfaceC741680SwNWp0 == null) {
            interfaceC741680SwNWp0 = O0().r5();
        }
        InterfaceC731620Sg9 stickerRestoreApi = hf0().getStickerRestoreApi();
        if (stickerRestoreApi != null && (mutableLiveDataWk2 = stickerRestoreApi.wk()) != null && (set = (Set) mutableLiveDataWk2.getValue()) != null && set.contains(packUuid)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (sticker instanceof AbstractC735080Slj) {
                if (((AbstractC735080Slj) sticker).LLIILII()) {
                    InterfaceC722080SDz interactCompileApi = hf0().getInteractCompileApi();
                    if (interactCompileApi != null) {
                        interactCompileApi.EB(getCreationData().getEditorData().getProjectStickerData());
                    }
                    C743850Szs c743850Szs = C743850Szs.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[updateStickerData] sticker type :");
                    sb.append(sticker.LJJLI());
                    sb.append(" pack:");
                    sb.append(interfaceC741680SwNWp0.getData().getUuid());
                    sb.append(" t1 cost:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    c743850Szs.LIZ(StringBuilderCache.release(sb));
                    U0(sticker, eventType, sticker.LJJJJL(), false);
                    return;
                }
                try {
                    InfiniPackStickerData stickerData = interfaceC741680SwNWp0.getData().getStickerData();
                    InterfaceC722080SDz interactCompileApi2 = hf0().getInteractCompileApi();
                    if (interactCompileApi2 != null) {
                        interactStickerDataG00 = interactCompileApi2.g00(interfaceC741680SwNWp0.getData().getUuid());
                    } else {
                        interactStickerDataG00 = null;
                    }
                    stickerData.setInteractStickerData(interactStickerDataG00);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.st.inf35", "ustid", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C743850Szs.LIZJ.LJI("updateStickerData", thM1869exceptionOrNullimpl);
                }
                C743850Szs.LIZJ.LIZ("[updateStickerData] sticker type :" + sticker.LJJLI() + " pack:" + interfaceC741680SwNWp0.getData().getUuid() + " t2 cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (C737090Soy.LIZ(sticker)) {
                List<StickerItemModel> listZ0 = Z0(this, interfaceC741680SwNWp0);
                if (listZ0 == 0) {
                    return;
                }
                InfoStickerModel infoStickerModel = interfaceC741680SwNWp0.getData().getStickerData().getInfoStickerModel();
                if (infoStickerModel == null) {
                    infoStickerModel = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(getCreationData().getEditContextModel().getCreationId(), DraftResourceType.ROOT));
                }
                List<StickerItemModel> list = infoStickerModel.stickers;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((StickerItemModel) obj).isSubtitle()) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.checkNotNull(next);
                        listZ0.add(next);
                    }
                }
                infoStickerModel.stickers = listZ0;
                interfaceC741680SwNWp0.getData().getStickerData().setInfoStickerModel(infoStickerModel);
                boolean zA1 = a1(sticker);
                if (!zA1 && (editStickerServiceApi = hf0().getEditStickerServiceApi()) != null && (interfaceC733950SjuM6 = editStickerServiceApi.M6(interfaceC741680SwNWp0.getData().getUuid())) != null && (listLJLLI = interfaceC733950SjuM6.LJLLI()) != null) {
                    Iterator<T> it2 = listLJLLI.iterator();
                    while (it2.hasNext()) {
                        if (a1((BaseSticker) it2.next())) {
                            zA1 = true;
                        }
                    }
                }
                U0(sticker, eventType, zA1, false);
                C743850Szs c743850Szs2 = C743850Szs.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateStickerData] sticker type :");
                sb2.append(sticker.LJJLI());
                sb2.append(" pack:");
                sb2.append(interfaceC741680SwNWp0.getData().getUuid());
                sb2.append(" t3 cost:");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                c743850Szs2.LIZ(StringBuilderCache.release(sb2));
                return;
            }
            U0(sticker, eventType, sticker.LJJJJL(), false);
            return;
        }
        if (this.Z.containsKey(packUuid)) {
            return;
        }
        AObjectS10S1400000_17 aObjectS10S1400000_17 = new AObjectS10S1400000_17(this, sticker, packUuid, interfaceC741680SwNWp0, eventType, 0);
        InterfaceC731620Sg9 stickerRestoreApi2 = hf0().getStickerRestoreApi();
        if (stickerRestoreApi2 != null && (mutableLiveDataWk = stickerRestoreApi2.wk()) != null) {
            mutableLiveDataWk.observe(this, aObjectS10S1400000_17);
        }
        this.Z.put(packUuid, aObjectS10S1400000_17);
    }

    public static float P0(float f, float f2, int i, int i2) {
        if (!C0S4R.LIZ() || i <= i2) {
            i = i2;
        }
        return (((1 - f2) * i) / 2.0f) * f;
    }

    @Override // X.InterfaceC730710Seg
    public final void At(Effect effect, String str, StickerMobParams stickerMobParams, String str2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        jy().LJIIJJI().Vd(true);
        InterfaceC730710Seg interfaceC730710Seg = this.B;
        if (interfaceC730710Seg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editStickerApiV2");
            interfaceC730710Seg = null;
        }
        interfaceC730710Seg.At(effect, str, stickerMobParams, str2);
    }

    public final void U0(BaseSticker baseSticker, EditStickerAdaptApi.StickerEventType stickerEventType, boolean z, boolean z2) {
        Boolean boolValueOf;
        InfiniSaveDraftApi.SaveDraftThrottleModule saveDraftThrottleModule;
        String str;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
        if ((stickerEventType == EditStickerAdaptApi.StickerEventType.STICKER_ADD || (stickerEventType == EditStickerAdaptApi.StickerEventType.STICKER_ADD_AND_LAYOUT && (baseSticker instanceof C733600SjL) && !C739640St5.LIZ(getCreationData(), zLIZLLL))) && !z2) {
            return;
        }
        if (baseSticker instanceof TextStickerV2) {
            saveDraftThrottleModule = InfiniSaveDraftApi.SaveDraftThrottleModule.TEXT;
        } else if (baseSticker instanceof C733600SjL) {
            saveDraftThrottleModule = InfiniSaveDraftApi.SaveDraftThrottleModule.TEXT_TEMPLATE;
        } else if (baseSticker instanceof C739020Ss5) {
            saveDraftThrottleModule = InfiniSaveDraftApi.SaveDraftThrottleModule.FLASH_MOB;
        } else if (baseSticker instanceof C736840SoZ) {
            saveDraftThrottleModule = InfiniSaveDraftApi.SaveDraftThrottleModule.TAG;
        } else {
            saveDraftThrottleModule = InfiniSaveDraftApi.SaveDraftThrottleModule.STICKER;
        }
        switch (C731340Sfh.LIZ[stickerEventType.ordinal()]) {
            case 1:
                str = "add_sticker";
                break;
            case 2:
                str = "add_sticker_and_layout";
                break;
            case 3:
                str = "remove_sticker";
                break;
            case 4:
                str = "set_time";
                break;
            case 5:
                str = "read_text";
                break;
            case 6:
                str = "text_change";
                break;
            case 7:
                str = "position_change";
                break;
            case 8:
                str = "sticker_update";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveStickerCheckPointThrottle] module:");
        sb.append(saveDraftThrottleModule);
        sb.append(" reason:");
        sb.append(str);
        sb.append(" needStore:");
        sb.append(z);
        sb.append(" forceSaveCheckPoint=");
        sb.append(z2);
        sb.append(" isInAdvanceEditPage=");
        sb.append(zLIZLLL);
        c743850Szs.LJ(StringBuilderCache.release(sb));
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.y.getValue(this, C1[12]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(saveDraftThrottleModule, str, new ALambdaS16S0120000_17(z, this, zLIZLLL, 2), null, C425660Gfp.LIZ(getCreationData()));
        }
    }
}
