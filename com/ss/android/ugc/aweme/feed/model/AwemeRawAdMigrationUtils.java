package com.ss.android.ugc.aweme.feed.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.model.AdxCoinTask;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import com.ss.android.ugc.aweme.feed.model.playable.SignalLaunchMatchInfo;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.live.BooleanTypeAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AwemeRawAdMigrationUtils {
    public static final Gson gson;
    public static final AwemeRawAdMigrationUtils INSTANCE = new AwemeRawAdMigrationUtils();
    public static final Lazy migrationHandlers$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(531));

    public static Gson LIZIZ() {
        return gson;
    }

    @JvmStatic
    public static final void LIZLLL(AwemeRawAd awemeRawAd) {
        AwemeAdData awemeAdData;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        Object objCreateFailure9;
        Object objCreateFailure10;
        Object objCreateFailure11;
        Object objCreateFailure12;
        Object objCreateFailure13;
        Object objCreateFailure14;
        Object objCreateFailure15;
        Object objCreateFailure16;
        Object objCreateFailure17;
        Object objCreateFailure18;
        Object objCreateFailure19;
        Object objCreateFailure20;
        Object objCreateFailure21;
        Object objCreateFailure22;
        Object objCreateFailure23;
        Object objCreateFailure24;
        Object objCreateFailure25;
        Object objCreateFailure26;
        Object objCreateFailure27;
        Object obj;
        if (awemeRawAd != null) {
            AwemeAdData awemeAdData2 = awemeRawAd.adData;
            if ((awemeAdData2 == null || !awemeAdData2.getDisableMapping()) && (awemeAdData = awemeRawAd.adData) != null) {
                awemeRawAd.setAdSourceType(awemeAdData.getAdSourceType());
                awemeRawAd.setAppIcon(awemeAdData.getAppIcon());
                awemeRawAd.setPackageName(awemeAdData.getPackageName());
                awemeRawAd.setAppName(awemeAdData.getAppName());
                awemeRawAd.setDownloadUrl(awemeAdData.getDownloadUrl());
                awemeRawAd.setHideIfExists(awemeAdData.getHideIfExists());
                String appPkgInfo = awemeAdData.getAppPkgInfo();
                try {
                    INSTANCE.getClass();
                    Gson gson2 = gson;
                    objCreateFailure = gson2 != null ? gson2.fromJson(appPkgInfo, new TypeToken<AppPkgInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$1
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                awemeRawAd.setAppPkgInfo((AppPkgInfo) objCreateFailure);
                awemeRawAd.set_appLike(awemeAdData.getAppLike());
                awemeRawAd.setAppInstall(awemeAdData.getAppInstall());
                awemeRawAd.set_appCategory(awemeAdData.getAppCategory());
                awemeRawAd.setType(awemeAdData.getType());
                awemeRawAd.setDisplayType(awemeAdData.getDisplayType());
                awemeRawAd.setOpenUrl(awemeAdData.getOpenUrl());
                String openUrls = awemeAdData.getOpenUrls();
                try {
                    INSTANCE.getClass();
                    Gson gson3 = gson;
                    objCreateFailure2 = gson3 != null ? gson3.fromJson(openUrls, new TypeToken<List<? extends OpenUrlModel>>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$2
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                awemeRawAd.setOpenUrls((List) objCreateFailure2);
                awemeRawAd.setLandingPageOpenUrl(awemeAdData.getLandingPageOpenUrl());
                awemeRawAd.setMicroAppUrl(awemeAdData.getMicroAppUrl());
                String playTrackUrlList = awemeAdData.getPlayTrackUrlList();
                try {
                    INSTANCE.getClass();
                    Gson gson4 = gson;
                    objCreateFailure3 = gson4 != null ? gson4.fromJson(playTrackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$3
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                if (Result.m1872isFailureimpl(objCreateFailure3)) {
                    objCreateFailure3 = null;
                }
                awemeRawAd.setPlayTrackUrlList((UrlModel) objCreateFailure3);
                String playOverTrackUrlList = awemeAdData.getPlayOverTrackUrlList();
                try {
                    INSTANCE.getClass();
                    Gson gson5 = gson;
                    objCreateFailure4 = gson5 != null ? gson5.fromJson(playOverTrackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$4
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure4);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure4 = ResultKt.createFailure(th4);
                    Result.m1866constructorimpl(objCreateFailure4);
                }
                if (Result.m1872isFailureimpl(objCreateFailure4)) {
                    objCreateFailure4 = null;
                }
                awemeRawAd.setPlayOverTrackUrlList((UrlModel) objCreateFailure4);
                String avatarUser = awemeAdData.getAvatarUser();
                try {
                    INSTANCE.getClass();
                    Gson gson6 = gson;
                    objCreateFailure5 = gson6 != null ? gson6.fromJson(avatarUser, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$5
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure5);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure5 = ResultKt.createFailure(th5);
                    Result.m1866constructorimpl(objCreateFailure5);
                }
                if (Result.m1872isFailureimpl(objCreateFailure5)) {
                    objCreateFailure5 = null;
                }
                awemeRawAd.setAvatarUser((UrlModel) objCreateFailure5);
                awemeRawAd.set_effectivePlayTime(awemeAdData.getEffectivePlayTime());
                String effectivePlayTrackUrlList = awemeAdData.getEffectivePlayTrackUrlList();
                try {
                    INSTANCE.getClass();
                    Gson gson7 = gson;
                    objCreateFailure6 = gson7 != null ? gson7.fromJson(effectivePlayTrackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$6
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure6);
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure6 = ResultKt.createFailure(th6);
                    Result.m1866constructorimpl(objCreateFailure6);
                }
                if (Result.m1872isFailureimpl(objCreateFailure6)) {
                    objCreateFailure6 = null;
                }
                awemeRawAd.setEffectivePlayTrackUrlList((UrlModel) objCreateFailure6);
                awemeRawAd.setVideoTranspose(awemeAdData.getVideoTranspose());
                awemeRawAd.setDsp(awemeAdData.isDsp());
                awemeRawAd.setSystemOrigin(awemeAdData.getSystemOrigin());
                awemeRawAd.setDouPlusType(awemeAdData.getDouPlusType());
                awemeRawAd.setGroupId(awemeAdData.getGroupId());
                awemeRawAd.setAllowDspAutoJump(awemeAdData.getAllowDspAutoJump());
                awemeRawAd.setDisableUserprofileAdLabel(awemeAdData.getDisableUserprofileAdLabel());
                awemeRawAd.setShowAdAfterInteraction(awemeAdData.getShowAdAfterInteraction());
                awemeRawAd.setInteractionSeconds(awemeAdData.getInteractionSeconds());
                awemeRawAd.setSchemaName(awemeAdData.getSchemaName());
                awemeRawAd.setTipsType(awemeAdData.getTipsType());
                awemeRawAd.setPreloadWeb(awemeAdData.getPreloadWeb());
                awemeRawAd.setDisableAutoTrackClick(awemeAdData.getDisableAutoTrackClick());
                awemeRawAd.setDisableAdLink(awemeAdData.getDisableAdLink());
                awemeRawAd.setPhoneKey(awemeAdData.getPhoneKey());
                awemeRawAd.setInstancePhoneId(awemeAdData.getInstancePhoneId());
                String nativeSiteConfig = awemeAdData.getNativeSiteConfig();
                try {
                    INSTANCE.getClass();
                    Gson gson8 = gson;
                    objCreateFailure7 = gson8 != null ? gson8.fromJson(nativeSiteConfig, new TypeToken<NativeSiteConfig>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$7
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure7);
                } catch (Throwable th7) {
                    CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure7 = ResultKt.createFailure(th7);
                    Result.m1866constructorimpl(objCreateFailure7);
                }
                if (Result.m1872isFailureimpl(objCreateFailure7)) {
                    objCreateFailure7 = null;
                }
                awemeRawAd.setNativeSiteConfig((NativeSiteConfig) objCreateFailure7);
                awemeRawAd.setNativeSiteAdInfo(awemeAdData.getNativeSiteAdInfo());
                awemeRawAd.setUseOrdinaryWeb(awemeAdData.getUseOrdinaryWeb());
                awemeRawAd.setLinkMode(awemeAdData.getMLinkMode());
                String adCoinTask = awemeAdData.getAdCoinTask();
                try {
                    INSTANCE.getClass();
                    Gson gson9 = gson;
                    objCreateFailure8 = gson9 != null ? gson9.fromJson(adCoinTask, new TypeToken<AdxCoinTask>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$8
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure8);
                } catch (Throwable th8) {
                    CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure8 = ResultKt.createFailure(th8);
                    Result.m1866constructorimpl(objCreateFailure8);
                }
                if (Result.m1872isFailureimpl(objCreateFailure8)) {
                    objCreateFailure8 = null;
                }
                awemeRawAd.setAdxCoinTask((AdxCoinTask) objCreateFailure8);
                awemeRawAd.setExtraEffectivePlayAction(awemeAdData.getExtraEffectivePlayAction());
                awemeRawAd.setQuickAppUrl(awemeAdData.getQuickAppUrl());
                awemeRawAd.setEnableFilterSameVideo(awemeAdData.getEnableFilterSameVideo());
                awemeRawAd.setCommentExtra(awemeAdData.getCommentExtra());
                awemeRawAd.setDownloadMode(awemeAdData.getMDownloadMode());
                awemeRawAd.setWebType(awemeAdData.getWebType());
                String adDislikeModel = awemeAdData.getAdDislikeModel();
                try {
                    INSTANCE.getClass();
                    Gson gson10 = gson;
                    objCreateFailure9 = gson10 != null ? gson10.fromJson(adDislikeModel, new TypeToken<AdDislikeModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$9
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure9);
                } catch (Throwable th9) {
                    CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure9 = ResultKt.createFailure(th9);
                    Result.m1866constructorimpl(objCreateFailure9);
                }
                if (Result.m1872isFailureimpl(objCreateFailure9)) {
                    objCreateFailure9 = null;
                }
                awemeRawAd.setAdDislikeModel((AdDislikeModel) objCreateFailure9);
                String playableLandPageConfig = awemeAdData.getPlayableLandPageConfig();
                try {
                    INSTANCE.getClass();
                    Gson gson11 = gson;
                    objCreateFailure10 = gson11 != null ? gson11.fromJson(playableLandPageConfig, new TypeToken<PlayableLandPageConfig>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$10
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure10);
                } catch (Throwable th10) {
                    CatcherTrace.reportThrowable(th10, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure10 = ResultKt.createFailure(th10);
                    Result.m1866constructorimpl(objCreateFailure10);
                }
                if (Result.m1872isFailureimpl(objCreateFailure10)) {
                    objCreateFailure10 = null;
                }
                awemeRawAd.setPlayableLandPageConfig((PlayableLandPageConfig) objCreateFailure10);
                String ads4Ads = awemeAdData.getAds4Ads();
                try {
                    INSTANCE.getClass();
                    Gson gson12 = gson;
                    objCreateFailure11 = gson12 != null ? gson12.fromJson(ads4Ads, new TypeToken<Ads4AdsData>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$11
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure11);
                } catch (Throwable th11) {
                    CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure11 = ResultKt.createFailure(th11);
                    Result.m1866constructorimpl(objCreateFailure11);
                }
                if (Result.m1872isFailureimpl(objCreateFailure11)) {
                    objCreateFailure11 = null;
                }
                awemeRawAd.setAds4adsData((Ads4AdsData) objCreateFailure11);
                awemeRawAd.setGetAdTime(awemeAdData.getGetAdTime());
                awemeRawAd.setGetAdStatus(awemeAdData.getGetAdStatus());
                awemeRawAd.setRecommendExtra(awemeAdData.getRecommendExtra());
                String pkgInfos = awemeAdData.getPkgInfos();
                try {
                    INSTANCE.getClass();
                    Gson gson13 = gson;
                    objCreateFailure12 = gson13 != null ? gson13.fromJson(pkgInfos, new TypeToken<PkgInfos>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$12
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure12);
                } catch (Throwable th12) {
                    CatcherTrace.reportThrowable(th12, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure12 = ResultKt.createFailure(th12);
                    Result.m1866constructorimpl(objCreateFailure12);
                }
                if (Result.m1872isFailureimpl(objCreateFailure12)) {
                    objCreateFailure12 = null;
                }
                awemeRawAd.setPkgInfos((PkgInfos) objCreateFailure12);
                String appRawData = awemeAdData.getAppRawData();
                try {
                    INSTANCE.getClass();
                    Gson gson14 = gson;
                    objCreateFailure13 = gson14 != null ? gson14.fromJson(appRawData, new TypeToken<AppRawData>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$13
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure13);
                } catch (Throwable th13) {
                    CatcherTrace.reportThrowable(th13, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure13 = ResultKt.createFailure(th13);
                    Result.m1866constructorimpl(objCreateFailure13);
                }
                if (Result.m1872isFailureimpl(objCreateFailure13)) {
                    objCreateFailure13 = null;
                }
                awemeRawAd.setAppRawData((AppRawData) objCreateFailure13);
                awemeRawAd.liveRoom = awemeAdData.getLiveRoom();
                awemeRawAd.setHideWebButton(awemeAdData.getHideWebButton());
                awemeRawAd.setAppData(awemeAdData.getAppData());
                awemeRawAd.setLiveActionExtra(awemeAdData.getLiveActionExtra());
                awemeRawAd.setSecRenQiBaoBuyerId(awemeAdData.getSecRenQiBaoBuyerId());
                awemeRawAd.setEcpRedPack(awemeAdData.getEcpRedPack());
                String matchInfo = awemeAdData.getMatchInfo();
                try {
                    INSTANCE.getClass();
                    Gson gson15 = gson;
                    objCreateFailure14 = gson15 != null ? gson15.fromJson(matchInfo, new TypeToken<SignalLaunchMatchInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$14
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure14);
                } catch (Throwable th14) {
                    CatcherTrace.reportThrowable(th14, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure14 = ResultKt.createFailure(th14);
                    Result.m1866constructorimpl(objCreateFailure14);
                }
                if (Result.m1872isFailureimpl(objCreateFailure14)) {
                    objCreateFailure14 = null;
                }
                awemeRawAd.setMatchInfo((SignalLaunchMatchInfo) objCreateFailure14);
                awemeRawAd.setAdId(awemeAdData.getAdId());
                awemeRawAd.setCreativeId(awemeAdData.getCreativeId());
                awemeRawAd.setSource(awemeAdData.getSource());
                awemeRawAd.setTitle(awemeAdData.getTitle());
                awemeRawAd.setWebUrl(awemeAdData.getWebUrl());
                awemeRawAd.setWebTitle(awemeAdData.getWebTitle());
                String trackUrlList = awemeAdData.getTrackUrlList();
                try {
                    INSTANCE.getClass();
                    Gson gson16 = gson;
                    objCreateFailure15 = gson16 != null ? gson16.fromJson(trackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$15
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure15);
                } catch (Throwable th15) {
                    CatcherTrace.reportThrowable(th15, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure15 = ResultKt.createFailure(th15);
                    Result.m1866constructorimpl(objCreateFailure15);
                }
                if (Result.m1872isFailureimpl(objCreateFailure15)) {
                    objCreateFailure15 = null;
                }
                awemeRawAd.setTrackUrlList((UrlModel) objCreateFailure15);
                String clickTrackUrlList = awemeAdData.getClickTrackUrlList();
                try {
                    INSTANCE.getClass();
                    Gson gson17 = gson;
                    objCreateFailure16 = gson17 != null ? gson17.fromJson(clickTrackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$16
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure16);
                } catch (Throwable th16) {
                    CatcherTrace.reportThrowable(th16, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure16 = ResultKt.createFailure(th16);
                    Result.m1866constructorimpl(objCreateFailure16);
                }
                if (Result.m1872isFailureimpl(objCreateFailure16)) {
                    objCreateFailure16 = null;
                }
                awemeRawAd.setClickTrackUrlList((UrlModel) objCreateFailure16);
                awemeRawAd.setPreview(awemeAdData.isPreview());
                awemeRawAd.setVideoId(awemeAdData.getVideoId());
                awemeRawAd.setReportEnable(awemeAdData.getReportEnable());
                awemeRawAd.setAdSourceType(awemeAdData.getAdSourceType());
                awemeRawAd.setActionExtra(awemeAdData.getActionExtra());
                awemeRawAd.setCouponToken(awemeAdData.getCouponToken());
                awemeRawAd.setCustomerId(awemeAdData.getCustomerId());
                awemeRawAd.setSearchAfterPushingEnable(awemeAdData.getSearchAfterPushingEnable());
                awemeRawAd.setSearchAfterPushingAnim(awemeAdData.getSearchAfterPushingAnim());
                awemeRawAd.setSearchAfterPushingScene(awemeAdData.getSearchAfterPushingScene());
                String searchAdData = awemeAdData.getSearchAdData();
                try {
                    INSTANCE.getClass();
                    Gson gson18 = gson;
                    objCreateFailure17 = gson18 != null ? gson18.fromJson(searchAdData, new TypeToken<SearchData>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$17
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure17);
                } catch (Throwable th17) {
                    CatcherTrace.reportThrowable(th17, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure17 = ResultKt.createFailure(th17);
                    Result.m1866constructorimpl(objCreateFailure17);
                }
                if (Result.m1872isFailureimpl(objCreateFailure17)) {
                    objCreateFailure17 = null;
                }
                awemeRawAd.setSearchAdData((SearchData) objCreateFailure17);
                awemeRawAd.setButtonText(awemeAdData.getButtonText());
                awemeRawAd.setOriginalSystemOrigin(awemeAdData.getOriginalSystemOrigin());
                awemeRawAd.setLearnMoreBgColor(awemeAdData.getLearnMoreBgColor());
                awemeRawAd.setUseGoodsDetail(awemeAdData.getUseGoodsDetail());
                awemeRawAd.setProfileWithIM(awemeAdData.getProfileWithIM());
                awemeRawAd.setEnterFromMerge(awemeAdData.getEnterFromMerge());
                awemeRawAd.setExternalAction(awemeAdData.getExternalAction());
                awemeRawAd.setInspireInfoStr(awemeAdData.getInspireInfo());
                String mAdQpons = awemeAdData.getMAdQpons();
                try {
                    INSTANCE.getClass();
                    Gson gson19 = gson;
                    objCreateFailure18 = gson19 != null ? gson19.fromJson(mAdQpons, new TypeToken<List<? extends AdQpons>>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$18
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure18);
                } catch (Throwable th18) {
                    CatcherTrace.reportThrowable(th18, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure18 = ResultKt.createFailure(th18);
                    Result.m1866constructorimpl(objCreateFailure18);
                }
                if (Result.m1872isFailureimpl(objCreateFailure18)) {
                    objCreateFailure18 = null;
                }
                awemeRawAd.setAdQpons((List) objCreateFailure18);
                awemeRawAd.setLiveActivityExtra(awemeAdData.getLiveActivityExtra());
                awemeRawAd.setAdEcomLiveParams(awemeAdData.getAdEcomLiveParams());
                awemeRawAd.setWebviewType(awemeAdData.getWebviewType());
                awemeRawAd.setAdSwitchStatus(awemeAdData.getAdSwitchStatus());
                awemeRawAd.setAdxCoinLiveAd(awemeAdData.isAdxCoinLiveAd());
                awemeRawAd.setAdxCoinCoolSec(awemeAdData.getAdxCoinCoolSec());
                awemeRawAd.setSearchWordsSugSeconds(awemeAdData.getSearchWordsSugSeconds());
                awemeRawAd.setStock_type(awemeAdData.getStock_type());
                awemeRawAd.setAnchor_click_event_type(awemeAdData.getAnchorClickEventType());
                String imageAdData = awemeAdData.getImageAdData();
                try {
                    INSTANCE.getClass();
                    Gson gson20 = gson;
                    objCreateFailure19 = gson20 != null ? gson20.fromJson(imageAdData, new TypeToken<ImageAdData>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$19
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure19);
                } catch (Throwable th19) {
                    CatcherTrace.reportThrowable(th19, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure19 = ResultKt.createFailure(th19);
                    Result.m1866constructorimpl(objCreateFailure19);
                }
                if (Result.m1872isFailureimpl(objCreateFailure19)) {
                    objCreateFailure19 = null;
                }
                awemeRawAd.setImageAdData((ImageAdData) objCreateFailure19);
                awemeRawAd.pricingType = awemeAdData.getPricingType();
                awemeRawAd.setDisableFollowToClick(awemeAdData.getDisableFollowToClick());
                awemeRawAd.setSecDouPlusBuyerId(awemeAdData.getSecDouPlusBuyerId());
                awemeRawAd.setProfileWithWebview(awemeAdData.getProfileWithWebview());
                awemeRawAd.setRealUserProfileAdType(awemeAdData.getRealUserProfileAdType());
                awemeRawAd.setEnableNativeAdCommentSort(awemeAdData.getEnableNativeAdCommentSort());
                String interestingPlay = awemeAdData.getInterestingPlay();
                try {
                    INSTANCE.getClass();
                    Gson gson21 = gson;
                    objCreateFailure20 = gson21 != null ? gson21.fromJson(interestingPlay, new TypeToken<AwemePlayFunModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$20
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure20);
                } catch (Throwable th20) {
                    CatcherTrace.reportThrowable(th20, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure20 = ResultKt.createFailure(th20);
                    Result.m1866constructorimpl(objCreateFailure20);
                }
                if (Result.m1872isFailureimpl(objCreateFailure20)) {
                    objCreateFailure20 = null;
                }
                awemeRawAd.setPlayFunModel((AwemePlayFunModel) objCreateFailure20);
                awemeRawAd.setCommentList(awemeAdData.getCommentList());
                String wcMiniAppInfo = awemeAdData.getWcMiniAppInfo();
                try {
                    INSTANCE.getClass();
                    Gson gson22 = gson;
                    objCreateFailure21 = gson22 != null ? gson22.fromJson(wcMiniAppInfo, new TypeToken<WeChatMiniAppInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$21
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure21);
                } catch (Throwable th21) {
                    CatcherTrace.reportThrowable(th21, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure21 = ResultKt.createFailure(th21);
                    Result.m1866constructorimpl(objCreateFailure21);
                }
                if (Result.m1872isFailureimpl(objCreateFailure21)) {
                    objCreateFailure21 = null;
                }
                awemeRawAd.setWeChatMiniAppInfo((WeChatMiniAppInfo) objCreateFailure21);
                awemeRawAd.setUseOpenUrl(awemeAdData.getUseOpenUrl());
                String twistInfo = awemeAdData.getTwistInfo();
                try {
                    INSTANCE.getClass();
                    Gson gson23 = gson;
                    objCreateFailure22 = gson23 != null ? gson23.fromJson(twistInfo, new TypeToken<TwistInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$22
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure22);
                } catch (Throwable th22) {
                    CatcherTrace.reportThrowable(th22, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure22 = ResultKt.createFailure(th22);
                    Result.m1866constructorimpl(objCreateFailure22);
                }
                if (Result.m1872isFailureimpl(objCreateFailure22)) {
                    objCreateFailure22 = null;
                }
                TwistInfo twistInfo2 = (TwistInfo) objCreateFailure22;
                if (twistInfo2 != null) {
                    awemeRawAd.setTwistInfo(twistInfo2);
                }
                String convertPopupInfo = awemeAdData.getConvertPopupInfo();
                try {
                    INSTANCE.getClass();
                    Gson gson24 = gson;
                    objCreateFailure23 = gson24 != null ? gson24.fromJson(convertPopupInfo, new TypeToken<ConvertPopupInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$23
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure23);
                } catch (Throwable th23) {
                    CatcherTrace.reportThrowable(th23, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure23 = ResultKt.createFailure(th23);
                    Result.m1866constructorimpl(objCreateFailure23);
                }
                if (Result.m1872isFailureimpl(objCreateFailure23)) {
                    objCreateFailure23 = null;
                }
                awemeRawAd.setConvertPopupInfo((ConvertPopupInfo) objCreateFailure23);
                String riskInfos = awemeAdData.getRiskInfos();
                try {
                    INSTANCE.getClass();
                    Gson gson25 = gson;
                    objCreateFailure24 = gson25 != null ? gson25.fromJson(riskInfos, new TypeToken<AwemeRiskModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$24
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure24);
                } catch (Throwable th24) {
                    CatcherTrace.reportThrowable(th24, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure24 = ResultKt.createFailure(th24);
                    Result.m1866constructorimpl(objCreateFailure24);
                }
                if (Result.m1872isFailureimpl(objCreateFailure24)) {
                    objCreateFailure24 = null;
                }
                awemeRawAd.setRiskInfos((AwemeRiskModel) objCreateFailure24);
                awemeRawAd.setAigc(awemeAdData.isAigc());
                awemeRawAd.setAigcTag(awemeAdData.getAigcTag());
                awemeRawAd.setAigcLabel(awemeAdData.getAigcLabel());
                awemeRawAd.setAdFeedbackPanelStyle(awemeAdData.getAdFeedbackPanelStyle());
                String adFeedbackTags = awemeAdData.getAdFeedbackTags();
                try {
                    INSTANCE.getClass();
                    Gson gson26 = gson;
                    objCreateFailure25 = gson26 != null ? gson26.fromJson(adFeedbackTags, new TypeToken<List<? extends AdFeedbackTag>>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$25
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure25);
                } catch (Throwable th25) {
                    CatcherTrace.reportThrowable(th25, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure25 = ResultKt.createFailure(th25);
                    Result.m1866constructorimpl(objCreateFailure25);
                }
                if (Result.m1872isFailureimpl(objCreateFailure25)) {
                    objCreateFailure25 = null;
                }
                awemeRawAd.setAdFeedbackTags((List) objCreateFailure25);
                String adFeedbackCategoryTags = awemeAdData.getAdFeedbackCategoryTags();
                try {
                    INSTANCE.getClass();
                    Gson gson27 = gson;
                    objCreateFailure26 = gson27 != null ? gson27.fromJson(adFeedbackCategoryTags, new TypeToken<List<? extends AdFeedbackCategoryTag>>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$26
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure26);
                } catch (Throwable th26) {
                    CatcherTrace.reportThrowable(th26, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure26 = ResultKt.createFailure(th26);
                    Result.m1866constructorimpl(objCreateFailure26);
                }
                if (Result.m1872isFailureimpl(objCreateFailure26)) {
                    objCreateFailure26 = null;
                }
                awemeRawAd.setAdFeedbackCategoryTags((List) objCreateFailure26);
                String newFilterWords = awemeAdData.getNewFilterWords();
                try {
                    INSTANCE.getClass();
                    Gson gson28 = gson;
                    objCreateFailure27 = gson28 != null ? gson28.fromJson(newFilterWords, new TypeToken<List<? extends AdFeedbackCategoryTag>>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$27
                    }.getType()) : null;
                    Result.m1866constructorimpl(objCreateFailure27);
                } catch (Throwable th27) {
                    CatcherTrace.reportThrowable(th27, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure27 = ResultKt.createFailure(th27);
                    Result.m1866constructorimpl(objCreateFailure27);
                }
                if (Result.m1872isFailureimpl(objCreateFailure27)) {
                    objCreateFailure27 = null;
                }
                awemeRawAd.setAdNewFeedbackTags((List) objCreateFailure27);
                awemeRawAd.setDoubleColumnFeedbackPanelModel(awemeAdData.getDoubleColumnFeedbackPanelModel());
                awemeRawAd.setEnableSimilarAd(awemeAdData.getEnableSimilarAd());
                awemeRawAd.setSimilarExtra(awemeAdData.getSimilarExtra());
                awemeRawAd.setAsyncSimilarAdCount(awemeAdData.getAsyncSimilarAdCount());
                awemeRawAd.setAggParams(awemeAdData.getAggParams());
                awemeRawAd.setHeadEnterRoom(awemeAdData.getHeadEnterRoom());
                if (awemeAdData.getGroupType() != 0) {
                    awemeRawAd.setGroupType(awemeAdData.getGroupType());
                }
                String adHintData = awemeAdData.getAdHintData();
                try {
                    INSTANCE.getClass();
                    Gson gson29 = gson;
                    Object objFromJson = gson29 != null ? gson29.fromJson(adHintData, new TypeToken<AdHintData>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils$migrationAdData$lambda$1$$inlined$stringToBean$28
                    }.getType()) : null;
                    Result.m1866constructorimpl(objFromJson);
                    obj = objFromJson;
                } catch (Throwable th28) {
                    CatcherTrace.reportThrowable(th28, "c.s.a.u.aw.f.mo.awe4", "migadd", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure28 = ResultKt.createFailure(th28);
                    Result.m1866constructorimpl(objCreateFailure28);
                    obj = objCreateFailure28;
                }
                awemeRawAd.setAdHintData((AdHintData) (Result.m1872isFailureimpl(obj) ? null : obj));
                awemeRawAd.setProfileWithInAppPopup(awemeAdData.getProfileWithInAppPopup());
                awemeRawAd.setAllowTitleClick(awemeAdData.getAllowTitleClick());
                awemeRawAd.setAdConvertCommentModel(awemeAdData.getAdConvertCommentModel());
                awemeRawAd.setProductId(awemeAdData.getProductId());
                awemeRawAd.setSoftAdAddClickEvent(awemeAdData.getSoftAdAddClickEvent());
                awemeRawAd.setAdAvatarLinkTagStyle(awemeAdData.getAdAvatarLinkTagStyle());
                awemeRawAd.setConvertWillingnessType(awemeAdData.getConvertWillingnessType());
                awemeRawAd.setConvertPopTexts(awemeAdData.getConvertPopTexts());
                awemeRawAd.isHalfScreenLp = awemeAdData.isHalfScreenLp();
                awemeRawAd.setEcomSkuSchema(awemeAdData.getEcomSkuSchema());
                awemeRawAd.set_enableDescClick(awemeAdData.getEnableDescClick());
                awemeRawAd.setRealAuthor(awemeAdData.isRealAuthor());
                awemeRawAd.setCloudGameScene(awemeAdData.getCloudGameScene());
                awemeRawAd.setCloudGameOpenUrl(awemeAdData.getCloudGameOpenUrl());
                awemeRawAd.setFeedbackUrl(awemeAdData.getFeedbackUrl());
                awemeRawAd.setShowAdLabel(awemeAdData.getShowAdLabel());
            }
        }
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
        gson = gsonBuilder.create();
    }

    @JvmStatic
    public static final AwemeRawAd LIZ(AwemeRawAd awemeRawAd) {
        Long adId;
        AwemeAdData awemeAdData;
        Long groupId;
        AwemeAdData awemeAdData2;
        AwemeAdData awemeAdData3;
        Map<String, ComponentRelation> componentRelationMap;
        Map<String, ComponentData> componentDataMap;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map<String, ComponentData> componentDataMap2;
        Unit unit = null;
        if (awemeRawAd == null) {
            return null;
        }
        LIZLLL(awemeRawAd);
        StyleTemplate styleTemplate = awemeRawAd.styleTemplate;
        if (styleTemplate != null && (componentDataMap2 = styleTemplate.getComponentDataMap()) != null) {
            if (awemeRawAd.getCardInfos() == null) {
                awemeRawAd.setCardInfos(new LinkedHashMap());
            }
            if (awemeRawAd.getAdLynxContainerModel() == null) {
                awemeRawAd.setAdLynxContainerModel(new ArrayList());
            }
            if (awemeRawAd.getLokiComponents() == null) {
                awemeRawAd.setLokiComponents(new ArrayList());
            }
            INSTANCE.getClass();
            Iterator it = ((ArrayList) migrationHandlers$delegate.getValue()).iterator();
            while (it.hasNext()) {
                ((AbsAdMigrationHandler) it.next()).LIZ(awemeRawAd, componentDataMap2);
            }
        }
        try {
            List<String> lokiComponents = awemeRawAd.getLokiComponents();
            if (lokiComponents != null) {
                if (lokiComponents.size() > 0) {
                    Iterator<T> it2 = lokiComponents.iterator();
                    boolean z = false;
                    while (it2.hasNext()) {
                        if (new JSONObject((String) it2.next()).optBoolean("loki_to_mannor")) {
                            z = true;
                        }
                    }
                    if (z) {
                        if (awemeRawAd.styleTemplate == null) {
                            awemeRawAd.styleTemplate = new StyleTemplate();
                        }
                        AwemeAdData awemeAdData4 = awemeRawAd.adData;
                        if (awemeAdData4 == null) {
                            AwemeAdData awemeAdData5 = new AwemeAdData();
                            awemeAdData5.setCreativeId(awemeRawAd.getCreativeId());
                            awemeAdData5.setGroupId(awemeRawAd.getGroupId());
                            awemeAdData5.setAdId(awemeRawAd.getAdId());
                            awemeRawAd.adData = awemeAdData5;
                        } else {
                            Long creativeId = awemeAdData4.getCreativeId();
                            if (creativeId != null && creativeId.longValue() == 0 && (awemeAdData3 = awemeRawAd.adData) != null) {
                                awemeAdData3.setCreativeId(awemeRawAd.getCreativeId());
                            }
                            AwemeAdData awemeAdData6 = awemeRawAd.adData;
                            if (awemeAdData6 != null && (groupId = awemeAdData6.getGroupId()) != null && groupId.longValue() == 0 && (awemeAdData2 = awemeRawAd.adData) != null) {
                                awemeAdData2.setGroupId(awemeRawAd.getGroupId());
                            }
                            AwemeAdData awemeAdData7 = awemeRawAd.adData;
                            if (awemeAdData7 != null && (adId = awemeAdData7.getAdId()) != null && adId.longValue() == 0 && (awemeAdData = awemeRawAd.adData) != null) {
                                awemeAdData.setAdId(awemeRawAd.getAdId());
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Iterator<T> it3 = lokiComponents.iterator();
                        while (it3.hasNext()) {
                            JSONObject jSONObject = new JSONObject((String) it3.next());
                            int iOptInt = jSONObject.optInt("component_type");
                            String strValueOf = String.valueOf(iOptInt);
                            ComponentData componentData = new ComponentData();
                            componentData.setType(iOptInt);
                            componentData.setMannorEnable(true);
                            ComponentData.LayoutInformation layoutInformation = (ComponentData.LayoutInformation) new Gson().fromJson(jSONObject.optString("layout"), ComponentData.LayoutInformation.class);
                            if (layoutInformation != null) {
                                layoutInformation.setComponentId(jSONObject.optString("component_id"));
                            } else {
                                layoutInformation = null;
                            }
                            componentData.setLayoutInformation(layoutInformation);
                            componentData.setRenderType(jSONObject.optInt("render_type"));
                            componentData.setScene(jSONObject.optString(Scene.SCENE_SERVICE));
                            componentData.setUri(jSONObject.optString("url"));
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            componentData.setData(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            componentData.setAtpConfig(jSONObject.optString("atp_config"));
                            linkedHashMap.put(strValueOf, componentData);
                            String strOptString = jSONObject.optString("component_relation");
                            if (strOptString != null && strOptString.length() != 0) {
                                linkedHashMap2.put(String.valueOf(iOptInt), new Gson().fromJson(strOptString, ComponentRelation.class));
                            }
                        }
                        awemeRawAd.setLokiComponents(null);
                        StyleTemplate styleTemplate2 = awemeRawAd.styleTemplate;
                        if (styleTemplate2 != null && (componentDataMap = styleTemplate2.getComponentDataMap()) != null) {
                            linkedHashMap.putAll(componentDataMap);
                        }
                        StyleTemplate styleTemplate3 = awemeRawAd.styleTemplate;
                        if (styleTemplate3 != null && (componentRelationMap = styleTemplate3.getComponentRelationMap()) != null) {
                            linkedHashMap2.putAll(componentRelationMap);
                        }
                        StyleTemplate styleTemplate4 = awemeRawAd.styleTemplate;
                        if (styleTemplate4 != null) {
                            styleTemplate4.setComponentDataMap(linkedHashMap);
                        }
                        StyleTemplate styleTemplate5 = awemeRawAd.styleTemplate;
                        if (styleTemplate5 != null) {
                            styleTemplate5.setComponentRelationMap(linkedHashMap2);
                        }
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return awemeRawAd;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe4", "adaloktman2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return awemeRawAd;
        }
    }

    @JvmStatic
    public static final boolean LIZJ(StyleTemplate styleTemplate, String... type) {
        ComponentData componentData;
        Intrinsics.checkNotNullParameter(styleTemplate, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        for (String type2 : type) {
            Intrinsics.checkNotNullParameter(type2, "type");
            Map<String, ComponentData> componentDataMap = styleTemplate.getComponentDataMap();
            if (componentDataMap != null && (componentData = componentDataMap.get(type2)) != null && componentData.getMannorEnable()) {
                return true;
            }
        }
        return false;
    }
}
