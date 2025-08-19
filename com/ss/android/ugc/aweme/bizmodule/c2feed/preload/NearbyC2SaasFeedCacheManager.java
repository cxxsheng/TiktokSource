package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import X.C1002490c5M;
import X.C1002590c5W;
import X.C1006140cBF;
import X.C441201gt;
import X.C966850b9s;
import X.C969100bDV;
import X.C972830bJW;
import X.C973450bKW;
import X.C973460bKX;
import X.C975310bNW;
import X.C975320bNX;
import X.C976320bP9;
import X.C981940bYD;
import X.C989900bl3;
import X.C990220blZ;
import X.C990340bll;
import X.C993790brK;
import X.C995620buH;
import X.C995640buJ;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import com.bytedance.locallife.aweme.groupon.experiment.RefreshBanCacheSetting;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.locallife.aweme.groupon.struct.SizeStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2CacheConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedCacheLogicalOpt;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2SaasFeedCacheManager {
    public static final C972830bJW<NearbyC2SaasFeedCacheManager> LJIJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(135));
    public final NearbyPageType LIZ;
    public long LIZIZ;
    public volatile String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Keva LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public GrouponCacheSaasData LJIILIIL;
    public int LJIILJJIL;
    public volatile boolean LJIILL;
    public long LJIILLIIL;
    public final Lazy LJIIZILJ;

    public final boolean LIZLLL() {
        return ((Boolean) this.LJIIZILJ.getValue()).booleanValue();
    }

    public final NearbyC2CacheConfig LJ() {
        return (NearbyC2CacheConfig) this.LIZLLL.getValue();
    }

    public final void LIZ() {
        Object objCreateFailure;
        int size;
        String str;
        GuessLikeNode guessLikeNode;
        synchronized (this) {
            if (this.LJIILL) {
                return;
            }
            boolean z = this.LJIIIIZZ.getBoolean("is_cache_feed", false);
            this.LJIIL = z;
            if (!z) {
                this.LJIILL = true;
                return;
            }
            this.LJIILLIIL = this.LJIIIIZZ.getLong("cache_time", 0L);
            this.LJIIIZ = this.LJIIIIZZ.getString("city_code", "");
            String string = this.LJIIIIZZ.getString("user_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.LJIIJJI = string;
            this.LJIIJ = this.LJIIIIZZ.getBoolean("permission", false);
            this.LJIILJJIL = this.LJIIIIZZ.getInt("diamond_version", -1);
            try {
                NearbyC2CacheCardFilterConfigSettings nearbyC2CacheCardFilterConfigSettings = NearbyC2CacheCardFilterConfigSettings.LIZ;
                String string2 = this.LJIIIIZZ.getString("feed_cache_data", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String strLIZJ = LIZJ(string2);
                nearbyC2CacheCardFilterConfigSettings.getClass();
                GrouponCacheSaasData grouponCacheSaasDataLIZLLL = NearbyC2CacheCardFilterConfigSettings.LIZLLL(strLIZJ);
                this.LJIILIIL = grouponCacheSaasDataLIZLLL;
                if (grouponCacheSaasDataLIZLLL == null) {
                    this.LJIIL = false;
                    this.LJIILL = true;
                    this.LIZJ = "for local data null";
                    return;
                }
                try {
                    objCreateFailure = C975310bNW.LIZIZ(grouponCacheSaasDataLIZLLL.getSaasFeedData());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea10", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                C975320bNX saasFeedData = null;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                List list = (List) objCreateFailure;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (size < LJ().getMinUseCacheNum()) {
                    this.LJIIL = false;
                    this.LJIILL = true;
                    this.LIZJ = "for list length";
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("analyzingCache: ");
                if (list == null || (guessLikeNode = (GuessLikeNode) list.get(0)) == null) {
                    str = null;
                } else {
                    str = guessLikeNode.LJIIIIZZ;
                }
                sb.append(str);
                sb.append(' ');
                StringBuilderCache.release(sb);
                try {
                    GrouponCacheSaasData grouponCacheSaasData = this.LJIILIIL;
                    if (grouponCacheSaasData != null && grouponCacheSaasData.getSaasFeedData() != null) {
                        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
                        if (GuessLikePerfManager.LIZIZ() != null) {
                            C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
                            String strLIZIZ = GuessLikePerfManager.LIZIZ();
                            Intrinsics.checkNotNull(strLIZIZ);
                            LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(strLIZIZ);
                            if (lifeMallPreloadCoverExpLIZ != null && lifeMallPreloadCoverExpLIZ.LIZ()) {
                                String strLIZIZ2 = GuessLikePerfManager.LIZIZ();
                                Intrinsics.checkNotNull(strLIZIZ2);
                                LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ2 = C973450bKW.LIZ(strLIZIZ2);
                                if (lifeMallPreloadCoverExpLIZ2 != null) {
                                    GrouponCacheSaasData grouponCacheSaasData2 = this.LJIILIIL;
                                    if (grouponCacheSaasData2 != null) {
                                        saasFeedData = grouponCacheSaasData2.getSaasFeedData();
                                    }
                                    lifeMallPreloadCoverExpLIZ2.LIZJ(saasFeedData, true, false);
                                }
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.c2.pre1.nea10", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                this.LJIILL = true;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.bi.c2.pre1.nea10", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                if (this.LJIILIIL == null) {
                    this.LJIIL = false;
                }
                this.LJIILL = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("for local data err:");
                sb2.append(th3.getMessage());
                this.LIZJ = StringBuilderCache.release(sb2);
                Ensure.ensureNotReachHere(th3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJI() {
        boolean z;
        FragmentActivity fragmentActivity;
        SizeStyle sizeStyle;
        int i;
        Integer[] numArrLIZ;
        SizeStyle sizeStyle2;
        SizeStyle sizeStyle3;
        NearbyOpenSubPageStruct nearbyOpenSubPageStruct;
        NearbyHalfScreenStruct halfScreen;
        MutableLiveData mutableLiveData;
        synchronized (this) {
            if (!LIZLLL()) {
                return false;
            }
            NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.LIZ);
            if (nearbyUndertakePerfOptManagerLIZ != null && nearbyUndertakePerfOptManagerLIZ.LJIIJ()) {
                this.LIZJ = "half page disable use cache";
                return false;
            }
            if (!this.LJIILL) {
                LIZ();
            }
            if (this.LJIIL && this.LJIILIIL != null) {
                this.LIZIZ = System.currentTimeMillis() - this.LJIILLIIL;
                NearbyC2CacheCardFilterConfigSettings.LIZ.getClass();
                if (NearbyC2CacheCardFilterConfigSettings.LIZ() <= 0) {
                    if (this.LIZIZ > ((Number) this.LJI.getValue()).longValue()) {
                        z = true;
                    }
                    z = false;
                } else if ((this.LIZIZ / 1000) / 3600 > NearbyC2CacheCardFilterConfigSettings.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                SizeStyle sizeStyle4 = null;
                if (z) {
                    this.LJIIL = false;
                    this.LJIILIIL = null;
                    this.LIZJ = "for cache time out";
                    return false;
                }
                if (!TextUtils.equals(C1006140cBF.LIZLLL(this.LIZ), this.LJIIIZ) && LJ().getDisableDataSwitchCity()) {
                    this.LIZJ = "for city code change";
                    return false;
                }
                if (this.LJIIJ != C990220blZ.LIZ()) {
                    this.LIZJ = "for location permission change";
                    return false;
                }
                if (!TextUtils.equals(AccountProxyService.userService().getCurUserId(), this.LJIIJJI)) {
                    this.LIZJ = "for user changed";
                    return false;
                }
                int i2 = this.LJIILJJIL;
                RefactorConfig refactorConfig = C990340bll.LIZ;
                if (i2 != C990340bll.LIZIZ(this.LIZ)) {
                    this.LIZJ = "diamond_version_miss";
                    return false;
                }
                Activity mainActivity = ActivityStack.getMainActivity();
                if (mainActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) mainActivity;
                } else {
                    fragmentActivity = null;
                }
                C976320bP9 c976320bP9LIZ = C981940bYD.LIZ(fragmentActivity, this.LIZ);
                if (((Boolean) RefreshBanCacheSetting.LIZ.getValue()).booleanValue() && c976320bP9LIZ != null && (mutableLiveData = c976320bP9LIZ.b) != null && ((C973460bKX) mutableLiveData.getValue()) != null) {
                    C441201gt.LIZ("homepage_prefetch_before_cache", ProfileManager.VERSION, "");
                    this.LIZJ = "prefetch data received";
                    return false;
                }
                NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZ);
                if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                    sizeStyle = halfScreen.getSizeStyle();
                } else {
                    sizeStyle = null;
                }
                NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.LIZ);
                if (nearbyOpenSubPageHandlerLJIIJ != null && (nearbyOpenSubPageStruct = nearbyOpenSubPageHandlerLJIIJ.LIZ) != null) {
                    sizeStyle4 = nearbyOpenSubPageStruct.getSizeStyle();
                }
                C995640buJ c995640buJ = C995620buH.LIZ;
                boolean zLJIIL = C995620buH.LJIIL(this.LIZ);
                Lazy lazy = NearbyC2FeedCacheLogicalOpt.LIZIZ;
                Integer numLIZIZ = ((C966850b9s) lazy.getValue()).LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == 1 && ((sizeStyle == (sizeStyle3 = SizeStyle.SIZE_7) || sizeStyle4 == sizeStyle3) && !zLJIIL)) {
                    this.LIZJ = "七分屏不进行缓存直出";
                    return false;
                }
                Integer numLIZJ = ((C966850b9s) lazy.getValue()).LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 1 && ((sizeStyle == (sizeStyle2 = SizeStyle.SIZE_9) || sizeStyle4 == sizeStyle2) && !zLJIIL)) {
                    this.LIZJ = "九分屏不进行缓存直出";
                    return false;
                }
                C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.LIZ);
                if (c993790brKLJIIL != null) {
                    i = c993790brKLJIIL.LJJIJ;
                } else {
                    i = 0;
                }
                int iMax = Math.max(i, 0);
                Integer numValueOf = Integer.valueOf(iMax);
                if (numValueOf != null && (numArrLIZ = ((C966850b9s) lazy.getValue()).LIZ()) != null && ArraysKt___ArraysKt.contains(numArrLIZ, numValueOf)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("特殊引流场景【");
                    sb.append(iMax);
                    sb.append("】不进行缓存直出");
                    this.LIZJ = StringBuilderCache.release(sb);
                    return false;
                }
                if (!GrouponPythiaPerfMarkExperiment.LIZ("groupon_cache_render")) {
                    return true;
                }
                this.LIZJ = "设备性能较差，不进行缓存直出";
                return false;
            }
            this.LIZJ = "none data";
            return false;
        }
    }

    public final GrouponCacheSaasData LJFF(boolean z) {
        if (z) {
            this.LJIIIIZZ.storeBoolean("is_cache_feed", false);
        }
        if (this.LJIILL) {
            return this.LJIILIIL;
        }
        LIZ();
        return this.LJIILIIL;
    }

    public NearbyC2SaasFeedCacheManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZJ = "";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 236));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 237));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 235));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 239));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 238));
        this.LJIIIIZZ = C1002590c5W.LIZJ(pageType, "nearby_c2_saas_feed_cache");
        this.LJIIJJI = "";
        this.LJIILJJIL = 0;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 234));
    }

    public static String LIZJ(String str) {
        JsonArray asJsonArray;
        JsonElement jsonElement;
        long asLong;
        JsonElement jsonElement2;
        JsonElement next;
        JsonObject asJsonObject;
        int asInt;
        String asString;
        long asLong2;
        JsonObject asJsonObject2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        try {
            if (!ActivityResourceOptExp.LIZIZ()) {
                return str;
            }
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            JsonObject asJsonObject3 = new JsonParser().parse(str).getAsJsonObject();
            JsonParser jsonParser = new JsonParser();
            if (asJsonObject3 != null) {
                asJsonArray = asJsonObject3.getAsJsonArray("diamondCacheList");
            } else {
                asJsonArray = null;
            }
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        JsonObject asJsonObject4 = next.getAsJsonObject();
                        if (asJsonObject4 != null) {
                            asJsonObject = asJsonObject4.getAsJsonObject("nearbyC2DynamicCard");
                        } else {
                            asJsonObject = null;
                        }
                        boolean z = false;
                        if (asJsonObject != null && (jsonElement5 = asJsonObject.get("card_type")) != null) {
                            asInt = jsonElement5.getAsInt();
                        } else {
                            asInt = 0;
                        }
                        if (asJsonObject == null || (jsonElement4 = asJsonObject.get("card_data")) == null) {
                            asString = null;
                        } else {
                            asString = jsonElement4.getAsString();
                        }
                        JsonElement jsonElement6 = jsonParser.parse(asString);
                        if (jsonElement6 != null && (asJsonObject2 = jsonElement6.getAsJsonObject()) != null && (jsonElement3 = asJsonObject2.get("activity_expire_time")) != null) {
                            asLong2 = jsonElement3.getAsLong();
                        } else {
                            asLong2 = 0;
                        }
                        if (asInt == 14 && seconds >= asLong2) {
                            z = true;
                        }
                        if (z) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                jsonElement = next;
            } else {
                jsonElement = null;
            }
            if (jsonElement != null) {
                asJsonArray.remove(jsonElement);
                asJsonObject3.remove("diamondCacheList");
                asJsonObject3.add("diamondCacheList", asJsonArray);
            }
            JsonObject asJsonObject5 = asJsonObject3.getAsJsonObject("tabActivityBackground");
            if (asJsonObject5 != null && (jsonElement2 = asJsonObject5.get("activity_expire_time")) != null) {
                asLong = jsonElement2.getAsLong();
            } else {
                asLong = 0;
            }
            if (seconds > asLong) {
                asJsonObject3.remove("tabActivityBackground");
            }
            String string = asJsonObject3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea10", "filterExpiredActivityRes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public final void LIZIZ(C975320bNX feedData, List<? extends NearbyC2CardData> list, FeedTabConfig feedTabConfig, TabActivityBgStruct tabActivityBgStruct, NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig) {
        Object obj;
        String cardData;
        List listSortedWith;
        List listSubList;
        Object obj2;
        String str;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(feedData, "feedData");
        String strLIZLLL = C1006140cBF.LIZLLL(this.LIZ);
        NearbyC2CacheCardFilterConfigSettings.LIZ.getClass();
        if (!NearbyC2CacheCardFilterConfigSettings.LJI() && strLIZLLL.length() == 0) {
            return;
        }
        try {
            List listLIZIZ = C975310bNW.LIZIZ(feedData);
            if (listLIZIZ != null) {
                arrayList = new ArrayList();
                for (Object obj3 : listLIZIZ) {
                    if (((GuessLikeNode) obj3).LIZ() == null || (!r0.LIZ())) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                arrayList = null;
            }
            Result.m1866constructorimpl(arrayList);
            obj = arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea10", "cac2fed", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj4 = obj;
        if (zM1872isFailureimpl) {
            obj4 = null;
        }
        List list2 = (List) obj4;
        if (list2 != null && list2.size() >= LJ().getMinUseCacheNum()) {
            GrouponCacheSaasData grouponCacheSaasData = new GrouponCacheSaasData(feedData, list, feedTabConfig, tabActivityBgStruct, nearbyC2SearchStyleConfig);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zLIZ = C990220blZ.LIZ();
            String curUserId = AccountProxyService.userService().getCurUserId();
            Gson gson = GsonHolder.LIZIZ().getGson();
            this.LJIIIIZZ.storeLong("cache_time", jCurrentTimeMillis);
            this.LJIIIIZZ.storeBoolean("permission", zLIZ);
            this.LJIIIIZZ.storeString("city_code", strLIZLLL);
            this.LJIIIIZZ.storeString("user_id", curUserId);
            this.LJIIIIZZ.storeString("feed_cache_data", GsonProtectorUtils.toJson(gson, grouponCacheSaasData));
            Keva keva = this.LJIIIIZZ;
            RefactorConfig refactorConfig = C990340bll.LIZ;
            keva.storeInt("diamond_version", C990340bll.LIZIZ(this.LIZ));
            if (C995620buH.LJI()) {
                int iLJIIIZ = C995620buH.LJIIIZ();
                final AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(136);
                List listLIZIZ2 = C975310bNW.LIZIZ(feedData);
                if (listLIZIZ2 != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZIZ2, new Comparator() { // from class: X.02BY
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        int iIntValue;
                        Integer num = (Integer) aFLambdaS381S0000000_23.invoke(t2);
                        int iIntValue2 = 0;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        Integer num2 = (Integer) aFLambdaS381S0000000_23.invoke(t3);
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        }
                        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
                    }
                })) != null && (listSubList = listSortedWith.subList(0, Math.min(listSortedWith.size(), iLJIIIZ))) != null) {
                    Iterator it = listSubList.iterator();
                    while (it.hasNext()) {
                        Map<String, Object> mapLIZIZ = ((GuessLikeNode) it.next()).LIZIZ();
                        if (mapLIZIZ != null) {
                            obj2 = mapLIZIZ.get("card_rawdata");
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                            String strHexDigest = Md5Utils.hexDigest(str);
                            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                            NLynxShotHelper.LIZ(NLynxShotScene.FEED, strHexDigest);
                        }
                    }
                }
            }
            if (C995620buH.LJ() && list != null) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    NearbyC2DynamicCard nearbyC2DynamicCard = ((NearbyC2CardData) it2.next()).getNearbyC2DynamicCard();
                    if (nearbyC2DynamicCard != null && (cardData = nearbyC2DynamicCard.getCardData()) != null) {
                        String strHexDigest2 = Md5Utils.hexDigest(cardData);
                        C1002490c5M c1002490c5M2 = NLynxShotHelper.LIZ;
                        NLynxShotHelper.LIZ(NLynxShotScene.DIAMOND, strHexDigest2);
                    }
                }
            }
            this.LJIIIIZZ.storeBoolean("is_cache_feed", true);
        }
    }
}
