package kotlin.jvm.internal;

import X.AbstractC20837916Zi;
import X.C05PK;
import X.C0DWW;
import X.C1015880cQx;
import X.C1016000cR9;
import X.C1523060pcz;
import X.C15AT;
import X.C15F6;
import X.C15JX;
import X.C15X5;
import X.C16NF;
import X.C16ZU;
import X.C1709240uTH;
import X.C1737540vCv;
import X.C1740710vI2;
import X.C1908620zer;
import X.C1914680zod;
import X.C1914690zoe;
import X.C20527815Eb;
import X.C20536815Hn;
import X.C20537015Hp;
import X.C20611215eF;
import X.C20637415iT;
import X.C20646115js;
import X.C20690315r0;
import X.C20690415r1;
import X.C20692615rN;
import X.C207524162l;
import X.C207527162o;
import X.C20799716Kq;
import X.C20806716Ni;
import X.C20806816Nj;
import X.C20837616Zf;
import X.C21223317um;
import X.C2321981Fo1;
import X.C296280Bcd;
import X.InterfaceC2306861FBh;
import Y.ACallableS0S5000000_42;
import Y.AContinuationS0S3000100_42;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListState;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailState;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.bean.PoiCollectionList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.sdk.service.FeedPushGuideServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.link.ShortenModel;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.InteractivePushGuideHeaderContentProvider;
import com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.ugc.aweme.PrivacyFailInfoStruct;
import com.ss.ugc.aweme.PrivacyInfoStruct;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.LongRange;

