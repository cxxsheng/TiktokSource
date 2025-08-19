package com.bytedance.locallife.aweme.groupon.basic.utils;

import O.O;
import X.C01AQ;
import X.C1910480zhr;
import X.C23573095k;
import X.C547560LSt;
import X.C973600bKl;
import X.C973850bLA;
import X.C976630bPe;
import X.C976640bPf;
import X.C983370baW;
import X.C983400baZ;
import X.C983410baa;
import X.C989900bl3;
import X.C993790brK;
import X.C996910bwM;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RequesterCheckException;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import com.bytedance.locallife.model.response.exceptions.ApiException;
import com.bytedance.locallife.model.response.exceptions.ApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.FeedImagePrefetchAsyncExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreloadCoverExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2UpdateAwemeSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2CacheCardFilterConfigSettings;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2HomepageCacheScriptStrategy;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.LifeMallFeedInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyExtensionUtils {
    public static final NearbyExtensionUtils LIZ = new NearbyExtensionUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(42));

    public static boolean LJIILIIL() {
        if (C01AQ.LIZ && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return true;
        }
        return false;
    }

    public static int LJFF(Float f) {
        float fFloatValue;
        DslParser dslParser = DslParser.LIZ;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        dslParser.getClass();
        return C23573095k.LIZLLL(MathKt__MathJVMKt.roundToInt(DslParser.LIZJ(fFloatValue)));
    }

    public static String LJIIIIZZ(Throwable th) {
        if (th == null) {
            return null;
        }
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            if (th == null) {
                return null;
            }
            return th.getMessage();
        }
        if (th == null) {
            return null;
        }
        return th.toString();
    }

    public static boolean LJIILJJIL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType != NearbyPageType.TAB_GROUP_BUY && pageType != NearbyPageType.PAGE_GROUP_BUY) {
            return false;
        }
        return true;
    }

    public static final void LIZLLL(List<C976630bPe> list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = ((C976630bPe) obj).LIZIZ();
            if (nearbyC2DynamicCardLIZIZ != null) {
                C996910bwM.LIZJ(nearbyC2DynamicCardLIZIZ, false);
            }
            i = i2;
        }
    }

    public static String LJI(NearbyPageType pageType) {
        C993790brK c993790brKLJIIL;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        String str = null;
        if (C989900bl3.LJIILJJIL(pageType)) {
            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(pageType);
            if (c993790brKLJIIL2 != null) {
                str = c993790brKLJIIL2.LJFF;
            }
            if (str == null) {
                str = "";
            }
            if (str.length() == 0 && ((c993790brKLJIIL = C989900bl3.LJIIL(pageType)) == null || (str = c993790brKLJIIL.LJJIL) == null)) {
                return "";
            }
        }
        return str;
    }

    public static int LJII(Throwable th) {
        if (th instanceof HttpResponseException) {
            HttpResponseException httpResponseException = (HttpResponseException) th;
            if (httpResponseException != null) {
                return httpResponseException.getStatusCode();
            }
            return -1;
        }
        if (th instanceof ApiServerException) {
            ApiException apiException = (ApiException) th;
            if (apiException != null) {
                return apiException.getErrorCode();
            }
            return -1;
        }
        if (th instanceof NetworkErrorException) {
            NetworkErrorException networkErrorException = (NetworkErrorException) th;
            if (networkErrorException != null) {
                return networkErrorException.statusCode;
            }
            return -1;
        }
        if (th instanceof NearbyC2RequesterCheckException) {
            return 1000;
        }
        return -1;
    }

    private final boolean matchExposeData(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\\\*\"expose_raw_data\\\\*\":\\\\*\"[{\\[]").matcher(str).find();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.nea21", "matexp3d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIIIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r5) {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = X.C989900bl3.LJIILIIL(r5)
            r4 = 0
            r3 = 0
            if (r0 == 0) goto L3e
            X.0brK r1 = X.C989900bl3.LJIIL(r5)
            if (r1 == 0) goto L3c
            int r0 = r1.LJJIJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L19:
            int r0 = X.C547560LSt.LIZIZ(r3, r0)
            if (r0 <= 0) goto L2d
            if (r1 == 0) goto L3a
            int r0 = r1.LJJIJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L27:
            int r2 = X.C547560LSt.LIZIZ(r3, r0)
        L2b:
            if (r2 != 0) goto L39
        L2d:
            int r0 = X.C989900bl3.LJII(r5, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r2 = X.C547560LSt.LIZIZ(r3, r0)
        L39:
            return r2
        L3a:
            r0 = r4
            goto L27
        L3c:
            r0 = r4
            goto L19
        L3e:
            r2 = 3
            boolean r0 = X.C1003980c7l.LJIIJJI(r2, r5)
            r1 = 2
            if (r0 == 0) goto L48
            r2 = 2
            return r2
        L48:
            int r0 = X.C012M.LIZ
            if (r0 != r1) goto L58
            X.0brK r0 = X.C989900bl3.LJIIL(r5)
            if (r0 == 0) goto L58
            int r1 = r0.LJJI
            r0 = 1
            if (r1 != r0) goto L58
            return r2
        L58:
            com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LIZ
            int r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIIJJI(r5)
            boolean r0 = X.C1003980c7l.LJIIJJI(r0, r5)
            if (r0 == 0) goto L2d
            int r2 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIIIZ(r5)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils.LJIIIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r7) {
        /*
            r6 = this;
            r5 = 2
            r4 = 0
            r3 = 1
            r2 = 0
            if (r7 == 0) goto L3a
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r7.getNearbyC2DynamicCard()
            if (r0 == 0) goto L1b
            java.lang.String r1 = r0.getCardData()
            if (r1 == 0) goto L1b
            java.lang.String r0 = "\"expose_raw_data\":["
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r5, r4)
            if (r0 != r3) goto L1b
        L1a:
            return r3
        L1b:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r7.getNearbyC2DynamicCard()
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.getCardData()
            if (r1 == 0) goto L30
            java.lang.String r0 = "\"expose_raw_data\":{"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r5, r4)
            if (r0 != r3) goto L30
            return r3
        L30:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r7.getNearbyC2DynamicCard()
            if (r0 == 0) goto L3a
            java.lang.String r4 = r0.getCardData()
        L3a:
            boolean r0 = r6.matchExposeData(r4)
            if (r0 != 0) goto L1a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils.LIZIZ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData):boolean");
    }

    public static List LIZJ(List cardList) {
        String cardId;
        C983400baZ c983410baa;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        ArrayList arrayList = new ArrayList();
        Iterator it = cardList.iterator();
        while (it.hasNext()) {
            C976630bPe c976630bPe = (C976630bPe) it.next();
            Intrinsics.checkNotNullParameter(c976630bPe, "<this>");
            NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = c976630bPe.LIZIZ();
            Object objLIZJ = null;
            if (nearbyC2DynamicCardLIZIZ != null) {
                cardId = nearbyC2DynamicCardLIZIZ.getCardId();
            } else {
                cardId = null;
            }
            int iDoubleValue = 0;
            if (cardId != null && cardId.length() != 0) {
                c983410baa = new C983400baZ();
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ2 = c976630bPe.LIZIZ();
                c983410baa.LIZ = nearbyC2DynamicCardLIZIZ2;
                if (nearbyC2DynamicCardLIZIZ2 != null) {
                    nearbyC2DynamicCardLIZIZ2.setSchema(c976630bPe.LJI());
                }
                NearbyC2DynamicCard nearbyC2DynamicCard = c983410baa.LIZ;
                if (nearbyC2DynamicCard != null) {
                    C1910480zhr c1910480zhrLJIIIIZZ = c976630bPe.LJIIIIZZ();
                    if (c1910480zhrLJIIIIZZ != null) {
                        objLIZJ = c1910480zhrLJIIIIZZ.LIZJ();
                    }
                    Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(objLIZJ));
                    if (doubleOrNull != null) {
                        iDoubleValue = (int) doubleOrNull.doubleValue();
                    }
                    nearbyC2DynamicCard.setPredictHeight(iDoubleValue);
                }
                NearbyC2DynamicCard nearbyC2DynamicCard2 = c983410baa.LIZ;
                if (nearbyC2DynamicCard2 != null) {
                    nearbyC2DynamicCard2.setSubType(c976630bPe.LJIIIZ());
                }
                NearbyC2DynamicCard nearbyC2DynamicCard3 = c983410baa.LIZ;
                if (nearbyC2DynamicCard3 != null) {
                    nearbyC2DynamicCard3.setStyle(c976630bPe.LJIIIIZZ());
                }
            } else {
                DiamondGuideTipVO diamondGuideTipVOLJFF = c976630bPe.LJFF();
                if (diamondGuideTipVOLJFF != null && diamondGuideTipVOLJFF.getContent() != null) {
                    c983410baa = new C983410baa(c976630bPe.LJFF());
                }
            }
            c983410baa.LIZLLL = c976630bPe.LJIIIZ();
            c983410baa.LIZJ = c976630bPe.LJIIIIZZ();
            arrayList.add(c983410baa);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final boolean LIZ(NearbyC2CardData data) {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        String cardData;
        Intrinsics.checkNotNullParameter(data, "data");
        NearbyC2CacheCardFilterConfigSettings.LIZ.getClass();
        if (NearbyC2CacheCardFilterConfigSettings.LJI()) {
            return true;
        }
        if (!Intrinsics.areEqual(data.getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType()) || (nearbyC2DynamicCard = data.getNearbyC2DynamicCard()) == null || (numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardType())) == null || ((numValueOf.intValue() != 12 && numValueOf.intValue() != 6 && numValueOf.intValue() != 26 && numValueOf.intValue() != 27 && (numValueOf.intValue() != 14 || !ActivityResourceOptExp.LIZIZ())) || LIZIZ(data))) {
            return false;
        }
        if (!((Boolean) NearbyC2HomepageCacheScriptStrategy.LIZ.getValue()).booleanValue() || (nearbyC2DynamicCard2 = data.getNearbyC2DynamicCard()) == null || (cardData = nearbyC2DynamicCard2.getCardData()) == null || !StringsKt__StringsKt.contains$default((CharSequence) cardData, (CharSequence) "\"operate_config\":[", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "检查是否还有使用")
    public static HashMap LJIIJ(int i, JSONObject jsonParam) {
        Intrinsics.checkNotNullParameter(jsonParam, "jsonParam");
        try {
            JSONObject jSONObjectOptJSONObject = jsonParam.optJSONObject("globalTrackParams");
            if (jSONObjectOptJSONObject != null) {
                NearbyExtensionUtils nearbyExtensionUtils = LIZ;
                return LJIIJJI(i, jSONObjectOptJSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.nea21", "gnatmparfor4j", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyExtension", O.C("getNativeMobParamFormJson error. ", th.getMessage()));
        }
        return new HashMap();
    }

    public static C973850bLA LJ(C973600bKl c973600bKl, NearbyPageType pageType) {
        RefreshType refreshType;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (c973600bKl != null) {
            refreshType = c973600bKl.LIZIZ;
        } else {
            refreshType = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, Integer.valueOf(C989900bl3.LJII(pageType, refreshType)));
        String strLIZ = "";
        if (!C989900bl3.LJIILJJIL(pageType)) {
            str = "";
            str2 = "";
            str3 = "";
        } else {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
            if (c993790brKLJIIL == null) {
                str2 = "";
                str = "";
                str3 = "";
            } else {
                str2 = c993790brKLJIIL.LJJIJIIJI;
                if (str2 == null) {
                    str2 = "";
                }
                str = c993790brKLJIIL.LJ;
                if (str == null) {
                    str = "";
                }
                str3 = c993790brKLJIIL.LIZLLL;
                if (str3 == null) {
                    str3 = "";
                }
                if (str.length() == 0 && (str = c993790brKLJIIL.LJJIJLIJ) == null) {
                    str = "";
                }
            }
            strLIZ = C989900bl3.LIZ(pageType);
        }
        return new C973850bLA(iLIZIZ, str, str2, strLIZ, str3);
    }

    public static HashMap LJIIJJI(int i, JSONObject jsonParam) {
        Intrinsics.checkNotNullParameter(jsonParam, "jsonParam");
        HashMap map = new HashMap();
        try {
            if (jsonParam.has("common")) {
                map.putAll((HashMap) GsonUtil.fromJson(jsonParam.optString("common"), (Class) new HashMap().getClass()));
            }
            if (jsonParam.has(String.valueOf(i))) {
                map.putAll((HashMap) GsonUtil.fromJson(jsonParam.optString(String.valueOf(i)), (Class) new HashMap().getClass()));
                return map;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.nea21", "gnatparfor4j", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyExtension", O.C("getNativeParamFormJson error. ", th.getMessage()));
        }
        return map;
    }

    public static List LJIILL(int i, final List cardList) {
        Integer numLJ;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        ArrayList arrayList = new ArrayList();
        NearbyLynxImageMemoryPreloadExp.LIZ.getClass();
        if ((NearbyLynxImageMemoryPreloadExp.LIZ() && (numLIZJ = NearbyLynxImageMemoryPreloadExp.LIZIZ().LIZJ()) != null && numLIZJ.intValue() == 1) || i != 2) {
            if (NearbyLynxImageMemoryPreloadExp.LIZ() && (numLJ = NearbyLynxImageMemoryPreloadExp.LIZIZ().LJ()) != null && numLJ.intValue() == 1) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0baY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyExtensionUtils.LIZLLL(cardList);
                    }
                });
            } else {
                LIZLLL(cardList);
            }
        }
        int i2 = 0;
        for (Object obj : cardList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NearbyC2CardData nearbyC2CardDataLIZ = C983370baW.LIZ((C976630bPe) obj, Integer.valueOf(i), false);
            if (nearbyC2CardDataLIZ != null) {
                arrayList.add(nearbyC2CardDataLIZ);
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static void LJIILLIIL(String str, List list) {
        if (list != null && list.size() != 0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Aweme awemeLLIIIZ = (Aweme) list.get(i);
                if (awemeLLIIIZ != null) {
                    awemeLLIIIZ.setRequestId(str);
                    if (!awemeLLIIIZ.isLive() || awemeLLIIIZ.isAd()) {
                        if (((Boolean) NearbyC2UpdateAwemeSetting.LIZ.getValue()).booleanValue()) {
                            awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ);
                            if (awemeLLIIIZ == null) {
                            }
                        } else {
                            AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ);
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append(7);
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), str);
                        list.set(i, awemeLLIIIZ);
                    } else {
                        IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(awemeLLIIIZ.getAid());
                        sb2.append(7);
                        iRequestIdServiceLJ2.LIZJ(i, StringBuilderCache.release(sb2), str);
                        list.set(i, awemeLLIIIZ);
                    }
                }
            }
        }
    }

    @Deprecated(message = "同城双列使用数据转换方法")
    public static List LJIIL(NearbyFeedItemList nearbyFeedItemList, int i, boolean z) throws NumberFormatException {
        int size;
        int cardIndex;
        long j;
        String awemeId;
        boolean z2;
        C976640bPf c976640bPf;
        String aid;
        String cardId;
        Object objLIZJ;
        int iDoubleValue;
        Intrinsics.checkNotNullParameter(nearbyFeedItemList, "nearbyFeedItemList");
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response back with ");
        List<NearbyC2DynamicCard> dynamicCardList = nearbyFeedItemList.getDynamicCardList();
        if (dynamicCardList != null) {
            size = dynamicCardList.size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append("个异形卡");
        StringBuilderCache.release(sb);
        List<NearbyC2DynamicCard> dynamicCardList2 = nearbyFeedItemList.getDynamicCardList();
        if (dynamicCardList2 != null) {
            for (final NearbyC2DynamicCard nearbyC2DynamicCard : dynamicCardList2) {
                if (TextUtils.isEmpty(nearbyC2DynamicCard.getAwemeId()) && TextUtils.isEmpty(nearbyC2DynamicCard.getCardId())) {
                    nearbyC2DynamicCard.setCardId(UUID.randomUUID().toString());
                }
                if (!TextUtils.isEmpty(nearbyC2DynamicCard.getAwemeId())) {
                    String awemeId2 = nearbyC2DynamicCard.getAwemeId();
                    if (awemeId2 != null) {
                        map.put(awemeId2, nearbyC2DynamicCard);
                    }
                } else if (!TextUtils.isEmpty(nearbyC2DynamicCard.getCardId()) && (cardId = nearbyC2DynamicCard.getCardId()) != null) {
                    map.put(cardId, nearbyC2DynamicCard);
                }
                Runnable runnable = new Runnable() { // from class: X.0Lin
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<UrlModel> preloadCovers = nearbyC2DynamicCard.getPreloadCovers();
                        if (preloadCovers != null) {
                            Iterator<T> it = preloadCovers.iterator();
                            while (it.hasNext()) {
                                Lighten.load(C2227308hI.LIZ((UrlModel) it.next())).loadBitmap();
                            }
                        }
                    }
                };
                C1910480zhr style = nearbyC2DynamicCard.getStyle();
                if (style != null) {
                    objLIZJ = style.LIZJ();
                } else {
                    objLIZJ = null;
                }
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(objLIZJ));
                if (doubleOrNull != null) {
                    iDoubleValue = (int) doubleOrNull.doubleValue();
                } else {
                    iDoubleValue = 0;
                }
                nearbyC2DynamicCard.setPredictHeight(iDoubleValue);
                if (((Boolean) FeedImagePrefetchAsyncExperiment.LIZ.getValue()).booleanValue()) {
                    ThreadPoolHelper.getIOExecutor().execute(runnable);
                } else {
                    runnable.run();
                }
            }
        }
        List<Aweme> items = nearbyFeedItemList.getItems();
        if (items != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : items) {
                if (!((Aweme) obj).isVS()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final Aweme aweme = (Aweme) next;
                NearbyC2CardData nearbyC2CardData = new NearbyC2CardData();
                nearbyC2CardData.setAweme(aweme);
                Aweme aweme2 = nearbyC2CardData.getAweme();
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    nearbyC2CardData.setNearbyC2DynamicCard((NearbyC2DynamicCard) map.get(aid));
                    map.remove(aid);
                }
                if (i != 0 || z) {
                    nearbyC2CardData.setFirstPull(false);
                }
                nearbyC2CardData.setLatestImpressionTransportInfo(aweme.grouponLatestImpressionTransportInfo);
                nearbyC2CardData.setCardFrameAttr(nearbyFeedItemList.getFeedFrameAttrsList().get(i2));
                try {
                    Map<Integer, C976640bPf> feedShowStyleList = nearbyFeedItemList.getFeedShowStyleList();
                    if (feedShowStyleList != null) {
                        c976640bPf = feedShowStyleList.get(Integer.valueOf(i2));
                    } else {
                        c976640bPf = null;
                    }
                    nearbyC2CardData.setShowStyle(c976640bPf);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.nea21", "gneac2li", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                arrayList.add(nearbyC2CardData);
                if (((Boolean) NearbyC2PreloadCoverExperiment.LIZ.getValue()).booleanValue()) {
                    Runnable runnable2 = new Runnable() { // from class: X.0bwO
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r6 = this;
                                com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1
                                if (r5 != 0) goto L14
                                X.0cCT r0 = X.C1006900cCT.LIZLLL
                            L6:
                                com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LIZ
                                X.08hE r0 = X.C2227308hI.LIZ(r0)
                                com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r0)
                                r0.loadBitmap()
                                return
                            L14:
                                com.ss.android.ugc.aweme.feed.model.Video r4 = r5.getVideo()
                                if (r4 != 0) goto L1d
                                X.0cCT r0 = X.C1006900cCT.LIZLLL
                                goto L6
                            L1d:
                                com.ss.android.ugc.aweme.base.model.UrlModel r3 = r4.wannaCover
                                if (r3 != 0) goto L25
                                com.ss.android.ugc.aweme.base.model.UrlModel r3 = r4.getCover()
                            L25:
                                r2 = 0
                                if (r3 == 0) goto L4c
                                java.lang.Integer r0 = r3.getWidth()
                                if (r0 == 0) goto L5a
                                int r1 = r0.intValue()
                            L32:
                                java.lang.Integer r0 = r3.getHeight()
                                if (r0 == 0) goto L3c
                                int r2 = r0.intValue()
                            L3c:
                                if (r1 <= 0) goto L4c
                                if (r2 <= 0) goto L4c
                                com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra r0 = r5.getHangoutClientExtra()
                                if (r0 == 0) goto L54
                                com.ss.android.ugc.aweme.feed.model.hangout.HangoutPublishInfo r0 = r0.LJFF()
                                if (r0 == 0) goto L54
                            L4c:
                                int r1 = r4.getWidth()
                                int r2 = r4.getHeight()
                            L54:
                                X.0cCT r0 = new X.0cCT
                                r0.<init>(r1, r3, r2)
                                goto L6
                            L5a:
                                r1 = 0
                                if (r3 == 0) goto L3c
                                goto L32
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC996930bwO.run():void");
                        }
                    };
                    if (((Boolean) FeedImagePrefetchAsyncExperiment.LIZ.getValue()).booleanValue()) {
                        ThreadPoolHelper.getIOExecutor().execute(runnable2);
                    } else {
                        runnable2.run();
                    }
                }
                i2 = i3;
            }
        }
        List<NearbyC2DynamicCard> dynamicCardList3 = nearbyFeedItemList.getDynamicCardList();
        if (dynamicCardList3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : dynamicCardList3) {
                NearbyC2DynamicCard nearbyC2DynamicCard2 = (NearbyC2DynamicCard) obj2;
                if (nearbyC2DynamicCard2 != null) {
                    awemeId = nearbyC2DynamicCard2.getAwemeId();
                } else {
                    awemeId = null;
                }
                if (!TextUtils.isEmpty(awemeId) && nearbyC2DynamicCard2.getRenderType() != 1001) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it2 = arrayList3.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NearbyC2DynamicCard nearbyC2DynamicCard3 = (NearbyC2DynamicCard) next2;
                if (nearbyC2DynamicCard3 != null) {
                    cardIndex = nearbyC2DynamicCard3.getCardIndex();
                } else {
                    cardIndex = -1;
                }
                if (cardIndex >= 0) {
                    NearbyC2CardData nearbyC2CardData2 = new NearbyC2CardData();
                    Aweme aweme3 = new Aweme();
                    aweme3.setAid(nearbyC2DynamicCard3.getCardId());
                    Room room = new Room();
                    String roomId = nearbyC2DynamicCard3.getRoomId();
                    if (roomId != null) {
                        j = Long.parseLong(roomId);
                    } else {
                        j = 0;
                    }
                    room.setId(j);
                    aweme3.setLiveRoom(room);
                    aweme3.lifeMallFeedInfo = new LifeMallFeedInfo(Integer.valueOf(nearbyC2DynamicCard3.getCardIndex()), nearbyC2DynamicCard3.getAbsoluteIndex());
                    nearbyC2CardData2.setAweme(aweme3);
                    nearbyC2CardData2.setNearbyC2DynamicCard(nearbyC2DynamicCard3);
                    nearbyC2CardData2.setLatestImpressionTransportInfo(nearbyC2DynamicCard3.getLatestImpressionTransportInfo());
                    if (i != 0) {
                        nearbyC2CardData2.setFirstPull(false);
                    }
                    nearbyC2CardData2.setCardStyle(nearbyC2DynamicCard3.getStyle());
                    nearbyC2CardData2.setCardSubType(nearbyC2DynamicCard3.getSubType());
                    nearbyC2CardData2.setCardFrameAttr(nearbyFeedItemList.getDynamicCardFrameAttrsList().get(i4));
                    arrayList.add(nearbyC2CardData2);
                }
                i4 = i5;
            }
        }
        return arrayList;
    }
}
