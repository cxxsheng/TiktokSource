package com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi;

import X.AbstractC765770Tu8;
import X.AbstractC770800U5j;
import X.C091N;
import X.C1077650e2a;
import X.C1DRD;
import X.C1H2L;
import X.C2233401CMt;
import X.C2233411CMu;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C759160TjT;
import X.C763960TrD;
import X.C765650Ttw;
import X.C765760Tu7;
import X.C765780Tu9;
import X.C765800TuB;
import X.InterfaceC679930Qey;
import X.InterfaceC763910Tr8;
import X.InterfaceC765660Ttx;
import X.InterfaceC765680Ttz;
import X.InterfaceC766050Tua;
import X.RunnableC765630Ttu;
import Y.ACListenerS31S0200000_18;
import Y.ACListenerS46S0100000_9;
import Y.ACListenerS532S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.RecentUseExp;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.CoverDiagnosisFullEnable;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.services.coverchoose.CoverEventInfo;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperience;
import com.ss.android.ugc.aweme.setting.CoverSaveAsyncExperiment;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.impl.VideoCoverChooseImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.RecentUseViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.PreviewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.aweme.shortvideo.newcover.NewCoverLayerMobParams;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.android.ugc.aweme.shortvideo.newcover.VideoPublishCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes11.dex */
public final class NaviScene extends AbstractC770800U5j implements InterfaceC765680Ttz, InterfaceC763910Tr8 {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final RunnableC765630Ttu A;
    public DuxTextTitleBar b;
    public ViewGroup c;
    public ViewGroup d;
    public View e;
    public GenerateCoverDiagnoseWithHelper f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12450m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public InterfaceC679930Qey q;
    public boolean r;
    public EffectTextViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f12451t;
    public final CompletableJob u;
    public final CoroutineScope v;
    public Map<String, ? extends Object> w;
    public boolean x;
    public final C765650Ttw y;
    public NleCoverEditExportModel z;

    public final AbstractC765770Tu8 LLJLLIL() {
        return (AbstractC765770Tu8) this.g.getValue(this, B[0]);
    }

    public final ICoverEditData LLJLLL() {
        return (ICoverEditData) this.i.getValue(this, B[2]);
    }

    public final C765800TuB LLJZIJLIL() {
        return (C765800TuB) this.k.getValue(this, B[4]);
    }

    public final NewCoverMob LLL() {
        return (NewCoverMob) this.f12450m.getValue(this, B[5]);
    }

    public final NCChooseEditActivityParams LLLFF() {
        return (NCChooseEditActivityParams) this.j.getValue(this, B[3]);
    }

    public final PreviewApiComponent LLLII() {
        return (PreviewApiComponent) this.h.getValue(this, B[1]);
    }

