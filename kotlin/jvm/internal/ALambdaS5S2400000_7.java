package kotlin.jvm.internal;

import X.C0DA5;
import X.C0DDH;
import X.C0DDI;
import X.C0DE8;
import X.C20588815ad;
import X.C20589415aj;
import X.C20590215ar;
import X.C347930Ddk;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonHandleSchemaUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS5S2400000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2400000_7 aLambdaS5S2400000_7, Object obj) {
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        PublishUtil.LJFF((Context) aLambdaS5S2400000_7.l2, new C20589415aj(((C20590215ar) obj).LIZ, (C20588815ad) aLambdaS5S2400000_7.l4, aLambdaS5S2400000_7.s1, aLambdaS5S2400000_7.s0, aLambdaS5S2400000_7.l5, (Function2) aLambdaS5S2400000_7.l3), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2400000_7 aLambdaS5S2400000_7, Object obj) {
        String str;
        String str2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((C0DDH) aLambdaS5S2400000_7.l5).getContext();
        C0DDH c0ddh = (C0DDH) aLambdaS5S2400000_7.l5;
        String str3 = aLambdaS5S2400000_7.s0;
        View view = (View) aLambdaS5S2400000_7.l4;
        c0ddh.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = c0ddh.a;
        feedProductEventTracker.getClass();
        String strLJFF = FeedProductEventTracker.LJFF(c0de8, "c12364.d714373");
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        C0DE8 c0de82 = c0ddh.a;
        String str4 = null;
        if (c0de82 != null) {
            str = c0de82.LJIJJ;
        } else {
            str = null;
        }
        bcmParams.put("video_guide_search", ECHybridGsonUtilKt.toJSONString(FeedProductEventTracker.LJI(c0de82, str)));
        String strLIZ = C0DA5.LIZ(str3, btmSDK.createJumpSourceBtmToken(strLJFF, pageFinderVia, bcmParams));
        if (strLIZ != null) {
            try {
                if (strLIZ.length() != 0 && (str2 = c0ddh.b) != null && str2.length() != 0) {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                    builderBuildUpon.appendQueryParameter("search_image_url", c0ddh.b);
                    strLIZ = builderBuildUpon.toString();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.sea261.sea262", "fil1sc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        eCRouterService.openSchema(context, strLIZ);
        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
        C0DE8 c0de83 = (C0DE8) aLambdaS5S2400000_7.l2;
        String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
        String type = LocationType.INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK.getType();
        String str5 = aLambdaS5S2400000_7.s1;
        C0DE8 c0de84 = (C0DE8) aLambdaS5S2400000_7.l2;
        if (c0de84 != null) {
            str4 = c0de84.LJIJJ;
        }
        feedProductEventTracker2.getClass();
        FeedProductEventTracker.LJJ("inflow_low_price_entrance_click", c0de83, jSONString, type, "c12364.d714373", str5, str4);
        C0DDI c0ddi = (C0DDI) aLambdaS5S2400000_7.l3;
        if (c0ddi != null) {
            c0ddi.onClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S2400000_7 aLambdaS5S2400000_7, Object obj) throws JSONException {
        JSONObject couponLogData;
        int iIntValue;
        Uri it = (Uri) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = StringExtensionsKt.toJSONObject(SchemaUtilsKt.getQueryParameterSafely(it, "mega_object"));
        ISkuLiveService iSkuLiveService = ((C347930Ddk) aLambdaS5S2400000_7.l5).LIZIZ;
        if (iSkuLiveService == null || (couponLogData = iSkuLiveService.getLogDataForCouponPanelFromSku()) == null) {
            couponLogData = ((C347930Ddk) aLambdaS5S2400000_7.l5).LIZ.getCouponLogData();
        }
        if (BuyNowPerformanceOpt.LIZJ()) {
            if (couponLogData == null) {
                couponLogData = ECHybridGsonUtilKt.toJSONObject((Map) aLambdaS5S2400000_7.l4);
                if (couponLogData != null) {
                }
            }
            jSONObject.put("log_data", couponLogData);
        } else if (couponLogData != null) {
            jSONObject.put("log_data", couponLogData);
        }
        Lazy lazy = SkuBuyNowPanelHeightHelper.LIZ;
        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
        String str = aLambdaS5S2400000_7.s0;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        String strLIZ = SkuCommonHandleSchemaUtils.LIZ(eCUrlUtil.replaceOrAppend(str, "mega_object", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), aLambdaS5S2400000_7.s1, null, ((C347930Ddk) aLambdaS5S2400000_7.l5).LJIIJJI(), "SkuOuterPanelAction", (PageFinder) aLambdaS5S2400000_7.l2);
        Integer heightPercent = ((C347930Ddk) aLambdaS5S2400000_7.l5).LIZ.getHeightPercent();
        if (heightPercent != null) {
            iIntValue = heightPercent.intValue();
        } else {
            iIntValue = 73;
        }
        ECLiveHybridUtil.LIZLLL((Context) aLambdaS5S2400000_7.l3, SkuBuyNowPanelHeightHelper.LIZLLL(Integer.valueOf(iIntValue), strLIZ), null, true, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2400000_7(C0DDH c0ddh, String str, View view, C0DE8 c0de8, String str2, C0DDI c0ddi, int i) {
        super(1);
        this.$t = i;
        this.l5 = c0ddh;
        this.s0 = str;
        this.l4 = view;
        this.l2 = c0de8;
        this.s1 = str2;
        this.l3 = c0ddi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2400000_7(Context context, Context context2, C20588815ad c20588815ad, String str, String str2, Object obj, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = context;
        this.l4 = context2;
        this.s1 = c20588815ad;
        this.s0 = str;
        this.l5 = str2;
        this.l3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2400000_7(C347930Ddk c347930Ddk, C347930Ddk c347930Ddk2, Map<String, ? extends Object> map, String str, String str2, PageFinder pageFinder, Context context) {
        super(1);
        this.$t = context;
        this.l5 = c347930Ddk;
        this.l4 = c347930Ddk2;
        this.s0 = map;
        this.s1 = str;
        this.l2 = str2;
        this.l3 = pageFinder;
    }
}
