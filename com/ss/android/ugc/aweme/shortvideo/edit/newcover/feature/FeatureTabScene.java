package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature;

import X.AbstractC1371610lgi;
import X.AbstractC2274651Dts;
import X.AbstractC765870TuI;
import X.AbstractViewOnClickListenerC769810U1o;
import X.C098S;
import X.C0R66;
import X.C0U0X;
import X.C1CUO;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C431680GpX;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C765800TuB;
import X.InterfaceC1229990i0I;
import X.InterfaceC769530U0m;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS30S0200000_17;
import Y.ACListenerS54S0100000_17;
import Y.AUListenerS203S0100000_18;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.impl.VideoCoverChooseImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes11.dex */
public final class FeatureTabScene extends AbstractC765870TuI {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final C680150QfK b;
    public ViewGroup c;
    public DuxTabLayout d;
    public FrameLayout e;
    public FrameLayout f;
    public View g;
    public View h;
    public DuxTabLayout.Tab i;
    public final Lazy j;
    public final Lazy k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12442m;
    public final C680150QfK n;
    public DuxTabLayout.Tab o;
    public DuxTabLayout.Tab p;
    public final C680160QfL q;
    public final C680160QfL r;

    public final ICoverEditData LLJJIJIIJIL() {
        return (ICoverEditData) this.b.getValue(this, s[0]);
    }

    public final NewCoverMob LLJJIJIL() {
        return (NewCoverMob) this.n.getValue(this, s[3]);
    }

    public final PreviewApiComponent LLJJJ() {
        return (PreviewApiComponent) this.f12442m.getValue(this, s[2]);
    }

    public final TemplateScene LLJJJIL() {
        return (TemplateScene) this.j.getValue();
    }

    public final AbstractViewOnClickListenerC769810U1o LLJJL() {
        return (AbstractViewOnClickListenerC769810U1o) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FeatureTabScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/newcover/ICoverEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FeatureTabScene.class, "featureTabApiComponent", "getFeatureTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/feature/FeatureTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FeatureTabScene.class, "previewComponent", "getPreviewComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/preview/PreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FeatureTabScene.class, "mobHelper", "getMobHelper()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FeatureTabScene.class, "newCoverEditContext", "getNewCoverEditContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/NewCoverEditContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FeatureTabScene.class, "params", "getParams()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FeatureTabScene.class, "performSave", "getPerformSave()Lkotlinx/coroutines/flow/MutableSharedFlow;", 0);
        Reflection.property1(propertyReference1Impl7);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureTabScene(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.b = C680170QfM.LIZ(this.a, ICoverEditData.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(objectContainer, 47));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(objectContainer, 48));
        this.l = C680170QfM.LIZIZ(this.a, C0U0X.class);
        this.f12442m = C680170QfM.LIZIZ(this.a, PreviewApiComponent.class);
        this.n = C680170QfM.LIZ(this.a, NewCoverMob.class);
        C680170QfM.LIZ(this.a, C765800TuB.class);
        this.q = C680170QfM.LIZIZ(this.a, NCChooseEditActivityParams.class);
        this.r = C680170QfM.LIZIZ(this.a, MutableSharedFlow.class);
    }

