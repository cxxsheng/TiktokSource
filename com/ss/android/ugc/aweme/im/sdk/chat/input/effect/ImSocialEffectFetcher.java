package com.ss.android.ugc.aweme.im.sdk.chat.input.effect;

import X.C1DDX;
import X.C501610Jf2;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS17S2200000_12;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImSocialEffectFetcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(238));

    public static C1DDX LIZJ() {
        return (C1DDX) LIZ.getValue();
    }

    public static void LIZ(IEffectFetchService iEffectFetchService, String str, String str2, final Function1 function1) {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "fetchFromCache start", null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        iEffectFetchService.fetchCategoryEffectFromCache(str, str2, 0, 0, 0, "", new C501610Jf2(new Function1<CategoryPageModel, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher$fetchFromCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CategoryPageModel categoryPageModel) {
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchFromCache end cost ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(' ');
                sb.append(categoryPageModel2);
                sb.append(' ');
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                function1.invoke(categoryPageModel2);
                return Unit.INSTANCE;
            }
        }));
    }

    public static void LIZIZ(boolean z, final boolean z2, final boolean z3, final Function1 function) {
        final String strLJI;
        Intrinsics.checkNotNullParameter(function, "function");
        if (!z ? (strLJI = LIZJ().LJI()) == null : (strLJI = LIZJ().LIZLLL()) == null) {
            strLJI = "";
        }
        final String strLJII = LIZJ().LJII();
        if (strLJII == null) {
            strLJII = "im_effect";
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSocialEffectList start category ");
        sb.append(strLJI);
        sb.append(" panel ");
        sb.append(strLJII);
        sb.append(" isGroupChat ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final IEffectFetchService effectFetchService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher$fetchSocialEffectList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Lazy lazy = ImSocialEffectFetcher.LIZ;
                IEffectFetchService iEffectFetchService = effectFetchService;
                String str = strLJII;
                String str2 = strLJI;
                boolean z4 = z2;
                boolean z5 = z3;
                final ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12(jCurrentTimeMillis, (long) function, (Function1<? super BlackAreaDetectResultWrapper, Unit>) 11);
                if (z5) {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "fetchData isPreload fetchFromCache", null);
                    ImSocialEffectFetcher.LIZ(iEffectFetchService, str, str2, new Function1<CategoryPageModel, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher$fetchData$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CategoryPageModel categoryPageModel) {
                            aLambdaS40S0100100_12.invoke(new Pair<>(categoryPageModel, Boolean.TRUE));
                            return Unit.INSTANCE;
                        }
                    });
                } else if (!zBooleanValue && !z4) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchData fetchFromCache start needUpdate ");
                    sb2.append(zBooleanValue);
                    sb2.append(" forceNet ");
                    sb2.append(z4);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    ImSocialEffectFetcher.LIZ(iEffectFetchService, str, str2, new Function1<CategoryPageModel, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher$fetchData$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CategoryPageModel categoryPageModel) {
                            aLambdaS40S0100100_12.invoke(new Pair<>(categoryPageModel, Boolean.TRUE));
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "fetchData fetchCategoryEffect", null);
                    iEffectFetchService.fetchCategoryEffect(str, str2, 0, 0, 0, "", null, new C501610Jf2(new ALambdaS17S2200000_12(iEffectFetchService, (IEffectFetchService) str, str2, (String) aLambdaS40S0100100_12, (Function1<? super Pair<? extends CategoryPageModel, Boolean>, Unit>) 1)));
                }
                return Unit.INSTANCE;
            }
        };
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            IMLog2.LJIIJ(iMModuleTag, "checkUpdate onFail: isNetworkAvailable", null);
            function1.invoke(Boolean.FALSE);
        } else if (z3) {
            IMLog2.LJIIJ(iMModuleTag, "checkUpdate onFail: isPreload", null);
            function1.invoke(Boolean.FALSE);
        } else {
            effectFetchService.checkCategoryIsUpdate(strLJII, strLJI, null, new ICheckChannelListener() { // from class: X.03DZ
                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult exceptionResult) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkUpdate checkChannelFailed ");
                    sb2.append(exceptionResult);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    function1.invoke(Boolean.FALSE);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z4) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkUpdate checkChannelSuccess ");
                    sb2.append(z4);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    function1.invoke(Boolean.valueOf(z4));
                }
            });
        }
    }
}
