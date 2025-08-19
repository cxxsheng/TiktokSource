package com.bytedance.android.shopping.anchorv3;

import X.AbstractC335230CyM;
import X.C0CPF;
import X.C0CU9;
import X.C0D0X;
import X.C0D2Z;
import X.C2239081Cdb;
import X.C280700Asb;
import X.C318500CTt;
import X.C328490CnU;
import X.C328550Cna;
import X.C331610CsW;
import X.C332270Cta;
import X.C333630Cvm;
import X.C333640Cvn;
import X.C333730Cvw;
import X.C333980CwL;
import X.C334200Cwh;
import X.C334280Cwp;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C335040Cy3;
import X.C335050Cy4;
import X.C335070Cy6;
import X.C335190CyI;
import X.C335270CyQ;
import X.C335280CyR;
import X.C335290CyS;
import X.C335340CyX;
import X.C335400Cyd;
import X.C335480Cyl;
import X.C335550Cys;
import X.C335570Cyu;
import X.C336000Czb;
import X.C336780D2b;
import X.C337110D3i;
import X.C337140D3l;
import X.C337620D5h;
import X.C338520D8t;
import X.C346720Dbn;
import X.InterfaceC321780Ccf;
import X.InterfaceC328340CnF;
import X.InterfaceC335820CzJ;
import X.InterfaceC338530D8u;
import Y.AFunctionS441S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.common.api.abilities.PDPOptional;
import com.bytedance.android.ec.common.api.abilities.PDPPassThough;
import com.bytedance.android.ec.common.api.abilities.PDPRequired;
import com.bytedance.android.ec.common.api.abilities.PDPResult;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.async.SimpleObserver;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeResponseDTO;
import com.bytedance.android.shopping.anchorv3.repository.AnchorV3Repository;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.params.V4ServerParams;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECLubanData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.ECShareFission;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import com.bytedance.android.shopping.api.mall.IECMallHomepageService;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import com.bytedance.android.shopping.slice.PdpSliceRegister;
import com.bytedance.android.shopping.slice.PdpSliceRegister$register$1;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV3Starter {
    public static final Companion LJJJIL = new Companion();
    public final Context LIZ;
    public final ECProductInfo LIZIZ;
    public final ECAwemeItemInfo LIZJ;
    public final JSONObject LIZLLL;
    public final ECAdLogExtra LJ;
    public final ECBoltParam LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final ECProductDetailPageShowStyle LJIIIZ;
    public final ECLubanData LJIIJ;
    public final ECLogExtraData LJIIJJI;
    public final JSONObject LJIIL;
    public final ECUIParam LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Boolean LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final IVideoZoomController LJIJJ;
    public final String LJIJJLI;
    public final ECShareFission LJIL;
    public final ECAdLogParams LJJ;
    public final Uri LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final Boolean LJJIII;
    public final C335570Cyu LJJIIJ;
    public final String LJJIIJZLJL;
    public final List<Runnable> LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final C334280Cwp LJJIJIIJI;
    public AnchorV3PromotionRequestParam LJJIJIIJIL;
    public IEntranceInfo LJJIJIL;
    public Activity LJJIJL;
    public Long LJJIJLIJ;
    public VideoZoomableToggleBottomSheetFragment LJJIL;
    public C0D2Z LJJIZ;
    public boolean LJJJ;
    public InterfaceC338530D8u LJJJI;

    public final String LJFF() {
        return (String) this.LJJIIZI.getValue();
    }

    public final String LIZIZ() {
        String string;
        IEntranceInfo iEntranceInfo = this.LJJIJIL;
        if (iEntranceInfo != null && (string = iEntranceInfo.getString("carrier_source")) != null && StringUtilKt.isNotNullOrEmpty(string)) {
            return string;
        }
        return this.LJIIJJI.getEnterFrom();
    }

    public final boolean LJ() {
        String enterFrom;
        String strOptString;
        String strOptString2 = this.LIZLLL.optString("live_room_id");
        if (strOptString2 == null || !StringUtilKt.isNotNullOrEmpty(strOptString2) || (strOptString = this.LIZLLL.optString("live_room_id")) == null || strOptString.equals("null")) {
            if (C335550Cys.LIZJ(this.LJIIJJI)) {
                enterFrom = "from_internal_feed";
            } else {
                enterFrom = this.LJIIJJI.getEnterFrom();
            }
            if (!Intrinsics.areEqual(enterFrom, "live")) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJI() {
        String string;
        if (LJ() && Intrinsics.areEqual(this.LJIIJJI.getEComEntranceForm(), "live_list_card")) {
            IEntranceInfo iEntranceInfo = this.LJJIJIL;
            if (iEntranceInfo != null) {
                string = iEntranceInfo.getString("live_list_channel");
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, "ecom_coupon_use")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIJ() {
        this.LJJJ = true;
        LJIILIIL();
        LJIIJJI();
        this.LJJIJLIJ = Long.valueOf(System.currentTimeMillis());
        C335190CyI c335190CyI = new C335190CyI();
        c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$preloadPackOnly$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!this.this$0.LIZJ()) {
                    C0D2Z c0d2z = this.this$0.LJJIZ;
                    if (c0d2z != null) {
                        c0d2z.LIZ(1, "invalid_params", null);
                    }
                    it.LIZIZ(false);
                }
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$preloadPackOnly$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!ECUserService.INSTANCE.isLogin()) {
                    C0D2Z c0d2z = this.this$0.LJJIZ;
                    if (c0d2z != null) {
                        c0d2z.LIZ(1, "invalid_login_status", null);
                    }
                    it.LIZIZ(false);
                }
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$preloadPackOnly$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                final AnchorV3Starter anchorV3Starter = this.this$0;
                anchorV3Starter.getClass();
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                String strLJFF = anchorV3Starter.LJFF();
                C0CU9 c0cu9 = new C0CU9() { // from class: X.0Cnx
                    @Override // X.C0CU9
                    public final void w00() {
                    }

                    @Override // X.C0CU9
                    public final void EC() {
                        AnchorV4DataManager anchorV4DataManager2 = AnchorV4DataManager.LIZ;
                        String strLJFF2 = anchorV3Starter.LJFF();
                        anchorV4DataManager2.getClass();
                        AnchorV4DataManager.LJIIIZ(strLJFF2, false);
                    }

                    @Override // X.C0CU9
                    public final void Nw(InterfaceC321780Ccf sameGoodsDTOI) {
                        Intrinsics.checkNotNullParameter(sameGoodsDTOI, "sameGoodsDTOI");
                    }

                    @Override // X.C0CU9
                    public final void W20(PromotionRecommendResponse shopRecDTO) {
                        Intrinsics.checkNotNullParameter(shopRecDTO, "shopRecDTO");
                    }

                    @Override // X.C0CU9
                    public final void f20(PromotionProductDetailResponse detailDTO) {
                        Intrinsics.checkNotNullParameter(detailDTO, "detailDTO");
                    }

                    @Override // X.C0CU9
                    public final void j80(GuessULikeResponseDTO gulDTO) {
                        Intrinsics.checkNotNullParameter(gulDTO, "gulDTO");
                    }

                    @Override // X.C0CU9
                    public final void os0(PackResponseDTO packDTO) {
                        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
                    }

                    @Override // X.C0CU9
                    public final void u61(SearchSuggestWordResponse searchDTO) {
                        Intrinsics.checkNotNullParameter(searchDTO, "searchDTO");
                    }

                    @Override // X.C0CU9
                    public final void Up0(PackResponseDTO packDTO, boolean z) {
                        String bdturing;
                        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
                        if (packDTO.getParsedDTO() != null && ((bdturing = packDTO.getBdturing()) == null || bdturing.length() == 0)) {
                            C0D2Z c0d2z = anchorV3Starter.LJJIZ;
                            if (c0d2z != null) {
                                c0d2z.LIZ(0, null, null);
                            }
                        } else {
                            C0D2Z c0d2z2 = anchorV3Starter.LJJIZ;
                            if (c0d2z2 != null) {
                                c0d2z2.LIZ(1, "invalid_response", packDTO.getMessage());
                            }
                        }
                        AnchorV4DataManager anchorV4DataManager2 = AnchorV4DataManager.LIZ;
                        String strLJFF2 = anchorV3Starter.LJFF();
                        anchorV4DataManager2.getClass();
                        AnchorV4DataManager.LJIIIZ(strLJFF2, false);
                    }
                };
                anchorV4DataManager.getClass();
                AnchorV4DataManager.LJIIL(strLJFF, c0cu9);
                String strLJFF2 = anchorV3Starter.LJFF();
                AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = anchorV3Starter.LJJIJIIJIL;
                if (anchorV3PromotionRequestParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
                    anchorV3PromotionRequestParam = null;
                }
                AnchorV4DataManager.LIZLLL(anchorV3PromotionRequestParam, strLJFF2);
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZJ();
    }

    public final void LJIIJJI() {
        if (C337140D3l.LIZIZ()) {
            ThreadUtilKt.LIZIZ(new ALambdaS838S0100000_7(this, 162));
            return;
        }
        String frameCovImage = this.LIZIZ.getFrameCovImage();
        if (frameCovImage == null || !StringUtilKt.isNotNullOrEmpty(frameCovImage)) {
            return;
        }
        ECUrlModel eCUrlModel = new ECUrlModel();
        eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(frameCovImage));
        eCUrlModel.setUri(frameCovImage);
        ECFrescoHelper.loadBitmapSynchronized(eCUrlModel, -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.0Cz3
            @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    public final void LJIILIIL() {
        WireFrameSchemaInfo wireFrameSchemaInfo;
        ECUIParam eCUIParam = this.LJIILIIL;
        if (eCUIParam != null) {
            C335340CyX c335340CyX = this.LJJIJIIJI.LIZIZ;
            String frameCovImage = this.LIZIZ.getFrameCovImage();
            ECUIParam eCUIParam2 = this.LJIILIIL;
            String firstCid = null;
            if (eCUIParam2 != null) {
                wireFrameSchemaInfo = eCUIParam2.getWireFrameSchemaInfo();
            } else {
                wireFrameSchemaInfo = null;
            }
            Integer num = (Integer) this.LJJIJ.getValue();
            ECUIParam eCUIParam3 = this.LJIILIIL;
            if (eCUIParam3 != null) {
                firstCid = eCUIParam3.getFirstCid();
            }
            eCUIParam.setWireFrameSchemaInfo(c335340CyX.LIZ(frameCovImage, wireFrameSchemaInfo, num, firstCid, this.LJIIIZ.getFullMode()));
        }
    }

    public final void LJII() {
        JSONObject jSONObjectLJIJI;
        String strOptString;
        String str = this.LJI;
        String strOptString2 = null;
        if (str != null) {
            jSONObjectLJIJI = C337620D5h.LJIJI(str);
        } else {
            jSONObjectLJIJI = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", this.LJIIJJI.getEnterFrom());
        String shopId = this.LIZIZ.getShopId();
        String str2 = "";
        if (shopId == null) {
            shopId = "";
        }
        pairArr[1] = TuplesKt.to("shop_id", shopId);
        String productId = this.LIZIZ.getProductId();
        if (productId != null) {
            str2 = productId;
        }
        pairArr[2] = TuplesKt.to("product_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        ECAdLogExtra eCAdLogExtra = this.LJ;
        if ((eCAdLogExtra != null && (strOptString = eCAdLogExtra.getCreativeId()) != null) || (jSONObjectLJIJI != null && (strOptString = jSONObjectLJIJI.optString("creative_id")) != null)) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            if (jSONObjectLJIJI != null) {
                strOptString2 = jSONObjectLJIJI.optString("log_extra");
            }
            adLogUtils.getClass();
            AdLogUtils.LJIILIIL(strOptString, strOptString2, mapMutableMapOf);
        }
    }

    public final void LJIIIZ() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C334970Cxw c334970Cxw = this.LJJIJIIJI.LIZLLL;
        if (c334970Cxw != null) {
            c334970Cxw.LIZIZ.LJIJI = Long.valueOf(System.currentTimeMillis());
            c334970Cxw.LIZ.LIZ("request_start");
        }
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        String strLJFF = LJFF();
        C0CU9 c0cu9 = new C0CU9() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$performAnchorV4Fetch$1
            @Override // X.C0CU9
            public final void EC() {
            }

            @Override // X.C0CU9
            public final void w00() {
            }

            @Override // X.C0CU9
            public final void Nw(InterfaceC321780Ccf sameGoodsDTOI) {
                Intrinsics.checkNotNullParameter(sameGoodsDTOI, "sameGoodsDTOI");
            }

            @Override // X.C0CU9
            public final void W20(PromotionRecommendResponse shopRecDTO) {
                Intrinsics.checkNotNullParameter(shopRecDTO, "shopRecDTO");
            }

            @Override // X.C0CU9
            public final void f20(PromotionProductDetailResponse detailDTO) {
                Intrinsics.checkNotNullParameter(detailDTO, "detailDTO");
            }

            @Override // X.C0CU9
            public final void j80(GuessULikeResponseDTO gulDTO) {
                Intrinsics.checkNotNullParameter(gulDTO, "gulDTO");
            }

            @Override // X.C0CU9
            public final void os0(PackResponseDTO packDTO) {
                Intrinsics.checkNotNullParameter(packDTO, "packDTO");
            }

            @Override // X.C0CU9
            public final void u61(SearchSuggestWordResponse searchDTO) {
                Intrinsics.checkNotNullParameter(searchDTO, "searchDTO");
            }

            /* JADX WARN: Removed duplicated region for block: B:172:0x02e8  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x02eb  */
            /* JADX WARN: Removed duplicated region for block: B:185:0x0315  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0178  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x019c  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x01aa  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01ad  */
            @Override // X.C0CU9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void Up0(final com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO r20, boolean r21) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 810
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$performAnchorV4Fetch$1.Up0(com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO, boolean):void");
            }
        };
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJIIL(strLJFF, c0cu9);
        String strLJFF2 = LJFF();
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = this.LJJIJIIJIL;
        if (anchorV3PromotionRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
            anchorV3PromotionRequestParam = null;
        }
        AnchorV4DataManager.LIZIZ(anchorV4DataManager, strLJFF2, anchorV3PromotionRequestParam, null, new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$performAnchorV4Fetch$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                AnchorV3Starter anchorV3Starter = this.this$0;
                String message = it.getMessage();
                Context context = this.this$0.LIZ;
                c335400Cyd.getClass();
                C335400Cyd.LJ(anchorV3Starter, message, null, context);
                this.this$0.LJII();
                ECProcessMonitor.LIZ.getClass();
                ECProcessMonitor.LJIILIIL().LJIIIIZZ(-1, it.getMessage());
                C0D2Z c0d2z = this.this$0.LJJIZ;
                if (c0d2z != null) {
                    c0d2z.LIZIZ(1, "network_exception", it.getMessage());
                }
                return Unit.INSTANCE;
            }
        }, 20);
    }

    public final void LJIIL() {
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = this.LJJIJIIJIL;
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam2 = null;
        if (anchorV3PromotionRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
            anchorV3PromotionRequestParam = null;
        }
        String cpsTrack = anchorV3PromotionRequestParam.getCpsTrack();
        if (cpsTrack != null && !StringsKt__StringsKt.isBlank(cpsTrack)) {
            AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
            String productId = this.LIZIZ.getProductId();
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam3 = this.LJJIJIIJIL;
            if (anchorV3PromotionRequestParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
                anchorV3PromotionRequestParam3 = null;
            }
            String cpsTrack2 = anchorV3PromotionRequestParam3.getCpsTrack();
            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam4 = this.LJJIJIIJIL;
            if (anchorV3PromotionRequestParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
            } else {
                anchorV3PromotionRequestParam2 = anchorV3PromotionRequestParam4;
            }
            C328550Cna c328550Cna = new C328550Cna(productId, cpsTrack2, anchorV3PromotionRequestParam2.getCpsReportType());
            anchorV3Repository.getClass();
            Observable map = AnchorV3Repository.LJJ(c328550Cna).map(new AFunctionS441S0100000_7((AnchorV3Starter$reportCpsTrackerIfNeed$1) new Function1<CommerceBaseResponse, CommerceBaseResponse>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$reportCpsTrackerIfNeed$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CommerceBaseResponse invoke(CommerceBaseResponse commerceBaseResponse) {
                    CommerceBaseResponse it = commerceBaseResponse;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.getStatusCode() == 0) {
                        return it;
                    }
                    throw new IllegalStateException("report failed");
                }
            }, 2));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxCompatKt.retryCompat(map, 3L).subscribe(new SimpleObserver<CommerceBaseResponse>() { // from class: X.0CyP
            });
        }
    }

    public final JSONObject LIZ() {
        String liveWindowRoomId;
        String adExtraData;
        String creativeId;
        String logExtra;
        String strTakeIfNotEmpty;
        String strTakeIfNotEmpty2;
        Uri uri = this.LJJI;
        if (uri != null) {
            return C280700Asb.LIZJ(uri);
        }
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "meta_params", this.LIZLLL);
        JSONObject jSONObject2 = this.LJIIL;
        if (jSONObject2 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "request_additions", jSONObject2);
        }
        String strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(this.LJIIJJI.getEnterFrom());
        if (strTakeIfNotEmpty3 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "enter_from", strTakeIfNotEmpty3);
        }
        String strTakeIfNotEmpty4 = StringUtilsKt.takeIfNotEmpty(this.LJIIJJI.getEnterMethod());
        if (strTakeIfNotEmpty4 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "enter_method", strTakeIfNotEmpty4);
        }
        String strTakeIfNotEmpty5 = StringUtilsKt.takeIfNotEmpty(this.LIZIZ.getCurrentPromotionId());
        if (strTakeIfNotEmpty5 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "promotion_id", strTakeIfNotEmpty5);
        }
        String strTakeIfNotEmpty6 = StringUtilsKt.takeIfNotEmpty(this.LIZJ.getUserId());
        if (strTakeIfNotEmpty6 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "kol_id", strTakeIfNotEmpty6);
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "fullscreen", Boolean.valueOf(this.LJIIIZ.getFullMode()));
        KtSafeMethodExtensionKt.safePut(jSONObject, "show_sku_panel", Integer.valueOf(this.LJIIIZ.getShowSkuPanel()));
        KtSafeMethodExtensionKt.safePut(jSONObject, "open_with_activity", Boolean.valueOf(this.LJIIIZ.getWrappedWithActivity()));
        Long lValueOf = Long.valueOf(this.LIZIZ.getPromotionSource());
        if (lValueOf.longValue() != SourceType.UNKNOWN.getType()) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "promotion_source", Long.valueOf(lValueOf.longValue()));
        }
        String str = this.LJIJ;
        if (str != null && (strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(str)) != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "ad_ui_control_params", strTakeIfNotEmpty2);
        }
        String str2 = this.LJIJI;
        if (str2 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2)) != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "domain_params", strTakeIfNotEmpty);
        }
        String eComEntranceForm = this.LJIIJJI.getEComEntranceForm();
        if (eComEntranceForm != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "ecom_entrance_form", eComEntranceForm);
        }
        if (this.LIZJ.getItemId() != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "item_id", this.LIZJ.getItemId());
        }
        String labelNameLive = this.LJIIJJI.getLabelNameLive();
        if (labelNameLive != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "label_name_live", labelNameLive);
        }
        String labelNameFromLive = this.LJIIJJI.getLabelNameFromLive();
        if (labelNameFromLive != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "label_name_from_live", labelNameFromLive);
        }
        String baseVerifiedCategory = this.LJIIJJI.getBaseVerifiedCategory();
        if (baseVerifiedCategory != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "base_verified_category", baseVerifiedCategory);
        }
        ECAdLogExtra eCAdLogExtra = this.LJ;
        if (eCAdLogExtra != null && (logExtra = eCAdLogExtra.getLogExtra()) != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "log_extra", logExtra);
        }
        ECAdLogExtra eCAdLogExtra2 = this.LJ;
        if (eCAdLogExtra2 != null && (creativeId = eCAdLogExtra2.getCreativeId()) != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "creative_id", creativeId);
        }
        ECAdLogExtra eCAdLogExtra3 = this.LJ;
        if (eCAdLogExtra3 != null && (adExtraData = eCAdLogExtra3.getAdExtraData()) != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "ad_extra_data", adExtraData);
        }
        String frameCovImage = this.LIZIZ.getFrameCovImage();
        if (frameCovImage != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "cover_image", frameCovImage);
        }
        ECUIParam eCUIParam = this.LJIILIIL;
        if (eCUIParam != null && (liveWindowRoomId = eCUIParam.getLiveWindowRoomId()) != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "live_window_room_id", liveWindowRoomId);
        }
        ECLubanData eCLubanData = this.LJIIJ;
        if (eCLubanData != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "is_luban", Boolean.valueOf(eCLubanData.isLuban()));
        }
        String v3EventsAdditions = this.LJIIJJI.getV3EventsAdditions();
        if (v3EventsAdditions != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "v3_events_additions", v3EventsAdditions);
        }
        ECUIParam eCUIParam2 = this.LJIILIIL;
        if (eCUIParam2 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "disable_live_window", Boolean.valueOf(eCUIParam2.getDisableLiveWindow()));
        }
        String str3 = this.LJIILLIIL;
        if (str3 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "user_addr_id", str3);
        }
        ECUIParam eCUIParam3 = this.LJIILIIL;
        if (eCUIParam3 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "small_window_mute", Boolean.valueOf(eCUIParam3.getMuteSmallWindow()));
        }
        ECUIParam eCUIParam4 = this.LJIILIIL;
        if (eCUIParam4 != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "small_window_priority", Boolean.valueOf(eCUIParam4.getVideoPriority()));
        }
        String channelId = this.LIZIZ.getChannelId();
        if (channelId != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "channel_id", channelId);
        }
        Integer channelType = this.LIZIZ.getChannelType();
        if (channelType != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "channel_type", Integer.valueOf(channelType.intValue()));
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "bcm", this.LJJIFFI);
        return jSONObject;
    }

    public final void LJIILJJIL() throws JSONException {
        String creativeId;
        JSONObject jSONObjectLJIJI;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        Long lLIZ;
        if (ECSettingKeys.getENABLE_ECOM_PDP_SCHEMA_REPORT()) {
            C0D0X.LIZJ("schema_parse", "start", null, false, null);
            ThreadUtilKt.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$start$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Object obj;
                    C335280CyR c335280CyR = new C335280CyR();
                    AnchorV3Starter anchorV3Starter = this.this$0;
                    Uri uri = anchorV3Starter.LJJI;
                    if (uri != null) {
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        c335280CyR.LIZIZ(string, anchorV3Starter.LJFF());
                    } else {
                        try {
                            String strLIZ = C335280CyR.LIZ(anchorV3Starter.LIZIZ, anchorV3Starter.LIZJ, anchorV3Starter.LIZLLL, anchorV3Starter.LJ, anchorV3Starter.LJII, anchorV3Starter.LJIIIZ, anchorV3Starter.LJIIJ, anchorV3Starter.LJIIJJI, anchorV3Starter.LJIIL, anchorV3Starter.LJIILIIL, anchorV3Starter.LJIILLIIL, anchorV3Starter.LJIJ, anchorV3Starter.LJIJI, anchorV3Starter.LJIJJLI, anchorV3Starter.LJIL, anchorV3Starter.LJJ, anchorV3Starter.LJJII, anchorV3Starter.LJJIIJ, anchorV3Starter.LJJIIJZLJL);
                            c335280CyR.LIZIZ(strLIZ, anchorV3Starter.LJFF());
                            Result.m1866constructorimpl(strLIZ);
                            obj = strLIZ;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.AnchorV3Starter$start$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            obj = objCreateFailure;
                        }
                        Result.m1865boximpl(obj);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILIIL().LJIIIZ.invoke();
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZLLL("Detail", LJFF());
        C335040Cy3.LIZ += 1.0f;
        C338520D8t.LIZ.getClass();
        InterfaceC338530D8u interfaceC338530D8uLIZ = C338520D8t.LIZ();
        String strOptString6 = null;
        if (interfaceC338530D8uLIZ != null) {
            this.LJJIJIIJI.LIZLLL = new C334970Cxw(interfaceC338530D8uLIZ);
        } else {
            interfaceC338530D8uLIZ = null;
        }
        this.LJJJI = interfaceC338530D8uLIZ;
        C335570Cyu c335570Cyu = this.LJJIIJ;
        if (c335570Cyu != null && (lLIZ = c335570Cyu.LIZ()) != null) {
            long jLongValue = lLIZ.longValue();
            InterfaceC338530D8u interfaceC338530D8u = this.LJJJI;
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZJ(jLongValue, "pre_page_click_start");
            }
        }
        C336000Czb c336000Czb = C336000Czb.LIZ;
        String key = LJFF();
        c336000Czb.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        LruCache<String, C336780D2b> lruCache = C336000Czb.LIZIZ;
        C336780D2b.LJJI.getClass();
        lruCache.put(key, new C336780D2b(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJLI, this.LJIL, this.LJJ, this.LJJI, this.LJII));
        if (BusinessSample.LJIIJJI()) {
            C2239081Cdb c2239081Cdb = C2239081Cdb.LIZ;
            C335290CyS.LIZ.getClass();
            JSONObject jSONObjectLIZ = C335270CyQ.LIZ(this);
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 7);
            c2239081Cdb.getClass();
            if (C2239081Cdb.LIZ(jSONObjectLIZ, aLambdaS944S0100000_7)) {
                return;
            }
        }
        PdpSliceRegister pdpSliceRegister = PdpSliceRegister.LIZ;
        Context context = this.LIZ;
        pdpSliceRegister.getClass();
        PdpSliceRegister.LIZ(context);
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context2 = this.LIZ;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context2);
        if (activityLIZ == null && (activityLIZ = ECAppInfoService.INSTANCE.getCurrentActivity()) == null) {
            C0D0X.LIZJ("schema_parse", "failed", "activity is null", true, null);
            return;
        }
        if (!this.LJIIIZ.getFullMode()) {
            C333630Cvm.LIZ.getClass();
            C333630Cvm.LIZ(activityLIZ);
            C333730Cvw.LIZ(activityLIZ);
            C334200Cwh.LIZIZ(activityLIZ);
        }
        LJIILIIL();
        LJIIJJI();
        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(this.LJI);
        if (jSONObjectLJIJI2 != null && (strOptString2 = jSONObjectLJIJI2.optString("share_content")) != null && Intrinsics.areEqual(strOptString2, "product_detail")) {
            JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(this.LJI);
            if (jSONObjectLJIJI3 != null) {
                strOptString3 = jSONObjectLJIJI3.optString("share_object");
            } else {
                strOptString3 = null;
            }
            JSONObject jSONObjectLJIJI4 = C337620D5h.LJIJI(this.LJI);
            if (jSONObjectLJIJI4 != null) {
                strOptString4 = jSONObjectLJIJI4.optString("share_previous_page");
            } else {
                strOptString4 = null;
            }
            JSONObject jSONObject = this.LJIIL;
            if (jSONObject != null) {
                strOptString5 = jSONObject.optString("enter_from", "");
            } else {
                strOptString5 = null;
            }
            if (Intrinsics.areEqual(strOptString3, "copy") && Intrinsics.areEqual(strOptString5, "new_h5_product_detail")) {
                C346720Dbn.LIZIZ.reportBack(strOptString2, strOptString3, false, C337620D5h.LJIJI(this.LJIIJJI.getEcomShareTrackParams()));
            }
            if (Intrinsics.areEqual(strOptString3, "qr_code") && Intrinsics.areEqual(strOptString4, "order_detail")) {
                C346720Dbn.LIZIZ.reportBack(strOptString2, strOptString3, false, C337620D5h.LJIJI(this.LJIIJJI.getEcomShareTrackParams()));
            }
            if (Intrinsics.areEqual(strOptString3, "share_to_story")) {
                IECAnchorV3HostService.DefaultImpls.reportBack$default(C346720Dbn.LIZIZ, strOptString2, strOptString3, true, null, 8, null);
            }
        }
        boolean z = C337110D3i.LIZ;
        final Context context3 = this.LIZ;
        if (C337110D3i.LIZ) {
            ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0D4H
                public CallbackRunnable _d_p;

                @Override // com.bytedance.android.ec.opt.asynctask.Task
                public final IReady policy() {
                    return Policy.Companion.get().startup();
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Context context4 = context3;
                    if (context4 != null) {
                        KevaSpAopHook.getSharedPreferences(context4, "js_kv_methods_20191113", 0);
                    }
                }
            });
        }
        C335480Cyl c335480CylLJIILIIL = ECProcessMonitor.LJIILIIL();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("enter_from", this.LJIIJJI.getEnterFrom());
        JSONObject jSONObjectLJIJI5 = C337620D5h.LJIJI(this.LJI);
        if (jSONObjectLJIJI5 != null) {
            String productSourcePage = this.LJIIJJI.getProductSourcePage();
            if (productSourcePage == null) {
                productSourcePage = jSONObjectLJIJI5.optString("product_source_page");
            }
            jSONObject2.put("product_source_page", productSourcePage);
            String moduleLabel = this.LJIIJJI.getModuleLabel();
            if (moduleLabel == null) {
                moduleLabel = jSONObjectLJIJI5.optString("module_label");
            }
            jSONObject2.put("module_label", moduleLabel);
            jSONObject2.put("store_type", jSONObjectLJIJI5.optString("store_type"));
        }
        ECAdLogExtra eCAdLogExtra = this.LJ;
        if (eCAdLogExtra != null) {
            creativeId = eCAdLogExtra.getCreativeId();
        } else {
            creativeId = null;
        }
        jSONObject2.put("creative_id", creativeId);
        if (ECSettingKeys.getECOM_TRAXEX_EVENT_SCHEMA()) {
            Uri uri = this.LJJI;
            if (uri != null) {
                KtSafeMethodExtensionKt.safePut(jSONObject2, "schema", ECProcessMonitor.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C280700Asb.LIZJ(uri))));
            } else {
                KtSafeMethodExtensionKt.safePut(jSONObject2, "schema", ECProcessMonitor.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ())));
            }
        }
        ActionRateListener.LIZJ(c335480CylLJIILIIL, jSONObject2, null, false, 6);
        if (ECExperiments.LJIIIZ()) {
            ECProcessMonitor.LJIILIIL().LIZIZ(new Pair<>("show_retry", ProfileManager.VERSION));
        }
        ECProcessMonitor.LJIILIIL().LIZLLL();
        String str = this.LJI;
        if (str != null) {
            jSONObjectLJIJI = C337620D5h.LJIJI(str);
        } else {
            jSONObjectLJIJI = null;
        }
        ECAdLogExtra eCAdLogExtra2 = this.LJ;
        if ((eCAdLogExtra2 != null && (strOptString = eCAdLogExtra2.getCreativeId()) != null) || (jSONObjectLJIJI != null && (strOptString = jSONObjectLJIJI.optString("creative_id")) != null)) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            if (jSONObjectLJIJI != null) {
                strOptString6 = jSONObjectLJIJI.optString("log_extra");
            }
            adLogUtils.getClass();
            AdLogUtils.LJIIJJI(strOptString, strOptString6);
        }
        this.LJJIJLIJ = Long.valueOf(System.currentTimeMillis());
        C0D0X.LIZJ("pre_check", "start", null, false, null);
        C335190CyI c335190CyI = new C335190CyI();
        c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!this.this$0.LIZJ()) {
                    AnchorV3Starter anchorV3Starter = this.this$0;
                    anchorV3Starter.getClass();
                    UIUtils.displayToast(anchorV3Starter.LIZ, C333640Cvn.LIZJ(R.string.__res_0x7f116154));
                    C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                    Context context4 = anchorV3Starter.LIZ;
                    c335400Cyd.getClass();
                    C335400Cyd.LJ(anchorV3Starter, null, null, context4);
                    anchorV3Starter.LJII();
                    C0D2Z c0d2z = this.this$0.LJJIZ;
                    if (c0d2z != null) {
                        c0d2z.LIZIZ(1, "invalid_params", null);
                    }
                    ECProcessMonitor.LIZ.getClass();
                    ECProcessMonitor.LJIILIIL().LJIIIIZZ(-2, null);
                    it.LIZIZ(false);
                    C333980CwL.LIZIZ("入参合法性检查失败");
                }
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                final AbstractC335230CyM action = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(action, "action");
                final AnchorV3Starter anchorV3Starter = this.this$0;
                Context context4 = anchorV3Starter.LIZ;
                boolean z2 = anchorV3Starter.LJIILJJIL;
                Function2<Activity, String, Unit> function2 = new Function2<Activity, String, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Activity activity, String str2) throws JSONException {
                        Activity activity2 = activity;
                        String extraMessage = str2;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
                        anchorV3Starter.LJJIJL = activity2;
                        ECProcessMonitor.LIZ.getClass();
                        ECProcessMonitor.LJIILIIL().LIZIZ(TuplesKt.to("status_message", extraMessage));
                        action.LIZIZ(true);
                        return Unit.INSTANCE;
                    }
                };
                final AnchorV3Starter anchorV3Starter2 = this.this$0;
                CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreatedWithErrorMessage(context4, z2, null, function2, new Function2<String, String, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) throws JSONException {
                        String errorMessage = str2;
                        String extraMessage = str3;
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
                        C335050Cy4 c335050Cy4 = new C335050Cy4();
                        c335050Cy4.a = "anchor_v3";
                        c335050Cy4.post(null, null);
                        C0D2Z c0d2z = anchorV3Starter2.LJJIZ;
                        if (c0d2z != null) {
                            c0d2z.LIZIZ(1, "invalid_activity", null);
                        }
                        ECProcessMonitor.LIZ.getClass();
                        ECProcessMonitor.LJIILIIL().LIZIZ(TuplesKt.to("status_message", extraMessage));
                        ECProcessMonitor.LJIILIIL().LJIIIIZZ(-3, errorMessage);
                        action.LIZIZ(false);
                        C333980CwL.LIZIZ("context检查失败");
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                String loginThemeId;
                final AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                LoginUtil loginUtil = LoginUtil.INSTANCE;
                Activity activity = this.this$0.LJJIJL;
                AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = null;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    activity = null;
                }
                String enterFrom = this.this$0.LJIIJJI.getEnterFrom();
                String enterMethod = this.this$0.LJIIJJI.getEnterMethod();
                Bundle bundle = new Bundle();
                IECMallHomepageService iECMallHomepageServiceLJFF = ECMallHomepageService.LJFF();
                if (iECMallHomepageServiceLJFF != null && (loginThemeId = iECMallHomepageServiceLJFF.getLoginThemeId()) != null) {
                    bundle.putString("themeId", loginThemeId);
                }
                AnchorV3PromotionRequestParam anchorV3PromotionRequestParam2 = this.this$0.LJJIJIIJIL;
                if (anchorV3PromotionRequestParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
                } else {
                    anchorV3PromotionRequestParam = anchorV3PromotionRequestParam2;
                }
                String ecomSceneId = anchorV3PromotionRequestParam.getEcomSceneId();
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$3.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        it.LIZIZ(true);
                        return Unit.INSTANCE;
                    }
                };
                ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(it, 164);
                loginUtil.getClass();
                LoginUtil.LIZIZ(activity, enterFrom, enterMethod, bundle, ecomSceneId, function0, aLambdaS838S0100000_7);
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) {
                String string;
                boolean zBooleanValue;
                AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV3Starter anchorV3Starter = this.this$0;
                C334970Cxw c334970Cxw = anchorV3Starter.LJJIJIIJI.LIZLLL;
                if (c334970Cxw != null) {
                    Integer num = (Integer) anchorV3Starter.LJJIJ.getValue();
                    String string2 = null;
                    if (num != null) {
                        string = num.toString();
                    } else {
                        string = null;
                    }
                    boolean fullMode = anchorV3Starter.LJIIIZ.getFullMode();
                    Boolean bool = anchorV3Starter.LJIIZILJ;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = anchorV3Starter.LJJIJIIJIL;
                    if (anchorV3PromotionRequestParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
                        anchorV3PromotionRequestParam = null;
                    }
                    boolean zFromLive = anchorV3PromotionRequestParam.fromLive();
                    IEntranceInfo iEntranceInfo = anchorV3Starter.LJJIJIL;
                    if (iEntranceInfo != null) {
                        string2 = iEntranceInfo.getString("source_method");
                    }
                    c334970Cxw.LJFF(string, string2, anchorV3Starter.LIZIZ(), fullMode, zBooleanValue, zFromLive, C335550Cys.LIZ(anchorV3Starter.LJIIJJI));
                }
                C334970Cxw c334970Cxw2 = anchorV3Starter.LJJIJIIJI.LIZLLL;
                if (c334970Cxw2 != null) {
                    c334970Cxw2.LIZIZ.LIZ = System.currentTimeMillis();
                    c334970Cxw2.LIZ.LIZ("initial");
                }
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZ(new Function1<AbstractC335230CyM, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$startDirectly$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC335230CyM abstractC335230CyM) throws JSONException {
                String productId;
                String promotionId;
                String productPreInfo;
                String headerConfig;
                boolean fullMode;
                AbstractC335230CyM it = abstractC335230CyM;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV3Starter anchorV3Starter = this.this$0;
                C334280Cwp c334280Cwp = anchorV3Starter.LJJIJIIJI;
                InterfaceC328340CnF interfaceC328340CnF = c334280Cwp.LIZJ;
                if (interfaceC328340CnF != null) {
                    C334970Cxw c334970Cxw = c334280Cwp.LIZLLL;
                    AnchorV3PromotionRequestParam requestParam = anchorV3Starter.LJJIJIIJIL;
                    String clientAbsJStr = null;
                    if (requestParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mReqParam");
                        requestParam = null;
                    }
                    String str2 = this.this$0.LJJIIJZLJL;
                    Intrinsics.checkNotNullParameter(requestParam, "requestParam");
                    V4ServerParams v4ServerParams = requestParam.getV4ServerParams();
                    if (v4ServerParams != null) {
                        productId = v4ServerParams.getProductId();
                        promotionId = v4ServerParams.getPromotionId();
                        productPreInfo = v4ServerParams.getProductPreInfo();
                        headerConfig = v4ServerParams.getHeaderConfig();
                    } else {
                        productId = null;
                        promotionId = null;
                        productPreInfo = null;
                        headerConfig = null;
                    }
                    String cachedEcomScenedId = requestParam.getCachedEcomScenedId();
                    boolean zIsShortScreen = false;
                    if (v4ServerParams != null) {
                        fullMode = v4ServerParams.getFullMode();
                        zIsShortScreen = v4ServerParams.isShortScreen();
                    } else {
                        fullMode = false;
                    }
                    if (v4ServerParams != null) {
                        clientAbsJStr = v4ServerParams.getClientAbsJStr();
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("channel_id", requestParam.getChannelId());
                    jSONObject3.put("channel_type", requestParam.getChannelType());
                    interfaceC328340CnF.LIZJ(c334970Cxw, new C335070Cy6(productId, promotionId, productPreInfo, headerConfig, cachedEcomScenedId, fullMode, zIsShortScreen, clientAbsJStr, jSONObject3, str2));
                }
                C328490CnU c328490CnU = C328490CnU.LIZ;
                Boolean bool = Boolean.FALSE;
                c328490CnU.getClass();
                if (C328490CnU.LIZ(bool)) {
                    this.this$0.LJIIIZ();
                    Uri uri2 = this.this$0.LJJI;
                    InterfaceC335820CzJ interfaceC335820CzJ = (InterfaceC335820CzJ) ECSdk.INSTANCE.getService(InterfaceC335820CzJ.class);
                    if (interfaceC335820CzJ != null) {
                        interfaceC335820CzJ.LIZ(uri2);
                    }
                    this.this$0.LIZLLL();
                    this.this$0.LJIIL();
                } else {
                    this.this$0.LIZLLL();
                    this.this$0.LJIIL();
                    this.this$0.LJIIIZ();
                }
                return Unit.INSTANCE;
            }
        });
        c335190CyI.LIZJ();
        Runnable runnable = new Runnable() { // from class: X.0Cyr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C338520D8t c338520D8t = C338520D8t.LIZ;
                JSONObject jSONObjectLIZ2 = this.a.LIZ();
                c338520D8t.getClass();
                IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                if (iECMonitorService != null) {
                    iECMonitorService.monitorEvent("ec_perf_page_start_product_detail", jSONObjectLIZ2, null, null);
                }
            }
        };
        if (C337140D3l.LIZLLL()) {
            ((ArrayList) this.LJJIIZ).add(runnable);
        } else {
            runnable.run();
        }
        if (C337140D3l.LIZLLL()) {
            ThreadUtilKt.LIZIZ(new ALambdaS838S0100000_7(this, 163));
        }
        boolean z2 = PdpMessageOpt.LIZ;
        PdpMessageOpt.LJ(LJFF(), this.LJIIIZ.getFullMode());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(100:0|2|(1:4)(1:161)|5|(3:7|(1:160)(1:11)|12)|13|(3:15|(1:159)(1:19)|20)|21|(3:23|(1:25)(1:158)|26)|27|(2:33|(1:157))|37|(1:43)|44|(1:46)|47|(1:57)|58|(3:60|(1:62)(1:154)|63)|64|(1:68)|69|(1:71)(1:153)|72|(1:74)|75|(2:77|(2:146|(1:148)(1:152))(4:79|(1:81)(1:145)|82|(0)))(2:149|(1:151)(0))|84|(1:144)|88|(1:143)(1:92)|93|(1:97)|98|(1:100)(1:142)|101|(64:103|(1:105)|106|(1:108)|109|(1:111)(1:139)|112|(1:114)(1:138)|115|(1:117)(1:137)|118|(1:120)(1:136)|121|(1:123)(1:135)|124|(1:126)(1:134)|127|(1:165)(2:131|(1:166)(1:164))|167|(1:169)(1:234)|170|(1:233)(1:174)|175|(1:177)(1:232)|178|(1:180)(1:231)|181|(1:183)(1:230)|184|(1:186)(1:229)|187|(1:189)(1:228)|190|(1:227)|196|(1:198)(1:226)|199|(1:201)(1:225)|202|(1:224)(1:206)|207|(1:223)(1:211)|212|(1:214)(1:222)|215|(1:217)(1:221)|218|(1:220)(1:235)|266|236|242|(1:244)|245|(1:247)(1:265)|248|(1:250)|251|(1:253)(1:264)|254|(1:256)(1:263)|257|(1:259)(1:262)|260|261)(1:140)|141|106|(0)|109|(0)(0)|112|(0)(0)|115|(0)(0)|118|(0)(0)|121|(0)(0)|124|(0)(0)|127|(2:129|165)(0)|167|(0)(0)|170|(2:172|233)(0)|175|(0)(0)|178|(0)(0)|181|(0)(0)|184|(0)(0)|187|(0)(0)|190|(2:192|227)(0)|196|(0)(0)|199|(0)(0)|202|(2:204|224)(0)|207|(2:209|223)(0)|212|(0)(0)|215|(0)(0)|218|(0)(0)|266|236|242|(0)|245|(0)(0)|248|(0)|251|(0)(0)|254|(0)(0)|257|(0)(0)|260|261) */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x05d5, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05d6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.a.sh.anc.anc122", "natcon10fla4", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = kotlin.ResultKt.createFailure(r6);
        kotlin.Result.m1866constructorimpl(r1);
        r1 = kotlin.Result.m1869exceptionOrNullimpl(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x05ea, code lost:
    
        if (r1 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x05ec, code lost:
    
        com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x05ef, code lost:
    
        r76 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            Method dump skipped, instructions count: 1742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.AnchorV3Starter.LIZJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x034a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.AnchorV3Starter.LIZLLL():void");
    }

    public static Map LJIIIIZZ(Context context, Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0CPF c0cpf = (C0CPF) it.next();
            String strLIZIZ = C318500CTt.LIZIZ(context, c0cpf);
            if (strLIZIZ != null) {
                linkedHashMap.put(c0cpf.LIZ, strLIZIZ);
            }
        }
        return linkedHashMap;
    }

    public static final class Companion {
        public static void LIZ(Activity activity, CommonMeta commonMeta, final Function1 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (commonMeta == null || activity == null) {
                return;
            }
            if (!SourceType.Companion.isSelfGood(commonMeta.getPromotionSource())) {
                callback.invoke(Boolean.TRUE);
                return;
            }
            AuthUtils authUtils = AuthUtils.LIZ;
            long promotionSource = commonMeta.getPromotionSource();
            Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$Companion$checkLawInAnchorV4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                    boolean zBooleanValue = bool.booleanValue();
                    bool2.booleanValue();
                    callback.invoke(Boolean.valueOf(zBooleanValue));
                    return Unit.INSTANCE;
                }
            };
            authUtils.getClass();
            AuthUtils.LIZ(activity, promotionSource, null, function2);
        }

        public static AnchorV3Starter LIZIZ(Context context, PDPRequired pdpRequired, PDPOptional pdpOptional, final PDPResult pDPResult) {
            ECAdLogExtra eCAdLogExtra;
            ECBoltParam eCBoltParam;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            boolean zBooleanValue;
            boolean zBooleanValue2;
            boolean zBooleanValue3;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            String recommendInfo;
            String requestId;
            String labelNameLive;
            String transitionTrackerData;
            boolean zBooleanValue4;
            boolean zBooleanValue5;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pdpRequired, "pdpRequired");
            Intrinsics.checkNotNullParameter(pdpOptional, "pdpOptional");
            String promotionId = pdpRequired.getPromotionId();
            String productId = pdpOptional.getProductId();
            String rankId = pdpOptional.getRankId();
            String frameCovImage = pdpOptional.getFrameCovImage();
            String shopId = pdpOptional.getShopId();
            Integer channelType = pdpOptional.getChannelType();
            int iIntValue = 0;
            ECProductInfo eCProductInfo = new ECProductInfo(promotionId, productId, rankId, null, 0L, null, frameCovImage, shopId, SourceType.UNKNOWN.getType(), 1, null, 0, 0L, null, null, null, null, pdpOptional.getChannelId(), channelType, Boolean.FALSE, null, null, Boolean.FALSE);
            String itemId = pdpOptional.getItemId();
            String authorId = pdpOptional.getAuthorId();
            String str = "";
            if (authorId == null) {
                authorId = "";
            }
            String secAuthorId = pdpOptional.getSecAuthorId();
            if (secAuthorId == null) {
                secAuthorId = "";
            }
            String whichAccount = null;
            String labelNameFromLive = null;
            String baseVerifiedCategory = null;
            String threeDLogData = null;
            ECAwemeItemInfo eCAwemeItemInfo = new ECAwemeItemInfo(itemId, authorId, secAuthorId, pdpOptional.getFollowStatus(), false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false);
            JSONObject metaParam = pdpOptional.getMetaParam();
            if (metaParam == null) {
                metaParam = new JSONObject();
            }
            if (StringUtilKt.isNotNullOrEmpty(pdpOptional.getCreativeId()) && StringUtilKt.isNotNullOrEmpty(pdpOptional.getLogExtra())) {
                String creativeId = pdpOptional.getCreativeId();
                if (creativeId == null) {
                    creativeId = "";
                }
                String logExtra = pdpOptional.getLogExtra();
                if (logExtra == null) {
                    logExtra = "";
                }
                String adExtraData = pdpOptional.getAdExtraData();
                if (adExtraData == null) {
                    adExtraData = "";
                }
                String itemId2 = pdpOptional.getItemId();
                if (itemId2 == null) {
                    itemId2 = "";
                }
                eCAdLogExtra = new ECAdLogExtra(creativeId, logExtra, adExtraData, itemId2);
            } else {
                eCAdLogExtra = null;
            }
            if (!StringUtilKt.isNotNullOrEmpty(pdpOptional.getActivityId()) && !StringUtilKt.isNotNullOrEmpty(pdpOptional.getNewSourceId())) {
                eCBoltParam = null;
            } else {
                eCBoltParam = new ECBoltParam(pdpOptional.getActivityId(), pdpOptional.getNewSourceId());
            }
            JSONObject entranceInfo = pdpOptional.getEntranceInfo();
            if (entranceInfo != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(entranceInfo);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            String sourceBtmToken = pdpOptional.getSourceBtmToken();
            Boolean fullMode = pdpOptional.getFullMode();
            if (fullMode != null) {
                zBooleanValue = fullMode.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Integer showSkuPanel = pdpOptional.getShowSkuPanel();
            if (showSkuPanel != null) {
                iIntValue = showSkuPanel.intValue();
            }
            Boolean asyncInflate = pdpOptional.getAsyncInflate();
            if (asyncInflate != null) {
                zBooleanValue2 = asyncInflate.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            ECProductDetailPageShowStyle eCProductDetailPageShowStyle = new ECProductDetailPageShowStyle(zBooleanValue, false, iIntValue, zBooleanValue2);
            Boolean boolIsLuban = pdpOptional.isLuban();
            if (boolIsLuban != null) {
                zBooleanValue3 = boolIsLuban.booleanValue();
            } else {
                zBooleanValue3 = false;
            }
            ECLubanData eCLubanData = new ECLubanData(zBooleanValue3, pdpOptional.getPageId(), pdpOptional.getSourceType(), pdpOptional.getQianchuanAB());
            String enterFrom = pdpRequired.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            String enterMethod = pdpOptional.getEnterMethod();
            if (enterMethod != null) {
                str = enterMethod;
            }
            String eComEntranceForm = pdpOptional.getEComEntranceForm();
            JSONObject v3EventsAdditions = pdpOptional.getV3EventsAdditions();
            if (v3EventsAdditions != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(v3EventsAdditions);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            PDPPassThough pdpPassThough = pdpOptional.getPdpPassThough();
            if (pdpPassThough != null) {
                whichAccount = pdpPassThough.getWhichAccount();
            }
            PDPPassThough pdpPassThough2 = pdpOptional.getPdpPassThough();
            if (pdpPassThough2 != null) {
                recommendInfo = pdpPassThough2.getRecommendInfo();
            } else {
                recommendInfo = null;
            }
            PDPPassThough pdpPassThough3 = pdpOptional.getPdpPassThough();
            if (pdpPassThough3 != null) {
                requestId = pdpPassThough3.getRequestId();
            } else {
                requestId = null;
            }
            String productSourcePage = pdpOptional.getProductSourcePage();
            String moduleLabel = pdpOptional.getModuleLabel();
            PDPPassThough pdpPassThough4 = pdpOptional.getPdpPassThough();
            if (pdpPassThough4 != null) {
                labelNameFromLive = pdpPassThough4.getLabelNameFromLive();
            }
            PDPPassThough pdpPassThough5 = pdpOptional.getPdpPassThough();
            if (pdpPassThough5 != null) {
                baseVerifiedCategory = pdpPassThough5.getBaseVerifiedCategory();
            }
            PDPPassThough pdpPassThough6 = pdpOptional.getPdpPassThough();
            if (pdpPassThough6 != null) {
                labelNameLive = pdpPassThough6.getLabelNameLive();
            } else {
                labelNameLive = null;
            }
            PDPPassThough pdpPassThough7 = pdpOptional.getPdpPassThough();
            if (pdpPassThough7 != null) {
                transitionTrackerData = pdpPassThough7.getTransitionTrackerData();
            } else {
                transitionTrackerData = null;
            }
            PDPPassThough pdpPassThough8 = pdpOptional.getPdpPassThough();
            if (pdpPassThough8 != null) {
                threeDLogData = pdpPassThough8.getThreeDLogData();
            }
            ECLogExtraData eCLogExtraData = new ECLogExtraData(enterFrom, str, eComEntranceForm, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, whichAccount, recommendInfo, requestId, productSourcePage, moduleLabel, labelNameFromLive, baseVerifiedCategory, labelNameLive, transitionTrackerData, threeDLogData, null, null, null, null);
            JSONObject requestAdditions = pdpOptional.getRequestAdditions();
            Boolean disableLiveWindow = pdpOptional.getDisableLiveWindow();
            if (disableLiveWindow != null) {
                zBooleanValue4 = disableLiveWindow.booleanValue();
            } else {
                zBooleanValue4 = false;
            }
            ECUIParam eCUIParam = new ECUIParam(null, zBooleanValue4, false, pdpOptional.getActionType(), null, pdpOptional.getIconType(), pdpOptional.getLiveWindowRoomId(), null, null, null, null, pdpOptional.getPanelHeight(), null, pdpOptional.getMuteSmallWindow(), pdpOptional.getVideoPriority(), null, null, pdpOptional.getFractionListenerId(), null, null, null, pdpOptional.getPanelHeightPercent(), null, null, null, false, false, false, null);
            Boolean activityWillFinish = pdpOptional.getActivityWillFinish();
            if (activityWillFinish != null) {
                zBooleanValue5 = activityWillFinish.booleanValue();
            } else {
                zBooleanValue5 = false;
            }
            return new AnchorV3Starter(context, eCProductInfo, eCAwemeItemInfo, metaParam, eCAdLogExtra, eCBoltParam, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, sourceBtmToken, null, eCProductDetailPageShowStyle, eCLubanData, eCLogExtraData, requestAdditions, eCUIParam, zBooleanValue5, pdpOptional.getRoomId(), pdpOptional.getAddressId(), pdpOptional.getFromVideo(), pdpOptional.getAdUiControlParams(), pdpOptional.getDomainParams(), new IVideoZoomController() { // from class: X.0D2a
                @Override // com.bytedance.android.shopping.api.IVideoZoomController
                public final void zoomVideo(int i, int i2) {
                    PDPResult pDPResult2 = pDPResult;
                    if (pDPResult2 != null) {
                        pDPResult2.zoomVideo(i, i2);
                    }
                }
            }, pdpOptional.getMaskColor(), null, pdpOptional.getAdLogParams(), null, null, null, null, null, null, 1061159168);
        }
    }

    public AnchorV3Starter(Context context, ECProductInfo productInfo, ECAwemeItemInfo awemeInfo, JSONObject metaParam, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str, String str2, String str3, ECProductDetailPageShowStyle detailPageStyle, ECLubanData eCLubanData, ECLogExtraData logExtraData, JSONObject jSONObject, ECUIParam eCUIParam, boolean z, String str4, String str5, Boolean bool, String str6, String str7, IVideoZoomController iVideoZoomController, String str8, ECShareFission eCShareFission, ECAdLogParams eCAdLogParams, Uri uri, String str9, String str10, Boolean bool2, C335570Cyu c335570Cyu, String str11, int i) {
        JSONObject jSONObject2 = jSONObject;
        ECLubanData eCLubanData2 = eCLubanData;
        String str12 = str3;
        String str13 = str2;
        String str14 = str;
        ECBoltParam eCBoltParam2 = eCBoltParam;
        String str15 = str11;
        C335570Cyu c335570Cyu2 = c335570Cyu;
        String str16 = str10;
        String str17 = str9;
        ECAdLogParams eCAdLogParams2 = eCAdLogParams;
        ECShareFission eCShareFission2 = eCShareFission;
        String str18 = str8;
        IVideoZoomController iVideoZoomController2 = iVideoZoomController;
        String str19 = str7;
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str20 = str5;
        String str21 = str4;
        String str22 = str6;
        Uri uri2 = uri;
        ECUIParam eCUIParam2 = eCUIParam;
        ECAdLogExtra eCAdLogExtra2 = (i & 16) != 0 ? null : eCAdLogExtra;
        eCBoltParam2 = (i & 32) != 0 ? null : eCBoltParam2;
        str14 = (i & 64) != 0 ? null : str14;
        str13 = (i & 128) != 0 ? null : str13;
        str12 = (i & 256) != 0 ? null : str12;
        eCLubanData2 = (i & 1024) != 0 ? null : eCLubanData2;
        jSONObject2 = (i & 4096) != 0 ? null : jSONObject2;
        eCUIParam2 = (i & 8192) != 0 ? null : eCUIParam2;
        str21 = (32768 & i) != 0 ? null : str21;
        str20 = (65536 & i) != 0 ? null : str20;
        bool3 = (131072 & i) != 0 ? null : bool3;
        str22 = (262144 & i) != 0 ? null : str22;
        str19 = (524288 & i) != 0 ? null : str19;
        iVideoZoomController2 = (1048576 & i) != 0 ? null : iVideoZoomController2;
        str18 = (2097152 & i) != 0 ? null : str18;
        eCShareFission2 = (4194304 & i) != 0 ? null : eCShareFission2;
        eCAdLogParams2 = (8388608 & i) != 0 ? null : eCAdLogParams2;
        uri2 = (16777216 & i) != 0 ? null : uri2;
        str17 = (33554432 & i) != 0 ? null : str17;
        str16 = (67108864 & i) != 0 ? null : str16;
        bool4 = (134217728 & i) != 0 ? Boolean.FALSE : bool4;
        c335570Cyu2 = (268435456 & i) != 0 ? null : c335570Cyu2;
        str15 = (i & 536870912) != 0 ? null : str15;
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
        this.LJ = eCAdLogExtra2;
        this.LJFF = eCBoltParam2;
        this.LJI = str14;
        this.LJII = str13;
        this.LJIIIIZZ = str12;
        this.LJIIIZ = detailPageStyle;
        this.LJIIJ = eCLubanData2;
        this.LJIIJJI = logExtraData;
        this.LJIIL = jSONObject2;
        this.LJIILIIL = eCUIParam2;
        this.LJIILJJIL = z;
        this.LJIILL = str21;
        this.LJIILLIIL = str20;
        this.LJIIZILJ = bool3;
        this.LJIJ = str22;
        this.LJIJI = str19;
        this.LJIJJ = iVideoZoomController2;
        this.LJIJJLI = str18;
        this.LJIL = eCShareFission2;
        this.LJJ = eCAdLogParams2;
        this.LJJI = uri2;
        this.LJJIFFI = str17;
        this.LJJII = str16;
        this.LJJIII = bool4;
        this.LJJIIJ = c335570Cyu2;
        this.LJJIIJZLJL = str15;
        this.LJJIIZ = new ArrayList();
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy((AnchorV3Starter$sessionId$2) new Function0<String>() { // from class: com.bytedance.android.shopping.anchorv3.AnchorV3Starter$sessionId$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                C331610CsW.LIZ.getClass();
                return C331610CsW.LIZ();
            }
        });
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, BalanceExecutionNormalLow.ID));
        C334280Cwp c334280Cwp = new C334280Cwp(0);
        if (C334320Cwt.LJII) {
            c334280Cwp.LIZJ = new PdpPreloadController();
        }
        this.LJJIJIIJI = c334280Cwp;
        PdpSliceRegister.LIZ.getClass();
        SlcOsUtils.executeOnUIThread(new PdpSliceRegister$register$1());
        PdpSliceRegister.LIZ(context);
    }
}
