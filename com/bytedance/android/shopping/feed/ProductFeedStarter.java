package com.bytedance.android.shopping.feed;

import X.C0CU7;
import X.C0D8W;
import X.C0D8X;
import X.C0DA2;
import X.C0DBH;
import X.C0DCA;
import X.C0DOI;
import X.C0E5M;
import X.C1886380z4z;
import X.C332270Cta;
import X.C333640Cvn;
import X.C335190CyI;
import X.C335530Cyq;
import X.C335550Cys;
import X.C337620D5h;
import X.C337980D6r;
import X.C338370D8e;
import X.C338440D8l;
import X.C338570D8y;
import X.C680502eO;
import X.InterfaceC338530D8u;
import Y.ACallableS0S6100000_7;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.async.SimpleObserver;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductInstallmentStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.android.shopping.feed.activity.FullProductFlowActivity;
import com.bytedance.android.shopping.feed.activity.ProductFeedActivity;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.VideoProductFeedFragment;
import com.bytedance.android.shopping.feed.model.FullProductFlowConfig;
import com.bytedance.android.shopping.feed.repository.AnchorV3Repository;
import com.bytedance.android.shopping.feed.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.feed.view.ECLoadingDialog;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS18S0310000_7;
import kotlin.jvm.internal.ALambdaS38S0210000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductFeedStarter {
    public final Context LIZ;
    public final ECProductInfo LIZIZ;
    public final ECAwemeItemInfo LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final ECProductDetailPageShowStyle LJII;
    public final ECLogExtraData LJIIIIZZ;
    public final JSONObject LJIIIZ;
    public final ECUIParam LJIIJ;
    public final boolean LJIIJJI;
    public final Boolean LJIIL;
    public final IVideoZoomController LJIILIIL;
    public final IVideoPlayController LJIILJJIL;
    public AnchorV3PromotionRequestParam LJIILL;
    public Activity LJIILLIIL;
    public IEntranceInfo LJIIZILJ;
    public PromotionProductStruct LJIJ;
    public Long LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public InnerFlowPageStyleDTO LJJI;
    public C0DBH LJJIFFI;
    public SearchDataCenter LJJII;
    public AnchorV3Param LJJIII;
    public VideoProductFeedFragment LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public final boolean LJJIJ;
    public final Lazy LJJIJIIJI;
    public PromotionPackResponse LJJIJIIJIL;
    public PromotionProductStruct LJJIJIL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Dialog, com.bytedance.android.shopping.feed.view.ECLoadingDialog] */
    public final void LJII() {
        String string;
        String productId;
        String entranceInfoString;
        String string2;
        Object objCreateFailure;
        PromotionProductStruct promotionProductStructLIZJ;
        PromotionLogPbData logPb;
        String strOptString;
        IEntranceInfo iEntranceInfo;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        String strTakeIfNotEmpty;
        JSONObject jSONObjectOrNull2;
        JSONObject jSONObjectOrNull3;
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = this.LIZ;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ == null) {
            activityLIZ = ECAppInfoService.INSTANCE.getCurrentActivity();
        }
        boolean zAreEqual = Intrinsics.areEqual(this.LIZIZ.isDirectSubmitOrder(), Boolean.TRUE);
        if (!zAreEqual) {
            if (activityLIZ != null) {
                if (this.LJJIJ) {
                    ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(activityLIZ);
                    InflateTransaction inflateTransactionAddTarget = shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d0e20).addTarget(R.layout.__res_0x7f0d34ee).addTarget(R.layout.__res_0x7f0d0dba);
                    inflateTransactionAddTarget.addTarget(R.layout.__res_0x7f0d0d39, 4);
                    inflateTransactionAddTarget.addTarget(R.layout.__res_0x7f0d0df5, 1);
                    inflateTransactionAddTarget.addTarget(R.layout.__res_0x7f0d0d64, 1);
                    inflateTransactionAddTarget.addTarget(R.layout.__res_0x7f0d0d63, 1);
                    inflateTransactionAddTarget.commit();
                    InflateTransaction inflateTransactionAddTarget2 = shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d34ec);
                    inflateTransactionAddTarget2.addTarget(R.layout.__res_0x7f0d0d26, 4);
                    inflateTransactionAddTarget2.addTarget(R.layout.__res_0x7f0d0dd8, 4);
                    inflateTransactionAddTarget2.addTarget(R.layout.__res_0x7f0d0dd9, 4);
                    inflateTransactionAddTarget2.addTarget(R.layout.__res_0x7f0d0dda, 4);
                    inflateTransactionAddTarget2.addTarget(R.layout.__res_0x7f0d0ddd, 4);
                    inflateTransactionAddTarget2.addTarget(R.layout.__res_0x7f0d0df6, 4);
                    inflateTransactionAddTarget2.commit();
                    InflateTransaction inflateTransactionAsyncInflate = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d34ed, 4);
                    inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0de1, 3);
                    inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0d7c, 3);
                    inflateTransactionAsyncInflate.commit();
                    InflateTransaction inflateTransactionAddTarget3 = shoppingAsyncInflater.asyncInflate().addTarget(R.layout.__res_0x7f0d0dd5);
                    inflateTransactionAddTarget3.addTarget(R.layout.__res_0x7f0d0df7, 2);
                    inflateTransactionAddTarget3.addTarget(R.layout.__res_0x7f0d0ddc, 4);
                    inflateTransactionAddTarget3.addTarget(R.layout.__res_0x7f0d0df8, 3);
                    inflateTransactionAddTarget3.addTarget(R.layout.__res_0x7f0d0dd7, 4);
                    inflateTransactionAddTarget3.addTarget(R.layout.__res_0x7f0d0d5d, 2);
                    inflateTransactionAddTarget3.addTarget(R.layout.__res_0x7f0d0d2c, 2);
                    inflateTransactionAddTarget3.commit();
                    InflateTransaction inflateTransactionAsyncInflate2 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0d34, 1);
                    inflateTransactionAsyncInflate2.commit();
                    InflateTransaction inflateTransactionAsyncInflate3 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0e25, 4);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0e23, 4);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0c93, 3);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0d9c, 3);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0d65, 3);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0cea, 3);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0cb0, 3);
                    inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0cad, 3);
                    inflateTransactionAsyncInflate3.commit();
                    InflateTransaction inflateTransactionAsyncInflate4 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0ceb, 4);
                    inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0d6d, 4);
                    inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0d0e, 4);
                    inflateTransactionAsyncInflate4.commit();
                    InflateTransaction inflateTransactionAsyncInflate5 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0de3, 1);
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0d30, 1);
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0d31, 1);
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0d32, 1);
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0d6f, 1);
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0e1a, 1);
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0e1e, "ec_panels_view_one_to_two");
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0e1d, "ec_panels_view_four");
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0e1c, "ec_panel_view_three");
                    inflateTransactionAsyncInflate5.addTarget(R.layout.__res_0x7f0d0c65, 1);
                    inflateTransactionAsyncInflate5.commit();
                    InflateTransaction inflateTransactionAsyncInflate6 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate6.addTarget(R.layout.__res_0x7f0d34f6, 1);
                    inflateTransactionAsyncInflate6.addTarget(R.layout.__res_0x7f0d0ca9, 1);
                    inflateTransactionAsyncInflate6.commit();
                    InflateTransaction inflateTransactionAsyncInflate7 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate7.addTarget(R.layout.__res_0x7f0d0d7d, 1);
                    inflateTransactionAsyncInflate7.addTarget(R.layout.__res_0x7f0d0d28, 3);
                    inflateTransactionAsyncInflate7.commit();
                    InflateTransaction inflateTransactionAsyncInflate8 = shoppingAsyncInflater.asyncInflate();
                    inflateTransactionAsyncInflate8.addTarget(R.layout.__res_0x7f0d0d3c, 1);
                    inflateTransactionAsyncInflate8.commit();
                } else {
                    ShoppingAsyncInflater shoppingAsyncInflater2 = ShoppingAsyncInflater.Companion.get(activityLIZ);
                    shoppingAsyncInflater2.asyncInflate().addTarget(R.layout.__res_0x7f0d0e20).addTarget(R.layout.__res_0x7f0d34ee).addTarget(R.layout.__res_0x7f0d34ec);
                    InflateTransaction inflateTransactionAddTarget4 = shoppingAsyncInflater2.asyncInflate().addTarget(R.layout.__res_0x7f0d0dba);
                    inflateTransactionAddTarget4.addTarget(R.layout.__res_0x7f0d0d26, 4);
                    inflateTransactionAddTarget4.addTarget(R.layout.__res_0x7f0d0e25, 4);
                    inflateTransactionAddTarget4.addTarget(R.layout.__res_0x7f0d0e23, 4);
                    inflateTransactionAddTarget4.commit();
                    InflateTransaction inflateTransactionAsyncInflate9 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate9.addTarget(R.layout.__res_0x7f0d34ed, 3);
                    inflateTransactionAsyncInflate9.addTarget(R.layout.__res_0x7f0d0de1, 3);
                    inflateTransactionAsyncInflate9.addTarget(R.layout.__res_0x7f0d0df9, 3);
                    inflateTransactionAsyncInflate9.addTarget(R.layout.__res_0x7f0d0d7c, 3);
                    inflateTransactionAsyncInflate9.commit();
                    InflateTransaction inflateTransactionAsyncInflate10 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate10.addTarget(R.layout.__res_0x7f0d0c93, 3);
                    inflateTransactionAsyncInflate10.addTarget(R.layout.__res_0x7f0d0d9c, 3);
                    inflateTransactionAsyncInflate10.addTarget(R.layout.__res_0x7f0d0d65, 3);
                    inflateTransactionAsyncInflate10.addTarget(R.layout.__res_0x7f0d0cea, 3);
                    inflateTransactionAsyncInflate10.addTarget(R.layout.__res_0x7f0d0cb0, 3);
                    inflateTransactionAsyncInflate10.addTarget(R.layout.__res_0x7f0d0cad, 3);
                    inflateTransactionAsyncInflate10.commit();
                    InflateTransaction inflateTransactionAsyncInflate11 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0de3, 1);
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0d30, 1);
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0d31, 1);
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0d32, 1);
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0d6f, 1);
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0e1a, 1);
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0e1e, "ec_panels_view_one_to_two");
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0e1d, "ec_panels_view_four");
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0e1c, "ec_panel_view_three");
                    inflateTransactionAsyncInflate11.addTarget(R.layout.__res_0x7f0d0c65, 1);
                    inflateTransactionAsyncInflate11.commit();
                    InflateTransaction inflateTransactionAsyncInflate12 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate12.addTarget(R.layout.__res_0x7f0d0d7d, 1);
                    inflateTransactionAsyncInflate12.addTarget(R.layout.__res_0x7f0d0d28, 3);
                    inflateTransactionAsyncInflate12.commit();
                    InflateTransaction inflateTransactionAsyncInflate13 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate13.addTarget(R.layout.__res_0x7f0d0d16, 2);
                    inflateTransactionAsyncInflate13.commit();
                    InflateTransaction inflateTransactionAsyncInflate14 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate14.addTarget(R.layout.__res_0x7f0d0ceb, 4);
                    inflateTransactionAsyncInflate14.addTarget(R.layout.__res_0x7f0d0d6d, 4);
                    inflateTransactionAsyncInflate14.addTarget(R.layout.__res_0x7f0d0d0e, 4);
                    inflateTransactionAsyncInflate14.commit();
                    InflateTransaction inflateTransactionAsyncInflate15 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate15.addTarget(R.layout.__res_0x7f0d0d3c, 1);
                    inflateTransactionAsyncInflate15.commit();
                    InflateTransaction inflateTransactionAsyncInflate16 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate16.addTarget(R.layout.__res_0x7f0d0d5d, 1);
                    inflateTransactionAsyncInflate16.commit();
                    InflateTransaction inflateTransactionAsyncInflate17 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate17.addTarget(R.layout.__res_0x7f0d0d34, 1);
                    inflateTransactionAsyncInflate17.commit();
                    InflateTransaction inflateTransactionAsyncInflate18 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate18.addTarget(R.layout.__res_0x7f0d0d34, 1);
                    inflateTransactionAsyncInflate18.commit();
                    InflateTransaction inflateTransactionAsyncInflate19 = shoppingAsyncInflater2.asyncInflate();
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0dd8, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0dd9, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0dda, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0ddb, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0df7, 2);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0ddc, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0ddd, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0df8, 3);
                    inflateTransactionAsyncInflate19.addTarget(R.layout.__res_0x7f0d0dd7, 4);
                    inflateTransactionAsyncInflate19.commit();
                }
            }
            if (!C0DCA.LJII().isEmpty()) {
                Iterator<T> it = C0DCA.LJII().iterator();
                while (it.hasNext()) {
                    C680502eO.LIZ((String) it.next());
                }
            }
            String frameCovImage = this.LIZIZ.getFrameCovImage();
            if (frameCovImage != null) {
                C1886380z4z c1886380z4z = new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner");
                List<String> listLJII = C0DCA.LJII();
                Intrinsics.checkNotNullParameter(listLJII, "<this>");
                c1886380z4z.recordBizCategory("ec_goods_feed_enable_preconnect", Integer.valueOf(!listLJII.isEmpty() ? 1 : 0));
                ImageExtensionsKt.LJJIFFI(null, null, c1886380z4z, frameCovImage, null, null, null, null, true);
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z = this.LJJIJ;
        T eCLoadingDialog = 0;
        String str = ProfileManager.VERSION;
        if (!z || LIZLLL()) {
            if (activityLIZ != null) {
                try {
                    eCLoadingDialog = new ECLoadingDialog(activityLIZ, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCLoadingDialog);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro60", "st", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            objectRef.element = eCLoadingDialog;
        }
        String strLIZJ = C0DOI.LIZJ("ec_product_feed_page_duration");
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "create(...)");
        this.LJIJJLI = strLIZJ;
        C0E5M c0e5m = C0E5M.LIZ;
        this.LJIL = c0e5m.create("ec_perf_duration_product_feed_page");
        this.LJJ = c0e5m.create("ec_perf_duration_product_feed_page_full");
        this.LJIIIIZZ.setProductSourcePage("product_flow_page");
        C0DOI.LJFF(this.LJIJJLI).LIZ("page_check_duration");
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(this.LJJ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("page_check_start");
        }
        this.LJJIIZI = SystemClock.elapsedRealtime();
        this.LJIJI = Long.valueOf(System.currentTimeMillis());
        String strLIZ = C335550Cys.LIZ(this.LJIIIIZZ);
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        C0D8W.b = strLIZ;
        IEntranceInfo iEntranceInfoLIZ = C0D8X.LIZ("start_product_flow", this.LJ);
        if (iEntranceInfoLIZ != null) {
            String string3 = iEntranceInfoLIZ.getString("carrier_source");
            if (string3 == null || string3.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("carrier_source", this.LJIIIIZZ.getEnterFrom()));
                String enterFrom = this.LJIIIIZZ.getEnterFrom();
                Intrinsics.checkNotNullParameter(enterFrom, "<set-?>");
                C0D8W.c = enterFrom;
            } else {
                String string4 = iEntranceInfoLIZ.getString("carrier_source");
                if (string4 == null) {
                    string4 = "";
                }
                C0D8W.c = string4;
            }
            String string5 = iEntranceInfoLIZ.getString("source_method");
            if (string5 == null || string5.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("source_method", C335550Cys.LIZIZ(this.LJIIIIZZ)));
            }
            String string6 = iEntranceInfoLIZ.getString("ecom_group_type");
            if (string6 == null || string6.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("ecom_group_type", ""));
                C0D8W.a = "product_card";
            } else {
                String string7 = iEntranceInfoLIZ.getString("ecom_group_type");
                if (string7 == null) {
                    string7 = "";
                }
                C0D8W.a = string7;
            }
            String string8 = iEntranceInfoLIZ.getString("which_account");
            if (string8 == null || string8.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("which_account", this.LJIIIIZZ.getWhichAccount()));
            }
            String v3EventsAdditions = this.LJIIIIZZ.getV3EventsAdditions();
            if (v3EventsAdditions != null && (jSONObjectOrNull3 = StringExtensionsKt.toJSONObjectOrNull(v3EventsAdditions)) != null) {
                String string9 = iEntranceInfoLIZ.getString("search_params");
                if (string9 == null || string9.length() == 0) {
                    iEntranceInfoLIZ.putAll(TuplesKt.to("search_params", jSONObjectOrNull3.optString("search_params")));
                }
                String strOptString3 = jSONObjectOrNull3.optString("card_status");
                if (strOptString3 != null) {
                    iEntranceInfoLIZ.putAll(TuplesKt.to("card_status", strOptString3));
                }
            }
            String string10 = iEntranceInfoLIZ.getString("recommend_info");
            if (string10 == null || string10.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("recommend_info", this.LJIIIIZZ.getRecommendInfo()));
            }
            String string11 = iEntranceInfoLIZ.getString("request_id");
            if (string11 == null || string11.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("request_id", this.LJIIIIZZ.getRequestId()));
            }
            String string12 = iEntranceInfoLIZ.getString("product_source_page");
            if (string12 == null || string12.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("product_source_page", this.LJIIIIZZ.getProductSourcePage()));
            }
            String string13 = iEntranceInfoLIZ.getString("module_label");
            if (string13 == null || string13.length() == 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("module_label", this.LJIIIIZZ.getModuleLabel()));
            }
            Pair<String, ? extends Object>[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("group_id", this.LIZJ.getItemId());
            pairArr[1] = TuplesKt.to("promotion_id", this.LIZIZ.getCurrentPromotionId());
            ECUIParam eCUIParam = this.LJIIJ;
            pairArr[2] = TuplesKt.to("ecom_icon", eCUIParam != null ? eCUIParam.getIconType() : null);
            pairArr[3] = TuplesKt.to("anchor_id", this.LIZJ.getUserId());
            pairArr[4] = TuplesKt.to("inflow_recommend_type", this.LJIIIIZZ.getInflowRecommendType());
            iEntranceInfoLIZ.putAll(pairArr);
            String topLabelText = this.LIZJ.getTopLabelText();
            if (topLabelText != null && topLabelText.length() != 0) {
                iEntranceInfoLIZ.putAll(TuplesKt.to("friends_ecom_tag", this.LIZJ.getTopLabelText()));
            }
        }
        this.LJIIZILJ = iEntranceInfoLIZ;
        C335530Cyq.LIZ(iEntranceInfoLIZ != null ? iEntranceInfoLIZ.getEntranceInfoString() : null, this.LIZLLL);
        String v3EventsAdditions2 = this.LJIIIIZZ.getV3EventsAdditions();
        if (v3EventsAdditions2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(v3EventsAdditions2)) != null && (strOptString2 = jSONObjectOrNull.optString("transmissible_json")) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strOptString2)) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(strTakeIfNotEmpty)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                IEntranceInfo iEntranceInfo2 = this.LJIIZILJ;
                if (iEntranceInfo2 != null) {
                    iEntranceInfo2.putAll(TuplesKt.to(next, jSONObjectOrNull2.get(next)));
                }
            }
        }
        ECUserService eCUserService = ECUserService.INSTANCE;
        IEntranceInfo iEntranceInfo3 = this.LJIIZILJ;
        if (iEntranceInfo3 == null || (string = iEntranceInfo3.getString("ecom_scene_id")) == null) {
            string = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_scene_id", string));
        List<String> promotionIds = this.LIZIZ.getPromotionIds();
        String currentPromotionId = this.LIZIZ.getCurrentPromotionId();
        String itemId = this.LIZJ.getItemId();
        if (itemId == null) {
            itemId = "";
        }
        String secUid = this.LIZJ.getSecUid();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZLLL);
        String enterFrom2 = this.LJIIIIZZ.getEnterFrom();
        String currentUserId = eCUserService.getCurrentUserId();
        String currentSecUserId = eCUserService.getCurrentSecUserId();
        JSONObject jSONObject = this.LJIIIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = jSONObject != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject) : null;
        int screenWidth = UIUtils.getScreenWidth(this.LIZ);
        int screenWidth2 = UIUtils.getScreenWidth(this.LIZ);
        String userId = this.LIZJ.getUserId();
        String rankId = this.LIZIZ.getRankId();
        Boolean bool = this.LJIIL;
        C0CU7 c0cu7 = C0CU7.LIZ;
        Context context2 = this.LIZ;
        c0cu7.getClass();
        Map mapPlus = MapsKt__MapsKt.plus(C0CU7.LIZIZ(context2), mapMapOf);
        JSONObject aggParams = this.LIZJ.getAggParams();
        String userOpenId = this.LIZJ.getUserOpenId();
        boolean zIsStar = this.LIZJ.isStar();
        boolean zIsAds = this.LIZJ.isAds();
        List<String> goodPriceParam = this.LIZJ.getGoodPriceParam();
        Integer goodPriceCardGuessLikeOpt = this.LIZJ.getGoodPriceCardGuessLikeOpt();
        Integer goodPriceCardMainOpt = this.LIZJ.getGoodPriceCardMainOpt();
        Integer numValueOf = Integer.valueOf(screenWidth);
        Integer numValueOf2 = Integer.valueOf(screenWidth2);
        String imprId = null;
        String str2 = null;
        this.LJIILL = new AnchorV3PromotionRequestParam(promotionIds, currentPromotionId, itemId, secUid, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, enterFrom2, null, currentUserId, currentSecUserId, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, userId, numValueOf, numValueOf2, rankId, 7, null, null, null, bool, mapPlus, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, aggParams, userOpenId, zIsStar, zIsAds, goodPriceParam, goodPriceCardGuessLikeOpt, goodPriceCardMainOpt, null, null, null, null);
        IEntranceInfo iEntranceInfo4 = this.LJIIZILJ;
        if (iEntranceInfo4 != null) {
            iEntranceInfo4.putAll(TuplesKt.to("ad_type", this.LIZJ.getAdType()));
        }
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = this.LJIILL;
        if (anchorV3PromotionRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reqParam");
            anchorV3PromotionRequestParam = null;
        }
        PromotionProductStruct promotionProductStruct = this.LJIJ;
        if (!TextUtils.isEmpty(this.LIZIZ.getProductId())) {
            productId = this.LIZIZ.getProductId();
        } else {
            PromotionProductBaseStruct baseInfo = this.LJIJ.getBaseInfo();
            productId = baseInfo != null ? baseInfo.getProductId() : null;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.LJIJ);
        String currentPromotionId2 = this.LIZIZ.getCurrentPromotionId();
        String userId2 = this.LIZJ.getUserId();
        String secUid2 = this.LIZJ.getSecUid();
        Integer followStatus = this.LIZJ.getFollowStatus();
        String enterMethod = this.LJIIIIZZ.getEnterMethod();
        IEntranceInfo iEntranceInfo5 = this.LJIIZILJ;
        if (iEntranceInfo5 == null || (entranceInfoString = iEntranceInfo5.getEntranceInfoString()) == null) {
            entranceInfoString = "{}";
        }
        String str3 = this.LJFF;
        IEntranceInfo iEntranceInfo6 = this.LJIIZILJ;
        if (iEntranceInfo6 == null || (string2 = iEntranceInfo6.getString("source_method")) == null) {
            string2 = "";
        }
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        String searchId = iEShoppingHostService != null ? iEShoppingHostService.getSearchId(this.LJIIIIZZ.getEnterFrom()) : null;
        String str4 = this.LJI;
        ECUIParam eCUIParam2 = this.LJIIJ;
        String strLIZ2 = C335550Cys.LIZ(this.LJIIIIZZ);
        String v3EventsAdditions3 = this.LJIIIIZZ.getV3EventsAdditions();
        int showSkuPanel = this.LJII.getShowSkuPanel();
        String whichAccount = this.LJIIIIZZ.getWhichAccount();
        boolean zLIZLLL = LIZLLL();
        String recommendInfo = this.LJIIIIZZ.getRecommendInfo();
        if (recommendInfo != null || ((iEntranceInfo = this.LJIIZILJ) != null && (recommendInfo = iEntranceInfo.getString("recommend_info")) != null)) {
            str2 = recommendInfo;
        }
        ECAnchorV3ExtraData eCAnchorV3ExtraData = new ECAnchorV3ExtraData(this.LJIJI, true, this.LJIJJ, this.LIZIZ.getShopId());
        ECLogExtraData eCLogExtraData = this.LJIIIIZZ;
        String frameCovImage2 = this.LIZIZ.getFrameCovImage();
        String itemId2 = this.LIZJ.getItemId();
        int pageInternalFlowStyle = this.LIZJ.getPageInternalFlowStyle();
        String adType = this.LIZJ.getAdType();
        String frontCategoryName = this.LIZIZ.getFrontCategoryName();
        Long frontCategoryId = this.LIZIZ.getFrontCategoryId();
        String firstCategoryName = this.LIZIZ.getFirstCategoryName();
        Long firstCategoryId = this.LIZIZ.getFirstCategoryId();
        String rawCreativeId = this.LIZJ.getRawCreativeId();
        String userOpenId2 = this.LIZJ.getUserOpenId();
        boolean z2 = this.LJJIJ;
        Integer innerLandingImageSearch = this.LIZJ.getInnerLandingImageSearch();
        try {
            objCreateFailure = (FullProductFlowConfig) GsonUtil.fromJson(this.LIZJ.getFullProductFlowConfig(), FullProductFlowConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pro60", "buancv3p", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        AnchorV3Param anchorV3Param = new AnchorV3Param(anchorV3PromotionRequestParam, promotionProductStruct, productId, listListOf, currentPromotionId2, userId2, secUid2, null, null, followStatus, enterMethod, entranceInfoString, str3, string2, searchId, str4, false, strLIZ2, v3EventsAdditions3, showSkuPanel, eCUIParam2, null, whichAccount, "", "", "", "", zLIZLLL, str2, eCAnchorV3ExtraData, eCLogExtraData, frameCovImage2, itemId2, null, null, null, 0, null, null, null, pageInternalFlowStyle, adType, frontCategoryId, frontCategoryName, firstCategoryId, firstCategoryName, null, null, rawCreativeId, userOpenId2, z2, innerLandingImageSearch, (FullProductFlowConfig) objCreateFailure, this.LIZJ.getEnableInflowList());
        anchorV3Param.setMonitorName(this.LJIJJLI);
        anchorV3Param.setNewMonitorName(this.LJIL);
        anchorV3Param.setFullPageMonitorName(this.LJJ);
        this.LJJIII = anchorV3Param;
        C0DOI.LJFF(this.LJIJJLI).LJIIIIZZ("group_id", this.LIZJ.getItemId());
        C0DOI c0doiLJFF = C0DOI.LJFF(this.LJIJJLI);
        AnchorV3Param anchorV3Param2 = this.LJJIII;
        if (anchorV3Param2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            anchorV3Param2 = null;
        }
        JSONObject jSONObjectOrNull4 = StringExtensionsKt.toJSONObjectOrNull(anchorV3Param2.getEntranceInfo());
        c0doiLJFF.LJIIIIZZ("request_id", jSONObjectOrNull4 != null ? jSONObjectOrNull4.optString("request_id", "") : null);
        String itemId3 = this.LIZJ.getItemId();
        if (itemId3 != null) {
            C0E5M c0e5m2 = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u2 = c0e5m2.get(this.LJIL);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.LIZIZ(itemId3, "group_id");
            }
            InterfaceC338530D8u interfaceC338530D8u3 = c0e5m2.get(this.LJJ);
            if (interfaceC338530D8u3 != null) {
                interfaceC338530D8u3.LIZIZ(itemId3, "group_id");
            }
        }
        AnchorV3Param anchorV3Param3 = this.LJJIII;
        if (anchorV3Param3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            anchorV3Param3 = null;
        }
        JSONObject jSONObjectOrNull5 = StringExtensionsKt.toJSONObjectOrNull(anchorV3Param3.getEntranceInfo());
        if (jSONObjectOrNull5 != null && (strOptString = jSONObjectOrNull5.optString("request_id", "")) != null) {
            C0E5M c0e5m3 = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u4 = c0e5m3.get(this.LJIL);
            if (interfaceC338530D8u4 != null) {
                interfaceC338530D8u4.LIZIZ(strOptString, "request_id");
            }
            InterfaceC338530D8u interfaceC338530D8u5 = c0e5m3.get(this.LJJ);
            if (interfaceC338530D8u5 != null) {
                interfaceC338530D8u5.LIZIZ(strOptString, "request_id");
            }
        }
        C0E5M c0e5m4 = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u6 = c0e5m4.get(this.LJIL);
        if (interfaceC338530D8u6 != null) {
            interfaceC338530D8u6.LIZIZ(Integer.valueOf(this.LIZJ.getAggParams() != null ? 1 : 0), "is_ad");
        }
        InterfaceC338530D8u interfaceC338530D8u7 = c0e5m4.get(this.LJJ);
        if (interfaceC338530D8u7 != null) {
            interfaceC338530D8u7.LIZIZ(Integer.valueOf(this.LIZJ.getAggParams() != null ? 1 : 0), "is_ad");
        }
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("group_id", this.LIZJ.getItemId());
            AnchorV3Param anchorV3Param4 = this.LJJIII;
            if (anchorV3Param4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
                anchorV3Param4 = null;
            }
            JSONObject jSONObjectOrNull6 = StringExtensionsKt.toJSONObjectOrNull(anchorV3Param4.getEntranceInfo());
            jSONObject2.put("request_id", jSONObjectOrNull6 != null ? jSONObjectOrNull6.optString("request_id", "") : null);
            iECMonitorService.monitorEvent("ec_perf_page_start_video_product_flow", jSONObject2, null, null);
        }
        AnchorV3Param anchorV3Param5 = this.LJJIII;
        if (anchorV3Param5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            anchorV3Param5 = null;
        }
        FullProductFlowConfig fullProductFlowConfig = anchorV3Param5.getFullProductFlowConfig();
        if (fullProductFlowConfig == null || !Intrinsics.areEqual(fullProductFlowConfig.getEnabled(), Boolean.TRUE)) {
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam2 = C338440D8l.LIZ;
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam3 = this.LJIILL;
            if (anchorV3PromotionRequestParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reqParam");
                anchorV3PromotionRequestParam3 = null;
            }
            String promotionId = anchorV3PromotionRequestParam3.getPromotionId();
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam4 = this.LJIILL;
            if (anchorV3PromotionRequestParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reqParam");
                anchorV3PromotionRequestParam4 = null;
            }
            PromotionPackResponse promotionPackResponseLIZIZ = C338440D8l.LIZIZ(promotionId, anchorV3PromotionRequestParam4.getItemId());
            this.LJJIJIIJIL = promotionPackResponseLIZIZ;
            if (promotionPackResponseLIZIZ != null) {
                AnchorV3Param anchorV3Param6 = this.LJJIII;
                if (anchorV3Param6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
                    anchorV3Param6 = null;
                }
                anchorV3Param6.setFallbackPage(promotionPackResponseLIZIZ.getFallbackPage());
            }
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam5 = this.LJIILL;
            if (anchorV3PromotionRequestParam5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reqParam");
                anchorV3PromotionRequestParam5 = null;
            }
            String promotionId2 = anchorV3PromotionRequestParam5.getPromotionId();
            if (promotionId2 == null || (promotionProductStructLIZJ = C338440D8l.LIZJ(this.LJJIJIIJIL, promotionId2)) == null) {
                promotionProductStructLIZJ = null;
            }
            this.LJJIJIL = promotionProductStructLIZJ;
            if (C338440D8l.LIZJ) {
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                String itemId4 = this.LIZJ.getItemId();
                String enterFrom3 = this.LJIIIIZZ.getEnterFrom();
                String currentPromotionId3 = this.LIZIZ.getCurrentPromotionId();
                String str5 = this.LJJIJIIJIL != null ? ProfileManager.VERSION : "0";
                PromotionProductStruct promotionProductStruct2 = this.LJJIJIL;
                if (promotionProductStruct2 == null || !promotionProductStruct2.isPreload()) {
                    str = "0";
                }
                PromotionPackResponse promotionPackResponse = this.LJJIJIIJIL;
                if (promotionPackResponse != null && (logPb = promotionPackResponse.getLogPb()) != null) {
                    imprId = logPb.getImprId();
                }
                feedProductEventTracker.getClass();
                Single.fromCallable(new ACallableS0S6100000_7(2, itemId4, currentPromotionId3, enterFrom3, str5, str, imprId, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
            }
        }
        C335190CyI c335190CyI = new C335190CyI();
        c335190CyI.LIZIZ(new ALambdaS480S0200000_7(this, (ProductFeedStarter) objectRef, (Ref.ObjectRef<Dialog>) 91));
        c335190CyI.LIZIZ(new ALambdaS480S0200000_7(this, (ProductFeedStarter) objectRef, (Ref.ObjectRef<Dialog>) 92));
        c335190CyI.LIZIZ(new ALambdaS18S0310000_7(this, (ProductFeedStarter) zAreEqual, (boolean) objectRef, (Ref.ObjectRef<Dialog>) activityLIZ, (Activity) 2));
        c335190CyI.LIZ(new ALambdaS38S0210000_7(this, (ProductFeedStarter) zAreEqual, (boolean) objectRef, (Ref.ObjectRef<Dialog>) 2));
        c335190CyI.LIZJ();
    }

    public final boolean LIZLLL() {
        if (this.LJJIJ) {
            if (!this.LJII.getFullMode() && !((Boolean) this.LJJIJIIJI.getValue()).booleanValue()) {
                return false;
            }
        } else if (!this.LJII.getFullMode() && !AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        List<ECUrlModel> images;
        ECUrlModel headImg;
        PromotionProductBaseStruct baseInfo;
        PromotionProductBaseStruct baseInfo2 = this.LJIJ.getBaseInfo();
        if (baseInfo2 != null && (images = baseInfo2.getImages()) != null && (headImg = this.LIZIZ.getHeadImg()) != null && !images.isEmpty() && (baseInfo = this.LJIJ.getBaseInfo()) != null) {
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(headImg);
            arrayListArrayListOf.addAll(images.subList(1, images.size()));
            baseInfo.setImages(arrayListArrayListOf);
        }
    }

    public final void LJI() {
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = this.LJIILL;
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam2 = null;
        if (anchorV3PromotionRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reqParam");
            anchorV3PromotionRequestParam = null;
        }
        String cpsTrack = anchorV3PromotionRequestParam.getCpsTrack();
        if (cpsTrack != null && !StringsKt__StringsKt.isBlank(cpsTrack)) {
            AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
            String productId = this.LIZIZ.getProductId();
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam3 = this.LJIILL;
            if (anchorV3PromotionRequestParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reqParam");
            } else {
                anchorV3PromotionRequestParam2 = anchorV3PromotionRequestParam3;
            }
            C337980D6r c337980D6r = new C337980D6r(productId, anchorV3PromotionRequestParam2.getCpsTrack(), 4);
            anchorV3Repository.getClass();
            Observable observableSubscribeOn = ((AbstractFetcher) AnchorV3Repository.e.getValue()).request(c337980D6r).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            Observable map = observableSubscribeOn.map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(165), 16));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxCompatKt.retryCompat(map, 3L).subscribe(new SimpleObserver<CommerceBaseResponse>() { // from class: X.0CzI
            });
        }
    }

    public final void LIZ() {
        PromotionDiscountInfo mPromotionDiscountInfo;
        Object value;
        Object value2;
        int i;
        PromotionProductInstallmentStruct installment;
        String entranceInfo;
        C0E5M c0e5m = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(this.LJJ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_start");
        }
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(this.LJJ);
        if (interfaceC338530D8u2 != null) {
            interfaceC338530D8u2.LIZ("skeleton_render_start");
        }
        PromotionProductExtraStruct extraInfo = this.LJIJ.getExtraInfo();
        boolean zAreEqual = false;
        if (extraInfo != null && (entranceInfo = extraInfo.getEntranceInfo()) != null) {
            JSONObject jSONObjectLJIIZILJ = C337620D5h.LJIIZILJ(entranceInfo);
            Iterator<String> itKeys = jSONObjectLJIIZILJ.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    String strOptString = jSONObjectLJIIZILJ.optString(next);
                    IEntranceInfo iEntranceInfo = this.LJIIZILJ;
                    if (iEntranceInfo != null) {
                        iEntranceInfo.putAll(TuplesKt.to(next, strOptString));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro60", "apentid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        PromotionProductPrivilegesStruct privilegeInfo = this.LJIJ.getPrivilegeInfo();
        AnchorV3Param param = null;
        if (privilegeInfo != null && (installment = privilegeInfo.getInstallment()) != null) {
            mPromotionDiscountInfo = installment.getMPromotionDiscountInfo();
        } else {
            mPromotionDiscountInfo = null;
        }
        IEntranceInfo iEntranceInfo2 = this.LJIIZILJ;
        if (iEntranceInfo2 != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            if (mPromotionDiscountInfo != null && Intrinsics.areEqual(mPromotionDiscountInfo.getShowFlag(), Boolean.TRUE) && StringUtilKt.isNotNullOrEmpty(mPromotionDiscountInfo.getDiscountDesc())) {
                i = 1;
            } else {
                i = 0;
            }
            pairArr[0] = TuplesKt.to("show_dou_campaign", Integer.valueOf(i));
            iEntranceInfo2.putAll(pairArr);
        }
        AnchorV3Param anchorV3Param = this.LJJIII;
        if (anchorV3Param == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            anchorV3Param = null;
        }
        FullProductFlowConfig fullProductFlowConfig = anchorV3Param.getFullProductFlowConfig();
        if (fullProductFlowConfig != null) {
            zAreEqual = Intrinsics.areEqual(fullProductFlowConfig.getEnabled(), Boolean.TRUE);
        }
        if (zAreEqual) {
            Object shopSetting = Boolean.TRUE;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_opt_full_product_flow_in_activity", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_opt_full_product_flow_in_activity", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_opt_full_product_flow_in_activity", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.set3", "get99ful2pro9flo4in1act6", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (((Boolean) shopSetting).booleanValue()) {
                Object hostSettings = Boolean.TRUE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inner_flow_fullscreen_feed_preload", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_inner_flow_fullscreen_feed_preload", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inner_flow_fullscreen_feed_preload", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Boolean) hostSettings).booleanValue()) {
                    AnchorV3Api.Companion companion = AnchorV3Api.LIZ;
                    AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = this.LJIILL;
                    if (anchorV3PromotionRequestParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("reqParam");
                        anchorV3PromotionRequestParam = null;
                    }
                    Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    companion.getClass();
                    long jLIZJ = AnchorV3Api.Companion.LIZJ(anchorV3PromotionRequestParam, mapEmptyMap);
                    C0E5M c0e5m2 = C0E5M.LIZ;
                    AnchorV3Param anchorV3Param2 = this.LJJIII;
                    if (anchorV3Param2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
                        anchorV3Param2 = null;
                    }
                    InterfaceC338530D8u interfaceC338530D8u3 = c0e5m2.get(anchorV3Param2.getNewMonitorName());
                    if (interfaceC338530D8u3 != null) {
                        interfaceC338530D8u3.LIZJ(jLIZJ, "request_start");
                    }
                }
                Activity context = this.LJIILLIIL;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    context = null;
                }
                AnchorV3Param anchorV3Param3 = this.LJJIII;
                if (anchorV3Param3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
                } else {
                    param = anchorV3Param3;
                }
                InnerFlowPageStyleDTO innerFlowPageStyle = this.LJJI;
                IVideoZoomController iVideoZoomController = this.LJIILIIL;
                IVideoPlayController iVideoPlayController = this.LJIILJJIL;
                C0DBH c0dbh = this.LJJIFFI;
                SearchDataCenter searchDataCenter = this.LJJII;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(innerFlowPageStyle, "innerFlowPageStyle");
                if (iVideoPlayController != null) {
                    iVideoPlayController.interceptPlay();
                }
                FullProductFlowActivity.c.put(param.getProductId(), new C338370D8e(param, innerFlowPageStyle, iVideoZoomController, iVideoPlayController, c0dbh, searchDataCenter));
                Intent intent = new Intent(context, (Class<?>) FullProductFlowActivity.class);
                intent.putExtra("video_product_delegate_id", param.getProductId());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return;
            }
        }
        if (LIZLLL()) {
            Activity context2 = this.LJIILLIIL;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                context2 = null;
            }
            AnchorV3Param anchorV3Param4 = this.LJJIII;
            if (anchorV3Param4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            } else {
                param = anchorV3Param4;
            }
            InnerFlowPageStyleDTO innerFlowPageStyle2 = this.LJJI;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(innerFlowPageStyle2, "innerFlowPageStyle");
            Intent intent2 = new Intent(context2, (Class<?>) ProductFeedActivity.class);
            intent2.putExtra("param_key", param);
            intent2.putExtra("page_style", innerFlowPageStyle2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent2);
            return;
        }
        C338570D8y c338570D8y = VideoProductFeedFragment.Companion;
        Activity activity = this.LJIILLIIL;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            activity = null;
        }
        Activity activity2 = this.LJIILLIIL;
        if (activity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            activity2 = null;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) activity2).getSupportFragmentManager();
        AnchorV3Param anchorV3Param5 = this.LJJIII;
        if (anchorV3Param5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
        } else {
            param = anchorV3Param5;
        }
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = this.LJJI;
        IVideoZoomController iVideoZoomController2 = this.LJIILIIL;
        C0DBH c0dbh2 = this.LJJIFFI;
        SearchDataCenter searchDataCenter2 = this.LJJII;
        c338570D8y.getClass();
        this.LJJIIJ = C338570D8y.LIZ(activity, supportFragmentManager, param, innerFlowPageStyleDTO, iVideoZoomController2, null, c0dbh2, searchDataCenter2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0086 A[PHI: r0
      0x0086: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:50:0x00b6, B:37:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(boolean r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L3b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_inflow_feed_loading_opt"
            if (r0 == 0) goto L6e
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L3c
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L3c
        L28:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2c:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            if (r0 == 0) goto L3b
            boolean r0 = r6.LIZLLL()
            if (r0 != 0) goto L3b
            r5 = 1
        L3b:
            return r5
        L3c:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L5a
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L55
        L54:
            r0 = r3
        L55:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L28
        L5a:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L28
        L6c:
            r0 = r3
            goto L28
        L6e:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L88
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L88
        L86:
            r3 = r0
            goto L2c
        L88:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto La6
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto La0
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto La1
        La0:
            r0 = r3
        La1:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2c
        La6:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L86
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.ProductFeedStarter.LIZJ(boolean):boolean");
    }

    public final void LIZIZ(final Function1 function1, final boolean z) {
        AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = this.LJIILL;
        if (anchorV3PromotionRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reqParam");
            anchorV3PromotionRequestParam = null;
        }
        AnchorV3Repository.LJJI(anchorV3Repository, anchorV3PromotionRequestParam, this.LIZIZ.getCurrentPromotionId()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionPackResponse>() { // from class: X.0D8j
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJ(e.getMessage(), null, false, function1);
            }

            /* JADX WARN: Removed duplicated region for block: B:156:0x028d A[PHI: r0
              0x028d: PHI (r0v112 java.lang.Object) = (r0v105 java.lang.Object), (r0v114 java.lang.Object) binds: [B:168:0x02bf, B:155:0x028b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:174:0x02d0  */
            /* JADX WARN: Removed duplicated region for block: B:180:0x02e2  */
            /* JADX WARN: Removed duplicated region for block: B:191:0x031a  */
            /* JADX WARN: Removed duplicated region for block: B:194:0x0327  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x0334  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[PHI: r2
              0x0065: PHI (r2v6 com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct) = 
              (r2v1 com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct)
              (r2v9 com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct)
             binds: [B:23:0x0063, B:19:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse r20) {
                /*
                    Method dump skipped, instructions count: 1080
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C338420D8j.onNext(java.lang.Object):void");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(String str, List list) {
        List<ECUrlModel> images;
        List listEmptyList;
        PromotionProductStruct promotionProductStruct;
        PromotionProductStruct promotionProductStruct2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductStruct promotionProductStruct3;
        PromotionProductBaseStruct baseInfo2;
        String productId = null;
        if (list != null && (promotionProductStruct3 = (PromotionProductStruct) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && (baseInfo2 = promotionProductStruct3.getBaseInfo()) != null) {
            images = baseInfo2.getImages();
        } else {
            images = null;
        }
        ECUrlModel headImg = this.LIZIZ.getHeadImg();
        if (images != null && headImg != null && (!images.isEmpty()) && list != null && (promotionProductStruct2 = (PromotionProductStruct) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && (baseInfo = promotionProductStruct2.getBaseInfo()) != null) {
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(headImg);
            arrayListArrayListOf.addAll(images.subList(1, images.size()));
            baseInfo.setImages(arrayListArrayListOf);
        }
        AnchorV3Param anchorV3Param = this.LJJIII;
        AnchorV3Param anchorV3Param2 = anchorV3Param;
        if (anchorV3Param == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            anchorV3Param2 = 0;
        }
        if (list == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        anchorV3Param2.setPromotions(listEmptyList);
        AnchorV3Param anchorV3Param3 = this.LJJIII;
        if (anchorV3Param3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
            anchorV3Param3 = null;
        }
        anchorV3Param3.setAdInnerFlowLogExtra(C0DA2.LIZ(str));
        if (list != null && (promotionProductStruct = (PromotionProductStruct) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            AnchorV3Param anchorV3Param4 = this.LJJIII;
            if (anchorV3Param4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
                anchorV3Param4 = null;
            }
            anchorV3Param4.setCurrentPromotion(promotionProductStruct);
            AnchorV3Param anchorV3Param5 = this.LJJIII;
            if (anchorV3Param5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorV3Param");
                anchorV3Param5 = null;
            }
            if (!TextUtils.isEmpty(this.LIZIZ.getProductId())) {
                productId = this.LIZIZ.getProductId();
            } else {
                PromotionProductBaseStruct baseInfo3 = promotionProductStruct.getBaseInfo();
                if (baseInfo3 != null) {
                    productId = baseInfo3.getProductId();
                }
            }
            anchorV3Param5.setProductId(productId);
        }
    }

    public final void LJ(String str, Integer num, boolean z, Function1<? super Boolean, Unit> function1) {
        String strTakeIfNotEmpty;
        String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f116154);
        if (z && str != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) != null) {
            strLIZJ = strTakeIfNotEmpty;
        }
        UIUtils.displayToast(this.LIZ, strLIZJ);
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = this.LIZ;
        String str2 = this.LJIJJ;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIJI(context, num, str2, str, "0");
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public ProductFeedStarter(Context context, ECProductInfo productInfo, ECAwemeItemInfo awemeInfo, JSONObject metaParam, String str, String str2, String str3, ECProductDetailPageShowStyle detailPageStyle, ECLogExtraData logExtraData, JSONObject jSONObject, ECUIParam eCUIParam, boolean z, Boolean bool, IVideoZoomController iVideoZoomController, IVideoPlayController iVideoPlayController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(detailPageStyle, "detailPageStyle");
        Intrinsics.checkNotNullParameter(logExtraData, "logExtraData");
        this.LIZ = context;
        this.LIZIZ = productInfo;
        this.LIZJ = awemeInfo;
        this.LIZLLL = metaParam;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = detailPageStyle;
        this.LJIIIIZZ = logExtraData;
        this.LJIIIZ = jSONObject;
        this.LJIIJ = eCUIParam;
        this.LJIIJJI = z;
        this.LJIIL = bool;
        this.LJIILIIL = iVideoZoomController;
        this.LJIILJJIL = iVideoPlayController;
        this.LJIJ = new PromotionProductStruct(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, null, null);
        this.LJIJJLI = "";
        this.LJIL = "";
        this.LJJ = "";
        this.LJJI = new InnerFlowPageStyleDTO();
        this.LJJIJ = Intrinsics.areEqual(productInfo.isOptCode(), Boolean.TRUE);
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(368));
    }
}
