package com.ss.android.ugc.aweme.social.camera.record;

import X.C0RA4;
import X.C0RA8;
import X.C1339120kqJ;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685100QnJ;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC695550R9y;
import X.InterfaceC700340RSj;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.camera.record.RecordRatioEffectComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordRatioEffectComponent extends LogicComponent<InterfaceC685100QnJ> implements InterfaceC685100QnJ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final RecordRatioEffectComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final C680150QfK f;
    public boolean g;
    public boolean h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy_");
        sb.append(t0());
        u0(null, StringBuilderCache.release(sb), true);
    }

    public final C0RA8<AwemeCaptureSessionKey> t0() {
        InterfaceC700340RSj session;
        ICaptureSessionService iCaptureSessionService = (ICaptureSessionService) this.e.getValue();
        if (iCaptureSessionService != null && (session = iCaptureSessionService.getSession()) != null) {
            return session.getKey();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordRatioEffectComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordRatioEffectComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordRatioEffectComponent.class, "recordRatioComponent", "getRecordRatioComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0R8I] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 774));
        ((RecordRatioApiComponent) this.f.getValue(this, i[2])).SL0(new InterfaceC695550R9y() { // from class: X.0R8I
            @Override // X.InterfaceC695550R9y
            public final void LIZ(String toSessionKey) {
                Intrinsics.checkNotNullParameter(toSessionKey, "toSessionKey");
                RecordRatioEffectComponent recordRatioEffectComponent = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after_");
                sb.append(toSessionKey);
                recordRatioEffectComponent.u0(null, StringBuilderCache.release(sb), true);
                this.LIZ.h = false;
            }

            @Override // X.InterfaceC695550R9y
            public final void LIZIZ(String toSessionKey) {
                FeatureConfig featureConfig;
                PageCamera pageCamera;
                FeatureCamera feature;
                FeatureCameraRatio ratio;
                Intrinsics.checkNotNullParameter(toSessionKey, "toSessionKey");
                RecordRatioEffectComponent recordRatioEffectComponent = this.LIZ;
                if (recordRatioEffectComponent.g) {
                    Creation creation = ((ShortVideoContext) recordRatioEffectComponent.c.getValue(recordRatioEffectComponent, RecordRatioEffectComponent.i[0])).U6;
                    if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (ratio = feature.getRatio()) != null && ratio.getInitialRatio() != null) {
                        RecordRatioEffectComponent recordRatioEffectComponent2 = this.LIZ;
                        if (recordRatioEffectComponent2.h) {
                            Ratio ratioLIZ = C0R9S.LIZ(Ratio.RATIO_9_TO_16, toSessionKey, recordRatioEffectComponent2.s0());
                            RecordRatioEffectComponent recordRatioEffectComponent3 = this.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ignore_initial_ratio");
                            sb.append(toSessionKey);
                            recordRatioEffectComponent3.u0(ratioLIZ, StringBuilderCache.release(sb), true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) recordRatioEffectComponent.findReadyComponent(recordRatioEffectComponent, InterfaceC688630Qt0.class);
                if (interfaceC688630Qt0 != null && interfaceC688630Qt0.getCurrentEffect() != null) {
                    RecordRatioEffectComponent recordRatioEffectComponent4 = this.LIZ;
                    Ratio ratio2 = Ratio.RATIO_9_TO_16;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("before_has_effect_");
                    sb2.append(toSessionKey);
                    recordRatioEffectComponent4.u0(ratio2, StringBuilderCache.release(sb2), true);
                    return;
                }
                Ratio ratioLIZ2 = C0R9S.LIZ(Ratio.RATIO_9_TO_16, toSessionKey, this.LIZ.s0());
                RecordRatioEffectComponent recordRatioEffectComponent5 = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("before_not_effect_");
                sb3.append(toSessionKey);
                recordRatioEffectComponent5.u0(ratioLIZ2, StringBuilderCache.release(sb3), true);
            }
        });
    }

    public final boolean s0() {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        Creation creation = ((ShortVideoContext) this.c.getValue(this, i[0])).U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (ratio = feature.getRatio()) == null) {
            return false;
        }
        return Intrinsics.areEqual(ratio.getRememberLast(), Boolean.TRUE);
    }

    @Override // X.InterfaceC685100QnJ
    public final void e01(Ratio nextRatio) {
        Intrinsics.checkNotNullParameter(nextRatio, "nextRatio");
        this.g = true;
    }

    public RecordRatioEffectComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 759));
        this.f = C680170QfM.LIZ(diContainer, RecordRatioApiComponent.class);
        this.h = true;
    }

    public final void u0(Ratio ratio, String str, boolean z) {
        PreviewRatio previewRatio = null;
        if (z) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateRatio]: update cameraComponent forceRatio, from ");
            sb.append(str);
            sb.append(", targetRatio = ");
            sb.append(ratio);
            ToolsLogUtil.i(c1339120kqJ, "RecordRatioEffectComponent", StringBuilderCache.release(sb));
            InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) this.d.getValue(this, i[1]);
            if (ratio != null) {
                int i2 = C0RA4.LIZ[ratio.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            previewRatio = PreviewRatio.RATIO_9_TO_16;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        previewRatio = PreviewRatio.RATIO_3_TO_4;
                    }
                } else {
                    previewRatio = PreviewRatio.RATIO_1_TO_1;
                }
            }
            interfaceC690560Qw7.xS(previewRatio);
            return;
        }
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = i;
        if (ratio != ((RecordRatioApiComponent) c680150QfK.getValue(this, kPropertyArr[2])).M40() && ratio != null) {
            ((RecordRatioApiComponent) this.f.getValue(this, kPropertyArr[2])).cQ(ratio, new ALambdaS192S1100000_16(str, ratio, 7), null);
            return;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[updateRatio]: is same ratio, from = ");
        sb2.append(str);
        sb2.append(", nextRatio = ");
        sb2.append(ratio);
        ToolsLogUtil.i(c1339120kqJ2, "RecordRatioEffectComponent", StringBuilderCache.release(sb2));
    }
}
