package com.ss.android.ecom.pigeon.conv.channel.impl;

import X.C1100380edF;
import X.C1100420edJ;
import X.InterfaceC1100940ee9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonGroupConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.impl.PigeonGroupMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonChannelGroup extends AbsPigeonChannel<PigeonGroupConversation, PigeonGroupMessage> {
    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    public final boolean isConvTypeValid(int i) {
        return i == 2;
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel
    public IConvDataSource<PigeonGroupConversation> createDataSource() {
        return new C1100380edF(this);
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    public final boolean isForCMode() {
        getPigeonOptions().LIZIZ();
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonChannelGroup(pigeonBizType=");
        sb.append(getPigeonBizType());
        sb.append(", inboxType=");
        sb.append(getInboxType());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    public final IConversationModel mapConversation(IMProxyConversation imProxyConversation) {
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
        return new PigeonGroupConversation(this, getProxyClient(), imProxyConversation);
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    public final IMessageModel mapMessage(IMProxyMessage imProxyMessage) {
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        return new PigeonGroupMessage(getProxyClient(), imProxyMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonChannelGroup(IMProxyClient proxyClient, PigeonOptions pigeonOptions, C1100420edJ paasInternalContext, Function0<PigeonSessionInfo> sessionInfoGetter, String pigeonBizType, int i, InterfaceC1100940ee9 overallConvStore) {
        super(proxyClient, pigeonOptions, paasInternalContext, sessionInfoGetter, pigeonBizType, i, overallConvStore);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(paasInternalContext, "paasInternalContext");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(overallConvStore, "overallConvStore");
    }
}
