package com.ss.android.ugc.aweme.aicreation;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C422040GZz;
import X.C681840Qi3;
import X.C739390Ssg;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.settings.AlbumAICreationLoraHintText;
import com.ss.android.ugc.aweme.album.settings.DisableAIGCAlbumImageMinSizeCheck;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOpt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final String LIZIZ;
    public final Effect LIZJ;
    public final ShortVideoContext LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final AICreationLoraBusinessParams LJIIIZ;
    public final AICreationLoraMobParams LJIIJ;
    public final boolean LJIIJJI;
    public final List<String> LJIIL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        String str;
        boolean z = true;
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 53));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(52);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
        c681840Qi3.LJJIFFI("video_shoot_page");
        c681840Qi3.LIZIZ("general_mode");
        c681840Qi3.LJIIJ(this.LJIIJJI);
        c681840Qi3.LJ(3);
        c681840Qi3.LJIIIIZZ(true);
        c681840Qi3.LJIIIZ(true);
        c681840Qi3.LJFF(this.LJI, this.LJII);
        c681840Qi3.LJI(this.LIZ.getString(R.string.__res_0x7f1103dc), 48, 0.0d, 0.0d);
        c681840Qi3.LJIIL(this.LIZ.getString(R.string.__res_0x7f1103dd, Integer.valueOf(this.LJI)));
        c681840Qi3.LJJIIJZLJL(false);
        c681840Qi3.LIZ(false);
        String str2 = this.LJFF;
        if (str2 != null) {
            c681840Qi3.LIZLLL = str2;
        }
        if (!DisableAIGCAlbumImageMinSizeCheck.LIZ()) {
            c681840Qi3.LJIJJ(128, 128, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8));
            c681840Qi3.LJIILJJIL(4.0f, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8));
        }
        if (!C422040GZz.LIZ() || !SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            z = false;
        }
        if (AICreationCreateProcessOpt.LIZ() || z) {
            c681840Qi3.LJIIL(AlbumAICreationLoraHintText.LIZ());
            if (z) {
                c681840Qi3.LJJII(new AlbumRecommendModel("人像", null, "人像", 3));
                c681840Qi3.LIZ.putBoolean("key_show_album_search_bar", false);
            }
        }
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putString("prop_id", this.LIZIZ);
        bundleLIZLLL.putString("ai_creation_queue_sticker_id", this.LIZIZ);
        bundleLIZLLL.putParcelable("ai_creation_queue_effect", this.LIZJ);
        bundleLIZLLL.putParcelable("key_short_video_context", this.LIZLLL);
        AICreationLoraMobParams aICreationLoraMobParams = this.LJIIJ;
        if (aICreationLoraMobParams == null || (str = aICreationLoraMobParams.c) == null) {
            str = "lora_ai";
        }
        bundleLIZLLL.putString("aigc_type", str);
        bundleLIZLLL.putString("ai_creation_queue_tab_name", this.LJ);
        bundleLIZLLL.putBoolean("ai_creation_lora_appending_image", this.LJIIIIZZ);
        bundleLIZLLL.putStringArrayList("ai_creation_lora_checked_paths", new ArrayList<>(this.LJIIL));
        bundleLIZLLL.putParcelable("ai_creation_lora_business_params", this.LJIIIZ);
        bundleLIZLLL.putParcelable("ai_creation_lora_mob_params", this.LJIIJ);
        if (this.LJIIIIZZ) {
            C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this.LIZ, bundleLIZLLL, CameraPositionSearchWaitTime.DEFAULT);
        } else {
            C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, bundleLIZLLL);
        }
    }

    public AICreationLoraEnterAlbumAction(Activity activity, String str, Effect effect, ShortVideoContext shortVideoContext, String str2, String str3, int i, int i2, boolean z, AICreationLoraBusinessParams aICreationLoraBusinessParams, AICreationLoraMobParams aICreationLoraMobParams, List checkedPaths, int i3) {
        boolean z2;
        str3 = (i3 & 32) != 0 ? null : str3;
        if ((i3 & 2048) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        checkedPaths = (i3 & 4096) != 0 ? CollectionsKt__CollectionsKt.emptyList() : checkedPaths;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(checkedPaths, "checkedPaths");
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = effect;
        this.LIZLLL = shortVideoContext;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = z;
        this.LJIIIZ = aICreationLoraBusinessParams;
        this.LJIIJ = aICreationLoraMobParams;
        this.LJIIJJI = z2;
        this.LJIIL = checkedPaths;
    }
}
