package com.ss.android.ugc.aweme.creationtool;

import X.C0RE4;
import X.C1825290xUS;
import X.C1826360xWB;
import X.C1826370xWC;
import X.C1827240xXb;
import X.C3166014n;
import X.C422910GbO;
import X.C677630QbG;
import X.C680010Qf6;
import X.C681580Qhd;
import X.C681920QiB;
import X.C688400Qsd;
import X.C706770RhA;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterpolatorC1392700mEj;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.experiment.StickerIconOptimizeConfig;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerArbiterKt {
    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        EnableMode enable;
        Creation creation2;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraEffect effect2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if ((!Intrinsics.areEqual("from_chat", shortVideoContext.getEditReportModel().getEnterFrom())) && !shortVideoContext.n4 && !shortVideoContext.m4) {
            if (!C0RE4.LIZIZ(shortVideoContext) || ((creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect = feature.getEffect()) != null && (enable = effect.getEnable()) != null && C0RE4.LJIIJJI(enable, true) && (creation2 = shortVideoContext.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (effect2 = feature2.getEffect()) != null && Intrinsics.areEqual(effect2.getRecordOverStickerPanel(), Boolean.TRUE))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final C1826370xWC LIZ(FragmentActivity activity, InterfaceC687550QrG cameraApiComponent, final ObjectContainer diContainer, ShortVideoContext shortVideoContext) {
        int iLIZ;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        boolean zBooleanValue;
        long j;
        float f4;
        float f5;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        Boolean filterBusiness;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        boolean zLIZIZ = LIZIZ(shortVideoContext);
        C688400Qsd c688400Qsd = new C688400Qsd(diContainer);
        new InterfaceC680210QfQ(diContainer) { // from class: X.0QvK
            public final ObjectContainer a;

            @Override // X.InterfaceC680210QfQ
            public final ObjectContainer getDiContainer() {
                return this.a;
            }

            {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                this.a = diContainer;
            }
        };
        boolean zLIZ = CameraUIUnifyV1.LIZ();
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            iLIZ = C681580Qhd.LIZ(8.0f, activity);
        } else {
            iLIZ = C681580Qhd.LIZ(32.0f, activity);
        }
        C680010Qf6 c680010Qf6 = new C680010Qf6(iLIZ, C681580Qhd.LIZ(C681920QiB.LIZ((int) ((C706770RhA.LJIIIZ(activity) / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f)), activity), C677630QbG.LIZ(8, activity), new ALambdaS900S0100000_16(cameraApiComponent, 233), AFLambdaS415S0000000_2.get$arr$(20), new ALambdaS489S0200000_16(diContainer, activity, 47), R.drawable.__res_0x7f083296, 14340);
        int iLIZ2 = C3166014n.LIZ();
        if (zLIZ) {
            i = R.color.white;
        } else {
            i = R.color.__res_0x7f061ab5;
        }
        int i3 = R.color.__res_0x7f061c3a;
        if (zLIZ) {
            i2 = R.color.__res_0x7f061c3a;
            i3 = R.color.__res_0x7f0623b4;
        } else {
            i2 = R.color.__res_0x7f061c03;
        }
        if (zLIZ) {
            f = 2.0f;
        } else {
            f = -1.0f;
        }
        if (zLIZ) {
            f2 = 8.0f;
            f3 = 11.0f;
        } else {
            if (CameraUIUnifyV1.LIZ()) {
                f2 = 12.0f;
            } else {
                f2 = 8.0f;
            }
            if (CameraUIUnifyV1.LIZ()) {
                f3 = 12.0f;
            } else {
                f3 = 8.0f;
            }
        }
        StickerArbiterKt$defaultStickerViewConfigure$5 stickerArbiterKt$defaultStickerViewConfigure$5 = null;
        C1827240xXb c1827240xXb = new C1827240xXb(i, f2, f3, 2, 0.0f, 0.0f, true, true, 0.0f, ((Number) TuplesKt.to(12, 8).getFirst()).intValue(), ((Number) TuplesKt.to(12, 8).getSecond()).intValue(), 4, 11, i2, i3, zLIZ, f, true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), R.color.__res_0x7f061bec, true, false, true, 5, StickerIconOptimizeConfig.LIZ(), false, AFLambdaS314S0000000_16.get$arr$(149), false, false, false, null, 655329, 4147372);
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect = feature.getEffect()) != null && (filterBusiness = effect.getFilterBusiness()) != null) {
            zBooleanValue = filterBusiness.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C1825290xUS c1825290xUS = new C1825290xUS(5, c1827240xXb, zBooleanValue, 5894);
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            j = 500;
        } else {
            j = 300;
        }
        InterpolatorC1392700mEj interpolatorC1392700mEj = new InterpolatorC1392700mEj(1.8f);
        StickerArbiterKt$defaultStickerViewConfigure$6 stickerArbiterKt$defaultStickerViewConfigure$6 = null;
        if (zLIZIZ) {
            stickerArbiterKt$defaultStickerViewConfigure$5 = new StickerArbiterKt$defaultStickerViewConfigure$5(c688400Qsd);
            stickerArbiterKt$defaultStickerViewConfigure$6 = new StickerArbiterKt$defaultStickerViewConfigure$6(c688400Qsd);
        }
        if (C422910GbO.LIZ()) {
            f4 = 12.0f;
        } else {
            f4 = 0.0f;
        }
        if (C422910GbO.LIZ()) {
            f5 = 12.0f;
        } else {
            f5 = 0.0f;
        }
        return new C1826370xWC(0, 0, c680010Qf6, 256, -1, true, iLIZ2, j, new C1826360xWB(stickerArbiterKt$defaultStickerViewConfigure$5, stickerArbiterKt$defaultStickerViewConfigure$6, R.color.__res_0x7f061bec, R.color.__res_0x7f061bea, R.color.__res_0x7f061bed, interpolatorC1392700mEj, new ALambdaS953S0100000_16(diContainer, 14), f4, f5, C422910GbO.LIZ(), false, 1673337350), c1825290xUS, true, StudioCreateCameraSpecificationsRecord.LIZ(), 0.0f, 713992);
    }
}
