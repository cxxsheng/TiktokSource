package com.ss.android.ugc.aweme.discover.commodity.holder.selects;

import X.C0YH5;
import X.C0YHI;
import X.C0YHK;
import X.C0YHL;
import X.C0YI8;
import X.C0YN2;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1189850gxY;
import X.C2226908hE;
import X.C875640YGp;
import X.C876370YJk;
import X.C938603ev;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.models.SearchShoppingModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.CommonText;
import com.ss.android.ugc.aweme.discover.model.MainImageTag;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SchemaReportMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.settings.EcomSearchEntranceInfoSettings;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class BaseEquateAdapter<T> extends BaseAdapter<T> {
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 287));

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        int i;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        C0YHK c0yhk = (C0YHK) this.x.getValue();
        c0yhk.getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            i = 1;
            if (linearLayoutManager.getOrientation() == 1) {
                i = 0;
            }
        } else {
            i = -1;
        }
        c0yhk.LJI = i;
        c0yhk.LJFF = new WeakReference<>(recyclerView);
        recyclerView.removeItemDecoration(c0yhk.LJII);
        recyclerView.addItemDecoration(c0yhk.LJII);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<T> list) {
        int size;
        RecyclerView recyclerView;
        int paddingTop;
        int paddingBottom;
        super.setData(list);
        C0YHK c0yhk = (C0YHK) this.x.getValue();
        int i = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (c0yhk.LJI != -1 && size > 0) {
            int i2 = c0yhk.LIZJ;
            if (i2 != -1 && size > i2) {
                c0yhk.LJ = false;
                return;
            }
            c0yhk.LJ = true;
            WeakReference<RecyclerView> weakReference = c0yhk.LJFF;
            if (weakReference != null && (recyclerView = weakReference.get()) != null) {
                if (c0yhk.LJI == 1) {
                    paddingTop = recyclerView.getPaddingLeft();
                    paddingBottom = recyclerView.getPaddingRight();
                } else {
                    paddingTop = recyclerView.getPaddingTop();
                    paddingBottom = recyclerView.getPaddingBottom();
                }
                i = 0 + paddingTop + paddingBottom;
            }
            c0yhk.LIZLLL = ((c0yhk.LIZ - i) - (c0yhk.LIZIZ * (size - 1))) / size;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        C0YHL c0yhl;
        int iIntValue;
        RecyclerView recyclerView;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iCoerceAtMost;
        C0YHL c0yhl2;
        final C0YHI c0yhi;
        String text;
        float fFloatValue;
        String text2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C2226908hE c2226908hE;
        long width;
        long height;
        IECImageXService iECImageXService;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C0YH5 c0yh5 = (C0YH5) this;
        if ((viewHolder instanceof C0YHI) && (c0yhi = (C0YHI) viewHolder) != null) {
            C0YI8 c0yi8 = ItemMobParam.LJLIL;
            ItemMobParam itemMobParam = c0yh5.A;
            c0yi8.getClass();
            c0yhi.LJJII(C0YI8.LIZ(itemMobParam));
            T t2 = c0yh5.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
            final Commodity commodity = (Commodity) t2;
            final C875640YGp bindParams = c0yh5.z;
            Integer numValueOf = Integer.valueOf((int) ((c0yh5.y - (c0yh5.B * 2.0f)) / 3));
            Intrinsics.checkNotNullParameter(commodity, "commodity");
            Intrinsics.checkNotNullParameter(bindParams, "bindParams");
            c0yhi.f2574m = bindParams;
            if (bindParams.LIZJ) {
                View itemView = c0yhi.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                C0YN2.LJIIJ(itemView, 10, true, true, true, true);
            } else {
                View itemView2 = c0yhi.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                C0YN2.LJIIJ(itemView2, 0, true, true, true, true);
            }
            String image = commodity.getImage();
            if (ABManager.getInstance().getIntValue(true, "ecom_search_native_image_mob_opt", 31744, 0) == 1) {
                if (image != null && (iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class)) != null) {
                    iECImageXService.bindByImageX(c0yhi.i, null, image, "ec_search", "srp_user_card_product_cover", new HashMap<>(), null);
                }
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(image, CollectionsKt__CollectionsJVMKt.listOf(image)));
                lightenImageRequestBuilderLoad.callerId("SearchShopWindowViewHolder");
                lightenImageRequestBuilderLoad.into(c0yhi.i);
                lightenImageRequestBuilderLoad.display();
            }
            SmartImageView smartImageView = c0yhi.l;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            MainImageTag mainImageTag = commodity.getMainImageTag();
            if (mainImageTag != null) {
                SmartImageView smartImageView2 = c0yhi.l;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(0);
                }
                SearchCommodityTagInfo newProduct = mainImageTag.getNewProduct();
                if (newProduct == null) {
                    c2226908hE = null;
                    width = 28;
                    height = 18;
                } else {
                    c2226908hE = new C2226908hE(newProduct.getIcon(), newProduct.getUrlList());
                    width = newProduct.getWidth();
                    height = newProduct.getHeight();
                }
                SmartImageView smartImageView3 = c0yhi.l;
                if (smartImageView3 != null) {
                    ViewGroup.LayoutParams layoutParams = smartImageView3.getLayoutParams();
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE);
                    float f = width;
                    float f2 = height;
                    lightenImageRequestBuilderLoad2.resize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    lightenImageRequestBuilderLoad2.into(smartImageView3);
                    lightenImageRequestBuilderLoad2.display();
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams);
                }
            }
            int price = (int) commodity.getPrice();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0yhi.itemView.getContext(), R.color.ConstTextInverse);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0yhi.itemView.getContext(), R.color.__res_0x7f0624d2);
            c0yhi.j.setTextTypeFace(C1189850gxY.LIZ(c0yhi.getContext(), LivePhotoEditExperiments.DEFAULT));
            c0yhi.j.LJ(9.0f, 12.0f, 12.0f, price, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, true);
            c0yhi.j.setNeedVerticalCenter(true);
            c0yhi.j.LJIIIIZZ(10.0f, 10.0f);
            c0yhi.j.setVisibility(0);
            if (commodity.getPriceStyle() == 1) {
                c0yhi.j.setBackgroundResource(R.drawable.__res_0x7f0853e4);
                c0yhi.j.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
                ViewGroup.LayoutParams layoutParams2 = c0yhi.j.getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.setMargins(DuxUnitExtensionKt.dp2px(4), 0, 0, DuxUnitExtensionKt.dp2px(4));
                }
                c0yhi.j.LJIIIZ(0, c0yhi.n);
                c0yhi.j.LJFF((int) DuxUnitExtensionKt.dp2px(0.5f));
            }
            if (commodity.getStrongPriceSuffix() != null) {
                CommonText strongPriceSuffix = commodity.getStrongPriceSuffix();
                if (strongPriceSuffix != null) {
                    text = strongPriceSuffix.getText();
                } else {
                    text = null;
                }
                c0yhi.j.LJI(null, text);
                float priceWidth = c0yhi.j.getPriceWidth() + C938603ev.LIZ(4) + (C938603ev.LIZ(4) * 2);
                Float suffixWidth = c0yhi.j.getSuffixWidth();
                if (suffixWidth != null) {
                    fFloatValue = suffixWidth.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                float f3 = priceWidth + fFloatValue + c0yhi.n;
                CommonText strongPriceSuffix2 = commodity.getStrongPriceSuffix();
                if (strongPriceSuffix2 != null) {
                    text2 = strongPriceSuffix2.getText();
                } else {
                    text2 = null;
                }
                c0yhi.o = text2;
                if (numValueOf != null && ((int) f3) <= numValueOf.intValue()) {
                    DmtTextView dmtTextView = c0yhi.j.q;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(0);
                    }
                    c0yhi.j.LJII(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    PriceWithExtraInfoTextView priceWithExtraInfoTextView = c0yhi.j;
                    Typeface DEFAULT = Typeface.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                    priceWithExtraInfoTextView.setExtraTypeFace(DEFAULT);
                } else {
                    DmtTextView dmtTextView2 = c0yhi.j.q;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(8);
                    }
                    c0yhi.o = null;
                }
            } else {
                DmtTextView dmtTextView3 = c0yhi.j.q;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(8);
                }
            }
            View itemView3 = c0yhi.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
            if (C876370YJk.LIZIZ(itemView3, null)) {
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(c0yhi.v2(i), null);
                btmItemBuilder.withPageFinder(PageFinder.via(c0yhi.h));
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("type", "child_product");
                BcmExtKt.setDescription(btmItemBuilder, bcmParams);
                String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                C1027860ckH c1027860ckH = new C1027860ckH();
                c1027860ckH.LJIIL = Long.valueOf(commodity.getCommodityType());
                c1027860ckH.LJIIJJI = commodity.getGid();
                c1027860ckH.LJIILJJIL = "ec_recommend";
                c1027860ckH.LJIILIIL = c0yhi.w2();
                c1027860ckH.LJ = c0yhi.w2();
                c1027860ckH.LJIJ = c0yhi.LJJJIL().LJFF;
                c1027860ckH.LJIIZILJ = c0yhi.x2();
                c1027860ckH.LJJIIJ = bindParams.LIZ;
                c1027860ckH.LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0yhi.t2(commodity));
                c1027860ckH.LJJII = commodity.getGid();
                c1027860ckH.LJJLIL = strObtainEventBtmParams;
                c1027860ckH.LJJLJ = "show_product";
                c1027860ckH.LJJLJLI = "product";
                c0yhi.s2(commodity, c1027860ckH);
                iCommerceServiceLIZIZ.logCommerceEvents("show_product", c1027860ckH);
            }
            View itemView4 = c0yhi.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
            Object obj = null;
            if (C876370YJk.LIZ(itemView4, null)) {
                Pair[] pairArr = new Pair[21];
                pairArr[0] = TuplesKt.to("commodity_type", Long.valueOf(commodity.getCommodityType()));
                pairArr[1] = TuplesKt.to("commodity_id", commodity.getGid());
                pairArr[2] = TuplesKt.to("carrier_type", "ec_recommend");
                pairArr[3] = TuplesKt.to("source_page", c0yhi.w2());
                pairArr[4] = TuplesKt.to("enter_from", c0yhi.w2());
                pairArr[5] = TuplesKt.to("search_keyword", c0yhi.LJJJIL().LJFF);
                pairArr[6] = TuplesKt.to("entrance_info", c0yhi.x2());
                pairArr[7] = TuplesKt.to("ecom_entrance_form", bindParams.LIZ);
                pairArr[8] = TuplesKt.to("carrier_source", c0yhi.w2());
                pairArr[9] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                pairArr[10] = TuplesKt.to("with_coupon", "0");
                pairArr[11] = TuplesKt.to("auto_coupon", "0");
                pairArr[12] = TuplesKt.to("source_method", bindParams.LIZ);
                pairArr[13] = TuplesKt.to("product_label", LiveAudienceAvatarConfig.DEFAULT);
                pairArr[14] = TuplesKt.to("with_link", "0");
                pairArr[15] = TuplesKt.to("data_type", "commerce_data");
                pairArr[16] = TuplesKt.to("virtual_commodity_flag", "0");
                String str = "";
                pairArr[17] = TuplesKt.to("next_page", "");
                Map<String, Object> extraInfoMap = commodity.getExtraInfoMap();
                if (extraInfoMap != null) {
                    obj = extraInfoMap.get("from_algorithm");
                }
                pairArr[18] = TuplesKt.to("from_algorithm", obj);
                pairArr[19] = TuplesKt.to("price_info", c0yhi.o);
                pairArr[20] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0yhi.t2(commodity)));
                Map<? extends String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                String gid = commodity.getGid();
                if (gid != null) {
                    str = gid;
                }
                SearchShoppingModel searchShoppingModel = new SearchShoppingModel(str, 0, "product", 1);
                searchShoppingModel.getExtraInfo().putAll(mapMutableMapOf);
                BstBindBuilder bstBindBuilder = new BstBindBuilder();
                bstBindBuilder.setView(c0yhi.itemView);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c70791.d02042_i");
                sb.append(c0yhi.LJJJIL().LJIIZILJ + 1);
                sb.append("_i");
                sb.append(i + 1);
                bstBindBuilder.setBtm(StringBuilderCache.release(sb));
                bstBindBuilder.setModel(searchShoppingModel);
                bstBindBuilder.setUniqueKey(commodity);
                BcmParams bcmParams2 = new BcmParams();
                bcmParams2.put("type", "child_product");
                bstBindBuilder.setBcmUnitDescription(bcmParams2);
                BstBindItem bstBindItemBuild = bstBindBuilder.build();
                if (bstBindItemBuild != null) {
                    BstSDK.bindView(bstBindItemBuild);
                }
            }
            final IMiniAppService service = MiniAppServiceProxy.inst().getService();
            service.preloadMiniApp(commodity.getSchema());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0yhi.i, new View.OnClickListener() { // from class: X.0YHM
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0YHM.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0YHM c0yhm, View view) throws JSONException {
                    String imprId;
                    IEntranceInfo iEntranceInfoInitEntranceInfo;
                    String entranceInfoString;
                    boolean z;
                    String string;
                    Map<String, String> map;
                    C0YHI c0yhi2 = c0yhi;
                    IMiniAppService iMiniAppService = service;
                    Intrinsics.checkNotNull(iMiniAppService);
                    Commodity commodity2 = commodity;
                    C875640YGp c875640YGp = bindParams;
                    int i2 = i;
                    c0yhi2.getClass();
                    if (commodity2 != null) {
                        if (commodity2.isMiniApp()) {
                            Context context = c0yhi2.itemView.getContext();
                            String schema = commodity2.getSchema();
                            ExtraParams.Builder builder = new ExtraParams.Builder();
                            builder.scene(Scene.GLOBAL_SEARCH);
                            builder.enterFrom("search_result");
                            builder.position("ecommerce");
                            iMiniAppService.openMiniApp(context, schema, builder.build());
                        } else if (commodity2.isPreview()) {
                            Uri.Builder builderBuildUpon = Uri.parse(commodity2.getSchema()).buildUpon();
                            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("enter_method", "ec_recommend").appendQueryParameter("carrier_type", "ec_recommend");
                            LogPbBean logPb = commodity2.getLogPb();
                            if (logPb != null) {
                                imprId = logPb.getImprId();
                            } else {
                                imprId = null;
                            }
                            builderAppendQueryParameter.appendQueryParameter("log_pb", imprId).appendQueryParameter("ecom_entrance_form", c875640YGp.LIZ).appendQueryParameter("source_page", c0yhi2.w2());
                            JSONObject jSONObjectT2 = c0yhi2.t2(commodity2);
                            String strU2 = c0yhi2.u2(jSONObjectT2, i2, commodity2);
                            if (strU2 != null) {
                                builderBuildUpon.appendQueryParameter("source_btm_token", strU2);
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("carrier_source", c0yhi2.w2());
                            jSONObject.put("source_method", c875640YGp.LIZIZ);
                            jSONObject.put("search_id", C1176270gbe.LIZLLL());
                            jSONObject.put("product_activity_type", "nonactivity");
                            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                            jSONObject.put("search_params", jSONObjectT2);
                            C1178580gfN c1178580gfN = C1178580gfN.LIZ;
                            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
                            if (iSearchCommonMobParamProviderLIZ != null) {
                                builderBuildUpon.appendQueryParameter("search_keyword", iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ);
                                jSONObject.put("search_keyword", iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            if (EcomSearchEntranceInfoSettings.isOpen()) {
                                IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
                                if (iEntranceInfoService != null) {
                                    iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("search", "enter_product_detail"), null);
                                    if (iEntranceInfoInitEntranceInfo != null) {
                                        iEntranceInfoInitEntranceInfo.putAll(TuplesKt.to("carrier_source", c0yhi2.w2()), TuplesKt.to("source_method", c875640YGp.LIZIZ), TuplesKt.to("search_id", C1176270gbe.LIZLLL()), TuplesKt.to("product_activity_type", "nonactivity"), TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("search_params", jSONObjectT2));
                                    }
                                } else {
                                    iEntranceInfoInitEntranceInfo = null;
                                }
                                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
                                if (iSearchCommonMobParamProviderLIZ2 != null) {
                                    if (iEntranceInfoInitEntranceInfo != null) {
                                        iEntranceInfoInitEntranceInfo.putAll(TuplesKt.to("search_keyword", iSearchCommonMobParamProviderLIZ2.LIZ().LIZIZ));
                                        entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
                                    }
                                    entranceInfoString = null;
                                } else if (iEntranceInfoInitEntranceInfo != null) {
                                    entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
                                } else {
                                    entranceInfoString = null;
                                }
                                jSONObject2.put("entrance_info", entranceInfoString);
                            } else {
                                jSONObject2.put("entrance_info", jSONObject);
                            }
                            builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("search_params", jSONObjectT2);
                            builderBuildUpon.appendQueryParameter("v3_events_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                            if (EcomSearchEntranceInfoSettings.isOpen()) {
                                SchemaReportMobEvent schemaReportMobEvent = new SchemaReportMobEvent();
                                schemaReportMobEvent.LJJIFFI = "enter_product_detail";
                                Uri uri = Uri.parse(builderBuildUpon.toString());
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                schemaReportMobEvent.LJJIII = UriUtilKt.getQueryMap(uri);
                                schemaReportMobEvent.post();
                            }
                            SmartRouter.buildRoute(c0yhi2.itemView.getContext(), builderBuildUpon.toString()).open();
                        } else {
                            String strU22 = c0yhi2.u2(new JSONObject(), i2, commodity2);
                            Uri.Builder builderBuildUpon2 = Uri.parse(commodity2.getSchema()).buildUpon();
                            builderBuildUpon2.appendQueryParameter("source_btm_token", strU22);
                            SmartRouter.buildRoute(c0yhi2.itemView.getContext(), builderBuildUpon2.toString()).open();
                        }
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        String strV2 = c0yhi2.v2(i2);
                        PageFinder pageFinderVia = PageFinder.via(c0yhi2.itemView);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(strV2, pageFinderVia);
                        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
                        C875640YGp c875640YGp2 = c0yhi2.f2574m;
                        if (c875640YGp2 != null && c875640YGp2.LIZLLL == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            searchResultClickMobEvent.LJZI("click_goods");
                        } else {
                            searchResultClickMobEvent.LJJI("aladdin_button_type", "click_goods");
                        }
                        ItemMobParam itemMobParamLJJJIL = c0yhi2.LJJJIL();
                        C875640YGp c875640YGp3 = c0yhi2.f2574m;
                        if (c875640YGp3 == null || (string = Integer.valueOf(c875640YGp3.LIZLLL).toString()) == null) {
                            string = ProfileManager.VERSION;
                        }
                        searchResultClickMobEvent.LJLLI(string);
                        searchResultClickMobEvent.LJZ(itemMobParamLJJJIL.LJJIIZI);
                        Integer num = itemMobParamLJJJIL.LJJLIIIJLLLLLLLZ;
                        if (num != null && num.intValue() == 290) {
                            searchResultClickMobEvent.LIZLLL("from_engine", ProfileManager.VERSION);
                        }
                        searchResultClickMobEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
                        searchResultClickMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                        searchResultClickMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                        searchResultClickMobEvent.LJLI(itemMobParamLJJJIL.LJIL.invoke(null));
                        searchResultClickMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
                        searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(c0yhi2.getAdapterPosition()));
                        searchResultClickMobEvent.LJJIJIIJI(c0yhi2.w2());
                        C875640YGp c875640YGp4 = c0yhi2.f2574m;
                        if (c875640YGp4 != null && (map = c875640YGp4.LJ) != null) {
                            for (String str2 : map.keySet()) {
                                searchResultClickMobEvent.LJJI(str2, map.get(str2));
                            }
                        }
                        Set<Map.Entry<String, Object>> setEntrySet = mapCreateReportParams.entrySet();
                        if (setEntrySet != null) {
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                searchResultClickMobEvent.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
                            }
                        }
                        searchResultClickMobEvent.LJJI("click_goods_rank", String.valueOf(c0yhi2.getAdapterPosition()));
                        searchResultClickMobEvent.post();
                    }
                    C0YHI c0yhi3 = c0yhi;
                    Commodity commodity3 = commodity;
                    C875640YGp c875640YGp5 = bindParams;
                    int i3 = i;
                    c0yhi3.getClass();
                    View itemView5 = c0yhi3.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
                    String simpleName = null;
                    if (C876370YJk.LIZIZ(itemView5, null)) {
                        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(c0yhi3.v2(i3), null);
                        btmItemBuilder2.withView(c0yhi3.itemView);
                        BcmParams bcmParams3 = new BcmParams();
                        bcmParams3.put("type", "child_product");
                        BcmExtKt.setDescription(btmItemBuilder2, bcmParams3);
                        String strObtainEventBtmParams2 = btmItemBuilder2.obtainEventBtmParams();
                        if (commodity3 != null) {
                            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
                            C1027860ckH c1027860ckH2 = new C1027860ckH();
                            c1027860ckH2.LJIIL = Long.valueOf(commodity3.getCommodityType());
                            c1027860ckH2.LJIIJJI = commodity3.getGid();
                            c1027860ckH2.LJIILJJIL = "ec_recommend";
                            c1027860ckH2.LJIILIIL = c0yhi3.w2();
                            c1027860ckH2.LJIJ = c0yhi3.LJJJIL().LJFF;
                            c1027860ckH2.LJIIZILJ = c0yhi3.x2();
                            c1027860ckH2.LJJIIJ = c875640YGp5.LIZ;
                            c1027860ckH2.LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0yhi3.t2(commodity3));
                            c1027860ckH2.LJJII = commodity3.getGid();
                            c1027860ckH2.LJ = c0yhi3.w2();
                            c1027860ckH2.LJJLIL = strObtainEventBtmParams2;
                            c1027860ckH2.LJJLJ = "click_product";
                            c1027860ckH2.LJJLJLI = "product";
                            c0yhi3.s2(commodity3, c1027860ckH2);
                            iCommerceServiceLIZIZ2.logCommerceEvents("click_product", c1027860ckH2);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c0yhm.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.com.pro186.ProductViewHolder$bind$2", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_user_common_products_ProductViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if ((viewHolder instanceof C0YHL) && (c0yhl = (C0YHL) viewHolder) != null) {
            C0YHK c0yhk = (C0YHK) this.x.getValue();
            c0yhk.getClass();
            if (c0yhk.LJI != -1) {
                c0yhl.w1(c0yhl.LLJLIL());
                Pair<Integer, Integer> pairLJFF = C0YN2.LJFF(c0yhl.getItemView());
                if (c0yhk.LJI == 0) {
                    iIntValue = pairLJFF.getSecond().intValue();
                } else {
                    iIntValue = pairLJFF.getFirst().intValue();
                }
                if (c0yhk.LJ) {
                    int i2 = c0yhk.LIZLLL;
                    if (iIntValue > i2) {
                        c0yhk.LJ = false;
                        c0yhk.LIZ(c0yhl, -1);
                        WeakReference<RecyclerView> weakReference = c0yhk.LJFF;
                        if (weakReference != null && (recyclerView = weakReference.get()) != null) {
                            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) > (iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(linearLayoutManager.findLastVisibleItemPosition(), i - 1))) {
                                return;
                            }
                            while (true) {
                                Object objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                                if ((objFindViewHolderForAdapterPosition instanceof C0YHL) && (c0yhl2 = (C0YHL) objFindViewHolderForAdapterPosition) != null) {
                                    c0yhk.LIZ(c0yhl2, -1);
                                }
                                if (iFindFirstVisibleItemPosition != iCoerceAtMost) {
                                    iFindFirstVisibleItemPosition++;
                                } else {
                                    return;
                                }
                            }
                        }
                    } else {
                        c0yhk.LIZ(c0yhl, i2);
                    }
                } else {
                    c0yhk.LIZ(c0yhl, -1);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
    }
}
