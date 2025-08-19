package kotlin.jvm.internal;

import X.C08YI;
import X.C1007120cCp;
import X.C1011150cJK;
import X.C1015700cQf;
import X.C1018700cVV;
import X.C165L;
import X.C1909260zft;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C2028407qJ;
import X.C2176408Xv;
import X.C2183108aA;
import X.C2183408aD;
import X.C2183908aI;
import X.C2184108aK;
import X.C2203901B7h;
import X.C2226108h6;
import X.C780802uZ;
import X.C781002ub;
import X.C977080bQN;
import X.InterfaceC979120bTf;
import X.InterfaceC981920bYB;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel;
import com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoView;
import com.bytedance.locallife.model.poi.resp.PoiProductInfo;
import com.bytedance.locallife.poi.newdetail.component.PoiDetailPageSwitchData;
import com.bytedance.locallife.poi.newdetail.component.PoiMerchantFollowData;
import com.bytedance.locallife.poi.view.mall.model.MallFilterModel;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.poi.model.PoiConversationDitoModel;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public class AFLambdaS436S0000000_23 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(41);
    public final int $t;

    public static AFLambdaS436S0000000_23 get$arr$(int i) {
        AFLambdaS436S0000000_23 aFLambdaS436S0000000_23 = (AFLambdaS436S0000000_23) arr$.get(i);
        if (aFLambdaS436S0000000_23 != null) {
            return aFLambdaS436S0000000_23;
        }
        arr$.compareAndSet(i, null, new AFLambdaS436S0000000_23(i));
        return (AFLambdaS436S0000000_23) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS436S0000000_23(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        ((Number) obj2).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((SsResponse) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        int i;
        if (((InterfaceC979120bTf) obj).priority() >= ((InterfaceC979120bTf) obj2).priority()) {
            i = 1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        return Integer.valueOf(((InterfaceC981920bYB) obj2).getPriority() - ((InterfaceC981920bYB) obj).getPriority());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new LifeFeedSaasDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LifeFeedSaasDitoModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new LifeFeedSaasDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LifeFeedSaasDitoModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2183908aI>(viewModel, treeNode) { // from class: X.0bRF
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2183108aA>(viewModel, treeNode) { // from class: X.0bRB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2183408aD>(viewModel, treeNode) { // from class: X.0bRC
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2028407qJ>(viewModel, treeNode) { // from class: X.0bRD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2184108aK>(viewModel, treeNode) { // from class: X.0bRE
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C1018700cVV>(viewModel, treeNode) { // from class: X.0cVY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<String>(viewModel, treeNode) { // from class: X.0bQR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C08YI>(viewModel, treeNode) { // from class: X.0bR1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C165L>(viewModel, node) { // from class: X.0bR2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiConversationDitoModel>(viewModel, treeNode) { // from class: X.0bR8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiMerchantFollowData>(viewModel, treeNode) { // from class: X.0bR6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiProductInfo>(viewModel, treeNode) { // from class: X.0bR7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiDetailPageSwitchData>(viewModel, treeNode) { // from class: X.0bR5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<MallFilterModel>(viewModel, node) { // from class: X.0bQM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C780802uZ>(viewModel, node) { // from class: X.0bRA
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C781002ub>(viewModel, node) { // from class: X.0bR9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2176408Xv>(viewModel, treeNode) { // from class: X.0bR3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<Object>(viewModel, treeNode) { // from class: X.0bQQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2226108h6>(viewModel, treeNode) { // from class: X.0bR4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final C2203901B7h mCardManager = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter((C2FeedConfig) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(mCardManager, "mCardManager");
        return new C2Adapter(mCardManager) { // from class: X.0cC9
            public RecyclerView d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mCardManager);
                Intrinsics.checkNotNullParameter(mCardManager, "cardManager");
                EventBusWrapper.register(this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onAttachedToRecyclerView(recyclerView);
                this.d = recyclerView;
            }

            @Subscribe
            public final void onFeedPanelSelectPosChange(C2008707n8 pos) {
                Intrinsics.checkNotNullParameter(pos, "pos");
                int i = pos.LIZ;
                if (i != this.e) {
                    notifyItemChanged(i);
                    RecyclerView recyclerView = this.d;
                    if (recyclerView != null) {
                        recyclerView.scrollToPosition(i);
                    }
                    notifyItemChanged(this.e);
                    this.e = i;
                }
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                onBindViewHolder((C2ItemViewHolder) viewHolder, i);
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
            /* renamed from: LLLLLIL */
            public final void onBindViewHolder(C2ItemViewHolder holder, int i) {
                MLChannelStaticCardModel mLChannelStaticCardModel;
                boolean z;
                Intrinsics.checkNotNullParameter(holder, "holder");
                List<C2Model> mDataList = this.b.LIZ.getMDataList();
                C2Model c2Model = null;
                if (mDataList != null) {
                    c2Model = mDataList.get(i);
                }
                if ((c2Model instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) c2Model) != null) {
                    if (this.e == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mLChannelStaticCardModel.d = z;
                }
                super.onBindViewHolder(holder, i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        long j;
        C1015700cQf c1015700cQf = (C1015700cQf) obj;
        C1015700cQf c1015700cQf2 = (C1015700cQf) obj2;
        long j2 = 0;
        if (c1015700cQf2 != null) {
            j = c1015700cQf2.LIZ;
        } else {
            j = 0;
        }
        if (c1015700cQf != null) {
            j2 = c1015700cQf.LIZ;
        }
        return Integer.valueOf((int) (j - j2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<PoiLynxStruct>(viewModel, treeNode) { // from class: X.0cF2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<com.ss.android.ugc.aweme.poi.mall.model.MallFilterModel>(viewModel, node) { // from class: X.0bQO
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        C2FeedConfig mConfig = (C2FeedConfig) obj;
        C2203901B7h mCardManager = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(mCardManager, "mCardManager");
        mConfig.getClass();
        return new C2Adapter(mCardManager);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        C1011150cJK configA = (C1011150cJK) obj;
        C1011150cJK configB = (C1011150cJK) obj2;
        Intrinsics.checkNotNullParameter(configA, "configA");
        Intrinsics.checkNotNullParameter(configB, "configB");
        return Boolean.valueOf(Intrinsics.areEqual(configA.LIZ.LIZ, configB.LIZ.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C1909260zft>(viewModel, treeNode) { // from class: X.0bQP
            @Override // com.bytedance.locallife.dito.model.BaseDitoModel
            public final String LJFF() {
                return this.LIZIZ.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1007120cCp(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C977080bQN(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C977080bQN(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1007120cCp(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<Aweme>(viewModel, node) { // from class: X.0cGi
            @Override // com.bytedance.locallife.dito.model.BaseDitoModel
            public final void LJIIIIZZ(int i) {
                this.LIZ.g.LJZ().setValue(new Pair<>(Integer.valueOf(i), 6));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        String aid;
        C1011150cJK configA = (C1011150cJK) obj;
        C1011150cJK configB = (C1011150cJK) obj2;
        Intrinsics.checkNotNullParameter(configA, "configA");
        Intrinsics.checkNotNullParameter(configB, "configB");
        Aweme aweme = configA.LIZ.LIZIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = configB.LIZ.LIZIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        return Boolean.valueOf(Intrinsics.areEqual(aid, aid2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS436S0000000_23 aFLambdaS436S0000000_23, Object obj, Object obj2) {
        String cardType = (String) obj;
        Function2 callback = (Function2) obj2;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iHashCode = cardType.hashCode();
        if (iHashCode != -334379474) {
            if (iHashCode != 792951317) {
                if (iHashCode == 1999252568 && cardType.equals("live_small_landscape_card_for_jingxuan")) {
                    callback.invoke("card_form", "horizontal_small");
                }
            } else if (cardType.equals("live_big_card_for_jingxuan")) {
                callback.invoke("card_form", "horizontal_big");
            }
        } else if (cardType.equals("live_small_portrait_card_for_jingxuan")) {
            callback.invoke("card_form", "vertical_small");
        }
        return Unit.INSTANCE;
    }
}
