package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.AbstractC608220Nmb;
import X.AbstractC609060Nnx;
import X.C0XNL;
import X.C1886380z4z;
import X.C337620D5h;
import X.C345000DXr;
import X.C357840Dtj;
import X.C601050Nb2;
import X.C606020Nj3;
import X.C606040Nj5;
import X.C606080Nj9;
import X.C608240Nmd;
import X.C608470Nn0;
import X.C608480Nn1;
import X.C608540Nn7;
import X.C609010Nns;
import X.C609040Nnv;
import X.C609240NoF;
import X.C609270NoI;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.third.TaobaoParam;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowProductForm;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowSourceMethod;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowStoreType;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS471S0000000_7;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowProductElementPresenter extends AbstractC609060Nnx<C609240NoF> implements View.OnClickListener {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public Disposable j;
    public final Lazy k;
    public C609240NoF l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7347m;
    public final Function1<Integer, Unit> n;
    public final Function3<String, String, Long, Unit> o;

    public final TextView W() {
        return (TextView) this.i.getValue();
    }

    public final ECWindowInnerFlowViewModel X() {
        return (ECWindowInnerFlowViewModel) this.f7347m.getValue();
    }

    @Override // X.AbstractC609060Nnx
    public final void U() {
        this.l = null;
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        ((TextView) this.d.getValue()).setText("");
        ((TextView) this.e.getValue()).setText("");
        ((TextView) this.f.getValue()).setText("");
        ((TextView) this.c.getValue()).setText("");
        ((SimpleDraweeView) this.g.getValue()).setActualImageResource(R.drawable.__res_0x7f081b9b);
    }

    public ECWindowInnerFlowProductElementPresenter() {
        super(C609270NoI.LIZ);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 774));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 773));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 771));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 775));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 772));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 769));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 770));
        this.f7347m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 776));
        this.n = new ALambdaS891S0100000_7(this, 496);
        this.o = AFLambdaS471S0000000_7.get$arr$(0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            V(this, view);
        } else {
            OperateMonitor.onClick(view, ECWindowInnerFlowProductElementPresenter.class.getName());
            V(this, view);
        }
    }

    @Override // X.AbstractC609060Nnx
    public final void T(C609240NoF c609240NoF) {
        C606080Nj9 c606080Nj9;
        Integer num;
        WindowV2ProductItemVO windowV2ProductItemVO;
        String str;
        WindowV2ProductItemVO windowV2ProductItemVO2;
        C609010Nns c609010Nns;
        C609240NoF c609240NoF2 = c609240NoF;
        this.l = c609240NoF2;
        String str2 = null;
        if (c609240NoF2 != null) {
            WindowV2ProductItemVO windowV2ProductItemVO3 = c609240NoF2.LIZ;
            List<String> list = windowV2ProductItemVO3.h;
            if (!list.isEmpty()) {
                GenericDraweeView genericDraweeView = (GenericDraweeView) this.g.getValue();
                Intrinsics.checkNotNullExpressionValue(genericDraweeView, "<get-productImageView>(...)");
                ImageHelper.LIZJ(genericDraweeView, list, (C1886380z4z) X().h.getValue(), Integer.valueOf(((View) this.g.getValue()).getWidth()), Integer.valueOf(((View) this.g.getValue()).getHeight()), null, null);
            }
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            SpanUtil spanUtil = SpanUtil.INSTANCE;
            Map<String, ? extends List<ECRitTag>> map = windowV2ProductItemVO3.s;
            String str3 = windowV2ProductItemVO3.d;
            TextView textView = (TextView) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(textView, "<get-productTitleView>(...)");
            this.j = spanUtil.buildPicturesTextSpanNew("ecom_shop_product_before", map, str3, 3.0f, 14.0f, textView);
            ((PriceView) this.e.getValue()).updatePrice(new ALambdaS898S0100000_14(windowV2ProductItemVO3, 480));
            ((TextView) this.f.getValue()).setText(ResUtilKt.format(R.string.__res_0x7f118300, CollectionsKt__CollectionsJVMKt.listOf(C345000DXr.LIZIZ(windowV2ProductItemVO3.l))));
            Long l = c609240NoF2.LIZ.c;
            if (l != null) {
                long jLongValue = l.longValue();
                W().setText(c609240NoF2.LIZIZ.LIZ);
                if (SourceType.Companion.isThirdParty(jLongValue) || ((c609010Nns = c609240NoF2.LIZ.z) != null && Intrinsics.areEqual(c609010Nns.LIZ, Boolean.TRUE))) {
                    ((ImageView) this.h.getValue()).setVisibility(8);
                    W().setMinWidth(C357840Dtj.LIZIZ(68));
                    TextView textViewW = W();
                    ViewGroup.LayoutParams layoutParams = W().getLayoutParams();
                    layoutParams.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewW, layoutParams);
                } else {
                    ((ImageView) this.h.getValue()).setVisibility(0);
                    W().setMinWidth(C357840Dtj.LIZIZ(68));
                    TextView textViewW2 = W();
                    ViewGroup.LayoutParams layoutParams2 = W().getLayoutParams();
                    layoutParams2.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewW2, layoutParams2);
                }
            }
            String str4 = c609240NoF2.LIZJ;
            WindowV2ProductItemVO windowV2ProductItemVO4 = c609240NoF2.LIZ;
            Long l2 = windowV2ProductItemVO4.c;
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                if (jLongValue2 == SourceType.TAOBAO.getType() || jLongValue2 == SourceType.TAOBAO_PHONE.getType() || jLongValue2 == SourceType.TAOBAO_COMMAND.getType() || jLongValue2 == SourceType.JINGDONG.getType() || jLongValue2 == SourceType.KAOLA.getType() || (!SourceType.Companion.contains(Long.valueOf(jLongValue2)))) {
                    str4 = windowV2ProductItemVO4.g;
                }
            }
            ((TextView) this.d.getValue()).setText(str4);
            C606080Nj9 c606080Nj92 = this.b;
            if (c606080Nj92 != null) {
                c606080Nj92.LIZIZ(AbstractC608220Nmb.d, c609240NoF2.LIZ.a);
            }
        }
        this.k.getValue();
        Set<String> set = X().e.LIZ;
        C609240NoF c609240NoF3 = this.l;
        if (c609240NoF3 != null && (windowV2ProductItemVO2 = c609240NoF3.LIZ) != null) {
            str2 = windowV2ProductItemVO2.a;
        }
        String str5 = "";
        if (str2 == null) {
            str2 = "";
        }
        if (set.add(str2) && (c606080Nj9 = this.b) != null && (num = (Integer) c606080Nj9.LIZ(AbstractC608220Nmb.c)) != null) {
            int iIntValue = num.intValue();
            ECWindowInnerFlowViewModel innerFlowViewModel = X();
            C609240NoF c609240NoF4 = this.l;
            if (c609240NoF4 != null && (windowV2ProductItemVO = c609240NoF4.LIZ) != null && (str = windowV2ProductItemVO.a) != null) {
                str5 = str;
            }
            int i = iIntValue + 1;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a1.b76473.c31643.d4283_i");
            sb.append(i);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
            btmItemBuilder.withView(getView());
            String strObtainEventBtmParams = btmSDK.obtainEventBtmParams(btmItemBuilder.build());
            Intrinsics.checkNotNullParameter(innerFlowViewModel, "innerFlowViewModel");
            Map<String, String> mapLIZJ = C609040Nnv.LIZJ(i, innerFlowViewModel, str5);
            mapLIZJ.put("bst_group_type", "product");
            if (strObtainEventBtmParams != null) {
                mapLIZJ.put("btm_id", strObtainEventBtmParams);
            }
            innerFlowViewModel.doEventAction("show_product", mapLIZJ, new Pair[0]);
        }
    }

    public final void Y(String btmId) throws JSONException {
        String strOptString;
        String str;
        String str2;
        String strOptString2;
        String strLJIIIIZZ;
        long type;
        String strLJIIIIZZ2;
        C609240NoF c609240NoF = this.l;
        if (c609240NoF == null) {
            return;
        }
        Context context = getQContext().context();
        WindowV2ProductItemVO item = c609240NoF.LIZ;
        ECWindowInnerFlowViewModel innerFlowViewModel = X();
        Intrinsics.checkNotNullParameter(innerFlowViewModel, "innerFlowViewModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bst_group_type", "product");
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("store_type", "window");
        linkedHashMap.put("author_id", innerFlowViewModel.Yk1("author_id", ""));
        linkedHashMap.put("anchor_id", innerFlowViewModel.Yk1("author_id", ""));
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(innerFlowViewModel.Yk1("pass_through_api", ""));
        if (jSONObjectOrNull == null || (strOptString = jSONObjectOrNull.optString("ecom_scene_id")) == null) {
            strOptString = "";
        }
        linkedHashMap.put("ecom_scene_id", strOptString);
        linkedHashMap.put("product_source_page", innerFlowViewModel.Yk1("product_source_page", ""));
        linkedHashMap.put("store_source_page", innerFlowViewModel.Yk1("store_source_page", ""));
        linkedHashMap.put("store_source_method", innerFlowViewModel.Yk1("store_source_method", ""));
        linkedHashMap.put("store_group_type", innerFlowViewModel.Yk1("store_group_type", ""));
        linkedHashMap.put("flow_type", String.valueOf(innerFlowViewModel.a.LIZJ));
        int i = innerFlowViewModel.a.LIZJ;
        if (i == 0) {
            str = "product_card";
        } else if (i != 1) {
            if (i != 5 && i != 6) {
                str = "";
            } else {
                str = "live_top";
            }
        } else {
            str = "comment_cart_tag";
        }
        linkedHashMap.put("source_method", str);
        int i2 = innerFlowViewModel.a.LIZJ;
        if (i2 != 5) {
            if (i2 != 6) {
                str2 = "";
            } else {
                str2 = "live_top_102";
            }
        } else {
            str2 = "live_top_101";
        }
        linkedHashMap.put("tab_name_second", str2);
        linkedHashMap.put("search_params", innerFlowViewModel.Yk1("search_params", ""));
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 481);
        String authorId = X().Yk1("uid", "");
        View view = getView();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        Intrinsics.checkNotNullParameter(view, "view");
        C606040Nj5.LIZ(item.a);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            Object value = entry.getValue();
            if (str3.length() > 0) {
                if (value == null) {
                    value = "";
                }
                jSONObject.put(str3, value);
            }
        }
        String str4 = item.b;
        if (str4 == null) {
            str4 = item.a;
        }
        jSONObject.put("promotion_id", str4);
        jSONObject.put("which_account", aLambdaS898S0100000_14.invoke("which_account"));
        if (C337620D5h.LIZJ(item.E)) {
            String str5 = item.E;
            Intrinsics.checkNotNull(str5);
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strLIZJ = C606020Nj3.LIZJ(C606020Nj3.LIZ(item, authorId), pageFinderVia, str5, btmId);
            C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
            String str6 = (String) aLambdaS898S0100000_14.invoke("follow_status");
            C608470Nn0.LIZIZ(ECUIExtensionsKt.findActivity(context), jSONObject);
            jSONObject.put("ecom_group_type", "product_card");
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("product_id", item.a));
            C601050Nb2 c601050Nb2 = item.w;
            if (c601050Nb2 != null) {
                strLJIIIIZZ2 = c601050Nb2.LJIIIIZZ();
            } else {
                strLJIIIIZZ2 = null;
            }
            c608480Nn1.LIZJ(context, strLIZJ, str6, jSONObject, mapMutableMapOf, strLJIIIIZZ2, null, false);
            return;
        }
        C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
        String str7 = item.b;
        if (str7 == null || str7.length() <= 0) {
            str7 = item.a;
        }
        String str8 = (String) aLambdaS898S0100000_14.invoke("uid");
        String str9 = (String) aLambdaS898S0100000_14.invoke("sec_uid");
        String str10 = item.a;
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) aLambdaS898S0100000_14.invoke("follow_status"));
        String str11 = (String) aLambdaS898S0100000_14.invoke("which_account");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        String str12 = (String) aLambdaS898S0100000_14.invoke("search_params");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sec_author_id", aLambdaS898S0100000_14.invoke("sec_uid"));
        JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull((String) aLambdaS898S0100000_14.invoke("pass_through_api"));
        if (jSONObjectOrNull2 == null || (strOptString2 = jSONObjectOrNull2.optString("ecom_scene_id")) == null) {
            strOptString2 = "";
        }
        jSONObject2.put("ecom_scene_id", strOptString2);
        String str13 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) item.h);
        C601050Nb2 c601050Nb22 = item.w;
        if (c601050Nb22 != null) {
            strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        Long l = item.c;
        if (l != null) {
            type = l.longValue();
        } else {
            type = SourceType.UNKNOWN.getType();
        }
        String str14 = (String) item.C.LIZ(C608240Nmd.LJJ);
        String str15 = (String) item.C.LIZ(C608240Nmd.LJJI);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia2 = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        c608480Nn12.LIZIZ(context, str7, "store_page", null, str8, str9, str10, intOrNull, "list_card", str11, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str12, jSONObject2, str13, false, null, strLJIIIIZZ, type, Boolean.FALSE, null, str14, str15, null, null, null, btmSDK.createJumpSourceBtmToken(btmId, pageFinderVia2, C606020Nj3.LIZ(item, authorId)), null);
    }

    public static void V(ECWindowInnerFlowProductElementPresenter eCWindowInnerFlowProductElementPresenter, View view) throws JSONException {
        WindowV2ProductItemVO windowV2ProductItemVO;
        String str;
        Integer num;
        Long l;
        Integer num2;
        long type;
        String simpleName;
        ECWindowSourceMethod eCWindowSourceMethod;
        Integer num3;
        String str2 = "";
        int iIntValue = -1;
        if (Intrinsics.areEqual(view, eCWindowInnerFlowProductElementPresenter.h.getValue())) {
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            C609240NoF c609240NoF = eCWindowInnerFlowProductElementPresenter.l;
            if (c609240NoF != null) {
                C606080Nj9 c606080Nj9 = eCWindowInnerFlowProductElementPresenter.b;
                if (c606080Nj9 != null && (num3 = (Integer) c606080Nj9.LIZ(AbstractC608220Nmb.c)) != null) {
                    iIntValue = num3.intValue();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b76473.c31643.d39004_i");
                int i = iIntValue + 1;
                sb.append(i);
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
                QContext qContext = eCWindowInnerFlowProductElementPresenter.getQContext();
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                btmItemBuilder.withBtmPage(fragmentActivityFindFragmentActivity);
                String btmId = BtmSDK.INSTANCE.obtainEventBtmParams(btmItemBuilder.build());
                ECWindowInnerFlowViewModel innerFlowViewModel = eCWindowInnerFlowProductElementPresenter.X();
                WindowV2ProductItemVO product = c609240NoF.LIZ;
                Intrinsics.checkNotNullParameter(innerFlowViewModel, "innerFlowViewModel");
                Intrinsics.checkNotNullParameter(product, "product");
                Intrinsics.checkNotNullParameter(btmId, "btmId");
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("bst_group_type", "product");
                EcomBcmTracker.setUnitParams(pageFinderVia, bcmParams);
                String strValueOf = String.valueOf(EcomBcmTracker.appendEntranceInfo(pageFinderVia, BtmExtKt.toJSONObject(C609040Nnv.LIZ(innerFlowViewModel))));
                Map<String, String> mapLIZJ = C609040Nnv.LIZJ(iIntValue, innerFlowViewModel, product.a);
                mapLIZJ.put("carrier_source", "store_page");
                String str3 = product.b;
                if (str3 == null) {
                    str3 = "";
                }
                mapLIZJ.put("commodity_id", str3);
                mapLIZJ.put("entrance_info", strValueOf);
                mapLIZJ.put("btm_id", btmId);
                mapLIZJ.put("bst_group_type", "product");
                innerFlowViewModel.doEventAction("click_add_to_cart", mapLIZJ, new Pair[0]);
                C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
                Activity activityFindActivity = ECUIExtensionsKt.findActivity(eCWindowInnerFlowProductElementPresenter.getQContext().context());
                WindowV2ProductItemVO windowV2ProductItemVO2 = c609240NoF.LIZ;
                ECWindowStoreType eCWindowStoreType = ECWindowStoreType.WINDOW;
                if (eCWindowInnerFlowProductElementPresenter.X().a.LIZJ == 1) {
                    eCWindowSourceMethod = ECWindowSourceMethod.COMMENT_CART_TAG;
                } else {
                    eCWindowSourceMethod = ECWindowSourceMethod.PRODUCT_CARD;
                }
                C608540Nn7 c608540Nn7 = new C608540Nn7(eCWindowStoreType, eCWindowSourceMethod, ECWindowProductForm.FLOW, eCWindowInnerFlowProductElementPresenter.X().Yk1("uid", ""), eCWindowInnerFlowProductElementPresenter.X().Yk1("sec_uid", ""), C609040Nnv.LIZ(eCWindowInnerFlowProductElementPresenter.X()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("a1.b76473.c31643.d39004_i");
                sb2.append(i);
                String strRelease = StringBuilderCache.release(sb2);
                Function1<Integer, Unit> function1 = eCWindowInnerFlowProductElementPresenter.n;
                Function3<String, String, Long, Unit> function3 = eCWindowInnerFlowProductElementPresenter.o;
                BtmModel btmModel = new BtmModel();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("a1.b76473.c31643.d39004_i");
                sb3.append(i);
                btmModel.setBtm(StringBuilderCache.release(sb3));
                PageFinder pageFinderVia2 = PageFinder.via(eCWindowInnerFlowProductElementPresenter.getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                btmModel.setPageFinder(pageFinderVia2);
                btmModel.setBcm(C606020Nj3.LIZ(c609240NoF.LIZ, eCWindowInnerFlowProductElementPresenter.X().Yk1("uid", "")));
                c608480Nn1.LIZ(activityFindActivity, windowV2ProductItemVO2, c608540Nn7, strRelease, function1, function3, btmModel, WindowEntranceInfoScene.ENTER_PRODUCT_DETAIL);
            }
        } else if (Intrinsics.areEqual(view, eCWindowInnerFlowProductElementPresenter.W())) {
            C609240NoF c609240NoF2 = eCWindowInnerFlowProductElementPresenter.l;
            if (c609240NoF2 != null && (l = c609240NoF2.LIZ.c) != null) {
                if (SourceType.Companion.isThirdParty(l.longValue())) {
                    C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
                    QContext qContext2 = eCWindowInnerFlowProductElementPresenter.getQContext();
                    FragmentActivity activity = ECUIExtensionsKt.findFragmentActivity(qContext2.context());
                    if (!(activity instanceof FragmentActivity) || activity == null) {
                        activity = qContext2.activity();
                    }
                    WindowV2ProductItemVO promotion = c609240NoF2.LIZ;
                    String url = c609240NoF2.LIZIZ.LIZIZ;
                    c608480Nn12.getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(promotion, "promotion");
                    Intrinsics.checkNotNullParameter(url, "url");
                    c608480Nn12.LIZLLL.getClass();
                    ECOrderTrackerData eCOrderTrackerData = new ECOrderTrackerData(null, "", null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null);
                    Long l2 = promotion.c;
                    if (l2 != null) {
                        type = l2.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    String str4 = promotion.b;
                    TaobaoParam taobaoParam = new TaobaoParam(String.valueOf(promotion.c), eCOrderTrackerData.getVideoId(), eCOrderTrackerData.getSecAuthorId(), "");
                    TrackParam trackParam = new TrackParam();
                    trackParam.setCarrierType("full_screen_card");
                    trackParam.setGroupId(eCOrderTrackerData.getVideoId());
                    trackParam.setAuthorId(eCOrderTrackerData.getAuthorId());
                    trackParam.setCommodityId(promotion.b);
                    trackParam.setCommodityType(String.valueOf(promotion.c));
                    trackParam.setFollowStatus(eCOrderTrackerData.getFollowStatus());
                    trackParam.setSourcePage(eCOrderTrackerData.getSourcePage());
                    trackParam.setEnterFrom(eCOrderTrackerData.getSourcePage());
                    trackParam.setPageName("product_detail");
                    trackParam.setAdLogExtra(eCOrderTrackerData.getAdLogExtra());
                    trackParam.setProductId(promotion.a);
                    ((IEShoppingService) ECServiceManager.INSTANCE.getService(IEShoppingService.class)).openThirdPlatform(activity, new ThirdParam(type, str4, url, null, null, taobaoParam, trackParam));
                } else {
                    C606080Nj9 c606080Nj92 = eCWindowInnerFlowProductElementPresenter.b;
                    if (c606080Nj92 != null && (num2 = (Integer) c606080Nj92.LIZ(AbstractC608220Nmb.c)) != null) {
                        iIntValue = num2.intValue();
                    }
                    ECWindowInnerFlowViewModel innerFlowViewModel2 = eCWindowInnerFlowProductElementPresenter.X();
                    String productId = c609240NoF2.LIZ.a;
                    int i2 = iIntValue + 1;
                    Intrinsics.checkNotNullParameter(innerFlowViewModel2, "innerFlowViewModel");
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    Map<String, String> mapLIZJ2 = C609040Nnv.LIZJ(i2, innerFlowViewModel2, productId);
                    mapLIZJ2.put("carrier_type", "full_screen_card");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("a1.b76473.c31643.d50767_i");
                    sb4.append(i2);
                    mapLIZJ2.put("btm_id", StringBuilderCache.release(sb4));
                    innerFlowViewModel2.doEventAction("click_product", mapLIZJ2, new Pair[0]);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("a1.b76473.c31643.d50767_i");
                    sb5.append(i2);
                    eCWindowInnerFlowProductElementPresenter.Y(StringBuilderCache.release(sb5));
                }
            }
        } else if (Intrinsics.areEqual(view, eCWindowInnerFlowProductElementPresenter.getView())) {
            C606080Nj9 c606080Nj93 = eCWindowInnerFlowProductElementPresenter.b;
            if (c606080Nj93 != null && (num = (Integer) c606080Nj93.LIZ(AbstractC608220Nmb.c)) != null) {
                iIntValue = num.intValue();
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("a1.b76473.c31643.d4283_i");
            int i3 = iIntValue + 1;
            sb6.append(i3);
            String strRelease2 = StringBuilderCache.release(sb6);
            eCWindowInnerFlowProductElementPresenter.Y(strRelease2);
            ECWindowInnerFlowViewModel innerFlowViewModel3 = eCWindowInnerFlowProductElementPresenter.X();
            C609240NoF c609240NoF3 = eCWindowInnerFlowProductElementPresenter.l;
            if (c609240NoF3 != null && (windowV2ProductItemVO = c609240NoF3.LIZ) != null && (str = windowV2ProductItemVO.a) != null) {
                str2 = str;
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(strRelease2, Boolean.TRUE);
            btmItemBuilder2.withView(eCWindowInnerFlowProductElementPresenter.getView());
            String strObtainEventBtmParams = btmSDK.obtainEventBtmParams(btmItemBuilder2.build());
            Intrinsics.checkNotNullParameter(innerFlowViewModel3, "innerFlowViewModel");
            Map<String, String> mapLIZJ3 = C609040Nnv.LIZJ(i3, innerFlowViewModel3, str2);
            mapLIZJ3.put("bst_group_type", "product");
            if (strObtainEventBtmParams != null) {
                mapLIZJ3.put("btm_id", strObtainEventBtmParams);
            }
            innerFlowViewModel3.doEventAction("click_product", mapLIZJ3, new Pair[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(System.currentTimeMillis());
                sb7.append(",2,");
                sb7.append(eCWindowInnerFlowProductElementPresenter.toString());
                sb7.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb7.append(simpleName);
                sb7.append(',');
                sb7.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb7.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.hol.el.pre.ECWindowInnerFlowProductElementPresenter", "com_bytedance_android_window_shop_innerflow_holder_element_presenter_ECWindowInnerFlowProductElementPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
