package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC922680a0d;
import X.AbstractC988070bi6;
import X.AbstractC992160boh;
import X.C09HB;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1008860cFd;
import X.C1009520cGh;
import X.C1111104Gc;
import X.C19818112Zc;
import X.C1B2O;
import X.C269030AZm;
import X.C547560LSt;
import X.C620150ODy;
import X.C787880Uoh;
import X.C923160a1P;
import X.C930390aD4;
import X.C962090b2C;
import X.C972830bJW;
import X.C973600bKl;
import X.C974770bMe;
import X.C974970bMy;
import X.C978850bTE;
import X.C979490bUG;
import X.C979750bUg;
import X.C980760bWJ;
import X.C981170bWy;
import X.C983430bac;
import X.C984700bcf;
import X.C985020bdB;
import X.C986890bgC;
import X.C987930bhs;
import X.C988120biB;
import X.C992080boZ;
import X.C996530bvk;
import X.C997000bwV;
import X.C997120bwh;
import X.C997300bwz;
import X.InterfaceC975880bOR;
import X.InterfaceC980900bWX;
import X.InterfaceC983780bbB;
import X.InterfaceC997190bwo;
import X.RunnableC997010bwW;
import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.basic.utils.NearbyFeedCardReporter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyVideoMobHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MallLiveResourceInfo;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponLargeCard;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.RoomInfo;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class NearbyC2LiveCommonPresenter extends AbstractC992160boh {
    public final AbstractC988070bi6 n;
    public SmartImageView o;
    public final GeckoResourceLoader p;
    public SmartImageView q;
    public DuxTextView r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f8716t;
    public final Lazy u;
    public final Lazy v;
    public long w;

    @Override // X.AbstractC992160boh
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.AbstractC992160boh
    public final boolean LJIIZILJ() {
        return true;
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        SmartImageView smartImageView;
        if (LJJIII(this.o) && (smartImageView = this.o) != null) {
            smartImageView.stopAnimation();
        }
    }

    public final Aweme LJJI() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    public final NearbyPageType LJJII() {
        return this.c.q0().LIZ.getPageType();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        Boolean boolValueOf;
        SmartImageView smartImageView = this.o;
        if (smartImageView != null) {
            boolValueOf = Boolean.valueOf(smartImageView.isAnimatedReady());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && !LJJIII(this.o) && this.s) {
            SmartImageView smartImageView2 = this.o;
            if (smartImageView2 != null) {
                smartImageView2.setUserVisibleHint(true);
            }
            SmartImageView smartImageView3 = this.o;
            if (smartImageView3 != null) {
                smartImageView3.setAttached(true);
            }
            SmartImageView smartImageView4 = this.o;
            if (smartImageView4 != null) {
                smartImageView4.startAnimation();
            }
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        SmartImageView smartImageView;
        super.LJIJ();
        if (LJJIII(this.o) && (smartImageView = this.o) != null) {
            smartImageView.stopAnimation();
        }
        SmartImageView smartImageView2 = this.o;
        if (smartImageView2 != null) {
            smartImageView2.setLayerType(0, null);
        }
        if (this.f8716t) {
            this.f8716t = false;
        }
    }

    public final void LJIJJ() {
        int i;
        Unit unit;
        try {
            C987930bhs c987930bhs = (C987930bhs) this.u.getValue();
            C988120biB c988120biB = this.e;
            if (c988120biB != null) {
                i = c988120biB.d;
            } else {
                i = 0;
            }
            c987930bhs.f = i;
            c987930bhs.g = true;
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData != null) {
                LJJIIJ(nearbyC2CardData);
                LJJIIJZLJL(nearbyC2CardData);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.pre.nea31", "dooclcom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        Aweme aweme;
        int positionInModule;
        AwemeRawAd awemeRawAdLIZIZ;
        this.w = System.currentTimeMillis();
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            TimonTransmit.android_view_View_post(this.n.itemView, new Runnable() { // from class: X.0bwT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NearbyC2CardData nearbyC2CardData2;
                    Aweme aweme2;
                    Aweme aweme3;
                    if (this.a.n.k2() == 0) {
                        NearbyC2CardData nearbyC2CardData3 = this.a.f;
                        if (nearbyC2CardData3 != null && (aweme3 = nearbyC2CardData3.getAweme()) != null) {
                            aweme3.nearbyIsRight = false;
                            return;
                        }
                        return;
                    }
                    if (this.a.n.k2() != 1 || (nearbyC2CardData2 = this.a.f) == null || (aweme2 = nearbyC2CardData2.getAweme()) == null) {
                        return;
                    }
                    aweme2.nearbyIsRight = true;
                }
            });
            if (C1009520cGh.LIZ(aweme.getAid())) {
                aweme.nearbyOuterCardId = aweme.getAid();
            }
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null) {
                positionInModule = nearbyC2CardData2.getPositionInModule(LJJII());
            } else {
                positionInModule = 0;
            }
            aweme.nearbyOuterCardOrder = positionInModule + 1;
            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("show", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "show", null).LJIIIZ();
            }
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        AwemeRawAd awemeRawAdLIZIZ;
        super.onViewDetachedFromWindow();
        Aweme awemeLJJI = LJJI();
        if (awemeLJJI != null && awemeLJJI.isAd()) {
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.w, 0L);
            Aweme awemeLJJI2 = LJJI();
            if (awemeLJJI2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJI2)) != null) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "break", null);
                c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
                c19818112ZcLJ.LJIIIZ();
            }
        }
    }

    public final HashMap<String, String> LJJ() {
        boolean z;
        String str;
        boolean z2;
        String string;
        Boolean boolValueOf;
        GrouponTransStruct grouponTransStruct;
        Room roomLIZ;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Room roomLIZ2;
        String ownerUserIdString;
        Room roomLIZ3;
        final HashMap<String, String> map = new HashMap<>();
        MobUtil.LIZ(LJJI(), this.j, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter$getActivityLiveCommonParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                String key = str2;
                String value = str3;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                map.put(key, value);
                return Unit.INSTANCE;
            }
        });
        Aweme awemeLJJI = LJJI();
        boolean z3 = true;
        if (awemeLJJI != null && awemeLJJI.isAd()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("life_is_ad", str);
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && nearbyC2CardData.isCache()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            map.put("is_cache_data", ProfileManager.VERSION);
        } else {
            map.put("is_cache_data", "0");
        }
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 == null || !nearbyC2CardData2.isPreload()) {
            z3 = false;
        }
        if (z3) {
            map.put("is_life_preload", ProfileManager.VERSION);
        } else {
            map.put("is_life_preload", "0");
        }
        map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(LJJII()));
        Aweme awemeLJJI2 = LJJI();
        String str3 = "";
        if (awemeLJJI2 == null || (roomLIZ3 = AwemeUtilsKt.LIZ(awemeLJJI2)) == null || (string = Long.valueOf(roomLIZ3.getRoomId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        Aweme awemeLJJI3 = LJJI();
        if (awemeLJJI3 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(awemeLJJI3)) != null && (ownerUserIdString = roomLIZ2.getOwnerUserIdString()) != null) {
            str3 = ownerUserIdString;
        }
        map.put("anchor_id", str3);
        Aweme awemeLJJI4 = LJJI();
        if (awemeLJJI4 != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI4)) != null && (roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo) != null) {
            boolValueOf = Boolean.valueOf(C547560LSt.LIZLLL(Boolean.valueOf(roomSpecificSceneTypeInfo.isLife()), false));
        } else {
            boolValueOf = null;
        }
        map.put("is_life", C547560LSt.LIZ(boolValueOf));
        if (!C986890bgC.LIZIZ(this.f)) {
            str2 = "0";
        }
        map.put("is_bigcard", str2);
        Aweme awemeLJJI5 = LJJI();
        if (awemeLJJI5 != null && (grouponTransStruct = awemeLJJI5.getGrouponTransStruct()) != null) {
            map.put("recommend_info", grouponTransStruct.LIZJ());
            map.put("room_type_v2", grouponTransStruct.LIZLLL());
            map.put("brand_id", grouponTransStruct.LIZ());
        }
        return map;
    }

    public final void LJJIIZ() {
        Aweme aweme;
        String string;
        String string2;
        Map<String, String> map;
        String name;
        int positionInModule$default;
        int positionInModule$default2;
        String trackParams;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            if (LJJII() == NearbyPageType.TAB_NEARBY && aweme.isOfflineCacheFromDisk()) {
                return;
            }
            C972830bJW<NearbyFeedCardReporter> c972830bJW = NearbyFeedCardReporter.LIZJ;
            NearbyFeedCardReporter nearbyFeedCardReporterLIZ = C992080boZ.LIZ(LJJII());
            if (nearbyFeedCardReporterLIZ != null) {
                nearbyFeedCardReporterLIZ.LIZ(aweme, this.c.q0().LJI);
            }
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && nearbyC2CardData2.isCache()) {
                C972830bJW<NearbyC2FeedPreloadManager> c972830bJW2 = NearbyC2FeedPreloadManager.f8721O;
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(LJJII());
                if (nearbyC2FeedPreloadManagerLIZ != null && nearbyC2FeedPreloadManagerLIZ.LJ().LIZLLL) {
                    return;
                }
                C972830bJW<NearbyC2FeedCacheManager> c972830bJW3 = NearbyC2FeedCacheManager.LJIJ;
                NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(LJJII());
                if (nearbyC2FeedCacheManagerLIZ != null && nearbyC2FeedCacheManagerLIZ.LJFF()) {
                    return;
                }
            }
            if (!aweme.isNearbyClientShow) {
                aweme.isNearbyClientShow = true;
                String nickname = null;
                if (C997120bwh.LIZIZ(aweme)) {
                    final HashMap map2 = new HashMap();
                    map2.putAll(LJJ());
                    String strLJI = NearbyC2CardMobUtils.LJI();
                    if (strLJI == null) {
                        strLJI = "";
                    }
                    map2.put("tab_city", strLJI);
                    NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(LJJII());
                    if (cityBeanLIZIZ == null || (name = cityBeanLIZIZ.getName()) == null) {
                        name = "";
                    }
                    map2.put("device_city", name);
                    map2.put("mod_type", "life_room_sales");
                    map2.put("enter_from", C979750bUg.LJIIJ(LJJII()));
                    NearbyC2CardData nearbyC2CardData3 = this.f;
                    if (nearbyC2CardData3 != null) {
                        positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null);
                    } else {
                        positionInModule$default = 0;
                    }
                    map2.put("outer_card_order", String.valueOf(positionInModule$default + 1));
                    NearbyC2CardData nearbyC2CardData4 = this.f;
                    if (nearbyC2CardData4 != null) {
                        positionInModule$default2 = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData4, null, 1, null);
                    } else {
                        positionInModule$default2 = 0;
                    }
                    map2.put("life_dual_order", String.valueOf(positionInModule$default2 + 1));
                    NearbyVideoMobHelper.LIZ.LIZIZ(aweme, C979750bUg.LJIIJ(LJJII()), "", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter$mobShowReal$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                            String key = str;
                            String str3 = str2;
                            Intrinsics.checkNotNullParameter(key, "key");
                            HashMap<String, String> map3 = map2;
                            if (str3 == null) {
                                str3 = "";
                            }
                            map3.put(key, str3);
                            return Unit.INSTANCE;
                        }
                    });
                    C1002310c54.LIZJ("life_feed_mod_show", map2);
                    C978850bTE c978850bTE = new C978850bTE(LJJII());
                    MallLiveResourceInfo mallLiveResourceInfo = aweme.getMallLiveResourceInfo();
                    if (mallLiveResourceInfo != null) {
                        trackParams = mallLiveResourceInfo.getTrackParams();
                    } else {
                        trackParams = null;
                    }
                    c978850bTE.LIZ(0, "resource_entrance_show", trackParams, null);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mob(");
                NearbyC2CardData nearbyC2CardData5 = this.f;
                if (nearbyC2CardData5 != null) {
                    string = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData5, null, 1, null)).toString();
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(") card(");
                sb.append(aweme.getAid());
                sb.append(") show_order(");
                NearbyC2CardData nearbyC2CardData6 = this.f;
                if (nearbyC2CardData6 != null) {
                    string2 = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData6, null, 1, null)).toString();
                } else {
                    string2 = null;
                }
                sb.append(string2);
                sb.append(") des");
                sb.append(aweme.previewTitle);
                StringBuilderCache.release(sb);
                Map<String, String> mapLJJIFFI = LJJIFFI(false);
                C972830bJW<NearbyMobCommonManager> c972830bJW4 = NearbyMobCommonManager.LJI;
                NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(LJJII());
                if (nearbyMobCommonManagerLIZ != null) {
                    map = nearbyMobCommonManagerLIZ.LIZIZ(aweme);
                } else {
                    map = new HashMap<>();
                }
                mapLJJIFFI.putAll(map);
                C1002310c54.LIZJ("fresh_client_show", mapLJJIFFI);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mob show(");
                User author = aweme.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                }
                sb2.append(nickname);
                sb2.append(')');
                StringBuilderCache.release(sb2);
                Map<String, String> mapLJJIFFI2 = LJJIFFI(false);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(mapLJJIFFI2);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("log_info", new JSONObject(linkedHashMap).put("life_extra_info", new JSONObject(linkedHashMap))));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                mapLJJIFFI2.put("locallife_live_env_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
                if (!(true ^ mapCreateReportParams.isEmpty())) {
                    PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
                }
                for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                    if (entry.getValue() != null) {
                        mapLJJIFFI2.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
                C1002310c54.LIZJ("livesdk_live_show", mapLJJIFFI2);
            }
        }
    }

    public static boolean LJJIII(SmartImageView smartImageView) {
        DraweeController controller;
        Animatable animatable;
        Boolean boolValueOf = null;
        if (smartImageView != null && (controller = smartImageView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            boolValueOf = Boolean.valueOf(animatable.isRunning());
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardGone(CardContextState contextState) {
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (LJJIII(this.o) && (smartImageView = this.o) != null) {
            smartImageView.stopAnimation();
        }
        this.s = false;
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void LIZ(NearbyC2CardState contextState) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && nearbyC2CardData2.isCache()) {
                C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(LJJII());
                if (nearbyC2FeedPreloadManagerLIZ != null && nearbyC2FeedPreloadManagerLIZ.LJ().LIZLLL) {
                    return;
                }
                C972830bJW<NearbyC2FeedCacheManager> c972830bJW2 = NearbyC2FeedCacheManager.LJIJ;
                NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(LJJII());
                if (nearbyC2FeedCacheManagerLIZ != null && nearbyC2FeedCacheManagerLIZ.LJFF()) {
                    return;
                }
            }
            if (!aweme.isNearbyPartialClientShow) {
                aweme.isNearbyPartialClientShow = true;
                C1002310c54.LIZJ("fresh_client_partial_show", LJJIFFI(false));
            }
        }
    }

    @Override // X.AbstractC992160boh
    public void LJII(C988120biB model) {
        Room roomLIZ;
        com.bytedance.android.live.base.model.user.User owner;
        List<String> urls;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme awemeLJJI = LJJI();
        if (awemeLJJI != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI)) != null && (owner = roomLIZ.getOwner()) != null) {
            ImageModel avatarThumb = owner.getAvatarThumb();
            if (avatarThumb != null) {
                urls = avatarThumb.getUrls();
            } else {
                urls = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urls));
            lightenImageRequestBuilderLoad.into(this.q);
            lightenImageRequestBuilderLoad.display();
            User userLIZJ = C269030AZm.LIZJ(owner);
            Aweme awemeLJJI2 = LJJI();
            if (awemeLJJI2 != null) {
                awemeLJJI2.setAuthor(userLIZJ);
            }
            DuxTextView duxTextView = this.r;
            if (duxTextView != null) {
                Intrinsics.checkNotNull(userLIZJ);
                duxTextView.setText(UserNameUtils.LIZIZ(userLIZJ, ""));
            }
        } else {
            DuxTextView duxTextView2 = this.r;
            if (duxTextView2 != null) {
                duxTextView2.setText("");
            }
            SmartImageView smartImageView = this.q;
            if (smartImageView != null) {
                smartImageView.setImageResource(R.drawable.__res_0x7f0849ed);
            }
        }
        SmartImageView smartImageView2 = this.o;
        if (smartImageView2 != null) {
            smartImageView2.setLayerType(2, null);
            this.p.LIZLLL("c2_feed_live_card.webp", smartImageView2, 0, 0, true, null);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIILIIL(long j) {
        Aweme aweme;
        int positionInModule$default;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            if (C997120bwh.LIZIZ(aweme)) {
                HashMap<String, String> mapLJJ = LJJ();
                String strLJI = NearbyC2CardMobUtils.LJI();
                if (strLJI == null) {
                    strLJI = "";
                }
                mapLJJ.put("tab_city", strLJI);
                mapLJJ.put("mod_type", "life_room_sales");
                mapLJJ.put("enter_from", C979750bUg.LJIIJ(LJJII()));
                mapLJJ.put("stay_time", String.valueOf(j));
                C1002310c54.LIZJ("fresh_card_stay_time", mapLJJ);
                return;
            }
            Map mapLJ = NearbyC2CardMobUtils.LJ(this.f, this.j, aweme, LJJII());
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData2, null, 1, null);
            } else {
                positionInModule$default = 0;
            }
            mapLJ.put("show_order", String.valueOf(positionInModule$default + 1));
            mapLJ.put("stay_time", String.valueOf(j));
            C1002310c54.LIZJ("fresh_card_stay_time", mapLJ);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e5__res_0x7f0a257a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS34S0200000_21(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 7));
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv8);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.pre.nea31", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view = (View) objCreateFailure;
        if (view == null) {
            view = itemView;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS34S0200000_21(view, this, 8));
        this.q = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        this.r = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zmn);
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o06);
        if (NearbyLargeFontModeCompat.LIZ()) {
            SmartImageView smartImageView = this.q;
            if (smartImageView != null) {
                C1111104Gc.LIZ(16, 16, smartImageView);
            }
            DuxTextView duxTextView = this.r;
            if (duxTextView != null) {
                C1111104Gc.LIZJ(duxTextView, DuxUnitExtensionKt.LIZ(Float.valueOf(duxTextView.getTextSize())));
            }
            SmartImageView smartImageView2 = this.o;
            if (smartImageView2 != null) {
                C1111104Gc.LIZ(18, 18, smartImageView2);
            }
        }
    }

    public final Map<String, String> LJJIFFI(boolean z) {
        Long lValueOf;
        Boolean boolValueOf;
        String str;
        String aid;
        String string;
        String str2;
        String name;
        Room roomLIZ;
        InterfaceC980900bWX interfaceC980900bWXLIZIZ;
        Map<String, String> mapJe;
        GrouponTransStruct grouponTransStruct;
        String ownerUserIdString;
        Room roomLIZ2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Room roomLIZ3;
        Room roomLIZ4;
        RoomViewStats viewStats;
        Aweme awemeLJJI = LJJI();
        NearbyPageType pageType = LJJII();
        C980760bWJ c980760bWJ = this.j;
        NearbyC2CardData nearbyC2CardData = this.f;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, String> mapLIZ = NearbyC2CardMobUtilsOpt.LIZ(awemeLJJI, pageType, c980760bWJ, nearbyC2CardData, z);
        mapLIZ.put("enter_from_merge", C979750bUg.LJIIJ(pageType));
        String aid2 = null;
        if (awemeLJJI != null && (roomLIZ4 = AwemeUtilsKt.LIZ(awemeLJJI)) != null && (viewStats = roomLIZ4.getViewStats()) != null) {
            lValueOf = Long.valueOf(C547560LSt.LIZJ(0L, Long.valueOf(viewStats.getDisplayValue())));
        } else {
            lValueOf = null;
        }
        mapLIZ.put("live_hot_cnt", String.valueOf(lValueOf));
        if (awemeLJJI != null && (roomLIZ3 = AwemeUtilsKt.LIZ(awemeLJJI)) != null) {
            long roomId = roomLIZ3.getRoomId();
            mapLIZ.put("room_id", String.valueOf(roomId));
            mapLIZ.put("initial_item_id", String.valueOf(roomId));
        }
        if (awemeLJJI != null && (roomLIZ2 = AwemeUtilsKt.LIZ(awemeLJJI)) != null && (roomSpecificSceneTypeInfo = roomLIZ2.sceneTypeInfo) != null) {
            boolValueOf = Boolean.valueOf(C547560LSt.LIZLLL(Boolean.valueOf(roomSpecificSceneTypeInfo.isLife()), false));
        } else {
            boolValueOf = null;
        }
        String strLIZ = C547560LSt.LIZ(boolValueOf);
        mapLIZ.put("is_life", strLIZ);
        mapLIZ.put("room_is_life", strLIZ);
        if (awemeLJJI != null) {
            GrouponTransStruct grouponTransStruct2 = awemeLJJI.getGrouponTransStruct();
            if (grouponTransStruct2 != null) {
                mapLIZ.put("brand_id", grouponTransStruct2.LIZ());
            }
            Room roomLIZ5 = AwemeUtilsKt.LIZ(awemeLJJI);
            if (roomLIZ5 != null && (ownerUserIdString = roomLIZ5.getOwnerUserIdString()) != null) {
                mapLIZ.put("anchor_id", ownerUserIdString);
            }
        }
        if (z) {
            mapLIZ.put("live_entrance", "dual_outer");
            mapLIZ.put("life_fresh_action_type", "fresh_inner_live");
        } else {
            mapLIZ.put("action_type", "click");
        }
        if (awemeLJJI != null && C986890bgC.LIZLLL(awemeLJJI)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLIZ.put("is_bigcard", str);
        if (awemeLJJI != null && (grouponTransStruct = awemeLJJI.getGrouponTransStruct()) != null) {
            mapLIZ.put("room_type_v2", grouponTransStruct.LIZLLL());
        }
        LifecycleOwner lifecycleOwnerLIZ = C787880Uoh.LIZ(pageType);
        if (lifecycleOwnerLIZ != null && (interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwnerLIZ)) != null && (mapJe = interfaceC980900bWXLIZIZ.Je()) != null) {
            mapLIZ.putAll(mapJe);
        }
        if (awemeLJJI != null) {
            aid = awemeLJJI.getAid();
        } else {
            aid = null;
        }
        mapLIZ.put("video_id", aid);
        String str3 = "";
        if (awemeLJJI == null || (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI)) == null || (string = Long.valueOf(roomLIZ.getRoomId()).toString()) == null) {
            string = "";
        }
        mapLIZ.put("outer_card_room_id", string);
        if (C997120bwh.LIZIZ(LJJI())) {
            str2 = "life_room_sales";
        } else if (C986890bgC.LIZIZ(this.f)) {
            str2 = "click_bigcard_product";
        } else {
            str2 = "double_cover";
        }
        mapLIZ.put("enter_method", str2);
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(LJJII());
        if (cityBeanLIZIZ != null && (name = cityBeanLIZIZ.getName()) != null) {
            str3 = name;
        }
        mapLIZ.put("device_city", str3);
        if (C997120bwh.LIZIZ(LJJI())) {
            mapLIZ.put("outer_card_type", "sales_rooms");
        }
        CharSequence charSequence = (CharSequence) ((LinkedHashMap) mapLIZ).get("outer_card_id");
        if (charSequence == null || charSequence.length() == 0) {
            Aweme awemeLJJI2 = LJJI();
            if (awemeLJJI2 != null) {
                aid2 = awemeLJJI2.getAid();
            }
            mapLIZ.put("outer_card_id", aid2);
        }
        return mapLIZ;
    }

    public final void LJJIIJZLJL(NearbyC2CardData nearbyC2CardData) {
        Map<String, String> map;
        C1B2O fragment;
        int positionInModule$default;
        String name;
        String trackParams;
        MallLiveResourceInfo mallLiveResourceInfo;
        HashMap<String, String> nearbyTrackParam;
        if (C997120bwh.LIZIZ(LJJI())) {
            final HashMap<String, String> mapLJJ = LJJ();
            String strLJI = NearbyC2CardMobUtils.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            mapLJJ.put("tab_city", strLJI);
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData2, null, 1, null);
            } else {
                positionInModule$default = 0;
            }
            mapLJJ.put("life_dual_order", String.valueOf(positionInModule$default + 1));
            NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(LJJII());
            if (cityBeanLIZIZ == null || (name = cityBeanLIZIZ.getName()) == null) {
                name = "";
            }
            mapLJJ.put("device_city", name);
            mapLJJ.put("mod_type", "life_room_sales");
            mapLJJ.put("enter_from", C979750bUg.LJIIJ(LJJII()));
            Aweme awemeLJJI = LJJI();
            if (awemeLJJI != null && (nearbyTrackParam = awemeLJJI.getNearbyTrackParam()) != null) {
                for (Map.Entry<String, String> entry : nearbyTrackParam.entrySet()) {
                    mapLJJ.put(entry.getKey(), entry.getValue());
                }
            }
            NearbyVideoMobHelper.LIZ.LIZIZ(LJJI(), C979750bUg.LJIIJ(LJJII()), "", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter$mobClick$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                    String key = str;
                    String str3 = str2;
                    Intrinsics.checkNotNullParameter(key, "key");
                    HashMap<String, String> map2 = mapLJJ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    map2.put(key, str3);
                    return Unit.INSTANCE;
                }
            });
            C1002310c54.LIZJ("life_feed_mod_click", mapLJJ);
            C978850bTE c978850bTE = new C978850bTE(LJJII());
            Aweme awemeLJJI2 = LJJI();
            if (awemeLJJI2 != null && (mallLiveResourceInfo = awemeLJJI2.getMallLiveResourceInfo()) != null) {
                trackParams = mallLiveResourceInfo.getTrackParams();
            } else {
                trackParams = null;
            }
            c978850bTE.LIZ(0, "resource_entrance_click", trackParams, null);
        }
        Aweme aweme = nearbyC2CardData.getAweme();
        if (aweme != null) {
            int positionInModule$default2 = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null);
            Map<String, String> mapLJJIFFI = LJJIFFI(false);
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(LJJII());
            if (nearbyMobCommonManagerLIZ != null) {
                map = nearbyMobCommonManagerLIZ.LIZIZ(aweme);
            } else {
                map = new HashMap<>();
            }
            mapLJJIFFI.putAll(map);
            InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(LJJII());
            if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c50067.d583368_i");
                sb.append(positionInModule$default2);
                C1008860cFd.LJIIJJI(fragment, StringBuilderCache.release(sb), mapLJJIFFI);
            }
            C1002310c54.LIZJ("fresh_client_click", mapLJJIFFI);
            C1002310c54.LIZJ("livesdk_live_click", LJJIFFI(false));
        }
    }

    public final void LJJIIJ(NearbyC2CardData nearbyC2CardData) throws JSONException {
        String strLIZJ;
        Room roomLIZ;
        C983430bac viewModel;
        FeedTabInfo feedTabInfo;
        String filterInfo;
        GrouponTransStruct grouponTransStruct;
        MallLiveResourceInfo mallLiveResourceInfo;
        Aweme aweme;
        GrouponLargeCard grouponLargeCard;
        GrouponLargeCard grouponLargeCard2;
        RoomInfo roomInfo;
        Aweme aweme2 = nearbyC2CardData.getAweme();
        String jumpSchema = null;
        if (aweme2 != null) {
            String aid = aweme2.getAid();
            if (aid != null && aid.length() != 0) {
                NearbyC2Search.B = aid;
            }
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), LJJII());
        }
        Map<String, String> mapLJJIFFI = LJJIFFI(true);
        mapLJJIFFI.remove("anchor_id");
        mapLJJIFFI.remove("room_id");
        if (C986890bgC.LIZIZ(nearbyC2CardData) && (aweme = nearbyC2CardData.getAweme()) != null && (grouponLargeCard = aweme.grouponLargeCard) != null && grouponLargeCard.getRoomInfo() != null) {
            Aweme aweme3 = nearbyC2CardData.getAweme();
            if (aweme3 != null && (grouponLargeCard2 = aweme3.grouponLargeCard) != null && (roomInfo = grouponLargeCard2.getRoomInfo()) != null) {
                jumpSchema = roomInfo.getJumpUrl();
            }
            SmartRouter.buildRoute(this.d, C996530bvk.LIZ(C996530bvk.LIZIZ(jumpSchema, mapLJJIFFI), LJIIJ(), LJJII())).open();
            return;
        }
        if (C997120bwh.LIZIZ(LJJI())) {
            Aweme awemeLJJI = LJJI();
            if (awemeLJJI != null && (mallLiveResourceInfo = awemeLJJI.getMallLiveResourceInfo()) != null) {
                jumpSchema = mallLiveResourceInfo.getJumpSchema();
            }
            SmartRouter.buildRoute(this.d, C996530bvk.LIZ(C996530bvk.LIZIZ(jumpSchema, mapLJJIFFI), LJIIJ(), LJJII())).open();
            return;
        }
        Aweme aweme4 = nearbyC2CardData.getAweme();
        if (aweme4 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapLJJIFFI);
        JSONObject jSONObject2 = new JSONObject(linkedHashMap);
        JSONObject jSONObject3 = new JSONObject(linkedHashMap);
        Aweme awemeLJJI2 = LJJI();
        if (awemeLJJI2 != null && (grouponTransStruct = awemeLJJI2.getGrouponTransStruct()) != null) {
            strLIZJ = grouponTransStruct.LIZJ();
        } else {
            strLIZJ = null;
        }
        jSONObject.put("log_info", jSONObject2.put("life_extra_info", jSONObject3.put("initial_recommend_info", strLIZJ)));
        bundle.putString("locallife_live_env_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : ((LinkedHashMap) mapLJJIFFI).entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
        Bundle bundle3 = new Bundle();
        InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(this.c.q0().LJI);
        if (interfaceC975880bORLIZ != null && (viewModel = interfaceC975880bORLIZ.getViewModel()) != null) {
            int i = viewModel.LIZJ;
            List<FeedTabInfo> listLIZJ = viewModel.LIZJ();
            if (listLIZJ != null && (feedTabInfo = (FeedTabInfo) ((CopyOnWriteArrayList) listLIZJ).get(i)) != null && (filterInfo = feedTabInfo.getFilterInfo()) != null) {
                try {
                    if (!TextUtils.isEmpty(filterInfo)) {
                        String string = JSONObjectProtectorUtils.getString(new JSONObject(filterInfo), "filter_info");
                        if (!TextUtils.isEmpty(string)) {
                            bundle3.putString("filter_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(string)));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.nea31", "jutlivdet", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
        Aweme awemeLJJI3 = LJJI();
        if (awemeLJJI3 != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI3)) != null) {
            LiveOuterService.LLLLLLIL().LJJIL(LJJI(), roomLIZ, bundle, LJJII().getEnterFrom());
        }
        Context contextRequireContext = this.c.q0().LJFF.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C923160a1P c923160a1P = new C923160a1P(contextRequireContext, aweme4);
        String strLJIIJ = C979750bUg.LJIIJ(LJJII());
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = strLJIIJ;
        abstractC922680a0d.LJFF = "double_cover";
        abstractC922680a0d.LJII = bundle;
        c923160a1P.LIZIZ.LJIIZILJ = LJIIIZ(LIZLLL(), "d583368_i" + NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null));
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardInvisiblePercent(contextState, f);
        if (this.f8716t && f <= 0.0f) {
            this.f8716t = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2LiveCommonPresenter(AbstractC988070bi6 viewHolder, InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
        this.n = viewHolder;
        GeckoResourceLoader geckoResourceLoader = new GeckoResourceLoader("c2_feed_live_card");
        this.p = geckoResourceLoader;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(nearbyC2VideoContext, 214));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(nearbyC2VideoContext, 215));
        geckoResourceLoader.LIZIZ();
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void LIZJ(long j, NearbyC2CardState contextState) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && !aweme.isNearbyPartialTimeMob) {
            aweme.isNearbyPartialTimeMob = true;
            Map<String, String> mapLJJIFFI = LJJIFFI(false);
            mapLJJIFFI.put("duration", String.valueOf(j));
            mapLJJIFFI.put("leave_method", MobUtil.LIZJ(contextState));
            C1002310c54.LIZJ("fresh_client_partial_showtime", mapLJJIFFI);
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        this.s = true;
        SmartImageView smartImageView = this.o;
        if (smartImageView != null) {
            boolValueOf = Boolean.valueOf(smartImageView.isAnimatedReady());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && !LJJIII(this.o)) {
            SmartImageView smartImageView2 = this.o;
            if (smartImageView2 != null) {
                smartImageView2.setUserVisibleHint(true);
            }
            SmartImageView smartImageView3 = this.o;
            if (smartImageView3 != null) {
                smartImageView3.setAttached(true);
            }
            SmartImageView smartImageView4 = this.o;
            if (smartImageView4 != null) {
                smartImageView4.startAnimation();
            }
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        NearbyC2CardData nearbyC2CardData2;
        Aweme aweme2;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardVisiblePercent(contextState, f);
        if (!this.f8716t && f > 0.0f) {
            this.f8716t = true;
            int positionInModule$default = 0;
            if (this.n.k2() == 0) {
                NearbyC2CardData nearbyC2CardData3 = this.f;
                if (nearbyC2CardData3 != null && (aweme3 = nearbyC2CardData3.getAweme()) != null) {
                    aweme3.nearbyIsRight = false;
                }
            } else if (this.n.k2() == 1 && (nearbyC2CardData = this.f) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
                aweme.nearbyIsRight = true;
            }
            NearbyC2CardData nearbyC2CardData4 = this.f;
            if ((nearbyC2CardData4 == null || (aweme2 = nearbyC2CardData4.getAweme()) == null || !aweme2.isNearbyClientShow) && ((nearbyC2CardData2 = this.f) == null || !nearbyC2CardData2.isCache())) {
                NearbyC2CardData nearbyC2CardData5 = this.f;
                if (nearbyC2CardData5 != null) {
                    positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData5, null, 1, null);
                }
                C979490bUG.LIZ(new C962090b2C(String.valueOf(positionInModule$default + 1)), LJJII());
            }
            if (NearbyC2FeedSlowMethodExp.LIZ()) {
                ThreadPoolHelper.getIOExecutor().execute(new RunnableC997010bwW(this));
            } else {
                LJJIIZ();
            }
        }
    }
}
