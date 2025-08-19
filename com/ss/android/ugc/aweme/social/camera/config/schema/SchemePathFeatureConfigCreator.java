package com.ss.android.ugc.aweme.social.camera.config.schema;

import X.C543350LCo;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraSchemeForbidToRecordSettings;
import com.ss.ugc.aweme.creation.InitialScene;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SchemePathFeatureConfigCreator implements ISocialCameraFeature {
    public final Map<String, Object> LIZ;
    public final ISocialCameraFeature LIZIZ = C543350LCo.LIZ.LIZIZ(SocialCameraFeatureType.DEFAULT, null);
    public final String LIZJ = "social_camera_feature_name_scheme_shoot";

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final String name() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        InitialScene initialScene;
        Map<String, Object> map = this.LIZ;
        if (map != null) {
            Object obj = map.get("social_initial_scene");
            if ((obj instanceof InitialScene) && (initialScene = (InitialScene) obj) != null) {
                ArrayList<Integer> arrayList = SocialCameraSchemeForbidToRecordSettings.LIZ;
                return ((List) SocialCameraSchemeForbidToRecordSettings.LIZIZ.getValue()).contains(Integer.valueOf(initialScene.getValue()));
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final FeatureConfig LIZLLL() {
        FeatureConfig featureConfigLIZLLL = this.LIZIZ.LIZLLL();
        PageCamera pageCamera = featureConfigLIZLLL.getPageCamera();
        if (pageCamera == null) {
            pageCamera = new PageCamera(null, null, null, null, null, null);
        }
        FeatureCamera feature = pageCamera.getFeature();
        if (feature == null) {
            feature = new PageCameraFeatureDSL();
        }
        FeatureCameraTab tab = feature.getTab();
        if (tab != null) {
            LJFF(tab);
        }
        PageEditor pageEditor = featureConfigLIZLLL.getPageEditor();
        if (pageEditor == null) {
            pageEditor = new PageEditor(null, null, ComponentLoadMode.DECREASE, null, null, null, null);
        }
        pageEditor.setForbidBackToRecord(Boolean.valueOf(LJ()));
        return featureConfigLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2) {
        ISocialCameraFeature.DefaultImpls.LIZ(this, function2);
    }

    public SchemePathFeatureConfigCreator(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final FeatureConfig LIZJ(FeatureConfig featureConfig) {
        FeatureConfig featureConfigLIZJ = this.LIZIZ.LIZJ(featureConfig);
        PageCamera pageCamera = featureConfigLIZJ.getPageCamera();
        if (pageCamera == null) {
            pageCamera = new PageCamera(null, null, null, null, null, null);
        }
        FeatureCamera feature = pageCamera.getFeature();
        if (feature == null) {
            feature = new PageCameraFeatureDSL();
        }
        FeatureCameraTab tab = feature.getTab();
        if (tab != null) {
            LJFF(tab);
        }
        PageEditor pageEditor = featureConfigLIZJ.getPageEditor();
        if (pageEditor == null) {
            pageEditor = new PageEditor(null, null, ComponentLoadMode.DECREASE, null, null, null, null);
        }
        pageEditor.setForbidBackToRecord(Boolean.valueOf(LJ()));
        return featureConfigLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab LJFF(com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab r6) {
        /*
            r5 = this;
            java.lang.Class<com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab> r2 = com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab.class
            kotlin.jvm.internal.ALambdaS308S0000000_12 r1 = new kotlin.jvm.internal.ALambdaS308S0000000_12
            r0 = 5
            r1.<init>(r0)
            X.C0LD2.LIZ(r6, r2, r1)
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L10
            r0 = r6
            goto L23
        L10:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.cam1.con1.sc.SchemePathFeatureConfigCreator"
            java.lang.String r2 = "mergeTabParams"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L23:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto L40
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "merge social camera but prams not compat: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L40:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_STORY
            java.lang.String r0 = r0.getLabel()
            boolean r0 = r6.containsMode(r0)
            if (r0 == 0) goto L97
            java.util.List r0 = r6.getModeList()
            java.util.Iterator r3 = r0.iterator()
        L54:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L70
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode r0 = (com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode) r0
            java.lang.String r1 = r0.getModeId()
            java.lang.String r0 = r6.getLandingModeId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L54
        L70:
            com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode r2 = (com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode) r2
            if (r2 == 0) goto L97
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.LIZ
            if (r1 == 0) goto L84
            java.lang.String r0 = "social_camera_type"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L84
            if (r1 != 0) goto L86
        L84:
            java.lang.String r1 = "photo"
        L86:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_QUICK
            java.lang.String r0 = r0.getLabel()
        L94:
            r2.setLandingSubModeId(r0)
        L97:
            return r6
        L98:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_PHOTO
            java.lang.String r0 = r0.getLabel()
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.config.schema.SchemePathFeatureConfigCreator.LJFF(com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab):com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
    }
}
