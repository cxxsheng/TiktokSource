package kotlin.jvm.internal;

import X.C2317371Fga;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl;
import com.ss.ugc.aweme.DownloadInfo;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.importmodel.Import;
import com.ss.ugc.aweme.importmodel.ImportModel;
import com.ss.ugc.aweme.importmodel.ImportType;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ALambdaS2S0800000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0800000_12 aLambdaS2S0800000_12, Object obj) {
        FeatureConfig featureConfig;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IComposerService iComposerServiceComposerService = execute.composerService();
        Activity activity = (Activity) aLambdaS2S0800000_12.l0;
        CameraComposer cameraComposer = (CameraComposer) aLambdaS2S0800000_12.l4;
        EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS2S0800000_12.l5;
        PublishComposer publishComposer = (PublishComposer) aLambdaS2S0800000_12.l7;
        BizData bizData = (BizData) aLambdaS2S0800000_12.l2;
        Object obj2 = aLambdaS2S0800000_12.l6;
        if (obj2 instanceof FeatureConfig) {
            featureConfig = (FeatureConfig) obj2;
        } else {
            featureConfig = null;
        }
        AlbumComposer albumComposer = (AlbumComposer) aLambdaS2S0800000_12.l1;
        Object obj3 = aLambdaS2S0800000_12.l3;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.Callback");
        iComposerServiceComposerService.startCamera(activity, cameraComposer, editComposerCompat, publishComposer, bizData, featureConfig, null, albumComposer, (Callback) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0800000_12 aLambdaS2S0800000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IMainComposerService iMainComposerService = C2317371Fga.LJJIFFI;
        Activity activity = (Activity) aLambdaS2S0800000_12.l0;
        DownloadInfo downloadVideoInfo = ((EditComposerCompat) aLambdaS2S0800000_12.l3).getDownloadVideoInfo();
        Intrinsics.checkNotNull(downloadVideoInfo);
        String url = downloadVideoInfo.getUrl();
        Intrinsics.checkNotNull(url);
        final EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS2S0800000_12.l3;
        final EditorComposer editorComposer = (EditorComposer) aLambdaS2S0800000_12.l6;
        final Activity activity2 = (Activity) aLambdaS2S0800000_12.l0;
        final PublishComposer publishComposer = (PublishComposer) aLambdaS2S0800000_12.l7;
        final BizDataSchemaCompat bizDataSchemaCompat = (BizDataSchemaCompat) aLambdaS2S0800000_12.l1;
        final DataConfig dataConfig = (DataConfig) aLambdaS2S0800000_12.l2;
        final FeatureConfig featureConfig = (FeatureConfig) aLambdaS2S0800000_12.l4;
        final FlowConfig flowConfig = (FlowConfig) aLambdaS2S0800000_12.l5;
        iMainComposerService.downloadVideo(activity, url, new IMainComposerService.IMainComposerDownloadCallback() { // from class: X.0L7H
            @Override // com.ss.android.ugc.aweme.services.composer.IMainComposerService.IMainComposerDownloadCallback
            public final void downloadFailed(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IMainComposerService.IMainComposerDownloadCallback
            public final void downloadSuccess(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                ImportModel importModel = new ImportModel(ImportType.TYPE_VIDEO, "");
                importModel.setPath(path);
                importModel.setType(ImportType.TYPE_VIDEO);
                Import r2 = new Import(new ArrayList(), null);
                r2.setContents(CollectionsKt__CollectionsKt.mutableListOf(importModel));
                r2.setEnableMusicSync(Boolean.FALSE);
                editComposerCompat.setImport(r2);
                if (editorComposer != null) {
                    IComposerService iComposerServiceComposerService = execute.composerService();
                    Activity activity3 = activity2;
                    EditorComposer editorComposer2 = editorComposer;
                    PublishComposer publishComposer2 = publishComposer;
                    BizDataSchemaCompat bizDataSchemaCompat2 = bizDataSchemaCompat;
                    DataConfig dataConfig2 = dataConfig;
                    FeatureConfig featureConfig2 = featureConfig;
                    FlowConfig flowConfig2 = flowConfig;
                    ComposerSchemaServiceImpl composerSchemaServiceImpl = ComposerSchemaServiceImpl.LIZ;
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity3, editorComposer2, publishComposer2, bizDataSchemaCompat2, dataConfig2, featureConfig2, flowConfig2, ComposerSchemaServiceImpl.LIZLLL, null, 256, null);
                    return;
                }
                IComposerService iComposerServiceComposerService2 = execute.composerService();
                Activity activity4 = activity2;
                EditComposerCompat editComposerCompat2 = editComposerCompat;
                PublishComposer publishComposer3 = publishComposer;
                BizDataSchemaCompat bizDataSchemaCompat3 = bizDataSchemaCompat;
                FeatureConfig featureConfig3 = featureConfig;
                FlowConfig flowConfig3 = flowConfig;
                ComposerSchemaServiceImpl composerSchemaServiceImpl2 = ComposerSchemaServiceImpl.LIZ;
                iComposerServiceComposerService2.startEditor(activity4, editComposerCompat2, publishComposer3, bizDataSchemaCompat3, featureConfig3, flowConfig3, ComposerSchemaServiceImpl.LIZLLL);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0800000_12 aLambdaS2S0800000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS2S0800000_12.l6) != null) {
            IComposerService iComposerServiceComposerService = execute.composerService();
            Activity activity = (Activity) aLambdaS2S0800000_12.l0;
            EditorComposer editorComposer = (EditorComposer) aLambdaS2S0800000_12.l6;
            PublishComposer publishComposer = (PublishComposer) aLambdaS2S0800000_12.l7;
            BizDataSchemaCompat bizDataSchemaCompat = (BizDataSchemaCompat) aLambdaS2S0800000_12.l1;
            DataConfig dataConfig = (DataConfig) aLambdaS2S0800000_12.l2;
            FeatureConfig featureConfig = (FeatureConfig) aLambdaS2S0800000_12.l4;
            FlowConfig flowConfig = (FlowConfig) aLambdaS2S0800000_12.l5;
            ComposerSchemaServiceImpl composerSchemaServiceImpl = ComposerSchemaServiceImpl.LIZ;
            IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, editorComposer, publishComposer, bizDataSchemaCompat, dataConfig, featureConfig, flowConfig, ComposerSchemaServiceImpl.LIZLLL, null, 256, null);
        } else {
            IComposerService iComposerServiceComposerService2 = execute.composerService();
            Activity activity2 = (Activity) aLambdaS2S0800000_12.l0;
            EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS2S0800000_12.l3;
            PublishComposer publishComposer2 = (PublishComposer) aLambdaS2S0800000_12.l7;
            BizDataSchemaCompat bizDataSchemaCompat2 = (BizDataSchemaCompat) aLambdaS2S0800000_12.l1;
            FeatureConfig featureConfig2 = (FeatureConfig) aLambdaS2S0800000_12.l4;
            FlowConfig flowConfig2 = (FlowConfig) aLambdaS2S0800000_12.l5;
            ComposerSchemaServiceImpl composerSchemaServiceImpl2 = ComposerSchemaServiceImpl.LIZ;
            iComposerServiceComposerService2.startEditor(activity2, editComposerCompat, publishComposer2, bizDataSchemaCompat2, featureConfig2, flowConfig2, ComposerSchemaServiceImpl.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0800000_12 aLambdaS2S0800000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor((EditorComposer) aLambdaS2S0800000_12.l6);
        creation.setPublish((PublishComposer) aLambdaS2S0800000_12.l7);
        creation.setBizData((BizData) aLambdaS2S0800000_12.l0);
        creation.setDataConfig((DataConfig) aLambdaS2S0800000_12.l3);
        creation.setCallback((Callback) aLambdaS2S0800000_12.l1);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(730)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS2S0800000_12.l4);
        creation.setFlowConfig((FlowConfig) aLambdaS2S0800000_12.l5);
        creation.setComposerFeature((ComposerFeature) aLambdaS2S0800000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0800000_12 aLambdaS2S0800000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IMainComposerService iMainComposerService = C2317371Fga.LJJIFFI;
        Activity activity = (Activity) aLambdaS2S0800000_12.l0;
        DownloadInfo downloadVideoInfo = ((EditComposerCompat) aLambdaS2S0800000_12.l4).getDownloadVideoInfo();
        Intrinsics.checkNotNull(downloadVideoInfo);
        String url = downloadVideoInfo.getUrl();
        Intrinsics.checkNotNull(url);
        final EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS2S0800000_12.l4;
        final EditorComposer editorComposer = (EditorComposer) aLambdaS2S0800000_12.l6;
        final Activity activity2 = (Activity) aLambdaS2S0800000_12.l0;
        final PublishComposer publishComposer = (PublishComposer) aLambdaS2S0800000_12.l7;
        final BizData bizData = (BizData) aLambdaS2S0800000_12.l1;
        final DataConfig dataConfig = (DataConfig) aLambdaS2S0800000_12.l3;
        final FeatureConfig featureConfig = (FeatureConfig) aLambdaS2S0800000_12.l5;
        final Callback callback = (Callback) aLambdaS2S0800000_12.l2;
        iMainComposerService.downloadVideo(activity, url, new IMainComposerService.IMainComposerDownloadCallback() { // from class: X.0L7G
            @Override // com.ss.android.ugc.aweme.services.composer.IMainComposerService.IMainComposerDownloadCallback
            public final void downloadFailed(String error) {
                String url2;
                Intrinsics.checkNotNullParameter(error, "error");
                ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EditorRouter download uri fail ");
                DownloadInfo downloadVideoInfo2 = editComposerCompat.getDownloadVideoInfo();
                if (downloadVideoInfo2 != null) {
                    url2 = downloadVideoInfo2.getUrl();
                } else {
                    url2 = null;
                }
                sb.append(url2);
                sb.append(' ');
                sb.append(error);
                C1G59.LJIILIIL(composerScheme, StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IMainComposerService.IMainComposerDownloadCallback
            public final void downloadSuccess(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                ImportModel importModel = new ImportModel(ImportType.TYPE_VIDEO, "");
                importModel.setPath(path);
                importModel.setType(ImportType.TYPE_VIDEO);
                EditComposerCompat editComposerCompat2 = editComposerCompat;
                Import r2 = new Import(new ArrayList(), null);
                r2.setContents(CollectionsKt__CollectionsKt.mutableListOf(importModel));
                r2.setEnableMusicSync(Boolean.FALSE);
                editComposerCompat2.setImport(r2);
                if (editorComposer != null) {
                    IComposerService.DefaultImpls.startEditor$default(execute.composerService(), activity2, editorComposer, publishComposer, bizData, dataConfig, featureConfig, null, callback, null, 256, null);
                } else {
                    execute.composerService().startEditor(activity2, editComposerCompat, publishComposer, bizData, featureConfig, null, callback);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0800000_12(EditorComposer editorComposer, Activity activity, PublishComposer publishComposer, BizDataSchemaCompat bizDataSchemaCompat, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, EditComposerCompat editComposerCompat, int i) {
        super(1);
        this.$t = i;
        this.l6 = editorComposer;
        this.l0 = activity;
        this.l7 = publishComposer;
        this.l1 = bizDataSchemaCompat;
        this.l2 = dataConfig;
        this.l4 = featureConfig;
        this.l5 = flowConfig;
        this.l3 = editComposerCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0800000_12(Activity activity, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, BizDataSchemaCompat bizDataSchemaCompat, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l3 = editComposerCompat;
        this.l6 = editorComposer;
        this.l7 = publishComposer;
        this.l1 = bizDataSchemaCompat;
        this.l2 = dataConfig;
        this.l4 = featureConfig;
        this.l5 = flowConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0800000_12(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Object obj, AlbumComposer albumComposer, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l4 = cameraComposer;
        this.l5 = editComposerCompat;
        this.l7 = publishComposer;
        this.l2 = bizData;
        this.l6 = obj;
        this.l1 = albumComposer;
        this.l3 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0800000_12(Activity activity, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l4 = editComposerCompat;
        this.l6 = editorComposer;
        this.l7 = publishComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
        this.l5 = featureConfig;
        this.l2 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0800000_12(EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, ComposerFeature composerFeature, int i) {
        super(1);
        this.$t = i;
        this.l6 = editorComposer;
        this.l7 = publishComposer;
        this.l0 = bizData;
        this.l3 = dataConfig;
        this.l1 = callback;
        this.l4 = featureConfig;
        this.l5 = flowConfig;
        this.l2 = composerFeature;
    }
}
