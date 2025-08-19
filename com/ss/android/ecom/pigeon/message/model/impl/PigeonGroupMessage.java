package com.ss.android.ecom.pigeon.message.model.impl;

import X.C1100350edC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.AbsMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonGroupMessage extends AbsMessage {
    public static final /* synthetic */ int LJFF = 0;
    public final Lazy LJ;

    public final String getBizRole() {
        return getOriginalExtValue("biz_role");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getPigeonBizType() {
        return getOriginalExtValue("PIGEON_BIZ_TYPE");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getShopId() {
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
        sb.append("PigeonGroupMessage() parent=");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void setBizRole(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("biz_role", value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setPigeonBizType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("PIGEON_BIZ_TYPE", value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonGroupMessage(IMProxyClient proxyClient, IMProxyMessage message) {
        super(proxyClient, message);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 114));
    }
}
