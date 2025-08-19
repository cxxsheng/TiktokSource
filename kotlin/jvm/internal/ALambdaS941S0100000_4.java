package kotlin.jvm.internal;

import X.AbstractC20793016Ib;
import X.C08TB;
import X.C095V;
import X.C0HKD;
import X.C1009220cGD;
import X.C1009330cGO;
import X.C1197400h9j;
import X.C1197500h9t;
import X.C1198390hBK;
import X.C1289540jYL;
import X.C1675190taM;
import X.C1866710yZG;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C1972707hK;
import X.C2134708Hu;
import X.C21618419cJ;
import X.C2177608Yh;
import X.C938603ev;
import X.InterfaceC1916910zsE;
import X.InterfaceC1918100zu9;
import Y.ACListenerS532S0100000_3;
import Y.ACListenerS533S0100000_4;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.lotus.service.ad.view.LynxPangleAdFeedView;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hangout.service.PhotosDetailWidgetBarHandlerImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.builder.AlienCardUnsubscribePanelBuilder;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXPrivilegePresenterNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.EmojiSireCell;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumViewHolder;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.custom_view.PadChildrenSkyView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIFixAB;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
import com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeRecommendPanel;
import com.ss.android.ugc.aweme.trade.goods.view.NewGoodsNativeDetailPayFooterView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS941S0100000_4 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(C1009220cGD c1009220cGD, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1009220cGD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(C1009330cGO c1009330cGO, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1009330cGO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(C1197400h9j c1197400h9j, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1197400h9j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(InterfaceC1916910zsE interfaceC1916910zsE, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1916910zsE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(InterfaceC1918100zu9 interfaceC1918100zu9, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1918100zu9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(TextView textView, int i) {
        super(2);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(SkuViewModel skuViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = skuViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(LynxPangleAdFeedView lynxPangleAdFeedView, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxPangleAdFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(EventJsonBuilder eventJsonBuilder, int i) {
        super(2);
        this.$t = i;
        this.l0 = eventJsonBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(EventMapBuilder eventMapBuilder, int i) {
        super(2);
        this.$t = i;
        this.l0 = eventMapBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = nearbyFullScreenFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedCocreatorsNewStyleThreePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(DanJXPrivilegePresenterNew danJXPrivilegePresenterNew, int i) {
        super(2);
        this.$t = i;
        this.l0 = danJXPrivilegePresenterNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = wechatWorkMasterListDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(ODanmakuEntrancePresenter2 oDanmakuEntrancePresenter2, int i) {
        super(2);
        this.$t = i;
        this.l0 = oDanmakuEntrancePresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(CloudAlbumViewHolder cloudAlbumViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = cloudAlbumViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(FollowUserEvent followUserEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = followUserEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(PadChildrenSkyView padChildrenSkyView, int i) {
        super(2);
        this.$t = i;
        this.l0 = padChildrenSkyView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(PhotoSearchResultFragment photoSearchResultFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = photoSearchResultFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(PhotoSearchResultV1Fragment photoSearchResultV1Fragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = photoSearchResultV1Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(TeenSubscribeRecommendPanel teenSubscribeRecommendPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = teenSubscribeRecommendPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS941S0100000_4(HashMap map, HashMap<String, Object> map2) {
        super(2);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS941S0100000_4(Function0 function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS941S0100000_4(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS941S0100000_4(Function2 function2, Function2<? super Boolean, ? super SceneStrategyData, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS941S0100000_4(CancellableContinuation cancellableContinuation, CancellableContinuation<? super Bitmap> cancellableContinuation2) {
        super(2);
        this.$t = cancellableContinuation2;
        this.l0 = cancellableContinuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(AlienCardUnsubscribePanelBuilder alienCardUnsubscribePanelBuilder, int i) {
        super(2);
        this.$t = i;
        this.l0 = alienCardUnsubscribePanelBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(C1289540jYL c1289540jYL, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1289540jYL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(BaseToolsDetailFragment baseToolsDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseToolsDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(C1198390hBK c1198390hBK, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1198390hBK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(AbstractC20793016Ib abstractC20793016Ib, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC20793016Ib;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS941S0100000_4(EmojiSireCell emojiSireCell, int i) {
        super(2);
        this.$t = i;
        this.l0 = emojiSireCell;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String str = (String) obj;
        if (str != null && obj2 != null) {
            ((HashMap) aLambdaS941S0100000_4.l0).put(str, obj2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        return (View) aLambdaS941S0100000_4.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String str = (String) obj;
        if (str != null && obj2 != null) {
            ((HashMap) aLambdaS941S0100000_4.l0).put(str, obj2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        return (View) aLambdaS941S0100000_4.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C2177608Yh(context, (InterfaceC1916910zsE) aLambdaS941S0100000_4.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new NewGoodsNativeDetailPayFooterView(context, (InterfaceC1918100zu9) aLambdaS941S0100000_4.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((TextView) aLambdaS941S0100000_4.l0).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            ((TextView) aLambdaS941S0100000_4.l0).setCompoundDrawablePadding(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((Function2) aLambdaS941S0100000_4.l0).invoke(Integer.valueOf(((Number) obj).intValue()), obj2);
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((TextView) aLambdaS941S0100000_4.l0).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            ((TextView) aLambdaS941S0100000_4.l0).setCompoundDrawablePadding(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((C1289540jYL) aLambdaS941S0100000_4.l0).LIZIZ(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        ((Ref.BooleanRef) aLambdaS941S0100000_4.l0).element = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((TextView) aLambdaS941S0100000_4.l0).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            ((TextView) aLambdaS941S0100000_4.l0).setCompoundDrawablePadding(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((Bundle) aLambdaS941S0100000_4.l0).putString(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) throws JSONException {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((JSONObject) aLambdaS941S0100000_4.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((FollowUserEvent) aLambdaS941S0100000_4.l0).LIZLLL(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((Bundle) aLambdaS941S0100000_4.l0).putString(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) throws JSONException {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((JSONObject) aLambdaS941S0100000_4.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) throws JSONException {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((JSONObject) aLambdaS941S0100000_4.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) throws JSONException {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((JSONObject) aLambdaS941S0100000_4.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) throws JSONException {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((JSONObject) aLambdaS941S0100000_4.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS941S0100000_4.l0;
        Result.m1866constructorimpl(bitmap);
        cancellableContinuation.resumeWith(bitmap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((Function0) aLambdaS941S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        ((BaseToolsDetailFragment) aLambdaS941S0100000_4.l0).onSlidePanel(fFloatValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        DmtToast.makeNeutralToast((Context) aLambdaS941S0100000_4.l0, iIntValue).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((Function1) aLambdaS941S0100000_4.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((Function1) aLambdaS941S0100000_4.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Message message = (Message) obj2;
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS941S0100000_4.l0;
        Result.m1866constructorimpl(message);
        cancellableContinuation.resumeWith(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            ODanmakuEntrancePresenter2 oDanmakuEntrancePresenter2 = (ODanmakuEntrancePresenter2) aLambdaS941S0100000_4.l0;
            oDanmakuEntrancePresenter2.LLLILZJ(oDanmakuEntrancePresenter2.v);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS941S0100000_4.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((FollowUserEvent) aLambdaS941S0100000_4.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((Function1) aLambdaS941S0100000_4.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((C1289540jYL) aLambdaS941S0100000_4.l0).LIZIZ(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((C1289540jYL) aLambdaS941S0100000_4.l0).LIZIZ(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventJsonBuilder) aLambdaS941S0100000_4.l0).addValuePair(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((HashMap) aLambdaS941S0100000_4.l0).put(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((AbstractC20793016Ib) aLambdaS941S0100000_4.l0).LIZLLL(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((EventMapBuilder) aLambdaS941S0100000_4.l0).appendParam(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String eventName = (String) obj;
        Pair[] params = (Pair[]) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        SkuViewModel.hl1((SkuViewModel) aLambdaS941S0100000_4.l0, eventName, (Pair[]) Arrays.copyOf(params, params.length), null, null, null, 28);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ((LynxPangleAdFeedView) aLambdaS941S0100000_4.l0).sendLynxEvent("OnAdFailed", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "pangleSdkInitFail"), TuplesKt.to("code", Integer.valueOf(((Number) obj).intValue())), TuplesKt.to("msg", (String) obj2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DesktopAppManager$checkCanShowDesktopGuide$2_invoke");
        final Function2 function2 = (Function2) aLambdaS941S0100000_4.l0;
        transmitHandler.post(new Runnable() { // from class: X.08Cp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function2<Boolean, SceneStrategyData, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.valueOf(zBooleanValue), sceneStrategyData);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String strLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        Function2 function2 = (Function2) aLambdaS941S0100000_4.l0;
        if (function2 != null) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (sceneStrategyData == null || (strLIZIZ = sceneStrategyData.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            function2.invoke(boolValueOf, strLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = false;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && (fFloatValue2 < 0.0f || ((NearbyFullScreenFragmentPanel) aLambdaS941S0100000_4.l0).mCurIndex != 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment fragment = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Function2<? super View, ? super DialogFragment, Unit> function2 = ((AlienCardUnsubscribePanelBuilder) aLambdaS941S0100000_4.l0).LIZLLL;
        if (function2 != null) {
            function2.invoke(view, fragment);
        }
        AlienCardUnsubscribePanelBuilder alienCardUnsubscribePanelBuilder = (AlienCardUnsubscribePanelBuilder) aLambdaS941S0100000_4.l0;
        C1675190taM.LJIILJJIL(alienCardUnsubscribePanelBuilder.LIZ, alienCardUnsubscribePanelBuilder.LIZIZ, "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String uid = (String) obj;
        String roomId = (String) obj2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Aweme awemeLJJIJLIJ = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS941S0100000_4.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS941S0100000_4.l0;
            C21618419cJ.LJIIZILJ(awemeLJJIJLIJ, uid, Long.parseLong(roomId), null, 24);
            AsyncQuery asyncQueryLJJJJLL = feedCocreatorsNewStyleThreePresenter.LJJJJLL();
            if (asyncQueryLJJJJLL != null) {
                asyncQueryLJJJJLL.LJJ(new ALambdaS529S0200000_4(feedCocreatorsNewStyleThreePresenter, awemeLJJIJLIJ, 34));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        C095V c095v;
        NextLiveData<Unit> nextLiveData;
        Throwable th = (Throwable) obj2;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (((DanJXPrivilegePresenterNew) aLambdaS941S0100000_4.l0).hasBind() && (c095v = (C095V) ((DanJXPrivilegePresenterNew) aLambdaS941S0100000_4.l0).d.getValue()) != null && (nextLiveData = c095v.a) != null) {
            nextLiveData.postValue(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = false;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && (fFloatValue2 < 0.0f || ((C1009220cGD) aLambdaS941S0100000_4.l0).mCurIndex != 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        if (!zBooleanValue) {
            PhotosDetailWidgetBarHandlerImpl photosDetailWidgetBarHandlerImpl = PhotosDetailWidgetBarHandlerImpl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCanShowDesktopGuide fail ");
            sb.append(sceneStrategyData);
            photosDetailWidgetBarHandlerImpl.LIZLLL(StringBuilderCache.release(sb));
        }
        Function1 function1 = (Function1) aLambdaS941S0100000_4.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = false;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && (fFloatValue2 < 0.0f || ((C1009330cGO) aLambdaS941S0100000_4.l0).mCurIndex != 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        EmojiSireCell emojiSireCell = (EmojiSireCell) aLambdaS941S0100000_4.l0;
        RemoteImageView remoteImageView = emojiSireCell.k;
        if (remoteImageView != null) {
            layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
                layoutParams.width = iIntValue2;
            }
        } else {
            layoutParams = null;
        }
        RemoteImageView remoteImageView2 = emojiSireCell.k;
        if (remoteImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        Intrinsics.checkNotNullParameter((List) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        DmtDialog.Builder builder = new DmtDialog.Builder((Activity) aLambdaS941S0100000_4.l0);
        builder.setMessage(R.string.__res_0x7f110662);
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS533S0100000_4(continuation, 6));
        builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS533S0100000_4(continuation, 7));
        builder.create().showDmtDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check: ");
        sb.append(zBooleanValue);
        sb.append(' ');
        sb.append((SceneStrategyData) obj2);
        ALog.i("PlayletAppWidgetGuideService", StringBuilderCache.release(sb));
        ((Function1) aLambdaS941S0100000_4.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        WechatCALink wechatCALink = (WechatCALink) obj;
        C08TB c08tb = (C08TB) obj2;
        C1866710yZG.LJFF("action_bar_wechat_send_list_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", ((WechatWorkMasterListDialogFragment) aLambdaS941S0100000_4.l0).getEnterFrom())));
        if (!C0HKD.LIZ()) {
            Context context = ((WechatWorkMasterListDialogFragment) aLambdaS941S0100000_4.l0).getContext();
            if (context != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "网络异常，请稍后重试", null, null, 0, false, null, false, 252, null);
            }
        } else {
            WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment = (WechatWorkMasterListDialogFragment) aLambdaS941S0100000_4.l0;
            wechatWorkMasterListDialogFragment.sendInviteCard(wechatCALink, new ALambdaS279S0300000_4(wechatWorkMasterListDialogFragment, wechatCALink, c08tb, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        Function1 toSystemSetting = (Function1) obj2;
        Intrinsics.checkNotNullParameter((String[]) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(toSystemSetting, "toSystemSetting");
        DmtDialog.Builder builder = new DmtDialog.Builder((Activity) aLambdaS941S0100000_4.l0);
        builder.setMessage(R.string.__res_0x7f110662);
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS532S0100000_3(toSystemSetting, 16));
        builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS532S0100000_3(toSystemSetting, 17));
        builder.create().showDmtDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        List deniedList = (List) obj;
        Continuation continuation = (Continuation) obj2;
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        DmtDialog.Builder builder = new DmtDialog.Builder((Activity) aLambdaS941S0100000_4.l0);
        builder.setMessage(R.string.__res_0x7f110662);
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS533S0100000_4(continuation, 8));
        builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS533S0100000_4(continuation, 9));
        builder.create().showDmtDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        boolean z;
        String taskKey = (String) obj;
        EcState status = (EcState) obj2;
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual(((CloudAlbumViewHolder) aLambdaS941S0100000_4.l0).i2().getTag().toString(), taskKey)) {
            CloudAlbumViewHolder cloudAlbumViewHolder = (CloudAlbumViewHolder) aLambdaS941S0100000_4.l0;
            ImageView imageViewI2 = cloudAlbumViewHolder.i2();
            int i = 0;
            if (status != EcState.IDLE) {
                z = true;
            } else {
                z = false;
            }
            cloudAlbumViewHolder.getClass();
            Intrinsics.checkNotNullParameter(imageViewI2, "<this>");
            if (!z) {
                i = 8;
            }
            imageViewI2.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) throws Throwable {
        View view = (View) obj;
        Dialog dialog = (Dialog) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            dialog.dismiss();
            boolean zIsLogin = AccountProxyService.userService().isLogin();
            final ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38((PadChildrenSkyView) aLambdaS941S0100000_4.l0, 460);
            if (zIsLogin) {
                aLambdaS869S0100000_38.invoke();
            } else {
                AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "PadChildrenSkyView", "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.07jM
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        aLambdaS869S0100000_38.invoke();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        CropImagesCard cropImagesCard = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
        if (cropImagesCard != null) {
            layoutParams = cropImagesCard.getLayoutParams();
        } else {
            layoutParams = null;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((((int) C938603ev.LIZ(48)) * iIntValue) + ((int) C938603ev.LIZ(4)), (int) C938603ev.LIZ(167));
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            CropImagesCard cropImagesCard2 = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
            if (cropImagesCard2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImagesCard2, layoutParams);
            }
        }
        if (zBooleanValue && iIntValue >= 4) {
            final C1198390hBK c1198390hBK = (C1198390hBK) aLambdaS941S0100000_4.l0;
            CropImagesCard cropImagesCard3 = c1198390hBK.j;
            if (cropImagesCard3 != null) {
                TimonTransmit.android_view_View_post(cropImagesCard3, new Runnable() { // from class: X.099W
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CropImagesCard cropImagesCard4 = c1198390hBK.j;
                        if (cropImagesCard4 != null) {
                            cropImagesCard4.fullScroll(66);
                        }
                    }
                });
            }
        } else {
            CropImagesCard cropImagesCard4 = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
            if (cropImagesCard4 != null) {
                cropImagesCard4.setTranslationX(0.0f);
            }
        }
        CropImagesCard cropImagesCard5 = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
        if (cropImagesCard5 != null) {
            cropImagesCard5.setBackgroundResource(R.drawable.__res_0x7f084b88);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        CropImagesCard cropImagesCard = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
        if (cropImagesCard != null) {
            layoutParams = cropImagesCard.getLayoutParams();
        } else {
            layoutParams = null;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((int) C938603ev.LIZ(56)) * iIntValue, ((int) C938603ev.LIZ(56)) * 5);
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            CropImagesCard cropImagesCard2 = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
            if (cropImagesCard2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImagesCard2, layoutParams);
            }
        }
        if (zBooleanValue && iIntValue >= 2) {
            CropImagesCard cropImagesCard3 = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
            if (cropImagesCard3 != null) {
                cropImagesCard3.setTranslationX(C938603ev.LIZ(28));
            }
        } else {
            CropImagesCard cropImagesCard4 = ((C1198390hBK) aLambdaS941S0100000_4.l0).j;
            if (cropImagesCard4 != null) {
                cropImagesCard4.setTranslationX(0.0f);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        CropImagesCard cropImagesCard = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
        if (cropImagesCard != null) {
            layoutParams = cropImagesCard.getLayoutParams();
        } else {
            layoutParams = null;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((iIntValue * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C2134708Hu.LIZ(((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).getContext()));
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            CropImagesCard cropImagesCard2 = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
            if (cropImagesCard2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImagesCard2, layoutParams);
            }
        }
        CropImagesCard cropImagesCard3 = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
        if (cropImagesCard3 != null) {
            cropImagesCard3.setBackgroundColor(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        CropImagesCardV1 cropImagesCardV1 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
        if (cropImagesCardV1 != null) {
            layoutParams = cropImagesCardV1.getLayoutParams();
        } else {
            layoutParams = null;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((iIntValue * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C2134708Hu.LIZ(((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).getContext()));
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            CropImagesCardV1 cropImagesCardV12 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
            if (cropImagesCardV12 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImagesCardV12, layoutParams);
            }
        }
        CropImagesCardV1 cropImagesCardV13 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
        if (cropImagesCardV13 != null) {
            cropImagesCardV13.setBackgroundColor(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        String str;
        TeenRecommendAuthorAndWorks authorAndWorks = (TeenRecommendAuthorAndWorks) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(authorAndWorks, "authorAndWorks");
        TeenSubscribeRecommendPanel teenSubscribeRecommendPanel = (TeenSubscribeRecommendPanel) aLambdaS941S0100000_4.l0;
        teenSubscribeRecommendPanel.getClass();
        User author = authorAndWorks.getAuthor();
        if (author != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(teenSubscribeRecommendPanel.b.getContext(), "//teen_mode_only/author_profile");
            smartRouteBuildRoute.withParam("sec_user_id", author.getSecUid());
            smartRouteBuildRoute.withParam("enter_from", "homepage_follow");
            smartRouteBuildRoute.withParam("user", (Serializable) author);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
            if (zBooleanValue) {
                str = "slide_recom_author_video";
            } else {
                str = "click_recom_author";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            eventMapBuilderNewBuilder.appendParam("enter_position", "recom_author");
            eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(author.getMinorSubscribeStatus()));
            eventMapBuilderNewBuilder.appendParam("author_id", author.getUid());
            eventMapBuilderNewBuilder.appendParam("to_user_id", author.getUid());
            eventMapBuilderNewBuilder.appendParam("impr_id", author.getRequestId());
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(author.getRequestId()));
            smartRouteBuildRoute.withParam("mob_map", new HashMap(eventMapBuilderNewBuilder.builder()));
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        CropImagesCard cropImagesCard = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
        if (cropImagesCard != null) {
            layoutParams = cropImagesCard.getLayoutParams();
        } else {
            layoutParams = null;
        }
        float f = 56;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * iIntValue, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 5);
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            CropImagesCard cropImagesCard2 = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
            if (cropImagesCard2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImagesCard2, layoutParams);
            }
        }
        if (!PhotoSearchUIFixAB.LIZ()) {
            if (zBooleanValue && iIntValue >= 2) {
                CropImagesCard cropImagesCard3 = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
                if (cropImagesCard3 != null) {
                    cropImagesCard3.setTranslationX(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                CropImagesCard cropImagesCard4 = ((PhotoSearchResultFragment) aLambdaS941S0100000_4.l0).f12172t;
                if (cropImagesCard4 != null) {
                    cropImagesCard4.setTranslationX(0.0f);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        CropImagesCardV1 cropImagesCardV1 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
        if (cropImagesCardV1 != null) {
            layoutParams = cropImagesCardV1.getLayoutParams();
        } else {
            layoutParams = null;
        }
        float f = 56;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * iIntValue, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 5);
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            CropImagesCardV1 cropImagesCardV12 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
            if (cropImagesCardV12 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImagesCardV12, layoutParams);
            }
        }
        if (!PhotoSearchUIFixAB.LIZ()) {
            if (zBooleanValue && iIntValue >= 2) {
                CropImagesCardV1 cropImagesCardV13 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
                if (cropImagesCardV13 != null) {
                    cropImagesCardV13.setTranslationX(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                CropImagesCardV1 cropImagesCardV14 = ((PhotoSearchResultV1Fragment) aLambdaS941S0100000_4.l0).s;
                if (cropImagesCardV14 != null) {
                    cropImagesCardV14.setTranslationX(0.0f);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C1197500h9t c1197500h9t = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
        if (c1197500h9t != null) {
            layoutParams = c1197500h9t.getLayoutParams();
        } else {
            layoutParams = null;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * iIntValue) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 167, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            C1197500h9t c1197500h9t2 = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
            if (c1197500h9t2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1197500h9t2, layoutParams);
            }
        }
        if (zBooleanValue && iIntValue >= 4) {
            final C1197400h9j c1197400h9j = (C1197400h9j) aLambdaS941S0100000_4.l0;
            C1197500h9t c1197500h9t3 = c1197400h9j.o;
            if (c1197500h9t3 != null) {
                TimonTransmit.android_view_View_post(c1197500h9t3, new Runnable() { // from class: X.08Hr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1197500h9t c1197500h9t4 = c1197400h9j.o;
                        if (c1197500h9t4 != null) {
                            c1197500h9t4.fullScroll(66);
                        }
                    }
                });
            }
        } else {
            C1197500h9t c1197500h9t4 = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
            if (c1197500h9t4 != null) {
                c1197500h9t4.setTranslationX(0.0f);
            }
        }
        C1197500h9t c1197500h9t5 = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
        if (c1197500h9t5 != null) {
            c1197500h9t5.setBackgroundResource(R.drawable.__res_0x7f084b88);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS941S0100000_4 aLambdaS941S0100000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C1197500h9t c1197500h9t = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
        if (c1197500h9t != null) {
            layoutParams = c1197500h9t.getLayoutParams();
        } else {
            layoutParams = null;
        }
        float f = 56;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * iIntValue, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 5);
        if (layoutParams != null && layoutParams.width != iCoerceAtMost) {
            layoutParams.width = iCoerceAtMost;
            C1197500h9t c1197500h9t2 = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
            if (c1197500h9t2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1197500h9t2, layoutParams);
            }
        }
        if (zBooleanValue && iIntValue >= 2) {
            C1197500h9t c1197500h9t3 = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
            if (c1197500h9t3 != null) {
                c1197500h9t3.setTranslationX(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            C1197500h9t c1197500h9t4 = ((C1197400h9j) aLambdaS941S0100000_4.l0).o;
            if (c1197500h9t4 != null) {
                c1197500h9t4.setTranslationX(0.0f);
            }
        }
        return Unit.INSTANCE;
    }
}
