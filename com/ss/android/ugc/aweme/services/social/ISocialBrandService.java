package com.ss.android.ugc.aweme.services.social;

import java.util.Map;

/* loaded from: classes5.dex */
public interface ISocialBrandService {
    String replaceBrand(int i, Map<String, String> map);

    String replaceBrand(String str, Map<String, String> map);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String replaceBrand$default(ISocialBrandService iSocialBrandService, String str, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                return iSocialBrandService.replaceBrand(str, (Map<String, String>) map);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceBrand");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String replaceBrand$default(ISocialBrandService iSocialBrandService, int i, Map map, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    map = null;
                }
                return iSocialBrandService.replaceBrand(i, (Map<String, String>) map);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceBrand");
        }
    }
}
