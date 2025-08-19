package com.ss.android.ugc.aweme.search.common.impl;

import X.C0OLX;
import X.C0YR4;
import X.C1175370gaC;
import X.C1175380gaD;
import X.C1179070ggA;
import X.C1179110ggE;
import X.C1179250ggS;
import X.C1182480glf;
import X.C621330OIm;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.mob.SearchSchemaMonitorEvent;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class CommonSearchServiceImpl implements ICommonSearchService {
    public static volatile CommonSearchServiceImpl LIZJ;
    public final IAccountUserService LIZIZ = AccountService.LIZLLL().userService();

    public static CommonSearchServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (CommonSearchServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CommonSearchServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZJ() {
        SearchSchemaMonitorEvent.LJI = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchInterceptor LJ() {
        return new ECSearchInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean forbidMallLoadInAbSchema() {
        if (SettingsManager.getInstance().getBooleanValue("ecom_search_disable_forbid_mall_load_data", true)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final String getUserId() {
        String curUserId;
        IAccountUserService iAccountUserService = this.LIZIZ;
        if (iAccountUserService != null && (curUserId = iAccountUserService.getCurUserId()) != null) {
            return curUserId;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean resumeMallAfterFinish() {
        return SettingsManager.getInstance().getBooleanValue("ecom_search_resume_mall_after_render", false);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZ(C621330OIm holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0OLX.LIZIZ(holder);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchParam parseSearchParam(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return C1175380gaD.LIZ(param);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isSearchNewAbSchema(java.lang.String r10) {
        /*
            r9 = this;
            X.0NFx r0 = X.C595180NFx.LIZ
            boolean r0 = X.C595180NFx.LIZJ(r10)
            r3 = 1
            if (r0 != 0) goto L95
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r8 = "1"
            java.lang.String r7 = "isPhotoSearchFeedCard"
            java.lang.String r6 = "c.s.a.u.aw.sea.com.ab.new13.ecs8"
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L94
            r5 = 0
            if (r10 == 0) goto L1b
            goto L1d
        L1b:
            r4 = r5
            goto L21
        L1d:
            android.net.Uri r4 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L25
        L21:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L25
            goto L30
        L25:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r1, r8)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r4)
        L30:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L37
            r4 = r5
        L37:
            android.net.Uri r4 = (android.net.Uri) r4
            if (r4 == 0) goto L3c
            goto L3e
        L3c:
            r2 = r5
            goto L44
        L3e:
            java.lang.String r0 = "delivery_extra_params"
            java.lang.String r2 = r4.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L48
        L44:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L48
            goto L53
        L48:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r1, r8)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L53:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L5a
            r2 = r5
        L5a:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L73
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6a
            r1.<init>(r2)     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = "photo_animation_type"
            int r2 = r1.optInt(r0)     // Catch: java.lang.Exception -> L6a
            goto L74
        L6a:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L73:
            r2 = 0
        L74:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r4 == 0) goto L92
            java.lang.String r0 = r4.getHost()
            java.lang.String r5 = r4.getPath()
        L83:
            java.lang.String r1 = O.O.C(r0, r5)
            java.lang.String r0 = "mall/xtab"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L94
            if (r2 != r3) goto L94
            return r3
        L92:
            r0 = r5
            goto L83
        L94:
            r3 = 0
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.impl.CommonSearchServiceImpl.isSearchNewAbSchema(java.lang.String):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0110, code lost:
    
        if (android.text.TextUtils.equals(com.bytedance.memoryx.StringBuilderCache.release(r2), "mall/xtab") == false) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e3  */
    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r17) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.impl.CommonSearchServiceImpl.LIZIZ(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean LIZLLL(Context context, RouteIntent routeIntent) throws NumberFormatException {
        int i;
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        if (routeIntent != null && (uri = routeIntent.getUri()) != null && (queryParameter = uri.getQueryParameter("result_panel_pattern")) != null) {
            i = Integer.parseInt(queryParameter);
        } else {
            i = 10;
        }
        return ECPhotoSearchInterceptor.LIZLLL(context, routeIntent, i);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (routeIntent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInterceptRouter: 构造uri前， uri = ");
            sb.append(routeIntent.getUri());
            C1179110ggE.LIZIZ(StringBuilderCache.release(sb));
            if (routeIntent.getUri() != null) {
                Uri uri = routeIntent.getUri();
                Intent extra = routeIntent.getExtra();
                Set<String> setKeySet = null;
                if (extra != null) {
                    extras = extra.getExtras();
                } else {
                    extras = null;
                }
                Intent extra2 = routeIntent.getExtra();
                if (extra2 != null && (extras2 = extra2.getExtras()) != null) {
                    setKeySet = extras2.keySet();
                }
                if (extras != null && setKeySet != null) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    for (String str : setKeySet) {
                        Object obj = extras.get(str);
                        if (obj == null) {
                            obj = "";
                        }
                        builderBuildUpon.appendQueryParameter(str, String.valueOf(obj));
                    }
                    uri = builderBuildUpon.build();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInterceptRouter: 构造uri后，uri = ");
                sb2.append(uri);
                sb2.append(", animationBundle = ");
                sb2.append(routeIntent.getAnimationBundle());
                C1179110ggE.LIZIZ(StringBuilderCache.release(sb2));
                List<String> list = C1175370gaC.LIZ;
                Intrinsics.checkNotNull(uri);
                routeIntent.getAnimationBundle();
                C1175370gaC.LJII(context, uri, true);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final Fragment getABFragment(ECSearchParam params, String schema, Fragment mallFragment, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mallFragment, "mallFragment");
        String keyword = params.getKeyword();
        if (keyword != null && keyword.length() != 0) {
            C1182480glf.LJI(C1182480glf.LIZ, 8, null, null, 6);
            C1179250ggS.LIZJ = true;
            C1179250ggS.LIZJ(params, params.getTargetTabName(), false);
        }
        ECSearchABFragment.Companion.getClass();
        ECSearchABFragment.mallFragment = mallFragment;
        Bundle bundle = new Bundle();
        bundle.putSerializable("search_param", params);
        bundle.putSerializable("schema", schema);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                FragmentBundleDataDelegateKt.put(bundle, entry.getKey(), entry.getValue());
            }
        }
        ECSearchABFragment eCSearchABFragment = new ECSearchABFragment();
        eCSearchABFragment.setArguments(bundle);
        Set<String> set = C0YR4.LIZ;
        C0YR4.LIZ(params.getSearchEnterParam());
        return eCSearchABFragment;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1179070ggA.LIZ = function1;
        C1179070ggA.LIZIZ = function2;
        C1179070ggA.LIZJ = function14;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1179070ggA.LIZ = null;
        C1179070ggA.LIZIZ = null;
        C1179070ggA.LIZJ = null;
    }
}
