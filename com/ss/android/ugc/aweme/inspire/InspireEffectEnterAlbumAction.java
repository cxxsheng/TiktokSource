package com.ss.android.ugc.aweme.inspire;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireEffectEnterAlbumAction {
    public final Activity LIZ;
    public final RecordConfig LIZIZ;
    public final RecordInspireModel LIZJ;
    public final Effect LIZLLL;
    public final Integer LJ;

    public final boolean LIZ() {
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 213));
        if (this.LIZ instanceof Activity) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                orNull.asyncService("RecordInspire", new IExternalService.ServiceLoadCallback() { // from class: X.0GeD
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
                        Intrinsics.checkNotNullParameter(service, "service");
                        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                        Activity activity = this.LIZ.LIZ;
                        AlbumComposer album = creation.getAlbum();
                        Intrinsics.checkNotNull(album);
                        IComposerService.DefaultImpls.startAlbum$default(iComposerServiceComposerService, activity, album, creation.getInfiniEditor(), null, creation.getBizData(), null, creation.getFeatureConfig(), null, null, 424, null);
                    }
                });
                return true;
            }
            return true;
        }
        return false;
    }

    public InspireEffectEnterAlbumAction(Activity context, RecordConfig recordConfig, RecordInspireModel recordInspireModel, Effect effect, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intrinsics.checkNotNullParameter(recordInspireModel, "recordInspireModel");
        this.LIZ = context;
        this.LIZIZ = recordConfig;
        this.LIZJ = recordInspireModel;
        this.LIZLLL = effect;
        this.LJ = num;
    }
}
