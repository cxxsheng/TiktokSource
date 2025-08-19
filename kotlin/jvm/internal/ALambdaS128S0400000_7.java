package kotlin.jvm.internal;

import X.C0DU9;
import X.C0E0O;
import X.C0E1E;
import X.C0E6D;
import X.C0E6E;
import X.C351390DjK;
import X.C353200DmF;
import X.C358600Dux;
import X.C361670Dzu;
import X.C361800E0h;
import X.C361940E0v;
import X.InterfaceC362060E1h;
import X.InterfaceC362880E4l;
import android.animation.TimeInterpolator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4MultiPdManager;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl;
import com.bytedance.android.shopping.collect.container.CollectYataViewModel;
import com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedListStyleCardViewModel;
import com.bytedance.android.shopping.inflow.product.viewmodel.MixedProductFeedViewModel;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultRefreshHelper;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.container.SkuYataViewModel;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.jedi.arch.MiddlewareBindingFactory;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.widget.Widget;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthListViewModel;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public class ALambdaS128S0400000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(BuyNowYataPageCallbackImpl buyNowYataPageCallbackImpl, Strategy strategy, Object obj, C353200DmF c353200DmF, int i) {
        super(0);
        this.$t = i;
        this.l3 = buyNowYataPageCallbackImpl;
        this.l2 = strategy;
        this.l1 = obj;
        this.l0 = c353200DmF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(OrderCommonYataPageCallbackImpl orderCommonYataPageCallbackImpl, Strategy strategy, Object obj, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.l3 = orderCommonYataPageCallbackImpl;
        this.l2 = strategy;
        this.l1 = obj;
        this.l0 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS128S0400000_7(OrderSearchResultRefreshHelper orderSearchResultRefreshHelper, OrderSearchResultRefreshHelper orderSearchResultRefreshHelper2, OrderSearchRequestType orderSearchRequestType, Function1<? super DownLinkDataResponse, Unit> function1, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = orderSearchResultRefreshHelper;
        this.l2 = orderSearchResultRefreshHelper2;
        this.l1 = orderSearchRequestType;
        this.l0 = function1;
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
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        View view = (View) aLambdaS128S0400000_7.l3;
        Float f = (Float) aLambdaS128S0400000_7.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.alpha(view, f.floatValue(), (Long) aLambdaS128S0400000_7.l1, (TimeInterpolator) aLambdaS128S0400000_7.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        DownLinkDataResponse downLinkDataResponse;
        InterfaceC362060E1h interfaceC362060E1h = ((OrderCommonYataPageCallbackImpl) aLambdaS128S0400000_7.l3).LIZ;
        boolean zAreEqual = Intrinsics.areEqual((Strategy) aLambdaS128S0400000_7.l2, Strategy.Adjust.INSTANCE);
        boolean zM1873isSuccessimpl = Result.m1873isSuccessimpl(aLambdaS128S0400000_7.l1);
        Object obj = aLambdaS128S0400000_7.l1;
        if (Result.m1872isFailureimpl(obj)) {
            obj = null;
        }
        if (obj instanceof DownLinkDataResponse) {
            downLinkDataResponse = (DownLinkDataResponse) obj;
        } else {
            downLinkDataResponse = null;
        }
        interfaceC362060E1h.Zm(zAreEqual, zM1873isSuccessimpl, new C0E0O(downLinkDataResponse, 1, false), (C358600Dux) aLambdaS128S0400000_7.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l2));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(DualStreamVM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 19));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(ProductFeedViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 93));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(InFeedProductViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 110));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(MixedProductFeedViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 115));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 116));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(InFeedCardViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 123));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(PromoCardViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 124));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(InFeedListStyleCardViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 125));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(InFeedCardViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 126));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(PromoCardViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, NitaOptAB.OPEN_ALL));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(ThemeFeedViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 128));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(DualStreamVM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 20));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(InFeedListStyleCardViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 129));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(CartViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 134));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(CartViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 135));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l2));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(CartViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 136));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(OrderListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 142));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l2));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(OrderSearchResultViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 148));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(SameProductViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 153));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l2));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(AnchorV4VM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 35));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(SimilarProductVM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 155));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(SkuYataViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 158));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBindingFactory bindingFactory = jediViewModel.getBindingFactory();
        Intrinsics.reifiedOperationMarker(4, "VM");
        MiddlewareBinding middlewareBindingCreate = bindingFactory.create(JediViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 170));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBindingFactory bindingFactory = jediViewModel.getBindingFactory();
        Intrinsics.reifiedOperationMarker(4, "VM");
        MiddlewareBinding middlewareBindingCreate = bindingFactory.create(JediViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 171));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l2));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(TagDetailVM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 188));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(DoubleFeedViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 189));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(MediaPlayletListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 194));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(PoiSpuRateListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 195));
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        ViewModelProvider viewModelProviderOf;
        Object host = ((Widget) aLambdaS128S0400000_7.l2).getHost();
        if (host instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) host, ((ViewModelFactoryOwner) ((Widget) aLambdaS128S0400000_7.l2)).getViewModelFactory());
        } else if (host instanceof FragmentActivity) {
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) host, ((ViewModelFactoryOwner) ((Widget) aLambdaS128S0400000_7.l2)).getViewModelFactory());
        } else {
            throw new IllegalStateException();
        }
        ViewModel viewModel = viewModelProviderOf.get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function1 function1 = (Function1) aLambdaS128S0400000_7.l0;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(MyProfileGuideViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(function1);
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(AnchorV4VM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 42));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(appCompatActivity, ((ViewModelFactoryOwner) appCompatActivity).getViewModelFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        ViewModel viewModel = viewModelProviderOf.get(name, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l2));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) aLambdaS128S0400000_7.l1;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(AuthListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, appCompatActivity2, 198));
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        ViewModelProvider viewModelProviderOf;
        Object host = ((Widget) aLambdaS128S0400000_7.l2).getHost();
        if (host instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) host, ((ViewModelFactoryOwner) ((Widget) aLambdaS128S0400000_7.l2)).getViewModelFactory());
        } else if (host instanceof FragmentActivity) {
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) host, ((ViewModelFactoryOwner) ((Widget) aLambdaS128S0400000_7.l2)).getViewModelFactory());
        } else {
            throw new IllegalStateException();
        }
        ViewModel viewModel = viewModelProviderOf.get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function1 function1 = (Function1) aLambdaS128S0400000_7.l0;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(GifEmojiListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(function1);
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        ViewModelProvider viewModelProviderOf;
        Object host = ((Widget) aLambdaS128S0400000_7.l2).getHost();
        if (host instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) host, ((ViewModelFactoryOwner) ((Widget) aLambdaS128S0400000_7.l2)).getViewModelFactory());
        } else if (host instanceof FragmentActivity) {
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) host, ((ViewModelFactoryOwner) ((Widget) aLambdaS128S0400000_7.l2)).getViewModelFactory());
        } else {
            throw new IllegalStateException();
        }
        ViewModel viewModel = viewModelProviderOf.get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function1 function1 = (Function1) aLambdaS128S0400000_7.l0;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(GifEmojiListViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(function1);
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        ViewGroup.LayoutParams layoutParams;
        ((FrameLayout) aLambdaS128S0400000_7.l0).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        int i = -1;
        if (((AnchorV4MultiPdManager) aLambdaS128S0400000_7.l3).LIZIZ.e.getParent() != null && (layoutParams = ((AnchorV4MultiPdManager) aLambdaS128S0400000_7.l3).LIZIZ.e.getLayoutParams()) != null) {
            i = layoutParams.height;
        }
        C0DU9.LIZ(((AnchorV4MultiPdManager) aLambdaS128S0400000_7.l3).LIZIZ.e);
        FrameLayout frameLayout = (FrameLayout) aLambdaS128S0400000_7.l0;
        ViewGroup viewGroup = ((AnchorV4MultiPdManager) aLambdaS128S0400000_7.l3).LIZIZ.e;
        int i2 = ProductListManager.z;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ProductListManager.z, i);
        layoutParams2.gravity = 8388613;
        frameLayout.addView(viewGroup, layoutParams2);
        ((AnchorV4MultiPdManager) aLambdaS128S0400000_7.l3).LJII(((InterfaceC362880E4l) aLambdaS128S0400000_7.l1).getTransitFraction(), ((InterfaceC362880E4l) aLambdaS128S0400000_7.l1).getPeekHeight());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(BuyNowViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 83));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(CollectYataViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 85));
        return jediViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        Fragment fragment = (Fragment) aLambdaS128S0400000_7.l2;
        ViewModel viewModel = ViewModelProviders.of(fragment, ((ViewModelFactoryOwner) fragment).getViewModelFactory()).get((String) ((Function0) aLambdaS128S0400000_7.l1).invoke(), (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS128S0400000_7.l3));
        Function2 function2 = (Function2) aLambdaS128S0400000_7.l0;
        Fragment fragment2 = (Fragment) aLambdaS128S0400000_7.l2;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(DeepFeedProductViewModel.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS480S0200000_7(function2, fragment2, 89));
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        C0E1E c0e1e;
        OrderSearchResultRefreshHelper orderSearchResultRefreshHelper = (OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l3;
        OrderSearchRequestType orderSearchRequestType = (OrderSearchRequestType) aLambdaS128S0400000_7.l2;
        orderSearchResultRefreshHelper.getClass();
        int i = C361800E0h.LIZ[orderSearchRequestType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                c0e1e = new C0E1E(false, true);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            c0e1e = new C0E1E(true, false);
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", new ALambdaS838S0100000_7((OrderSearchRequestType) aLambdaS128S0400000_7.l2, 907));
        ((OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l3).getClass();
        OrderSearchResultActivity orderSearchResultActivity = ((OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l3).LIZ;
        OrderSearchRequestType orderSearchRequestType2 = (OrderSearchRequestType) aLambdaS128S0400000_7.l2;
        orderSearchResultActivity.getClass();
        Intrinsics.checkNotNullParameter(orderSearchRequestType2, "<set-?>");
        orderSearchResultActivity.k = orderSearchRequestType2;
        ((OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l3).LIZ.lo(false, null);
        OrderSearchResultRefreshHelper orderSearchResultRefreshHelper2 = (OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l3;
        orderSearchResultRefreshHelper2.LIZIZ.c.LIZ(orderSearchResultRefreshHelper2.LIZ, c0e1e.LIZ, c0e1e.LIZIZ, new ALambdaS480S0200000_7(orderSearchResultRefreshHelper2, (OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l1, (Function1<? super DownLinkDataResponse, Unit>) 150), new ALambdaS532S0200000_7((OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l3, (OrderSearchResultRefreshHelper) aLambdaS128S0400000_7.l0, (Function0<Unit>) 178));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS128S0400000_7 r10) {
        /*
            java.lang.Object r0 = r10.l3
            com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl r0 = (com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl) r0
            com.bytedance.android.shopping.buynow.container.BuyNowFragment r3 = r0.LIZJ
            java.lang.Object r1 = r10.l2
            com.bytedance.android.ec.yata.common.protocol.Strategy r1 = (com.bytedance.android.ec.yata.common.protocol.Strategy) r1
            com.bytedance.android.ec.yata.common.protocol.Strategy$Adjust r0 = com.bytedance.android.ec.yata.common.protocol.Strategy.Adjust.INSTANCE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.Object r0 = r10.l1
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r0)
            r5 = 0
            if (r0 == 0) goto L25
            java.lang.Object r0 = r10.l0
            X.0DmF r0 = (X.C353200DmF) r0
            r1 = 1
            if (r0 == 0) goto L25
            boolean r0 = r0.LIZ
            if (r0 != r1) goto L25
            r5 = 1
        L25:
            r6 = 0
            java.lang.Object r0 = r10.l1
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r0)
            r2 = 0
            if (r0 == 0) goto L7c
            java.lang.Object r1 = r10.l1
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L38
            r1 = r2
        L38:
            boolean r0 = r1 instanceof com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse
            if (r0 == 0) goto L9b
            com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse r1 = (com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse) r1
            if (r1 == 0) goto L9b
            X.0Dhk r8 = X.C352310Dko.LIZ(r1)
        L44:
            X.0Dkv r9 = new X.0Dkv
            java.lang.Object r0 = r10.l1
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            r9.<init>(r2, r0)
            r7 = r6
            r3.CV(r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r10.l3
            com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl r0 = (com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl) r0
            com.bytedance.android.shopping.buynow.container.BuyNowFragment r2 = r0.LIZJ
            java.lang.Object r0 = r10.l1
            boolean r1 = kotlin.Result.m1873isSuccessimpl(r0)
            r2.getClass()
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getBUY_NOW_LOADING_HIDE()
            if (r0 == 0) goto L74
            if (r1 != 0) goto L71
            X.0Dkx r0 = r2.k
            if (r0 == 0) goto L71
            r0.LIZJ()
        L71:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L74:
            X.0Dkx r0 = r2.k
            if (r0 == 0) goto L71
            r0.LIZJ()
            goto L71
        L7c:
            java.lang.Object r0 = r10.l1
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            boolean r0 = r1 instanceof com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException
            if (r0 == 0) goto L99
            com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException r1 = (com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException) r1
            if (r1 == 0) goto L99
            com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse r1 = r1.getResponse()
        L8e:
            boolean r0 = r1 instanceof com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse
            if (r0 == 0) goto L9b
            if (r1 == 0) goto L9b
            X.0Dhk r8 = X.C352310Dko.LIZ(r1)
            goto L44
        L99:
            r1 = r2
            goto L8e
        L9b:
            r8 = r2
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS128S0400000_7.invoke$7(kotlin.jvm.internal.ALambdaS128S0400000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS128S0400000_7 aLambdaS128S0400000_7) {
        String strRelease;
        if (!((DownLinkDataResponse) aLambdaS128S0400000_7.l0).isSuccess()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRefreshHelper", AFLambdaS303S0000000_7.get$arr$(542));
        } else {
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRefreshHelper-doRefreshYataUI", new ALambdaS838S0100000_7((OrderListRequestType) aLambdaS128S0400000_7.l2, 847));
            switch (C361940E0v.LIZ[((OrderListRequestType) aLambdaS128S0400000_7.l2).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    OrderListRefreshHelper orderListRefreshHelper = (OrderListRefreshHelper) aLambdaS128S0400000_7.l3;
                    orderListRefreshHelper.LJ = true;
                    orderListRefreshHelper.LIZLLL.LJI("OrderListRefreshHelper-doRefreshYataUI");
                    if (((OrderListRequestType) aLambdaS128S0400000_7.l2) == OrderListRequestType.FIRST_REQUEST) {
                        strRelease = "biz_first_enter";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("biz_");
                        sb.append((OrderListRequestType) aLambdaS128S0400000_7.l2);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    YaTaInstance yaTaInstance = ((OrderListRefreshHelper) aLambdaS128S0400000_7.l3).LIZJ;
                    if (yaTaInstance != null) {
                        yaTaInstance.LJIL(((DownLinkDataResponse) aLambdaS128S0400000_7.l0).getYataData(), C0E6D.LIZIZ, new YataRefreshPerfMonitor(System.currentTimeMillis(), strRelease), ((DownLinkDataResponse) aLambdaS128S0400000_7.l0).getLogId(), new ALambdaS838S0100000_7((Function0) aLambdaS128S0400000_7.l1, 848));
                        break;
                    }
                    break;
                case 8:
                    OrderListRefreshHelper orderListRefreshHelper2 = (OrderListRefreshHelper) aLambdaS128S0400000_7.l3;
                    orderListRefreshHelper2.LJ = true;
                    orderListRefreshHelper2.LIZLLL.LJI("OrderListRefreshHelper-doRefreshYataUI");
                    YaTaInstance yaTaInstance2 = ((OrderListRefreshHelper) aLambdaS128S0400000_7.l3).LIZJ;
                    if (yaTaInstance2 != null) {
                        DownLinkData yataData = ((DownLinkDataResponse) aLambdaS128S0400000_7.l0).getYataData();
                        C0E6D c0e6d = C0E6D.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("biz_");
                        sb2.append((OrderListRequestType) aLambdaS128S0400000_7.l2);
                        yaTaInstance2.LJIL(yataData, c0e6d, new YataRefreshPerfMonitor(System.currentTimeMillis(), StringBuilderCache.release(sb2)), ((DownLinkDataResponse) aLambdaS128S0400000_7.l0).getLogId(), new ALambdaS838S0100000_7((OrderListRefreshHelper) aLambdaS128S0400000_7.l3, 849));
                        break;
                    }
                    break;
                case 9:
                    OrderListRefreshHelper orderListRefreshHelper3 = (OrderListRefreshHelper) aLambdaS128S0400000_7.l3;
                    orderListRefreshHelper3.LJ = true;
                    C361670Dzu c361670Dzu = orderListRefreshHelper3.LIZIZ.b;
                    if (c361670Dzu.LJIILIIL && c361670Dzu.LJIIJ) {
                        c361670Dzu.LJIILIIL = false;
                        break;
                    } else {
                        YaTaInstance yaTaInstance3 = orderListRefreshHelper3.LIZJ;
                        if (yaTaInstance3 != null) {
                            yaTaInstance3.LJIJJLI(((DownLinkDataResponse) aLambdaS128S0400000_7.l0).getYataData(), C0E6E.LIZIZ, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_load_more"), ((DownLinkDataResponse) aLambdaS128S0400000_7.l0).getLogId());
                        }
                        ((OrderListRefreshHelper) aLambdaS128S0400000_7.l3).LIZIZ.b.LJIILIIL = true;
                        break;
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS128S0400000_7 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS128S0400000_7.invoke$31(kotlin.jvm.internal.ALambdaS128S0400000_7):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(AppCompatActivity appCompatActivity, KClass kClass, Function2 function2, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l1 = appCompatActivity;
        this.l2 = kClass;
        this.l0 = function2;
        this.l3 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(View view, Float f, Long l, TimeInterpolator timeInterpolator, int i) {
        super(0);
        this.$t = i;
        this.l3 = view;
        this.l0 = f;
        this.l1 = l;
        this.l2 = timeInterpolator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS128S0400000_7(DownLinkDataResponse downLinkDataResponse, DownLinkDataResponse downLinkDataResponse2, OrderListRequestType orderListRequestType, OrderListRefreshHelper orderListRefreshHelper, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = downLinkDataResponse;
        this.l2 = downLinkDataResponse2;
        this.l3 = orderListRequestType;
        this.l1 = orderListRefreshHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(C351390DjK c351390DjK, C353200DmF c353200DmF, SkuYataFragment skuYataFragment, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.l2 = c351390DjK;
        this.l0 = c353200DmF;
        this.l3 = skuYataFragment;
        this.l1 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(View view, FrameLayout frameLayout, AnchorV4MultiPdManager anchorV4MultiPdManager, InterfaceC362880E4l interfaceC362880E4l, int i) {
        super(0);
        this.$t = i;
        this.l2 = view;
        this.l0 = frameLayout;
        this.l3 = anchorV4MultiPdManager;
        this.l1 = interfaceC362880E4l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS128S0400000_7(AppCompatActivity appCompatActivity, T t2, Function0<String> function0, KClass<VM> kClass, Function2<? super S, ? super Bundle, ? extends S> function2) {
        super(0);
        this.$t = function2;
        this.l2 = appCompatActivity;
        this.l1 = t2;
        this.l3 = function0;
        this.l0 = kClass;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(Widget widget, Function0 function0, KClass kClass, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l2 = widget;
        this.l1 = function0;
        this.l3 = kClass;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0400000_7(Fragment fragment, Function0 function0, KClass kClass, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l2 = fragment;
        this.l1 = function0;
        this.l3 = kClass;
        this.l0 = function2;
    }
}
