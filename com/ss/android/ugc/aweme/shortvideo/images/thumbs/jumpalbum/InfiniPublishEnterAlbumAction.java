package com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import X.InterfaceC515450K3g;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.property.DisableExcludeSystemUpload;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.CreateEnableLimitMaxImagesCount;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniPublishEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final int LIZIZ;
    public final ArrayList<String> LIZJ;
    public final CreationData LIZLLL;
    public final Pair<Integer, Integer> LJ;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        int iIntValue;
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 550));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(40);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
        int iIntValue2 = this.LJ.getFirst().intValue();
        if (CreationReviewerExtKt.LLLLZIL(this.LIZLLL)) {
            Intrinsics.checkNotNullParameter(this.LIZLLL, "<this>");
            iIntValue = CreateEnableLimitMaxImagesCount.getValue();
        } else {
            iIntValue = this.LJ.getSecond().intValue();
        }
        c681840Qi3.LJFF(iIntValue2, iIntValue);
        c681840Qi3.LJIIL(this.LIZ.getResources().getString(R.string.__res_0x7f112218));
        c681840Qi3.LJIJ("multi_photo_post_add");
        c681840Qi3.LIZLLL = "video_post_page";
        c681840Qi3.LJFF = "post_plus_icon";
        c681840Qi3.LIZJ = this.LIZLLL.getEditReportModel().getShootWay();
        c681840Qi3.LIZIZ = this.LIZLLL.getEditContextModel().getCreationId();
        c681840Qi3.LJIIJJI(true);
        c681840Qi3.LJIJJLI(this.LIZLLL.getEditReportModel().getPhotoSource());
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        c681840Qi3.LJJIIJZLJL(false);
        c681840Qi3.LIZ(false);
        if (((Boolean) DisableExcludeSystemUpload.LIZ.getValue()).booleanValue() || !CollectionsKt___CollectionsKt.contains(ImagesPublishEnterAlbumAction.LJ, this.LIZLLL.getEditReportModel().getShootWay())) {
            c681840Qi3.LJJI(this.LIZJ, true);
        }
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
        Activity activity2 = this.LIZ;
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        FragmentBundleDataDelegateKt.put(bundleLIZLLL, "extra_perf_pre_page", "video_post_page");
        FragmentBundleDataDelegateKt.put(bundleLIZLLL, "note_model", Boolean.valueOf(CreationReviewerExtKt.LLLLZLLIL(this.LIZLLL)));
        interfaceC515450K3gLJJLIIIIJ.startChooseMediaActivityForResult(activity2, bundleLIZLLL, this.LIZIZ);
    }

    public InfiniPublishEnterAlbumAction(Activity activity, int i, ArrayList<String> arrayList, CreationData creationData, Pair<Integer, Integer> countLimit) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(countLimit, "countLimit");
        this.LIZ = activity;
        this.LIZIZ = i;
        this.LIZJ = arrayList;
        this.LIZLLL = creationData;
        this.LJ = countLimit;
    }
}
