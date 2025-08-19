package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0QTZ;
import X.C0RSX;
import X.C0RSY;
import X.C1072340du1;
import X.C1373670lk2;
import X.C2268221DjV;
import X.C691690Qxw;
import X.InterfaceC1386040m3z;
import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordMusicScroll;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public final class InfiniMusicEntranceScene extends UIScene<C691690Qxw, C0QTZ> {
    public TextView a;
    public ImageView b;
    public View c;
    public View d;
    public View e;
    public View f;
    public LinearLayout g;
    public ConstraintLayout h;
    public InterfaceC1386040m3z j;
    public InterfaceC1386040m3z k;
    public ViewGroup l;
    public boolean i = true;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13429m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1055));

    public final void LLJJIJIIJIL(boolean z) {
        int iRoundToInt;
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
            LinearLayout linearLayout = this.g;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicContentContainer");
                linearLayout = null;
            }
            if (z) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            C1072340du1.LIZLLL(linearLayout, iRoundToInt);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View] */
    public final void LLJJIJIL(boolean z) {
        int i;
        int i2 = 8;
        LinearLayout linearLayout = null;
        if (!this.i) {
            ?? r0 = this.d;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteMusicUiView");
            } else {
                linearLayout = r0;
            }
            linearLayout.setVisibility(8);
            LLJJIJIIJIL(true);
            return;
        }
        LLJJIJIIJIL(!z);
        View view = this.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteMusicUiView");
            view = null;
        }
        if (z) {
            i2 = 0;
        }
        view.setVisibility(i2);
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicContentContainer");
        } else {
            linearLayout = linearLayout2;
        }
        if (z) {
            i = 8388627;
        } else {
            i = 17;
        }
        linearLayout.setGravity(i);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._1xi_res_0x7f0ab575);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById;
        textView.setVisibility(0);
        this.a = textView;
        View viewRequireViewById2 = requireViewById(R.id.mqo);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById2;
        imageView.setVisibility(0);
        this.b = imageView;
        View viewRequireViewById3 = requireViewById(R.id._36x_res_0x7f0ac38b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._357_res_0x7f0ac36d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.g = (LinearLayout) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.hgb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.e = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.c = viewRequireViewById6;
        this.h = (ConstraintLayout) findViewById(R.id._39a_res_0x7f0ac3ed);
        View viewRequireViewById7 = requireViewById(R.id.wcp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.f = viewRequireViewById7;
        View view2 = null;
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.h);
            LinearLayout linearLayout = this.g;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicContentContainer");
                linearLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
            constraintSet.setHorizontalChainStyle(linearLayout.getId(), 1);
            constraintSet.LJII(linearLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 106, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.LJFF(linearLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.applyTo(this.h);
            View view3 = this.c;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicDivider");
                view3 = null;
            }
            view3.setVisibility(8);
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
                textView2 = null;
            }
            textView2.setHorizontalFadingEdgeEnabled(true);
            TextView textView3 = this.a;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
                textView3 = null;
            }
            textView3.setFadingEdgeLength(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view4 = this.f;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicContainer");
            view4 = null;
        }
        C1373670lk2.LIZLLL(view4, new ALambdaS847S0100000_16(this, 1053));
        View view5 = this.d;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteMusicUiView");
            view5 = null;
        }
        C1373670lk2.LIZLLL(view5, new ALambdaS847S0100000_16(this, 1054));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1096), 2, null);
        if (VolumeAdjustmentOpt.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.8
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C691690Qxw) obj).LIZ;
                }
            }, null, new ALambdaS900S0100000_16(this, 1097), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJFF;
            }
        }, null, new ALambdaS900S0100000_16(this, 1086), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJIIL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1087), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJIIJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1088), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJIIJJI;
            }
        }, null, new ALambdaS900S0100000_16(this, 1089), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZLLL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1090), 2, null);
        if (VolumeAdjustmentOpt.LIZ()) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.20
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C691690Qxw) obj).LJII;
                }
            }, null, new ALambdaS900S0100000_16(this, 1091), 2, null);
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJI;
            }
        }, null, new ALambdaS900S0100000_16(this, 1092), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1093), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1094), 2, null);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            View view6 = this.f;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicContainer");
            } else {
                view2 = view6;
            }
            c0rsxLJJLIIIJLJLI.zoomView(view2, true);
        }
        observe(getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene.onViewCreated.28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LJIIIIZZ;
            }
        }, Lifecycle.State.CREATED, new ALambdaS900S0100000_16(this, 1095));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = EditLayoutViewIds.LIZ("scene_infini_edit_container_music_entrance");
        if (C0RSY.LIZ(iLIZ, "INFMusicEntranceScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C0RSY.LIZIZ(activityRequireActivity, iLIZ, "INFMusicEntranceScene");
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
