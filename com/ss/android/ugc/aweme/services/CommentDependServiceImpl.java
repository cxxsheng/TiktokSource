package com.ss.android.ugc.aweme.services;

import X.AnonymousClass1980;
import X.C04GF;
import X.C04GH;
import X.C0M1D;
import X.C0MPG;
import X.C114G;
import X.C1690670tzK;
import X.C16JL;
import X.C19452010wl;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C19A4;
import X.C19L0;
import X.C408470FtC;
import X.InterfaceC1071440dsZ;
import X.InterfaceC2209471BSs;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.NationalTaskLink;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.comment.ImCommentReplyDialog;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.setting.AbTestManager;
import io.reactivex.Single;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class CommentDependServiceImpl implements CommentDependService {
    public static volatile CommentDependServiceImpl singletonServiceImplInstanceOfSPI;

    public static CommentDependServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CommentDependServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CommentDependServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public int getIsLongItem(Context context) {
        return 0;
    }

    public boolean isBlackBackground() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public boolean isSearchMixViewHolder() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public C19L0 getCommentHeaderManager() {
        return new C19L0() { // from class: X.19A3
            @Override // X.C19L0
            public final void LJIJJ() {
            }

            @Override // X.C19L0
            public final void LJIJJLI() {
            }

            @Override // X.C19L0
            public final void LJJI() {
            }

            @Override // X.C19L0
            public final boolean LIZLLL() {
                return C1564560qhv.LJIIZILJ();
            }

            @Override // X.C19L0
            public final boolean LIZ(Aweme aweme) {
                return C1975207hj.LIZ(aweme);
            }

            @Override // X.C19L0
            public final boolean LIZJ(Aweme aweme) {
                return CommonAdDataBaseUtils.LJJJJL(aweme);
            }

            @Override // X.C19L0
            public final boolean LJIIIIZZ(Aweme aweme) {
                return CommonAdDataBaseUtils.LJJLI(aweme);
            }

            @Override // X.C19L0
            public final boolean LJIIIZ(Aweme aweme) {
                return C19A2.LIZ(aweme, "open_platform", false);
            }

            @Override // X.C19L0
            public final boolean LJIILJJIL(Aweme aweme) {
                return C19A2.LIZ(aweme, "sticker", false);
            }

            @Override // X.C19L0
            public final boolean LJIJ(Aweme aweme) {
                return CommonAdDataBaseUtils.LJJJLL(aweme);
            }

            @Override // X.C19L0
            public final boolean LJJIIZ(Aweme aweme) {
                return C19A2.LIZ(aweme, "movie", false);
            }

            @Override // X.C19L0
            public final boolean LJFF(Aweme aweme) {
                AwemeCommerceStruct commerceVideoAuthInfo;
                if (aweme != null && (commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo.getAdSource() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C19L0
            public final boolean LJ(Aweme aweme) {
                AnchorInfo anchorInfo;
                String title;
                List<String> list = C19A2.LIZ;
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                    Integer type = anchorInfo.getType();
                    int type2 = AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE();
                    if (type != null && type.intValue() == type2) {
                        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                        if (anchorInfo2 != null) {
                            title = anchorInfo2.getTitle();
                        } else {
                            title = null;
                        }
                        if (!TextUtils.isEmpty(title)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C19L0
            public final boolean LJJIIZI(Aweme aweme) {
                AnchorInfo anchorInfo;
                String title;
                List<String> list = C19A2.LIZ;
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                    Integer type = anchorInfo.getType();
                    int type2 = AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE();
                    if (type != null && type.intValue() == type2) {
                        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                        if (anchorInfo2 != null) {
                            title = anchorInfo2.getTitle();
                        } else {
                            title = null;
                        }
                        if (!TextUtils.isEmpty(title)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C19L0
            public final boolean LJJIFFI(Aweme aweme) {
                AwemeRawAd awemeRawAdLIZIZ;
                List<String> list = C19A2.LIZ;
                if (aweme == null || (AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getDouPlusLinkData() != null)) {
                    return false;
                }
                if (!C1564560qhv.LJIIZILJ()) {
                    LinkData linkDataLIZ = C408470FtC.LIZ(aweme);
                    if (linkDataLIZ != null && linkDataLIZ.showOnFeed()) {
                        return false;
                    }
                    AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
                    if (starAtlasInfo != null && starAtlasInfo.getStarAtlasLink() != null) {
                        return false;
                    }
                    AwemeNationalTask awemeNationalTask = aweme.getAwemeNationalTask();
                    if (awemeNationalTask != null && awemeNationalTask.getNationalTaskLink() != null) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // X.C19L0
            public final boolean LJIILL(int i, Aweme aweme) {
                return C19A2.LIZ(aweme, "ar", false);
            }

            @Override // X.C19L0
            public final void LJIL(Context context, Aweme aweme) throws JSONException {
                AnonymousClass1980.LJJLIIIJ(context, aweme, "comment_ad", "cart");
            }

            @Override // X.C19L0
            public final void LJJIJIIJI(Context context, Aweme aweme) throws JSONException {
                AnonymousClass1980.LIZ.getClass();
                JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, null, false);
                if (!TextUtils.isEmpty("common_link")) {
                    try {
                        jSONObjectLJIILJJIL.put("refer", "common_link");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lfecom1adotcl", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                AnonymousClass1980.LIZ.getClass();
                AnonymousClass1980.LJJZ(context, aweme, "otherclick", jSONObjectLJIILJJIL);
            }

            @Override // X.C19L0
            public final void LIZIZ(Context context, Aweme aweme, String str) {
                AnonymousClass1980.LJJIIZ(context, aweme, "comment_ad", str);
            }

            @Override // X.C19L0
            public final void LJII(Context context, StarAtlasLink starAtlasLink, Aweme aweme) {
                AbstractC1566370qkq.LJJI(context, starAtlasLink, true);
            }

            @Override // X.C19L0
            public final boolean LJIIJ(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "iron_man", z);
            }

            @Override // X.C19L0
            public final boolean LJIIL(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "shopping_cart", z);
            }

            @Override // X.C19L0
            public final void LJIILIIL(Context context, Aweme aweme, String str) throws JSONException {
                AnonymousClass1980.LJJJJJL(context, aweme, "comment_ad", str);
            }

            @Override // X.C19L0
            public final boolean LJIIZILJ(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "star_atlas_link", z);
            }

            @Override // X.C19L0
            public final boolean LJIJI(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "poi", z);
            }

            @Override // X.C19L0
            public final boolean LJJ(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "poi_category", z);
            }

            @Override // X.C19L0
            public final boolean LJJII(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "GENERAL", z);
            }

            @Override // X.C19L0
            public final boolean LJJIII(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "company_link", z);
            }

            @Override // X.C19L0
            public final boolean LJJIIJ(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "national_task_link", z);
            }

            @Override // X.C19L0
            public final boolean LJJIIJZLJL(int i, Aweme aweme, boolean z) {
                return C19A2.LIZ(aweme, "poi_trade_goods", z);
            }

            @Override // X.C19L0
            public final void LJJIJ(Context context, NationalTaskLink nationalTaskLink, Aweme aweme) {
                AbstractC1566370qkq.LJIJJ(context, nationalTaskLink, true);
            }

            @Override // X.C19L0
            public final void LJIILLIIL(Context context, Aweme aweme, String str, String str2) throws JSONException {
                AnonymousClass1980.LJJIJ(context, aweme, str, "comment_ad", str2);
            }

            @Override // X.C19L0
            public final void LJI(StarAtlasLink starAtlasLink, Aweme aweme, String actionType, String enterFrom) {
                String str;
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                if (aweme != null && starAtlasLink != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("link_id", starAtlasLink.getId());
                    eventMapBuilderNewBuilder.appendParam("degree_style_difference", "normaltitle");
                    if (C10W6.LJIIJJI(aweme.getAuthor())) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_enterprise", str);
                    eventMapBuilderNewBuilder.appendParam("action_type", actionType);
                    eventMapBuilderNewBuilder.appendParam("page_type", "video_comment");
                    eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                    eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                    if (TextUtils.isEmpty(enterFrom)) {
                        enterFrom = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("scene_id", "1002");
                    eventMapBuilderNewBuilder.appendParam("link_type", "starmap_link");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("link_userside", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.log.CommercializeUserSideLogUtils", "com.ss.android.ugc.aweme.commercialize.log.CommercializeUserSideLogUtils", "logStarAtlasLinkUserSide", "(Lcom/ss/android/ugc/aweme/feed/model/StarAtlasLink;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
                }
            }

            @Override // X.C19L0
            public final void LJIIJJI(NationalTaskLink nationalTaskLink, Aweme aweme, String actionType, String enterFrom) {
                String str;
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                if (aweme != null && nationalTaskLink != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("link_id", nationalTaskLink.getId());
                    eventMapBuilderNewBuilder.appendParam("degree_style_difference", "normaltitle");
                    if (C10W6.LJIIJJI(aweme.getAuthor())) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_enterprise", str);
                    eventMapBuilderNewBuilder.appendParam("action_type", actionType);
                    eventMapBuilderNewBuilder.appendParam("page_type", "video_comment");
                    eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                    eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                    if (TextUtils.isEmpty(enterFrom)) {
                        enterFrom = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("scene_id", "1002");
                    eventMapBuilderNewBuilder.appendParam("link_type", "task_link");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("link_userside", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.log.CommercializeUserSideLogUtils", "com.ss.android.ugc.aweme.commercialize.log.CommercializeUserSideLogUtils", "logNationalTaskLinkUserSide", "(Lcom/ss/android/ugc/aweme/feed/model/NationalTaskLink;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public int getBindPhoneForCommentAB() {
        return ABManager.getInstance().getIntValue(true, "bind_phone_for_post_comment", 31744, 10);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public long getPlayerManagerCurrentPosition() {
        return C1690670tzK.LJII().getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public boolean isChallengeToHashTag() {
        return AbTestManager.getInstance().isChallengeToHashTag();
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public boolean needBindMobile() {
        return LegacyBindServiceImpl.LJIIJ().needBindMobile();
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public InterfaceC1071440dsZ createCommentVideoTagView(ViewGroup viewGroup) {
        return new C16JL(viewGroup);
    }

    public static CommentDependService createCommentDependServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CommentDependService.class, z);
        if (serviceFromMap != null) {
            return (CommentDependService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public Single<String> openDoubleCheck(Activity activity, String str) {
        return AwemeTwiceVerifyServiceImpl.LIZJ().LIZIZ(activity, str, UGCMonitor.EVENT_COMMENT);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public boolean isShowBarrage(VideoCommentPageParam videoCommentPageParam, Aweme aweme) {
        int i;
        if (videoCommentPageParam == null) {
            return false;
        }
        if (C19452010wl.LIZIZ.LIZLLL().LIZLLL(videoCommentPageParam.getEventType())) {
            i = 2;
        } else {
            i = -1;
        }
        return C114G.LIZIZ.LJI(aweme, Integer.valueOf(i), videoCommentPageParam.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void createDialogForComment(Context context, int i, Runnable runnable) {
        LegacyBindServiceImpl.LJIIJ().LJIIIIZZ(context, i, runnable);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void onEventV3IncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        PoiMobServiceImpl.LJJIJIL().onEventV3IncludingPoiParams(aweme, str, eventMapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void onEventV3JsonIncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        PoiMobServiceImpl.LJJIJIL().onEventV3JsonIncludingPoiParams(aweme, str, eventMapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public ReplacementSpan getLinkTagSpan(Context context, Aweme aweme, View view) {
        String str;
        String str2;
        C04GH c04gh;
        C04GH c04gh2;
        String[] strArr;
        int i;
        String str3;
        String[] strArr2;
        String str4 = "#FFFFFFFF";
        if (EnterpriseServiceImpl.LJJJJLL().LJJIII()) {
            String strLIZ = C19A4.LIZ(context, aweme);
            LinkData linkDataLIZ = C408470FtC.LIZ(aweme);
            if (linkDataLIZ != null && linkDataLIZ.saiyanLinkType == 50) {
                i = R.drawable.__res_0x7f0832da;
            } else {
                i = R.drawable.__res_0x7f0832db;
            }
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LJJIJIL((FragmentActivity) context)) {
                str3 = "#FFFACE15";
                str4 = "#00000000";
            } else {
                str3 = "#FF04498D";
            }
            if (linkDataLIZ != null && (strArr2 = linkDataLIZ.saiyanLinkIcon) != null && strArr2.length > 0) {
                if (EnterpriseServiceImpl.LJJJJLL().LJIILJJIL()) {
                    C04GF c04gf = new C04GF(context, strLIZ, str3, i, str3, str4);
                    c04gf.p = UIUtils.dip2Px(context, 1.5f);
                    return c04gf;
                }
                C04GF c04gf2 = new C04GF(context, strLIZ, str3, i, str3, str4);
                c04gf2.p = UIUtils.dip2Px(context, 1.5f);
                return c04gf2;
            }
            C04GF c04gf3 = new C04GF(context, strLIZ, str3, R.drawable.__res_0x7f0832d8, str3, str4);
            c04gf3.p = UIUtils.dip2Px(context, 1.5f);
            return c04gf3;
        }
        String strLIZ2 = C19A4.LIZ(context, aweme);
        LinkData linkDataLIZ2 = C408470FtC.LIZ(aweme);
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJIJIL((FragmentActivity) context)) {
            str2 = "#FF161823";
            str = "#80FFFFFF";
            str4 = "#FF161823";
        } else {
            str = "#58161823";
            str2 = "#80FFFFFF";
        }
        if (linkDataLIZ2 != null && (strArr = linkDataLIZ2.saiyanLinkIcon) != null && strArr.length > 0) {
            if (EnterpriseServiceImpl.LJJJJLL().LJIILJJIL()) {
                c04gh2 = new C04GH(context, strLIZ2, str4, R.drawable.__res_0x7f0832d9, linkDataLIZ2.saiyanLinkIcon[0], str2, str, view);
                c04gh = c04gh2;
            } else {
                c04gh2 = c04gh;
                c04gh = new C04GH(context, strLIZ2, str4, R.drawable.__res_0x7f0832d9, str2, str);
            }
        } else {
            c04gh2 = c04gh;
            c04gh = new C04GH(context, strLIZ2, str4, R.drawable.__res_0x7f0832d7, str2, str);
        }
        c04gh2.r = 4.5f;
        return c04gh;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void report(Activity activity, Aweme aweme, String str, String str2) {
        ComplianceServiceProvider.reportService().LJI(activity, aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void logDetailAdMaskClickReplay(Context context, String str, String str2, String str3) throws JSONException {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJIJIIJI(context, "replay", str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void logFeedRawAdComment(Context context, Aweme aweme, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectLJIIL.put("refer", str);
            }
            if (jSONObject != null) {
                jSONObjectLJIIL.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadcom1", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.onRawAdEvent(context, UGCMonitor.EVENT_COMMENT, aweme, jSONObjectLJIIL);
        SplashAdServices.getSplashAdService().LJIIJ(aweme, "draw_ad", "topview_splash_comment", null, null);
    }

    public static /* synthetic */ void lambda$commentReplyToIM$0(WeakReference weakReference, String str, String str2, boolean z, boolean z2) {
        Dialog dialog = (Dialog) weakReference.get();
        if (dialog != null && !TextUtils.equals(str, "HOME")) {
            dialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void sendAdLog(Context context, Aweme aweme, String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LJ(aweme);
        c19810812WhLIZ.LIZ = str;
        c19810812WhLIZ.LIZIZ = str2;
        c19810812WhLIZ.LJIIIZ(str3);
        if (jSONObject != null) {
            c19810812WhLIZ.LIZIZ(jSONObject);
        }
        c19810812WhLIZ.LJIIJ(null);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.CommentDependService
    public void commentReplyToIM(Context context, Comment comment, UrlModel urlModel, String str, int i, String str2, String str3, String str4) {
        if (comment == null) {
            return;
        }
        C0MPG c0mpg = new C0MPG();
        c0mpg.LIZ = urlModel;
        c0mpg.LJII = IMProxy.get().getContactService().convert(comment.getUser());
        c0mpg.LIZJ = str;
        c0mpg.LIZIZ = comment.getCid();
        c0mpg.LJFF = i;
        c0mpg.LIZLLL = str2;
        c0mpg.LJ = str3;
        String text = comment.getText();
        if (comment.getEmoji() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(context.getString(R.string.__res_0x7f112aaa));
            sb.append("]");
            String strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.isEmpty(text)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(text);
                sb2.append(strRelease);
                strRelease = StringBuilderCache.release(sb2);
            }
            text = strRelease;
        }
        c0mpg.LJI = text;
        ImCommentReplyDialog imCommentReplyDialogLJIJ = IMProxy.get().getMessageService().LJIJ(context, c0mpg);
        if (imCommentReplyDialogLJIJ != null && (context instanceof MainActivity)) {
            final WeakReference weakReference = new WeakReference(imCommentReplyDialogLJIJ);
            C0M1D.LIZ((FragmentActivity) context).x7(new InterfaceC2209471BSs() { // from class: X.16LH
                public final void LIZ(String str5, String str6, boolean z, boolean z2) {
                    CommentDependServiceImpl.lambda$commentReplyToIM$0(weakReference, str5, str6, z, z2);
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str5, String str6, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str5, str6, z, z2);
                }
            });
        }
    }
}
