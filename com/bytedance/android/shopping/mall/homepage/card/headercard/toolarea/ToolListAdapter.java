package com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea;

import X.C0N49;
import X.C0N4B;
import X.C0N4C;
import X.C0N4D;
import X.C0NBR;
import X.C5643021u;
import X.C585190MqY;
import X.C590830Mze;
import X.C591350N1e;
import X.C592310N4w;
import X.InterfaceC590870Mzi;
import Y.ACallableS17S0301000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.CornerType;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolListAdapter;
import com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS106S0201000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ToolListAdapter extends ListAdapter<ToolVO, ToolViewHolder> implements InterfaceC590870Mzi {
    public final C590830Mze b;
    public final C0N4D c;
    public final C0N4C d;
    public List<ToolVO> e;
    public RecyclerView f;
    public final int g;
    public final boolean h;
    public final C0N49 i;
    public final Function0<Boolean> j;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
    }

    @Override // X.InterfaceC590870Mzi
    public final void onRelease() {
    }

    @Override // X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final ToolVO getItem(int i) {
        try {
            if (i >= getItemCount()) {
                return null;
            }
            return (ToolVO) super.getItem(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.hea1.too11.too32", "git", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void LLLLJI(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        String componentId;
        C590830Mze c590830Mze = this.b;
        if (!c590830Mze.h && c590830Mze.i) {
            Map<String, Object> globalProps = c590830Mze.b.LIZIZ.getGlobalProps();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= 0) {
                    int i = iFindLastVisibleItemPosition + 1;
                    while (iFindFirstVisibleItemPosition < i) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                        RecyclerView recyclerView2 = this.f;
                        if (recyclerView2 != null) {
                            int width = recyclerView2.getWidth();
                            if (viewHolderFindViewHolderForAdapterPosition != null) {
                                int left = viewHolderFindViewHolderForAdapterPosition.itemView.getLeft();
                                int right = viewHolderFindViewHolderForAdapterPosition.itemView.getRight();
                                if (right - left > 0 && right > 0 && left < width) {
                                    ToolVO item = getItem(iFindFirstVisibleItemPosition);
                                    ECMallFeed eCMallFeed = this.b.b;
                                    if (item == null || (componentId = item.getComponentId()) == null) {
                                        componentId = "";
                                    }
                                    eCMallFeed.LJJIJLIJ(componentId);
                                    Single.fromCallable(new ACallableS17S0301000_14(this, iFindFirstVisibleItemPosition, item, globalProps, 0)).subscribeOn(Schedulers.single()).subscribe();
                                }
                            }
                        }
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0N49] */
    public ToolListAdapter(C590830Mze mallContext) {
        IHybridHostABService hostAB;
        Object value;
        super(new DiffUtil.ItemCallback<ToolVO>() { // from class: X.0N4F
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(ToolVO oldItem, ToolVO newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(ToolVO toolVO, ToolVO toolVO2) {
                ToolVO oldItem = toolVO;
                ToolVO newItem = toolVO2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getComponentId(), newItem.getComponentId());
            }
        });
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.b = mallContext;
        this.c = new C0N4D(mallContext);
        this.d = new C0N4C(mallContext);
        Intrinsics.checkNotNullParameter(72, "dp");
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context = mallContext.a;
        eCDensityUtil.getClass();
        this.g = ECDensityUtil.LIZJ(72, context, true);
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_tool_list_report_by_item_size", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_tool_list_report_by_item_size");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        this.h = num.intValue() == 1;
        this.i = new RecyclerView.OnScrollListener() { // from class: X.0N49
            public final long a = 10;
            public long b;
            public int c;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                String componentId;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                this.c += i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.b < this.a) {
                    return;
                }
                this.b = jCurrentTimeMillis;
                final ToolListAdapter toolListAdapter = this.d;
                if (toolListAdapter.h) {
                    int i3 = this.c;
                    C590830Mze c590830Mze = toolListAdapter.b;
                    if (!c590830Mze.h && c590830Mze.i) {
                        final int iCeil = ((int) Math.ceil(i3 / toolListAdapter.g)) + 4;
                        final ToolVO item = toolListAdapter.getItem(iCeil);
                        ECMallFeed eCMallFeed = toolListAdapter.b.b;
                        if (item == null || (componentId = item.getComponentId()) == null) {
                            componentId = "";
                        }
                        eCMallFeed.LJJIJLIJ(componentId);
                        Single.fromCallable(new Callable() { // from class: X.0N4A
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                C0N4C c0n4c = toolListAdapter.d;
                                int i4 = iCeil;
                                ToolVO toolVO = item;
                                c0n4c.getClass();
                                C5643021u.LIZIZ(new ALambdaS106S0201000_14(toolVO, c0n4c, i4, 1));
                                return Unit.INSTANCE;
                            }
                        }).subscribeOn(Schedulers.single()).subscribe();
                        return;
                    }
                    return;
                }
                toolListAdapter.LLLLJI(recyclerView);
            }
        };
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        this.j = (Function0) callScope.getCallResult().value;
        mallContext.LIZ(this);
    }

    public final void LLLLL(List<ToolVO> list, ToolVO toolVO) {
        ECHybridExtensionsKt.LIZIZ(new ALambdaS288S0300000_14(this, (ToolListAdapter) list, (List<ToolVO>) toolVO, (ToolVO) 21));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = ToolViewHolder.j;
        C590830Mze mallContext = this.b;
        C0N4C toolReporter = this.d;
        Function0<Boolean> function0 = this.j;
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(toolReporter, "toolReporter");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ToolViewHolder(new C0N4B(context), mallContext, toolReporter, function0);
    }

    public final void LLLLLIL(List<ToolVO> list, ToolVO toolVO) {
        if (list == null || list.isEmpty()) {
            List<ToolVO> list2 = this.e;
            if (list2 != null && !list2.isEmpty()) {
                list = this.e;
            } else {
                try {
                    list = (List) C591350N1e.LIZJ().fromJson("[{\"name\":\"tool_order\",\"title\":\"我的订单\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/7b5e67848ba94584948a8af77c86ea82~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://webcast_lynxview?type=fullscreen&hide_nav_bar=1&enable_pad_adapter=1&screen_size_adaptation=1&trans_status_bar=1&web_bg_color=ffffff&status_bar_color=black&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Ffalcon%2Fdouyin%2Fecommerce_orders_douyin%2Fapp_new%2Ftemplate.js%3Fenter_from%3Dmall_homepage_request%26tab_id%3D0&enter_from=mall_homepage_request&show_small_window=&api_migration_gray=1\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/6b0355f9df4b4d76b5344762976adf7f~tplv-5bio2hw93e-origin.png\",\"create_time\":1684218631,\"card_type\":0,\"resource_id\":\"79984\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"2\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1730390399,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_charge\",\"title\":\"手机充值\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/9ed2e11909434a2cb46a4ab687930a35~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_fxg_life_lynx%2Fpages%2Fphone%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&status_bar_color=white&source=recharge_xtab_homepage&web_bg_color=ffffff\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/161fadf571174022aff7f86f604810df~tplv-5bio2hw93e-origin.png\",\"create_time\":1698292286,\"card_type\":0,\"resource_id\":\"96065\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"17\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1822838399,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_customer_msg\",\"title\":\"客服消息\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/6f7be98067c348f99613f249d3790b3f~tplv-5bio2hw93e-origin.png\",\"link\":\"aweme://ecomcs_im/message_list?origin_enter_from=mall\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/f7044bb307b44ea2b61cfbde16b5bce7~tplv-5bio2hw93e-origin.png\",\"create_time\":1690461716,\"card_type\":0,\"resource_id\":\"87378\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"5\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1730390399,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_following_shop\",\"title\":\"关注店铺\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/4de1ad1e4c844845bb652325bb6e6deb~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_shop_subpage_dynamic%2Fapp%2Ffollowed_shop%2Ftemplate.js&status_bar_color=black&hide_nav_bar=1&add_safe_area_height=0&trans_status_bar=1&web_bg_color=%23ffffffff&top_level=1&window_floating=0&use_real_screen_height=1&enable_latch=1&entrance_location=101&enable_pad_adapter=1&screen_size_adaptation=1&initialProps=%5B%22storage%3AFOLLOW_SHOP_FULL_MODE%22%2C%22current_user%22%5D\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/473cdbc0519b4260bfcc23205a8a9237~tplv-5bio2hw93e-origin.png\",\"create_time\":1695801835,\"card_type\":0,\"resource_id\":\"93464\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"28\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1793375999,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_try\",\"title\":\"试用领取\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/3909ae3e8d154db18f37cd518dcb3ba0~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://webcast_lynxview?enable_latch=1&hide_nav_bar=1&hide_status_bar=0&inject_config_channel=ecommerce_brand_new_product_trial_aweme&retention=0&status_bar_color=black&top_level=1&trans_status_bar=1&type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_brand_new_product_trial_aweme%2Fhome%2Ftemplate.js&web_bg_color=%23ffffffff&title_type=1&channel_scene=brand_try_introduce_home_tool\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/581947ff209d426ca0c6a4064234f83d~tplv-5bio2hw93e-origin.png\",\"create_time\":1697684469,\"card_type\":0,\"resource_id\":\"94941\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"29\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1917705599,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_fav\",\"title\":\"收藏\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/e9db5ba83a734940ba9976227f92324e~tplv-5bio2hw93e-origin.png\",\"link\":\"aweme://favorite?tab_name=goods&type=6\",\"tip\":{\"type\":0,\"data\":\"33\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/4a0096f64c4d4e9ea95d3b42e7dd8701~tplv-5bio2hw93e-origin.png\",\"create_time\":1684218596,\"card_type\":0,\"resource_id\":\"79982\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"9\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1793289599,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_comment\",\"title\":\"评价中心\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/e966578a920046bdaf5081543f589916~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_evaluation_aweme%2Flist%2Ftemplate.js%3Fenter_from%3Dcenter%26tab_id%3D&hide_nav_bar=1&hide_status_bar=0&status_bar_bg_color=white&load_taro=0&status_bar_color=black&trans_status_bar=1&enable_pad_adapter=1&container_bg_color=ffffff&screen_size_adaptation=1\",\"tip\":{\"type\":0,\"data\":\"1\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/ee801bb102a740fbae7e9c10ad34f19d~tplv-5bio2hw93e-origin.png\",\"create_time\":1694506683,\"card_type\":0,\"resource_id\":\"91383\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"3\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1793375999,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_coupon_notip\",\"title\":\"券红包\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/374cb285898643ad85a5fc6c5d709c9f~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_fe_promotion_coupon_centre_aweme%2Fhtml%2Fpages%2Fhome%2Findex.html%3Ftab%3Dcoupon%26enter_from%3Dorder_center&hide_nav_bar=1&hide_status_bar=0&trans_status_bar=1&use_wk_falcon=1&status_bar_color=black&web_bg_color=ffffff\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/6f5ebc1f71784ecdb9caf25e2dc41a8a~tplv-5bio2hw93e-origin.png\",\"create_time\":1684218499,\"card_type\":0,\"resource_id\":\"79981\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"6\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1730390399,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}},{\"name\":\"tool_cpay\",\"title\":\"抖音月付\",\"subtitle\":\"\",\"icon\":\"\",\"light_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/43643daa62a240709ae9f6ffb364abc2~tplv-5bio2hw93e-origin.png\",\"link\":\"sslocal://cjpay?canvas_mode=1&url=https%3A%2F%2Ff-cpay.snssdk.com%2Ffeoffline%2Fcpay%2Frouter.html%3Fcanvas_mode%3D1%26cpsource%3Ddyds_order_center_new\",\"tip\":{\"type\":0,\"data\":\"\",\"style\":0},\"location\":0,\"dark_icon\":\"https://p3-ecop-imagex.byteimg.com/tos-cn-i-5bio2hw93e/4caf7e97b3c044779889d1e9fa8ed56e~tplv-5bio2hw93e-origin.png\",\"create_time\":1684217986,\"card_type\":0,\"resource_id\":\"79972\",\"fgUrl\":\"\",\"extra\":\"\",\"bg_url_1\":\"\",\"tag_url\":\"\",\"tag_url_1\":\"\",\"module_id\":\"tool_list\",\"component_id\":\"10\",\"data\":{\"items\":[],\"extra\":{}},\"activity_tab_id\":\"\",\"text_list\":[],\"tag_url_2\":\"\",\"bg_url_2\":\"\",\"end_time\":1730390399,\"bcm\":{\"bcm_em_id\":\"\",\"bcm_em\":\"\"}}]", new C592310N4w(List.class, new Type[]{ToolVO.class}));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.mo.too38", "gdeftooli", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return;
                }
            }
            if (list == null) {
                return;
            }
        }
        if (!list.isEmpty()) {
            this.e = list;
            C5643021u.LIZIZ(new ALambdaS288S0300000_14(this, (ToolListAdapter) list, (List<ToolVO>) toolVO, (ToolVO) 22));
            submitList(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v71, types: [T, java.lang.Boolean] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String type;
        int iLIZJ;
        int iLIZJ2;
        ToolViewHolder holder = (ToolViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ToolVO item = getItem(i);
        if (item != null) {
            holder.itemView.setVisibility(0);
            holder.i = item;
            holder.a.setTag(item.getName());
            View anchorView = holder.a.getAnchorView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tool-list-anchor-");
            sb.append(holder.getAdapterPosition());
            anchorView.setTag(StringBuilderCache.release(sb));
            View anchorViewRight = holder.a.getAnchorViewRight();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tool-list-anchor-");
            sb2.append(holder.getAdapterPosition());
            sb2.append("-right");
            anchorViewRight.setTag(StringBuilderCache.release(sb2));
            View anchorViewLeft = holder.a.getAnchorViewLeft();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tool-list-anchor-");
            sb3.append(holder.getAdapterPosition());
            sb3.append("-left");
            anchorViewLeft.setTag(StringBuilderCache.release(sb3));
            View anchorViewBottomLeft = holder.a.getAnchorViewBottomLeft();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tool-list-anchor-bottom-left-");
            sb4.append(holder.getAdapterPosition());
            anchorViewBottomLeft.setTag(StringBuilderCache.release(sb4));
            String darkIcon = item.getDarkIcon();
            if (darkIcon != null) {
                C585190MqY.LIZJ(holder.f, darkIcon, holder.b.k);
            }
            String title = item.getTitle();
            if (title != null && title.length() != 0) {
                holder.g.setText(item.getTitle());
            }
            ToolVO.Corner corner = item.getCorner();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            holder.h.c = ((Boolean) callScope.getCallResult().value).booleanValue();
            String type2 = null;
            Integer intOrNull = null;
            if (corner != null) {
                type = corner.getType();
            } else {
                type = null;
            }
            if (Intrinsics.areEqual(type, CornerType.TEXT.getValue())) {
                if (corner.getCanShow()) {
                    String text = corner.getText();
                    if (text != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(text);
                    }
                    if (intOrNull != null && intOrNull.intValue() > 0) {
                        if (intOrNull.intValue() > 99) {
                            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                            Context context = holder.e;
                            eCDensityUtil.getClass();
                            iLIZJ2 = ECDensityUtil.LIZJ(17, context, true);
                        } else {
                            ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
                            Context context2 = holder.e;
                            eCDensityUtil2.getClass();
                            iLIZJ2 = ECDensityUtil.LIZJ(27, context2, true);
                        }
                        holder.h.setTranslationX(iLIZJ2);
                        holder.h.setTranslationY(0.0f);
                        holder.h2();
                        BadgeView badgeView = holder.h;
                        int iIntValue = intOrNull.intValue();
                        badgeView.setMode(2);
                        badgeView.setCount(iIntValue);
                        badgeView.setVisibility(0);
                        return;
                    }
                    String text2 = corner.getText();
                    if (text2 != null && text2.length() != 0) {
                        holder.h.setMode(3);
                        if (corner.getText().length() >= 3) {
                            ECDensityUtil eCDensityUtil3 = ECDensityUtil.INSTANCE;
                            Context context3 = holder.e;
                            eCDensityUtil3.getClass();
                            iLIZJ = ECDensityUtil.LIZJ(17, context3, true);
                        } else {
                            ECDensityUtil eCDensityUtil4 = ECDensityUtil.INSTANCE;
                            Context context4 = holder.e;
                            eCDensityUtil4.getClass();
                            iLIZJ = ECDensityUtil.LIZJ(27, context4, true);
                        }
                        String text3 = corner.getText();
                        if (text3.length() > 6) {
                            text3 = text3.substring(0, 6);
                            Intrinsics.checkNotNullExpressionValue(text3, "substring(...)");
                        }
                        holder.h.setText(text3);
                        holder.h.setTranslationX(iLIZJ);
                        holder.h.setTranslationY(0.0f);
                        holder.h2();
                        holder.h.LJJ();
                        return;
                    }
                    holder.h.hide();
                    return;
                }
            } else {
                if (corner != null) {
                }
                if (!Intrinsics.areEqual(type2, CornerType.DOT.getValue()) && corner.getCanShow()) {
                    holder.h.setMode(1);
                    ECDensityUtil eCDensityUtil5 = ECDensityUtil.INSTANCE;
                    Context context5 = holder.e;
                    eCDensityUtil5.getClass();
                    int iLIZJ3 = ECDensityUtil.LIZJ(30, context5, true);
                    int iLIZJ4 = ECDensityUtil.LIZJ(1, holder.e, true);
                    holder.h.setTranslationX(iLIZJ3);
                    holder.h.setTranslationY(iLIZJ4);
                    holder.h.setBadgeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.e, R.color.__res_0x7f0619e9));
                    holder.h.LJJ();
                    return;
                }
                holder.h.hide();
            }
            type2 = corner.getType();
            if (!Intrinsics.areEqual(type2, CornerType.DOT.getValue())) {
            }
            holder.h.hide();
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        final RecyclerView recyclerView;
        if (z && Intrinsics.areEqual(bool, Boolean.FALSE) && z2 && (recyclerView = this.f) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0N48
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String componentId;
                    ToolListAdapter toolListAdapter = this.a;
                    if (toolListAdapter.h) {
                        C590830Mze c590830Mze = toolListAdapter.b;
                        if (!c590830Mze.h && c590830Mze.i) {
                            Map<String, Object> globalProps = c590830Mze.b.LIZIZ.getGlobalProps();
                            int i = 0;
                            do {
                                ToolVO item = toolListAdapter.getItem(i);
                                ECMallFeed eCMallFeed = toolListAdapter.b.b;
                                if (item == null || (componentId = item.getComponentId()) == null) {
                                    componentId = "";
                                }
                                eCMallFeed.LJJIJLIJ(componentId);
                                Single.fromCallable(new ACallableS17S0301000_14(toolListAdapter, i, item, globalProps, 1)).subscribeOn(Schedulers.single()).subscribe();
                                i++;
                            } while (i < 5);
                            return;
                        }
                        return;
                    }
                    toolListAdapter.LLLLJI(recyclerView);
                }
            });
        }
    }
}
