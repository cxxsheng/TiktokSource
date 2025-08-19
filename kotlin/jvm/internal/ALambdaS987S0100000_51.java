package kotlin.jvm.internal;

import X.AbstractC2336191GQc;
import X.AbstractC2336311GQo;
import X.C1GQ8;
import X.C1GQ9;
import X.C1GQA;
import X.C1GQB;
import X.C1GQR;
import X.C1GQS;
import X.C1GQT;
import X.C1GQU;
import X.C1GQV;
import X.C1HBJ;
import X.C1HEY;
import X.C1HLD;
import X.C1HLE;
import X.C1HQ0;
import X.C1HQ1;
import X.C1HQ2;
import X.C1HQ3;
import X.C1HQ4;
import X.C1HQ5;
import X.C1HQ6;
import X.C1HQ7;
import X.C1HQ9;
import X.C1HQB;
import X.C1HQC;
import X.C1HQD;
import X.C1HQE;
import X.C1HQF;
import X.C1HQG;
import X.C2263741DcH;
import X.C2330211G3c;
import X.C2334011GHs;
import X.C2334021GHt;
import X.C2336201GQd;
import X.C2336211GQe;
import X.C2336221GQf;
import X.C2336231GQg;
import X.C2336251GQi;
import X.C2336261GQj;
import X.C2336271GQk;
import X.C2336281GQl;
import X.C2336291GQm;
import X.C2336301GQn;
import X.C2336341GQr;
import X.C2336351GQs;
import X.C2336361GQt;
import X.C2336371GQu;
import X.C2336381GQv;
import X.C2336391GQw;
import X.C2344911Gju;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import X.C2345571Gky;
import X.C2348811GqC;
import X.C2352671GwQ;
import X.C2361591HPu;
import X.C2361601HPv;
import X.C2361621HPx;
import X.C2361631HPy;
import X.C2361641HPz;
import X.C2385081IId;
import X.C845590Wza;
import X.InterfaceC1066360dkN;
import X.InterfaceC1512505pI;
import X.ViewOnClickListenerC2360921HNf;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListFragment;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTabPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.FlatChain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.bdp.appbase.chain.MultiChain;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.lynx.canvas.KryptonLoaderService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeView;
import com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeViewV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS987S0100000_51 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(C1HEY c1hey, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1hey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(C1HLD c1hld, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1hld;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf, int i) {
        super(2);
        this.$t = i;
        this.l0 = viewOnClickListenerC2360921HNf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS987S0100000_51(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(LivePromotionListFragment livePromotionListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = livePromotionListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(LivePromotionListRepository livePromotionListRepository, int i) {
        super(2);
        this.$t = i;
        this.l0 = livePromotionListRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS987S0100000_51(MultiChain multiChain, MultiChain<? super T, R> multiChain2) {
        super(2);
        this.$t = multiChain2;
        this.l0 = multiChain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(AdvancedVideoRangeViewV2 advancedVideoRangeViewV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = advancedVideoRangeViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(ScanFragment scanFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = scanFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(QuickGifWidget quickGifWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = quickGifWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(Ref.LongRef longRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = longRef;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(CartCardLinkedAnimController cartCardLinkedAnimController, int i) {
        super(2);
        this.$t = i;
        this.l0 = cartCardLinkedAnimController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(GenericTemplateCutComponent genericTemplateCutComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = genericTemplateCutComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(C2385081IId c2385081IId, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2385081IId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(AdvancedVideoRangeView advancedVideoRangeView, int i) {
        super(2);
        this.$t = i;
        this.l0 = advancedVideoRangeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(LivePromotionListTabPresenter livePromotionListTabPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = livePromotionListTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS987S0100000_51(FlatChain flatChain, FlatChain<Object, Object> flatChain2) {
        super(2);
        this.$t = flatChain2;
        this.l0 = flatChain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(VideoFullScreenOperator videoFullScreenOperator, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoFullScreenOperator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(KryptonLoaderService.DataResolver dataResolver, int i) {
        super(2);
        this.$t = i;
        this.l0 = dataResolver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS987S0100000_51(C1HLE c1hle, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1hle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1GQR on = (C1GQR) obj;
        C1GQA it = (C1GQA) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1GQU c1gqu = C1GQU.LIZ;
        C2336211GQe c2336211GQe = C2336211GQe.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1gqu, c2336211GQe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQE on = (C1HQE) obj;
        C2361641HPz it = (C2361641HPz) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQF c1hqf = C1HQF.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqf, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQF on = (C1HQF) obj;
        C2361631HPy it = (C2361631HPy) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQD c1hqd = C1HQD.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqd, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQD on = (C1HQD) obj;
        C2361641HPz it = (C2361641HPz) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQF c1hqf = C1HQF.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqf, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1GQU on = (C1GQU) obj;
        C1GQB it = (C1GQB) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1GQV c1gqv = C1GQV.LIZ;
        C2336221GQf c2336221GQf = C2336221GQf.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1gqv, c2336221GQf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        C2330211G3c.LIZLLL(((LivePromotionListFragment) aLambdaS987S0100000_51.l0).xV(), new C2344911Gju(!zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C2336341GQr on = (C2336341GQr) obj;
        C2336261GQj it = (C2336261GQj) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C2336391GQw c2336391GQw = C2336391GQw.LIZIZ;
        C2336361GQt c2336361GQt = C2336361GQt.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2336391GQw, c2336361GQt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C2336391GQw on = (C2336391GQw) obj;
        C2336271GQk it = (C2336271GQk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C2336291GQm c2336291GQm = C2336291GQm.LIZIZ;
        C2336371GQu c2336371GQu = C2336371GQu.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2336291GQm, c2336371GQu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C2336291GQm on = (C2336291GQm) obj;
        C2336231GQg it = (C2336231GQg) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C2336281GQl c2336281GQl = C2336281GQl.LIZIZ;
        C2336301GQn c2336301GQn = C2336301GQn.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2336281GQl, c2336301GQn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1GQU on = (C1GQU) obj;
        C1GQ8 it = (C1GQ8) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1GQT c1gqt = C1GQT.LIZ;
        C2336201GQd c2336201GQd = C2336201GQd.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1gqt, c2336201GQd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        map.put(((MultiChain) aLambdaS987S0100000_51.l0).LJIILIIL, obj2);
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQG on = (C1HQG) obj;
        C1HQ0 it = (C1HQ0) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQC c1hqc = C1HQC.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqc, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        SendAuth$Response response = (SendAuth$Response) obj;
        String auto = (String) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(auto, "auto");
        ((C1HEY) aLambdaS987S0100000_51.l0).onError(response, auto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IQRCodeScanner iQRCodeScanner;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        ScanSurfaceView scanSurfaceView = ((C1HLD) aLambdaS987S0100000_51.l0).s;
        if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
            iQRCodeScanner.processTouchEvent(fFloatValue, fFloatValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IQRCodeScanner iQRCodeScanner;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        ScanSurfaceView scanSurfaceView = ((C1HLE) aLambdaS987S0100000_51.l0).s;
        if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
            iQRCodeScanner.processTouchEvent(fFloatValue, fFloatValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IQRCodeScanner iQRCodeScanner;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        ScanSurfaceView scanSurfaceView = ((ScanFragment) aLambdaS987S0100000_51.l0).q;
        if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
            iQRCodeScanner.processTouchEvent(fFloatValue, fFloatValue2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQG on = (C1HQG) obj;
        C1HQ1 it = (C1HQ1) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQE c1hqe = C1HQE.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqe, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJFF().LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQG on = (C1HQG) obj;
        C2361641HPz it = (C2361641HPz) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQF c1hqf = C1HQF.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqf, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQG on = (C1HQG) obj;
        C2361631HPy it = (C2361631HPy) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQD c1hqd = C1HQD.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqd, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQC on = (C1HQC) obj;
        C1HQ1 it = (C1HQ1) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQE c1hqe = C1HQE.LIZ;
        C1HQB c1hqb = C1HQB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqe, c1hqb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQE on = (C1HQE) obj;
        C1HQ2 it = (C1HQ2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQE c1hqe = C1HQE.LIZ;
        C1HQ4 c1hq4 = new C1HQ4(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqe, c1hq4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQE on = (C1HQE) obj;
        C1HQ3 it = (C1HQ3) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQE c1hqe = C1HQE.LIZ;
        C1HQ5 c1hq5 = new C1HQ5(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqe, c1hq5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQE on = (C1HQE) obj;
        C2361601HPv it = (C2361601HPv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQE c1hqe = C1HQE.LIZ;
        C1HQ7 c1hq7 = new C1HQ7(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqe, c1hq7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQF on = (C1HQF) obj;
        C2361591HPu it = (C2361591HPu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQF c1hqf = C1HQF.LIZ;
        C1HQ6 c1hq6 = new C1HQ6(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqf, c1hq6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQD on = (C1HQD) obj;
        C1HQ2 it = (C1HQ2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQD c1hqd = C1HQD.LIZ;
        C1HQ4 c1hq4 = new C1HQ4(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqd, c1hq4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQD on = (C1HQD) obj;
        C1HQ3 it = (C1HQ3) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQD c1hqd = C1HQD.LIZ;
        C1HQ5 c1hq5 = new C1HQ5(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqd, c1hq5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQD on = (C1HQD) obj;
        C2361591HPu it = (C2361591HPu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQD c1hqd = C1HQD.LIZ;
        C1HQ6 c1hq6 = new C1HQ6(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqd, c1hq6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQD on = (C1HQD) obj;
        C2361601HPv it = (C2361601HPv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQD c1hqd = C1HQD.LIZ;
        C1HQ7 c1hq7 = new C1HQ7(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqd, c1hq7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C2336381GQv on = (C2336381GQv) obj;
        C2336251GQi event = (C2336251GQi) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        final boolean z = event.LIZIZ;
        AbstractC2336311GQo abstractC2336311GQo = new AbstractC2336311GQo(z) { // from class: X.1GQr
        };
        C2336351GQs c2336351GQs = C2336351GQs.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, abstractC2336311GQo, c2336351GQs);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object obj3 = map.get(((FlatChain) aLambdaS987S0100000_51.l0).LJIIL);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.FlatChain.Info<T of com.bytedance.bdp.appbase.chain.FlatChain>");
        return ((FlatChain) aLambdaS987S0100000_51.l0).LJIIJ.invoke(map, ((C2334011GHs) obj3).LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        Chain<Object> map;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MultiChain multiChain = (MultiChain) aLambdaS987S0100000_51.l0;
        synchronized (multiChain) {
            map = multiChain.LJIILJJIL;
            if (map == null) {
                map = Chain.Companion.create().map(new ALambdaS987S0100000_51(multiChain, 35));
                multiChain.LJIILJJIL = map;
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (iIntValue == 1) {
            i = 16;
        } else {
            i = 17;
        }
        C2348811GqC.LJFF(((C2385081IId) aLambdaS987S0100000_51.l0).LJIIL, i, errorMsg, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1066360dkN<GifEmoji> interfaceC1066360dkN = ((QuickGifWidget) aLambdaS987S0100000_51.l0).g;
        if (interfaceC1066360dkN != null) {
            interfaceC1066360dkN.onError(it);
        }
        ((QuickGifWidget) aLambdaS987S0100000_51.l0).LJ().al1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJIIIZ().al1();
        ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJIIIIZZ().showError();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List result = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(result, "result");
        ListListener.withState(((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJIIIZ(), new ALambdaS523S0200000_51(result, (List<? extends GifEmoji>) aLambdaS987S0100000_51.l0, (ViewOnClickListenerC2360921HNf) 52));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                ((GenericTemplateCutComponent) aLambdaS987S0100000_51.l0).B0();
            } else {
                ((GenericTemplateCutComponent) aLambdaS987S0100000_51.l0).pausePlay();
            }
        } else if (zBooleanValue2) {
            ((GenericTemplateCutComponent) aLambdaS987S0100000_51.l0).pausePlay();
        } else {
            ((GenericTemplateCutComponent) aLambdaS987S0100000_51.l0).B0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Ref.LongRef) aLambdaS987S0100000_51.l0).element = SystemClock.elapsedRealtime();
        int startUpIntervalListIndex = ThreadMonitor.getSettingConfig().getStartUpIntervalListIndex();
        long collectIntervalMs = ThreadMonitor.getCollectIntervalMs();
        if (collectIntervalMs >= 0) {
            ThreadMonitor.INSTANCE.startCollectInfo(startUpIntervalListIndex, collectIntervalMs, ThreadMonitor.getSettingConfig().getStartUpTotalInterval());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        C1HQC on = (C1HQC) obj;
        C2361621HPx it = (C2361621HPx) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS987S0100000_51.l0;
        C1HQC c1hqc = C1HQC.LIZ;
        C1HQ9 c1hq9 = new C1HQ9(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1hqc, c1hq9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        String message;
        int length;
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            ((KryptonLoaderService.DataResolver) aLambdaS987S0100000_51.l0).resolve(bArr, 0, bArr.length);
        } else {
            File file = asyncData.file;
            if (file != null) {
                byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file);
                KryptonLoaderService.DataResolver dataResolver = (KryptonLoaderService.DataResolver) aLambdaS987S0100000_51.l0;
                if (bytes != null) {
                    length = bytes.length;
                } else {
                    length = 0;
                }
                dataResolver.resolve(bytes, 0, length);
            } else {
                KryptonLoaderService.DataResolver dataResolver2 = (KryptonLoaderService.DataResolver) aLambdaS987S0100000_51.l0;
                IOException iOException = asyncData.err;
                if (iOException == null || (message = iOException.getMessage()) == null) {
                    message = "Impossibility, need to check code.";
                }
                dataResolver2.reject(message);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        String str;
        ((Number) obj).intValue();
        C2345451Gkm response = (C2345451Gkm) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        LivePromotionListLocalDataSource livePromotionListLocalDataSource = ((LivePromotionListRepository) aLambdaS987S0100000_51.l0).LJIIJ;
        C2345421Gkj response2 = C2345441Gkl.LIZIZ(response);
        livePromotionListLocalDataSource.getClass();
        Intrinsics.checkNotNullParameter(response2, "response");
        livePromotionListLocalDataSource.LJII = response2;
        PromotionCategory promotionCategory = ((LivePromotionListRepository) aLambdaS987S0100000_51.l0).LJIIJ.LJIIIIZZ;
        if (promotionCategory == null || promotionCategory.isAllTab()) {
            C2345571Gky c2345571Gky = PromotionCategory.Companion;
            C2345431Gkk c2345431Gkk = ((LivePromotionListRepository) aLambdaS987S0100000_51.l0).LIZLLL;
            if (c2345431Gkk != null) {
                str = c2345431Gkk.LJIJI;
            } else {
                str = null;
            }
            c2345571Gky.getClass();
            if (C2345571Gky.LIZIZ(str)) {
                ((LivePromotionListRepository) aLambdaS987S0100000_51.l0).LJJ(6, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) throws CancelEvent {
        Flow flow = (Flow) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        Object objLJ = flow.LJ(((FlatChain) aLambdaS987S0100000_51.l0).LJIIL);
        Intrinsics.checkNotNull(objLJ, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.FlatChain.Info<T of com.bytedance.bdp.appbase.chain.FlatChain>");
        C2334011GHs c2334011GHs = (C2334011GHs) objLJ;
        if (c2334011GHs.LIZLLL.get()) {
            throw new CancelEvent("Canceled");
        }
        FlatChain flatChain = (FlatChain) aLambdaS987S0100000_51.l0;
        C1HBJ c1hbj = flow.LJ;
        Intrinsics.checkNotNull(c1hbj);
        flatChain.LJIIJJI(c2334011GHs, c1hbj);
        throw new CancelEvent("Canceled");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) throws CancelEvent {
        Flow flow = (Flow) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        Object objLJ = flow.LJ(((MultiChain) aLambdaS987S0100000_51.l0).LJIIL);
        Intrinsics.checkNotNull(objLJ, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.MultiChain.Info");
        C2334021GHt c2334021GHt = (C2334021GHt) objLJ;
        if (c2334021GHt.LIZLLL.get()) {
            throw new CancelEvent("Canceled");
        }
        MultiChain multiChain = (MultiChain) aLambdaS987S0100000_51.l0;
        C1HBJ c1hbj = flow.LJ;
        Intrinsics.checkNotNull(c1hbj);
        multiChain.LJIIJJI(c2334021GHt, c1hbj);
        throw new CancelEvent("Canceled");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        View mediaLayout = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(mediaLayout, "mediaLayout");
        VideoFullScreenOperator videoFullScreenOperator = (VideoFullScreenOperator) aLambdaS987S0100000_51.l0;
        ViewGroup.LayoutParams layoutParams = mediaLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int[] iArr = videoFullScreenOperator.x;
            marginLayoutParams.leftMargin = (int) (iArr[0] * fFloatValue);
            marginLayoutParams.topMargin = (int) (iArr[1] * fFloatValue);
            float f = videoFullScreenOperator.u;
            float f2 = 1.0f - fFloatValue;
            int iLIZIZ = videoFullScreenOperator.v;
            if (iLIZIZ <= 0) {
                iLIZIZ = C845590Wza.LIZIZ(videoFullScreenOperator.LJIIIZ());
            }
            marginLayoutParams.width = (int) (f + ((iLIZIZ - videoFullScreenOperator.u) * f2));
            float f3 = videoFullScreenOperator.f7642t;
            int iLIZ = videoFullScreenOperator.w;
            if (iLIZ <= 0) {
                iLIZ = C845590Wza.LIZ(videoFullScreenOperator.LJIIIZ());
            }
            marginLayoutParams.height = (int) (f3 + (f2 * (iLIZ - videoFullScreenOperator.f7642t)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mediaLayout, marginLayoutParams);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        View mediaLayout = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(mediaLayout, "mediaLayout");
        VideoFullScreenOperator videoFullScreenOperator = (VideoFullScreenOperator) aLambdaS987S0100000_51.l0;
        ViewGroup.LayoutParams layoutParams = mediaLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            float f = 1.0f - fFloatValue;
            int[] iArr = videoFullScreenOperator.x;
            marginLayoutParams.leftMargin = (int) (iArr[0] * f);
            marginLayoutParams.topMargin = (int) (f * iArr[1]);
            float f2 = videoFullScreenOperator.u;
            int iLIZIZ = videoFullScreenOperator.v;
            if (iLIZIZ <= 0) {
                iLIZIZ = C845590Wza.LIZIZ(videoFullScreenOperator.LJIIIZ());
            }
            marginLayoutParams.width = (int) (f2 + ((iLIZIZ - videoFullScreenOperator.u) * fFloatValue));
            float f3 = videoFullScreenOperator.f7642t;
            int iLIZ = videoFullScreenOperator.w;
            if (iLIZ <= 0) {
                iLIZ = C845590Wza.LIZ(videoFullScreenOperator.LJIIIZ());
            }
            marginLayoutParams.height = (int) (f3 + (fFloatValue * (iLIZ - videoFullScreenOperator.f7642t)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mediaLayout, marginLayoutParams);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        float fMin = Math.min(Math.max(((AdvancedVideoRangeView) aLambdaS987S0100000_51.l0).getCursorOffsetX() + fFloatValue, 0.0f), ((AdvancedVideoRangeView) aLambdaS987S0100000_51.l0).c.getWidth());
        ((AdvancedVideoRangeView) aLambdaS987S0100000_51.l0).setCursorOffsetX(fMin);
        ((AdvancedVideoRangeView) aLambdaS987S0100000_51.l0).getRangeSeekEvent().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong((fMin + r1.h) / ((AdvancedVideoRangeView) aLambdaS987S0100000_51.l0).d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        float fMin = Math.min(Math.max(((AdvancedVideoRangeViewV2) aLambdaS987S0100000_51.l0).getCursorOffsetX() + fFloatValue, 0.0f), ((AdvancedVideoRangeViewV2) aLambdaS987S0100000_51.l0).d.getWidth());
        ((AdvancedVideoRangeViewV2) aLambdaS987S0100000_51.l0).setCursorOffsetX(fMin);
        ((AdvancedVideoRangeViewV2) aLambdaS987S0100000_51.l0).getRangeSeekEvent().LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong((fMin + r1.i) / ((AdvancedVideoRangeViewV2) aLambdaS987S0100000_51.l0).e)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List result = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(result, "result");
        ListListener.withState(((QuickGifWidget) aLambdaS987S0100000_51.l0).LJ(), new ALambdaS523S0200000_51((QuickGifWidget) aLambdaS987S0100000_51.l0, (QuickGifWidget) result, (List<? extends GifEmoji>) 51));
        InterfaceC1066360dkN<GifEmoji> interfaceC1066360dkN = ((QuickGifWidget) aLambdaS987S0100000_51.l0).g;
        if (interfaceC1066360dkN != null) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) result);
            Payload payloadYk1 = ((QuickGifWidget) aLambdaS987S0100000_51.l0).LJ().Yk1();
            GifEmojiListViewModel gifEmojiListViewModelLJ = ((QuickGifWidget) aLambdaS987S0100000_51.l0).LJ();
            gifEmojiListViewModelLJ.getClass();
            new LogPbBean();
            interfaceC1066360dkN.LIZ(new C2352671GwQ<>(mutableList, payloadYk1, gifEmojiListViewModelLJ.getState().getLogPb()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1066360dkN<GifEmoji> interfaceC1066360dkN = ((QuickGifWidget) aLambdaS987S0100000_51.l0).g;
        if (interfaceC1066360dkN != null) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it);
            Payload payloadYk1 = ((QuickGifWidget) aLambdaS987S0100000_51.l0).LJ().Yk1();
            GifEmojiListViewModel gifEmojiListViewModelLJ = ((QuickGifWidget) aLambdaS987S0100000_51.l0).LJ();
            gifEmojiListViewModelLJ.getClass();
            new LogPbBean();
            interfaceC1066360dkN.LIZIZ(new C2352671GwQ<>(mutableList, payloadYk1, gifEmojiListViewModelLJ.getState().getLogPb()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        if (zBooleanValue) {
            ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJFF().resetLoadMoreState();
            C2263741DcH c2263741DcHLJFF = ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJFF();
            final ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = (ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0;
            c2263741DcHLJFF.o = new InterfaceC1512505pI() { // from class: X.1HNi
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    viewOnClickListenerC2360921HNf.LJIIIZ().e.loadMore();
                }
            };
        } else {
            ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJFF().LLLLLLLLLL();
            ((ViewOnClickListenerC2360921HNf) aLambdaS987S0100000_51.l0).LJFF().o = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) throws JSONException {
        RelativeLayout relativeLayout;
        Object objCreateFailure;
        String uniqueIndex;
        PromotionCategory category = (PromotionCategory) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(category, "category");
        if (category.getEnhanceType() > 0 && (uniqueIndex = category.getUniqueIndex()) != null) {
            ECSPService eCSPService = ECSPService.INSTANCE;
            JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(eCSPService.getString("ec_live_tab_enhance_control_click", ""));
            if (jSONObjectOrNull == null) {
                jSONObjectOrNull = new JSONObject();
            }
            jSONObjectOrNull.put(uniqueIndex, 1);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            eCSPService.putString("ec_live_tab_enhance_control_click", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        ((LivePromotionListTabPresenter) aLambdaS987S0100000_51.l0).LLJJL().pl1(category, false);
        CategoryRecyclerView categoryRecyclerView = ((LivePromotionListTabPresenter) aLambdaS987S0100000_51.l0).e;
        CategoryRecyclerView categoryRecyclerView2 = null;
        if (categoryRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryList");
            categoryRecyclerView = null;
        }
        categoryRecyclerView.smoothScrollToPosition(iIntValue);
        CategoryExpandView categoryExpandView = ((LivePromotionListTabPresenter) aLambdaS987S0100000_51.l0).g;
        if (categoryExpandView != null && categoryExpandView.H1()) {
            LivePromotionListTabPresenter livePromotionListTabPresenter = (LivePromotionListTabPresenter) aLambdaS987S0100000_51.l0;
            CategoryRecyclerView categoryRecyclerView3 = livePromotionListTabPresenter.e;
            if (categoryRecyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                categoryRecyclerView3 = null;
            }
            FrameLayout frameLayout = (FrameLayout) livePromotionListTabPresenter.getQuery().find(R.id.i75).view();
            View view = livePromotionListTabPresenter.getFragment().getView();
            if (view != null) {
                relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ox4);
            } else {
                relativeLayout = null;
            }
            categoryExpandView.E1(categoryRecyclerView3, frameLayout, relativeLayout);
            try {
                CategoryRecyclerView categoryRecyclerView4 = livePromotionListTabPresenter.e;
                if (categoryRecyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                } else {
                    categoryRecyclerView2 = categoryRecyclerView4;
                }
                categoryRecyclerView2.smoothScrollToPosition(iIntValue);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.pre.LivePromotionListTabPresenter$bindCategoryData$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS987S0100000_51 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            com.facebook.imagepipeline.core.ImagePipeline r5 = (com.facebook.imagepipeline.core.ImagePipeline) r5
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "pipeline"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController) r0
            boolean r1 = r0.LIZ     // Catch: java.lang.Throwable -> L4f
            int r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4f
            X.1GmK r0 = X.C2346551GmY.LIZ(r0, r1)     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4d
            X.04Zy r0 = r0.bl1()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L4f
            X.1Gnd r0 = (X.C2347221Gnd) r0     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4d
            com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons r1 = r0.LIZJ     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L4d
            java.lang.String r0 = r1.animatedIconUrl     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L3d
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)     // Catch: java.lang.Throwable -> L4f
            r5.prefetchToDiskCache(r0, r6)     // Catch: java.lang.Throwable -> L4f
        L3d:
            java.lang.String r0 = r1.animatedCommonIconUrl     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4d
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)     // Catch: java.lang.Throwable -> L4f
            com.facebook.datasource.DataSource r0 = r5.prefetchToDiskCache(r0, r6)     // Catch: java.lang.Throwable -> L4f
        L49:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4f
            goto L62
        L4d:
            r0 = 0
            goto L49
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.r.wid.ani2.CartCardLinkedAnimController$prefetchWebp$1"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L62:
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_v2.4.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            r5.prefetchToDiskCache(r0, r6)
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_no_flower_v2.4.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            r5.prefetchToDiskCache(r0, r6)
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_online_v2.1.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            r5.prefetchToDiskCache(r0, r6)
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_no_flower_online_v2.1.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            r5.prefetchToDiskCache(r0, r6)
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_small_card_anim_show_v2.1.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            r5.prefetchToDiskCache(r0, r6)
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_small_card_anim_hide_v2.2.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            r5.prefetchToDiskCache(r0, r6)
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart//easter_egg/v2.webp"
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r0)
            com.facebook.datasource.DataSource r0 = r5.prefetchToDiskCache(r0, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS987S0100000_51.invoke$24(kotlin.jvm.internal.ALambdaS987S0100000_51, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object objLJ = map.LJ(((FlatChain) aLambdaS987S0100000_51.l0).LJIIL);
        Intrinsics.checkNotNull(objLJ, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.FlatChain.Info<T of com.bytedance.bdp.appbase.chain.FlatChain>");
        C2334011GHs c2334011GHs = (C2334011GHs) objLJ;
        c2334011GHs.LIZJ.LJFF(map);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cha5.FlatChain$getNodeHandle$1$4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FlatChain flatChain = (FlatChain) aLambdaS987S0100000_51.l0;
            String traceString = BdpTrace.getTraceString();
            if (traceString == null) {
                traceString = "";
            }
            flatChain.LJIIJJI(c2334011GHs, new C1HBJ(th, traceString));
        }
        synchronized (c2334011GHs.LIZJ) {
            if (c2334011GHs.LIZLLL.get()) {
                return obj2;
            }
            int iDecrementAndGet = c2334011GHs.LIZIZ.decrementAndGet();
            c2334011GHs.LIZ[c2334011GHs.LJFF] = obj2;
            Map<String, ? extends Object> all = map.getAll();
            if (all != null) {
                c2334011GHs.LIZJ.putAll(all);
            }
            if (iDecrementAndGet == 0) {
                c2334011GHs.LIZJ.LIZLLL = ArraysKt___ArraysKt.toList(c2334011GHs.LIZ);
                LinkChain<?, ?> linkChainLJI = ((FlatChain) aLambdaS987S0100000_51.l0).LJI(c2334011GHs.LIZJ);
                if (linkChainLJI != null) {
                    linkChainLJI.LIZIZ(c2334011GHs.LIZJ);
                    return obj2;
                }
            }
            return obj2;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS987S0100000_51 aLambdaS987S0100000_51, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object obj3 = map.get(((MultiChain) aLambdaS987S0100000_51.l0).LJIILIIL);
        Object objLJ = map.LJ(((MultiChain) aLambdaS987S0100000_51.l0).LJIIL);
        Intrinsics.checkNotNull(objLJ, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.MultiChain.Info");
        C2334021GHt c2334021GHt = (C2334021GHt) objLJ;
        c2334021GHt.LIZJ.LJFF(map);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cha5.MultiChain$getNodeHandle$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            MultiChain multiChain = (MultiChain) aLambdaS987S0100000_51.l0;
            String traceString = BdpTrace.getTraceString();
            if (traceString == null) {
                traceString = "";
            }
            multiChain.LJIIJJI(c2334021GHt, new C1HBJ(th, traceString));
        }
        synchronized (c2334021GHt.LIZJ) {
            if (c2334021GHt.LIZLLL.get()) {
                return obj3;
            }
            int iDecrementAndGet = c2334021GHt.LIZIZ.decrementAndGet();
            c2334021GHt.LIZ[c2334021GHt.LJ] = obj3;
            Map<String, ? extends Object> all = map.getAll();
            if (all != null) {
                c2334021GHt.LIZJ.putAll(all);
            }
            if (iDecrementAndGet == 0) {
                c2334021GHt.LIZJ.LIZLLL = MultiResult.LIZ(c2334021GHt.LIZ);
                LinkChain<?, ?> linkChainLJI = ((MultiChain) aLambdaS987S0100000_51.l0).LJI(c2334021GHt.LIZJ);
                if (linkChainLJI != null) {
                    linkChainLJI.LIZIZ(c2334021GHt.LIZJ);
                    return obj3;
                }
            }
            return obj3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$53(kotlin.jvm.internal.ALambdaS987S0100000_51 r29, java.lang.Object r30, java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS987S0100000_51.invoke$53(kotlin.jvm.internal.ALambdaS987S0100000_51, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
