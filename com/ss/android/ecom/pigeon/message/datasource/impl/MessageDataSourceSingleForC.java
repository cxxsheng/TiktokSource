package com.ss.android.ecom.pigeon.message.datasource.impl;

import X.AbstractC1100010ece;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.datasource.MessageDataSourceConfig;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class MessageDataSourceSingleForC<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbstractC1100010ece<CONV_TYPE, MSG_TYPE> {
    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void release() {
        super.release();
        this.LJIIL.LIZIZ.LJ(this);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List<MSG_TYPE> LJIIJ(List<? extends IMProxyMessage> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<MSG_TYPE> listLJIIJ = super.LJIIJ(list);
        LJIIZILJ(listLJIIJ);
        return listLJIIJ;
    }

    public final void LJIIZILJ(List<? extends IMessageBCModel> list) {
        List listTake = CollectionsKt___CollectionsKt.take(list, 10);
        if (listTake.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MessageDataSourceSingleForC$checkReadIndex$1(listTake, this, null), 3, null);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void start(MessageDataSourceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZLLL().setUpMsgReadStatus(false);
        super.start(config);
        LIZLLL().setUpMsgReadStatus(false);
        this.LJIIL.LIZIZ.LIZIZ(this);
        CONV_TYPE currentConversation = getCurrentConversation();
        if (currentConversation != null) {
            currentConversation.queryReadIndex(true);
        }
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List LJIIIIZZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<? extends IMessageBCModel> listLJIIIIZZ = super.LJIIIIZZ(i, list);
        LJIIZILJ(listLJIIIIZZ);
        return listLJIIIIZZ;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List<MSG_TYPE> LJIIIZ(List<? extends IMProxyMessage> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<MSG_TYPE> listLJIIIZ = super.LJIIIZ(list, z);
        LJIIZILJ(listLJIIIZ);
        return listLJIIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceSingleForC(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelMsg, IMProxyClient proxyClient, IMProxyConversation imProxyConversation) {
        super(pigeonChannelMsg, proxyClient, imProxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannelMsg, "pigeonChannelMsg");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
    }
}
