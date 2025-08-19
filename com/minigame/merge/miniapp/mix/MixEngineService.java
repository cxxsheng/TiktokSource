package com.minigame.merge.miniapp.mix;

import X.C0IZU;
import X.C482950Iq2;
import X.C484670Iso;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MixEngineService extends ContextService<C484670Iso> {
    public static final C0IZU Companion = new Object() { // from class: X.0IZU
    };
    public final C484670Iso a;

    public final C484670Iso getContext() {
        return this.a;
    }

    public final Chain<Event> checkBaseLibVersion() {
        MetaInfo metaInfo = this.a.e.getMetaInfo();
        if (metaInfo == null) {
            return Chain.Companion.simple(null);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS587S0200000_11(metaInfo, this, 196));
    }

    public final boolean checkInvalidLibVersion() throws NumberFormatException {
        boolean z;
        String strLIZJ = C482950Iq2.LIZJ(this.a);
        if (strLIZJ.compareTo("3.77.0.0") < 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInvalidLibVersion: curLibVersion=");
        sb.append(strLIZJ);
        sb.append(" isInValid=");
        sb.append(z);
        BdpLogger.i("MixEngineService", StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixEngineService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
