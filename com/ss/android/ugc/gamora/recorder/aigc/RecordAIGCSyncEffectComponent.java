package com.ss.android.ugc.gamora.recorder.aigc;

import X.AbstractC2274651Dts;
import X.C0R0T;
import X.C0R4U;
import X.C0R50;
import X.C0R56;
import X.C0RBV;
import X.C0RBX;
import X.C0RHL;
import X.C0RQX;
import X.C0RXB;
import X.C1382280lxv;
import X.C1496380ovx;
import X.C1G59;
import X.C1IH3;
import X.C2274291DtI;
import X.C418540GMn;
import X.C433450GsO;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686960QqJ;
import X.C687490QrA;
import X.C692300Qyv;
import X.C693770R3c;
import X.C694510R5y;
import X.C697520RHn;
import X.C699860RQn;
import X.C700060RRh;
import X.C700330RSi;
import X.C700680RTr;
import X.C701330RWe;
import X.C704130Rcu;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683730Ql6;
import X.InterfaceC686230Qp8;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC690230Qva;
import X.InterfaceC690730QwO;
import X.InterfaceC690800QwV;
import X.InterfaceC692690QzY;
import X.InterfaceC692890Qzs;
import X.InterfaceC695870RBe;
import X.InterfaceC730710Seg;
import Y.AObjectS350S0200000_16;
import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.experiment.AIGCEffectSupportReload;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCamera;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCameraReplaceUploadedImage;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.AICreationMainCameraData;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class RecordAIGCSyncEffectComponent extends LogicComponent<InterfaceC695870RBe> implements InterfaceC695870RBe, InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] G;
    public int A;
    public AIGCMobParams B;
    public final C694510R5y C;
    public final Lazy D;
    public final Lazy E;
    public volatile boolean F;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final LifecycleOwner d;
    public final RecordAIGCSyncEffectComponent e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13962m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C694510R5y<AIGCSyncEffectRecordState> p;
    public volatile boolean q;
    public volatile boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f13963t;
    public String u;
    public long v;
    public long w;
    public final Lazy x;
    public C700330RSi y;
    public String z;

    @Override // X.InterfaceC696020RBt
    public final void LJJL(boolean z, boolean z2, boolean z3) {
    }

    @Override // X.C0RBX
    public final void XT0(C700680RTr c700680RTr) {
    }

    @Override // X.C0RBX
    public final C1IH3 ZJ0() {
        return null;
    }

    @Override // X.C0RBX
    public final boolean Zn0() {
        return false;
    }

    @Override // X.C0RBX
    public final void oT0() {
        this.q = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onAppPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onAppDestroy();
        }
    }

    @Override // X.C0RBX
    public final void xS0() {
        this.r = false;
    }

    @Override // X.InterfaceC695870RBe
    public final C694510R5y P2() {
        return this.C;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC690730QwO A0() {
        return (InterfaceC690730QwO) this.i.getValue(this, G[3]);
    }

    public final InterfaceC687510QrC B0() {
        return (InterfaceC687510QrC) this.k.getValue(this, G[5]);
    }

    public final C0RHL D0() {
        return (C0RHL) this.l.getValue(this, G[6]);
    }

    public final InterfaceC688630Qt0 E0() {
        return (InterfaceC688630Qt0) this.f13962m.getValue(this, G[7]);
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.g.getValue(this, G[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f.getValue(this, G[0]);
    }

    public final C433450GsO u0() {
        return (C433450GsO) this.D.getValue();
    }

    public final InterfaceC689590QuY x0() {
        return (InterfaceC689590QuY) this.j.getValue(this, G[4]);
    }

    public final InterfaceC692890Qzs z0() {
        return (InterfaceC692890Qzs) this.h.getValue(this, G[2]);
    }

    @Override // X.C0RBX
    public final boolean Ns() {
        if (vU0() && this.C.LIZLLL() == AIGCSyncEffectRecordState.START_GENERATING) {
            return true;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean sz() {
        C0RHL c0rhlD0;
        Effect effectLIZLLL;
        if (!AICreationSupportMainCamera.LIZ() || (c0rhlD0 = D0()) == null || (effectLIZLLL = C700060RRh.LIZLLL(c0rhlD0)) == null || !C418540GMn.LIZLLL(effectLIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // X.C0RBX
    public final boolean JG0() {
        Effect effectLIZLLL = null;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        IStickerModule iStickerModule = (IStickerModule) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
        if (this.r && vU0()) {
            if (iStickerModule != null) {
                effectLIZLLL = C700060RRh.LIZLLL(iStickerModule);
            }
            if (!C0RQX.LJIL(effectLIZLLL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean OW() {
        if (vU0()) {
            if (this.C.LIZLLL() == AIGCSyncEffectRecordState.START_GENERATING || this.C.LIZLLL() == AIGCSyncEffectRecordState.END_LOADING || this.C.LIZLLL() == AIGCSyncEffectRecordState.END_GENERATING) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0() {
        final Effect effectLIZLLL;
        C0RHL c0rhlD0 = D0();
        if (c0rhlD0 != null && (effectLIZLLL = C700060RRh.LIZLLL(c0rhlD0)) != null && AIGCEffectSupportReload.LIZJ && C0RQX.LJJIJLIJ(effectLIZLLL) && ArraysKt___ArraysKt.contains((int[]) AIGCEffectSupportReload.LIZIZ.getValue(), effectLIZLLL.getProvider())) {
            ((Handler) this.E.getValue()).postDelayed(new Runnable() { // from class: X.0RBR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C0RHL c0rhlD02 = this.a.D0();
                        if (c0rhlD02 != null) {
                            C700060RRh.LJIIIZ(c0rhlD02, C708970Rki.LIZ(null, null, null, 7));
                        }
                        C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "RecordAIGCSyncStickerComponent", "tryReloadEffect submitEffectRequest");
                        C0RHL c0rhlD03 = this.a.D0();
                        if (c0rhlD03 != null) {
                            C700060RRh.LJIIIZ(c0rhlD03, C708970Rki.LIZIZ(effectLIZLLL, 0, RequestSource.RECOVER, null, null, null, null, 0, null, false, true, false, null, 3581));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.RecordAIGCSyncEffectComponent$tryReloadEffect$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryReloadEffect failed: ");
                        sb.append(e.getMessage());
                        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
                    }
                }
            }, 300L);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onAppDestroy() {
        Lifecycle lifecycle;
        this.f13963t = null;
        this.s = false;
        getShortVideoContext().getEditReportModel().setEnterEditMethod("");
        this.q = false;
        this.v = 0L;
        this.p.LJI(AIGCSyncEffectRecordState.DEFAULT);
        O0(false);
        getShortVideoContext().LJJLIL(false);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.LJIILIIL(null, LifecycleOwner.class);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // X.C0RBX
    public final void onRecordStart() {
        Effect effectLIZLLL;
        C0RHL c0rhlD0 = D0();
        if (c0rhlD0 != null) {
            effectLIZLLL = C700060RRh.LIZLLL(c0rhlD0);
        } else {
            effectLIZLLL = null;
        }
        if (C0RQX.LJJIJLIJ(effectLIZLLL) && F0()) {
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "RecordAIGCSyncStickerComponent", "onRecordStart currentShootMode = video");
            this.f13963t = UGCMonitor.TYPE_VIDEO;
        }
    }

    public final String s0() {
        String second;
        C700330RSi c700330RSi = this.y;
        if (c700330RSi == null || (second = ((C697520RHn) this.x.getValue()).LJJIIJ(c700330RSi, t0()).getSecond()) == null) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel != null) {
                return editReportModel.getPropTabType();
            }
            return null;
        }
        return second;
    }

    public final String t0() {
        String strLJIJ = ((C697520RHn) this.x.getValue()).LJIJ(this.y);
        if (strLJIJ.length() <= 0 && 0 == 0) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel == null) {
                return null;
            }
            return editReportModel.getPropSelectedFrom();
        }
        return strLJIJ;
    }

    @Override // X.C0RBX
    public final boolean vL() {
        Effect effectLIZLLL = null;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        IStickerModule iStickerModule = (IStickerModule) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
        if (vU0()) {
            if (iStickerModule != null) {
                effectLIZLLL = C700060RRh.LIZLLL(iStickerModule);
            }
            if (C0RQX.LJJJIL(effectLIZLLL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onAppPause() {
        C692300Qyv c692300QyvIsRecording;
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState = (AIGCSyncEffectRecordState) this.C.LIZLLL();
        if (aIGCSyncEffectRecordState == null) {
            return;
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppPause: currentRecordState = ");
        sb.append(aIGCSyncEffectRecordState);
        sb.append(", isRecording = ");
        InterfaceC692890Qzs interfaceC692890QzsZ0 = z0();
        Object value = null;
        if (interfaceC692890QzsZ0 != null && (c692300QyvIsRecording = interfaceC692890QzsZ0.isRecording()) != null) {
            value = c692300QyvIsRecording.getValue();
        }
        sb.append(value);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        if (vU0() && aIGCSyncEffectRecordState.compareTo(AIGCSyncEffectRecordState.DEFAULT) > 0 && aIGCSyncEffectRecordState.compareTo(AIGCSyncEffectRecordState.CANCEL) < 0 && OW()) {
            oO("on_app_background", "", false);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "recordBottomRootApi", "getRecordBottomRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "stickerApiComponent", "getStickerApiComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "recordPageUIApi", "getRecordPageUIApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(RecordAIGCSyncEffectComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    @Override // X.C0RBX
    public final boolean vU0() {
        Effect effectLIZLLL;
        Effect effectLIZLLL2;
        Creation creation;
        ShortVideoContext shortVideoContext;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        Effect effectLIZLLL3 = null;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        IStickerModule iStickerModule = (IStickerModule) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
        if (iStickerModule != null) {
            effectLIZLLL = C700060RRh.LIZLLL(iStickerModule);
        } else {
            effectLIZLLL = null;
        }
        if (C0RQX.LJJIJLIJ(effectLIZLLL)) {
            if (iStickerModule != null) {
                effectLIZLLL2 = C700060RRh.LIZLLL(iStickerModule);
            } else {
                effectLIZLLL2 = null;
            }
            if (!C0RQX.LJJJ(effectLIZLLL2)) {
                if (iStickerModule != null) {
                    effectLIZLLL3 = C700060RRh.LIZLLL(iStickerModule);
                }
                if (!C0RQX.LJJIII(effectLIZLLL3) && ((((creation = getShortVideoContext().U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && Intrinsics.areEqual(feature.getAIGCEnableShootMode(), Boolean.TRUE)) || F0()) && (((shortVideoContext = getShortVideoContext()) == null || !C701330RWe.LJJJJI(shortVideoContext)) && !C693770R3c.LIZ(getShortVideoContext()) && !C701330RWe.LJJIJIIJI(getShortVideoContext()) && !getShortVideoContext().LJJIIJ() && !getShortVideoContext().LJLLLL() && !getShortVideoContext().LJJIZ()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F0() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        InterfaceC687510QrC interfaceC687510QrCB0;
        Effect effectLIZLLL;
        Effect effectLIZLLL2;
        CameraShootMode cameraShootModeD2;
        Effect effectLIZLLL3;
        Effect effectLIZLLL4;
        Effect effectLIZLLL5;
        CameraShootMode cameraShootModeD22;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inAIGCEnableShootMode split: ");
        InterfaceC687510QrC interfaceC687510QrCB02 = B0();
        if (interfaceC687510QrCB02 != null) {
            boolValueOf = Boolean.valueOf(interfaceC687510QrCB02.V91(null));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" inner: ");
        InterfaceC687510QrC interfaceC687510QrCB03 = B0();
        if (interfaceC687510QrCB03 != null && (cameraShootModeD22 = interfaceC687510QrCB03.d2()) != null) {
            boolValueOf2 = Boolean.valueOf(C687490QrA.LIZ(cameraShootModeD22));
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append(" music:");
        C0RHL c0rhlD0 = D0();
        if (c0rhlD0 != null && (effectLIZLLL5 = C700060RRh.LIZLLL(c0rhlD0)) != null) {
            boolValueOf3 = Boolean.valueOf(C418540GMn.LJJIL(effectLIZLLL5));
        } else {
            boolValueOf3 = null;
        }
        sb.append(boolValueOf3);
        StringBuilderCache.release(sb);
        InterfaceC689590QuY interfaceC689590QuYX0 = x0();
        if (interfaceC689590QuYX0 != null && interfaceC689590QuYX0.bu()) {
            return true;
        }
        InterfaceC689590QuY interfaceC689590QuYX02 = x0();
        if (interfaceC689590QuYX02 != null && interfaceC689590QuYX02.l11()) {
            return true;
        }
        InterfaceC687510QrC interfaceC687510QrCB04 = B0();
        if (interfaceC687510QrCB04 != null && interfaceC687510QrCB04.y40()) {
            return true;
        }
        InterfaceC687510QrC interfaceC687510QrCB05 = B0();
        if (interfaceC687510QrCB05 != null && interfaceC687510QrCB05.pY()) {
            return true;
        }
        InterfaceC687510QrC interfaceC687510QrCB06 = B0();
        if (interfaceC687510QrCB06 != null && (cameraShootModeD2 = interfaceC687510QrCB06.d2()) != null && C687490QrA.LIZ(cameraShootModeD2)) {
            C0RHL c0rhlD02 = D0();
            if (c0rhlD02 != null && (effectLIZLLL4 = C700060RRh.LIZLLL(c0rhlD02)) != null && C418540GMn.LJJIJIL(effectLIZLLL4)) {
                return true;
            }
            C0RHL c0rhlD03 = D0();
            if (c0rhlD03 != null && (effectLIZLLL3 = C700060RRh.LIZLLL(c0rhlD03)) != null && C418540GMn.LJJIL(effectLIZLLL3)) {
                return true;
            }
        }
        InterfaceC689590QuY interfaceC689590QuYX03 = x0();
        if ((interfaceC689590QuYX03 != null && interfaceC689590QuYX03.l91()) || ((interfaceC687510QrCB0 = B0()) != null && interfaceC687510QrCB0.V91(null))) {
            C0RHL c0rhlD04 = D0();
            if (c0rhlD04 != null && (effectLIZLLL2 = C700060RRh.LIZLLL(c0rhlD04)) != null && C418540GMn.LJJIJIL(effectLIZLLL2)) {
                return true;
            }
            C0RHL c0rhlD05 = D0();
            if (c0rhlD05 != null && (effectLIZLLL = C700060RRh.LIZLLL(c0rhlD05)) != null && C418540GMn.LJJIL(effectLIZLLL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC696020RBt
    public final void LLFZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.InterfaceC696020RBt
    public final void LLLZLZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.InterfaceC696020RBt
    public final void LLZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.C0RBX
    public final C0RBX YL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // X.InterfaceC696020RBt
    public final void b0(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.C0RBX
    public final void nH(boolean z) {
        this.q = z;
        if (z) {
            this.r = false;
        }
    }

    @Override // X.C0RBX
    public final void EN0(int i) {
        IEffectController effectController;
        if (vU0() && (effectController = getCameraApiComponent().l0().getEffectController()) != null) {
            effectController.LIZJ(32778, i, 0L, "timeLapse");
        }
    }

    @Override // X.C0RBX
    public final void uZ(final Function0 animateImageToPreview) {
        Intrinsics.checkNotNullParameter(animateImageToPreview, "animateImageToPreview");
        getCameraApiComponent().l0().getCameraController().getOpenGLCreate().observe(this.d, new Observer<Boolean>() { // from class: X.0RBb
            public final /* synthetic */ String b = "photo album";

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Boolean bool) {
                if (bool.booleanValue() && !this.a.OW()) {
                    this.a.fC(this.b);
                    animateImageToPreview.invoke();
                    this.a.getCameraApiComponent().l0().getCameraController().getOpenGLCreate().removeObserver(this);
                }
            }
        });
    }

    public final void P0(Map<String, Integer> map) {
        if (!sz()) {
            return;
        }
        if (getShortVideoContext().LIZJ().getMainCamera() == null) {
            getShortVideoContext().LIZJ().setMainCamera(new AICreationMainCameraData(map));
            return;
        }
        AICreationMainCameraData mainCamera = getShortVideoContext().LIZJ().getMainCamera();
        if (mainCamera == null) {
            return;
        }
        mainCamera.setUploadedMaterialPathList(map);
    }

    @Override // X.C0RBX
    public final void VG0(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!TextUtils.equals(scene, "prop_panel")) {
            InterfaceC690730QwO interfaceC690730QwOA0 = A0();
            if (interfaceC690730QwOA0 != null) {
                interfaceC690730QwOA0.gk(false);
            }
            InterfaceC690730QwO interfaceC690730QwOA02 = A0();
            if (interfaceC690730QwOA02 != null) {
                interfaceC690730QwOA02.Tv0(false);
            }
        }
    }

    public final void O0(boolean z) {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null && (currentEffect = interfaceC688630Qt0E0.getCurrentEffect()) != null && C418540GMn.LJJIJIL(currentEffect)) {
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts = this.b;
        if (!abstractC2274651Dts.isAdded(u0())) {
            C1382280lxv.LIZ(abstractC2274651Dts, this.c, u0(), "RecordAIGCSyncEffectScene");
        }
        if (z) {
            if (!abstractC2274651Dts.isShowing(u0())) {
                abstractC2274651Dts.show(u0());
            }
        } else {
            if (!abstractC2274651Dts.isShowing(u0())) {
                return;
            }
            abstractC2274651Dts.hide(u0());
        }
    }

    @Override // X.C0RBX
    public final boolean Pn(String str) {
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needInterceptRecord scene: ");
        sb.append(str);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        if (!vU0() || this.C.LIZLLL() != AIGCSyncEffectRecordState.MAXIMUM_LIMIT) {
            return false;
        }
        Activity activityLJ = C2274291DtI.LJ(this);
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1104c3);
        CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", "needInterceptRecord true, scene: maximum limit");
        return true;
    }

    @Override // X.C0RBX
    public final boolean fC(String scene) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean zVU0 = vU0();
        IEffectController effectController = getCameraApiComponent().l0().getEffectController();
        if (zVU0) {
            str = "new";
        } else {
            str = "old";
        }
        effectController.setRenderCacheString("aigc_new_implementation", str);
        if (sz()) {
            if (AICreationSupportMainCameraReplaceUploadedImage.LIZ()) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            effectController.setRenderCacheString("aigc_upload_is_no_render", str2);
        }
        Intrinsics.areEqual(scene, "photo album");
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAIGCSwitchEffectMessage, setRenderCacheString scene:");
        sb.append(scene);
        sb.append(", enable: ");
        sb.append(zVU0);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        return zVU0;
    }

    @Override // X.C0RBX
    public final boolean p10(String str) {
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needInterceptAgainRecord scene: ");
        sb.append(str);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        if (this.q && vU0()) {
            if (TextUtils.equals(str, "count down") && OW()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("needInterceptRecord true, scene: ");
                sb2.append(str);
                C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb2));
                return true;
            }
            if (TextUtils.equals(str, "sticker panel")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("needInterceptRecord true, scene: ");
                sb3.append(str);
                C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb3));
                return true;
            }
            Activity activityLJ = C2274291DtI.LJ(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = "效果生成中，请耐心等待";
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC695870RBe
    public final void aJ(String str) {
        Object value;
        RecordingSpeed speed;
        InterfaceC692890Qzs interfaceC692890QzsZ0;
        C692300Qyv c692300QyvIsRecording;
        InterfaceC692890Qzs interfaceC692890QzsZ02 = z0();
        if (interfaceC692890QzsZ02 != null && (c692300QyvIsRecording = interfaceC692890QzsZ02.isRecording()) != null) {
            value = c692300QyvIsRecording.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE) && (interfaceC692890QzsZ0 = z0()) != null) {
            interfaceC692890QzsZ0.E20(new C0R0T(2, "aigc_effect", 22));
        }
        if (Intrinsics.areEqual(value, Boolean.FALSE) && (TextUtils.equals(str, "camera_grab") || TextUtils.equals(str, "upload_image") || (TextUtils.equals(UGCMonitor.TYPE_PHOTO, this.f13963t) && TextUtils.equals(str, "record_button")))) {
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "RecordAIGCSyncStickerComponent", "onEndLoading, start record for photo type");
            InterfaceC690730QwO interfaceC690730QwOA0 = A0();
            if (interfaceC690730QwOA0 != null) {
                if (TextUtils.equals(str, "upload_image")) {
                    getShortVideoContext().getEditReportModel().setContentSource("upload");
                }
                InterfaceC692890Qzs interfaceC692890QzsZ03 = z0();
                if (interfaceC692890QzsZ03 != null) {
                    interfaceC692890QzsZ03.E20(new C0R0T(2, "aigc_effect", 22));
                }
                interfaceC690730QwOA0.Pi(1);
                interfaceC690730QwOA0.eD(true);
                InterfaceC692890Qzs interfaceC692890QzsZ04 = z0();
                if (interfaceC692890QzsZ04 != null) {
                    InterfaceC687550QrG cameraApiComponent = getCameraApiComponent();
                    if (cameraApiComponent != null) {
                        speed = cameraApiComponent.getSpeed();
                    } else {
                        speed = null;
                    }
                    interfaceC692890QzsZ04.Bl(new C0R56(speed));
                }
                interfaceC690730QwOA0.gk(false);
            }
            getCameraApiComponent().gR(new C704130Rcu(false, false, false));
            O0(true);
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEndLoading, isRecording: ");
        sb.append(value);
        sb.append(", trigger: ");
        sb.append(str);
        sb.append(", currentShootMode: ");
        sb.append(this.f13963t);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        if (this.C.LIZLLL() != AIGCSyncEffectRecordState.CANCEL) {
            this.p.LJI(AIGCSyncEffectRecordState.END_LOADING);
        }
        this.u = str;
        if (!sz()) {
            AIGCBusinessMobParams businessMobParams = this.B.getBusinessMobParams();
            businessMobParams.setStatus(0);
            businessMobParams.setExitMethod(AigcClickType.NEXT);
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
        }
    }

    @Override // X.InterfaceC695870RBe
    public final void LV0(String str) {
        Object value;
        String str2;
        Effect effectLIZLLL;
        AigcTypeMobEnum aigcTypeMobEnumLJIILJJIL;
        String effectId;
        AigcSourceMobEnum aigcSourceMobEnumLJIILIIL;
        AigcSceneMobEnum aigcSceneMobEnumLJIIL;
        String strLJIJJ;
        String name;
        Effect effectLIZLLL2;
        String effectId2;
        String recId;
        Integer numValueOf;
        Boolean boolLIZJ;
        Integer numValueOf2;
        String strLJIIJ;
        String strLJJ;
        String effectId3;
        Integer numValueOf3;
        Boolean boolLIZJ2;
        Integer numValueOf4;
        String strLJIIJ2;
        String strLJJ2;
        IAudioController audioController;
        C692300Qyv c692300QyvIsRecording;
        this.q = true;
        InterfaceC692890Qzs interfaceC692890QzsZ0 = z0();
        if (interfaceC692890QzsZ0 != null && (c692300QyvIsRecording = interfaceC692890QzsZ0.isRecording()) != null) {
            value = c692300QyvIsRecording.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            if (TextUtils.equals(str, "camera_grab")) {
                ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = getCameraApiComponent().l0();
                if (iCaptureSessionProtoServiceL0 != null && (audioController = iCaptureSessionProtoServiceL0.getAudioController()) != null) {
                    audioController.LJFF(C1496380ovx.LIZ("bpea-audio_tools_record_stop_aigc_sync_effect"));
                }
                str2 = UGCMonitor.TYPE_PHOTO;
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
        } else {
            str2 = UGCMonitor.TYPE_PHOTO;
        }
        this.f13963t = str2;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartGenerating, isRecording: ");
        sb.append(value);
        sb.append(", trigger: ");
        sb.append(str);
        sb.append(", currentShootMode: ");
        sb.append(this.f13963t);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        InterfaceC692690QzY interfaceC692690QzY = (InterfaceC692690QzY) this.n.getValue(this, G[8]);
        if (interfaceC692690QzY == null || !interfaceC692690QzY.UY0()) {
            O0(true);
        }
        this.r = false;
        this.p.LJI(AIGCSyncEffectRecordState.START_GENERATING);
        this.s = true;
        this.u = str;
        if (sz() && !Intrinsics.areEqual(str, "upload_image")) {
            P0(null);
        }
        if (Intrinsics.areEqual(str, "camera_grab")) {
            C0RHL c0rhlD0 = D0();
            if (c0rhlD0 != null) {
                effectLIZLLL2 = C700060RRh.LIZLLL(c0rhlD0);
            } else {
                effectLIZLLL2 = null;
            }
            if (effectLIZLLL2 != null) {
                effectId2 = effectLIZLLL2.getEffectId();
            } else {
                effectId2 = null;
            }
            String str3 = "0";
            if (effectLIZLLL2 == null || (recId = effectLIZLLL2.getRecId()) == null) {
                recId = "0";
            }
            C700330RSi c700330RSi = this.y;
            if (c700330RSi != null) {
                numValueOf = Integer.valueOf(c700330RSi.LIZIZ);
            } else {
                numValueOf = null;
            }
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (effectLIZLLL2 != null) {
                boolLIZJ = C0RXB.LIZJ(getShortVideoContext(), effectLIZLLL2);
            } else {
                boolLIZJ = null;
            }
            String strT0 = t0();
            String strS0 = s0();
            if (effectLIZLLL2 != null) {
                numValueOf2 = Integer.valueOf(effectLIZLLL2.getProvider());
                strLJIIJ = C418540GMn.LJIIJ(effectLIZLLL2);
                strLJJ = C418540GMn.LJJ(effectLIZLLL2);
            } else {
                numValueOf2 = null;
                strLJIIJ = null;
                strLJJ = null;
            }
            AIGCMobUtils.LJJJI(effectId2, recId, numValueOf, shortVideoContext, boolLIZJ, strT0, strS0, numValueOf2, strLJIIJ, strLJJ);
            if (effectLIZLLL2 != null) {
                effectId3 = effectLIZLLL2.getEffectId();
                String recId2 = effectLIZLLL2.getRecId();
                if (recId2 != null) {
                    str3 = recId2;
                }
            } else {
                effectId3 = null;
            }
            C700330RSi c700330RSi2 = this.y;
            if (c700330RSi2 != null) {
                numValueOf3 = Integer.valueOf(c700330RSi2.LIZIZ);
            } else {
                numValueOf3 = null;
            }
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            if (effectLIZLLL2 != null) {
                boolLIZJ2 = C0RXB.LIZJ(getShortVideoContext(), effectLIZLLL2);
            } else {
                boolLIZJ2 = null;
            }
            String strT02 = t0();
            String strS02 = s0();
            if (effectLIZLLL2 != null) {
                numValueOf4 = Integer.valueOf(effectLIZLLL2.getProvider());
            } else {
                numValueOf4 = null;
            }
            if (effectLIZLLL2 != null) {
                strLJIIJ2 = C418540GMn.LJIIJ(effectLIZLLL2);
                strLJJ2 = C418540GMn.LJJ(effectLIZLLL2);
            } else {
                strLJIIJ2 = null;
                strLJJ2 = null;
            }
            AIGCMobUtils.LJJZZI(effectId3, str3, numValueOf3, shortVideoContext2, boolLIZJ2, strT02, strS02, numValueOf4, "click_screen", strLJIIJ2, strLJJ2, null, false, null);
            this.z = "click_screen";
            getShortVideoContext().getEditReportModel().setUploadMethod("click_screen");
        }
        if (!sz()) {
            C0RHL c0rhlD02 = D0();
            if (c0rhlD02 != null) {
                effectLIZLLL = C700060RRh.LIZLLL(c0rhlD02);
            } else {
                effectLIZLLL = null;
            }
            AIGCMobParams aIGCMobParams = new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L));
            if (effectLIZLLL != null) {
                aigcTypeMobEnumLJIILJJIL = C418540GMn.LJIILJJIL(effectLIZLLL);
            } else {
                aigcTypeMobEnumLJIILJJIL = null;
            }
            AIGCCoreMobParams aIGCCoreMobParams = new AIGCCoreMobParams("", "", null, null, null, null, null, null);
            String str4 = "";
            if (effectLIZLLL == null || (effectId = effectLIZLLL.getEffectId()) == null) {
                effectId = "";
            }
            aIGCCoreMobParams.setStickerId(effectId);
            if (effectLIZLLL != null && (name = effectLIZLLL.getName()) != null) {
                str4 = name;
            }
            aIGCCoreMobParams.setStickerName(str4);
            aIGCCoreMobParams.setAigcType(aigcTypeMobEnumLJIILJJIL);
            if (effectLIZLLL != null) {
                aigcSourceMobEnumLJIILIIL = C418540GMn.LJIILIIL(effectLIZLLL);
            } else {
                aigcSourceMobEnumLJIILIIL = null;
            }
            aIGCCoreMobParams.setAigcSource(aigcSourceMobEnumLJIILIIL);
            if (effectLIZLLL != null) {
                aigcSceneMobEnumLJIIL = C418540GMn.LJIIL(effectLIZLLL);
            } else {
                aigcSceneMobEnumLJIIL = null;
            }
            aIGCCoreMobParams.setAigcScene(aigcSceneMobEnumLJIIL);
            if (effectLIZLLL != null) {
                strLJIJJ = C418540GMn.LJIJJ(effectLIZLLL);
            } else {
                strLJIJJ = null;
            }
            aIGCCoreMobParams.setLokiBizParam(strLJIJJ);
            aIGCMobParams.setCoreMobParams(aIGCCoreMobParams);
            AIGCBusinessMobParams aIGCBusinessMobParams = new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L);
            aIGCBusinessMobParams.setUploadMediaCnt(this.A);
            if (aigcTypeMobEnumLJIILJJIL == AigcTypeMobEnum.AIMusic) {
                aIGCBusinessMobParams.setAigcMediaEnum(AigcMediaEnum.Video);
            }
            aIGCMobParams.setBusinessMobParams(aIGCBusinessMobParams);
            this.B = aIGCMobParams;
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.startReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, AIGCPerfMonitorParamProvidersKt.LIZ(), new ALambdaS893S0100000_9(this, 1116));
        }
    }

    @Override // X.InterfaceC696020RBt
    public final void LJZ(Integer num, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    public final void I0(String str, String str2) {
        IEffectController effectController;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAIGCResetMessage currentSource: ");
        sb.append(this.u);
        sb.append(", recordType: ");
        sb.append(str);
        sb.append("， scene: ");
        sb.append(str2);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObjectPut = new JSONObject().put("status", "AIGCReset");
            if (str == null) {
                str = "";
            }
            JSONObject jSONObjectPut2 = new JSONObject().put("interface", "messageExchange").put("stickerName", "AIGCCreation").put("data", jSONObjectPut.put("record_type", str));
            ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = getCameraApiComponent().l0();
            if (iCaptureSessionProtoServiceL0 != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                effectController.LIZJ(41, 41L, 0L, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendAIGCResetMessage jsonObject: ");
            sb2.append(jSONObjectPut2);
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.rec67", "senaigcres6me", "org/json/JSONException", ProfileManager.VERSION);
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sendAIGCResetMessage exception: ");
            sb3.append(e.getMessage());
            C1G59.LJIILJJIL(aIGCSyncEffect2, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb3));
        }
    }

    public final boolean N0(String str, String str2) {
        IAudioController audioController;
        IEffectController effectController;
        if (!fC(str2)) {
            return false;
        }
        this.s = true;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendStartGenerateMessage recordType: ");
        sb.append(str);
        sb.append("， scene: ");
        sb.append(str2);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObjectPut = new JSONObject().put("interface", "messageExchange").put("stickerName", "AIGCCreation").put("data", new JSONObject().put("status", "AIGCGenerating").put("record_type", str));
            ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = getCameraApiComponent().l0();
            if (iCaptureSessionProtoServiceL0 != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                effectController.LIZJ(41, 41L, 0L, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            ICaptureSessionProtoService iCaptureSessionProtoServiceL02 = getCameraApiComponent().l0();
            if (iCaptureSessionProtoServiceL02 != null && (audioController = iCaptureSessionProtoServiceL02.getAudioController()) != null) {
                audioController.LJFF(C1496380ovx.LIZ("bpea-audio_tools_record_stop_aigc_sync_effect"));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendStartGenerateMessage jsonObject: ");
            sb2.append(jSONObjectPut);
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb2));
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.rec67", "senstgeme", "org/json/JSONException", ProfileManager.VERSION);
            this.q = false;
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sendStartGenerateMessage exception: ");
            sb3.append(e.getMessage());
            C1G59.LJIILJJIL(aIGCSyncEffect2, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb3));
            return false;
        }
    }

    @Override // X.InterfaceC695870RBe
    public final void lg0(String str, String str2) {
        Object value;
        C692300Qyv c692300QyvIsRecording;
        C692300Qyv c692300QyvIsRecording2;
        if (Intrinsics.areEqual(str2, "time used up")) {
            InterfaceC692890Qzs interfaceC692890QzsZ0 = z0();
            if (interfaceC692890QzsZ0 != null && (c692300QyvIsRecording2 = interfaceC692890QzsZ0.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording2.getValue(), Boolean.TRUE)) {
                oO("reached_maximum_limit", str2, false);
            }
        } else {
            oO("generate_failed", str2, false);
            Q0();
        }
        if (Intrinsics.areEqual(str2, "time used up")) {
            this.p.LJI(AIGCSyncEffectRecordState.MAXIMUM_LIMIT);
            Activity activityLJ = C2274291DtI.LJ(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1104c3);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGenerateFailed，isRecording: ");
        InterfaceC692890Qzs interfaceC692890QzsZ02 = z0();
        if (interfaceC692890QzsZ02 != null && (c692300QyvIsRecording = interfaceC692890QzsZ02.isRecording()) != null) {
            value = c692300QyvIsRecording.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", trigger: ");
        sb.append(str);
        sb.append(",  errorMsg: ");
        sb.append(str2);
        sb.append(", currentShootMode: ");
        sb.append(this.f13963t);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
    }

    @Override // X.C0RBX
    public final void Fz0(boolean z, C700330RSi c700330RSi) {
        String effectId;
        String strLJIIJ;
        String strLJJ;
        InterfaceC688630Qt0 interfaceC688630Qt0E0;
        String sdk_extra;
        Effect effectLIZLLL;
        C0RHL c0rhlD0;
        Effect effectLIZLLL2;
        C0RHL c0rhlD02;
        Effect effectLIZLLL3;
        Effect effectLIZLLL4;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        shortVideoContext.LJJLIL(false);
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        shortVideoContext2.LJJLIL(false);
        long j = this.w;
        if (j > 0 && j != shortVideoContext2.b.b) {
            shortVideoContext2.LJJLJ(j);
        }
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        Effect effectLIZLLL5 = null;
        if (!z) {
            effectId = "";
        } else {
            C0RHL c0rhlD03 = D0();
            if (c0rhlD03 != null && (effectLIZLLL4 = C700060RRh.LIZLLL(c0rhlD03)) != null) {
                effectId = effectLIZLLL4.getEffectId();
            } else {
                effectId = null;
            }
        }
        editReportModel.setAigcSyncPropId(effectId);
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (z && (c0rhlD02 = D0()) != null && (effectLIZLLL3 = C700060RRh.LIZLLL(c0rhlD02)) != null) {
            strLJIIJ = C418540GMn.LJIIJ(effectLIZLLL3);
        } else {
            strLJIIJ = null;
        }
        editReportModel2.setAigcType(strLJIIJ);
        EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
        if (z && (c0rhlD0 = D0()) != null && (effectLIZLLL2 = C700060RRh.LIZLLL(c0rhlD0)) != null) {
            strLJJ = C418540GMn.LJJ(effectLIZLLL2);
        } else {
            strLJJ = null;
        }
        editReportModel3.setOriginalPropId(strLJJ);
        shortVideoContext.R4 = z;
        if (z) {
            if (vU0()) {
                getCameraApiComponent().l0().getMediaController().LJJIJIIJI(0L);
            }
            C0RHL c0rhlD04 = D0();
            if (c0rhlD04 != null && (effectLIZLLL = C700060RRh.LIZLLL(c0rhlD04)) != null) {
                sdk_extra = effectLIZLLL.getSdk_extra();
            } else {
                sdk_extra = null;
            }
            this.v = C699860RQn.LJ(0, sdk_extra, "AIGCTransitionDuration") * 1000;
            fC("use sticker");
            if (!sz()) {
                P0(null);
            }
        } else {
            long j2 = this.w;
            if (j2 > 0) {
                shortVideoContext.LJJLJ(j2);
            }
            shortVideoContext.getEditReportModel().setEnterEditMethod("");
            shortVideoContext.S4 = null;
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel effect, maxDuration: ");
            sb.append(this.w);
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
            P0(null);
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onChosenEffect, useSticker:");
        sb2.append(z);
        C1G59.LJIILJJIL(aIGCSyncEffect2, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb2));
        this.s = false;
        this.r = false;
        this.p.LJI(AIGCSyncEffectRecordState.DEFAULT);
        if (z) {
            C0RHL c0rhlD05 = D0();
            if (c0rhlD05 != null) {
                effectLIZLLL5 = C700060RRh.LIZLLL(c0rhlD05);
            }
            if (C0RQX.LJII(effectLIZLLL5) && (interfaceC688630Qt0E0 = E0()) != null) {
                interfaceC688630Qt0E0.rg1();
            }
        }
        this.y = c700330RSi;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    @Override // X.InterfaceC695870RBe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wF(java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.RecordAIGCSyncEffectComponent.wF(java.lang.String, java.lang.String):void");
    }

    public RecordAIGCSyncEffectComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.voj;
        this.d = lifecycleOwner;
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC692890Qzs.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0RHL.class);
        this.f13962m = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC692690QzY.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC690230Qva.class);
        C694510R5y<AIGCSyncEffectRecordState> c694510R5y = new C694510R5y<>();
        this.p = c694510R5y;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1173));
        this.B = new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L));
        this.C = c694510R5y;
        C680170QfM.LIZIZ(diContainer, InterfaceC686230Qp8.class);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1172));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1174));
    }

    @Override // X.C0RBX
    public final boolean HX0(String type, String scene, boolean z) {
        boolean zAreEqual;
        C694510R5y c694510R5yU7;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!vU0()) {
            return false;
        }
        C0RHL c0rhlD0 = D0();
        if (c0rhlD0 != null && (c694510R5yU7 = c0rhlD0.U7()) != null) {
            zAreEqual = Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && TextUtils.equals(scene, "record_button_photo")) {
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyAIGCSyncEffectMode scene: ");
            sb.append(scene);
            sb.append(", type: ");
            sb.append(type);
            sb.append(", panel record not apply");
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
            return false;
        }
        if (!OW() && !this.q) {
            this.f13963t = type;
            if (N0(type, scene)) {
                ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("applyAIGCSyncEffectMode scene: ");
                sb2.append(scene);
                sb2.append(", type: ");
                sb2.append(type);
                sb2.append(", apply");
                C1G59.LJIILJJIL(aIGCSyncEffect2, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb2));
                return true;
            }
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect3 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("applyAIGCSyncEffectMode scene: ");
            sb3.append(scene);
            sb3.append(", type: ");
            sb3.append(type);
            sb3.append(", not apply");
            C1G59.LJIILJJIL(aIGCSyncEffect3, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb3));
            return false;
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect4 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("applyAIGCSyncEffectMode scene: ");
        sb4.append(scene);
        sb4.append(", type: ");
        sb4.append(type);
        sb4.append(", has apply");
        C1G59.LJIILJJIL(aIGCSyncEffect4, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb4));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e3  */
    @Override // X.C0RBX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vm(java.lang.String r20, java.util.List r21, boolean r22) {
        /*
            r19 = this;
            r2 = r19
            X.0RHL r1 = r2.D0()
            r0 = 0
            if (r1 == 0) goto L69
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = X.C700060RRh.LIZLLL(r1)
            if (r1 == 0) goto L69
            boolean r1 = X.C418540GMn.LIZLLL(r1)
            r3 = 1
            if (r1 != r3) goto L69
        L16:
            r15 = 0
            r1 = r21
            if (r3 == 0) goto L70
            if (r22 != 0) goto L70
            if (r1 == 0) goto L6b
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            int r4 = kotlin.collections.MapsKt.mapCapacity(r3)
            r3 = 16
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r3)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>(r3)
            java.util.Iterator r8 = r1.iterator()
        L38:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L6c
            java.lang.Object r6 = r8.next()
            com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData r6 = (com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData) r6
            kotlin.Pair r5 = new kotlin.Pair
            android.app.Activity r4 = X.C2274291DtI.LJ(r2)
            java.lang.String r3 = r6.LIZ
            android.net.Uri r3 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJII(r3)
            java.lang.String r4 = X.C453100Hiz.LIZ(r4, r3)
            int r3 = r6.LIZJ
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.<init>(r4, r3)
            java.lang.Object r4 = r5.getFirst()
            java.lang.Object r3 = r5.getSecond()
            r7.put(r4, r3)
            goto L38
        L69:
            r3 = 0
            goto L16
        L6b:
            r7 = r15
        L6c:
            r2.P0(r7)
            goto L73
        L70:
            r2.P0(r15)
        L73:
            X.0RHL r3 = r2.D0()
            if (r3 == 0) goto Le7
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = X.C700060RRh.LIZLLL(r3)
        L7d:
            if (r4 == 0) goto Le5
            java.lang.String r5 = r4.getEffectId()
            java.lang.String r6 = r4.getRecId()
            if (r6 != 0) goto L8b
        L89:
            java.lang.String r6 = "0"
        L8b:
            X.0RSi r3 = r2.y
            if (r3 == 0) goto Le3
            int r3 = r3.LIZIZ
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
        L95:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r8 = r2.getShortVideoContext()
            if (r4 == 0) goto Le1
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r3 = r2.getShortVideoContext()
            java.lang.Boolean r9 = X.C0RXB.LIZJ(r3, r4)
        La3:
            java.lang.String r10 = r2.t0()
            java.lang.String r11 = r2.s0()
            if (r4 == 0) goto Lde
            int r3 = r4.getProvider()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.String r14 = X.C418540GMn.LJIIJ(r4)
            java.lang.String r15 = X.C418540GMn.LJJ(r4)
        Lbd:
            r16 = 0
            r13 = r20
            r18 = r16
            r17 = r0
            com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils.LJJZZI(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r2.z = r13
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r3 = r2.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r3 = r3.getEditReportModel()
            r3.setUploadMethod(r13)
            if (r1 == 0) goto Ldb
            int r0 = r1.size()
        Ldb:
            r2.A = r0
            return
        Lde:
            r12 = r15
            r14 = r15
            goto Lbd
        Le1:
            r9 = r15
            goto La3
        Le3:
            r7 = r15
            goto L95
        Le5:
            r5 = r15
            goto L89
        Le7:
            r4 = r15
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.RecordAIGCSyncEffectComponent.vm(java.lang.String, java.util.List, boolean):void");
    }

    @Override // X.C0RBX
    public final void oO(String scene, String str, boolean z) {
        Object value;
        InterfaceC687510QrC interfaceC687510QrCB0;
        Creation creation;
        boolean z2;
        int i;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        InterfaceC690800QwV interfaceC690800QwV;
        C692300Qyv c692300QyvIsRecording;
        Effect effectLIZLLL;
        C692300Qyv c692300QyvIsRecording2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancelGenerate，isRecording: ");
        InterfaceC692890Qzs interfaceC692890QzsZ0 = z0();
        if (interfaceC692890QzsZ0 != null && (c692300QyvIsRecording2 = interfaceC692890QzsZ0.isRecording()) != null) {
            value = c692300QyvIsRecording2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", scene: ");
        sb.append(scene);
        sb.append(",  errorMsg: ");
        sb.append(str);
        sb.append(", currentShootMode: ");
        sb.append(this.f13963t);
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        this.p.LJI(AIGCSyncEffectRecordState.CANCEL);
        O0(false);
        if (!Intrinsics.areEqual(str, "time used up")) {
            I0(this.f13963t, scene);
        }
        getShortVideoContext().S4 = null;
        this.r = true;
        this.s = false;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        shortVideoContext.LJJLIL(false);
        long j = this.w;
        if (j > 0 && j != shortVideoContext.b.b) {
            shortVideoContext.LJJLJ(j);
        }
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RHL c0rhl = (C0RHL) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
        if (TextUtils.equals(this.u, "upload_image")) {
            if (c0rhl != null) {
                effectLIZLLL = C700060RRh.LIZLLL(c0rhl);
            } else {
                effectLIZLLL = null;
            }
            if (!C0RQX.LJIL(effectLIZLLL) && c0rhl != null) {
                c0rhl.M9();
            }
        }
        getCameraApiComponent().gR(new C704130Rcu(true, false, false));
        if (this.a.LIZLLL(InterfaceC683730Ql6.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC683730Ql6.class, new ALambdaS370S0000000_16(19));
        }
        if (this.a.LIZLLL(C0RBV.class)) {
            whenReadyOrThrowInternal(this.a, C0RBV.class, new ALambdaS370S0000000_16(20));
        }
        whenReady(this, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(528));
        whenReady(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(529));
        InterfaceC690730QwO interfaceC690730QwOA0 = A0();
        if (interfaceC690730QwOA0 != null) {
            interfaceC690730QwOA0.eD(false);
        }
        InterfaceC692890Qzs interfaceC692890QzsZ02 = z0();
        if (interfaceC692890QzsZ02 != null && (c692300QyvIsRecording = interfaceC692890QzsZ02.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.FALSE) && !z) {
            this.p.LJI(AIGCSyncEffectRecordState.DEFAULT);
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", "clearRecordData, isRecording: false return ");
        } else {
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", "setPhotoTabRecordMode");
            InterfaceC689590QuY interfaceC689590QuYX0 = x0();
            if (((interfaceC689590QuYX0 != null && interfaceC689590QuYX0.l11()) || ((interfaceC687510QrCB0 = B0()) != null && interfaceC687510QrCB0.pY())) && ((creation = getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getForceSetPhotoRecordMode(), Boolean.TRUE))) {
                if (getShortVideoContext().x2 == 2) {
                    z2 = true;
                    i = 1000;
                } else {
                    z2 = false;
                    i = 1001;
                }
                InterfaceC690730QwO interfaceC690730QwOA02 = A0();
                if (interfaceC690730QwOA02 != null) {
                    interfaceC690730QwOA02.Ve(z2);
                    Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII2).B41(RecordSettingLogicComponent.class);
                    if (C686960QqJ.LIZ(getShortVideoContext()) && recordSettingLogicComponent != null) {
                        recordSettingLogicComponent.A0(new ALambdaS44S0210000_16(interfaceC690730QwOA02, this, z2, 23));
                    } else {
                        interfaceC690730QwOA02.R7(i, z2);
                    }
                    C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", "setPhotoTabRecordMode, setRecordMode");
                }
            }
            InterfaceC692890Qzs interfaceC692890QzsZ03 = z0();
            if (interfaceC692890QzsZ03 != null) {
                C0R50 c0r50 = new C0R50("aigc effect record reset status");
                c0r50.LIZ = 9;
                c0r50.LJII = false;
                interfaceC692890QzsZ03.a81(c0r50);
                C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", "clearRecordData, isRecording");
                interfaceC692890QzsZ03.isRecording().observe(this.d, new AObjectS350S0200000_16(interfaceC692890QzsZ03, this, 65));
            }
            C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", "clearRecordData, isRecording: true  trigger stop ");
        }
        InterfaceC690730QwO interfaceC690730QwOA03 = A0();
        if (interfaceC690730QwOA03 != null) {
            interfaceC690730QwOA03.Lg();
            interfaceC690730QwOA03.Bh(false);
            interfaceC690730QwOA03.j6(4);
            interfaceC690730QwOA03.gk(true);
            interfaceC690730QwOA03.Tv0(true);
            this.q = false;
        }
        if (!sz()) {
            if (!Intrinsics.areEqual(scene, "reached_maximum_limit") && !Intrinsics.areEqual(scene, "generate_failed")) {
                AIGCBusinessMobParams businessMobParams = this.B.getBusinessMobParams();
                businessMobParams.setStatus(-2);
                businessMobParams.setExitMethod(AigcClickType.EXIT);
            } else {
                this.B.getBusinessMobParams().setStatus(1);
            }
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
        }
        if (RecordCameraFlowRefactor.LIZJ() && (interfaceC690800QwV = (InterfaceC690800QwV) findReadyComponent(this, InterfaceC690800QwV.class)) != null) {
            interfaceC690800QwV.JN(C0R4U.LIZ);
        }
    }
}
