package com.bytedance.ies.ugc.aweme.photos.service;

import X.C1071660dsv;
import X.C1072200dtn;
import X.C1075030dyM;
import X.C143900a2;
import X.C1663080tGp;
import X.C1665120tK7;
import X.C1673320tXL;
import X.C19452010wl;
import X.C1973707hU;
import X.C208900kW;
import X.C21629519e6;
import X.InterfaceC1064490dhM;
import X.InterfaceC1072100dtd;
import X.InterfaceC1072110dte;
import X.InterfaceC1074520dxX;
import X.InterfaceC1074920dyB;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ViewExposeChecker;
import com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailInterceptor;
import com.bytedance.ies.ugc.aweme.slides.ab.LivePhotoSlidesToPhotosDetail;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes18.dex */
public final class PhotosDetailServiceImpl implements IPhotosDetailService {
    public static volatile PhotosDetailServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(33));

    public static PhotosDetailServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (PhotosDetailServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PhotosDetailServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final ISlidesSharePlayerManager LIZJ() {
        return C1665120tK7.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final InterfaceC1074520dxX LIZLLL() {
        return new ViewExposeChecker();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final List<IInterceptor> getRouteInterceptors() {
        return CollectionsKt__CollectionsJVMKt.listOf(new IInterceptor() { // from class: X.0j3Z
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "SlidesDetailInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                return Intrinsics.areEqual(StringBuilderCache.release(sb), "slides/detail");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                FragmentActivity fragmentActivityTryAsFragmentActivity;
                Uri uri;
                if (context == null || (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) == null || routeIntent == null || (uri = routeIntent.getUri()) == null || !Intrinsics.areEqual(uri.getQueryParameter("is_l_push"), ProfileManager.VERSION) || C1BKR.LIZIZ.LJIIJJI()) {
                    return false;
                }
                Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(fragmentActivityTryAsFragmentActivity);
                mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
                mainActivityIntent.putExtra("tab", -1);
                mainActivityIntent.putExtra("route_cid", "DetailSchemaInterceptor_onInterceptRoute");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (StringUtilsKt.isNonNullOrEmpty(queryParameter)) {
                        mainActivityIntent.putExtra(str, queryParameter);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivityTryAsFragmentActivity, mainActivityIntent);
                return true;
            }
        });
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final boolean LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        if (((ISlidesService) this.LIZ.getValue()).isSlides(aweme)) {
            if (((Boolean) LivePhotoSlidesToPhotosDetail.LIZ.getValue()).booleanValue()) {
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((ImageUrlStruct) it.next()).clipType == 4) {
                        }
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        if (AwemeUtilKt.LJIIL(aweme) && !C208900kW.LIZ) {
            return false;
        }
        if (C21629519e6.LJJJJZI(aweme) && !C143900a2.LIZ) {
            return false;
        }
        if ((aweme.isAd() && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isHardAd())) || C19452010wl.LIZIZ.LJ().LIZJ(new C1973707hU(aweme))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final void LIZ(SlidesStartContext startContext, IEnterResultHandler iEnterResultHandler) {
        Intrinsics.checkNotNullParameter(startContext, "startContext");
        if (!startContext.LJ && !LIZIZ(startContext.LIZIZ)) {
            if (iEnterResultHandler != null) {
                iEnterResultHandler.onEnterFail();
                return;
            }
            return;
        }
        IPhotosDetailInterceptor.LIZ.getClass();
        List<IPhotosDetailInterceptor> value = IPhotosDetailInterceptor.Companion.LIZIZ.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            for (IPhotosDetailInterceptor iPhotosDetailInterceptor : value) {
                if (iPhotosDetailInterceptor.LIZIZ(startContext) && iPhotosDetailInterceptor.LIZ(startContext)) {
                    return;
                }
            }
        }
        C1673320tXL.LIZ(startContext);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final <IVM> Lazy<IVM> LJ(KClass<IVM> vmClass, Function0<? extends ChainLifecycleOwner> ownerProducer) {
        Intrinsics.checkNotNullParameter(vmClass, "vmClass");
        Intrinsics.checkNotNullParameter(ownerProducer, "ownerProducer");
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) vmClass);
        if (Intrinsics.areEqual(javaClass, InterfaceC1074920dyB.class)) {
            return new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), ownerProducer, null);
        }
        if (Intrinsics.areEqual(javaClass, InterfaceC1064490dhM.class)) {
            return new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), ownerProducer, null);
        }
        if (Intrinsics.areEqual(javaClass, InterfaceC1072110dte.class)) {
            return new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), ownerProducer, null);
        }
        if (Intrinsics.areEqual(javaClass, InterfaceC1072100dtd.class)) {
            return new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), ownerProducer, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IPhotosDetailService viewModels not support ");
        sb.append(vmClass.getSimpleName());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
