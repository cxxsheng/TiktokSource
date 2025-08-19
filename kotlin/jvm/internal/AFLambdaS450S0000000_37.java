package kotlin.jvm.internal;

import X.AnonymousClass1640;
import X.AnonymousClass1641;
import X.C028N;
import X.C15MO;
import X.C165J;
import X.C165K;
import X.C1883590z0U;
import X.C1905690za8;
import X.C1905700za9;
import X.C1905740zaD;
import X.C1906170zau;
import X.C1906190zaw;
import X.C1908030zdu;
import X.C1908290zeK;
import X.C1908620zer;
import X.C1908780zf7;
import X.C1908790zf8;
import X.C1908990zfS;
import X.C1909030zfW;
import X.C1909050zfY;
import X.C1909060zfZ;
import X.C1909090zfc;
import X.C1909100zfd;
import X.C1909120zff;
import X.C1909130zfg;
import X.C1909160zfj;
import X.C1910220zhR;
import X.C1910240zhT;
import X.C1910250zhU;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C1910410zhk;
import X.C1910430zhm;
import X.C1910440zhn;
import X.C1914660zob;
import X.C1914710zog;
import X.C1915140zpN;
import X.C1915160zpP;
import X.C1915420zpp;
import X.C1916460zrV;
import X.C1916490zrY;
import X.C1917480zt9;
import X.C1917490ztA;
import X.C20745015zp;
import X.C207564163z;
import X.C207574164j;
import X.InterfaceC1917140zsb;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.cube.model.CubeEvent;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.common.lynx.DitoLynxView;
import com.bytedance.locallife.dito.common.model.LynxDitoStringDataModel;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView;
import com.bytedance.locallife.dito.view.DitoViewPagerData;
import com.bytedance.locallife.dito.view.DitoViewPagerView;
import com.bytedance.locallife.host.tempo.LifeTempoService;
import com.bytedance.locallife.host.tempo.view.PoiTempoView;
import com.bytedance.locallife.host.tempo2.view.PoiTempo2View;
import com.bytedance.locallife.model.poi.resp.PoiTextTagRateStruct;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import com.bytedance.locallife.poi.newdetail.component.feed.coi.PoiCoiSingleFeedCard;
import com.bytedance.locallife.poi.poidetail.container.component.NewPoiDetailLynxView;
import com.bytedance.locallife.poi.view.mall.model.MallPoiCell;
import com.bytedance.locallife.poi.view.mall.view.PoiMallCellDitoView;
import com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.newdetail.component.PoiCommentDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLocationBottomBarDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLynxView;
import com.ss.android.ugc.aweme.newdetail.component.PoiFloatTagDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiInDoorBottomDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.newdetail.component.feed.grid.PoiGridFeedAwemeView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView;
import com.ss.android.ugc.aweme.poi.coi.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.QAInfo;
import com.ss.android.ugc.aweme.poi.model.feed.ScoreModule;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.social.gif.GifEmojiState;
import com.ss.android.ugc.aweme.social.gif.GifScene;
import com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public class AFLambdaS450S0000000_37 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(105);
    public final int $t;

    public static AFLambdaS450S0000000_37 get$arr$(int i) {
        AFLambdaS450S0000000_37 aFLambdaS450S0000000_37 = (AFLambdaS450S0000000_37) arr$.get(i);
        if (aFLambdaS450S0000000_37 != null) {
            return aFLambdaS450S0000000_37;
        }
        arr$.compareAndSet(i, null, new AFLambdaS450S0000000_37(i));
        return (AFLambdaS450S0000000_37) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS450S0000000_37(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        return new PoiDetailBizContainerFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        int priority;
        CubeEvent cubeEvent = (CubeEvent) obj;
        CubeEvent cubeEvent2 = (CubeEvent) obj2;
        int priority2 = -1;
        if (cubeEvent != null) {
            priority = cubeEvent.getPriority();
        } else {
            priority = -1;
        }
        if (cubeEvent2 != null) {
            priority2 = cubeEvent2.getPriority();
        }
        return Integer.valueOf(priority - priority2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        ViewGroup type = (ViewGroup) obj;
        DitoViewModel viewModel = (DitoViewModel) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        int i = C1910240zhT.d;
        return C1910220zhR.LIZ(type, viewModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<ScoreModule>(viewModel, treeNode) { // from class: X.0zfg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C20745015zp(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        ((Number) obj).intValue();
        InterfaceC1917140zsb observer = (InterfaceC1917140zsb) obj2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        observer.setStatus(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        ((Number) obj).intValue();
        InterfaceC1917140zsb observer = (InterfaceC1917140zsb) obj2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        observer.LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1908030zdu(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoViewPagerView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<DitoViewPagerData>(viewModel, treeNode) { // from class: X.0zf9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new PoiTempo2View(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1905690za8(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908790zf8(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LynxDitoStringDataModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoLynxView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C207574164j(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiDetailNavigationBar(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<AnonymousClass1640>(viewModel, node) { // from class: X.0zfR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C15MO(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909030zfW(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new GeneralPlaceHolderDitoView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C1908290zeK(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909030zfW(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiMallCellDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<MallPoiCell>(viewModel, node) { // from class: X.0zfX
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiMallFilterDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiDetailTagDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C1914710zog(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1908990zfS(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C1916460zrV(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1908990zfS(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1909050zfY(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1909050zfY(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new NewPoiDetailLynxView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908780zf7(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1906190zaw(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C1915420zpp(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<PoiTextTagRateStruct>(viewModel, treeNode) { // from class: X.0zfV
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1917480zt9(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiCoiSingleFeedCard(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<RelationPoiCommonItem>(viewModel, treeNode) { // from class: X.0zcA
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiQuickPageBackgroundView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<C165K>(viewModel, treeNode) { // from class: X.0zfT
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new PoiQuickPageNavigationBar(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.locallife.dito.model.BaseDitoModel<AnonymousClass1641>(viewModel, treeNode) { // from class: X.0zfU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiInDoorBottomDitoView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909090zfc(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiUgcCommentHeaderView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiUgcFeedHead>(viewModel, treeNode) { // from class: X.0zfb
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1908790zf8(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiFloatTagDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiUgcFeedHead>(viewModel, treeNode) { // from class: X.0zfa
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<QAInfo>(viewModel, treeNode) { // from class: X.0zfh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiDetailLynxView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C1914660zob(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1906170zau(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiCommentDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiTagRateCardStruct>(viewModel, treeNode) { // from class: X.0zfi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiUgcFlowFeedView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909120zff(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1917490ztA(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new CommentTabUgcFlowFeedView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909120zff(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiUgcMoreView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiGridFeedAwemeView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<Aweme>(viewModel, treeNode) { // from class: X.0zfQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909100zfd(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiSingleFeedCard(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909100zfd(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiDetailLocationBottomBarDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageBackgroundView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new DitoLoadMoreModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909090zfc(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909160zfj(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C1909160zfj(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C1915160zpP(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<com.ss.android.ugc.aweme.poi.model.feed.PoiTextTagRateStruct>(viewModel, treeNode) { // from class: X.0zfe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C1915140zpN(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C165J>(viewModel, treeNode) { // from class: X.0zfk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiCityFeedDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell>(viewModel, node) { // from class: X.0zfm
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        ViewGroup type = (ViewGroup) obj;
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        int i = C1910430zhm.d;
        return C1910410zhk.LIZ(type, viewModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1909060zfZ(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C1916490zrY(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1909060zfZ(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C207564163z>(viewModel, treeNode) { // from class: X.0zfl
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiUgcSameUserRateFoldedView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C1908620zer>(viewModel, treeNode) { // from class: X.0zes
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new BaseDitoView<C1909130zfg>(context) { // from class: X.0zad
            public PoiBundle v;
            public ScoreModule w;
            public C1899260zPl x;
            public boolean y;
            public boolean z;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onDestroy() {
                super.onDestroy();
                C1899260zPl c1899260zPl = this.x;
                if (c1899260zPl != null) {
                    c1899260zPl.LJIIIIZZ();
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                PoiBundle poiBundle;
                super.onCreate();
                Object obj3 = getDitoViewModel().z.get("poi_bundle");
                if (obj3 instanceof PoiBundle) {
                    poiBundle = (PoiBundle) obj3;
                } else {
                    poiBundle = null;
                }
                this.v = poiBundle;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJIL() {
                String str;
                String scoreValue;
                HashMap<String, String> map;
                HashMap<String, String> map2;
                C1899260zPl c1899260zPl;
                super.LJJIL();
                C1899260zPl c1899260zPl2 = this.x;
                if (c1899260zPl2 != null) {
                    c1899260zPl2.LJII();
                }
                if (Intrinsics.areEqual(getDitoViewModel().z.get("has_user_scroll"), Boolean.TRUE) && (c1899260zPl = this.x) != null) {
                    c1899260zPl.LJI();
                }
                if (!this.z) {
                    this.z = true;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    PoiBundle poiBundle = this.v;
                    String str2 = null;
                    if (poiBundle != null) {
                        str = poiBundle.poiId;
                    } else {
                        str = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_id", str);
                    ScoreModule scoreModule = this.w;
                    if (scoreModule != null) {
                        scoreValue = scoreModule.getScoreValue();
                    } else {
                        scoreValue = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("score", scoreValue);
                    eventMapBuilderNewBuilder.appendParam("is_has_score", ProfileManager.VERSION);
                    eventMapBuilderNewBuilder.appendParam("is_has_comment", ProfileManager.VERSION);
                    PoiBundle poiBundle2 = this.v;
                    if (poiBundle2 != null) {
                        map = poiBundle2.ugcMobParams;
                    } else {
                        map = null;
                    }
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
                    PoiBundle poiBundle3 = this.v;
                    if (poiBundle3 != null && (map2 = poiBundle3.ugcMobParams) != null) {
                        str2 = map2.get("poi_enter_method_v2");
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_enter_method", str2);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("show_poi_evaluate_score", mapBuilder);
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                String asString;
                DitoNode ditoNode;
                C1279410jI0 data;
                JsonObject jsonObject;
                JsonObject asJsonObject;
                JsonPrimitive asJsonPrimitive;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                super.LJJJJI();
                if (this.w == null) {
                    C1909130zfg model = getModel();
                    ScoreModule scoreModuleLIZJ = null;
                    if (model != null && model.LIZJ() != null) {
                        C1909130zfg model2 = getModel();
                        if (model2 != null) {
                            scoreModuleLIZJ = model2.LIZJ();
                        }
                        this.w = scoreModuleLIZJ;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C1899260zPl c1899260zPl = new C1899260zPl(context2);
                        this.x = c1899260zPl;
                        PoiBundle poiBundle = this.v;
                        C1899290zPo c1899290zPo = new C1899290zPo();
                        c1899290zPo.LIZ = new int[]{16, 8, 16, 16};
                        c1899290zPo.LIZIZ = new int[]{0, 0, 0, 0};
                        c1899290zPo.LIZJ = 0;
                        c1899260zPl.LIZLLL(poiBundle, c1899290zPo, true);
                        C1899260zPl c1899260zPl2 = this.x;
                        if (c1899260zPl2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1899260zPl2, R.id._3ho_res_0x7f0abf8c)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                        C1899260zPl c1899260zPl3 = this.x;
                        if (c1899260zPl3 != null) {
                            c1899260zPl3.LIZIZ(this.w);
                        }
                        addView(this.x);
                        try {
                            C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("comment_center_toolbar");
                            if (c1910320zhb == null || (ditoNode = c1910320zhb.LIZ) == null || (data = ditoNode.getData()) == null || (jsonObject = data.LIZ) == null || (asJsonObject = jsonObject.getAsJsonObject("bizParams")) == null || (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("pure_bg")) == null || (asString = asJsonPrimitive.getAsString()) == null) {
                                asString = "#F5F7F8";
                            }
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(asString);
                            PoiBundle poiBundle2 = this.v;
                            if (poiBundle2 != null && poiBundle2.ugcSceneType == UgcSceneType.POI_UGC_LIST.getValue()) {
                                DitoFragment ditoFragment = getDitoViewModel().a;
                                Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
                                ditoFragment.WV().setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                            setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.u.poi206", "obid", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi206", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcScoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x008f A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:11:0x002e, B:13:0x0040, B:15:0x0044, B:17:0x004b, B:19:0x004f, B:20:0x0055, B:26:0x005f, B:28:0x0067, B:38:0x0082, B:39:0x0087, B:41:0x008f, B:42:0x0093, B:44:0x0099, B:46:0x00a5, B:48:0x00ad, B:49:0x00b1, B:51:0x00b9, B:53:0x00c1, B:56:0x00c7, B:60:0x00d8, B:58:0x00d0, B:62:0x00e0, B:30:0x006e, B:32:0x0076, B:63:0x00ef), top: B:68:0x002e }] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x00d8 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0093 A[SYNTHETIC] */
            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJJL(int r10) {
                /*
                    Method dump skipped, instructions count: 283
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1906000zad.LJJJJL(int):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        ViewGroup type = (ViewGroup) obj;
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        int i = C1910440zhn.d;
        Context context = type.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundFrameLayout, new StaggeredGridLayoutManager.LayoutParams(-1, -2));
        return new C1910440zhn(roundFrameLayout, viewModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        ViewGroup type = (ViewGroup) obj;
        DitoViewModel viewModel = (DitoViewModel) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        int i = C1910250zhU.d;
        Context context = type.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout roundFrameLayout = new com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout(context, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundFrameLayout, new StaggeredGridLayoutManager.LayoutParams(-1, -2));
        return new C1910250zhU(roundFrameLayout, viewModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        String str;
        Object objCreateFailure;
        Map<String, String> template;
        Context context = (Context) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        C1905740zaD c1905740zaD = LifeTempoService.LIZIZ;
        com.bytedance.locallife.dito.data.DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        c1905740zaD.getClass();
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("containerType");
            if (C028N.LIZ(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                PoiTempoView poiTempoViewLIZIZ = c1905740zaD.LIZIZ(context, queryParameter);
                if (poiTempoViewLIZIZ != null) {
                    return poiTempoViewLIZIZ;
                }
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            String queryParameter3 = uri.getQueryParameter("bundle");
            if (C028N.LIZ(queryParameter2) && C028N.LIZ(queryParameter3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter2);
                sb.append('/');
                sb.append(queryParameter3);
                PoiTempoView poiTempoViewLIZIZ2 = c1905740zaD.LIZIZ(context, StringBuilderCache.release(sb));
                if (poiTempoViewLIZIZ2 != null) {
                    return poiTempoViewLIZIZ2;
                }
            }
            objCreateFailure = new PoiTempoView(context);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.dit15", "cv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new PoiTempoView(context);
        }
        return (com.bytedance.locallife.dito.core.BaseDitoView) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        String str;
        Object objCreateFailure;
        Map<String, String> template;
        final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        C1905740zaD c1905740zaD = LifeTempoService.LIZIZ;
        com.bytedance.locallife.dito.data.DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        c1905740zaD.getClass();
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("containerType");
            if (C028N.LIZ(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                C1905700za9 c1905700za9LIZ = c1905740zaD.LIZ(queryParameter, viewModel, treeNode);
                if (c1905700za9LIZ != null) {
                    return c1905700za9LIZ;
                }
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            String queryParameter3 = uri.getQueryParameter("bundle");
            if (C028N.LIZ(queryParameter2) && C028N.LIZ(queryParameter3)) {
                C1905700za9 c1905700za9LIZ2 = c1905740zaD.LIZ(queryParameter2 + '/' + queryParameter3, viewModel, treeNode);
                if (c1905700za9LIZ2 != null) {
                    return c1905700za9LIZ2;
                }
            }
            objCreateFailure = new C1905700za9(viewModel, treeNode) { // from class: X.0zaB
            };
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.dit15", "cmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new C1905700za9(viewModel, treeNode) { // from class: X.0zaC
            };
        }
        return (com.bytedance.locallife.dito.model.BaseDitoModel) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS450S0000000_37 aFLambdaS450S0000000_37, Object obj, Object obj2) {
        Integer height;
        int[] iArr;
        Integer height2;
        final SearchGifViewHolder subscribe = (SearchGifViewHolder) obj;
        GifEmojiState it = (GifEmojiState) obj2;
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        GifEmoji gifEmoji = it.getGifEmoji();
        subscribe.g = false;
        UrlModel thumbnail = gifEmoji.getThumbnail();
        if (thumbnail != null) {
            if (subscribe.c == GifScene.SEARCH_GIF) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 60.0f);
                Integer width = thumbnail.getWidth();
                if ((width != null && width.intValue() == 0) || ((height2 = thumbnail.getHeight()) != null && height2.intValue() == 0)) {
                    iArr = new int[]{iDip2Px, iDip2Px};
                } else {
                    iArr = new int[]{Math.min(MathKt__MathJVMKt.roundToInt((thumbnail.getWidth().intValue() / thumbnail.getHeight().intValue()) * iDip2Px), (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 107.0f)), iDip2Px};
                }
            } else {
                int iDip2Px2 = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 60.0f);
                Integer width2 = thumbnail.getWidth();
                if ((width2 != null && width2.intValue() == 0) || ((height = thumbnail.getHeight()) != null && height.intValue() == 0)) {
                    iArr = new int[]{iDip2Px2, iDip2Px2};
                } else {
                    iArr = new int[]{MathKt__MathJVMKt.roundToInt((thumbnail.getWidth().intValue() / thumbnail.getHeight().intValue()) * iDip2Px2), iDip2Px2};
                }
            }
            RemoteImageView remoteImageView = subscribe.f;
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iArr[0];
                layoutParams.height = iArr[1];
            } else {
                layoutParams = new ViewGroup.LayoutParams(iArr[0], iArr[1]);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
            LoadParams.Builder builder = new LoadParams.Builder(subscribe.f);
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZIZ = thumbnail;
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
            loadParams.LJJ = scaleType;
            loadParams.LJIJ = scaleType;
            loadParams.LJI = true;
            builder.LIZIZ.LJFF = new BaseRequestListener() { // from class: X.0zGu
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                    subscribe.g = true;
                }
            };
            C1883590z0U.LIZIZ(builder.LIZ());
        }
        subscribe.b.LIZJ(subscribe.f, subscribe.h2(), subscribe.getAdapterPosition(), subscribe.c);
        return Unit.INSTANCE;
    }
}
