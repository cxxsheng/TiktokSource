package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C0X81;
import X.C0X83;
import X.C0X89;
import X.C0X8C;
import X.C0X8G;
import X.C0X8I;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class DanmakuRemoteGuideUtil {
    public static final Keva LIZ;
    public static final CoroutineScope LIZIZ;
    public static volatile List<C0X8C> LIZJ;
    public static volatile Map<String, C0X8G> LIZLLL;
    public static volatile Map<String, C0X89> LJ;
    public static volatile Map<String, C0X81> LJFF;
    public static volatile Map<String, C0X8I> LJI;
    public static volatile Job LJII;
    public static final C0X83 LJIIIIZZ;

    public static void LIZLLL() {
        if (LIZJ == null && LJII == null) {
            LJII = BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new DanmakuRemoteGuideUtil$tryLoadGuide$1(null), 3, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0X83, X.0X85] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0X83, X.0X88] */
    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_remote_guide", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        Intrinsics.checkNotNullParameter(Dispatchers.INSTANCE, "<this>");
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        LIZIZ = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(defaultExecutor));
        LIZLLL = MapsKt__MapsKt.emptyMap();
        LJ = MapsKt__MapsKt.emptyMap();
        LJFF = MapsKt__MapsKt.emptyMap();
        LJI = MapsKt__MapsKt.emptyMap();
        final ?? r0 = new C0X83() { // from class: X.0X85
            @Override // X.C0X83
            public final boolean LIZIZ(FragmentActivity context, C0X86 model, Uri uri) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(uri, "uri");
                SmartRouter.buildRoute(context, uri.toString()).open();
                return true;
            }
        };
        LJIIIIZZ = r0;
        final ?? r1 = new C0X83(r0) { // from class: X.0X88
            @Override // X.C0X83
            public final boolean LIZIZ(FragmentActivity context, C0X86 model, Uri uri) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (Intrinsics.areEqual(uri.getScheme(), "danmaku") && Intrinsics.areEqual(uri.getHost(), "long_press_panel")) {
                    if (model.LIZLLL) {
                        EventBusWrapper.post(new C02Y5());
                        return true;
                    }
                    LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
                    longPressPanelParams.setAweme(model.LIZ);
                    String str = model.LIZIZ;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    longPressPanelParams.setEnterFrom(str);
                    String str3 = model.LIZJ;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    longPressPanelParams.d = str2;
                    longPressPanelParams.v = true;
                    longPressPanelParams.R = "danmaku";
                    LongPressPanelLauncher.launch(context, longPressPanelParams, (InterfaceC2238708j8<C21629419e5>) null);
                    return true;
                }
                return false;
            }
        };
        LJIIIIZZ = r1;
        LJIIIIZZ = new C0X83(r1) { // from class: X.0X87
            @Override // X.C0X83
            public final boolean LIZIZ(FragmentActivity context, C0X86 model, Uri uri) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (Intrinsics.areEqual(uri.getScheme(), "danmaku") && Intrinsics.areEqual(uri.getHost(), "setting_panel")) {
                    FragmentActivity fragmentActivity = null;
                    if (model.LIZLLL) {
                        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                        Activity activityLIZ = C0WV8.LIZ(context);
                        if (activityLIZ instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) activityLIZ;
                        }
                        iDanmakuServiceLIZ.I(fragmentActivity, model.LIZ, model.LIZIZ, model.LIZJ, "intro_danmaku", AFLambdaS318S0000000_20.get$arr$(323));
                        return true;
                    }
                    IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                    Activity activityLIZ2 = C0WV8.LIZ(context);
                    if (activityLIZ2 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activityLIZ2;
                    }
                    iDanmakuServiceLIZ2.V(fragmentActivity, model.LIZ, model.LIZIZ, model.LIZJ, "intro_danmaku", model.LJ, model.LJFF);
                    return true;
                }
                return false;
            }
        };
    }

    public static void LIZIZ(List guideList) {
        Intrinsics.checkNotNullParameter(guideList, "guideList");
        if (guideList.isEmpty()) {
            return;
        }
        Job job = LJII;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LJII = BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new DanmakuRemoteGuideUtil$onFetchGuide$1(guideList, null), 3, null);
    }

    public static List LIZ(List list) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0X8C c0x8c = (C0X8C) obj;
            if (c0x8c.LIZJ().LIZJ() != 0 && c0x8c.LIZJ().LJ() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (c0x8c.LIZJ().LIZLLL() != 0 && c0x8c.LIZJ().LJFF() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (c0x8c.LIZLLL() != null && (z || z2)) {
                arrayList.add(obj);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("found invalid guide ");
                sb.append(c0x8c);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            }
        }
        return arrayList;
    }

    public static void LIZJ(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0X8C c0x8c = (C0X8C) it.next();
            String strLIZLLL = c0x8c.LIZLLL();
            String str = "";
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            linkedHashMap.put(strLIZLLL, new C0X8G(c0x8c));
            String strLIZLLL2 = c0x8c.LIZLLL();
            if (strLIZLLL2 == null) {
                strLIZLLL2 = "";
            }
            linkedHashMap2.put(strLIZLLL2, new C0X89(c0x8c));
            String strLIZLLL3 = c0x8c.LIZLLL();
            if (strLIZLLL3 == null) {
                strLIZLLL3 = "";
            }
            linkedHashMap3.put(strLIZLLL3, new C0X81(c0x8c));
            String strLIZLLL4 = c0x8c.LIZLLL();
            if (strLIZLLL4 != null) {
                str = strLIZLLL4;
            }
            linkedHashMap4.put(str, new C0X8I(c0x8c));
        }
        LIZLLL = linkedHashMap;
        LJ = linkedHashMap2;
        LJFF = linkedHashMap3;
        LJI = linkedHashMap4;
        LIZJ = list;
    }
}