/* loaded from: classes38.dex */
public class AFLambdaS401S0000000_42 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(115);
    public final int $t;

    public static AFLambdaS401S0000000_42 get$arr$(int i) {
        AFLambdaS401S0000000_42 aFLambdaS401S0000000_42 = (AFLambdaS401S0000000_42) arr$.get(i);
        if (aFLambdaS401S0000000_42 != null) {
            return aFLambdaS401S0000000_42;
        }
        arr$.compareAndSet(i, null, new AFLambdaS401S0000000_42(i));
        return (AFLambdaS401S0000000_42) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS401S0000000_42(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        FeedPushGuideServiceImpl.LIZIZ = 2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("ttlive_anchor_link_wm", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C2321981Fo1 it = (C2321981Fo1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ShortenModel it = (ShortenModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ShortenModel it = (ShortenModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        UserStruct it = (UserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        Intrinsics.checkNotNullParameter((C15F6) obj, "$this$null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20646115js it = (C20646115js) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("TeamFightPKProgressLayout", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        return Integer.valueOf(((AnchorPublishStruct) obj).getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AnchorPublishStruct anchor = (AnchorPublishStruct) obj;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return Boolean.valueOf(C1523060pcz.LIZ(anchor));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AnchorPublishStruct anchor = (AnchorPublishStruct) obj;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return Boolean.valueOf(C1523060pcz.LIZ(anchor));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C20837616Zf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C20837616Zf) it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("TeamFightPKProgressLayout", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C20837616Zf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C20837616Zf) it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C20837616Zf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C20837616Zf) it).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C16ZU) it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AnchorPublishStruct struct = (AnchorPublishStruct) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(C1523060pcz.LIZ(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TextView titleView = (TextView) obj;
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        titleView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("anchor_highlight", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        DialogFragment dialogFragment = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        dialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        DialogFragment dialogFragment = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        dialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("anchor_highlight", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("LiveRecordPreviewDialog", "report success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15AT setState = (C15AT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AT.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("LiveRecordPreviewDialog", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C1908620zer)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C1908620zer)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ALogger.e("Tab Request", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20690315r0 it = (C20690315r0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        PoiCollectResponse it = (PoiCollectResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        AnchorPublishStruct it = (AnchorPublishStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        View currentView = (View) obj;
        Intrinsics.checkNotNullParameter(currentView, "currentView");
        Object parent = currentView.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1016000cR9 it = (C1016000cR9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C16NF c16nf = new C16NF();
        c16nf.LIZ = it.LIZIZ();
        EventBusWrapper.post(c16nf);
        EventBusWrapper.post(new C296280Bcd());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1016000cR9 it = (C1016000cR9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C16NF c16nf = new C16NF();
        c16nf.LIZ = it.LIZIZ();
        EventBusWrapper.post(c16nf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = InteractivePushGuideHeaderContentProvider.LIZ;
        NoticeManager.LJIIIIZZ(0);
        PushGuideHeaderContentModel.Companion.getClass();
        return Observable.just(C20527815Eb.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "avatar_detail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(C20692615rN.LIZ().LIZIZ());
        textView.setTypeface(textView.getTypeface(), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        PoiBundle it = (PoiBundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.enterMethod = "click_collection_goods";
        it.tabName = "collection_goods";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20637415iT c20637415iT = C20637415iT.LIZ;
        Context context = it.getContext();
        int iMUnreadCount = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).getIMUnreadCount();
        c20637415iT.getClass();
        C20637415iT.LJ(iMUnreadCount, context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1709240uTH postState = (C1709240uTH) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1709240uTH.LIZIZ(postState, false, false, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1709240uTH setState = (C1709240uTH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709240uTH.LIZIZ(setState, false, false, null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ImPlaneEntranceView v = (ImPlaneEntranceView) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        DuxBadgeView duxBadgeView = v.g;
        if (duxBadgeView != null) {
            duxBadgeView.hide();
        }
        if (Intrinsics.areEqual(v.a, "homepage_profile")) {
            v.D1(ImPlaneEntranceViewManager.LJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1709240uTH postState = (C1709240uTH) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1709240uTH.LIZIZ(postState, false, false, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1709240uTH setState = (C1709240uTH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709240uTH.LIZIZ(setState, false, false, null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1709240uTH postState = (C1709240uTH) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1709240uTH.LIZIZ(postState, false, true, null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C1709240uTH postState = (C1709240uTH) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1709240uTH.LIZIZ(postState, false, false, null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20536815Hn setState = (C20536815Hn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C20536815Hn.LIZ(setState, false, false, null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20536815Hn setState = (C20536815Hn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C20536815Hn.LIZ(setState, true, false, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20536815Hn setState = (C20536815Hn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C20536815Hn.LIZ(setState, false, false, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20536815Hn setState = (C20536815Hn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C20536815Hn.LIZ(setState, false, false, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20536815Hn setState = (C20536815Hn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C20536815Hn.LIZ(setState, false, false, null, new C20537015Hp(true), 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15JX setState = (C15JX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C15JX(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C15JX setState = (C15JX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C15JX(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        Set mutable = (Set) obj;
        Intrinsics.checkNotNullParameter(mutable, "$this$mutable");
        C1737540vCv.LIZ();
        mutable.add(String.valueOf(C1740710vI2.LJI()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.isPreventDownload()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.getDownloadStatus() == 0) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        C20690315r0 it = (C20690315r0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.getAwemeType() == 68) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request failed: ");
        sb.append((Throwable) obj);
        C21223317um.LIZJ(4, "GroupComponentView", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        IPoiService execute = (IPoiService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.LLJJJJ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        IPoiService execute = (IPoiService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.LLJJJJ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C15X5.LIZ.getClass();
        C15X5.LIZLLL(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C15X5.LIZ.getClass();
        C15X5.LIZLLL(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        C15X5.LIZ.getClass();
        C15X5.LIZLLL(error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        synchronized (DeliveryGoodsDetailPrefetchDataManager.LIZLLL) {
            DeliveryGoodsDetailPrefetchDataManager.LIZJ = 2;
        }
        DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
        DeliveryGoodsDetailPrefetchDataManager.LJ("request_error", false);
        Iterator<C20806816Nj> it = DeliveryGoodsDetailPrefetchDataManager.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next();
            DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
            DeliveryGoodsDetailPrefetchDataManager.LJFF("page_struct_empty_after_request", null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        synchronized (com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZLLL) {
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZJ = 2;
        }
        com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
        com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZLLL("request_error", false);
        Iterator<C20806716Ni> it = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next();
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LJ("page_struct_empty_after_request", null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        GoodListState setState = (GoodListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new GoodListState(new ListState(new C20799716Kq(false, 0, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TagDetailState setState = (TagDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.id, true, setState.hasMore, setState.cursor, setState.mixedFeedItemList, setState.tagDetailHeadResponse, setState.productCardHasMore, setState.searchSchema, setState.isHeaderTitleReady, setState.isProductCardReady, setState.isProductCardApiFail, setState.isHeaderReady, setState.productCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TagDetailState setState = (TagDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.id, false, setState.hasMore, setState.cursor, setState.mixedFeedItemList, setState.tagDetailHeadResponse, setState.productCardHasMore, setState.searchSchema, setState.isHeaderTitleReady, setState.isProductCardReady, setState.isProductCardApiFail, setState.isHeaderReady, setState.productCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TagDetailState setState = (TagDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.id, setState.isVideoLoadingMore, setState.hasMore, setState.cursor, setState.mixedFeedItemList, setState.tagDetailHeadResponse, setState.productCardHasMore, setState.searchSchema, setState.isHeaderTitleReady, setState.isProductCardReady, true, setState.isHeaderTitleReady(), setState.productCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TagDetailState setState = (TagDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.id, setState.isVideoLoadingMore, setState.hasMore, setState.cursor, setState.mixedFeedItemList, setState.tagDetailHeadResponse, setState.productCardHasMore, setState.searchSchema, setState.isHeaderTitleReady, setState.isProductCardReady, true, setState.isHeaderTitleReady(), setState.productCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(it.getContext());
        PoiCreateInstanceImpl.LJJJJIZL().LIZJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d05dc, it, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C207524162l(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(it.getContext());
        PoiCreateInstanceImpl.LJJJJIZL().LIZJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d05dc, it, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C207524162l(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        TextView iconTv;
        ImPlaneEntranceView it = (ImPlaneEntranceView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getFirstTabId(), "homepage_profile") && (iconTv = it.getIconTv()) != null && iconTv.getVisibility() == 0) {
            it.setAlreadyShowNewMsgForProfile(true);
            Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
            it.D1(ImPlaneEntranceViewManager.LJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        String str;
        IPushPermissionGuideData iPushPermissionGuideData = (IPushPermissionGuideData) obj;
        FeedPushGuideServiceImpl feedPushGuideServiceImpl = FeedPushGuideServiceImpl.LIZ;
        FeedPushGuideServiceImpl.LJ = iPushPermissionGuideData.getGroupId();
        FeedPushGuideServiceImpl.LJFF = String.valueOf(iPushPermissionGuideData.LJFF());
        Map<String, Object> extraData = iPushPermissionGuideData.getExtraData();
        Object obj2 = null;
        if (extraData != null) {
            obj2 = extraData.get("event_type");
        }
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            str = "";
        }
        FeedPushGuideServiceImpl.LJI = str;
        iPushPermissionGuideData.getTitle();
        FeedPushGuideServiceImpl.LJII = iPushPermissionGuideData;
        FeedPushGuideServiceImpl.LIZIZ = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        VideoControl videoControl;
        PrivacyInfoStruct privacyInfoStruct;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && (privacyInfoStruct = videoControl.downloadInfo) != null && privacyInfoStruct.level == 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        int i;
        VideoControl videoControl;
        PrivacyInfoStruct privacyInfoStruct;
        PrivacyFailInfoStruct privacyFailInfoStruct;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && (privacyInfoStruct = videoControl.downloadInfo) != null && (privacyFailInfoStruct = privacyInfoStruct.failInfo) != null) {
            i = privacyFailInfoStruct.code;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        VideoControl videoControl;
        PrivacyInfoStruct privacyInfoStruct;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && (privacyInfoStruct = videoControl.downloadInfo) != null && privacyInfoStruct.level == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$87(kotlin.jvm.internal.AFLambdaS401S0000000_42 r1, java.lang.Object r2) {
        /*
            X.0eKE r2 = (X.C1088590eKE) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2.LIZJ
            if (r0 == 0) goto L22
            X.0e8V r0 = com.ss.android.ugc.aweme.share.ShareDependService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.share.ShareDependService r1 = X.C1081320e8V.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = r1.LJJIIZI(r0)
            if (r0 != 0) goto L22
            r0 = 1
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L22:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS401S0000000_42.invoke$87(kotlin.jvm.internal.AFLambdaS401S0000000_42, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        DitoPage ditoPage = ((C1914680zod) obj).LIZ;
        if (ditoPage != null) {
            DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
            DeliveryGoodsDetailPrefetchDataManager.LJIIIZ(ditoPage);
        }
        synchronized (DeliveryGoodsDetailPrefetchDataManager.LIZLLL) {
            DeliveryGoodsDetailPrefetchDataManager.LIZJ = 2;
        }
        DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
        DeliveryGoodsDetailPrefetchDataManager.LJ(null, true);
        Iterator<C20806816Nj> it = DeliveryGoodsDetailPrefetchDataManager.LIZIZ.iterator();
        while (it.hasNext()) {
            C20806816Nj next = it.next();
            DeliveryGoodsDetailPrefetchDataManager.LIZLLL(DeliveryGoodsDetailPrefetchDataManager.LIZ, next.LIZIZ, next.LIZJ, next.LIZLLL, next.LJ, System.currentTimeMillis() - next.LIZ, 32);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        com.bytedance.locallife.dito.data.DitoPage ditoPage = ((C1914690zoe) obj).LIZ;
        if (ditoPage != null) {
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LJIIIZ(ditoPage);
        }
        synchronized (com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZLLL) {
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZJ = 2;
        }
        com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
        com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZLLL(null, true);
        Iterator<C20806716Ni> it = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZIZ.iterator();
        while (it.hasNext()) {
            C20806716Ni next = it.next();
            com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager.LIZ;
            String str = next.LIZIZ;
            String str2 = next.LIZJ;
            String str3 = next.LIZLLL;
            String str4 = next.LJ;
            long jCurrentTimeMillis = System.currentTimeMillis() - next.LIZ;
            deliveryGoodsDetailPrefetchDataManager.getClass();
            Task.callInBackground(new ACallableS0S5000000_42(null, str, str2, str3, str4, 0)).continueWith(new AContinuationS0S3000100_42(jCurrentTimeMillis, str2, str, str3, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        ArrayList arrayList;
        PoiCollectionList collectionList = (PoiCollectionList) obj;
        Intrinsics.checkNotNullParameter(collectionList, "collectionList");
        List<C207527162o> items = collectionList.getItems();
        if (items != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(new C05PK(1, it.next()));
            }
        } else {
            arrayList = new ArrayList();
        }
        return TuplesKt.to(arrayList, new Payload(collectionList.getHasMore(), collectionList.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        String strCurrentShowTab;
        DuxBadgeView redTipsCountViewNew;
        ImPlaneEntranceView v = (ImPlaneEntranceView) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        String firstTabId = v.getFirstTabId();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(firstTabId, strCurrentShowTab) && (redTipsCountViewNew = v.getRedTipsCountViewNew()) != null && redTipsCountViewNew.getVisibility() == 0) {
            InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
            HomePageLeftEntranceList homePageLeftEntranceList = HomePageLeftEntranceList.HOMEPAGE_LEFT_AIRPLANE;
            HomepageGuideComponentMobHelper.LJFF(homePageLeftEntranceList.getId(), homePageLeftEntranceList.getId(), "badge_number", "", "", null, null, null, 0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        String str;
        String str2;
        IInitTaskService iInitTaskServiceInitService;
        List<C20611215eF> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (C20611215eF c20611215eF : it) {
            String str3 = c20611215eF.LIZJ;
            boolean zBooleanValue = c20611215eF.LJFF.invoke().booleanValue();
            if (zBooleanValue) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
                eventMapBuilderNewBuilder.appendParam("dot_type", "new");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_plus_yellow_dot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "mobExtensionsDialogItemShow", "(Ljava/lang/String;Z)V", "0");
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_familiar");
            if (str3 == null) {
                str = "";
            } else {
                str = str3;
            }
            eventMapBuilderNewBuilder2.appendParam("plus_type", str);
            if (zBooleanValue) {
                str2 = "yellow_dot";
            } else {
                str2 = "none";
            }
            eventMapBuilderNewBuilder2.appendParam("dot_type", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("plus_cell_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "mobExtensionsDialogItemShow", "(Ljava/lang/String;Z)V", "0");
            if (Intrinsics.areEqual(str3, "familiar_ktv")) {
                String curUserId = AccountService.LIZLLL().userService().getCurUserId();
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("enter_from", "homepage_familiar");
                eventMapBuilderNewBuilder3.appendParam("anchor_id", curUserId);
                eventMapBuilderNewBuilder3.appendParam("function_type", "co_play_ktv");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarExtensionStatistics", "mobExtensionsDialogItemShow", "(Ljava/lang/String;Z)V", "0");
            }
            if (Intrinsics.areEqual(str3, "scan") && AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan()) {
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null && (iInitTaskServiceInitService = iExternalService.initService()) != null) {
                    iInitTaskServiceInitService.init(11, "plus_entrance");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS401S0000000_42 aFLambdaS401S0000000_42, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = TradeDouDurationManager.LIZ;
        TradeDouDurationManager.LIZIZ = ((Number) it.get(1)).longValue() - ((Number) it.get(0)).longValue();
        TradeDouDurationManager.LIZJ = ((Number) it.get(2)).longValue() - ((Number) it.get(1)).longValue();
        TradeDouDurationManager.LIZLLL = ((Number) it.get(3)).longValue() - ((Number) it.get(2)).longValue();
        if (new LongRange(1L, ImSdkSlowDbOpCostLimitSettings.DEFAULT).contains(TradeDouDurationManager.LIZIZ)) {
            if (new LongRange(1L, ImSdkSlowDbOpCostLimitSettings.DEFAULT).contains(TradeDouDurationManager.LIZJ)) {
                if (new LongRange(1L, ImSdkSlowDbOpCostLimitSettings.DEFAULT).contains(TradeDouDurationManager.LIZLLL)) {
                    TradeDouDurationManager.LJ = ((Number) it.get(3)).longValue() - ((Number) it.get(0)).longValue();
                    TradeDouDurationManager.LIZ();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
