package com.ss.android.ugc.core.fastloader.inject;

import X.C2335971GPg;
import X.C2336001GPj;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.core.fastloader.cache.CacheDataWrap;

/* loaded from: classes48.dex */
public interface IInjectService {
    public static final Companion Companion = Companion.LIZ;

    C2336001GPj LIZ(Call<?> call);

    SsResponse<?> LIZIZ(Interceptor.Chain chain);

    C2336001GPj LIZJ(Call<?> call);

    CacheDataWrap LIZLLL(Call<?> call);

    CacheDataWrap fetchInjectedData(String str, C2335971GPg c2335971GPg);

    void putInjectData(String str, C2335971GPg c2335971GPg, Object obj);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final IInjectService getInjectService() {
            return InjectServiceImpl.LIZLLL;
        }
    }
}
