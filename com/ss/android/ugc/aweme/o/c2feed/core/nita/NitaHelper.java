package com.ss.android.ugc.aweme.o.c2feed.core.nita;

import X.C1759160vln;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NitaHelper {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final List<C1759160vln> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(503));
        LIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(502));
        LIZIZ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(LivePhotoEditExperiments.DEFAULT));
        LIZJ = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(501));
        LIZLLL = lazy4;
        LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1759160vln[]{lazy.getValue(), lazy2.getValue(), lazy3.getValue(), lazy4.getValue()});
    }

    public static View LIZ(Context context, int i, ViewGroup viewGroup) {
        Activity activity;
        Object next;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        while (true) {
            if (context2 instanceof ContextWrapper) {
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getBaseContext(...)");
            } else {
                activity = null;
                break;
            }
        }
        Iterator<T> it = LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1759160vln) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1759160vln c1759160vln = (C1759160vln) next;
        if (c1759160vln != null && Nita.INSTANCE.hasNitaView(c1759160vln.LIZIZ) && activity != null) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView(c1759160vln.LIZIZ);
            int i2 = c1759160vln.LIZ;
            Intrinsics.checkNotNull(activity);
            return AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, i2, activity, false, 4, null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
