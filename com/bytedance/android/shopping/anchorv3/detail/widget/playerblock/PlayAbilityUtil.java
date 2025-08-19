package com.bytedance.android.shopping.anchorv3.detail.widget.playerblock;

import X.C14BO;
import X.C15WM;
import X.C322530Cds;
import X.C326940Ckz;
import X.C326950Cl0;
import X.C329630CpK;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.VideoExtraInfo;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ScaleType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlayAbilityUtil {
    public static final PlayAbilityUtil LIZ = new PlayAbilityUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PlayAbilityUtil$expValue$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(BusinessSample.LJIILJJIL());
        }
    });

    public static boolean LIZJ() {
        int i;
        Lazy lazy = LIZIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() >= 4 || (i = C322530Cds.LIZ) == 1 || i == 2 || i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(PlayerViewScene playerViewScene, C329630CpK c329630CpK) {
        Intrinsics.checkNotNullParameter(playerViewScene, "playerViewScene");
        int i = C326950Cl0.LIZ[playerViewScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if ((i == 3 || i == 4 || i == 5) && c329630CpK != null && c329630CpK.LIZIZ != null) {
                    return true;
                }
                return false;
            }
            if (ECSettingKeys.getPDP_OPT_REPLAY_VIDEO() > 0) {
                return true;
            }
            return false;
        }
        return LIZJ();
    }

    public static C329630CpK LIZ(VideoModel bffVideoModel, PlayerViewScene scene) {
        ECUrlModel remote;
        Intrinsics.checkNotNullParameter(bffVideoModel, "bffVideoModel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String mainUrl = bffVideoModel.getMainUrl();
        String backupUrl = bffVideoModel.getBackupUrl();
        String vid = bffVideoModel.getVid();
        long jLIZ = C326940Ckz.LIZ(0L, Integer.valueOf(bffVideoModel.getWidth()));
        long jLIZ2 = C326940Ckz.LIZ(0L, Integer.valueOf(bffVideoModel.getHeight()));
        long jLIZ3 = C326940Ckz.LIZ(0L, bffVideoModel.getDuration());
        Integer sourceType = bffVideoModel.getSourceType();
        long initialStartTimeMs = bffVideoModel.getInitialStartTimeMs();
        String itemId = bffVideoModel.getItemId();
        boolean autoPlay = bffVideoModel.getAutoPlay();
        boolean zIsMute = bffVideoModel.isMute();
        VideoExtraInfo extraInfo = bffVideoModel.getExtraInfo();
        String posterUrl = bffVideoModel.getPosterUrl();
        if (posterUrl == null) {
            ImageModel posterImage = bffVideoModel.getPosterImage();
            if (posterImage != null && (remote = posterImage.getRemote()) != null) {
                posterUrl = remote.getFirstUrl();
            } else {
                posterUrl = null;
            }
        }
        return new C329630CpK(new PlayInfo(mainUrl, backupUrl, vid, jLIZ, jLIZ2, jLIZ3, posterUrl, autoPlay, zIsMute, false, false, false, sourceType, false, initialStartTimeMs, itemId, extraInfo), bffVideoModel.getPlayMeta(), scene);
    }

    public static IPlayAbility LIZIZ(C329630CpK model, ViewGroup parentView, PlayerViewScene playerViewScene, AVScene scene, ECPlayerOptions playerOptions) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(playerViewScene, "playerViewScene");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playerOptions, "playerOptions");
        if (LIZLLL(playerViewScene, model)) {
            C14BO c14bo = new C14BO(parentView, model, scene, playerOptions);
            if (playerViewScene == PlayerViewScene.SCENE_PLAY_BACK_VIDEO) {
                c14bo.LJI(ScaleType.CENTER_CROP);
            }
            return c14bo;
        }
        PlayInfo playInfo = model.LIZ;
        if (playInfo != null) {
            return new C15WM(parentView, playInfo, scene);
        }
        return null;
    }
}
