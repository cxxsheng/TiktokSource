package com.ss.android.ugc.aweme.tools.infini.imagetemplate.album;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import X.InterfaceC515450K3g;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfinPixelTemplateReplaceEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final int LIZIZ;
    public final CreationData LIZJ;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 937));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(39);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
        c681840Qi3.LJIIL(this.LIZ.getResources().getString(R.string.__res_0x7f112218));
        c681840Qi3.LJIJ("multi_template_replace");
        c681840Qi3.LIZLLL = "video_edit_page";
        c681840Qi3.LIZJ = this.LIZJ.getEditReportModel().getShootWay();
        c681840Qi3.LJFF = "multi_photo_template";
        c681840Qi3.LIZIZ = this.LIZJ.getEditContextModel().getCreationId();
        c681840Qi3.LJIIJJI(true);
        c681840Qi3.LIZ.putString("key_enter_edit_type", C2268221DjV.LIZ().LJJLJLI().LJ(this.LIZ, this.LIZJ.getEditReportModel().getShootWay()));
        c681840Qi3.LJIJJLI(this.LIZJ.getEditReportModel().getPhotoSource());
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
        Activity activity2 = this.LIZ;
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        FragmentBundleDataDelegateKt.put(bundleLIZLLL, "extra_perf_pre_page", "video_edit_page");
        FragmentBundleDataDelegateKt.put(bundleLIZLLL, "note_model", Boolean.valueOf(CreationReviewerExtKt.LLLLZLLIL(this.LIZJ)));
        interfaceC515450K3gLJJLIIIIJ.startChooseMediaActivityForResult(activity2, bundleLIZLLL, this.LIZIZ);
    }

    public InfinPixelTemplateReplaceEnterAlbumAction(Activity activity, CreationData creationData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = activity;
        this.LIZIZ = 10103;
        this.LIZJ = creationData;
    }
}
