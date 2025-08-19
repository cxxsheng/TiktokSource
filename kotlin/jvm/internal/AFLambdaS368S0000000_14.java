package kotlin.jvm.internal;

import X.AbstractC603760NfP;
import X.AbstractC618110O6c;
import X.C0NAI;
import X.C0NB9;
import X.C0NBB;
import X.C0NEF;
import X.C0NFR;
import X.C0NKT;
import X.C0O0T;
import X.C0O3V;
import X.C0O6R;
import X.C0OF1;
import X.C0OFG;
import X.C0OHG;
import X.C0OHI;
import X.C337620D5h;
import X.C583450Mnk;
import X.C584020Mof;
import X.C588520Mvv;
import X.C588570Mw0;
import X.C589380MxJ;
import X.C591660N2j;
import X.C592530N5s;
import X.C593570N9s;
import X.C594500NDh;
import X.C595980NIz;
import X.C596020NJd;
import X.C598120NRf;
import X.C600650NaO;
import X.C603390Neo;
import X.C604510Ngc;
import X.C605560NiJ;
import X.C606480Njn;
import X.C606830NkM;
import X.C607030Nkg;
import X.C607690Nlk;
import X.C607700Nll;
import X.C608880Nnf;
import X.C608890Nng;
import X.C611310Nra;
import X.C611550Nry;
import X.C612510NtW;
import X.C612600Ntf;
import X.C613580NvF;
import X.C624460OUn;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.blender.base.core.render.BlenderBlockType;
import com.bytedance.android.blender.base.core.render.BlenderLynxViewVM;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.AspectRatioFrameLayout;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.IClassPreloadService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.view.ECAutoScrollHorizontalScrollView;
import com.bytedance.android.ec.store.view.ECScrollTagListView;
import com.bytedance.android.ec.store.view.ECShopFlowLightMarqueeView;
import com.bytedance.android.ec.store.view.ECShopLivePlayerView;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandContainer;
import com.bytedance.android.ec.window.base.widget.WindowBreakWordTextView;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere.ECAtmosphereView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component.ECLivePriceLabel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component.KMPAuctionHeaderV2ViewManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.multitab.RefreshResult;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCardType;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECLiveStruct;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECProductStruct;
import com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.view.ECShopMarqueeTextView;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.router.ShopSchemaChecker;
import com.bytedance.android.shopping.store.tabkit.monitor.TabKitAppMonitor;
import com.bytedance.android.takeout.store.model.LivePreviewModel;
import com.bytedance.android.takeout.store.model.StoreStateModel;
import com.bytedance.android.window.shop.repository.dto.WindowExtensionDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.commerce.uikit.roundedlayout.RoundedFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ColdStartRespBody;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabList;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class AFLambdaS368S0000000_14 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(269);
    public final int $t;

    public static AFLambdaS368S0000000_14 get$arr$(int i) {
        AFLambdaS368S0000000_14 aFLambdaS368S0000000_14 = (AFLambdaS368S0000000_14) arr$.get(i);
        if (aFLambdaS368S0000000_14 != null) {
            return aFLambdaS368S0000000_14;
        }
        arr$.compareAndSet(i, null, new AFLambdaS368S0000000_14(i));
        return (AFLambdaS368S0000000_14) arr$.get(i);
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
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS368S0000000_14(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return (C611310Nra) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return (QModel) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECShopHeadInfoBlock it = (ECShopHeadInfoBlock) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECStorePreloadInfoResponse data = (ECStorePreloadInfoResponse) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final C603390Neo c603390Neo = (C603390Neo) obj;
        return new AbstractC603760NfP(c603390Neo) { // from class: com.bytedance.android.shopping.store.tabkit.bridge.TabKitBridge$1$15$1
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecTabKitHybridPerf";
            }

            @Override // X.AbstractC603760NfP, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                iReturn.onRawSuccess(new JSONObject());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECStorePreloadInfoResponse data = (ECStorePreloadInfoResponse) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C608880Nnf it = (C608880Nnf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ((ToolBarView) obj).E1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C588520Mvv it = (C588520Mvv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BlenderLynxViewVM(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BlenderLynxViewVM(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        BaseViewHolder viewHolder = (BaseViewHolder) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.h2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C591660N2j it = (C591660N2j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        FeedbackData.Item it = (FeedbackData.Item) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI it = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C584020Mof);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI dispatchTaskListeners = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(dispatchTaskListeners, "$this$dispatchTaskListeners");
        dispatchTaskListeners.onEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI it = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C584020Mof);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        BaseViewHolder viewHolder = (BaseViewHolder) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.j2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI dispatchTaskListeners = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(dispatchTaskListeners, "$this$dispatchTaskListeners");
        dispatchTaskListeners.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI it = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C584020Mof);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI dispatchTaskListeners = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(dispatchTaskListeners, "$this$dispatchTaskListeners");
        dispatchTaskListeners.onEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI it = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C584020Mof);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0NAI dispatchTaskListeners = (C0NAI) obj;
        Intrinsics.checkNotNullParameter(dispatchTaskListeners, "$this$dispatchTaskListeners");
        dispatchTaskListeners.onEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        StoreV2ProductItemVO product = (StoreV2ProductItemVO) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        return product.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        StoreV2ProductItemVO product = (StoreV2ProductItemVO) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        return product.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        new Throwable();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        IClassPreloadService iClassPreloadService = (IClassPreloadService) obj;
        if (iClassPreloadService != null) {
            iClassPreloadService.tryPreloadOnClodLaunch();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECShopHeadInfoBlock eCShopHeadInfoBlock = (ECShopHeadInfoBlock) obj;
        Intrinsics.checkNotNull(eCShopHeadInfoBlock);
        eCShopHeadInfoBlock.setHeaderInfoBlockVO(C600650NaO.LIZ(eCShopHeadInfoBlock));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECShopHeadInfoBlock eCShopHeadInfoBlock = (ECShopHeadInfoBlock) obj;
        Intrinsics.checkNotNull(eCShopHeadInfoBlock);
        eCShopHeadInfoBlock.setHeaderInfoBlockVO(C600650NaO.LIZ(eCShopHeadInfoBlock));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "collapseHeaderIfNeed error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "collapseHeaderIfNeed error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0NKT.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        IClassPreloadService iClassPreloadService = (IClassPreloadService) obj;
        if (iClassPreloadService != null) {
            iClassPreloadService.tryPreloadClassOnScene();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "addPitayaTaskIfNeed error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0NKT.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "addPitayaTaskIfNeed error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "subscribe_product_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C605560NiJ it = (C605560NiJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = it.LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C605560NiJ it = (C605560NiJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = it.LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C605560NiJ it = (C605560NiJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = it.LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        JSONObject jSONObject = ShopSchemaChecker.LIZ;
        ShopSchemaChecker.LIZ = StringExtensionsKt.toJSONObjectOrNull((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C613580NvF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECShopMarqueeTextView>(it) { // from class: X.0NvS
            public boolean H4;
            public String I4;
            public String J4;
            public int K4;
            public int L4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
                this.I4 = "play";
                this.J4 = "#161823";
                this.K4 = 14;
                this.L4 = 400;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECShopMarqueeTextView eCShopMarqueeTextView = new ECShopMarqueeTextView(context, null, 6, 0);
                eCShopMarqueeTextView.setSingleLine(true);
                eCShopMarqueeTextView.setCanScrollable(false);
                eCShopMarqueeTextView.setNeedAdaptWidth(true);
                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                String str = this.J4;
                eCColorUtils.getClass();
                eCShopMarqueeTextView.setTextColor(ECColorUtils.LIZ(str, 0));
                eCShopMarqueeTextView.setTextSize(2, this.K4);
                C048J.LIZJ(eCShopMarqueeTextView, Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(this.L4, 400)));
                return eCShopMarqueeTextView;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateStyle(Map<String, ? extends Object> styles) {
                Intrinsics.checkNotNullParameter(styles, "styles");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopScrollTextViewManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateStyle, styles: ");
                sb.append(styles);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                for (Map.Entry<String, ? extends Object> entry : styles.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    switch (key.hashCode()) {
                        case -1539906063:
                            if (key.equals("font_size")) {
                                Integer numLJII = C0DZ4.LJII(value);
                                if (numLJII != null) {
                                    if (numLJII.intValue() != this.K4) {
                                        this.K4 = numLJII.intValue();
                                        ECShopMarqueeTextView contentView = getContentView();
                                        if (contentView != null) {
                                            contentView.setTextSize(2, this.K4);
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        case -507058317:
                            if (key.equals("font_color")) {
                                break;
                            }
                        case 94842723:
                            if (key.equals("color")) {
                                break;
                            }
                        case 2024311912:
                            if (key.equals("font_weight")) {
                                Integer numLJII2 = C0DZ4.LJII(value);
                                if (numLJII2 != null) {
                                    if (numLJII2.intValue() != this.L4) {
                                        this.L4 = numLJII2.intValue();
                                        ECShopMarqueeTextView contentView2 = getContentView();
                                        if (contentView2 != null) {
                                            C048J.LIZJ(contentView2, Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(this.L4, 400)));
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                    }
                    String strLJIILL = C0DZ4.LJIILL(value);
                    if (strLJIILL != null && !Intrinsics.areEqual(strLJIILL, this.J4)) {
                        this.J4 = strLJIILL;
                        ECShopMarqueeTextView contentView3 = getContentView();
                        if (contentView3 != null) {
                            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                            String str = this.J4;
                            eCColorUtils.getClass();
                            contentView3.setTextColor(ECColorUtils.LIZ(str, 0));
                        }
                    }
                }
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                CharSequence text;
                ECShopMarqueeTextView contentView;
                CharSequence text2;
                String strLJIILL;
                Integer numLJII;
                Integer numLJII2;
                Integer numLJII3;
                Integer numLJII4;
                String strLJIILL2;
                ECShopMarqueeTextView contentView2;
                Integer numLJII5;
                String strLJIILL3;
                Intrinsics.checkNotNullParameter(props, "props");
                if (getContentView() == null) {
                    return;
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopScrollTextViewManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateProp, props: ");
                sb.append(props);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (this.H4) {
                    Object obj2 = props.get("play_state");
                    if (obj2 != null && (strLJIILL3 = C0DZ4.LJIILL(obj2)) != null) {
                        this.I4 = strLJIILL3;
                    }
                    if (Intrinsics.areEqual(this.I4, "play")) {
                        ECShopMarqueeTextView contentView3 = getContentView();
                        if (contentView3 != null) {
                            contentView3.LJJ();
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(this.I4, "pause")) {
                        ECShopMarqueeTextView contentView4 = getContentView();
                        if (contentView4 == null) {
                            return;
                        }
                        contentView4.LJIL();
                        return;
                    }
                    ECShopMarqueeTextView contentView5 = getContentView();
                    if (contentView5 == null) {
                        return;
                    }
                    contentView5.LJJ();
                    return;
                }
                boolean zLIZ = true;
                for (Map.Entry<String, ? extends Object> entry : props.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    switch (key.hashCode()) {
                        case -2025069948:
                            if (!key.equals("scroll_auto_start") || value == null) {
                                break;
                            } else {
                                boolean zLIZ2 = C0DZ4.LIZ(value);
                                ECShopMarqueeTextView contentView6 = getContentView();
                                if (contentView6 != null) {
                                    contentView6.setCanScrollable(zLIZ2);
                                    break;
                                } else {
                                    break;
                                }
                            }
                            break;
                        case -396084139:
                            if (key.equals("scroll_speed") && value != null && (numLJII5 = C0DZ4.LJII(value)) != null) {
                                int iIntValue = numLJII5.intValue();
                                ECShopMarqueeTextView contentView7 = getContentView();
                                if (contentView7 != null) {
                                    contentView7.setMScrollVelocity((iIntValue * 3) / 10);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case 3556653:
                            if (key.equals("text") && value != null && (strLJIILL2 = C0DZ4.LJIILL(value)) != null && (contentView2 = getContentView()) != null) {
                                contentView2.setText(strLJIILL2);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 630712325:
                            if (key.equals("scroll_time_interval") && value != null && (numLJII4 = C0DZ4.LJII(value)) != null) {
                                int iIntValue2 = numLJII4.intValue();
                                ECShopMarqueeTextView contentView8 = getContentView();
                                if (contentView8 != null) {
                                    contentView8.setScrollTimeInterval(iIntValue2 * 1000);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 1053247136:
                            if (key.equals("scroll_end_pause") && value != null && (numLJII3 = C0DZ4.LJII(value)) != null) {
                                int iIntValue3 = numLJII3.intValue();
                                ECShopMarqueeTextView contentView9 = getContentView();
                                if (contentView9 != null) {
                                    contentView9.setScrollFirstDelay(iIntValue3 * 1000);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case 1071725009:
                            if (key.equals("scroll_max_loop") && value != null && (numLJII2 = C0DZ4.LJII(value)) != null) {
                                int iIntValue4 = numLJII2.intValue();
                                ECShopMarqueeTextView contentView10 = getContentView();
                                if (contentView10 != null) {
                                    contentView10.setMaxLoopCount(iIntValue4);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case 1349322996:
                            if (key.equals("scroll_start_delay") && value != null && (numLJII = C0DZ4.LJII(value)) != null) {
                                int iIntValue5 = numLJII.intValue();
                                ECShopMarqueeTextView contentView11 = getContentView();
                                if (contentView11 != null) {
                                    contentView11.setScrollStartDelay(iIntValue5 * 1000);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 1925938118:
                            if (key.equals("play_state") && value != null && (strLJIILL = C0DZ4.LJIILL(value)) != null) {
                                this.I4 = strLJIILL;
                                break;
                            } else {
                                break;
                            }
                        case 2014051279:
                            if (!key.equals("scroll_enabled") || value == null) {
                                break;
                            } else {
                                zLIZ = C0DZ4.LIZ(value);
                                break;
                            }
                    }
                }
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ShopScrollTextViewManager");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("text: ");
                ECShopMarqueeTextView contentView12 = getContentView();
                if (contentView12 != null) {
                    text = contentView12.getText();
                } else {
                    text = null;
                }
                sb2.append((Object) text);
                sb2.append(", canScroll ");
                sb2.append(zLIZ);
                sb2.append(", hasStartScroll: ");
                sb2.append(this.H4);
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                if (zLIZ && (contentView = getContentView()) != null && (text2 = contentView.getText()) != null && text2.length() > 0 && Intrinsics.areEqual(this.I4, "play")) {
                    ECShopMarqueeTextView contentView13 = getContentView();
                    if (contentView13 != null) {
                        contentView13.LJJIFFI();
                    }
                    this.H4 = true;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECScrollTagListView>(it) { // from class: X.0NvE
            public String H4;
            public Integer I4;
            public Long J4;
            public Integer K4;
            public Integer L4;
            public float M4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
                this.H4 = "";
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECScrollTagListView(context, null, 6);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Float fLJ;
                ECTagListView eCTagListView;
                Object objCreateFailure;
                ECTagListView eCTagListView2;
                C613590NvG c613590NvGLIZ;
                String str;
                Function0<Unit> function0;
                Integer num;
                Map<String, String> map;
                Function0<String> function02;
                C605700NiX c605700NiX;
                InterfaceC613620NvJ interfaceC613620NvJ;
                Integer numLJII;
                Integer numLJII2;
                Integer numLJII3;
                Integer numLJII4;
                Intrinsics.checkNotNullParameter(props, "props");
                if (getContentView() == null) {
                    return;
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopScrollTagListViewManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateProp, props: ");
                sb.append(props);
                sb.append('}');
                eCLoggerTag.d(StringBuilderCache.release(sb));
                String jSONString = this.H4;
                Iterator<Map.Entry<String, ? extends Object>> it2 = props.entrySet().iterator();
                while (true) {
                    String str2 = "";
                    if (it2.hasNext()) {
                        Map.Entry<String, ? extends Object> next = it2.next();
                        String key = next.getKey();
                        Object value = next.getValue();
                        switch (key.hashCode()) {
                            case -764061149:
                                if (!key.equals("tag_list") || (value != null && (jSONString = ECHybridGsonUtilKt.toJSONString(value)) != null)) {
                                    break;
                                } else {
                                    jSONString = "";
                                    break;
                                }
                                break;
                            case -396084139:
                                if (key.equals("scroll_speed") && value != null && (numLJII4 = C0DZ4.LJII(value)) != null) {
                                    this.I4 = Integer.valueOf(numLJII4.intValue() * 3);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case 31373223:
                                if (key.equals("scroll_padding_left") && value != null && (numLJII3 = C0DZ4.LJII(value)) != null) {
                                    this.K4 = Integer.valueOf(numLJII3.intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 978230908:
                                if (key.equals("scroll_padding_right") && value != null && (numLJII2 = C0DZ4.LJII(value)) != null) {
                                    this.L4 = Integer.valueOf(numLJII2.intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 1349322996:
                                if (key.equals("scroll_start_delay") && value != null && (numLJII = C0DZ4.LJII(value)) != null) {
                                    this.J4 = Long.valueOf(numLJII.intValue() * 1000);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    } else {
                        if (jSONString.length() > 0 && !Intrinsics.areEqual(jSONString, this.H4)) {
                            ECLogService.INSTANCE.tag("ShopScrollTagListViewManager").d("update taglist data and bind");
                            this.H4 = jSONString;
                            try {
                                objCreateFailure = (ECTagListDTO) GsonUtil.fromJson(jSONString, ECTagListDTO.class);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.slicecard.viewmanager.ShopScrollTagListViewManager", "onUpdateProp", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            ECTagListDTO eCTagListDTO = (ECTagListDTO) objCreateFailure;
                            if (eCTagListDTO != null) {
                                SlcTemplateContext templateContext = getTemplateContext();
                                String uniqueNodeId = getTemplateContext().getUniqueNodeId();
                                if (uniqueNodeId != null) {
                                    str2 = uniqueNodeId;
                                }
                                Object templateService = templateContext.getTemplateService(str2);
                                if ((templateService instanceof InterfaceC613620NvJ) && (interfaceC613620NvJ = (InterfaceC613620NvJ) templateService) != null) {
                                    getContentView();
                                    c613590NvGLIZ = interfaceC613620NvJ.LIZ(eCTagListDTO);
                                } else {
                                    c613590NvGLIZ = null;
                                }
                                final ECScrollTagListView contentView = getContentView();
                                if (contentView != null) {
                                    if (c613590NvGLIZ != null) {
                                        str = c613590NvGLIZ.LIZ;
                                    } else {
                                        str = null;
                                    }
                                    eCTagListDTO.setScene(str);
                                    Integer num2 = this.I4;
                                    Long l = this.J4;
                                    Integer num3 = this.K4;
                                    Integer num4 = this.L4;
                                    if (c613590NvGLIZ != null) {
                                        function0 = c613590NvGLIZ.LJFF;
                                        num = c613590NvGLIZ.LIZIZ;
                                        map = c613590NvGLIZ.LIZJ;
                                        function02 = c613590NvGLIZ.LIZLLL;
                                        c605700NiX = c613590NvGLIZ.LJ;
                                    } else {
                                        function0 = null;
                                        num = null;
                                        map = null;
                                        function02 = null;
                                        c605700NiX = null;
                                    }
                                    ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                                    Context context = contentView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    companion.get(context).getView(R.layout.__res_0x7f0d0ec0, contentView, true);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.wy5);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                    C0DU9.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ExtensionsKt.LIZ(Integer.valueOf(C337620D5h.LJFF(0, num3))));
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.wy8);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                                    C0DU9.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ExtensionsKt.LIZ(Integer.valueOf(C337620D5h.LJFF(0, num4))));
                                    ECAutoScrollHorizontalScrollView eCAutoScrollHorizontalScrollView = (ECAutoScrollHorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.g_i);
                                    contentView.d = eCAutoScrollHorizontalScrollView;
                                    if (eCAutoScrollHorizontalScrollView != null) {
                                        eCAutoScrollHorizontalScrollView.setOverScrollMode(2);
                                        ECAutoScrollHorizontalScrollView eCAutoScrollHorizontalScrollView2 = contentView.d;
                                        if (eCAutoScrollHorizontalScrollView2 != null) {
                                            eCAutoScrollHorizontalScrollView2.setOnScrollChangeListener(contentView.g);
                                        }
                                        eCAutoScrollHorizontalScrollView.setOnMovedByHandListener(function0);
                                    }
                                    if (num2 != null) {
                                        int iIntValue = num2.intValue();
                                        ECAutoScrollHorizontalScrollView eCAutoScrollHorizontalScrollView3 = contentView.d;
                                        if (eCAutoScrollHorizontalScrollView3 != null) {
                                            eCAutoScrollHorizontalScrollView3.setAutoScrollSpeed(iIntValue);
                                        }
                                    }
                                    if (l != null) {
                                        l.longValue();
                                        contentView.e = l.longValue();
                                    }
                                    ECTagListView eCTagListView3 = (ECTagListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.g_j);
                                    if (eCTagListView3 != null) {
                                        eCTagListView3.setSubTagNeedClip(true);
                                    } else {
                                        eCTagListView3 = null;
                                    }
                                    contentView.c = eCTagListView3;
                                    ECTagListView eCTagListView4 = contentView.c;
                                    if (eCTagListView4 != null) {
                                        eCTagListView4.LIZ(eCTagListDTO, num, map, function02, c605700NiX, null);
                                    }
                                    contentView.f.postDelayed(new Runnable() { // from class: X.0Ne7
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ECScrollTagListView eCScrollTagListView = contentView;
                                            eCScrollTagListView.b = true;
                                            eCScrollTagListView.LIZ();
                                        }
                                    }, contentView.e);
                                }
                            }
                            ECScrollTagListView contentView2 = getContentView();
                            if (contentView2 != null) {
                                float f = this.M4;
                                if (contentView2.getVisibility() == 0 && (eCTagListView2 = contentView2.c) != null) {
                                    eCTagListView2.LJII(f);
                                }
                            }
                        }
                        Object obj2 = props.get("color_animation_percent");
                        if (obj2 != null) {
                            fLJ = C0DZ4.LJ(obj2);
                        } else {
                            fLJ = null;
                        }
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ShopScrollTagListViewManager");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onUpdateColor, updateColorPercent: ");
                        sb2.append(fLJ);
                        sb2.append(", colorAnimationPercent: ");
                        sb2.append(this.M4);
                        eCLoggerTag2.d(StringBuilderCache.release(sb2));
                        if (fLJ != null && !Intrinsics.areEqual(fLJ, this.M4)) {
                            this.M4 = fLJ.floatValue();
                            ECScrollTagListView contentView3 = getContentView();
                            if (contentView3 != null) {
                                float f2 = this.M4;
                                if (contentView3.getVisibility() == 0 && (eCTagListView = contentView3.c) != null) {
                                    eCTagListView.LJII(f2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECShopLivePlayerView>(it) { // from class: X.0NvD
            public String H4;
            public String I4;
            public List<String> J4;
            public Boolean K4;
            public String L4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
                this.J4 = CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                InterfaceC613620NvJ interfaceC613620NvJ;
                LifecycleOwner lifecycleOwner;
                Intrinsics.checkNotNullParameter(context, "context");
                SlcTemplateContext templateContext = getTemplateContext();
                String uniqueNodeId = getTemplateContext().getUniqueNodeId();
                if (uniqueNodeId == null) {
                    uniqueNodeId = "";
                }
                Object templateService = templateContext.getTemplateService(uniqueNodeId);
                LifecycleOwner lifecycleOwner2 = null;
                if ((templateService instanceof InterfaceC613620NvJ) && (interfaceC613620NvJ = (InterfaceC613620NvJ) templateService) != null && (lifecycleOwner = interfaceC613620NvJ.getLifecycleOwner()) != null) {
                    lifecycleOwner2 = lifecycleOwner;
                } else if (context instanceof LifecycleOwner) {
                    lifecycleOwner2 = (LifecycleOwner) context;
                }
                return new ECShopLivePlayerView(context, lifecycleOwner2);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                IECPlayerView iECPlayerView;
                IECLivePlayerClient playerClient;
                IECLivePlayerClient playerClient2;
                IECLivePlayerClient playerClient3;
                String strLJIILL;
                Boolean boolValueOf;
                List<String> listEmptyList;
                Intrinsics.checkNotNullParameter(props, "props");
                if (getContentView() == null) {
                    return;
                }
                Iterator<Map.Entry<String, ? extends Object>> it2 = props.entrySet().iterator();
                while (true) {
                    String str = "play";
                    String strLJIILL2 = null;
                    if (it2.hasNext()) {
                        Map.Entry<String, ? extends Object> next = it2.next();
                        String key = next.getKey();
                        switch (key.hashCode()) {
                            case -1550742480:
                                if (!key.equals("placeholder_urls")) {
                                    break;
                                } else {
                                    Object value = next.getValue();
                                    if (value == null || (listEmptyList = C0DZ4.LJIILLIIL(value)) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    this.J4 = listEmptyList;
                                    break;
                                }
                            case 104264043:
                                if (!key.equals("muted")) {
                                    break;
                                } else {
                                    Object value2 = next.getValue();
                                    if (value2 != null) {
                                        boolValueOf = Boolean.valueOf(C0DZ4.LIZ(value2));
                                    } else {
                                        boolValueOf = Boolean.TRUE;
                                    }
                                    this.K4 = boolValueOf;
                                    break;
                                }
                            case 1379892991:
                                if (!key.equals("room_id")) {
                                    break;
                                } else {
                                    Object value3 = next.getValue();
                                    if (value3 != null) {
                                        strLJIILL2 = C0DZ4.LJIILL(value3);
                                    }
                                    this.H4 = strLJIILL2;
                                    break;
                                }
                            case 1626999049:
                                if (!key.equals("stream_data")) {
                                    break;
                                } else {
                                    Object value4 = next.getValue();
                                    if (value4 != null) {
                                        strLJIILL2 = C0DZ4.LJIILL(value4);
                                    }
                                    this.I4 = strLJIILL2;
                                    break;
                                }
                            case 2085263161:
                                if (!key.equals("playback_control")) {
                                    break;
                                } else {
                                    Object value5 = next.getValue();
                                    if (value5 != null && (strLJIILL = C0DZ4.LJIILL(value5)) != null) {
                                        str = strLJIILL;
                                    }
                                    this.L4 = str;
                                    break;
                                }
                        }
                    } else {
                        ECShopLivePlayerView contentView = getContentView();
                        if (contentView != null) {
                            String str2 = this.H4;
                            String str3 = this.I4;
                            String str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.J4);
                            Boolean bool = this.K4;
                            String str5 = this.L4;
                            if ((str2 == null || str2.length() == 0) && (str3 == null || str3.length() == 0)) {
                                contentView.c = null;
                                contentView.d = null;
                                contentView.LJFF();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(contentView);
                                return;
                            }
                            if (!Intrinsics.areEqual(str4, contentView.e)) {
                                contentView.e = str4;
                                if (str4 != null) {
                                    ImageHelper.LJ(contentView.a, str4, new C1886380z4z("ec_shop", "ec_store_live_cover_image"), null, null, 120);
                                }
                            }
                            if (!Intrinsics.areEqual(str2, contentView.c) && !Intrinsics.areEqual(str3, contentView.d)) {
                                contentView.c = str2;
                                contentView.d = str3;
                                if (ViewCompat.isAttachedToWindow(contentView)) {
                                    contentView.LIZ();
                                }
                            }
                            if (!Intrinsics.areEqual(bool, contentView.g)) {
                                contentView.g = bool;
                                if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                                    IECPlayerView iECPlayerView2 = contentView.b;
                                    if (iECPlayerView2 != null && (playerClient3 = iECPlayerView2.getPlayerClient()) != null) {
                                        playerClient3.unmute();
                                    }
                                } else {
                                    IECPlayerView iECPlayerView3 = contentView.b;
                                    if (iECPlayerView3 != null && (playerClient2 = iECPlayerView3.getPlayerClient()) != null) {
                                        playerClient2.mute();
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(str5, contentView.f)) {
                                return;
                            }
                            contentView.f = str5;
                            if (str5 == null) {
                                return;
                            }
                            int iHashCode = str5.hashCode();
                            if (iHashCode != 3443508) {
                                if (iHashCode != 3540994) {
                                    if (iHashCode != 106440182 || !str5.equals("pause") || (iECPlayerView = contentView.b) == null || (playerClient = iECPlayerView.getPlayerClient()) == null) {
                                        return;
                                    }
                                    playerClient.pause();
                                    return;
                                }
                                if (!str5.equals("stop")) {
                                    return;
                                }
                                contentView.LJFF();
                                return;
                            }
                            if (!str5.equals("play")) {
                                return;
                            }
                            contentView.LJ();
                            return;
                        }
                        return;
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECShopFlowLightMarqueeView>(it) { // from class: X.0O86
            public boolean H4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECShopFlowLightMarqueeView(context);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Long lLJIIL;
                Long lLJIIL2;
                Integer numLJII;
                Float fLJ;
                Long lLJIIL3;
                Float fLJ2;
                Intrinsics.checkNotNullParameter(props, "props");
                if (getContentView() == null) {
                    return;
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopMarqueeViewManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateProp, props: ");
                sb.append(props);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (this.H4) {
                    return;
                }
                for (Map.Entry<String, ? extends Object> entry : props.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    switch (key.hashCode()) {
                        case -1383304148:
                            if (key.equals("border") && value != null && (fLJ2 = C0DZ4.LJ(value)) != null) {
                                float fFloatValue = fLJ2.floatValue();
                                ECShopFlowLightMarqueeView contentView = getContentView();
                                if (contentView != null) {
                                    contentView.setBorder(fFloatValue);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -1282947541:
                            if (key.equals("fade_in_duration") && value != null && (lLJIIL3 = C0DZ4.LJIIL(value)) != null) {
                                long jLongValue = lLJIIL3.longValue();
                                ECShopFlowLightMarqueeView contentView2 = getContentView();
                                if (contentView2 != null) {
                                    contentView2.setFadeInDuration(jLongValue);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -938578798:
                            if (key.equals("radius") && value != null && (fLJ = C0DZ4.LJ(value)) != null) {
                                float fFloatValue2 = fLJ.floatValue();
                                ECShopFlowLightMarqueeView contentView3 = getContentView();
                                if (contentView3 != null) {
                                    contentView3.setRadius(fFloatValue2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -714691314:
                            if (key.equals("rotation_count") && value != null && (numLJII = C0DZ4.LJII(value)) != null) {
                                int iIntValue = numLJII.intValue();
                                ECShopFlowLightMarqueeView contentView4 = getContentView();
                                if (contentView4 != null) {
                                    contentView4.setRotationCount(iIntValue);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case -146398136:
                            if (key.equals("fade_out_duration") && value != null && (lLJIIL2 = C0DZ4.LJIIL(value)) != null) {
                                long jLongValue2 = lLJIIL2.longValue();
                                ECShopFlowLightMarqueeView contentView5 = getContentView();
                                if (contentView5 != null) {
                                    contentView5.setFadeOutDuration(jLongValue2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case 1459027253:
                            if (key.equals("rotation_duration") && value != null && (lLJIIL = C0DZ4.LJIIL(value)) != null) {
                                long jLongValue3 = lLJIIL.longValue();
                                ECShopFlowLightMarqueeView contentView6 = getContentView();
                                if (contentView6 != null) {
                                    contentView6.setRotationDuration(jLongValue3);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
                this.H4 = true;
                final ECShopFlowLightMarqueeView contentView7 = getContentView();
                if (contentView7 != null) {
                    try {
                        TimonTransmit.android_view_View_post(contentView7, new Runnable() { // from class: X.0O87
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnimatorSet animatorSet = new AnimatorSet();
                                ECShopFlowLightMarqueeView eCShopFlowLightMarqueeView = contentView7;
                                animatorSet.playSequentially(eCShopFlowLightMarqueeView.getFadeInAnimator(), eCShopFlowLightMarqueeView.getRotationAnimator(), eCShopFlowLightMarqueeView.getFadeOutAnimator());
                                animatorSet.start();
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECShopFlowLightMarqueeView", "startAnimator", "java/lang/Exception", ProfileManager.VERSION);
                        ECLogService.INSTANCE.tag("ECShopFlowLightMarqueeView").e("startAnimator", e);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbstractC618110O6c<C0O6R>(it) { // from class: X.0O6T
            public static final /* synthetic */ int J4 = 0;
            public final ILiveVideoFloatWindowService I4;

            @Override // X.AbstractC618110O6c, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC618110O6c
            public final void LJIJ() {
                C0O6R c0o6r = (C0O6R) getContentView();
                if (c0o6r != null) {
                    IECLivePlayerClient iECLivePlayerClient = c0o6r.g;
                    if (iECLivePlayerClient != null) {
                        iECLivePlayerClient.release();
                    }
                    c0o6r.g = null;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0o6r);
                    c0o6r.LJI();
                    EventCenter.unregisterJsEventSubscriber("ec.takeout_shop.setLivePendantOpacity", c0o6r.f1903t);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC618110O6c
            public final void LJIJI() {
                C0O6R c0o6r = (C0O6R) getContentView();
                if (c0o6r != null) {
                    IECLivePlayerClient iECLivePlayerClient = c0o6r.g;
                    if (iECLivePlayerClient != null) {
                        iECLivePlayerClient.release();
                    }
                    c0o6r.g = null;
                    c0o6r.LJI();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC618110O6c
            public final void LJIJJ() {
                C0O6R c0o6r = (C0O6R) getContentView();
                if (c0o6r != null) {
                    if (c0o6r.k) {
                        c0o6r.LIZJ();
                        c0o6r.LIZLLL();
                    }
                    c0o6r.LJ();
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C0O6R(LJIIZILJ(), context);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it, BlenderBlockType.NATIVE);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                this.I4 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterInitView(SlcElement slcElement) {
                Object obj2;
                Map<String, Object> attr;
                if (slcElement != null && (attr = slcElement.getAttr()) != null) {
                    obj2 = attr.get("slice_key");
                } else {
                    obj2 = null;
                }
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj2;
                InterfaceC1899420zQ1 interfaceC1899420zQ1 = (InterfaceC1899420zQ1) LJIIZILJ().getService(InterfaceC1899420zQ1.class);
                if (interfaceC1899420zQ1 != null) {
                    interfaceC1899420zQ1.LJJL(str, getView());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC618110O6c
            public final void LJIILLIIL(Map<String, ? extends Object> dataCtx) {
                JSONObject jSONObjectLJJJ;
                Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                dataCtx.get("data");
                if (dataCtx.get("data") == null) {
                    return;
                }
                Object obj2 = dataCtx.get("data");
                C0O6R c0o6r = (C0O6R) getContentView();
                if (c0o6r != null) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    LivePreviewModel livePreviewModel = new LivePreviewModel(new JSONObject((String) obj2));
                    c0o6r.e = livePreviewModel.LIZIZ;
                    C1EGU c1egu = (C1EGU) c0o6r.a.getService(C1EGU.class);
                    String strOptString = null;
                    if (c1egu != null && (jSONObjectLJJJ = c1egu.LJJJ()) != null) {
                        strOptString = jSONObjectLJJJ.optString("biz_err");
                    }
                    if (!Intrinsics.areEqual(strOptString, StoreStateModel.STORE_CLOSE.getValue())) {
                        JSONObject jSONObject = livePreviewModel.LIZ;
                        try {
                            String strOptString2 = jSONObject.optString("room_id");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            c0o6r.b = strOptString2;
                            String strOptString3 = jSONObject.optString("stream_data");
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            c0o6r.c = strOptString3;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.tak.sto.v.liv221", "bilivi", "java/lang/Throwable", ProfileManager.VERSION);
                            c0o6r.b = "";
                            c0o6r.c = "";
                        }
                        c0o6r.d = jSONObject;
                        c0o6r.LJ();
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbstractC618110O6c<ViewGroup>(it) { // from class: X.0O6U
            @Override // X.AbstractC618110O6c
            public final void LJIILLIIL(Map<String, ? extends Object> dataCtx) {
                Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it, BlenderBlockType.NATIVE);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FrameLayout(context) { // from class: X.03y3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        setBackgroundResource(R.drawable.__res_0x7f081b26);
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.tak.sto.v.SkeletonView$SkView", "com_bytedance_android_takeout_store_view_SkeletonView$SkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C607690Nlk it = (C607690Nlk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C607030Nkg it = (C607030Nkg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C608880Nnf c608880Nnf = (C608880Nnf) obj;
        if (c608880Nnf != null) {
            return c608880Nnf.j;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C608880Nnf c608880Nnf = (C608880Nnf) obj;
        if (c608880Nnf != null) {
            return c608880Nnf.j;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C608890Nng c608890Nng = (C608890Nng) obj;
        if (c608890Nng != null) {
            return c608890Nng.j;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C608890Nng c608890Nng = (C608890Nng) obj;
        if (c608890Nng != null) {
            return c608890Nng.j;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C611550Nry c611550Nry = (C611550Nry) obj;
        if (c611550Nry != null) {
            return c611550Nry.k;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C611550Nry c611550Nry = (C611550Nry) obj;
        if (c611550Nry != null) {
            return c611550Nry.j;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C611550Nry c611550Nry = (C611550Nry) obj;
        if (c611550Nry != null) {
            return c611550Nry.k;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        BcmRawChain.Item it = (BcmRawChain.Item) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String btm = it.getBtm();
        if (btm == null) {
            return "";
        }
        return btm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C607700Nll it = (C607700Nll) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C611310Nra c611310Nra = (C611310Nra) obj;
        if (c611310Nra != null) {
            return c611310Nra.k;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C611310Nra c611310Nra = (C611310Nra) obj;
        if (c611310Nra != null) {
            return c611310Nra.j;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        WindowHybridTabDataListResponseDTO it = (WindowHybridTabDataListResponseDTO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.categories();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        new Throwable();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        WindowTabDataListResponseDTODeprecated it = (WindowTabDataListResponseDTODeprecated) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.categories();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.putBoolean("window_fans_club_prompt_shown", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.putBoolean("window_join_fans_club_prompt_shown", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECLynxCard it = (ECLynxCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C606480Njn(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C596020NJd(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        WindowChildCategoryVO.ChildCategoryVO it = (WindowChildCategoryVO.ChildCategoryVO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "_";
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECLynxCard it = (ECLynxCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C612600Ntf it = (C612600Ntf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C612600Ntf it = (C612600Ntf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C612600Ntf it = (C612600Ntf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AspectRatioFrameLayout(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C591660N2j it = (C591660N2j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C591660N2j it = (C591660N2j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        RefreshResult it = (RefreshResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0N9K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0NE6.d4.getClass();
                C0NE6 c0ne6LIZ = C0NGJ.LIZ();
                if (c0ne6LIZ != null) {
                    c0ne6LIZ.Kp();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.visibility(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ALogger.e("LiveDynamicPreloadResourceTask", "tryPreloadMultiLinkResource failed!", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        BcmRawChain.Item it = (BcmRawChain.Item) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String btmShowId = it.getBtmShowId();
        if (btmShowId == null) {
            return "";
        }
        return btmShowId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof ECWindowOverScrollExpandContainer);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.fontSize(15.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        LynxViewBuilder LynxViewBuilderParams = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(LynxViewBuilderParams, "$this$LynxViewBuilderParams");
        LynxViewBuilderParams.setEnablePreUpdateData(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.visibility(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        LynxViewBuilder LynxViewBuilderParams = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(LynxViewBuilderParams, "$this$LynxViewBuilderParams");
        LynxViewBuilderParams.setEnablePreUpdateData(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.fontSize(15.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        LynxViewBuilder LynxViewBuilderParams = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(LynxViewBuilderParams, "$this$LynxViewBuilderParams");
        LynxViewBuilderParams.setEnablePreUpdateData(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.visibility(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.visibility(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.visibility(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.height(26);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.height(30);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
        ECLiveEventHelper.LIZIZ = null;
        ECLiveEventHelper.LIZJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECAtmosphereView>(it) { // from class: X.0ORP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "templateContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECAtmosphereView(context, null, 6);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("hot_sale_model");
                if (obj2 != null) {
                    ECHotAtmosphere eCHotAtmosphere = (ECHotAtmosphere) GsonUtil.fromJson(GsonUtil.toJson(obj2), ECHotAtmosphere.class);
                    if (eCHotAtmosphere != null) {
                        ECAtmosphereView contentView = getContentView();
                        if (contentView != null) {
                            contentView.setVisibility(0);
                        }
                        ECAtmosphereView contentView2 = getContentView();
                        if (contentView2 != null) {
                            contentView2.LIZIZ(eCHotAtmosphere);
                            return;
                        }
                        return;
                    }
                    ECAtmosphereView contentView3 = getContentView();
                    if (contentView3 == null) {
                        return;
                    }
                    contentView3.setVisibility(8);
                    return;
                }
                Object obj3 = props.get("goods_atmosphere");
                if (obj3 != null) {
                    ECAtmosphere eCAtmosphere = (ECAtmosphere) GsonUtil.fromJson(GsonUtil.toJson(obj3), ECAtmosphere.class);
                    if (eCAtmosphere != null) {
                        ECAtmosphereView contentView4 = getContentView();
                        if (contentView4 != null) {
                            contentView4.setVisibility(0);
                        }
                        ECAtmosphereView contentView5 = getContentView();
                        if (contentView5 != null) {
                            contentView5.LIZ(eCAtmosphere);
                            return;
                        }
                        return;
                    }
                    ECAtmosphereView contentView6 = getContentView();
                    if (contentView6 == null) {
                        return;
                    }
                    contentView6.setVisibility(8);
                    return;
                }
                ECAtmosphereView contentView7 = getContentView();
                if (contentView7 != null) {
                    contentView7.setVisibility(8);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECHotAtmosphereView>(it) { // from class: X.0OUD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "templateContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECHotAtmosphereView eCHotAtmosphereView = new ECHotAtmosphereView(context, null);
                eCHotAtmosphereView.LJ(true, true, null);
                return eCHotAtmosphereView;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("model");
                if (obj2 != null) {
                    JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(GsonUtil.toJson(obj2));
                    if (jSONObjectOrNull != null) {
                        ECHotAtmosphere eCHotAtmosphere = new ECHotAtmosphere();
                        eCHotAtmosphere.uiType = 0;
                        eCHotAtmosphere.img = jSONObjectOrNull.optString("avatar");
                        eCHotAtmosphere.num = jSONObjectOrNull.optString("price");
                        eCHotAtmosphere.prefix = jSONObjectOrNull.optString("prefix");
                        ECHotAtmosphereView contentView = getContentView();
                        if (contentView != null) {
                            contentView.setVisibility(0);
                        }
                        ECHotAtmosphereView contentView2 = getContentView();
                        if (contentView2 != null) {
                            contentView2.setVisibleToUser(true, false);
                        }
                        ECHotAtmosphereView contentView3 = getContentView();
                        if (contentView3 != null) {
                            contentView3.setHotAtmosphere(eCHotAtmosphere, true, false);
                            return;
                        }
                        return;
                    }
                    ECHotAtmosphereView contentView4 = getContentView();
                    if (contentView4 == null) {
                        return;
                    }
                    contentView4.setVisibility(8);
                    return;
                }
                ECHotAtmosphereView contentView5 = getContentView();
                if (contentView5 == null) {
                    return;
                }
                contentView5.setVisibility(8);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new KMPAuctionHeaderV2ViewManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ECLivePriceLabel(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECUIPromotion it = (ECUIPromotion) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async report exposure event error, msg : ");
        sb.append(((Throwable) obj).getMessage());
        ECMallLogUtil.LIZIZ(c589380MxJ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle cache data error, msg : ");
        sb.append(((Throwable) obj).getMessage());
        ECMallLogUtil.LIZIZ(c0nfr, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBB c0nbb = C0NBB.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async inflate video or live xml error ");
        sb.append((Throwable) obj);
        ECMallLogUtil.LIZIZ(c0nbb, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        boolean z;
        C598120NRf it = (C598120NRf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL == TabEnum.PRODUCT_TAB.getType()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        boolean z;
        C598120NRf it = (C598120NRf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL == TabEnum.BIGSALE_TAB.getType()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECLogService.INSTANCE.tag("product_list_presenter").e("renderResultAsync error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        it.setSuffixTextIcon(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new RoundedFrameLayout(it, null, 0, 6, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        WindowExtensionDataListResponseDTO it = (WindowExtensionDataListResponseDTO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<Integer, C595980NIz> map = WindowDataMapper.LIZ;
        return TuplesKt.to(it, WindowDataMapper.LIZJ(it.getMixFullCards()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        WindowTabDataListResponseDTODeprecated it = (WindowTabDataListResponseDTODeprecated) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<Integer, C595980NIz> map = WindowDataMapper.LIZ;
        return TuplesKt.to(it, WindowDataMapper.LIZJ(it.getMixFullCards()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ECHybridCookieManager.INSTANCE.update(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.marginTop(8);
        layout.marginBottom(8);
        layout.paddingTop(8);
        layout.paddingBottom(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(263));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.marginLeft(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(265));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return WindowV2ProductItemDTO.WindowCardHeaderLabelInfo.ImageLabel.LIZLLL.get(StringsKt__StringsKt.trim((CharSequence) it).toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.marginLeft(0);
        layout.marginRight(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(32));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(get$arr$(36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(38));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(26);
        layout.height(18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.fontSize(11.0f);
        design.bgColor("#73161823");
        design.fontWeight(LivePhotoEditExperiments.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(40));
        module.design(get$arr$(41));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.radius(new float[]{16.0f, 16.0f, 16.0f, 16.0f});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(get$arr$(44));
        module.layout(get$arr$(45));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0OHI setState = (C0OHI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0OHI.LIZ(setState, false, C0OHG.LIZ(setState.LIZIZ, 0, false, false, 114), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.radius(new float[]{16.0f, 16.0f, 16.0f, 16.0f});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.marginLeft(0);
        layout.marginRight(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(get$arr$(49));
        module.layout(get$arr$(50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.paddingRight(20);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(get$arr$(52));
        module.layout(get$arr$(53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(20);
        layout.height(20);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(55));
        module.visibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(26);
        layout.height(18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.fontSize(11.0f);
        design.bgColor("#73161823");
        design.fontWeight(LivePhotoEditExperiments.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceTextColor(-52412);
        it.setSuffixTextColor(-52412);
        it.setPrefixTextColor(-52412);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceTextColor(-52412);
        it.setSuffixTextColor(-52412);
        it.setPrefixTextColor(-52412);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (ECHybridConfigDTO) GsonProtectorUtils.fromJson(new Gson(), it, ECHybridConfigDTO.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(96);
        layout.height(96);
        layout.marginLeft(6);
        layout.marginTop(6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(73));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.paddingBottom(6);
        layout.marginLeft(6);
        layout.marginRight(6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(75));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.marginLeft(8);
        layout.marginRight(6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(77));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.paddingRight(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(79));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(52);
        layout.height(26);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(83));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(85));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(80);
        layout.height(30);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(87));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(get$arr$(89));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        boolean z;
        ECExposureDataVO it = (ECExposureDataVO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getEventName(), "show_product") && !LoaderUtils.INSTANCE.isNotNullOrEmpty(it.f)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECLiveStruct it = (ECLiveStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String wysiwygParam = it.getWysiwygParam();
        if (wysiwygParam == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1_");
            sb.append(it.getRoomId());
            sb.append('_');
            sb.append(it.getUid());
            return StringBuilderCache.release(sb);
        }
        return wysiwygParam;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        String productId;
        ECProductStruct product;
        ECCommonCard eCCommonCard = (ECCommonCard) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("2_");
        if (eCCommonCard != null && (product = eCCommonCard.getProduct()) != null) {
            productId = product.getProductId();
        } else {
            productId = null;
        }
        sb.append(productId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        String productId;
        ECProductStruct product;
        ECCommonCard eCCommonCard = (ECCommonCard) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("2_");
        if (eCCommonCard != null && (product = eCCommonCard.getProduct()) != null) {
            productId = product.getProductId();
        } else {
            productId = null;
        }
        sb.append(productId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        String productId;
        ECProductStruct eCProductStruct = (ECProductStruct) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECCommonCardType.PRODUCT.getValue());
        sb.append('_');
        if (eCProductStruct != null) {
            productId = eCProductStruct.getProductId();
        } else {
            productId = null;
        }
        sb.append(productId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = C0NB9.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload config end, timestamp = ");
        sb.append(System.currentTimeMillis());
        sb.append(", geckoVersion = ");
        sb.append(((ECHybridConfigDTO) obj).getBundleVersion());
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PromotionDiscountLabel it = (PromotionDiscountLabel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getSubType());
        sb.append(':');
        sb.append(it.getLabelId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        WindowBreakWordTextView windowBreakWordTextView = new WindowBreakWordTextView(context);
        windowBreakWordTextView.setMaxLines(2);
        windowBreakWordTextView.setTextSize(1, 14.0f);
        windowBreakWordTextView.setTextColor(C612510NtW.LIZJ(R.color.__res_0x7f061a4d, context));
        return windowBreakWordTextView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        List<C0O0T> listLIZIZ;
        WindowHybridTabDataListResponseDTO it = (WindowHybridTabDataListResponseDTO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WindowDynamicViewCache windowDynamicViewCache = WindowDynamicViewCache.a;
        C606830NkM baseInfo = it.getBaseInfo();
        if (baseInfo != null) {
            listLIZIZ = baseInfo.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        windowDynamicViewCache.LJ(listLIZIZ);
        return TuplesKt.to(it, WindowDataMapper.LIZIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        if (((Number) obj).intValue() == 0) {
            MallBubbleManager.LIZ.getClass();
            MallBubbleManager.LJII();
        } else {
            C0O3V c0o3v = MallBubbleManager.LIZIZ;
            if (c0o3v != null && Intrinsics.areEqual(c0o3v.LIZ, MallBubbleManager.LIZJ)) {
                MallBubbleManager.LIZJ = null;
            }
            MallBubbleManager.LIZIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        PromotionDiscountLabel it = (PromotionDiscountLabel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getSubType());
        sb.append(':');
        sb.append(it.getLabelId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(96);
        layout.height(96);
        layout.marginTop(8);
        layout.marginRight(8);
        layout.marginBottom(8);
        layout.marginLeft(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(311);
        layout.height(112);
        layout.paddingLeft(0);
        layout.paddingBottom(0);
        layout.paddingRight(0);
        layout.paddingTop(0);
        layout.marginLeft(0);
        layout.marginRight(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.visibility(1);
        module.layout(get$arr$(57));
        module.design(get$arr$(58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECUIPromotion eCUIPromotion;
        C0OF1 setState = (C0OF1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C0OFG c0ofg = setState.LIZLLL;
        if (c0ofg != null) {
            eCUIPromotion = c0ofg.LIZ;
        } else {
            eCUIPromotion = null;
        }
        return C0OF1.LIZ(setState, false, false, null, new C0OFG(eCUIPromotion, false), null, null, null, null, null, null, null, null, null, null, null, false, 65527);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C0OF1 setState = (C0OF1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0OF1.LIZ(setState, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 65519);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        layout.width(eCLiveABUtils.getLIST_CARD_IMAGE_HEIGHT());
        layout.height(eCLiveABUtils.getLIST_CARD_IMAGE_HEIGHT());
        int list_card_content_vertical_margin = eCLiveABUtils.getLIST_CARD_CONTENT_VERTICAL_MARGIN();
        if (list_card_content_vertical_margin > 0) {
            layout.marginTop(Integer.valueOf(list_card_content_vertical_margin));
            layout.marginBottom(Integer.valueOf(list_card_content_vertical_margin));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.marginLeft(8);
        layout.marginRight(8);
        int list_card_content_vertical_margin = ECLiveABUtils.INSTANCE.getLIST_CARD_CONTENT_VERTICAL_MARGIN();
        if (list_card_content_vertical_margin > 0) {
            layout.paddingBottom(Integer.valueOf(list_card_content_vertical_margin));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        ECLogService.ECLogger eCLoggerLIZ = C624460OUn.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query pop error, ");
        sb.append(((Throwable) obj).getMessage());
        ILogger.DefaultImpls.e$default(eCLoggerLIZ, StringBuilderCache.release(sb), null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Boolean bool = (Boolean) obj;
        Observable<Boolean> observable = TabKitAppMonitor.LIZ;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        Iterator<Map.Entry<String, C604510Ngc>> it = TabKitAppMonitor.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            C604510Ngc value = it.next().getValue();
            if (zBooleanValue) {
                TabKitAppMonitor.AppState appState = TabKitAppMonitor.AppState.BACKGROUND;
                value.getClass();
                Intrinsics.checkNotNullParameter(appState, "<set-?>");
                value.LIZ = true;
            } else {
                TabKitAppMonitor.AppState appState2 = TabKitAppMonitor.AppState.FOREGROUND;
                value.getClass();
                Intrinsics.checkNotNullParameter(appState2, "<set-?>");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$258(kotlin.jvm.internal.AFLambdaS368S0000000_14 r5, java.lang.Object r6) {
        /*
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            X.0NDh r2 = com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZIZ
            if (r2 == 0) goto Lc
            long r0 = java.lang.System.currentTimeMillis()
            r2.LIZIZ = r0
        Lc:
            X.0NDh r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZIZ
            r5 = 0
            if (r0 == 0) goto L13
            r0.LIZJ = r5
        L13:
            boolean r0 = r6 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L74
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r6 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r6
            if (r6 == 0) goto L75
            java.lang.String r4 = r6.traceCode
            int r0 = r6.getStatusCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r6.getCronetInternalErrorCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L2d:
            X.0NDh r1 = com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZIZ
            if (r1 == 0) goto L3f
            r1.LIZLLL = r4
            if (r6 == 0) goto L3b
            java.lang.String r0 = r6.getMessage()
            if (r0 != 0) goto L3d
        L3b:
            java.lang.String r0 = ""
        L3d:
            r1.LJ = r0
        L3f:
            X.0NDh r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZIZ
            if (r0 == 0) goto L47
            r0.LJFF = r3
            r0.LJI = r5
        L47:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0Mw0 r2 = X.C588570Mw0.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme/v2/commerce/bff/cold_start, status_code:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", error_code:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", logId: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r2, r0)
            com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZIZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L74:
            r6 = r5
        L75:
            r4 = r5
            r3 = r5
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS368S0000000_14.invoke$258(kotlin.jvm.internal.AFLambdaS368S0000000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -129, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -513, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -513, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -2049, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -8193, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -16385, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -257, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        Integer num;
        String str;
        String str2;
        String str3;
        boolean z;
        Map params = (Map) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj2 = params.get("action_type");
        String str4 = null;
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        Object obj3 = params.get("business_id");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        Object obj4 = params.get("sec_shop_id");
        if (obj4 instanceof String) {
            str2 = (String) obj4;
        } else {
            str2 = null;
        }
        String strLJIIJ = C337620D5h.LJIIJ(str2, GeckoXAdapter.INVALID_BUCKET_ID);
        Object obj5 = params.get("user_id");
        if (obj5 instanceof String) {
            str3 = (String) obj5;
        } else {
            str3 = null;
        }
        String strLJIIJ2 = C337620D5h.LJIIJ(str3, GeckoXAdapter.INVALID_BUCKET_ID);
        Object obj6 = params.get("data");
        if (obj6 instanceof String) {
            str4 = (String) obj6;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z || num == null || (num.intValue() != 0 && num.intValue() != 1 && num.intValue() != 2 && num.intValue() != 3)) {
            linkedHashMap.put("code", 0);
            return linkedHashMap;
        }
        linkedHashMap.put("code", 1);
        ECShopDataStorageForRemote.LIZ.LIZJ(num.intValue(), strLJIIJ, strLJIIJ2, str, str4);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -2049, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -4097, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1025, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1025, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -2049, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -4097, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -2049, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -4097, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -2049, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk firstScreenAnalyseBean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -4097, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        C583450Mnk bean = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(bean, "bean");
        return new C583450Mnk(null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS368S0000000_14 aFLambdaS368S0000000_14, Object obj) {
        boolean z;
        boolean z2;
        TabList lynxData;
        List<TabItemData> tabs;
        String lynxSchema;
        String lynxSchema2;
        TabList lynxData2;
        List<TabItemData> tabs2;
        String string;
        Object obj2;
        ColdStartRespBody coldStartRespBody = (ColdStartRespBody) obj;
        C594500NDh c594500NDh = MallColdStartAPI.Companion.LIZIZ;
        if (c594500NDh != null) {
            c594500NDh.LIZIZ = System.currentTimeMillis();
        }
        C594500NDh c594500NDh2 = MallColdStartAPI.Companion.LIZIZ;
        if (c594500NDh2 != null) {
            c594500NDh2.LIZJ = coldStartRespBody;
            Map<String, Object> extra = coldStartRespBody.getExtra();
            if (extra == null || (obj2 = extra.get("logid")) == null || (string = obj2.toString()) == null) {
                string = "";
            }
            c594500NDh2.LIZLLL = string;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C588570Mw0 c588570Mw0 = C588570Mw0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme/v2/commerce/bff/cold_start, logId: ");
        C594500NDh c594500NDh3 = MallColdStartAPI.Companion.LIZIZ;
        String str = null;
        if (c594500NDh3 != null) {
            str = c594500NDh3.LIZLLL;
        }
        sb.append(str);
        ECMallLogUtil.LIZLLL(c588570Mw0, StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(coldStartRespBody);
        if (C593570N9s.LIZ()) {
            TabListBffData topMultiTab = coldStartRespBody.getTopMultiTab();
            if (topMultiTab != null && (lynxSchema2 = topMultiTab.getLynxSchema()) != null && lynxSchema2.length() != 0 && topMultiTab != null && (lynxData2 = topMultiTab.getLynxData()) != null && (tabs2 = lynxData2.getTabs()) != null && (!tabs2.isEmpty())) {
                TabList lynxData3 = topMultiTab.getLynxData();
                if (lynxData3 != null) {
                    lynxData3.setColdLaunchData(1);
                }
                C592530N5s.LJFF(topMultiTab);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme/v2/commerce/bff/cold_start, top_multi_tab is invalid, lynx schema is not null: ");
                if (topMultiTab != null && (lynxSchema = topMultiTab.getLynxSchema()) != null && lynxSchema.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                sb2.append(z);
                sb2.append(", tab_list is not empty: ");
                if (topMultiTab != null && (lynxData = topMultiTab.getLynxData()) != null && (tabs = lynxData.getTabs()) != null && (!tabs.isEmpty())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb2.append(z2);
                ECMallLogUtil.LIZLLL(c588570Mw0, StringBuilderCache.release(sb2));
            }
        }
        C594500NDh c594500NDh4 = MallColdStartAPI.Companion.LIZIZ;
        if (C0NEF.LIZ == null) {
            C0NEF.LIZ = Integer.valueOf(SettingsManager.getInstance().getIntValue("iesec_mall_disable_cold_start", 0));
        }
        Integer num = C0NEF.LIZ;
        if (num == null || num.intValue() != 1) {
            new ECMallColdStartResourcePreloadHelper().LJI(coldStartRespBody.getPreloadResource(), c594500NDh4);
        }
        MallColdStartAPI.Companion.LIZIZ();
        return Unit.INSTANCE;
    }
}
