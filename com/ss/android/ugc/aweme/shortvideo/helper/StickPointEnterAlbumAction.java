package com.ss.android.ugc.aweme.shortvideo.helper;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import X.C701690RXo;
import android.app.Activity;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickPointEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final ArrayList<String> LIZLLL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS912S0100000_28(this, 355));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(10);
        c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
        c681840Qi3.LIZJ = C701690RXo.LJ().LJI;
        c681840Qi3.LJII = C701690RXo.LJ().LJIIJ;
        c681840Qi3.LIZLLL = "edit_clip_page";
        c681840Qi3.LJI = true;
        c681840Qi3.LJFF(0, this.LIZIZ);
        c681840Qi3.LJJI(this.LIZLLL, false);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        String str = ShortVideoConfig.LJJIIZI;
        c681840Qi3.LJII(0L, this.LIZJ);
        c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this.LIZ, c681840Qi3.LIZLLL(), 1001);
    }

    public StickPointEnterAlbumAction(Activity activity, int i, long j, ArrayList<String> videoPaths) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        this.LIZ = activity;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = videoPaths;
    }
}
