package com.bytedance.android.shopping.feed.fullproductinflow.event;

import X.C0D4L;
import X.C0D9W;
import X.C0DA4;
import X.C0DAJ;
import X.C0DBP;
import X.C0DCA;
import X.C0DE8;
import X.C0DEI;
import X.C0DGH;
import X.C0DHW;
import X.C0DI5;
import X.C0DI6;
import X.C330200CqF;
import X.C338690D9k;
import X.C338990DAo;
import X.C339020DAr;
import X.C339470DCk;
import X.C339620DCz;
import X.C340730DHg;
import X.C340800DHn;
import X.C341000DIh;
import X.C341060DIn;
import X.InterfaceC330220CqH;
import Y.ACallableS0S1500000_7;
import Y.ACallableS0S2400000_7;
import Y.ACallableS0S4910000_7;
import Y.ACallableS0S7300000_7;
import Y.ACallableS0S8300000_7;
import Y.ACallableS3S2500000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabelKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ClickProductPosition;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.utils.CommerceButtonUtil;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InflowFullProductTracker {
    public static final InflowFullProductTracker LIZ = new InflowFullProductTracker();
    public static final ConcurrentHashMap<LifecycleOwner, C0DEI> LIZIZ = new ConcurrentHashMap<>();
    public static final C0DGH LIZJ = new LifecycleEventObserver() { // from class: X.0DGH
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner owner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            owner.getLifecycle().removeObserver(this);
            InflowFullProductTracker.LIZIZ.remove(owner);
        }
    };
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(375));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(374));

    public static ConcurrentHashMap LIZLLL() {
        return (ConcurrentHashMap) LJ.getValue();
    }

    public static ConcurrentHashMap LJ() {
        return (ConcurrentHashMap) LIZLLL.getValue();
    }

    public static boolean LJI(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        GroupInfo groupInfoActivity;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (groupInfoActivity = activities.getGroupInfoActivity()) != null) {
            return groupInfoActivity.isInGroup();
        }
        return false;
    }

    public static Map LIZ(C0DE8 c0de8) {
        PromotionProductStruct promotionInfo;
        AnchorV3Param anchorV3ParamLIZ;
        String productId;
        Integer promotionSource;
        String promotionId;
        String eComEntranceForm;
        String str;
        String str2;
        Promotion promotionLJFF = c0de8.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            ProductCardViewModel productCardViewModel = c0de8.LJIJI;
            if (productCardViewModel != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                String str3 = "";
                if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
                    productId = "";
                }
                linkedHashMap.put("product_id", productId);
                PromotionProductBaseStruct baseInfo2 = promotionInfo.getBaseInfo();
                if (baseInfo2 != null) {
                    promotionSource = baseInfo2.getPromotionSource();
                } else {
                    promotionSource = null;
                }
                linkedHashMap.put("commodity_type", String.valueOf(promotionSource));
                PromotionProductBaseStruct baseInfo3 = promotionInfo.getBaseInfo();
                if (baseInfo3 == null || (promotionId = baseInfo3.getPromotionId()) == null) {
                    promotionId = "";
                }
                linkedHashMap.put("commodity_id", promotionId);
                if (c0de8.LJIJJLI) {
                    eComEntranceForm = "guess_you_like";
                } else {
                    ECLogExtraData logExtraData = anchorV3ParamLIZ.getLogExtraData();
                    if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                        eComEntranceForm = "";
                    }
                }
                linkedHashMap.put("ecom_entrance_form", eComEntranceForm);
                if (c0de8.LJIJJLI) {
                    str = "product_card";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                linkedHashMap.put("ecom_group_type", str);
                linkedHashMap.put("page_name", "product_flow_page");
                linkedHashMap.put("source_page", anchorV3ParamLIZ.getRequestParam().getSourcePage());
                linkedHashMap.put("button_status", CommerceButtonUtil.LIZ(promotionInfo).getType());
                if (!c0de8.LJIJJLI) {
                    str2 = "";
                } else {
                    str2 = "guess_you_like_product";
                }
                linkedHashMap.put("module_label", str2);
                linkedHashMap.put("display_rank", String.valueOf(c0de8.LJIL));
                String videoId = anchorV3ParamLIZ.getVideoId();
                if (videoId != null) {
                    str3 = videoId;
                }
                linkedHashMap.put("item_id", str3);
                return linkedHashMap;
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static String LIZJ(C0DE8 c0de8, String btmPoint) {
        int i;
        Intrinsics.checkNotNullParameter(btmPoint, "btmPoint");
        if (c0de8 != null) {
            i = c0de8.LJIL;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(btmPoint);
        sb.append("_i");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(C339620DCz c339620DCz, Map map) {
        JSONObject jSONObjectOrNull;
        AnchorV3Param anchorV3ParamLIZ;
        String str;
        String str2;
        JSONObject jSONObject;
        String videoId;
        String str3;
        if (map != null && (str3 = (String) map.get("entrance_info")) != null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str3);
        } else {
            jSONObjectOrNull = null;
        }
        C0DE8 c0de8LIZIZ = c339620DCz.LIZIZ();
        ProductCardViewModel productCardViewModel = c339620DCz.LJIJI;
        if (productCardViewModel != null) {
            anchorV3ParamLIZ = productCardViewModel.LIZ();
        } else {
            anchorV3ParamLIZ = null;
        }
        if (jSONObjectOrNull != null) {
            try {
                jSONObjectOrNull.put("display_rank", String.valueOf(c0de8LIZIZ.LJIL));
                if (c0de8LIZIZ.LJIJJLI) {
                    str = "product_card";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                jSONObjectOrNull.put("ecom_group_type", str);
                boolean z = c0de8LIZIZ.LJIJJLI;
                String str4 = "";
                if (!z) {
                    str2 = "";
                } else {
                    str2 = "guess_you_like_product";
                }
                jSONObjectOrNull.put("module_label", str2);
                if (anchorV3ParamLIZ != null && (videoId = anchorV3ParamLIZ.getVideoId()) != null) {
                    str4 = videoId;
                }
                jSONObjectOrNull.put("item_id", str4);
                jSONObject = jSONObjectOrNull;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ev.inf24", "coventip", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            jSONObject = null;
        }
        Result.m1866constructorimpl(jSONObject);
        if (jSONObjectOrNull == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
    }

    public static Map LJFF(C0DE8 c0de8, String str) {
        AnchorV3Param anchorV3ParamLIZ;
        String videoId;
        String creativeId;
        String adType;
        String authorId;
        ProductCardViewModel productCardViewModel;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = null;
        if (c0de8 != null && (productCardViewModel = c0de8.LJIJI) != null) {
            anchorV3ParamLIZ = productCardViewModel.LIZ();
        } else {
            anchorV3ParamLIZ = null;
        }
        String str3 = "";
        if (anchorV3ParamLIZ == null || (videoId = anchorV3ParamLIZ.getVideoId()) == null) {
            videoId = "";
        }
        linkedHashMap.put("group_id", videoId);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("request_id", str);
        if (anchorV3ParamLIZ != null && (authorId = anchorV3ParamLIZ.getAuthorId()) != null) {
            str3 = authorId;
        }
        linkedHashMap.put("author_id", str3);
        if (anchorV3ParamLIZ != null) {
            ECAdLogExtra adLogExtra = anchorV3ParamLIZ.getAdLogExtra();
            if (adLogExtra != null) {
                creativeId = adLogExtra.getCreativeId();
            } else {
                creativeId = null;
            }
            if (creativeId != null && creativeId.length() != 0) {
                linkedHashMap.put("cid", creativeId);
            }
            if (anchorV3ParamLIZ != null && (adType = anchorV3ParamLIZ.getAdType()) != null && adType.length() != 0) {
                str2 = adType;
            }
        }
        if (str2 != null) {
            linkedHashMap.put("ad_type", str2);
            return linkedHashMap;
        }
        linkedHashMap.put("ad_type", "0");
        return linkedHashMap;
    }

    public static void LJII(InflowFullProductTracker inflowFullProductTracker, Context context, C339620DCz c339620DCz, String str) {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        AnchorV3Param anchorV3ParamLIZ;
        Promotion promotionLJFF;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo;
        String enterFrom;
        String enterFrom2;
        String enterFrom3;
        String productId;
        C0DBP c0dbpLIZLLL;
        String str2 = str;
        inflowFullProductTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionLJFF2 = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null) {
            if (!C0DCA.LJIJJ()) {
                Single.fromCallable(new ACallableS3S2500000_7(c339620DCz, anchorV3ParamLIZ, c0de8LIZIZ, str2, promotionLJFF, promotionInfo, null, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                return;
            }
            Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
            if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                ECLogExtraData logExtraData = anchorV3ParamLIZ.getLogExtraData();
                String str3 = "";
                if (logExtraData == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                String strLIZJ = c0de8LIZIZ.LIZJ();
                String strValueOf = String.valueOf(c0de8LIZIZ.LJIL);
                if (str2 == null) {
                    str2 = "";
                }
                String recommendInfo = promotionLJFF.getRecommendInfo();
                if (recommendInfo == null && ((c0dbpLIZLLL = c0de8LIZIZ.LIZLLL()) == null || (recommendInfo = c0dbpLIZLLL.LIZ()) == null)) {
                    recommendInfo = "";
                }
                String str4 = c0de8LIZIZ.LJIJJ;
                ECLogExtraData logExtraData2 = anchorV3ParamLIZ.getLogExtraData();
                if (logExtraData2 != null) {
                    enterFrom2 = logExtraData2.getEnterFrom();
                } else {
                    enterFrom2 = null;
                }
                ECLogExtraData logExtraData3 = anchorV3ParamLIZ.getLogExtraData();
                if (logExtraData3 != null) {
                    enterFrom3 = logExtraData3.getEnterFrom();
                } else {
                    enterFrom3 = null;
                }
                if (c0de8LIZIZ.LJIJJLI) {
                    str3 = "guess_you_like_product";
                }
                String videoId = anchorV3ParamLIZ.getVideoId();
                PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                if (baseInfo != null) {
                    productId = baseInfo.getProductId();
                } else {
                    productId = null;
                }
                C341060DIn c341060DIn = new C341060DIn(enterFrom, strLIZJ, strValueOf, str2, recommendInfo, str4, enterFrom2, str3, enterFrom3, videoId, productId, null, null, null, null, null, null, null, null, null, null, null, null, 16740416);
                c341060DIn.appendParam("entrance_info", LIZIZ(c339620DCz, LIZLLL()));
                c341060DIn.appendParam(LIZ(c339620DCz.LIZIZ()));
                EventPostUtils.LIZ(c341060DIn, LIZIZ.get(activityFindActivity), false, null);
                return;
            }
            Single.fromCallable(new ACallableS3S2500000_7(c339620DCz, anchorV3ParamLIZ, c0de8LIZIZ, str2, promotionLJFF, promotionInfo, null, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(InflowFullProductTracker inflowFullProductTracker, Context context, C339620DCz c339620DCz, String eventName) {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        AnchorV3Param anchorV3ParamLIZ;
        String strOptString;
        String productId;
        JSONObject jSONObjectOrNull;
        C0DA4 c0da4;
        String strOptString2;
        String productId2;
        JSONObject jSONObjectOrNull2;
        inflowFullProductTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null) {
            if (!C0DCA.LJIJJ()) {
                Single.fromCallable(new ACallableS0S2400000_7(c339620DCz, eventName, anchorV3ParamLIZ, c0de8LIZIZ, promotionInfo, null, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                return;
            }
            Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
            if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                String str = "guess_you_like_product";
                if (Intrinsics.areEqual(eventName, "show_comment_button")) {
                    C339020DAr c339020DAr = new C339020DAr();
                    String entranceInfo = anchorV3ParamLIZ.getEntranceInfo();
                    if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                        strOptString2 = jSONObjectOrNull2.optString("carrier_source");
                    } else {
                        strOptString2 = null;
                    }
                    c339020DAr.a = strOptString2;
                    c339020DAr.d = anchorV3ParamLIZ.getRequestParam().getItemId();
                    c339020DAr.b = "product_flow_page";
                    if (!c0de8LIZIZ.LJIJJLI) {
                        str = null;
                    }
                    c339020DAr.e = str;
                    PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                    if (baseInfo != null) {
                        productId2 = baseInfo.getProductId();
                    } else {
                        productId2 = null;
                    }
                    c339020DAr.c = productId2;
                    c339020DAr.f = "product_comment";
                    c339020DAr.g = c0de8LIZIZ.LJJIIJZLJL;
                    c0da4 = c339020DAr;
                } else {
                    C0DA4 c0da42 = new C0DA4();
                    c0da42.a = c0de8LIZIZ.LJIJJ;
                    String entranceInfo2 = anchorV3ParamLIZ.getEntranceInfo();
                    if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                        strOptString = jSONObjectOrNull.optString("carrier_source");
                    } else {
                        strOptString = null;
                    }
                    c0da42.b = strOptString;
                    c0da42.e = anchorV3ParamLIZ.getRequestParam().getItemId();
                    c0da42.c = "product_flow_page";
                    if (!c0de8LIZIZ.LJIJJLI) {
                        str = null;
                    }
                    c0da42.f = str;
                    PromotionProductBaseStruct baseInfo2 = promotionInfo.getBaseInfo();
                    if (baseInfo2 != null) {
                        productId = baseInfo2.getProductId();
                    } else {
                        productId = null;
                    }
                    c0da42.d = productId;
                    c0da42.g = c0de8LIZIZ.LJJIIJZLJL;
                    c0da4 = c0da42;
                }
                c0da4.appendParam("entrance_info", LIZIZ(c339620DCz, LIZLLL()));
                c0da4.appendParam(LIZ(c339620DCz.LIZIZ()));
                EventPostUtils.LIZ(c0da4, LIZIZ.get(activityFindActivity), false, null);
                return;
            }
            Single.fromCallable(new ACallableS0S2400000_7(c339620DCz, eventName, anchorV3ParamLIZ, c0de8LIZIZ, promotionInfo, null, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
        }
    }

    public static void LJIILIIL(Context context, boolean z, String str, C339620DCz c339620DCz, String eventName) {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        AnchorV3Param anchorV3ParamLIZ;
        String strOptString;
        String str2;
        String str3;
        String str4;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (c339620DCz == null || (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) == null || (promotionLJFF = c0de8LIZIZ.LJFF()) == null || (promotionInfo = promotionLJFF.getPromotionInfo()) == null || (anchorV3ParamLIZ = productCardViewModel.LIZ()) == null) {
            return;
        }
        if (!C0DCA.LJIJJ()) {
            Single.fromCallable(new ACallableS0S1500000_7(promotionInfo, anchorV3ParamLIZ, c339620DCz, productCardViewModel, c0de8LIZIZ, eventName, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
            return;
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        String productId = null;
        if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
            C340800DHn c340800DHn = new C340800DHn(eventName);
            c340800DHn.a = c0de8LIZIZ.LJIJJ;
            String entranceInfo = anchorV3ParamLIZ.getEntranceInfo();
            if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                strOptString = jSONObjectOrNull.optString("carrier_source");
            } else {
                strOptString = null;
            }
            c340800DHn.f = strOptString;
            c340800DHn.d = anchorV3ParamLIZ.getRequestParam().getItemId();
            c340800DHn.b = "product_flow_page";
            if (c0de8LIZIZ.LJIJJLI) {
                str2 = "guess_you_like_product";
            } else {
                str2 = null;
            }
            c340800DHn.e = str2;
            Promotion promotionLJFF2 = c0de8LIZIZ.LJFF();
            if (promotionLJFF2 != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            }
            c340800DHn.c = productId;
            if (c0de8LIZIZ.LJIJJLI) {
                str3 = "product_card";
            } else {
                str3 = UGCMonitor.TYPE_VIDEO;
            }
            c340800DHn.g = str3;
            c340800DHn.h = c0de8LIZIZ.LJJIIJZLJL;
            c340800DHn.i = String.valueOf(C0DAJ.LJFF(promotionInfo.getProductPrice()));
            c340800DHn.j = String.valueOf(C0DAJ.LJIIJ(promotionInfo.getProductPrice()));
            c340800DHn.k = String.valueOf(C0DAJ.LJIIIZ(promotionInfo.getProductPrice()));
            c340800DHn.l = String.valueOf(C0DAJ.LJI(promotionInfo.getProductPrice()));
            JSONObject jSONObject = new JSONObject();
            String strRelease = "";
            if (Intrinsics.areEqual(eventName, "click_wish_button")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                if (c0de8LIZIZ.LJIJJLI) {
                    str4 = "c3865.d90626";
                } else {
                    str4 = "c4701.d43041";
                }
                sb.append(str4);
                strRelease = StringBuilderCache.release(sb);
            }
            Fragment fragment = productCardViewModel.LJIIJ;
            if (fragment != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strRelease, pageFinderVia).entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            c340800DHn.appendParam(StringExtensionsKt.toMap(jSONObject));
            c340800DHn.appendParam("entrance_info", LIZIZ(c339620DCz, LIZLLL()));
            c340800DHn.appendParam(LIZ(c339620DCz.LIZIZ()));
            EventPostUtils.LIZ(c340800DHn, LIZIZ.get(activityFindActivity), z, str);
            return;
        }
        Single.fromCallable(new ACallableS0S1500000_7(promotionInfo, anchorV3ParamLIZ, c339620DCz, productCardViewModel, c0de8LIZIZ, eventName, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker r23, android.content.Context r24, java.lang.String r25, X.C339620DCz r26, com.bytedance.android.btm.api.model.BtmModel r27) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker.LJIIL(com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker, android.content.Context, java.lang.String, X.0DCz, com.bytedance.android.btm.api.model.BtmModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b3 A[PHI: r7
      0x01b3: PHI (r7v2 java.lang.String) = (r7v10 java.lang.String), (r7v11 java.lang.String) binds: [B:27:0x00a9, B:25:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b8 A[PHI: r6 r7
      0x01b8: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v7 java.lang.String) binds: [B:58:0x01b4, B:30:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x01b8: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v9 java.lang.String) binds: [B:58:0x01b4, B:30:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bd A[PHI: r5 r6 r7
      0x01bd: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v6 java.lang.String) binds: [B:61:0x01b9, B:33:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:61:0x01b9, B:33:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v8 java.lang.String) binds: [B:61:0x01b9, B:33:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c2 A[PHI: r4 r5 r6 r7
      0x01c2: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v8 java.lang.String) binds: [B:64:0x01be, B:36:0x00c7] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:64:0x01be, B:36:0x00c7] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:64:0x01be, B:36:0x00c7] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r7v5 java.lang.String) = (r7v4 java.lang.String), (r7v7 java.lang.String) binds: [B:64:0x01be, B:36:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker r19, android.content.Context r20, X.C339620DCz r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker.LJIIJ(com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker, android.content.Context, X.0DCz, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LJIIJJI(InflowFullProductTracker inflowFullProductTracker, Context context, C339620DCz c339620DCz, String type, String str, String btmPoint, Map map, String str2, int i) {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        AnchorV3Param anchorV3ParamLIZ;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        String productId;
        String str3;
        String enterFrom;
        String priceTrackingInfo;
        Unit unit;
        Fragment fragment;
        String str4 = str2;
        if ((i & 256) != 0) {
            str4 = null;
        }
        inflowFullProductTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(btmPoint, "btmPoint");
        if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                ProductCardViewModel productCardViewModel2 = c0de8LIZIZ.LJIJI;
                if (productCardViewModel2 != null && (fragment = productCardViewModel2.LJIIJ) != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via(fragment);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    for (Map.Entry<String, Object> entry : btmSDK.createReportParams(btmPoint, pageFinderVia).entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ev.inf24", "rinf6pri1feepan", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            if (c0de8LIZIZ.LJIJJLI) {
                str3 = "guess_you_like_product";
            } else {
                str3 = "";
            }
            ECLogExtraData logExtraData = anchorV3ParamLIZ.getLogExtraData();
            if (logExtraData != null) {
                enterFrom = logExtraData.getEnterFrom();
            } else {
                enterFrom = null;
            }
            String videoId = anchorV3ParamLIZ.getVideoId();
            String authorId = anchorV3ParamLIZ.getAuthorId();
            PromotionProductPriceStruct productPrice = promotionInfo.getProductPrice();
            if (productPrice != null) {
                priceTrackingInfo = productPrice.getPriceTrackingInfo();
            } else {
                priceTrackingInfo = null;
            }
            if (Intrinsics.areEqual(type, "inflow_price_feedback_panel_show")) {
                if (!C0DCA.LJIJJ()) {
                    Single.fromCallable(new ACallableS0S7300000_7(c339620DCz, productId, videoId, authorId, str3, enterFrom, map, priceTrackingInfo, str, jSONObject, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    return;
                }
                Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
                if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                    C341000DIh c341000DIh = new C341000DIh();
                    c341000DIh.a = productId;
                    c341000DIh.b = videoId;
                    c341000DIh.c = authorId;
                    c341000DIh.d = str3;
                    c341000DIh.e = enterFrom;
                    c341000DIh.f = map;
                    c341000DIh.g = priceTrackingInfo;
                    c341000DIh.h = str;
                    c341000DIh.i = StringExtensionsKt.toMap(jSONObject);
                    c341000DIh.appendParam("entrance_info", LIZIZ(c339620DCz, LIZLLL()));
                    c341000DIh.appendParam(LIZ(c339620DCz.LIZIZ()));
                    EventPostUtils.LIZ(c341000DIh, LIZIZ.get(activityFindActivity), false, null);
                    return;
                }
                Single.fromCallable(new ACallableS0S7300000_7(c339620DCz, productId, videoId, authorId, str3, enterFrom, map, priceTrackingInfo, str, jSONObject, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                return;
            }
            if (Intrinsics.areEqual(type, "inflow_price_feedback_panel_click")) {
                if (!C0DCA.LJIJJ()) {
                    Single.fromCallable(new ACallableS0S8300000_7(c339620DCz, productId, videoId, authorId, str3, enterFrom, map, priceTrackingInfo, str, jSONObject, str4, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    return;
                }
                Activity activityFindActivity2 = ECUIExtensionsKt.findActivity(context);
                if ((activityFindActivity2 instanceof LifecycleOwner) && activityFindActivity2 != null) {
                    C0DI5 c0di5 = new C0DI5();
                    c0di5.a = productId;
                    c0di5.b = videoId;
                    c0di5.c = authorId;
                    c0di5.d = str3;
                    c0di5.e = enterFrom;
                    c0di5.f = map;
                    c0di5.g = priceTrackingInfo;
                    c0di5.h = str;
                    c0di5.i = StringExtensionsKt.toMap(jSONObject);
                    c0di5.j = str4;
                    c0di5.appendParam("entrance_info", LIZIZ(c339620DCz, LIZLLL()));
                    c0di5.appendParam(LIZ(c339620DCz.LIZIZ()));
                    EventPostUtils.LIZ(c0di5, LIZIZ.get(activityFindActivity2), false, null);
                    return;
                }
                Single.fromCallable(new ACallableS0S8300000_7(c339620DCz, productId, videoId, authorId, str3, enterFrom, map, priceTrackingInfo, str, jSONObject, str4, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
            }
        }
    }

    public static void LJIIIIZZ(InflowFullProductTracker inflowFullProductTracker, Context context, C339620DCz c339620DCz, String str, String str2, String str3, String str4, BtmModel btmModel, int i) {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        AnchorV3Param anchorV3ParamLIZ;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        String priceTrackingInfo;
        String str5;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String str6;
        String creativeId;
        String str7;
        String shopId;
        String str8;
        Integer fastDispatch;
        Object objCreateFailure;
        String string;
        int i2;
        String strJoinToString$default;
        String inflowRecommendType;
        String entranceInfo;
        String strJoinToString$default2;
        List<String> tagCodeList;
        List<PromotionProductServiceStruct> services;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        JSONObject jSONObjectOrNull;
        String str9;
        String str10;
        String str11;
        String str12;
        PromotionProductLogisticsStruct logistics;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        Integer applyCoupon;
        String logExtra;
        JSONObject jSONObjectOrNull2;
        BtmModel btmModel2 = btmModel;
        String str13 = str4;
        String str14 = str3;
        String str15 = str2;
        String str16 = str;
        String logExtra2 = null;
        if ((i & 16) != 0) {
            str16 = null;
        }
        if ((i & 32) != 0) {
            str15 = null;
        }
        if ((i & 64) != 0) {
            str14 = null;
        }
        if ((i & 128) != 0) {
            str13 = null;
        }
        if ((i & 256) != 0) {
            btmModel2 = null;
        }
        inflowFullProductTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            if (!C0DCA.LJIJJ()) {
                Single.fromCallable(new ACallableS0S4910000_7(c339620DCz, promotionInfo, str15, productCardViewModel, anchorV3ParamLIZ, str14, str16, null, c339620DCz, c0de8LIZIZ, str13, false, btmModel2, null, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                return;
            }
            Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
            if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                C340730DHg c340730DHg = new C340730DHg(null);
                PromotionProductPriceStruct productPrice = promotionInfo.getProductPrice();
                if (productPrice != null) {
                    priceTrackingInfo = productPrice.getPriceTrackingInfo();
                } else {
                    priceTrackingInfo = null;
                }
                c340730DHg.v1 = priceTrackingInfo;
                PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
                if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
                    String strOptString = jSONObjectOrNull2.optString("user_type");
                    if (strOptString != null && StringUtilKt.isNotNullOrEmpty(strOptString)) {
                        c340730DHg.p2 = strOptString;
                    }
                    String strOptString2 = jSONObjectOrNull2.optString("coupon_name");
                    if (strOptString2 != null && StringUtilKt.isNotNullOrEmpty(strOptString2)) {
                        c340730DHg.u2 = strOptString2;
                    }
                    String strOptString3 = jSONObjectOrNull2.optString("new_gift_type");
                    if (strOptString3 != null && StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                        c340730DHg.v2 = strOptString3;
                    }
                }
                c340730DHg.w = str15;
                if (productCardViewModel.LJIILIIL) {
                    str5 = "full_screen";
                } else {
                    str5 = "half_screen";
                }
                c340730DHg.u = str5;
                C0D4L c0d4l = C0D4L.LIZ;
                String sourcePage = anchorV3ParamLIZ.getRequestParam().getSourcePage();
                c0d4l.getClass();
                c340730DHg.n = C0D4L.LIZ(sourcePage);
                c340730DHg.b = anchorV3ParamLIZ.getAuthorId();
                PromotionProductExtraStruct extraInfo2 = promotionInfo.getExtraInfo();
                if (extraInfo2 != null && (applyCoupon = extraInfo2.getApplyCoupon()) != null) {
                    c340730DHg.A = applyCoupon.intValue();
                }
                PromotionProductPrivilegesStruct privilegeInfo = promotionInfo.getPrivilegeInfo();
                if (privilegeInfo != null && (coupons2 = privilegeInfo.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
                    promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
                } else {
                    promotionDiscountLabel = null;
                }
                c340730DHg.y = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
                PromotionProductPrivilegesStruct privilegeInfo2 = promotionInfo.getPrivilegeInfo();
                if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
                    id = promotionDiscountLabel2.getId();
                } else {
                    id = null;
                }
                c340730DHg.x = id;
                String str17 = "0";
                if (anchorV3ParamLIZ.getCurrentPromotion().getProductPrice() == null) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                c340730DHg.B = str6;
                c340730DHg.z = anchorV3ParamLIZ.getWhichAccount();
                c340730DHg.a = anchorV3ParamLIZ.getRequestParam().getItemId();
                ECAdLogExtra adLogExtra = anchorV3ParamLIZ.getAdLogExtra();
                if (adLogExtra != null) {
                    creativeId = adLogExtra.getCreativeId();
                } else {
                    creativeId = null;
                }
                c340730DHg.G = creativeId;
                ECAdLogExtra adLogExtra2 = anchorV3ParamLIZ.getAdLogExtra();
                if (adLogExtra2 != null) {
                    logExtra2 = adLogExtra2.getLogExtra();
                }
                c340730DHg.D = logExtra2;
                PromotionProductExtraStruct extraInfo3 = promotionInfo.getExtraInfo();
                if (extraInfo3 != null && Intrinsics.areEqual(extraInfo3.getNeedCheck(), Boolean.FALSE)) {
                    str7 = "0";
                } else {
                    str7 = ProfileManager.VERSION;
                }
                c340730DHg.E = str7;
                LIZ.getClass();
                if (!LJI(promotionInfo)) {
                    str17 = ProfileManager.VERSION;
                }
                c340730DHg.H = str17;
                c340730DHg.I = C0D9W.LJIIJJI(promotionInfo);
                PromotionProductExtraStruct extraInfo4 = promotionInfo.getExtraInfo();
                if (extraInfo4 != null) {
                    shopId = extraInfo4.getShopId();
                } else {
                    shopId = null;
                }
                c340730DHg.f1487J = shopId;
                if (LJI(promotionInfo)) {
                    str8 = "directbuying";
                } else {
                    str8 = "GROUP_BUYING";
                }
                c340730DHg.L = str8;
                c340730DHg.K = C0D9W.LIZLLL(promotionInfo);
                c340730DHg.N = str14;
                c340730DHg.P = C0D9W.LJIJI(promotionInfo);
                c340730DHg.f1488O = C0D9W.LJIIIIZZ(promotionInfo);
                PromotionProductPrivilegesStruct privilegeInfo3 = promotionInfo.getPrivilegeInfo();
                if (privilegeInfo3 != null && (logistics = privilegeInfo3.getLogistics()) != null) {
                    fastDispatch = logistics.getFastDispatch();
                } else {
                    fastDispatch = null;
                }
                c340730DHg.Q = fastDispatch;
                c340730DHg.T = "product_fullscreen_card";
                c340730DHg.U = str16;
                c340730DHg.M = "product_flow_page";
                try {
                    objCreateFailure = (JsonObject) new Gson().fromJson(anchorV3ParamLIZ.getEntranceInfo(), JsonObject.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ev.inf24", "rclpro5", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JsonObject jsonObject = (JsonObject) objCreateFailure;
                String str18 = UGCMonitor.TYPE_VIDEO;
                String str19 = "";
                if (jsonObject != null) {
                    jsonObject.addProperty("display_rank", str15);
                    if (c0de8LIZIZ.LJIJJLI) {
                        str11 = "product_card";
                    } else {
                        str11 = UGCMonitor.TYPE_VIDEO;
                    }
                    jsonObject.addProperty("ecom_group_type", str11);
                    if (!c0de8LIZIZ.LJIJJLI) {
                        str12 = "";
                    } else {
                        str12 = "guess_you_like_product";
                    }
                    jsonObject.addProperty("module_label", str12);
                    string = jsonObject.toString();
                } else {
                    string = null;
                }
                c340730DHg.o = string;
                if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR()) {
                    Map<String, String> mapLJIILJJIL = c339620DCz.LJIILJJIL();
                    if (mapLJIILJJIL == null || (str9 = mapLJIILJJIL.get("standard_track_param")) == null) {
                        str9 = "";
                    }
                    c340730DHg.H2 = str9;
                    Map<String, String> mapLJIILJJIL2 = c339620DCz.LJIILJJIL();
                    if (mapLJIILJJIL2 == null || (str10 = mapLJIILJJIL2.get("standard_product_marketing_param")) == null) {
                        str10 = "";
                    }
                    c340730DHg.P2 = str10;
                }
                String entranceInfo2 = anchorV3ParamLIZ.getEntranceInfo();
                if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                    c340730DHg.q = jSONObjectOrNull.optString("carrier_source", "");
                    c340730DHg.p = jSONObjectOrNull.optString("source_method", "");
                    c340730DHg.R = jSONObjectOrNull.optString("search_params", "");
                    c340730DHg.s = jSONObjectOrNull.optString("previous_page", "");
                    c340730DHg.b1 = jSONObjectOrNull.optString("product_source_page", "");
                }
                c340730DHg.appendParam(C0DHW.LIZIZ(anchorV3ParamLIZ.getEntranceInfo()));
                PromotionProductPrivilegesStruct privilegeInfo4 = promotionInfo.getPrivilegeInfo();
                if (privilegeInfo4 != null && (activities = privilegeInfo4.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
                    c340730DHg.f = anchorV3ParamLIZ.getRequestParam().getSourcePage();
                    c340730DHg.f1489X = PromotionDepositPresaleActivityKt.getStatus(depositPresaleActivity);
                }
                if (Intrinsics.areEqual(str16, ClickProductPosition.CLICK_AREA_BUTTON.getPosition())) {
                    str19 = "full_screen_card";
                }
                c340730DHg.e = str19;
                PromotionProductExtraStruct extraInfo5 = promotionInfo.getExtraInfo();
                if (extraInfo5 != null && extraInfo5.getProductVideo() != null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                c340730DHg.V = Integer.valueOf(i2);
                c340730DHg.f1489X = C0D9W.LJFF(promotionInfo);
                c340730DHg.L0 = C338690D9k.LIZ(promotionInfo);
                if (c0de8LIZIZ.LJIJJLI) {
                    str18 = "product";
                }
                c340730DHg.p1 = str18;
                c340730DHg.Z = C339470DCk.LIZJ(promotionInfo).getActivityName();
                PromotionProductPrivilegesStruct privilegeInfo5 = promotionInfo.getPrivilegeInfo();
                if (privilegeInfo5 != null && (services = privilegeInfo5.getServices()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(services, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(188), 30, null);
                } else {
                    strJoinToString$default = null;
                }
                c340730DHg.H0 = strJoinToString$default;
                Pair pairLJIILIIL = C0D9W.LJIILIIL(anchorV3ParamLIZ.getCurrentPromotion());
                c340730DHg.V0 = (String) pairLJIILIIL.getFirst();
                c340730DHg.P0 = (String) pairLJIILIIL.getSecond();
                ECLogExtraData logExtraData = anchorV3ParamLIZ.getLogExtraData();
                if (logExtraData != null) {
                    inflowRecommendType = logExtraData.getInflowRecommendType();
                } else {
                    inflowRecommendType = null;
                }
                c340730DHg.L1 = inflowRecommendType;
                if (Intrinsics.areEqual(anchorV3ParamLIZ.getRequestParam().getSourcePage(), "ecom_tag")) {
                    c340730DHg.v = "ecom_tag";
                }
                c340730DHg.T1 = String.valueOf(C0DAJ.LJFF(promotionInfo.getProductPrice()));
                c340730DHg.V1 = String.valueOf(C0DAJ.LJIIJ(promotionInfo.getProductPrice()));
                c340730DHg.b2 = String.valueOf(C0DAJ.LJIIIZ(promotionInfo.getProductPrice()));
                c340730DHg.g2 = String.valueOf(C0DAJ.LJI(promotionInfo.getProductPrice()));
                c340730DHg.x2 = C0DI6.LIZIZ(promotionInfo);
                c340730DHg.y2 = C0DI6.LIZ(promotionInfo);
                c340730DHg.C2 = promotionInfo.getActivityLabel();
                PromotionProductExtraStruct extraInfo6 = promotionInfo.getExtraInfo();
                if (extraInfo6 != null) {
                    entranceInfo = extraInfo6.getEntranceInfo();
                } else {
                    entranceInfo = null;
                }
                C0DHW.LIZ(c340730DHg, entranceInfo);
                if (str13 != null && StringUtilsKt.takeIfNotEmpty(str13) != null) {
                    InterfaceC330220CqH.LIZ.getClass();
                    c340730DHg.appendParam("btm_id", str13, C330200CqF.LIZIZ);
                }
                PromotionProductPrivilegesStruct privilegeInfo6 = promotionInfo.getPrivilegeInfo();
                if (privilegeInfo6 != null && (tagCodeList = privilegeInfo6.getTagCodeList()) != null) {
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(tagCodeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default2 = null;
                }
                c340730DHg.appendParam("tag_code_list", strJoinToString$default2);
                if (btmModel2 != null) {
                    c340730DHg.appendParam(C338990DAo.LIZJ(btmModel2));
                }
                c340730DHg.appendParam("entrance_info", LIZIZ(c339620DCz, LIZLLL()));
                c340730DHg.appendParam(LIZ(c339620DCz.LIZIZ()));
                EventPostUtils.LIZ(c340730DHg, LIZIZ.get(activityFindActivity), false, null);
                return;
            }
            Single.fromCallable(new ACallableS0S4910000_7(c339620DCz, promotionInfo, str15, productCardViewModel, anchorV3ParamLIZ, str14, str16, null, c339620DCz, c0de8LIZIZ, str13, false, btmModel2, null, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
        }
    }
}
