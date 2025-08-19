package com.ss.android.ecom.pigeon.conv;

import X.C1100400edH;
import X.C1100420edJ;
import X.InterfaceC1099990ecc;
import X.InterfaceC1100940ee9;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonChannelService {
    public final IMProxyClient LIZ;
    public final C1100420edJ LIZIZ;
    public final PigeonOptions LIZJ;
    public final Function0<PigeonSessionInfo> LIZLLL;
    public final Function0<InterfaceC1100940ee9> LJ;
    public final Map<Pair<Integer, String>, AbsPigeonChannel<?, ?>> LJFF;
    public volatile boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public PigeonChannelService(IMProxyClient proxyClient, C1100420edJ paasInternalContext, PigeonOptions pigeonOptions, Function0<PigeonSessionInfo> sessionInfoGetter, Function0<? extends InterfaceC1100940ee9> overallConvStoreGetter) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(paasInternalContext, "paasInternalContext");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        Intrinsics.checkNotNullParameter(overallConvStoreGetter, "overallConvStoreGetter");
        this.LIZ = proxyClient;
        this.LIZIZ = paasInternalContext;
        this.LIZJ = pigeonOptions;
        this.LIZLLL = sessionInfoGetter;
        this.LJ = overallConvStoreGetter;
        this.LJFF = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 104));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(224));
    }

    public final synchronized PigeonChannelBC LIZ(IMProxyClient proxyClient, C1100400edH factory, String pigeonBizType, int i, boolean z) {
        InterfaceC1099990ecc interfaceC1099990ecc;
        int i2;
        PigeonChannelBC pigeonChannelBC;
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Pair<Integer, String> pair = new Pair<>(Integer.valueOf(i), pigeonBizType);
        Object obj = ((LinkedHashMap) this.LJFF).get(pair);
        if ((obj instanceof PigeonChannelBC) && (pigeonChannelBC = (PigeonChannelBC) obj) != null) {
            return pigeonChannelBC;
        }
        PigeonOptions pigeonOptions = this.LIZJ;
        C1100420edJ c1100420edJ = this.LIZIZ;
        Function0<PigeonSessionInfo> function0 = this.LIZLLL;
        if (z) {
            interfaceC1099990ecc = (InterfaceC1099990ecc) this.LJII.getValue();
        } else {
            interfaceC1099990ecc = (InterfaceC1099990ecc) this.LJIIIIZZ.getValue();
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        PigeonChannelBC pigeonChannelBC2 = new PigeonChannelBC(proxyClient, pigeonOptions, c1100420edJ, function0, factory, pigeonBizType, i, interfaceC1099990ecc, i2, this.LJ.invoke());
        this.LJFF.put(pair, pigeonChannelBC2);
        pigeonChannelBC2.onInit();
        synchronized (this) {
            if (this.LJI) {
                pigeonChannelBC2.onStart();
            }
        }
        return pigeonChannelBC2;
    }
}
