package com.ss.android.ugc.gamora.editor.ratio;

import X.C706770RhA;
import X.InterfaceC680210QfQ;
import Y.AObjectS155S0100000_17;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditRatioScene extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final float b;
    public final Pair<Float, Float> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public RoundedCornerMaskView g;
    public float h;
    public float i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void LLJJIJIIJIL() {
        int iAbs;
        float f;
        float fFloatValue;
        int iLIZLLL = ((IEditPageEventsDelegate) this.f.getValue()).LIZLLL().LJLLL().LIZLLL();
        int iLJIIIZ = ((IEditPageEventsDelegate) this.f.getValue()).LIZLLL().LJLLL().LJIIIZ();
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        RoundedCornerMaskView roundedCornerMaskView = this.g;
        RoundedCornerMaskView roundedCornerMaskView2 = null;
        if (roundedCornerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView = null;
        }
        aVScreenAdaptPresenter.LIZJ(iLIZLLL, iLJIIIZ, roundedCornerMaskView);
        int iLJIIIZ2 = C706770RhA.LJIIIZ(requireSceneContext());
        RoundedCornerMaskView roundedCornerMaskView3 = this.g;
        if (roundedCornerMaskView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = roundedCornerMaskView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float f2 = (marginLayoutParams.width - iLJIIIZ2) / 2.0f;
        int i = marginLayoutParams.leftMargin;
        if (f2 - i >= 0.5f) {
            marginLayoutParams.leftMargin = i - 1;
            RoundedCornerMaskView roundedCornerMaskView4 = this.g;
            if (roundedCornerMaskView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskView");
                roundedCornerMaskView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedCornerMaskView4, marginLayoutParams);
        }
        RoundedCornerMaskView maskView = this.g;
        if (maskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            maskView = null;
        }
        float f3 = this.b;
        Pair<Float, Float> pair = this.c;
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        ViewGroup.LayoutParams layoutParams2 = maskView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        int i2 = marginLayoutParams2.height;
        int iLJIIIZ3 = C706770RhA.LJIIIZ(maskView.getContext());
        int iMin = Math.min(marginLayoutParams2.width, iLJIIIZ3);
        int i3 = marginLayoutParams2.leftMargin;
        if (i3 < 0) {
            iAbs = Math.abs(i3);
        } else {
            iAbs = 0;
        }
        if (Math.abs(iLJIIIZ3 - marginLayoutParams2.width) <= 1) {
            f = iMin;
        } else {
            f = marginLayoutParams2.width;
        }
        int i4 = (int) (f / f3);
        int i5 = (i2 - i4) / 2;
        if (pair != null) {
            fFloatValue = pair.getSecond().floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        int i6 = i5 - ((int) (fFloatValue * i2));
        float f4 = iMin;
        maskView.LIZ(0.09f * f4, i6, i4);
        maskView.h = false;
        maskView.c = iAbs;
        maskView.d = f4;
        maskView.invalidate();
        RoundedCornerMaskView roundedCornerMaskView5 = this.g;
        if (roundedCornerMaskView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView5 = null;
        }
        this.i = roundedCornerMaskView5.getDisplayWidth();
        RoundedCornerMaskView roundedCornerMaskView6 = this.g;
        if (roundedCornerMaskView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView6 = null;
        }
        roundedCornerMaskView6.getRadius();
        RoundedCornerMaskView roundedCornerMaskView7 = this.g;
        if (roundedCornerMaskView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
        } else {
            roundedCornerMaskView2 = roundedCornerMaskView7;
        }
        this.h = roundedCornerMaskView2.getMaskLeftWidth();
    }

    public /* synthetic */ EditRatioScene(ObjectContainer objectContainer) {
        this(objectContainer, 0.75f, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((IPreviewApiDelegate) this.e.getValue()).Yd(this, new AObjectS155S0100000_17(this, 118));
        ((IPreviewApiDelegate) this.e.getValue()).Gd(this, new AObjectS155S0100000_17(this, 119));
        ((IPreviewApiDelegate) this.e.getValue()).Id(this, new AObjectS155S0100000_17(this, 120));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LLJJIJIIJIL();
    }

    public EditRatioScene(ObjectContainer diContainer, float f, Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = f;
        this.c = pair;
        this.d = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1008));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1007));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dcd, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RoundedCornerMaskView roundedCornerMaskView = (RoundedCornerMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = roundedCornerMaskView;
        if (roundedCornerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView = null;
        }
        roundedCornerMaskView.j = true;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