    public final void LLJJL() {
        QmiHandler.removeCallbacks2(this.l, this.A);
        this.l.post(new Runnable() { // from class: X.0Tty
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC679930Qey interfaceC679930Qey = this.a.q;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                    this.a.q = null;
                }
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLLII().lx().LJIIZILJ(this.y);
    }

    public final boolean LLLILZJ() {
        InfiniCoverEditData infiniCoverEditData;
        VideoPublishCoverEditData videoPublishCoverEditData;
        if (LLJLLL() instanceof VideoPublishCoverEditData) {
            ICoverEditData iCoverEditDataLLJLLL = LLJLLL();
            if (!(iCoverEditDataLLJLLL instanceof VideoPublishCoverEditData) || (videoPublishCoverEditData = (VideoPublishCoverEditData) iCoverEditDataLLJLLL) == null) {
                return false;
            }
            return videoPublishCoverEditData.isReeditAfterPublish();
        }
        if (!(LLJLLL() instanceof InfiniCoverEditData)) {
            return false;
        }
        ICoverEditData iCoverEditDataLLJLLL2 = LLJLLL();
        if (!(iCoverEditDataLLJLLL2 instanceof InfiniCoverEditData) || (infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJLLL2) == null) {
            return false;
        }
        return infiniCoverEditData.isReeditAfterPublish();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        View view = this.e;
        if (view != null && CoverDiagnosisFullEnable.LIZ()) {
            C2233401CMt c2233401CMt = new C2233401CMt(new C2233411CMu(0L, null, 118));
            c2233401CMt.LIZ(CollectionsKt__CollectionsJVMKt.listOf(view), AFLambdaS431S0000000_18.get$arr$(2));
            c2233401CMt.LIZJ();
        }
    }

    public final void LLJJJIL() {
        ImageView imageView;
        View view = this.e;
        if (view != null) {
            C759160TjT.LJ(view);
        }
        C1077650e2a.LIZ.getClass();
        if (((int) (LargeFontModeService.LIZ().getCurrentFontScale() * 100)) > 100) {
            View view2 = this.e;
            if ((view2 instanceof ImageView) && (imageView = (ImageView) view2) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0816c1);
            }
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            C759160TjT.LIZ(viewGroup);
        }
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 != null) {
            C759160TjT.LIZ(viewGroup2);
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setClickable(true);
        }
        View view4 = this.e;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS31S0200000_18(view4, this, 2));
        }
    }

    public final void LLLILZLLLI() {
        NewCoverLayerMobParams newCoverLayerMobParams;
        long previewCoverStartTimeInMilliseconds;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        CoverClipParams coverClipParams;
        boolean z = true;
        if (LLJLLL().isCoverImageEdited()) {
            float videoCoverStartTimeInMilliseconds = LLJLLL().getVideoCoverStartTimeInMilliseconds();
            NleCoverEditExportModel nleCoverEditExportModel = this.z;
            if (nleCoverEditExportModel != null && (nleCoverEditDraftModel = nleCoverEditExportModel.getNleCoverEditDraftModel()) != null && (coverClipParams = nleCoverEditDraftModel.getCoverClipParams()) != null) {
                previewCoverStartTimeInMilliseconds = coverClipParams.getPreviewCoverStartTimeInMilliseconds();
            } else {
                previewCoverStartTimeInMilliseconds = 0;
            }
            if (videoCoverStartTimeInMilliseconds == previewCoverStartTimeInMilliseconds && !LLLII().lx().LJIJ()) {
                z = false;
            }
        }
        String enterFrom = LLLFF().getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        CoverEventInfo coverDiagnosisEvent = VideoCoverChooseImpl.LIZ().getCoverDiagnosisEvent(LLJLLL().getAwemeId());
        NewCoverMob newCoverMobLLL = LLL();
        NleCoverEditExportModel nleCoverEditExportModel2 = this.z;
        if (nleCoverEditExportModel2 != null) {
            newCoverLayerMobParams = nleCoverEditExportModel2.getNewCoverLayerMobParams();
        } else {
            newCoverLayerMobParams = null;
        }
        newCoverMobLLL.LJJIIJ(newCoverLayerMobParams, z, enterFrom, coverDiagnosisEvent);
    }

    @Override // X.InterfaceC763910Tr8
    public final boolean onBackPressed() {
        AbstractC765770Tu8 abstractC765770Tu8LLJLLIL = LLJLLIL();
        if (Intrinsics.areEqual(abstractC765770Tu8LLJLLIL, C765780Tu9.LIZ)) {
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LLJJIJIL(context, new ALambdaS902S0100000_18(this, 123));
            return true;
        }
        if (Intrinsics.areEqual(abstractC765770Tu8LLJLLIL, C765760Tu7.LIZ)) {
            if (LLJLLL().isCoverImageEdited()) {
                LLJLIL(true, null);
                return true;
            }
            vw(0L);
            LLJJJ(new ALambdaS955S0100000_18(this, 5));
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NaviScene.class, "config", "getConfig()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/Config;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NaviScene.class, "previewApiComponent", "getPreviewApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/preview/PreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NaviScene.class, "coverEditData", "getCoverEditData()Lcom/ss/android/ugc/aweme/shortvideo/newcover/ICoverEditData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NaviScene.class, "params", "getParams()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NaviScene.class, "newCoverEditContext", "getNewCoverEditContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/NewCoverEditContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NaviScene.class, "newCoverMob", "getNewCoverMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(NaviScene.class, "backPressProcessorManager", "getBackPressProcessorManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/BackPressProcessorManager;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(NaviScene.class, "pickFrameApiComponent", "getPickFrameApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/pick/PickFrameApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(NaviScene.class, "performSave", "getPerformSave()Lkotlinx/coroutines/flow/MutableSharedFlow;", 0);
        Reflection.property1(propertyReference1Impl9);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public final void LLLIILIL() {
        if (LLLILZJ()) {
            DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
        }
        if (Intrinsics.areEqual(LLJLLIL(), C765780Tu9.LIZ)) {
            if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                C759160TjT.LIZ(this.c);
                C759160TjT.LJ(this.d);
            }
            ViewGroup viewGroup = this.d;
            if (viewGroup != null && !ViewExtensionsKt.isVisibile(viewGroup)) {
                TextView textView = this.f12451t;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else {
                TextView textView2 = this.f12451t;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        }
        if (LLLILZJ()) {
            AbstractC765770Tu8 abstractC765770Tu8LLJLLIL = LLJLLIL();
            abstractC765770Tu8LLJLLIL.getClass();
            if (Intrinsics.areEqual(abstractC765770Tu8LLJLLIL, C765760Tu7.LIZ)) {
                if (CoverDiagnoseExperience.INSTANCE.enable() == 1) {
                    View view = this.e;
                    if (view != null) {
                        C759160TjT.LJ(view);
                    }
                    ViewGroup viewGroup2 = this.c;
                    if (viewGroup2 != null) {
                        C759160TjT.LIZ(viewGroup2);
                    }
                    View view2 = this.e;
                    if (view2 != null) {
                        view2.setClickable(true);
                    }
                    View view3 = this.e;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS31S0200000_18(view3, this, 3));
                        return;
                    }
                    return;
                }
                View view4 = this.e;
                if (view4 == null) {
                    return;
                }
                C759160TjT.LIZ(view4);
                return;
            }
            if (!LLJLLIL().LIZ()) {
                return;
            }
            if (CoverDiagnoseExperience.INSTANCE.enable() == 1) {
                LLJJJIL();
                return;
            }
            View view5 = this.e;
            if (view5 == null) {
                return;
            }
            C759160TjT.LIZ(view5);
            return;
        }
        if (CoverDiagnosisFullEnable.LIZ() && LLJLLIL().LIZ()) {
            LLJJJIL();
            return;
        }
        View view6 = this.e;
        if (view6 == null) {
            return;
        }
        C759160TjT.LIZ(view6);
    }

    @Override // X.InterfaceC765680Ttz
    public final void vw(long j) {
        LLJJL();
        this.l.postDelayed(this.A, j);
    }

    public final void LLJJJ(final Function2<? super NleCoverEditExportModel, ? super Integer, Unit> function2) {
        if (getActivity() == null) {
            return;
        }
        LLLII().lx().LJIILL(NewCoverEditResUtils.LIZIZ(LLJZIJLIL().LIZ), new InterfaceC766050Tua() { // from class: X.0Ttv
            @Override // X.InterfaceC766050Tua
            public final void LIZ(NleCoverEditExportModel nleCoverEditExportModel) {
                Intrinsics.checkNotNullParameter(nleCoverEditExportModel, "nleCoverEditExportModel");
                this.LIZ.LLJJL();
                function2.invoke(nleCoverEditExportModel, null);
            }

            @Override // X.InterfaceC766050Tua
            public final void onFail(int i, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ.LLJJL();
                function2.invoke(null, Integer.valueOf(i));
            }
        });
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onViewCreated$3", f = "NaviScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onViewCreated$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = NaviScene.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ViewGroup viewGroup;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.Z$0;
                Scene parentScene = NaviScene.this.getParentScene();
                View view = null;
                if (parentScene != null) {
                    view = parentScene.getView();
                }
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    AutoTransition autoTransition = new AutoTransition();
                    autoTransition.setDuration(200L);
                    TransitionManager.beginDelayedTransition(viewGroup, autoTransition);
                }
                if (z) {
                    View view2 = NaviScene.this.getView();
                    Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                    LayoutParamExtensionsKt.LIZLLL(view2, 0);
                } else {
                    View view3 = NaviScene.this.getView();
                    Intrinsics.checkNotNullExpressionValue(view3, "getView(...)");
                    LayoutParamExtensionsKt.LIZLLL(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0Ttw] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0Ttu] */
    public NaviScene(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.g = C680170QfM.LIZ(this.a, AbstractC765770Tu8.class);
        this.h = C680170QfM.LIZ(this.a, PreviewApiComponent.class);
        this.i = C680170QfM.LIZ(this.a, ICoverEditData.class);
        this.j = C680170QfM.LIZ(this.a, NCChooseEditActivityParams.class);
        this.k = C680170QfM.LIZ(this.a, C765800TuB.class);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NaviScene_<init>_handler");
        this.l = transmitHandler;
        this.f12450m = C680170QfM.LIZ(this.a, NewCoverMob.class);
        this.n = C680170QfM.LIZ(this.a, C763960TrD.class);
        this.o = C680170QfM.LIZIZ(this.a, InterfaceC765660Ttx.class);
        this.p = C680170QfM.LIZIZ(this.a, MutableSharedFlow.class);
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.u = completableJobSupervisorJob$default;
        this.v = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(completableJobSupervisorJob$default));
        this.w = MapsKt__MapsKt.emptyMap();
        this.x = true;
        this.y = new C1H2L() { // from class: X.0Ttw
            @Override // X.C1H2L
            public final void LIZ(int i, Object obj, String str) {
            }

            @Override // X.C1H2L
            public final void LIZIZ() {
            }

            @Override // X.C1H2L
            public final void LJ() {
            }

            @Override // X.C1H2L
            public final void LJFF() {
            }

            @Override // X.C1H2L
            public final void onRenderComplete() {
                NaviScene naviScene = this.LIZ;
                if (naviScene.x) {
                    naviScene.w = naviScene.LLLII().lx().LJIIJJI();
                    this.LIZ.x = false;
                }
            }

            @Override // X.C1H2L
            public final boolean LIZJ(String layerId) {
                Intrinsics.checkNotNullParameter(layerId, "layerId");
                return false;
            }

            @Override // X.C1H2L
            public final void LIZLLL(boolean z, NleCoverEditDraftModel nleCoverTemplateDraftModel) {
                Intrinsics.checkNotNullParameter(nleCoverTemplateDraftModel, "nleCoverTemplateDraftModel");
            }
        };
        this.A = new Runnable() { // from class: X.0Ttu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity = this.a.getActivity();
                if (activity == null) {
                    return;
                }
                NaviScene naviScene = this.a;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZJ = "保存中";
                naviScene.q = CreativeStyleProgressFactory.LIZ(activity, 1531, creativeStyleProgressBuilder);
                InterfaceC679930Qey interfaceC679930Qey = this.a.q;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.show();
                }
            }
        };
    }

    public static int LLLILZ(List list) {
        float fFloatValue;
        float fFloatValue2;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) it.next()).floatValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(Float.valueOf(Float.parseFloat(str)));
            }
            if (arrayList != null) {
                float fFloatValue3 = ((Number) arrayList.get(0)).floatValue();
                float fFloatValue4 = ((Number) arrayList.get(1)).floatValue();
                if (arrayList != null) {
                    fFloatValue = ((Number) arrayList.get(2)).floatValue();
                    fFloatValue2 = ((Number) arrayList.get(3)).floatValue();
                } else {
                    fFloatValue = 1.0f;
                    fFloatValue2 = 1.0f;
                }
                if (fFloatValue3 != 0.0f || fFloatValue4 != 0.0f || fFloatValue != 1.0f || fFloatValue2 != 1.0f) {
                    return 1;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLIIL(CoverClipParams coverClipParams) {
        boolean zPG0;
        int i;
        List<Float> arrayList;
        RectF rectFPS;
        float[] fArrXC;
        MutableLiveData mutableLiveDataYc;
        PreviewRatioConfig previewRatioConfig;
        Bitmap bitmapRT0;
        File fileLIZJ;
        long jXf0;
        AspectRatio previewRatio = null;
        InterfaceC765660Ttx interfaceC765660Ttx = (InterfaceC765660Ttx) this.a.LJIILIIL(null, InterfaceC765660Ttx.class);
        if (interfaceC765660Ttx != null) {
            zPG0 = interfaceC765660Ttx.PG0();
        } else {
            zPG0 = false;
        }
        coverClipParams.setPreviewCoverFromAlbum(zPG0);
        if (!coverClipParams.getPreviewCoverFromAlbum()) {
            if (interfaceC765660Ttx != null) {
                jXf0 = interfaceC765660Ttx.xf0();
            } else {
                jXf0 = -1;
            }
            coverClipParams.setPreviewCoverStartTimeInMilliseconds(jXf0);
        }
        if (interfaceC765660Ttx != null && (bitmapRT0 = interfaceC765660Ttx.rT0()) != null) {
            if (Intrinsics.areEqual(LLLFF().getEnterFrom(), "edit_page")) {
                fileLIZJ = NewCoverEditResUtils.LIZLLL(LLJZIJLIL().LIZ);
            } else {
                fileLIZJ = NewCoverEditResUtils.LIZJ(LLJZIJLIL().LIZ);
            }
            if (!CoverToolsExperienceOpt.INSTANCE.enable() && CoverSaveAsyncExperiment.INSTANCE.enable()) {
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
                String absolutePath = fileLIZJ.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                NewCoverEditResUtils.LJIIIZ(lifecycleScope, bitmapRT0, absolutePath, null);
            } else {
                String absolutePath2 = fileLIZJ.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                NewCoverEditResUtils.LJIIIIZZ(bitmapRT0, absolutePath2, null);
            }
            coverClipParams.setPreviewCoverOriginPath(fileLIZJ.getAbsolutePath());
            coverClipParams.setPreviewCoverOriginWidth(bitmapRT0.getWidth());
            coverClipParams.setPreviewCoverOriginHeight(bitmapRT0.getHeight());
        }
        PreviewApiComponent previewApiComponent = (PreviewApiComponent) this.a.LJIILIIL(null, PreviewApiComponent.class);
        if (previewApiComponent != null && (mutableLiveDataYc = previewApiComponent.Yc()) != null && (previewRatioConfig = (PreviewRatioConfig) mutableLiveDataYc.getValue()) != null) {
            previewRatio = previewRatioConfig.getPreviewRatio();
        }
        if (Intrinsics.areEqual(previewRatio, AspectRatio.Ratio16_10.INSTANCE)) {
            i = 1;
        } else {
            i = 2;
        }
        coverClipParams.setPreviewAspectRatio(i);
        if (previewApiComponent == null || (fArrXC = previewApiComponent.xC()) == null || (arrayList = ArraysKt___ArraysKt.toMutableList(fArrXC)) == null) {
            arrayList = new ArrayList<>();
        }
        coverClipParams.setPreviewMatrix(arrayList);
        if (previewApiComponent != null && (rectFPS = previewApiComponent.PS()) != null) {
            coverClipParams.setPreviewClipRect(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(rectFPS.left), Float.valueOf(rectFPS.top), Float.valueOf(rectFPS.right), Float.valueOf(rectFPS.bottom)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0281 A[Catch: all -> 0x043d, TryCatch #0 {all -> 0x043d, blocks: (B:100:0x0223, B:103:0x022a, B:105:0x0232, B:107:0x0236, B:108:0x023a, B:113:0x0247, B:115:0x024d, B:117:0x0253, B:119:0x025b, B:121:0x0261, B:122:0x0265, B:124:0x026b, B:126:0x0271, B:128:0x0277, B:152:0x02ca, B:154:0x02d4, B:157:0x02dc, B:159:0x030a, B:161:0x0324, B:175:0x0403, B:177:0x0411, B:179:0x041c, B:162:0x032b, B:164:0x0365, B:166:0x0371, B:167:0x038b, B:169:0x03e0, B:171:0x03ef, B:173:0x03f5, B:174:0x03f9, B:180:0x0421, B:185:0x0430, B:131:0x0281, B:133:0x0287, B:135:0x028d, B:137:0x0293, B:139:0x029f, B:141:0x02a5, B:142:0x02a9, B:144:0x02af, B:146:0x02b5, B:148:0x02bb, B:151:0x02c5), top: B:190:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c5 A[Catch: all -> 0x043d, TryCatch #0 {all -> 0x043d, blocks: (B:100:0x0223, B:103:0x022a, B:105:0x0232, B:107:0x0236, B:108:0x023a, B:113:0x0247, B:115:0x024d, B:117:0x0253, B:119:0x025b, B:121:0x0261, B:122:0x0265, B:124:0x026b, B:126:0x0271, B:128:0x0277, B:152:0x02ca, B:154:0x02d4, B:157:0x02dc, B:159:0x030a, B:161:0x0324, B:175:0x0403, B:177:0x0411, B:179:0x041c, B:162:0x032b, B:164:0x0365, B:166:0x0371, B:167:0x038b, B:169:0x03e0, B:171:0x03ef, B:173:0x03f5, B:174:0x03f9, B:180:0x0421, B:185:0x0430, B:131:0x0281, B:133:0x0287, B:135:0x028d, B:137:0x0293, B:139:0x029f, B:141:0x02a5, B:142:0x02a9, B:144:0x02af, B:146:0x02b5, B:148:0x02bb, B:151:0x02c5), top: B:190:0x0223 }] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIIIL(com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel r11) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene.LLLIIIIL(com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel):void");
    }

    public final void LLJJIJIL(Context context, Function1<? super Boolean, Unit> function1) {
        C765800TuB c765800TuBLLJZIJLIL = LLJZIJLIL();
        if (!c765800TuBLLJZIJLIL.LIZIZ && !c765800TuBLLJZIJLIL.LJ) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = getString(R.string.__res_0x7f1162d4);
        c1drd.LIZIZ(getString(R.string.__res_0x7f111e60), new ACListenerS532S0100000_3(function1, 18));
        c1drd.LIZ(getString(R.string.__res_0x7f110cca), new ACListenerS532S0100000_3(function1, 19));
        CreativeStyleDialogFactory.LIZ(context, 1904, c1drd).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIZZ(com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel r6, java.lang.Integer r7) {
        /*
            r5 = this;
            java.lang.String r3 = ""
            r4 = 1
            if (r6 != 0) goto L35
            if (r7 == 0) goto L33
            int r1 = r7.intValue()
            r0 = 1006(0x3ee, float:1.41E-42)
            if (r1 == r0) goto L18
            int r1 = r7.intValue()
            r0 = 1007(0x3ef, float:1.411E-42)
            if (r1 != r0) goto L33
            r4 = 2
        L18:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob r2 = r5.LLL()
            com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams r0 = r5.LLLFF()
            java.lang.String r0 = r0.getEnterFrom()
            if (r0 == 0) goto L27
            r3 = r0
        L27:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r2.getClass()
            r0 = 0
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob.LJJIIJZLJL(r1, r3, r0)
            return
        L33:
            r4 = 3
            goto L18
        L35:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob r1 = r5.LLL()
            com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams r0 = r5.LLLFF()
            java.lang.String r0 = r0.getEnterFrom()
            if (r0 == 0) goto L44
            r3 = r0
        L44:
            r1.getClass()
            r0 = 0
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob.LJJIIJZLJL(r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene.LLLIZZ(com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel, java.lang.Integer):void");
    }

    public final void LLJLIL(boolean z, NleCoverEditDraftModel nleCoverEditDraftModel) {
        int i;
        Activity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        boolean z2 = false;
        if (z) {
            i = 0;
            if (nleCoverEditDraftModel != null) {
                intent.putExtra("intent_draft_cover_edit_model", (Serializable) nleCoverEditDraftModel);
                C765800TuB c765800TuBLLJZIJLIL = LLJZIJLIL();
                if (c765800TuBLLJZIJLIL.LIZIZ || c765800TuBLLJZIJLIL.LJ) {
                    z2 = true;
                }
                intent.putExtra("intent_has_edited", z2);
            }
        } else {
            i = -1;
            if (LLJLLL() instanceof VideoPublishCoverEditData) {
                ICoverEditData iCoverEditDataLLJLLL = LLJLLL();
                Intrinsics.checkNotNull(iCoverEditDataLLJLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.newcover.VideoPublishCoverEditData");
                VideoPublishEditModel model = ((VideoPublishCoverEditData) iCoverEditDataLLJLLL).getModel();
                Intrinsics.checkNotNull(model, "null cannot be cast to non-null type java.io.Serializable");
                intent.putExtra("intent_publish_edit_model", (Serializable) model);
            } else if (LLJLLL() instanceof InfiniCoverEditData) {
                ICoverEditData iCoverEditDataLLJLLL2 = LLJLLL();
                Intrinsics.checkNotNull(iCoverEditDataLLJLLL2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData");
                CreationData creationData = ((InfiniCoverEditData) iCoverEditDataLLJLLL2).getCreationData();
                Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type java.io.Serializable");
                intent.putExtra("intent_publish_creation_data", (Serializable) creationData);
            }
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJII(activity, i, intent);
        } else {
            activity.setResult(i, intent);
        }
        activity.finish();
        activity.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    /* JADX WARN: Type inference failed for: r0v88, types: [T, kotlin.Unit] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        EffectTextViewModel effectTextViewModel;
        MutableStateFlow<Boolean> mutableStateFlow;
        Flow flowOnEach;
        Flow flowOnEach2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) view;
        this.b = duxTextTitleBar;
        this.c = (ViewGroup) findViewById(R.id.e_2_res_0x7f0a26b3);
        this.d = (ViewGroup) findViewById(R.id.e_3_res_0x7f0a26b4);
        this.f12451t = (TextView) findViewById(R.id.djp);
        this.e = findViewById(R.id.e_6_res_0x7f0a26b7);
        if (CoverToolsExperienceOpt.INSTANCE.enable() && !LLLFF().isNewSlidesBigCover()) {
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                C759160TjT.LJ(viewGroup);
            }
            ViewGroup viewGroup2 = this.c;
            if (viewGroup2 != null) {
                viewGroup2.setClickable(true);
            }
            ViewGroup viewGroup3 = this.c;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new ACListenerS46S0100000_9(this, 25));
            }
            ViewGroup viewGroup4 = this.d;
            if (viewGroup4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS46S0100000_9(this, 26));
            }
        } else {
            ViewGroup viewGroup5 = this.c;
            if (viewGroup5 != null) {
                C759160TjT.LIZ(viewGroup5);
            }
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(duxTextTitleBar.getContext());
        DuxTextTitleBar duxTextTitleBar2 = this.b;
        if (duxTextTitleBar2 != null) {
            layoutParams = duxTextTitleBar2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        C680150QfK c680150QfK = this.n;
        KProperty<?>[] kPropertyArr = B;
        ((C763960TrD) c680150QfK.getValue(this, kPropertyArr[6])).LIZ(this);
        DuxTextTitleBar duxTextTitleBar3 = this.b;
        if (duxTextTitleBar3 != null) {
            if (Intrinsics.areEqual(LLJLLIL(), C765780Tu9.LIZ)) {
                duxTextTitleBar3.setEndText(R.string.__res_0x7f11718b);
                if (Intrinsics.areEqual(LLLFF().getEnterFrom(), "edit_page") || VideoCoverEditUsePixelTemplateAB.LIZ()) {
                    duxTextTitleBar3.setStartText(R.string.__res_0x7f110bd2);
                } else {
                    duxTextTitleBar3.setStartText(R.string.__res_0x7f11718a);
                }
                duxTextTitleBar3.setUseBackIcon(false);
                duxTextTitleBar3.getEndText().setTypeface(Typeface.create("PingFangSC-Medium", 0));
                LLLIILIL();
                DuxTextTitleBar duxTextTitleBar4 = this.b;
                if (duxTextTitleBar4 != null) {
                    duxTextTitleBar4.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initClipFeature$1
                        @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                        public final void onBackClick(View view2) {
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (NoDoubleClickUtils.isDoubleClick(view2)) {
                                return;
                            }
                            if (this.a.LLJLLL().isSlidesBigCover() && this.a.LLLFF().getFromChangeCover()) {
                                NaviScene naviScene = this.a;
                                C680160QfL c680160QfL = naviScene.o;
                                KProperty<?>[] kPropertyArr2 = NaviScene.B;
                                InterfaceC765660Ttx interfaceC765660Ttx = (InterfaceC765660Ttx) c680160QfL.getValue(naviScene, kPropertyArr2[7]);
                                if (interfaceC765660Ttx == null || !interfaceC765660Ttx.b91()) {
                                    NaviScene naviScene2 = this.a;
                                    InterfaceC765660Ttx interfaceC765660Ttx2 = (InterfaceC765660Ttx) naviScene2.o.getValue(naviScene2, kPropertyArr2[7]);
                                    if (interfaceC765660Ttx2 != null) {
                                        interfaceC765660Ttx2.jN0();
                                        return;
                                    }
                                    return;
                                }
                            }
                            NaviScene naviScene3 = this.a;
                            Context context = view2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            naviScene3.LLJJIJIL(context, new ALambdaS902S0100000_18(this.a, BuildConfig.VERSION_CODE));
                        }

                        @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                        public final void onEndBtnClick(View view2) {
                            InfiniCoverEditData infiniCoverEditData;
                            CreationData creationData;
                            InfiniProjectData editorData;
                            InfiniCoverEditData infiniCoverEditData2;
                            CreationData creationData2;
                            InfiniProjectData editorData2;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (NoDoubleClickUtils.isDoubleClick(view2)) {
                                return;
                            }
                            if (CoverAutoCutFrameExp.LIZ()) {
                                ICoverEditData iCoverEditDataLLJLLL = this.a.LLJLLL();
                                if ((iCoverEditDataLLJLLL instanceof InfiniCoverEditData) && (infiniCoverEditData2 = (InfiniCoverEditData) iCoverEditDataLLJLLL) != null && (creationData2 = infiniCoverEditData2.getCreationData()) != null && (editorData2 = creationData2.getEditorData()) != null) {
                                    editorData2.setCoverUsedAutoCut(AutoCutManager.LIZLLL);
                                }
                                ICoverEditData iCoverEditDataLLJLLL2 = this.a.LLJLLL();
                                if ((iCoverEditDataLLJLLL2 instanceof InfiniCoverEditData) && (infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJLLL2) != null && (creationData = infiniCoverEditData.getCreationData()) != null && (editorData = creationData.getEditorData()) != null) {
                                    editorData.setUserClickAutoCut(AutoCutManager.LJ);
                                }
                            }
                            CoverDiagnosePanel.LJI = null;
                            AutoCutManager autoCutManager = AutoCutManager.LIZ;
                            AutoCutManager.LJFF.setEmpty();
                            NaviScene naviScene = this.a;
                            Activity activity = naviScene.getActivity();
                            if (activity != null) {
                                PreviewNleImageRender.y = false;
                                naviScene.vw(0L);
                                InterfaceC765660Ttx interfaceC765660Ttx = (InterfaceC765660Ttx) naviScene.a.LJIILIIL(null, InterfaceC765660Ttx.class);
                                if (interfaceC765660Ttx != null) {
                                    interfaceC765660Ttx.uR();
                                }
                                naviScene.LLLII().Fv0(new ALambdaS491S0200000_18(naviScene, activity, 39));
                            }
                        }
                    });
                }
            } else if (Intrinsics.areEqual(LLJLLIL(), C765760Tu7.LIZ)) {
                duxTextTitleBar3.setEndText(R.string.__res_0x7f11718c);
                if (LLJLLL().isCoverImageEdited()) {
                    duxTextTitleBar3.setStartText(R.string.__res_0x7f11718a);
                } else {
                    duxTextTitleBar3.setStartText(R.string.__res_0x7f110bd2);
                }
                duxTextTitleBar3.setUseBackIcon(false);
                LLLIILIL();
                DuxTextTitleBar duxTextTitleBar5 = this.b;
                if (duxTextTitleBar5 != null) {
                    duxTextTitleBar5.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initEditFeature$1
                        @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                        public final void onBackClick(View view2) {
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (NoDoubleClickUtils.isDoubleClick(view2)) {
                                return;
                            }
                            C765800TuB c765800TuBLLJZIJLIL = this.a.LLJZIJLIL();
                            if ((c765800TuBLLJZIJLIL.LIZIZ || c765800TuBLLJZIJLIL.LJ || c765800TuBLLJZIJLIL.LIZJ) && !this.a.LLJLLL().isCoverImageEdited()) {
                                PreviewNleImageRender.y = false;
                                this.a.vw(0L);
                                NaviScene naviScene = this.a;
                                naviScene.LLJJJ(new ALambdaS955S0100000_18(naviScene, 4));
                                return;
                            }
                            this.a.LLJLIL(true, null);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                        public final void onEndBtnClick(View view2) {
                            AspectRatio previewRatio;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (NoDoubleClickUtils.isDoubleClick(view2)) {
                                return;
                            }
                            PreviewNleImageRender.y = true;
                            this.a.vw(0L);
                            if (((Boolean) RecentUseExp.LIZ.getValue()).booleanValue() || RecentUseExp.LIZ()) {
                                Activity activity = this.a.getActivity();
                                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                                ViewModel viewModel = ViewModelProviders.of((FragmentActivity) activity).get((Class<ViewModel>) RecentUseViewModel.class);
                                NaviScene naviScene = this.a;
                                Map<String, ? extends Object> map = naviScene.w;
                                Map<String, Object> mapLJIIJJI = naviScene.LLLII().lx().LJIIJJI();
                                PreviewRatioConfig previewRatioConfig = (PreviewRatioConfig) this.a.LLLII().Yc().getValue();
                                if (previewRatioConfig != null) {
                                    previewRatio = previewRatioConfig.getPreviewRatio();
                                } else {
                                    previewRatio = null;
                                }
                                viewModel.getClass();
                                RecentUseViewModel.al1(map, true ^ (previewRatio instanceof AspectRatio.Ratio16_10), mapLJIIJJI);
                            }
                            NaviScene naviScene2 = this.a;
                            naviScene2.LLJJJ(new ALambdaS594S0200000_18(naviScene2, view2, 0));
                        }
                    });
                }
            }
            duxTextTitleBar3.getEndText().setWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextTitleBar3.getEndText().setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ViewGroup.LayoutParams layoutParams2 = duxTextTitleBar3.getEndText().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            duxTextTitleBar3.getEndText().setPadding(0, 0, 0, 0);
            duxTextTitleBar3.getEndText().setGravity(17);
            duxTextTitleBar3.getEndText().setTextSize(1, 13.0f);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                duxTextTitleBar3.getEndText().setBackgroundResource(R.drawable.__res_0x7f0806e6);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            duxTextTitleBar3.setEndTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061b58));
            duxTextTitleBar3.setStartTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061b58));
            AbstractC765770Tu8 abstractC765770Tu8LLJLLIL = LLJLLIL();
            abstractC765770Tu8LLJLLIL.getClass();
            if (Intrinsics.areEqual(abstractC765770Tu8LLJLLIL, C765760Tu7.LIZ)) {
                duxTextTitleBar3.getEndText().setEnabled(false);
                duxTextTitleBar3.getEndText().setAlpha(0.8f);
                LLLII().lN0().observe(this, new C091N(new ALambdaS902S0100000_18(duxTextTitleBar3, 122)));
            }
            Flow flow = (Flow) this.p.getValue(this, kPropertyArr[8]);
            if (flow != null && (flowOnEach2 = FlowKt.onEach(flow, new NaviScene$initViewConfig$3(this, null))) != null) {
                CoroutinesUitlsKt.LIZIZ(flowOnEach2, LifecycleOwnerKt.getLifecycleScope(this));
            }
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.s = (EffectTextViewModel) ViewModelProviders.of((FragmentActivity) activity).get(EffectTextViewModel.class);
        if (CoverTextEditorOptimizeExperiment.LIZ() && (effectTextViewModel = this.s) != null && (mutableStateFlow = effectTextViewModel.q) != null && (flowOnEach = FlowKt.onEach(mutableStateFlow, new AnonymousClass3(null))) != null) {
            FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(this));
        }
        LLLII().lx().LJFF(this.y);
        C1077650e2a.LIZ.getClass();
        int currentFontScale = (int) (LargeFontModeService.LIZ().getCurrentFontScale() * 100);
        if (currentFontScale != 115) {
            if (currentFontScale == 130) {
                DuxTextTitleBar duxTextTitleBar6 = this.b;
                if (duxTextTitleBar6 != null) {
                    duxTextTitleBar6.setStartTextSize(15.0f);
                }
                DuxTextTitleBar duxTextTitleBar7 = this.b;
                if (duxTextTitleBar7 != null) {
                    duxTextTitleBar7.setEndTextSize(15.0f);
                    return;
                }
                return;
            }
            return;
        }
        DuxTextTitleBar duxTextTitleBar8 = this.b;
        if (duxTextTitleBar8 != null) {
            duxTextTitleBar8.setStartTextSize(15.0f);
        }
        DuxTextTitleBar duxTextTitleBar9 = this.b;
        if (duxTextTitleBar9 == null) {
            return;
        }
        duxTextTitleBar9.setEndTextSize(15.0f);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d012c, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIIJIL(InfiniPackCoverModel infiniPackCoverModel, CoverClipParams coverClipParams, String str) {
        infiniPackCoverModel.setPickFrameInfo(coverClipParams);
        infiniPackCoverModel.setEnterFrom(str);
        infiniPackCoverModel.setPicAdjust(LLJZIJLIL().LJ);
        infiniPackCoverModel.setVideoCoverSource(LLJZIJLIL().LJFF);
        infiniPackCoverModel.setRecommendCoverIndex(LLJZIJLIL().LJII);
        infiniPackCoverModel.setCoverTimestamp(LLJZIJLIL().LJI);
        infiniPackCoverModel.setRecommendPic(LLJZIJLIL().LIZLLL);
    }
}
