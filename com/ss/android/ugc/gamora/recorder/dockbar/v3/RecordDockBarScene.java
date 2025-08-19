package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import X.AbstractC682440Qj1;
import X.C0QLV;
import X.C2276541Dwv;
import X.C470500IQj;
import X.C682450Qj2;
import X.C682520Qj9;
import X.C682680QjP;
import X.C687690QrU;
import X.C689040Qtf;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.toolbar.TouchSensitiveConstraintLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class RecordDockBarScene extends UIScene<C682450Qj2, C470500IQj> {
    public final C689040Qtf<Pair<Boolean, Boolean>> a;
    public TouchSensitiveConstraintLayout b;
    public Space c;
    public Pair<? extends AbstractC682440Qj1, ? extends ViewGroup> e;
    public Pair<? extends AbstractC682440Qj1, ? extends ViewGroup> f;
    public final int h;
    public final Lazy i;
    public final Map<AbstractC682440Qj1, ViewGroup> d = new LinkedHashMap();
    public boolean g = true;

    public RecordDockBarScene(C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf) {
        Activity activity;
        this.a = c689040Qtf;
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            activity = parentScene.getActivity();
        } else {
            activity = null;
        }
        this.h = aVScreenAdaptPresenter.LJIILJJIL(activity);
        C2276541Dwv.LIZ();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1221));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<AbstractC682440Qj1, ViewGroup> LLJJIJIIJIL(Pair<? extends AbstractC682440Qj1, Boolean> pair, Pair<? extends AbstractC682440Qj1, ? extends ViewGroup> pair2) {
        Object first;
        View view;
        View view2;
        int i;
        View view3;
        View view4;
        AbstractC682440Qj1 first2 = pair.getFirst();
        TouchSensitiveConstraintLayout touchSensitiveConstraintLayout = null;
        if (pair2 != 0) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, first2)) {
            return pair2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeShowingSlotItem: ");
        sb.append(pair);
        sb.append(", showingSlotItem: ");
        sb.append(pair2);
        Log.d("lizxx", StringBuilderCache.release(sb));
        if (first2 == null) {
            if (pair.getSecond().booleanValue()) {
                if (pair2 != 0 && (view4 = (View) pair2.getSecond()) != null) {
                    C682680QjP.LIZIZ(view4);
                }
            } else if (pair2 != 0 && (view3 = (View) pair2.getSecond()) != null) {
                view3.setVisibility(8);
                return null;
            }
            return null;
        }
        ViewGroup viewGroupLIZ = (ViewGroup) ((LinkedHashMap) this.d).get(first2);
        if (viewGroupLIZ == null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            Object value = this.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            LayoutInflater layoutInflater = (LayoutInflater) value;
            TouchSensitiveConstraintLayout touchSensitiveConstraintLayout2 = this.b;
            if (touchSensitiveConstraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dockBarRoot");
            } else {
                touchSensitiveConstraintLayout = touchSensitiveConstraintLayout2;
            }
            viewGroupLIZ = C682520Qj9.LIZ(first2, activityRequireActivity, layoutInflater, touchSensitiveConstraintLayout);
            this.d.put(first2, viewGroupLIZ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._104_res_0x7f0ab603);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (this.g) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        if (pair.getSecond().booleanValue()) {
            if (pair2 != 0 && (view2 = (View) pair2.getSecond()) != null) {
                C682680QjP.LIZIZ(view2);
            }
            C682680QjP.LIZ(viewGroupLIZ);
        } else {
            if (pair2 != 0 && (view = (View) pair2.getSecond()) != null) {
                view.setVisibility(8);
            }
            viewGroupLIZ.setVisibility(0);
        }
        first2.LJI().LIZJ(viewGroupLIZ);
        return new Pair<>(first2, viewGroupLIZ);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dr0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TouchSensitiveConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yqt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.a;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 723));
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarScene.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C682450Qj2) obj).LIZIZ;
            }
        }), new ALambdaS900S0100000_16(this, 1277));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C682450Qj2) obj).LIZJ;
            }
        }), new ALambdaS900S0100000_16(this, 1278));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C682450Qj2) obj).LIZLLL);
            }
        }), new ALambdaS900S0100000_16(this, 1279));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarScene.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C682450Qj2) obj).LJ);
            }
        }), new ALambdaS900S0100000_16(this, OpenOptimizeTakePhotoMaxH.OPTION_H));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C687690QrU.LIZIZ(R.layout.__res_0x7f0d4443, activityRequireActivity);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            View viewLIZ = ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d4443);
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4443, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
