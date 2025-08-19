package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractC1566370qkq;
import X.C1027220cjF;
import X.C1084570eDk;
import X.C1554290qRM;
import X.C1554370qRU;
import X.C1554520qRj;
import X.C1554560qRn;
import X.C1554600qRr;
import X.C1555220qSr;
import X.C1569200qpP;
import X.C21400218iD;
import X.C21615119bm;
import X.C408470FtC;
import X.InterfaceC1066290dkG;
import X.InterfaceC1564960qiZ;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.NationalTaskLink;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MusicPromoteCommentAnchorStruct;
import com.ss.ugc.aweme.MusicPromoteLinkInfoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommercializeGlueOpenService implements InterfaceC1066290dkG {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(336));

    public final void LJFF(Context context, User user) {
        this.LIZ.getValue().getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.open();
    }

    public final boolean LIZ(Context context, Aweme aweme, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null) {
            return false;
        }
        IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
        C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "draw_ad");
        if (function0 != null) {
            C1554600qRr c1554600qRr = c1554520qRjLJIIIIZZ.LIZJ;
            String strInvoke = function0.invoke();
            if (strInvoke == null) {
                strInvoke = "";
            }
            c1554600qRr.getClass();
            c1554600qRr.LIZ = strInvoke;
        }
        return iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context).execute();
    }

    public final void LJ(Context context, Aweme aweme, HashMap<String, String> map) {
        AwemeStarAtlas starAtlasInfo;
        if (aweme != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOpenUrls() != null && awemeRawAdLIZIZ.getOpenUrls().size() > 0) {
                C1554520qRj c1554520qRjLJIIIIZZ = ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIIIZZ(aweme, "draw_ad");
                C1554560qRn c1554560qRn = c1554520qRjLJIIIIZZ.LJ;
                c1554560qRn.getClass();
                c1554560qRn.LIZIZ = "star_link";
                ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJ(c1554520qRjLJIIIIZZ, context).execute();
                return;
            }
            StarAtlasLink starAtlasLink = starAtlasInfo.getStarAtlasLink();
            if (starAtlasLink == null || context == null) {
                return;
            }
            String openUrl = starAtlasLink.getOpenUrl();
            if (!TextUtils.isEmpty(starAtlasLink.getOpenUrl()) && BdpApiUtils.isAppBrandSchema(openUrl)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(openUrl);
                sb.append("&schema_from=ad_link");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("&position=in_video_tag");
                openUrl = StringBuilderCache.release(sb2);
            }
            if (AbstractC1566370qkq.LJIILLIIL(context, openUrl, false, null)) {
                return;
            }
            if (!TextUtils.isEmpty(aweme.getAuthorUid())) {
                map.put("author_id", aweme.getAuthorUid());
            }
            if (!TextUtils.isEmpty(aweme.getGroupId())) {
                map.put("group_id", aweme.getGroupId());
            }
            if (!aweme.isAd()) {
                map.put("is_ad", "false");
                map.put("creative_id", starAtlasLink.getId());
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            C1554370qRU c1554370qRU = new C1554370qRU();
            if (awemeRawAdLIZIZ2 != null) {
                c1554370qRU.LIZIZ = awemeRawAdLIZIZ2.getLogExtra();
                c1554370qRU.LIZ = awemeRawAdLIZIZ2.getCreativeId();
                c1554370qRU.LJIIIZ = awemeRawAdLIZIZ2.getSystemOrigin();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(awemeRawAdLIZIZ2.getAdType());
                sb3.append("");
                c1554370qRU.LJIIIIZZ = StringBuilderCache.release(sb3);
            }
            IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
            C1554290qRM c1554290qRM = new C1554290qRM();
            c1554290qRM.LIZ = context;
            c1554290qRM.LJIIIZ = starAtlasLink.getWebUrl();
            c1554290qRM.LIZJ = false;
            c1554290qRM.LIZLLL = map;
            c1554290qRM.LJ = true;
            c1554290qRM.LJFF = c1554370qRU;
            iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
        }
    }

    public final void LIZLLL(String str, Context context, Aweme aweme, BtmItem btmItem, Map<String, String> map) throws JSONException {
        NationalTaskLink nationalTaskLink;
        StarAtlasLink starAtlasLink;
        MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct;
        String requestId;
        String creativeIdStr;
        Intrinsics.checkNotNullParameter(btmItem, "btmItem");
        LinkData linkDataLIZ = C408470FtC.LIZ(aweme);
        if (linkDataLIZ != null && linkDataLIZ.linkType == 0) {
            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
            String strValueOf = null;
            if (iEnterpriseServiceLJJJJLL.LJJIJL(linkDataLIZ.saiyanLinkType)) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("link_data", linkDataLIZ);
                bundle.putSerializable("user", aweme.getAuthor());
                bundle.putString("aweme_id", aweme.getAid());
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    strValueOf = awemeRawAdLIZIZ.getLogExtra();
                }
                bundle.putString("log_extra", strValueOf);
                bundle.putString("group_apply_enter_from", str);
                iEnterpriseServiceLJJJJLL.LJJIL(context, linkDataLIZ.saiyanLinkType, bundle, btmItem);
                return;
            }
            if (iEnterpriseServiceLJJJJLL.LJJJJLI(linkDataLIZ.saiyanLinkType)) {
                HashMap map2 = new HashMap();
                map2.putAll(C1027220cjF.LIZIZ().getCommerceEventParams(aweme));
                map2.put("store_source_page", str);
                map2.put("pre_group_id", aweme.getAid());
                map2.put("ecom_json_str", aweme.getEcomJsonStr());
                map2.put("ecom_pitaya_json_str", AwemeRawAdExtensions.LIZ(aweme));
                HashMap map3 = (HashMap) map;
                for (Object obj : map3.keySet()) {
                    map2.put(obj, map3.get(obj));
                }
                linkDataLIZ.openUrl = EnterpriseServiceImpl.LJJJJLL().LJIILIIL(linkDataLIZ.openUrl, map2);
                AbstractC1566370qkq.LJIJI(context, linkDataLIZ, aweme);
                return;
            }
            int i = linkDataLIZ.saiyanLinkType;
            if (i == 52) {
                String str2 = linkDataLIZ.openUrl;
                if (str2 == null) {
                    return;
                }
                Uri uri = Uri.parse(str2);
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(linkDataLIZ.openUrl).buildUpon();
                    builderBuildUpon.clearQuery();
                    JSONObject jSONObject = new JSONObject(uri.getQueryParameter("meta_params"));
                    JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "entrance_info"));
                    jSONObject2.put("source_page", str);
                    jSONObject.remove("entrance_info");
                    jSONObject.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    for (String str3 : uri.getQueryParameterNames()) {
                        if (!"meta_params".equals(str3) && !"source_page".equals(str3)) {
                            builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
                        }
                    }
                    builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    builderBuildUpon.appendQueryParameter("source_page", str);
                    linkDataLIZ.openUrl = builderBuildUpon.toString();
                    AbstractC1566370qkq.LJIJI(context, linkDataLIZ, aweme);
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.lin.lin2", "oplind", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            if (i == 149) {
                PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJI(context, aweme, str, linkDataLIZ.openUrl);
                return;
            }
            HashMap map4 = new HashMap();
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = "";
            }
            map4.put("request_id", requestId);
            map4.put("enter_from", "comment_link");
            if (aweme != null) {
                String str4 = linkDataLIZ.webUrl;
                if (!TextUtils.isEmpty(str4)) {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("extra_ad_type", C1084570eDk.LIZ(aweme));
                        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                            creativeIdStr = AwemeRawAdExtensions.LIZIZ(aweme).getCreativeIdStr();
                        } else {
                            creativeIdStr = null;
                        }
                        jSONObject4.put("cid", creativeIdStr);
                        jSONObject3.put("ad_info", jSONObject4);
                        jSONObject3.put(Scene.SCENE_SERVICE, "video_link");
                        if (aweme.getAuthor() != null) {
                            strValueOf = String.valueOf(aweme.getAuthor().getFollowStatus());
                        }
                        jSONObject3.put("relation_tag", strValueOf);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.lin.lin2", "apent5tabextweur", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    linkDataLIZ.webUrl = EnterpriseServiceImpl.LJJJJLL().LJIJI(4, str4, jSONObject3);
                }
            }
            linkDataLIZ.webUrl = EnterpriseServiceImpl.LJJJJLL().LJIILIIL(linkDataLIZ.webUrl, map4);
            AbstractC1566370qkq.LJIJI(context, linkDataLIZ, aweme);
            return;
        }
        MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct = aweme.musicPromoteCommentAnchor;
        if (musicPromoteCommentAnchorStruct != null && (musicPromoteLinkInfoStruct = musicPromoteCommentAnchorStruct.musicPromoteLinkInfo) != null && !TextUtils.isEmpty(musicPromoteLinkInfoStruct.openUrl)) {
            SmartRouter.buildRoute(context, musicPromoteLinkInfoStruct.openUrl).open();
            return;
        }
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null && (starAtlasLink = starAtlasInfo.getStarAtlasLink()) != null) {
            AbstractC1566370qkq.LJJI(context, starAtlasLink, false);
            return;
        }
        AwemeNationalTask awemeNationalTask = aweme.getAwemeNationalTask();
        if (awemeNationalTask == null || (nationalTaskLink = awemeNationalTask.getNationalTaskLink()) == null) {
            return;
        }
        AbstractC1566370qkq.LJIJJ(context, nationalTaskLink, false);
    }

    public final boolean LIZJ(Context context, Aweme aweme, C21615119bm adViewController, int i, String str, InterfaceC1564960qiZ adOpenCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        return C1569200qpP.LJJIJL(context, aweme, adViewController, i, str, adOpenCallBack, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x058d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r36, com.ss.android.ugc.aweme.profile.model.User r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, boolean r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueOpenService.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
