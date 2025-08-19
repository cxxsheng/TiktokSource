package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.C1566190qkY;
import X.C1566250qke;
import X.C1566260qkf;
import X.C1566270qkg;
import X.C1566280qkh;
import X.C1566350qko;
import X.C1567550qmk;
import X.C1569150qpK;
import X.C1572920qvP;
import X.C196Y;
import X.C21403418ij;
import X.C21615119bm;
import X.C959550ay6;
import X.InterfaceC1564960qiZ;
import X.InterfaceC1573060qvd;
import X.InterfaceC1573350qw6;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdLynxCardManager {
    public static final AdLynxCardManager LIZ = new AdLynxCardManager();

    public static String LJIIIIZZ(int i) {
        return i != 5 ? i != 13 ? i != 15 ? "unknown" : "cny_pendant" : "card_mix" : "card_lynx";
    }

    @JvmStatic
    public static final AdLynxContainerModel LIZLLL(List<AdLynxContainerModel> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 23) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    @JvmStatic
    public static final AdLynxContainerModel LJ(List<AdLynxContainerModel> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 5) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    @JvmStatic
    public static final AdLynxContainerModel LJFF(List<AdLynxContainerModel> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 15) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    @JvmStatic
    public static final AdLynxContainerModel LJII(List<AdLynxContainerModel> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 16) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    @JvmStatic
    public static final boolean LJIILIIL(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (LJFF(adLynxContainerModel) != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILJJIL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || LJ(awemeRawAd.getAdLynxContainerModel()) == null || awemeRawAd.getIndicatorData() != null || awemeRawAd.getPlayFunModel() != null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r3 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService r0 = com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider.LIZ()
            if (r0 == 0) goto L42
            X.0qQg r1 = r0.LIZIZ(r4)
            if (r1 == 0) goto L42
            r0 = 1
            r1.LIZ(r0)
            android.os.Bundle r3 = r1.LIZIZ()
        L19:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getClickTrackUrlList()
            if (r0 == 0) goto L44
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L44
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L34:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r1.next()
            r2.put(r0)
            goto L34
        L42:
            r3 = 0
            goto L19
        L44:
            if (r3 != 0) goto L57
        L46:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            return r3
        L4c:
            if (r3 == 0) goto L46
            java.lang.String r1 = "track_url_list"
            java.lang.String r0 = r2.toString()
            r3.putString(r1, r0)
        L57:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):android.os.Bundle");
    }

    public static AdLynxContainerModel LJI(int i, List list) {
        if (i != 5) {
            if (i != 13) {
                if (i != 15) {
                    if (i != 23) {
                        return null;
                    }
                    return LIZLLL(list);
                }
                return LJFF(list);
            }
            return C1567550qmk.LIZ(list);
        }
        return LJ(list);
    }

    public static C1566190qkY LIZIZ(String str, Aweme aweme, Map map) {
        String creativeIdStr;
        String logExtra;
        UrlModel clickTrackUrlList;
        Long groupId;
        String string;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String str2 = "";
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        List<String> urlList = null;
        if (awemeRawAdLIZIZ2 != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (groupId = awemeRawAdLIZIZ3.getGroupId()) != null && (string = groupId.toString()) != null) {
            str2 = string;
        }
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null && (clickTrackUrlList = awemeRawAdLIZIZ4.getClickTrackUrlList()) != null) {
            urlList = clickTrackUrlList.getUrlList();
        }
        return new C1566190qkY(new C1566250qke("draw_ad", creativeIdStr, logExtra, str2, urlList, 2), str, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(X.C1569150qpK r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager.LJIIIZ(X.0qpK, com.ss.android.ugc.aweme.feed.model.Aweme, android.content.Context):void");
    }

    public static C1566280qkh LIZJ(Aweme aweme, Integer num, String str, boolean z) {
        String creativeIdStr;
        String logExtra;
        String str2;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String string = null;
        if (awemeRawAdLIZIZ != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (groupId = awemeRawAdLIZIZ3.getGroupId()) != null) {
            string = groupId.toString();
        }
        C1572920qvP c1572920qvP = new C1572920qvP("draw_ad", null, creativeIdStr, logExtra, string, FeedAdTraceLogServiceImpl.LJ().LIZIZ(aweme.getAid()), str, 2);
        if (z) {
            str2 = "search_feed";
        } else {
            str2 = "feed";
        }
        return new C1566280qkh(c1572920qvP, str2, num);
    }

    public final void LJIIJ(C1569150qpK logModel, Aweme aweme, Context context, String str, C21615119bm adViewController, InterfaceC1564960qiZ adOpenCallBack) {
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        getClass();
        LJIIJJI(logModel, aweme, context, str, adViewController, adOpenCallBack, null);
        LJIIIZ(logModel, aweme, context);
    }

    public static void LJIIJJI(C1569150qpK logModel, Aweme aweme, Context context, String str, C21615119bm adViewController, InterfaceC1564960qiZ adOpenCallBack, C1566350qko c1566350qko) {
        int i;
        AwemeAdData awemeAdData;
        AwemeRawAd awemeRawAdLIZIZ;
        Object objCreateFailure;
        Uri uriLIZ;
        User author;
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        if (aweme.isAd() && (author = aweme.getAuthor()) != null && author.isLive()) {
            C196Y.LIZIZ.LJIIIIZZ(aweme, "homepage_hot");
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null && (awemeAdData = awemeRawAdLIZIZ2.adData) != null && Intrinsics.areEqual(awemeAdData.getEnableClueMsgTransfer(), Boolean.TRUE) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            try {
                String openUrl = awemeRawAdLIZIZ.getOpenUrl();
                objCreateFailure = null;
                if (openUrl != null && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "chatting", false, 2, (Object) null)) {
                    String strLIZ = logModel.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "{}";
                    }
                    String strOptString = new JSONObject(strLIZ).optString("frequently_asked_questions");
                    Uri uri = Uri.parse(openUrl);
                    if (!StringExtKt.isNotNullOrEmpty(strOptString)) {
                        Intrinsics.checkNotNull(uri);
                        uriLIZ = UriUtilKt.LIZLLL(UriUtilKt.LIZLLL(uri, MiPushMessage.KEY_EXTRA), "showKeyboard");
                    } else {
                        Intrinsics.checkNotNull(uri);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("{\"search_ad_question\":{\"question\":\"");
                        sb.append(strOptString);
                        sb.append("\"}}");
                        Uri uriLIZ2 = UriUtilKt.LIZ(uri, MiPushMessage.KEY_EXTRA, StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(uriLIZ2);
                        uriLIZ = UriUtilKt.LIZ(uriLIZ2, "showKeyboard", ProfileManager.VERSION);
                    }
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null) {
                        awemeRawAdLIZIZ3.setOpenUrl(uriLIZ.toString());
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lyn19.AdLynxCardManager", "processChattingUrl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        C196Y c196y = C196Y.LIZIZ;
        String strLIZJ = logModel.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = logModel.LIZIZ();
        }
        if (Intrinsics.areEqual(strLIZJ, "action")) {
            i = 45;
        } else {
            i = 38;
        }
        c196y.LJIIJJI(context, aweme, adViewController, i, str, adOpenCallBack, c1566350qko);
    }

    public static C1566270qkg LJIIZILJ(Aweme aweme, Fragment fragment, int i, String refer, Map map, boolean z, InterfaceC1573350qw6 interfaceC1573350qw6, int i2, Function0 function0) {
        AwemeRawAd awemeRawAdLIZIZ;
        AdLynxContainerModel adLynxContainerModelLJI;
        int size;
        String uid;
        Map linkedHashMap = map;
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (fragment == null || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (adLynxContainerModelLJI = LJI(i, awemeRawAdLIZIZ.getAdLynxContainerModel())) == null) {
            return null;
        }
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        User author = aweme.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str = uid;
        }
        boolean zLJJJ = CommonAdDataBaseUtils.LJJJ(aweme);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C21403418ij.LIZIZ(aid, linkedHashMap);
        C1566190qkY c1566190qkYLIZIZ = LIZIZ(refer, aweme, linkedHashMap);
        C1566280qkh c1566280qkhLIZJ = LIZJ(aweme, 40001, LJIIIIZZ(i), z);
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return new C1566270qkg(fragment, aid, str, size, AwemeRawAdExtensions.LJIIJ(aweme) ? 1 : 0, c1566190qkYLIZIZ, c1566280qkhLIZJ, adLynxContainerModelLJI, interfaceC1573350qw6, zLJJJ, i2, awemeRawAdLIZIZ, function0);
    }

    @JvmStatic
    public static final C1566260qkf LJIILL(Aweme aweme, Fragment fragment, View containerView, int i, String refer, Map<String, Object> map, boolean z, ContextProviderFactory contextProviderFactory, InterfaceC1573350qw6 interfaceC1573350qw6, int i2, Function0<Integer> function0, Function1<? super C959550ay6, Unit> failBack, InterfaceC1573060qvd<AwemeRawAd> interfaceC1573060qvd) {
        AwemeRawAd awemeRawAdLIZIZ;
        int size;
        String uid;
        Map<String, Object> linkedHashMap = map;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(failBack, "failBack");
        String webUrl = null;
        if (fragment == null || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return null;
        }
        AdLynxCardManager adLynxCardManager = LIZ;
        List<AdLynxContainerModel> adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        adLynxCardManager.getClass();
        AdLynxContainerModel adLynxContainerModelLJI = LJI(i, adLynxContainerModel);
        if (adLynxContainerModelLJI == null) {
            return null;
        }
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        User author = aweme.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str = uid;
        }
        boolean zLJJJ = CommonAdDataBaseUtils.LJJJ(aweme);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C21403418ij.LIZIZ(aid, linkedHashMap);
        C1566190qkY c1566190qkYLIZIZ = LIZIZ(refer, aweme, linkedHashMap);
        C1566280qkh c1566280qkhLIZJ = LIZJ(aweme, 40001, LJIIIIZZ(i), z);
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        boolean zLJIIJ = AwemeRawAdExtensions.LJIIJ(aweme);
        Bundle bundleLJI = FeedAdHybridDataPreloadServiceImpl.LJIILIIL().LJI(aweme);
        if (bundleLJI == null) {
            bundleLJI = LIZ(aweme);
        }
        Bundle bundleLJIIL = FeedAdHybridDataPreloadServiceImpl.LJIILIIL().LJIIL(aweme);
        if (bundleLJIIL == null) {
            Context context = fragment.getContext();
            IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                webUrl = awemeRawAdLIZIZ2.getWebUrl();
            }
            bundleLJIIL = iAdContainerServiceLIZ.LJIIIIZZ(context, aweme, webUrl);
        }
        return new C1566260qkf(fragment, containerView, aid, str, size, zLJIIJ ? 1 : 0, c1566190qkYLIZIZ, c1566280qkhLIZJ, adLynxContainerModelLJI, new IBridgeMethodProvider() { // from class: X.0ql8
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                C215288197b c215288197b = C215288197b.LIZIZ;
                return CollectionsKt___CollectionsKt.plus((Collection) c215288197b.LIZ(providerFactory), (Iterable) c215288197b.LJFF(providerFactory));
            }
        }, bundleLJI, interfaceC1573350qw6, zLJJJ, failBack, new AdLynxCardManager$transformModel$1(adLynxCardManager), new AdLynxCardManager$transformModel$2(adLynxCardManager), i2, awemeRawAdLIZIZ.getWebUrl(), awemeRawAdLIZIZ, bundleLJIIL, contextProviderFactory, function0, interfaceC1573060qvd);
    }
}
