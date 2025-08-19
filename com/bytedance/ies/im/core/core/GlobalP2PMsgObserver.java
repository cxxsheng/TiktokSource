package com.bytedance.ies.im.core.core;

import X.InterfaceC20431014qH;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageType;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

/* loaded from: classes37.dex */
public final class GlobalP2PMsgObserver implements InterfaceC20431014qH {
    public static final GlobalP2PMsgObserver a = new GlobalP2PMsgObserver();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(41));

    @Override // com.bytedance.im.core.model.IP2PMessageObserver
    public final int supportP2PMsgType() {
        return MessageType.MESSAGE_TYPE_ANY.getValue();
    }

    @Override // com.bytedance.im.core.model.IP2PMessageObserver
    public final void onGetP2PMessage(int i, int i2, Message message) {
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            ((IP2PMessageObserver) it.next()).onGetP2PMessage(i, i2, message);
        }
    }
}
