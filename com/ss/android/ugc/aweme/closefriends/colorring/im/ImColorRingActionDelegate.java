package com.ss.android.ugc.aweme.closefriends.colorring.im;

import X.C1406140maP;
import X.C1853130yDM;
import X.C1853180yDR;
import X.InterfaceC1853100yDJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.ALambdaS17S0401000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImColorRingActionDelegate {
    public final InterfaceC1853100yDJ LIZ;
    public final C1406140maP LIZIZ;

    public ImColorRingActionDelegate(InterfaceC1853100yDJ interfaceC1853100yDJ, C1406140maP mobData) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        this.LIZ = interfaceC1853100yDJ;
        this.LIZIZ = mobData;
    }

    public final void LIZ(ColorRingView colorRingView, C1853130yDM c1853130yDM, int i) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind call, colorRingInfo = ");
        sb.append(c1853130yDM);
        socialLog.LIZLLL("ImColorRingActionDelegate", StringBuilderCache.release(sb));
        InterfaceC1853100yDJ interfaceC1853100yDJ = this.LIZ;
        if (interfaceC1853100yDJ == null || colorRingView == null) {
            return;
        }
        if (c1853130yDM == null) {
            interfaceC1853100yDJ.LIZIZ(new C1853180yDR(false, ""), null);
        } else {
            IMProxy.get().getContactService().LJJJJZI(c1853130yDM.LIZ, "", "ImColorRingActionDelegate-QueryUser", false, new ALambdaS17S0401000_36(interfaceC1853100yDJ, c1853130yDM, colorRingView, this, i, 0));
        }
    }
}
