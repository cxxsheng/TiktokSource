package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.C1554520qRj;
import X.C1555220qSr;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public /* synthetic */ class AdLynxCardManager$transformModel$2 extends FunctionReferenceImpl implements Function3<Context, String, Function0<? extends Unit>, Unit> {
    public AdLynxCardManager$transformModel$2(Object obj) {
        super(3, obj, AdLynxCardManager.class, "goToOpenSchema", "goToOpenSchema(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Context context, String str, Function0<? extends Unit> function0) {
        invoke2(context, str, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context p0, String p1, Function0<Unit> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.receiver.getClass();
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(p1);
        if ((p0 instanceof FragmentActivity) && awemeById != null) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(awemeById, "draw_ad");
            c1554520qRjLJIIIIZZ.LIZIZ.LJIILIIL = true;
            if (!iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, p0).execute()) {
                p2.invoke();
            }
        }
    }
}
