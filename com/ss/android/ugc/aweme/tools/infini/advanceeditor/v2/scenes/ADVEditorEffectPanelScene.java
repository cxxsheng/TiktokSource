package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import X.C1826210xVw;
import X.C1G59;
import X.C693630R2o;
import X.C718060RzN;
import X.InterfaceC1826220xVx;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes31.dex */
public final class ADVEditorEffectPanelScene extends UIScene<C1826210xVw, GenericEffectPanelActions> {
    public final AppCompatActivity a;
    public final InterfaceC1826220xVx b;
    public final FragmentManager c;
    public final int d;
    public final Lazy e;
    public TextView f;
    public View g;
    public View h;
    public View i;

    public final IGenericPanelView LLJJIJIIJIL() {
        return (IGenericPanelView) this.e.getValue();
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onHide() {
        String name;
        GenericEffectCategoryModel genericEffectCategoryModelPeekContent;
        super.onHide();
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onHide] current mode:");
        sb.append(getUiStates().LJ.getValue().LIZJ.name());
        sb.append(" launchCategory:");
        C693630R2o<GenericEffectCategoryModel> c693630R2o = getUiStates().LJ.getValue().LIZ;
        if (c693630R2o != null && (genericEffectCategoryModelPeekContent = c693630R2o.peekContent()) != null) {
            name = genericEffectCategoryModelPeekContent.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onShow() {
        String name;
        GenericEffectCategoryModel genericEffectCategoryModelPeekContent;
        super.onShow();
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onShow] current mode:");
        sb.append(getUiStates().LJ.getValue().LIZJ.name());
        sb.append(" launchCategory:");
        C693630R2o<GenericEffectCategoryModel> c693630R2o = getUiStates().LJ.getValue().LIZ;
        if (c693630R2o != null && (genericEffectCategoryModelPeekContent = c693630R2o.peekContent()) != null) {
            name = genericEffectCategoryModelPeekContent.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroupLT = LLJJIJIIJIL().lT();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroupLT != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLT, R.id._1l9_res_0x7f0ab3ac);
        } else {
            textView = null;
        }
        this.f = textView;
        ViewGroup viewGroupLT2 = LLJJIJIIJIL().lT();
        if (viewGroupLT2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLT2, R.id.mox);
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lj0);
        LLJJIJIIJIL().prepare();
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LIZLLL;
            }
        }), new ALambdaS920S0100000_36(this, 520));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LIZ;
            }
        }), new ALambdaS920S0100000_36(this, 521));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LIZIZ;
            }
        }), new ALambdaS920S0100000_36(this, 522));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LIZJ;
            }
        }), new ALambdaS920S0100000_36(this, 523));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LJ;
            }
        }), new ALambdaS920S0100000_36(this, 519));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ADVEditorEffectPanelScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LJFF;
            }
        }), new ALambdaS893S0100000_9(this, 763));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d01e0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).height = this.d;
            viewGroup.requestLayout();
        }
        return viewGroup;
    }

    public ADVEditorEffectPanelScene(AppCompatActivity activity, InterfaceC1826220xVx stickerViewFactory, FragmentManager fragmentManager, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stickerViewFactory, "stickerViewFactory");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.a = activity;
        this.b = stickerViewFactory;
        this.c = fragmentManager;
        this.d = i;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 889));
    }
}