    public final void LLJLIL(DuxTabLayout.Tab tab) {
        String string;
        String str;
        CharSequence charSequence;
        String enterFrom;
        CharSequence charSequence2;
        if (!Intrinsics.areEqual(this.i, tab)) {
            String string2 = null;
            if (tab != null && (charSequence2 = tab.LIZJ) != null) {
                string = charSequence2.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "文字")) {
                str = "text";
            } else {
                if (tab != null && (charSequence = tab.LIZJ) != null) {
                    string2 = charSequence.toString();
                }
                if (Intrinsics.areEqual(string2, "模板")) {
                    str = "template";
                } else {
                    str = "unknown";
                }
            }
            NCChooseEditActivityParams nCChooseEditActivityParams = (NCChooseEditActivityParams) this.q.getValue(this, s[5]);
            if (nCChooseEditActivityParams == null || (enterFrom = nCChooseEditActivityParams.getEnterFrom()) == null) {
                enterFrom = "";
            }
            String awemeId = LLJJIJIIJIL().getAwemeId();
            LLJJIJIL().LJIJJLI(str, enterFrom, awemeId, Intrinsics.areEqual(enterFrom, "personal_homepage") ? 1 : 0, VideoCoverChooseImpl.LIZ().getCoverDiagnosisEvent(awemeId));
            if (tab != null) {
                tab.LIZ();
            }
        }
    }

    public final void LLJLLIL(int i) {
        AbstractC2274651Dts abstractC2274651Dts;
        DuxTabLayout.Tab tabLJIIJ;
        FrameLayout frameLayout = this.e;
        if (frameLayout == null) {
            return;
        }
        Scene parentScene = getParentScene();
        Boolean boolValueOf = null;
        if (parentScene instanceof AbstractC2274651Dts) {
            abstractC2274651Dts = (AbstractC2274651Dts) parentScene;
        } else {
            abstractC2274651Dts = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 302, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS203S0100000_18(this, 0));
        if (abstractC2274651Dts != null) {
            boolValueOf = Boolean.valueOf(abstractC2274651Dts.isShowing(this));
        }
        if (C098S.LIZ(boolValueOf)) {
            if (abstractC2274651Dts != null) {
                abstractC2274651Dts.show(this);
            }
            objectAnimatorOfFloat.setDuration(300L).start();
        }
        PreviewApiComponent previewApiComponentLLJJJ = LLJJJ();
        if (previewApiComponentLLJJJ != null) {
            previewApiComponentLLJJJ.xG();
        }
        DuxTabLayout duxTabLayout = this.d;
        if (duxTabLayout != null && (tabLJIIJ = duxTabLayout.LJIIJ(i)) != null) {
            LLJLIL(tabLJIIJ);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        DuxTabLayout duxTabLayout;
        MutableLiveData mutableLiveDataLN0;
        EffectTextManager effectTextManagerMx;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData;
        InterfaceC769530U0m interfaceC769530U0mLx;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (ViewGroup) view;
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s1k);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sf);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ugf);
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View view2 = this.h;
        int i2 = 8;
        if (view2 != null) {
            if (RecommendCoverExperiment2.INSTANCE.isOpen()) {
                i = 0;
            } else {
                i = 8;
            }
            view2.setVisibility(i);
        }
        if (RecommendCoverExperiment2.INSTANCE.isOpen()) {
            ProfileServiceImpl.LIZ().loadPostCacheFile();
        }
        View view3 = this.h;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS22S0200000_9(view3, this, 21));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dau);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (LLJJIJIIJIL().isCoverImageEdited()) {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
        }
        View view4 = this.g;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS30S0200000_17(view4, this, 6));
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setAlpha(0.4f);
        }
        PreviewApiComponent previewApiComponentLLJJJ = LLJJJ();
        if (previewApiComponentLLJJJ != null && (interfaceC769530U0mLx = previewApiComponentLLJJJ.lx()) != null) {
            interfaceC769530U0mLx.LIZLLL(new ALambdaS902S0100000_18(this, 108));
        }
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS54S0100000_17(this, 45));
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ib9);
        } else {
            duxTabLayout = null;
        }
        this.d = duxTabLayout;
        if (duxTabLayout != null) {
            DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(-1);
            tabLJIIJJI.LIZIZ(R.string.__res_0x7f117198);
            duxTabLayout.LIZJ(tabLJIIJJI, 0, false);
            this.o = tabLJIIJJI;
            DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(-1);
            tabLJIIJJI2.LIZIZ(R.string.__res_0x7f11719b);
            duxTabLayout.LIZJ(tabLJIIJJI2, 1, false);
            this.p = tabLJIIJJI2;
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0U1H
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    this.LIZ.LLJLIL(tab);
                }
            });
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0U1F
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    C0U0X c0u0x;
                    EffectTextManager effectTextManagerMx2;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    FeatureTabScene featureTabScene = this.LIZ;
                    featureTabScene.i = tab;
                    if (Intrinsics.areEqual(tab, featureTabScene.o)) {
                        if (!featureTabScene.isAdded(featureTabScene.LLJJJIL())) {
                            C1382280lxv.LIZ(featureTabScene, R.id.s1k, featureTabScene.LLJJJIL(), "template_scene");
                        }
                        featureTabScene.show(featureTabScene.LLJJJIL());
                        if (featureTabScene.isAdded(featureTabScene.LLJJL())) {
                            featureTabScene.hide(featureTabScene.LLJJL());
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(featureTabScene.i, featureTabScene.p)) {
                        return;
                    }
                    if (!featureTabScene.isAdded(featureTabScene.LLJJL())) {
                        C1382280lxv.LIZ(featureTabScene, R.id.s1k, featureTabScene.LLJJL(), "text_scene");
                    }
                    featureTabScene.show(featureTabScene.LLJJL());
                    if (featureTabScene.isAdded(featureTabScene.LLJJJIL())) {
                        featureTabScene.hide(featureTabScene.LLJJJIL());
                    }
                    if (((Number) CoverTextEditorOptimizeExperiment.LIZ.getValue()).intValue() != 1 || (c0u0x = (C0U0X) featureTabScene.l.getValue(featureTabScene, FeatureTabScene.s[1])) == null || (effectTextManagerMx2 = c0u0x.Mx()) == null || effectTextManagerMx2.LIZJ().LJFF()) {
                        return;
                    }
                    AbstractViewOnClickListenerC769810U1o abstractViewOnClickListenerC769810U1oLLJJL = featureTabScene.LLJJL();
                    KProperty<Object>[] kPropertyArr = AbstractViewOnClickListenerC769810U1o.s;
                    abstractViewOnClickListenerC769810U1oLLJJL.LLJJIJIIJIL(true);
                }
            });
        }
        C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(this.d, "NO_ZOOM_ALL");
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        LifecycleOwner lifecycleOwnerLJIIIZ = C0R66.LJIIIZ(this, (ComponentActivity) activity);
        C2274291DtI.LIZIZ(this, false, AFLambdaS375S0000000_18.get$arr$(47), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS902S0100000_18(this, 107));
        C0U0X c0u0x = (C0U0X) this.l.getValue(this, s[1]);
        if (c0u0x != null && (effectTextManagerMx = c0u0x.Mx()) != null && (effectTextViewModel = effectTextManagerMx.c) != null && (mutableLiveData = effectTextViewModel.j) != null) {
            mutableLiveData.observe(lifecycleOwnerLJIIIZ, new C431680GpX(new ALambdaS902S0100000_18(this, 109)));
        }
        PreviewApiComponent previewApiComponentLLJJJ2 = LLJJJ();
        if (previewApiComponentLLJJJ2 != null && (mutableLiveDataLN0 = previewApiComponentLLJJJ2.lN0()) != null) {
            mutableLiveDataLN0.observe(lifecycleOwnerLJIIIZ, new C431680GpX(new ALambdaS901S0100000_17(this, 140)));
        }
    }

    @Override // X.AbstractC765870TuI, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d012b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
