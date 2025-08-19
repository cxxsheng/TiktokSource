package com.ss.android.ecom.pigeon.forc.client;

import X.C1100400edH;
import com.ss.android.ecom.pigeon.BasePigeonSDKClient;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.forc.conversation.PigeonConversation;
import com.ss.android.ecom.pigeon.forc.message.PigeonMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonSDKClient extends BasePigeonSDKClient {
    public final Lazy LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonSDKClient(IMProxyClient proxyClient) {
        super(proxyClient);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(148));
    }

    public final PigeonChannelBC<PigeonConversation, PigeonMessage> getBCChannel(String pigeonBizType, int i) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        return getChannelService().LIZ(getProxyClient(), (C1100400edH) this.LIZ.getValue(), pigeonBizType, i, false);
    }

    public final PigeonChannelBC<PigeonConversation, PigeonMessage> getSingleChannel(String pigeonBizType, int i) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        return getChannelService().LIZ(getProxyClient(), (C1100400edH) this.LIZ.getValue(), pigeonBizType, i, true);
    }
}
