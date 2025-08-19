package com.ss.android.ugc.aweme.aicreation;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C422040GZz;
import X.C681840Qi3;
import X.C739390Ssg;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.settings.DisableAIGCAlbumImageMinSizeCheck;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraRefImgEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final String LIZIZ;
    public final Effect LIZJ;
    public final ShortVideoContext LIZLLL;
    public final String LJ;
    public final String LJFF;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 56));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(60);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
        c681840Qi3.LJJIFFI("video_shoot_page");
        c681840Qi3.LIZIZ("general_mode");
        c681840Qi3.LJ(3);
        c681840Qi3.LJIIIIZZ(true);
        c681840Qi3.LJIIIZ(true);
        c681840Qi3.LJJIIJZLJL(false);
        c681840Qi3.LIZ(false);
        c681840Qi3.LIZJ("图片须含真人或卡通人像，请确保不侵犯第三方合法权益。");
        c681840Qi3.LJIILIIL(13.0f);
        String str = this.LJFF;
        if (str != null) {
            c681840Qi3.LIZLLL = str;
        }
        if (!DisableAIGCAlbumImageMinSizeCheck.LIZ()) {
            c681840Qi3.LJIJJ(128, 128, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8));
            c681840Qi3.LJIILJJIL(4.0f, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8));
        }
        if (C422040GZz.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            c681840Qi3.LJJII(new AlbumRecommendModel("人像", null, "人像", 3));
            c681840Qi3.LIZ.putBoolean("key_show_album_search_bar", false);
        }
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putString("prop_id", this.LIZIZ);
        bundleLIZLLL.putString("ai_creation_queue_sticker_id", this.LIZIZ);
        bundleLIZLLL.putParcelable("ai_creation_queue_effect", this.LIZJ);
        bundleLIZLLL.putParcelable("key_short_video_context", this.LIZLLL);
        String value = this.LJ;
        if (value == null) {
            value = AIType.AIUGCLora.getValue();
        }
        bundleLIZLLL.putString("aigc_type", value);
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this.LIZ, bundleLIZLLL, 202);
    }

    public AICreationLoraRefImgEnterAlbumAction(Activity activity, String str, Effect effect, ShortVideoContext shortVideoContext, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = effect;
        this.LIZLLL = shortVideoContext;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
