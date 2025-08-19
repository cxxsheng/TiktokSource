package kotlin.jvm.internal;

import X.AbstractC1169740gR7;
import X.AbstractC20671015nt;
import X.C0ZF3;
import X.C0ZHR;
import X.C1164420gIX;
import X.C1168710gPS;
import X.C1168740gPV;
import X.C1168750gPW;
import X.C1168760gPX;
import X.C1168780gPZ;
import X.C1168850gPg;
import X.C1169910gRO;
import X.C1172810gW4;
import X.C1175870gb0;
import X.C1181120gjT;
import X.C1190120gxz;
import X.C1200690hF2;
import X.C1202630hIA;
import X.C1203440hJT;
import X.C1203760hJz;
import X.C1205890hNQ;
import X.C1207210hPY;
import X.C1207320hPj;
import X.C1209150hSg;
import X.C1211940hXB;
import X.C1213710ha2;
import X.C1215800hdP;
import X.C1215850hdU;
import X.C1230020i0L;
import X.C1230030i0M;
import X.C1230110i0U;
import X.C1252200ia7;
import X.C1290320jZb;
import X.C1670660tT3;
import X.C1748690vUu;
import X.C20140813kZ;
import X.C20162913o8;
import X.C2360481HLn;
import X.C692702gM;
import X.InterfaceC1181330gjo;
import X.InterfaceC1204910hLq;
import X.InterfaceC1204960hLv;
import X.InterfaceC1215020hc9;
import X.InterfaceC1218390hha;
import X.InterfaceC1292220jcf;
import X.InterfaceC1304000jvf;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.tracker.LiveSingleAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayWithHaveCopyrightConfig;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsFlowMethod;
import com.ss.android.ugc.aweme.bullet.bridge.framework.LoadFeedsMethod;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfigExperiment;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.mob.SearchAppSessionHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.discover.widget.VisualSearchFeelGoodEntranceView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SearchLongBarScene;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SuggestWordStateEnum;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.hubble.feed.ab.EnableGuessTabDbclick;
import com.ss.android.ugc.aweme.hubble.feed.component.MiddlePageFeedTraitComponent;
import com.ss.android.ugc.aweme.hubble.feed.component.MiddlePageMonitorComponent;
import com.ss.android.ugc.aweme.hubble.feed.component.MobCardShowStatComponent;
import com.ss.android.ugc.aweme.hubble.feed.component.NetUIStatusComponent;
import com.ss.android.ugc.aweme.hubble.feed.component.RefreshComponent;
import com.ss.android.ugc.aweme.hubble.feed.router.OpenAwemeDetail;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interest.tab.c2.InterestC2SquareBgComponent;
import com.ss.android.ugc.aweme.interest.tab.c2.InterestMobComponent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.UpdateCacheComponent$observeFirstPagePicLoaded$1$1;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.ugc.android.cachalot.common.CachalotBusinessDataItemTypeAdapterFactory;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import defpackage.SearchAiStreamControlVM;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes20.dex */
public class AFLambdaS384S0000000_26 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(110);
    public final int $t;

    public static AFLambdaS384S0000000_26 get$arr$(int i) {
        AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = (AFLambdaS384S0000000_26) arr$.get(i);
        if (aFLambdaS384S0000000_26 != null) {
            return aFLambdaS384S0000000_26;
        }
        arr$.compareAndSet(i, null, new AFLambdaS384S0000000_26(i));
        return (AFLambdaS384S0000000_26) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS384S0000000_26(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1203760hJz.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1203760hJz.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1215850hdU(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        IBuilder iBuilder = (IBuilder) obj;
        if (iBuilder != null) {
            iBuilder.addConverterFactory(new C1290320jZb());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        IBuilder iBuilder = (IBuilder) obj;
        if (iBuilder != null) {
            iBuilder.addConverterFactory(new C1290320jZb());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new LoadFeedsMethod(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1211940hXB(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1200690hF2(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        GradientDrawable it = (GradientDrawable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setColor(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        KiwiFruitViewModel it = (KiwiFruitViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GridCommodityFruitHandler(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable th = (Throwable) obj;
        String message = th.getMessage();
        if (message != null) {
            C1181120gjT.LIZJ("SBulletPreloadHelper", message, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable th = (Throwable) obj;
        String message = th.getMessage();
        if (message != null) {
            C1181120gjT.LIZJ("SBulletPreloadHelper", message, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SearchAppSessionHelper.LIZ = 0;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1175870gb0 it = (C1175870gb0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.onPause();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        LiveSingleAction it = (LiveSingleAction) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getActionName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.onResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.onPause();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.onResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Runnable it = (Runnable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1169910gRO.LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        IBuilder iBuilder = (IBuilder) obj;
        if (iBuilder != null) {
            iBuilder.addConverterFactory(new C1290320jZb());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        VisualSearchFeelGoodEntranceView it = (VisualSearchFeelGoodEntranceView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        VisualSearchFeelGoodEntranceView it = (VisualSearchFeelGoodEntranceView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ViewGroup.LayoutParams updateViewLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateViewLayoutParams, "$this$updateViewLayoutParams");
        updateViewLayoutParams.height = ScreenUtils.getStatusBarHeight();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ViewGroup.LayoutParams updateViewLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateViewLayoutParams, "$this$updateViewLayoutParams");
        updateViewLayoutParams.height = ScreenUtils.getStatusBarHeight();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ViewGroup.LayoutParams updateViewLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateViewLayoutParams, "$this$updateViewLayoutParams");
        updateViewLayoutParams.height = ScreenUtils.getStatusBarHeight();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.fl1(SearchLongBarScene.REFRESH, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable th = (Throwable) obj;
        BehaviorSubject behaviorSubjectLIZ = EcomScreenshotPanelEditor.LIZ();
        if (behaviorSubjectLIZ != null) {
            behaviorSubjectLIZ.onError(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        BehaviorSubject behaviorSubjectLIZ = EcomScreenshotPanelEditor.LIZ();
        if (behaviorSubjectLIZ != null) {
            behaviorSubjectLIZ.onComplete();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C2CardContext it = (C2CardContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        OpenAwemeDetail.LIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            HubbleSearchLuckyImpl.isAllreadyEnterBackground = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        AbstractC20671015nt it = (AbstractC20671015nt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new LoadFeedsFlowMethod(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1215800hdP(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel it = (com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        IBuilder iBuilder = (IBuilder) obj;
        if (iBuilder != null) {
            iBuilder.addConverterFactory(new C1290320jZb());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        C1202630hIA.LIZIZ(num.intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1190120gxz it = (C1190120gxz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DeconstructEntity deconstructEntity = it.j;
        if (deconstructEntity != null) {
            it.h2(deconstructEntity, it.k);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1172810gW4.LIZLLL = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        InterfaceC1218390hha interfaceC1218390hha;
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof InterfaceC1218390hha) && (interfaceC1218390hha = (InterfaceC1218390hha) it) != null) {
            interfaceC1218390hha.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALog.e("GoodsSearchBV", "requestSuggestSearchWordFailed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        boolean zLJFF;
        int iIntValue = ((Number) obj).intValue();
        ECSearchAmbientOptAB.LIZ.getClass();
        if (ECSearchAmbientOptAB.LIZIZ) {
            zLJFF = ECSearchAmbientOptAB.LJFF(iIntValue);
        } else {
            zLJFF = false;
        }
        return Boolean.valueOf(zLJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        NetworkPartnerGroup partnerGroup;
        IBuilder iBuilder = (IBuilder) obj;
        InterfaceC1292220jcf preConnectMobNetworkPartner = CommerceService.createICommerceServicebyMonsterPlugin(false).getPreConnectMobNetworkPartner();
        if (preConnectMobNetworkPartner != null && iBuilder != null && (partnerGroup = iBuilder.getPartnerGroup()) != null) {
            partnerGroup.LIZ(preConnectMobNetworkPartner);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        ChunkMetrics it = (ChunkMetrics) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZIZ);
        sb.append('#');
        sb.append(it.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        map.remove("recommend_word_id");
        map.remove("recommend_word_session_id");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1252200ia7 threadPoolSnapshot = (C1252200ia7) obj;
        Intrinsics.checkNotNullParameter(threadPoolSnapshot, "threadPoolSnapshot");
        String json = GsonUtil.toJson(threadPoolSnapshot);
        EnsureManager.ensureNotReachHere(json);
        Intrinsics.checkNotNull(json);
        CachalotALog.LIZJ("ChunkStreamNetworkCore", json, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1252200ia7 threadPoolSnapshot = (C1252200ia7) obj;
        Intrinsics.checkNotNullParameter(threadPoolSnapshot, "threadPoolSnapshot");
        String json = GsonUtil.toJson(threadPoolSnapshot);
        EnsureManager.ensureNotReachHere(json);
        Intrinsics.checkNotNull(json);
        CachalotALog.LIZJ("ChunkStreamNetworkCoreNew", json, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HostServiceUtilsKt.LJIIIIZZ().e("GoodsSearchBV", "requestSuggestSearchWordFailed", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        SearchLongBarViewModel viewModel = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.gl1(SuggestWordStateEnum.DISABLE, viewModel.f, null, viewModel.Yk1(), null, null, null, "disabled");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String desc = (String) obj;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            DuxToast.showToast(topActivity, desc, (Drawable) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1230020i0L components = (C1230020i0L) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        components.LIZ(new InterestC2SquareBgComponent());
        components.LIZ(new InterestMobComponent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!C1670660tT3.LIZ(it.getAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAweme().getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!C1670660tT3.LIZ(it.getAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAweme().getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CrashlyticsWrapper.log("SearchAiRouterInterceptor", StackTraceUtils.getStackTraceString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CrashlyticsWrapper.log("SearchAiRouterInterceptor", StackTraceUtils.getStackTraceString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        if (C1203760hJz.LJIIIZ(null, ((C1203440hJT) obj).LIZIZ)) {
            C1203760hJz.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        SearchAiViewModel it = (SearchAiViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        it.N = "ai_chat";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String cardTypeName;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(cardTypeName, "ai_vision_question"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        return Boolean.valueOf(!AnswerUtilsKt.LJIIJJI(struct));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CrashlyticsWrapper.log("SearchInterceptor", StackTraceUtils.getStackTraceString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.add(new C1168710gPS());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.add(new C1168750gPW());
        it.add(new C1168740gPV());
        it.add(new C1168760gPX());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1172810gW4.LJ = System.currentTimeMillis();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("duration", C1172810gW4.LJ - C1172810gW4.LIZJ);
            eventMapBuilder.appendParam("type", C1172810gW4.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("first_asr_ready", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onFirstAsrReady", "()V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        boolean z;
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (Intrinsics.areEqual(entry.getKey(), "chatbotPendent")) {
            MarketingLynxService marketingLynxService = (MarketingLynxService) entry.getValue();
            if (marketingLynxService != null) {
                marketingLynxService.release();
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String string;
        CharSequence text;
        TextView textView = (TextView) obj;
        StringBuilder sb = StringBuilderCache.get();
        if (textView != null && (text = textView.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append("-0");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String string;
        CharSequence text;
        TextView textView = (TextView) obj;
        StringBuilder sb = StringBuilderCache.get();
        if (textView != null && (text = textView.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append("-0");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String str;
        SearchVTagInfo searchVTagInfo;
        C1213710ha2 c1213710ha2 = (C1213710ha2) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resultSubject 发送成功 ");
        Bitmap bitmap = null;
        if (c1213710ha2 != null && (searchVTagInfo = c1213710ha2.LIZ) != null) {
            str = searchVTagInfo.tagName;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(' ');
        if (c1213710ha2 != null) {
            bitmap = c1213710ha2.LIZIZ;
        }
        sb.append(bitmap);
        StringBuilderCache.release(sb);
        BehaviorSubject behaviorSubjectLIZ = EcomScreenshotPanelEditor.LIZ();
        if (behaviorSubjectLIZ != null) {
            behaviorSubjectLIZ.onNext(c1213710ha2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!BgPlayWithHaveCopyrightConfig.LIZ() && (it instanceof ListenFeedCompilationItem)) {
            return Boolean.FALSE;
        }
        Aweme aweme = it.getAweme();
        return Boolean.valueOf(!C1670660tT3.LIZ(aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String aid;
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ListenFeedCompilationItem) {
            aid = ((ListenFeedCompilationItem) it).f10978m.getMixId();
        } else {
            aid = it.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
        }
        Intrinsics.checkNotNull(aid);
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!BgPlayWithHaveCopyrightConfig.LIZ() && (it instanceof ListenFeedCompilationItem)) {
            return Boolean.FALSE;
        }
        Aweme aweme = it.getAweme();
        return Boolean.valueOf(!C1670660tT3.LIZ(aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String aid;
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ListenFeedCompilationItem) {
            aid = ((ListenFeedCompilationItem) it).f10978m.getMixId();
        } else {
            aid = it.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
        }
        Intrinsics.checkNotNull(aid);
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!BgPlayWithHaveCopyrightConfig.LIZ() && (it instanceof ListenFeedCompilationItem)) {
            return Boolean.FALSE;
        }
        Aweme aweme = it.getAweme();
        return Boolean.valueOf(!C1670660tT3.LIZ(aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String aid;
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ListenFeedCompilationItem) {
            aid = ((ListenFeedCompilationItem) it).f10978m.getMixId();
        } else {
            aid = it.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
        }
        Intrinsics.checkNotNull(aid);
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!BgPlayWithHaveCopyrightConfig.LIZ() && (it instanceof ListenFeedCompilationItem)) {
            return Boolean.FALSE;
        }
        Aweme aweme = it.getAweme();
        return Boolean.valueOf(!C1670660tT3.LIZ(aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String aid;
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ListenFeedCompilationItem) {
            aid = ((ListenFeedCompilationItem) it).f10978m.getMixId();
        } else {
            aid = it.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
        }
        Intrinsics.checkNotNull(aid);
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!BgPlayWithHaveCopyrightConfig.LIZ() && (it instanceof ListenFeedCompilationItem)) {
            return Boolean.FALSE;
        }
        Aweme aweme = it.getAweme();
        return Boolean.valueOf(!C1670660tT3.LIZ(aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String aid;
        C20140813kZ it = (C20140813kZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ListenFeedCompilationItem) {
            aid = ((ListenFeedCompilationItem) it).f10978m.getMixId();
        } else {
            aid = it.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
        }
        Intrinsics.checkNotNull(aid);
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1230110i0U event = (C1230110i0U) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1230030i0M.LIZ[event.LIZIZ.ordinal()] == 1 && event.LIZJ != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UpdateCacheComponent$observeFirstPagePicLoaded$1$1(event, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("相机服务加载失败，");
        sb.append(it.getMessage());
        C2360481HLn.LIZ(StringBuilderCache.release(sb), AFLambdaS411S0000000_51.get$arr$(102)).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("相机服务加载失败，");
        sb.append(it.getMessage());
        C2360481HLn.LIZ(StringBuilderCache.release(sb), AFLambdaS411S0000000_51.get$arr$(103)).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("相机服务加载失败，");
        sb.append(it.getMessage());
        C2360481HLn.LIZ(StringBuilderCache.release(sb), AFLambdaS411S0000000_51.get$arr$(113)).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        SearchAiStreamControlVM streamControlVM = (SearchAiStreamControlVM) obj;
        Intrinsics.checkNotNullParameter(streamControlVM, "streamControlVM");
        Iterator<T> it = streamControlVM.LIZ.LIZJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1204910hLq) it.next()).LIZJ(streamControlVM);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        boolean z;
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (Intrinsics.areEqual(entry.getKey(), "chatbotPendent")) {
            MarketingLynxService marketingLynxService = (MarketingLynxService) entry.getValue();
            if (marketingLynxService != null) {
                marketingLynxService.release();
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.add(new AbstractC1169740gR7<Unit>() { // from class: X.0gPf
            @Override // X.InterfaceCallableC1169830gRG
            public final String id() {
                return "SearchCachalotCardsRegisterTask";
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final When LIZIZ() {
                return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final ThreadType thread() {
                return ThreadType.BACKGROUND;
            }

            @Override // X.AbstractC1169740gR7
            public final Unit LJFF() {
                ServiceManager.get();
                MonsterSingleTon.com_ss_ugc_android_cachalot_core_renderpipeline_CachalotCard$IFactory(true);
                return Unit.INSTANCE;
            }
        });
        it.add(new C1168850gPg("SearchCachalotContainerLayoutInflateTask", R.layout.__res_0x7f0d1f7f, true));
        it.add(new AbstractC1169740gR7<C0ZF3>() { // from class: X.0gPY
            @Override // X.InterfaceCallableC1169830gRG
            public final String id() {
                return "SearchCachalotInitTask";
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final When LIZIZ() {
                return When.SEARCH_PAGE_BOOT_START;
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final ThreadType thread() {
                return ThreadType.BACKGROUND;
            }

            @Override // X.AbstractC1169740gR7
            public final C0ZF3 LJFF() {
                InterfaceC1168880gPj interfaceC1168880gPj;
                Activity activity;
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "qqq#CachalotContainerTask");
                }
                try {
                    C1168910gPm c1168910gPm = this.a;
                    if (c1168910gPm != null && (interfaceC1168880gPj = c1168910gPm.LIZ) != null && (activity = interfaceC1168880gPj.getActivity()) != null) {
                        return CachalotExtendsKt.LIZIZ(C900620ZEr.LIZ, "search_middle_page", activity);
                    }
                    throw new RuntimeException("Task context is null.");
                } finally {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "qqq#CachalotContainerTask");
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        WeakReference<Activity> weakReferenceRemoveFirst;
        LinkedList<WeakReference<Activity>> linkedList = SearchResultActivityStack.LIZ;
        Activity activity = ((C692702gM) obj).LIZ;
        if (activity != null) {
            if (activity instanceof InterfaceC1181330gjo) {
                if (SearchResultActivityStack.LIZJ >= SearchResultActivityStack.LIZIZ) {
                    LinkedList<WeakReference<Activity>> linkedList2 = SearchResultActivityStack.LIZ;
                    if (!linkedList2.isEmpty() && (weakReferenceRemoveFirst = linkedList2.removeFirst()) != null && weakReferenceRemoveFirst.get() != null) {
                        Activity activity2 = weakReferenceRemoveFirst.get();
                        Intrinsics.checkNotNull(activity2);
                        activity2.finish();
                        if (activity2 instanceof InterfaceC1181330gjo) {
                            SearchResultActivityStack.LIZJ--;
                        }
                    }
                    while (true) {
                        LinkedList<WeakReference<Activity>> linkedList3 = SearchResultActivityStack.LIZ;
                        if (linkedList3.isEmpty()) {
                            break;
                        }
                        Reference reference = (Reference) CollectionsKt___CollectionsKt.first((List) linkedList3);
                        if (reference.get() != null) {
                            Activity activity3 = (Activity) reference.get();
                            if (activity3 instanceof InterfaceC1181330gjo) {
                                ((InterfaceC1181330gjo) activity3).F3();
                                break;
                            }
                            Intrinsics.checkNotNull(activity3);
                            activity3.finish();
                            linkedList3.removeFirst();
                        }
                    }
                }
                SearchResultActivityStack.LIZJ++;
            }
            SearchResultActivityStack.LIZ.offer(new WeakReference<>(activity));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Activity activity = (Activity) obj;
        LinkedList<WeakReference<Activity>> linkedList = SearchResultActivityStack.LIZ;
        if (activity != null) {
            Iterator<WeakReference<Activity>> it = SearchResultActivityStack.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<Activity> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                WeakReference<Activity> weakReference = next;
                if (Intrinsics.areEqual(weakReference.get(), activity)) {
                    SearchResultActivityStack.LIZ.remove(weakReference);
                    if (activity instanceof InterfaceC1181330gjo) {
                        SearchResultActivityStack.LIZJ--;
                    }
                }
            }
            if (SearchResultActivityStack.LIZ.isEmpty()) {
                Disposable disposable = SearchResultActivityStack.LIZLLL;
                if (disposable != null) {
                    disposable.dispose();
                }
                SearchResultActivityStack.LIZLLL = null;
                Disposable disposable2 = SearchResultActivityStack.LJ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                SearchResultActivityStack.LJ = null;
                Lazy lazy = SearchPerformanceHelper.LIZ;
                if (Nita.INSTANCE.hasNitaView("search_video_card_layout")) {
                    Nita.LJIIZILJ("search_video_card_layout");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1230020i0L components = (C1230020i0L) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        Lazy lazy = EnableGuessTabDbclick.LIZ;
        if (((Boolean) EnableGuessTabDbclick.LIZ.getValue()).booleanValue()) {
            components.LIZ(new RefreshComponent());
        }
        components.LIZ(new MobCardShowStatComponent());
        components.LIZ(new NetUIStatusComponent());
        components.LIZ(new MiddlePageMonitorComponent());
        components.LIZ(new MiddlePageFeedTraitComponent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        Object data;
        InterfaceC1204960hLv interfaceC1204960hLv;
        C1207320hPj c1207320hPj;
        Integer needSaveHistory;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isLeafNodeNew()) {
            return Boolean.TRUE;
        }
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        Object data2 = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof InterfaceC1204960hLv) {
            interfaceC1204960hLv = (InterfaceC1204960hLv) data;
        } else {
            interfaceC1204960hLv = null;
        }
        boolean z = true;
        if (interfaceC1204960hLv == null || !interfaceC1204960hLv.needSaveHistory()) {
            BusinessDataItem businessDataItem2 = it.getBusinessDataItem();
            if (businessDataItem2 != null) {
                data2 = businessDataItem2.getData();
            }
            if (!(data2 instanceof C1207320hPj) || (c1207320hPj = (C1207320hPj) data2) == null || (needSaveHistory = c1207320hPj.getNeedSaveHistory()) == null || needSaveHistory.intValue() != 1) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        C1207210hPY c1207210hPY;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        BusinessDataItem businessDataItem = struct.getBusinessDataItem();
        Object data = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        }
        if ((data instanceof C1207210hPY) && (c1207210hPY = (C1207210hPY) data) != null) {
            if (C1748690vUu.LIZIZ(c1207210hPY.LIZJ())) {
                c1207210hPY.LJ().LIZIZ();
            } else {
                List<C1205890hNQ> listLJFF = c1207210hPY.LJFF();
                ListIterator<C1205890hNQ> listIterator = listLJFF.listIterator(listLJFF.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    C1205890hNQ c1205890hNQPrevious = listIterator.previous();
                    C1209150hSg c1209150hSgLIZ = c1205890hNQPrevious.LIZ();
                    if (c1209150hSgLIZ != null && Intrinsics.areEqual(c1209150hSgLIZ.LJIIJ(), Boolean.TRUE)) {
                        if (c1205890hNQPrevious != null) {
                            c1207210hPY.LJ().LIZIZ();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        String strRelease;
        SelectItemStatus it = (SelectItemStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String postscriptText = it.getPostscriptText();
        if (postscriptText != null && !StringsKt__StringsKt.isBlank(postscriptText)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" (");
            sb.append(it.getPostscriptText());
            sb.append(')');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(it.getText());
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS384S0000000_26 aFLambdaS384S0000000_26, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.add(new AbstractC1169740gR7<Unit>() { // from class: X.0gPd
            @Override // X.InterfaceCallableC1169830gRG
            public final String id() {
                return "SearchResultActivityTask";
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final When LIZIZ() {
                return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final ThreadType thread() {
                return ThreadType.BACKGROUND;
            }

            @Override // X.AbstractC1169740gR7
            public final Unit LJFF() {
                new CachalotBusinessDataItemTypeAdapterFactory();
                try {
                    new SearchResultActivity();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.tas.sea253", "int1cal", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Unit.INSTANCE;
            }
        });
        int i = C20162913o8.LIZ;
        it.add(new C1168850gPg("SearchResultActivityLayoutInflateTask", R.layout.__res_0x7f0d2ec1, false));
        it.add(new C1168850gPg("SearchResultFragmentLayoutInflateTask", R.layout.__res_0x7f0d2ff6, false));
        if (SearchInputBarAiConfig.LIZ().getOptInflate()) {
            if (SearchInputBarAiConfig.LIZ().getEnable()) {
                it.add(new C1168850gPg() { // from class: X.0gPa
                    @Override // X.C1168890gPk, X.AbstractC1169740gR7
                    public final /* bridge */ /* synthetic */ Unit LJFF() {
                        LJI();
                        return Unit.INSTANCE;
                    }

                    @Override // X.C1168890gPk
                    public final void LJI() {
                        Activity activity;
                        InterfaceC1168880gPj interfaceC1168880gPj;
                        C1168910gPm c1168910gPm = this.a;
                        if (c1168910gPm != null && (interfaceC1168880gPj = c1168910gPm.LIZ) != null) {
                            activity = interfaceC1168880gPj.getActivity();
                        } else {
                            activity = null;
                        }
                        if (!C1168140gOX.LJIIJ(activity)) {
                            super.LJI();
                        }
                    }
                });
                it.add(new C1168850gPg() { // from class: X.0gPb
                    @Override // X.C1168890gPk, X.AbstractC1169740gR7
                    public final /* bridge */ /* synthetic */ Unit LJFF() {
                        LJI();
                        return Unit.INSTANCE;
                    }

                    @Override // X.C1168890gPk
                    public final void LJI() {
                        Activity activity;
                        InterfaceC1168880gPj interfaceC1168880gPj;
                        C1168910gPm c1168910gPm = this.a;
                        if (c1168910gPm != null && (interfaceC1168880gPj = c1168910gPm.LIZ) != null) {
                            activity = interfaceC1168880gPj.getActivity();
                        } else {
                            activity = null;
                        }
                        if (C1168140gOX.LJIIJ(activity)) {
                            super.LJI();
                        }
                    }
                });
            } else {
                it.add(new C1168850gPg("SearchResultFragmentInputLayoutInflateTask", R.layout.__res_0x7f0d2fa3, false));
            }
        } else if (!SearchInputBarAiConfig.LIZ().getEnable()) {
            it.add(new C1168850gPg("SearchResultFragmentInputLayoutInflateTask", R.layout.__res_0x7f0d2fa3, false));
        }
        it.add(new C1168850gPg("SearchIntermediateFragmentLayoutInflateTask", R.layout.__res_0x7f0d3009, false));
        it.add(new C1168850gPg("SearchIntermediateFragmentContainerInflateTask", R.layout.__res_0x7f0d2ff3, false));
        it.add(new C1168850gPg("search_input_container_style_strong", R.layout.__res_0x7f0d3028, false));
        it.add(new C1168850gPg("search_input_container_style_weak", R.layout.__res_0x7f0d3029, false));
        it.add(new C1168780gPZ());
        it.add(new AbstractC1169740gR7<SearchTemplatePreloadConfig>() { // from class: X.0gIe
            @Override // X.InterfaceCallableC1169830gRG
            public final String id() {
                return "SearchTemplatePreloadConfigTask";
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final When LIZIZ() {
                return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final ThreadType thread() {
                return ThreadType.BACKGROUND;
            }

            @Override // X.AbstractC1169740gR7
            public final SearchTemplatePreloadConfig LJFF() {
                return SearchTemplatePreloadConfigExperiment.LIZ();
            }
        });
        it.add(new AbstractC1169740gR7<List<? extends TabFeedModel>>() { // from class: X.0gPc
            @Override // X.InterfaceCallableC1169830gRG
            public final String id() {
                return "SearchTabConfigSettingsTask";
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final When LIZIZ() {
                return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final ThreadType thread() {
                return ThreadType.BACKGROUND;
            }

            @Override // X.AbstractC1169740gR7
            public final List<? extends TabFeedModel> LJFF() {
                C1170340gS5.LIZ.getClass();
                return C1170340gS5.LIZIZ();
            }
        });
        it.add(new AbstractC1169740gR7<List<? extends C0ZHR>>() { // from class: X.0gPe
            @Override // X.InterfaceCallableC1169830gRG
            public final String id() {
                return "SearchCloudTabConfigSettingsTask";
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final When LIZIZ() {
                return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
            }

            @Override // X.InterfaceCallableC1169830gRG
            public final ThreadType thread() {
                return ThreadType.BACKGROUND;
            }

            @Override // X.AbstractC1169740gR7
            public final List<? extends C0ZHR> LJFF() {
                return SearchCloudTabConfigSettings.LIZIZ();
            }
        });
        it.add(new C1164420gIX());
        return Unit.INSTANCE;
    }
}
