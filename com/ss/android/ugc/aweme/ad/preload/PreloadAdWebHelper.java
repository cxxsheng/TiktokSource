package com.ss.android.ugc.aweme.ad.preload;

import X.C0G0D;
import X.C1033090csi;
import X.C1549210qJA;
import X.C1569400qpj;
import X.C1569420qpl;
import X.C1569430qpm;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C19818112Zc;
import X.InterfaceC1545710qDW;
import Y.ACallableS418S0100000_31;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.playable.feed.FeedPlayablePreloadPhase;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.setting.AdAnchorChannelPreloadList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PreloadAdWebHelper implements IPreloadAdWebHelper {
    public static final PreloadAdWebHelper LIZ = new PreloadAdWebHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(246));
    public static final ConcurrentHashMap<String, C1569420qpl> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1569430qpm> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1569430qpm> LJ = new ConcurrentHashMap<>();
    public static C1549210qJA LJFF;

    public final int LIZ(String str) {
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL == null) {
            return 0;
        }
        String strLJIIIIZZ = iAdLandPagePreloadServiceLJIILL.LJIIIIZZ(str);
        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
        if (interfaceC1545710qDWLIZIZ == null || !interfaceC1545710qDWLIZIZ.LIZIZ(iAdLandPagePreloadServiceLJIILL.LJIILJJIL(strLJIIIIZZ), str)) {
            return 0;
        }
        return 2;
    }

    public final void LJIIJ(List<? extends Aweme> list) {
        if (list != null && !list.isEmpty()) {
            Task.callInBackground(new ACallableS418S0100000_31(list, (List<C1569400qpj>) 11));
            InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
            if (interfaceC1545710qDWLIZIZ != null) {
                interfaceC1545710qDWLIZIZ.LIZJ(list);
            }
        }
    }

    public final void LJIILIIL(List list) {
        String strLJIILJJIL;
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        if (listFilterNotNull != null) {
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            if (iAdLandPagePreloadServiceLJIILL != null) {
                strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed");
            } else {
                strLJIILJJIL = null;
            }
            InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
            if (interfaceC1545710qDWLIZIZ != null) {
                interfaceC1545710qDWLIZIZ.LIZLLL(strLJIILJJIL, "lynx_feed", listFilterNotNull);
            }
        }
    }

    public final void LJIIL(List<String> list) {
        String strLJIILJJIL;
        if (list != null) {
            for (String str : list) {
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed");
                } else {
                    strLJIILJJIL = null;
                }
                LIZIZ(str, strLJIILJJIL, "lynx_feed");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0qpj] */
    public final void LJII(List<AwemeRawAd> list) {
        String str;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AwemeRawAd awemeRawAd : list) {
                String c1569400qpj = null;
                if (awemeRawAd != null) {
                    if (awemeRawAd.getPreloadWeb() == 9) {
                        str = "lynx_feed";
                    } else {
                        str = "feed";
                    }
                    PreloadData preloadData = awemeRawAd.getPreloadData();
                    if (preloadData != null) {
                        c1569400qpj = preloadData.getSiteId();
                    }
                    c1569400qpj = new C1569400qpj(c1569400qpj, awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra(), str, awemeRawAd.getPreloadWeb(), awemeRawAd.getNativeSiteConfig(), awemeRawAd.getChannelName());
                }
                arrayList.add(c1569400qpj);
            }
            if (!arrayList.isEmpty()) {
                Task.callInBackground(new ACallableS418S0100000_31(arrayList, (List<C1569400qpj>) 0));
            }
        }
    }

    public final void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        if (((List) LIZIZ.getValue()).contains(str)) {
            HashMap map = new HashMap();
            map.put("active_status", 1);
            map.put("channel", str);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "active_finish", null, null, null, null, "card_common", 60));
            c1570200qr1LIZ.LJIILIIL.LIZLLL("debug", "ad_event_type");
            c1570200qr1LIZ.LJIILIIL.LIZ(map);
            c1570200qr1LIZ.LIZIZ();
            LIZJ.remove(str);
        }
        ConcurrentHashMap<String, C1569430qpm> concurrentHashMap = LIZLLL;
        C1569430qpm c1569430qpm = concurrentHashMap.get(str);
        if (c1569430qpm != null) {
            c1569430qpm.LIZ(FeedPlayablePreloadPhase.ACTIVATE_SUCCESS);
            if (c1569430qpm.LIZLLL) {
                InteractivePlayableServiceImpl.LJI().LIZLLL(str, c1569430qpm);
            } else {
                PlayableServiceImpl.LJIIIIZZ().LJI(str, c1569430qpm);
            }
            concurrentHashMap.remove(str);
        }
        ConcurrentHashMap<String, C1569430qpm> concurrentHashMap2 = LJ;
        C1569430qpm c1569430qpm2 = concurrentHashMap2.get(str);
        if (c1569430qpm2 != null) {
            c1569430qpm2.LIZ(FeedPlayablePreloadPhase.ACTIVATE_SUCCESS);
            PlayableServiceImpl.LJIIIIZZ().LIZJ(str, c1569430qpm2);
            concurrentHashMap2.remove(str);
        }
    }

    public final void LJIIIIZZ(AwemeRawAd awemeRawAd, String str) {
        Map<String, Integer> channel_names;
        Integer num;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("channel");
            if (!TextUtils.isEmpty(queryParameter) && (channel_names = AdAnchorChannelPreloadList.INSTANCE.get().getChannel_names()) != null && (num = channel_names.get(queryParameter)) != null) {
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        LJIIJJI(awemeRawAd, queryParameter, "clue");
                    }
                } else {
                    LJIIJJI(awemeRawAd, queryParameter, "lynx_splash");
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.pre1.pre181", "preanccha2d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZJ(String str, Throwable th) {
        String message;
        String message2;
        if (str == null) {
            return;
        }
        String str2 = "";
        if (((List) LIZIZ.getValue()).contains(str)) {
            HashMap map = new HashMap();
            map.put("active_status", 0);
            map.put("channel", str);
            if (th == null || (message2 = th.getMessage()) == null) {
                message2 = "";
            }
            map.put("fail_reason", message2);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "active_finish", null, null, null, null, "card_common", 60));
            c1570200qr1LIZ.LJIILIIL.LIZLLL("debug", "ad_event_type");
            c1570200qr1LIZ.LJIILIIL.LIZ(map);
            c1570200qr1LIZ.LIZIZ();
            LIZJ.remove(str);
        }
        ConcurrentHashMap<String, C1569430qpm> concurrentHashMap = LIZLLL;
        C1569430qpm c1569430qpm = concurrentHashMap.get(str);
        if (c1569430qpm != null) {
            c1569430qpm.LIZ(FeedPlayablePreloadPhase.ACTIVATE_FAILED);
            if (th != null && (message = th.getMessage()) != null) {
                str2 = message;
            }
            c1569430qpm.LJI = str2;
            if (c1569430qpm.LIZLLL) {
                InteractivePlayableServiceImpl.LJI().LIZLLL(str, c1569430qpm);
            } else {
                PlayableServiceImpl.LJIIIIZZ().LJI(str, c1569430qpm);
            }
            concurrentHashMap.remove(str);
        }
        ConcurrentHashMap<String, C1569430qpm> concurrentHashMap2 = LJ;
        C1569430qpm c1569430qpm2 = concurrentHashMap2.get(str);
        if (c1569430qpm2 != null) {
            c1569430qpm2.LIZ(FeedPlayablePreloadPhase.ACTIVATE_FAILED);
            PlayableServiceImpl.LJIIIIZZ().LIZJ(str, c1569430qpm2);
            concurrentHashMap2.remove(str);
        }
    }

    public final void LJ(List<? extends Pair<String, Long>> list, boolean z) {
        int i = 1;
        if (list != null && !list.isEmpty()) {
            for (Pair<String, Long> pair : list) {
                C1569420qpl c1569420qpl = LIZJ.get(pair.first);
                if (c1569420qpl != null) {
                    HashMap map = new HashMap();
                    map.put("channel_name", pair.first);
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                    if (iAdLandPagePreloadServiceLJIILL != null) {
                        map.put("landing_type", Integer.valueOf(iAdLandPagePreloadServiceLJIILL.LJIIJJI((String) pair.first)));
                    }
                    Object second = pair.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    long jLongValue = ((Number) second).longValue();
                    if (!z) {
                        if (jLongValue == 0) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                    }
                    map.put("response_status", Integer.valueOf(i));
                    C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("ad_landing_channel_query", "ad_wap_stat", String.valueOf(c1569420qpl.LIZ), c1569420qpl.LIZIZ, null, null);
                    c19818112ZcLIZ.LIZLLL("debug", "ad_event_type");
                    c19818112ZcLIZ.LIZ(map);
                    c19818112ZcLIZ.LJIIIZ();
                    return;
                }
            }
        }
    }

    public final void LJI(String str, boolean z) {
        if (str == null) {
            return;
        }
        if (((List) LIZIZ.getValue()).contains(str)) {
            C1569420qpl c1569420qpl = new C1569420qpl(0);
            System.currentTimeMillis();
            LIZJ.put(str, c1569420qpl);
            HashMap map = new HashMap();
            map.put("is_diff", Integer.valueOf(z ? 1 : 0));
            map.put("channel", str);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "download_start", null, null, null, null, "card_common", 60));
            c1570200qr1LIZ.LJIILIIL.LIZLLL("debug", "ad_event_type");
            c1570200qr1LIZ.LJIILIIL.LIZ(map);
            c1570200qr1LIZ.LIZIZ();
            return;
        }
        C1569420qpl c1569420qpl2 = LIZJ.get(str);
        if (c1569420qpl2 != null) {
            System.currentTimeMillis();
            HashMap map2 = new HashMap();
            map2.put("is_diff", Integer.valueOf(z ? 1 : 0));
            map2.put("channel_name", str);
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            if (iAdLandPagePreloadServiceLJIILL != null) {
                map2.put("landing_type", Integer.valueOf(iAdLandPagePreloadServiceLJIILL.LJIIJJI(str)));
            }
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("ad_landing_channel_download_start", "ad_wap_stat", String.valueOf(c1569420qpl2.LIZ), c1569420qpl2.LIZIZ, null, null);
            c19818112ZcLIZ.LIZLLL("debug", "ad_event_type");
            c19818112ZcLIZ.LIZ(map2);
            c19818112ZcLIZ.LJIIIZ();
        }
        C1569430qpm c1569430qpm = LIZLLL.get(str);
        if (c1569430qpm != null) {
            c1569430qpm.LJ = System.currentTimeMillis();
            c1569430qpm.LIZ(FeedPlayablePreloadPhase.START_DOWNLOAD);
            if (c1569430qpm.LIZLLL) {
                InteractivePlayableServiceImpl.LJI().LIZLLL(str, c1569430qpm);
            } else {
                PlayableServiceImpl.LJIIIIZZ().LJI(str, c1569430qpm);
            }
        }
        C1569430qpm c1569430qpm2 = LJ.get(str);
        if (c1569430qpm2 != null) {
            c1569430qpm2.LJ = System.currentTimeMillis();
            c1569430qpm2.LIZ(FeedPlayablePreloadPhase.START_DOWNLOAD);
            PlayableServiceImpl.LJIIIIZZ().LIZJ(str, c1569430qpm2);
        }
    }

    public static void LIZIZ(String str, String str2, String str3) {
        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
        if (interfaceC1545710qDWLIZIZ != null) {
            interfaceC1545710qDWLIZIZ.LJI(str, str2, str3);
        }
    }

    public static void LJIIJJI(AwemeRawAd awemeRawAd, String str, String str2) {
        String strLJIILJJIL;
        if (str != null && str.length() != 0) {
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            if (iAdLandPagePreloadServiceLJIILL != null) {
                strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL(str2);
            } else {
                strLJIILJJIL = null;
            }
            LIZIZ(str, strLJIILJJIL, "lynx_feed");
            if (awemeRawAd != null) {
                LIZJ.put(str, new C1569420qpl(C0G0D.LJII(awemeRawAd.getCreativeId()), awemeRawAd.getLogExtra()));
            }
        }
    }

    public static void LJIIIZ(String str, Long l, String str2, List list) {
        String strLJIILJJIL;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL(str);
                } else {
                    strLJIILJJIL = null;
                }
                LIZIZ(str3, strLJIILJJIL, str);
                if (str3 != null) {
                    LJ.put(str3, new C1569430qpm(l, false, "", str2));
                }
            }
        }
    }

    public final void LJFF(String str, String str2, int i, String str3, Long l, int i2, Long l2) {
        Long lValueOf = l2;
        int iLIZ = 0;
        if (str.length() != 0) {
            HashMap map = new HashMap();
            if (i2 == 1) {
                map.put("channel_name", str);
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    map.put("landing_type", Integer.valueOf(iAdLandPagePreloadServiceLJIILL.LJIIJJI(str)));
                }
                if (i == 4) {
                    iLIZ = LIZ(str);
                }
                map.put("preload_status", Integer.valueOf(iLIZ));
            }
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    if (lValueOf == null || lValueOf.longValue() <= 0) {
                        lValueOf = Long.valueOf(System.currentTimeMillis());
                    }
                    Intrinsics.checkNotNull(lValueOf, "null cannot be cast to non-null type kotlin.Long");
                    map.put("webview_init_duration", Long.valueOf(lValueOf.longValue() - jLongValue));
                }
            }
            map.put("is_web_url", Integer.valueOf(i2));
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("ad_landing_webview_init", "ad_wap_stat", String.valueOf(str3), str2, null, null);
            c19818112ZcLIZ.LIZLLL("debug", "ad_event_type");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
