package com.ss.android.ugc.aweme.poi.ui;

import X.C028L;
import X.C029F;
import X.C041T;
import X.C08HP;
import X.C0YT7;
import X.C103I;
import X.C160M;
import X.C167H;
import X.C16KL;
import X.C20718815vb;
import Y.AConsumerS118S0100000_31;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.poi.api.PoiAwemeAddPoiApi;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS74S1000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiPageService {
    public static final PoiPageService LIZ = new PoiPageService();

    @JvmStatic
    public static final void LIZIZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        PoiAwemeAddPoiApi.LIZ.getClass();
        C103I.LIZ().cancelAddPoi(awemeId).subscribeOn(Schedulers.io()).subscribe(new AConsumerS118S0100000_31((Function1) AFLambdaS401S0000000_42.get$arr$(100), 26), new AConsumerS118S0100000_31((Function1) AFLambdaS383S0000000_25.get$arr$(485), 26));
    }

    @JvmStatic
    public static final void LJ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C08HP.LIZ("jumpLynxModalWarpOnActivity");
        ALambdaS74S1000000_23 aLambdaS74S1000000_23 = new ALambdaS74S1000000_23(str, 6);
        int i = PoiPopUpAssistActivity.a;
        PoiPopUpAssistActivity.a = i + 1;
        Intent intent = new Intent(context, (Class<?>) PoiPopUpAssistActivity.class);
        intent.putExtra("count", i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        PoiPopUpAssistActivity.b.put(Integer.valueOf(i), aLambdaS74S1000000_23);
    }

    @JvmStatic
    public static final void LJI(Context context, C20718815vb shelfModalViewParam) {
        String strLJJIJIL;
        String spuId;
        String productId;
        String authorUid;
        PoiBizStruct poiBizStruct;
        PoiSpuStruct poiSpuStruct;
        PoiBizStruct poiBizStruct2;
        PoiSpuStruct poiSpuStruct2;
        PoiSetting poiSettingLIZ;
        String str = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(shelfModalViewParam, "shelfModalViewParam");
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = "";
        Aweme aweme = shelfModalViewParam.LIZ;
        PoiBundle poiBundle = shelfModalViewParam.LIZIZ;
        String aid = shelfModalViewParam.LIZJ;
        if (!C041T.LIZ(aid)) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
        }
        try {
            poiSettingLIZ = C16KL.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.PoiPageService", "showLynxModalView", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
            strLJJIJIL = "";
        }
        if (poiSettingLIZ != null) {
            strLJJIJIL = poiSettingLIZ.LJJIJIL();
            if (strLJJIJIL == null) {
                return;
            }
            if (!C160M.LIZJ(poiBundle.cityCode)) {
                str = "0";
            }
            if (aweme != null && (poiBizStruct2 = aweme.getPoiBizStruct()) != null && (poiSpuStruct2 = poiBizStruct2.getPoiSpuStruct()) != null) {
                spuId = poiSpuStruct2.getSpuId();
            } else {
                spuId = null;
            }
            if (C041T.LIZ(spuId)) {
                if (aweme != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiSpuStruct = poiBizStruct.getPoiSpuStruct()) != null) {
                    productId = poiSpuStruct.getSpuId();
                } else {
                    productId = null;
                }
            } else if (aweme != null) {
                productId = (r0 = aweme.getPoiBizStruct()) != null ? "" : "";
            }
            List<String> list = C028L.LIZ;
            Pair[] pairArr = new Pair[10];
            String str3 = poiBundle.poiId;
            if (str3 == null) {
                str3 = "";
            }
            pairArr[0] = TuplesKt.to("poi_id", str3);
            String str4 = poiBundle.sessionId;
            if (str4 == null) {
                str4 = "";
            }
            pairArr[1] = TuplesKt.to("trace_session_id", str4);
            pairArr[2] = TuplesKt.to("force_theme", "light");
            pairArr[3] = TuplesKt.to("enter_from", poiBundle.fromExtra);
            pairArr[4] = TuplesKt.to("poi_backend_type", poiBundle.backendType);
            pairArr[5] = TuplesKt.to("poi_device_samecity", str);
            if (aid == null) {
                aid = "";
            }
            pairArr[6] = TuplesKt.to("item_id", aid);
            pairArr[7] = TuplesKt.to("query_type", poiBundle.queryTypeExtra);
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                str2 = authorUid;
            }
            pairArr[8] = TuplesKt.to("author_id", str2);
            pairArr[9] = TuplesKt.to("spu_id", productId);
            String strLIZ = C028L.LIZ(strLJJIJIL, MapsKt__MapsKt.mapOf(pairArr), null, 12);
            if (strLIZ != null) {
                strLJJIJIL = strLIZ;
            }
            SmartRouter.buildRoute(context, strLJJIJIL).open();
        }
    }

    public static void LIZ(C029F c029f, String key, String str) {
        if (C041T.LIZ(c029f.LIZLLL(key))) {
            return;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        if (C041T.LIZ(c029f.LIZJ("url", key))) {
            return;
        }
        c029f.LIZ(key, str);
    }

    @JvmStatic
    public static final void LIZJ(Context context, PoiSpu poiSpu, PoiBundle poiBundle) {
        boolean z;
        String url;
        String url2;
        String str;
        Integer schemaType;
        Intrinsics.checkNotNullParameter(context, "context");
        if (poiSpu != null && (schemaType = poiSpu.getSchemaType()) != null && schemaType.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (poiSpu != null && (url2 = poiSpu.getUrl()) != null) {
                if (poiBundle != null) {
                    str = poiBundle.sessionId;
                } else {
                    str = null;
                }
                C0YT7.LIZ(context, url2, str, null, null);
                return;
            }
            return;
        }
        PoiPageService poiPageService = LIZ;
        if (poiSpu != null) {
            url = poiSpu.getUrl();
        } else {
            url = null;
        }
        final ALambdaS316S0300000_42 aLambdaS316S0300000_42 = new ALambdaS316S0300000_42(context, poiSpu, poiBundle, 13);
        poiPageService.getClass();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null && url != null) {
            if (!BdpApiUtils.isMicroAppSchema(url)) {
                aLambdaS316S0300000_42.invoke();
            } else if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(appMonitor.getCurrentActivity(), "poi_page", "project_click_card", null, new AccountProxyService.OnLoginCallback() { // from class: X.07jN
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        aLambdaS316S0300000_42.invoke();
                    }
                });
            } else {
                aLambdaS316S0300000_42.invoke();
            }
        }
    }

    public static Map LIZLLL(String str, FeedParam feedParam, Aweme aweme) {
        String uid;
        String nickname;
        UrlModel avatarMedium;
        Map<String, String> trackerData = feedParam.getPoiFeedParam().getTrackerData();
        String pagePoiId = feedParam.getPoiFeedParam().getPagePoiId();
        String str2 = "";
        if (pagePoiId == null) {
            pagePoiId = "";
        }
        trackerData.put("page_poi_id", pagePoiId);
        String pagePoiBackendType = feedParam.getPoiFeedParam().getPagePoiBackendType();
        if (pagePoiBackendType == null) {
            pagePoiBackendType = "";
        }
        trackerData.put("page_poi_backend_type", pagePoiBackendType);
        String pagePoiDeviceSameCity = feedParam.getPoiFeedParam().getPagePoiDeviceSameCity();
        if (pagePoiDeviceSameCity == null) {
            pagePoiDeviceSameCity = "";
        }
        trackerData.put("page_poi_device_samecity", pagePoiDeviceSameCity);
        String eventType = feedParam.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        trackerData.put("enter_from", eventType);
        String extraParams = feedParam.getPoiFeedParam().getExtraParams();
        if (extraParams == null) {
            extraParams = "";
        }
        trackerData.put("extra_params", extraParams);
        trackerData.put("auto_show_panel", String.valueOf(feedParam.getPoiFeedParam().getAutoShowPanel()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        linkedHashMap.put("tracker_data", feedParam.getPoiFeedParam().getTrackerData());
        String eventType2 = feedParam.getEventType();
        if (eventType2 == null) {
            eventType2 = "";
        }
        linkedHashMap.put("enter_from", eventType2);
        linkedHashMap.put("position", Integer.valueOf(feedParam.getPoiFeedParam().getFeedLynxCardPosition()));
        String poiDeviceSameCity = feedParam.getPoiFeedParam().getPoiDeviceSameCity();
        if (poiDeviceSameCity == null) {
            poiDeviceSameCity = "";
        }
        linkedHashMap.put("poi_device_samecity", poiDeviceSameCity);
        Pair[] pairArr = new Pair[3];
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[0] = TuplesKt.to("aweme_id", aid);
        String desc = aweme.getDesc();
        if (desc != null) {
            str2 = desc;
        }
        pairArr[1] = TuplesKt.to("desc", str2);
        Pair[] pairArr2 = new Pair[4];
        User author = aweme.getAuthor();
        Integer numValueOf = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        pairArr2[0] = TuplesKt.to("uid", uid);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        pairArr2[1] = TuplesKt.to("nick_name", nickname);
        User author3 = aweme.getAuthor();
        if (author3 != null) {
            avatarMedium = author3.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        pairArr2[2] = TuplesKt.to("avatar_medium", GsonUtil.toJson(avatarMedium));
        User author4 = aweme.getAuthor();
        if (author4 != null) {
            numValueOf = Integer.valueOf(author4.getFollowStatus());
        }
        pairArr2[3] = TuplesKt.to("follow_status", numValueOf);
        pairArr[2] = TuplesKt.to("author", MapsKt__MapsKt.mapOf(pairArr2));
        linkedHashMap.put("aweme", MapsKt__MapsKt.mapOf(pairArr));
        String feedLynxCardSyncData = feedParam.getPoiFeedParam().getFeedLynxCardSyncData();
        if (feedLynxCardSyncData != null) {
            linkedHashMap.put("sync_data", feedLynxCardSyncData);
        }
        return linkedHashMap;
    }

    public static void LJFF(Aweme aweme, FeedParam param, BulletContainerView bulletView) {
        PoiBizStruct poiBizStruct;
        PoiLynxStruct poiLynxStruct;
        String lynxUrl;
        String rawData;
        String sessionId;
        PoiFeedParam poiFeedParam;
        String poiId;
        PoiFeedParam poiFeedParam2;
        String backendType;
        String str;
        String str2;
        PoiBackendType poiBackendType;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(bulletView, "bulletView");
        PoiBizStruct poiBizStruct2 = aweme.getPoiBizStruct();
        if (poiBizStruct2 != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiLynxStruct = poiBizStruct.getPoiLynxStruct()) != null && (lynxUrl = poiLynxStruct.getLynxUrl()) != null) {
            PoiFeedParam poiFeedParam3 = param.getPoiFeedParam();
            if (poiFeedParam3 != null && (sessionId = poiFeedParam3.getSessionId()) != null && sessionId.length() != 0) {
                boolean zLIZIZ = C160M.LIZIZ(aweme.getPoiStruct());
                Pair[] pairArr = new Pair[6];
                PoiStruct poiStruct = aweme.getPoiStruct();
                String str3 = "";
                if ((poiStruct == null || (poiId = poiStruct.poiId) == null) && ((poiFeedParam = param.getPoiFeedParam()) == null || (poiId = poiFeedParam.getPoiId()) == null)) {
                    poiId = "";
                }
                pairArr[0] = TuplesKt.to("poi_id", poiId);
                PoiStruct poiStruct2 = aweme.getPoiStruct();
                if ((poiStruct2 == null || (poiBackendType = poiStruct2.poiBackendType) == null || (backendType = poiBackendType.getCode()) == null) && ((poiFeedParam2 = param.getPoiFeedParam()) == null || (backendType = poiFeedParam2.getBackendType()) == null)) {
                    backendType = "";
                }
                pairArr[1] = TuplesKt.to("poi_backend_type", backendType);
                if (zLIZIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[2] = TuplesKt.to("poi_device_samecity", str);
                String aid = aweme.getAid();
                if (aid != null) {
                    str3 = aid;
                }
                pairArr[3] = TuplesKt.to("group_id", str3);
                pairArr[4] = TuplesKt.to("author_id", aweme.getAuthorUid());
                if (aweme.isOgcAweme()) {
                    str2 = "ogc_video";
                } else {
                    str2 = "poi_grid";
                }
                pairArr[5] = TuplesKt.to("detail_enter_method", str2);
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                if (C041T.LIZ(param.getPreviousPage())) {
                    mapHashMapOf.put("poi_enter_page", param.getPreviousPage());
                }
                C167H.LJII(sessionId, mapHashMapOf);
                List<String> list = C028L.LIZ;
                String strLIZ = C028L.LIZ(lynxUrl, MapsKt__MapsKt.hashMapOf(TuplesKt.to("trace_session_id", sessionId)), null, 12);
                if (strLIZ != null) {
                    lynxUrl = strLIZ;
                }
            }
            Uri uriOldToNew = BulletUriBuilder.oldToNew(lynxUrl);
            ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
            PoiLynxStruct poiLynxStruct2 = poiBizStruct2.getPoiLynxStruct();
            if (poiLynxStruct2 != null) {
                rawData = poiLynxStruct2.getRawData();
            } else {
                rawData = null;
            }
            bulletView.loadUri(uriOldToNew, null, iCubeServiceCreateICubeServicebyMonsterPlugin.getContextProviderFactory(LIZLLL(rawData, param, aweme)), null);
        }
    }
}
