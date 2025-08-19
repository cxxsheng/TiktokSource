package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C0MYI;
import X.C579690Mhg;
import X.InterfaceC1702310uI6;
import X.InterfaceC1703340uJl;
import X.InterfaceC2170808Vr;
import X.InterfaceC2170908Vs;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReadSendStatusManager extends BaseReadSendStatusService {

    public static final class LazyBlock<T> {
        public final Function0<T> LIZ;
        public final Lazy LIZIZ;

        public final T LIZ() {
            return (T) this.LIZIZ.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LazyBlock(Function0<? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.LIZ = block;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 505));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadSendStatusManager(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
    }

    @Override // X.InterfaceC1702120uHn
    public final void LIZ(BasicViewHolder<?> vh, Message msg) {
        C0MYI c0myi;
        InterfaceC1703340uJl interfaceC1703340uJl;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LazyBlock lazyBlock = (LazyBlock) ((LinkedHashMap) this.LIZLLL).get(vh);
        if (lazyBlock != null && (c0myi = (C0MYI) lazyBlock.LIZ()) != null) {
            c0myi.detach();
            if (msg.getMsgStatus() == 2 || msg.getMsgStatus() == 5) {
                LazyBlock<InterfaceC2170908Vs> lazyBlockRemove = this.LIZJ.remove(msg.getUuid());
                InterfaceC2170908Vs interfaceC2170908VsLIZ = null;
                if (lazyBlockRemove != null) {
                    interfaceC2170908VsLIZ = lazyBlockRemove.LIZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unBindMessage ");
                sb.append(msg.getMsgId());
                sb.append(' ');
                sb.append(interfaceC2170908VsLIZ);
                IMLog.LIZ(StringBuilderCache.release(sb));
                if ((interfaceC2170908VsLIZ instanceof InterfaceC1703340uJl) && (interfaceC1703340uJl = (InterfaceC1703340uJl) interfaceC2170908VsLIZ) != null) {
                    C579690Mhg.LIZ(this.LIZ).Zk1(interfaceC1703340uJl);
                }
            }
        }
    }

    @Override // X.InterfaceC1702120uHn
    public final InterfaceC2170808Vr LIZIZ(BasicViewHolder<?> vh, Message message, InterfaceC1702310uI6 provider) {
        C0MYI c0myi;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (message.isSelf() && !message.isRecalled() && !message.isDeleted()) {
            LazyBlock lazyBlock = (LazyBlock) ((LinkedHashMap) this.LIZLLL).get(vh);
            if (lazyBlock == null || (c0myi = (C0MYI) lazyBlock.LIZ()) == null) {
                return null;
            }
            LazyBlock<InterfaceC2170908Vs> lazyBlockLIZLLL = LIZLLL(message, provider);
            InterfaceC2170908Vs interfaceC2170908VsLIZ = lazyBlockLIZLLL.LIZ();
            if (interfaceC2170908VsLIZ != null) {
                interfaceC2170908VsLIZ.LJIILJJIL(this.LIZ, message);
            }
            InterfaceC2170908Vs interfaceC2170908VsLIZ2 = lazyBlockLIZLLL.LIZ();
            if (interfaceC2170908VsLIZ2 == null) {
                return null;
            }
            c0myi.LIZ(message, interfaceC2170908VsLIZ2);
            return interfaceC2170908VsLIZ2;
        }
        this.LIZJ.remove(message.getUuid());
        LIZ(vh, message);
        return null;
    }
}
