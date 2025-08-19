package com.ss.android.ugc.aweme.tools.infini.cover.selector.utils;

import X.C1339440kqp;
import X.C2268221DjV;
import X.C681840Qi3;
import X.C762120ToF;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS32S1201000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CoverSelectorUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CreativePermissionManager.LIZIZ(activity, 2, new ALambdaS847S0100000_16(activity, 1006), new ALambdaS900S0100000_16(activity, 1012));
    }

    public static Bitmap LIZIZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(FileMetaInfoQueryManager.LJ(35, filePath));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, true);
    }

    public static void LIZLLL(Activity activity) {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(AFLambdaS413S0000000_53.get$arr$(342));
            if (activity != null) {
                IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                AlbumComposer album = creation.getAlbum();
                Intrinsics.checkNotNull(album);
                iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
                return;
            }
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
        c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
        c681840Qi3.LJ(3);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
        c681840Qi3.LJIJ("upload_entrance");
        c681840Qi3.LJFF(0, 1);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putBoolean("key_photo_select_show_gif", false);
        bundleLIZLLL.putBoolean("key_choose_cover_distinguish_direction", true);
        bundleLIZLLL.putInt("key_choose_cover_landscape_min_w", 800);
        bundleLIZLLL.putInt("key_choose_cover_landscape_min_h", 448);
        bundleLIZLLL.putInt("key_choose_cover_portrait_min_w", 640);
        bundleLIZLLL.putInt("key_choose_cover_portrait_min_h", 854);
        if (activity == null) {
            return;
        }
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(activity, bundleLIZLLL, RequestToken.SELECTOR_OPERATION_CHOOSE_COVER.getUniqueCode());
    }

    public static void LJ(Bitmap bitmap, String filePath, Function0 function0) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        C1339440kqp.LJ(new ALambdaS32S1201000_12(bitmap, (Bitmap) filePath, (String) 80, (int) function0, (Function0<Unit>) 2));
    }

    public static C762120ToF LIZ(int i, int i2, int i3, int i4) {
        Pair pair;
        float f = i3 / i4;
        float f2 = i;
        float f3 = i2;
        if (f > f2 / f3) {
            pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf((int) (f2 / f)));
        } else {
            pair = TuplesKt.to(Integer.valueOf((int) (f3 * f)), Integer.valueOf(i2));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        return new C762120ToF(iIntValue, iIntValue2, (i - iIntValue) / 2, (i2 - iIntValue2) / 2);
    }
}
