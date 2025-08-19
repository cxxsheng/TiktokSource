package com.ss.android.ugc.aweme.account.loginguide.utils;

import X.C0VW1;
import X.C0VWE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginGuideKevaModelManager {
    public static final Map<String, Function1<C0VWE, Unit>> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("others_homepage", AFLambdaS377S0000000_19.get$arr$(253)), TuplesKt.to("mine_tab", AFLambdaS377S0000000_19.get$arr$(254)), TuplesKt.to("coldstart_login_guide", AFLambdaS377S0000000_19.get$arr$(255)), TuplesKt.to("find_friend", AFLambdaS377S0000000_19.get$arr$(256)), TuplesKt.to("stay", AFLambdaS377S0000000_19.get$arr$(257)), TuplesKt.to("normal_logout_detain", AFLambdaS377S0000000_19.get$arr$(258)), TuplesKt.to("force_login_guide", AFLambdaS377S0000000_19.get$arr$(259)));
    public static final HashMap<String, C0VWE> LIZIZ = new HashMap<>();

    public static String LIZJ(String str) {
        if (Intrinsics.areEqual(str, "common_logout")) {
            return "detain";
        }
        if (!Intrinsics.areEqual(str, "common_login")) {
            return str;
        }
        return "guide";
    }

    public static C0VWE LIZ(String loginMethod, String scene) {
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(loginMethod);
        sb.append('_');
        sb.append(scene);
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, C0VWE> map = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(loginMethod);
        sb2.append('_');
        sb2.append(scene);
        String str = "normal_logout_detain";
        if (map.containsKey(StringBuilderCache.release(sb2))) {
            C0VWE c0vwe = map.get(strRelease);
            if (c0vwe == null) {
                if (!Intrinsics.areEqual(loginMethod, "common_logout") || !Intrinsics.areEqual(scene, "stay")) {
                    str = scene;
                }
                c0vwe = new C0VWE(LIZIZ(str, LIZJ(loginMethod)), LIZJ(loginMethod));
                Function1<C0VWE, Unit> function1 = LIZ.get(scene);
                if (function1 != null) {
                    function1.invoke(c0vwe);
                }
            }
            return c0vwe;
        }
        String strLIZJ = LIZJ(loginMethod);
        if (!Intrinsics.areEqual(loginMethod, "common_logout") || !Intrinsics.areEqual(scene, "stay")) {
            str = scene;
        }
        C0VWE c0vwe2 = new C0VWE(LIZIZ(str, strLIZJ), strLIZJ);
        Function1<C0VWE, Unit> function12 = LIZ.get(scene);
        if (function12 != null) {
            function12.invoke(c0vwe2);
        }
        map.put(strRelease, c0vwe2);
        return c0vwe2;
    }

    public static String LIZIZ(String scene, String type) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type, "detain")) {
            if (Intrinsics.areEqual(type, "guide")) {
                int iHashCode = scene.hashCode();
                if (iHashCode != -1524008110) {
                    if (iHashCode != -191589317) {
                        if (iHashCode == 3321751 && scene.equals("like")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("force_login_guide_");
                            sb.append(scene);
                            return StringBuilderCache.release(sb);
                        }
                    } else if (scene.equals("feed_btn")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("feed_button");
                        sb2.append("_login_guide");
                        return StringBuilderCache.release(sb2);
                    }
                } else if (scene.equals("force_login_guide")) {
                    AwemeAccountStrategyService.LIZ.getClass();
                    String strOptString = C0VW1.LIZ().LIZ(scene).optString("user_pop_type", "");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strOptString);
                    sb3.append("_force_login_guide");
                    return StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(scene);
                sb4.append("_login_guide");
                return StringBuilderCache.release(sb4);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(type);
            sb5.append('_');
            sb5.append(scene);
            return StringBuilderCache.release(sb5);
        }
        return scene;
    }
}
