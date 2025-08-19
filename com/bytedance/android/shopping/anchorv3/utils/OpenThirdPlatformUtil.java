package com.bytedance.android.shopping.anchorv3.utils;

import X.C0DCU;
import X.C1333980ki1;
import X.C325090Ci0;
import X.C334460Cx7;
import Y.AActionS573S0100000_7;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.third.TaobaoParam;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.android.ec.sdk.helper.ECMiniAppService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.router.CommerceRouter;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS169S0400000_7;
import kotlin.jvm.internal.ALambdaS40S1300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class OpenThirdPlatformUtil {
    public static final OpenThirdPlatformUtil LIZ = new OpenThirdPlatformUtil();

    public static void LIZ(TrackParam trackParam) {
        ECAdLogExtra adLogExtra;
        long jLongValue;
        Disposable disposableSubscribe = Completable.timer(5000L, TimeUnit.MILLISECONDS, Schedulers.io()).subscribe(new AActionS573S0100000_7(trackParam, 1));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZIZ(disposableSubscribe);
        if (trackParam != null && !trackParam.isLuban() && (adLogExtra = trackParam.getAdLogExtra()) != null) {
            C334460Cx7.LIZ.getClass();
            C0DCU c0dcu = C0DCU.LIZ;
            String creativeId = adLogExtra.getCreativeId();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String logExtra = adLogExtra.getLogExtra();
            String adExtraData = adLogExtra.getAdExtraData();
            HashMap map = new HashMap();
            c0dcu.getClass();
            C0DCU.LJ(jLongValue, "landing_open_url_app", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
        }
    }

    public static void LIZJ(Activity fromAct, ThirdParam thirdParam, AnchorV4VM anchorV4VM) {
        String commodityType;
        String groupId;
        String authorId;
        String h5Url = thirdParam.getH5Url();
        String smallAppUrl = thirdParam.getSmallAppUrl();
        String openUrl = thirdParam.getOpenUrl();
        SourceType.Companion companion = SourceType.Companion;
        if (companion.isTaobaoGood(thirdParam.getPromotionSource()) && !TextUtils.isEmpty(h5Url)) {
            if (ToolUtils.isInstalledApp(fromAct, "com.taobao.taobao")) {
                String commodityId = thirdParam.getCommodityId();
                TaobaoParam taobaoParam = thirdParam.getTaobaoParam();
                String previousPage = null;
                if (taobaoParam != null) {
                    commodityType = taobaoParam.getCommodityType();
                } else {
                    commodityType = null;
                }
                TaobaoParam taobaoParam2 = thirdParam.getTaobaoParam();
                if (taobaoParam2 != null) {
                    groupId = taobaoParam2.getGroupId();
                } else {
                    groupId = null;
                }
                TaobaoParam taobaoParam3 = thirdParam.getTaobaoParam();
                if (taobaoParam3 != null) {
                    authorId = taobaoParam3.getAuthorId();
                } else {
                    authorId = null;
                }
                TaobaoParam taobaoParam4 = thirdParam.getTaobaoParam();
                if (taobaoParam4 != null) {
                    previousPage = taobaoParam4.getPreviousPage();
                }
                Intrinsics.checkNotNullParameter(fromAct, "fromAct");
                if (!TextUtils.isEmpty(h5Url)) {
                    Intrinsics.checkNotNull(h5Url);
                    C1333980ki1.LIZJ(fromAct, h5Url, commodityId, commodityType, groupId, authorId, previousPage, null);
                }
                LIZ(thirdParam.getTrackParam());
                return;
            }
            IECHostRouterManager.DefaultImpls.openWebUrl$default(ECRouterService.INSTANCE, h5Url, fromAct, PluginResourcesKt.string(fromAct, R.string.__res_0x7f118287), false, false, 8, null);
            return;
        }
        if (!TextUtils.isEmpty(smallAppUrl) && ECMiniAppService.INSTANCE.openMiniApp(fromAct, smallAppUrl)) {
            return;
        }
        long promotionSource = thirdParam.getPromotionSource();
        ALambdaS40S1300000_7 aLambdaS40S1300000_7 = new ALambdaS40S1300000_7(h5Url, fromAct, thirdParam, anchorV4VM, 0);
        if (TextUtils.isEmpty(openUrl)) {
            aLambdaS40S1300000_7.invoke(Boolean.FALSE);
        } else if (!companion.isJDGood(promotionSource) && !companion.isKaolaGood(promotionSource)) {
            aLambdaS40S1300000_7.invoke(Boolean.FALSE);
        } else {
            CommerceRouter.LIZ(promotionSource, fromAct, openUrl, aLambdaS40S1300000_7);
        }
    }

    public static void LIZIZ(Activity activity, ThirdParam thirdParam, AnchorV4VM anchorV4VM, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(thirdParam, "thirdParam");
        AuthUtils authUtils = AuthUtils.LIZ;
        long promotionSource = thirdParam.getPromotionSource();
        ALambdaS169S0400000_7 aLambdaS169S0400000_7 = new ALambdaS169S0400000_7(activity, (Activity) thirdParam, (ThirdParam) anchorV4VM, (AnchorV4VM) function1, (Function1<? super Boolean, Unit>) 2);
        authUtils.getClass();
        AuthUtils.LIZ(activity, promotionSource, null, aLambdaS169S0400000_7);
    }
}
