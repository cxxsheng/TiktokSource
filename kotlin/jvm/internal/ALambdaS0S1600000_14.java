package kotlin.jvm.internal;

import X.C0OL8;
import X.C1886280z4p;
import X.C1886380z4z;
import X.C337620D5h;
import X.C502460JgP;
import X.C607210Nky;
import X.C607250Nl2;
import X.C607310Nl8;
import X.InterfaceC607050Nki;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS362S0200000_12;
import android.graphics.Bitmap;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParam;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS0S1600000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1600000_14 aLambdaS0S1600000_14, Object obj) {
        C1886280z4p c1886280z4p;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ImageRequest[] imageRequestArrLJIILJJIL = ImageExtensionsKt.LJIILJJIL(result, (C1886380z4z) aLambdaS0S1600000_14.l5, (ResizeOptions) aLambdaS0S1600000_14.l6, null, (Postprocessor) aLambdaS0S1600000_14.l3, (Priority) aLambdaS0S1600000_14.l4, aLambdaS0S1600000_14.s0, null);
        if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0 && (!false) && imageRequestArrLJIILJJIL != null) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS0S1600000_14.l5;
            if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                c1886280z4p.LJIIIIZZ();
            }
            Observable observableCreate = Observable.create(new AOSubscribeS362S0200000_12(ArraysKt___ArraysKt.toList(imageRequestArrLJIILJJIL), (C1886380z4z) aLambdaS0S1600000_14.l5, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableIo2main = SchedulerUtilKt.io2main(observableCreate);
            AConsumerS101S0100000_14 aConsumerS101S0100000_14 = new AConsumerS101S0100000_14((Function1) new ALambdaS886S0100000_2((Function1) aLambdaS0S1600000_14.l1, (Function1<? super Bitmap, Unit>) 3), 2);
            final Function1 function1 = (Function1) aLambdaS0S1600000_14.l1;
            Disposable disposableSubscribe = observableIo2main.subscribe(aConsumerS101S0100000_14, new AConsumerS101S0100000_14((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.imagex.ImageExtensionsKt$fetchImage$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Function1<Bitmap, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(null);
                    }
                    return Unit.INSTANCE;
                }
            }, 2));
            if (disposableSubscribe != null) {
                ((C0OL8) aLambdaS0S1600000_14.l2).LIZ(disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1600000_14 aLambdaS0S1600000_14, Object obj) {
        C1886280z4p c1886280z4p;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ImageRequest[] imageRequestArrLJIILJJIL = ImageExtensionsKt.LJIILJJIL(result, (C1886380z4z) aLambdaS0S1600000_14.l5, (ResizeOptions) aLambdaS0S1600000_14.l6, null, (Postprocessor) aLambdaS0S1600000_14.l3, (Priority) aLambdaS0S1600000_14.l4, aLambdaS0S1600000_14.s0, null);
        if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0 && (!false) && imageRequestArrLJIILJJIL != null) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS0S1600000_14.l5;
            if ((c1886380z4z instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z) != null) {
                c1886280z4p.LJIIIIZZ();
            }
            Observable observableCreate = Observable.create(new AOSubscribeS362S0200000_12(ArraysKt___ArraysKt.toList(imageRequestArrLJIILJJIL), (C1886380z4z) aLambdaS0S1600000_14.l5, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableIo2main = SchedulerUtilKt.io2main(observableCreate);
            AConsumerS101S0100000_14 aConsumerS101S0100000_14 = new AConsumerS101S0100000_14((Function1) new ALambdaS886S0100000_2((Function1) aLambdaS0S1600000_14.l1, (Function1<? super Bitmap, Unit>) 4), 2);
            final Function1 function1 = (Function1) aLambdaS0S1600000_14.l1;
            Disposable disposableSubscribe = observableIo2main.subscribe(aConsumerS101S0100000_14, new AConsumerS101S0100000_14((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.imagex.ImageExtensionsKt$fetchImage$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Function1<Bitmap, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(null);
                    }
                    return Unit.INSTANCE;
                }
            }, 2));
            if (disposableSubscribe != null) {
                ((C0OL8) aLambdaS0S1600000_14.l2).LIZ(disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1600000_14 aLambdaS0S1600000_14, Object obj) {
        String str;
        ShopWindowDataSourceConfig config = (ShopWindowDataSourceConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        WindowHybridTabViewModel windowHybridTabViewModel = (WindowHybridTabViewModel) aLambdaS0S1600000_14.l6;
        String str2 = windowHybridTabViewModel.f;
        String str3 = windowHybridTabViewModel.g;
        Long l = (Long) aLambdaS0S1600000_14.l4;
        Boolean bool = (Boolean) aLambdaS0S1600000_14.l1;
        WindowNavigationParam windowNavigationParam = (WindowNavigationParam) aLambdaS0S1600000_14.l3;
        String str4 = null;
        if (windowNavigationParam != null) {
            C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
            String str5 = windowHybridTabViewModel.f7336t;
            c607310Nl8.getClass();
            str = (String) C607310Nl8.LIZ(windowNavigationParam, str5);
        } else {
            str = null;
        }
        WindowHybridTabViewModel windowHybridTabViewModel2 = (WindowHybridTabViewModel) aLambdaS0S1600000_14.l6;
        String str6 = windowHybridTabViewModel2.i;
        WindowNavigationParam windowNavigationParam2 = (WindowNavigationParam) aLambdaS0S1600000_14.l2;
        if (windowNavigationParam2 != null) {
            C607310Nl8 c607310Nl82 = WindowNavigationParam.Companion;
            String str7 = windowHybridTabViewModel2.u;
            c607310Nl82.getClass();
            str4 = (String) C607310Nl8.LIZ(windowNavigationParam2, str7);
        }
        String str8 = aLambdaS0S1600000_14.s0;
        if (config instanceof C607210Nky) {
            C607210Nky c607210Nky = (C607210Nky) config;
            c607210Nky.getClass();
            c607210Nky.LIZLLL = false;
            c607210Nky.LIZIZ().setTargetFilterType(C337620D5h.LJIIIZ(str6));
            c607210Nky.LIZIZ().setForceInsertInfo(str);
            WindowProductTabRequestParam windowProductTabRequestParamLIZIZ = c607210Nky.LIZIZ();
            if (str2 == null) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            windowProductTabRequestParamLIZIZ.setTargetCategory(str2);
            WindowProductTabRequestParam windowProductTabRequestParamLIZIZ2 = c607210Nky.LIZIZ();
            if (str3 == null) {
                str3 = "";
            }
            windowProductTabRequestParamLIZIZ2.setTargetSubCategory(str3);
            c607210Nky.LIZIZ().setChildCategory(str4);
            c607210Nky.LIZIZ().setCommonPassThroughParam(str8);
            c607210Nky.LIZIZ().setSortType(l);
            c607210Nky.LIZIZ().setSort(C502460JgP.LIZ(bool));
        } else if (config instanceof C607250Nl2) {
            ((InterfaceC607050Nki) config.LIZIZ()).setForceInsertInfo(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1600000_14(WindowHybridTabViewModel windowHybridTabViewModel, WindowHybridTabViewModel windowHybridTabViewModel2, Long l, Boolean bool, WindowLayoutType windowLayoutType, WindowNavigationParam<String> windowNavigationParam, WindowNavigationParam<String> windowNavigationParam2, String str) {
        super(1);
        this.$t = str;
        this.l6 = windowHybridTabViewModel;
        this.l4 = windowHybridTabViewModel2;
        this.l1 = l;
        this.l5 = bool;
        this.l3 = windowLayoutType;
        this.l2 = windowNavigationParam;
        this.s0 = windowNavigationParam2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1600000_14(C1886380z4z c1886380z4z, C1886380z4z c1886380z4z2, ResizeOptions resizeOptions, Postprocessor postprocessor, Priority priority, String str, Function1<? super Bitmap, Unit> function1, C0OL8 c0ol8) {
        super(1);
        this.$t = c0ol8;
        this.l5 = c1886380z4z;
        this.l6 = c1886380z4z2;
        this.l3 = resizeOptions;
        this.l4 = postprocessor;
        this.s0 = priority;
        this.l1 = str;
        this.l2 = function1;
    }
}
