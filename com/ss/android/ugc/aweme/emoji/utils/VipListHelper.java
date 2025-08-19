package com.ss.android.ugc.aweme.emoji.utils;

import Y.AConsumerS121S0100000_34;
import com.im.platform.PlatformAbility;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;

/* loaded from: classes29.dex */
public final class VipListHelper {
    public static boolean LIZ;

    public static void LIZ() {
        EmojiApi emojiApi;
        if (!LIZ && (emojiApi = (EmojiApi) PlatformAbility.LIZIZ.getNetwork().LIZ(EmojiApi.class, "https://webcast.amemv.com/")) != null) {
            emojiApi.getUserSubscribeList("t=1").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(11), 18), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(315), 18));
        }
    }
}
