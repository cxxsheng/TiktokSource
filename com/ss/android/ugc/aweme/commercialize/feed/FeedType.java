package com.ss.android.ugc.aweme.commercialize.feed;

import X.AbstractC1566370qkq;
import X.AnonymousClass1980;
import X.C1564560qhv;
import X.C1569510qpu;
import X.C1672030tVG;
import X.C1679860tht;
import X.C193I;
import X.C196A;
import X.C19818112Zc;
import X.C20048413Pr;
import X.C21400218iD;
import X.C21403418ij;
import X.C215293197g;
import X.C345870DaQ;
import X.C939240aRL;
import X.C944250aZQ;
import X.C944260aZR;
import X.C951850alg;
import X.CallableC951830ale;
import X.InterfaceC2401131IsO;
import X.InterfaceC879650YWa;
import Y.AObjectS318S0100000_27;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.adviewcontroller.MusicClickArea;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.ab.AdFeedGestureExp;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.FeedAdHybridDataPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppAdUtils;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public abstract class FeedType implements InterfaceC2401131IsO {
    public static final /* synthetic */ FeedType[] $VALUES;
    public static final FeedType NONE;
    public static final FeedType RAW_AD;
    public boolean allowJumpToDouyinOS;
    public boolean enableComment;
    public boolean enableRevealButton;
    public boolean hasAdPhone;
    public boolean hasLandPage;
    public boolean hasMpUrl;
    public int hasOpenUrl;
    public boolean isDownloadMode;
    public boolean isRealAuthor;
    public boolean isTurnFake;
    public boolean isWebMode;
    public String openUrl;

    public FeedType() {
        throw null;
    }

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void adRePlay(Context context, Aweme aweme);

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void changePageBreak(Context context, Aweme aweme, Aweme aweme2, String str, long j, int i);

    @Override // X.InterfaceC2401151IsQ
    public abstract /* synthetic */ boolean clickAdTransform(Context context, Aweme aweme, int i);

    @Override // X.InterfaceC2401151IsQ
    public abstract /* synthetic */ void clickAvatar(Context context, Aweme aweme, String str);

    @Override // X.InterfaceC2401151IsQ
    public abstract /* synthetic */ void clickDiggContainer(Context context, Aweme aweme, boolean z, String str);

    @Override // X.InterfaceC2401151IsQ
    public abstract /* synthetic */ void clickMusic(Context context, Aweme aweme, MusicClickArea musicClickArea);

    @Override // X.InterfaceC2401151IsQ
    public abstract /* synthetic */ void clickUserName(Context context, Aweme aweme);

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void destroyBreak(Context context, Aweme aweme, String str, long j, int i);

    public abstract /* synthetic */ boolean enterAdPage(Context context, Aweme aweme, boolean z);

    @Override // X.InterfaceC2401161IsR
    public abstract /* synthetic */ void flingBackToFeedChange(Context context, Aweme aweme);

    @Override // X.InterfaceC2401161IsR
    public abstract /* synthetic */ void flingToIndexChange(Context context, Aweme aweme);

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void handleVideoEventAvailable(Context context, Aweme aweme);

    @Override // X.InterfaceC2401171IsS
    public abstract /* synthetic */ boolean isAd();

    @Override // X.InterfaceC2401161IsR
    public abstract /* synthetic */ void onEnd(Context context, Aweme aweme);

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void onPlayCompleted(Context context, Aweme aweme, long j, int i);

    @Override // X.InterfaceC2401161IsR
    public abstract /* synthetic */ void onVideoPageChange(Context context, Aweme aweme, boolean z);

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void play(Context context, Aweme aweme, int i);

    @Override // X.InterfaceC2401141IsP
    public abstract /* synthetic */ void rePlay(Context context, Aweme aweme, int i);

    public boolean enableComment() {
        return this.enableComment;
    }

    @Override // X.InterfaceC2401131IsO
    public boolean isDownloadMode() {
        return this.isDownloadMode;
    }

    @Override // X.InterfaceC2401131IsO
    public boolean isRealAuthor() {
        return this.isRealAuthor;
    }

    /* renamed from: com.ss.android.ugc.aweme.commercialize.feed.FeedType$1, reason: invalid class name */
    public enum AnonymousClass1 extends FeedType {
        public static final /* synthetic */ int a = 0;

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType
        public boolean enterAdPage(Context context, Aweme aweme, boolean z) {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void handleVideoEventAvailable(Context context, Aweme aweme) {
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401171IsS
        public boolean isAd() {
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:360:0x0805  */
        /* JADX WARN: Removed duplicated region for block: B:380:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01f7  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0331  */
        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean clickAdTransform(android.content.Context r20, com.ss.android.ugc.aweme.feed.model.Aweme r21, int r22) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 2244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.FeedType.AnonymousClass1.clickAdTransform(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, int):boolean");
        }

        public static Map LIZLLL() {
            HashMap map = new HashMap();
            map.put("track_scene", "multi_image_native_card");
            map.put("track_type", "auto");
            return map;
        }

        public boolean checkLogClick(Aweme aweme) {
            AwemeRawAd awemeRawAdLIZIZ;
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getProfileWithWebview() == 0 || !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl())) {
                return true;
            }
            return false;
        }

        public static boolean LJI(Aweme aweme) {
            AwemeRawAd awemeRawAdLIZIZ;
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
                return false;
            }
            if (awemeRawAdLIZIZ.getProfileWithWebview() == 0 && !awemeRawAdLIZIZ.isUseGoodsDetail() && awemeRawAdLIZIZ.getAdStyleType() != 15 && awemeRawAdLIZIZ.getRealUserProfileAdType() <= 0 && (awemeRawAdLIZIZ.pricingType != 2 || awemeRawAdLIZIZ.getRit() != 40016 || !aweme.isLive())) {
                return false;
            }
            return true;
        }

        public static Map LJ(Aweme aweme) {
            HashMap map = new HashMap();
            if (aweme != null && aweme.getAuthor() != null) {
                map.put("author_id", aweme.getAuthor().getUid());
                map.put("anchor_id", aweme.getAuthor().getUid());
                long id = aweme.getAuthor().roomId;
                if (id == 0 && aweme.getLiveRoom() != null) {
                    id = aweme.getLiveRoom().getId();
                }
                map.put("room_id", String.valueOf(id));
            }
            return map;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void adRePlay(Context context, Aweme aweme) {
            AnonymousClass1980.LJJIJLIJ(context, aweme);
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
        public void flingBackToFeedChange(Context context, Aweme aweme) {
            FeedLandPageClickUploadExp.clearDelayedPostMessage();
        }

        public AnonymousClass1(String str, int i) {
            super(str, i, null);
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType
        public void clickAvatar(Context context, Aweme aweme) {
            clickAvatar(context, aweme, null);
        }

        public static void LIZJ(Aweme aweme, Map map) {
            AwemeRawAd awemeRawAdLIZIZ;
            String microAppId;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (microAppId = awemeRawAdLIZIZ.getMicroAppId()) != null && !microAppId.isEmpty()) {
                ((HashMap) map).put("mp_id", microAppId);
            }
        }

        public static boolean LJFF(Aweme aweme, String str) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72 && !aweme.isLive()) {
                if (!UGCMonitor.TYPE_PHOTO.equals(str) || !FeedType.showLive(aweme.getAuthor())) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public static void LIZIZ(Aweme aweme, Map map) {
            if (aweme == null) {
                return;
            }
            if (aweme.getAnchorInfo() != null && aweme.getAnchorInfo().getExtra() != null) {
                try {
                    ((HashMap) map).put("groupon_id", ((PoiTradeGoodsLifeComment) C345870DaQ.LIZIZ.LIZ.fromJson(aweme.getAnchorInfo().getExtra(), PoiTradeGoodsLifeComment.class)).getSpuId());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.FeedType$1", "aploclifexd", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (aweme.getPoiStruct() != null && aweme.getPoiStruct().getPoiId() != null) {
                ((HashMap) map).put("poi_id", aweme.getPoiStruct().getPoiId());
            }
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
        public void onEnd(Context context, Aweme aweme) throws JSONException {
            if (CommonAdDataBaseUtils.LJ(aweme) && aweme.withFakeUser()) {
                ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LIZJ(context, aweme);
                AnonymousClass1980.LJJL(context, aweme, true, "");
                AnonymousClass1980.LJJJJLI(context, aweme, "slide", null);
                return;
            }
            if (!FeedType.RAW_AD.isRealAuthor() && C1564560qhv.LJIILL(aweme)) {
                AnonymousClass1980.LJJL(context, aweme, true, "");
                AnonymousClass1980.LJJJJLI(context, aweme, "slide", null);
                if (context != null && BdpApiUtils.useLynxContainer(AwemeRawAdExtensions.LIZIZ(aweme)) && BdpApiUtils.disableSlideGestureOpenMicroApp(AwemeRawAdExtensions.LIZIZ(aweme))) {
                    C1672030tVG.LIZIZ(context, "slide", true);
                    return;
                } else if (MiniAppAdUtils.LIZJ(context, aweme)) {
                    return;
                }
            }
            if (AdFeedGestureExp.LIZ().LIZLLL()) {
                return;
            }
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110287).show();
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void clickUserName(android.content.Context r14, com.ss.android.ugc.aweme.feed.model.Aweme r15) throws org.json.JSONException {
            /*
                r13 = this;
                r6 = r15
                boolean r5 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJLI(r6)
                com.ss.android.ugc.aweme.commercialize.feed.FeedType r2 = com.ss.android.ugc.aweme.commercialize.feed.FeedType.RAW_AD
                boolean r0 = r2.isRealAuthor
                r1 = 0
                java.lang.String r3 = "name"
                if (r0 == 0) goto L93
                X.AnonymousClass1980.LJJJJL(r14, r6, r3, r1)
                java.util.Map r4 = LJ(r6)
                java.lang.String r1 = r6.getGroupIdForMob()
                r2 = r4
                java.util.HashMap r2 = (java.util.HashMap) r2
                java.lang.String r0 = "group_id"
                r2.put(r0, r1)
                com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
                if (r0 == 0) goto L34
                boolean r0 = r0.isPlaylet()
                if (r0 == 0) goto L34
                java.lang.String r1 = "button_action"
                java.lang.String r0 = "home_page"
                r2.put(r1, r0)
            L34:
                boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJLL(r6)
                if (r0 != 0) goto L60
                boolean r0 = r6.isAd()
                if (r0 == 0) goto L46
                boolean r0 = LJI(r6)
                if (r0 != 0) goto L60
            L46:
                com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
                if (r2 == 0) goto L7c
                X.0LNA r1 = X.C0LN9.LIZ
                java.lang.String r0 = r2.getPageFrom()
                r1.getClass()
                boolean r0 = X.C0LNA.LIZ(r0)
                if (r0 == 0) goto L7c
                int r1 = r2.liveRoom
                r0 = 1
                if (r0 != r1) goto L7c
            L60:
                if (r5 != 0) goto L68
                X.AnonymousClass1980.LJJJJLI(r14, r6, r3, r4)
                X.AnonymousClass1980.LJJJLIIL(r14, r6, r3)
            L68:
                boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLJ(r6)
                if (r0 == 0) goto L7b
                java.lang.String r7 = "draw_ad"
                java.lang.String r8 = "topview_splash_click"
                java.lang.String r9 = "name"
                r10 = 0
                r12 = 48
                r11 = r10
                X.AnonymousClass1980.LJJLIIIJL(r6, r7, r8, r9, r10, r11, r12)
            L7b:
                return
            L7c:
                if (r5 != 0) goto L81
                X.AnonymousClass1980.LJJJLIIL(r14, r6, r3)
            L81:
                boolean r0 = LJFF(r6, r3)
                if (r0 != 0) goto L8d
                boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LJIILLIIL(r6)
                if (r0 == 0) goto L68
            L8d:
                if (r5 != 0) goto L68
                X.AnonymousClass1980.LJJJJLI(r14, r6, r3, r4)
                goto L68
            L93:
                boolean r0 = r2.hasLandPage
                if (r0 == 0) goto La0
                X.AnonymousClass1980.LJJJJL(r14, r6, r3, r1)
                if (r5 != 0) goto L7b
                X.AnonymousClass1980.LJJJJLI(r14, r6, r3, r1)
                return
            La0:
                boolean r0 = r2.enableRevealButton
                if (r0 == 0) goto Laa
                if (r5 != 0) goto L7b
                X.AnonymousClass1980.LJJJJLI(r14, r6, r3, r1)
                return
            Laa:
                if (r5 != 0) goto L7b
                X.AnonymousClass1980.LJJJLIIL(r14, r6, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.FeedType.AnonymousClass1.clickUserName(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00b6  */
        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void flingToIndexChange(android.content.Context r9, com.ss.android.ugc.aweme.feed.model.Aweme r10) throws org.json.JSONException {
            /*
                r8 = this;
                boolean r7 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJLI(r10)
                com.ss.android.ugc.aweme.commercialize.feed.FeedType r5 = com.ss.android.ugc.aweme.commercialize.feed.FeedType.RAW_AD
                boolean r0 = r5.isRealAuthor
                java.lang.String r3 = ""
                java.lang.String r2 = "image"
                r1 = 1
                java.lang.String r4 = "slide"
                if (r0 == 0) goto L85
                java.util.Map r1 = LJ(r10)
                java.lang.String r6 = r10.getGroupIdForMob()
                r5 = r1
                java.util.HashMap r5 = (java.util.HashMap) r5
                java.lang.String r0 = "group_id"
                r5.put(r0, r6)
                boolean r0 = r10.isAd()
                r5 = 0
                if (r0 == 0) goto L55
                boolean r0 = LJI(r10)
                if (r0 == 0) goto L55
                boolean r0 = r8.checkLogClick(r10)
                if (r0 == 0) goto L55
                boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJLL(r10)
                if (r0 != 0) goto L40
                if (r7 != 0) goto L40
                X.AnonymousClass1980.LJJJJLI(r9, r10, r4, r1)
            L40:
                r1 = 0
            L41:
                boolean r0 = X.C1975207hj.LIZ(r10)
                if (r0 == 0) goto La8
                boolean r0 = r10.isLive()
                if (r0 == 0) goto La8
                java.lang.Long r0 = java.lang.Long.valueOf(r5)
                X.AnonymousClass1980.LJJJI(r9, r10, r0, r4, r3)
            L54:
                return
            L55:
                boolean r0 = X.C1975207hj.LIZ(r10)
                if (r0 == 0) goto L6d
                boolean r0 = r10.isLive()
                if (r0 == 0) goto L6d
                if (r7 != 0) goto L40
                java.lang.String r1 = "otherclick"
                java.lang.Long r0 = java.lang.Long.valueOf(r5)
                X.AnonymousClass1980.LJJJI(r9, r10, r0, r1, r4)
                goto L40
            L6d:
                if (r7 != 0) goto L72
                X.AnonymousClass1980.LJJJLIIL(r9, r10, r4)
            L72:
                boolean r0 = LJFF(r10, r4)
                if (r0 != 0) goto L7e
                boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LJIILLIIL(r10)
                if (r0 == 0) goto L40
            L7e:
                if (r7 != 0) goto L40
                X.AnonymousClass1980.LJJJJLI(r9, r10, r4, r1)
                r1 = 1
                goto L41
            L85:
                boolean r0 = r5.hasLandPage
                if (r0 == 0) goto La2
                boolean r0 = X.C1975207hj.LIZ(r10)
                if (r0 == 0) goto L9e
                boolean r0 = r10.isMultiImage()
                if (r0 == 0) goto L9e
                X.AnonymousClass1980.LJJL(r9, r10, r1, r2)
            L98:
                if (r7 != 0) goto L54
                com.ss.android.ugc.aweme.commercialize.feed.FeedLandPageClickUploadExp.logFeedRawAdClick(r9, r10, r4)
                return
            L9e:
                X.AnonymousClass1980.LJJL(r9, r10, r1, r3)
                goto L98
            La2:
                if (r7 != 0) goto L54
                X.AnonymousClass1980.LJJJLIIL(r9, r10, r4)
                return
            La8:
                boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJL(r10)
                if (r0 == 0) goto Lb0
                java.lang.String r3 = "video"
            Lb0:
                boolean r0 = r10.isMultiImage()
                if (r0 != 0) goto Lb7
                r2 = r3
            Lb7:
                r0 = r1 ^ 1
                X.AnonymousClass1980.LJJL(r9, r10, r0, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.FeedType.AnonymousClass1.flingToIndexChange(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme):void");
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
        public void clickMusic(Context context, Aweme aweme, MusicClickArea musicClickArea) {
            AnonymousClass1980.onRawAdEvent(context, "music_click", aweme, AnonymousClass1980.LJIIL(context, aweme));
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void play(Context context, Aweme aweme, int i) {
            AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
            C196A c196a = new C196A(context, aweme, i);
            anonymousClass1980.getClass();
            Task.call(c196a, MobClickHelper.getExecutorService());
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void rePlay(Context context, Aweme aweme, int i) {
            AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
            C196A c196a = new C196A(context, aweme, i);
            anonymousClass1980.getClass();
            Task.call(c196a, MobClickHelper.getExecutorService());
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
        public void onVideoPageChange(Context context, Aweme aweme, boolean z) {
            GrouponTransStruct grouponTransStruct;
            if (aweme != null && !aweme.isLive()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if ((awemeRawAdLIZIZ == null || (((grouponTransStruct = aweme.getGrouponTransStruct()) != null && grouponTransStruct.LIZIZ() > 0) || AdDataBaseUtilsImpl.LIZ().LJIILJJIL(aweme) || "homepage_square".equals(awemeRawAdLIZIZ.getPageFrom()))) && z) {
                    return;
                }
                if (C1679860tht.LJFF) {
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", "umeng");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("draw_ad_type", "single");
                    String aid = aweme.getAid();
                    if (aid != null) {
                        for (Map.Entry entry : ((LinkedHashMap) C21403418ij.LIZ(aid)).entrySet()) {
                            jsonObject.addProperty((String) entry.getKey(), entry.getValue().toString());
                        }
                    }
                    c19818112ZcLJ.LIZLLL(FormatExtensionKtKt.toJSONString(jsonObject), "ad_extra_data");
                    c19818112ZcLJ.LIZLLL("double", "refer");
                    c19818112ZcLJ.LJIIIZ();
                    C1679860tht.LJFF = false;
                } else {
                    AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
                    CallableC951830ale callableC951830ale = new CallableC951830ale(context, aweme);
                    anonymousClass1980.getClass();
                    Task.call(callableC951830ale, MobClickHelper.getExecutorService());
                    C215293197g.LIZIZ.LJIJI().LIZIZ(aweme);
                }
            }
            AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(aweme, 4));
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
        public void clickAvatar(Context context, Aweme aweme, String str) throws JSONException {
            boolean z;
            HashMap map;
            if (CommonAdDataBaseUtils.LJLI(aweme) && TextUtils.equals(str, UGCMonitor.TYPE_PHOTO)) {
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(str)) {
                str = UGCMonitor.TYPE_PHOTO;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && C193I.LJIIJJI(awemeRawAdLIZIZ.getPageFrom()) && awemeRawAdLIZIZ.getAdEventData() != null && awemeRawAdLIZIZ.getAdEventData().getQponInfo() != null) {
                SearchAdDataService.LJI().LIZ(aweme);
            }
            FeedType feedType = FeedType.RAW_AD;
            if (feedType.isRealAuthor) {
                if (C1564560qhv.LJIIL(aweme) && FeedType.showLive(aweme.getAuthor())) {
                    if (!z) {
                        AnonymousClass1980.LJJIIZI(context, aweme, false, str);
                        return;
                    }
                    return;
                }
                if (CommonAdDataBaseUtils.LJJLJ(aweme)) {
                    AnonymousClass1980.LJJJJL(context, aweme, str, null);
                    return;
                }
                if (!CommonAdDataBaseUtils.LJJJJL(aweme) || !FeedType.showLive(aweme.getAuthor())) {
                    AnonymousClass1980.LJJJJL(context, aweme, str, null);
                }
                Map mapLJ = LJ(aweme);
                HashMap map2 = (HashMap) mapLJ;
                map2.put("group_id", aweme.getGroupIdForMob());
                if (awemeRawAdLIZIZ != null) {
                    if (awemeRawAdLIZIZ.isPlaylet()) {
                        map2.put("button_action", "home_page");
                    }
                    if (awemeRawAdLIZIZ.getAvatarPendant() != null && !TextUtils.isEmpty(awemeRawAdLIZIZ.getAvatarPendant().getPendantText())) {
                        map2.put("coupon_amount", awemeRawAdLIZIZ.getAvatarPendant().getPendantText());
                        map2.put("sub_refer", "coupon");
                    }
                }
                if (!CommonAdDataBaseUtils.LJJJLL(aweme) && !CommonAdDataBaseUtils.LJJL(aweme)) {
                    if (aweme.isAd() && awemeRawAdLIZIZ != null && (LJI(aweme) || (FeedType.showLive(aweme.getAuthor()) && !awemeRawAdLIZIZ.isHardAd() && !CommonAdDataBaseUtils.LJJJJL(aweme) && awemeRawAdLIZIZ.getStock_type() == 0))) {
                        if (!z) {
                            AnonymousClass1980.LJJJJLI(context, aweme, UGCMonitor.TYPE_PHOTO, mapLJ);
                        }
                        if (aweme.isMultiImage()) {
                            AnonymousClass1980.LJJJI(context, aweme, 0L, "live_click_source", "image");
                            return;
                        }
                        return;
                    }
                    if (!z) {
                        AnonymousClass1980.LJJJLIIL(context, aweme, str);
                    }
                    if ((LJFF(aweme, str) || CommonAdUtilsKt.LJIILLIIL(aweme)) && !z) {
                        AnonymousClass1980.LJJJJLI(context, aweme, UGCMonitor.TYPE_PHOTO, mapLJ);
                        return;
                    }
                    return;
                }
                if (!z) {
                    AnonymousClass1980.LJJJJLI(context, aweme, str, mapLJ);
                    AnonymousClass1980.LJJJLIIL(context, aweme, str);
                    return;
                }
                return;
            }
            if (feedType.hasLandPage) {
                if (!CommonAdDataBaseUtils.LJJJJL(aweme) || !FeedType.showLive(aweme.getAuthor())) {
                    if (CommonAdDataBaseUtils.LJLJI(aweme)) {
                        map = new HashMap();
                        map.put("photo_link", Integer.valueOf(AwemeRawAdExtensions.LIZIZ(aweme).getAdAvatarLinkTagStyle()));
                    } else {
                        map = null;
                    }
                    AnonymousClass1980.LJJJJL(context, aweme, str, map);
                }
                if (!z) {
                    AnonymousClass1980.LJJJJLI(context, aweme, str, null);
                    return;
                }
                return;
            }
            if (feedType.enableRevealButton) {
                if (z) {
                    return;
                }
                AnonymousClass1980.LJJJJLI(context, aweme, str, null);
            } else {
                if (z) {
                    return;
                }
                AnonymousClass1980.LJJJLIIL(context, aweme, str);
            }
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
        public void clickDiggContainer(Context context, Aweme aweme, boolean z, String str) {
            String str2;
            if (TextUtils.equals(str, "title_toast")) {
                str2 = "title_detail";
            } else {
                str2 = null;
            }
            if (z) {
                AnonymousClass1980.LJJJJZI(context, aweme, str2);
            } else {
                AnonymousClass1980.LJJJJI(context, aweme, str2);
            }
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void onPlayCompleted(Context context, Aweme aweme, long j, int i) throws JSONException {
            int duration;
            C944260aZR c944260aZR = C944250aZQ.e;
            c944260aZR.getClass();
            C20048413Pr c20048413Pr = InterfaceC879650YWa.LIZIZ;
            if (c20048413Pr.LIZ(aweme) != null && aweme != null && aweme.isAd()) {
                Video videoLIZ = c20048413Pr.LIZ(aweme);
                if (videoLIZ != null) {
                    duration = videoLIZ.getDuration();
                } else {
                    duration = 0;
                }
                c944260aZR.getClass();
                AnonymousClass1980.LJJLIIIJLLLLLLLZ(context, aweme, j + C944250aZQ.f, duration);
                c944260aZR.getClass();
                C944250aZQ.f = 0L;
                C944250aZQ.g = false;
                return;
            }
            AnonymousClass1980.LJJJLL(context, aweme, j, i);
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void destroyBreak(Context context, Aweme aweme, String str, long j, int i) throws JSONException {
            if (C951850alg.LIZ(context, aweme)) {
                return;
            }
            logBreak(context, aweme, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
        public void changePageBreak(Context context, Aweme aweme, Aweme aweme2, String str, long j, int i) throws JSONException {
            if (str == null) {
                return;
            }
            if (aweme2 == null) {
                if (aweme != null && aweme.getAid() != null && C951850alg.LIZ(context, aweme)) {
                    logBreak(context, aweme, aweme.getAid(), j, i);
                    return;
                }
                return;
            }
            if (aweme != null && TextUtils.equals(aweme2.getAid(), aweme.getAid())) {
                return;
            }
            logBreak(context, aweme2, str, j, i);
        }
    }

    public static FeedType[] values() {
        return (FeedType[]) $VALUES.clone();
    }

    @Override // X.InterfaceC2401131IsO
    public boolean hasAdPhone() {
        if (isAd() && this.hasAdPhone) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2401131IsO
    public boolean hasLandPage() {
        if (isAd() && this.hasLandPage) {
            return true;
        }
        return false;
    }

    public boolean hasMpUrl() {
        if (isAd() && this.hasMpUrl) {
            return true;
        }
        return false;
    }

    public boolean isTurnFake() {
        if (isAd() && this.isTurnFake) {
            return true;
        }
        return false;
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("RAW_AD", 0);
        RAW_AD = anonymousClass1;
        FeedType feedType = new FeedType("NONE", 1) { // from class: com.ss.android.ugc.aweme.commercialize.feed.FeedType.2
            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void adRePlay(Context context, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
            public boolean clickAdTransform(Context context, Aweme aweme, int i) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
            public void clickAvatar(Context context, Aweme aweme, String str) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
            public void clickDiggContainer(Context context, Aweme aweme, boolean z, String str) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
            public void clickMusic(Context context, Aweme aweme, MusicClickArea musicClickArea) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401151IsQ
            public void clickUserName(Context context, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void destroyBreak(Context context, Aweme aweme, String str, long j, int i) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType
            public boolean enterAdPage(Context context, Aweme aweme, boolean z) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
            public void flingBackToFeedChange(Context context, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
            public void flingToIndexChange(Context context, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void handleVideoEventAvailable(Context context, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401171IsS
            public boolean isAd() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType
            public boolean isTurnFake() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
            public void onEnd(Context context, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void onPlayCompleted(Context context, Aweme aweme, long j, int i) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401161IsR
            public void onVideoPageChange(Context context, Aweme aweme, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void play(Context context, Aweme aweme, int i) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void rePlay(Context context, Aweme aweme, int i) {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType
            public void clickAvatar(Context context, Aweme aweme) {
                clickAvatar(context, aweme, null);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.FeedType, X.InterfaceC2401141IsP
            public void changePageBreak(Context context, Aweme aweme, Aweme aweme2, String str, long j, int i) throws JSONException {
                if (str == null || aweme2 == null) {
                    return;
                }
                if (aweme != null && TextUtils.equals(aweme2.getAid(), aweme.getAid())) {
                    return;
                }
                logBreak(context, aweme2, str, j, i);
            }
        };
        NONE = feedType;
        $VALUES = new FeedType[]{anonymousClass1, feedType};
    }

    @Override // X.InterfaceC2401131IsO
    public boolean hasOpenUrl() {
        if (this.hasOpenUrl == -1) {
            this.hasOpenUrl = AbstractC1566370qkq.LJJII(this.openUrl) ? 1 : 0;
        }
        if (isAd() && this.hasOpenUrl == 1) {
            return true;
        }
        return false;
    }

    public static FeedType valueOf(String str) {
        return (FeedType) Enum.valueOf(FeedType.class, str);
    }

    public static boolean showLive(User user) {
        if (user != null && user.isLive() && C939240aRL.LIZ() && !user.isBlock()) {
            return true;
        }
        return false;
    }

    public static FeedType valueOf(Aweme aweme) {
        boolean z;
        ImageProductData imageProductDataLJJ;
        boolean z2;
        boolean z3;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        boolean z4 = true;
        if (aweme.isAd() && awemeRawAdLIZIZ != null) {
            Object objLJIIJJI = FeedAdHybridDataPreloadServiceImpl.LJIILIIL().LJIIJJI(aweme);
            if (objLJIIJJI != null && (objLJIIJJI instanceof FeedType)) {
                return (FeedType) objLJIIJJI;
            }
            List<ImageUrlStruct> list = aweme.images;
            if (list != null) {
                imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(list.size() - 1, aweme);
            } else {
                imageProductDataLJJ = null;
            }
            FeedType feedType = RAW_AD;
            feedType.hasLandPage = !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl());
            if (imageProductDataLJJ != null) {
                feedType.hasLandPage = !TextUtils.isEmpty(imageProductDataLJJ.LIZLLL());
            }
            feedType.hasAdPhone = TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial");
            if (aweme.getAuthor() != null && !aweme.getAuthor().isAdFake()) {
                z2 = true;
            } else {
                z2 = false;
            }
            feedType.isRealAuthor = z2;
            feedType.enableComment = !aweme.isCmtSwt();
            String openUrl = awemeRawAdLIZIZ.getOpenUrl();
            String microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
            if (imageProductDataLJJ != null) {
                if (imageProductDataLJJ.LIZJ() != null) {
                    openUrl = imageProductDataLJJ.LIZJ();
                }
                if (imageProductDataLJJ.LIZ() != null) {
                    microAppUrl = imageProductDataLJJ.LIZ();
                }
            }
            feedType.openUrl = openUrl;
            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
                taskTransaction.addTask(new LegoTask() { // from class: com.ss.android.ugc.aweme.commercialize.feed.FeedType.3
                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                    public final /* synthetic */ Worker.Result doWork() {
                        return LegoTask.CC.$default$doWork(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ Condition getCondition() {
                        return LegoTask.CC.$default$getCondition(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ int getPriority() {
                        return LegoTask.CC.$default$getPriority(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ ResourceType getResourceType() {
                        return LegoTask.CC.$default$getResourceType(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ ScheduleType getScheduleType() {
                        return LegoTask.CC.$default$getScheduleType(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final /* synthetic */ int getState() {
                        return LegoTask.CC.$default$getState(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ Worker getWorker() {
                        LegoComponent.CC.$default$getWorker(this);
                        return this;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ String key() {
                        return getClass().getSimpleName();
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final /* synthetic */ ProcessType process() {
                        return ProcessType.MAIN;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final /* synthetic */ boolean serialExecute() {
                        return LegoTask.CC.$default$serialExecute(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ int targetProcess() {
                        return LegoComponent.CC.$default$targetProcess(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ TriggerType triggerType() {
                        return TriggerType.TASK_BOOT_FINISH;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final WorkType type() {
                        return WorkType.BACKGROUND;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context) {
                        FeedType feedType2 = FeedType.RAW_AD;
                        feedType2.hasOpenUrl = AbstractC1566370qkq.LJJII(feedType2.openUrl) ? 1 : 0;
                    }
                });
                taskTransaction.commit();
            }
            feedType.hasMpUrl = !TextUtils.isEmpty(microAppUrl);
            feedType.isDownloadMode = TextUtils.equals(awemeRawAdLIZIZ.getType(), "app");
            feedType.isWebMode = TextUtils.equals(awemeRawAdLIZIZ.getType(), "web");
            feedType.allowJumpToDouyinOS = awemeRawAdLIZIZ.allowJumpToPlayStore();
            if (AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ) == null && awemeRawAdLIZIZ.getRealUserProfileAdType() <= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            feedType.isTurnFake = z3;
            if (awemeRawAdLIZIZ.getSearchAdData() == null || awemeRawAdLIZIZ.getSearchAdData().getEnableRevealButton() == null || !awemeRawAdLIZIZ.getSearchAdData().getEnableRevealButton().booleanValue()) {
                z4 = false;
            }
            feedType.enableRevealButton = z4;
            return feedType;
        }
        FeedType feedType2 = NONE;
        feedType2.hasLandPage = false;
        feedType2.hasAdPhone = false;
        if (aweme.getAuthor() != null && !aweme.getAuthor().isAdFake()) {
            z = true;
        } else {
            z = false;
        }
        feedType2.isRealAuthor = z;
        feedType2.enableComment = !aweme.isCmtSwt();
        feedType2.hasOpenUrl = -1;
        feedType2.hasMpUrl = false;
        feedType2.isDownloadMode = false;
        feedType2.isWebMode = false;
        feedType2.allowJumpToDouyinOS = false;
        RAW_AD.isTurnFake = false;
        feedType2.enableRevealButton = false;
        return feedType2;
    }

    public void clickAvatar(Context context, Aweme aweme) {
        clickAvatar(context, aweme, null);
    }

    public FeedType(String str, int i, AnonymousClass1 anonymousClass1) {
        this.hasOpenUrl = -1;
    }

    public void logBreak(Context context, Aweme aweme, String str, long j, int i) throws JSONException {
        int duration;
        if (aweme != null && TextUtils.equals(str, aweme.getAid()) && aweme.isAd() && !SplashAdServices.getSplashAdService().LJIIIIZZ(aweme)) {
            C944260aZR c944260aZR = C944250aZQ.e;
            c944260aZR.getClass();
            C20048413Pr c20048413Pr = InterfaceC879650YWa.LIZIZ;
            if (c20048413Pr.LIZ(aweme) != null && aweme.isAd()) {
                Video videoLIZ = c20048413Pr.LIZ(aweme);
                if (videoLIZ != null) {
                    duration = videoLIZ.getDuration();
                } else {
                    duration = 0;
                }
                c944260aZR.getClass();
                if (C944250aZQ.g) {
                    c944260aZR.getClass();
                    AnonymousClass1980.LJJLIIIJLLLLLLLZ(context, aweme, C944250aZQ.f + j, duration);
                } else {
                    c944260aZR.getClass();
                    long j2 = C944250aZQ.f + j;
                    if (aweme.isAd()) {
                        HashMap map = new HashMap();
                        C21400218iD.LJIIIZ();
                        TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
                        if (trueViewPlayRecorder.LJIIJJI(aweme)) {
                            C21400218iD.LJIIIZ();
                            map.put("is_pre_valid_action", Integer.valueOf(trueViewPlayRecorder.LJ(aweme) ? 1 : 0));
                        }
                        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, AnonymousClass1980.LJIIIZ(map), false);
                        try {
                            jSONObjectLJIILJJIL.put("duration", j2);
                            jSONObjectLJIILJJIL.put("video_length", duration);
                            AnonymousClass1980.LIZ.getClass();
                            AnonymousClass1980.LJFF(duration, j2, jSONObjectLJIILJJIL);
                            if (C1569510qpu.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme))) {
                                C951850alg.LIZIZ(context, jSONObjectLJIILJJIL);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lraadbre", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        if (!AwemeRawAdExtensions.LJIIIZ(aweme) && !AwemeRawAdExtensions.LJIILLIIL(aweme)) {
                            C21400218iD.LJIIIZ();
                            TrueViewPlayRecorder.LIZ.LJI(j2, aweme);
                            if (C951850alg.LIZ(context, aweme)) {
                                AnonymousClass1980.LIZ.getClass();
                                AnonymousClass1980.LJJLJ(context, "inner_aggregation_ad", "break", aweme, jSONObjectLJIILJJIL);
                            } else {
                                AnonymousClass1980.onRawAdEvent(context, "break", aweme, jSONObjectLJIILJJIL);
                            }
                        } else {
                            InteractivePlayableServiceImpl.LJI().LIZ(jSONObjectLJIILJJIL, aweme);
                            AnonymousClass1980.onRawAdEvent(context, "break", aweme, jSONObjectLJIILJJIL);
                        }
                    }
                }
                C944250aZQ.e.getClass();
                C944250aZQ.f = 0L;
                C944250aZQ.g = false;
                return;
            }
            AnonymousClass1980.LJJJIL(context, aweme, j, i);
        }
    }
}
