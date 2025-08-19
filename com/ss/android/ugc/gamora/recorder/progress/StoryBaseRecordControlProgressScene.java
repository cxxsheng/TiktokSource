package com.ss.android.ugc.gamora.recorder.progress;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0QLV;
import X.C0R00;
import X.C0R03;
import X.C0R1K;
import X.C0R50;
import X.C0RBX;
import X.C1DRD;
import X.C2276541Dwv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680320Qfb;
import X.C682680QjP;
import X.C683810QlE;
import X.C686960QqJ;
import X.C689040Qtf;
import X.C689980QvB;
import X.C690170QvU;
import X.C692300Qyv;
import X.C692710Qza;
import X.C693630R2o;
import X.C739390Ssg;
import X.InterfaceC419010GOi;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC686860Qq9;
import X.InterfaceC687550QrG;
import X.InterfaceC688490Qsm;
import X.InterfaceC688550Qss;
import X.InterfaceC690700QwL;
import X.InterfaceC692690QzY;
import X.InterfaceC692800Qzj;
import X.InterfaceC692890Qzs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS543S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.RecordLayoutPresenter;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper.MultiEditMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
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
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public class StoryBaseRecordControlProgressScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] P;
    public FrameLayout A;
    public FrameLayout B;
    public ImageView C;
    public FrameLayout D;
    public FrameLayout E;
    public RemoteImageView F;
    public final C683810QlE G;
    public final C680150QfK H;
    public final C680150QfK I;

    /* renamed from: J, reason: collision with root package name */
    public final C680150QfK f14027J;
    public final C680320Qfb K;
    public final C680160QfL L;
    public final C680160QfL M;
    public C692710Qza N;

    /* renamed from: O, reason: collision with root package name */
    public int f14028O;
    public final ObjectContainer a;
    public final C689040Qtf<Long> b;
    public final C689040Qtf<Pair<List<TimeSpeedModelExtension>, Long>> c;
    public final C689040Qtf<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> d;
    public final C689040Qtf<Integer> e;
    public final C689040Qtf<RetakeVideoContext> f;
    public final C689040Qtf<Pair<List<TimeSpeedModelExtension>, Long>> g;
    public final C689040Qtf<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> h;
    public final C689040Qtf<Boolean> i;
    public final C689040Qtf<Pair<Boolean, Boolean>> j;
    public final Function0<Boolean> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public ProgressSegmentView f14029m;
    public View n;
    public RecordLayoutPresenter o;
    public C0R00 p;
    public View q;
    public ImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f14030t;
    public View u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public InterfaceC428000Gjb z;

    public StoryBaseRecordControlProgressScene() {
        throw null;
    }

    public int LLJJL() {
        return -1;
    }

    public int LLJLIL() {
        return -1;
    }

    public int LLLII() {
        return R.id.u3c;
    }

    public int LLLIIL() {
        return R.id.r8w;
    }

    public int LLLIILIL() {
        return -1;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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

    public final C0R00 Ie() {
        C0R00 c0r00 = this.p;
        if (c0r00 != null) {
            return c0r00;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recordLayout");
        return null;
    }

    public final ImageView LLJJJ() {
        ImageView imageView = this.C;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorSchemeIcon");
        return null;
    }

    public final FrameLayout LLJJJIL() {
        FrameLayout frameLayout = this.A;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorSchemeLayout");
        return null;
    }

    public final View LLJLLIL() {
        View view = this.q;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteLast");
        return null;
    }

    public final ImageView LLJLLL() {
        ImageView imageView = this.s;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flowGoNextButton");
        return null;
    }

    public final ViewGroup LLJZIJLIL() {
        ViewGroup viewGroup = this.f14030t;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flowStickerViewParent");
        return null;
    }

    public final ImageView LLL() {
        ImageView imageView = this.r;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("goNextButton");
        return null;
    }

    public final ProgressSegmentView LLLFF() {
        ProgressSegmentView progressSegmentView = this.f14029m;
        if (progressSegmentView != null) {
            return progressSegmentView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("progressSegmentView");
        return null;
    }

    public final InterfaceC692890Qzs LLLIIIIL() {
        return (InterfaceC692890Qzs) this.f14027J.getValue(this, P[3]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.H.getValue(this, P[1]);
    }

    @Override // com.bytedance.scene.Scene
    public void onResume() {
        super.onResume();
        Ie().LJIILJJIL();
    }

    public void i3() {
        String strLl0 = LLLIIIIL().Ll0();
        LLLIIIIL().MF0("general");
        LLLIIIIL().Dn(strLl0);
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        InterfaceC428000Gjb interfaceC428000Gjb = this.z;
        if (interfaceC428000Gjb != null) {
            Intrinsics.checkNotNull(interfaceC428000Gjb);
            if (interfaceC428000Gjb.isShowing()) {
                InterfaceC428000Gjb interfaceC428000Gjb2 = this.z;
                Intrinsics.checkNotNull(interfaceC428000Gjb2);
                interfaceC428000Gjb2.dismiss();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "aigcEffectApi", "getAigcEffectApi()Lcom/ss/android/ugc/gamora/recorder/aigc/AIGCEffectApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StoryBaseRecordControlProgressScene.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        P = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C692710Qza c692710Qza;
        super.onDestroyView();
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692800Qzj interfaceC692800Qzj = (InterfaceC692800Qzj) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690700QwL.class);
        if ((interfaceC692800Qzj instanceof InterfaceC692800Qzj) && (c692710Qza = this.N) != null) {
            Intrinsics.checkNotNull(c692710Qza);
            interfaceC692800Qzj.LLJJJ(c692710Qza);
        }
        RecordLayoutPresenter recordLayoutPresenter = this.o;
        if (recordLayoutPresenter != null) {
            recordLayoutPresenter.LJIIIZ.dispose();
            recordLayoutPresenter.LJIIIZ.clear();
        }
        ProgressSegmentView progressSegmentViewLLLFF = LLLFF();
        if (progressSegmentViewLLLFF != null) {
            progressSegmentViewLLLFF.A.removeAllUpdateListeners();
            progressSegmentViewLLLFF.B.removeAllUpdateListeners();
        }
    }

    public final void LLLILZ() {
        if (getShortVideoContext().b.k && getShortVideoContext().LJII() < getShortVideoContext().LJIILIIL()) {
            CreativeStyleToastFactory.LIZJ(getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f112a01));
            return;
        }
        if (getShortVideoContext().S5 != null && getShortVideoContext().S5.getClips().size() > getShortVideoContext().LIZLLL().size()) {
            CreativeStyleToastFactory.LIZJ(getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f118bb4));
            return;
        }
        if (getShortVideoContext().b.k) {
            MultiEditMobEventHelper.LIZJ(getShortVideoContext().LJI().size());
        }
        AVPerformance.a.start("av_video_edit_first_frame", "splitRecordToEditStart");
        LLLIIIIL().NT0().LIZIZ();
        CameraVBoost.LIZ();
        LLLIIIIL().C80(null);
        if (C689980QvB.LIZIZ != null) {
            C689980QvB.LIZIZ = null;
        }
    }

    public void LLLILZJ() {
        this.c.observe(this, new AObjectS286S0100000_16(this, 811));
        this.d.observe(this, new AObjectS286S0100000_16(this, 812));
        this.b.observe(this, new AObjectS286S0100000_16(this, 813));
        this.f.observe(this, new AObjectS286S0100000_16(this, 814));
        this.g.observe(this, new AObjectS286S0100000_16(this, 815));
        this.h.observe(this, new AObjectS286S0100000_16(this, 816));
        this.e.observe(this, new AObjectS286S0100000_16(this, 817));
        this.i.observe(this, new AObjectS286S0100000_16(this, 821));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1340));
        if (C686960QqJ.LIZ(getShortVideoContext())) {
            C690170QvU.LJ(this, InterfaceC686860Qq9.class, new ALambdaS900S0100000_16(this, 1339));
        }
    }

    public void Bh(boolean z) {
        LLL().setSelected(z);
    }

    public void LLLILZLLLI(int i) {
        LLJLLIL().setVisibility(i);
    }

    public void j6(int i) {
        LLL().setVisibility(i);
    }

    public final void h9(boolean z) {
        int i;
        if (this.p == null) {
            return;
        }
        C0R00 c0r00Ie = Ie();
        if (z) {
            i = 1;
        } else {
            i = 4;
        }
        c0r00Ie.setImportantForAccessibility(i);
        if (!z) {
            Ie().performAccessibilityAction(128, null);
        }
    }

    public final int LLJJIJIL(Pair<Boolean, Boolean> pair) {
        int i;
        if (pair == null) {
            C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.j;
            if (c689040Qtf != null) {
                pair = c689040Qtf.getValue();
            } else {
                pair = null;
            }
        }
        int i2 = this.w;
        int i3 = 0;
        if (pair != null && pair.getFirst().booleanValue()) {
            i = this.v;
        } else {
            i = 0;
        }
        int i4 = i2 + i;
        if (pair != null && pair.getSecond().booleanValue()) {
            i3 = this.x;
        }
        return i4 + i3;
    }

    public final void LLJJIJIIJIL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC428000Gjb interfaceC428000Gjb = this.z;
        if (interfaceC428000Gjb != null) {
            Intrinsics.checkNotNull(interfaceC428000Gjb);
            if (interfaceC428000Gjb.isShowing() && !LLLIIIIL().CY()) {
                return;
            }
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = getResources().getString(R.string.__res_0x7f11232e);
        c1drd.LIZIZ(getResources().getString(R.string.__res_0x7f11230c), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene$clickDeleteLast$dialogBuilder$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    return;
                }
                CreativeMonitorExperiment.LJII("delete_clip", new ALambdaS900S0100000_16(this.a, 1338));
                this.a.LLLIIIIL().on0(new C0R50("delete last fragment"));
                List<String> _segmentsBeautyInfoList = BeautyInfoBuriedPoint.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(_segmentsBeautyInfoList, "_segmentsBeautyInfoList");
                CollectionsKt__MutableCollectionsKt.removeLastOrNull(_segmentsBeautyInfoList);
                CollectionsKt__MutableCollectionsKt.removeLastOrNull(BeautyInfoBuriedPoint.LIZJ);
            }
        });
        c1drd.LIZ(getResources().getString(R.string.__res_0x7f110cca), new ACListenerS543S0100000_16(this, 27));
        Activity activity = getActivity();
        if (activity != null) {
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activity, 1407, c1drd);
            interfaceC428000GjbLIZ.show();
            this.z = interfaceC428000GjbLIZ;
        }
    }

    /* JADX WARN: Type inference failed for: r0v75, types: [X.0Qza] */
    @Override // com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(LLLII());
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ProgressSegmentView progressSegmentView = (ProgressSegmentView) viewRequireViewById;
        Intrinsics.checkNotNullParameter(progressSegmentView, "<set-?>");
        this.f14029m = progressSegmentView;
        LLLFF().setVisibility(0);
        int iLLJJL = LLJJL();
        if (iLLJJL != -1) {
            this.D = (FrameLayout) requireViewById(iLLJJL);
        }
        int iLLJLIL = LLJLIL();
        if (iLLJLIL != -1) {
            this.E = (FrameLayout) requireViewById(iLLJLIL);
        }
        int iLLLIILIL = LLLIILIL();
        if (iLLLIILIL != -1) {
            this.F = (RemoteImageView) requireViewById(iLLLIILIL);
        }
        View viewRequireViewById2 = requireViewById(LLLIIL());
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        C0R00 c0r00 = (C0R00) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(c0r00, "<set-?>");
        this.p = c0r00;
        Ie().setShortVideoContext(getShortVideoContext());
        Ie().setVisibility(0);
        if (C686960QqJ.LIZ(getShortVideoContext())) {
            this.N = new InterfaceC688490Qsm() { // from class: X.0Qza
                @Override // X.InterfaceC688490Qsm
                public final void LIZ() {
                    this.LIZ.getShortVideoContext().k6 = true;
                    this.LIZ.Ie().LJIJJLI(3);
                }

                @Override // X.InterfaceC688490Qsm
                public final void LIZIZ() {
                    this.LIZ.getShortVideoContext().k6 = false;
                    this.LIZ.getShortVideoContext().l6 = false;
                    this.LIZ.Ie().LJIJJLI(6);
                }

                @Override // X.InterfaceC688490Qsm
                public final void LIZLLL() {
                    this.LIZ.getShortVideoContext().k6 = true;
                    this.LIZ.getShortVideoContext().l6 = true;
                    this.LIZ.Ie().LJIJJLI(5);
                }

                @Override // X.InterfaceC688490Qsm
                public final boolean LIZJ() {
                    InterfaceC688810QtI interfaceC688810QtIIH0;
                    C692300Qyv<Boolean> c692300QyvEa;
                    if (!this.LIZ.Ie().LJIIIIZZ()) {
                        return false;
                    }
                    StoryBaseRecordControlProgressScene storyBaseRecordControlProgressScene = this.LIZ;
                    C683810QlE c683810QlE = storyBaseRecordControlProgressScene.G;
                    KProperty<Object>[] kPropertyArr = StoryBaseRecordControlProgressScene.P;
                    InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) c683810QlE.getValue(storyBaseRecordControlProgressScene, kPropertyArr[0]);
                    if (interfaceC685810QoS == null || (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) == null || (c692300QyvEa = interfaceC688810QtIIH0.ea()) == null || !Intrinsics.areEqual(c692300QyvEa.getValue(), Boolean.FALSE)) {
                        StoryBaseRecordControlProgressScene storyBaseRecordControlProgressScene2 = this.LIZ;
                        if (storyBaseRecordControlProgressScene2.G.getValue(storyBaseRecordControlProgressScene2, kPropertyArr[0]) != null) {
                            return false;
                        }
                    }
                    return true;
                }
            };
        }
        LLLILZJ();
        View viewRequireViewById3 = requireViewById(R.id.d8f);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.A = frameLayout;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.d8g), "requireViewById(...)");
        View viewRequireViewById4 = requireViewById(R.id.d8d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.B = (FrameLayout) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.d8e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById5;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.C = imageView;
        View viewRequireViewById6 = requireViewById(R.id.i_6_res_0x7f0a3fd2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById6;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.f14030t = viewGroup;
        View viewRequireViewById7 = requireViewById(R.id.y22);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.u = viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.clb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        ImageView imageView2 = (ImageView) viewRequireViewById8;
        Intrinsics.checkNotNullParameter(imageView2, "<set-?>");
        this.s = imageView2;
        C0R00 c0r00Ie = Ie();
        FrameLayout frameLayout2 = this.B;
        View view = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorSchemeBackground");
            frameLayout2 = null;
        }
        c0r00Ie.setColorSchemeBackground(frameLayout2);
        if (getShortVideoContext().W4) {
            Ie().LJIIZILJ();
        }
        LLJJJIL().bringToFront();
        View viewRequireViewById9 = requireViewById(R.id.r_q_res_0x7f0a7869);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.n = viewRequireViewById9;
        Activity activity = getActivity();
        if (activity != null) {
            Ie().setActivity(activity);
        }
        C0R00 c0r00Ie2 = Ie();
        C680320Qfb c680320Qfb = this.K;
        KProperty<?>[] kPropertyArr = P;
        c0r00Ie2.setRecordLogicCallbackApi((InterfaceC688550Qss) c680320Qfb.getValue(this, kPropertyArr[4]));
        RecordLayoutPresenter recordLayoutPresenter = new RecordLayoutPresenter(this.a, SceneExtensionsKt.LIZ(this), (InterfaceC687550QrG) this.I.getValue(this, kPropertyArr[2]), new ALambdaS847S0100000_16(this, 1266), getShortVideoContext(), Ie(), new ALambdaS900S0100000_16(this, 1341), new CameraShootSource(this.a, new ALambdaS847S0100000_16(this, 1265)));
        recordLayoutPresenter.LIZ();
        this.o = recordLayoutPresenter;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            View view2 = this.n;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextGroupContainer");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.j;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 825));
        }
        C690170QvU.LJ(this, C0R03.class, new ALambdaS900S0100000_16(this, 1342));
        C690170QvU.LJ(this, InterfaceC686860Qq9.class, new ALambdaS900S0100000_16(this, 1343));
        View viewRequireViewById10 = requireViewById(R.id.muq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.q = viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.cla);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        ImageView imageView3 = (ImageView) viewRequireViewById11;
        Intrinsics.checkNotNullParameter(imageView3, "<set-?>");
        this.r = imageView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLLIL(), new ACListenerS40S0100000_2(this, 4446));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLL(), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0R09
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.LLLILZ();
            }
        });
        View view3 = this.u;
        if (view3 != null) {
            view = view3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("flowDeleteLast");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4447));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLLL(), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0R0A
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.LLLILZ();
            }
        });
        LLJZIJLIL().setVisibility(8);
        LLL().setBackgroundResource(R.drawable.__res_0x7f084aaa);
        LLJLLL().setBackgroundResource(R.drawable.__res_0x7f084aaa);
    }

    public void R7(int i, boolean z) {
        Ie().LJIILLIIL(i, z);
    }

    public final void sJ0(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                FrameLayout frameLayout = this.E;
                if (frameLayout != null) {
                    C682680QjP.LIZ(frameLayout);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.E;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(0);
            return;
        }
        if (z2) {
            FrameLayout frameLayout3 = this.E;
            if (frameLayout3 == null) {
                return;
            }
            C682680QjP.LIZIZ(frameLayout3);
            return;
        }
        FrameLayout frameLayout4 = this.E;
        if (frameLayout4 == null) {
            return;
        }
        frameLayout4.setVisibility(4);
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

    @Override // com.bytedance.scene.Scene
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZ() || RecordPageEnableAndInflater.LIZIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            return ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d2e82);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e82, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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

    public StoryBaseRecordControlProgressScene(ObjectContainer diContainer, C692300Qyv progressMaxDuration, C692300Qyv progressClipAnchors, C692300Qyv progressClipWithStitch, C692300Qyv retakeState, C692300Qyv retakeVideoContext, C692300Qyv retakeProgressClipAnchors, C692300Qyv retakeProgressClipWithStitch, C692300Qyv progressSegmentVisible, C689040Qtf c689040Qtf, Function0 function0, int i) {
        function0 = (i & 4096) != 0 ? null : function0;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(progressMaxDuration, "progressMaxDuration");
        Intrinsics.checkNotNullParameter(progressClipAnchors, "progressClipAnchors");
        Intrinsics.checkNotNullParameter(progressClipWithStitch, "progressClipWithStitch");
        Intrinsics.checkNotNullParameter(retakeState, "retakeState");
        Intrinsics.checkNotNullParameter(retakeVideoContext, "retakeVideoContext");
        Intrinsics.checkNotNullParameter(retakeProgressClipAnchors, "retakeProgressClipAnchors");
        Intrinsics.checkNotNullParameter(retakeProgressClipWithStitch, "retakeProgressClipWithStitch");
        Intrinsics.checkNotNullParameter(progressSegmentVisible, "progressSegmentVisible");
        this.a = diContainer;
        this.b = progressMaxDuration;
        this.c = progressClipAnchors;
        this.d = progressClipWithStitch;
        this.e = retakeState;
        this.f = retakeVideoContext;
        this.g = retakeProgressClipAnchors;
        this.h = retakeProgressClipWithStitch;
        this.i = progressSegmentVisible;
        this.j = c689040Qtf;
        this.k = function0;
        this.l = 0;
        this.v = C2276541Dwv.LIZIZ();
        this.w = C2276541Dwv.LIZJ();
        this.x = C2276541Dwv.LIZ();
        this.y = StudioCreateCameraSpecificationsRecord.LIZ() ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : 0;
        this.G = new C683810QlE(diContainer);
        this.H = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.I = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f14027J = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.K = new C680320Qfb(diContainer);
        this.L = C680170QfM.LIZIZ(diContainer, C0RBX.class);
        this.M = C680170QfM.LIZIZ(diContainer, InterfaceC692690QzY.class);
    }
}
