package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import O.O;
import X.C1002490c5M;
import X.C1002590c5W;
import X.C1006140cBF;
import X.C441201gt;
import X.C547560LSt;
import X.C966850b9s;
import X.C972830bJW;
import X.C973460bKX;
import X.C976320bP9;
import X.C981940bYD;
import X.C989900bl3;
import X.C990220blZ;
import X.C990340bll;
import X.C993790brK;
import X.C995620buH;
import X.C996910bwM;
import X.C997120bwh;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.experiment.RefreshBanCacheSetting;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.locallife.aweme.groupon.struct.SizeStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.Config;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceSetting;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2CacheConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedCacheLogicalOpt;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2FeedCacheManager {
    public static final C972830bJW<NearbyC2FeedCacheManager> LJIJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(130));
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
    public NearbyC2FeedData<NearbyC2CardData> LJIILIIL;
    public int LJIILJJIL;
    public volatile boolean LJIILL;
    public long LJIILLIIL;
    public final Lazy LJIIZILJ;

    public final boolean LIZJ() {
        return ((Boolean) this.LJIIZILJ.getValue()).booleanValue();
    }

    public final NearbyC2CacheConfig LIZLLL() {
        return (NearbyC2CacheConfig) this.LIZLLL.getValue();
    }

    public final boolean LJFF() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    public final void LIZ() {
        int size;
        Integer numValueOf;
        String aid;
        Collection<NearbyC2CardData> cardList;
        List<ITEM> cardList2;
        NearbyC2CardData nearbyC2CardData;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        List<ITEM> cardList3;
        NearbyC2CardData nearbyC2CardData2;
        Aweme aweme;
        List<ITEM> cardList4;
        synchronized (this) {
            if (this.LJIILL) {
                this.LIZJ = "analyzingCache is analyzing";
                return;
            }
            boolean z = this.LJIIIIZZ.getBoolean("is_cache_feed", false);
            this.LJIIL = z;
            if (!z) {
                this.LIZJ = "analyzingCache cache feed false";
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
                nearbyC2CacheCardFilterConfigSettings.getClass();
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZJ = NearbyC2CacheCardFilterConfigSettings.LIZJ(string2);
                if (nearbyC2FeedDataLIZJ != null) {
                    LJIIIIZZ(nearbyC2FeedDataLIZJ);
                }
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData = this.LJIILIIL;
                if (nearbyC2FeedData != null && (cardList4 = nearbyC2FeedData.getCardList()) != 0) {
                    size = cardList4.size();
                } else {
                    size = 0;
                }
                String cardId = null;
                if (size < LIZLLL().getMinUseCacheNum()) {
                    this.LJIIL = false;
                    this.LJIILL = true;
                    NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData2 = this.LJIILIIL;
                    if (nearbyC2FeedData2 != null && nearbyC2FeedData2.getCardList() != null) {
                        this.LIZJ = "for list length";
                    } else {
                        this.LIZJ = "for list null";
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("analyzingCache:");
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData3 = this.LJIILIIL;
                if (nearbyC2FeedData3 != null) {
                    numValueOf = Integer.valueOf(nearbyC2FeedData3.getRealFeedStartIndex());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" - ");
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData4 = this.LJIILIIL;
                if (nearbyC2FeedData4 != null && (cardList3 = nearbyC2FeedData4.getCardList()) != 0 && (nearbyC2CardData2 = (NearbyC2CardData) cardList3.get(0)) != null && (aweme = nearbyC2CardData2.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(" - ");
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData5 = this.LJIILIIL;
                if (nearbyC2FeedData5 != null && (cardList2 = nearbyC2FeedData5.getCardList()) != 0 && (nearbyC2CardData = (NearbyC2CardData) cardList2.get(0)) != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                    cardId = nearbyC2DynamicCard.getCardId();
                }
                sb.append(cardId);
                StringBuilderCache.release(sb);
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData6 = this.LJIILIIL;
                if (nearbyC2FeedData6 != null && (cardList = nearbyC2FeedData6.getCardList()) != null) {
                    for (NearbyC2CardData nearbyC2CardData3 : cardList) {
                        Aweme aweme2 = nearbyC2CardData3.getAweme();
                        if (aweme2 != null) {
                            C996910bwM.LIZIZ(aweme2);
                            AwemeService.LJIJI().LLIIIZ(aweme2);
                        }
                        NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData3.getNearbyC2DynamicCard();
                        if (nearbyC2DynamicCard2 != null) {
                            LJIIIZ(nearbyC2DynamicCard2);
                            C996910bwM.LIZJ(nearbyC2DynamicCard2, true);
                        }
                    }
                }
                this.LJIILL = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea20", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                if (this.LJIILIIL == null) {
                    this.LJIIL = false;
                }
                this.LJIILL = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("for local data err:");
                sb2.append(th.getMessage());
                this.LIZJ = StringBuilderCache.release(sb2);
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
            if (!LIZJ()) {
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
                if (!TextUtils.equals(C1006140cBF.LIZLLL(this.LIZ), this.LJIIIZ) && LIZLLL().getDisableDataSwitchCity()) {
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
                    C441201gt.LIZ("homepage_prefetch_before_cache", "0", "");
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
                Lazy lazy = NearbyC2FeedCacheLogicalOpt.LIZIZ;
                Integer numLIZIZ = ((C966850b9s) lazy.getValue()).LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == 1 && (sizeStyle == (sizeStyle3 = SizeStyle.SIZE_7) || sizeStyle4 == sizeStyle3)) {
                    this.LIZJ = "七分屏不进行缓存直出";
                    return false;
                }
                Integer numLIZJ = ((C966850b9s) lazy.getValue()).LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 1 && (sizeStyle == (sizeStyle2 = SizeStyle.SIZE_9) || sizeStyle4 == sizeStyle2)) {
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

    public final void LJII(final boolean z) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bYv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                NearbyC2FeedCacheManager nearbyC2FeedCacheManager = this.a;
                boolean z2 = z;
                String str2 = nearbyC2FeedCacheManager.LIZJ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", C979750bUg.LJIIJ(nearbyC2FeedCacheManager.LIZ));
                jSONObject.put("false_reason", str2);
                if (z2) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject.put("has_cache", str);
                jSONObject.put("cache_type", 2);
                jSONObject.put("cache_time", nearbyC2FeedCacheManager.LIZIZ);
                C1002310c54.LIZLLL("nearby_dual_check_cache", jSONObject);
            }
        });
    }

    public final NearbyC2FeedData<NearbyC2CardData> LJ(boolean z) {
        if (z) {
            this.LJIIIIZZ.storeBoolean("is_cache_feed", false);
        }
        if (this.LJIILL) {
            return this.LJIILIIL;
        }
        LIZ();
        return this.LJIILIIL;
    }

    public NearbyC2FeedCacheManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZJ = "";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 222));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 223));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 221));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 225));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 224));
        this.LJIIIIZZ = C1002590c5W.LIZJ(pageType, "nearby_c2_feed_cache");
        this.LJIIJJI = "";
        this.LJIILJJIL = 0;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 220));
    }

    public final void LJIIIZ(NearbyC2DynamicCard nearbyC2DynamicCard) {
        String str;
        List<String> urlList;
        if (LIZLLL().getDeleteExpiredLynxCover()) {
            try {
                List<UrlModel> preloadCovers = nearbyC2DynamicCard.getPreloadCovers();
                Unit unit = null;
                if (preloadCovers != null) {
                    for (UrlModel urlModel : preloadCovers) {
                        if (C996910bwM.LIZ(urlModel)) {
                            String cardData = nearbyC2DynamicCard.getCardData();
                            if (cardData == null) {
                                cardData = "";
                            }
                            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                            nearbyC2DynamicCard.setCardData(NLynxShotHelper.LJIIJ(cardData));
                            new StringBuilder();
                            if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
                                str = urlList.get(0);
                            } else {
                                str = null;
                            }
                            Logger.d("NearbyC2FeedCache", O.C("Lynx的图片资源过期，剔除：", str));
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea20", "remexp1lyim", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJIIIIZZ(NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData) {
        String cardData;
        JsonObject asJsonObject;
        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
        if (GrouponTopToolEntranceExp.LIZIZ(this.LIZ) && C547560LSt.LIZLLL(((Config) GrouponTopToolEntranceSetting.LIZIZ.getValue()).getNeedMoveToolCache(), false)) {
            Collection diamondCacheList = nearbyC2FeedData.getDiamondCacheList();
            if (diamondCacheList != null && !diamondCacheList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (NearbyC2CardData nearbyC2CardData : nearbyC2FeedData.getDiamondCacheList()) {
                    NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
                    if (nearbyC2DynamicCard != null && nearbyC2DynamicCard.getCardType() == 26) {
                        try {
                            NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                            Boolean boolValueOf = null;
                            if (nearbyC2DynamicCard2 != null) {
                                cardData = nearbyC2DynamicCard2.getCardData();
                            } else {
                                cardData = null;
                            }
                            if (cardData != null) {
                                boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) cardData, (CharSequence) "life_tool_entrance", false, 2, (Object) null));
                            }
                            if (C547560LSt.LIZLLL(boolValueOf, false) && (asJsonObject = new JsonParser().parse(cardData).getAsJsonObject()) != null) {
                                asJsonObject.remove("life_tool_entrance");
                                NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard();
                                if (nearbyC2DynamicCard3 != null) {
                                    nearbyC2DynamicCard3.setCardData(asJsonObject.toString());
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("removeToolDataFromMergeCard: ");
                                sb.append(asJsonObject);
                                StringBuilderCache.release(sb);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea20", "remtoodfmercar", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        arrayList.add(nearbyC2CardData);
                    } else {
                        NearbyC2DynamicCard nearbyC2DynamicCard4 = nearbyC2CardData.getNearbyC2DynamicCard();
                        if (nearbyC2DynamicCard4 == null || nearbyC2DynamicCard4.getCardType() != 12) {
                            arrayList.add(nearbyC2CardData);
                        }
                    }
                }
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData2 = new NearbyC2FeedData<>(nearbyC2FeedData.getCardList(), nearbyC2FeedData.isLoadMore(), nearbyC2FeedData.getHasMore(), nearbyC2FeedData.isError(), nearbyC2FeedData.getExtra(), nearbyC2FeedData.getPullType(), nearbyC2FeedData.getServerLatency(), nearbyC2FeedData.isCache(), nearbyC2FeedData.isPreload(), nearbyC2FeedData.getRefreshType(), nearbyC2FeedData.getRealFeedStartIndex(), nearbyC2FeedData.isFromHomepageApi(), arrayList, null);
                nearbyC2FeedData2.setFeedConfig(nearbyC2FeedData.getFeedConfig());
                nearbyC2FeedData2.setFeedControlInfo(nearbyC2FeedData.getFeedControlInfo());
                nearbyC2FeedData2.setAtomicTaskConfig(nearbyC2FeedData.getAtomicTaskConfig());
                nearbyC2FeedData2.setRefreshEvent(nearbyC2FeedData.getRefreshEvent());
                this.LJIILIIL = nearbyC2FeedData2;
                return;
            }
            this.LJIILIIL = nearbyC2FeedData;
            return;
        }
        this.LJIILIIL = nearbyC2FeedData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public final void LIZIZ(boolean z, List<NearbyC2CardData> feedList, List<? extends NearbyC2CardData> list, FeedTabConfig feedTabConfig) {
        String cardData;
        String cardData2;
        Aweme aweme;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyVideoAttribute nearbyVideoAttribute;
        ?? arrayList = list;
        Intrinsics.checkNotNullParameter(feedList, "feedList");
        String strLIZLLL = C1006140cBF.LIZLLL(this.LIZ);
        NearbyC2CacheCardFilterConfigSettings.LIZ.getClass();
        if (!NearbyC2CacheCardFilterConfigSettings.LJI() && strLIZLLL.length() == 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : feedList) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) obj;
            if (nearbyC2CardData != null) {
                Aweme aweme2 = nearbyC2CardData.getAweme();
                if (aweme2 == null || (nearbyVideoAttribute = aweme2.nearbyVideoAttribute) == null || !nearbyVideoAttribute.isNearbyItemCacheDisable()) {
                    NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                    if (nearbyC2DynamicCard2 == null || !nearbyC2DynamicCard2.getCacheDisable()) {
                    }
                }
            }
            if (!LIZLLL().getCacheActiveLive()) {
                if (nearbyC2CardData != null) {
                    aweme = nearbyC2CardData.getAweme();
                } else {
                    aweme = null;
                }
                if (C997120bwh.LIZIZ(aweme) || (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.getCardType() == 7)) {
                }
            }
            arrayList3.add(obj);
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            NearbyC2CardData nearbyC2CardDataCopy = ((NearbyC2CardData) it.next()).copy();
            nearbyC2CardDataCopy.setCache(true);
            arrayList2.add(nearbyC2CardDataCopy);
        }
        if (arrayList2.size() < LIZLLL().getMinUseCacheNum()) {
            return;
        }
        NearbyC2FeedData nearbyC2FeedData = new NearbyC2FeedData(arrayList2, false, true, false, null, 0, null, true, false, null, 1, false, arrayList, feedTabConfig);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLIZ = C990220blZ.LIZ();
        String curUserId = AccountProxyService.userService().getCurUserId();
        String json = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), nearbyC2FeedData);
        this.LJIIIIZZ.storeLong("cache_time", jCurrentTimeMillis);
        this.LJIIIIZZ.storeBoolean("permission", zLIZ);
        this.LJIIIIZZ.storeString("city_code", strLIZLLL);
        this.LJIIIIZZ.storeString("user_id", curUserId);
        this.LJIIIIZZ.storeString("feed_cache_data", json);
        Keva keva = this.LJIIIIZZ;
        RefactorConfig refactorConfig = C990340bll.LIZ;
        keva.storeInt("diamond_version", C990340bll.LIZIZ(this.LIZ));
        if (C995620buH.LJI()) {
            int iLJIIIZ = C995620buH.LJIIIZ();
            List cardList = nearbyC2FeedData.getCardList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : cardList) {
                if (!Intrinsics.areEqual(((NearbyC2CardData) obj2).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                    arrayList4.add(obj2);
                }
            }
            Iterator it2 = arrayList4.subList(0, Math.min(arrayList4.size(), iLJIIIZ)).iterator();
            while (it2.hasNext()) {
                NearbyC2DynamicCard nearbyC2DynamicCard3 = ((NearbyC2CardData) it2.next()).getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard3 != null && (cardData2 = nearbyC2DynamicCard3.getCardData()) != null) {
                    String strHexDigest = Md5Utils.hexDigest(cardData2);
                    C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                    NLynxShotHelper.LIZ(NLynxShotScene.FEED, strHexDigest);
                }
            }
        }
        if (C995620buH.LJ()) {
            if (arrayList == 0) {
                List cardList2 = nearbyC2FeedData.getCardList();
                arrayList = new ArrayList();
                for (Object obj3 : cardList2) {
                    if (Intrinsics.areEqual(((NearbyC2CardData) obj3).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                        arrayList.add(obj3);
                    }
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                NearbyC2DynamicCard nearbyC2DynamicCard4 = ((NearbyC2CardData) it3.next()).getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard4 != null && (cardData = nearbyC2DynamicCard4.getCardData()) != null) {
                    String strHexDigest2 = Md5Utils.hexDigest(cardData);
                    C1002490c5M c1002490c5M2 = NLynxShotHelper.LIZ;
                    NLynxShotHelper.LIZ(NLynxShotScene.DIAMOND, strHexDigest2);
                }
            }
        }
        this.LJIIIIZZ.storeBoolean("is_cache_feed", true);
        this.LJIIIIZZ.storeBoolean("is_cache_from_homepage_api", z);
    }
}
