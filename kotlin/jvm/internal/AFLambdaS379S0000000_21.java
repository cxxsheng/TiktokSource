package kotlin.jvm.internal;

import X.AbstractC892640YtH;
import X.C0YD0;
import X.C0YDX;
import X.C0Z4G;
import X.C0Z4O;
import X.C1168890gPk;
import X.C1169910gRO;
import X.C1211300hW9;
import X.C1673720tXz;
import X.C1682790tmc;
import X.C1690690tzM;
import X.C20162913o8;
import X.C210300kk;
import X.C2286111ETm;
import X.C319010CVs;
import X.C331701Ai;
import X.C862290XlQ;
import X.C866890Xsq;
import X.C867160XtH;
import X.C871860Y2b;
import X.C877570YOa;
import X.C891930Ys8;
import X.C892360Ysp;
import X.C893060Ytx;
import X.C893190YuA;
import X.C893280YuJ;
import X.C893310YuM;
import X.C893390YuU;
import X.C893570Yum;
import X.C893660Yuv;
import X.C894470YwE;
import X.C951690alQ;
import X.InterfaceC1215020hc9;
import X.InterfaceC870590Xyo;
import X.InterfaceC872110Y3a;
import X.InterfaceC889500YoD;
import X.InterfaceC890160YpH;
import X.InterfaceC893640Yut;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutHelper;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder;
import com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutInflateOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchCachalotInitLayoutAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchCachalotInitLayoutPreloadAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneExpandViewLayoutPreloadAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMixRSNative;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerHistoryStatusManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.AiDynamicDocument;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.factory.SearchIntermediateDynamicCardFactory;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.search.utils.SearchTestEnv;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class AFLambdaS379S0000000_21 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(130);
    public final int $t;

    public static AFLambdaS379S0000000_21 get$arr$(int i) {
        AFLambdaS379S0000000_21 aFLambdaS379S0000000_21 = (AFLambdaS379S0000000_21) arr$.get(i);
        if (aFLambdaS379S0000000_21 != null) {
            return aFLambdaS379S0000000_21;
        }
        arr$.compareAndSet(i, null, new AFLambdaS379S0000000_21(i));
        return (AFLambdaS379S0000000_21) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS379S0000000_21(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return DoubleSpeedPlaybackHelper.LJ(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument doc = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(doc, "doc");
        return new DocumentStatusManager(doc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument doc = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(doc, "doc");
        return new C892360Ysp(doc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new SearchIntermediateDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new C894470YwE(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        LynxViewBuilder copy = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(copy, "$this$copy");
        copy.setEnablePreUpdateData(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z = SearchTestEnv.LIZ;
        SearchTestEnv.LIZJ = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedModel it = (FeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        SearchCommodityLynxViewHolder searchCommodityLynxViewHolder;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) obj;
        if ((viewHolder instanceof SearchCommodityLynxViewHolder) && (searchCommodityLynxViewHolder = (SearchCommodityLynxViewHolder) viewHolder) != null) {
            searchCommodityLynxViewHolder.P = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        SearchCommodityLynxViewHolder searchCommodityLynxViewHolder;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) obj;
        if ((viewHolder instanceof SearchCommodityLynxViewHolder) && (searchCommodityLynxViewHolder = (SearchCommodityLynxViewHolder) viewHolder) != null) {
            searchCommodityLynxViewHolder.P = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        SearchCommodityLynxViewHolder searchCommodityLynxViewHolder;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) obj;
        if ((viewHolder instanceof SearchCommodityLynxViewHolder) && (searchCommodityLynxViewHolder = (SearchCommodityLynxViewHolder) viewHolder) != null) {
            searchCommodityLynxViewHolder.P = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C0Z4O c0z4o = (C0Z4O) obj;
        if (c0z4o != null) {
            return c0z4o.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C0Z4O c0z4o = (C0Z4O) obj;
        if (c0z4o != null) {
            return c0z4o.LIZLLL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C0Z4O c0z4o = (C0Z4O) obj;
        if (c0z4o != null) {
            return c0z4o.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C0Z4O c0z4o = (C0Z4O) obj;
        if (c0z4o != null) {
            return c0z4o.LIZIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C0Z4G it = (C0Z4G) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZJ = it.LIZJ();
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C0Z4O c0z4o = (C0Z4O) obj;
        if (c0z4o != null) {
            return c0z4o.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return DoubleSpeedPlaybackHelper.LIZJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return DoubleSpeedPlaybackHelper.LIZJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C871860Y2b.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C871860Y2b.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Aweme aweme;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            aweme = searchMixFeed.getAweme();
        } else {
            aweme = null;
        }
        return DetailDataMonitor.LIZIZ(aweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Aweme aweme;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            aweme = searchMixFeed.getAweme();
        } else {
            aweme = null;
        }
        return DetailDataMonitor.LIZIZ(aweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Aweme aweme;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            aweme = searchMixFeed.getAweme();
        } else {
            aweme = null;
        }
        return DetailDataMonitor.LIZIZ(aweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Runnable it = (Runnable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1169910gRO.LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String fp = (String) obj;
        Intrinsics.checkNotNullParameter(fp, "fp");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.onResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.onResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String strLIZJ = SearchCardMobHelper.LIZJ((Aweme) obj);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String strLIZJ = SearchCardMobHelper.LIZJ((Aweme) obj);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new MixDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Drawable copy = (Drawable) obj;
        Intrinsics.checkNotNullParameter(copy, "$this$copy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C893280YuJ data = (C893280YuJ) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return AiDynamicDocument.LIZ(data);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C893280YuJ data = (C893280YuJ) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return AiDynamicDocument.LIZ(data);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new MixDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new AiDrawerHistoryStatusManager(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Runnable it = (Runnable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1169910gRO.LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlayCompleted();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C893280YuJ data = (C893280YuJ) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return AiDynamicDocument.LIZ(data);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onEnded();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onFirstFrame();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onViewAttachedToWindow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onViewDetachedFromWindow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlay();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoading();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String strLIZJ = SearchCardMobHelper.LIZJ((Aweme) obj);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return TabDynamicDocumentFactory.LIZLLL(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return TabDynamicDocumentFactory.LIZLLL(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C877570YOa it = (C877570YOa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new GenericDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new GenericDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new GenericDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new GenericDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        return new GenericDynamicCardFactory(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC893640Yut interfaceC893640Yut = (InterfaceC893640Yut) obj;
        if (interfaceC893640Yut != null) {
            interfaceC893640Yut.onShow();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC893640Yut interfaceC893640Yut = (InterfaceC893640Yut) obj;
        if (interfaceC893640Yut != null) {
            interfaceC893640Yut.onHidden();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onViewRecycled();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String cardId;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null) {
            cardId = businessDataItem.getCardId();
        } else {
            cardId = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(cardId, "douyin.doctype_ecom_goods.ecom_goods_load_more"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIIZZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJJLI();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIIZZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJJLI();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJII == null) {
            it.LJII = 0;
            it.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJII == null) {
            it.LJII = 0;
            it.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIIZZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJJLI();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIIZZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJJLI();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakReference<InterfaceC872110Y3a> weakReference = it.LJI;
        if (weakReference != null && (interfaceC872110Y3a = weakReference.get()) != null) {
            interfaceC872110Y3a.LJIIIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CopyOnWriteArrayList<FeedStructModel> children = it.getChildren();
        if (children == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return children;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        C1690690tzM.LIZJ().getClass();
        generalConfig.LJFF = DPlayerFeedUtilsKt.LJI();
        generalConfig.LJI = RenderType.FIT_CROP;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.AFLambdaS379S0000000_21 r0, java.lang.Object r1) {
        /*
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r1 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r1
            if (r1 == 0) goto L1a
            java.lang.String[] r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings.LIZ
            int r0 = r1.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings.LIZ(r0)
            if (r0 == 0) goto L1a
            r0 = 1
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS379S0000000_21.invoke$3(kotlin.jvm.internal.AFLambdaS379S0000000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.AFLambdaS379S0000000_21 r0, java.lang.Object r1) {
        /*
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r1 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r1
            if (r1 == 0) goto L1a
            java.lang.String[] r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings.LIZ
            int r0 = r1.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings.LIZ(r0)
            if (r0 == 0) goto L1a
            r0 = 1
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS379S0000000_21.invoke$37(kotlin.jvm.internal.AFLambdaS379S0000000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C1673720tXz c1673720tXz;
        Fragment fragment = (Fragment) obj;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null) {
            return null;
        }
        return c1673720tXz.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof SearchMixFeed) {
            return ((SearchMixFeed) it).sendBack;
        }
        if (it instanceof DynamicCardData) {
            return ((DynamicCardData) it).getSendBack();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String string;
        SearchAwemeFeed searchAwemeFeed = (SearchAwemeFeed) obj;
        if (searchAwemeFeed != null && (string = Integer.valueOf(searchAwemeFeed.getFeedType()).toString()) != null) {
            return string;
        }
        return "NULL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Integer type;
        String string;
        BusinessDataItem businessDataItem = (BusinessDataItem) obj;
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && (string = type.toString()) != null) {
            return string;
        }
        return "NULL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        if (!SearchAiFoldAndPadUtils.LIZIZ() && !SearchAiFoldAndPadUtils.LIZJ()) {
            return new MixDynamicCardFactory(document);
        }
        return new C893310YuM(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        if (!SearchAiFoldAndPadUtils.LIZIZ() && !SearchAiFoldAndPadUtils.LIZJ()) {
            return new MixDynamicCardFactory(document);
        }
        return new C893310YuM(document);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (AnswerUtilsKt.LJII(it)) {
            SearchAiDataUtil.LIZJ(it, null);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        ScrollStateObserver it = (ScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJIIL = it.LJIIL();
        Intrinsics.checkNotNullExpressionValue(strLJIIL, "getName(...)");
        return strLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        it.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        AbstractC892640YtH abstractC892640YtH;
        ISearchDynamicAbility it = (ISearchDynamicAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC892640YtH) || (abstractC892640YtH = (AbstractC892640YtH) it) == null) {
            return null;
        }
        abstractC892640YtH.LJIILIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iLIZJ = (int) FunctoolsKt.LIZJ(32);
        int iLIZJ2 = (int) FunctoolsKt.LIZJ(42);
        builder.LJIILIIL = iLIZJ;
        builder.LJIILJJIL = iLIZJ2;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(FunctoolsKt.LIZJ(4));
        builder.circle(builderNewBuilder.build());
        ScaleType scaleType = ScaleType.CENTER_CROP;
        builder.actualImageScaleType(scaleType);
        builder.LJIILL = R.drawable.__res_0x7f084bbb;
        builder.LJIJ = scaleType;
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iLIZJ = (int) FunctoolsKt.LIZJ(30);
        int iLIZJ2 = (int) FunctoolsKt.LIZJ(40);
        builder.LJIILIIL = iLIZJ;
        builder.LJIILJJIL = iLIZJ2;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(FunctoolsKt.LIZJ(4));
        builder.circle(builderNewBuilder.build());
        ScaleType scaleType = ScaleType.CENTER_CROP;
        builder.actualImageScaleType(scaleType);
        builder.LJIILL = R.drawable.__res_0x7f084bbb;
        builder.LJIJ = scaleType;
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        LayoutHelper it = (LayoutHelper) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getClass().getSimpleName());
        sb.append(it.hashCode());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iLIZJ = (int) FunctoolsKt.LIZJ(32);
        int iLIZJ2 = (int) FunctoolsKt.LIZJ(42);
        builder.LJIILIIL = iLIZJ;
        builder.LJIILJJIL = iLIZJ2;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(FunctoolsKt.LIZJ(4));
        builder.circle(builderNewBuilder.build());
        ScaleType scaleType = ScaleType.CENTER_CROP;
        builder.actualImageScaleType(scaleType);
        builder.LJIILL = R.drawable.__res_0x7f081e16;
        builder.LJIJ = scaleType;
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        ECGenericDynamicCardFactory eCGenericDynamicCardFactoryLIZLLL = null;
        if (eCSearchHybridServiceLIZ != null) {
            eCGenericDynamicCardFactoryLIZLLL = eCSearchHybridServiceLIZ.LIZLLL(document);
        }
        if (!(eCGenericDynamicCardFactoryLIZLLL instanceof InterfaceC890160YpH) || eCGenericDynamicCardFactoryLIZLLL == null) {
            return new GenericDynamicCardFactory(document);
        }
        return eCGenericDynamicCardFactoryLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String asString;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("card_type_name")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(asString, "douyin_discuss_zero_comment"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        RenderInfoItem renderInfoItem;
        UiInfo uiInfoLIZLLL;
        Integer numLIZ;
        UiInfo uiInfoLIZLLL2;
        Integer numLIZIZ;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem2 = it.getRenderInfoItem();
        boolean z = true;
        if ((renderInfoItem2 == null || (uiInfoLIZLLL2 = renderInfoItem2.LIZLLL()) == null || (numLIZIZ = uiInfoLIZLLL2.LIZIZ()) == null || numLIZIZ.intValue() != 1) && ((renderInfoItem = it.getRenderInfoItem()) == null || (uiInfoLIZLLL = renderInfoItem.LIZLLL()) == null || (numLIZ = uiInfoLIZLLL.LIZ()) == null || numLIZ.intValue() != 1)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        UiInfo uiInfoLIZLLL;
        Integer numLIZIZ;
        RenderInfoItem renderInfoItem;
        UiInfo uiInfoLIZLLL2;
        Integer numLIZ;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem2 = it.getRenderInfoItem();
        boolean z = true;
        if (renderInfoItem2 == null || (uiInfoLIZLLL = renderInfoItem2.LIZLLL()) == null || (numLIZIZ = uiInfoLIZLLL.LIZIZ()) == null || numLIZIZ.intValue() != 1 || ((renderInfoItem = it.getRenderInfoItem()) != null && (uiInfoLIZLLL2 = renderInfoItem.LIZLLL()) != null && (numLIZ = uiInfoLIZLLL2.LIZ()) != null && numLIZ.intValue() == 1)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        boolean z = false;
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999667) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Integer type;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        boolean z = false;
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Integer type;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        boolean z = false;
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Integer type;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        boolean z = false;
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        Integer type;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        boolean z = false;
        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        DynamicDocument document = (DynamicDocument) obj;
        Intrinsics.checkNotNullParameter(document, "document");
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        ECGenericDynamicCardFactory eCGenericDynamicCardFactoryLIZLLL = null;
        if (eCSearchHybridServiceLIZ != null) {
            eCGenericDynamicCardFactoryLIZLLL = eCSearchHybridServiceLIZ.LIZLLL(document);
        }
        if (!(eCGenericDynamicCardFactoryLIZLLL instanceof InterfaceC890160YpH) || eCGenericDynamicCardFactoryLIZLLL == null) {
            return new GenericDynamicCardFactory(document);
        }
        return eCGenericDynamicCardFactoryLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        String asString;
        UiInfo uiInfoLIZLLL;
        Integer numLJFF;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("card_type_name")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(asString, "douyin_discuss_header");
        boolean z = true;
        if (!zAreEqual && (renderInfoItem == null || (uiInfoLIZLLL = renderInfoItem.LIZLLL()) == null || (numLJFF = uiInfoLIZLLL.LJFF()) == null || numLJFF.intValue() != 1)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        C893280YuJ data = (C893280YuJ) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.LIZ;
        String str2 = data.LIZJ;
        C893060Ytx c893060Ytx = new C893060Ytx() { // from class: X.0YuT
            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
            public final Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                Map<String, Object> mapLIZIZ = super.LIZIZ(context, dynamicData);
                mapLIZIZ.put("container", "ai_search_entity");
                return mapLIZIZ;
            }

            @Override // X.C893060Ytx, com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider
            public final Object LJII(C893960YvP dynamicData, DynamicCardData dynamicCardData) {
                Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                Object objLIZIZ = C889670YoU.LIZIZ(dynamicData, "logData");
                if (objLIZIZ == null) {
                    return super.LJII(dynamicData, dynamicCardData);
                }
                return objLIZIZ;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LJFF(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r7, X.C893960YvP r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "cardContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "dynamicData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.bytedance.dux.window.DuxWindowAdaptManager r1 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
                    android.content.Context r0 = r7.a
                    r1.getClass()
                    com.bytedance.dux.window.bean.AvailableWindowSize r0 = com.bytedance.dux.window.DuxWindowAdaptManager.LJII(r0)
                    float r5 = r0.getWidth()
                    com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r1 = X.C889660YoT.LIZ(r8)
                    boolean r0 = r1 instanceof X.InterfaceC1204960hLv
                    if (r0 != 0) goto L22
                    r1 = 0
                L22:
                    r4 = 0
                    if (r1 == 0) goto L68
                    boolean r0 = r1.isUseClientStyle()
                    r3 = 1
                    if (r0 != r3) goto L68
                L2c:
                    java.lang.String r0 = "render_ui_info"
                    java.lang.Object r2 = X.C889670YoU.LIZIZ(r8, r0)
                    com.ss.ugc.android.cachalot.core.model.UiInfo r2 = (com.ss.ugc.android.cachalot.core.model.UiInfo) r2
                    if (r2 == 0) goto L64
                    java.lang.Integer r0 = r2.LJIIIIZZ()
                    if (r0 == 0) goto L64
                    int r1 = r0.intValue()
                L40:
                    java.lang.Integer r0 = r2.LJII()
                    if (r0 == 0) goto L4a
                    int r4 = r0.intValue()
                L4a:
                    boolean r0 = com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils.LIZJ()
                    if (r0 == 0) goto L59
                    java.lang.Float r0 = java.lang.Float.valueOf(r5)
                    float r0 = com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils.LIZ(r0)
                    float r5 = r5 * r0
                L59:
                    if (r3 == 0) goto L5f
                    float r0 = (float) r1
                    float r5 = r5 - r0
                    float r0 = (float) r4
                    float r5 = r5 - r0
                L5f:
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r5)
                    return r0
                L64:
                    r1 = 0
                    if (r2 == 0) goto L4a
                    goto L40
                L68:
                    r3 = 0
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C893380YuT.LJFF(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):int");
            }

            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
            public final Map<String, Object> LIZJ(DynamicCardContext cardContext, C893960YvP dynamicData) throws JSONException {
                ComponentActivity componentActivity;
                Map<String, ? extends Object> map;
                JSONObject jSONObject;
                String str3;
                C1207750hQQ c1207750hQQ;
                C1207750hQQ c1207750hQQ2;
                Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                Context context = cardContext.a;
                String str4 = null;
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                    SearchAiEntityViewModel searchAiEntityViewModel = (SearchAiEntityViewModel) new ViewModelProvider(componentActivity).get(SearchAiEntityViewModel.class);
                    Map<String, ? extends Object> map2 = dynamicData.LJ;
                    if (map2 == null || (map = MapsKt__MapsKt.toMutableMap(map2)) == null) {
                        map = new HashMap<>();
                    }
                    Object obj2 = map.get("logData");
                    if (!(obj2 instanceof JSONObject) || (jSONObject = (JSONObject) obj2) == null) {
                        jSONObject = new JSONObject();
                    }
                    if (searchAiEntityViewModel != null && (c1207750hQQ2 = searchAiEntityViewModel.a) != null) {
                        str3 = c1207750hQQ2.LIZJ;
                    } else {
                        str3 = null;
                    }
                    for (Map.Entry entry : MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_search_id", str3)).entrySet()) {
                        if (((String) entry.getValue()) != null && (!StringsKt__StringsKt.isBlank(r0))) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    map.put("logData", jSONObject);
                    dynamicData.LJ = map;
                    Map<String, Object> mapLIZJ = super.LIZJ(cardContext, dynamicData);
                    if (searchAiEntityViewModel != null && (c1207750hQQ = searchAiEntityViewModel.a) != null) {
                        str4 = c1207750hQQ.LJIIIIZZ;
                    }
                    mapLIZJ.put("extra_log_data", str4);
                    return mapLIZJ;
                }
                return super.LIZJ(cardContext, dynamicData);
            }
        };
        InterfaceC889500YoD interfaceC889500YoD = data.LJFF;
        Fragment fragment = data.LIZLLL;
        C891930Ys8 c891930Ys8 = new C891930Ys8();
        C893570Yum c893570YumLIZ = C893660Yuv.LIZ("ai_entity", ThreadStrategyForRendering.ALL_ON_UI);
        c893570YumLIZ.LJIIIIZZ = true;
        c893570YumLIZ.LJIILIIL = true;
        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ()) {
            c893570YumLIZ.LJIJI = true;
        }
        C893390YuU c893390YuU = new C893390YuU(str, "ai_entity", str2, get$arr$(61), c893060Ytx, null, null, c893570YumLIZ, false, fragment, null, interfaceC889500YoD, null, false, c891930Ys8, new C319010CVs("1.0"), false, null, 1996128);
        TabDynamicDocumentFactory.LJI(c893390YuU.LJFF);
        TabDynamicDocumentFactory.LJII(c893390YuU.LJFF);
        DynamicDocument dynamicDocument = new DynamicDocument(data.LJ, c893390YuU);
        TabDynamicDocumentFactory.LJ(dynamicDocument, data.LIZLLL);
        dynamicDocument.g = new C893190YuA(data.LJ, dynamicDocument);
        C893390YuU c893390YuU2 = dynamicDocument.c;
        c893390YuU2.LJIILIIL = true;
        c893390YuU2.LJFF.remove("recommendWords");
        return dynamicDocument;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS379S0000000_21 aFLambdaS379S0000000_21, Object obj) {
        int i;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C331701Ai.LIZ) {
            int i2 = C20162913o8.LIZ;
            it.add(new C1168890gPk("SugLayoutInflateTask", new int[]{R.layout.__res_0x7f0d3094, R.layout.__res_0x7f0d309a}, 10));
            int i3 = 6;
            it.add(new C1168890gPk("GuideSearchWordLayoutInflateTask", R.layout.__res_0x7f0d3047, i3));
            SearchStartupPerfOptExperiment.LIZ.getClass();
            int iLIZLLL = SearchStartupPerfOptExperiment.LIZIZ.LIZLLL();
            if (SearchMixVideoCardLayoutInflateOptimize.LIZ()) {
                i = 2;
            } else {
                i = 0;
            }
            int i4 = iLIZLLL + i;
            if (C862290XlQ.LIZ) {
                it.add(new C1168890gPk("SearchVideoVHLayoutsPreloadTask", CollectionsKt___CollectionsKt.toIntArray(SearchInternal.LIZIZ()), i4));
            } else {
                it.add(new C1168890gPk("SearchMixVideoViewHolderLayoutsPreloadTask", CollectionsKt___CollectionsKt.toIntArray(SearchInternal.LIZ(false)), i4));
            }
            int i5 = 4;
            int i6 = 1;
            if (SearchMixVideoCardLayoutInflateOptimize.LIZ()) {
                if (C866890Xsq.LIZ) {
                    it.add(new C1168890gPk("MultiColumnLayoutsQuickPreloadTask", C867160XtH.LIZIZ(true), i3));
                } else {
                    it.add(new C1168890gPk("MultiColumnVideoCardLayoutsPreloadTask", C867160XtH.LIZIZ(false), i3));
                    it.add(new C1168890gPk("MultiColumnLayoutsPreloadTask", new int[]{R.layout.__res_0x7f0d3219, R.layout.__res_0x7f0d3186, DualColumnCoverStyleUi.LIZ(), R.layout.__res_0x7f0d3177, R.layout.__res_0x7f0d30ab}, i5));
                }
            }
            if (((Boolean) SearchCachalotInitLayoutAB.LIZ.getValue()).booleanValue() && ((Boolean) SearchCachalotInitLayoutPreloadAB.LIZ.getValue()).booleanValue()) {
                it.add(new C1168890gPk("SearchGeneralRecyclerViewRootPreloadTask", R.layout.__res_0x7f0d30f2, i6));
            }
            if (((Boolean) TopOneExpandViewLayoutPreloadAB.LIZ.getValue()).booleanValue()) {
                it.add(new C1168890gPk("TopOneExpandViewLayoutPreloadTask", R.layout.__res_0x7f0d31ea, i6));
            }
            if (((Number) SearchMixRSNative.LIZ.getValue()).intValue() == 1) {
                it.add(new C1168890gPk("RelatedSearchViewHolder", new int[]{R.layout.__res_0x7f0d3179}, i6));
                it.add(new C1168890gPk("RelatedSearchViewItem", new int[]{R.layout.__res_0x7f0d317a}, 8));
            }
            if (C210300kk.LIZ) {
                it.add(new C1168890gPk("SearchMixImageCardLayoutPreloadTask", new int[]{PhotosService.LIZIZ.getHorizonImageHolderLayoutId()}, i5));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf A[PHI: r7 r9
      0x00cf: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String) binds: [B:19:0x004d, B:37:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r9v3 java.lang.Object) = (r9v2 java.lang.Object), (r9v4 java.lang.Object) binds: [B:19:0x004d, B:37:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.AFLambdaS379S0000000_21 r21, java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS379S0000000_21.invoke$75(kotlin.jvm.internal.AFLambdaS379S0000000_21, java.lang.Object):java.lang.Object");
    }
}
