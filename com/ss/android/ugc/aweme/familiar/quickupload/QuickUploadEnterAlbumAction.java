package com.ss.android.ugc.aweme.familiar.quickupload;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QuickUploadEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final ShortVideoContext LIZIZ;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 171));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(0);
        c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
        c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
        c681840Qi3.LJJIFFI("video_shoot_page");
        c681840Qi3.LJFF = "fast_album_slide_up";
        c681840Qi3.LJIIIZ(true);
        c681840Qi3.LIZ.putString("upload_method", "fast_album");
        c681840Qi3.LJIIL(this.LIZ.getString(R.string.__res_0x7f11222c));
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        ShortVideoContext shortVideoContext = this.LIZIZ;
        if (shortVideoContext != null) {
            bundleLIZLLL.putParcelable("key_short_video_context", shortVideoContext);
        }
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, c681840Qi3.LIZLLL());
    }

    public QuickUploadEnterAlbumAction(Activity activity, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = shortVideoContext;
    }
}
