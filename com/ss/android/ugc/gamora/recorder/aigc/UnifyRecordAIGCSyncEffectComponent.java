package com.ss.android.ugc.gamora.recorder.aigc;

import O.O;
import X.AbstractC2274651Dts;
import X.C0GGY;
import X.C0GOG;
import X.C0GYT;
import X.C0R0O;
import X.C0R0T;
import X.C0R4U;
import X.C0R50;
import X.C0R56;
import X.C0RBX;
import X.C0RQX;
import X.C1022980ccP;
import X.C1382280lxv;
import X.C1496380ovx;
import X.C1765120vvP;
import X.C1898770zOy;
import X.C1G59;
import X.C1IH3;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416920GGh;
import X.C417680GJf;
import X.C418330GLs;
import X.C418540GMn;
import X.C433450GsO;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686960QqJ;
import X.C692300Qyv;
import X.C693770R3c;
import X.C694510R5y;
import X.C695860RBd;
import X.C697520RHn;
import X.C699860RQn;
import X.C700330RSi;
import X.C700680RTr;
import X.C701330RWe;
import X.C704130Rcu;
import X.C705360Ret;
import X.C705560RfD;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688810QtI;
import X.InterfaceC688860QtN;
import X.InterfaceC689590QuY;
import X.InterfaceC690230Qva;
import X.InterfaceC690730QwO;
import X.InterfaceC690800QwV;
import X.InterfaceC690900Qwf;
import X.InterfaceC691920QyJ;
import X.InterfaceC692690QzY;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import Y.AObserverS387S0200000_16;
import Y.ARunnableS352S0100000_16;
import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.property.AigcEnableEffectInheritance;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.SingleCreationLazyMaskView;
import com.ss.android.ugc.aweme.property.ToolsAigcEffectMessageMaxLength;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnableRecordAIGCEffectNativeLoading;
import com.ss.android.ugc.aweme.setting.EnableRecordAIGCEffectPauseMusic;
import com.ss.android.ugc.aweme.setting.EnableRecordAIGCEffectRemoveBeauty;
import com.ss.android.ugc.aweme.setting.RecordAIGCEffectSpeedRecordConfig;
import com.ss.android.ugc.aweme.setting.SpeedRecordConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class UnifyRecordAIGCSyncEffectComponent extends LogicComponent<C0R0O> implements C0R0O, InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] U;
    public String A;
    public long B;
    public long C;
    public final C694510R5y<UnifyAIGCSyncEffectState> D;
    public final C694510R5y E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public C700330RSi I;

    /* renamed from: J, reason: collision with root package name */
    public AIGCMobParams f13966J;
    public C417680GJf K;
    public long L;
    public long M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public long f13967O;
    public int P;
    public int Q;
    public volatile boolean R;
    public String S;
    public String T;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final LifecycleOwner d;
    public final UnifyRecordAIGCSyncEffectComponent e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13968m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public long q;
    public final Lazy r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13969t;
    public volatile boolean u;
    public volatile boolean v;
    public C700680RTr w;
    public boolean x;
    public String y;
    public Integer z;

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
        this.u = false;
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
    public final boolean sz() {
        return false;
    }

    @Override // X.C0RBX
    public final void xS0() {
        this.v = false;
    }

    @Override // X.C0R0O
    public final C694510R5y P2() {
        return this.E;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC692890Qzs A0() {
        return (InterfaceC692890Qzs) this.h.getValue(this, U[2]);
    }

    public final InterfaceC690730QwO B0() {
        return (InterfaceC690730QwO) this.i.getValue(this, U[3]);
    }

    public final InterfaceC687510QrC D0() {
        return (InterfaceC687510QrC) this.k.getValue(this, U[5]);
    }

    public final InterfaceC688630Qt0 E0() {
        return (InterfaceC688630Qt0) this.l.getValue(this, U[6]);
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.g.getValue(this, U[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f.getValue(this, U[0]);
    }

    public final C0GYT x0() {
        return (C0GYT) this.p.getValue(this, U[10]);
    }

    public final C433450GsO z0() {
        return (C433450GsO) this.F.getValue();
    }

    @Override // X.C0RBX
    public final boolean JG0() {
        Effect currentEffect;
        if (this.v && vU0()) {
            InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
            if (interfaceC688630Qt0E0 != null) {
                currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (!C0RQX.LJIL(currentEffect)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean Ns() {
        if (vU0() && this.E.LIZLLL() == UnifyAIGCSyncEffectState.AIGC_START) {
            return true;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean OW() {
        if (vU0() && this.E.LIZLLL() != UnifyAIGCSyncEffectState.DEFAULT && this.E.LIZLLL() != UnifyAIGCSyncEffectState.AIGC_CANCEL) {
            return true;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean vL() {
        Effect currentEffect;
        if (vU0()) {
            InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
            if (interfaceC688630Qt0E0 != null) {
                currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (C0RQX.LJJJIL(currentEffect)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0() {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null && (currentEffect = interfaceC688630Qt0E0.getCurrentEffect()) != null && !TextUtils.isEmpty(currentEffect.getSdkExtra()) && C699860RQn.LJIILJJIL(currentEffect.getSdkExtra(), "time_consuming_generate_prop_need_reload")) {
            ((Handler) this.G.getValue()).postDelayed(new Runnable() { // from class: X.0RBS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Effect currentEffect2;
                    InterfaceC688630Qt0 interfaceC688630Qt0E02;
                    C0RBT c0rbtDe;
                    try {
                        InterfaceC688630Qt0 interfaceC688630Qt0E03 = this.a.E0();
                        if (interfaceC688630Qt0E03 != null && (currentEffect2 = interfaceC688630Qt0E03.getCurrentEffect()) != null && (interfaceC688630Qt0E02 = this.a.E0()) != null && (c0rbtDe = interfaceC688630Qt0E02.De()) != null) {
                            c0rbtDe.LIZJ(currentEffect2, true);
                        }
                        this.a.N0("tryReloadEffect submitEffectRequest");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent$tryReloadEffect$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        this.a.N0(O.C("tryReloadEffect failed: ", e.getMessage()));
                    }
                }
            }, 300L);
        }
    }

    @Override // X.C0RBX
    public final void onRecordStart() {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null) {
            currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (C0RQX.LJJIII(currentEffect) && F0()) {
            N0("onRecordStart currentShootMode = video");
            this.A = UGCMonitor.TYPE_VIDEO;
        }
    }

    public final String t0() {
        String second;
        C700330RSi c700330RSi = this.I;
        if (c700330RSi == null || (second = ((C697520RHn) this.H.getValue()).LJJIIJ(c700330RSi, u0()).getSecond()) == null) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel != null) {
                return editReportModel.getPropTabType();
            }
            return null;
        }
        return second;
    }

    public final String u0() {
        String strLJIJ = ((C697520RHn) this.H.getValue()).LJIJ(this.I);
        if (strLJIJ.length() <= 0 && 0 == 0) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel == null) {
                return null;
            }
            return editReportModel.getPropSelectedFrom();
        }
        return strLJIJ;
    }

    public final boolean F0() {
        C680160QfL c680160QfL = this.j;
        KProperty<?>[] kPropertyArr = U;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC689590QuY != null && interfaceC689590QuY.bu()) {
            return true;
        }
        InterfaceC689590QuY interfaceC689590QuY2 = (InterfaceC689590QuY) this.j.getValue(this, kPropertyArr[4]);
        if (interfaceC689590QuY2 != null && interfaceC689590QuY2.l11()) {
            return true;
        }
        InterfaceC687510QrC interfaceC687510QrCD0 = D0();
        if (interfaceC687510QrCD0 != null && interfaceC687510QrCD0.y40()) {
            return true;
        }
        InterfaceC687510QrC interfaceC687510QrCD02 = D0();
        if (interfaceC687510QrCD02 != null && interfaceC687510QrCD02.pY()) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onAppDestroy() {
        Lifecycle lifecycle;
        this.A = null;
        this.z = null;
        this.y = null;
        getShortVideoContext().getEditReportModel().setEnterEditMethod("");
        this.u = false;
        this.B = 0L;
        this.D.LJI(UnifyAIGCSyncEffectState.DEFAULT);
        getShortVideoContext().LJJLIL(false);
        Lazy lazy = AIGCTaskProcessor.LIZ;
        AIGCTaskProcessor.LIZJ();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.LJIILIIL(null, LifecycleOwner.class);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    public final void s0() {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null && (currentEffect = interfaceC688630Qt0E0.getCurrentEffect()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(getShortVideoContext().F, DraftResourceType.ROOT));
            sb.append(currentEffect.getEffectId());
            sb.append("/effect_cache/");
            String strRelease = StringBuilderCache.release(sb);
            File fileLIZ = C1898770zOy.LIZ(strRelease, false);
            if (!fileLIZ.exists()) {
                fileLIZ.mkdirs();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createEffectCachePath operateGlobalAllowedPaths add path=");
            sb2.append(strRelease);
            N0(StringBuilderCache.release(sb2));
            getCameraApiComponent().l0().getEffectController().setRenderCacheString(currentEffect.getUnzipPath(), strRelease);
            VEUtils.setGlobalAllowedPaths(new String[]{strRelease});
        }
    }

    @Override // X.C0RBX
    public final boolean vU0() {
        Effect currentEffect;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null) {
            currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (!C0RQX.LJJJ(currentEffect)) {
            return false;
        }
        Creation creation = getShortVideoContext().U6;
        if (((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getAIGCEnableShootMode(), Boolean.TRUE)) && !F0()) || C701330RWe.LJJJJI(getShortVideoContext()) || C693770R3c.LIZ(getShortVideoContext()) || C701330RWe.LJJIJIIJI(getShortVideoContext()) || getShortVideoContext().LJJIIJ() || getShortVideoContext().LJLLLL() || getShortVideoContext().LJJIZ()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "recordBottomRootApi", "getRecordBottomRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "recordPageUIApi", "getRecordPageUIApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(UnifyRecordAIGCSyncEffectComponent.class, "recordAIGCLoadingApi", "getRecordAIGCLoadingApi()Lcom/ss/android/ugc/gamora/recorder/aigc/RecordAIGCLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        U = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:3:0x0002, B:5:0x0020, B:7:0x0028, B:9:0x002c, B:11:0x0032, B:13:0x0038, B:15:0x003e, B:18:0x0044, B:23:0x005f, B:31:0x0074, B:34:0x0085, B:36:0x008b, B:38:0x0093, B:39:0x009a, B:33:0x0080, B:32:0x007a, B:17:0x0042, B:19:0x0049, B:21:0x0059), top: B:44:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0() {
        /*
            r6 = this;
            java.lang.String r1 = "record"
            X.0QrG r0 = r6.getCameraApiComponent()     // Catch: java.lang.Throwable -> Lac
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r0.l0()     // Catch: java.lang.Throwable -> Lac
            com.ss.android.ugc.asve.recorder.effect.IEffectController r3 = r0.getEffectController()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r2 = "aigc_context"
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lac
            r4.<init>()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "scene"
            r4.put(r0, r1)     // Catch: java.lang.Throwable -> Lac
            boolean r0 = com.ss.android.ugc.aweme.property.SingleCreationLazyMaskView.LIZ()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L49
            X.0QrG r1 = r6.getCameraApiComponent()     // Catch: java.lang.Throwable -> Lac
            boolean r0 = r1 instanceof X.InterfaceC690560Qw7     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L42
            X.0Qw7 r1 = (X.InterfaceC690560Qw7) r1     // Catch: java.lang.Throwable -> Lac
            if (r1 == 0) goto L42
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService r0 = r1.l0()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L42
            X.0RSj r0 = r0.getSession()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L42
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext r0 = r0.getSessionContext()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L42
            com.bytedance.creativex.camerakit.camera.session.PreviewRatio r0 = r0.LJ     // Catch: java.lang.Throwable -> Lac
            if (r0 != 0) goto L44
        L42:
            com.bytedance.creativex.camerakit.camera.session.PreviewRatio r0 = com.bytedance.creativex.camerakit.camera.session.PreviewRatio.RATIO_9_TO_16     // Catch: java.lang.Throwable -> Lac
        L44:
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = X.C0RA3.LIZ(r0)     // Catch: java.lang.Throwable -> Lac
            goto L5d
        L49:
            X.0QfL r5 = r6.o     // Catch: java.lang.Throwable -> Lac
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent.U     // Catch: java.lang.Throwable -> Lac
            r0 = 9
            r0 = r1[r0]     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r0 = r5.getValue(r6, r0)     // Catch: java.lang.Throwable -> Lac
            com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent r0 = (com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent) r0     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = r0.M40()     // Catch: java.lang.Throwable -> Lac
        L5d:
            if (r0 == 0) goto L68
            int[] r1 = X.C685030QnC.LIZ     // Catch: java.lang.Throwable -> Lac
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> Lac
            r5 = r1[r0]     // Catch: java.lang.Throwable -> Lac
            goto L69
        L68:
            r5 = -1
        L69:
            r0 = 1
            java.lang.String r1 = "capture_ratio"
            if (r5 == r0) goto L7a
            r0 = 2
            if (r5 == r0) goto L80
            r0 = 3
            if (r5 != r0) goto L85
            java.lang.String r0 = "1_1"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lac
            goto L85
        L7a:
            java.lang.String r0 = "9_16"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lac
            goto L85
        L80:
            java.lang.String r0 = "3_4"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lac
        L85:
            boolean r0 = com.ss.android.ugc.aweme.property.AigcEnableEffectInheritance.LIZ()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L9a
            java.lang.String r0 = r6.T     // Catch: java.lang.Throwable -> Lac
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 != 0) goto L9a
            java.lang.String r1 = "effect_extra"
            java.lang.String r0 = r6.T     // Catch: java.lang.Throwable -> Lac
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lac
        L9a:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lac
            r3.setRenderCacheString(r2, r1)     // Catch: java.lang.Throwable -> Lac
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lac
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lac
            return
        Lac:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent"
            java.lang.String r2 = "serencajfosce"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent.V0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onAppPause() {
        Object value;
        C692300Qyv c692300QyvIsRecording;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState = (UnifyAIGCSyncEffectState) this.E.LIZLLL();
        if (unifyAIGCSyncEffectState == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppPause: currentRecordState = ");
        sb.append(unifyAIGCSyncEffectState);
        sb.append(", isRecording = ");
        InterfaceC692890Qzs interfaceC692890QzsA0 = A0();
        Effect currentEffect = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        if (interfaceC692890QzsA0 != null && (c692300QyvIsRecording = interfaceC692890QzsA0.isRecording()) != null) {
            value = c692300QyvIsRecording.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        N0(StringBuilderCache.release(sb));
        if (vU0() && unifyAIGCSyncEffectState.compareTo(UnifyAIGCSyncEffectState.DEFAULT) > 0 && unifyAIGCSyncEffectState.compareTo(UnifyAIGCSyncEffectState.AIGC_CANCEL) < 0 && OW()) {
            O0(false);
            oO("on_app_background", "", false);
            AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_EXIT;
            AigcClickType aigcClickType = AigcClickType.ON_BACKGROUND_EXIT;
            U0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) (objArr8 == true ? 1 : 0), aIGCLoadingEnum, (String) (objArr7 == true ? 1 : 0), (String) (objArr6 == true ? 1 : 0), (String) (objArr5 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (objArr4 == true ? 1 : 0), aigcClickType, (AICreationTaskInfo) (objArr3 == true ? 1 : 0), (Function0) (objArr2 == true ? 1 : 0), (C416920GGh) (objArr == true ? 1 : 0), 1981));
            String value2 = aigcClickType.getValue();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.M;
            ShortVideoContext shortVideoContext = getShortVideoContext();
            InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
            if (interfaceC688630Qt0E0 != null) {
                currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
            }
            C0GOG.LIZIZ(value2, jCurrentTimeMillis, shortVideoContext, currentEffect, this.z, 32);
        }
    }

    public final void I0() {
        C694510R5y c694510R5yVc1;
        C694510R5y c694510R5yLU;
        C692300Qyv c692300QyvD11;
        String str;
        HashMap<String, String> extraMap;
        if (this.R) {
            return;
        }
        this.R = true;
        if (!this.b.isAdded(z0())) {
            C1382280lxv.LIZ(this.b, this.c, z0(), "UnifyRecordAIGCSyncEffectComponent");
        }
        if (AigcEnableEffectInheritance.LIZ()) {
            RecordPresetResource recordPresetResource = getShortVideoContext().L1;
            if (recordPresetResource != null && (extraMap = recordPresetResource.getExtraMap()) != null) {
                str = extraMap.get("effect_extra");
            } else {
                str = null;
            }
            this.T = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effectExtraFromReuse: ");
            sb.append(this.T);
            N0(StringBuilderCache.release(sb));
        }
        fC("on create");
        V0();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(this, 541));
        if (SingleCreationLazyMaskView.LIZ()) {
            if (this.a.LIZLLL(RecordRatioApiComponent.class)) {
                whenReadyOrThrowInternal(this.a, RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 1218));
            }
        } else {
            RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) this.o.getValue(this, U[9]);
            if (recordRatioApiComponent != null && (c694510R5yVc1 = recordRatioApiComponent.Vc1()) != null) {
                c694510R5yVc1.observe(this.d, new AObjectS286S0100000_16(this, 602));
            }
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1219));
        }
        if (this.a.LIZLLL(C0GYT.class)) {
            whenReadyOrThrowInternal(this.a, C0GYT.class, new ALambdaS893S0100000_9(this, 1117));
        }
        InterfaceC687510QrC interfaceC687510QrCD0 = D0();
        if (interfaceC687510QrCD0 != null && (c692300QyvD11 = interfaceC687510QrCD0.D11()) != null) {
            c692300QyvD11.observe(this.d, new AObjectS286S0100000_16(this, 607));
        }
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.n.getValue(this, U[8]);
        if (interfaceC684500QmL != null && (c694510R5yLU = interfaceC684500QmL.LU()) != null) {
            c694510R5yLU.observe(this.d, new AObjectS286S0100000_16(this, 608));
        }
        this.E.observe(this.d, new AObjectS286S0100000_16(this, 609));
    }

    @Override // X.C0RBX
    public final void XT0(C700680RTr c700680RTr) {
        this.w = c700680RTr;
    }

    public final void N0(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "UnifyRecordAIGCSyncEffectComponent", str);
    }

    @Override // X.C0RBX
    public final C0RBX YL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // X.C0RBX
    public final void nH(boolean z) {
        this.u = z;
        if (z) {
            this.v = false;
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
    public final boolean Pn(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needInterceptRecord scene: ");
        sb.append(str);
        N0(StringBuilderCache.release(sb));
        return false;
    }

    public final void U0(C418330GLs c418330GLs) {
        C0GYT c0gytX0;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        if (this.x && (c0gytX0 = x0()) != null && (c694510R5yLLLLJI = c0gytX0.LLLLJI()) != null) {
            c694510R5yLLLLJI.LJI(c418330GLs);
        }
    }

    @Override // X.C0RBX
    public final void VG0(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!TextUtils.equals(scene, "prop_panel")) {
            InterfaceC690730QwO interfaceC690730QwOB0 = B0();
            if (interfaceC690730QwOB0 != null) {
                interfaceC690730QwOB0.gk(false);
            }
            InterfaceC690730QwO interfaceC690730QwOB02 = B0();
            if (interfaceC690730QwOB02 != null) {
                interfaceC690730QwOB02.Tv0(false);
            }
        }
    }

    @Override // X.C0RBX
    public final void uZ(Function0 animateImageToPreview) {
        Intrinsics.checkNotNullParameter(animateImageToPreview, "animateImageToPreview");
        getCameraApiComponent().l0().getCameraController().getOpenGLCreate().observe(this.d, new AObserverS387S0200000_16(this, animateImageToPreview, 1));
    }

    public final void W0(boolean z) {
        C694510R5y c694510R5yLIZLLL;
        if (!this.x) {
            C0GYT c0gyt = (C0GYT) findReadyComponent(this, C0GYT.class);
            if (c0gyt != null && (c694510R5yLIZLLL = c0gyt.LIZLLL()) != null && Intrinsics.areEqual(c694510R5yLIZLLL.LIZLLL(), Boolean.TRUE)) {
                return;
            }
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            if (!abstractC2274651Dts.isAdded(z0())) {
                C1382280lxv.LIZ(abstractC2274651Dts, this.c, z0(), "UnifyRecordAIGCSyncEffectComponent");
            }
            if (z) {
                if (abstractC2274651Dts.isShowing(z0())) {
                    return;
                }
                abstractC2274651Dts.show(z0());
            } else {
                if (!abstractC2274651Dts.isShowing(z0())) {
                    return;
                }
                abstractC2274651Dts.hide(z0());
            }
        }
    }

    @Override // X.C0RBX
    public final boolean p10(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needInterceptAgainRecord scene: ");
        sb.append(str);
        N0(StringBuilderCache.release(sb));
        if (this.u && vU0()) {
            if (TextUtils.equals(str, "count down") && OW()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("needInterceptRecord true, scene: ");
                sb2.append(str);
                N0(StringBuilderCache.release(sb2));
                return true;
            }
            if (TextUtils.equals(str, "sticker panel")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("needInterceptRecord true, scene: ");
                sb3.append(str);
                N0(StringBuilderCache.release(sb3));
                return true;
            }
            Activity activityLJ = C2274291DtI.LJ(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = activityLJ.getString(R.string.__res_0x7f110454);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC696020RBt
    public final void LLZ(JSONObject jsonObject) {
        C692300Qyv c692300QyvIsRecording;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String strOptString = jsonObject.optString("state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAIGCEnd, trigger: ");
        sb.append(this.S);
        sb.append(", state: ");
        sb.append(strOptString);
        sb.append(", currentShootMode: ");
        sb.append(this.A);
        N0(StringBuilderCache.release(sb));
        W0(false);
        if (Intrinsics.areEqual(strOptString, "success")) {
            InterfaceC692890Qzs interfaceC692890QzsA0 = A0();
            if (interfaceC692890QzsA0 != null && (c692300QyvIsRecording = interfaceC692890QzsA0.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAIGCEnd stopRecord, trigger: ");
                sb2.append(this.S);
                sb2.append(", currentShootMode: ");
                sb2.append(this.A);
                N0(StringBuilderCache.release(sb2));
                InterfaceC692890Qzs interfaceC692890QzsA02 = A0();
                if (interfaceC692890QzsA02 != null) {
                    C0R50 c0r50 = new C0R50("aigc effect record stop record");
                    c0r50.LIZ = 10;
                    interfaceC692890QzsA02.a81(c0r50);
                }
                getShortVideoContext().R4 = true;
            }
            U0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_GENERATE, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), AigcClickType.NEXT, (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 1981));
            this.D.LJI(UnifyAIGCSyncEffectState.AIGC_SUCCESS);
            return;
        }
        if (this.x) {
            U0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, this.y, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), UnifyAIGCEditLoadingRetryState.REUPLOAD, (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2009));
        } else {
            oO("generate_failed", "", false);
            X0();
        }
        this.D.LJI(UnifyAIGCSyncEffectState.AIGC_FAILED);
    }

    public final void O0(boolean z) {
        Boolean boolValueOf;
        InterfaceC687510QrC interfaceC687510QrCD0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recoverCameraPreview, isMockFrameMode: ");
        sb.append(this.s);
        sb.append(", needOpenCapture: ");
        sb.append(z);
        sb.append(", isUseCamera: ");
        InterfaceC687510QrC interfaceC687510QrCD02 = D0();
        if (interfaceC687510QrCD02 != null) {
            boolValueOf = Boolean.valueOf(interfaceC687510QrCD02.lD0());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        N0(StringBuilderCache.release(sb));
        if (this.s && this.x) {
            ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = getCameraApiComponent().l0();
            C705560RfD c705560RfD = (C705560RfD) this.f13969t.getValue();
            c705560RfD.getClass();
            C1765120vvP.LJI("VEMockFixedFrameCapture", "AIEffect: stop mock capture");
            c705560RfD.b = false;
            TransmitHandler transmitHandler = c705560RfD.l;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, new ARunnableS352S0100000_16(c705560RfD, 25));
                c705560RfD.l = null;
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c705560RfD.k;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
                c705560RfD.k = null;
            }
            if (z && (interfaceC687510QrCD0 = D0()) != null && interfaceC687510QrCD0.lD0()) {
                iCaptureSessionProtoServiceL0.getCameraController().LLJJI().open();
            }
            iCaptureSessionProtoServiceL0.getCameraController().LLJJIII(iCaptureSessionProtoServiceL0.getCameraController().LLJJI());
            this.s = false;
        }
    }

    @Override // X.C0RBX
    public final boolean fC(String scene) {
        Effect currentEffect;
        boolean zLJIIZILJ;
        String str;
        Effect currentEffect2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        String labels = null;
        if (interfaceC688630Qt0E0 != null) {
            currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        boolean z = false;
        if (currentEffect != null && !TextUtils.isEmpty(currentEffect.getLabels())) {
            zLJIIZILJ = C699860RQn.LJIIZILJ(currentEffect.getLabels(), "5487");
        } else {
            zLJIIZILJ = false;
        }
        if (EnableRecordAIGCEffectNativeLoading.INSTANCE.getEnable() && !zLJIIZILJ) {
            z = true;
        }
        IEffectController effectController = getCameraApiComponent().l0().getEffectController();
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        effectController.setRenderCacheString("aigc_new_pipeline_unify_loading", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAIGCSwitchEffectMessage, setRenderCacheString scene:");
        sb.append(scene);
        sb.append(", effect labels: ");
        InterfaceC688630Qt0 interfaceC688630Qt0E02 = E0();
        if (interfaceC688630Qt0E02 != null && (currentEffect2 = interfaceC688630Qt0E02.getCurrentEffect()) != null) {
            labels = currentEffect2.getLabels();
        }
        sb.append(labels);
        sb.append(", isInteractableAfterGeneratingSticker: ");
        sb.append(zLJIIZILJ);
        sb.append(", native loading enable: ");
        sb.append(z);
        N0(StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC696020RBt
    public final void LLLZLZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("resource");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONObject(FileUtils.LJIILLIIL(jsonObject.optString("resource_path"))).optJSONArray("resource");
        }
        String strOptString = jsonObject.optString("effect_extra");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                int iOptInt = jSONObject.optInt("status");
                if (iOptInt == 0) {
                    String strOptString2 = jSONObject.optString("type");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    arrayList.add(new AigcMedia(strOptString2, strOptString3, null, jSONObject.optString("usage"), null, null, null));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAIGCPreProcessResult: media error status=");
                    sb.append(iOptInt);
                    sb.append(" media=");
                    sb.append(jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
                    N0(StringBuilderCache.release(sb));
                }
            }
        }
        if (AigcEnableEffectInheritance.LIZ() && StringExtKt.isNotNullOrEmpty(strOptString)) {
            this.T = strOptString;
            RecordSegmentStickerModel recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) getShortVideoContext().LJIJJLI().getSegmentStickerModels());
            if (recordSegmentStickerModel != null) {
                recordSegmentStickerModel.setEffectExtra(strOptString);
            }
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "post_process", null, null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            AigcMedia aigcMedia = (AigcMedia) next;
            if (Intrinsics.areEqual(aigcMedia.getUsage(), "save_local") && Intrinsics.areEqual(aigcMedia.getType(), "image") && StringExtKt.isNotNullOrEmpty(aigcMedia.getPath())) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((AigcMedia) it2.next()).getPath());
            }
            getShortVideoContext().S4 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC696020RBt
    public final void b0(JSONObject jsonObject) {
        String strOptString;
        boolean zBooleanValue;
        C692300Qyv c692300QyvIsRecording;
        Boolean bool;
        long jLongValue;
        C694510R5y c694510R5yXq;
        Long l;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        boolean zOptBoolean = jsonObject.optBoolean("speedUp");
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        RecordingSpeed speed = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("state");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "transition")) {
            this.N = System.currentTimeMillis();
            InterfaceC692890Qzs interfaceC692890QzsA0 = A0();
            if (interfaceC692890QzsA0 != null && (c694510R5yXq = interfaceC692890QzsA0.Xq()) != null && (l = (Long) c694510R5yXq.LIZLLL()) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.f13967O = jLongValue;
        }
        InterfaceC692890Qzs interfaceC692890QzsA02 = A0();
        if (interfaceC692890QzsA02 != null && (c692300QyvIsRecording = interfaceC692890QzsA02.isRecording()) != null && (bool = (Boolean) c692300QyvIsRecording.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAIGCRecord, trigger: ");
        sb.append(this.S);
        sb.append(", speedUp:");
        sb.append(zOptBoolean);
        sb.append(", isRecording: ");
        sb.append(zBooleanValue);
        sb.append(" currentRecordState: ");
        sb.append(this.E.LIZLLL());
        sb.append(", recordProgress: ");
        sb.append(this.f13967O);
        N0(StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            InterfaceC690730QwO interfaceC690730QwOB0 = B0();
            if (interfaceC690730QwOB0 != null) {
                if (C695860RBd.LIZ(this.S)) {
                    getShortVideoContext().getEditReportModel().setContentSource("upload");
                }
                InterfaceC692890Qzs interfaceC692890QzsA03 = A0();
                if (interfaceC692890QzsA03 != null) {
                    interfaceC692890QzsA03.E20(new C0R0T(2, "aigc_effect", 22));
                }
                interfaceC690730QwOB0.Pi(1);
                interfaceC690730QwOB0.eD(true);
                InterfaceC692890Qzs interfaceC692890QzsA04 = A0();
                if (interfaceC692890QzsA04 != null) {
                    InterfaceC687550QrG cameraApiComponent = getCameraApiComponent();
                    if (cameraApiComponent != null) {
                        speed = cameraApiComponent.getSpeed();
                    }
                    interfaceC692890QzsA04.Bl(new C0R56(speed));
                }
                interfaceC690730QwOB0.gk(false);
            }
            W0(true);
            getCameraApiComponent().gR(new C704130Rcu(false, false, false));
            this.D.LJI(UnifyAIGCSyncEffectState.AIGC_RECORD);
            return;
        }
        if (!zOptBoolean || !this.s || !EnableRecordAIGCEffectNativeLoading.INSTANCE.getEnable() || !this.s || !this.x) {
            return;
        }
        N0("startFullSpeedDrivingMode");
        SpeedRecordConfig value = RecordAIGCEffectSpeedRecordConfig.INSTANCE.getValue();
        C705560RfD c705560RfD = (C705560RfD) this.f13969t.getValue();
        float speedRatio = value.getSpeedRatio();
        int minFps = value.getMinFps();
        int maxFps = value.getMaxFps();
        c705560RfD.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AIEffect: start full speed driving mode speed Ratio: ");
        sb2.append(speedRatio);
        sb2.append(" min fps: ");
        sb2.append(minFps);
        sb2.append(" max fps: ");
        sb2.append(maxFps);
        C1765120vvP.LJI("VEMockFixedFrameCapture", StringBuilderCache.release(sb2));
        synchronized (c705560RfD) {
            c705560RfD.e = CameraPositionSearchWaitTime.DEFAULT;
            c705560RfD.h = speedRatio;
            c705560RfD.f = minFps;
            c705560RfD.g = maxFps;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Long, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // X.InterfaceC696020RBt
    public final void LLFZ(JSONObject jsonObject) {
        Object value;
        Effect currentEffect;
        InterfaceC688860QtN interfaceC688860QtN;
        InterfaceC690900Qwf function;
        InterfaceC685810QoS interfaceC685810QoS;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        C692300Qyv<AVMusic> c692300Qyv;
        C692300Qyv c692300QyvIsRecording;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String strOptString = jsonObject.optString("state");
        String strOptString2 = jsonObject.optString("bottom_tip");
        String strOptString3 = jsonObject.optString("cover_path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAIGCLoading, currentShootMode: ");
        sb.append(this.A);
        sb.append(", state: ");
        sb.append(strOptString);
        sb.append(", needShowLoading: ");
        sb.append(this.x);
        sb.append(", bottomTip: ");
        sb.append(strOptString2);
        sb.append(", isRecording: ");
        InterfaceC692890Qzs interfaceC692890QzsA0 = A0();
        Long l = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        if (interfaceC692890QzsA0 != null && (c692300QyvIsRecording = interfaceC692890QzsA0.isRecording()) != null) {
            value = c692300QyvIsRecording.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        N0(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(strOptString, "show")) {
            this.M = System.currentTimeMillis();
            if (this.x) {
                ShortVideoContext shortVideoContext = getShortVideoContext();
                InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
                if (interfaceC688630Qt0E0 != null) {
                    currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
                } else {
                    currentEffect = null;
                }
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                CreativeMonitorExperiment.LJII("enter_ai_create_queue", new ALambdaS232S0300000_9(shortVideoContext, (ShortVideoContext) currentEffect, (Effect) null, (Map<String, ? extends Object>) 102));
                this.D.LJI(UnifyAIGCSyncEffectState.AIGC_LOADING);
                Effect currentEffect2 = null;
                l = 0;
                l = 0;
                l = 0;
                l = 0;
                U0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_PROGRESS, (String) (0 == true ? 1 : 0), strOptString3, strOptString2, (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2021));
                if (EnableRecordAIGCEffectNativeLoading.INSTANCE.getEnable()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stopCameraPreview, stopCameraPreview: ");
                    sb2.append(this.A);
                    sb2.append(",  needShowLoading: ");
                    sb2.append(this.x);
                    N0(StringBuilderCache.release(sb2));
                    ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = getCameraApiComponent().l0();
                    this.s = true;
                    iCaptureSessionProtoServiceL0.getMediaController().enableAudio(false);
                    iCaptureSessionProtoServiceL0.getCameraController().LLJJI().close();
                    C705560RfD c705560RfD = (C705560RfD) this.f13969t.getValue();
                    VECameraSettings vECameraSettingsLLIZ = iCaptureSessionProtoServiceL0.getCameraController().LLIZ();
                    c705560RfD.c = vECameraSettingsLLIZ;
                    c705560RfD.d = vECameraSettingsLLIZ.getPreviewSize();
                    c705560RfD.e = Math.min(c705560RfD.c.getFps(), 60);
                    iCaptureSessionProtoServiceL0.getCameraController().LLILLIZIL();
                    iCaptureSessionProtoServiceL0.getCameraController().LLJLIL((C705560RfD) this.f13969t.getValue());
                    InterfaceC691920QyJ interfaceC691920QyJEp = getCameraApiComponent().Ep();
                    ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 1180);
                    C705360Ret c705360Ret = (C705360Ret) interfaceC691920QyJEp;
                    c705360Ret.getClass();
                    c705360Ret.LJIILLIIL = aLambdaS847S0100000_16;
                }
                if (EnableRecordAIGCEffectPauseMusic.INSTANCE.getEnable() && (interfaceC685810QoS = (InterfaceC685810QoS) findReadyComponent(this, InterfaceC685810QoS.class)) != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null) {
                    InterfaceC688630Qt0 interfaceC688630Qt0E02 = E0();
                    if (interfaceC688630Qt0E02 != null) {
                        currentEffect2 = interfaceC688630Qt0E02.getCurrentEffect();
                    }
                    if (C699860RQn.LJIL(currentEffect2) || ((c692300Qyv = interfaceC688810QtIIH0.u1().LJI) != null && c692300Qyv.getValue() != null)) {
                        VEVolumeParam vEVolumeParam = new VEVolumeParam();
                        vEVolumeParam.b = 0.0f;
                        vEVolumeParam.a = -1;
                        getCameraApiComponent().l0().getMediaController().LJIIJ(vEVolumeParam);
                    }
                }
                if (EnableRecordAIGCEffectRemoveBeauty.INSTANCE.getEnable() && (interfaceC688860QtN = (InterfaceC688860QtN) findReadyComponent(this, InterfaceC688860QtN.class)) != null && (function = interfaceC688860QtN.getFunction()) != null) {
                    function.P();
                }
            }
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.startReportableProcedure("tools_aigc_core_ai_process_all", "loading", l, AIGCPerfMonitorParamProvidersKt.LIZ(), new ALambdaS893S0100000_9(this, 1118));
            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "pre_process", l, l);
            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "time_estimate", l, l);
            return;
        }
        if (!Intrinsics.areEqual(strOptString, "hide") || this.s || !this.x) {
            return;
        }
        AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_EXIT;
        Effect currentEffect3 = null;
        AigcClickType aigcClickType = AigcClickType.EFFECT_NOTIFY_EXIT;
        U0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) (objArr8 == true ? 1 : 0), aIGCLoadingEnum, (String) (objArr7 == true ? 1 : 0), (String) (objArr6 == true ? 1 : 0), (String) (objArr5 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (objArr4 == true ? 1 : 0), aigcClickType, (AICreationTaskInfo) (objArr3 == true ? 1 : 0), (Function0) (objArr2 == true ? 1 : 0), (C416920GGh) (objArr == true ? 1 : 0), 1981));
        String value2 = aigcClickType.getValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.M;
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        InterfaceC688630Qt0 interfaceC688630Qt0E03 = E0();
        if (interfaceC688630Qt0E03 != null) {
            currentEffect3 = interfaceC688630Qt0E03.getCurrentEffect();
        }
        C0GOG.LIZIZ(value2, jCurrentTimeMillis, shortVideoContext2, currentEffect3, this.z, 32);
    }

    public final void P0(String str, String str2) {
        IEffectController effectController;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAIGCResetMessage currentUploadMethod: ");
        sb.append(this.S);
        sb.append(", recordType: ");
        sb.append(str);
        sb.append("， scene: ");
        sb.append(str2);
        N0(StringBuilderCache.release(sb));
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
            N0(StringBuilderCache.release(sb2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent", "senaigcres6me", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sendAIGCResetMessage exception: ");
            sb3.append(e.getMessage());
            N0(StringBuilderCache.release(sb3));
        }
    }

    public final boolean T0(String str, String str2) {
        if (!vU0()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendStartGenerateMessage recordType: ");
        sb.append(str);
        sb.append("， scene: ");
        sb.append(str2);
        N0(StringBuilderCache.release(sb));
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null) {
            interfaceC688630Qt0E0.Jc("", false);
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("interface", "messageExchange").put("stickerName", "AIGCCreation").put("data", new JSONObject().put("status", "AIGCGenerating").put("record_type", str));
            IEffectController effectController = getCameraApiComponent().l0().getEffectController();
            long j = this.q;
            this.q = 1 + j;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            effectController.LIZJ(41, 41L, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            getCameraApiComponent().l0().getAudioController().LJFF(C1496380ovx.LIZ("bpea-audio_tools_record_stop_aigc_sync_effect"));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendStartGenerateMessage jsonObject: ");
            sb2.append(jSONObjectPut);
            N0(StringBuilderCache.release(sb2));
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent", "senstgeme", "org/json/JSONException", ProfileManager.VERSION);
            this.u = false;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sendStartGenerateMessage exception: ");
            sb3.append(e.getMessage());
            N0(StringBuilderCache.release(sb3));
            return false;
        }
    }

    @Override // X.C0RBX
    public final void Fz0(boolean z, C700330RSi c700330RSi) {
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String sdk_extra;
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0E0;
        Effect currentEffect2;
        InterfaceC688630Qt0 interfaceC688630Qt0E02;
        Effect currentEffect3;
        Effect currentEffect4;
        Effect effect;
        String effectIdOrNull;
        if (AigcEnableEffectInheritance.LIZ()) {
            if (c700330RSi != null && (effect = c700330RSi.LIZ) != null && z) {
                String effectId2 = effect.getEffectId();
                RecordPresetResource recordPresetResource = getShortVideoContext().L1;
                if (recordPresetResource != null) {
                    effectIdOrNull = recordPresetResource.getEffectIdOrNull();
                } else {
                    effectIdOrNull = null;
                }
                if (!Intrinsics.areEqual(effectId2, effectIdOrNull)) {
                    this.T = null;
                }
            } else {
                this.T = null;
            }
        }
        V0();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        shortVideoContext2.LJJLIL(false);
        long j = this.C;
        if (j > 0 && j != shortVideoContext2.b.b) {
            shortVideoContext2.LJJLJ(j);
        }
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (!z) {
            effectId = "";
        } else {
            InterfaceC688630Qt0 interfaceC688630Qt0E03 = E0();
            if (interfaceC688630Qt0E03 != null && (currentEffect4 = interfaceC688630Qt0E03.getCurrentEffect()) != null) {
                effectId = currentEffect4.getEffectId();
            } else {
                effectId = null;
            }
        }
        editReportModel.setAigcSyncPropId(effectId);
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (z && (interfaceC688630Qt0E02 = E0()) != null && (currentEffect3 = interfaceC688630Qt0E02.getCurrentEffect()) != null) {
            strLJIIJ = C418540GMn.LJIIJ(currentEffect3);
        } else {
            strLJIIJ = null;
        }
        editReportModel2.setAigcType(strLJIIJ);
        EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
        if (z && (interfaceC688630Qt0E0 = E0()) != null && (currentEffect2 = interfaceC688630Qt0E0.getCurrentEffect()) != null) {
            strLJJ = C418540GMn.LJJ(currentEffect2);
        } else {
            strLJJ = null;
        }
        editReportModel3.setOriginalPropId(strLJJ);
        shortVideoContext.R4 = z;
        if (z) {
            if (vU0()) {
                getCameraApiComponent().l0().getMediaController().LJJIJIIJI(0L);
            }
            InterfaceC688630Qt0 interfaceC688630Qt0E04 = E0();
            if (interfaceC688630Qt0E04 != null && (currentEffect = interfaceC688630Qt0E04.getCurrentEffect()) != null) {
                sdk_extra = currentEffect.getSdk_extra();
            } else {
                sdk_extra = null;
            }
            this.B = C699860RQn.LJ(0, sdk_extra, "time_consuming_generate_prop_extend_duration") * 1000;
            fC("use sticker");
        } else {
            long j2 = this.C;
            if (j2 > 0) {
                shortVideoContext.LJJLJ(j2);
            }
            shortVideoContext.getEditReportModel().setEnterEditMethod("");
            Lazy lazy = AIGCTaskProcessor.LIZ;
            AIGCTaskProcessor.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel effect, maxDuration: ");
            sb.append(this.C);
            N0(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onChosenEffect, useSticker:");
        sb2.append(z);
        N0(StringBuilderCache.release(sb2));
        this.L = 0L;
        this.M = 0L;
        this.N = 0L;
        this.f13967O = 0L;
        this.Q = 0;
        this.z = null;
        this.y = null;
        getShortVideoContext().S4 = null;
        this.v = false;
        this.D.LJI(UnifyAIGCSyncEffectState.DEFAULT);
        this.I = c700330RSi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026c  */
    @Override // X.InterfaceC696020RBt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJZ(final java.lang.Integer r52, org.json.JSONObject r53) {
        /*
            Method dump skipped, instructions count: 1267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent.LJZ(java.lang.Integer, org.json.JSONObject):void");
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
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = E0();
        if (interfaceC688630Qt0E0 != null && (c694510R5yU7 = interfaceC688630Qt0E0.U7()) != null) {
            zAreEqual = Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && TextUtils.equals(scene, "record_button_photo")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyAIGCSyncEffectMode scene: ");
            sb.append(scene);
            sb.append(", type: ");
            sb.append(type);
            sb.append(", panel record not apply");
            N0(StringBuilderCache.release(sb));
            return false;
        }
        if (!OW() && !this.u) {
            this.A = type;
            if (T0(type, scene)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("applyAIGCSyncEffectMode scene: ");
                sb2.append(scene);
                sb2.append(", type: ");
                sb2.append(type);
                sb2.append(", apply");
                N0(StringBuilderCache.release(sb2));
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("applyAIGCSyncEffectMode scene: ");
            sb3.append(scene);
            sb3.append(", type: ");
            sb3.append(type);
            sb3.append(", not apply");
            N0(StringBuilderCache.release(sb3));
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("applyAIGCSyncEffectMode scene: ");
        sb4.append(scene);
        sb4.append(", type: ");
        sb4.append(type);
        sb4.append(", has apply");
        N0(StringBuilderCache.release(sb4));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    @Override // X.C0RBX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vm(java.lang.String r19, java.util.List r20, boolean r21) {
        /*
            r18 = this;
            r1 = r18
            X.0Qt0 r0 = r1.E0()
            r3 = 0
            if (r0 == 0) goto L94
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = r0.getCurrentEffect()
        Ld:
            if (r2 == 0) goto L92
            java.lang.String r4 = r2.getEffectId()
            java.lang.String r5 = r2.getRecId()
            if (r5 != 0) goto L1b
        L19:
            java.lang.String r5 = "0"
        L1b:
            X.0RSi r0 = r1.I
            if (r0 == 0) goto L90
            int r0 = r0.LIZIZ
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L25:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r7 = r1.getShortVideoContext()
            if (r2 == 0) goto L8e
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r1.getShortVideoContext()
            java.lang.Boolean r8 = X.C0RXB.LIZJ(r0, r2)
        L33:
            java.lang.String r9 = r1.u0()
            java.lang.String r10 = r1.t0()
            if (r2 == 0) goto L8a
            int r0 = r2.getProvider()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.String r13 = X.C418540GMn.LJIIJ(r2)
            java.lang.String r14 = X.C418540GMn.LJJ(r2)
        L4d:
            int r0 = X.C0GM5.LIZ(r2, r3)
            int r0 = r0 * 1000
            java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
            r0 = 0
            if (r2 == 0) goto L87
            boolean r16 = X.C418540GMn.LJJJLZIJ(r2)
        L5e:
            if (r20 == 0) goto L84
            int r3 = r20.size()
            r2 = 1
            if (r3 <= r2) goto L84
            java.lang.String r17 = "photo"
        L69:
            r12 = r19
            com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils.LJJZZI(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1.S = r12
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r2 = r1.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r2 = r2.getEditReportModel()
            r2.setUploadMethod(r12)
            if (r20 == 0) goto L81
            int r0 = r20.size()
        L81:
            r1.P = r0
            return
        L84:
            java.lang.String r17 = "none"
            goto L69
        L87:
            r16 = 0
            goto L5e
        L8a:
            r11 = r3
            r13 = r3
            r14 = r3
            goto L4d
        L8e:
            r8 = r3
            goto L33
        L90:
            r6 = r3
            goto L25
        L92:
            r4 = r3
            goto L19
        L94:
            r2 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent.vm(java.lang.String, java.util.List, boolean):void");
    }

    public UnifyRecordAIGCSyncEffectComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, LifecycleOwner lifecycleOwner) {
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
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.f13968m = C680170QfM.LIZIZ(diContainer, InterfaceC692690QzY.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC690230Qva.class);
        this.o = C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0GYT.class);
        this.q = 20001L;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(838));
        this.f13969t = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(839));
        this.A = UGCMonitor.TYPE_PHOTO;
        C694510R5y<UnifyAIGCSyncEffectState> c694510R5y = new C694510R5y<>();
        this.D = c694510R5y;
        this.E = c694510R5y;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 542));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1179));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1178));
        this.f13966J = new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L));
        this.K = new C417680GJf(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0167  */
    @Override // X.InterfaceC696020RBt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL(boolean r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent.LJJL(boolean, boolean, boolean):void");
    }

    @Override // X.C0RBX
    public final void oO(String scene, String str, boolean z) {
        Object value;
        boolean zAreEqual;
        InterfaceC687510QrC interfaceC687510QrCD0;
        Creation creation;
        int i;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        InterfaceC690800QwV interfaceC690800QwV;
        C692300Qyv c692300QyvIsRecording;
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0E0;
        C692300Qyv c692300QyvIsRecording2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancelGenerate，isRecording: ");
        InterfaceC692890Qzs interfaceC692890QzsA0 = A0();
        if (interfaceC692890QzsA0 != null && (c692300QyvIsRecording2 = interfaceC692890QzsA0.isRecording()) != null) {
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
        sb.append(this.A);
        N0(StringBuilderCache.release(sb));
        InterfaceC692890Qzs interfaceC692890QzsA02 = A0();
        if (interfaceC692890QzsA02 != null) {
            interfaceC692890QzsA02.TL(false);
        }
        this.D.LJI(UnifyAIGCSyncEffectState.AIGC_CANCEL);
        P0(this.A, scene);
        boolean z2 = true;
        this.v = true;
        Lazy lazy = AIGCTaskProcessor.LIZ;
        AIGCTaskProcessor.LIZJ();
        this.L = 0L;
        this.M = 0L;
        this.N = 0L;
        this.f13967O = 0L;
        this.Q = 0;
        this.z = null;
        this.y = null;
        getShortVideoContext().S4 = null;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        shortVideoContext.LJJLIL(false);
        long j = this.C;
        if (j > 0 && j != shortVideoContext.b.b) {
            shortVideoContext.LJJLJ(j);
        }
        this.u = false;
        if (C695860RBd.LIZ(this.S)) {
            InterfaceC688630Qt0 interfaceC688630Qt0E02 = E0();
            if (interfaceC688630Qt0E02 != null) {
                currentEffect = interfaceC688630Qt0E02.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (!C0RQX.LJIL(currentEffect) && (interfaceC688630Qt0E0 = E0()) != null) {
                interfaceC688630Qt0E0.M9();
            }
        }
        InterfaceC690730QwO interfaceC690730QwOB0 = B0();
        if (interfaceC690730QwOB0 != null) {
            interfaceC690730QwOB0.eD(false);
        }
        InterfaceC692890Qzs interfaceC692890QzsA03 = A0();
        if (interfaceC692890QzsA03 != null && (c692300QyvIsRecording = interfaceC692890QzsA03.isRecording()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.D.LJI(UnifyAIGCSyncEffectState.DEFAULT);
            N0("clearRecordData, isRecording: false");
        } else {
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.j.getValue(this, U[4]);
            if (((interfaceC689590QuY != null && interfaceC689590QuY.l11()) || ((interfaceC687510QrCD0 = D0()) != null && interfaceC687510QrCD0.pY())) && ((creation = getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getForceSetPhotoRecordMode(), Boolean.TRUE))) {
                if (getShortVideoContext().x2 == 2) {
                    i = 1000;
                } else {
                    z2 = false;
                    i = 1001;
                }
                InterfaceC690730QwO interfaceC690730QwOB02 = B0();
                if (interfaceC690730QwOB02 != null) {
                    interfaceC690730QwOB02.Ve(z2);
                    Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII).B41(RecordSettingLogicComponent.class);
                    if (C686960QqJ.LIZ(null) && recordSettingLogicComponent != null) {
                        recordSettingLogicComponent.A0(new ALambdaS44S0210000_16(interfaceC690730QwOB02, this, z2, 25));
                    } else {
                        interfaceC690730QwOB02.R7(i, z2);
                    }
                }
            }
            InterfaceC692890Qzs interfaceC692890QzsA04 = A0();
            if (interfaceC692890QzsA04 != null) {
                C0R50 c0r50 = new C0R50("aigc effect record reset status");
                c0r50.LIZ = 9;
                c0r50.LJII = false;
                interfaceC692890QzsA04.a81(c0r50);
                interfaceC692890QzsA04.isRecording().observe(this.d, new AObjectS350S0200000_16(interfaceC692890QzsA04, this, 64));
            }
            N0("clearRecordData, isRecording: true");
        }
        InterfaceC690730QwO interfaceC690730QwOB03 = B0();
        if (interfaceC690730QwOB03 != null) {
            interfaceC690730QwOB03.Lg();
            interfaceC690730QwOB03.Bh(false);
            interfaceC690730QwOB03.j6(4);
        }
        if (RecordCameraFlowRefactor.LIZJ() && (interfaceC690800QwV = (InterfaceC690800QwV) findReadyComponent(this, InterfaceC690800QwV.class)) != null) {
            interfaceC690800QwV.JN(C0R4U.LIZ);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void Q0(UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent, int i, boolean z, List list, Integer num, String str, String str2, String str3, int i2) throws JSONException {
        boolean z2;
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        if ((i2 & 4) != 0) {
            list = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            str6 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        if ((i2 & 64) != 0) {
            str4 = null;
        }
        unifyRecordAIGCSyncEffectComponent.getClass();
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            for (AigcMedia aigcMedia : list) {
                String type = aigcMedia.getType();
                switch (type.hashCode()) {
                    case 3556653:
                        if (type.equals("text")) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type", "text");
                            jSONObject.put("data", aigcMedia.getData());
                            if (z && StringExtKt.isNotNullOrEmpty(aigcMedia.getExtra())) {
                                jSONObject.put(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra());
                            }
                            jSONArray.put(jSONObject);
                            break;
                        } else {
                            break;
                        }
                    case 100313435:
                        if (type.equals("image")) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("type", "image");
                            jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                            if (z && StringExtKt.isNotNullOrEmpty(aigcMedia.getExtra())) {
                                jSONObject2.put(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra());
                            }
                            jSONArray.put(jSONObject2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 104263205:
                        if (type.equals("music")) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("type", "music");
                            jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                            if (z && StringExtKt.isNotNullOrEmpty(aigcMedia.getExtra())) {
                                jSONObject3.put(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra());
                            }
                            jSONArray.put(jSONObject3);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 112202875:
                        if (type.equals(UGCMonitor.TYPE_VIDEO)) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("type", UGCMonitor.TYPE_VIDEO);
                            jSONObject4.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                            if (z && StringExtKt.isNotNullOrEmpty(aigcMedia.getExtra())) {
                                jSONObject4.put(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra());
                            }
                            jSONArray.put(jSONObject4);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("status", "AIGCServerResult");
        jSONObject5.put("resource", jSONArray);
        if (AigcEnableEffectInheritance.LIZ() && !TextUtils.isEmpty(str5)) {
            jSONObject5.put("effect_extra", str5);
        }
        C1022980ccP.LIZ("output_extra", str4, jSONObject5);
        if (num != null) {
            int iIntValue = num.intValue();
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("code", iIntValue);
            if (str6 == null) {
                str6 = "";
            }
            jSONObject6.put("message", str6);
            jSONObject5.put("error", jSONObject6);
        }
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("interface", "messageExchange");
        jSONObject7.put("stickerName", "AIGCCreation");
        jSONObject7.put("data", jSONObject5);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > ToolsAigcEffectMessageMaxLength.LIZ() && list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIGCServerResult");
            sb.append((String) unifyRecordAIGCSyncEffectComponent.r.getValue());
            String strRelease = StringBuilderCache.release(sb);
            IEffectController effectController = unifyRecordAIGCSyncEffectComponent.getCameraApiComponent().l0().getEffectController();
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("resource", jSONArray);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject8);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            effectController.setRenderCacheString(strRelease, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            jSONObject5.remove("resource");
            jSONObject5.put("resource_key", strRelease);
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "post_process", null, null);
        unifyRecordAIGCSyncEffectComponent.N0("sendAIGCServerResult jsonObject: " + jSONObject7);
        unifyRecordAIGCSyncEffectComponent.getCameraApiComponent().l0().getEffectController().LIZJ(69, 69L, (long) i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
