package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview;

import X.C0GR3;
import X.C0GX3;
import X.C1300504wC;
import X.C1AI5;
import X.C1AI6;
import X.C706770RhA;
import Y.ACListenerS16S0200000_2;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes42.dex */
public final class AIGCPhotoPreviewScene extends UIScene<C1AI5, C1300504wC> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 962));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 327));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(353));
    public final C1AI6 d = new C0GR3() { // from class: X.1AI6
        @Override // X.C0GR3
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            boolean z;
            Scene parentScene;
            NavigationScene navigationSceneLIZ;
            if (this.a.isVisible() || ((parentScene = this.a.getParentScene()) != null && (navigationSceneLIZ = C682030QiM.LIZ(parentScene)) != null && C703150RbK.LIZ(navigationSceneLIZ, this.a))) {
                z = true;
            } else {
                z = false;
            }
            if (i != 4 || !z) {
                return false;
            }
            View view = this.a.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backButton");
                view = null;
            }
            view.performClick();
            return true;
        }
    };
    public View e;
    public View f;
    public ViewPager g;
    public View h;
    public DuxTextView i;
    public DuxTextView j;
    public DuxCarouselIndicator k;
    public View l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PreviewMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PreviewMode[] $VALUES;
        public static final PreviewMode NORMAL_PREVIEW;
        public static final PreviewMode RETAKE_CONFIRMATION;

        public static EnumEntries<PreviewMode> getEntries() {
            return $ENTRIES;
        }

        public static PreviewMode[] values() {
            return (PreviewMode[]) $VALUES.clone();
        }

        static {
            PreviewMode previewMode = new PreviewMode("NORMAL_PREVIEW", 0);
            NORMAL_PREVIEW = previewMode;
            PreviewMode previewMode2 = new PreviewMode("RETAKE_CONFIRMATION", 1);
            RETAKE_CONFIRMATION = previewMode2;
            PreviewMode[] previewModeArr = {previewMode, previewMode2};
            $VALUES = previewModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(previewModeArr);
        }

        public static PreviewMode valueOf(String str) {
            return (PreviewMode) Enum.valueOf(PreviewMode.class, str);
        }

        public PreviewMode(String str, int i) {
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0GX3 c0gx3;
        super.onDestroyView();
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.LJJIJIIJIL(this.d);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C0GX3 c0gx3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.v4m);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.e = viewRequireViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireViewById, R.id.ac4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBar");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.adj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBar");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ade);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewRequireViewById2 = requireViewById(R.id._414_res_0x7f0ac913);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.g = (ViewPager) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.i35);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.f = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.indicator);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.k = (DuxCarouselIndicator) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._26m_res_0x7f0abd2f);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.l = viewRequireViewById5;
        View view4 = this.e;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBar");
            view4 = null;
        }
        ViewExKt.LIZJ(C706770RhA.LJIILIIL(requireActivity()), view4);
        View view5 = this.h;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backButton");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS16S0200000_2(view5, this, 940));
        DuxTextView duxTextView = this.j;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStepButton");
            duxTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 941));
        View view6 = this.l;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retakeButton");
            view6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS16S0200000_2(view6, this, 942));
        DuxTextView duxTextView2 = this.j;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextStepButton");
            duxTextView2 = null;
        }
        duxTextView2.setText(requireSceneContext().getString(R.string.__res_0x7f110422));
        ViewPager viewPager = this.g;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setAdapter((PagerAdapter) this.b.getValue());
        ViewPager viewPager2 = this.g;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1AAi
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                DuxTextView duxTextView3 = this.a.i;
                if (duxTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                    duxTextView3 = null;
                }
                duxTextView3.setText(((PagerAdapter) this.a.b.getValue()).getPageTitle(i));
            }
        });
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1AI5) obj).LIZIZ;
            }
        }, null, new ALambdaS930S0100000_46(this, 741), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1AI5) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 494), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1AI5) obj).LIZLLL);
            }
        }, null, new ALambdaS900S0100000_16(this, 399), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1AI5) obj).LIZ;
            }
        }, null, new ALambdaS930S0100000_46(this, 742), 2, null);
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.LJJLIL(this.d);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d77, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
