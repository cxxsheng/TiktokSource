package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C0MT0;
import X.C0MYI;
import X.C2171008Vt;
import X.InterfaceC1702120uHn;
import X.InterfaceC1702310uI6;
import X.InterfaceC2170908Vs;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BaseReadSendStatusService implements InterfaceC1702120uHn {
    public final FragmentActivity LIZ;
    public final C2171008Vt LIZIZ;
    public final Map<String, ReadSendStatusManager.LazyBlock<InterfaceC2170908Vs>> LIZJ;
    public final Map<BasicViewHolder<?>, ReadSendStatusManager.LazyBlock<C0MYI>> LIZLLL;

    public BaseReadSendStatusService(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZ = fragmentActivity;
        this.LIZIZ = new C2171008Vt();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
    }

    @Override // X.InterfaceC1702120uHn
    public final void LIZJ(BasicViewHolder<?> vh, C0MT0 provider) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Map<BasicViewHolder<?>, ReadSendStatusManager.LazyBlock<C0MYI>> map = this.LIZLLL;
        ReadSendStatusManager.LazyBlock lazyBlock = new ReadSendStatusManager.LazyBlock(new ALambdaS308S0300000_34(provider, (C0MT0) vh, (BasicViewHolder<?>) this, (BaseReadSendStatusService) 6));
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(vh) == null) {
            linkedHashMap.put(vh, lazyBlock);
        }
    }

    public final ReadSendStatusManager.LazyBlock<InterfaceC2170908Vs> LIZLLL(Message message, InterfaceC1702310uI6 provider) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Map<String, ReadSendStatusManager.LazyBlock<InterfaceC2170908Vs>> map = this.LIZJ;
        String uuid = message.getUuid();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object lazyBlock = linkedHashMap.get(uuid);
        if (lazyBlock == null) {
            lazyBlock = new ReadSendStatusManager.LazyBlock(new ALambdaS308S0300000_34(provider, message, this, 5));
            linkedHashMap.put(uuid, lazyBlock);
        }
        return (ReadSendStatusManager.LazyBlock) lazyBlock;
    }
}
