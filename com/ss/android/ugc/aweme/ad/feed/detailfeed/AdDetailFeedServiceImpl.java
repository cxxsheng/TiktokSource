package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import X.C0M2K;
import X.C18MW;
import X.C21320418Ox;
import X.C969820bEf;
import X.InterfaceC21574319Oo;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.DrawV2FullscreenAb;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdComponentExtension;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdDataExtension;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdUIExtension;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.game.extension.GameDrawAdDataExtension;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2DataExtension;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.DrawAdV2ShoppingDataExtension;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdBaseService;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.reflect.GenericDeclaration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdDetailFeedServiceImpl implements IAdDetailFeedService {
    public static volatile AdDetailFeedServiceImpl LIZ;

    public static AdDetailFeedServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (AdDetailFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdDetailFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdDetailFeedService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDetailFeedService.class, false);
        if (serviceFromMap != null) {
            return (IAdDetailFeedService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedService
    public final boolean LIZJ(String str) {
        if (!Intrinsics.areEqual(str, "ad_award_draw") && !Intrinsics.areEqual(str, "ziran_ad_award_draw")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedService
    public final void LIZIZ(Context context, String url) throws NumberFormatException {
        int i;
        int i2;
        Integer numValueOf;
        DetailFeedRouter detailFeedRouter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        IDrawRewardAdBaseService iDrawRewardAdBaseService = C21320418Ox.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open schema draw, url = ");
        sb.append(url);
        C21320418Ox.LIZ(StringBuilderCache.release(sb));
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("reward_type");
        if (queryParameter != null) {
            i = Integer.parseInt(queryParameter);
        } else {
            i = 1;
        }
        String queryParameter2 = uri.getQueryParameter("ad_count");
        if (queryParameter2 != null) {
            i2 = Integer.parseInt(queryParameter2);
        } else {
            i2 = 4;
        }
        String queryParameter3 = uri.getQueryParameter(Scene.SCENE_SERVICE);
        if (queryParameter3 == null) {
            queryParameter3 = "lite_game_draw";
        }
        String queryParameter4 = uri.getQueryParameter("reward_amount");
        Integer numValueOf2 = null;
        if (queryParameter4 != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(queryParameter4));
        } else {
            numValueOf = null;
        }
        String queryParameter5 = uri.getQueryParameter("watch_duration");
        if (queryParameter5 != null) {
            numValueOf2 = Integer.valueOf(Integer.parseInt(queryParameter5));
        }
        AdDetailFeedRewardModel adDetailFeedRewardModel = new AdDetailFeedRewardModel(null, null, i, i2, numValueOf, numValueOf2, 0, 0, true, null, queryParameter3, "", null, uri.getQueryParameter("token"));
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        AdDetailFeedParam adDetailFeedParam = new AdDetailFeedParam();
        adDetailFeedParam.setFrom("game_video_task");
        adDetailFeedParam.setEventType("game_video_task");
        adDetailFeedParam.setTasksCompleted(false);
        adDetailFeedParam.setAdDetailFeedRewardModel(adDetailFeedRewardModel);
        adDetailFeedParam.setTrackModel(new DrawTrackModel("game_video_task", "task_page"));
        detailFeedRouterBuildRoute.feedParam(adDetailFeedParam);
        detailFeedRouterBuildRoute.dataExtension(GameDrawAdDataExtension.class, null);
        detailFeedRouterBuildRoute.uiExtension(DrawAdUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(DrawAdComponentExtension.class);
        C0M2K.LIZJ(detailFeedRouterBuildRoute, "key_ad_detail_reward_callback", new InterfaceC21574319Oo() { // from class: X.18Ow
            @Override // X.InterfaceC21574319Oo
            public final void LIZJ(C969820bEf params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IDrawRewardAdBaseService iDrawRewardAdBaseService2 = C21320418Ox.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("schema draw ad onClose. params = ");
                sb2.append(params);
                C21320418Ox.LIZ(StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC21574319Oo
            public final void LIZ(C969820bEf params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IDrawRewardAdBaseService iDrawRewardAdBaseService2 = C21320418Ox.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("schema draw ad onError. params = ");
                sb2.append(params);
                C21320418Ox.LIZ(StringBuilderCache.release(sb2));
                this.LIZ.getClass();
                Activity topActivity = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                this.LIZ.getClass();
                Activity topActivity2 = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                DmtToast.makeNeutralToast(topActivity, topActivity2.getResources().getString(R.string.__res_0x7f11026a));
            }

            @Override // X.InterfaceC21574319Oo
            public final void LIZIZ(boolean z, C969820bEf params) {
                Intrinsics.checkNotNullParameter(params, "params");
                IDrawRewardAdBaseService iDrawRewardAdBaseService2 = C21320418Ox.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("schema draw ad onReward. params = ");
                sb2.append(params);
                C21320418Ox.LIZ(StringBuilderCache.release(sb2));
            }
        });
        if ((detailFeedRouterBuildRoute instanceof DetailFeedRouter) && (detailFeedRouter = detailFeedRouterBuildRoute) != null) {
            detailFeedRouter.open(DetailFeedServiceImpl.LIZ().getSingleTaskDetailActivity());
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedService
    public final void LIZ(Context context, AdDetailFeedRewardModel params, C18MW callback) {
        DetailFeedRouter detailFeedRouter;
        GenericDeclaration genericDeclaration;
        String str;
        DetailFeedRouter detailFeedRouter2;
        DrawAdExtraModel extra;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.isV2()) {
            DrawAdExtraModel extra2 = params.getExtra();
            if (extra2 == null || Integer.valueOf(extra2.getRoundSecond()) == null || ((extra = params.getExtra()) != null && extra.getRoundSecond() == 0)) {
                callback.LIZ(new C969820bEf(0, "params error: extra.next_round_second is null or 0", 4));
            }
            if (params.isShoppingV2()) {
                genericDeclaration = DrawAdV2ShoppingDataExtension.class;
            } else {
                genericDeclaration = DrawAdV2DataExtension.class;
            }
            if (!params.isShoppingV2()) {
                str = "ad_award_draw";
            } else {
                str = "ziran_ad_award_draw";
            }
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            AdDetailFeedParam adDetailFeedParam = new AdDetailFeedParam();
            adDetailFeedParam.setFrom(str);
            adDetailFeedParam.setEventType(str);
            adDetailFeedParam.setTasksCompleted(false);
            adDetailFeedParam.setAdDetailFeedRewardModel(params);
            adDetailFeedParam.setTrackModel(new DrawTrackModel("ad_award_draw", "task_page"));
            detailFeedRouterBuildRoute.feedParam(adDetailFeedParam);
            detailFeedRouterBuildRoute.dataExtension(genericDeclaration, null);
            detailFeedRouterBuildRoute.uiExtension(DrawAdUIExtension.class);
            detailFeedRouterBuildRoute.componentExtension(DrawAdComponentExtension.class);
            detailFeedRouterBuildRoute.withParam("key_fullscreen_mode", DrawV2FullscreenAb.INSTANCE.get());
            C0M2K.LIZJ(detailFeedRouterBuildRoute, "key_ad_detail_reward_callback", callback);
            if ((detailFeedRouterBuildRoute instanceof DetailFeedRouter) && (detailFeedRouter2 = detailFeedRouterBuildRoute) != null) {
                detailFeedRouter2.open(DetailFeedServiceImpl.LIZ().getSingleTaskDetailActivity());
                return;
            }
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context);
        AdDetailFeedParam adDetailFeedParam2 = new AdDetailFeedParam();
        adDetailFeedParam2.setFrom("ad_award_draw");
        adDetailFeedParam2.setEventType("ad_award_draw");
        adDetailFeedParam2.setTasksCompleted(false);
        adDetailFeedParam2.setAdDetailFeedRewardModel(params);
        adDetailFeedParam2.setTrackModel(new DrawTrackModel("ad_award_draw", "task_page"));
        detailFeedRouterBuildRoute2.feedParam(adDetailFeedParam2);
        detailFeedRouterBuildRoute2.dataExtension(DrawAdDataExtension.class, null);
        detailFeedRouterBuildRoute2.uiExtension(DrawAdUIExtension.class);
        detailFeedRouterBuildRoute2.componentExtension(DrawAdComponentExtension.class);
        C0M2K.LIZJ(detailFeedRouterBuildRoute2, "key_ad_detail_reward_callback", callback);
        if ((detailFeedRouterBuildRoute2 instanceof DetailFeedRouter) && (detailFeedRouter = detailFeedRouterBuildRoute2) != null) {
            detailFeedRouter.open(DetailFeedServiceImpl.LIZ().getSingleTaskDetailActivity());
        }
    }
}
