package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392601Xt;
import X.AnonymousClass0223;
import android.media.MediaCodecList;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("player_pre_load_mediacodec")
/* loaded from: classes.dex */
public final class PlayerMediaCodecPreRead extends AbstractC392601Xt {
    public static final PlayerMediaCodecPreRead LIZ = new PlayerMediaCodecPreRead();

    @Group("预加载硬解码器列表")
    public static final int LIZIZ = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "keva_player_pre_load_mediacodec";
    }

    @JvmStatic
    public static final void LIZ() {
        AnonymousClass0223.LIZ((PlayerMediaCodecPreRead$tryLoadMediaCodecInfoAsync$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerMediaCodecPreRead$tryLoadMediaCodecInfoAsync$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int iIntValue = PlayerMediaCodecPreRead.LIZ.getValue().intValue();
                int i = PlayerMediaCodecPreRead.LIZIZ;
                if ((iIntValue & i) == i) {
                    MediaCodecList.getCodecCount();
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_pre_load_mediacodec", 31744, 0));
    }
}
