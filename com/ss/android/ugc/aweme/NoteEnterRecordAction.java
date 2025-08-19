package com.ss.android.ugc.aweme;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NoteEnterRecordAction {
    public final Activity LIZ;
    public final Creation LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final PixelPlasticModel LJIIJ;
    public final ShortVideoContext LJIIJJI;
    public final Bundle LJIIL;

    public final void LIZ() {
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 38));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.NoteEnterRecordAction$toRecord$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    PublishCallback publishCallback;
                    Creation creation2;
                    Callback callback;
                    Intrinsics.checkNotNullParameter(service, "service");
                    service.uiService().recordService().setAllowCameraReopen(true);
                    IComposerService iComposerServiceComposerService = service.uiService().composerService();
                    Activity activity = this.LIZ.LIZ;
                    CameraComposer cameraComposer = new CameraComposer(null, null, null, null, null, null, null, null);
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    if (infiniEditor == null) {
                        infiniEditor = new EditorComposer(new ArrayList(), null, null, null, null, null, null);
                    }
                    PublishComposer publish = creation.getPublish();
                    BizData bizData = creation.getBizData();
                    DataConfig dataConfig = creation.getDataConfig();
                    FeatureConfig featureConfig = creation.getFeatureConfig();
                    FlowConfig flowConfig = creation.getFlowConfig();
                    Callback callback2 = CreationDslKt.callback(new ALambdaS485S0200000_12(service, this.LIZ, 23));
                    ShortVideoContext shortVideoContext = this.LIZ.LJIIJJI;
                    if (shortVideoContext != null && (creation2 = shortVideoContext.U6) != null && (callback = creation2.getCallback()) != null) {
                        publishCallback = callback.getPublishCallback();
                    } else {
                        publishCallback = null;
                    }
                    callback2.setPublishCallback(publishCallback);
                    iComposerServiceComposerService.startCamera(activity, cameraComposer, infiniEditor, publish, bizData, dataConfig, featureConfig, flowConfig, (AlbumComposer) null, callback2);
                }
            });
        }
    }

    public NoteEnterRecordAction(FragmentActivity context, Creation creation, String shootWay, String str, String str2, String str3, String str4, String str5, String str6, PixelPlasticModel pixelPlasticModel, ShortVideoContext shortVideoContext, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = context;
        this.LIZIZ = creation;
        this.LIZJ = "album_page";
        this.LIZLLL = shootWay;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = pixelPlasticModel;
        this.LJIIJJI = shortVideoContext;
        this.LJIIL = bundle;
    }
}
