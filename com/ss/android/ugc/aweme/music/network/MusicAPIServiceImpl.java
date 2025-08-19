package com.ss.android.ugc.aweme.music.network;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.dependencies.external.INetworkService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MusicAPIServiceImpl implements INetworkService {
    public static volatile MusicAPIServiceImpl LIZ;

    public static MusicAPIServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MusicAPIServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicAPIServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static INetworkService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkService.class, false);
        if (serviceFromMap != null) {
            return (INetworkService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.external.INetworkService
    public final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(clazz);
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.external.INetworkService
    public final Object LIZIZ(Class api, List interceptors) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        return RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").needCommonParams(true).addInterceptors(interceptors).build().create(api);
    }
}
