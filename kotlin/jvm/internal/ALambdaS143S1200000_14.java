package kotlin.jvm.internal;

import X.C0A42;
import X.C0N50;
import X.C0NFS;
import X.C0OOQ;
import X.C0OP6;
import X.C0OV4;
import X.C0OXX;
import X.C2270208oD;
import X.C583890MoS;
import X.C589570Mxc;
import X.C589660Mxl;
import X.C591980N3p;
import X.C593550N9q;
import X.C610220Npp;
import X.C610240Npr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.bridge.SaasAuthenticationBridge;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ImagePreloadConfig;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.ui.ApertureView;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.messagev2.interceptor.UpdatePopPromotionInterceptor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListHintBarPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.card.common.ECLynxCardMonitorHolder;
import com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.store.lifecycle.ShopPicPreloadLifecycle;
import com.bytedance.android.window.shop.home.presenter.plugin.eventcard.ECWindowEventHandlePlugin$prepareLynxEventCard$1$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS143S1200000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(C583890MoS c583890MoS, String str, ECHybridNetworkVO eCHybridNetworkVO, int i) {
        super(0);
        this.$t = i;
        this.l2 = c583890MoS;
        this.s0 = str;
        this.l1 = eCHybridNetworkVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(C589660Mxl c589660Mxl, String str, ECHybridNetworkVO eCHybridNetworkVO, int i) {
        super(0);
        this.$t = i;
        this.l2 = c589660Mxl;
        this.s0 = str;
        this.l1 = eCHybridNetworkVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(Context context, String str, BtmModel btmModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = context;
        this.s0 = str;
        this.l1 = btmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ECHybridNetworkVO eCHybridNetworkVO, String str, HomePageDTO homePageDTO, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCHybridNetworkVO;
        this.s0 = str;
        this.l1 = homePageDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ECHybridListAdapter eCHybridListAdapter, String str, ECLynxCardHolder eCLynxCardHolder, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCHybridListAdapter;
        this.s0 = str;
        this.l1 = eCLynxCardHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S1200000_14(LiveBstReport liveBstReport, LiveBstReport liveBstReport2, String str, Map<Object, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l2 = liveBstReport;
        this.s0 = liveBstReport2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ECMallFeedComponent eCMallFeedComponent, String str, ECHybridDataEngine eCHybridDataEngine, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCMallFeedComponent;
        this.s0 = str;
        this.l1 = eCHybridDataEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ECMallFeedComponent eCMallFeedComponent, String str, Long l, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCMallFeedComponent;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ShelterEventHelp shelterEventHelp, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = shelterEventHelp;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S1200000_14(ToolAreaComponent toolAreaComponent, ToolAreaComponent toolAreaComponent2, String str, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = toolAreaComponent;
        this.s0 = toolAreaComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ShopPicPreloadLifecycle shopPicPreloadLifecycle, String str, ImagePreloadConfig imagePreloadConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = shopPicPreloadLifecycle;
        this.s0 = str;
        this.l1 = imagePreloadConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(String str, LivePromotionListHintBarPresenter livePromotionListHintBarPresenter, C0OP6 c0op6, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = livePromotionListHintBarPresenter;
        this.l1 = c0op6;
    }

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
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        ((ShopPicPreloadLifecycle) aLambdaS143S1200000_14.l2).LJJJJJL(aLambdaS143S1200000_14.s0, (ImagePreloadConfig) aLambdaS143S1200000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        ((LiveBstReport) aLambdaS143S1200000_14.l2).LIZ(aLambdaS143S1200000_14.s0, (Map) aLambdaS143S1200000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        Stack<ECLynxCardHolder> stack = ((ECHybridListAdapter) aLambdaS143S1200000_14.l2).h.get(aLambdaS143S1200000_14.s0);
        Intrinsics.checkNotNull(stack);
        stack.add((ECLynxCardHolder) aLambdaS143S1200000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        ECRouterService.INSTANCE.openSchema((Context) aLambdaS143S1200000_14.l2, BtmUtilsKt.LIZIZ(aLambdaS143S1200000_14.s0, (BtmModel) aLambdaS143S1200000_14.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        C0OV4 c0ov4 = (C0OV4) aLambdaS143S1200000_14.l1;
        if (c0ov4 != null) {
            c0ov4.LJ(null, null, null);
        }
        ((UpdatePopPromotionInterceptor) aLambdaS143S1200000_14.l2).LJFF.put(aLambdaS143S1200000_14.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridMainApiPreferredCallback#onSuccess()@");
        sb.append(((C589660Mxl) aLambdaS143S1200000_14.l2).hashCode());
        sb.append(", dispatch Callback#onSuccess() directly, apiKey = ");
        sb.append(aLambdaS143S1200000_14.s0);
        sb.append(", requestVO = ");
        sb.append((ECHybridNetworkVO) aLambdaS143S1200000_14.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridMainApiPreferredCallback#onSuccess()@");
        sb.append(((C589660Mxl) aLambdaS143S1200000_14.l2).hashCode());
        sb.append(", dispatch Callback#onPreMainApiSuccess() for non-main api, apiKey = ");
        sb.append(aLambdaS143S1200000_14.s0);
        sb.append(", requestVO = ");
        sb.append((ECHybridNetworkVO) aLambdaS143S1200000_14.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        ((ECMallFeedComponent) aLambdaS143S1200000_14.l2).LJFF().LJII(aLambdaS143S1200000_14.s0);
        ((ECHybridDataEngine) aLambdaS143S1200000_14.l1).fetchList(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS143S1200000_14.s0), ((ECMallFeedComponent) aLambdaS143S1200000_14.l2).LJFF());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPrefetchApiCallback#onResult()@");
        sb.append(((C583890MoS) aLambdaS143S1200000_14.l2).hashCode());
        sb.append(", apiKey = ");
        sb.append(aLambdaS143S1200000_14.s0);
        sb.append(", isChunked = ");
        sb.append(((ECHybridNetworkVO) aLambdaS143S1200000_14.l1).LJFF);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        Long lRemove = ((ECHybridNetworkVO) aLambdaS143S1200000_14.l2).LJIIIIZZ.getChunkedDataReceivedTimestamps().remove(aLambdaS143S1200000_14.s0);
        if (lRemove != null && ((HomePageDTO) aLambdaS143S1200000_14.l1).getChunkedSection() != null) {
            HashMap<String, Long> chunkedDataReceivedTimestamps = ((ECHybridNetworkVO) aLambdaS143S1200000_14.l2).LJIIIIZZ.getChunkedDataReceivedTimestamps();
            String chunkedSection = ((HomePageDTO) aLambdaS143S1200000_14.l1).getChunkedSection();
            if (chunkedSection == null) {
                chunkedSection = "";
            }
            chunkedDataReceivedTimestamps.put(chunkedSection, lRemove);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridMainApiPreferredCallback#onSuccess()@");
        sb.append(((C589660Mxl) aLambdaS143S1200000_14.l2).hashCode());
        sb.append(", dispatch Callback#onSuccess() for main api, apiKey = ");
        sb.append(aLambdaS143S1200000_14.s0);
        sb.append(", requestVO = ");
        sb.append((ECHybridNetworkVO) aLambdaS143S1200000_14.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS143S1200000_14 aLambdaS143S1200000_14) throws JSONException {
        ((C610220Npp) aLambdaS143S1200000_14.l1).LIZIZ(((C610240Npr) aLambdaS143S1200000_14.l2).b, aLambdaS143S1200000_14.s0);
        ((C610240Npr) aLambdaS143S1200000_14.l2).c.Q = new ECWindowEventHandlePlugin$prepareLynxEventCard$1$1((C610220Npp) aLambdaS143S1200000_14.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS143S1200000_14 r4) {
        /*
            java.lang.Object r3 = r4.l2
            com.bytedance.android.shopping.mall.feed.ECMallFeedComponent r3 = (com.bytedance.android.shopping.mall.feed.ECMallFeedComponent) r3
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "prepare end at "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r0 = ", isValid false, from = "
            r2.append(r0)
            java.lang.String r0 = r4.s0
            r2.append(r0)
            java.lang.String r0 = ", version = "
            r2.append(r0)
            java.lang.Object r0 = r4.l1
            java.lang.Long r0 = (java.lang.Long) r0
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.getClass()
            java.lang.Object r3 = r4.l2
            com.bytedance.android.shopping.mall.feed.ECMallFeedComponent r3 = (com.bytedance.android.shopping.mall.feed.ECMallFeedComponent) r3
            java.lang.String r2 = r4.s0
            if (r2 == 0) goto L78
            r3.getClass()
            java.lang.String r0 = "gecko"
            r1 = 1
            boolean r0 = kotlin.text.StringsKt.contains(r2, r0, r1)
            if (r0 != r1) goto L78
        L44:
            r3.f7160t = r1
            java.lang.Object r1 = r4.l2
            com.bytedance.android.shopping.mall.feed.ECMallFeedComponent r1 = (com.bytedance.android.shopping.mall.feed.ECMallFeedComponent) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.u = r0
            com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper r3 = r1.r
            if (r3 == 0) goto L5f
            long r1 = java.lang.System.currentTimeMillis()
            r0 = 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.onBundleError(r1, r0)
        L5f:
            java.lang.Object r0 = r4.l2
            com.bytedance.android.shopping.mall.feed.ECMallFeedComponent r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeedComponent) r0
            X.0Mux r1 = r0.q
            com.bytedance.android.shopping.api.mall.feed.ECMallFeedState r0 = com.bytedance.android.shopping.api.mall.feed.ECMallFeedState.PREPARE_FAILED
            r1.onFeedStateChanged(r0)
            java.lang.Object r0 = r4.l2
            com.bytedance.android.shopping.mall.feed.ECMallFeedComponent r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeedComponent) r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.A
            if (r0 == 0) goto L75
            r0.invoke()
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L78:
            r1 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS143S1200000_14.invoke$10(kotlin.jvm.internal.ALambdaS143S1200000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS143S1200000_14 r9) {
        /*
            java.lang.Object r2 = r9.l2
            com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp r2 = (com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp) r2
            java.lang.String r3 = r9.s0
            java.lang.Object r4 = r9.l1
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            X.0Mvm r0 = r2.LIZ
            if (r0 == 0) goto L68
            int r0 = r0.LIZLLL()
            r1 = 1
            if (r0 <= 0) goto L33
            r2.LIZLLL = r1
            X.0Mvm r1 = r2.LIZ
            kotlin.Lazy r0 = r2.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            X.0Mvp r0 = (X.C588460Mvp) r0
            r1.LIZIZ(r0)
            java.util.List<kotlin.Pair<java.lang.String, org.json.JSONObject>> r1 = r2.LIZIZ
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r3, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            X.0Mvm r0 = r2.LIZ
            int r0 = r0.LIZ()
            if (r0 <= 0) goto L57
            r2.LIZLLL = r1
            X.0Mvm r1 = r2.LIZ
            kotlin.Lazy r0 = r2.LJIIJ
            java.lang.Object r0 = r0.getValue()
            X.0Mvq r0 = (X.C588470Mvq) r0
            r1.LJI(r0)
            java.util.List<kotlin.Pair<java.lang.String, org.json.JSONObject>> r1 = r2.LIZIZ
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r3, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            goto L30
        L57:
            boolean r0 = r2.LIZJ
            if (r0 == 0) goto L68
            java.util.List<kotlin.Pair<java.lang.String, org.json.JSONObject>> r1 = r2.LIZIZ
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r3, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            goto L30
        L68:
            java.lang.String r5 = "com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp"
            java.lang.String r6 = "com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp"
            java.lang.String r7 = "reportWithoutHalfPageAndPopup"
            java.lang.String r8 = "(Ljava/lang/String;Lorg/json/JSONObject;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS143S1200000_14.invoke$14(kotlin.jvm.internal.ALambdaS143S1200000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        ECHybridDataEngine eCHybridDataEngine;
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFS c0nfs = C0NFS.LIZIZ;
        ECMallLogUtil.LIZLLL(c0nfs, "first screen image prefetch start");
        HomePageDTO homePageDTO = ((DataEngineWrapper) aLambdaS143S1200000_14.l1).LJIIZILJ;
        if (homePageDTO == null) {
            homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), aLambdaS143S1200000_14.s0, HomePageDTO.class);
        }
        ((DataEngineWrapper) aLambdaS143S1200000_14.l1).LJIIZILJ = homePageDTO;
        DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS143S1200000_14.l1;
        Intrinsics.checkNotNull(homePageDTO);
        dataEngineWrapper.LJJIJL(homePageDTO, true);
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS143S1200000_14.l2;
        if (eCMallFragment.E5 && (eCHybridDataEngine = eCMallFragment.g1) != null) {
            eCHybridDataEngine.LJIILLIIL();
        }
        ECMallLogUtil.LIZLLL(c0nfs, "first screen image prefetch end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        String str = aLambdaS143S1200000_14.s0;
        if (str != null && str.length() > 0) {
            IECNativeDataEngine iECNativeDataEngine = (IECNativeDataEngine) aLambdaS143S1200000_14.l1;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", str);
            C593550N9q.LIZ(linkedHashMap);
            iECNativeDataEngine.LIZ(linkedHashMap);
            MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
            MixedMallPreloadUtil.LJIIZILJ = str;
        }
        Map<String, ? extends Object> map = (Map) aLambdaS143S1200000_14.l2;
        if (map != null) {
            ((IECNativeDataEngine) aLambdaS143S1200000_14.l1).LIZ(map);
        }
        LegouExperimentServiceDefault.LJIJJ().LJIJI();
        ((IECNativeDataEngine) aLambdaS143S1200000_14.l1).LJIILL(false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS143S1200000_14 aLambdaS143S1200000_14) throws JSONException {
        C0N50 iHybridHostEventService;
        IHybridHostUserService iHybridHostUserService;
        ((SaasAuthenticationBridge) aLambdaS143S1200000_14.l2).getClass();
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostUserService = iHybridHostServiceObtainECHostService.getIHybridHostUserService()) != null) {
            iHybridHostUserService.LIZIZ();
        }
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService2.getIHybridHostEventService()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("source", aLambdaS143S1200000_14.s0);
            jSONObject.putOpt("interact_authorized_type", 1);
            jSONObject.putOpt("aweme_authorization_error_code", "");
            iHybridHostEventService.logV3("tobsdk_livesdk_aweme_authorization_result", jSONObject);
        }
        SaasAuthenticationBridge saasAuthenticationBridge = (SaasAuthenticationBridge) aLambdaS143S1200000_14.l2;
        IDLXBridgeMethod.Callback callback = (IDLXBridgeMethod.Callback) aLambdaS143S1200000_14.l1;
        saasAuthenticationBridge.getClass();
        SaasAuthenticationBridge.LIZIZ(callback, 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: Exception -> 0x0077, TRY_LEAVE, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x0019, B:5:0x001e, B:6:0x0022, B:8:0x0026, B:10:0x002e, B:12:0x0033, B:13:0x0038, B:15:0x003e, B:17:0x0046, B:18:0x004a, B:20:0x0050, B:23:0x0056, B:25:0x005c, B:27:0x0062, B:28:0x0071), top: B:33:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS143S1200000_14 r8) {
        /*
            java.lang.Object r0 = r8.l2
            com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent r0 = (com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent) r0
            com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolListAdapter r1 = r0.LJFF
            java.lang.String r7 = r8.s0
            java.lang.Object r5 = r8.l1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r1.getClass()
            java.lang.String r0 = "componentID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            androidx.recyclerview.widget.RecyclerView r0 = r1.f     // Catch: java.lang.Exception -> L77
            r6 = 0
            if (r0 == 0) goto L2c
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = r0.getLayoutManager()     // Catch: java.lang.Exception -> L77
        L22:
            boolean r0 = r4 instanceof androidx.recyclerview.widget.LinearLayoutManager     // Catch: java.lang.Exception -> L77
            if (r0 != 0) goto L2e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L77
            r5.invoke(r0)     // Catch: java.lang.Exception -> L77
            goto L8b
        L2c:
            r4 = r6
            goto L22
        L2e:
            java.util.List<com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO> r0 = r1.e     // Catch: java.lang.Exception -> L77
            r3 = 0
            if (r0 == 0) goto L71
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L77
            r1 = 0
        L38:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L55
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> L77
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO r0 = (com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO) r0     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.getComponentId()     // Catch: java.lang.Exception -> L77
        L4a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)     // Catch: java.lang.Exception -> L77
            if (r0 != 0) goto L56
            int r1 = r1 + 1
            goto L38
        L53:
            r0 = r6
            goto L4a
        L55:
            r1 = -1
        L56:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L77
            if (r1 == 0) goto L71
            int r0 = r1.intValue()     // Catch: java.lang.Exception -> L77
            if (r0 < 0) goto L71
            androidx.recyclerview.widget.LinearLayoutManager r4 = (androidx.recyclerview.widget.LinearLayoutManager) r4     // Catch: java.lang.Exception -> L77
            int r0 = r1.intValue()     // Catch: java.lang.Exception -> L77
            r4.scrollToPositionWithOffset(r0, r3)     // Catch: java.lang.Exception -> L77
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L77
            r5.invoke(r0)     // Catch: java.lang.Exception -> L77
            goto L8b
        L71:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L77
            r5.invoke(r0)     // Catch: java.lang.Exception -> L77
            goto L8b
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.ma.ho.car.hea1.too11.too32"
            java.lang.String r2 = "scr1ittce"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.invoke(r0)
        L8b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS143S1200000_14.invoke$17(kotlin.jvm.internal.ALambdaS143S1200000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        Object obj = aLambdaS143S1200000_14.l1;
        if (obj == null) {
            Keva keva = ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZJ;
            if (keva != null) {
                keva.erase(aLambdaS143S1200000_14.s0);
            }
        } else if (Intrinsics.areEqual(obj.getClass(), String.class)) {
            if (((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZ.LIZLLL()) {
                Keva keva2 = ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZJ;
                if (keva2 != null) {
                    String str = aLambdaS143S1200000_14.s0;
                    Object obj2 = aLambdaS143S1200000_14.l1;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    keva2.storeStringJustDisk(str, (String) obj2);
                }
            } else {
                Keva keva3 = ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZJ;
                if (keva3 != null) {
                    String str2 = aLambdaS143S1200000_14.s0;
                    Object obj3 = aLambdaS143S1200000_14.l1;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    keva3.storeString(str2, (String) obj3);
                }
            }
        } else if (((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZ.LIZLLL()) {
            Keva keva4 = ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZJ;
            if (keva4 != null) {
                keva4.storeStringJustDisk(aLambdaS143S1200000_14.s0, GsonProtectorUtils.toJson((Gson) ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZIZ.getValue(), aLambdaS143S1200000_14.l1));
            }
        } else {
            Keva keva5 = ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZJ;
            if (keva5 != null) {
                keva5.storeString(aLambdaS143S1200000_14.s0, GsonProtectorUtils.toJson((Gson) ((ECHybridItemDataShrinkHelper) aLambdaS143S1200000_14.l2).LIZIZ.getValue(), aLambdaS143S1200000_14.l1));
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS143S1200000_14 r8) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS143S1200000_14.invoke$11(kotlin.jvm.internal.ALambdaS143S1200000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8 A[LOOP:3: B:42:0x00cd->B:53:0x00f8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010e A[EDGE_INSN: B:71:0x010e->B:59:0x010e BREAK  A[LOOP:3: B:42:0x00cd->B:53:0x00f8], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS143S1200000_14 r9) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS143S1200000_14.invoke$13(kotlin.jvm.internal.ALambdaS143S1200000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        int iLIZLLL;
        if (ECLynxCardMonitorHolder.A2(((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).S, (ViewGroup) aLambdaS143S1200000_14.l1) == null) {
            ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).w2();
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C591980N3p.LIZIZ, "get relative position failed");
        } else {
            ECLynxCardMonitorHolder eCLynxCardMonitorHolder = (ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2;
            Context context = ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ApertureView apertureView = new ApertureView(context);
            ECLynxCardMonitorHolder eCLynxCardMonitorHolder2 = (ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2;
            int width = eCLynxCardMonitorHolder2.S.getWidth();
            int i = ECLynxCardMonitorHolder.g2 * 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(apertureView, new FrameLayout.LayoutParams(width + i, eCLynxCardMonitorHolder2.S.getHeight() + i));
            eCLynxCardMonitorHolder.x1 = apertureView;
            ((ViewGroup) aLambdaS143S1200000_14.l1).addView(((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).x1);
            ECLynxCardMonitorHolder eCLynxCardMonitorHolder3 = (ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2;
            Context context2 = ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C2270208oD c2270208oD = new C2270208oD(context2);
            ECLynxCardMonitorHolder eCLynxCardMonitorHolder4 = (ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2;
            int width2 = eCLynxCardMonitorHolder4.S.getWidth();
            int i2 = ECLynxCardMonitorHolder.p2;
            int i3 = ECLynxCardMonitorHolder.u2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2270208oD, new FrameLayout.LayoutParams(width2 + i2 + i3, eCLynxCardMonitorHolder4.S.getHeight() + (i3 * 2)));
            float f = i3;
            c2270208oD.a.set(i2, f, f, f);
            eCLynxCardMonitorHolder3.y1 = c2270208oD;
            ((ViewGroup) aLambdaS143S1200000_14.l1).addView(((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).y1);
            ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).G2(aLambdaS143S1200000_14.s0);
            if (Intrinsics.areEqual(aLambdaS143S1200000_14.s0, ProfileManager.VERSION)) {
                iLIZLLL = ((C589570Mxc) ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).V1.getValue()).LIZ();
            } else if (Intrinsics.areEqual(aLambdaS143S1200000_14.s0, "2")) {
                iLIZLLL = ((C589570Mxc) ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).V1.getValue()).LIZIZ();
            } else {
                iLIZLLL = ((C589570Mxc) ((ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2).V1.getValue()).LIZLLL();
            }
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C591980N3p c591980N3p = C591980N3p.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aperture view animation time = ");
            sb.append(iLIZLLL);
            ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
            final ECLynxCardMonitorHolder eCLynxCardMonitorHolder5 = (ECLynxCardMonitorHolder) aLambdaS143S1200000_14.l2;
            ViewGroup viewGroup = eCLynxCardMonitorHolder5.S;
            final String str = aLambdaS143S1200000_14.s0;
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0MzI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECHybridListEngine eCHybridListEngine;
                    InterfaceC583550Mnu interfaceC583550Mnu;
                    String str2 = str;
                    if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                        ECLynxCardMonitorHolder eCLynxCardMonitorHolder6 = eCLynxCardMonitorHolder5;
                        if (eCLynxCardMonitorHolder6.C1) {
                            Lazy lazy3 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(C591980N3p.LIZIZ, "current page has leave, cancel to go product detail");
                            return;
                        } else {
                            eCLynxCardMonitorHolder6.H1 = true;
                            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "mall_card_animation_end", eCLynxCardMonitorHolder5.T, null, false, true));
                            Lazy lazy4 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(C587420Mu9.LIZIZ, "send mall_card_animation_end event");
                            return;
                        }
                    }
                    if (Intrinsics.areEqual(str2, "2")) {
                        ECLynxCardMonitorHolder eCLynxCardMonitorHolder7 = eCLynxCardMonitorHolder5;
                        if (eCLynxCardMonitorHolder7.C1) {
                            Lazy lazy5 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(C591980N3p.LIZIZ, "current page has leave, cancel scroll to favorite section");
                            return;
                        }
                        ECHybridListAdapter adapter = eCLynxCardMonitorHolder7.getAdapter();
                        if (adapter != null && (eCHybridListEngine = adapter.b) != null && (interfaceC583550Mnu = (InterfaceC583550Mnu) eCHybridListEngine.getAbility(InterfaceC583550Mnu.class)) != null) {
                            interfaceC583550Mnu.LIZIZ("favorite_section", 0, true, null);
                        }
                        ECLynxCardMonitorHolder eCLynxCardMonitorHolder8 = eCLynxCardMonitorHolder5;
                        eCLynxCardMonitorHolder8.D2(eCLynxCardMonitorHolder8.v1);
                        ECLynxCardMonitorHolder eCLynxCardMonitorHolder9 = eCLynxCardMonitorHolder5;
                        eCLynxCardMonitorHolder9.D2(eCLynxCardMonitorHolder9.x1);
                        ECLynxCardMonitorHolder eCLynxCardMonitorHolder10 = eCLynxCardMonitorHolder5;
                        eCLynxCardMonitorHolder10.D2(eCLynxCardMonitorHolder10.y1);
                        Lazy lazy6 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C587600MuR.LIZIZ, "scroll to favorite section");
                        return;
                    }
                    eCLynxCardMonitorHolder5.w2();
                }
            }, iLIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS143S1200000_14 aLambdaS143S1200000_14) {
        boolean z;
        C0A42 c0a42LIZIZ;
        String str = "blank";
        String str2 = aLambdaS143S1200000_14.s0;
        ECPromotionListHintBannerView eCPromotionListHintBannerView = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).e;
        ECPromotionListHintBannerView eCPromotionListHintBannerView2 = null;
        if (eCPromotionListHintBannerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
            eCPromotionListHintBannerView = null;
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) eCPromotionListHintBannerView), str2);
        PromotionParams promotionParams = (PromotionParams) ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).LLJJL().hl1().buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory((C0OP6) aLambdaS143S1200000_14.l1));
        C0OP6 c0op6 = (C0OP6) aLambdaS143S1200000_14.l1;
        if (c0op6 instanceof ECUIPromotion) {
            IPromotionJumpDispatcher iPromotionJumpDispatcher = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).LLJJL().q;
            if (iPromotionJumpDispatcher != null) {
                String str3 = aLambdaS143S1200000_14.s0;
                ECPromotionListHintBannerView eCPromotionListHintBannerView3 = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).e;
                if (eCPromotionListHintBannerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
                    eCPromotionListHintBannerView3 = null;
                }
                str = "blank";
                iPromotionJumpDispatcher.LIZJ(promotionParams, str, true, str3, null, eCPromotionListHintBannerView3, false);
            }
            IPromotionJumpDispatcher iPromotionJumpDispatcher2 = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).LLJJL().q;
            if (iPromotionJumpDispatcher2 != null) {
                eCPromotionListHintBannerView2 = null;
                iPromotionJumpDispatcher2.LJII(((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).getQContext().context(), str, promotionParams, btmModelLIZLLL, null, null, null);
            }
        } else if (c0op6 instanceof ECUIPromotionV2) {
            C0OXX c0oxxLIZ = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).LLJJL().o.LJJIIJ().LJJIIJZLJL().LJJJJ().LIZ("livesdk_live_room", btmModelLIZLLL);
            if (c0oxxLIZ != null) {
                c0oxxLIZ.LIZIZ("click_hint_bar", null, true, null, null, null);
            } else {
                c0oxxLIZ = null;
            }
            IPromotionJumpDispatcher iPromotionJumpDispatcher3 = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).LLJJL().q;
            if (iPromotionJumpDispatcher3 != null) {
                String str4 = aLambdaS143S1200000_14.s0;
                ECPromotionListHintBannerView eCPromotionListHintBannerView4 = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).e;
                if (eCPromotionListHintBannerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
                    eCPromotionListHintBannerView4 = null;
                }
                iPromotionJumpDispatcher3.LIZJ(promotionParams, "blank", true, str4, null, eCPromotionListHintBannerView4, true);
            }
            C0OOQ blank = ((ECUIPromotionV2) ((C0OP6) aLambdaS143S1200000_14.l1)).getBlank();
            if (blank != null && (c0a42LIZIZ = blank.LIZIZ()) != null) {
                LivePromotionListHintBarPresenter livePromotionListHintBarPresenter = (LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2;
                if (c0oxxLIZ != null) {
                    c0oxxLIZ.LIZIZ("check_hint_bar", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZIZ)), null, null);
                }
                IPromotionJumpDispatcher iPromotionJumpDispatcher4 = livePromotionListHintBarPresenter.LLJJL().q;
                if (iPromotionJumpDispatcher4 != null) {
                    z = false;
                    iPromotionJumpDispatcher4.LIZIZ(0, 0, -1, livePromotionListHintBarPresenter.getQContext().context(), btmModelLIZLLL, null, promotionParams, c0a42LIZIZ, null, c0oxxLIZ, 2, "blank");
                    if (Unit.INSTANCE == null) {
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (c0oxxLIZ != null) {
                eCPromotionListHintBannerView2 = null;
                C0OXX c0oxxLIZIZ = c0oxxLIZ.LIZIZ("check_hint_bar", "action_is_null", false, null, null, null);
                if (c0oxxLIZIZ != null) {
                    c0oxxLIZIZ.LIZLLL(z);
                }
            }
        }
        ECPromotionListHintBannerView eCPromotionListHintBannerView5 = ((LivePromotionListHintBarPresenter) aLambdaS143S1200000_14.l2).e;
        if (eCPromotionListHintBannerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
            eCPromotionListHintBannerView5 = eCPromotionListHintBannerView2;
        }
        if (eCPromotionListHintBannerView5.d.getVisibility() == 0) {
            eCPromotionListHintBannerView5.d.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(Object obj, ECHybridItemDataShrinkHelper eCHybridItemDataShrinkHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = obj;
        this.l2 = eCHybridItemDataShrinkHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(C0OV4 c0ov4, UpdatePopPromotionInterceptor updatePopPromotionInterceptor, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0ov4;
        this.l2 = updatePopPromotionInterceptor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(SaasAuthenticationBridge saasAuthenticationBridge, IDLXBridgeMethod.Callback callback, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = saasAuthenticationBridge;
        this.l1 = callback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(ECLynxCardMonitorHolder eCLynxCardMonitorHolder, ViewGroup viewGroup, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCLynxCardMonitorHolder;
        this.l1 = viewGroup;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(DataEngineWrapper dataEngineWrapper, String str, ECMallFragment eCMallFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = dataEngineWrapper;
        this.s0 = str;
        this.l2 = eCMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(C610220Npp c610220Npp, String str, C610240Npr c610240Npr, int i) {
        super(0);
        this.$t = i;
        this.l1 = c610220Npp;
        this.s0 = str;
        this.l2 = c610240Npr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1200000_14(String str, ECHybridListDTO eCHybridListDTO, ECHybridListVO eCHybridListVO, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCHybridListDTO;
        this.l2 = eCHybridListVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S1200000_14(String str, String str2, Map<String, ? extends Object> map, IECNativeDataEngine iECNativeDataEngine) {
        super(0);
        this.$t = iECNativeDataEngine;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = map;
    }
}
