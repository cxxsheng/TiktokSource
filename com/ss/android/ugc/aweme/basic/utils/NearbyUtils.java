package com.ss.android.ugc.aweme.basic.utils;

import X.C01V9;
import X.C1006140cBF;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService;
import com.ss.android.ugc.aweme.pad_impl.business.social.PadBusinessSocialServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(216));

    public static final boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static String LIZ() {
        IPadBusinessSocialService iPadBusinessSocialServiceLIZJ;
        if (SimpleLocationHelper.Companion.isLocationEnabled() && !C01V9.LIZ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessSocialService.class, false);
            if (serviceFromMap != null) {
                iPadBusinessSocialServiceLIZJ = (IPadBusinessSocialService) serviceFromMap;
            } else {
                iPadBusinessSocialServiceLIZJ = PadBusinessSocialServiceImpl.LIZJ();
            }
            String strLJIILJJIL = C1006140cBF.LJIILJJIL();
            Intrinsics.checkNotNullExpressionValue(strLJIILJJIL, "getSelectCityName(...)");
            String strLIZIZ = iPadBusinessSocialServiceLIZJ.LIZIZ(strLJIILJJIL);
            if (strLIZIZ == null) {
                NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
                if (cityBeanLIZ != null && !TextUtils.isEmpty(cityBeanLIZ.nearbyTabName)) {
                    return cityBeanLIZ.nearbyTabName;
                }
                return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            }
            return strLIZIZ;
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
    }
}
