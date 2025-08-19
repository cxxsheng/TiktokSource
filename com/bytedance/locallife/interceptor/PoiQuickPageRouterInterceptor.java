package com.bytedance.locallife.interceptor;

import X.AnonymousClass1687;
import X.C1025120cfr;
import X.C16BC;
import X.C1902970zVk;
import X.C1913900znN;
import X.C1913910znO;
import X.C19XY;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.PoiBundleUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes38.dex */
public final class PoiQuickPageRouterInterceptor extends AnonymousClass1687 {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(44));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(45));

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PoiQuickPageRouterInterceptor";
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v7 java.lang.String) = (r1v0 java.lang.String), (r1v8 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r7) {
        /*
            r6 = this;
            java.lang.String r2 = ""
            if (r7 == 0) goto La
            java.lang.String r1 = r7.getHost()
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r7 == 0) goto L14
        Ld:
            java.lang.String r0 = r7.getPath()
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            java.lang.String r0 = "poi"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L85
            java.lang.String r0 = "/detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "/detail/"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L85
        L2d:
            r3 = 0
            if (r7 == 0) goto L78
            android.net.Uri r1 = r7.getUri()     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L55
            java.lang.String r0 = "modal_view_style"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L55
            java.lang.Integer r2 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Exception -> L79
        L42:
            android.net.Uri r1 = r7.getUri()     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L59
            java.lang.String r0 = "modal_view_ratio"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L59
            java.lang.Float r3 = kotlin.text.StringsKt.toFloatOrNull(r0)     // Catch: java.lang.Exception -> L79
            goto L59
        L55:
            r2 = r3
            if (r7 == 0) goto L59
            goto L42
        L59:
            if (r2 == 0) goto L78
            int r0 = r2.intValue()     // Catch: java.lang.Exception -> L79
            r2 = 1
            if (r0 != r2) goto L78
            if (r3 == 0) goto L78
            float r1 = r3.floatValue()     // Catch: java.lang.Exception -> L79
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L78
            float r1 = r3.floatValue()     // Catch: java.lang.Exception -> L79
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L78
            return r2
        L78:
            return r5
        L79:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.int2.poi71"
            java.lang.String r0 = "matintrul1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L85:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.interceptor.PoiQuickPageRouterInterceptor.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
    }

    @Override // X.AnonymousClass1687
    public final DitoFragment LIZ(Context context, RouteIntent routeIntent) {
        return LIZJ(context, routeIntent, new Function4<FragmentActivity, PoiBundle, C1913900znN, String, Pair<? extends Boolean, ? extends DitoFragment>>() { // from class: com.bytedance.locallife.interceptor.PoiQuickPageRouterInterceptor$buildPage$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends DitoFragment> invoke(FragmentActivity fragmentActivity, PoiBundle poiBundle, C1913900znN c1913900znN, String str) {
                Fragment fragmentLJJIJIIJIL;
                boolean z;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                PoiBundle poiBundle2 = poiBundle;
                C1913900znN c1913900znN2 = c1913900znN;
                String str2 = str;
                Fragment fragment = null;
                if (fragmentActivity2 != null && poiBundle2 != null && c1913900znN2 != null && str2 != null) {
                    IPoiService iPoiService = (IPoiService) this.this$0.b.getValue();
                    if (iPoiService != null) {
                        fragmentLJJIJIIJIL = iPoiService.LJJIJIIJIL(fragmentActivity2, poiBundle2, c1913900znN2, str2);
                    } else {
                        fragmentLJJIJIIJIL = null;
                    }
                    if (fragmentLJJIJIIJIL instanceof DitoFragment) {
                        fragment = fragmentLJJIJIIJIL;
                    }
                    if (fragment != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new Pair<>(Boolean.valueOf(z), fragment);
                }
                return new Pair<>(Boolean.FALSE, null);
            }
        }).getSecond();
    }

    @Override // X.AnonymousClass1687
    public final boolean LIZIZ(Context context, RouteIntent routeIntent) {
        return LIZJ(context, routeIntent, new Function4<FragmentActivity, PoiBundle, C1913900znN, String, Pair<? extends Boolean, ? extends DitoFragment>>() { // from class: com.bytedance.locallife.interceptor.PoiQuickPageRouterInterceptor$interceptRoute$1
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Pair<? extends java.lang.Boolean, ? extends com.bytedance.locallife.dito.core.DitoFragment> invoke(androidx.fragment.app.FragmentActivity r4, com.ss.android.ugc.aweme.poi.model.PoiBundle r5, X.C1913900znN r6, java.lang.String r7) {
                /*
                    r3 = this;
                    androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
                    com.ss.android.ugc.aweme.poi.model.PoiBundle r5 = (com.ss.android.ugc.aweme.poi.model.PoiBundle) r5
                    X.0znN r6 = (X.C1913900znN) r6
                    java.lang.String r7 = (java.lang.String) r7
                    r2 = 0
                    if (r4 == 0) goto L30
                    if (r5 == 0) goto L30
                    if (r6 == 0) goto L30
                    if (r7 == 0) goto L30
                    com.bytedance.locallife.interceptor.PoiQuickPageRouterInterceptor r0 = r3.this$0
                    kotlin.Lazy r0 = r0.b
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.poi.service.IPoiService r0 = (com.ss.android.ugc.aweme.poi.service.IPoiService) r0
                    if (r0 == 0) goto L2e
                    boolean r1 = r0.LLII(r4, r5, r6, r7)
                    r0 = 1
                    if (r1 != r0) goto L2e
                L24:
                    kotlin.Pair r1 = new kotlin.Pair
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r1.<init>(r0, r2)
                    return r1
                L2e:
                    r0 = 0
                    goto L24
                L30:
                    kotlin.Pair r1 = new kotlin.Pair
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r1.<init>(r0, r2)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.interceptor.PoiQuickPageRouterInterceptor$interceptRoute$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).getFirst().booleanValue();
    }

    public final Pair<Boolean, DitoFragment> LIZJ(Context context, RouteIntent routeIntent, Function4<? super FragmentActivity, ? super PoiBundle, ? super C1913900znN, ? super String, ? extends Pair<Boolean, ? extends DitoFragment>> function4) {
        Intent extra;
        FragmentActivity fragmentActivity;
        Object obj;
        PoiBundle poiBundle;
        Integer intOrNull;
        Float floatOrNull;
        boolean z;
        int iIntValue;
        Integer intOrNull2;
        String queryParameter;
        int iIntValue2;
        Object objTryGetCurVideoItemParams;
        VideoItemParams videoItemParams;
        int iIntValue3;
        String aid;
        C19XY c19xy;
        FeedItemFragmentVM feedItemFragmentVM;
        C1025120cfr c1025120cfr;
        Aweme aweme;
        String queryParameter2;
        Integer intOrNull3;
        String queryParameter3;
        String queryParameter4;
        Integer intOrNull4;
        String queryParameter5;
        String queryParameter6;
        Bundle extras;
        if (routeIntent != null) {
            extra = routeIntent.getExtra();
        } else {
            extra = null;
        }
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (extra != null && fragmentActivity != null) {
            Intent extra2 = routeIntent.getExtra();
            if (extra2 != null && (extras = extra2.getExtras()) != null) {
                obj = extras.get("poi_bundle");
            } else {
                obj = null;
            }
            if (obj instanceof PoiBundle) {
                poiBundle = (PoiBundle) obj;
            } else {
                poiBundle = null;
            }
            LocalLifeService.LIZIZ().LJIIIIZZ();
            PoiBundle poiBundleLIZJ = C1902970zVk.LIZ.LIZJ(poiBundle, extra);
            PoiBundleUtil.LIZ(poiBundleLIZJ);
            Intent extra3 = routeIntent.getExtra();
            if (extra3 != null) {
                extra3.putExtra("poi_bundle", poiBundleLIZJ);
            }
            try {
                Uri uri = routeIntent.getUri();
                if (uri != null && (queryParameter6 = uri.getQueryParameter("modal_view_style")) != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter6);
                } else {
                    intOrNull = null;
                }
                Uri uri2 = routeIntent.getUri();
                if (uri2 != null && (queryParameter5 = uri2.getQueryParameter("modal_view_ratio")) != null) {
                    floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParameter5);
                } else {
                    floatOrNull = null;
                }
                Uri uri3 = routeIntent.getUri();
                z = true;
                if (uri3 != null && (queryParameter4 = uri3.getQueryParameter("hide_able")) != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4)) != null) {
                    iIntValue = intOrNull4.intValue();
                } else {
                    iIntValue = 1;
                }
                Uri uri4 = routeIntent.getUri();
                if (uri4 != null && (queryParameter3 = uri4.getQueryParameter("page_layout_style")) != null) {
                    intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3);
                } else {
                    intOrNull2 = null;
                }
                Uri uri5 = routeIntent.getUri();
                if (uri5 != null) {
                    queryParameter = uri5.getQueryParameter("disable_video_scale");
                } else {
                    queryParameter = null;
                }
                Uri uri6 = routeIntent.getUri();
                if (uri6 != null && (queryParameter2 = uri6.getQueryParameter("poi_fix_height")) != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2)) != null) {
                    iIntValue2 = intOrNull3.intValue();
                } else {
                    iIntValue2 = 0;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                if (intOrNull != null && floatOrNull != null) {
                    ICommonFeedService iCommonFeedService = (ICommonFeedService) this.a.getValue();
                    if (iCommonFeedService != null) {
                        objTryGetCurVideoItemParams = iCommonFeedService.tryGetCurVideoItemParams(fragmentActivity);
                    } else {
                        objTryGetCurVideoItemParams = null;
                    }
                    if (objTryGetCurVideoItemParams instanceof VideoItemParams) {
                        videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams;
                    } else {
                        videoItemParams = null;
                    }
                    C1913910znO c1913910znO = new C1913910znO();
                    c1913910znO.LIZ = intOrNull.intValue();
                    if (intOrNull2 == null) {
                        iIntValue3 = 0;
                    } else {
                        iIntValue3 = intOrNull2.intValue();
                    }
                    c1913910znO.LJI = iIntValue3;
                    if (iIntValue != 1) {
                        z = false;
                    }
                    c1913910znO.LJII = z;
                    c1913910znO.LIZJ = floatOrNull.floatValue();
                    if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
                        aid = null;
                    } else {
                        aid = aweme.getAid();
                    }
                    c1913910znO.LIZLLL = aid;
                    if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                        c19xy = null;
                    } else {
                        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && c1025120cfr.isAdded()) {
                            feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
                        } else {
                            feedItemFragmentVM = null;
                        }
                        c19xy = new C19XY(videoItemParams, feedItemFragmentVM);
                    }
                    c1913910znO.LJ = c19xy;
                    c1913910znO.LJFF = new C16BC(videoItemParams);
                    c1913910znO.LJIIIIZZ = iIntValue2;
                    return (Pair) function4.invoke(fragmentActivity, poiBundleLIZJ, c1913910znO.LIZ(), routeIntent.getOriginUrl());
                }
                return (Pair) function4.invoke(null, null, null, null);
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.lo.int2.poi71", "bupoiquipagpbrouint2", "java/lang/Exception", ProfileManager.VERSION);
                return (Pair) function4.invoke(null, null, null, null);
            }
        }
        return (Pair) function4.invoke(null, null, null, null);
    }
}
