package com.ss.android.ugc.aweme.music.utils;

import X.C1DQS;
import X.InterfaceC2259521DPf;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicBaseUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(399));

    public static void LIZIZ(Context context, Music music, boolean z) {
        InterfaceC2259521DPf interfaceC2259521DPfLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        String offlineDesc = music.getOfflineDesc();
        if (offlineDesc == null) {
            offlineDesc = "";
        }
        if (TextUtils.isEmpty(offlineDesc)) {
            offlineDesc = context.getString(R.string.__res_0x7f11602a);
            Intrinsics.checkNotNullExpressionValue(offlineDesc, "getString(...)");
            if (music.getMusicStatus() == 0 && z) {
                offlineDesc = context.getString(R.string.__res_0x7f110287);
                Intrinsics.checkNotNullExpressionValue(offlineDesc, "getString(...)");
            }
        }
        IMusicExternalService iMusicExternalService = (IMusicExternalService) LIZ.getValue();
        if (iMusicExternalService != null && (interfaceC2259521DPfLIZJ = iMusicExternalService.LIZJ()) != null) {
            interfaceC2259521DPfLIZJ.LIZ(context, offlineDesc);
        }
    }

    public static boolean LIZ(MusicBuzModel musicBuzModel, Context context, boolean z, boolean z2) {
        C1DQS c1dqsLJIIJ;
        C1DQS c1dqsLJIIJ2;
        C1DQS c1dqsLJIIJ3;
        IMusicSettingConfig iMusicSettingConfigLJIIIZ;
        if (musicBuzModel == null) {
            return false;
        }
        Lazy lazy = LIZ;
        IMusicExternalService iMusicExternalService = (IMusicExternalService) lazy.getValue();
        if (iMusicExternalService != null && (iMusicSettingConfigLJIIIZ = iMusicExternalService.LJIIIZ()) != null) {
            iMusicSettingConfigLJIIIZ.isDebug();
        }
        if (!TextUtils.isEmpty(musicBuzModel.getLocalPath())) {
            return true;
        }
        if (musicBuzModel.getMusic().getPlayUrl() != null) {
            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
            Intrinsics.checkNotNull(playUrl);
            if (!TextUtils.isEmpty(playUrl.getUri())) {
                UrlModel playUrl2 = musicBuzModel.getMusic().getPlayUrl();
                Intrinsics.checkNotNull(playUrl2);
                if (!CollectionUtils.isEmpty(playUrl2.getUrlList()) && musicBuzModel.getMusic().getMusicStatus() != 0) {
                    return true;
                }
            }
        }
        if (z && context != null) {
            LIZIZ(context, musicBuzModel.getMusic(), z2);
        }
        IMusicExternalService iMusicExternalService2 = (IMusicExternalService) lazy.getValue();
        if (iMusicExternalService2 != null && (c1dqsLJIIJ3 = iMusicExternalService2.LJIIJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid music, status: ");
            sb.append(musicBuzModel.getMusic().getMusicStatus());
            c1dqsLJIIJ3.e(StringBuilderCache.release(sb));
        }
        if (musicBuzModel.getMusic().getPlayUrl() == null) {
            IMusicExternalService iMusicExternalService3 = (IMusicExternalService) lazy.getValue();
            if (iMusicExternalService3 != null && (c1dqsLJIIJ2 = iMusicExternalService3.LJIIJ()) != null) {
                c1dqsLJIIJ2.e("Invalid music, urlModel is null");
            }
        } else {
            IMusicExternalService iMusicExternalService4 = (IMusicExternalService) lazy.getValue();
            if (iMusicExternalService4 != null && (c1dqsLJIIJ = iMusicExternalService4.LJIIJ()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Invalid music, isUriEmpty: ");
                UrlModel playUrl3 = musicBuzModel.getMusic().getPlayUrl();
                Intrinsics.checkNotNull(playUrl3);
                sb2.append(TextUtils.isEmpty(playUrl3.getUri()));
                sb2.append(" isUrlEmpty: ");
                UrlModel playUrl4 = musicBuzModel.getMusic().getPlayUrl();
                Intrinsics.checkNotNull(playUrl4);
                sb2.append(CollectionUtils.isEmpty(playUrl4.getUrlList()));
                c1dqsLJIIJ.e(StringBuilderCache.release(sb2));
                return false;
            }
        }
        return false;
    }
}
