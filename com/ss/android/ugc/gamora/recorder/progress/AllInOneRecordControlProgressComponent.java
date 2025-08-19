package com.ss.android.ugc.gamora.recorder.progress;

import X.AbstractC2274651Dts;
import X.C04AB;
import X.C0R00;
import X.C0R1F;
import X.C0R1I;
import X.C0R50;
import X.C0RBX;
import X.C0RE4;
import X.C1339120kqJ;
import X.C1773990w9i;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682430Qj0;
import X.C682540QjB;
import X.C683270QkM;
import X.C686960QqJ;
import X.C687760Qrb;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701330RWe;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC682880Qjj;
import X.InterfaceC684500QmL;
import X.InterfaceC685240QnX;
import X.InterfaceC685810QoS;
import X.InterfaceC686840Qq7;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC688810QtI;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObjectS69S0110000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creationtool.StickerArbiterKt;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.RecordContext;
import com.ss.android.ugc.aweme.shortvideo.RecordLayoutPresenter;
import com.ss.android.ugc.aweme.shortvideo.RecordListenerImpl;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AllInOneRecordControlProgressComponent extends LogicComponent<C0R1F> implements C0R1F, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C683270QkM d;
    public final AllInOneRecordControlProgressComponent e;
    public final C692300Qyv<Boolean> f;
    public final C692300Qyv<Pair<Boolean, Boolean>> g;
    public final C692300Qyv<Boolean> h;
    public final C692300Qyv<Boolean> i;
    public final C692300Qyv<String> j;
    public final FragmentActivity k;
    public final C682540QjB l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f14017m;
    public final C680160QfL n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final int r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f14018t;
    public final DistinctMutableLiveState u;

    @Override // X.C0R1F
    public final C692300Qyv<Boolean> Tb() {
        return this.u;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0R1F
    public final void ti() {
        this.j.LJFF(null);
    }

    @Override // X.C0R1F
    public final void ui() {
        u0().ui();
    }

    @Override // X.C0R1F
    public final void B7() {
        u0().Ie().LJFF();
    }

    @Override // X.C0R1F
    public final C0R00 Ie() {
        return u0().Ie();
    }

    @Override // X.C0R1F
    public final void T8() {
        u0().Ie().LIZ();
    }

    @Override // X.C0R1F
    public final RecordListenerImpl UN0() {
        RecordLayoutPresenter recordLayoutPresenter = u0().z;
        if (recordLayoutPresenter != null) {
            return recordLayoutPresenter.LJIIJ;
        }
        return null;
    }

    @Override // X.C0R1F
    public final CameraShootSource Wb() {
        RecordLayoutPresenter recordLayoutPresenter = u0().z;
        if (recordLayoutPresenter != null) {
            return recordLayoutPresenter.LJII;
        }
        return null;
    }

    @Override // X.C0R1F
    public final void fb() {
        u0().Ie().LJIJI();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.q.getValue(this, v[5]);
    }

    @Override // X.C0R1F
    public final void jf() {
        u0().Ie().LJIIJ();
    }

    public final InterfaceC689590QuY s0() {
        return (InterfaceC689590QuY) this.f14017m.getValue(this, v[1]);
    }

    public final InterfaceC690560Qw7 t0() {
        return (InterfaceC690560Qw7) this.o.getValue(this, v[3]);
    }

    public final AllInOneRecordControlProgressScene u0() {
        return (AllInOneRecordControlProgressScene) this.f14018t.getValue();
    }

    public final InterfaceC684500QmL x0() {
        return (InterfaceC684500QmL) this.l.getValue(this, v[0]);
    }

    public final InterfaceC687510QrC z0() {
        return (InterfaceC687510QrC) this.n.getValue(this, v[2]);
    }

    @Override // X.C0R1F
    public final Integer LIZJ() {
        return Integer.valueOf(u0().Ie().getMode());
    }

    @Override // X.C0R1F
    public final void Lg() {
        AllInOneRecordControlProgressScene allInOneRecordControlProgressSceneU0 = u0();
        allInOneRecordControlProgressSceneU0.Ie().LJIILIIL();
        allInOneRecordControlProgressSceneU0.Ie().invalidate();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AllInOneRecordControlProgressComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AllInOneRecordControlProgressComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AllInOneRecordControlProgressComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AllInOneRecordControlProgressComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AllInOneRecordControlProgressComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AllInOneRecordControlProgressComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C0R1F
    public final void Nc() {
        InterfaceC687510QrC interfaceC687510QrCZ0;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        InterfaceC688810QtI interfaceC688810QtIIH02;
        u0().Ie().setVisibility(0);
        Bh(true);
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if ((interfaceC689590QuYS0 != null && interfaceC689590QuYS0.f5(C739390Ssg.LIZJ(R.string.__res_0x7f117428)) != null) || ((interfaceC687510QrCZ0 = z0()) != null && interfaceC687510QrCZ0.FB0(CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND))) {
            if (!getShortVideoContext().LJJJ()) {
                if (getShortVideoContext().LJII() >= 15000) {
                    B0(C739390Ssg.LIZJ(R.string.__res_0x7f11742a));
                    return;
                } else {
                    B0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
                    return;
                }
            }
            if (getShortVideoContext().e < 15000) {
                if (getShortVideoContext().LJII() >= 15000) {
                    InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) this.a.LJIILIIL(null, InterfaceC685810QoS.class);
                    if (interfaceC685810QoS != null && (interfaceC688810QtIIH02 = interfaceC685810QoS.IH0()) != null) {
                        interfaceC688810QtIIH02.gc();
                    }
                    getShortVideoContext().LJJLIL(true);
                    B0(C739390Ssg.LIZJ(R.string.__res_0x7f11742a));
                    return;
                }
                if (getShortVideoContext().LJII() >= getShortVideoContext().e) {
                    InterfaceC685810QoS interfaceC685810QoS2 = (InterfaceC685810QoS) this.a.LJIILIIL(null, InterfaceC685810QoS.class);
                    if (interfaceC685810QoS2 != null && (interfaceC688810QtIIH0 = interfaceC685810QoS2.IH0()) != null) {
                        interfaceC688810QtIIH0.gc();
                    }
                    getShortVideoContext().LJJLIL(true);
                    B0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
                    return;
                }
                B0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
                return;
            }
            if (getShortVideoContext().LJII() >= 15000) {
                B0(C739390Ssg.LIZJ(R.string.__res_0x7f11742a));
            } else {
                B0(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C694510R5y c694510R5yDj1;
        C692300Qyv c692300QyvRP;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        C694510R5y c694510R5yR02;
        super.onCreate();
        this.b.add(this.c, u0(), "RecordControlProgressScene");
        this.f.observe(this, new AObjectS286S0100000_16(this, 764));
        boolean zLIZIZ = StickerArbiterKt.LIZIZ(getShortVideoContext());
        this.g.observe(this, new AObjectS69S0110000_16(this, zLIZIZ, 3));
        this.i.observe(this, new AObjectS286S0100000_16(this, 766));
        if (zLIZIZ) {
            this.h.observe(this, new AObjectS286S0100000_16(this, 767));
            if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
                whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1304));
            }
            whenReady(this, InterfaceC686840Qq7.class, new ALambdaS900S0100000_16(this, 1310));
            whenReady(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 1311));
            InterfaceC689590QuY interfaceC689590QuYS0 = s0();
            if (interfaceC689590QuYS0 != null && (c694510R5yR02 = interfaceC689590QuYS0.R0()) != null) {
                c694510R5yR02.observe(this, new AObjectS286S0100000_16(this, 742));
            }
        }
        InterfaceC689590QuY interfaceC689590QuYS02 = s0();
        if (interfaceC689590QuYS02 != null && (c694510R5yR0 = interfaceC689590QuYS02.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 744));
        }
        InterfaceC687510QrC interfaceC687510QrCZ0 = z0();
        if (interfaceC687510QrCZ0 != null && (c692300QyvD11 = interfaceC687510QrCZ0.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 743));
        }
        InterfaceC684500QmL interfaceC684500QmLX0 = x0();
        if (interfaceC684500QmLX0 != null && (c692300QyvRP = interfaceC684500QmLX0.RP()) != null) {
            c692300QyvRP.observe(this, new AObjectS286S0100000_16(this, 745));
        }
        InterfaceC684500QmL interfaceC684500QmLX02 = x0();
        if (interfaceC684500QmLX02 != null && (c694510R5yDj1 = interfaceC684500QmLX02.Dj1()) != null) {
            c694510R5yDj1.observe(this, new AObjectS286S0100000_16(this, 746));
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1305));
        }
        if (!getShortVideoContext().LJJIIJ()) {
            getShortVideoContext().LJLLLL();
        }
        boolean zLIZ = this.d.LIZ();
        t0().oS0().observe(this, new AObjectS69S0110000_16(this, zLIZ, 2));
        if (zLIZ) {
            t0().hO().observe(this, new AObjectS286S0100000_16(this, 760));
        }
        t0().Vd1().observe(this, new AObjectS286S0100000_16(this, 761));
        t0().Eb1().observe(this, new AObjectS286S0100000_16(this, 762));
        Integer num = this.d.LIZ;
        if (num != null && num.intValue() == 2) {
            return;
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "QuickShootComponent#onCreateStart");
        }
        if (getShortVideoContext().u1 && ((getShortVideoContext().x2 == 15 || C701330RWe.LJJLI(getShortVideoContext())) && this.a.LIZLLL(InterfaceC692890Qzs.class))) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS370S0000000_16(24));
        }
        if (this.a.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1306));
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1307));
        }
    }

    @Override // X.C0R1F
    public final void h9(boolean z) {
        u0().h9(z);
    }

    public final void A0(int i) {
        View view = u0().f;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // X.C0R1F
    public final void Bh(boolean z) {
        ImageView imageView = u0().g;
        if (imageView != null) {
            imageView.setSelected(z);
        }
    }

    @Override // X.C0R1F
    public final void LLZLI(boolean z) {
        u0().Ie().setEnabled(z);
    }

    @Override // X.C0R1F
    public final void Pi(int i) {
        u0().Ie().LJIIL(i);
    }

    @Override // X.C0R1F
    public final void Qb(boolean z) {
        this.h.LJFF(Boolean.valueOf(z));
    }

    @Override // X.C0R1F
    public final void Uf(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.j.LJFF(text);
    }

    @Override // X.C0R1F
    public final void Ve(boolean z) {
        u0().Ie().setShotScreenNewMode(z);
    }

    @Override // X.C0R1F
    public final void X7(int i) {
        this.d.LJ.LJFF(Integer.valueOf(i));
    }

    @Override // X.C0R1F
    public final void dd(RetakeVideoContext value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.d.LJFF.LJFF(value);
    }

    @Override // X.C0R1F
    public final void j6(int i) {
        ImageView imageView = u0().g;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
    }

    @Override // X.C0R1F
    public final void nh(int i) {
        u0().Ie().setLiveRecordingDuration(i);
    }

    @Override // X.C0R1F
    public final void s9(boolean z) {
        this.f.LJFF(Boolean.valueOf(z));
    }

    @Override // X.C0R1F
    public final void wh0(boolean z) {
        u0().Ie().setIsRecording(z);
    }

    @Override // X.C0R1F
    public final void LLLZL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        u0().Ie().setCurBottomTabName(tag);
    }

    @Override // X.C0R1F
    public final void Tc(int i) {
        ProgressSegmentView progressSegmentView = u0().d;
        if (progressSegmentView != null) {
            progressSegmentView.d.setColor(i);
            progressSegmentView.invalidate();
        }
    }

    public final void B0(String str) {
        View viewF5;
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null) {
            viewF5 = interfaceC689590QuYS0.f5(C739390Ssg.LIZJ(R.string.__res_0x7f117428));
        } else {
            viewF5 = null;
        }
        if (viewF5 != null) {
            getShortVideoContext().x2 = C687760Qrb.LIZ(str);
            InterfaceC689590QuY interfaceC689590QuYS02 = s0();
            if (interfaceC689590QuYS02 != null) {
                interfaceC689590QuYS02.E6(0, C739390Ssg.LIZJ(R.string.__res_0x7f117428));
            }
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 != null) {
                interfaceC688630Qt0.r3(str);
            }
            getShortVideoContext().b.x = true;
        }
        InterfaceC687510QrC interfaceC687510QrCZ0 = z0();
        if (interfaceC687510QrCZ0 != null && interfaceC687510QrCZ0.FB0(CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND)) {
            getShortVideoContext().x2 = C687760Qrb.LIZ(str);
            InterfaceC687510QrC interfaceC687510QrCZ02 = z0();
            if (interfaceC687510QrCZ02 != null) {
                interfaceC687510QrCZ02.pG(0, CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND, true);
            }
            InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
            if (interfaceC688630Qt02 != null) {
                interfaceC688630Qt02.r3(str);
            }
            getShortVideoContext().b.x = true;
        }
    }

    @Override // X.C0R1F
    public final void fa(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AllInOneRecordControlProgressScene allInOneRecordControlProgressSceneU0 = u0();
        allInOneRecordControlProgressSceneU0.getClass();
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "ddcc2", "StoryBaseRecordControlProgressScene startTakePhoto");
        C680160QfL c680160QfL = allInOneRecordControlProgressSceneU0.f14021X;
        KProperty<?>[] kPropertyArr = AllInOneRecordControlProgressScene.Z;
        C0RBX c0rbx = (C0RBX) c680160QfL.getValue(allInOneRecordControlProgressSceneU0, kPropertyArr[10]);
        if (c0rbx != null && c0rbx.HX0(UGCMonitor.TYPE_PHOTO, scene, false)) {
            C0RBX c0rbx2 = (C0RBX) allInOneRecordControlProgressSceneU0.f14021X.getValue(allInOneRecordControlProgressSceneU0, kPropertyArr[10]);
            if (c0rbx2 != null) {
                c0rbx2.VG0(scene);
                return;
            }
            return;
        }
        allInOneRecordControlProgressSceneU0.LLJLLL().Dn(scene);
    }

    @Override // X.C0R1F
    public final void Da(boolean z) {
        int i;
        if (z) {
            i = 1000;
        } else {
            i = 1001;
        }
        if (RecordLivePhotoShootButtonStyleB.LIZ() && getShortVideoContext().LJIIJJI().isOpen()) {
            i = 5;
        }
        Ve(z);
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII).B41(RecordSettingLogicComponent.class);
        if (C686960QqJ.LIZ(null) && recordSettingLogicComponent != null) {
            recordSettingLogicComponent.A0(new ALambdaS86S0110000_16(this, z, 53));
        } else {
            R7(i, z);
        }
        C680150QfK c680150QfK = this.p;
        KProperty<?>[] kPropertyArr = v;
        ((InterfaceC692890Qzs) c680150QfK.getValue(this, kPropertyArr[4])).uO(true, false);
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) this.p.getValue(this, kPropertyArr[4]);
        C0R50 c0r50 = new C0R50("reset progress");
        c0r50.LIZ = 3;
        interfaceC692890Qzs.iE0(c0r50);
        Bh(false);
        j6(4);
        RecordContext recordContext = getShortVideoContext().b.N;
        recordContext.a.reset();
        recordContext.b.reset();
        recordContext.d.reset();
    }

    @Override // X.C0R1F
    public final void Ic(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate2;
        AllInOneRecordControlProgressScene allInOneRecordControlProgressSceneU0 = u0();
        ProgressSegmentView progressSegmentView = allInOneRecordControlProgressSceneU0.d;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate3 = null;
        if (z) {
            ViewPropertyAnimatorCompat[] viewPropertyAnimatorCompatArr = new ViewPropertyAnimatorCompat[2];
            viewPropertyAnimatorCompatArr[0] = ViewCompat.animate(allInOneRecordControlProgressSceneU0.Ie());
            FrameLayout frameLayout = allInOneRecordControlProgressSceneU0.s;
            if (frameLayout != null) {
                viewPropertyAnimatorCompatAnimate2 = ViewCompat.animate(frameLayout);
            } else {
                viewPropertyAnimatorCompatAnimate2 = null;
            }
            viewPropertyAnimatorCompatArr[1] = viewPropertyAnimatorCompatAnimate2;
            List<ViewPropertyAnimatorCompat> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(viewPropertyAnimatorCompatArr);
            if (progressSegmentView != null) {
                viewPropertyAnimatorCompatAnimate3 = ViewCompat.animate(progressSegmentView);
            }
            listMutableListOf.add(viewPropertyAnimatorCompatAnimate3);
            for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat : listMutableListOf) {
                if (viewPropertyAnimatorCompat != null) {
                    viewPropertyAnimatorCompat.translationX(0.0f);
                    viewPropertyAnimatorCompat.translationY(0.0f);
                    viewPropertyAnimatorCompat.scaleX(1.0f);
                    viewPropertyAnimatorCompat.scaleY(1.0f);
                    viewPropertyAnimatorCompat.setDuration(250L);
                    viewPropertyAnimatorCompat.setInterpolator(new C1773990w9i());
                    viewPropertyAnimatorCompat.start();
                }
            }
            return;
        }
        ViewPropertyAnimatorCompat[] viewPropertyAnimatorCompatArr2 = new ViewPropertyAnimatorCompat[2];
        viewPropertyAnimatorCompatArr2[0] = ViewCompat.animate(allInOneRecordControlProgressSceneU0.Ie());
        FrameLayout frameLayout2 = allInOneRecordControlProgressSceneU0.s;
        if (frameLayout2 != null) {
            viewPropertyAnimatorCompatAnimate = ViewCompat.animate(frameLayout2);
        } else {
            viewPropertyAnimatorCompatAnimate = null;
        }
        viewPropertyAnimatorCompatArr2[1] = viewPropertyAnimatorCompatAnimate;
        List<ViewPropertyAnimatorCompat> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(viewPropertyAnimatorCompatArr2);
        if (progressSegmentView != null) {
            viewPropertyAnimatorCompatAnimate3 = ViewCompat.animate(progressSegmentView);
        }
        listMutableListOf2.add(viewPropertyAnimatorCompatAnimate3);
        float fDip2Px = allInOneRecordControlProgressSceneU0.F + UIUtils.dip2Px(allInOneRecordControlProgressSceneU0.requireActivity(), 10.0f);
        for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 : listMutableListOf2) {
            if (viewPropertyAnimatorCompat2 != null) {
                viewPropertyAnimatorCompat2.translationX(0.0f);
                viewPropertyAnimatorCompat2.translationY(fDip2Px);
                viewPropertyAnimatorCompat2.scaleX(0.579f);
                viewPropertyAnimatorCompat2.scaleY(0.579f);
                viewPropertyAnimatorCompat2.setDuration(250L);
                viewPropertyAnimatorCompat2.setInterpolator(new C1773990w9i());
                viewPropertyAnimatorCompat2.start();
            }
        }
    }

    @Override // X.C0R1F
    public final void Cw(boolean z, boolean z2) {
        this.g.LJFF(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // X.C0R1F
    public final void sJ0(boolean z, boolean z2) {
        String uiTag;
        CameraShootMode cameraShootModeD2;
        if (z) {
            InterfaceC689590QuY interfaceC689590QuYS0 = s0();
            if (interfaceC689590QuYS0 == null || (uiTag = interfaceC689590QuYS0.P1()) == null) {
                InterfaceC687510QrC interfaceC687510QrCZ0 = z0();
                if (interfaceC687510QrCZ0 != null && (cameraShootModeD2 = interfaceC687510QrCZ0.d2()) != null) {
                    uiTag = cameraShootModeD2.getUiTag();
                } else {
                    uiTag = null;
                }
            }
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (Intrinsics.areEqual(uiTag, FamiliarRecordPageUtil.LJIILLIIL)) {
                return;
            }
        }
        u0().sJ0(z, z2);
        AllInOneRecordControlProgressScene allInOneRecordControlProgressSceneU0 = u0();
        if (allInOneRecordControlProgressSceneU0.c != null && z) {
            allInOneRecordControlProgressSceneU0.Ie().setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0R1F
    public final void R7(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        InterfaceC682730QjU interfaceC682730QjU;
        DistinctMutableLiveState distinctMutableLiveStateBx0;
        C692300Qyv c692300QyvRu0;
        Integer num;
        final AllInOneRecordControlProgressScene allInOneRecordControlProgressSceneU0 = u0();
        allInOneRecordControlProgressSceneU0.Ie().LJIILLIIL(i, z);
        ImageView imageView = allInOneRecordControlProgressSceneU0.u;
        if (imageView != null) {
            allInOneRecordControlProgressSceneU0.Ie().setColorSchemeIcon(imageView);
        }
        ImageView imageView2 = allInOneRecordControlProgressSceneU0.u;
        if (imageView2 != null) {
            layoutParams = imageView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        Activity activity = allInOneRecordControlProgressSceneU0.getActivity();
        if (activity != null) {
            if (!allInOneRecordControlProgressSceneU0.Ie().LJII() && !allInOneRecordControlProgressSceneU0.Ie().LJI()) {
                layoutParams.width = (int) C04AB.LIZ(activity, 24.0f);
                layoutParams.height = (int) C04AB.LIZ(activity, 24.0f);
            } else {
                layoutParams.width = (int) C04AB.LIZ(activity, 40.0f);
                layoutParams.height = (int) C04AB.LIZ(activity, 40.0f);
            }
        }
        ImageView imageView3 = allInOneRecordControlProgressSceneU0.u;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams);
        }
        if (allInOneRecordControlProgressSceneU0.b.LIZ() && (creation = allInOneRecordControlProgressSceneU0.getShortVideoContext().U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null) {
            Boolean clickPhotoLongVideo = basic.getClickPhotoLongVideo();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(clickPhotoLongVideo, bool) && Intrinsics.areEqual(basic.getShowClickPhotoLongVideoHint(), bool)) {
                if (allInOneRecordControlProgressSceneU0.Ie().LJII() && !allInOneRecordControlProgressSceneU0.G) {
                    if (C0RE4.LJIJI(allInOneRecordControlProgressSceneU0.getShortVideoContext(), false)) {
                        ObjectAnimator objectAnimator = allInOneRecordControlProgressSceneU0.H;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                            objectAnimator.removeAllListeners();
                            objectAnimator.removeAllUpdateListeners();
                        }
                        C682430Qj0 c682430Qj0 = allInOneRecordControlProgressSceneU0.U;
                        KProperty<Object>[] kPropertyArr = AllInOneRecordControlProgressScene.Z;
                        InterfaceC682880Qjj interfaceC682880Qjj = (InterfaceC682880Qjj) c682430Qj0.getValue(allInOneRecordControlProgressSceneU0, kPropertyArr[7]);
                        if (interfaceC682880Qjj != null) {
                            interfaceC682880Qjj.jM0();
                        }
                        Object objLJII = allInOneRecordControlProgressSceneU0.a.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685240QnX.class);
                        if ((interfaceC685240QnX != null && (c692300QyvRu0 = interfaceC685240QnX.ru0()) != null && (num = (Integer) c692300QyvRu0.getValue()) != null && num.intValue() == 0) || ((interfaceC682730QjU = (InterfaceC682730QjU) allInOneRecordControlProgressSceneU0.T.getValue(allInOneRecordControlProgressSceneU0, kPropertyArr[6])) != null && (distinctMutableLiveStateBx0 = interfaceC682730QjU.Bx0()) != null && Intrinsics.areEqual(distinctMutableLiveStateBx0.getValue(), Boolean.TRUE))) {
                            allInOneRecordControlProgressSceneU0.f14019J = true;
                            return;
                        }
                        allInOneRecordControlProgressSceneU0.G = true;
                        allInOneRecordControlProgressSceneU0.LLJJJ(true);
                        allInOneRecordControlProgressSceneU0.I = C0R1I.LIZJ(allInOneRecordControlProgressSceneU0.p, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#23000000"), new AnimatorListenerAdapter() { // from class: X.0QzM
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                long jLongValue;
                                FeatureConfig featureConfig2;
                                PageCamera pageCamera2;
                                BasicCamera basic2;
                                Long clickPhotoLongVideoHintShowDuration;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                StyleTextView styleTextView = allInOneRecordControlProgressSceneU0.p;
                                if (styleTextView != null && styleTextView.getVisibility() == 0) {
                                    AllInOneRecordControlProgressScene allInOneRecordControlProgressScene = allInOneRecordControlProgressSceneU0;
                                    StyleTextView styleTextView2 = allInOneRecordControlProgressScene.p;
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#23000000");
                                    Creation creation2 = allInOneRecordControlProgressSceneU0.getShortVideoContext().U6;
                                    if (creation2 != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (basic2 = pageCamera2.getBasic()) != null && Intrinsics.areEqual(basic2.getClickPhotoLongVideo(), Boolean.TRUE) && (clickPhotoLongVideoHintShowDuration = basic2.getClickPhotoLongVideoHintShowDuration()) != null) {
                                        jLongValue = clickPhotoLongVideoHintShowDuration.longValue();
                                    } else {
                                        jLongValue = 5000;
                                    }
                                    final AllInOneRecordControlProgressScene allInOneRecordControlProgressScene2 = allInOneRecordControlProgressSceneU0;
                                    allInOneRecordControlProgressScene.H = C0R1I.LIZ(styleTextView2, false, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, jLongValue, new AnimatorListenerAdapter() { // from class: X.0QzN
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            super.onAnimationEnd(animation2);
                                            allInOneRecordControlProgressScene2.LLJJJ(false);
                                        }
                                    });
                                }
                            }
                        });
                        return;
                    }
                    ObjectAnimator objectAnimator2 = allInOneRecordControlProgressSceneU0.H;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                        objectAnimator2.removeAllListeners();
                        objectAnimator2.removeAllUpdateListeners();
                    }
                    allInOneRecordControlProgressSceneU0.LLJJJ(false);
                    return;
                }
                return;
            }
        }
        ObjectAnimator objectAnimator3 = allInOneRecordControlProgressSceneU0.H;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
            objectAnimator3.removeAllListeners();
            objectAnimator3.removeAllUpdateListeners();
        }
        allInOneRecordControlProgressSceneU0.LLJJJ(false);
    }

    public AllInOneRecordControlProgressComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Function1 function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.von;
        C683270QkM c683270QkM = new C683270QkM(null);
        this.d = c683270QkM;
        if (function1 != null) {
            function1.invoke(c683270QkM);
        }
        this.e = this;
        Boolean bool = Boolean.TRUE;
        this.f = new C692300Qyv<>(bool);
        Boolean bool2 = Boolean.FALSE;
        this.g = new C692300Qyv<>(new Pair(bool, bool2));
        this.h = new C692300Qyv<>(bool);
        this.i = new C692300Qyv<>(bool);
        this.j = new C692300Qyv<>(null);
        this.k = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.l = new C682540QjB(diContainer);
        this.f14017m = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.r = 15000;
        this.s = StudioCreateCameraSpecificationsRecord.LIZ();
        this.f14018t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1254));
        this.u = new DistinctMutableLiveState(bool2);
    }
}
