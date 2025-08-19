package com.ss.android.ugc.aweme.xrtc;

import X.C1681480tkV;
import X.C2247871Crm;
import X.C2247881Crn;
import X.InterfaceC2247901Crp;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class XrtcMainProxy implements InterfaceC2247901Crp {
    public static Function1<? super Aweme, Unit> LIZIZ;
    public static Function1<? super Context, Boolean> LIZJ;
    public static final XrtcMainProxy LIZ = new XrtcMainProxy();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(711));
    public static int LJ = -1;
    public static final C2247881Crn LJFF = C2247881Crn.a;
    public static int LJI = -1;
    public static final C2247871Crm LJII = C2247871Crm.a;

    public static Aweme LIZ() {
        Aweme aweme;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("imfPageAbility=");
        sb.append(iMFPageAbility);
        sb.append(", aweme = ");
        if (iMFPageAbility != null) {
            aweme = iMFPageAbility.getAweme();
        } else {
            aweme = null;
        }
        sb.append(aweme);
        StringBuilderCache.release(sb);
        if (iMFPageAbility == null) {
            return null;
        }
        return iMFPageAbility.getAweme();
    }

    @Subscribe
    public final void onBaseListFragmentPanelVideoChangeEvent(C1681480tkV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ();
        Function1<? super Aweme, Unit> function1 = LIZIZ;
        if (function1 != null) {
            function1.invoke(event.LIZ);
        }
    }
}
