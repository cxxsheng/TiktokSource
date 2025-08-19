package com.ss.android.ugc.aweme.commercialize.depend;

import X.AbstractC1566370qkq;
import X.C0YGE;
import X.C1550160qKh;
import X.C1552580qOb;
import X.C1554350qRS;
import X.C1554520qRj;
import X.C1555220qSr;
import X.C1555320qT1;
import X.C1556020qU9;
import X.C1556130qUK;
import X.C1556190qUQ;
import X.C1556550qV0;
import X.C1565280qj5;
import X.C19512111Fk;
import X.C1975207hj;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C2072207xN;
import X.C21400218iD;
import X.C21403418ij;
import X.C533910Kq2;
import X.C940590aTW;
import X.InterfaceC1350000l7r;
import X.InterfaceC1565800qjv;
import X.InterfaceC879330YUu;
import Y.AConsumerS145S0300000_31;
import Y.AConsumerS282S0200000_31;
import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CommercialFlowFeedDependImpl implements ICommercialFlowFeedDepend {
    public static volatile CommercialFlowFeedDependImpl LIZIZ;
    public boolean LIZ;

    public static CommercialFlowFeedDependImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CommercialFlowFeedDependImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommercialFlowFeedDependImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final InterfaceC879330YUu LJII() {
        return new C2072207xN();
    }

    public static ICommercialFlowFeedDepend LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercialFlowFeedDepend.class, false);
        if (serviceFromMap != null) {
            return (ICommercialFlowFeedDepend) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILLIIL(Aweme aweme) {
        if (aweme != null) {
            AbstractC1566370qkq.LJJIII(aweme, "homepage_hot");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1975207hj.LIZ(aweme)) {
            int iHashCode = aweme.hashCode();
            C1556190qUQ c1556190qUQ = new C1556190qUQ();
            c1556190qUQ.LIZIZ(aweme);
            C1552580qOb.LIZIZ(iHashCode, (C1556550qV0) c1556190qUQ.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1975207hj.LIZ(aweme)) {
            C1552580qOb.LIZJ(aweme.hashCode());
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean LJIIIIZZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().dismissAdLightWebPage(activity, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIIIZ(Aweme aweme) {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
            if (aweme != null) {
            }
            AbstractC1566370qkq.LIZ(awemeRawAdLIZIZ2, openUrl);
        }
        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        AbstractC1566370qkq.LIZ(awemeRawAdLIZIZ2, openUrl);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().isAdLightWebPageShowing(activity, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAdLandPageService.Companion.getClass();
        C1550160qKh.LIZ().releaseAdLightWebPage(activity, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean dismissAnchorLightWebPage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().dismissAnchorLightWebPage(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean isAnchorLightWebPageShowing(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().isAnchorLightWebPageShowing(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final C0YGE LIZLLL(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1555320qT1.LIZ(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILL(Context context, Aweme aweme) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1555220qSr.LIZ.LJIIJ(context, aweme);
        LIZJ(aweme, "button");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJI(Activity activity, Aweme aweme) {
        String lightWebUrl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (lightWebUrl = awemeRawAdLIZIZ.getLightWebUrl()) != null) {
            IAdLandPageService.Companion.getClass();
            IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
            C1556130qUK c1556130qUK = new C1556130qUK();
            c1556130qUK.LIZ(new ALambdaS113S1200000_31(lightWebUrl, aweme, activity, 14));
            iAdLandPageServiceLIZ.initAdLightWebPageView(activity, (C1556020qU9) c1556130qUK.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIIZILJ(Context context, Aweme aweme) throws JSONException {
        String openUrl;
        String doubleColumnButtonRefer;
        AdEventData adEventData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        AbstractC1566370qkq.LIZ(AwemeRawAdExtensions.LIZIZ(aweme), openUrl);
        C1555220qSr.LIZ.LJIIJ(context, aweme);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 == null || (adEventData = awemeRawAdLIZIZ2.getAdEventData()) == null || (doubleColumnButtonRefer = adEventData.getDoubleColumnButtonRefer()) == null) {
            doubleColumnButtonRefer = "button";
        }
        LIZJ(aweme, doubleColumnButtonRefer);
    }

    public static void LIZJ(Aweme aweme, String str) throws JSONException {
        String creativeIdStr;
        String liveProductId;
        User author;
        String uid;
        String string;
        JSONObject jSONObject = new JSONObject();
        if (aweme.getAuthor() != null && ((author = aweme.getAuthor()) == null || author.roomId != 0)) {
            User author2 = aweme.getAuthor();
            if (author2 == null || (uid = author2.getUid()) == null) {
                uid = null;
            }
            jSONObject.put("anchor_id", uid);
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                string = Long.valueOf(author3.roomId).toString();
            } else {
                string = null;
            }
            jSONObject.put("room_id", string);
        }
        if (aweme.getSearchPosition() >= 0) {
            jSONObject.put("init_pos", aweme.originSearchPosition);
            jSONObject.put("show_pos", aweme.getSearchPosition());
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (liveProductId = awemeRawAdLIZIZ.getLiveProductId()) != null && liveProductId.length() > 0) {
            jSONObject.put("product_id", liveProductId);
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
            C21403418ij.LIZJ(creativeIdStr, jSONObject);
        }
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LJ(aweme);
        c19810812WhLIZ.LIZ = "result_ad";
        c19810812WhLIZ.LIZIZ = "click";
        c19810812WhLIZ.LJIIIZ(str);
        c19810812WhLIZ.LIZIZ(jSONObject);
        c19810812WhLIZ.LJIIJ(null);
        C19810812Wh c19810812WhLIZ2 = C19810912Wi.LIZ();
        c19810812WhLIZ2.LJ(aweme);
        c19810812WhLIZ2.LIZ = "result_ad";
        c19810812WhLIZ2.LIZIZ = "live_click_source";
        c19810812WhLIZ2.LIZIZ(jSONObject);
        c19810812WhLIZ2.LJIIJ(null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIIJJI(Context context, C1554520qRj params, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
            C1555220qSr.LIZ.LJIIJ(context, aweme);
        } else {
            C1555320qT1.LIZ(params, context).execute();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final RecyclerView.Adapter LJIJI(Activity activity, List list, final Function1 logShow, final Function1 logClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(logShow, "logShow");
        Intrinsics.checkNotNullParameter(logClick, "logClick");
        return C19512111Fk.LIZIZ.getEnterpriseChallengeAdapter(false, activity, list, new InterfaceC1350000l7r() { // from class: X.0dpw
            @Override // X.InterfaceC1350000l7r
            public final void LIZIZ(Context context, Challenge challenge) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                logClick.invoke(challenge);
            }

            @Override // X.InterfaceC1350000l7r
            public final void LIZJ(Context context, Challenge challenge) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                logShow.invoke(challenge);
            }

            @Override // X.InterfaceC1350000l7r
            public final void LIZ(Activity activity2, Challenge challenge) {
                String str;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity2, "aweme://challenge/detail/");
                smartRouteBuildRoute.withParam("id", challenge.getCid());
                if (CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                smartRouteBuildRoute.withParam("is_commerce", str);
                smartRouteBuildRoute.withParam("enter_from", "general_search");
                smartRouteBuildRoute.open();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean LJIIJ(Context context, Aweme aweme, ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback, String refer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(refer, "refer");
        int iHashCode = refer.hashCode();
        if (iHashCode != -1253268040) {
            if (iHashCode != -1249539618) {
                if (iHashCode == -179041723 && refer.equals("bg_name")) {
                    return false;
                }
            } else if (refer.equals("bg_title")) {
                return false;
            }
        } else if (refer.equals("bg_photo")) {
            return false;
        }
        return C1565280qj5.LIZIZ(context, aweme, "result_ad", iCommercializeFlowFeedCallback);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILJJIL(AwemeRawAd rawAd, long j, Boolean bool, InterfaceC1565800qjv callback) {
        C940590aTW c940590aTW;
        C940590aTW c940590aTW2;
        Intrinsics.checkNotNullParameter(rawAd, "rawAd");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLL() != null && (c940590aTW2 = C533910Kq2.LIZ) != null) {
                c940590aTW2.LIZ(j, new AConsumerS145S0300000_31(this, rawAd, callback, 2), new AConsumerS282S0200000_31(this, rawAd, 3));
                return;
            }
            return;
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL2 == null || iLiveOuterServiceLLLLLLIL2.LLL() == null || (c940590aTW = C533910Kq2.LIZ) == null) {
            return;
        }
        c940590aTW.LIZIZ(j, new AConsumerS145S0300000_31(this, rawAd, callback, 3), new AConsumerS282S0200000_31(this, rawAd, 4));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIJ(Context context, Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
            C1555220qSr.LIZ.LJIIJ(context, aweme);
            return;
        }
        C21400218iD.LIZJ();
        C1554520qRj c1554520qRjLIZ = C1554350qRS.LIZ.LIZ(aweme, str, "result_ad");
        AdOpenUtilsService.LIZ().LJIILLIIL(c1554520qRjLIZ.LIZJ.LIZ, str2, aweme, c1554520qRjLIZ);
        C1555320qT1.LIZ(c1554520qRjLIZ, context).execute();
    }
}
