package com.ss.ugc.live.sdk.platform.independent;

import X.C19867612hb;
import X.C1DGR;
import X.C1DGX;
import X.C1DH2;
import X.C1DH4;
import X.C1DI3;
import X.InterfaceC19868012hf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.utils.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public final class PlatformIndependentMessageConfig$networkConfig$1 implements C1DI3 {
    public final /* synthetic */ C1DGX LIZ;

    @Override // X.C1DI3
    public final int LIZJ() {
        return 15;
    }

    @Override // X.C1DI3
    public final boolean LJI() {
        return true;
    }

    @Override // X.C1DI3
    public final void LJII() {
    }

    @Override // X.C1DI3
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // X.C1DI3
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.C1DI3
    public final InterfaceC19868012hf LIZ() {
        return new C19867612hb();
    }

    @Override // X.C1DI3
    public final IWSClient LIZLLL() {
        return this.LIZ.LJI;
    }

    @Override // X.C1DI3
    public final C1DGR LJFF() {
        return this.LIZ.LIZJ;
    }

    @Override // X.C1DI3
    public final C1DH4 LJIIJ() {
        return new C1DH2(new ALambdaS932S0100000_48(this, 509));
    }

    @Override // X.C1DI3
    public final String LJ() {
        String str = this.LIZ.LJIILLIIL;
        if (str != null && str.length() != 0) {
            String str2 = this.LIZ.LJIILLIIL;
            str2.toString();
            return str2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wss://");
        MessagePlatform.LJIIJ.getClass();
        MessagePlatform.LIZLLL().LJIILLIIL();
        sb.append("webcast100-ws-c.amemv.com");
        sb.append("/webcast/im/push/");
        sb.append(this.LIZ.LJIILIIL);
        sb.append('/');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1DI3
    public final String getBaseUrl() {
        String str = this.LIZ.LJIILL;
        if (str != null && str.length() != 0) {
            String str2 = this.LIZ.LJIILL;
            str2.toString();
            return str2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        MessagePlatform.LJIIJ.getClass();
        MessagePlatform.LIZLLL().LJFF();
        sb.append("webcast.amemv.com");
        sb.append("/webcast/im/fetch/");
        sb.append(this.LIZ.LJIILIIL);
        sb.append('/');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1DI3
    public final Map<String, String> LIZIZ() {
        String strValueOf;
        C1DGX c1dgx = this.LIZ;
        c1dgx.getClass();
        HashMap map = new HashMap();
        MessagePlatform.LJIIJ.getClass();
        Iterator it = ((CopyOnWriteArrayList) MessagePlatform.LJFF).iterator();
        while (it.hasNext()) {
            Map map2 = (Map) ((Supplier) it.next()).get();
            if (map2 != null && (true ^ map2.isEmpty())) {
                map.putAll(map2);
            }
        }
        map.put("room_id", String.valueOf(c1dgx.LJIILJJIL));
        map.put("rid", String.valueOf(c1dgx.LJIILJJIL));
        MessagePlatform.LJIIJ.getClass();
        map.put("aid", String.valueOf(MessagePlatform.LIZLLL().LIZ()));
        String str = c1dgx.LJIIZILJ;
        if (str != null && str.length() != 0) {
            strValueOf = String.valueOf(c1dgx.LJIIZILJ);
        } else {
            strValueOf = String.valueOf(MessagePlatform.LIZLLL().LIZLLL());
        }
        map.put("user_id", strValueOf);
        map.put("identity", c1dgx.LIZ);
        MessagePlatform.LIZLLL().LJII();
        map.put("live_id", String.valueOf(1));
        map.putAll(c1dgx.LIZIZ);
        return map;
    }

    public PlatformIndependentMessageConfig$networkConfig$1(C1DGX c1dgx) {
        this.LIZ = c1dgx;
    }
}
