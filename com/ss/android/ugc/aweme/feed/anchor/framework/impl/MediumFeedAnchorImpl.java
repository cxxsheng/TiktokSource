package com.ss.android.ugc.aweme.feed.anchor.framework.impl;

import X.C1540170q4a;
import X.C543870LEo;
import X.C946520ad5;
import X.InterfaceC1659530tB6;
import X.InterfaceC21639419fh;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.MediumFeedAnchorImpl;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPageABTestKeysList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.IPDetailPageCacheManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class MediumFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile MediumFeedAnchorImpl d;
    public boolean a;
    public float b;
    public boolean c;

    public static MediumFeedAnchorImpl LIZJ() {
        if (d == null) {
            synchronized (MediumFeedAnchorImpl.class) {
                if (d == null) {
                    d = new MediumFeedAnchorImpl();
                }
            }
        }
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 11;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJIIIIZZ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String eventType;
        String aid;
        String authorUid;
        String str;
        String str2;
        String str3;
        String str4;
        Pair[] pairArr = new Pair[4];
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String str5 = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", eventType);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        pairArr[2] = TuplesKt.to("enter_method", "click_label");
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[3] = TuplesKt.to("author_id", authorUid);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        try {
            HashMap map = (HashMap) GsonUtil.fromJson(commonAnchorBasicInfoStruct.tracerInfo, (Class) new HashMap().getClass());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    mapHashMapOf.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.med31", "pro12mp", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo == null || (str = anchorTextInfo.content) == null) {
            str = "";
        }
        mapHashMapOf.put("anchor_title", str);
        AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct.suffix;
        if (anchorTextInfo2 == null || (str2 = anchorTextInfo2.content) == null) {
            str2 = "";
        }
        mapHashMapOf.put("anchor_title_sub_tag", str2);
        mapHashMapOf.put("anchor_type", "entertainment");
        AnchorTextInfo anchorTextInfo3 = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo3 == null || (str3 = anchorTextInfo3.content) == null) {
            str3 = "";
        }
        mapHashMapOf.put("ysz_name", str3);
        AnchorTextInfo anchorTextInfo4 = commonAnchorBasicInfoStruct.title;
        if (anchorTextInfo4 == null || (str4 = anchorTextInfo4.content) == null) {
            str4 = "";
        }
        mapHashMapOf.put("ysz_type", str4);
        String str6 = commonAnchorBasicInfoStruct.id;
        if (str6 != null) {
            str5 = str6;
        }
        mapHashMapOf.put("ysz_cid", str5);
        return mapHashMapOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LJIIIIZZ(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIJJI(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LJIIIIZZ(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(final View anchorView, final VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) throws NumberFormatException {
        final Activity activity;
        final String str;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Context context = anchorView.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
            Aweme aweme = videoItemParams.getAweme();
            if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (anchorAction = commonAnchorBasicInfoStruct.action) == null || (str = anchorAction.schema) == null) {
                str = "aweme://lynxview_popup/?use_bdx=1&use_gecko_first=1&popup_enter_type=bottom&drag_by_gesture=1&close_by_gesture=1&height_percent=75&drag_height_percent=90&drag_back=0&radius=20&close_by_mask=1&surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fies%2Fdouyin%2Ffe_app_lynx%2Ffe_app_lynx%2Fpages%2Fmovie_popup_modal%2Ftemplate.js&channel=fe_app_lynx&bundle=pages/movie_popup_modal/template.js";
            }
            if (Intrinsics.areEqual(Uri.parse(str).getHost(), "annie_redirect")) {
                AnnieX annieX = AnnieX.INSTANCE;
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                annieX.getClass();
                if (!AnnieX.LJFF((Application) applicationContext).redirect(str, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0e70
                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onSuccess(String finalSchema) throws NumberFormatException {
                        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                        this.LIZ.LIZLLL(activity, anchorView, finalSchema, videoItemParams, true);
                    }

                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onFail(int i, String msg) throws NumberFormatException {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFail errorCode:");
                        sb.append(i);
                        sb.append("   errorMsg:");
                        sb.append(msg);
                        ALog.d("DPPLongVideoUtils", StringBuilderCache.release(sb));
                        this.LIZ.LIZLLL(activity, anchorView, str, videoItemParams, false);
                    }
                })) {
                    LIZLLL(activity, anchorView, str, videoItemParams, false);
                    return true;
                }
                return true;
            }
            LIZLLL(activity, anchorView, str, videoItemParams, false);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        String eventType;
        String eventType2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (anchorAction = commonAnchorBasicInfoStruct.action) == null || (str = anchorAction.schema) == null) {
            str = "aweme://lynxview_popup/?use_bdx=1&use_gecko_first=1&popup_enter_type=bottom&drag_by_gesture=1&close_by_gesture=1&height_percent=75&drag_height_percent=90&drag_back=0&radius=20&close_by_mask=1&surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fies%2Fdouyin%2Ffe_app_lynx%2Ffe_app_lynx%2Fpages%2Fmovie_popup_modal%2Ftemplate.js&channel=fe_app_lynx&bundle=pages/movie_popup_modal/template.js";
        }
        String queryParameter = Uri.parse(str).getQueryParameter("cid");
        Aweme aweme2 = videoItemParams.getAweme();
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String str2 = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 != null && (eventType2 = feedParamLJJ2.getEventType()) != null) {
            str2 = eventType2;
        }
        IPDetailPageCacheManager.LIZLLL(aweme2, eventType, str2, queryParameter, "ysz_ip_detail_page_from_feed_anchor");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final Activity activity, View view, String str, final VideoItemParams videoItemParams, boolean z) throws NumberFormatException {
        String eventType;
        String str2;
        String eventType2;
        String str3;
        String str4;
        String str5;
        String aid;
        int i;
        final FragmentActivity fragmentActivity;
        Object obj;
        Unit unit;
        IFeedViewHolder currentViewHolderP;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        String authorUid;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        CommonAnchorStruct commonAnchorStruct3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorTextInfo anchorTextInfo2;
        CommonAnchorStruct commonAnchorStruct4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("锚点重定向scheme是否成功 ");
        boolean z2 = true;
        if (!z) {
            z2 = false;
        }
        sb.append(z2);
        ALog.d("DPPLongVideoUtils", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String str6 = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str7 : queryParameterNames) {
            if (!Intrinsics.areEqual(str7, "previous_page")) {
                builderClearQuery.appendQueryParameter(str7, uri.getQueryParameter(str7));
            }
        }
        builderClearQuery.appendQueryParameter("previous_page", eventType);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        Uri.Builder builderAppendQueryParameter = uriBuild.buildUpon().appendQueryParameter("radius", "50");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (commonAnchorStruct4 = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct4 = commonAnchorStruct4.basicInfo) == null || (str2 = commonAnchorBasicInfoStruct4.id) == null) {
            str2 = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("id_str", str2);
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 == null || (eventType2 = feedParamLJJ2.getEventType()) == null) {
            eventType2 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("from", eventType2);
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (commonAnchorStruct3 = aweme2.commonAnchor) == null || (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc) == null || (str3 = anchorTextInfo2.content) == null) {
            str3 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_title", str3);
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 == null || (commonAnchorStruct2 = aweme3.commonAnchor) == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) == null || (str4 = commonAnchorBasicInfoStruct2.id) == null) {
            str4 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("anchor_id", str4);
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 == null || (commonAnchorStruct = aweme4.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (anchorTextInfo = commonAnchorBasicInfoStruct.title) == null || (str5 = anchorTextInfo.content) == null) {
            str5 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("anchor_title_tag", str5);
        Aweme aweme5 = videoItemParams.getAweme();
        if (aweme5 == null || (aid = aweme5.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("group_id", aid);
        Aweme aweme6 = videoItemParams.getAweme();
        if (aweme6 != null && (authorUid = aweme6.getAuthorUid()) != null) {
            str6 = authorUid;
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("author_id", str6).appendQueryParameter("enter_position", "anchor").appendQueryParameter("enter_from", "anchor");
        if (builderAppendQueryParameter8 != null) {
            builderAppendQueryParameter8.appendQueryParameter("works_detail_business_ab_test_keys_list", FormatExtensionKtKt.toJSONString(DetailPageABTestKeysList.LIZIZ.getValue()));
            int screenHeight = ScreenUtils.getScreenHeight(view.getContext());
            String queryParameter = builderAppendQueryParameter8.build().getQueryParameter("height_percent");
            if (queryParameter != null) {
                i = Integer.parseInt(queryParameter);
            } else {
                i = 0;
            }
            this.b = (screenHeight * i) / 100;
            String string = builderAppendQueryParameter8.toString();
            Intrinsics.checkNotNull(string);
            final OnShowHeightChangeListener onShowHeightChangeListener = null;
            if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "hunter_popup", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "lynxview_popup", false, 2, (Object) null)) {
                if (z) {
                    JsonObject jsonObjectLIZJ = IPDetailPageCacheManager.LIZJ(videoItemParams.getAweme(), "ysz_ip_detail_page_from_feed_anchor");
                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                    Uri uriBuild2 = builderAppendQueryParameter8.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
                    RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                    LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                    Map<String, Object> mapLIZ = IPDetailPageCacheManager.LIZ(jsonObjectLIZJ);
                    companion.getClass();
                    routerOpenConfig.setLynxInitData(LynxInitDataWrapper.Companion.LIZ(mapLIZ));
                    bulletSdk.open(activity, uriBuild2, routerOpenConfig, "default_bid");
                    return;
                }
                SmartRouter.buildRoute(activity, string).open();
                return;
            }
            if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
                return;
            }
            Uri uri2 = Uri.parse(string);
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS391S0000000_33.get$arr$(BuildConfig.VERSION_CODE));
            }
            this.c = false;
            BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e6z
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetDismissed() {
                    String eventType3;
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                    if (onShowHeightChangeListener2 != null) {
                        onShowHeightChangeListener2.onShowHeightChange(0.0f, this.b);
                    }
                    if (this.a) {
                        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                        FeedParam feedParamLJJ3 = videoItemParams.LJJ();
                        if (feedParamLJJ3 == null || (eventType3 = feedParamLJJ3.getEventType()) == null) {
                            eventType3 = "";
                        }
                        iInterceptVideoPlayLIZJ.LIZIZ(false, eventType3, "MediumFeedAnchorImpl", (FragmentActivity) activity, true, false, null);
                        this.a = false;
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onExitOutProgressUpdate(float f) {
                    OnShowHeightChangeListener onShowHeightChangeListener2;
                    MediumFeedAnchorImpl mediumFeedAnchorImpl = this;
                    if (!mediumFeedAnchorImpl.c) {
                        float f2 = mediumFeedAnchorImpl.b;
                        if (f2 > 0.0f && (onShowHeightChangeListener2 = onShowHeightChangeListener) != null) {
                            onShowHeightChangeListener2.onShowHeightChange((1 - f) * f2, f2);
                        }
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onEnterInProgressUpdate(float f) {
                    OnShowHeightChangeListener onShowHeightChangeListener2;
                    if (f == 1.0f) {
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(true);
                    }
                    float f2 = this.b;
                    if (f2 > 0.0f && (onShowHeightChangeListener2 = onShowHeightChangeListener) != null) {
                        onShowHeightChangeListener2.onShowHeightChange(f * f2, f2);
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i2) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i2 != 3 && i2 != 4) {
                        if (i2 == 5) {
                            DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                            return;
                        }
                        return;
                    }
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(true);
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    boolean z3;
                    String eventType3;
                    String eventType4;
                    OnShowHeightChangeListener onShowHeightChangeListener2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (f < 0.0f && (onShowHeightChangeListener2 = onShowHeightChangeListener) != null) {
                        float f2 = this.b;
                        onShowHeightChangeListener2.onShowHeightChange((1 + f) * f2, f2);
                    }
                    if (f == -1.0f) {
                        MediumFeedAnchorImpl mediumFeedAnchorImpl = this;
                        mediumFeedAnchorImpl.c = true;
                        OnShowHeightChangeListener onShowHeightChangeListener3 = onShowHeightChangeListener;
                        if (onShowHeightChangeListener3 != null) {
                            onShowHeightChangeListener3.onShowHeightChange(0.0f, mediumFeedAnchorImpl.b);
                        }
                    } else if (f > -1.0f) {
                        this.c = false;
                    }
                    if (f == 1.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String str8 = "";
                    if (z3 && !this.a) {
                        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                        FeedParam feedParamLJJ3 = videoItemParams.LJJ();
                        if (feedParamLJJ3 != null && (eventType4 = feedParamLJJ3.getEventType()) != null) {
                            str8 = eventType4;
                        }
                        iInterceptVideoPlayLIZJ.LIZIZ(true, str8, "MediumFeedAnchorImpl", (FragmentActivity) activity, true, false, null);
                        this.a = true;
                        return;
                    }
                    if (!this.a) {
                        return;
                    }
                    IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                    FeedParam feedParamLJJ4 = videoItemParams.LJJ();
                    if (feedParamLJJ4 != null && (eventType3 = feedParamLJJ4.getEventType()) != null) {
                        str8 = eventType3;
                    }
                    iInterceptVideoPlayLIZJ2.LIZIZ(false, str8, "MediumFeedAnchorImpl", (FragmentActivity) activity, true, false, null);
                    this.a = false;
                }
            };
            try {
                if (TextUtils.equals(uri2.getHost(), "hunter_popup")) {
                    HunterPopup.Companion companion2 = HunterPopup.Companion;
                    Intrinsics.checkNotNull(uri2);
                    companion2.showPopup(activity, uri2, null, null, bottomSheetCallback);
                    unit = Unit.INSTANCE;
                } else {
                    Intrinsics.checkNotNull(uri2);
                    PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uri2, new Bundle(), fragmentActivity);
                    popupFragmentConfig.setType(PopupType.DRAGGABLE);
                    C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                    C543870LEo c543870LEo = new C543870LEo();
                    c1540170q4a.getClass();
                    AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c543870LEo, AbsPopupFragment.class);
                    absPopupFragmentLIZ.addPopupDragCallback(bottomSheetCallback);
                    absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
                    unit = absPopupFragmentLIZ;
                }
                Result.m1866constructorimpl(unit);
                obj = unit;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.im.med31", "spopfr", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Result.m1873isSuccessimpl(obj);
        }
    }
}
