package com.bytedance.ies.ugc.aweme.novelapi;

import X.C21292118Ea;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.novelapi.flavorpaas_adapt.INovelFlavorService;
import com.bytedance.ies.ugc.aweme.novelapi.flavorpaas_adapt.NovelDefaultFlavorService;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class NovelPluginUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(73));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(74));

    public static void LIZJ() {
        LIZ(AFLambdaS403S0000000_44.get$arr$(12), AFLambdaS415S0000000_2.get$arr$(14), null, "mine_collection", "", "");
    }

    public static void LIZ(Function1 callback, Function2 onLoadFinish, Context context, String str, String url, String str2) {
        INovelFlavorService iNovelFlavorServiceLIZIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onLoadFinish, "onLoadFinish");
        Intrinsics.checkNotNullParameter(url, "url");
        if (str == null) {
            str = "";
        }
        C21292118Ea c21292118Ea = new C21292118Ea(str, SystemClock.elapsedRealtime());
        JSONObject jSONObject = new JSONObject();
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            jSONObject.put("is_loaded", iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.novel"));
            jSONObject.put("is_install", iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.novel"));
            jSONObject.put("is_launch", false);
        }
        c21292118Ea.LJI = jSONObject;
        c21292118Ea.LJFF = str2;
        c21292118Ea.LIZJ = url;
        Lazy<String> lazy = NovelDefaultFlavorService.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelFlavorService.class, false);
        if (serviceFromMap != null) {
            iNovelFlavorServiceLIZIZ = (INovelFlavorService) serviceFromMap;
        } else {
            iNovelFlavorServiceLIZIZ = NovelDefaultFlavorService.LIZIZ();
        }
        if (iNovelFlavorServiceLIZIZ != null) {
            iNovelFlavorServiceLIZIZ.LIZ(callback, onLoadFinish, context, url, c21292118Ea);
        }
    }
}
