package com.ss.android.ugc.gamora.recorder.progress;

import X.AbstractC2274651Dts;
import X.C0R00;
import X.C0R1F;
import X.C0R58;
import X.C0RBX;
import X.C1339120kqJ;
import X.C1773990w9i;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682550QjC;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685810QoS;
import X.InterfaceC686840Qq7;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObjectS69S0110000_16;
import android.content.res.Resources;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.creationtool.StickerArbiterKt;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.RecordLayoutPresenter;
import com.ss.android.ugc.aweme.shortvideo.RecordListenerImpl;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressComponent;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public class StoryBaseRecordControlProgressComponent extends LogicComponent<C0R1F> implements C0R1F, InterfaceC680210QfQ, JediView {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Lazy A;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final StoryBaseRecordControlProgressComponent d;
    public final C692300Qyv<Boolean> e;
    public final C692300Qyv<Pair<Boolean, Boolean>> f;
    public final C692300Qyv<Boolean> g;
    public final C692300Qyv<Boolean> h;
    public final C692300Qyv<String> i;
    public final C692300Qyv<Long> j;
    public final C692300Qyv<Boolean> k;
    public final C692300Qyv<Pair<List<TimeSpeedModelExtension>, Long>> l;

    /* renamed from: m, reason: collision with root package name */
    public final C692300Qyv<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> f14025m;
    public final C692300Qyv<Integer> n;
    public final C692300Qyv<RetakeVideoContext> o;
    public final C692300Qyv<Pair<List<TimeSpeedModelExtension>, Long>> p;
    public final C692300Qyv<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> q;
    public final FragmentActivity r;
    public final C682550QjC s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f14026t;
    public final C680160QfL u;
    public final C680150QfK v;
    public final C680150QfK w;
    public final C680150QfK x;
    public final int y;
    public final boolean z;

    public void Da(boolean z) {
    }

    public void Nc() {
    }

    public void ui() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C692300Qyv<Boolean> Tb() {
        return new C692300Qyv<>(Boolean.FALSE);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.C0R1F
    public final void ti() {
        this.i.LJFF(null);
    }

    public final InterfaceC690560Qw7 A0() {
        return (InterfaceC690560Qw7) this.v.getValue(this, B[3]);
    }

    public final InterfaceC692890Qzs B0() {
        return (InterfaceC692890Qzs) this.w.getValue(this, B[4]);
    }

    @Override // X.C0R1F
    public final void B7() {
        D0().Ie().LJFF();
    }

    public final StoryBaseRecordControlProgressScene D0() {
        return (StoryBaseRecordControlProgressScene) this.A.getValue();
    }

    public final InterfaceC684500QmL E0() {
        return (InterfaceC684500QmL) this.s.getValue(this, B[0]);
    }

    public final InterfaceC687510QrC F0() {
        return (InterfaceC687510QrC) this.u.getValue(this, B[2]);
    }

    @Override // X.C0R1F
    public final C0R00 Ie() {
        return D0().Ie();
    }

    @Override // X.C0R1F
    public final void T8() {
        D0().Ie().LIZ();
    }

    @Override // X.C0R1F
    public final RecordListenerImpl UN0() {
        RecordLayoutPresenter recordLayoutPresenter = D0().o;
        if (recordLayoutPresenter != null) {
            return recordLayoutPresenter.LJIIJ;
        }
        return null;
    }

    @Override // X.C0R1F
    public final CameraShootSource Wb() {
        RecordLayoutPresenter recordLayoutPresenter = D0().o;
        if (recordLayoutPresenter != null) {
            return recordLayoutPresenter.LJII;
        }
        return null;
    }

    @Override // X.C0R1F
    public final void fb() {
        D0().Ie().LJIJI();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.x.getValue(this, B[5]);
    }

    @Override // X.C0R1F
    public final void jf() {
        D0().Ie().LJIIJ();
    }

    public final InterfaceC689590QuY z0() {
        return (InterfaceC689590QuY) this.f14026t.getValue(this, B[1]);
    }

    @Override // X.C0R1F
    public final Integer LIZJ() {
        return Integer.valueOf(D0().Ie().getMode());
    }

    @Override // X.C0R1F
    public final void Lg() {
        StoryBaseRecordControlProgressScene storyBaseRecordControlProgressSceneD0 = D0();
        storyBaseRecordControlProgressSceneD0.Ie().LJIILIIL();
        storyBaseRecordControlProgressSceneD0.Ie().invalidate();
    }

    public void u0() {
        Lg();
        Cw(true, false);
        if (getShortVideoContext().LJII() > 0) {
            j6(0);
            I0(0);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryBaseRecordControlProgressComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryBaseRecordControlProgressComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StoryBaseRecordControlProgressComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StoryBaseRecordControlProgressComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StoryBaseRecordControlProgressComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StoryBaseRecordControlProgressComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() throws Resources.NotFoundException {
        C694510R5y c694510R5yDj1;
        C692300Qyv c692300QyvRP;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        C694510R5y c694510R5yR02;
        super.onCreate();
        this.b.add(this.c, D0(), "RecordControlProgressScene");
        this.e.observe(this, new AObjectS286S0100000_16(this, 804));
        boolean zLIZIZ = StickerArbiterKt.LIZIZ(getShortVideoContext());
        this.f.observe(this, new AObjectS69S0110000_16(this, zLIZIZ, 5));
        this.h.observe(this, new AObjectS286S0100000_16(this, 805));
        if (zLIZIZ) {
            this.g.observe(this, new AObjectS286S0100000_16(this, 806));
            if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
                whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1332));
            }
            whenReady(this, InterfaceC686840Qq7.class, new ALambdaS900S0100000_16(this, 1336));
            whenReady(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 1337));
            InterfaceC689590QuY interfaceC689590QuYZ0 = z0();
            if (interfaceC689590QuYZ0 != null && (c694510R5yR02 = interfaceC689590QuYZ0.R0()) != null) {
                c694510R5yR02.observe(this, new AObjectS286S0100000_16(this, 809));
            }
        }
        InterfaceC689590QuY interfaceC689590QuYZ02 = z0();
        if (interfaceC689590QuYZ02 != null && (c694510R5yR0 = interfaceC689590QuYZ02.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 810));
        }
        InterfaceC687510QrC interfaceC687510QrCF0 = F0();
        if (interfaceC687510QrCF0 != null && (c692300QyvD11 = interfaceC687510QrCF0.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 785));
        }
        InterfaceC684500QmL interfaceC684500QmLE0 = E0();
        if (interfaceC684500QmLE0 != null && (c692300QyvRP = interfaceC684500QmLE0.RP()) != null) {
            c692300QyvRP.observe(this, new AObjectS286S0100000_16(this, 786));
        }
        InterfaceC684500QmL interfaceC684500QmLE02 = E0();
        if (interfaceC684500QmLE02 != null && (c694510R5yDj1 = interfaceC684500QmLE02.Dj1()) != null) {
            c694510R5yDj1.observe(this, new AObjectS286S0100000_16(this, 787));
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1333));
        }
        if (!getShortVideoContext().LJJIIJ()) {
            getShortVideoContext().LJLLLL();
        }
        boolean z = this instanceof QuickShootControlProgressComponent;
        A0().oS0().observe(this, new AObjectS69S0110000_16(this, z, 4));
        if (z) {
            A0().hO().observe(this, new AObjectS286S0100000_16(this, 801));
        }
        A0().Vd1().observe(this, new AObjectS286S0100000_16(this, 802));
        A0().Eb1().observe(this, new AObjectS286S0100000_16(this, 803));
    }

    @Override // X.C0R1F
    public final void Bh(boolean z) {
        D0().Bh(z);
    }

    public final void I0(int i) {
        D0().LLLILZLLLI(i);
    }

    @Override // X.C0R1F
    public final void h9(boolean z) {
        D0().h9(z);
    }

    @Override // X.C0R1F
    public final void j6(int i) {
        D0().j6(i);
    }

    @Override // X.C0R1F
    public final void LLZLI(boolean z) {
        D0().Ie().setEnabled(z);
    }

    @Override // X.C0R1F
    public final void Pi(int i) {
        D0().Ie().LJIIL(i);
    }

    @Override // X.C0R1F
    public final void Qb(boolean z) {
        this.g.LJFF(Boolean.valueOf(z));
    }

    @Override // X.C0R1F
    public final void Uf(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.i.LJFF(text);
    }

    @Override // X.C0R1F
    public final void Ve(boolean z) {
        D0().Ie().setShotScreenNewMode(z);
    }

    @Override // X.C0R1F
    public final void X7(int i) {
        this.n.LJFF(Integer.valueOf(i));
    }

    @Override // X.C0R1F
    public final void dd(RetakeVideoContext value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.o.LJFF(value);
    }

    @Override // X.C0R1F
    public final void nh(int i) {
        D0().Ie().setLiveRecordingDuration(i);
    }

    @Override // X.C0R1F
    public final void s9(boolean z) {
        this.e.LJFF(Boolean.valueOf(z));
    }

    @Override // X.C0R1F
    public final void wh0(boolean z) {
        D0().Ie().setIsRecording(z);
    }

    @Override // X.C0R1F
    public final void LLLZL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        D0().Ie().setCurBottomTabName(tag);
    }

    @Override // X.C0R1F
    public final void Tc(int i) {
        ProgressSegmentView progressSegmentViewLLLFF = D0().LLLFF();
        progressSegmentViewLLLFF.d.setColor(i);
        progressSegmentViewLLLFF.invalidate();
    }

    public void s0(boolean z) {
        if (z && getShortVideoContext().LJII() > 0) {
            I0(0);
            j6(0);
        } else {
            I0(8);
            j6(8);
        }
        if (getShortVideoContext().LJLLLL() && !z) {
            I0(4);
            j6(4);
        }
    }

    @Override // X.C0R1F
    public final void fa(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StoryBaseRecordControlProgressScene storyBaseRecordControlProgressSceneD0 = D0();
        storyBaseRecordControlProgressSceneD0.getClass();
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "ddcc2", "StoryBaseRecordControlProgressScene startTakePhoto");
        C680160QfL c680160QfL = storyBaseRecordControlProgressSceneD0.L;
        KProperty<?>[] kPropertyArr = StoryBaseRecordControlProgressScene.P;
        C0RBX c0rbx = (C0RBX) c680160QfL.getValue(storyBaseRecordControlProgressSceneD0, kPropertyArr[5]);
        if (c0rbx != null && c0rbx.HX0(UGCMonitor.TYPE_PHOTO, scene, false)) {
            C0RBX c0rbx2 = (C0RBX) storyBaseRecordControlProgressSceneD0.L.getValue(storyBaseRecordControlProgressSceneD0, kPropertyArr[5]);
            if (c0rbx2 != null) {
                c0rbx2.VG0(scene);
                return;
            }
            return;
        }
        storyBaseRecordControlProgressSceneD0.LLLIIIIL().Dn(scene);
    }

    @Override // X.C0R1F
    public final void Ic(boolean z) {
        StoryBaseRecordControlProgressScene storyBaseRecordControlProgressSceneD0 = D0();
        ProgressSegmentView progressSegmentViewLLLFF = storyBaseRecordControlProgressSceneD0.LLLFF();
        if (z) {
            List<ViewPropertyAnimatorCompat> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ViewCompat.animate(storyBaseRecordControlProgressSceneD0.Ie()), ViewCompat.animate(storyBaseRecordControlProgressSceneD0.LLJJJIL()));
            if (progressSegmentViewLLLFF != null) {
                listMutableListOf.add(ViewCompat.animate(progressSegmentViewLLLFF));
            }
            for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat : listMutableListOf) {
                viewPropertyAnimatorCompat.translationX(0.0f);
                viewPropertyAnimatorCompat.translationY(0.0f);
                viewPropertyAnimatorCompat.scaleX(1.0f);
                viewPropertyAnimatorCompat.scaleY(1.0f);
                viewPropertyAnimatorCompat.setDuration(250L);
                viewPropertyAnimatorCompat.setInterpolator(new C1773990w9i());
                viewPropertyAnimatorCompat.start();
            }
            return;
        }
        List<ViewPropertyAnimatorCompat> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(ViewCompat.animate(storyBaseRecordControlProgressSceneD0.Ie()), ViewCompat.animate(storyBaseRecordControlProgressSceneD0.LLJJJIL()));
        if (progressSegmentViewLLLFF != null) {
            listMutableListOf2.add(ViewCompat.animate(progressSegmentViewLLLFF));
        }
        float fDip2Px = storyBaseRecordControlProgressSceneD0.f14028O + UIUtils.dip2Px(storyBaseRecordControlProgressSceneD0.requireActivity(), 10.0f);
        for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 : listMutableListOf2) {
            viewPropertyAnimatorCompat2.translationX(0.0f);
            viewPropertyAnimatorCompat2.translationY(fDip2Px);
            viewPropertyAnimatorCompat2.scaleX(0.579f);
            viewPropertyAnimatorCompat2.scaleY(0.579f);
            viewPropertyAnimatorCompat2.setDuration(250L);
            viewPropertyAnimatorCompat2.setInterpolator(new C1773990w9i());
            viewPropertyAnimatorCompat2.start();
        }
    }

    public void t0(C0R58 ev) {
        long j;
        boolean z;
        C692300Qyv c692300QyvHe0;
        Intrinsics.checkNotNullParameter(ev, "ev");
        long j2 = ev.LIZIZ;
        if (getShortVideoContext().LJJIJIIJIL()) {
            j = Long.MAX_VALUE;
        } else if (getShortVideoContext().b.k) {
            j = getShortVideoContext().b.f12346m;
        } else if (getShortVideoContext().LJJIL()) {
            j = 1000;
        } else {
            String str = ShortVideoConfig.LJJIIZI;
            j = 0;
        }
        if (j2 >= j) {
            z = true;
        } else {
            z = false;
        }
        Bh(z);
        int i = 4;
        if (ev.LIZ.isEmpty() && ev.LIZIZ == 0) {
            I0(4);
            j6(4);
            return;
        }
        if (z) {
            i = 0;
        }
        j6(i);
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs == null || (c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE)) {
            return;
        }
        I0(0);
        j6(0);
    }

    @Override // X.C0R1F
    public final void R7(int i, boolean z) {
        D0().R7(i, z);
    }

    @Override // X.C0R1F
    public final void Cw(boolean z, boolean z2) {
        this.f.LJFF(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // X.C0R1F
    public final void sJ0(boolean z, boolean z2) {
        String uiTag;
        CameraShootMode cameraShootModeD2;
        if (z) {
            InterfaceC689590QuY interfaceC689590QuYZ0 = z0();
            if (interfaceC689590QuYZ0 == null || (uiTag = interfaceC689590QuYZ0.P1()) == null) {
                InterfaceC687510QrC interfaceC687510QrCF0 = F0();
                if (interfaceC687510QrCF0 != null && (cameraShootModeD2 = interfaceC687510QrCF0.d2()) != null) {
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
        D0().sJ0(z, z2);
        StoryBaseRecordControlProgressScene storyBaseRecordControlProgressSceneD0 = D0();
        if (storyBaseRecordControlProgressSceneD0.p != null && z) {
            storyBaseRecordControlProgressSceneD0.Ie().setVisibility(0);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    public StoryBaseRecordControlProgressComponent(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = i;
        this.d = this;
        Boolean bool = Boolean.TRUE;
        this.e = new C692300Qyv<>(bool);
        this.f = new C692300Qyv<>(new Pair(bool, Boolean.FALSE));
        this.g = new C692300Qyv<>(bool);
        this.h = new C692300Qyv<>(bool);
        this.i = new C692300Qyv<>(null);
        this.j = new C692300Qyv<>(0L);
        this.k = new C692300Qyv<>(bool);
        this.l = new C692300Qyv<>(null);
        this.f14025m = new C692300Qyv<>(null);
        this.n = new C692300Qyv<>(-1);
        this.o = new C692300Qyv<>(null);
        this.p = new C692300Qyv<>(null);
        this.q = new C692300Qyv<>(null);
        this.r = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.s = new C682550QjC(diContainer);
        this.f14026t = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.v = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.w = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.x = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.y = 15000;
        this.z = StudioCreateCameraSpecificationsRecord.LIZ();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1264));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }

    public StoryBaseRecordControlProgressScene x0(C692300Qyv progressMaxDuration, C692300Qyv progressClipAnchors, C692300Qyv progressClipWithStitch, C692300Qyv retakeState, C692300Qyv retakeVideoContext, C692300Qyv retakeProgressClipAnchors, C692300Qyv retakeProgressClipWithStitch, C692300Qyv progressSegmentVisible, C689040Qtf c689040Qtf, C689040Qtf c689040Qtf2, C692300Qyv recordLayoutBubbleView, Function0 function0) {
        Intrinsics.checkNotNullParameter(progressMaxDuration, "progressMaxDuration");
        Intrinsics.checkNotNullParameter(progressClipAnchors, "progressClipAnchors");
        Intrinsics.checkNotNullParameter(progressClipWithStitch, "progressClipWithStitch");
        Intrinsics.checkNotNullParameter(retakeState, "retakeState");
        Intrinsics.checkNotNullParameter(retakeVideoContext, "retakeVideoContext");
        Intrinsics.checkNotNullParameter(retakeProgressClipAnchors, "retakeProgressClipAnchors");
        Intrinsics.checkNotNullParameter(retakeProgressClipWithStitch, "retakeProgressClipWithStitch");
        Intrinsics.checkNotNullParameter(progressSegmentVisible, "progressSegmentVisible");
        Intrinsics.checkNotNullParameter(recordLayoutBubbleView, "recordLayoutBubbleView");
        return new StoryBaseRecordControlProgressScene(this.a, progressMaxDuration, progressClipAnchors, progressClipWithStitch, retakeState, retakeVideoContext, retakeProgressClipAnchors, retakeProgressClipWithStitch, progressSegmentVisible, c689040Qtf2, function0, 8192);
    }
}
