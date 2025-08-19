package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.C019N;
import X.C0RE4;
import X.C1391140mCD;
import X.C1391150mCE;
import X.C1391170mCG;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C690830QwY;
import X.C700940RUr;
import X.C962200b2N;
import X.InterfaceC1390960mBv;
import X.InterfaceC1391530mCq;
import Y.ACListenerS535S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfig;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfigModel;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.property.RecordBeautySwitchBugfix;
import com.ss.android.ugc.aweme.property.RecordPageAddStyleBeauty;
import com.ss.android.ugc.aweme.property.ToolRecordOptBeautyReportLiteMob;
import com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraBeauty;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class CKRecordBeautyApiComponentKt {
    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraBeauty beauty;
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (beauty = feature.getBeauty()) != null && beauty.getAdjustValue() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [X.0mCb] */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.0mCb] */
    /* JADX WARN: Type inference failed for: r14v5, types: [X.0mCb] */
    /* JADX WARN: Type inference failed for: r15v2, types: [X.0RUq] */
    /* JADX WARN: Type inference failed for: r15v3, types: [X.0RUq] */
    /* JADX WARN: Type inference failed for: r15v6, types: [X.0RUq] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0RFB] */
    public static final CKRecordBeautyComponent LIZ(ObjectContainer diContainer, final ShortVideoContext shortVideoContext) {
        boolean zAreEqual;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String panel;
        C1391150mCE c1391150mCE;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraBeauty beauty;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraBeauty beauty2;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        ?? r5 = new Supplier() { // from class: X.0RFB
            @Override // com.google.common.base.Supplier
            public final Object get() {
                EnableMode enable;
                Creation creation;
                FeatureConfig featureConfig3;
                PageCamera pageCamera3;
                FeatureCamera feature3;
                FeatureCameraBeauty beauty3;
                FeatureConfig featureConfig4;
                PageCamera pageCamera4;
                FeatureCamera feature4;
                FeatureCameraBeauty beauty4;
                Creation creation2 = shortVideoContext.U6;
                if (creation2 != null && (featureConfig4 = creation2.getFeatureConfig()) != null && (pageCamera4 = featureConfig4.getPageCamera()) != null && (feature4 = pageCamera4.getFeature()) != null && (beauty4 = feature4.getBeauty()) != null) {
                    enable = beauty4.getEnable();
                } else {
                    enable = null;
                }
                if (enable != EnableMode.ENABLEMOEE_FORCE_OPEN || (creation = shortVideoContext.U6) == null || (featureConfig3 = creation.getFeatureConfig()) == null || (pageCamera3 = featureConfig3.getPageCamera()) == null || (feature3 = pageCamera3.getFeature()) == null || (beauty3 = feature3.getBeauty()) == null) {
                    return null;
                }
                return beauty3.getPanel();
            }
        };
        Creation creation = shortVideoContext.U6;
        boolean z5 = false;
        if (creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (beauty2 = feature2.getBeauty()) != null) {
            zAreEqual = Intrinsics.areEqual(beauty2.getForceComposerNewSource(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual && !RecordCKBeautyExperiment.LIZIZ().LIZ()) {
            z = false;
        } else {
            z = true;
        }
        int iLIZ = C019N.LIZ();
        boolean zLJI = RecordCKBeautyExperiment.LIZIZ().LJI();
        if (!RecordCKBeautyExperiment.LIZIZ().LIZIZ() && !C0RE4.LJIILJJIL(shortVideoContext, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zLJII = RecordCKBeautyExperiment.LIZIZ().LJII();
        if (!RecordCKBeautyExperiment.LIZIZ().LIZLLL() && !C0RE4.LJIILJJIL(shortVideoContext, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean zLJ = RecordCKBeautyExperiment.LIZIZ().LJ();
        String str = (String) r5.get();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z4 = false;
        } else {
            z4 = true;
        }
        boolean zBooleanValue = ((Boolean) ToolRecordOptBeautyReportLiteMob.LIZ.getValue()).booleanValue();
        boolean zLIZ = ToolRecordUnifyDeleteEffectFile.LIZ(2);
        BeautyMemoryPreloadConfigModel beautyMemoryPreloadConfigModel = BeautyMemoryPreloadConfig.LIZ;
        C1391850mDM c1391850mDM = new C1391850mDM(iLIZ, z, zLJI, 2, z2, zLJII, z3, zLJ, true, true, false, true, z4, true, false, zBooleanValue, true, zLIZ, BeautyMemoryPreloadConfig.LIZ(shortVideoContext.getEditReportModel().getShootWay()), RecordPageAddStyleBeauty.LIZ(), ((C700940RUr) RecordPageAddStyleBeauty.LIZIZ.getValue()).LIZ(), ((Boolean) RecordBeautySwitchBugfix.LIZ.getValue()).booleanValue(), new CKRecordBeautyApiComponentKt$createCKRecordBeautyComponent$abBeautyConfig$1(C690830QwY.LIZ), BeautyArchitectureTransformation.LIZ(), 2228718, 1);
        AFLambdaS305S0000000_9 aFLambdaS305S0000000_9 = AFLambdaS305S0000000_9.get$arr$(564);
        CKRecordBeautyMobImpl cKRecordBeautyMobImpl = new CKRecordBeautyMobImpl((ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class));
        Creation creation2 = shortVideoContext.U6;
        if (creation2 == null || (featureConfig = creation2.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (beauty = feature.getBeauty()) == null || (panel = beauty.getPanel()) == null) {
            panel = "composer1";
        }
        C1391890mDQ c1391890mDQ = new C1391890mDQ(aFLambdaS305S0000000_9, cKRecordBeautyMobImpl, panel, BeautyGsonUtils.LIZ(), null, 48);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_beauty_first_frame", AFLambdaS371S0000000_16.get$arr$(183));
        if (BeautyArchitectureTransformation.LIZ()) {
            c1391150mCE = new C1391150mCE(null, null, new C1391140mCD(0, R.color.__res_0x7f061c03, 14.0f, 16.0f, 0.0f, 3899), new C1391170mCG(161.0f, 11), new InterfaceC1391530mCq() { // from class: X.0mCb
                @Override // X.InterfaceC1391530mCq
                public final void LIZ(C1391410mCe config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Context context = config.LIZ;
                    C1DRD c1drd = new C1DRD();
                    String str2 = config.LIZIZ;
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LIZIZ = str2;
                    c2260271DSc.LIZ = config.LIZJ;
                    c1drd.LIZIZ(config.LIZLLL, new ACListenerS535S0100000_6(config, 82));
                    c1drd.LIZ(config.LJ, new ACListenerS535S0100000_6(config, 83));
                    CreativeStyleDialogFactory.LIZ(context, 2008, c1drd).show();
                }
            }, new InterfaceC1390960mBv() { // from class: X.0RUq
                public InterfaceC1386040m3z LIZ;

                @Override // X.InterfaceC1390960mBv
                public final void LIZ(Activity activity, View anchorView) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                    Keva keva = C0RR5.LIZ;
                    int i = 0;
                    if (keva.getInt("style_beauty_hint_shown_count", 0) >= 1) {
                        return;
                    }
                    if (this.LIZ == null) {
                        C1386130m48 c1386130m48 = new C1386130m48();
                        c1386130m48.LIZ.LJIIIZ = 48;
                        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                        Lazy lazy = RecordPageAddStyleBeauty.LIZIZ;
                        c1386130m48.LIZ.LJIIL = ((C700940RUr) lazy.getValue()).LJ();
                        c1386130m48.LIZJ(UIUtils.px2dip(activity, UIUtils.sp2px(14.0f)));
                        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        C1386110m46 c1386110m46 = c1386130m48.LIZ;
                        c1386110m46.LJ = true;
                        c1386110m46.LJIIZILJ = true;
                        c1386130m48.LIZ.LIZIZ = ((C700940RUr) lazy.getValue()).LIZLLL();
                        this.LIZ = CreativeStylePopoverFactory.LIZ(activity, 1121, c1386130m48);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
                    if (interfaceC1386040m3z != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
                        if (iArr[0] + (anchorView.getWidth() / 2) > interfaceC1386040m3z.getMeasuredWidth() / 2) {
                            interfaceC1386040m3z.LJIIJ(anchorView, true, 0.0f, 0, 0, false);
                        } else {
                            i = 0;
                            interfaceC1386040m3z.LJIIJ(anchorView, false, anchorView.getWidth() / 2.0f, 0, 0, false);
                        }
                    }
                    keva.storeInt("style_beauty_hint_shown_count", keva.getInt("style_beauty_hint_shown_count", i) + 1);
                }
            }, RecordPageAddStyleBeauty.LIZ(), true, 3);
        } else if (CameraUIUnifyV1.LIZ()) {
            c1391150mCE = new C1391150mCE(new C962200b2N(true, 29), null, new C1391140mCD(R.color.__res_0x7f0624dc, R.color.__res_0x7f061c03, 0.0f, 15.0f, 0.0f, 3961), null, new InterfaceC1391530mCq() { // from class: X.0mCb
                @Override // X.InterfaceC1391530mCq
                public final void LIZ(C1391410mCe config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Context context = config.LIZ;
                    C1DRD c1drd = new C1DRD();
                    String str2 = config.LIZIZ;
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LIZIZ = str2;
                    c2260271DSc.LIZ = config.LIZJ;
                    c1drd.LIZIZ(config.LIZLLL, new ACListenerS535S0100000_6(config, 82));
                    c1drd.LIZ(config.LJ, new ACListenerS535S0100000_6(config, 83));
                    CreativeStyleDialogFactory.LIZ(context, 2008, c1drd).show();
                }
            }, new InterfaceC1390960mBv() { // from class: X.0RUq
                public InterfaceC1386040m3z LIZ;

                @Override // X.InterfaceC1390960mBv
                public final void LIZ(Activity activity, View anchorView) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                    Keva keva = C0RR5.LIZ;
                    int i = 0;
                    if (keva.getInt("style_beauty_hint_shown_count", 0) >= 1) {
                        return;
                    }
                    if (this.LIZ == null) {
                        C1386130m48 c1386130m48 = new C1386130m48();
                        c1386130m48.LIZ.LJIIIZ = 48;
                        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                        Lazy lazy = RecordPageAddStyleBeauty.LIZIZ;
                        c1386130m48.LIZ.LJIIL = ((C700940RUr) lazy.getValue()).LJ();
                        c1386130m48.LIZJ(UIUtils.px2dip(activity, UIUtils.sp2px(14.0f)));
                        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        C1386110m46 c1386110m46 = c1386130m48.LIZ;
                        c1386110m46.LJ = true;
                        c1386110m46.LJIIZILJ = true;
                        c1386130m48.LIZ.LIZIZ = ((C700940RUr) lazy.getValue()).LIZLLL();
                        this.LIZ = CreativeStylePopoverFactory.LIZ(activity, 1121, c1386130m48);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
                    if (interfaceC1386040m3z != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
                        if (iArr[0] + (anchorView.getWidth() / 2) > interfaceC1386040m3z.getMeasuredWidth() / 2) {
                            interfaceC1386040m3z.LJIIJ(anchorView, true, 0.0f, 0, 0, false);
                        } else {
                            i = 0;
                            interfaceC1386040m3z.LJIIJ(anchorView, false, anchorView.getWidth() / 2.0f, 0, 0, false);
                        }
                    }
                    keva.storeInt("style_beauty_hint_shown_count", keva.getInt("style_beauty_hint_shown_count", i) + 1);
                }
            }, RecordPageAddStyleBeauty.LIZ(), false, 138);
        } else {
            c1391150mCE = new C1391150mCE(null, null, null, null, new InterfaceC1391530mCq() { // from class: X.0mCb
                @Override // X.InterfaceC1391530mCq
                public final void LIZ(C1391410mCe config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Context context = config.LIZ;
                    C1DRD c1drd = new C1DRD();
                    String str2 = config.LIZIZ;
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LIZIZ = str2;
                    c2260271DSc.LIZ = config.LIZJ;
                    c1drd.LIZIZ(config.LIZLLL, new ACListenerS535S0100000_6(config, 82));
                    c1drd.LIZ(config.LJ, new ACListenerS535S0100000_6(config, 83));
                    CreativeStyleDialogFactory.LIZ(context, 2008, c1drd).show();
                }
            }, new InterfaceC1390960mBv() { // from class: X.0RUq
                public InterfaceC1386040m3z LIZ;

                @Override // X.InterfaceC1390960mBv
                public final void LIZ(Activity activity, View anchorView) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                    Keva keva = C0RR5.LIZ;
                    int i = 0;
                    if (keva.getInt("style_beauty_hint_shown_count", 0) >= 1) {
                        return;
                    }
                    if (this.LIZ == null) {
                        C1386130m48 c1386130m48 = new C1386130m48();
                        c1386130m48.LIZ.LJIIIZ = 48;
                        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                        Lazy lazy = RecordPageAddStyleBeauty.LIZIZ;
                        c1386130m48.LIZ.LJIIL = ((C700940RUr) lazy.getValue()).LJ();
                        c1386130m48.LIZJ(UIUtils.px2dip(activity, UIUtils.sp2px(14.0f)));
                        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        C1386110m46 c1386110m46 = c1386130m48.LIZ;
                        c1386110m46.LJ = true;
                        c1386110m46.LJIIZILJ = true;
                        c1386130m48.LIZ.LIZIZ = ((C700940RUr) lazy.getValue()).LIZLLL();
                        this.LIZ = CreativeStylePopoverFactory.LIZ(activity, 1121, c1386130m48);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
                    if (interfaceC1386040m3z != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
                        if (iArr[0] + (anchorView.getWidth() / 2) > interfaceC1386040m3z.getMeasuredWidth() / 2) {
                            interfaceC1386040m3z.LJIIJ(anchorView, true, 0.0f, 0, 0, false);
                        } else {
                            i = 0;
                            interfaceC1386040m3z.LJIIJ(anchorView, false, anchorView.getWidth() / 2.0f, 0, 0, false);
                        }
                    }
                    keva.storeInt("style_beauty_hint_shown_count", keva.getInt("style_beauty_hint_shown_count", i) + 1);
                }
            }, RecordPageAddStyleBeauty.LIZ(), false, 143);
        }
        String str2 = (String) r5.get();
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            z5 = true;
        }
        return new CKRecordBeautyComponent(c1391850mDM, c1391890mDQ, r5, Boolean.valueOf(!z5), c1391150mCE, diContainer);
    }
}
