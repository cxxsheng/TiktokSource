package kotlin.jvm.internal;

import X.C0D5H;
import X.C0E05;
import X.C0E26;
import X.C1886380z4z;
import X.C337140D3l;
import X.C353090Dm4;
import X.C359640Dwd;
import X.C362080E1j;
import X.C362400E2p;
import X.C612440NtP;
import X.InterfaceC362140E1p;
import Y.AActionS573S0100000_7;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpImageOpt;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.widget.linkedlist.OrderSearchResultLinkedScrollView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ALambdaS121S0110000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        C0D5H c0d5h = ((C362080E1j) aLambdaS121S0110000_7.l0).a;
        boolean z = aLambdaS121S0110000_7.z1;
        RecyclerView.Adapter adapter = c0d5h.getAdapter();
        if (adapter != null) {
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                if (z) {
                    c0d5h.smoothScrollToPosition(iIntValue - 1);
                } else {
                    c0d5h.scrollToPosition(iIntValue - 1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        C0D5H c0d5h = ((C362080E1j) aLambdaS121S0110000_7.l0).a;
        boolean z = aLambdaS121S0110000_7.z1;
        RecyclerView.Adapter adapter = c0d5h.getAdapter();
        if (adapter != null) {
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() > 0) {
                numValueOf.intValue();
                if (z) {
                    c0d5h.smoothScrollToPosition(0);
                } else {
                    c0d5h.scrollToPosition(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpScreenEnd  fastMode:");
        sb.append(aLambdaS121S0110000_7.z1);
        sb.append("  needLoadMore:");
        OrderListRefreshHelper orderListRefreshHelper = ((OrderListFragment) aLambdaS121S0110000_7.l0).G;
        if (orderListRefreshHelper != null) {
            boolValueOf = Boolean.valueOf(orderListRefreshHelper.LIZIZ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpScreenEnd  fastMode:");
        sb.append(aLambdaS121S0110000_7.z1);
        sb.append("  needLoadMore:");
        sb.append(((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).d4().LIZIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isClientCache：");
        sb.append(aLambdaS121S0110000_7.z1);
        sb.append("; eventName:");
        sb.append(((C353090Dm4) aLambdaS121S0110000_7.l0).LIZIZ);
        sb.append(';');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS121S0110000_7 aLambdaS121S0110000_7) throws Exception {
        BaseLinkedScrollView baseLinkedScrollView;
        KeyEvent.Callback callback;
        InterfaceC362140E1p interfaceC362140E1p;
        boolean z;
        if (!aLambdaS121S0110000_7.z1 && (callback = (baseLinkedScrollView = (BaseLinkedScrollView) aLambdaS121S0110000_7.l0).c) != null && (callback instanceof InterfaceC362140E1p) && (interfaceC362140E1p = (InterfaceC362140E1p) callback) != null) {
            boolean z2 = true;
            if (baseLinkedScrollView.a.getBottom() > GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY((BaseLinkedScrollView) aLambdaS121S0110000_7.l0) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY((BaseLinkedScrollView) aLambdaS121S0110000_7.l0) > ((BaseLinkedScrollView) aLambdaS121S0110000_7.l0).a.getTop()) {
                z = true;
            } else {
                z = false;
            }
            if (!interfaceC362140E1p.LIZ() && !interfaceC362140E1p.isLoading()) {
                z2 = false;
            }
            BaseLinkedScrollView baseLinkedScrollView2 = (BaseLinkedScrollView) aLambdaS121S0110000_7.l0;
            boolean zLJII = baseLinkedScrollView2.LJII(baseLinkedScrollView2.d);
            if (z && ((BaseLinkedScrollView) aLambdaS121S0110000_7.l0).a.LIZIZ() && z2 && !zLJII) {
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("BaseLinkedScrollView", AFLambdaS303S0000000_7.get$arr$(507));
                ((BaseLinkedScrollView) aLambdaS121S0110000_7.l0).a.LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        final int i;
        OrderListViewModel orderListViewModel = ((OrderListRefreshHelper) aLambdaS121S0110000_7.l0).LIZIZ;
        final C0E26 c0e26 = orderListViewModel.b.LJFF;
        if (c0e26 == null) {
            OrderCommonErrorMonitorKt.LIZ(orderListViewModel.c, "SERIOUS_BUSINESS_ERROR", "OrderListRefreshHelper-sideSlipTabToRefresh: selectedTab is null", MapsKt__MapsKt.emptyMap());
        } else {
            final boolean z = aLambdaS121S0110000_7.z1;
            if (z) {
                i = c0e26.LJ;
            } else {
                i = c0e26.LIZJ;
            }
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRefreshHelper", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper$sideSlipTabToRefresh$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sideSlipTabToRefresh toRight:");
                    sb.append(z);
                    sb.append("  changeTabId:");
                    sb.append(i);
                    sb.append("  selectTabId:");
                    sb.append(c0e26.LIZLLL);
                    return StringBuilderCache.release(sb);
                }
            });
            OrderListFragment orderListFragment = ((OrderListRefreshHelper) aLambdaS121S0110000_7.l0).LIZ;
            OrderListRequestType orderListRequestType = OrderListRequestType.SIDE_SLIP_TAB_REQUEST;
            orderListFragment.getClass();
            Intrinsics.checkNotNullParameter(orderListRequestType, "<set-?>");
            orderListFragment.q = orderListRequestType;
            OrderListRefreshHelper orderListRefreshHelper = (OrderListRefreshHelper) aLambdaS121S0110000_7.l0;
            OrderCommonErrorMonitorKt.LIZJ(orderListRefreshHelper.LIZIZ.c, "OrderListRefreshHelper-changeTabInner", new ALambdaS29S1201000_7(orderListRefreshHelper, OrderListTracker.ChangeTabType.SLIDE, i, "slideChangeTab", 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS121S0110000_7 aLambdaS121S0110000_7) {
        ComponentDTO bottomButton;
        VO vo;
        JsonObject display;
        JsonArray asJsonArray;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        JsonArray asJsonArray2;
        JsonElement jsonElement;
        String asString;
        PackParsedDTO parsedDTO;
        List<ISlice> components;
        PackParsedDTO parsedDTO2;
        AnchorV4HeadV2VO headerV2;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media;
        ImageModel image;
        ECUrlModel remote;
        List<String> urlList;
        String str;
        PackResponseDTO packResponseDTO = (PackResponseDTO) aLambdaS121S0110000_7.l0;
        boolean z = aLambdaS121S0110000_7.z1;
        try {
            ArrayList arrayList = new ArrayList();
            if (packResponseDTO != null && (parsedDTO2 = packResponseDTO.getParsedDTO()) != null && (headerV2 = parsedDTO2.getHeaderV2()) != null && (cells = headerV2.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.firstOrNull((List) cells)) != null && (media = headerContentModel.getMedia()) != null && (image = media.getImage()) != null && (remote = image.getRemote()) != null && (urlList = remote.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                arrayList.add(str);
            }
            if (C337140D3l.LIZIZ() && C337140D3l.LIZIZ.LJIIIZ()) {
                if (packResponseDTO != null && (parsedDTO = packResponseDTO.getParsedDTO()) != null && (components = parsedDTO.getComponents()) != null) {
                    int i = 0;
                    for (Object obj : components) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ISlice iSlice = (ISlice) obj;
                        if (z || arrayList.size() < 11) {
                            PdpImageOpt.LIZJ(iSlice, arrayList);
                        }
                        i = i2;
                    }
                }
                JsonObject jsonObject = null;
                if (packResponseDTO != null) {
                    try {
                        PackParsedDTO parsedDTO3 = packResponseDTO.getParsedDTO();
                        if (parsedDTO3 != null && (bottomButton = parsedDTO3.getBottomButton()) != null && (vo = bottomButton.getVo()) != null && (display = vo.getDisplay()) != null) {
                            JsonObject asJsonObject4 = display.getAsJsonObject("left_items");
                            if (asJsonObject4 != null && (asJsonArray = asJsonObject4.getAsJsonArray("button_list")) != null) {
                                Iterator<JsonElement> it = asJsonArray.iterator();
                                while (it.hasNext()) {
                                    JsonElement next = it.next();
                                    if (next != null && (asJsonObject = next.getAsJsonObject()) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("icon")) != null && (asJsonObject3 = asJsonObject2.getAsJsonObject("url_model")) != null && (asJsonArray2 = asJsonObject3.getAsJsonArray("url_list")) != null && asJsonArray2.size() > 0 && (jsonElement = asJsonArray2.get(0)) != null && (asString = jsonElement.getAsString()) != null) {
                                        arrayList.add(asString);
                                    }
                                }
                            }
                            jsonObject = display;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.dat.AnchorV4Repository$preloadImages$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                Result.m1866constructorimpl(jsonObject);
            }
            C1886380z4z.LJII.getClass();
            C1886380z4z c1886380z4zLIZ = C612440NtP.LIZ("ec_product_preload_image");
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ImageExtensionsKt.LJJIFFI(null, null, c1886380z4zLIZ, (String) it2.next(), null, Priority.IMMEDIATE, null, null, true);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.dat.AnchorV4Repository$preloadImages$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS121S0110000_7 aLambdaS121S0110000_7) throws Throwable {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", new ALambdaS121S0110000_7(aLambdaS121S0110000_7.z1, (OrderSearchResultActivity) aLambdaS121S0110000_7.l0, 7));
        if (!aLambdaS121S0110000_7.z1) {
            C0E05 c0e05 = ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).s;
            if (c0e05 != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
                orderCommonBusinessMonitor.LJIIJJI();
            }
            if (((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).d4().LIZIZ()) {
                ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).h4().LJ();
            } else {
                ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).d4().LJFF();
                Disposable disposableSubscribe = Completable.timer(ECSettingKeys.getEC_ORDER_CONFIG().getHideSkeletonDelayDuration(), TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS573S0100000_7((OrderSearchResultActivity) aLambdaS121S0110000_7.l0, 8));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C362400E2p.LIZ(disposableSubscribe, (OrderSearchResultActivity) aLambdaS121S0110000_7.l0);
            }
        }
        ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).j4().b.LIZIZ = false;
        OrderSearchResultActivity orderSearchResultActivity = (OrderSearchResultActivity) aLambdaS121S0110000_7.l0;
        if (orderSearchResultActivity.j) {
            orderSearchResultActivity.j = false;
            C359640Dwd c359640Dwd = orderSearchResultActivity.j4().d;
            c359640Dwd.getClass();
            c359640Dwd.LIZ("valid_page_view", MapsKt__MapsKt.emptyMap());
        }
        OrderSearchResultLinkedScrollView orderSearchResultLinkedScrollView = ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).f7212m;
        if (orderSearchResultLinkedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
            orderSearchResultLinkedScrollView = null;
        }
        final View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) ViewKt.getChildren(orderSearchResultLinkedScrollView.getYataRecyclerView()));
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0E0S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (view.getHeight() == 0) {
                        C0DU9.LIZLLL(view, 1);
                    }
                }
            });
        }
        final View view2 = (View) CollectionsKt___CollectionsKt.lastOrNull((List) ViewKt.getChildren(orderSearchResultLinkedScrollView.getYataRecyclerView()));
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0E0T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (view2.getHeight() == 0) {
                        C0DU9.LIZLLL(view2, 1);
                    }
                }
            });
        }
        C0E05 c0e052 = ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).s;
        if (c0e052 != null && (orderCommonFirstScreenMonitor3 = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.YATA_RENDER_END);
        }
        C0E05 c0e053 = ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).s;
        if (c0e053 != null && (orderCommonFirstScreenMonitor2 = c0e053.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.INTERACTIVE);
        }
        C0E05 c0e054 = ((OrderSearchResultActivity) aLambdaS121S0110000_7.l0).s;
        if (c0e054 != null && (orderCommonFirstScreenMonitor = c0e054.LIZ) != null) {
            orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.END);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS121S0110000_7 r11) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS121S0110000_7.invoke$5(kotlin.jvm.internal.ALambdaS121S0110000_7):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(PackResponseDTO packResponseDTO, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = packResponseDTO;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(C362080E1j c362080E1j, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c362080E1j;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(OrderListRefreshHelper orderListRefreshHelper, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = orderListRefreshHelper;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(boolean z, BaseLinkedScrollView baseLinkedScrollView, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = baseLinkedScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(boolean z, OrderListFragment orderListFragment, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = orderListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(boolean z, C353090Dm4 c353090Dm4, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c353090Dm4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0110000_7(boolean z, OrderSearchResultActivity orderSearchResultActivity, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = orderSearchResultActivity;
    }
}
