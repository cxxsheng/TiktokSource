package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0R63;
import X.C0R73;
import X.C0R7M;
import X.C0R7U;
import X.C0R7V;
import X.C0RE6;
import X.C0RIT;
import X.C0S22;
import X.C0S2P;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2311801FUh;
import X.C690300Qvh;
import X.C694390R5m;
import X.C701330RWe;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterLogicComponent;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class VideoRecordNewActivityKotlinAdapterKt {
    public static final void LIZ(VideoRecordScene videoRecordScene) {
        Creation creation;
        ScanParam scanParamLJJ;
        Intrinsics.checkNotNullParameter(videoRecordScene, "<this>");
        C690300Qvh.LIZIZ(videoRecordScene, AFLambdaS371S0000000_16.get$arr$(281));
        ShortVideoContext shortVideoContext = videoRecordScene.g;
        if (shortVideoContext != null) {
            creation = shortVideoContext.U6;
        } else {
            creation = null;
        }
        boolean z = false;
        C2274291DtI.LIZIZ(videoRecordScene, false, new ALambdaS489S0200000_16(videoRecordScene, LIZLLL(creation), 237), 3);
        ShortVideoContext shortVideoContext2 = videoRecordScene.g;
        if (shortVideoContext2 != null && (scanParamLJJ = shortVideoContext2.LJJ()) != null && scanParamLJJ.a) {
            z = true;
        }
        AlsDSLKt.LIZIZ(videoRecordScene, new ALambdaS86S0110000_16(videoRecordScene, !z, 26));
    }

    public static final C2311801FUh LIZLLL(Creation creation) {
        DefaultSettingsStorage c0r7m;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        final FeatureCameraCustomStorage customStorage;
        String repoName;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraCustomStorage customStorage2;
        String repoName2 = null;
        if (creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (customStorage2 = feature2.getCustomStorage()) != null) {
            repoName2 = customStorage2.getRepoName();
        }
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (customStorage = feature.getCustomStorage()) != null && (repoName = customStorage.getRepoName()) != null && repoName.length() > 0) {
            c0r7m = new DefaultSettingsStorage() { // from class: X.0R7L
                @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage
                public final String getDEFAULT_SETTINGS_REPO() {
                    String repoName3 = customStorage.getRepoName();
                    Intrinsics.checkNotNull(repoName3);
                    return repoName3;
                }
            };
        } else {
            c0r7m = new C0R7M();
        }
        return C2311791FUg.LIZJ(repoName2, c0r7m, AFLambdaS464S0000000_50.get$arr$(10));
    }

    public static final JSONObject LIZIZ(ObjectContainer diContainer, FragmentActivity activity) {
        String str;
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZJ(diContainer, activity).get(C694390R5m.class)).a;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String shootWay = null;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("creation_id", str);
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        }
        eventJsonBuilderNewBuilder.addValuePair("shoot_way", shootWay);
        String str2 = ProfileManager.VERSION;
        eventJsonBuilderNewBuilder.addValuePair("route", ProfileManager.VERSION);
        if (!C701330RWe.LJJJJ(shortVideoContext)) {
            str2 = "0";
        }
        eventJsonBuilderNewBuilder.addValuePair("is_photo", str2);
        eventJsonBuilderNewBuilder.addValuePair("position", "shoot_page");
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }

    public static final AwemeFilterLogicComponent LIZJ(ObjectContainer diContainer, ShortVideoContext shortVideoContext) {
        C0RIT c0ritLJJZZI;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(shortVideoContext, 677);
        AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(609);
        C0S2P c0s2pLIZ = C0S22.LIZ("VideoRecordNewActivity");
        C0R7V c0r7v = new C0R7V(new C0R7U());
        if (shortVideoContext == null || (c0ritLJJZZI = C0RE6.LIZ(shortVideoContext)) == null) {
            c0ritLJJZZI = C2268221DjV.LIZ().LJJZZI();
        }
        return new AwemeFilterLogicComponent(diContainer, (AppCompatActivity) diContainer.LJII(null, AppCompatActivity.class), new C0R73(c0ritLJJZZI.LJI(), c0s2pLIZ, c0r7v), aLambdaS900S0100000_16, aFLambdaS314S0000000_16);
    }
}
