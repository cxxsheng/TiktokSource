package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C8202032f;
import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PersonalizationIAAMobInterceptor implements IMobInterceptor {
    public static volatile PersonalizationIAAMobInterceptor LIZ;

    public static PersonalizationIAAMobInterceptor LJ() {
        if (LIZ == null) {
            synchronized (PersonalizationIAAMobInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new PersonalizationIAAMobInterceptor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final void LIZJ(InterfaceC1697150u9m currentContext, String currentKey) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZLLL(InterfaceC1697150u9m interfaceC1697150u9m, String str, String str2, Object obj) {
        C8202032f.LIZ(interfaceC1697150u9m, str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        if (obj instanceof Aweme) {
            String params = currentContext.getParams("__temp_from_playlet_id");
            if (StringExtKt.isNotNullOrEmpty(params) && !Intrinsics.areEqual(params, ((Aweme) obj).getSeriesId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        if (obj instanceof Aweme) {
            String params = currentContext.getParams("__temp_from_playlet_id");
            if (!currentContext.LJIILLIIL() && (!StringExtKt.isNotNullOrEmpty(params) || !Intrinsics.areEqual(params, ((Aweme) obj).getSeriesId()))) {
                String strLJIIIZ = currentContext.LJIIIZ("enter_from");
                String str2 = "";
                if (strLJIIIZ == null) {
                    strLJIIIZ = "";
                }
                String strLJIIIZ2 = currentContext.LJIIIZ("previous_page");
                if (strLJIIIZ2 != null) {
                    str2 = strLJIIIZ2;
                }
                Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "homepage_playlet_stream"});
                if (of.contains(strLJIIIZ) || (Intrinsics.areEqual(strLJIIIZ, "playlet") && of.contains(str2))) {
                    String params2 = currentContext.getParams("ce_outer_vv");
                    if (params2 == null) {
                        params2 = String.valueOf(((Aweme) obj).getCeOuterVV());
                    }
                    String params3 = currentContext.getParams("ce_is_out_block");
                    if (params3 == null) {
                        if (((Aweme) obj).isOutBlock()) {
                            params3 = ProfileManager.VERSION;
                        } else {
                            params3 = "0";
                        }
                    }
                    HashMap map = new HashMap();
                    map.put("ce_outer_vv", params2);
                    map.put("ce_is_out_block", params3);
                    return map;
                }
            }
        }
        return null;
    }
}
