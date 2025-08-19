package com.ss.android.ugc.aweme.goldbooster.api;

import X.C0IJR;
import X.C1126810fJs;
import X.C1139710feg;
import X.C455170HmK;
import X.C824140WEn;
import X.InterfaceC518780KGb;
import Y.AConsumerS112S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import io.reactivex.Observable;
import java.net.URI;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class RedPackRequest {
    public static String LIZ;
    public static final HashMap<String, String> LIZIZ = new HashMap<>();

    public static Observable LIZ(String str, String enterFrom) {
        String strRelease;
        String path;
        String strLIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LIZ = str;
        if (str != null && str.length() != 0) {
            URI uriCreate = URI.create(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(uriCreate.getHost());
            strRelease = StringBuilderCache.release(sb);
            path = uriCreate.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        } else {
            strRelease = "https://ic.snssdk.com/";
            path = "/luckycat/aweme/v1/task/done/redpack";
        }
        String strAddCommonParams = AppLog.addCommonParams(LIZ, true);
        if (strAddCommonParams != null && !StringsKt__StringsKt.contains$default((CharSequence) strAddCommonParams, (CharSequence) "p_switch", false, 2, (Object) null)) {
            HashMap<String, String> map = LIZIZ;
            String str2 = ProfileManager.VERSION;
            map.put("p_switch", ProfileManager.VERSION);
            if (C455170HmK.LIZ == null) {
                C455170HmK.LIZ();
            }
            map.put("rom", C455170HmK.LIZ);
            if (C455170HmK.LIZIZ == null) {
                C455170HmK.LIZ();
            }
            map.put("rom_version", C455170HmK.LIZIZ);
            map.put("launch_method", GoldBoosterDowngradeImpl.LIZ().getLaunchMethod());
            if (!C0IJR.LIZIZ("com.eg.android.AlipayGphone")) {
                str2 = "0";
            }
            map.put("has_alipay", str2);
            InterfaceC518780KGb.LIZ.getClass();
            InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
            if (interfaceC518780KGbLIZ != null && (strLIZ = ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZ("client_local_cache")) != null && strLIZ.length() != 0) {
                map.put("client_local_cache", strLIZ);
            }
        }
        HashMap<String, String> map2 = LIZIZ;
        map2.put("enter_origin", enterFrom);
        Observable<C1139710feg<C824140WEn>> observableDoOnNext = ((IRedPackRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strRelease).build().create(IRedPackRequest.class)).getRedPack(path, map2).doOnNext(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(375), 54));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
