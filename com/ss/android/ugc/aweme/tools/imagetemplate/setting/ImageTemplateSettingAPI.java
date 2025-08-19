package com.ss.android.ugc.aweme.tools.imagetemplate.setting;

import X.C770760U5f;
import X.C770870U5q;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class ImageTemplateSettingAPI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public static C770760U5f LIZ(int i) {
        Map<String, C770760U5f> mapLIZ;
        String str;
        C770870U5q c770870U5q = (C770870U5q) LIZ.getValue();
        if (c770870U5q != null && (mapLIZ = c770870U5q.LIZ()) != null) {
            if (i == 1) {
                str = "xingtu";
            } else {
                str = "default";
            }
            return mapLIZ.get(str);
        }
        return null;
    }
}
