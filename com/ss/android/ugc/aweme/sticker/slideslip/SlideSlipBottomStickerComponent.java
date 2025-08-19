package com.ss.android.ugc.aweme.sticker.slideslip;

import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GX3;
import X.C0R03;
import X.C0R1H;
import X.C0RE4;
import X.C0RHL;
import X.C0RHM;
import X.C0ROC;
import X.C0RR0;
import X.C1DWT;
import X.C2274291DtI;
import X.C2276541Dwv;
import X.C3125012y;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680260QfV;
import X.C682580QjF;
import X.C684830Qms;
import X.C684910Qn0;
import X.C692300Qyv;
import X.C699470RPa;
import X.C701330RWe;
import X.C706930RhQ;
import X.HandlerC285110Azi;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC684770Qmm;
import X.InterfaceC685240QnX;
import X.InterfaceC685800QoR;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688380Qsb;
import X.InterfaceC688730QtA;
import X.InterfaceC689590QuY;
import X.InterfaceC691210QxA;
import X.InterfaceC692550QzK;
import X.InterfaceC692890Qzs;
import X.InterfaceC707070Rhe;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.SlideSlipBottomPreloadSizeLeft;
import com.ss.android.ugc.aweme.property.SlideSlipBottomPreloadSizeRight;
import com.ss.android.ugc.aweme.services.composer.camera.EffectCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.ToolsRecordPageComponentsLazyLoadFix;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipFetchStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS60S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SlideSlipBottomStickerComponent extends LogicComponent<C0RHM> implements C0RHM, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] S;
    public String A;
    public long B;
    public final long C;
    public boolean D;
    public final int E;
    public final int F;
    public final int G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12808J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final SlideSlipBottomStickerComponent f12809O;
    public final C692300Qyv P;
    public boolean Q;
    public final Lazy R;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680260QfV g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12810m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C692300Qyv<SlipBottomStatus> f12811t;
    public final Set<String> u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.C0RHM
    public final C692300Qyv LLLLZLLLI() {
        return this.P;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f12809O;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    public final boolean A0() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    public final C0R03 B0() {
        return (C0R03) this.o.getValue(this, S[11]);
    }

    public final InterfaceC692550QzK D0() {
        return (InterfaceC692550QzK) this.p.getValue(this, S[12]);
    }

    public final IStickerMob E0() {
        return (IStickerMob) this.q.getValue(this, S[13]);
    }

    public final InterfaceC685800QoR F0() {
        return (InterfaceC685800QoR) this.f12810m.getValue(this, S[9]);
    }

    @Override // X.C0RHM
    public final boolean H2() {
        if (P0().getCurrentPanelStatus() == SlipBottomStatus.GONE) {
            return true;
        }
        return false;
    }

    public final InterfaceC692890Qzs I0() {
        return (InterfaceC692890Qzs) this.f.getValue(this, S[2]);
    }

    @Override // X.C0RHM
    public final boolean LJIILJJIL() {
        if (P0().getCurrentPanelStatus() != SlipBottomStatus.GONE) {
            return true;
        }
        return false;
    }

    public final InterfaceC684500QmL N0() {
        return (InterfaceC684500QmL) this.h.getValue(this, S[4]);
    }

    public final InterfaceC687510QrC O0() {
        return (InterfaceC687510QrC) this.n.getValue(this, S[10]);
    }

    public final SlideSlipBottomStickerScene P0() {
        return (SlideSlipBottomStickerScene) this.f12808J.getValue();
    }

    public final SlideSlipStickerSourceManager Q0() {
        return (SlideSlipStickerSourceManager) this.K.getValue();
    }

    public final C0RHL T0() {
        return (C0RHL) this.g.getValue(this, S[3]);
    }

    @Override // X.C0RHM
    public final boolean Z() {
        if (P0().getCurrentPanelStatus() == SlipBottomStatus.HORIZONTAL) {
            return true;
        }
        return false;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, S[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        IPM.LIZ.getClass();
        IPM.LIZIZ("tool_perf_record_open_prop_slide_panel", "cancel_reason_page_back");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        X0(Z());
    }

    public final InterfaceC689590QuY u0() {
        return (InterfaceC689590QuY) this.l.getValue(this, S[8]);
    }

    public final InterfaceC707070Rhe x0() {
        return (InterfaceC707070Rhe) this.r.getValue(this, S[14]);
    }

    public final InterfaceC688380Qsb z0() {
        return (InterfaceC688380Qsb) this.i.getValue(this, S[5]);
    }

    public final void U0() {
        C0RHL c0rhlT0 = T0();
        if (c0rhlT0 != null) {
            c0rhlT0.Jc("slide_up", true);
        }
        Bd(SlipBottomStatus.GONE, false, true, false, "slide_up", SlipFetchStatus.NONE, null, null, false);
        this.w = true;
    }

    public final void V0() {
        boolean z;
        C0ROC c0rocA;
        if (this.x) {
            return;
        }
        C0RHL c0rhlT0 = T0();
        C0ROC c0rocA2 = null;
        if (c0rhlT0 != null && c0rhlT0.A() != null) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        if (z) {
            C0RHL c0rhlT02 = T0();
            if (c0rhlT02 != null && (c0rocA = c0rhlT02.A()) != null) {
                c0rocA.prepare();
            }
            SlideSlipBottomStickerScene slideSlipBottomStickerSceneP0 = P0();
            C0RHL c0rhlT03 = T0();
            if (c0rhlT03 != null) {
                c0rocA2 = c0rhlT03.A();
            }
            slideSlipBottomStickerSceneP0.setStickerView(c0rocA2);
        }
    }

    @Override // X.C0RHM
    public final boolean m2() {
        if (P0().getCurrentPanelStatus() == SlipBottomStatus.HORIZONTAL) {
            if (!Intrinsics.areEqual(this.A, "auto_open") || P0().isStickerIconCancelRootVisible()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (Z() && this.v) {
            C0GX3 c0gx3 = (C0GX3) this.L.getValue();
            if (c0gx3 != null) {
                c0gx3.LJJIJIIJIL((C0GR3) this.M.getValue());
            }
            this.v = false;
        }
    }

    public final boolean t0() {
        boolean zBooleanValue;
        CameraComposer camera;
        Effect effect;
        Boolean showStickerPanel;
        EffectCompat effectCompat;
        CameraComposer camera2;
        if (SlideSlipBottomStickerExperiment.LIZIZ().LIZ()) {
            return true;
        }
        Creation creation = getShortVideoContext().U6;
        Effect effect2 = null;
        if (creation != null && (camera2 = creation.getCamera()) != null) {
            effect2 = camera2.getEffect();
        }
        if ((effect2 instanceof EffectCompat) && (effectCompat = (EffectCompat) effect2) != null && Intrinsics.areEqual(effectCompat.getAutoOpenSlideSlipPanel(), Boolean.TRUE)) {
            return true;
        }
        Creation creation2 = getShortVideoContext().U6;
        if (creation2 != null && (camera = creation2.getCamera()) != null && (effect = camera.getEffect()) != null && (showStickerPanel = effect.getShowStickerPanel()) != null) {
            zBooleanValue = showStickerPanel.booleanValue();
        } else {
            zBooleanValue = getShortVideoContext().V;
        }
        if (zBooleanValue) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean W0() {
        InterfaceC687510QrC interfaceC687510QrCO0;
        MutableLiveData<Boolean> mutableLiveDataGy;
        MutableLiveData<Boolean> mutableLiveDataAa1;
        InterfaceC689590QuY interfaceC689590QuYU0 = u0();
        if ((interfaceC689590QuYU0 == null || !interfaceC689590QuYU0.p70()) && ((interfaceC687510QrCO0 = O0()) == null || !interfaceC687510QrCO0.lD0())) {
            return false;
        }
        InterfaceC692550QzK interfaceC692550QzKD0 = D0();
        if (interfaceC692550QzKD0 != null && (mutableLiveDataAa1 = interfaceC692550QzKD0.Aa1()) != null && Intrinsics.areEqual(mutableLiveDataAa1.getValue(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC692550QzK interfaceC692550QzKD02 = D0();
        if ((interfaceC692550QzKD02 != null && (mutableLiveDataGy = interfaceC692550QzKD02.Gy()) != null && Intrinsics.areEqual(mutableLiveDataGy.getValue(), Boolean.TRUE)) || ((Boolean) I0().isRecording().getValue()).booleanValue() || Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "duet") || ((C0R1H) this.e.getValue(this, S[1])).Of1().isExposureSeekBarShowing() || getShortVideoContext().x2 == 5) {
            return false;
        }
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class);
        if (interfaceC691210QxA == null || !interfaceC691210QxA.aa1()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "stickerComponent", "getStickerComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "dockBarApiComponent", "getDockBarApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "dockBarSlotApiComponent", "getDockBarSlotApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/v3/RecordDockBarSlotApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "speedApiComponent", "getSpeedApiComponent()Lcom/ss/android/ugc/gamora/recorder/speed/SpeedApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "newBottomTabRootApi", "getNewBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "iSmartScanApi", "getISmartScanApi()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "iStickerMob", "getIStickerMob()Lcom/ss/android/ugc/aweme/sticker/mob/IStickerMob;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "commerceApiComponent", "getCommerceApiComponent()Lcom/ss/android/ugc/gamora/recorder/commerce/CommerceApiComponent;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(SlideSlipBottomStickerComponent.class, "activityMayNull", "getActivityMayNull()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl16);
        S = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0244 A[PHI: r15
      0x0244: PHI (r15v3 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource) = 
      (r15v1 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
      (r15v1 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
      (r15v7 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
     binds: [B:127:0x029c, B:135:0x02bc, B:110:0x0242] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0294 A[PHI: r15
      0x0294: PHI (r15v1 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource) = 
      (r15v0 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
      (r15v7 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
     binds: [B:102:0x0212, B:110:0x0242] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, kotlin.Unit] */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent.onCreate():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UIConfig s0() {
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_16;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        boolean zLJIIIZ = C0RE4.LJIIIZ(shortVideoContext);
        boolean z = C0RR0.LIZ;
        boolean z2 = C0RR0.LIZIZ;
        boolean z3 = C684830Qms.LIZIZ;
        int i = C3125012y.LIZ;
        int iIntValue = ((Number) SlideSlipBottomPreloadSizeLeft.LIZ.getValue()).intValue();
        int iIntValue2 = ((Number) SlideSlipBottomPreloadSizeRight.LIZ.getValue()).intValue();
        boolean z4 = C699470RPa.LIZ;
        if (C699470RPa.LIZLLL) {
            aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(380);
        } else {
            aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(381);
        }
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_162 = aFLambdaS371S0000000_16;
        return new UIConfig(AFLambdaS314S0000000_16.get$arr$(703), AFLambdaS314S0000000_16.get$arr$(705), AFLambdaS314S0000000_16.get$arr$(706), AFLambdaS314S0000000_16.get$arr$(707), AFLambdaS314S0000000_16.get$arr$(708), AFLambdaS314S0000000_16.get$arr$(709), new ALambdaS60S0010000_16(zLJIIIZ, 6), AFLambdaS314S0000000_16.get$arr$(679), AFLambdaS314S0000000_16.get$arr$(680), AFLambdaS314S0000000_16.get$arr$(681), AFLambdaS314S0000000_16.get$arr$(682), AFLambdaS314S0000000_16.get$arr$(683), null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, new ALambdaS60S0010000_16(zLJIIIZ, 3), 0 == true ? 1 : 0, new ALambdaS60S0010000_16(zLJIIIZ, 4), AFLambdaS314S0000000_16.get$arr$(684), AFLambdaS305S0000000_9.get$arr$(624), AFLambdaS314S0000000_16.get$arr$(685), AFLambdaS314S0000000_16.get$arr$(686), AFLambdaS305S0000000_9.get$arr$(625), 0 == true ? 1 : 0, new ALambdaS847S0100000_16(this, 849), AFLambdaS314S0000000_16.get$arr$(687), AFLambdaS314S0000000_16.get$arr$(688), AFLambdaS314S0000000_16.get$arr$(689), AFLambdaS314S0000000_16.get$arr$(690), AFLambdaS314S0000000_16.get$arr$(691), AFLambdaS314S0000000_16.get$arr$(692), 0 == true ? 1 : 0, AFLambdaS314S0000000_16.get$arr$(693), 0 == true ? 1 : 0, 0 == true ? 1 : 0, new ALambdaS847S0100000_16(this, 850), AFLambdaS314S0000000_16.get$arr$(694), AFLambdaS314S0000000_16.get$arr$(695), AFLambdaS314S0000000_16.get$arr$(696), AFLambdaS314S0000000_16.get$arr$(697), z, z2, z3, z4, aFLambdaS371S0000000_162, 300, iIntValue, iIntValue2, 0, i, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, AFLambdaS314S0000000_16.get$arr$(698), AFLambdaS314S0000000_16.get$arr$(699), 0 == true ? 1 : 0, AFLambdaS314S0000000_16.get$arr$(700), AFLambdaS314S0000000_16.get$arr$(701), 0 == true ? 1 : 0, AFLambdaS314S0000000_16.get$arr$(702), new ALambdaS60S0010000_16(zLJIIIZ, 5), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, new ALambdaS847S0100000_16(this, 851), 0 == true ? 1 : 0, AFLambdaS314S0000000_16.get$arr$(704), -2139000832, -1613756914, 49124);
    }

    @Override // X.C0RHM
    public final void LJLIIL(String str) {
        ((IActionConfig) this.I.getValue()).LJLIIL("left");
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        P0().provideRotateViews(provider);
    }

    @Override // X.C0RHM
    public final void LLLLLLL(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
        Bd(SlipBottomStatus.GONE, false, true, false, enterMethod, SlipFetchStatus.NONE, null, null, false);
    }

    public final void X0(boolean z) {
        if (z && !this.v && P0().getActivity() != null) {
            C0GX3 c0gx3 = (C0GX3) this.L.getValue();
            if (c0gx3 != null) {
                c0gx3.LJL((C0GR3) this.M.getValue());
            }
            this.v = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(boolean z) {
        String strP1;
        boolean z2;
        InterfaceC685240QnX interfaceC685240QnX;
        InterfaceC687510QrC interfaceC687510QrCO0;
        InterfaceC685240QnX interfaceC685240QnX2;
        if (ToolsRecordPageComponentsLazyLoadFix.LIZ() && this.c.LIZLLL(InterfaceC685240QnX.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC685240QnX.class, new ALambdaS26S0010000_16(z, 63));
        }
        if (z) {
            InterfaceC689590QuY interfaceC689590QuYU0 = u0();
            if (interfaceC689590QuYU0 != null) {
                interfaceC689590QuYU0.n7(false);
            }
            InterfaceC689590QuY interfaceC689590QuYU02 = u0();
            if (interfaceC689590QuYU02 != null) {
                interfaceC689590QuYU02.ke(false);
            }
            InterfaceC685800QoR interfaceC685800QoRF0 = F0();
            if (interfaceC685800QoRF0 != null) {
                interfaceC685800QoRF0.eo(false);
            }
            InterfaceC685800QoR interfaceC685800QoRF02 = F0();
            if (interfaceC685800QoRF02 != null) {
                interfaceC685800QoRF02.Ng0(false);
            }
            this.z = true;
            if (!ToolsRecordPageComponentsLazyLoadFix.LIZ() && (interfaceC685240QnX2 = (InterfaceC685240QnX) this.k.getValue(this, S[7])) != null) {
                interfaceC685240QnX2.tc1(-((int) UIUtils.dip2Px(56.0f)), false);
            }
            InterfaceC707070Rhe interfaceC707070RheX0 = x0();
            if (interfaceC707070RheX0 != null) {
                interfaceC707070RheX0.Mh0(-UIUtils.dip2Px(C2274291DtI.LJ(this), 52.0f));
                return;
            }
            return;
        }
        if (!this.z || !((C682580QjF) N0().RP().getValue()).LIZ) {
            return;
        }
        this.z = false;
        InterfaceC689590QuY interfaceC689590QuYU03 = u0();
        if (interfaceC689590QuYU03 == null || (strP1 = interfaceC689590QuYU03.P1()) == null) {
            strP1 = "";
        }
        if (FamiliarRecordPageUtil.LJIIJJI(strP1) || ((interfaceC687510QrCO0 = O0()) != null && interfaceC687510QrCO0.V91(null))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getShortVideoContext().LIZLLL().size() <= 0) {
            if (z2) {
                InterfaceC689590QuY interfaceC689590QuYU04 = u0();
                if (interfaceC689590QuYU04 != null) {
                    interfaceC689590QuYU04.ke(true);
                }
                InterfaceC685800QoR interfaceC685800QoRF03 = F0();
                if (interfaceC685800QoRF03 != null) {
                    interfaceC685800QoRF03.Ng0(true);
                }
            } else {
                InterfaceC689590QuY interfaceC689590QuYU05 = u0();
                if (interfaceC689590QuYU05 != null) {
                    interfaceC689590QuYU05.n7(true);
                }
                InterfaceC685800QoR interfaceC685800QoRF04 = F0();
                if (interfaceC685800QoRF04 != null) {
                    interfaceC685800QoRF04.eo(true);
                }
            }
        } else if (z2) {
            InterfaceC689590QuY interfaceC689590QuYU06 = u0();
            if (interfaceC689590QuYU06 != null) {
                interfaceC689590QuYU06.LLILZLL();
            }
            InterfaceC685800QoR interfaceC685800QoRF05 = F0();
            if (interfaceC685800QoRF05 != null) {
                interfaceC685800QoRF05.LLILZLL();
            }
        }
        if (!ToolsRecordPageComponentsLazyLoadFix.LIZ() && (interfaceC685240QnX = (InterfaceC685240QnX) this.k.getValue(this, S[7])) != null) {
            interfaceC685240QnX.tc1(-((int) UIUtils.dip2Px(16.0f)), false);
        }
        InterfaceC707070Rhe interfaceC707070RheX02 = x0();
        if (interfaceC707070RheX02 == null) {
            return;
        }
        interfaceC707070RheX02.Mh0(-UIUtils.dip2Px(C2274291DtI.LJ(this), 0.0f));
    }

    public SlideSlipBottomStickerComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.g = new C680260QfV(diContainer);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC688380Qsb.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC684770Qmm.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC685240QnX.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.f12810m = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0R03.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC692550QzK.class);
        this.q = C680170QfM.LIZIZ(diContainer, IStickerMob.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC707070Rhe.class);
        this.s = C680170QfM.LIZIZ(diContainer, Activity.class);
        C692300Qyv<SlipBottomStatus> c692300Qyv = new C692300Qyv<>(SlipBottomStatus.GONE);
        this.f12811t = c692300Qyv;
        this.u = new LinkedHashSet();
        this.A = "";
        this.C = 1000L;
        this.E = C2276541Dwv.LIZIZ();
        this.F = C2276541Dwv.LIZJ();
        this.G = C2276541Dwv.LIZ();
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 852));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 859));
        this.f12808J = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 855));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 858));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 853));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 848));
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(477));
        this.f12809O = this;
        this.P = c692300Qyv;
        this.Q = true;
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(710));
    }

    public final void Z0(PresetResource presetResource, SlipBottomStatus slipBottomStatus, SlipEffect slipEffect, SlipFetchStatus slipFetchStatus, String str, boolean z, boolean z2, boolean z3) {
        int i;
        IStickerMob iStickerMobE0;
        C0RHL c0rhlT0;
        C0ROC c0rocA;
        ToolsLogUtil.d(C1DWT.LIZIZ, "SlideSlipBottomStickerComponent", "showHorizontalStickerView");
        this.A = str;
        C0RHL c0rhlT02 = T0();
        if (c0rhlT02 != null && (c0rocA = c0rhlT02.A()) != null) {
            c0rocA.rb(false);
        }
        V0();
        if (this.c.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.c, C0RHL.class, new ALambdaS900S0100000_16(this, 861));
        }
        this.y = true;
        if (z2) {
            i = 0;
        } else {
            i = -1;
        }
        P0().showSlideSlip(z, i, slipBottomStatus, z3, true, AFLambdaS305S0000000_9.get$arr$(630));
        if (slipFetchStatus != SlipFetchStatus.FETCH && P0().getStateView() != CommonUiState.ERROR) {
            if (slipFetchStatus == SlipFetchStatus.SCROLL) {
                BaseStickerSourceManager.LJJIIJZLJL(Q0(), slipEffect, false, str, Intrinsics.areEqual(str, "click_tap"), false, 38);
            }
        } else {
            Q0().LJJIJIIJIL(str, presetResource);
        }
        InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) this.j.getValue(this, S[6]);
        if (interfaceC684770Qmm != null) {
            interfaceC684770Qmm.Ts0(false);
        }
        InterfaceC688380Qsb interfaceC688380QsbZ0 = z0();
        if (interfaceC688380QsbZ0 != null) {
            interfaceC688380QsbZ0.td0(8);
        }
        if (!SlideSlipBottomStickerExperiment.LJ()) {
            InterfaceC688380Qsb interfaceC688380QsbZ02 = z0();
            if (interfaceC688380QsbZ02 != null) {
                interfaceC688380QsbZ02.Ty0(8);
            }
        } else {
            InterfaceC688380Qsb interfaceC688380QsbZ03 = z0();
            if (interfaceC688380QsbZ03 != null) {
                interfaceC688380QsbZ03.sM(8);
            }
        }
        try {
            if (str.length() > 0 && ((Intrinsics.areEqual(str, "click_entrance") || Intrinsics.areEqual(str, "slide_up")) && (c0rhlT0 = T0()) != null)) {
                SlideSlipBottomStickerComponentKt.LIZIZ(c0rhlT0, C2274291DtI.LJ(this));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.sli42", "trsnat3toa", "java/lang/Exception", ProfileManager.VERSION);
        }
        X0(true);
        if (str.length() > 0 && !Intrinsics.areEqual(str, "recover")) {
            SlideSlipMob.LJFF(getShortVideoContext(), str);
        }
        if (str.length() > 0 && (iStickerMobE0 = E0()) != null) {
            IStickerMob.DefaultImpls.mobPropPanelShow$default(iStickerMobE0, "slide_bar", str, null, 4, null);
        }
    }

    @Override // X.C0RHM
    public final void Bd(SlipBottomStatus willStatus, boolean z, boolean z2, boolean z3, String enterMethod, SlipFetchStatus fetchStatus, SlipEffect slipEffect, PresetResource presetResource, boolean z4) {
        int i;
        IStickerMob iStickerMobE0;
        HandlerC285110Azi handlerC285110AziC;
        CameraComposer camera;
        Effect effect;
        EffectCompat effectCompat;
        CameraComposer camera2;
        C0ROC c0rocA;
        CameraComposer camera3;
        Effect effect2;
        Intrinsics.checkNotNullParameter(willStatus, "willStatus");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(fetchStatus, "fetchStatus");
        this.Q = false;
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSlideSlipStickerView:willStatus:");
        sb.append(willStatus);
        sb.append(";fetchStatus:");
        sb.append(fetchStatus);
        sb.append(";enterMethod:");
        sb.append(enterMethod);
        sb.append(";resource:");
        sb.append(presetResource);
        ToolsLogUtil.i(c1dwt, "SlideSlipBottomStickerComponent", StringBuilderCache.release(sb));
        if ((getShortVideoContext().n4 || C701330RWe.LJJJ(getShortVideoContext())) && willStatus != SlipBottomStatus.GONE) {
            ToolsLogUtil.i(c1dwt, "SlideSlipBottomStickerComponent", "showSlideSlipStickerView return1");
            return;
        }
        if (willStatus == P0().getCurrentPanelStatus()) {
            ToolsLogUtil.i(c1dwt, "SlideSlipBottomStickerComponent", "showSlideSlipStickerView return2");
            return;
        }
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (camera3 = creation.getCamera()) != null && (effect2 = camera3.getEffect()) != null && Intrinsics.areEqual(effect2.getAlwaysShowPanel(), Boolean.TRUE) && willStatus == SlipBottomStatus.GONE && !z4) {
            return;
        }
        this.A = enterMethod;
        int i2 = C684910Qn0.LIZ[willStatus.ordinal()];
        boolean z5 = true;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    a1(false);
                    if (enterMethod.length() > 0) {
                        SlideSlipMob.LIZJ(getShortVideoContext(), enterMethod, P0().getCurrentChooseEffect());
                    }
                    P0().closeSlideSlip(-1, willStatus, AFLambdaS305S0000000_9.get$arr$(629), z, true);
                    C0RHL c0rhlT0 = T0();
                    if (c0rhlT0 != null && (c0rocA = c0rhlT0.A()) != null) {
                        c0rocA.rb(true);
                    }
                    Q0().clearAutoAddToHot();
                    if (z2) {
                        InterfaceC688380Qsb interfaceC688380QsbZ0 = z0();
                        if (interfaceC688380QsbZ0 != null) {
                            interfaceC688380QsbZ0.td0(0);
                        }
                        InterfaceC688380Qsb interfaceC688380QsbZ02 = z0();
                        if (interfaceC688380QsbZ02 != null) {
                            interfaceC688380QsbZ02.Ty0(0);
                        }
                        InterfaceC688380Qsb interfaceC688380QsbZ03 = z0();
                        if (interfaceC688380QsbZ03 != null) {
                            interfaceC688380QsbZ03.sM(0);
                        }
                        InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) this.j.getValue(this, S[6]);
                        if (interfaceC684770Qmm != null) {
                            interfaceC684770Qmm.Ts0(true);
                        }
                        if (getShortVideoContext().LIZLLL().size() == 0) {
                            InterfaceC689590QuY interfaceC689590QuYU0 = u0();
                            if (interfaceC689590QuYU0 != null) {
                                interfaceC689590QuYU0.LJJJLIIL(true);
                            }
                            InterfaceC685800QoR interfaceC685800QoRF0 = F0();
                            if (interfaceC685800QoRF0 != null) {
                                interfaceC685800QoRF0.LJJJLIIL(true);
                            }
                        }
                    }
                    if (this.v) {
                        C0GX3 c0gx3 = (C0GX3) this.L.getValue();
                        if (c0gx3 != null) {
                            c0gx3.LJJIJIIJIL((C0GR3) this.M.getValue());
                        }
                        this.v = false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Z0(presetResource, willStatus, slipEffect, fetchStatus, enterMethod, z, z3, false);
            }
        } else {
            this.y = true;
            if (fetchStatus != SlipFetchStatus.FETCH && P0().getStateView() != CommonUiState.ERROR) {
                if (fetchStatus == SlipFetchStatus.SCROLL) {
                    BaseStickerSourceManager.LJJIIJZLJL(Q0(), slipEffect, false, enterMethod, Intrinsics.areEqual(enterMethod, "click_tap"), false, 38);
                }
            } else {
                Q0().LJJIJIIJIL(enterMethod, presetResource);
            }
            if (z3) {
                i = 0;
            } else {
                i = -1;
            }
            P0().showSlideSlip(z, i, willStatus, false, true, AFLambdaS305S0000000_9.get$arr$(630));
            InterfaceC688380Qsb interfaceC688380QsbZ04 = z0();
            if (interfaceC688380QsbZ04 != null) {
                interfaceC688380QsbZ04.td0(0);
            }
            InterfaceC688380Qsb interfaceC688380QsbZ05 = z0();
            if (interfaceC688380QsbZ05 != null) {
                interfaceC688380QsbZ05.Ty0(0);
            }
            InterfaceC688380Qsb interfaceC688380QsbZ06 = z0();
            if (interfaceC688380QsbZ06 != null) {
                interfaceC688380QsbZ06.sM(0);
            }
            InterfaceC684770Qmm interfaceC684770Qmm2 = (InterfaceC684770Qmm) this.j.getValue(this, S[6]);
            if (interfaceC684770Qmm2 != null) {
                interfaceC684770Qmm2.Ts0(true);
            }
            InterfaceC689590QuY interfaceC689590QuYU02 = u0();
            if (interfaceC689590QuYU02 != null) {
                interfaceC689590QuYU02.LJJJLIIL(false);
            }
            InterfaceC685800QoR interfaceC685800QoRF02 = F0();
            if (interfaceC685800QoRF02 != null) {
                interfaceC685800QoRF02.LJJJLIIL(false);
            }
            a1(false);
            if (enterMethod.length() > 0 && !Intrinsics.areEqual(enterMethod, "recover")) {
                SlideSlipMob.LJFF(getShortVideoContext(), enterMethod);
            }
            if (enterMethod.length() > 0 && (iStickerMobE0 = E0()) != null) {
                IStickerMob.DefaultImpls.mobPropPanelShow$default(iStickerMobE0, "slide_bar_null", enterMethod, null, 4, null);
            }
            EffectPlatformExtension.LJ("sliding_effect_panel");
        }
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (willStatus == SlipBottomStatus.GONE) {
            z5 = false;
        }
        shortVideoContext.R6 = z5;
        this.f12811t.LJFF(willStatus);
        Creation creation2 = getShortVideoContext().U6;
        if (creation2 != null && (camera = creation2.getCamera()) != null && (effect = camera.getEffect()) != null && Intrinsics.areEqual(effect.getAutoApply(), Boolean.TRUE)) {
            Creation creation3 = getShortVideoContext().U6;
            Effect effect3 = null;
            if (creation3 != null && (camera2 = creation3.getCamera()) != null) {
                effect3 = camera2.getEffect();
            }
            if ((effect3 instanceof EffectCompat) && (effectCompat = (EffectCompat) effect3) != null && Intrinsics.areEqual(effectCompat.getAutoOpenSlideSlipPanel(), Boolean.TRUE)) {
                Q0().getObserveHotChangeData().observe(this, new AObjectS286S0100000_16(this, 414));
                return;
            }
        }
        C0RHL c0rhlT02 = T0();
        if (c0rhlT02 == null || (handlerC285110AziC = c0rhlT02.C()) == null) {
            return;
        }
        handlerC285110AziC.postDelayed(new Runnable() { // from class: X.0RhZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Q = true;
            }
        }, 2000L);
    }
}
