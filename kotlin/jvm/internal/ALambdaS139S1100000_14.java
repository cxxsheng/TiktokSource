package kotlin.jvm.internal;

import X.C0NPW;
import X.C0NS5;
import X.C0OLC;
import X.C1785420wS9;
import X.C586550Msk;
import X.C587130Mtg;
import X.C587590MuQ;
import X.C588010Mv6;
import X.C607402Ij;
import X.C614390NwY;
import X.C614560Nwp;
import X.C621340OIn;
import X.C622060OLh;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS363S0200000_14;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IUxTracerAdapter;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch$fetchGecko$1$job$1;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.db.StoreDatabase;
import com.bytedance.android.livesdk.livecommerce.iron.helper.IronAiClientPreloadPdpController;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotioncard.dynamic.dynamicslotcarry.view.SearchCarryView;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.store.home.presenter.ECShopTopMarqueeUDSlidePresenter;
import com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabPresenter;
import com.bytedance.android.shopping.store.hybrid.csp.ECStoreCspHelper;
import com.bytedance.android.window.shop.home.presenter.ECWindowHybridSubTabsPresenter;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS139S1100000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(SearchCarryView searchCarryView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchCarryView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(ECShopTopMarqueeUDSlidePresenter eCShopTopMarqueeUDSlidePresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCShopTopMarqueeUDSlidePresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(MallCategoryTabLayout.ViewHolder viewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = viewHolder;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String categoryId = (String) obj;
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return Long.valueOf(((ECWindowHybridSubTabsPresenter) aLambdaS139S1100000_14.l1).n0(categoryId, aLambdaS139S1100000_14.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String categoryId = (String) obj;
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return Long.valueOf(((ECWindowHybridSubTabsPresenter) aLambdaS139S1100000_14.l1).n0(categoryId, aLambdaS139S1100000_14.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MallCategoryTabLayout.ViewHolder) aLambdaS139S1100000_14.l1).c.invoke(it, 1);
        Set<String> set = MallCategoryTabLayout.v;
        C607402Ij.LIZ(aLambdaS139S1100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MallCategoryTabLayout.ViewHolder) aLambdaS139S1100000_14.l1).c.invoke(it, 1);
        Set<String> set = MallCategoryTabLayout.v;
        C607402Ij.LIZ(aLambdaS139S1100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new NativePrefetch$fetchGecko$1$job$1(response, aLambdaS139S1100000_14.s0, (Channel) aLambdaS139S1100000_14.l1, null), 3, null);
        NativePrefetchUtil.INSTANCE.getClass();
        NativePrefetchUtil.LIZJ.postDelayed(new Runnable() { // from class: X.0LPm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            }
        }, 1000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        Throwable th = (Throwable) obj;
        ECMallFeedComponent eCMallFeedComponent = (ECMallFeedComponent) aLambdaS139S1100000_14.l1;
        if (eCMallFeedComponent.B) {
            eCMallFeedComponent.getClass();
        } else {
            if (!(th instanceof NullPointerException)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("async read homepage cached api response failed at ");
                sb.append(System.currentTimeMillis());
                sb.append(", cacheKey = ");
                sb.append(aLambdaS139S1100000_14.s0);
                StringBuilderCache.release(sb);
                eCMallFeedComponent.getClass();
            }
            ((ECMallFeedComponent) aLambdaS139S1100000_14.l1).B = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String str;
        C622060OLh result = (C622060OLh) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z = result.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "Yes";
        } else {
            str = "No";
        }
        sb.append(str);
        sb.append("商列预加载商详");
        String strRelease = StringBuilderCache.release(sb);
        if (result.LIZ) {
            ((IronAiClientPreloadPdpController) aLambdaS139S1100000_14.l1).LIZIZ(aLambdaS139S1100000_14.s0, result, strRelease);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" error:");
            sb2.append(result.LIZJ);
            String strRelease2 = StringBuilderCache.release(sb2);
            ECLogService.INSTANCE.tag("IronAiClientPreloadPdpController").i(strRelease2);
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                ECLocalError.i$default(ECLocalError.INSTANCE, "IRON_AI_CLIENT_PRELOAD_PDP_CONTROLLER_TOAST", strRelease2, null, null, 12, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0NPM] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String string;
        Object obj2;
        Map map = (Map) obj;
        String string2 = null;
        if (map != null && (obj2 = map.get("canShow")) != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
            Object obj3 = map.get(Scene.SCENE_SERVICE);
            if (obj3 != null) {
                string2 = obj3.toString();
            }
            if (Intrinsics.areEqual(string2, aLambdaS139S1100000_14.s0)) {
                ((MallCategoryTabLayout.ViewHolder) aLambdaS139S1100000_14.l1).j.add(aLambdaS139S1100000_14.s0);
                final MallCategoryTabLayout.ViewHolder viewHolder = (MallCategoryTabLayout.ViewHolder) aLambdaS139S1100000_14.l1;
                C0NPW c0npw = viewHolder.a;
                final String str = aLambdaS139S1100000_14.s0;
                c0npw.LIZIZ(new BaseAnimationListener() { // from class: X.0NPM
                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                        viewHolder.j.remove(str);
                        C592990N7m.LIZ(viewHolder.f, MapsKt__MapsKt.mapOf(TuplesKt.to("key", "industry_multi_tab_animation"), TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("type", "hide")), null);
                    }
                }, new ALambdaS139S1100000_14((MallCategoryTabLayout.ViewHolder) aLambdaS139S1100000_14.l1, aLambdaS139S1100000_14.s0, 13));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        IUxTracerAdapter uxTracerService;
        IAdapterService iAdapterService = (IAdapterService) obj;
        if (iAdapterService != null && (uxTracerService = iAdapterService.getUxTracerService()) != null) {
            String str = aLambdaS139S1100000_14.s0;
            ECLivePerformanceMonitor eCLivePerformanceMonitor = (ECLivePerformanceMonitor) aLambdaS139S1100000_14.l1;
            CommerceMonitorManager.INSTANCE.addMetricDurationMonitor(str, MetricNames.LIVE_ENTER_ROOM_API_DURATION, uxTracerService.getDirectDuration("enter_room_api_duration"));
            MetricNames metricNames = MetricNames.LIVE_PLAY_ENTER_SUCCEED;
            eCLivePerformanceMonitor.getClass();
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "play_enter_succeed", true, str, metricNames);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "play_part_show_interaction", true, str, MetricNames.LIVE_PLAY_PART_SHOW_INTERACTION);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "play_show_interaction", true, str, MetricNames.LIVE_PLAY_SHOW_INTERACTION);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "interaction_create", true, str, MetricNames.LIVE_INTERACTION_CREATE);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "interaction_activity_create", false, str, MetricNames.LIVE_INTERACTION_ACTIVITY_CREATE);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "widget_load_toolbar", false, str, MetricNames.LIVE_TOOLBAR_WIDGET_LOAD);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "toolbar_manager_room_enter", true, str, MetricNames.LIVE_TOOLBAR_MANAGER_ROOM_ENTER);
            ECLivePerformanceMonitor.LIZIZ(uxTracerService, "interaction_enter_room", true, str, MetricNames.LIVE_INTERACTION_ENTER_ROOM);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        C588010Mv6 c588010Mv6;
        Pair pair = (Pair) obj;
        ECMallFeedComponent eCMallFeedComponent = (ECMallFeedComponent) aLambdaS139S1100000_14.l1;
        if (eCMallFeedComponent.B) {
            eCMallFeedComponent.getClass();
        } else {
            if (pair != null) {
                c588010Mv6 = (C588010Mv6) pair.getSecond();
            } else {
                c588010Mv6 = null;
            }
            eCMallFeedComponent.N = c588010Mv6;
            ECMallFeedComponent eCMallFeedComponent2 = (ECMallFeedComponent) aLambdaS139S1100000_14.l1;
            eCMallFeedComponent2.B = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("async read homepage cached api response success at ");
            sb.append(System.currentTimeMillis());
            sb.append(", cacheKey = ");
            sb.append(aLambdaS139S1100000_14.s0);
            StringBuilderCache.release(sb);
            eCMallFeedComponent2.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        IECLiveHybridComponent it = (IECLiveHybridComponent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS139S1100000_14.s0;
        if (str == null) {
            str = "";
        }
        C614390NwY.LIZ(it, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sec_shop_id", str)));
        ECStoreHybridTabPresenter eCStoreHybridTabPresenter = (ECStoreHybridTabPresenter) aLambdaS139S1100000_14.l1;
        IECLiveHybridComponent iECLiveHybridComponent = eCStoreHybridTabPresenter.i;
        if (iECLiveHybridComponent != null) {
            C0NS5 c0ns5 = eCStoreHybridTabPresenter.c;
            if (c0ns5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0ns5 = null;
            }
            Map<String, String> map = c0ns5.k;
            if (map != null && (!map.isEmpty())) {
                C614390NwY.LIZ(iECLiveHybridComponent, map);
            }
        }
        ECStoreCspHelper.LIZ(it, aLambdaS139S1100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchCarryView searchCarryView = (SearchCarryView) aLambdaS139S1100000_14.l1;
        IPromotionJumpDispatcher iPromotionJumpDispatcher = searchCarryView.h;
        Map<String, String> mapLIZ = null;
        if (iPromotionJumpDispatcher != null) {
            Context context = searchCarryView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str7 = aLambdaS139S1100000_14.s0;
            Map<String, String> map = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map != null) {
                str = map.get("anchor_id");
            } else {
                str = null;
            }
            Map<String, String> map2 = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map2 != null) {
                str2 = map2.get("room_id");
            } else {
                str2 = null;
            }
            Map<String, String> map3 = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map3 != null) {
                map3.get("room_unique_key");
            }
            Map<String, String> map4 = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map4 != null) {
                str3 = map4.get("live_list_channel");
            } else {
                str3 = null;
            }
            Map<String, String> map5 = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map5 != null) {
                str4 = map5.get("anchor_sell_score");
            } else {
                str4 = null;
            }
            Map<String, String> map6 = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map6 != null) {
                str5 = map6.get("entrance_info");
            } else {
                str5 = null;
            }
            Map<String, String> map7 = ((SearchCarryView) aLambdaS139S1100000_14.l1).f;
            if (map7 != null) {
                str6 = map7.get("promotion_live_list_config");
            } else {
                str6 = null;
            }
            String strLIZ = C621340OIn.LIZ(str7, str, str2, str3, str4, str5, str6);
            SearchCarryView searchCarryView2 = (SearchCarryView) aLambdaS139S1100000_14.l1;
            searchCarryView2.getClass();
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm("a1.b0715.c949504.d4601711");
            PageFinder pageFinderVia = PageFinder.via((View) searchCarryView2);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            iPromotionJumpDispatcher.LIZLLL(context, btmModel, null, null, strLIZ, null);
        }
        SearchCarryView searchCarryView3 = (SearchCarryView) aLambdaS139S1100000_14.l1;
        C0OLC c0olc = searchCarryView3.e;
        if (c0olc != null) {
            mapLIZ = c0olc.LIZ();
        }
        searchCarryView3.LIZIZ("livesdk_list_related_horizontal_click", "a1.b0715.c949504.d4601711", mapLIZ, "SearchCarryView", ((SearchCarryView) aLambdaS139S1100000_14.l1).i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        C587130Mtg c587130Mtg = (C587130Mtg) obj;
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "refresh from lynx, request end");
        if (c587130Mtg == null) {
            ((C586550Msk) aLambdaS139S1100000_14.l1).LIZ();
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FavFeedUpdateHelp$startRequest$result$1_invoke_handler");
            Long l = ((C586550Msk) aLambdaS139S1100000_14.l1).LIZJ;
            if (l != null) {
                final C586550Msk c586550Msk = (C586550Msk) aLambdaS139S1100000_14.l1;
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0Mt2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c586550Msk.LIZ();
                        }
                    }, jLongValue);
                }
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(((C586550Msk) aLambdaS139S1100000_14.l1).LIZIZ) && Intrinsics.areEqual(((C586550Msk) aLambdaS139S1100000_14.l1).LIZIZ, aLambdaS139S1100000_14.s0)) {
                if (Intrinsics.areEqual(((C586550Msk) aLambdaS139S1100000_14.l1).LJ, aLambdaS139S1100000_14.s0)) {
                    C586550Msk c586550Msk2 = (C586550Msk) aLambdaS139S1100000_14.l1;
                    c586550Msk2.LIZ();
                    ECMallFeed eCMallFeed = c586550Msk2.LIZ;
                    if (eCMallFeed.LJJJJIZL <= 0) {
                        eCMallFeed.LJJI(c587130Mtg, false, null, null);
                    }
                } else {
                    ((C586550Msk) aLambdaS139S1100000_14.l1).LIZLLL = c587130Mtg;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS139S1100000_14 aLambdaS139S1100000_14, Object obj) {
        Observable observableJust;
        Observable observableJust2;
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        int iIntValue = 0;
        C1785420wS9 c1785420wS9 = (C1785420wS9) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (c1785420wS9 == null) {
            C1785420wS9 c1785420wS92 = new C1785420wS9(ECUserService.INSTANCE.getCurrentUserId(), 1, 0L, ((ECShopTopMarqueeUDSlidePresenter) aLambdaS139S1100000_14.l1).d0().f.getSecShopId(), aLambdaS139S1100000_14.s0);
            StoreDatabase storeDatabaseLIZ = C614560Nwp.LIZ.LIZ();
            if (storeDatabaseLIZ != null) {
                observableJust2 = Observable.create(new AOSubscribeS363S0200000_14(storeDatabaseLIZ, c1785420wS92, 7));
                Intrinsics.checkNotNullExpressionValue(observableJust2, "create(...)");
            } else {
                observableJust2 = Observable.just(-1L);
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
            }
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableJust2).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(154), 52), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(155), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, ((ECShopTopMarqueeUDSlidePresenter) aLambdaS139S1100000_14.l1).d0());
        } else {
            Integer num = c1785420wS9.LJ;
            if (num != null) {
                iIntValue = num.intValue();
            }
            c1785420wS9.LJ = Integer.valueOf(iIntValue + 1);
            StoreDatabase storeDatabaseLIZ2 = C614560Nwp.LIZ.LIZ();
            if (storeDatabaseLIZ2 != null) {
                observableJust = Observable.create(new AOSubscribeS363S0200000_14(storeDatabaseLIZ2, c1785420wS9, 8));
                Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
            } else {
                observableJust = Observable.just(-1);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            }
            Disposable disposableSubscribe2 = SchedulerUtilKt.io2main(observableJust).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(156), 52), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(157), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe2, ((ECShopTopMarqueeUDSlidePresenter) aLambdaS139S1100000_14.l1).d0());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011c A[PHI: r0
      0x011c: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:74:0x014e, B:61:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS139S1100000_14 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS139S1100000_14.invoke$2(kotlin.jvm.internal.ALambdaS139S1100000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS139S1100000_14(String str, String str2, Channel<JSONObject> channel) {
        super(1);
        this.$t = channel;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(String str, ECLivePerformanceMonitor eCLivePerformanceMonitor, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCLivePerformanceMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(String str, ECStoreHybridTabPresenter eCStoreHybridTabPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCStoreHybridTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(String str, MallCategoryTabLayout.ViewHolder viewHolder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(ECMallFeedComponent eCMallFeedComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCMallFeedComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(IronAiClientPreloadPdpController ironAiClientPreloadPdpController, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = ironAiClientPreloadPdpController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(ECWindowHybridSubTabsPresenter eCWindowHybridSubTabsPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCWindowHybridSubTabsPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1100000_14(C586550Msk c586550Msk, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c586550Msk;
        this.s0 = str;
    }
}
