package com.bytedance.ies.ugc.aweme.novelapi.flavorpaas_adapt;

import X.C21292118Ea;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS620S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public final class NovelDefaultFlavorService implements INovelFlavorService {
    public static final Lazy<String> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(76));
    public static volatile NovelDefaultFlavorService LIZIZ;

    /* loaded from: classes12.dex */
    public static final class a {
    }

    public static NovelDefaultFlavorService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (NovelDefaultFlavorService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NovelDefaultFlavorService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.flavorpaas_adapt.INovelFlavorService
    public final void LIZ(Function1 callback, Function2 onLoadFinish, Context context, String url, C21292118Ea novelPluginReportParams) {
        AsyncService asyncService;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onLoadFinish, "onLoadFinish");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(novelPluginReportParams, "novelPluginReportParams");
        if (context == null) {
            asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(INovelService.class));
            asyncService.setSilentInstall(false);
        } else {
            asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(INovelService.class));
            asyncService.setSilentInstall(false);
            asyncService.withDialog(context);
        }
        asyncService.onLoadFinish(new ALambdaS620S0200000_44(onLoadFinish, (Function2<? super Boolean, ? super Throwable, Unit>) novelPluginReportParams, (C21292118Ea) 4));
        asyncService.execute(new ALambdaS517S0200000_44(callback, (Function1<? super INovelService, Unit>) novelPluginReportParams, (C21292118Ea) 4));
    }
}
