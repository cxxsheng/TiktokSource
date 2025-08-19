package com.ss.android.ugc.aweme.tools.live;

import X.AbstractC687310Qqs;
import X.AbstractC694000R3z;
import X.C01B5;
import X.C01ZR;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0R1K;
import X.C0R40;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2382801I9j;
import X.C3069010u;
import X.C414570G7g;
import X.C429650GmG;
import X.C683960QlT;
import X.C693630R2o;
import X.C701330RWe;
import X.C701580RXd;
import X.C703000Rb5;
import X.C841800WtT;
import X.InterfaceC2352381Gvx;
import X.InterfaceC2352431Gw2;
import X.InterfaceC419010GOi;
import X.InterfaceC429730GmO;
import X.InterfaceC681900Qi9;
import X.InterfaceC684500QmL;
import X.InterfaceC687120QqZ;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688470Qsk;
import X.InterfaceC688550Qss;
import X.InterfaceC688650Qt2;
import X.InterfaceC690560Qw7;
import X.InterfaceC694550R6c;
import X.InterfaceC694690R6q;
import X.InterfaceC694730R6u;
import X.InterfaceC694740R6v;
import X.InterfaceC694780R6z;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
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
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.LivePreviewEnableNewLiveCore;
import com.ss.android.ugc.aweme.property.LivePreviewStrategy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.tools.live.RecordLiveScene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETouchPointer;
import com.ss.ugc.aweme.creation.BizData;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public final class RecordLiveScene extends AbstractC687310Qqs implements BaseJediView, C0GR3, InterfaceC694740R6v, InterfaceC429730GmO, C0GR4 {
    public final ObjectContainer a;
    public final ShortVideoContext b;
    public final InterfaceC687550QrG c;
    public final InterfaceC687510QrC d;
    public final IRecordingOperationPanel e;
    public final Function1<Boolean, Unit> f;
    public final Function1<Integer, Unit> g;
    public final Function1<Boolean, Unit> h;
    public final InterfaceC681900Qi9 i;
    public final ActivityCallbackRegisterLogicComponent j;
    public final Lazy k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13611m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final List<VETouchPointer.TouchEvent> q;

    public RecordLiveScene() {
        throw null;
    }

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.AbstractC687310Qqs
    public final String getTag() {
        return "RecordLiveScene";
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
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

    public final View G() {
        return (View) this.o.getValue();
    }

    @Override // X.AbstractC687310Qqs
    public final boolean LLJJIJIIJIL() {
        LLJJJ().LJIIL();
        return true;
    }

    @Override // X.AbstractC687310Qqs
    public final boolean LLJJIJIL() {
        LLJJJ().LJIJ();
        return true;
    }

    public final InterfaceC694690R6q LLJJJIL() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC694690R6q) value;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0R6r] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0RAy] */
    public final InterfaceC694690R6q LLJJJ() {
        if (!this.l) {
            boolean z = true;
            this.l = true;
            final InterfaceC694690R6q interfaceC694690R6qLLJJJIL = LLJJJIL();
            Activity activity = getActivity();
            IRecordingOperationPanel iRecordingOperationPanel = this.e;
            boolean zBooleanValue = ((Boolean) LivePreviewStrategy.LIZ.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) LivePreviewEnableNewLiveCore.LIZ.getValue()).booleanValue();
            C2317371Fga.LJIILJJIL.LIZ();
            C2317371Fga.LJIILJJIL.LIZ();
            interfaceC694690R6qLLJJJIL.LJIJI(activity, iRecordingOperationPanel, zBooleanValue, zBooleanValue2, new int[]{C2382801I9j.LIZ, C2382801I9j.LIZIZ});
            interfaceC694690R6qLLJJJIL.LJIIJJI();
            interfaceC694690R6qLLJJJIL.LIZLLL(new InterfaceC2352381Gvx() { // from class: X.0R6r
                @Override // X.InterfaceC2352381Gvx
                public final void LIZ() {
                    ShortVideoContext shortVideoContext = this.LIZ.b;
                    if (shortVideoContext != null) {
                        Intrinsics.checkNotNull(shortVideoContext);
                        if ((!shortVideoContext.LJLLLL()) && interfaceC694690R6qLLJJJIL.LJIILL() != null) {
                            View viewLJIILL = interfaceC694690R6qLLJJJIL.LJIILL();
                            Intrinsics.checkNotNull(viewLJIILL);
                            viewLJIILL.setVisibility(0);
                        }
                    }
                }

                @Override // X.InterfaceC2352381Gvx
                public final void LIZIZ() {
                    ShortVideoContext shortVideoContext = this.LIZ.b;
                    if (shortVideoContext != null) {
                        Intrinsics.checkNotNull(shortVideoContext);
                        if ((!shortVideoContext.LJLLLL()) && interfaceC694690R6qLLJJJIL.LJIILL() != null) {
                            View viewLJIILL = interfaceC694690R6qLLJJJIL.LJIILL();
                            Intrinsics.checkNotNull(viewLJIILL);
                            viewLJIILL.setVisibility(8);
                        }
                    }
                }
            });
            interfaceC694690R6qLLJJJIL.LJIILIIL();
            final InterfaceC687550QrG interfaceC687550QrG = this.c;
            InterfaceC688470Qsk interfaceC688470Qsk = C2317371Fga.LJIIZILJ;
            if (interfaceC687550QrG.getCameraFacing() != 1) {
                z = false;
            }
            interfaceC688470Qsk.LIZJ(z);
            interfaceC694690R6qLLJJJIL.LJIILIIL();
            interfaceC694690R6qLLJJJIL.LJ(new InterfaceC2352431Gw2() { // from class: X.0RAy
                @Override // X.InterfaceC2352431Gw2
                public final View G() {
                    return interfaceC687550QrG.G();
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LJ() {
                    ((InterfaceC694730R6u) this.LIZ.n.getValue()).LIZLLL();
                }

                @Override // X.InterfaceC2352431Gw2
                public final int getCameraType() {
                    return ((InterfaceC694730R6u) this.LIZ.n.getValue()).getCameraType();
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LIZIZ() {
                    Function1<Boolean, Unit> function1 = this.LIZ.h;
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                    }
                    interfaceC687550QrG.Kf1(C1496380ovx.LIZ("bpea-camera_tools_live_scene_release"), true, false);
                }

                @Override // X.InterfaceC2352431Gw2
                public final boolean LJJJLL() {
                    if (this.LIZ.c.l0().getCameraController().LLJJI().LJJIIJ() == 3) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC2352431Gw2
                public final Point LLIILZL() {
                    VESize vESizeLLIILZL = interfaceC687550QrG.l0().getCameraController().LLIILZL();
                    return new Point(vESizeLLIILZL.width, vESizeLLIILZL.height);
                }

                @Override // X.InterfaceC2352431Gw2
                public final float getPreviewFps() {
                    return this.LIZ.c.l0().getMediaController().LJIILIIL();
                }

                @Override // X.InterfaceC2352431Gw2
                public final Point LJIILJJIL() {
                    VESize renderSize;
                    VEDisplaySettings vEDisplaySettingsLJJJJZI = interfaceC687550QrG.l0().getMediaController().LJJJJZI();
                    if (vEDisplaySettingsLJJJJZI == null || (renderSize = vEDisplaySettingsLJJJJZI.getRenderSize()) == null) {
                        return null;
                    }
                    return new Point(renderSize.width, renderSize.height);
                }

                @Override // X.InterfaceC2352431Gw2
                public final List<Point> LLD() {
                    List<TEFrameSizei> listLLD = this.LIZ.c.l0().getCameraController().LLD();
                    if (listLLD != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLD, 10));
                        for (TEFrameSizei tEFrameSizei : listLLD) {
                            arrayList.add(new Point(tEFrameSizei.a, tEFrameSizei.b));
                        }
                        return arrayList;
                    }
                    return null;
                }

                @Override // X.InterfaceC2352431Gw2
                public final C695820RAz getCameraECInfo() {
                    C632030Oju cameraECInfo = ((ICaptureSessionProtoService) this.LIZ.p.getValue()).getCameraController().getCameraECInfo();
                    if (cameraECInfo == null) {
                        return null;
                    }
                    C695820RAz c695820RAz = new C695820RAz();
                    c695820RAz.LIZJ = cameraECInfo.LIZJ;
                    c695820RAz.LIZ = cameraECInfo.LIZ;
                    c695820RAz.LIZIZ = cameraECInfo.LIZIZ;
                    return c695820RAz;
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LJIIL() {
                    Lifecycle lifecycle;
                    Lifecycle.State currentState;
                    Function1<Boolean, Unit> function1 = this.LIZ.h;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                    Scene parentScene = this.LIZ.getParentScene();
                    if ((parentScene != null && (lifecycle = parentScene.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) || !IExternalService.Companion.ensureReady().publishService().isPublishing()) {
                        interfaceC687550QrG.CO0(C1496380ovx.LIZ("bpea-camera_tools_live_scene_open"), true);
                    }
                    if (!interfaceC687550QrG.gk0()) {
                        G().setVisibility(0);
                    }
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LIZLLL(boolean z2) {
                    Function1<Boolean, Unit> function1 = this.LIZ.f;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(z2));
                    }
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LJI(boolean z2) {
                    ((InterfaceC694730R6u) this.LIZ.n.getValue()).LIZIZ(z2);
                }

                @Override // X.InterfaceC2352431Gw2
                public final void startZoom(float f) {
                    this.LIZ.c.l0().getCameraController().startZoom(f);
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LIZJ(int i) {
                    ((ICaptureSessionProtoService) this.LIZ.p.getValue()).getCameraController().setExposureCompensation(i);
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LLZILL(int i, int i2) {
                    this.LIZ.c.l0().getCameraController().LLILL(new VESize(i, i2));
                }

                @Override // X.InterfaceC2352431Gw2
                public final void setPreviewSize(int i, int i2) {
                    interfaceC687550QrG.l0().getMediaController().LJJIIJZLJL(new VESize(i, i2));
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LIZ(float f, float f2) {
                    Activity activity2 = this.LIZ.getActivity();
                    if (activity2 != null) {
                        RecordLiveScene recordLiveScene = this.LIZ;
                        ((ICaptureSessionProtoService) recordLiveScene.p.getValue()).getCameraController().LLJILLL(new VEFocusSettings((int) f, (int) f2, G().getWidth(), G().getHeight(), activity2.getResources().getDisplayMetrics().density, null));
                    }
                }

                @Override // X.InterfaceC2352431Gw2
                public final void LJFF(float f, float f2, float f3, float f4, int i, int i2, int i3) {
                    if (i2 >= 0 && i2 < this.LIZ.q.size()) {
                        ((ICaptureSessionProtoService) this.LIZ.p.getValue()).getEffectController().LJJLIIIJILLIZJL(new VETouchPointer(i, this.LIZ.q.get(i2), f, f2, f3, f4), i3);
                    }
                }
            });
        }
        return LLJJJIL();
    }

    @Override // X.AbstractC687310Qqs
    public final void hide() {
        InterfaceC694690R6q interfaceC694690R6qLLJJJ = LLJJJ();
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        interfaceC694690R6qLLJJJ.LJIILLIIL((ViewGroup) view);
        ((InterfaceC694730R6u) this.n.getValue()).LIZ();
        C2317371Fga.LJIIZILJ.LJIIL((InterfaceC694550R6c) this.f13611m.getValue());
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        if (componentCallbacks2RequireActivity instanceof C0GX3) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.LJJIJIIJIL(this);
            }
        } else {
            C0GX3 c0gx32 = (C0GX3) this.a.LJIILIIL(null, InterfaceC688550Qss.class);
            if (c0gx32 != null) {
                c0gx32.LJJIJIIJIL(this);
            }
        }
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.i;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZIZ();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent;
        C429650GmG c429650GmG;
        C2317371Fga.LJIIZILJ.LJIIL((InterfaceC694550R6c) this.f13611m.getValue());
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        boolean z = componentCallbacks2RequireActivity instanceof C0GX3;
        if (z) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.LJJIJIIJIL(this);
            }
        } else {
            C0GX3 c0gx32 = (C0GX3) this.a.LJIILIIL(null, InterfaceC688550Qss.class);
            if (c0gx32 != null) {
                c0gx32.LJJIJIIJIL(this);
            }
        }
        if (C2317371Fga.LJIIZILJ.LJIIJ()) {
            if (z) {
                C0GX3 c0gx33 = (C0GX3) componentCallbacks2RequireActivity;
                if (c0gx33 != null) {
                    c0gx33.X(this);
                }
            } else {
                Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688550Qss.class, new ALambdaS900S0100000_16(this, 1155));
            }
        }
        LLJJJIL().LJIIJ();
        if (C3069010u.LIZ() && (activityCallbackRegisterLogicComponent = this.j) != null && (c429650GmG = (C429650GmG) activityCallbackRegisterLogicComponent.f12556m.getValue()) != null) {
            c429650GmG.LJFF(this);
        }
        super.onDestroyView();
    }

    @Override // X.AbstractC687310Qqs
    public final void show() {
        String shootWay;
        String enterFrom;
        String str;
        AVChallenge aVChallengeLJIJ;
        String str2;
        boolean z;
        boolean z2;
        Context baseContext;
        String str3;
        List<InterfaceC687120QqZ> listBH0;
        Boolean boolValueOf;
        String str4;
        Creation creation;
        BizData bizData;
        Map<String, String> passThrough;
        FeatureCameraTab featureCameraTabLJIIJ;
        List<FeatureCameraTabMode> modeList;
        boolean z3;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.i;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZ();
        }
        LLJJJ().LJIIL();
        IRecordingOperationPanel iRecordingOperationPanel = this.e;
        if (iRecordingOperationPanel != null) {
            iRecordingOperationPanel.updateLiveBackgroundView();
        }
        Bundle bundle = new Bundle();
        ShortVideoContext shortVideoContext = this.b;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        bundle.putString("shoot_way", shootWay);
        ShortVideoContext shortVideoContext2 = this.b;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        bundle.putString("record_page_enter_from", enterFrom);
        bundle.putString("video_id", C1289670jYY.LIZIZ());
        String str5 = C1289670jYY.LIZLLL;
        if (str5 == null) {
            str5 = "";
        }
        bundle.putString("request_id", str5);
        ShortVideoContext shortVideoContext3 = this.b;
        if (shortVideoContext3 != null) {
            str = shortVideoContext3.x;
        } else {
            str = null;
        }
        bundle.putString("sourceParams", str);
        int i = 0;
        if (C01B5.LIZ() == 1) {
            ShortVideoContext shortVideoContext4 = this.b;
            if (shortVideoContext4 != null && (featureCameraTabLJIIJ = C701330RWe.LJIIJ(shortVideoContext4)) != null && (modeList = featureCameraTabLJIIJ.getModeList()) != null) {
                if ((modeList instanceof Collection) && modeList.isEmpty()) {
                    z3 = false;
                    boolValueOf = Boolean.valueOf(z3);
                } else {
                    Iterator<T> it = modeList.iterator();
                    loop0: while (it.hasNext()) {
                        List<FeatureCameraTabMode> subModeList = ((FeatureCameraTabMode) it.next()).getSubModeList();
                        if (!(subModeList instanceof Collection) || !subModeList.isEmpty()) {
                            Iterator<T> it2 = subModeList.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((FeatureCameraTabMode) it2.next()).getModeId(), "live")) {
                                    z3 = true;
                                    break loop0;
                                }
                            }
                        }
                    }
                    z3 = false;
                    boolValueOf = Boolean.valueOf(z3);
                }
            } else {
                boolValueOf = null;
            }
            ShortVideoContext shortVideoContext5 = this.b;
            if (shortVideoContext5 != null && (creation = shortVideoContext5.U6) != null && (bizData = creation.getBizData()) != null && (passThrough = bizData.getPassThrough()) != null) {
                str4 = passThrough.get("is_daily_mode");
            } else {
                str4 = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && Intrinsics.areEqual(str4, ProfileManager.VERSION)) {
                bundle.putString("is_daily_mode", "true");
            }
        }
        ShortVideoContext shortVideoContext6 = this.b;
        if ((shortVideoContext6 != null && (aVChallengeLJIJ = shortVideoContext6.LJIJ()) != null) || (aVChallengeLJIJ = C701580RXd.LIZ) != null) {
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), aVChallengeLJIJ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            bundle.putString("challenge", json);
        }
        bundle.putIntArray("surface_location", new int[]{G().getLeft(), G().getTop(), G().getRight(), G().getBottom()});
        bundle.putParcelable("surface_size", this.c.lg());
        bundle.putInt("preview_strategy", 0);
        bundle.putBoolean("use_back_icon", false);
        bundle.putLong("duration", System.currentTimeMillis());
        bundle.putLong("start_record_time", C683960QlT.LIZIZ);
        ShortVideoContext shortVideoContext7 = this.b;
        if (shortVideoContext7 == null || (str2 = shortVideoContext7.y) == null) {
            str2 = "default";
        }
        bundle.putString("extra_live_from_type", str2);
        ShortVideoContext shortVideoContext8 = this.b;
        if (shortVideoContext8 != null) {
            z = shortVideoContext8.n4;
        } else {
            z = false;
        }
        bundle.putBoolean("extra_only_live_type", z);
        if (C2317371Fga.LJIIZILJ.LJIIJ()) {
            Activity activity = getActivity();
            if (activity != null) {
                baseContext = activity.getBaseContext();
            } else {
                baseContext = null;
            }
            Intent intent = new Intent(baseContext, C2317371Fga.LJIIZILJ.LJIIIIZZ());
            ShortVideoContext shortVideoContext9 = this.b;
            if (shortVideoContext9 != null) {
                str3 = shortVideoContext9.x;
            } else {
                str3 = null;
            }
            bundle.putString("extra_live_source_params", str3);
            intent.putExtra("extra_start_live_optimization", true);
            intent.putExtra("extra_start_live_all_in_one", true);
            intent.putExtra("direct_enter_activity", true);
            intent.putExtras(bundle);
            InterfaceC687510QrC interfaceC687510QrC = this.d;
            if (interfaceC687510QrC != null && (listBH0 = interfaceC687510QrC.BH0()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listBH0) {
                    if (((InterfaceC687120QqZ) obj).LIZLLL() == null) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    InterfaceC687120QqZ interfaceC687120QqZ = (InterfaceC687120QqZ) it3.next();
                    Pair pair = TuplesKt.to(interfaceC687120QqZ.LIZIZ().getLabel(), interfaceC687120QqZ.LJ());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                intent.putExtra("camera_shoot_mode_info", C01ZR.LIZJ(linkedHashMap));
            }
            Activity activity2 = getActivity();
            if (activity2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent, 12351);
                activity2.overridePendingTransition(R.anim.fade_in, 0);
                C2317371Fga.LJIIZILJ.restoreVideoRecordActivity(activity2);
            }
        } else {
            InterfaceC694690R6q interfaceC694690R6qLLJJJ = LLJJJ();
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            interfaceC694690R6qLLJJJ.LJIILJJIL(bundle, (ViewGroup) view);
        }
        ShortVideoContext shortVideoContext10 = this.b;
        if (shortVideoContext10 != null && shortVideoContext10.b.g.isEmpty()) {
            C2317371Fga.LJIIZILJ.LJIIJJI((InterfaceC694550R6c) this.f13611m.getValue());
        }
        ShortVideoContext shortVideoContext11 = this.b;
        if (shortVideoContext11 != null) {
            z2 = shortVideoContext11.m4;
        } else {
            z2 = false;
        }
        C703000Rb5 c703000Rb5 = C703000Rb5.LIZLLL;
        if (!z2) {
            Effect effect = c703000Rb5.LIZIZ;
            int i2 = c703000Rb5.LIZJ;
            if (effect != null && i2 != -1) {
                LLJJJ().LIZIZ(i2, effect);
            }
            Function1<Integer, Unit> function1 = this.g;
            if (function1 != null) {
                function1.invoke(-1);
            }
            C841800WtT c841800WtT = new C841800WtT(i);
            Activity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            boolean zIsBlessingTagClicked = ((VideoRecordPreferences) c841800WtT.LIZ(activity3, VideoRecordPreferences.class)).isBlessingTagClicked(false);
            if ((i2 == 1 || i2 == 2) && !zIsBlessingTagClicked) {
                C841800WtT c841800WtT2 = new C841800WtT(i);
                Activity activity4 = getActivity();
                Intrinsics.checkNotNull(activity4);
                ((VideoRecordPreferences) c841800WtT2.LIZ(activity4, VideoRecordPreferences.class)).setBlessingTagClicked(true);
            }
        }
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        if (componentCallbacks2RequireActivity instanceof C0GX3) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.LJJLIL(this);
            }
        } else {
            C0GX3 c0gx32 = (C0GX3) this.a.LJIILIIL(null, InterfaceC688550Qss.class);
            if (c0gx32 != null) {
                c0gx32.LJJLIL(this);
            }
        }
        EffectPlatformExtension.LJ("live");
    }

    @Override // X.InterfaceC694740R6v
    public final void LLILIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (!C3069010u.LIZ()) {
            return;
        }
        try {
            outState.remove("android:fragments");
            Bundle bundle = outState.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle != null) {
                bundle.remove("android:support:fragments");
            }
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Context contextRequireSceneContext = requireSceneContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                Activity activity = getActivity();
                if (activity != null) {
                    activity.getIntent();
                }
                largeTransaction.getClass();
                LargeTransaction.LJIIL(contextRequireSceneContext, outState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.l.rec110", "oacsains1sta1", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0R6s] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent;
        C429650GmG c429650GmG;
        super.onActivityCreated(bundle);
        if (!C2317371Fga.LJIIZILJ.LJFF() && !C2317371Fga.LJIIZILJ.LIZ()) {
            RecordTaskManager.LIZIZ(new PreloadLiveCreateInfoTask(LLJJJIL()));
        }
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1151));
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC688650Qt2.class, new ALambdaS900S0100000_16(this, 1152));
        if (C3069010u.LIZ() && (activityCallbackRegisterLogicComponent = this.j) != null && (c429650GmG = (C429650GmG) activityCallbackRegisterLogicComponent.f12556m.getValue()) != null) {
            c429650GmG.LIZIZ(this);
        }
        Object objLJII3 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII3).IE0(ActivityCallbackRegisterLogicComponent.class, new ALambdaS900S0100000_16(this, 1153));
        if (C2317371Fga.LJIIZILJ.LJIIJ()) {
            if (getActivity() instanceof C0GX3) {
                ComponentCallbacks2 activity = getActivity();
                if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
                    c0gx3.LLIIZ(this);
                }
            } else {
                Object objLJII4 = this.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                ((InterfaceC419010GOi) objLJII4).IE0(InterfaceC688550Qss.class, new ALambdaS900S0100000_16(this, 1154));
            }
        }
        LLJJJ().LJI(new InterfaceC694780R6z() { // from class: X.0R6s
            @Override // X.InterfaceC694780R6z
            public final void LJJJLIIL(boolean z) {
                this.LIZ.c.gR(new C704130Rcu(z, false, true));
            }
        });
    }

    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        String shootWay;
        AVChallenge aVChallengeLJIJ;
        String str;
        boolean z;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        List<InterfaceC687120QqZ> listBH0;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!C2317371Fga.LJIIZILJ.LJIILJJIL()) {
            return;
        }
        String enterFrom = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            largeTransaction.LJ(contextRequireSceneContext, intent, null);
        }
        try {
            HashMap<String, String> mapLIZIZ = C01ZR.LIZIZ(intent.getStringExtra("extra_live_source_params"));
            if (mapLIZIZ != null) {
                str2 = mapLIZIZ.get("recreate_enable");
                str3 = mapLIZIZ.get("connect_status");
            } else {
                str2 = null;
                str3 = null;
            }
            if (C414570G7g.LIZ(str3)) {
                Bundle bundle = new Bundle();
                bundle.putString("sourceParams", intent.getStringExtra("extra_live_source_params"));
                LLJJJ().LJJJLZIJ(bundle);
            }
            if (!Intrinsics.areEqual(str2, "true")) {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.l.rec110", "oneint2", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        Bundle bundle2 = new Bundle();
        ShortVideoContext shortVideoContext = this.b;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        bundle2.putString("shoot_way", shootWay);
        ShortVideoContext shortVideoContext2 = this.b;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        bundle2.putString("record_page_enter_from", enterFrom);
        bundle2.putString("video_id", C1289670jYY.LIZIZ());
        String str4 = C1289670jYY.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        bundle2.putString("request_id", str4);
        bundle2.putString("sourceParams", intent.getStringExtra("extra_live_source_params"));
        ShortVideoContext shortVideoContext3 = this.b;
        if ((shortVideoContext3 != null && (aVChallengeLJIJ = shortVideoContext3.LJIJ()) != null) || (aVChallengeLJIJ = C701580RXd.LIZ) != null) {
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), aVChallengeLJIJ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            bundle2.putString("challenge", json);
        }
        bundle2.putIntArray("surface_location", new int[]{G().getLeft(), G().getTop(), G().getRight(), G().getBottom()});
        bundle2.putParcelable("surface_size", this.c.lg());
        bundle2.putInt("preview_strategy", 0);
        bundle2.putBoolean("use_back_icon", false);
        bundle2.putLong("duration", System.currentTimeMillis());
        bundle2.putLong("start_record_time", C683960QlT.LIZIZ);
        ShortVideoContext shortVideoContext4 = this.b;
        if (shortVideoContext4 == null || (str = shortVideoContext4.y) == null) {
            str = "default";
        }
        bundle2.putString("extra_live_from_type", str);
        ShortVideoContext shortVideoContext5 = this.b;
        if (shortVideoContext5 != null) {
            z = shortVideoContext5.n4;
        } else {
            z = false;
        }
        bundle2.putBoolean("extra_only_live_type", z);
        if (C2317371Fga.LJIIZILJ.LJIIJ() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.LLILLJJLI()) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                extras.putAll(bundle2);
            }
            intent.putExtra("recreate_enable", true);
            intent.setClass(requireSceneContext(), C2317371Fga.LJIIZILJ.LJIIIIZZ());
            intent.setFlags(603979776);
            intent.putExtra("direct_enter_activity", true);
            InterfaceC687510QrC interfaceC687510QrC = this.d;
            if (interfaceC687510QrC != null && (listBH0 = interfaceC687510QrC.BH0()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listBH0) {
                    if (((InterfaceC687120QqZ) obj).LIZLLL() == null) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC687120QqZ interfaceC687120QqZ = (InterfaceC687120QqZ) it.next();
                    Pair pair = TuplesKt.to(interfaceC687120QqZ.LIZIZ().getLabel(), interfaceC687120QqZ.LJ());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                intent.putExtra("camera_shoot_mode_info", C01ZR.LIZJ(linkedHashMap));
            }
            Activity activity = getActivity();
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                return;
            }
            return;
        }
        LLJJJ().LJFF(bundle2);
    }

    @Override // X.C0GR3
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && isVisible() && this.e != null) {
            if (((Boolean) LivePreviewStrategy.LIZ.getValue()).booleanValue()) {
                ((InterfaceC694730R6u) this.n.getValue()).LIZJ();
            }
            this.e.closeRecording();
            return true;
        }
        return false;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC687310Qqs, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d444b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        CameraShootMode cameraShootModeFindCameraShootModeByLabel;
        if (i == 12351 && i2 == -1) {
            if (intent != null && (extras = intent.getExtras()) != null && !extras.isEmpty()) {
                String stringExtra = intent.getStringExtra("label");
                if (Intrinsics.areEqual(stringExtra, CameraShootMode.SHOOT_MODE_SNAP.getLabel())) {
                    stringExtra = CameraShootMode.SHOOT_MODE_PHOTO.getLabel();
                } else if (Intrinsics.areEqual(stringExtra, CameraShootMode.SHOOT_MODE_SPLIT.getLabel())) {
                    stringExtra = CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND.getLabel();
                }
                InterfaceC687510QrC interfaceC687510QrC = this.d;
                if (interfaceC687510QrC != null) {
                    if (stringExtra == null || (cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(stringExtra)) == null) {
                        cameraShootModeFindCameraShootModeByLabel = CameraShootMode.SHOOT_MODE_PHOTO;
                    }
                    interfaceC687510QrC.pG(0, cameraShootModeFindCameraShootModeByLabel, true);
                }
            } else {
                IRecordingOperationPanel iRecordingOperationPanel = this.e;
                if (iRecordingOperationPanel != null) {
                    iRecordingOperationPanel.closeRecording();
                    return true;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }

    public RecordLiveScene(ObjectContainer diContainer, ShortVideoContext shortVideoContext, InterfaceC690560Qw7 cameraApiComponent, InterfaceC687510QrC interfaceC687510QrC, IRecordingOperationPanel iRecordingOperationPanel, Function1 function1, Function1 function12, Function1 function13, ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.a = diContainer;
        this.b = shortVideoContext;
        this.c = cameraApiComponent;
        this.d = interfaceC687510QrC;
        this.e = iRecordingOperationPanel;
        this.f = function1;
        this.g = function12;
        this.h = function13;
        this.i = null;
        this.j = activityCallbackRegisterLogicComponent;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(796));
        this.f13611m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1080));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1081));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1078));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1079));
        this.q = CollectionsKt__CollectionsKt.listOf((Object[]) new VETouchPointer.TouchEvent[]{VETouchPointer.TouchEvent.BEGAN, VETouchPointer.TouchEvent.MOVED, VETouchPointer.TouchEvent.STATIONARY, VETouchPointer.TouchEvent.ENDED, VETouchPointer.TouchEvent.CANCELED});
    }
}
