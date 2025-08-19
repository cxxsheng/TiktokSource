package com.ss.android.ugc.gamora.recorder.aigc;

import X.AbstractC2274651Dts;
import X.C0R0N;
import X.C0R4U;
import X.C0R50;
import X.C0RBV;
import X.C0RBX;
import X.C0RQX;
import X.C0RXB;
import X.C0T5T;
import X.C1496380ovx;
import X.C1G59;
import X.C1IH3;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416440GEl;
import X.C418540GMn;
import X.C545370LKi;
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
import X.C700330RSi;
import X.C700680RTr;
import X.C701330RWe;
import X.C704130Rcu;
import X.InterfaceC383470Ety;
import X.InterfaceC418260GLl;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683730Ql6;
import X.InterfaceC684500QmL;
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
import X.InterfaceC700130RRo;
import X.InterfaceC730710Seg;
import X.InterfaceC753170TZo;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import Y.AObserverS387S0200000_16;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCamera;
import com.ss.android.ugc.aweme.property.AigcEnableEffectInheritance;
import com.ss.android.ugc.aweme.property.AigcRecordFixMob;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.SingleCreationLazyMaskView;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.AICreationMainCameraData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughDataForMob;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class UnifyRecordAIGCEffectComponent extends LogicComponent<C0R0N> implements C0R0N, InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] H;
    public final Lazy A;
    public final Lazy B;
    public C700330RSi C;
    public long D;
    public volatile boolean E;
    public String F;
    public String G;
    public final ObjectContainer a;
    public final LifecycleOwner b;
    public final UnifyRecordAIGCEffectComponent c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<UnifyAIGCEffectState> f13964m;
    public long n;
    public final Lazy o;
    public volatile boolean p;
    public volatile boolean q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f13965t;
    public long u;
    public long v;
    public String w;
    public boolean x;
    public boolean y;
    public final C694510R5y z;

    @Override // X.C0RBX
    public final void XT0(C700680RTr c700680RTr) {
    }

    @Override // X.C0RBX
    public final C1IH3 ZJ0() {
        return null;
    }

    @Override // X.C0RBX
    public final void oT0() {
        this.p = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onAppForeground();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onAppPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onAppDestroy();
        }
    }

    @Override // X.C0RBX
    public final void xS0() {
        this.q = false;
    }

    @Override // X.C0R0N
    public final C694510R5y P2() {
        return this.z;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC690730QwO A0() {
        return (InterfaceC690730QwO) this.g.getValue(this, H[3]);
    }

    public final InterfaceC687510QrC B0() {
        return (InterfaceC687510QrC) this.i.getValue(this, H[5]);
    }

    public final InterfaceC688630Qt0 D0() {
        return (InterfaceC688630Qt0) this.j.getValue(this, H[6]);
    }

    @Override // X.C0RBX
    public final boolean Zn0() {
        if (vU0()) {
            Pn("count down");
            return true;
        }
        return false;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.e.getValue(this, H[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, H[0]);
    }

    public final InterfaceC689590QuY x0() {
        return (InterfaceC689590QuY) this.h.getValue(this, H[4]);
    }

    public final InterfaceC692890Qzs z0() {
        return (InterfaceC692890Qzs) this.f.getValue(this, H[2]);
    }

    @Override // X.C0RBX
    public final boolean JG0() {
        Effect currentEffect;
        if (this.q && vU0()) {
            InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
            if (interfaceC688630Qt0D0 != null) {
                currentEffect = interfaceC688630Qt0D0.getCurrentEffect();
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
        if (vU0() && this.z.LIZLLL() == UnifyAIGCEffectState.AIGC_START) {
            return true;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean OW() {
        if (vU0()) {
            if (this.z.LIZLLL() == UnifyAIGCEffectState.AIGC_START || this.z.LIZLLL() == UnifyAIGCEffectState.AIGC_END) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean sz() {
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        Effect currentEffect;
        if (!AICreationSupportMainCamera.LIZ() || (interfaceC688630Qt0D0 = D0()) == null || (currentEffect = interfaceC688630Qt0D0.getCurrentEffect()) == null || !C418540GMn.LIZLLL(currentEffect)) {
            return false;
        }
        return true;
    }

    @Override // X.C0RBX
    public final boolean vL() {
        Effect currentEffect;
        if (vU0()) {
            InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
            if (interfaceC688630Qt0D0 != null) {
                currentEffect = interfaceC688630Qt0D0.getCurrentEffect();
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

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onAppForeground() {
        InterfaceC692890Qzs interfaceC692890QzsZ0;
        C692300Qyv c692300QyvIsRecording;
        if (vU0() && this.z.LIZLLL() == UnifyAIGCEffectState.AIGC_START && (interfaceC692890QzsZ0 = z0()) != null && (c692300QyvIsRecording = interfaceC692890QzsZ0.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.FALSE)) {
            C1G59.LJIILJJIL(C416440GEl.LIZIZ, "UnifyRecordAIGCEffectComponent", "onAppForeground, enableAIGCGenerate: true");
            oO("on_app_foreground", "", false);
        }
    }

    @Override // X.C0RBX
    public final void onRecordStart() {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
        if (interfaceC688630Qt0D0 != null) {
            currentEffect = interfaceC688630Qt0D0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (C0RQX.LJJIII(currentEffect) && E0()) {
            C1G59.LJIILJJIL(C416440GEl.LIZIZ, "UnifyRecordAIGCEffectComponent", "onRecordStart currentShootMode = video");
            this.s = UGCMonitor.TYPE_VIDEO;
        }
    }

    public final String t0() {
        String second;
        C700330RSi c700330RSi = this.C;
        if (c700330RSi == null || (second = ((C697520RHn) this.B.getValue()).LJJIIJ(c700330RSi, u0()).getSecond()) == null) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel != null) {
                return editReportModel.getPropTabType();
            }
            return null;
        }
        return second;
    }

    public final String u0() {
        String strLJIJ = ((C697520RHn) this.B.getValue()).LJIJ(this.C);
        if (strLJIJ.length() <= 0 && 0 == 0) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel == null) {
                return null;
            }
            return editReportModel.getPropSelectedFrom();
        }
        return strLJIJ;
    }

    public final boolean E0() {
        InterfaceC689590QuY interfaceC689590QuYX0;
        InterfaceC687510QrC interfaceC687510QrCB0;
        InterfaceC687510QrC interfaceC687510QrCB02;
        InterfaceC687510QrC interfaceC687510QrCB03;
        InterfaceC689590QuY interfaceC689590QuYX02;
        InterfaceC687510QrC interfaceC687510QrCB04;
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        Effect currentEffect;
        CameraShootMode cameraShootModeD2;
        InterfaceC689590QuY interfaceC689590QuYX03 = x0();
        if ((interfaceC689590QuYX03 == null || !interfaceC689590QuYX03.bu()) && (((interfaceC689590QuYX0 = x0()) == null || !interfaceC689590QuYX0.l11()) && (((interfaceC687510QrCB0 = B0()) == null || !interfaceC687510QrCB0.y40()) && (((interfaceC687510QrCB02 = B0()) == null || !interfaceC687510QrCB02.pY()) && (((interfaceC687510QrCB03 = B0()) == null || (cameraShootModeD2 = interfaceC687510QrCB03.d2()) == null || !C687490QrA.LIZ(cameraShootModeD2)) && ((((interfaceC689590QuYX02 = x0()) == null || !interfaceC689590QuYX02.l91()) && ((interfaceC687510QrCB04 = B0()) == null || !interfaceC687510QrCB04.V91(null))) || (interfaceC688630Qt0D0 = D0()) == null || (currentEffect = interfaceC688630Qt0D0.getCurrentEffect()) == null || !C418540GMn.LJJIJIL(currentEffect))))))) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onAppDestroy() {
        Lifecycle lifecycle;
        this.s = null;
        this.r = false;
        getShortVideoContext().getEditReportModel().setEnterEditMethod("");
        this.p = false;
        this.u = 0L;
        this.f13964m.LJI(UnifyAIGCEffectState.DEFAULT);
        FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
        Activity context = C2274291DtI.LJ(this);
        fileAdapterUtils.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
        sb.append("/tools/temMedia/");
        FilesKt__UtilsKt.deleteRecursively(new File(StringBuilderCache.release(sb)));
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.LJIILIIL(null, LifecycleOwner.class);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onAppPause() {
        UnifyAIGCEffectState unifyAIGCEffectState;
        InterfaceC692890Qzs interfaceC692890QzsZ0;
        C692300Qyv c692300QyvIsRecording;
        C692300Qyv c692300QyvIsRecording2;
        if (!sz() || (unifyAIGCEffectState = (UnifyAIGCEffectState) this.z.LIZLLL()) == null) {
            return;
        }
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppPause: currentRecordState = ");
        sb.append(unifyAIGCEffectState);
        sb.append(", isRecording = ");
        InterfaceC692890Qzs interfaceC692890QzsZ02 = z0();
        Object value = null;
        if (interfaceC692890QzsZ02 != null && (c692300QyvIsRecording2 = interfaceC692890QzsZ02.isRecording()) != null) {
            value = c692300QyvIsRecording2.getValue();
        }
        sb.append(value);
        C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb));
        if (vU0() && unifyAIGCEffectState.compareTo(UnifyAIGCEffectState.DEFAULT) > 0 && unifyAIGCEffectState.compareTo(UnifyAIGCEffectState.AIGC_CANCEL) < 0 && (interfaceC692890QzsZ0 = z0()) != null && (c692300QyvIsRecording = interfaceC692890QzsZ0.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE)) {
            oO("on_app_background", "", false);
        }
    }

    public final void s0() {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
        if (interfaceC688630Qt0D0 != null && (currentEffect = interfaceC688630Qt0D0.getCurrentEffect()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(getShortVideoContext().F, DraftResourceType.ROOT));
            sb.append(currentEffect.getEffectId());
            sb.append("/effect_cache/");
            String strRelease = StringBuilderCache.release(sb);
            File file = new File(strRelease);
            if (!file.exists()) {
                file.mkdirs();
            }
            C416440GEl c416440GEl = C416440GEl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createEffectCachePath operateGlobalAllowedPaths add path=");
            sb2.append(strRelease);
            C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb2));
            getCameraApiComponent().l0().getEffectController().setRenderCacheString(currentEffect.getUnzipPath(), strRelease);
            VEUtils.setGlobalAllowedPaths(new String[]{strRelease});
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "recordBottomRootApi", "getRecordBottomRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "recordPageUIApi", "getRecordPageUIApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(UnifyRecordAIGCEffectComponent.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        H = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public final void F0() {
        C694510R5y c694510R5yVc1;
        C694510R5y c694510R5yLU;
        Lifecycle lifecycle;
        String str;
        HashMap<String, String> extraMap;
        if (this.E) {
            return;
        }
        this.E = true;
        if (AigcEnableEffectInheritance.LIZ()) {
            RecordPresetResource recordPresetResource = getShortVideoContext().L1;
            if (recordPresetResource != null && (extraMap = recordPresetResource.getExtraMap()) != null) {
                str = extraMap.get("effect_extra");
            } else {
                str = null;
            }
            this.G = str;
        }
        O0();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.LJIILIIL(null, LifecycleOwner.class);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        if (SingleCreationLazyMaskView.LIZ()) {
            if (this.a.LIZLLL(RecordRatioApiComponent.class)) {
                whenReadyOrThrowInternal(this.a, RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 1216));
            }
        } else {
            RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) this.l.getValue(this, H[9]);
            if (recordRatioApiComponent != null && (c694510R5yVc1 = recordRatioApiComponent.Vc1()) != null) {
                c694510R5yVc1.observe(this.b, new AObjectS286S0100000_16(this, 594));
            }
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1217));
        }
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.k.getValue(this, H[8]);
        if (interfaceC684500QmL != null && (c694510R5yLU = interfaceC684500QmL.LU()) != null) {
            c694510R5yLU.observe(this.b, new AObjectS286S0100000_16(this, 599));
        }
        this.z.observe(this.b, new AObjectS286S0100000_16(this, 600));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:3:0x0002, B:5:0x0020, B:7:0x0028, B:9:0x002c, B:11:0x0032, B:13:0x0038, B:15:0x003e, B:18:0x0044, B:23:0x005f, B:31:0x0074, B:34:0x0085, B:36:0x008b, B:38:0x0093, B:39:0x009a, B:33:0x0080, B:32:0x007a, B:17:0x0042, B:19:0x0049, B:21:0x0059), top: B:44:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0() {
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
            X.0QfL r5 = r6.l     // Catch: java.lang.Throwable -> Lac
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent.H     // Catch: java.lang.Throwable -> Lac
            r0 = 9
            r0 = r1[r0]     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r0 = r5.getValue(r6, r0)     // Catch: java.lang.Throwable -> Lac
            com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent r0 = (com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent) r0     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = r0.M40()     // Catch: java.lang.Throwable -> Lac
        L5d:
            if (r0 == 0) goto L68
            int[] r1 = X.C685020QnB.LIZ     // Catch: java.lang.Throwable -> Lac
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
            java.lang.String r0 = r6.G     // Catch: java.lang.Throwable -> Lac
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lac
            if (r0 != 0) goto L9a
            java.lang.String r1 = "effect_extra"
            java.lang.String r0 = r6.G     // Catch: java.lang.Throwable -> Lac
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
            java.lang.String r3 = "c.s.a.u.ga.rec1.aig.uni10"
            java.lang.String r2 = "serencajfosce"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent.O0():void");
    }

    @Override // X.C0RBX
    public final boolean vU0() {
        Effect currentEffect;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
        Effect currentEffect2 = null;
        if (interfaceC688630Qt0D0 != null) {
            currentEffect = interfaceC688630Qt0D0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (!C0RQX.LJJIII(currentEffect)) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0D02 = D0();
        if (interfaceC688630Qt0D02 != null) {
            currentEffect2 = interfaceC688630Qt0D02.getCurrentEffect();
        }
        if (C0RQX.LJJJ(currentEffect2)) {
            return false;
        }
        Creation creation = getShortVideoContext().U6;
        if (((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getAIGCEnableShootMode(), Boolean.TRUE)) && !E0()) || C701330RWe.LJJJJI(getShortVideoContext()) || C693770R3c.LIZ(getShortVideoContext()) || C701330RWe.LJJIJIIJI(getShortVideoContext()) || getShortVideoContext().LJJIIJ() || getShortVideoContext().LJLLLL() || getShortVideoContext().LJJIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.C0RBX
    public final boolean fC(String str) {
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
        this.p = z;
        if (z) {
            this.q = false;
        }
    }

    @Override // X.C0RBX
    public final void EN0(int i) {
        IEffectController effectController;
        if (vU0() && (effectController = getCameraApiComponent().l0().getEffectController()) != null) {
            effectController.LIZJ(32778, i, 0L, "timeLapse");
        }
    }

    public final void P0(Map<String, Integer> map) {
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

    @Override // X.C0RBX
    public final void uZ(Function0 animateImageToPreview) {
        Intrinsics.checkNotNullParameter(animateImageToPreview, "animateImageToPreview");
        getCameraApiComponent().l0().getCameraController().getOpenGLCreate().observe(this.b, new AObserverS387S0200000_16(this, animateImageToPreview, 2));
    }

    @Override // X.C0RBX
    public final boolean p10(String str) {
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needInterceptAgainRecord scene: ");
        sb.append(str);
        C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb));
        if (this.p && vU0()) {
            if (TextUtils.equals(str, "count down") && OW()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("needInterceptRecord true, scene: ");
                sb2.append(str);
                C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb2));
                return true;
            }
            if (TextUtils.equals(str, "sticker panel")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("needInterceptRecord true, scene: ");
                sb3.append(str);
                C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb3));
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

    @Override // X.C0RBX
    public final boolean Pn(String str) {
        Effect currentEffect;
        List arrayList;
        boolean z;
        Pair pair;
        BizData bizData;
        BizDataCompat bizDataCompat;
        Effect currentEffect2;
        String effectId;
        String strLJIIJ;
        String json;
        InterfaceC700130RRo interfaceC700130RRoB;
        Effect currentEffect3;
        InterfaceC700130RRo interfaceC700130RRoB2;
        Effect currentEffect4;
        InterfaceC700130RRo interfaceC700130RRoB3;
        Effect currentEffect5;
        InterfaceC700130RRo interfaceC700130RRoB4;
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needInterceptRecord scene: ");
        sb.append(str);
        C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb));
        InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
        String effectId2 = null;
        if (interfaceC688630Qt0D0 != null) {
            currentEffect = interfaceC688630Qt0D0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        String strLJIIIIZZ = C699860RQn.LJIIIIZZ(currentEffect, "effect_support_input_resource");
        if (strLJIIIIZZ == null || (arrayList = StringsKt__StringsKt.split$default((CharSequence) strLJIIIIZZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
            arrayList = new ArrayList();
        }
        InterfaceC687510QrC interfaceC687510QrCB0 = B0();
        if (interfaceC687510QrCB0 != null && interfaceC687510QrCB0.pY()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            pair = TuplesKt.to(UGCMonitor.TYPE_PHOTO, "record_button_photo");
        } else {
            pair = TuplesKt.to(UGCMonitor.TYPE_VIDEO, "record_button_video");
        }
        String str2 = (String) pair.getFirst();
        String str3 = (String) pair.getSecond();
        if (arrayList.contains(UGCMonitor.TYPE_VIDEO)) {
            if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_PHOTO)) {
                if (arrayList.contains(UGCMonitor.TYPE_PHOTO)) {
                    return HX0(str2, str3, true);
                }
                Activity activityLJ = C2274291DtI.LJ(this);
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "当前不支持拍照模式";
                CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
                return true;
            }
            if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO)) {
                Creation creation = getShortVideoContext().U6;
                if (creation != null) {
                    bizData = creation.getBizData();
                } else {
                    bizData = null;
                }
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                    InterfaceC688630Qt0 interfaceC688630Qt0D02 = D0();
                    if (interfaceC688630Qt0D02 != null && (interfaceC700130RRoB4 = interfaceC688630Qt0D02.B()) != null) {
                        currentEffect2 = interfaceC700130RRoB4.getCurrentEffect();
                    } else {
                        currentEffect2 = null;
                    }
                    InterfaceC688630Qt0 interfaceC688630Qt0D03 = D0();
                    if (interfaceC688630Qt0D03 == null || (interfaceC700130RRoB3 = interfaceC688630Qt0D03.B()) == null || (currentEffect5 = interfaceC700130RRoB3.getCurrentEffect()) == null || (effectId = currentEffect5.getEffectId()) == null) {
                        effectId = "";
                    }
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    InterfaceC688630Qt0 interfaceC688630Qt0D04 = D0();
                    if (interfaceC688630Qt0D04 != null && (interfaceC700130RRoB2 = interfaceC688630Qt0D04.B()) != null && (currentEffect4 = interfaceC700130RRoB2.getCurrentEffect()) != null) {
                        strLJIIJ = C418540GMn.LJIIJ(currentEffect4);
                    } else {
                        strLJIIJ = null;
                    }
                    InterfaceC688630Qt0 interfaceC688630Qt0D05 = D0();
                    if (interfaceC688630Qt0D05 != null && (interfaceC700130RRoB = interfaceC688630Qt0D05.B()) != null && (currentEffect3 = interfaceC700130RRoB.getCurrentEffect()) != null) {
                        effectId2 = currentEffect3.getEffectId();
                    }
                    AigcRecordParams aigcRecordParams = new AigcRecordParams(effectId2, true, this.w, this.y, this.x);
                    if (currentEffect2 != null) {
                        json = GsonUtil.toJson(currentEffect2);
                    } else {
                        json = null;
                    }
                    bizDataCompat.setAiCreationModel(new AICreationModel(true, currentEffect2, effectId, listEmptyList, json, "prop_page_edit", null, null, null, null, null, strLJIIJ, null, null, null, null, null, null, null, null, null, aigcRecordParams, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null));
                    return false;
                }
                return false;
            }
            return false;
        }
        return HX0(str2, str3, false);
    }

    public final void N0(String str, String str2) {
        try {
            getCameraApiComponent().l0().getEffectController().setRenderCacheString(str, str2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.aig.uni10", "serencafi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0RBX
    public final void Fz0(boolean z, C700330RSi c700330RSi) {
        String effectId;
        String strLJIIJ;
        String strLJJ;
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        String sdk_extra;
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0D02;
        Effect currentEffect2;
        InterfaceC688630Qt0 interfaceC688630Qt0D03;
        Effect currentEffect3;
        Effect currentEffect4;
        Effect effect;
        String effectIdOrNull;
        Effect currentEffect5 = null;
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
                    this.G = null;
                }
            } else {
                this.G = null;
            }
        }
        O0();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (!z) {
            effectId = "";
        } else {
            InterfaceC688630Qt0 interfaceC688630Qt0D04 = D0();
            if (interfaceC688630Qt0D04 != null && (currentEffect4 = interfaceC688630Qt0D04.getCurrentEffect()) != null) {
                effectId = currentEffect4.getEffectId();
            } else {
                effectId = null;
            }
        }
        editReportModel.setAigcSyncPropId(effectId);
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (z && (interfaceC688630Qt0D03 = D0()) != null && (currentEffect3 = interfaceC688630Qt0D03.getCurrentEffect()) != null) {
            strLJIIJ = C418540GMn.LJIIJ(currentEffect3);
        } else {
            strLJIIJ = null;
        }
        editReportModel2.setAigcType(strLJIIJ);
        EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
        if (z && (interfaceC688630Qt0D02 = D0()) != null && (currentEffect2 = interfaceC688630Qt0D02.getCurrentEffect()) != null) {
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
            InterfaceC688630Qt0 interfaceC688630Qt0D05 = D0();
            if (interfaceC688630Qt0D05 != null && (currentEffect = interfaceC688630Qt0D05.getCurrentEffect()) != null) {
                sdk_extra = currentEffect.getSdk_extra();
            } else {
                sdk_extra = null;
            }
            this.u = (C699860RQn.LJ(0, sdk_extra, "AIGCTransitionDuration") * 1000) + 1000;
            if (!sz()) {
                P0(null);
            }
        } else {
            long j = this.v;
            if (j > 0) {
                shortVideoContext.LJJLJ(j);
            }
            shortVideoContext.getEditReportModel().setEnterEditMethod("");
            shortVideoContext.S4 = null;
            C416440GEl c416440GEl = C416440GEl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel effect, maxDuration: ");
            sb.append(this.v);
            C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb));
            P0(null);
        }
        C416440GEl c416440GEl2 = C416440GEl.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onChosenEffect, useSticker:");
        sb2.append(z);
        C1G59.LJIILJJIL(c416440GEl2, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb2));
        this.r = false;
        this.q = false;
        this.f13964m.LJI(UnifyAIGCEffectState.DEFAULT);
        if (z) {
            InterfaceC688630Qt0 interfaceC688630Qt0D06 = D0();
            if (interfaceC688630Qt0D06 != null) {
                currentEffect5 = interfaceC688630Qt0D06.getCurrentEffect();
            }
            if (C0RQX.LJII(currentEffect5) && (interfaceC688630Qt0D0 = D0()) != null) {
                interfaceC688630Qt0D0.rg1();
            }
        }
        this.C = c700330RSi;
    }

    public final void I0(Map<String, String> map, InfiniPackMode infiniPackMode) {
        Map.Entry entry;
        Map mapMutableMapOf;
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        InterfaceC688630Qt0 interfaceC688630Qt0D02;
        InterfaceC700130RRo interfaceC700130RRoB;
        Effect currentEffect;
        List<String> music;
        InterfaceC700130RRo interfaceC700130RRoB2;
        Effect currentEffect2;
        InterfaceC700130RRo interfaceC700130RRoB3;
        Effect currentEffect3;
        Serializable serializable;
        InterfaceC700130RRo interfaceC700130RRoB4;
        Effect currentEffect4;
        if (!map.isEmpty() && (entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) map).entrySet())) != null && (mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(entry.getKey(), entry.getValue()))) != null) {
            InterfaceC688630Qt0 interfaceC688630Qt0D03 = D0();
            if (interfaceC688630Qt0D03 != null) {
                interfaceC688630Qt0D03.nb(false);
            }
            InfiniComposer infiniComposer = new InfiniComposer();
            for (Map.Entry entry2 : mapMutableMapOf.entrySet()) {
                infiniComposer.pack(new ALambdaS33S2100000_9(infiniPackMode, (String) entry2.getKey(), (String) entry2.getValue(), 30));
            }
            infiniComposer.setEnterFrom(getShortVideoContext().getEditReportModel().getEnterFrom());
            InterfaceC688630Qt0 interfaceC688630Qt0D04 = D0();
            if ((interfaceC688630Qt0D04 != null && (interfaceC700130RRoB4 = interfaceC688630Qt0D04.B()) != null && (currentEffect4 = interfaceC700130RRoB4.getCurrentEffect()) != null && C699860RQn.LJIILIIL(currentEffect4, "cancel_music")) || ((interfaceC688630Qt0D0 = D0()) != null && (interfaceC700130RRoB2 = interfaceC688630Qt0D0.B()) != null && (currentEffect2 = interfaceC700130RRoB2.getCurrentEffect()) != null && C699860RQn.LIZJ(currentEffect2.getSdk_extra(), "cancel_client_music", false))) {
                infiniComposer.audio(AFLambdaS371S0000000_16.get$arr$(530));
            } else {
                String str = getShortVideoContext().d;
                if (str != null || ((interfaceC688630Qt0D02 = D0()) != null && (interfaceC700130RRoB = interfaceC688630Qt0D02.B()) != null && (currentEffect = interfaceC700130RRoB.getCurrentEffect()) != null && (music = currentEffect.getMusic()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null)) {
                    infiniComposer.audio(new ALambdaS67S1000000_16(str, 44));
                } else {
                    infiniComposer.audio(AFLambdaS371S0000000_16.get$arr$(531));
                }
            }
            ((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks())).aiCreationComposer(new ALambdaS482S0200000_9(this, (UnifyRecordAIGCEffectComponent) map, (Map<String, String>) 269));
            C0T5T.LJ(new ALambdaS541S0200000_16(this, infiniComposer, 125));
            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
            Activity activityLJ = C2274291DtI.LJ(this);
            CreationData creationData = new CreationData();
            if (((Boolean) AigcRecordFixMob.LIZ.getValue()).booleanValue()) {
                InterfaceC688630Qt0 interfaceC688630Qt0D05 = D0();
                if (interfaceC688630Qt0D05 != null && (interfaceC700130RRoB3 = interfaceC688630Qt0D05.B()) != null && (currentEffect3 = interfaceC700130RRoB3.getCurrentEffect()) != null) {
                    Intent intent = C2274291DtI.LJ(this).getIntent();
                    if (Intrinsics.areEqual(C0RXB.LIZJ(getShortVideoContext(), currentEffect3), Boolean.TRUE)) {
                        serializable = ProfileManager.VERSION;
                    } else {
                        serializable = 0;
                    }
                    intent.putExtra("is_default_prop", serializable);
                }
                Iterator<T> it = C2268221DjV.LIZ().LJJIIJ().LJJIIJ(creationData).iterator();
                while (it.hasNext()) {
                    ((InterfaceC418260GLl) it.next()).LIZ(C2274291DtI.LJ(this).getIntent(), infiniComposer, getShortVideoContext());
                }
            }
            CreationDslKt.bizData(new ALambdaS482S0200000_9(creationData, this, 268));
            creationData.setPassThroughData(new InfiniPassThroughData(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", null, null, false, 12345, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null));
            C545370LKi.LIZ(creationData, getShortVideoContext().U6);
            interfaceC753170TZoLJJIIJ.LIZIZ(activityLJ, infiniComposer, creationData);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03a9 A[LOOP:0: B:45:0x00ff->B:169:0x03a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026e  */
    @Override // X.InterfaceC696020RBt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJZ(java.lang.Integer r54, org.json.JSONObject r55) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent.LJZ(java.lang.Integer, org.json.JSONObject):void");
    }

    public UnifyRecordAIGCEffectComponent(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = diContainer;
        this.b = lifecycleOwner;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC692890Qzs.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC692690QzY.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC690230Qva.class);
        this.l = C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        C694510R5y<UnifyAIGCEffectState> c694510R5y = new C694510R5y<>();
        this.f13964m = c694510R5y;
        this.n = 20001L;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(837));
        this.s = UGCMonitor.TYPE_PHOTO;
        this.f13965t = "record_button";
        this.z = c694510R5y;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1176));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1175));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f9  */
    @Override // X.C0RBX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vm(java.lang.String r21, java.util.List r22, boolean r23) {
        /*
            r20 = this;
            java.lang.String r0 = "upload_resource"
            r1 = r20
            r1.f13965t = r0
            X.0Qt0 r0 = r1.D0()
            r2 = 1
            if (r0 == 0) goto L6b
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getCurrentEffect()
            if (r0 == 0) goto L6b
            boolean r0 = X.C418540GMn.LIZLLL(r0)
            if (r0 != r2) goto L6b
            r0 = 1
        L1a:
            r5 = 0
            r3 = r22
            if (r0 == 0) goto L6d
            if (r3 == 0) goto L71
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            int r4 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r0)
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>(r0)
            java.util.Iterator r9 = r3.iterator()
        L3a:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r7 = r9.next()
            com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData r7 = (com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData) r7
            kotlin.Pair r6 = new kotlin.Pair
            android.app.Activity r4 = X.C2274291DtI.LJ(r1)
            java.lang.String r0 = r7.LIZ
            android.net.Uri r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJII(r0)
            java.lang.String r4 = X.C453100Hiz.LIZ(r4, r0)
            int r0 = r7.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.<init>(r4, r0)
            java.lang.Object r4 = r6.getFirst()
            java.lang.Object r0 = r6.getSecond()
            r8.put(r4, r0)
            goto L3a
        L6b:
            r0 = 0
            goto L1a
        L6d:
            r1.P0(r5)
            goto L75
        L71:
            r8 = r5
        L72:
            r1.P0(r8)
        L75:
            X.0Qt0 r0 = r1.D0()
            if (r0 == 0) goto Lfd
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = r0.getCurrentEffect()
        L7f:
            if (r4 == 0) goto Lfb
            java.lang.String r6 = r4.getEffectId()
            java.lang.String r7 = r4.getRecId()
            if (r7 != 0) goto L8d
        L8b:
            java.lang.String r7 = "0"
        L8d:
            X.0RSi r0 = r1.C
            if (r0 == 0) goto Lf9
            int r0 = r0.LIZIZ
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L97:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r9 = r1.getShortVideoContext()
            if (r4 == 0) goto Lf7
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r1.getShortVideoContext()
            java.lang.Boolean r10 = X.C0RXB.LIZJ(r0, r4)
        La5:
            java.lang.String r11 = r1.u0()
            java.lang.String r12 = r1.t0()
            if (r4 == 0) goto Lf2
            int r0 = r4.getProvider()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            java.lang.String r15 = X.C418540GMn.LJIIJ(r4)
            java.lang.String r16 = X.C418540GMn.LJJ(r4)
        Lbf:
            int r0 = X.C0GM5.LIZ(r4, r5)
            int r0 = r0 * 1000
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
            if (r4 == 0) goto Lef
            boolean r18 = X.C418540GMn.LJJJLZIJ(r4)
        Lcf:
            if (r3 == 0) goto Lec
            int r0 = r3.size()
            if (r0 <= r2) goto Lec
            java.lang.String r19 = "photo"
        Ld9:
            r14 = r21
            com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils.LJJZZI(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.F = r14
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r1.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            r0.setUploadMethod(r14)
            return
        Lec:
            java.lang.String r19 = "none"
            goto Ld9
        Lef:
            r18 = 0
            goto Lcf
        Lf2:
            r13 = r5
            r15 = r5
            r16 = r5
            goto Lbf
        Lf7:
            r10 = r5
            goto La5
        Lf9:
            r8 = r5
            goto L97
        Lfb:
            r6 = r5
            goto L8b
        Lfd:
            r4 = r5
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent.vm(java.lang.String, java.util.List, boolean):void");
    }

    @Override // X.C0RBX
    public final boolean HX0(String type, String scene, boolean z) throws JSONException {
        boolean zAreEqual;
        C694510R5y c694510R5yU7;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!vU0() || (Intrinsics.areEqual(scene, "record_button_video") && z)) {
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
        if (interfaceC688630Qt0D0 != null && (c694510R5yU7 = interfaceC688630Qt0D0.U7()) != null) {
            zAreEqual = Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && TextUtils.equals(scene, "record_button_photo")) {
            C416440GEl c416440GEl = C416440GEl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyAIGCSyncEffectMode scene: ");
            sb.append(scene);
            sb.append(", type: ");
            sb.append(type);
            sb.append(", panel record not apply");
            C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb));
            return false;
        }
        if (!OW() && !this.p) {
            this.s = type;
            if (vU0()) {
                this.p = true;
                this.r = true;
                C416440GEl c416440GEl2 = C416440GEl.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendStartGenerateMessage recordType: ");
                sb2.append(type);
                sb2.append("， scene: ");
                sb2.append(scene);
                C1G59.LJIILJJIL(c416440GEl2, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb2));
                InterfaceC688630Qt0 interfaceC688630Qt0D02 = D0();
                if (interfaceC688630Qt0D02 != null) {
                    interfaceC688630Qt0D02.Jc("", false);
                }
                try {
                    JSONObject jSONObjectPut = new JSONObject().put("interface", "messageExchange").put("stickerName", "AIGCCreation").put("data", new JSONObject().put("status", "AIGCGenerating").put("record_type", type));
                    IEffectController effectController = getCameraApiComponent().l0().getEffectController();
                    long j = this.n;
                    try {
                        this.n = j + 1;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        effectController.LIZJ(41, 41L, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        getCameraApiComponent().l0().getAudioController().LJFF(C1496380ovx.LIZ("bpea-audio_tools_record_stop_aigc_sync_effect"));
                        this.f13964m.LJI(UnifyAIGCEffectState.AIGC_START);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sendStartGenerateMessage jsonObject: ");
                        sb3.append(jSONObjectPut);
                        C1G59.LJIILJJIL(c416440GEl2, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb3));
                        C416440GEl c416440GEl3 = C416440GEl.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("applyAIGCSyncEffectMode scene: ");
                        sb4.append(scene);
                        sb4.append(", type: ");
                        sb4.append(type);
                        sb4.append(", apply");
                        C1G59.LJIILJJIL(c416440GEl3, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb4));
                        return true;
                    } catch (JSONException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.uni10", "senstgeme", "org/json/JSONException", ProfileManager.VERSION);
                        this.p = false;
                        C416440GEl c416440GEl4 = C416440GEl.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("sendStartGenerateMessage exception: ");
                        sb5.append(e.getMessage());
                        C1G59.LJIILJJIL(c416440GEl4, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb5));
                        C416440GEl c416440GEl5 = C416440GEl.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("applyAIGCSyncEffectMode scene: ");
                        sb6.append(scene);
                        sb6.append(", type: ");
                        sb6.append(type);
                        sb6.append(", not apply");
                        C1G59.LJIILJJIL(c416440GEl5, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb6));
                        return false;
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            }
            C416440GEl c416440GEl52 = C416440GEl.LIZIZ;
            StringBuilder sb62 = StringBuilderCache.get();
            sb62.append("applyAIGCSyncEffectMode scene: ");
            sb62.append(scene);
            sb62.append(", type: ");
            sb62.append(type);
            sb62.append(", not apply");
            C1G59.LJIILJJIL(c416440GEl52, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb62));
            return false;
        }
        C416440GEl c416440GEl6 = C416440GEl.LIZIZ;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("applyAIGCSyncEffectMode scene: ");
        sb7.append(scene);
        sb7.append(", type: ");
        sb7.append(type);
        sb7.append(", has apply");
        C1G59.LJIILJJIL(c416440GEl6, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb7));
        return true;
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
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        C692300Qyv c692300QyvIsRecording2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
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
        sb.append(this.s);
        C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", StringBuilderCache.release(sb));
        InterfaceC692890Qzs interfaceC692890QzsZ02 = z0();
        if (interfaceC692890QzsZ02 != null) {
            interfaceC692890QzsZ02.TL(false);
        }
        this.f13964m.LJI(UnifyAIGCEffectState.AIGC_CANCEL);
        getShortVideoContext().S4 = null;
        this.q = true;
        this.r = false;
        this.p = false;
        if (TextUtils.equals(this.f13965t, "upload_resource")) {
            InterfaceC688630Qt0 interfaceC688630Qt0D02 = D0();
            if (interfaceC688630Qt0D02 != null) {
                currentEffect = interfaceC688630Qt0D02.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (!C0RQX.LJIL(currentEffect) && (interfaceC688630Qt0D0 = D0()) != null) {
                interfaceC688630Qt0D0.M9();
            }
        }
        getCameraApiComponent().gR(new C704130Rcu(true, false, false));
        if (this.a.LIZLLL(InterfaceC683730Ql6.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC683730Ql6.class, new ALambdaS370S0000000_16(21));
        }
        if (this.a.LIZLLL(C0RBV.class)) {
            whenReadyOrThrowInternal(this.a, C0RBV.class, new ALambdaS370S0000000_16(22));
        }
        whenReady(this, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(532));
        whenReady(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(533));
        InterfaceC690730QwO interfaceC690730QwOA0 = A0();
        if (interfaceC690730QwOA0 != null) {
            interfaceC690730QwOA0.eD(false);
        }
        InterfaceC692890Qzs interfaceC692890QzsZ03 = z0();
        if (interfaceC692890QzsZ03 != null && (c692300QyvIsRecording = interfaceC692890QzsZ03.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.FALSE) && !z) {
            this.f13964m.LJI(UnifyAIGCEffectState.DEFAULT);
            C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", "clearRecordData, isRecording: false");
        } else {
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
                    Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII).B41(RecordSettingLogicComponent.class);
                    if (C686960QqJ.LIZ(getShortVideoContext()) && recordSettingLogicComponent != null) {
                        recordSettingLogicComponent.A0(new ALambdaS44S0210000_16(interfaceC690730QwOA02, this, z2, 24));
                    } else {
                        interfaceC690730QwOA02.R7(i, z2);
                    }
                }
            }
            InterfaceC692890Qzs interfaceC692890QzsZ04 = z0();
            if (interfaceC692890QzsZ04 != null) {
                C0R50 c0r50 = new C0R50("aigc effect record reset status");
                c0r50.LIZ = 9;
                c0r50.LJII = false;
                interfaceC692890QzsZ04.a81(c0r50);
                interfaceC692890QzsZ04.isRecording().observe(this.b, new AObjectS350S0200000_16(interfaceC692890QzsZ04, this, 66));
            }
            C1G59.LJIILJJIL(c416440GEl, "UnifyRecordAIGCEffectComponent", "clearRecordData, isRecording: true  trigger stop");
        }
        InterfaceC690730QwO interfaceC690730QwOA03 = A0();
        if (interfaceC690730QwOA03 != null) {
            interfaceC690730QwOA03.Lg();
            interfaceC690730QwOA03.Bh(false);
            interfaceC690730QwOA03.j6(4);
            interfaceC690730QwOA03.gk(true);
            interfaceC690730QwOA03.Tv0(true);
        }
        if (RecordCameraFlowRefactor.LIZJ() && (interfaceC690800QwV = (InterfaceC690800QwV) findReadyComponent(this, InterfaceC690800QwV.class)) != null) {
            interfaceC690800QwV.JN(C0R4U.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0236  */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, java.util.ArrayList] */
    @Override // X.InterfaceC696020RBt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL(boolean r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent.LJJL(boolean, boolean, boolean):void");
    }
}
