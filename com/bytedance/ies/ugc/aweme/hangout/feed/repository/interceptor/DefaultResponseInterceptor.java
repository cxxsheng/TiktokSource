package com.bytedance.ies.ugc.aweme.hangout.feed.repository.interceptor;

import X.C1972707hK;
import X.C2227308hI;
import X.C422220GaH;
import X.C422290GaO;
import X.C431300Gov;
import X.C996940bwP;
import X.InterfaceC422200GaF;
import X.InterfaceC431290Gou;
import com.bytedance.ies.fluent2.net.FluentDataInterceptChain;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultResponseInterceptor<Response> implements InterfaceC431290Gou<Aweme, Response> {
    public final FeedScene.ID LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Set<String> LIZLLL;
    public final Function1<Aweme, Boolean> LJ;

    @Override // X.InterfaceC431320Gox
    public final List LIZ(FluentDataInterceptChain fluentDataInterceptChain) {
        return C422220GaH.LIZ(this, fluentDataInterceptChain);
    }

    @Override // X.InterfaceC431290Gou
    public final List LIZIZ(C431300Gov chain) {
        LogPbBean logPb;
        InterfaceC422200GaF interfaceC422200GaF;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (RequestType.REFRESH == chain.LIZIZ()) {
            this.LIZLLL.clear();
        }
        Object objResponse = chain.response();
        String imprId = null;
        if (objResponse == null) {
            return chain.LIZ(null);
        }
        if ((objResponse instanceof InterfaceC422200GaF) && (interfaceC422200GaF = (InterfaceC422200GaF) objResponse) != null) {
            logPb = interfaceC422200GaF.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            }
        } else {
            logPb = null;
        }
        ArrayList arrayList = new ArrayList();
        List listLIZJ = chain.LIZJ();
        if (listLIZJ != null) {
            int i = 0;
            for (Object obj : listLIZJ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (this.LJ.invoke(aweme).booleanValue()) {
                    if (HangoutUtilsKt.LJI(aweme)) {
                        arrayList.add(aweme);
                    } else {
                        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                        if (awemeLLIIIZ != null) {
                            if (StringUtilsKt.isNonNullOrEmpty(imprId) && StringUtilsKt.isNonNullOrEmpty(awemeLLIIIZ.getAid())) {
                                awemeLLIIIZ.setRequestId(imprId);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(awemeLLIIIZ.getAid());
                                sb.append(this.LIZIZ);
                                RequestIdService.LJ().LIZJ(i, StringBuilderCache.release(sb), imprId);
                            }
                            arrayList.add(awemeLLIIIZ);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C996940bwP.LIZIZ(awemeLLIIIZ).LIZ));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.LIZJ);
                            sb2.append("_feed_preload");
                            lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb2));
                            lightenImageRequestBuilderLoad.loadBitmap(new C422290GaO());
                        }
                    }
                }
                i = i2;
            }
        }
        C1972707hK.LIZ.LJII(logPb, imprId);
        return chain.LIZ(arrayList);
    }

    public DefaultResponseInterceptor(FeedScene.ID id, int i, String eventType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = eventType;
        this.LIZLLL = new LinkedHashSet();
        this.LJ = new ALambdaS893S0100000_9((DefaultResponseInterceptor) this, 24);
    }
}
