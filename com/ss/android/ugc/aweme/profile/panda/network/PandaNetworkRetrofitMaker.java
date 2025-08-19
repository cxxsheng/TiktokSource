package com.ss.android.ugc.aweme.profile.panda.network;

import X.C017H;
import X.C10RI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PandaNetworkRetrofitMaker {
    public static final Class<IPandaNetUrl> LIZ = IPandaNetUrl.class;
    public static final IPandaNetUrl LIZIZ;

    static {
        IPandaNetUrl iPandaNetUrl;
        if (C017H.LIZ().getRequestUrlEnabled()) {
            try {
                iPandaNetUrl = (IPandaNetUrl) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new Interceptor() { // from class: com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker$pandaNetApi$1
                    @Override // com.bytedance.retrofit2.intercept.Interceptor
                    public final SsResponse intercept(Interceptor.Chain chain) {
                        Request request = chain.request();
                        String url = request.getUrl();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request url is ");
                        sb.append(url);
                        PandaLog.LIZLLL("PandaNetwork", StringBuilderCache.release(sb));
                        return chain.proceed(request);
                    }
                }).build().create(IPandaNetUrl.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.n.PandaNetworkRetrofitMaker", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                C10RI.LIZIZ(e);
                iPandaNetUrl = (IPandaNetUrl) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(LIZ);
            }
            Intrinsics.checkNotNull(iPandaNetUrl);
        } else {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IPandaNetUrl.class);
            Intrinsics.checkNotNull(objCreate);
            iPandaNetUrl = (IPandaNetUrl) objCreate;
        }
        LIZIZ = iPandaNetUrl;
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C017H.LIZ().getOthersLogEnabled()) {
            PandaLog.LIZLLL("PandaNetwork", msg);
        }
    }
}
