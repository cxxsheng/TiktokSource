package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C1686800tt5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("ml_video_channel_mute_strategy")
/* loaded from: classes28.dex */
public final class MLChannelPlayableCardMuteSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final C1686800tt5 LIZ;
    public static final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (IPadUIService.LIZ.getInstance().isPad()) {
                C1686800tt5 c1686800tt5 = new C1686800tt5();
                c1686800tt5.LIZLLL();
                c1686800tt5.LIZJ(true);
                t2 = c1686800tt5;
            } else {
                C1686800tt5 c1686800tt52 = new C1686800tt5();
                c1686800tt52.LIZLLL();
                c1686800tt52.LIZJ(false);
                t2 = c1686800tt52;
            }
            callResult.value = t2;
        }
        LIZ = (C1686800tt5) callScope.getCallResult().value;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(BuildConfig.VERSION_CODE));
    }
}
