package kotlin.jvm.internal;

import X.C0CWW;
import X.C0D9R;
import X.C0DWN;
import X.C0DWO;
import X.C0DWP;
import X.C0E62;
import X.C0E6A;
import X.C320530Cae;
import X.C320590Cak;
import X.C320600Cal;
import X.C322570Cdw;
import X.C326360Ck3;
import X.C326370Ck4;
import X.C326790Ckk;
import X.C326810Ckm;
import X.C327540Clx;
import X.C327960Cmd;
import X.C327990Cmg;
import X.C328120Cmt;
import X.C328140Cmv;
import X.C328180Cmz;
import X.C328650Cnk;
import X.C328690Cno;
import X.C328710Cnq;
import X.C328720Cnr;
import X.C328730Cns;
import X.C334920Cxr;
import X.C337620D5h;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.sku.SkuBizContext;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuChainInfo;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataAdjustPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.event.ability.adjust.AdjustEventSubscribe;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.anchorv3.utils.OpenThirdPlatformUtil;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.QuestionnaireEntrance;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.feed.model.InflowFeedPageParams;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.Tuple4;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS87S0400000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0400000_7(C328120Cmt c328120Cmt, C327960Cmd c327960Cmd, C327540Clx c327540Clx, C328140Cmv c328140Cmv, int i) {
        super(1);
        this.$t = i;
        this.l2 = c328120Cmt;
        this.l1 = c327960Cmd;
        this.l0 = c327540Clx;
        this.l3 = c328140Cmv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0400000_7(InflowFeedPageParams inflowFeedPageParams, MallFeedActionParams mallFeedActionParams, C0D9R c0d9r, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = inflowFeedPageParams;
        this.l3 = mallFeedActionParams;
        this.l2 = c0d9r;
        this.l0 = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        C334920Cxr c334920Cxr = (C334920Cxr) aLambdaS87S0400000_7.l3;
        TextView textView = (TextView) aLambdaS87S0400000_7.l2;
        View view = (View) aLambdaS87S0400000_7.l0;
        c334920Cxr.getClass();
        C334920Cxr.h2((Float) obj, textView, view);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Tuple4(((KProperty1) aLambdaS87S0400000_7.l0).invoke(it), ((KProperty1) aLambdaS87S0400000_7.l1).invoke(it), ((KProperty1) aLambdaS87S0400000_7.l2).invoke(it), ((KProperty1) aLambdaS87S0400000_7.l3).invoke(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Tuple4(((KProperty1) aLambdaS87S0400000_7.l0).get(it), ((KProperty1) aLambdaS87S0400000_7.l1).get(it), ((KProperty1) aLambdaS87S0400000_7.l2).get(it), ((KProperty1) aLambdaS87S0400000_7.l3).get(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            OpenThirdPlatformUtil openThirdPlatformUtil = OpenThirdPlatformUtil.LIZ;
            Activity activity = (Activity) aLambdaS87S0400000_7.l0;
            ThirdParam thirdParam = (ThirdParam) aLambdaS87S0400000_7.l2;
            AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS87S0400000_7.l3;
            openThirdPlatformUtil.getClass();
            OpenThirdPlatformUtil.LIZJ(activity, thirdParam, anchorV4VM);
            Function1 function1 = (Function1) aLambdaS87S0400000_7.l1;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS87S0400000_7.l1;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        AbsPerfMonitor.recodeEnd$default((YataAdjustPerfMonitor) aLambdaS87S0400000_7.l0, YataPerfNode.LJ, 0L, 2, null);
        AbsPerfMonitor.recodeStart$default((YataAdjustPerfMonitor) aLambdaS87S0400000_7.l0, YataPerfNode.LJFF, 0L, 2, null);
        IYaTaInstance iYaTaInstance = ((AdjustEventSubscribe) aLambdaS87S0400000_7.l3).LIZ;
        iYaTaInstance.LIZJ(new YataStoreData(iYaTaInstance, (YataProtocol) obj, Strategy.Adjust.INSTANCE, YataStoreData.StoreType.MERGE, ((C0E62) aLambdaS87S0400000_7.l2).LJIJ(), ((C0E62) aLambdaS87S0400000_7.l2).LJJIII(), (YataAdjustPerfMonitor) aLambdaS87S0400000_7.l0, new C0E6A(((C0E62) aLambdaS87S0400000_7.l2).LJII(), ((C0E62) aLambdaS87S0400000_7.l2).LJFF(), ((YataAdjustPerfMonitor) aLambdaS87S0400000_7.l0).getScene$yata_store_release(), "adjust"), new ALambdaS838S0100000_7(aLambdaS87S0400000_7, 82), null, 512));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        AddCartListener addCartListener;
        AddCartListener addCartListener2;
        AddCartListener addCartListener3;
        int iIntValue = ((Number) obj).intValue();
        InflowFeedPageParams inflowFeedPageParams = (InflowFeedPageParams) aLambdaS87S0400000_7.l1;
        if (inflowFeedPageParams != null && (addCartListener3 = inflowFeedPageParams.getAddCartListener()) != null) {
            addCartListener3.onSuccess(iIntValue);
        }
        MallFeedActionParams mallFeedActionParams = (MallFeedActionParams) aLambdaS87S0400000_7.l3;
        if (mallFeedActionParams != null && (addCartListener2 = mallFeedActionParams.getAddCartListener()) != null) {
            Context context = (Context) aLambdaS87S0400000_7.l0;
            if (addCartListener2.needToast()) {
                UIUtils.displayToast(context, ResourceHelper.Companion.getString(context, R.string.__res_0x7f1116da, new Object[0]));
            }
            addCartListener2.onSuccess(iIntValue);
        }
        C0D9R c0d9r = (C0D9R) aLambdaS87S0400000_7.l2;
        if (c0d9r != null && (addCartListener = c0d9r.LIZ) != null) {
            Context context2 = (Context) aLambdaS87S0400000_7.l0;
            UIUtils.displayToast(context2, ResourceHelper.Companion.getString(context2, R.string.__res_0x7f1116da, new Object[0]));
            addCartListener.onSuccess(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        Function2 function2;
        IReceiver receiver;
        IReceiver receiver2;
        IReceiver receiver3;
        Async async = (Async) obj;
        Intrinsics.checkNotNullParameter(async, "async");
        if (async instanceof C0DWO) {
            Function1 function1 = (Function1) aLambdaS87S0400000_7.l2;
            if (function1 != null && (receiver3 = ((ReceiverHolder) aLambdaS87S0400000_7.l0).getReceiver()) != null) {
                function1.invoke(receiver3);
            }
        } else if (async instanceof C0DWN) {
            Function2 function22 = (Function2) aLambdaS87S0400000_7.l1;
            if (function22 != null && (receiver2 = ((ReceiverHolder) aLambdaS87S0400000_7.l0).getReceiver()) != null) {
                function22.invoke(receiver2, ((C0DWN) async).LIZ);
            }
        } else if ((async instanceof C0DWP) && (function2 = (Function2) aLambdaS87S0400000_7.l3) != null && (receiver = ((ReceiverHolder) aLambdaS87S0400000_7.l0).getReceiver()) != null) {
            function2.invoke(receiver, ((C0DWP) async).LIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        String strString;
        ToastElement toastElement = (ToastElement) aLambdaS87S0400000_7.l3;
        LinkedTreeMap<String, Object> trackParams = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (toastElement == null) {
            Context context = (Context) aLambdaS87S0400000_7.l1;
            if (context != null) {
                strString = PluginResourcesKt.string(context, R.string.__res_0x7f1105eb);
            } else {
                strString = null;
            }
            UIUtils.displayToast(context, strString);
        } else {
            AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
            Context context2 = (Context) aLambdaS87S0400000_7.l1;
            anchorV4ToastUtil.getClass();
            if (context2 != null) {
                LinearLayout linearLayout = new LinearLayout(context2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
                int i = 1;
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                TextWithOneIconElementView textWithOneIconElementView = new TextWithOneIconElementView(context2, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 30);
                TextWithOneIconElementView.LIZ(textWithOneIconElementView, toastElement.getContent(), null, false, null, 14);
                linearLayout.addView(textWithOneIconElementView);
                Toast toast = new Toast(context2);
                toast.setView(linearLayout);
                toast.setGravity(17, 0, 0);
                Float duration = toastElement.getDuration();
                if (duration == null || duration.floatValue() < 2.5f) {
                    i = 0;
                }
                toast.setDuration(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
            }
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS87S0400000_7.l0;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            ToastElement toastElement2 = (ToastElement) aLambdaS87S0400000_7.l3;
            if (toastElement2 != null) {
                trackParams = toastElement2.getTrackParams();
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = trackParams;
            anchorV4TrackerImplLIZIZ.LIZ("add_cart_toast_show", false, "", false, null);
        }
        Function0 function0 = (Function0) aLambdaS87S0400000_7.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) throws JSONException {
        SkuCartResult skuCartResult = (SkuCartResult) obj;
        Intrinsics.checkNotNullParameter(skuCartResult, "skuCartResult");
        if (!Intrinsics.areEqual(((SkuChainInfo) aLambdaS87S0400000_7.l1).getSceneType(), "1600") && !Intrinsics.areEqual(((SkuBizContext) aLambdaS87S0400000_7.l0).getSceneType(), "1600")) {
            if (!Intrinsics.areEqual(((SkuChainInfo) aLambdaS87S0400000_7.l1).getSceneType(), "901") && !Intrinsics.areEqual(((SkuBizContext) aLambdaS87S0400000_7.l0).getSceneType(), "901")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sku_session_id", ((SkuParams) aLambdaS87S0400000_7.l2).getSkuSessionId());
                jSONObject.put("spec", skuCartResult.getSpec());
                jSONObject.put("sku_id", skuCartResult.getSkuId());
                jSONObject.put("combo_num", skuCartResult.getComboNum());
                jSONObject.put("product_price", skuCartResult.getPrice());
                jSONObject.put("product_price_prefix", skuCartResult.getPricePrefix());
                jSONObject.put("custom_property_list", skuCartResult.getFoodTakeoutCustomPropertyList());
                jSONObject.put("sale_package_list", skuCartResult.getFoodTakeoutSalePackageList());
                jSONObject.put("supermarket_pop_extra_params", skuCartResult.getSupermarketPopExtraParams());
                ECLiveHybridUtil.enqueueEvent("send_sku_select_result", jSONObject);
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("spec", skuCartResult.getSpec());
                jSONObject2.put("sku_id", skuCartResult.getSkuId());
                jSONObject2.put("combo_num", skuCartResult.getComboNum());
                jSONObject2.put("custom_property_list", skuCartResult.getFoodTakeoutCustomPropertyList());
                jSONObject2.put("sale_package_list", skuCartResult.getFoodTakeoutSalePackageList());
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("uri", ((Uri) aLambdaS87S0400000_7.l3).toString());
                jSONObject3.put("skuInfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                ECLiveHybridUtil.enqueueEvent("cart_change_sku", jSONObject3);
            }
        } else {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("spec", skuCartResult.getSpec());
            jSONObject4.put("sku_id", skuCartResult.getSkuId());
            jSONObject4.put("combo_num", skuCartResult.getComboNum());
            jSONObject4.put("custom_property_list", skuCartResult.getFoodTakeoutCustomPropertyList());
            jSONObject4.put("sale_package_list", skuCartResult.getFoodTakeoutSalePackageList());
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "send_sku", "", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("skuInfo", ECHybridGsonUtilKt.toJSONString(jSONObject4))), true, false));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) throws Resources.NotFoundException {
        String strOptString;
        String strLIZIZ;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        String productId;
        String productId2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C327990Cmg c327990Cmg = C327990Cmg.LIZ;
        Context context = ((C328120Cmt) aLambdaS87S0400000_7.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C327960Cmd c327960Cmd = (C327960Cmd) aLambdaS87S0400000_7.l1;
        C327540Clx c327540Clx = (C327540Clx) aLambdaS87S0400000_7.l0;
        Context context2 = ((C328120Cmt) aLambdaS87S0400000_7.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String string = PluginResourcesKt.pluginResources(context2).getString(R.string.__res_0x7f118307);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String ec_search_page_url = SettingKeys.getEC_SEARCH_PAGE_URL();
        c327990Cmg.getClass();
        C327990Cmg.LIZIZ(context, c327960Cmd, c327540Clx, string, ec_search_page_url, true, "a1.b8094.c96654.d37448", it);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = ((C328140Cmv) aLambdaS87S0400000_7.l3).c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZ("product_detail_trending_click", true, "", true, null);
        }
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(((C328140Cmv) aLambdaS87S0400000_7.l3).c);
        Map<String, Object> mapLIZ = null;
        if (anchorV4TrackerImplLIZIZ2 != null) {
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("words_source", "search_product_detail_half_screen");
            pairArr[1] = TuplesKt.to("words_content", ((C327960Cmd) aLambdaS87S0400000_7.l1).LIZ);
            pairArr[2] = TuplesKt.to("impr_id", ((C327960Cmd) aLambdaS87S0400000_7.l1).LIZJ);
            pairArr[3] = TuplesKt.to("enter_from", ((C327540Clx) aLambdaS87S0400000_7.l0).LJ);
            pairArr[4] = TuplesKt.to("enter_from_second", ((C327540Clx) aLambdaS87S0400000_7.l0).LJII);
            pairArr[5] = TuplesKt.to("group_id", ((C327960Cmd) aLambdaS87S0400000_7.l1).LIZIZ);
            CommonMeta commonMetaBl1 = ((C328140Cmv) aLambdaS87S0400000_7.l3).c.bl1();
            if (commonMetaBl1 != null) {
                productId = commonMetaBl1.getProductId();
            } else {
                productId = null;
            }
            pairArr[6] = TuplesKt.to("from_gid", productId);
            CommonMeta commonMetaBl12 = ((C328140Cmv) aLambdaS87S0400000_7.l3).c.bl1();
            if (commonMetaBl12 != null) {
                productId2 = commonMetaBl12.getProductId();
            } else {
                productId2 = null;
            }
            pairArr[7] = TuplesKt.to("enter_group_id", productId2);
            anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ2.LIZ("trending_words_click", true, "", false, null);
        }
        C328140Cmv c328140Cmv = (C328140Cmv) aLambdaS87S0400000_7.l3;
        CommonMeta commonMetaBl13 = c328140Cmv.c.bl1();
        if (commonMetaBl13 != null && (entranceInfo = commonMetaBl13.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            strOptString = jSONObjectLJIJI.optString("log_extra");
        } else {
            strOptString = null;
        }
        CommonMeta commonMetaBl14 = c328140Cmv.c.bl1();
        if (commonMetaBl14 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl14)) != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            CommonMeta commonMetaBl15 = c328140Cmv.c.bl1();
            if (commonMetaBl15 != null) {
                mapLIZ = C328180Cmz.LIZ(commonMetaBl15);
            }
            adLogUtils.getClass();
            AdLogUtils.LJIIIIZZ(strLIZIZ, strOptString, mapLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        List<ScrollNode> scrollNodes;
        Map<String, SlcElement> templates;
        TopNavVO topNavVO;
        BottomNavVO bottomNavVO;
        AnchorV4HeadV2VO headerV2;
        AnchorV4State setStateImmediate = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        BottomButtonVO bottomButtonVO = ((AnchorV4VM) aLambdaS87S0400000_7.l3).H;
        PackParsedDTO parsedDTO = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        TopBannerVO topBannerVO = null;
        if (parsedDTO != null) {
            scrollNodes = parsedDTO.getScrollNodes();
        } else {
            scrollNodes = null;
        }
        PackParsedDTO parsedDTO2 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO2 != null) {
            templates = parsedDTO2.getTemplates();
        } else {
            templates = null;
        }
        TopRightControlsVO topRightControlsVO = ((AnchorV4VM) aLambdaS87S0400000_7.l3).I;
        PackParsedDTO parsedDTO3 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO3 != null) {
            topNavVO = parsedDTO3.getTopNavVO();
        } else {
            topNavVO = null;
        }
        PackParsedDTO parsedDTO4 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO4 != null) {
            bottomNavVO = parsedDTO4.getBottomNavVO();
        } else {
            bottomNavVO = null;
        }
        PackParsedDTO parsedDTO5 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO5 != null) {
            headerV2 = parsedDTO5.getHeaderV2();
        } else {
            headerV2 = null;
        }
        PackParsedDTO parsedDTO6 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO6 != null) {
            topBannerVO = parsedDTO6.getTopBannerVO();
        }
        return setStateImmediate.copy((List) aLambdaS87S0400000_7.l2, templates, setStateImmediate.detailHeadVO, setStateImmediate.detailImageVOS, setStateImmediate.unifiedTipsVOS, setStateImmediate.guessUVOS, setStateImmediate.showGuessULike, bottomButtonVO, topRightControlsVO, setStateImmediate.halfStrandVO, setStateImmediate.questionnaireEntrance, setStateImmediate.pendantContainerVO, setStateImmediate.showMoreEntrance, setStateImmediate.smallVideoWindowVO, setStateImmediate.shopFloatEntry, setStateImmediate.playBackEntryVO, headerV2, setStateImmediate.shopRecommends, setStateImmediate.IFindSameGoods, setStateImmediate.searchSuggest, scrollNodes, (C326790Ckk) aLambdaS87S0400000_7.l0, setStateImmediate.loadingMore, setStateImmediate.hasMore, setStateImmediate.lastPageState, setStateImmediate.pendantsVOS, setStateImmediate.leftPanGuideVO, setStateImmediate.interactTime, setStateImmediate.addCartGuide, setStateImmediate.bottomTipsVisible, setStateImmediate.globalAction, setStateImmediate.pdpLynxDataAfterPack, setStateImmediate.detailImageList, setStateImmediate.supermarketCartBarData, topNavVO, bottomNavVO, topBannerVO, setStateImmediate.titleSingleLineData, setStateImmediate.galleryVO, setStateImmediate.commentPreloadData, setStateImmediate.instantRevisionRecommendData, setStateImmediate.moreVideo, setStateImmediate.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS87S0400000_7 aLambdaS87S0400000_7, Object obj) {
        List<ScrollNode> scrollNodes;
        Map<String, SlcElement> templates;
        ComponentDTO halfStrandVO;
        ComponentDTO smallVideoVO;
        ISlcAdapterItem iSlcAdapterItem;
        C0CWW c0cww;
        Long lValueOf;
        ComponentDTO shopFloatEntry;
        ComponentDTO playBackFloatEntry;
        AnchorV4HeadV2VO headerV2;
        ComponentDTO pendantInfo;
        ComponentDTO leftPanGuide;
        JSONObject jSONObjectLIZLLL;
        List<String> listLIZIZ;
        Map<String, Object> mapLIZJ;
        String strLIZ;
        TopNavVO topNavVO;
        BottomNavVO bottomNavVO;
        AnchorV4HeadV2VO headerV22;
        TopBannerVO topBannerVO;
        GalleryVO galleryVO;
        C328690Cno global;
        C328690Cno global2;
        C328690Cno global3;
        PageMeta pageMeta;
        CommonMeta commonMeta;
        Object next;
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        BottomButtonVO bottomButtonVO = ((AnchorV4VM) aLambdaS87S0400000_7.l3).H;
        PackParsedDTO parsedDTO = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        QuestionnaireEntrance questionnaireEntrance = null;
        if (parsedDTO != null) {
            scrollNodes = parsedDTO.getScrollNodes();
        } else {
            scrollNodes = null;
        }
        PackParsedDTO parsedDTO2 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO2 != null) {
            templates = parsedDTO2.getTemplates();
        } else {
            templates = null;
        }
        TopRightControlsVO topRightControlsVO = ((AnchorV4VM) aLambdaS87S0400000_7.l3).I;
        C326360Ck3 c326360Ck3 = HalfStrandVO.Companion;
        PackParsedDTO parsedDTO3 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO3 != null) {
            halfStrandVO = parsedDTO3.getHalfStrandVO();
        } else {
            halfStrandVO = null;
        }
        c326360Ck3.getClass();
        HalfStrandVO halfStrandVOLIZ = C326360Ck3.LIZ(halfStrandVO);
        C322570Cdw c322570Cdw = SmallVideoWindowVO.Companion;
        PackParsedDTO parsedDTO4 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO4 != null) {
            smallVideoVO = parsedDTO4.getSmallVideoVO();
        } else {
            smallVideoVO = null;
        }
        c322570Cdw.getClass();
        SmallVideoWindowVO smallVideoWindowVOLIZ = C322570Cdw.LIZ(smallVideoVO);
        AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS87S0400000_7.l3;
        List<ISlcAdapterItem> componentVOS = setState.getComponentVOS();
        if (componentVOS != null) {
            Iterator<T> it = componentVOS.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0CWW) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            iSlcAdapterItem = (ISlcAdapterItem) next;
        } else {
            iSlcAdapterItem = null;
        }
        if (iSlcAdapterItem instanceof C0CWW) {
            c0cww = (C0CWW) iSlcAdapterItem;
        } else {
            c0cww = null;
        }
        ActivityVO activityVOTl1 = anchorV4VM.Tl1(c0cww);
        if (activityVOTl1 != null) {
            lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
        } else {
            lValueOf = null;
        }
        C328710Cnq c328710Cnq = new C328710Cnq(lValueOf);
        C320590Cak c320590Cak = ShopFloatEntryVO.Companion;
        PackParsedDTO parsedDTO5 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO5 != null) {
            shopFloatEntry = parsedDTO5.getShopFloatEntry();
        } else {
            shopFloatEntry = null;
        }
        c320590Cak.getClass();
        ShopFloatEntryVO shopFloatEntryVOLIZ = C320590Cak.LIZ(shopFloatEntry);
        C320600Cal c320600Cal = PlayBackEntryVO.Companion;
        PackParsedDTO parsedDTO6 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO6 != null) {
            playBackFloatEntry = parsedDTO6.getPlayBackFloatEntry();
        } else {
            playBackFloatEntry = null;
        }
        AnchorV4HeadVO anchorV4HeadVO = (AnchorV4HeadVO) ((AnchorV4VM) aLambdaS87S0400000_7.l3).Al1(ComponentIDs.HEAD_SLIDES.getId());
        PackParsedDTO parsedDTO7 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO7 != null) {
            headerV2 = parsedDTO7.getHeaderV2();
        } else {
            headerV2 = null;
        }
        boolean z = ((AnchorV4VM) aLambdaS87S0400000_7.l3).sl1().LIZ;
        boolean fromCache = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getFromCache();
        c320600Cal.getClass();
        PlayBackEntryVO playBackEntryVOLIZ = C320600Cal.LIZ(playBackFloatEntry, anchorV4HeadVO, headerV2, z, fromCache);
        C326370Ck4 c326370Ck4 = PendantsComponentVO.Companion;
        PackParsedDTO parsedDTO8 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO8 != null) {
            pendantInfo = parsedDTO8.getPendantInfo();
        } else {
            pendantInfo = null;
        }
        c326370Ck4.getClass();
        Map<String, PendantsComponentVO> mapLIZ = C326370Ck4.LIZ(pendantInfo);
        C320530Cae c320530Cae = LeftPanGuideVO.Companion;
        PackParsedDTO parsedDTO9 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO9 != null) {
            leftPanGuide = parsedDTO9.getLeftPanGuide();
        } else {
            leftPanGuide = null;
        }
        c320530Cae.getClass();
        LeftPanGuideVO leftPanGuideVOLIZ = C320530Cae.LIZ(leftPanGuide);
        C328650Cnk c328650CnkLIZ = C328720Cnr.LIZ((PackResponseDTO) aLambdaS87S0400000_7.l1);
        PackParsedDTO parsedDTO10 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO10 != null && (pageMeta = parsedDTO10.getPageMeta()) != null && (commonMeta = pageMeta.getCommonMeta()) != null) {
            jSONObjectLIZLLL = C328180Cmz.LIZLLL(commonMeta);
        } else {
            jSONObjectLIZLLL = null;
        }
        PackParsedDTO parsedDTO11 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO11 != null && (global3 = parsedDTO11.getGlobal()) != null) {
            listLIZIZ = global3.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        PackParsedDTO parsedDTO12 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO12 != null && (global2 = parsedDTO12.getGlobal()) != null) {
            mapLIZJ = global2.LIZJ();
        } else {
            mapLIZJ = null;
        }
        PackParsedDTO parsedDTO13 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO13 != null && (global = parsedDTO13.getGlobal()) != null) {
            strLIZ = global.LIZ();
        } else {
            strLIZ = null;
        }
        PackParsedDTO parsedDTO14 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO14 != null) {
            topNavVO = parsedDTO14.getTopNavVO();
        } else {
            topNavVO = null;
        }
        PackParsedDTO parsedDTO15 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO15 != null) {
            bottomNavVO = parsedDTO15.getBottomNavVO();
        } else {
            bottomNavVO = null;
        }
        PackParsedDTO parsedDTO16 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO16 != null) {
            headerV22 = parsedDTO16.getHeaderV2();
        } else {
            headerV22 = null;
        }
        PackParsedDTO parsedDTO17 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO17 != null) {
            topBannerVO = parsedDTO17.getTopBannerVO();
        } else {
            topBannerVO = null;
        }
        PackParsedDTO parsedDTO18 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO18 != null) {
            galleryVO = parsedDTO18.getGalleryVO();
        } else {
            galleryVO = null;
        }
        PackParsedDTO parsedDTO19 = ((PackResponseDTO) aLambdaS87S0400000_7.l1).getParsedDTO();
        if (parsedDTO19 != null) {
            questionnaireEntrance = parsedDTO19.getQuestionnaireEntrance();
        }
        return setState.copy((List) aLambdaS87S0400000_7.l2, templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, bottomButtonVO, topRightControlsVO, halfStrandVOLIZ, C328730Cns.LIZ(questionnaireEntrance), setState.pendantContainerVO, setState.showMoreEntrance, smallVideoWindowVOLIZ, shopFloatEntryVOLIZ, playBackEntryVOLIZ, headerV22, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, scrollNodes, (C326790Ckk) aLambdaS87S0400000_7.l0, setState.loadingMore, setState.hasMore, c328710Cnq, mapLIZ, leftPanGuideVOLIZ, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, c328650CnkLIZ, jSONObjectLIZLLL, listLIZIZ, mapLIZJ, topNavVO, bottomNavVO, topBannerVO, setState.titleSingleLineData, galleryVO, strLIZ, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S0400000_7(ToastElement toastElement, ToastElement toastElement2, Context context, AnchorV4VM anchorV4VM, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = toastElement;
        this.l1 = toastElement2;
        this.l0 = context;
        this.l2 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S0400000_7(AnchorV4VM anchorV4VM, AnchorV4VM anchorV4VM2, PackResponseDTO packResponseDTO, List<? extends ISlcAdapterItem> list, C326790Ckk c326790Ckk) {
        super(1);
        this.$t = c326790Ckk;
        this.l3 = anchorV4VM;
        this.l1 = anchorV4VM2;
        this.l2 = packResponseDTO;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0400000_7(AdjustEventSubscribe adjustEventSubscribe, YataAdjustPerfMonitor yataAdjustPerfMonitor, C0E62 c0e62, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l3 = adjustEventSubscribe;
        this.l0 = yataAdjustPerfMonitor;
        this.l2 = c0e62;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0400000_7(SkuChainInfo skuChainInfo, SkuBizContext skuBizContext, Uri uri, SkuParams skuParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = skuChainInfo;
        this.l0 = skuBizContext;
        this.l3 = uri;
        this.l2 = skuParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S0400000_7(Function1 function1, Function1<? super RECEIVER, Unit> function12, Function2<? super RECEIVER, ? super Throwable, Unit> function2, Function2<? super RECEIVER, ? super T, Unit> function22, ReceiverHolder<? extends RECEIVER> receiverHolder) {
        super(1);
        this.$t = receiverHolder;
        this.l2 = function1;
        this.l1 = function12;
        this.l3 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S0400000_7(Activity activity, Activity activity2, ThirdParam thirdParam, AnchorV4VM anchorV4VM, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = activity;
        this.l2 = activity2;
        this.l3 = thirdParam;
        this.l1 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0400000_7(C334920Cxr c334920Cxr, TextView textView, TextView textView2, View view, int i) {
        super(1);
        this.$t = i;
        this.l3 = c334920Cxr;
        this.l2 = textView;
        this.l1 = textView2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0400000_7(KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l1 = kProperty12;
        this.l2 = kProperty13;
        this.l3 = kProperty14;
    }
}
