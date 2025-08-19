package com.ss.android.ugc.aweme.trade.goods;

import X.C01BF;
import X.C02NN;
import X.C1489230okQ;
import X.C1511860pKv;
import X.C16GN;
import X.C1903340zWL;
import X.C1908580zen;
import X.C2321981Fo1;
import X.C409330Fua;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.trade.goods.img.GoodsDetailImagePreloader;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS24S2300000_31;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class GoodsDetailRouterInterceptor implements IInterceptor {
    public static final /* synthetic */ int b = 0;
    public String a;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "GoodsDetailRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[PHI: r3
      0x0015: PHI (r3v13 java.lang.String) = (r3v0 java.lang.String), (r3v14 java.lang.String) binds: [B:7:0x000d, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[PHI: r3
      0x000f: PHI (r3v14 java.lang.String) = (r3v0 java.lang.String), (r3v15 java.lang.String) binds: [B:7:0x000d, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r17) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.GoodsDetailRouterInterceptor.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String LIZ(java.lang.String r5, java.lang.String r6) {
            /*
                java.lang.String r3 = "prefetch_request_data_key"
                java.lang.String r0 = "paramsValue"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                boolean r0 = X.C1489230okQ.LIZ()
                if (r0 == 0) goto L16
                com.bytedance.locallife.service.ILocalLifeService r0 = com.bytedance.locallife.service.LocalLifeService.LIZIZ()
                java.lang.String r0 = r0.LIZ(r5, r6)
                return r0
            L16:
                if (r5 != 0) goto L1a
                r0 = 0
                return r0
            L1a:
                android.net.Uri r2 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L3c
                java.util.Set r0 = r2.getQueryParameterNames()     // Catch: java.lang.Exception -> L3c
                if (r0 == 0) goto L2c
                boolean r1 = r0.contains(r3)     // Catch: java.lang.Exception -> L3c
                r0 = 1
                if (r1 != r0) goto L2c
                goto L2d
            L2c:
                r0 = 0
            L2d:
                if (r0 != 0) goto L3b
                android.net.Uri$Builder r0 = r2.buildUpon()     // Catch: java.lang.Exception -> L3c
                android.net.Uri$Builder r0 = r0.appendQueryParameter(r3, r6)     // Catch: java.lang.Exception -> L3c
                java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L3c
            L3b:
                return r5
            L3c:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.tra16.goo.goo51"
                java.lang.String r2 = "app"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.GoodsDetailRouterInterceptor.Companion.LIZ(java.lang.String, java.lang.String):java.lang.String");
        }

        public static void LIZIZ(Uri uri, String str, Function1 saveKey) {
            Intrinsics.checkNotNullParameter(saveKey, "saveKey");
            if (C1489230okQ.LIZ()) {
                LocalLifeService.LIZIZ().LJIIIZ(uri, str, saveKey);
                return;
            }
            if (!C01BF.LIZ() || uri == null || str == null) {
                return;
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1903340zWL.LIZIZ.set(string);
            String queryParameter = uri.getQueryParameter("activity_id");
            if (queryParameter == null) {
                return;
            }
            Pair pairLJI = C16GN.LJI(uri.getQueryParameter("enterprise_tab_extra"));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
            C409330Fua c409330FuaLIZIZ = PrefetchManager.LIZIZ(null, new ALambdaS24S2300000_31(queryParameter, str, (String) pairLJI, (Pair<String, Integer>) uri, (Uri) objectRef, (Ref.ObjectRef<Map<String, String>>) 3));
            saveKey.invoke(c409330FuaLIZIZ.LIZ);
            C1908580zen c1908580zen = GoodsDetailRequestApi.LIZ;
            Map map = (Map) objectRef.element;
            c1908580zen.getClass();
            C1908580zen.LIZIZ(string, map, true).getGoodsDetailInfo((Map) c409330FuaLIZIZ.LIZIZ).subscribeOn(Schedulers.io()).subscribe(new AConsumerS129S0100000_42((Function1) AFLambdaS401S0000000_42.get$arr$(112), 102), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(584), 102));
            GoodsDetailImagePreloader.Companion.LIZ(str, (Map) c409330FuaLIZIZ.LIZIZ, (Map) objectRef.element);
        }
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        Intent extra;
        if (context == null || !(context instanceof FragmentActivity)) {
            return false;
        }
        try {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (routeIntent != null) {
                uri = routeIntent.getUri();
            } else {
                uri = null;
            }
            long longExtra = 0;
            if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                longExtra = extra.getLongExtra("launch_timestamps", 0L);
            }
            GoodsDetailDialogFragment goodsDetailDialogFragmentLIZ = C1511860pKv.LIZ(uri, Long.valueOf(longExtra), this.a, null, 108);
            goodsDetailDialogFragmentLIZ.show(supportFragmentManager, GoodsDetailDialogFragment.class.getSimpleName());
            new ALambdaS859S0100000_28(goodsDetailDialogFragmentLIZ, 987);
            return true;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.goo34", "ointrou", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return true;
        }
    }
}
