package com.bytedance.ies.hunter.utils;

import X.C1527130pjY;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S2000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HunterForestLoader {
    public static final HunterForestLoader LIZ = new HunterForestLoader();

    public static void LIZ(final String str, final Function1 onSuccess, final Function1 onFail) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Forest load ");
            sb.append(str);
            sb.append(" failed, msg=url is null");
            onFail.invoke(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        Uri uri = Uri.parse(str);
        Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
        if (pairLIZIZ == null) {
            pairLIZIZ = TuplesKt.to("", "");
        }
        final String first = pairLIZIZ.getFirst();
        final String second = pairLIZIZ.getSecond();
        ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        resourceLoaderUtils.getClass();
        String strLIZIZ = ResourceLoaderUtils.LIZIZ(uri);
        try {
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            if (strLIZIZ != null) {
                if (first.length() > 0 && second.length() > 0) {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
                    builderBuildUpon.appendQueryParameter("channel", first);
                    builderBuildUpon.appendQueryParameter("bundle", second);
                    strLIZIZ = builderBuildUpon.build().toString();
                }
            } else {
                strLIZIZ = str;
            }
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "if (cdnUrl != null) {\n  …    url\n                }");
            ForestLoader.loadAsync$default(forestLoader, null, strLIZIZ, "ttnet", Scene.LYNX_TEMPLATE, null, null, false, new ALambdaS30S2000000_31(first, second, 0), new Function1<Response, Unit>() { // from class: com.bytedance.ies.hunter.utils.HunterForestLoader$getGeckoInfo$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                    Response response2 = response;
                    Intrinsics.checkNotNullParameter(response2, "response");
                    if (response2.isSucceed()) {
                        long version = response2.getVersion();
                        byte[] bArrProvideBytes = response2.provideBytes();
                        if (bArrProvideBytes != null) {
                            onSuccess.invoke(new C1527130pjY(version, first, second, bArrProvideBytes));
                        } else {
                            Function1<Throwable, Unit> function1 = onFail;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Forest load ");
                            sb2.append(str);
                            sb2.append(" failed, msg=bytes not existed");
                            function1.invoke(new IllegalStateException(StringBuilderCache.release(sb2)));
                        }
                    } else {
                        Function1<Throwable, Unit> function12 = onFail;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Forest load ");
                        sb3.append(str);
                        sb3.append(" failed, msg=");
                        sb3.append(response2.getErrorInfo());
                        function12.invoke(new IllegalStateException(StringBuilderCache.release(sb3)));
                    }
                    return Unit.INSTANCE;
                }
            }, 97, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ut.HunterForestLoader", "ggeci", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HunterForestLoaderError");
        }
    }
}
