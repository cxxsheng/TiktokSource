package com.ss.android.ugc.aweme.infoSticker;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerExtra;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AddCustomStickerEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final Effect LIZIZ;
    public final boolean LIZJ;
    public final ShortVideoCommonParams LIZLLL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        String strLJII;
        String strLIZ;
        String strLIZIZ;
        String strLIZJ;
        Boolean boolLJIIL;
        String strLIZLLL = null;
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS937S0100000_53(this, 74));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity activity = this.LIZ;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        CustomStickerExtra customStickerExtra = (CustomStickerExtra) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), this.LIZIZ.getExtra(), CustomStickerExtra.class);
        Bundle bundle = new Bundle();
        bundle.putInt("key_choose_scene", 6);
        bundle.putParcelable("key_custom_effect_sticker", this.LIZIZ);
        bundle.putInt("key_support_flag", 1);
        if (customStickerExtra != null && customStickerExtra.getGifSizeLimit() > 0) {
            bundle.putInt("key_max_gif_size", customStickerExtra.getGifSizeLimit());
        } else {
            bundle.putInt("key_max_gif_size", 10);
        }
        bundle.putBoolean("key_photo_select_show_gif", this.LIZJ);
        ShortVideoCommonParams shortVideoCommonParams = this.LIZLLL;
        if (shortVideoCommonParams != null) {
            strLJII = shortVideoCommonParams.LJII();
        } else {
            strLJII = null;
        }
        bundle.putString("shoot_way", strLJII);
        ShortVideoCommonParams shortVideoCommonParams2 = this.LIZLLL;
        if (shortVideoCommonParams2 != null) {
            strLIZ = shortVideoCommonParams2.LIZ();
        } else {
            strLIZ = null;
        }
        bundle.putString("content_source", strLIZ);
        ShortVideoCommonParams shortVideoCommonParams3 = this.LIZLLL;
        if (shortVideoCommonParams3 != null) {
            strLIZIZ = shortVideoCommonParams3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        bundle.putString("content_type", strLIZIZ);
        ShortVideoCommonParams shortVideoCommonParams4 = this.LIZLLL;
        if (shortVideoCommonParams4 != null) {
            strLIZJ = shortVideoCommonParams4.LIZJ();
        } else {
            strLIZJ = null;
        }
        bundle.putString("creation_id", strLIZJ);
        ShortVideoCommonParams shortVideoCommonParams5 = this.LIZLLL;
        if (shortVideoCommonParams5 != null) {
            strLIZLLL = shortVideoCommonParams5.LIZLLL();
        }
        bundle.putString("entrance", strLIZLLL);
        bundle.putInt("columns_count", 3);
        boolean zBooleanValue = false;
        bundle.putBoolean("key_album_support_live_photo", false);
        bundle.putBoolean("key_album_add_live_photo_tab", false);
        ShortVideoCommonParams shortVideoCommonParams6 = this.LIZLLL;
        if (shortVideoCommonParams6 != null && (boolLJIIL = shortVideoCommonParams6.LJIIL()) != null) {
            zBooleanValue = boolLJIIL.booleanValue();
        }
        bundle.putBoolean("is_social_camera", zBooleanValue);
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this.LIZ, bundle, 10004);
    }

    public AddCustomStickerEnterAlbumAction(Activity activity, Effect effect, boolean z, ShortVideoCommonParams shortVideoCommonParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = activity;
        this.LIZIZ = effect;
        this.LIZJ = z;
        this.LIZLLL = shortVideoCommonParams;
    }
}
