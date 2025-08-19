package com.ss.android.ugc.gamora.recorder.bottom;

import X.AbstractC2274651Dts;
import X.AbstractC687270Qqo;
import X.AbstractC687310Qqs;
import X.C0R03;
import X.C0R57;
import X.C1382280lxv;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682420Qiz;
import X.C683700Ql3;
import X.C683750Ql8;
import X.C686210Qp6;
import X.C686240Qp9;
import X.C687300Qqr;
import X.C687340Qqv;
import X.C687350Qqw;
import X.C687410Qr2;
import X.C687430Qr4;
import X.C690140QvR;
import X.C692300Qyv;
import X.C692320Qyx;
import X.C694440R5r;
import X.C694510R5y;
import X.C699860RQn;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC682880Qjj;
import X.InterfaceC684500QmL;
import X.InterfaceC686230Qp8;
import X.InterfaceC687330Qqu;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC688730QtA;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC691210QxA;
import X.InterfaceC692890Qzs;
import Y.AObjectS209S0300000_16;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.framwork.core.sdklib.util.ListUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ShootLandingTabByShootWay;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.services.external.ui.AICreationConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.OptimizeOpenCameraLogic;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.shootmode.ChangeTabMobKt;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class StoryBaseRecordBottomTabComponent extends LogicComponent<InterfaceC686230Qp8> implements InterfaceC686230Qp8, InterfaceC680210QfQ {
    public static final C687350Qqw K;
    public static final /* synthetic */ KProperty<Object>[] L;
    public final C694510R5y<Boolean> A;
    public final RecordBottomTabScene B;
    public final Lazy C;
    public final C682420Qiz D;
    public final C680160QfL E;
    public boolean F;
    public boolean G;
    public final Lazy H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13975J;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final List<InterfaceC687330Qqu> c;
    public final List<Pair<Integer, InterfaceC687330Qqu>> d;
    public final StoryBaseRecordBottomTabComponent e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C687300Qqr k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13976m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C694510R5y<C686210Qp6> p;
    public final C694510R5y q;
    public final C687340Qqv r;
    public final BottomTabManager s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13977t;
    public final C694510R5y<Boolean> u;
    public final DistinctMutableLiveState<Integer> v;
    public final C694510R5y<Integer> w;
    public final C694510R5y<Integer> x;
    public final DistinctMutableLiveState<Integer> y;
    public final C692300Qyv<Integer> z;

    @Override // X.InterfaceC686230Qp8
    public final void Q6(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final void k7(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final C694510R5y R0() {
        return this.q;
    }

    @Override // X.InterfaceC686230Qp8
    public final BottomTabManager fp() {
        return this.s;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC686230Qp8
    public final String P1() {
        return this.s.LIZLLL();
    }

    public final InterfaceC690560Qw7 A0() {
        return (InterfaceC690560Qw7) this.f13976m.getValue(this, L[7]);
    }

    public final ComplexQuickShootTabScene B0() {
        return (ComplexQuickShootTabScene) this.C.getValue();
    }

    public final C0R03 D0() {
        return (C0R03) this.k.getValue(this, L[5]);
    }

    public final InterfaceC692890Qzs E0() {
        return (InterfaceC692890Qzs) this.i.getValue(this, L[3]);
    }

    public final InterfaceC688550Qss F0() {
        return (InterfaceC688550Qss) this.E.getValue(this, L[11]);
    }

    public final InterfaceC682730QjU I0() {
        return (InterfaceC682730QjU) this.n.getValue(this, L[8]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.j.getValue(this, L[4]);
    }

    @Override // X.InterfaceC686230Qp8
    public final String t8() {
        return ((BottomTabManager) this.f13977t.getValue()).LIZLLL();
    }

    @Override // X.InterfaceC686230Qp8
    public final int xg() {
        return ((ArrayList) this.s.d).size();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (C683750Ql8.LJ(this.a.getActivity()) && !this.F) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 1193));
        }
    }

    @Override // X.InterfaceC686230Qp8
    public final boolean Qg() {
        String tag;
        boolean z = false;
        if (ListUtils.isEmpty(this.s.d)) {
            return false;
        }
        Iterator<C687430Qr4> it = this.s.d.iterator();
        while (it.hasNext()) {
            AbstractC687310Qqs abstractC687310Qqs = it.next().LIZIZ;
            if (abstractC687310Qqs != null) {
                tag = abstractC687310Qqs.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual("RecordLiveScene", tag)) {
                z = true;
            }
        }
        return z;
    }

    @Override // X.InterfaceC686230Qp8
    public final boolean c5() {
        String tag;
        boolean zLLJJIJIL = false;
        if (ListUtils.isEmpty(this.s.d)) {
            return false;
        }
        for (C687430Qr4 c687430Qr4 : this.s.d) {
            AbstractC687310Qqs abstractC687310Qqs = c687430Qr4.LIZIZ;
            if (abstractC687310Qqs != null) {
                tag = abstractC687310Qqs.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual("RecordLiveScene", tag)) {
                zLLJJIJIL = c687430Qr4.LIZIZ.LLJJIJIL();
            }
        }
        return zLLJJIJIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z0() {
        InterfaceC691210QxA interfaceC691210QxA;
        if (!C686240Qp9.LIZJ(this) || ((Boolean) E0().isRecording().getValue()).booleanValue() || getShortVideoContext().b.k || !getShortVideoContext().LJI().isEmpty() || (((interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class)) != null && interfaceC691210QxA.aa1()) || C692320Qyx.LIZ())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Qqw] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "planCUiApiComponent", "getPlanCUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "recordPermissionComponentV2", "getRecordPermissionComponentV2()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "stickerRootApiComponent", "getStickerRootApiComponent()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "quickUploadApiComponent", "getQuickUploadApiComponent()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(StoryBaseRecordBottomTabComponent.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
        K = new Object() { // from class: X.0Qqw
        };
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "RecordBottomTabComponent#onCreateStart");
        }
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(535));
        whenReady(this, C0R03.class, new ALambdaS900S0100000_16(this, 1234));
        if (!C683750Ql8.LJ(this.a.getActivity())) {
            O0();
        }
        this.q.observe(this, new AObjectS286S0100000_16(this, 631));
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1232));
        }
        this.w.observe(this, new AObjectS286S0100000_16(this, 638));
        this.x.observe(this, new AObjectS286S0100000_16(this, 639));
        this.y.observe(this, new AObjectS286S0100000_16(this, 640));
        A0().Vd1().observe(this, new AObjectS286S0100000_16(this, 641));
        A0().Eb1().observe(this, new AObjectS286S0100000_16(this, 642));
        whenReady(this, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 1233));
        C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 1192));
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(534));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0() {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent.O0():void");
    }

    @Override // X.InterfaceC686230Qp8
    public final void LLLLILI(int i) {
        this.v.LJFF(Integer.valueOf(i));
    }

    @Override // X.InterfaceC686230Qp8
    public final View f5(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.s.LIZIZ(tag);
    }

    @Override // X.InterfaceC686230Qp8
    public final void LLZZZIL(C0R57 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C694440R5r) this.f13975J.getValue()).onEvent(event);
    }

    @Override // X.InterfaceC686230Qp8
    public final void Z4(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ComplexQuickShootTabScene complexQuickShootTabSceneB0 = B0();
        complexQuickShootTabSceneB0.getClass();
        TabHost tabHost = complexQuickShootTabSceneB0.i;
        if (tabHost != null) {
            tabHost.LJ(complexQuickShootTabSceneB0.LLJJIJIIJIL(tag), 0, true, false);
        }
    }

    @Override // X.InterfaceC686230Qp8
    public final void LJJIIJ(boolean z) {
        int i;
        ComplexQuickShootTabScene complexQuickShootTabSceneB0 = B0();
        TabHost tabHost = complexQuickShootTabSceneB0.i;
        int i2 = 1;
        if (tabHost != null) {
            if (z) {
                i = 1;
            } else {
                i = 4;
            }
            tabHost.setImportantForAccessibility(i);
            if (!z) {
                TabHost tabHost2 = complexQuickShootTabSceneB0.i;
                if (tabHost2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                    tabHost2 = null;
                }
                tabHost2.performAccessibilityAction(128, null);
            }
        }
        RecordBottomTabScene recordBottomTabScene = this.B;
        TabHost tabHost3 = recordBottomTabScene.g;
        if (tabHost3 != null) {
            if (!z) {
                i2 = 4;
            }
            tabHost3.setImportantForAccessibility(i2);
            if (!z) {
                TabHost tabHost4 = recordBottomTabScene.g;
                if (tabHost4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                    tabHost4 = null;
                }
                tabHost4.performAccessibilityAction(128, null);
            }
        }
    }

    public final void P0(boolean z) {
        Integer numValueOf;
        TabHost tabHostLLJJJ = B0().LLJJJ();
        if (tabHostLLJJJ != null && (numValueOf = Integer.valueOf(tabHostLLJJJ.getCurrentIndex())) != null) {
            numValueOf.intValue();
            if (z) {
                if (numValueOf.intValue() > 0) {
                    FamiliarRecordPageUtil.LJIIZILJ(20L);
                    if (tabHostLLJJJ != null) {
                        tabHostLLJJJ.LJ(numValueOf.intValue() - 1, 3, true, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (numValueOf.intValue() >= tabHostLLJJJ.getTabCount() - 1) {
                return;
            }
            FamiliarRecordPageUtil.LJIIZILJ(20L);
            tabHostLLJJJ.LJ(numValueOf.intValue() + 1, 3, true, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC686230Qp8
    public final void LJJJLIIL(boolean z) {
        C692300Qyv c692300QyvHe0;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            this.u.LJI(Boolean.FALSE);
            return;
        }
        if (getShortVideoContext().LJLLLL()) {
            this.u.LJI(Boolean.FALSE);
            return;
        }
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        if ((interfaceC692890Qzs == null || (c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE)) && Intrinsics.areEqual(this.u.LIZLLL(), Boolean.valueOf(z))) {
            return;
        }
        Object objLJII2 = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.LJIILJJIL() && z) {
            return;
        }
        this.u.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC686230Qp8
    public final void n7(boolean z) {
        C692300Qyv c692300QyvHe0;
        if (C692320Qyx.LIZ()) {
            this.A.LJI(Boolean.FALSE);
            return;
        }
        if (!C2268221DjV.LIZ().LJLIIIL().LJIJJLI(getShortVideoContext())) {
            this.A.LJI(Boolean.FALSE);
            return;
        }
        FaceStickerBean currentSticker = null;
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        if ((interfaceC692890Qzs == null || (c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE)) && Intrinsics.areEqual(this.A.LIZLLL(), Boolean.valueOf(z))) {
            return;
        }
        if (!z) {
            this.A.LJI(Boolean.FALSE);
            return;
        }
        Object objLJII2 = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null) {
            currentSticker = interfaceC688630Qt0.getCurrentSticker();
        }
        if (C699860RQn.LJIIJ(currentSticker)) {
            this.A.LJI(Boolean.FALSE);
            return;
        }
        InterfaceC682880Qjj interfaceC682880Qjj = (InterfaceC682880Qjj) findReadyComponent(this, InterfaceC682880Qjj.class);
        if (interfaceC682880Qjj != null) {
            interfaceC682880Qjj.jM0();
        }
        this.A.LJI(Boolean.valueOf(z));
    }

    public final boolean x0(CharSequence charSequence) {
        AICreationConfig aICreationConfig;
        if (!((Boolean) OptimizeOpenCameraLogic.LIZ.getValue()).booleanValue() || FamiliarRecordPageUtil.LJIIL(charSequence)) {
            return false;
        }
        Intent intent = ((Activity) this.f.getValue(this, L[0])).getIntent();
        Serializable serializableExtra = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("ai_creation_config");
        }
        if ((serializableExtra instanceof AICreationConfig) && (aICreationConfig = (AICreationConfig) serializableExtra) != null && aICreationConfig.getBackedFromAICreation()) {
            return false;
        }
        String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
        if (!Intrinsics.areEqual("direct_shoot", shootWay) && !Intrinsics.areEqual("single_song", shootWay) && !Intrinsics.areEqual("prop_page", shootWay) && !Intrinsics.areEqual("duet", shootWay) && !Intrinsics.areEqual("draft_again", shootWay) && !Intrinsics.areEqual("flash_mob_sticker", shootWay) && !Intrinsics.areEqual("prop_card", shootWay) && !Intrinsics.areEqual("prop_reuse", shootWay)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC686230Qp8
    public final void E6(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        BottomTabManager.LJII(this.s, tag, false, i, 2);
    }

    public final void N0(AbstractC2274651Dts abstractC2274651Dts, List<C687430Qr4> list) {
        for (C687430Qr4 c687430Qr4 : list) {
            c687430Qr4.LIZJ.observe(abstractC2274651Dts, new AObjectS209S0300000_16(abstractC2274651Dts, this, c687430Qr4, 10));
        }
        if (getShortVideoContext().LJLLLL()) {
            C1382280lxv.LIZIZ(abstractC2274651Dts, "RecordBottomTabScene");
        }
        this.u.observe(abstractC2274651Dts, new AObjectS350S0200000_16(abstractC2274651Dts, this, 68));
        this.A.observe(abstractC2274651Dts, new AObjectS286S0100000_16(this, 630));
        if (C2268221DjV.LIZ().LJJJJ().LIZLLL(getShortVideoContext().m4, Qg())) {
            this.v.observe(abstractC2274651Dts, new AObjectS286S0100000_16(abstractC2274651Dts, 643));
        }
    }

    public final void s0(int i, InterfaceC687330Qqu bottomTab, final boolean z) {
        BottomTabManager bottomTabManager;
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        if (z) {
            bottomTabManager = (BottomTabManager) this.f13977t.getValue();
        } else {
            bottomTabManager = this.s;
        }
        final AbstractC2274651Dts abstractC2274651Dts = this.a;
        Iterator it = ((ArrayList) bottomTabManager.d).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C687430Qr4) next).LIZ.LIZIZ, bottomTab.LIZIZ().LIZIZ)) {
                if (next != null) {
                    return;
                }
            }
        }
        final C687430Qr4 c687430Qr4LIZ = bottomTabManager.LIZ(i, bottomTab);
        if (c687430Qr4LIZ == null) {
            return;
        }
        c687430Qr4LIZ.LIZJ.observe(abstractC2274651Dts, new AObjectS209S0300000_16(abstractC2274651Dts, this, c687430Qr4LIZ, 10));
        AbstractC687310Qqs abstractC687310Qqs = c687430Qr4LIZ.LIZIZ;
        if (abstractC687310Qqs != null) {
            C1382280lxv.LIZ(abstractC2274651Dts, R.id.voj, abstractC687310Qqs, abstractC687310Qqs.getTag());
        }
        C687410Qr2 c687410Qr2 = c687430Qr4LIZ.LIZ;
        if (!c687410Qr2.LIZLLL) {
            String str = c687410Qr2.LIZIZ;
            Map<String, String> map = ShootLandingTabByShootWay.LIZ;
            if (!Intrinsics.areEqual(str, ShootLandingTabByShootWay.LIZ(getShortVideoContext().getEditReportModel().getShootWay()))) {
                return;
            }
        }
        SceneExtensionsKt.LIZLLL(abstractC2274651Dts, new Runnable() { // from class: X.0Qqt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent = this.a;
                AbstractC2274651Dts abstractC2274651Dts2 = abstractC2274651Dts;
                C687430Qr4 c687430Qr4 = c687430Qr4LIZ;
                boolean z2 = z;
                C687350Qqw c687350Qqw = StoryBaseRecordBottomTabComponent.K;
                storyBaseRecordBottomTabComponent.u0(abstractC2274651Dts2, c687430Qr4, true, z2);
            }
        }, 500L);
    }

    public StoryBaseRecordBottomTabComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, List bottoms) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bottoms, "bottoms");
        this.a = parentScene;
        this.b = diContainer;
        this.c = bottoms;
        this.d = null;
        this.e = this;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.f = c680150QfKLIZ;
        this.g = C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        C680150QfK c680150QfKLIZ2 = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.h = c680150QfKLIZ2;
        this.i = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = new C687300Qqr(diContainer);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.f13976m = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC682730QjU.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        C694510R5y<C686210Qp6> c694510R5y = new C694510R5y<>();
        this.p = c694510R5y;
        this.q = c694510R5y;
        new C694510R5y();
        C687340Qqv c687340Qqv = new C687340Qqv();
        this.r = c687340Qqv;
        KProperty<?>[] kPropertyArr = L;
        BottomTabManager bottomTabManager = new BottomTabManager((FragmentActivity) c680150QfKLIZ.getValue(this, kPropertyArr[0]), diContainer, c687340Qqv, 8);
        this.s = bottomTabManager;
        this.f13977t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1189));
        this.u = new C694510R5y<>();
        new C694510R5y();
        this.v = new DistinctMutableLiveState<>(null);
        this.w = new C694510R5y<>();
        this.x = new C694510R5y<>();
        C694510R5y c694510R5y2 = new C694510R5y();
        C694510R5y c694510R5y3 = new C694510R5y();
        this.y = new DistinctMutableLiveState<>(null);
        this.z = new C692300Qyv<>(8);
        this.A = new C694510R5y<>();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) c680150QfKLIZ2.getValue(this, kPropertyArr[2]);
        this.B = new RecordBottomTabScene(shortVideoContext, bottomTabManager, interfaceC684500QmL != null ? interfaceC684500QmL.rw() : null, c694510R5y2, c694510R5y3);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1190));
        this.D = new C682420Qiz(diContainer);
        this.E = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1191));
        this.f13975J = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 1194));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t0(java.lang.CharSequence r8, java.lang.Boolean r9, X.C686210Qp6 r10) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent.t0(java.lang.CharSequence, java.lang.Boolean, X.0Qp6):void");
    }

    public final void u0(AbstractC2274651Dts abstractC2274651Dts, C687430Qr4 c687430Qr4, boolean z, boolean z2) {
        AbstractC687270Qqo abstractC687270Qqo;
        if (z2) {
            Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag("ComplexQuickShootTabScene");
            Intrinsics.checkNotNull(sceneFindSceneByTag);
            abstractC687270Qqo = (AbstractC687270Qqo) sceneFindSceneByTag;
        } else {
            Scene sceneFindSceneByTag2 = abstractC2274651Dts.findSceneByTag("RecordBottomTabScene");
            Intrinsics.checkNotNull(sceneFindSceneByTag2);
            abstractC687270Qqo = (AbstractC687270Qqo) sceneFindSceneByTag2;
        }
        int iLLJJIJIIJIL = abstractC687270Qqo.LLJJIJIIJIL(c687430Qr4.LIZ.LIZIZ);
        if (iLLJJIJIIJIL >= 0) {
            abstractC687270Qqo.LLJJIJIL(iLLJJIJIIJIL, z);
        }
        if (!x0(null)) {
            String str = c687430Qr4.LIZ.LIZIZ;
            if (C683700Ql3.LIZIZ(str) || C683700Ql3.LJ(str)) {
                t0(c687430Qr4.LIZ.LIZIZ, Boolean.TRUE, null);
            }
        }
        ChangeTabMobKt.LIZIZ(c687430Qr4.LIZ.LIZIZ, true, getShortVideoContext());
    }
}
