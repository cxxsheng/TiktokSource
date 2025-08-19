package com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C428320Gk7;
import X.C681840Qi3;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImagesPublishEnterAlbumAction extends AbstractC422060Ga1 {
    public static final List<String> LJ = CollectionsKt__CollectionsKt.mutableListOf("system_upload");
    public final Activity LIZ;
    public final ArrayList<String> LIZIZ;
    public final VideoPublishEditModel LIZJ;
    public final Pair<Integer, Integer> LIZLLL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        boolean z;
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 546));
            C428320Gk7.LIZ = this.LIZJ;
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(23);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
        c681840Qi3.LJFF(this.LIZLLL.getFirst().intValue(), this.LIZLLL.getSecond().intValue());
        c681840Qi3.LJIIL(this.LIZ.getResources().getString(R.string.__res_0x7f112218));
        c681840Qi3.LJIJ("multi_photo_post_add");
        c681840Qi3.LIZLLL = "video_edit_page";
        c681840Qi3.LIZJ = this.LIZJ.getEditReportModel().getShootWay();
        c681840Qi3.LIZIZ = this.LIZJ.getEditContextModel().getCreationId();
        c681840Qi3.LJIIJJI(true);
        c681840Qi3.LJIJJLI(this.LIZJ.getEditReportModel().getPhotoSource());
        if (this.LIZJ.getEditReportModel().getDraftId() <= 0 && !this.LIZJ.realFromDraft()) {
            z = false;
        } else {
            z = true;
        }
        c681840Qi3.LJII = z;
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        if (!CollectionsKt___CollectionsKt.contains(LJ, this.LIZJ.getEditReportModel().getShootWay())) {
            c681840Qi3.LJJI(this.LIZIZ, true);
        }
        C428320Gk7.LIZ = this.LIZJ;
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this.LIZ, c681840Qi3.LIZLLL(), 10007);
    }

    public ImagesPublishEnterAlbumAction(FragmentActivity activity, ArrayList arrayList, VideoPublishEditModel mModel, Pair countLimit) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(countLimit, "countLimit");
        this.LIZ = activity;
        this.LIZIZ = arrayList;
        this.LIZJ = mModel;
        this.LIZLLL = countLimit;
    }
}
