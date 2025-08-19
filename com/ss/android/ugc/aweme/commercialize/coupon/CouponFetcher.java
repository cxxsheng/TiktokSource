package com.ss.android.ugc.aweme.commercialize.coupon;

import X.C1544500qBZ;
import X.C18EP;
import X.C18ES;
import X.C193I;
import X.C383801Uj;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.coupon.CouponFetcher;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feed.model.AvatarPendant;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.QponInfo;
import com.ss.android.ugc.aweme.feed.model.coupon.QCPXApplyData;
import com.ss.android.ugc.aweme.live_ad.model.BizTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CouponFetcher {
    public static final Api LIZ;
    public static final BrandApi LIZIZ;

    public interface Api {
        @POST
        Observable<C18EP> executePost(@Url String str, @Body RequestBody requestBody);

        @FormUrlEncoded
        @POST("/reward/api/reward/coupon")
        Observable<C18EP> queryLotteryResult(@Field("token") String str, @Field("reqid") String str2, @Field("cid") String str3, @Field("ad_id") String str4, @Field("product_id") String str5, @Field("biz_tag") String str6, @Field("entrance_info") String str7);

        @FormUrlEncoded
        @POST("/reward/api/reward/coupon")
        Observable<C18EP> shopAnchorCoupon(@Field("token") String str, @Field("reqid") String str2, @Field("product_id") String str3, @Field("biz_tag") String str4, @Field("anchor_id") String str5);
    }

    public interface BrandApi {
        @POST("/growth/marketing_express/benefit/me_apply")
        Observable<C383801Uj> applyCoupon(@Body RequestBody requestBody);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com").create(Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (Api) objCreate;
        LIZIZ = (BrandApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://growth.ecombdapi.com").create(BrandApi.class);
    }

    public static String LIZIZ(AwemeRawAd awemeRawAd) {
        AvatarPendant avatarPendant;
        AvatarPendant avatarPendant2;
        QponInfo qponInfo;
        String couponToken;
        QponInfo qponInfo2;
        String couponToken2 = awemeRawAd.getCouponToken();
        if (!StringExtKt.isNotNullOrEmpty(couponToken2) && (avatarPendant = awemeRawAd.getAvatarPendant()) != null && avatarPendant.isVisible()) {
            AvatarPendant avatarPendant3 = awemeRawAd.getAvatarPendant();
            if (avatarPendant3 == null || (qponInfo2 = avatarPendant3.getQponInfo()) == null || qponInfo2.getExchangeValue() == 0) {
                AvatarPendant avatarPendant4 = awemeRawAd.getAvatarPendant();
                if ((avatarPendant4 != null && avatarPendant4.getClickPosition() == 1) || ((avatarPendant2 = awemeRawAd.getAvatarPendant()) != null && avatarPendant2.getClickPosition() == 2)) {
                    AvatarPendant avatarPendant5 = awemeRawAd.getAvatarPendant();
                    if (avatarPendant5 == null || (qponInfo = avatarPendant5.getQponInfo()) == null || (couponToken = qponInfo.getCouponToken()) == null) {
                        return "";
                    }
                    return couponToken;
                }
                return couponToken2;
            }
            return couponToken2;
        }
        return couponToken2;
    }

    public static String LIZJ(AwemeRawAd awemeRawAd) {
        if (!TextUtils.equals("general_search", awemeRawAd.getEnterFromMerge()) && !TextUtils.equals("ad_link_search", awemeRawAd.getEnterFromMerge())) {
            if (TextUtils.equals("ad_link_goldtask", awemeRawAd.getEnterFromMerge())) {
                return BizTag.GoldTask.getStringValue();
            }
            if (TextUtils.equals("ad_link_reward", awemeRawAd.getEnterFromMerge())) {
                return BizTag.Reward.getStringValue();
            }
            return BizTag.Webcast.getStringValue();
        }
        return BizTag.Search.getStringValue();
    }

    public static boolean LJ(Aweme aweme) {
        String pageFrom;
        AwemeRawAd awemeRawAdLIZIZ;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdEventData adEventData;
        AwemeRawAd awemeRawAdLIZIZ3;
        AdEventData adEventData2;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        String pageFrom2 = null;
        if (aweme != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            pageFrom = awemeRawAdLIZIZ5.getPageFrom();
        } else {
            pageFrom = null;
        }
        if (StringExtKt.isNotNullOrEmpty(pageFrom)) {
            if (aweme != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                pageFrom2 = awemeRawAdLIZIZ4.getPageFrom();
            }
            if (C193I.LJIIJJI(pageFrom2) && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adEventData2 = awemeRawAdLIZIZ3.getAdEventData()) != null && adEventData2.getQponInfo() != null) {
                return true;
            }
            return false;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (logExtra = awemeRawAdLIZIZ.getLogExtra()) != null && StringsKt__StringsKt.contains$default((CharSequence) logExtra, (CharSequence) "search_source", false, 2, (Object) null) && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adEventData = awemeRawAdLIZIZ2.getAdEventData()) != null && adEventData.getQponInfo() != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIIIZZ(Aweme aweme) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isAd()) {
            return;
        }
        ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
        String productId = null;
        if (extraInfoModel != null) {
            String qponToken = extraInfoModel.getQponToken();
            String qponBizTag = extraInfoModel.getQponBizTag();
            if (qponToken != null && qponToken.length() != 0) {
                if (aweme.getSimplePromotions().size() <= 0) {
                    User author = aweme.getAuthor();
                    if (author != null) {
                        uid = author.getUid();
                    } else {
                        return;
                    }
                } else {
                    uid = null;
                    productId = aweme.getSimplePromotions().get(0).getProductId();
                    if (productId == null) {
                    }
                    LIZ.shopAnchorCoupon(qponToken, aweme.getRequestId(), productId, qponBizTag, uid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(Boolean.valueOf(extraInfoModel.getFeedQCPXShowToast()), 58), 24), new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(40), 24));
                }
                if (uid == null) {
                    return;
                }
                LIZ.shopAnchorCoupon(qponToken, aweme.getRequestId(), productId, qponBizTag, uid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(Boolean.valueOf(extraInfoModel.getFeedQCPXShowToast()), 58), 24), new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(40), 24));
            }
        }
    }

    public static void LIZLLL(String str, String str2) throws JSONException {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            JSONObject jSONObject = new JSONObject();
            Boolean bool = Boolean.TRUE;
            jSONObject.putOpt("is_ad", bool);
            if (str == null) {
                str = "";
            }
            jSONObject.putOpt("coupon_token", str);
            jSONObject.putOpt("is_optimize", bool);
            jSONObject.putOpt("from_click_event", bool);
            jSONObject.putOpt("room_id", str2);
            iAppLogDepend.onEventV3Json("qcpx_coupon_request", jSONObject);
        }
    }

    public static void LJII(Aweme aweme, final boolean z, final boolean z2) {
        AwemeRawAd awemeRawAdLIZIZ;
        QCPXApplyData qCPXApplyDataLIZLLL;
        String requestUrl;
        String requestParams;
        Observable<C18EP> observableObserveOn;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (qCPXApplyDataLIZLLL = AwemeRawAdDataSyncExtKt.LIZLLL(awemeRawAdLIZIZ)) == null || (requestUrl = qCPXApplyDataLIZLLL.getRequestUrl()) == null || (requestParams = qCPXApplyDataLIZLLL.getRequestParams()) == null) {
            return;
        }
        Api api = LIZ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.get("application/json"), requestParams);
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        Observable<C18EP> observableSubscribeOn = api.executePost(requestUrl, requestBodyCreate).subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C18EP, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.coupon.CouponFetcher$requestQCPXApplyData$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C18EP c18ep) throws JSONException {
                    String strLIZ;
                    C18EP c18ep2 = c18ep;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestCoupon callback ");
                    sb.append(c18ep2.LIZ());
                    AdALogHelper.LJIIIIZZ("CommerceCouponFetcher", StringBuilderCache.release(sb));
                    if (z && c18ep2.LIZ() == 0) {
                        C18ES c18esLIZIZ = c18ep2.LIZIZ();
                        String strLIZ2 = null;
                        if (c18esLIZIZ != null) {
                            strLIZ = c18esLIZIZ.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        if (!TextUtils.isEmpty(strLIZ)) {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            C18ES c18esLIZIZ2 = c18ep2.LIZIZ();
                            if (c18esLIZIZ2 != null) {
                                strLIZ2 = c18esLIZIZ2.LIZ();
                            }
                            DmtToast.makeNeutralToast(applicationContext, strLIZ2).show();
                            if (z2) {
                                CouponFetcher.LIZLLL("", "");
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 24), new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(39), 24));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object, java.lang.String] */
    public static void LJFF(final Context context, Object obj, final Function2 function2) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        try {
            JSONObject jSONObject = new JSONObject(String.valueOf(obj));
            ?? OptString = jSONObject.optString("ad_coupon_toast_success");
            Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
            objectRef.element = OptString;
            ?? OptString2 = jSONObject.optString("ad_coupon_toast_fail");
            Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
            objectRef2.element = OptString2;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cou.cou8", "requestBrandCoupon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!AccountProxyService.userService().isLogin()) {
            LIZ(context, (String) objectRef2.element, "other", function2);
        } else if (context != null) {
            BrandApi brandApi = LIZIZ;
            RequestBody requestBodyCreate = RequestBody.create(MediaType.get("application/json"), obj.toString());
            Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
            brandApi.applyCoupon(requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C383801Uj, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.coupon.CouponFetcher$requestBrandCoupon$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C383801Uj c383801Uj) {
                    boolean z;
                    C383801Uj c383801Uj2 = c383801Uj;
                    if (c383801Uj2 != null && c383801Uj2.LIZ() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        CouponFetcher.Api api = CouponFetcher.LIZ;
                        String str = objectRef.element;
                        String str2 = objectRef2.element;
                        Context context2 = context;
                        Function2<Boolean, String, Unit> function22 = function2;
                        try {
                            Map<String, Map<String, Object>> mapLIZIZ = c383801Uj2.LIZIZ();
                            if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
                                Iterator<T> it = mapLIZIZ.keySet().iterator();
                                if (it.hasNext()) {
                                    Map<String, Object> map = mapLIZIZ.get((String) it.next());
                                    if (map == null) {
                                        CouponFetcher.LIZ(context2, str2, "other", function22);
                                    } else {
                                        Object obj2 = map.get("status");
                                        if (!Intrinsics.areEqual(obj2, (Object) 2) && !Intrinsics.areEqual(obj2, Double.valueOf(2.0d))) {
                                            CouponFetcher.LIZ(context2, str2, String.valueOf(map.get("reject_point_list")), function22);
                                        } else {
                                            if (StringExtKt.isNotNullOrEmpty(str)) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, str, 0));
                                            } else {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, "已领取卡券", 0));
                                            }
                                            if (function22 != null) {
                                                function22.invoke(Boolean.TRUE, null);
                                            }
                                        }
                                    }
                                }
                            } else {
                                CouponFetcher.LIZ(context2, str2, "other", function22);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.cou8", "happ1res", "java/lang/Exception", ProfileManager.VERSION);
                            CouponFetcher.LIZ(context2, str2, "other", function22);
                        }
                    } else {
                        CouponFetcher.Api api2 = CouponFetcher.LIZ;
                        CouponFetcher.LIZ(context, objectRef2.element, "other", function2);
                    }
                    return Unit.INSTANCE;
                }
            }, 24), new AConsumerS131S0100000_44((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.coupon.CouponFetcher$requestBrandCoupon$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    CouponFetcher.Api api = CouponFetcher.LIZ;
                    CouponFetcher.LIZ(context, objectRef2.element, "other", function2);
                    return Unit.INSTANCE;
                }
            }, 24));
        }
    }

    public static void LIZ(Context context, String str, String str2, Function2 function2) {
        if (StringExtKt.isNotNullOrEmpty(str)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "卡券领取失败", 0));
        }
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, str2);
        }
    }

    public static void LJI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCoupon token:");
        sb.append(str);
        sb.append(" productId:");
        sb.append(str5);
        AdALogHelper.LJIIIIZZ("CommerceCouponFetcher", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("label", "click");
        jsonObject.addProperty("tag", str7);
        jsonObject.addProperty("refer", str8);
        Api api = LIZ;
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        api.queryLotteryResult(str, str2, str3, str4, str5, str6, string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(bool, 57), 24), new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(38), 24));
    }
}
