package com.ss.android.ugc.aweme.test;

import X.C1126060fIf;
import X.C1126150fIo;
import X.C1132940fTl;
import X.C1139170fdo;
import X.InterfaceC1126030fIc;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.test.IPolarisToastTestApi;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PolarisToastTestHelper implements IPolarisToastTestApi {
    public final Lazy goldBoosterService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(515));

    private final IGoldBoosterService getGoldBoosterService() {
        return (IGoldBoosterService) this.goldBoosterService$delegate.getValue();
    }

    public void testNormalToastManager() {
        C1126060fIf c1126060fIfLIZ;
        InterfaceC1126030fIc toastService = getGoldBoosterService().getToastService();
        if (toastService != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
            c1126060fIfLIZ.LIZLLL(100, "照常提示一下");
        }
    }

    public void testShoppingToastTwice() {
        C1126150fIo c1126150fIo = new C1126150fIo("https://p26-douyinug.byteimg.com/tos-cn-i-z7tjxiuuom/coin_toast~tplv-z7tjxiuuom-image.image", new C1132940fTl("+0.2元", "#FFFFFF", true, null, 18.0f, null), new C1132940fTl("购物补贴已到账\n全场可用", "#FFFFFF", true, null, 18.0f, null), null, null, 82.0f, 48.0f, 5, null);
        C1126150fIo c1126150fIo2 = new C1126150fIo("https://p26-douyinug.byteimg.com/tos-cn-i-z7tjxiuuom/coin_toast.png~tplv-z7tjxiuuom-image.image", new C1132940fTl("+0.1元", "#FFFFFF", true, null, 18.0f, null), new C1132940fTl("上滑赚更多\n啦啦啦啦", "#FFFFFF", true, null, 18.0f, null), null, null, 82.0f, 48.0f, 10, null);
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), FormatExtensionKtKt.toJSONString(c1126150fIo), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Tb
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        Map map = (Map) objFromJson;
        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL != null) {
            iGrowthShoppingServiceLJIL.LJIIJJI(map);
        }
        Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS906S0100000_22(c1126150fIo2, 679), 123), new AConsumerS112S0100000_25((Function1) C2434002.INSTANCE, 123));
    }

    /* renamed from: com.ss.android.ugc.aweme.test.PolarisToastTestHelper$testShoppingToastManager$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.test.PolarisToastTestHelper$testShoppingToastTwice$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes13.dex */
    public /* synthetic */ class C2434002 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final C2434002 INSTANCE = new C2434002();

        public C2434002() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    public void testGoldBoosterShowGoldToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getGoldBoosterService().showGoldToast(context, "测试GoldBooster toast show gold Long");
    }

    public void testUtilsShowLongIconToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PolarisToastUtils.LIZJ(1, context, "测试PolarisToastUtils Long Icon Toast");
    }

    public void testUtilsShowLongToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PolarisToastUtils.LJ(context, "测试PolarisToastUtils Long Toast");
    }

    public void testUtilsShowShortIconToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PolarisToastUtils.LIZJ(0, context, "测试PolarisToastUtils Short Icon Toast");
    }

    public void testGoldBoosterShowIconToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getGoldBoosterService().showIconToast(context, "测试GoldBooster toast show icon Long", R.drawable.__res_0x7f082372, 1);
    }

    public void testPolarisToastGoldFlexibilityToast(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastGoldFlexibility);
        c1139170fdo.LIZLLL = i;
        c1139170fdo.LIZIZ = "+1000";
        c1139170fdo.LIZJ = "测试GoldFlexibility";
        c1139170fdo.LIZJ(context);
    }

    public void testPolarisToastGoldIconToast(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastGoldIcon);
        c1139170fdo.LIZLLL = i;
        c1139170fdo.LIZIZ = "测试PolarisToast GoldIcon";
        c1139170fdo.LIZJ(context);
    }

    public void testPolarisToastNormalToast(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
        c1139170fdo.LIZLLL = i;
        c1139170fdo.LIZIZ = "测试PolarisToast NormalToast";
        c1139170fdo.LIZJ(context);
    }

    public void testPolarisToastRedPacketIconToast(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastRedPacketIcon);
        c1139170fdo.LIZLLL = i;
        c1139170fdo.LIZIZ = "测试PolarisToast RedPacketIcon";
        c1139170fdo.LIZJ(context);
    }

    public void testShoppingToastManager(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS906S0100000_22(new C1126150fIo("https://p26-douyinug.byteimg.com/tos-cn-i-z7tjxiuuom/coin_toast~tplv-z7tjxiuuom-image.image", new C1132940fTl("+0.2元", "#FFFFFF", true, null, 18.0f, null), new C1132940fTl("购物补贴已到账\n全场可用", "#FFFFFF", true, null, 18.0f, null), null, null, 82.0f, 48.0f, 1, null), 678), 123), new AConsumerS112S0100000_25((Function1) AnonymousClass2.INSTANCE, 123));
    }
}
