package com.ss.android.ugc.aweme.live.widget;

import X.C1119560f8B;
import X.C1290220jZR;
import X.C422510Gak;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CarouselWidgetPreloadUtils {
    public static final C422510Gak LIZ = new C422510Gak(null);
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_small_widget_carousel_cache_repo", 1);
    public static final Gson LIZJ = C1119560f8B.LIZ;

    public static void LIZJ(List list) {
        C422510Gak c422510Gak = LIZ;
        synchronized (c422510Gak) {
            c422510Gak.LIZIZ(list);
        }
    }

    public static void LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
        if (zIsLogin && zIsLiveAvailable && !ComplianceServiceProvider.teenModeService().isTeenModeON() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(Live.getLiveDomain());
            ((LiveAppWidgetInfoApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290220jZR(LIZJ)).build().create(LiveAppWidgetInfoApi.class)).getData("6", "live_widget-live_cover").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS893S0100000_9(callback, 223), 85), new AConsumerS112S0100000_25((Function1) new ALambdaS890S0100000_6(callback, (Function1<? super RoomCreateInfo, Unit>) 696), 85));
            return;
        }
        callback.invoke(Boolean.FALSE);
    }

    public static Object LIZIZ(List list, Continuation continuation) {
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.with(applicationContext);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0GaN
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Context context = applicationContext;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f084347);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                Bitmap bitmapLIZ = C468740IJp.LIZ(context, bitmapDecodeResource, 1);
                Continuation<Bitmap> continuation2 = safeContinuation;
                Result.m1866constructorimpl(bitmapLIZ);
                continuation2.resumeWith(bitmapLIZ);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    Continuation<Bitmap> continuation2 = safeContinuation;
                    Bitmap bitmapLIZ = C468740IJp.LIZ(applicationContext, bitmap, 1);
                    Result.m1866constructorimpl(bitmapLIZ);
                    continuation2.resumeWith(bitmapLIZ);
                    return;
                }
                Context context = applicationContext;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f084347);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                Bitmap bitmapLIZ2 = C468740IJp.LIZ(context, bitmapDecodeResource, 1);
                Continuation<Bitmap> continuation3 = safeContinuation;
                Result.m1866constructorimpl(bitmapLIZ2);
                continuation3.resumeWith(bitmapLIZ2);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
