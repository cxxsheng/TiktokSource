package kotlin.jvm.internal;

import O.O;
import X.AbstractViewOnClickListenerC600230NZi;
import X.C0N4J;
import X.C0N5J;
import X.C0N5K;
import X.C0N5N;
import X.C0NFS;
import X.C0NFX;
import X.C337620D5h;
import X.C357840Dtj;
import X.C583200MnL;
import X.C585240Mqd;
import X.C586480Msd;
import X.C587350Mu2;
import X.C588570Mw0;
import X.C589700Mxp;
import X.C589820My1;
import X.C590830Mze;
import X.C591350N1e;
import X.C591760N2t;
import X.C591970N3o;
import X.C593550N9q;
import X.C622230OLy;
import X.InterfaceC583250MnQ;
import X.InterfaceC586110Ms2;
import X.InterfaceC622650ONo;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.xelement.ecomlive.ECLynxLiveView;
import com.bytedance.android.ec.hybrid.xelement.ecomlive.ECLynxLiveView$setStreamData$1$1$1;
import com.bytedance.android.ec.sdk.helper.DLog;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent;
import com.bytedance.android.shopping.api.mall.IECMallHomepageService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.ItemAnimationController;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.Coupon4Activity;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.BadgeStorageStruct;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import com.bytedance.android.shopping.store.lifecycle.ResPreloadConfig;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.android.window.shop.holder.factory.WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowTagListElementPresenter;
import com.bytedance.commerce.base.bundle.BundleUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS190S1100000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ECHybridNetworkTask eCHybridNetworkTask, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCHybridNetworkTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ECLynxLiveView eCLynxLiveView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCLynxLiveView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(PromotionCardImageComponent promotionCardImageComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = promotionCardImageComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ECMallFeed eCMallFeed, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFeed;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(MallDeliveryMonitor mallDeliveryMonitor, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mallDeliveryMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(DataEngineWrapper dataEngineWrapper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = dataEngineWrapper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ResPreloadConfig resPreloadConfig, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = resPreloadConfig;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ECWindowInnerFlowTagListElementPresenter eCWindowInnerFlowTagListElementPresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowInnerFlowTagListElementPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS190S1100000_14(String str, String str2, C587350Mu2<String> c587350Mu2) {
        super(0);
        this.$t = c587350Mu2;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(String str, LiveRoomParams liveRoomParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = liveRoomParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(String str, ECHybridListItemVO eCHybridListItemVO, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCHybridListItemVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(String str, IECNativeDataEngine iECNativeDataEngine, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = iECNativeDataEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(String str, Long l, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS190S1100000_14(String str, String str2, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS190S1100000_14(Ref.ObjectRef objectRef, Ref.ObjectRef<ItemAnimationController.ChannelSwiperStorageStruct> objectRef2, String str) {
        super(0);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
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
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ((ECMallFragment) aLambdaS190S1100000_14.l1).d.LJIIIZ(aLambdaS190S1100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ((ECMallFragment) aLambdaS190S1100000_14.l1).d.LJIIIZ(aLambdaS190S1100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ((ECMallFragment) aLambdaS190S1100000_14.l1).d.LJIIIZ(aLambdaS190S1100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ECToast.INSTANCE.showToast((Context) aLambdaS190S1100000_14.l1, aLambdaS190S1100000_14.s0, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$33(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        return ((WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1) aLambdaS190S1100000_14.l1).LIZ(aLambdaS190S1100000_14.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        InterfaceC622650ONo interfaceC622650ONo = ((PromotionCardImageComponent) aLambdaS190S1100000_14.l1).b;
        if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJI(aLambdaS190S1100000_14.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        InterfaceC622650ONo interfaceC622650ONo = ((PromotionCardImageComponent) aLambdaS190S1100000_14.l1).b;
        if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJ(aLambdaS190S1100000_14.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ((Ref.ObjectRef) aLambdaS190S1100000_14.l1).element = GsonProtectorUtils.fromJson(C591350N1e.LIZJ(), aLambdaS190S1100000_14.s0, ItemAnimationController.ChannelSwiperStorageStruct.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ((Ref.ObjectRef) aLambdaS190S1100000_14.l1).element = GsonProtectorUtils.fromJson(C591350N1e.LIZJ(), aLambdaS190S1100000_14.s0, BadgeStorageStruct.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        Application application;
        Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            application.registerActivityLifecycleCallbacks(new MallDeliveryMonitor.MallDeliveryLifecycleCallback((MallDeliveryMonitor) aLambdaS190S1100000_14.l1, aLambdaS190S1100000_14.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        int iLIZIZ;
        ECNAMallCardExtra eCNAMallCardExtra = (ECNAMallCardExtra) C591350N1e.LIZIZ(aLambdaS190S1100000_14.s0, ECNAMallCardExtra.class);
        if (eCNAMallCardExtra != null) {
            iLIZIZ = C585240Mqd.LIZIZ(eCNAMallCardExtra, Priority.IMMEDIATE, (C587350Mu2) aLambdaS190S1100000_14.l1, true);
        } else {
            iLIZIZ = 0;
        }
        return Integer.valueOf(iLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS190S1100000_14.l1).getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.handleObjectfit(aLambdaS190S1100000_14.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS190S1100000_14.l1).getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.switchResolution(aLambdaS190S1100000_14.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ECHybridNetworkTask.CallbackList callbackListLIZIZ = ((ECHybridNetworkTask) aLambdaS190S1100000_14.l1).LIZIZ();
        String str = ((ECHybridNetworkTask) aLambdaS190S1100000_14.l1).LIZ;
        String str2 = aLambdaS190S1100000_14.s0;
        Intrinsics.checkNotNull(str2);
        ECHybridNetworkTask eCHybridNetworkTask = (ECHybridNetworkTask) aLambdaS190S1100000_14.l1;
        callbackListLIZIZ.LIZJ(eCHybridNetworkTask.LIZIZ, str, str2, eCHybridNetworkTask.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ECHybridNetworkTask.CallbackList callbackListLIZIZ = ((ECHybridNetworkTask) aLambdaS190S1100000_14.l1).LIZIZ();
        String str = ((ECHybridNetworkTask) aLambdaS190S1100000_14.l1).LIZ;
        String str2 = aLambdaS190S1100000_14.s0;
        Intrinsics.checkNotNull(str2);
        ECHybridNetworkTask eCHybridNetworkTask = (ECHybridNetworkTask) aLambdaS190S1100000_14.l1;
        callbackListLIZIZ.LIZJ(eCHybridNetworkTask.LIZIZ, str, str2, eCHybridNetworkTask.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        DLog dLog = DLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecomLiveParams：");
        sb.append(aLambdaS190S1100000_14.s0);
        sb.append("，bundle：");
        sb.append(BtmExtKt.toJSONObject(BundleUtilKt.get__map((Bundle) aLambdaS190S1100000_14.l1)));
        dLog.d("hookECOMLiveParams", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        CopyOnWriteArraySet<InterfaceC583250MnQ> copyOnWriteArraySet;
        Lazy<String> lazy = ECMallHomepageService.LJIIIZ;
        ECMallFragment homepage = (ECMallFragment) aLambdaS190S1100000_14.l1;
        String flag = aLambdaS190S1100000_14.s0;
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(flag, "flag");
        ECMallHomepageService eCMallHomepageServiceLIZ = C583200MnL.LIZ(homepage);
        if (eCMallHomepageServiceLIZ != null && (copyOnWriteArraySet = eCMallHomepageServiceLIZ.LIZJ) != null) {
            Iterator<InterfaceC583250MnQ> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZ(flag);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS190S1100000_14.s0);
        sb.append('_');
        sb.append(((ECHybridListItemVO) aLambdaS190S1100000_14.l1).getItemType());
        sb.append('_');
        sb.append(((ECHybridListItemVO) aLambdaS190S1100000_14.l1).getItemId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPageCardEvent, eventName = ");
        sb.append(aLambdaS190S1100000_14.s0);
        sb.append(" , params =");
        sb.append(ToolsKt.LJJIIZ((Map) aLambdaS190S1100000_14.l1));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIILLIIL = true;
        HomePageDTO homePageDTO = ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ;
        if (homePageDTO == null) {
            homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), aLambdaS190S1100000_14.s0, HomePageDTO.class);
        }
        ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ = homePageDTO;
        DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS190S1100000_14.l1;
        Intrinsics.checkNotNull(homePageDTO);
        dataEngineWrapper.LJJIJL(homePageDTO, true);
        ECHybridDataEngine eCHybridDataEngine = ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.LJIILLIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        List<String> matchValue = ((ResPreloadConfig) aLambdaS190S1100000_14.l1).getMatchValue(aLambdaS190S1100000_14.s0);
        if (matchValue != null) {
            for (String str : matchValue) {
                ECLiveHybridUtil.INSTANCE.getClass();
                ECLiveHybridUtil.LJFF(str, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        String str = aLambdaS190S1100000_14.s0;
        if (str != null && str.length() > 0) {
            IECNativeDataEngine iECNativeDataEngine = (IECNativeDataEngine) aLambdaS190S1100000_14.l1;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", str);
            C593550N9q.LIZ(linkedHashMap);
            iECNativeDataEngine.LIZ(linkedHashMap);
            MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
            MixedMallPreloadUtil.LJIIZILJ = str;
        }
        ((IECNativeDataEngine) aLambdaS190S1100000_14.l1).LJIILL(false, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS190S1100000_14.l1).getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.setPoster(aLambdaS190S1100000_14.s0);
        }
        IECLiveBoxView iECLiveBoxView2 = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS190S1100000_14.l1).getView();
        if (iECLiveBoxView2 != null) {
            IECLiveBoxView.handlePoster$default(iECLiveBoxView2, false, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS190S1100000_14.l1).getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.setStreamData(aLambdaS190S1100000_14.s0);
        }
        IECLiveBoxView iECLiveBoxView2 = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS190S1100000_14.l1).getView();
        if (iECLiveBoxView2 != null) {
            iECLiveBoxView2.stream(new ECLynxLiveView$setStreamData$1$1$1((ECLynxLiveView) aLambdaS190S1100000_14.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bcm chian Error,Message:");
        sb.append(((Exception) aLambdaS190S1100000_14.l1).getMessage());
        sb.append(",path:");
        sb.append(aLambdaS190S1100000_14.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        Map mapLJFF;
        String string;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = ((LivePromotionCardV2) aLambdaS190S1100000_14.l1).g.LIZIZ();
        String str = aLambdaS190S1100000_14.s0;
        LivePromotionCardV2 livePromotionCardV2 = livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LIZ;
        PromotionParams promotionParams = livePromotionCardV2.c;
        if (promotionParams != null && (mapLJFF = livePromotionCardV2.a.LJIIIZ.LJFF(promotionParams, str)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLJFF.size()));
            for (Map.Entry entry : mapLJFF.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null || (string = value.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(key, string);
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS190S1100000_14 aLambdaS190S1100000_14) throws JSONException {
        int i;
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS190S1100000_14.l1;
        String str = aLambdaS190S1100000_14.s0;
        if (eCMallFeed.LJJIL != null) {
            List<C586480Msd> listLJIILL = eCMallFeed.LJJJJLL.LJIILL();
            Object obj = null;
            if (listLJIILL == null) {
                eCMallFeed.onSlideEvent(null, str);
            } else {
                Iterator<T> it = listLJIILL.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i2 = ((C586480Msd) next).LIZ;
                    Integer num = eCMallFeed.LJJJJJ;
                    if (num != null && i2 == num.intValue()) {
                        obj = next;
                        break;
                    }
                }
                C586480Msd c586480Msd = (C586480Msd) obj;
                if (c586480Msd != null) {
                    if (Intrinsics.areEqual(str, "next")) {
                        i = c586480Msd.LIZJ + 1;
                    } else {
                        i = c586480Msd.LIZJ - 1;
                    }
                    if (i >= 0 && i < listLJIILL.size()) {
                        eCMallFeed.LJJJLZIJ(str, listLJIILL.get(i), true);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        if (Intrinsics.areEqual(aLambdaS190S1100000_14.s0, NativeMallGeckoHelper.LIZ.LIZIZ())) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFS c0nfs = C0NFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECMallGeckoChangedListener#onClean(), channel = ");
            sb.append(aLambdaS190S1100000_14.s0);
            sb.append(", version = ");
            sb.append((Long) aLambdaS190S1100000_14.l1);
            ECMallLogUtil.LIZ(c0nfs, StringBuilderCache.release(sb));
            ECHybridExtensionsKt.LIZIZ(new ALambdaS845S0100000_14((Long) aLambdaS190S1100000_14.l1, 343));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        if (Intrinsics.areEqual(aLambdaS190S1100000_14.s0, NativeMallGeckoHelper.LIZ.LIZIZ())) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFS c0nfs = C0NFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECMallGeckoChangedListener#onUpdateSuccess(), channel = ");
            sb.append(aLambdaS190S1100000_14.s0);
            sb.append(", version = ");
            sb.append((Long) aLambdaS190S1100000_14.l1);
            ECMallLogUtil.LIZ(c0nfs, StringBuilderCache.release(sb));
            ECHybridExtensionsKt.LIZIZ(AFLambdaS311S0000000_14.get$arr$(330));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        HomePageBffDTO bff;
        HomePageBffDTO bff2;
        ECHybridListDTO feed;
        HomePageBffDTO bff3;
        BffBizInfo bizInfo;
        Lazy lazy = ECMallLogUtil.LIZ;
        C588570Mw0 c588570Mw0 = C588570Mw0.LIZIZ;
        ECMallLogUtil.LIZLLL(c588570Mw0, "json parse start");
        ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIILLIIL = true;
        ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), aLambdaS190S1100000_14.s0, HomePageDTO.class);
        HomePageDTO homePageDTO = ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ;
        if (homePageDTO != null && (bff = homePageDTO.getBff()) != null) {
            HomePageDTO homePageDTO2 = ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ;
            ECHybridListVO eCHybridListVOLIZLLL = null;
            ecSceneId = null;
            ecSceneId = null;
            String ecSceneId = null;
            eCHybridListVOLIZLLL = null;
            eCHybridListVOLIZLLL = null;
            if (homePageDTO2 != null && (bff2 = homePageDTO2.getBff()) != null && (feed = bff2.getFeed()) != null) {
                DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS190S1100000_14.l1;
                ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                HomePageDTO homePageDTO3 = dataEngineWrapper.LJIIZILJ;
                if (homePageDTO3 != null && (bff3 = homePageDTO3.getBff()) != null && (bizInfo = bff3.getBizInfo()) != null) {
                    ecSceneId = bizInfo.getEcSceneId();
                }
                C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                companion.getClass();
                eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(feed, false, c589820My1);
            }
            bff.setFeedVO(eCHybridListVOLIZLLL);
        }
        ECMallLogUtil.LIZLLL(c588570Mw0, "json parse end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        Unit unit;
        IDataResolver iDataResolver;
        ECLynxCardHolder eCLynxCardHolder = (ECLynxCardHolder) aLambdaS190S1100000_14.l1;
        String str = aLambdaS190S1100000_14.s0;
        try {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C591970N3o.LIZIZ, O.C("ECLynxCardHolder#onLoadFailed(), remove card from list, schema = ", eCLynxCardHolder.z.LIZIZ, ", msg = ", str));
            AbilityManager abilityManager = eCLynxCardHolder.getAbilityManager();
            if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
                iDataResolver.removeItemAtPosition(eCLynxCardHolder.getAdapterPosition());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.hol.ECLynxCardHolder$onLoadFailed$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        TextView textView = new TextView(((ECWindowInnerFlowTagListElementPresenter) aLambdaS190S1100000_14.l1).V().getContext());
        String str = aLambdaS190S1100000_14.s0;
        textView.setBackgroundResource(R.drawable.__res_0x7f081b40);
        textView.setTextColor(-112278);
        textView.setTextSize(1, 12.0f);
        textView.setPadding(C357840Dtj.LIZIZ(6), C357840Dtj.LIZIZ(2), C357840Dtj.LIZIZ(6), C357840Dtj.LIZIZ(2));
        textView.setText(str);
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        String strLIZIZ;
        String strLJIIJJI;
        String loginThemeId;
        String strLJIIJJI2;
        FragmentActivity activity = ((MallCategoryTabLogicComponent) aLambdaS190S1100000_14.l1).a.getActivity();
        if (activity != null) {
            MallCategoryTabLogicComponent mallCategoryTabLogicComponent = (MallCategoryTabLogicComponent) aLambdaS190S1100000_14.l1;
            String str = aLambdaS190S1100000_14.s0;
            IHybridHostUserService iHybridHostUserService = C591760N2t.LIZIZ.getIHybridHostUserService();
            String strLIZ = mallCategoryTabLogicComponent.b.LIZ.r;
            if (strLIZ == null) {
                strLIZ = C0NFX.LIZ();
            }
            Bundle bundle = new Bundle();
            IECMallHomepageService iECMallHomepageServiceLJFF = ECMallHomepageService.LJFF();
            if (iECMallHomepageServiceLJFF != null && (loginThemeId = iECMallHomepageServiceLJFF.getLoginThemeId()) != null && (strLJIIJJI2 = C589700Mxp.LJIIJJI(loginThemeId)) != null) {
                bundle.putString("themeId", strLJIIJJI2);
            }
            IECMallHomepageService iECMallHomepageServiceLJFF2 = ECMallHomepageService.LJFF();
            if (iECMallHomepageServiceLJFF2 != null && (strLIZIZ = iECMallHomepageServiceLJFF2.LIZIZ()) != null && (strLJIIJJI = C589700Mxp.LJIIJJI(strLIZIZ)) != null) {
                bundle.putString("loginDesc", strLJIIJJI);
            }
            iHybridHostUserService.LJ(activity, strLIZ, str, bundle, AFLambdaS311S0000000_14.get$arr$(540), AFLambdaS368S0000000_14.get$arr$(256));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        Object objCreateFailure;
        Map<String, Object> mapGeneraInitialData;
        LiveRoomParams liveRoomParams = (LiveRoomParams) aLambdaS190S1100000_14.l1;
        try {
            JSONObject jSONObject = new JSONObject();
            if (liveRoomParams != null && (mapGeneraInitialData = liveRoomParams.generaInitialData()) != null) {
                for (Map.Entry<String, Object> entry : mapGeneraInitialData.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ir.h.OrderSchemaHelper$buildNewOrderSchemaInner$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C622230OLy c622230OLy = new C622230OLy("schema_report", BaseParams.INSTANCE);
        c622230OLy.LIZJ("location", "ecomLive");
        c622230OLy.LIZJ("business", "ecomLive");
        c622230OLy.LIZJ("in_schema", (String) objCreateFailure);
        c622230OLy.LIZJ("out_schema", aLambdaS190S1100000_14.s0);
        c622230OLy.LJII(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        HomePageBffDTO bff;
        HomePageBffDTO bff2;
        ECHybridListDTO feed;
        HomePageBffDTO bff3;
        BffBizInfo bizInfo;
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "json parse start");
        try {
            ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ = (HomePageDTO) new Gson().fromJson(aLambdaS190S1100000_14.s0, HomePageDTO.class);
            HomePageDTO homePageDTO = ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ;
            if (homePageDTO != null && (bff = homePageDTO.getBff()) != null) {
                HomePageDTO homePageDTO2 = ((DataEngineWrapper) aLambdaS190S1100000_14.l1).LJIIZILJ;
                ECHybridListVO eCHybridListVOLIZLLL = null;
                ecSceneId = null;
                ecSceneId = null;
                String ecSceneId = null;
                eCHybridListVOLIZLLL = null;
                eCHybridListVOLIZLLL = null;
                if (homePageDTO2 != null && (bff2 = homePageDTO2.getBff()) != null && (feed = bff2.getFeed()) != null) {
                    DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS190S1100000_14.l1;
                    ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                    HomePageDTO homePageDTO3 = dataEngineWrapper.LJIIZILJ;
                    if (homePageDTO3 != null && (bff3 = homePageDTO3.getBff()) != null && (bizInfo = bff3.getBizInfo()) != null) {
                        ecSceneId = bizInfo.getEcSceneId();
                    }
                    C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                    companion.getClass();
                    eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(feed, false, c589820My1);
                }
                bff.setFeedVO(eCHybridListVOLIZLLL);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ECMallFragment$firstScreenFetch$9$onResult$prepareDataRunnable$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "json parse end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        Map<String, Object> globalProps;
        C0N5J c0n5j;
        C0N5N c0n5n;
        String string;
        Coupon4Activity coupon4Activity;
        Long id;
        ECMallFeed eCMallFeed;
        InterfaceC586110Ms2 interfaceC586110Ms2;
        ECMallFeed eCMallFeed2;
        InterfaceC586110Ms2 interfaceC586110Ms22;
        LottieDrawable lottieDrawable;
        C0N5J c0n5j2 = (C0N5J) aLambdaS190S1100000_14.l1;
        LottieAnimationView lottieAnimationView = c0n5j2.e;
        lottieAnimationView.cancelAnimation();
        Drawable drawable = lottieAnimationView.getDrawable();
        BtmData btmData = null;
        if ((drawable instanceof LottieDrawable) && (lottieDrawable = (LottieDrawable) drawable) != null) {
            lottieDrawable.stop();
        }
        C0N4J c0n4jLIZJ = ECHybrid.INSTANCE.LIZJ();
        if (c0n4jLIZJ != null) {
            c0n4jLIZJ.setLong(c0n5j2.getClickStorageKey(), System.currentTimeMillis());
        }
        C590830Mze c590830Mze = c0n5j2.h;
        if (c590830Mze != null && (eCMallFeed2 = c590830Mze.b) != null && (interfaceC586110Ms22 = eCMallFeed2.LIZIZ) != null) {
            interfaceC586110Ms22.fT("channelTitleLottieHidden", null);
        }
        C0N5J c0n5j3 = (C0N5J) aLambdaS190S1100000_14.l1;
        if (c0n5j3.f != null) {
            ChannelVO channelVO = c0n5j3.g;
            C590830Mze c590830Mze2 = c0n5j3.h;
            if (c590830Mze2 != null && (eCMallFeed = c590830Mze2.b) != null && (interfaceC586110Ms2 = eCMallFeed.LIZIZ) != null) {
                globalProps = interfaceC586110Ms2.getGlobalProps();
            } else {
                globalProps = null;
            }
            if (channelVO != null && globalProps != null && (c0n5n = (c0n5j = (C0N5J) aLambdaS190S1100000_14.l1).i) != null) {
                Pair[] pairArr = new Pair[2];
                C0N5K c0n5k = c0n5j.f;
                if (c0n5k == null || (coupon4Activity = c0n5k.LIZJ) == null || (id = coupon4Activity.getId()) == null || (string = id.toString()) == null) {
                    string = "";
                }
                pairArr[0] = TuplesKt.to("coupon_id", string);
                pairArr[1] = TuplesKt.to("click_area", aLambdaS190S1100000_14.s0);
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                C590830Mze c590830Mze3 = ((C0N5J) aLambdaS190S1100000_14.l1).h;
                if (c590830Mze3 != null) {
                    btmData = c590830Mze3.j;
                }
                C0N5N.LIZLLL(c0n5n, channelVO, mapMapOf, true, btmData, globalProps);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS190S1100000_14 aLambdaS190S1100000_14) {
        String strRelease;
        ((AbstractViewOnClickListenerC600230NZi) aLambdaS190S1100000_14.l1).d0().xl1();
        ECStoreViewModel eCStoreViewModelD0 = ((AbstractViewOnClickListenerC600230NZi) aLambdaS190S1100000_14.l1).d0();
        Pair<String, String>[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("fans_club_type", "ecom_fans_club");
        pairArr[1] = TuplesKt.to("fans_club_channel", "shop");
        pairArr[2] = TuplesKt.to("entrance_location", ((AbstractViewOnClickListenerC600230NZi) aLambdaS190S1100000_14.l1).d0().f.getEntranceLocation());
        if (C337620D5h.LIZJ(aLambdaS190S1100000_14.s0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("level_");
            sb.append(aLambdaS190S1100000_14.s0);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "not_in";
        }
        pairArr[3] = TuplesKt.to("ecom_fans_status", strRelease);
        pairArr[4] = TuplesKt.to("anchor_id", ((AbstractViewOnClickListenerC600230NZi) aLambdaS190S1100000_14.l1).d0().f.getStoreAccountParam().getUserId());
        pairArr[5] = TuplesKt.to("shop_id", ((AbstractViewOnClickListenerC600230NZi) aLambdaS190S1100000_14.l1).d0().f.getShopId());
        eCStoreViewModelD0.doEventAction("ecom_fans_club_pop_click", pairArr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(C0N5J c0n5j, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0n5j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(MallCategoryTabLogicComponent mallCategoryTabLogicComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mallCategoryTabLogicComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ECMallFragment eCMallFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(AbstractViewOnClickListenerC600230NZi abstractViewOnClickListenerC600230NZi, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractViewOnClickListenerC600230NZi;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(Exception exc, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = exc;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1 windowHybridHolderCreatorSource$makeTransformedModelTransformer$1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = windowHybridHolderCreatorSource$makeTransformedModelTransformer$1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(LivePromotionCardV2 livePromotionCardV2, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePromotionCardV2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1100000_14(ECLynxCardHolder eCLynxCardHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCLynxCardHolder;
        this.s0 = str;
    }
}
