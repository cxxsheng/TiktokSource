package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import X.AbstractC422060Ga1;
import X.C0QSP;
import X.C0TMK;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C672880QKt;
import X.C681840Qi3;
import X.InterfaceC515450K3g;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GenericTemplateReplaceEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final CreationData LIZIZ;
    public final C0QSP LIZJ;
    public final PixelRequireMaterial LIZLLL;
    public final String LJ;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 933));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(61);
        c681840Qi3.LIZJ = C0TMK.LIZIZ(this.LIZIZ);
        String creationId = this.LIZIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        c681840Qi3.LIZIZ = creationId;
        c681840Qi3.LJ(3);
        c681840Qi3.LJIIL("请选择替换素材");
        c681840Qi3.LJFF(1, 1);
        C0QSP c0qsp = this.LIZJ;
        if (c0qsp != null) {
            long duration = c0qsp.getDuration();
            if (duration != -1) {
                c681840Qi3.LIZ.putLong("Key_slot_duration", duration);
            }
        }
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_REPEAT);
        c681840Qi3.LIZ.putString("key_enter_edit_type", this.LJ);
        PixelRequireMaterial pixelRequireMaterial = this.LIZLLL;
        if (pixelRequireMaterial != null) {
            c681840Qi3.LIZ.putParcelable("key_pixel_plastic_material", pixelRequireMaterial);
            if (!C672880QKt.LIZ(pixelRequireMaterial)) {
                c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
            }
        }
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
        Activity activity2 = this.LIZ;
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        FragmentBundleDataDelegateKt.put(bundleLIZLLL, "extra_perf_pre_page", "video_edit_page");
        interfaceC515450K3gLJJLIIIIJ.startChooseMediaActivityForResult(activity2, bundleLIZLLL, 10106);
    }

    public GenericTemplateReplaceEnterAlbumAction(Activity activity, CreationData creationData, C0QSP c0qsp, PixelRequireMaterial pixelRequireMaterial, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = activity;
        this.LIZIZ = creationData;
        this.LIZJ = c0qsp;
        this.LIZLLL = pixelRequireMaterial;
        this.LJ = str;
    }
}
