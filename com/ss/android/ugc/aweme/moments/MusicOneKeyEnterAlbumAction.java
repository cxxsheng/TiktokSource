package com.ss.android.ugc.aweme.moments;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import X.InterfaceC515450K3g;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MusicOneKeyEnterAlbumAction extends AbstractC422060Ga1 {
    public final Context LIZ;
    public final ShortVideoContext LIZIZ;
    public final MusicModel LIZJ;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        String strLIZ = StyleRecommendTextManager.LIZ(9);
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS135S1100000_9(strLIZ, this, 9));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum((Activity) context, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(14);
        c681840Qi3.LIZJ = this.LIZIZ.getEditReportModel().getShootWay();
        c681840Qi3.LJ(3);
        c681840Qi3.LJFF(-1, 30);
        c681840Qi3.LJII(-1L, 600000L);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        c681840Qi3.LJIIL(strLIZ);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putParcelable("key_short_video_context", this.LIZIZ);
        bundleLIZLLL.putString("content_type", "smart_mv");
        bundleLIZLLL.putSerializable(MusicModel.class.getName(), this.LIZJ);
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
        Context context2 = this.LIZ;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        interfaceC515450K3gLJJLIIIIJ.startChooseMediaActivity((Activity) context2, bundleLIZLLL);
    }

    public MusicOneKeyEnterAlbumAction(Context context, ShortVideoContext shortVideoContext, MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = musicModel;
    }
}
