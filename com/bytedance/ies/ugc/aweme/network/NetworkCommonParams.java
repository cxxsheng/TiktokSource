package com.bytedance.ies.ugc.aweme.network;

import com.bytedance.bdinstall.Level;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class NetworkCommonParams {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Default implements INetworkCommonParams {
        @Override // com.bytedance.ies.ugc.aweme.network.NetworkCommonParams.INetworkCommonParams
        public final String LIZ(String url, boolean z, Level level, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(level, "level");
            return url;
        }

        @Override // com.bytedance.ies.ugc.aweme.network.NetworkCommonParams.INetworkCommonParams
        public final void LIZIZ(Map<String, String> receiver, String path, String domain, boolean z, Level level, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(level, "level");
        }
    }

    public interface INetworkCommonParams {
        String LIZ(String str, boolean z, Level level, Map<String, String> map);

        void LIZIZ(Map<String, String> map, String str, String str2, boolean z, Level level, Map<String, String> map2);
    }

    static {
        new NetworkCommonParams();
    }

    @JvmStatic
    public static final void LIZ(String path, String domain, Map receiver, boolean z) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(domain, "domain");
        loadTo$default(receiver, path, domain, z, null, null, 48, null);
    }

    public static String LIZIZ(String url, boolean z, int i) {
        Level level;
        INetworkCommonParams iNetworkCommonParamsLIZJ;
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            level = Level.L0;
        } else {
            level = null;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(level, "level");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkCommonParams.class, false);
        if (serviceFromMap != null) {
            iNetworkCommonParamsLIZJ = (INetworkCommonParams) serviceFromMap;
        } else {
            iNetworkCommonParamsLIZJ = AwemeNetworkCommonParams.LIZJ();
        }
        return iNetworkCommonParamsLIZJ.LIZ(url, z, level, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void loadTo$default(Map receiver, String path, String domain, boolean z, Level level, Map map, int i, Object obj) {
        INetworkCommonParams iNetworkCommonParamsLIZJ;
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            level = Level.L0;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(level, "level");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkCommonParams.class, false);
        if (serviceFromMap != null) {
            iNetworkCommonParamsLIZJ = (INetworkCommonParams) serviceFromMap;
        } else {
            iNetworkCommonParamsLIZJ = AwemeNetworkCommonParams.LIZJ();
        }
        iNetworkCommonParamsLIZJ.LIZIZ(receiver, path, domain, z, level, map);
    }
}
