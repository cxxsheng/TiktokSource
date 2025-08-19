package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GX3;
import X.C0R03;
import X.C0R1H;
import X.C0RHL;
import X.C0RHN;
import X.C0ROC;
import X.C0UAZ;
import X.C2274291DtI;
import X.C2276541Dwv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680280QfX;
import X.C682580QjF;
import X.C692300Qyv;
import X.C700060RRh;
import X.C707170Rho;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC684770Qmm;
import X.InterfaceC685240QnX;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688380Qsb;
import X.InterfaceC688730QtA;
import X.InterfaceC689590QuY;
import X.InterfaceC691210QxA;
import X.InterfaceC692550QzK;
import X.InterfaceC692890Qzs;
import X.InterfaceC706950RhS;
import X.InterfaceC707070Rhe;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.ToolsRecordPageComponentsLazyLoadFix;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipFetchStatus;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordSlideEffectComponent extends LogicComponent<C0RHN> implements C0RHN, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] P;
    public long A;
    public final long B;
    public boolean C;
    public final int D;
    public final int E;
    public final int F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12824J;
    public final RecordSlideEffectComponent K;
    public final C692300Qyv L;
    public final Lazy M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f12825O;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C707170Rho d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680280QfX h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12826m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f12827t;
    public final C692300Qyv<SlipBottomStatus> u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.C0RHN
    public final C692300Qyv LLLLZLLLI() {
        return this.L;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.K;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    public final boolean A0() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    public final C0R03 B0() {
        return (C0R03) this.p.getValue(this, P[11]);
    }

    public final InterfaceC692550QzK D0() {
        return (InterfaceC692550QzK) this.q.getValue(this, P[12]);
    }

    public final InterfaceC685800QoR E0() {
        return (InterfaceC685800QoR) this.n.getValue(this, P[9]);
    }

    public final InterfaceC692890Qzs F0() {
        return (InterfaceC692890Qzs) this.g.getValue(this, P[2]);
    }

    @Override // X.C0RHN
    public final boolean H2() {
        if (I0().f12821t == SlipBottomStatus.GONE) {
            return true;
        }
        return false;
    }

    public final C707170Rho I0() {
        return (C707170Rho) this.H.getValue();
    }

    @Override // X.C0RHN
    public final boolean LJIILJJIL() {
        if (I0().f12821t != SlipBottomStatus.GONE) {
            return true;
        }
        return false;
    }

    public final InterfaceC684500QmL N0() {
        return (InterfaceC684500QmL) this.i.getValue(this, P[4]);
    }

    public final InterfaceC687510QrC O0() {
        return (InterfaceC687510QrC) this.o.getValue(this, P[10]);
    }

    public final InterfaceC706950RhS P0() {
        return (InterfaceC706950RhS) this.l.getValue(this, P[7]);
    }

    public final C0RHL Q0() {
        return (C0RHL) this.h.getValue(this, P[3]);
    }

    @Override // X.C0RHN
    public final boolean Z() {
        if (I0().f12821t == SlipBottomStatus.HORIZONTAL) {
            return true;
        }
        return false;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, P[0]);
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
        W0(Z());
    }

    public final InterfaceC689590QuY u0() {
        return (InterfaceC689590QuY) this.f12826m.getValue(this, P[8]);
    }

    public final InterfaceC707070Rhe x0() {
        return (InterfaceC707070Rhe) this.s.getValue(this, P[14]);
    }

    public final InterfaceC688380Qsb z0() {
        return (InterfaceC688380Qsb) this.j.getValue(this, P[5]);
    }

    public final void T0() {
        C0RHL c0rhlQ0 = Q0();
        if (c0rhlQ0 != null) {
            c0rhlQ0.Jc("slide_up", true);
        }
        Bd(SlipBottomStatus.GONE, false, true, false, "slide_up", SlipFetchStatus.NONE, null, null, false);
        this.w = true;
    }

    @Override // X.C0RHN
    public final boolean m2() {
        if (I0().f12821t != SlipBottomStatus.HORIZONTAL) {
            return false;
        }
        if (Intrinsics.areEqual(P0().JO0().LJJI, "auto_open")) {
            View view = I0().C1;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancelRoot");
                view = null;
            }
            if (view.getVisibility() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (Z() && this.v) {
            C0GX3 c0gx3 = (C0GX3) this.I.getValue();
            if (c0gx3 != null) {
                c0gx3.LJJIJIIJIL((C0GR3) this.f12824J.getValue());
            }
            this.v = false;
        }
    }

    public final void U0() {
        boolean z;
        View viewZo;
        ViewParent parent;
        C0ROC c0rocA;
        if (this.x) {
            return;
        }
        C0RHL c0rhlQ0 = Q0();
        C0ROC c0rocA2 = null;
        if (c0rhlQ0 != null && c0rhlQ0.A() != null) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        if (z) {
            C0RHL c0rhlQ02 = Q0();
            if (c0rhlQ02 != null && (c0rocA = c0rhlQ02.A()) != null) {
                c0rocA.prepare();
            }
            C707170Rho c707170RhoI0 = I0();
            C0RHL c0rhlQ03 = Q0();
            if (c0rhlQ03 != null) {
                c0rocA2 = c0rhlQ03.A();
            }
            c707170RhoI0.u1 = c0rocA2;
            if (c0rocA2 != null && (viewZo = c0rocA2.zo()) != null && (parent = viewZo.getParent()) != null) {
                c707170RhoI0.p1 = (ViewGroup) parent;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean V0() {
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
        if ((interfaceC692550QzKD02 != null && (mutableLiveDataGy = interfaceC692550QzKD02.Gy()) != null && Intrinsics.areEqual(mutableLiveDataGy.getValue(), Boolean.TRUE)) || ((Boolean) F0().isRecording().getValue()).booleanValue() || Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "duet") || ((C0R1H) this.f.getValue(this, P[1])).Of1().isExposureSeekBarShowing() || getShortVideoContext().x2 == 5) {
            return false;
        }
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class);
        if (interfaceC691210QxA == null || !interfaceC691210QxA.aa1()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordSlideEffectComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "stickerComponent", "getStickerComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "dockBarApiComponent", "getDockBarApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "dockBarSlotApiComponent", "getDockBarSlotApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/v3/RecordDockBarSlotApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "slideLogicApi", "getSlideLogicApi()Lcom/ss/android/ugc/aweme/sticker/slideslip/refactor/RecordSlideLogicApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "newBottomTabRootApi", "getNewBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "iSmartScanApi", "getISmartScanApi()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "iStickerMob", "getIStickerMob()Lcom/ss/android/ugc/aweme/sticker/mob/IStickerMob;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "commerceApiComponent", "getCommerceApiComponent()Lcom/ss/android/ugc/gamora/recorder/commerce/CommerceApiComponent;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(RecordSlideEffectComponent.class, "activityMayNull", "getActivityMayNull()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl16);
        P = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s0() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideEffectComponent.s0():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02ec A[PHI: r0
      0x02ec: PHI (r0v51 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource) = 
      (r0v39 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
      (r0v39 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
      (r0v55 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
     binds: [B:145:0x0345, B:153:0x0365, B:128:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x033d A[PHI: r0
      0x033d: PHI (r0v39 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource) = 
      (r0v38 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
      (r0v55 com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource)
     binds: [B:120:0x02b9, B:128:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v77, types: [T, kotlin.Unit] */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideEffectComponent.onCreate():void");
    }

    @Override // X.C0RHN
    public final void LLLLLLL(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Bd(SlipBottomStatus.GONE, false, true, false, enterMethod, SlipFetchStatus.NONE, null, null, false);
    }

    public final void W0(boolean z) {
        if (z && !this.v && I0().getActivity() != null) {
            C0GX3 c0gx3 = (C0GX3) this.I.getValue();
            if (c0gx3 != null) {
                c0gx3.LJL((C0GR3) this.f12824J.getValue());
            }
            this.v = true;
        }
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        C707170Rho c707170RhoI0 = I0();
        c707170RhoI0.getClass();
        View view = c707170RhoI0.y1;
        if (view != null) {
            provider.invoke(CollectionsKt__CollectionsKt.mutableListOf(view));
        } else {
            c707170RhoI0.d = provider;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0(C682580QjF c682580QjF) {
        boolean z;
        Creation creation;
        CameraComposer camera;
        Effect effect;
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) ObjectContainerExtensionsKt.LIZ(this.c, InterfaceC685810QoS.class);
        if (interfaceC685810QoS != null && interfaceC685810QoS.LJJII()) {
            z = true;
        } else {
            z = false;
        }
        if (c682580QjF.LIZ) {
            if (this.y && this.w && !z) {
                if (((Boolean) F0().isRecording().getValue()).booleanValue()) {
                    Bd(SlipBottomStatus.GONE, false, true, false, "recover", SlipFetchStatus.NONE, null, null, false);
                    this.w = true;
                    return;
                }
                C0RHL c0rhlQ0 = Q0();
                if ((c0rhlQ0 != null && C700060RRh.LIZLLL(c0rhlQ0) != null) || Intrinsics.areEqual(I0().p, C0UAZ.LIZ) || ((creation = getShortVideoContext().U6) != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null && Intrinsics.areEqual(effect.getAlwaysShowPanel(), Boolean.TRUE))) {
                    Bd(SlipBottomStatus.HORIZONTAL, false, true, false, "recover", SlipFetchStatus.SCROLL, null, null, false);
                    this.w = false;
                    return;
                }
                Bd(SlipBottomStatus.GONE, false, true, false, "recover", SlipFetchStatus.NONE, null, null, false);
                if (getShortVideoContext().LIZLLL().size() == 0) {
                    InterfaceC689590QuY interfaceC689590QuYU0 = u0();
                    if (interfaceC689590QuYU0 != null) {
                        interfaceC689590QuYU0.LJJJLIIL(true);
                    }
                    InterfaceC685800QoR interfaceC685800QoRE0 = E0();
                    if (interfaceC685800QoRE0 != null) {
                        interfaceC685800QoRE0.LJJJLIIL(true);
                    }
                }
                this.w = false;
                return;
            }
            return;
        }
        if (!LJIILJJIL()) {
            return;
        }
        Bd(SlipBottomStatus.GONE, false, false, false, "", SlipFetchStatus.NONE, null, null, true);
        this.w = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(boolean z) {
        String strP1;
        boolean z2;
        InterfaceC685240QnX interfaceC685240QnX;
        InterfaceC687510QrC interfaceC687510QrCO0;
        InterfaceC685240QnX interfaceC685240QnX2;
        if (ToolsRecordPageComponentsLazyLoadFix.LIZ() && this.c.LIZLLL(InterfaceC685240QnX.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC685240QnX.class, new ALambdaS26S0010000_16(z, 64));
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
            InterfaceC685800QoR interfaceC685800QoRE0 = E0();
            if (interfaceC685800QoRE0 != null) {
                interfaceC685800QoRE0.eo(false);
            }
            InterfaceC685800QoR interfaceC685800QoRE02 = E0();
            if (interfaceC685800QoRE02 != null) {
                interfaceC685800QoRE02.Ng0(false);
            }
            this.z = true;
            if (!ToolsRecordPageComponentsLazyLoadFix.LIZ() && (interfaceC685240QnX2 = (InterfaceC685240QnX) findReadyComponent(this, InterfaceC685240QnX.class)) != null) {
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
                InterfaceC685800QoR interfaceC685800QoRE03 = E0();
                if (interfaceC685800QoRE03 != null) {
                    interfaceC685800QoRE03.Ng0(true);
                }
            } else {
                InterfaceC689590QuY interfaceC689590QuYU05 = u0();
                if (interfaceC689590QuYU05 != null) {
                    interfaceC689590QuYU05.n7(true);
                }
                InterfaceC685800QoR interfaceC685800QoRE04 = E0();
                if (interfaceC685800QoRE04 != null) {
                    interfaceC685800QoRE04.eo(true);
                }
            }
        } else if (z2) {
            InterfaceC689590QuY interfaceC689590QuYU06 = u0();
            if (interfaceC689590QuYU06 != null) {
                interfaceC689590QuYU06.LLILZLL();
            }
            InterfaceC685800QoR interfaceC685800QoRE05 = E0();
            if (interfaceC685800QoRE05 != null) {
                interfaceC685800QoRE05.LLILZLL();
            }
        }
        if (!ToolsRecordPageComponentsLazyLoadFix.LIZ() && (interfaceC685240QnX = (InterfaceC685240QnX) findReadyComponent(this, InterfaceC685240QnX.class)) != null) {
            interfaceC685240QnX.tc1(-((int) UIUtils.dip2Px(16.0f)), false);
        }
        InterfaceC707070Rhe interfaceC707070RheX02 = x0();
        if (interfaceC707070RheX02 == null) {
            return;
        }
        interfaceC707070RheX02.Mh0(-UIUtils.dip2Px(C2274291DtI.LJ(this), 0.0f));
    }

    public RecordSlideEffectComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = null;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.h = new C680280QfX(diContainer);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC688380Qsb.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC684770Qmm.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC706950RhS.class);
        this.f12826m = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0R03.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC692550QzK.class);
        this.r = C680170QfM.LIZIZ(diContainer, IStickerMob.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC707070Rhe.class);
        this.f12827t = C680170QfM.LIZIZ(diContainer, Activity.class);
        C692300Qyv<SlipBottomStatus> c692300Qyv = new C692300Qyv<>(SlipBottomStatus.GONE);
        this.u = c692300Qyv;
        this.B = 1000L;
        this.D = C2276541Dwv.LIZIZ();
        this.E = C2276541Dwv.LIZJ();
        this.F = C2276541Dwv.LIZ();
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 861));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 863));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 862));
        this.f12824J = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 860));
        this.K = this;
        this.L = c692300Qyv;
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 864));
        this.N = true;
        this.f12825O = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(715));
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x034b  */
    @Override // X.C0RHN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bd(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus r32, boolean r33, boolean r34, boolean r35, java.lang.String r36, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipFetchStatus r37, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r38, com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideEffectComponent.Bd(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus, boolean, boolean, boolean, java.lang.String, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipFetchStatus, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource, boolean):void");
    }
}
