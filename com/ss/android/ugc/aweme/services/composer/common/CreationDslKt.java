package com.ss.android.ugc.aweme.services.composer.common;

import com.ss.android.ugc.aweme.services.composer.CreationTmpResource;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.ComposerFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CreationDslKt {
    public static final AlbumComposer album(Function1<? super AlbumComposerCompat, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AlbumComposerCompat albumComposerCompat = new AlbumComposerCompat();
        init.invoke(albumComposerCompat);
        return albumComposerCompat;
    }

    public static final BizDataCompat bizData(Function1<? super BizDataDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BizDataDsl bizDataDsl = new BizDataDsl();
        init.invoke(bizDataDsl);
        return bizDataDsl;
    }

    public static final Callback callback(Function1<? super CallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CallbackDsl callbackDsl = new CallbackDsl();
        init.invoke(callbackDsl);
        return callbackDsl;
    }

    public static final CameraComposer camera(Function1<? super CameraComposerDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CameraComposerDsl cameraComposerDsl = new CameraComposerDsl();
        init.invoke(cameraComposerDsl);
        return cameraComposerDsl;
    }

    public static final CommonData commonData(Function1<? super CommonDataDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CommonDataDsl commonDataDsl = new CommonDataDsl();
        init.invoke(commonDataDsl);
        return commonDataDsl;
    }

    public static final ComposerFeature composerFeature(Function1<? super ComposerFeatureDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ComposerFeatureDSL composerFeatureDSL = new ComposerFeatureDSL();
        init.invoke(composerFeatureDSL);
        return composerFeatureDSL;
    }

    public static final DataConfigDSL dataConfig(Function1<? super DataConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        DataConfigDSL dataConfigDSL = new DataConfigDSL();
        init.invoke(dataConfigDSL);
        return dataConfigDSL;
    }

    @Deprecated(message = "使用 infiniEditor { }，非Infini编辑页不再维护", replaceWith = @ReplaceWith(expression = "infiniEditor", imports = {}))
    public static final EditComposerCompat editor(Function1<? super EditComposerDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditComposerDsl editComposerDsl = new EditComposerDsl();
        init.invoke(editComposerDsl);
        return editComposerDsl;
    }

    public static final FeatureConfig featureConfig(Function1<? super FeatureConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureConfigDSL featureConfigDSL = new FeatureConfigDSL();
        init.invoke(featureConfigDSL);
        return featureConfigDSL;
    }

    public static final FlowConfig flowConfig(Function1<? super FlowConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowConfigDSL flowConfigDSL = new FlowConfigDSL();
        init.invoke(flowConfigDSL);
        return flowConfigDSL;
    }

    public static final InfiniComposer infini(Function1<? super InfiniComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InfiniComposer infiniComposer = new InfiniComposer();
        init.invoke(infiniComposer);
        return infiniComposer;
    }

    public static final EditorComposer infiniEditor(Function1<? super InfiniComposerDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InfiniComposerDSL infiniComposerDSL = new InfiniComposerDSL();
        init.invoke(infiniComposerDSL);
        return infiniComposerDSL;
    }

    @Deprecated(message = "使用 infiniEditor { }，非Infini编辑页不再维护", replaceWith = @ReplaceWith(expression = "infiniEditor", imports = {}))
    public static final VideoComposer oldEditor(Function1<? super VideoComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        VideoComposer videoComposer = new VideoComposer();
        init.invoke(videoComposer);
        return videoComposer;
    }

    public static final PublishComposerCompat publish(Function1<? super PublishComposerDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishComposerDsl publishComposerDsl = new PublishComposerDsl();
        init.invoke(publishComposerDsl);
        return publishComposerDsl;
    }

    public static final StartPage startPage(Function1<? super StartPageDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StartPageDsl startPageDsl = new StartPageDsl();
        init.invoke(startPageDsl);
        return startPageDsl;
    }

    public static final Creation creation(Function1<? super Creation, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Creation creation = new Creation(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null);
        init.invoke(creation);
        return creation;
    }
}
