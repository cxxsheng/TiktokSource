package com.ss.android.ecom.pigeon.message.model.impl;

import X.AbstractC1100140ecr;
import X.C1100350edC;
import X.C1100360edD;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonMessageBCConvImpl extends AbstractC1100140ecr {
    public static final /* synthetic */ int LJFF = 0;
    public final Lazy LJ;

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageBCModel
    public final String getTalkId() {
        return String.valueOf(this.LIZIZ.getSubConversationShortId());
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getPigeonBizType() {
        String str;
        C1100350edC c1100350edCLIZ = C1100360edD.LIZ(getBizConversationId(), "");
        if (c1100350edCLIZ == null || (str = c1100350edCLIZ.LIZLLL) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getShopId() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LJ.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMessageBCConvImpl() parent=");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void setPigeonBizType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("PIGEON_BIZ_TYPE", value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonMessageBCConvImpl(IMProxyClient proxyClient, IMProxyMessage message) {
        super(proxyClient, message);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 115));
    }
}
